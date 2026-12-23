package com.ntuser.ntchat

import android.app.ActivityManager
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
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
        createChannel(context, badgesEnabled)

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
            Notification.Builder(context, CHANNEL_ID)
        } else {
            @Suppress("DEPRECATION")
            Notification.Builder(context)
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

    private fun createChannel(context: Context, badgesEnabled: Boolean) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Mesej NT-CHAT",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Notifikasi mesej peribadi dan kumpulan NT-CHAT."
                setShowBadge(badgesEnabled)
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
