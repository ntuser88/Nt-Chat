package com.ntuser.ntchat

import android.widget.Toast
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

@Composable
internal fun GroupReactionsDialogHost(
    visible: Boolean,
    chatId: Long,
    onDismiss: () -> Unit
) {
    if (!visible || chatId == 0L) return

    val context = LocalContext.current
    var selectedMode by remember(chatId) { mutableStateOf("All reactions") }
    var selectedEmojis by remember(chatId) { mutableStateOf<List<String>>(emptyList()) }
    var busy by remember(chatId) { mutableStateOf(true) }

    LaunchedEffect(chatId) {
        busy = true
        TdLibEngine.loadChatAvailableReactions(chatId) { mode, emojis ->
            selectedMode = mode
            selectedEmojis = emojis
            busy = false
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        GroupReactionsPage(
            selectedMode = selectedMode,
            selectedEmojis = selectedEmojis,
            busy = busy,
            onBack = onDismiss,
            onApply = { mode, emojis ->
                if (!busy) {
                    busy = true
                    TdLibEngine.setChatAvailableReactions(chatId, mode, emojis) { success, message ->
                        busy = false
                        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                        if (success) {
                            selectedMode = mode
                            selectedEmojis = emojis
                        }
                    }
                }
            }
        )
    }
}
