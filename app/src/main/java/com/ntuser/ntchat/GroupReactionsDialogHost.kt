package com.ntuser.ntchat

import android.widget.Toast
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.runtime.Composable

@Composable
internal fun GroupReactionsDialogHost(
    visible: Boolean,
    chatId: Long,
    selectedMode: String,
    selectedEmojis: List<String>,
    busy: Boolean,
    onDismiss: () -> Unit,
    onBack: () -> Unit,
    onModeChanged: (String) -> Unit,
    onBusyChanged: (Boolean) -> Unit,
    onSaved: (String, List<String>) -> Unit,
    onMessage: (String) -> Unit
) {
    if (!visible || chatId == 0L) return

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        GroupReactionsPage(
            selectedMode = selectedMode,
            selectedEmojis = selectedEmojis,
            busy = busy,
            onBack = onBack,
            onApply = { mode, emojis ->
                if (!busy) {
                    onBusyChanged(true)
                    TdLibEngine.setChatAvailableReactions(chatId, mode, emojis) { success, message ->
                        onBusyChanged(false)
                        onMessage(message)
                        if (success) onSaved(mode, emojis)
                    }
                }
            }
        )
    }
}
