package com.ntuser.ntchat

import android.content.Context
import android.media.MediaMetadataRetriever
import androidx.media3.common.MediaItem
import androidx.media3.common.util.UnstableApi
import androidx.media3.common.MimeTypes
import androidx.media3.transformer.Composition
import androidx.media3.transformer.DefaultEncoderFactory
import androidx.media3.transformer.EncoderSettings
import androidx.media3.transformer.EditedMediaItem
import androidx.media3.transformer.EditedMediaItemSequence
import androidx.media3.transformer.ExportException
import androidx.media3.transformer.ExportResult
import androidx.media3.transformer.Transformer
import java.io.File

@UnstableApi
object StoryVideoComposer {
    fun composePhotoWithMusic(
        context: Context,
        photoPath: String,
        audioPath: String,
        onProgress: (String) -> Unit = {},
        onResult: (Boolean, String) -> Unit
    ) {
        val photo = File(photoPath)
        val audio = File(audioPath)
        if (!photo.isFile || photo.length() <= 0L || !audio.isFile || audio.length() <= 0L) {
            onResult(false, "Gambar atau fail muzik tidak ditemui.")
            return
        }

        val retriever = MediaMetadataRetriever()
        val durationMs = try {
            retriever.setDataSource(audio.absolutePath)
            retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull() ?: 0L
        } catch (error: Exception) {
            onResult(false, "Fail muzik tidak dapat dibaca: ${error.message ?: "ralat"}")
            return
        } finally {
            runCatching { retriever.release() }
        }
        if (durationMs !in 1000L..60000L) {
            onResult(false, "Pilih muzik berdurasi antara 1 hingga 60 saat.")
            return
        }

        val output = File(context.cacheDir, "ntchat_story_music_${System.currentTimeMillis()}.mp4")
        val imageItem = MediaItem.Builder()
            .setUri(photo.absolutePath)
            .setImageDurationMs(durationMs)
            .build()
        val audioItem = MediaItem.fromUri(audio.absolutePath)
        // Media3 1.5.1 creates track sequences through Builder(List<EditedMediaItem>).
        // The image sequence supplies the video track; the audio-only item supplies audio.
        val videoSequence = EditedMediaItemSequence.Builder(
            listOf(EditedMediaItem.Builder(imageItem).setFrameRate(30).build())
        ).build()
        val audioSequence = EditedMediaItemSequence.Builder(
            listOf(EditedMediaItem.Builder(audioItem).setRemoveVideo(true).build())
        ).build()
        val composition = Composition.Builder(videoSequence, audioSequence).build()
        // Tetapkan bitrate video supaya hasil gabungan foto + muzik kekal jauh di bawah had Story 30 MB.
        val encoderFactory = DefaultEncoderFactory.Builder(context)
            .setRequestedVideoEncoderSettings(EncoderSettings.Builder().setBitrate(1_000_000).build())
            .build()
        val transformer = Transformer.Builder(context)
            .setEncoderFactory(encoderFactory)
            .setVideoMimeType(MimeTypes.VIDEO_H264)
            .addListener(object : Transformer.Listener {
                override fun onCompleted(composition: Composition, exportResult: ExportResult) {
                    onProgress("")
                    if (output.exists() && output.length() > 0L) onResult(true, output.absolutePath)
                    else onResult(false, "Video Story tidak berjaya dijana.")
                }

                override fun onError(
                    composition: Composition,
                    exportResult: ExportResult,
                    exportException: ExportException
                ) {
                    output.delete()
                    onProgress("")
                    onResult(false, "Gagal menggabungkan gambar dan muzik: ${exportException.message ?: "ralat eksport"}")
                }
            })
            .build()
        onProgress("Menggabungkan gambar dan muzik serta memampatkan video...")
        try {
            transformer.start(composition, output.absolutePath)
        } catch (error: Exception) {
            output.delete()
            onProgress("")
            onResult(false, "Tidak dapat memulakan editor video: ${error.message ?: "ralat"}")
        }
    }
}
