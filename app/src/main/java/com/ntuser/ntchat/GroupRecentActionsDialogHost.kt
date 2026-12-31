package com.ntuser.ntchat

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

@Composable
internal fun GroupRecentActionsDialogHost(
    visible: Boolean,
    chatId: Long,
    onDismiss: () -> Unit
) {
    if (!visible || chatId == 0L) return

    var actions by remember(chatId) { mutableStateOf<List<TelegramGroupActionRow>>(emptyList()) }
    var loading by remember(chatId) { mutableStateOf(true) }
    var error by remember(chatId) { mutableStateOf("") }
    var showSettings by remember(chatId) { mutableStateOf(false) }
    var showHelp by remember(chatId) { mutableStateOf(false) }

    LaunchedEffect(chatId) {
        loading = true
        error = ""
        TdLibEngine.loadGroupRecentActions(chatId) { rows, message ->
            actions = rows
            error = message.orEmpty()
            loading = false
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        GroupRecentActionsPage(
            actions = actions,
            loading = loading,
            error = error,
            onBack = onDismiss,
            onSettings = { showSettings = true },
            onHelp = { showHelp = true }
        )
    }

    if (showSettings) {
        AlertDialog(
            onDismissRequest = { showSettings = false },
            title = { Text("Recent Actions Settings") },
            text = { Text("Recent Actions displays service actions made by group members and administrators during the last 48 hours. Use the All actions view to see every available action.") },
            confirmButton = { TextButton(onClick = { showSettings = false }) { Text("OK") } }
        )
    }
    if (showHelp) {
        AlertDialog(
            onDismissRequest = { showHelp = false },
            title = { Text("Recent Actions") },
            text = { Text("This log is available for supergroups and channels when your Telegram account has administrator access.") },
            confirmButton = { TextButton(onClick = { showHelp = false }) { Text("OK") } }
        )
    }
}
