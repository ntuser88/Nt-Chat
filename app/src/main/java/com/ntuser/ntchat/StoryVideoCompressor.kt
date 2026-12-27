package com.ntuser.ntchat

import android.content.Context
import androidx.media3.common.MediaItem
import androidx.media3.common.MimeTypes
import androidx.media3.common.util.UnstableApi
import androidx.media3.transformer.Composition
import androidx.media3.transformer.DefaultEncoderFactory
import androidx.media3.transformer.EditedMediaItem
import androidx.media3.transformer.EditedMediaItemSequence
import androidx.media3.transformer.ExportException
import androidx.media3.transformer.ExportResult
import androidx.media3.transformer.Transformer
import androidx.media3.transformer.VideoEncoderSettings
import java.io.File

@UnstableApi
object StoryVideoCompressor {
    // Telegram Story accepts at most 30 MiB. Aim for 28 MiB to leave a safety margin.
    private const val MAX_OUTPUT_BYTES = 28L * 1024L * 1024L
    private val BITRATE_STEPS = intArrayOf(1_200_000, 800_000, 550_000, 350_000)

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

        val sequence = EditedMediaItemSequence.Builder(
            listOf(EditedMediaItem.Builder(MediaItem.fromUri(input.absolutePath)).build())
        ).build()
        val composition = Composition.Builder(sequence).build()

        fun runPass(index: Int) {
            if (index >= BITRATE_STEPS.size) {
                onProgress("")
                onResult(false, "Video masih melebihi 28 MB selepas beberapa tahap compress. Cuba video yang lebih pendek.")
                return
            }

            val bitrate = BITRATE_STEPS[index]
            val output = File(context.cacheDir, "ntchat_story_compressed_" + System.currentTimeMillis() + "_" + index + ".mp4")
            val encoderFactory = DefaultEncoderFactory.Builder(context)
                .setRequestedVideoEncoderSettings(
                    VideoEncoderSettings.Builder().setBitrate(bitrate).build()
                )
                .build()

            val transformer = Transformer.Builder(context)
                .setVideoMimeType(MimeTypes.VIDEO_H264)
                .setEncoderFactory(encoderFactory)
                .addListener(object : Transformer.Listener {
                    override fun onCompleted(composition: Composition, exportResult: ExportResult) {
                        val size = if (output.isFile) output.length() else 0L
                        if (size in 1L..MAX_OUTPUT_BYTES) {
                            onProgress("")
                            onResult(true, output.absolutePath)
                        } else {
                            output.delete()
                            onProgress("Video masih besar. Cuba compress tahap " + (index + 2) + "/" + BITRATE_STEPS.size + "...")
                            runPass(index + 1)
                        }
                    }

                    override fun onError(
                        composition: Composition,
                        exportResult: ExportResult,
                        exportException: ExportException
                    ) {
                        output.delete()
                        if (index + 1 < BITRATE_STEPS.size) {
                            onProgress("Tetapan compress tidak sesuai. Cuba tahap seterusnya...")
                            runPass(index + 1)
                        } else {
                            onProgress("")
                            onResult(false, "Gagal memampatkan video: " + (exportException.message ?: "ralat eksport"))
                        }
                    }
                })
                .build()

            onProgress("Compress video tahap " + (index + 1) + "/" + BITRATE_STEPS.size + " pada " + (bitrate / 1000) + " kbps...")
            try {
                transformer.start(composition, output.absolutePath)
            } catch (error: Exception) {
                output.delete()
                if (index + 1 < BITRATE_STEPS.size) {
                    runPass(index + 1)
                } else {
                    onProgress("")
                    onResult(false, "Tidak dapat memulakan pemampatan: " + (error.message ?: "ralat eksport"))
                }
            }
        }

        runPass(0)
    }
}
