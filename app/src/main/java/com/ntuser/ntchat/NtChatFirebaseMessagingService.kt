package com.ntuser.ntchat

import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import org.json.JSONObject

class NtChatFirebaseMessagingService : FirebaseMessagingService() {
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        TdLibEngine.start(applicationContext)
        TdLibEngine.registerPushToken(token)
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        if (message.data.isEmpty()) return

        try {
            val payload = JSONObject(message.data as Map<*, *>)
            payload.put("google.sent_time", message.sentTime)
            message.notification?.sound?.let {
                payload.put("google.notification.sound", it)
            }
            TdLibEngine.processPushPayload(applicationContext, payload.toString())
        } catch (error: Throwable) {
            android.util.Log.e("NTCHAT_PUSH", "Gagal memproses payload FCM", error)
        }
    }
}
