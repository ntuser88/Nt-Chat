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
    onDismiss: () -> Unit,
    onOpenInviteLinks: () -> Unit
) {
    if (!visible || chatId == 0L) return
    val context = LocalContext.current
    val groupInfo = TdLibEngine.groupInfoState.value?.takeIf { it.chatId == chatId }
    var hideMembers by remember(chatId) { mutableStateOf(false) }
    var canHideMembers by remember(chatId) { mutableStateOf(false) }
    var canAddMembers by remember(chatId) { mutableStateOf(false) }
    var hideLoading by remember(chatId) { mutableStateOf(true) }
    var pageError by remember(chatId) { mutableStateOf("") }
    var searchResults by remember(chatId) { mutableStateOf<List<RemovedGroupUser>>(emptyList()) }
    var searchMessage by remember(chatId) { mutableStateOf("") }
    var actionBusy by remember(chatId) { mutableStateOf(false) }
    var showAddMembers by remember(chatId) { mutableStateOf(false) }
    val contacts = TdLibEngine.contactsState.value
    val contactsLoading = TdLibEngine.contactsLoadingState.value
    val contactsError = TdLibEngine.contactsErrorState.value

    LaunchedEffect(visible, chatId) {
        if (visible) {
            TdLibEngine.loadGroupInfo(chatId)
            canAddMembers = false
            TdLibEngine.checkCanAddGroupMembers(chatId) { allowed -> canAddMembers = allowed }
            if (TdLibEngine.contactsState.value.isEmpty() && !TdLibEngine.contactsLoadingState.value) TdLibEngine.loadContacts()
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

    Dialog(onDismissRequest = { if (!actionBusy) onDismiss() },
        properties = DialogProperties(usePlatformDefaultWidth = false)) {
        if (showAddMembers) {
            GroupAddMembersPage(
                contacts = contacts,
                existingMemberIds = groupInfo?.members.orEmpty().map { it.userId }.toSet(),
                loading = contactsLoading,
                error = contactsError,
                actionBusy = actionBusy,
                onBack = { showAddMembers = false },
                onInviteViaLink = onOpenInviteLinks,
                onAddMembers = { ids ->
                    if (!actionBusy) {
                        actionBusy = true
                        TdLibEngine.addGroupMembers(chatId, ids) { success, message ->
                            actionBusy = false
                            Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                            if (success) {
                                TdLibEngine.loadGroupInfo(chatId)
                                showAddMembers = false
                            }
                        }
                    }
                }
            )
        } else {
            GroupMembersPage(
                members = groupInfo?.members.orEmpty(),
                memberCount = groupInfo?.memberCount ?: 0,
                hideMembers = hideMembers,
                canHideMembers = canHideMembers,
                canAddMembers = canAddMembers,
                loading = groupInfo?.loading == true || hideLoading,
                error = pageError.ifBlank { groupInfo?.error.orEmpty() },
                searchResults = searchResults,
                searchMessage = searchMessage,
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
                onOpenAddMembers = {
                    showAddMembers = true
                    if (TdLibEngine.contactsState.value.isEmpty() && !TdLibEngine.contactsLoadingState.value) TdLibEngine.loadContacts()
                },
                onOpenInviteLinks = onOpenInviteLinks
            )
        }
    }
}
