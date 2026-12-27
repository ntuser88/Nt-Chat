package com.ntuser.ntchat

import android.content.Context
import androidx.media3.common.MediaItem
import androidx.media3.common.MimeTypes
import androidx.media3.common.util.UnstableApi
import androidx.media3.transformer.Composition
import androidx.media3.transformer.DefaultEncoderFactory
import androidx.media3.transformer.EditedMediaItem
import androidx.media3.transformer.EditedMediaItemSequence
import androidx.media3.transformer.EncoderSettings
import androidx.media3.transformer.ExportException
import androidx.media3.transformer.ExportResult
import androidx.media3.transformer.Transformer
import java.io.File

@UnstableApi
object StoryVideoCompressor {
    private const val TARGET_VIDEO_BITRATE = 1_200_000

    fun compress(
        context: Context,
        inputPath: String,
        onProgress: (String) -> Unit = {},
        onResult: (Boolean, String) -> Unit
    ) {
        val input = File(inputPath)
        if (!input.isFile || input.length() <= 0L) {
            onResult(false, "Fail video asal tidak ditemui atau kosong.")
            return
        }

        val output = File(context.cacheDir, "ntchat_story_compressed_${System.currentTimeMillis()}.mp4")
        val item = EditedMediaItem.Builder(MediaItem.fromUri(input.absolutePath)).build()
        val sequence = EditedMediaItemSequence.Builder(listOf(item)).build()
        val composition = Composition.Builder(sequence).build()
        val encoderFactory = DefaultEncoderFactory.Builder(context)
            .setRequestedVideoEncoderSettings(
                EncoderSettings.Builder().setBitrate(TARGET_VIDEO_BITRATE).build()
            )
            .build()
        val transformer = Transformer.Builder(context)
            .setEncoderFactory(encoderFactory)
            .setVideoMimeType(MimeTypes.VIDEO_H264)
            .addListener(object : Transformer.Listener {
                override fun onCompleted(composition: Composition, exportResult: ExportResult) {
                    onProgress("")
                    if (output.isFile && output.length() > 0L) {
                        onResult(true, output.absolutePath)
                    } else {
                        output.delete()
                        onResult(false, "Pemampatan selesai tetapi fail video tidak dijana.")
                    }
                }

                override fun onError(
                    composition: Composition,
                    exportResult: ExportResult,
                    exportException: ExportException
                ) {
                    output.delete()
                    onProgress("")
                    onResult(false, "Gagal memampatkan video: ${exportException.message ?: "ralat eksport"}")
                }
            })
            .build()

        onProgress("Memampatkan video untuk had Story Telegram...")
        try {
            transformer.start(composition, output.absolutePath)
        } catch (error: Exception) {
            output.delete()
            onProgress("")
            onResult(false, "Tidak dapat memulakan pemampatan: ${error.message ?: "ralat"}")
        }
    }
}
