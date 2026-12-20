package com.ntuser.ntchat

import org.drinkless.tdlib.TdApi
import io.github.pytgcalls.ConnectionState
import io.github.pytgcalls.NTgCalls
import io.github.pytgcalls.media.StreamDevice
import io.github.pytgcalls.media.StreamStatus
import org.webrtc.JavaI420Buffer
import org.webrtc.TextureViewRenderer
import org.webrtc.VideoFrame
import io.github.pytgcalls.media.AudioDescription
import io.github.pytgcalls.media.MediaDescription
import io.github.pytgcalls.media.MediaSource
import io.github.pytgcalls.media.StreamMode
import io.github.pytgcalls.media.VideoDescription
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
    private var microphoneMetadata: String? = null
    private var cameraDevices: List<io.github.pytgcalls.media.DeviceInfo> = emptyList()
    private var activeCameraIndex = 0
    @Volatile private var remoteVideoRenderer: TextureViewRenderer? = null
    private var onRemoteVideoStateChanged: ((Boolean) -> Unit)? = null

    fun attachRemoteVideoRenderer(renderer: TextureViewRenderer?) { remoteVideoRenderer = renderer }

    fun start(call: TdApi.Call, ready: TdApi.CallStateReady, onRemoteVideoStateChanged: (Boolean) -> Unit) {
        if (started) return
        if (call.userId <= 0L) throw IllegalArgumentException("ID pengguna panggilan tidak sah.")
        nativeCallId = call.userId

        native.onSignalingData { _, data ->
            onSignalingData(data)
        }
        native.onConnectionChange { _, info ->
            onConnectionChanged(info.state == ConnectionState.CONNECTED)
        }
        this.onRemoteVideoStateChanged = onRemoteVideoStateChanged
        native.setRemoteSourceChangeCallback { _, source ->
            if (source.device == StreamDevice.CAMERA || source.device == StreamDevice.SCREEN) {
                onRemoteVideoStateChanged(source.state == StreamStatus.ACTIVE)
            }
        }
        native.setFrameCallback { _, streamMode, streamDevice, frameList ->
            if (streamMode == StreamMode.PLAYBACK && (streamDevice == StreamDevice.CAMERA || streamDevice == StreamDevice.SCREEN)) {
                val rawFrame = frameList.firstOrNull()
                val renderer = remoteVideoRenderer
                if (rawFrame != null && renderer != null) try {
                    val width = rawFrame.frameData.width
                    val height = rawFrame.frameData.height
                    val ySize = width * height
                    val uvSize = ySize / 4
                    if (width > 0 && height > 0 && rawFrame.data.size >= ySize + uvSize * 2) {
                        val buffer = JavaI420Buffer.allocate(width, height)
                        buffer.dataY.put(rawFrame.data, 0, ySize).flip()
                        buffer.dataU.put(rawFrame.data, ySize, uvSize).flip()
                        buffer.dataV.put(rawFrame.data, ySize + uvSize, uvSize).flip()
                        renderer.onFrame(VideoFrame(buffer, rawFrame.frameData.rotation, System.nanoTime()))
                        buffer.release()
                    }
                } catch (_: Throwable) { }
            }
        }

        native.createP2pCall(nativeCallId)
        started = true
        val devices = NTgCalls.getMediaDevices()
        val microphone = devices.microphone.firstOrNull()?.metadata
            ?: throw IllegalStateException("Mikrofon tidak ditemui.")
        val speaker = devices.speaker.firstOrNull()?.metadata
            ?: throw IllegalStateException("Pembesar suara tidak ditemui.")
        microphoneMetadata = microphone
        cameraDevices = if (call.isVideo) devices.camera else emptyList()
        activeCameraIndex = 0
        if (call.isVideo && cameraDevices.isEmpty()) {
            throw IllegalStateException("Kamera tidak ditemui pada peranti ini.")
        }

        native.setStreamSources(nativeCallId, StreamMode.CAPTURE, captureDescription(call.isVideo))
        native.setStreamSources(
            nativeCallId,
            StreamMode.PLAYBACK,
            MediaDescription(
                AudioDescription(MediaSource.DEVICE, 48000, 2, speaker, true),
                null,
                if (call.isVideo) VideoDescription(MediaSource.EXTERNAL, "", true, -1, -1, 30) else null,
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

    private fun captureDescription(cameraEnabled: Boolean): MediaDescription {
        val microphone = microphoneMetadata ?: throw IllegalStateException("Mikrofon belum disediakan.")
        val camera = if (cameraEnabled) cameraDevices.getOrNull(activeCameraIndex) else null
        val video = camera?.let { VideoDescription(MediaSource.DEVICE, 640, 480, 24, it.metadata, true) }
        return MediaDescription(
            AudioDescription(MediaSource.DEVICE, 48000, 1, microphone, true),
            null,
            video,
            null
        )
    }

    fun setCameraEnabled(enabled: Boolean) {
        if (!started) return
        if (enabled && cameraDevices.isEmpty()) {
            cameraDevices = NTgCalls.getMediaDevices().camera
            if (cameraDevices.isEmpty()) throw IllegalStateException("Kamera tidak ditemui.")
        }
        native.setStreamSources(nativeCallId, StreamMode.CAPTURE, captureDescription(enabled))
    }

    fun switchCamera() {
        if (!started || cameraDevices.size < 2) return
        activeCameraIndex = (activeCameraIndex + 1) % cameraDevices.size
        native.setStreamSources(nativeCallId, StreamMode.CAPTURE, captureDescription(true))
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
            microphoneMetadata = null
            cameraDevices = emptyList()
            remoteVideoRenderer = null
            onRemoteVideoStateChanged?.invoke(false)
            onRemoteVideoStateChanged = null
        }
    }
}
