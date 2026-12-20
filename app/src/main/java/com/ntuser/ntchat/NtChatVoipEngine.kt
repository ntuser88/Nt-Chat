package com.ntuser.ntchat

import org.drinkless.tdlib.TdApi
import io.github.pytgcalls.ConnectionState
import io.github.pytgcalls.NTgCalls
import io.github.pytgcalls.media.AudioDescription
import io.github.pytgcalls.media.MediaDescription
import io.github.pytgcalls.media.MediaSource
import io.github.pytgcalls.media.StreamMode
import io.github.pytgcalls.p2p.RTCServer

/**
 * Thin bridge between TDLib call updates and the NTgCalls native media engine.
 * TDLib remains responsible for call signalling and encryption-key negotiation.
 */
class NtChatVoipEngine(
    private val onSignalingData: (ByteArray) -> Unit,
    private val onConnectionChanged: (Boolean) -> Unit
) {
    private val native = NTgCalls()
    private var nativeCallId = 0L
    private var started = false

    fun start(call: TdApi.Call, ready: TdApi.CallStateReady) {
        if (started) return
        if (call.userId <= 0L) throw IllegalArgumentException("ID pengguna panggilan tidak sah.")
        nativeCallId = call.userId

        native.onSignalingData { _, data ->
            onSignalingData(data)
        }
        native.onConnectionChange { _, info ->
            onConnectionChanged(info.state == ConnectionState.CONNECTED)
        }

        native.createP2pCall(nativeCallId)
        started = true
        val devices = NTgCalls.getMediaDevices()
        val microphone = devices.microphone.firstOrNull()?.metadata
            ?: throw IllegalStateException("Mikrofon tidak ditemui.")
        val speaker = devices.speaker.firstOrNull()?.metadata
            ?: throw IllegalStateException("Pembesar suara tidak ditemui.")

        native.setStreamSources(
            nativeCallId,
            StreamMode.CAPTURE,
            MediaDescription(
                AudioDescription(MediaSource.DEVICE, 48000, 1, microphone, true),
                null,
                null,
                null
            )
        )
        native.setStreamSources(
            nativeCallId,
            StreamMode.PLAYBACK,
            MediaDescription(
                AudioDescription(MediaSource.DEVICE, 48000, 2, speaker, true),
                null,
                null,
                null
            )
        )

        native.skipExchange(nativeCallId, ready.encryptionKey, call.isOutgoing)

        val servers = ready.servers.map { server ->
            when (val type = server.type) {
                is TdApi.CallServerTypeWebrtc -> RTCServer(
                    server.id,
                    server.ipAddress,
                    server.ipv6Address,
                    server.port,
                    type.username,
                    type.password,
                    type.supportsTurn,
                    type.supportsStun,
                    false,
                    null
                )
                is TdApi.CallServerTypeTelegramReflector -> RTCServer(
                    server.id,
                    server.ipAddress,
                    server.ipv6Address,
                    server.port,
                    null,
                    null,
                    true,
                    false,
                    type.isTcp,
                    type.peerTag
                )
                else -> null
            }
        }.filterNotNull()

        native.connectP2p(
            nativeCallId,
            servers,
            ready.protocol.libraryVersions.toList(),
            ready.allowP2p,
            null
        )
    }

    fun sendSignalingData(data: ByteArray) {
        if (started) native.sendSignalingData(nativeCallId, data)
    }

    fun setMuted(muted: Boolean) {
        if (!started) return
        if (muted) native.mute(nativeCallId) else native.unmute(nativeCallId)
    }

    fun stop() {
        if (!started) return
        try {
            native.stop(nativeCallId)
        } finally {
            started = false
        }
    }
}
