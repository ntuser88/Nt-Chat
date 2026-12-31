package com.ntuser.ntchat

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

@Composable
internal fun GroupBoostStatisticsDialogHost(
    visible: Boolean,
    chatId: Long,
    onDismiss: () -> Unit
) {
    if (!visible || chatId == 0L) return

    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    var stats by remember(chatId) { mutableStateOf<TelegramGroupBoostStatistics?>(null) }
    var loading by remember(chatId) { mutableStateOf(true) }
    var error by remember(chatId) { mutableStateOf("") }
    var showFeatures by remember(chatId) { mutableStateOf(false) }

    LaunchedEffect(chatId) {
        loading = true
        error = ""
        TdLibEngine.loadGroupBoostStatistics(chatId) { result, message ->
            stats = result
            error = message.orEmpty()
            loading = false
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        GroupBoostStatisticsPage(
            stats = stats,
            loading = loading,
            error = error,
            onBack = onDismiss,
            onBoost = {
                val link = stats?.boostUrl.orEmpty()
                if (link.isNotBlank()) {
                    try {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(link)))
                    } catch (_: Exception) {
                        Toast.makeText(context, "Pautan Boost tidak dapat dibuka.", Toast.LENGTH_SHORT).show()
                    }
                }
            },
            onGiveaway = {
                Toast.makeText(context, "Pengurusan Giveaway Premium akan dibuka di sini.", Toast.LENGTH_SHORT).show()
            },
            onFeatures = { showFeatures = true },
            onCopy = {
                val link = stats?.boostUrl.orEmpty()
                if (link.isNotBlank()) {
                    clipboard.setText(AnnotatedString(link))
                    Toast.makeText(context, "Pautan Boost disalin.", Toast.LENGTH_SHORT).show()
                }
            },
            onShare = {
                val link = stats?.boostUrl.orEmpty()
                if (link.isNotBlank()) {
                    val send = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, link)
                    }
                    context.startActivity(Intent.createChooser(send, "Share boost link"))
                }
            }
        )
    }

    if (showFeatures) {
        AlertDialog(
            onDismissRequest = { showFeatures = false },
            title = { Text("Group Boost Features") },
            text = { Text("Boost levels unlock exclusive features for your group. The available features depend on the current level.") },
            confirmButton = { TextButton(onClick = { showFeatures = false }) { Text("OK") } }
        )
    }
}
