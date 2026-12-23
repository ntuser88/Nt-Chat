package com.ntuser.ntchat

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.RingtoneManager
import android.net.Uri
import android.os.Build

object IncomingCallNotifier {
    private const val CHANNEL_ID = "ntchat_incoming_calls"
    private const val NOTIFICATION_ID = 4201
    const val ACTION_ANSWER = "com.ntuser.ntchat.ACTION_ANSWER_CALL"
    const val ACTION_SHOW = "com.ntuser.ntchat.ACTION_SHOW_INCOMING_CALL"
    const val ACTION_DECLINE = "com.ntuser.ntchat.ACTION_DECLINE_CALL"

    fun show(context: Context, callId: Int, caller: String, isVideo: Boolean) {
        val notificationPrefs = context.getSharedPreferences("ntchat_notifications", Context.MODE_PRIVATE)
        if (!notificationPrefs.getBoolean("calls_enabled", true)) {
            cancel(context)
            return
        }
        val soundUri = notificationPrefs.getString("sound_calls", "") ?: ""
        val channelId = "ntchat_incoming_calls_" + soundUri.hashCode().toUInt().toString(16)
        createChannel(context, channelId, soundUri)
        val openIntent = Intent(context, MainActivity::class.java).apply {
            action = ACTION_SHOW
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                Intent.FLAG_ACTIVITY_CLEAR_TOP or
                Intent.FLAG_ACTIVITY_SINGLE_TOP
            putExtra("call_id", callId)
        }
        val contentPending = PendingIntent.getActivity(
            context, 4201, openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        // Jawab dari notifikasi mesti membuka Activity dahulu supaya TDLib,
        // paparan panggilan dan kebenaran mikrofon tersedia sebelum menerima panggilan.
        val answerIntent = Intent(context, MainActivity::class.java).apply {
            action = ACTION_ANSWER
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                Intent.FLAG_ACTIVITY_CLEAR_TOP or
                Intent.FLAG_ACTIVITY_SINGLE_TOP
            putExtra("call_id", callId)
        }
        val declineIntent = Intent(context, IncomingCallActionReceiver::class.java).apply {
            action = ACTION_DECLINE
            putExtra("call_id", callId)
        }
        val answerPending = PendingIntent.getActivity(
            context, 4202, answerIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val declinePending = PendingIntent.getBroadcast(
            context, 4203, declineIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Notification.Builder(context, channelId)
        } else {
            @Suppress("DEPRECATION")
            Notification.Builder(context).setSound(resolveSound(soundUri))
        }
        val notification = builder
            .setSmallIcon(android.R.drawable.stat_sys_phone_call)
            .setContentTitle(if (isVideo) "Panggilan video masuk" else "Panggilan suara masuk")
            .setContentText(caller)
            .setCategory(Notification.CATEGORY_CALL)
            .setPriority(Notification.PRIORITY_MAX)
            .setVisibility(Notification.VISIBILITY_PUBLIC)
            .setOngoing(true)
            .setAutoCancel(false)
            .setOnlyAlertOnce(true)
            .setContentIntent(contentPending)
            // Hidupkan skrin dan paparkan UI panggilan apabila telefon terkunci.
            .setFullScreenIntent(contentPending, true)
            .addAction(android.R.drawable.sym_action_call, "Jawab", answerPending)
            .addAction(android.R.drawable.ic_menu_close_clear_cancel, "Tolak", declinePending)
            .build()
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.notify(NOTIFICATION_ID, notification)
    }

    fun cancel(context: Context?) {
        if (context == null) return
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.cancel(NOTIFICATION_ID)
    }

    private fun resolveSound(soundUri: String): Uri? = when (soundUri) {
        "silent" -> null
        "" -> RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
        else -> Uri.parse(soundUri)
    }

    private fun createChannel(context: Context, channelId: String, soundUri: String) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Panggilan masuk",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notifikasi panggilan suara dan video NT-CHAT."
                lockscreenVisibility = Notification.VISIBILITY_PUBLIC
                setSound(resolveSound(soundUri), AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_NOTIFICATION_RINGTONE).build())
            }
            (context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager)
                .createNotificationChannel(channel)
        }
    }
}

class IncomingCallActionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        when (intent?.action) {
            // Jawab kini menggunakan PendingIntent Activity supaya UI dibuka dahulu.
            // Receiver ini hanya mengendalikan tindakan Tolak.
            IncomingCallNotifier.ACTION_DECLINE -> TdLibEngine.declineVoiceCall()
        }
        IncomingCallNotifier.cancel(context)
    }
}
