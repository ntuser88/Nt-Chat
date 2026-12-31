package com.ntuser.ntchat

import android.widget.Toast
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

@Composable
internal fun GroupInfoAddMembersDialogHost(
    visible: Boolean,
    chatId: Long,
    onDismiss: () -> Unit,
    onInviteViaLink: () -> Unit
) {
    if (!visible || chatId == 0L) return
    val context = LocalContext.current
    val contacts = TdLibEngine.contactsState.value
    val contactsLoading = TdLibEngine.contactsLoadingState.value
    val contactsError = TdLibEngine.contactsErrorState.value
    val groupInfo = TdLibEngine.groupInfoState.value?.takeIf { it.chatId == chatId }
    var busy by remember(chatId) { mutableStateOf(false) }

    LaunchedEffect(visible, chatId) {
        if (visible) {
            if (contacts.isEmpty() && !contactsLoading) TdLibEngine.loadContacts()
            if (groupInfo == null) TdLibEngine.loadGroupInfo(chatId)
        }
    }

    Dialog(
        onDismissRequest = { if (!busy) onDismiss() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        GroupAddMembersPage(
            contacts = contacts,
            existingMemberIds = groupInfo?.members.orEmpty().map { it.userId }.toSet(),
            loading = contactsLoading || groupInfo?.loading == true,
            error = contactsError,
            actionBusy = busy,
            onBack = onDismiss,
            onInviteViaLink = onInviteViaLink,
            onAddMembers = { ids ->
                if (!busy) {
                    busy = true
                    TdLibEngine.addGroupMembers(chatId, ids) { success, message ->
                        busy = false
                        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                        if (success) {
                            TdLibEngine.loadGroupInfo(chatId)
                            onDismiss()
                        }
                    }
                }
            }
        )
    }
}
