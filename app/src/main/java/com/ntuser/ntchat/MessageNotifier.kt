package com.ntuser.ntchat

import android.app.ActivityManager
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.RingtoneManager
import android.net.Uri
import android.os.Build

object MessageNotifier {
    private const val CHANNEL_ID = "ntchat_messages"

    fun show(
        context: Context,
        chatId: Long,
        messageId: Long,
        title: String,
        body: String,
        unreadCount: Int,
        isPrivate: Boolean
    ) {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (!manager.areNotificationsEnabled() || isAppForeground(context)) return

        val prefs = context.getSharedPreferences("ntchat_notifications", Context.MODE_PRIVATE)
        val badgesEnabled = prefs.getBoolean("badges_enabled", true)
        val soundKey = if (isPrivate) "sound_private" else "sound_groups"
        val soundUri = prefs.getString(soundKey, "") ?: ""
        val channelId = "ntchat_messages_" + (if (isPrivate) "private" else "groups") + "_" + soundUri.hashCode().toUInt().toString(16)
        createChannel(context, badgesEnabled, channelId, isPrivate, soundUri)

        val openIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            putExtra("open_chat_id", chatId)
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            (chatId xor messageId).toInt(),
            openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Notification.Builder(context, channelId)
        } else {
            @Suppress("DEPRECATION")
            Notification.Builder(context).setSound(resolveSound(soundUri))
        }
        val notification = builder
            .setSmallIcon(android.R.drawable.sym_action_chat)
            .setContentTitle(title)
            .setContentText(body)
            .setStyle(Notification.BigTextStyle().bigText(body))
            .setCategory(Notification.CATEGORY_MESSAGE)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .setNumber(if (badgesEnabled) unreadCount.coerceAtLeast(1) else 0)
            .build()
        try {
            manager.notify((chatId xor messageId).toInt(), notification)
        } catch (error: SecurityException) {
            android.util.Log.w("NTCHAT_NOTIFICATION", "Kebenaran notifikasi belum diberikan.", error)
        }
    }

    private fun resolveSound(soundUri: String): Uri? = when (soundUri) {
        "silent" -> null
        "" -> RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
        else -> Uri.parse(soundUri)
    }

    private fun createChannel(context: Context, badgesEnabled: Boolean, channelId: String, isPrivate: Boolean, soundUri: String) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                if (isPrivate) "Mesej peribadi NT-CHAT" else "Mesej kumpulan NT-CHAT",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Notifikasi mesej peribadi dan kumpulan NT-CHAT."
                setShowBadge(badgesEnabled)
                setSound(resolveSound(soundUri), AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_NOTIFICATION).build())
            }
            (context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager)
                .createNotificationChannel(channel)
        }
    }

    private fun isAppForeground(context: Context): Boolean {
        val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as? ActivityManager ?: return false
        val processName = context.applicationInfo.processName
        return activityManager.runningAppProcesses
            ?.firstOrNull { it.processName == processName }
            ?.importance == ActivityManager.RunningAppProcessInfo.IMPORTANCE_FOREGROUND
    }
}
