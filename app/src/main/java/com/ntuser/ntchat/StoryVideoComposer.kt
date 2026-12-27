package com.ntuser.ntchat

import android.content.Context
import android.media.MediaMetadataRetriever
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Color
import android.graphics.Typeface
import androidx.media3.common.MediaItem
import androidx.media3.common.util.UnstableApi
import androidx.media3.common.MimeTypes
import androidx.media3.transformer.Composition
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
        overlayText: String = "",
        captionText: String = "",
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
        val renderedPhoto = File(context.cacheDir, "ntchat_story_frame_${System.currentTimeMillis()}.jpg")
        try {
            val bitmap = BitmapFactory.decodeFile(photo.absolutePath)
                ?: throw IllegalStateException("Gambar asal tidak dapat dibaca.")
            val mutable = bitmap.copy(Bitmap.Config.ARGB_8888, true)
            bitmap.recycle()
            val canvas = Canvas(mutable)
            val maxWidth = (mutable.width * 0.84f).toInt().coerceAtLeast(1)
            fun drawBlock(value: String, yFraction: Float, textSize: Float, bold: Boolean) {
                val trimmed = value.trim()
                if (trimmed.isBlank()) return
                val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = Color.WHITE
                    this.textSize = textSize
                    typeface = if (bold) Typeface.create("sans-serif", Typeface.BOLD) else Typeface.create("sans-serif", Typeface.NORMAL)
                    textAlign = Paint.Align.CENTER
                    setShadowLayer(textSize * 0.22f, 0f, textSize * 0.08f, Color.BLACK)
                }
                val lines = mutableListOf<String>()
                var line = ""
                for (word in trimmed.split(Regex("\\s+"))) {
                    val candidate = if (line.isEmpty()) word else "$line $word"
                    if (paint.measureText(candidate) > maxWidth && line.isNotEmpty()) {
                        lines.add(line)
                        line = word
                    } else line = candidate
                }
                if (line.isNotEmpty()) lines.add(line)
                val lineHeight = textSize * 1.25f
                var y = mutable.height * yFraction - lines.size * lineHeight / 2f
                val background = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.argb(118, 0, 0, 0) }
                for (text in lines) {
                    val half = paint.measureText(text) / 2f
                    canvas.drawRoundRect(mutable.width / 2f - half - textSize * 0.35f, y - lineHeight * 0.82f,
                        mutable.width / 2f + half + textSize * 0.35f, y + lineHeight * 0.18f,
                        textSize * 0.22f, textSize * 0.22f, background)
                    canvas.drawText(text, mutable.width / 2f, y, paint)
                    y += lineHeight
                }
            }
            val baseSize = (mutable.width * 0.065f).coerceIn(28f, 76f)
            drawBlock(overlayText, 0.43f, baseSize, true)
            drawBlock(captionText, 0.82f, (baseSize * 0.62f).coerceAtLeast(22f), false)
            renderedPhoto.outputStream().use { mutable.compress(Bitmap.CompressFormat.JPEG, 94, it) }
            mutable.recycle()
        } catch (error: Exception) {
            renderedPhoto.delete()
            onResult(false, "Tidak dapat memasukkan teks/caption ke video: ${error.message ?: "ralat"}")
            return
        }
        val imageItem = MediaItem.Builder()
            .setUri(renderedPhoto.absolutePath)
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
        val transformer = Transformer.Builder(context)
            .setVideoMimeType(MimeTypes.VIDEO_H264)
            .addListener(object : Transformer.Listener {
                override fun onCompleted(composition: Composition, exportResult: ExportResult) {
                    onProgress("")
                    renderedPhoto.delete()
                    if (output.exists() && output.length() > 0L) onResult(true, output.absolutePath)
                    else onResult(false, "Video Story tidak berjaya dijana.")
                }

                override fun onError(
                    composition: Composition,
                    exportResult: ExportResult,
                    exportException: ExportException
                ) {
                    output.delete()
                    renderedPhoto.delete()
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
            renderedPhoto.delete()
            onProgress("")
            onResult(false, "Tidak dapat memulakan editor video: ${error.message ?: "ralat"}")
        }
    }
}
