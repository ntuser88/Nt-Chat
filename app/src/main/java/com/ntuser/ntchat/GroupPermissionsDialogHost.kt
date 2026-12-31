package com.ntuser.ntchat

import android.widget.Toast
import androidx.compose.runtime.*
import androidx.compose.foundation.background
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.unit.dp

@Composable
internal fun GroupPermissionsDialogHost(
    visible: Boolean,
    chatId: Long,
    onDismiss: () -> Unit
) {
    if (!visible || chatId == 0L) return

    val context = LocalContext.current
    var settings by remember(chatId) { mutableStateOf<GroupPermissionSettings?>(null) }
    var removedCount by remember(chatId) { mutableIntStateOf(0) }
    var loading by remember(chatId) { mutableStateOf(true) }
    var busy by remember(chatId) { mutableStateOf(false) }
    var showRemovedUsers by remember(chatId) { mutableStateOf(false) }
    var loadError by remember(chatId) { mutableStateOf<String?>(null) }

    LaunchedEffect(chatId) {
        loading = true
        TdLibEngine.loadGroupPermissions(chatId) { result, error ->
            settings = result
            loadError = error
            loading = false
        }
        TdLibEngine.loadRemovedGroupUsers(chatId) { users, _ ->
            removedCount = users.size
        }
    }

    fun refreshRemovedCount() {
        TdLibEngine.loadRemovedGroupUsers(chatId) { users, _ -> removedCount = users.size }
    }

    Dialog(
        onDismissRequest = { if (!busy) onDismiss() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        when {
            showRemovedUsers -> RemovedUsersPage(chatId = chatId, onBack = {
                showRemovedUsers = false
                refreshRemovedCount()
            })
            loading -> androidx.compose.foundation.layout.Box(
                modifier = androidx.compose.ui.Modifier.fillMaxSize().background(androidx.compose.ui.graphics.Color(0xFF101114)),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                androidx.compose.material3.CircularProgressIndicator(color = androidx.compose.ui.graphics.Color(0xFFC3A4FF))
            }
            settings == null -> androidx.compose.foundation.layout.Column(
                modifier = androidx.compose.ui.Modifier.fillMaxSize().background(androidx.compose.ui.graphics.Color(0xFF101114))
                    .padding(24.dp),
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
            ) {
                androidx.compose.material3.Text(loadError ?: "Permissions tidak dapat dimuatkan.", color = androidx.compose.ui.graphics.Color.White)
                androidx.compose.material3.TextButton(onClick = onDismiss) { androidx.compose.material3.Text("Close") }
            }
            else -> GroupPermissionsPage(
                settings = settings!!,
                removedCount = removedCount,
                busy = busy,
                onBack = onDismiss,
                onRemovedUsers = { showRemovedUsers = true },
                onSettingsChange = { settings = it },
                onSave = { updated ->
                    if (!busy) {
                        busy = true
                        TdLibEngine.saveGroupPermissions(chatId, updated) { success, message ->
                            busy = false
                            Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                            if (success) {
                                settings = updated
                                onDismiss()
                            }
                        }
                    }
                }
            )
        }
    }
}
