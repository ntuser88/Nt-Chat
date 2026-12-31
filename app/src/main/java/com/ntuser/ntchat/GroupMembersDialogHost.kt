package com.ntuser.ntchat

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

@Composable
internal fun GroupMembersDialogHost(
    visible: Boolean,
    chatId: Long,
    onDismiss: () -> Unit
) {
    if (!visible || chatId == 0L) return
    val context = LocalContext.current
    val groupInfo = TdLibEngine.groupInfoState.value?.takeIf { it.chatId == chatId }
    var hideMembers by remember(chatId) { mutableStateOf(false) }
    var canHideMembers by remember(chatId) { mutableStateOf(false) }
    var hideLoading by remember(chatId) { mutableStateOf(true) }
    var pageError by remember(chatId) { mutableStateOf("") }
    var searchResults by remember(chatId) { mutableStateOf<List<RemovedGroupUser>>(emptyList()) }
    var searchMessage by remember(chatId) { mutableStateOf("") }
    var inviteLink by remember(chatId) { mutableStateOf("") }
    var actionBusy by remember(chatId) { mutableStateOf(false) }

    LaunchedEffect(visible, chatId) {
        if (visible) {
            TdLibEngine.loadGroupInfo(chatId)
            hideLoading = true
            TdLibEngine.loadGroupHiddenMembers(chatId) { enabled, canChange, supported, error ->
                hideMembers = enabled
                canHideMembers = canChange && supported
                pageError = error.orEmpty()
                hideLoading = false
            }
        }
    }

    fun searchMembers(query: String) {
        searchMessage = if (query.isBlank()) "Taip nama untuk mencari ahli." else "Searching..."
        if (query.isBlank()) {
            searchResults = emptyList()
            return
        }
        TdLibEngine.searchGroupMembersForRemoval(chatId, query) { rows, error ->
            searchResults = rows
            searchMessage = error ?: if (rows.isEmpty()) "Tiada ahli ditemui." else ""
        }
    }

    fun copyInvite() {
        if (inviteLink.isNotBlank()) {
            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText("Group invite link", inviteLink))
            Toast.makeText(context, "Pautan jemputan disalin.", Toast.LENGTH_SHORT).show()
        }
    }

    Dialog(onDismissRequest = { if (!actionBusy) onDismiss() },
        properties = DialogProperties(usePlatformDefaultWidth = false)) {
        GroupMembersPage(
            members = groupInfo?.members.orEmpty(),
            memberCount = groupInfo?.memberCount ?: 0,
            hideMembers = hideMembers,
            canHideMembers = canHideMembers,
            loading = groupInfo?.loading == true || hideLoading,
            error = pageError.ifBlank { groupInfo?.error.orEmpty() },
            searchResults = searchResults,
            searchMessage = searchMessage,
            inviteLink = inviteLink,
            actionBusy = actionBusy,
            onBack = onDismiss,
            onHideMembersChange = { enabled ->
                if (!actionBusy) {
                    actionBusy = true
                    val previous = hideMembers
                    hideMembers = enabled
                    TdLibEngine.setGroupHiddenMembers(chatId, enabled) { success, message ->
                        actionBusy = false
                        if (!success) hideMembers = previous
                        else TdLibEngine.loadGroupHiddenMembers(chatId) { value, canChange, supported, _ ->
                            hideMembers = value
                            canHideMembers = canChange && supported
                        }
                        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                    }
                }
            },
            onSearch = ::searchMembers,
            onAddMembers = { ids ->
                if (!actionBusy) {
                    actionBusy = true
                    TdLibEngine.addGroupMembers(chatId, ids) { success, message ->
                        actionBusy = false
                        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                        if (success) TdLibEngine.loadGroupInfo(chatId)
                    }
                }
            },
            onInviteLink = {
                inviteLink = ""
                TdLibEngine.exportGroupInviteLink(chatId) { success, value ->
                    if (success) inviteLink = value
                    else {
                        inviteLink = ""
                        Toast.makeText(context, value, Toast.LENGTH_LONG).show()
                    }
                }
            },
            onCopyInviteLink = ::copyInvite
        )
    }
}
