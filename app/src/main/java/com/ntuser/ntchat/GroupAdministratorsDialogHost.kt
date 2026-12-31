package com.ntuser.ntchat

import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

@Composable
internal fun GroupAdministratorsDialogHost(
    visible: Boolean,
    chatId: Long,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val groupInfo = TdLibEngine.groupInfoState.value?.takeIf { it.chatId == chatId }
    var antiSpamEnabled by remember(chatId) { mutableStateOf(false) }
    var antiSpamCanChange by remember(chatId) { mutableStateOf(false) }
    var antiSpamLoading by remember(chatId) { mutableStateOf(true) }
    var pageError by remember(chatId) { mutableStateOf("") }
    var searchResults by remember(chatId) { mutableStateOf<List<RemovedGroupUser>>(emptyList()) }
    var searchMessage by remember(chatId) { mutableStateOf("") }
    var actionBusy by remember(chatId) { mutableStateOf(false) }

    LaunchedEffect(visible, chatId) {
        if (visible) {
            TdLibEngine.loadGroupInfo(chatId)
            antiSpamLoading = true
            TdLibEngine.loadGroupAggressiveAntiSpam(chatId) { enabled, canChange, supported, error ->
                antiSpamEnabled = enabled
                antiSpamCanChange = canChange && supported
                pageError = error.orEmpty()
                antiSpamLoading = false
            }
        }
    }
    val admins = groupInfo?.members.orEmpty().filter { it.isOwner || it.isAdmin }.sortedWith(compareByDescending<TelegramContactRow> { it.isOwner }.thenBy { it.name.lowercase() })

    if (visible) Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        GroupAdministratorsPage(
            admins = admins,
            antiSpamEnabled = antiSpamEnabled,
            antiSpamCanChange = antiSpamCanChange,
            loading = groupInfo?.loading == true || antiSpamLoading,
            error = pageError.ifBlank { groupInfo?.error.orEmpty() },
            searchResults = searchResults,
            searchMessage = searchMessage,
            actionBusy = actionBusy,
            onBack = onDismiss,
            onAntiSpamChange = { enabled ->
                if (!actionBusy) {
                    actionBusy = true
                    val previous = antiSpamEnabled
                    antiSpamEnabled = enabled
                    TdLibEngine.setGroupAggressiveAntiSpam(chatId, enabled) { success, message ->
                        actionBusy = false
                        if (!success) antiSpamEnabled = previous
                        android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_LONG).show()
                    }
                }
            },
            onSearch = { query ->
                searchMessage = "Searching..."
                TdLibEngine.searchGroupMembersForRemoval(chatId, query) { rows, error ->
                    searchResults = rows.filterNot { candidate -> admins.any { it.userId == candidate.userId } }
                    searchMessage = error.orEmpty().ifBlank { if (searchResults.isEmpty()) "No members found." else "" }
                }
            },
            onAddAdmin = { userId ->
                if (!actionBusy) {
                    actionBusy = true
                    TdLibEngine.setGroupMemberAdmin(chatId, userId, true) { success, message ->
                        actionBusy = false
                        android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_LONG).show()
                        if (success) TdLibEngine.loadGroupInfo(chatId)
                    }
                }
            },
            onDemoteAdmin = { userId ->
                if (!actionBusy) {
                    actionBusy = true
                    TdLibEngine.setGroupMemberAdmin(chatId, userId, false) { success, message ->
                        actionBusy = false
                        android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_LONG).show()
                        if (success) TdLibEngine.loadGroupInfo(chatId)
                    }
                }
            }
        )
    }
}
