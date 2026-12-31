package com.ntuser.ntchat

import android.content.ClipData
import android.content.Intent
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

@Composable
internal fun GroupTypeDialogHost(
    visible: Boolean,
    chatId: Long,
    isPublic: Boolean,
    username: String,
    inviteLinks: List<TelegramInviteLinkRow>,
    approveNewMembers: Boolean,
    protectContent: Boolean,
    busy: Boolean,
    onBusyChange: (Boolean) -> Unit,
    onPublicChange: (Boolean) -> Unit,
    onUsernameChange: (String) -> Unit,
    onApproveChange: (Boolean) -> Unit,
    onProtectChange: (Boolean) -> Unit,
    onClose: () -> Unit,
    onOpenInviteLinks: () -> Unit,
    onRevokeInviteLink: (TelegramInviteLinkRow?) -> Unit
) {
    if (!visible || chatId == 0L) return
    val context = LocalContext.current
    val inviteLink = inviteLinks.firstOrNull { it.isPrimary }?.inviteLink
        ?: inviteLinks.firstOrNull()?.inviteLink.orEmpty()

    Dialog(
        onDismissRequest = { if (!busy) onClose() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        GroupTypePage(
            isPublic = isPublic,
            username = username,
            inviteLink = inviteLink,
            approveNewMembers = approveNewMembers,
            restrictSavingContent = protectContent,
            busy = busy,
            onBack = { if (!busy) onClose() },
            onSaveType = { makePublic, publicName ->
                if (!busy) {
                    onBusyChange(true)
                    TdLibEngine.setGroupPublicUsername(chatId, makePublic, publicName) { success, message ->
                        onBusyChange(false)
                        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                        if (success) {
                            onPublicChange(makePublic)
                            onUsernameChange(if (makePublic) publicName.removePrefix("@") else "")
                            onClose()
                            TdLibEngine.loadGroupInfo(chatId)
                            TdLibEngine.loadGroupInviteLinks(chatId)
                        }
                    }
                }
            },
            onManageInviteLinks = {
                if (!busy) {
                    onOpenInviteLinks()
                    TdLibEngine.loadGroupInviteLinks(chatId)
                }
            },
            onApproveChange = { enabled ->
                if (!busy) {
                    val previous = approveNewMembers
                    onApproveChange(enabled)
                    onBusyChange(true)
                    TdLibEngine.setGroupJoinApproval(chatId, enabled) { success, message ->
                        onBusyChange(false)
                        if (!success) onApproveChange(previous)
                        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                    }
                }
            },
            onProtectionChange = { enabled ->
                if (!busy) {
                    val previous = protectContent
                    onProtectChange(enabled)
                    onBusyChange(true)
                    TdLibEngine.setGroupContentProtection(chatId, enabled) { success, message ->
                        onBusyChange(false)
                        if (!success) onProtectChange(previous)
                        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                    }
                }
            },
            onCopyInviteLink = {
                if (inviteLink.isNotBlank()) {
                    val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
                    clipboard.setPrimaryClip(ClipData.newPlainText("Invite link", inviteLink))
                    Toast.makeText(context, "Invite link copied.", Toast.LENGTH_SHORT).show()
                }
            },
            onShareInviteLink = {
                if (inviteLink.isNotBlank()) {
                    val share = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, inviteLink)
                    }
                    context.startActivity(Intent.createChooser(share, "Share invite link"))
                }
            },
            onRevokeInviteLink = {
                if (!busy) onRevokeInviteLink(inviteLinks.firstOrNull { it.isPrimary } ?: inviteLinks.firstOrNull())
            },
            onShareQrCode = { bitmap ->
                runCatching {
                    val qrFile = java.io.File.createTempFile("ntchat_group_invite_qr_", ".png", context.cacheDir)
                    java.io.FileOutputStream(qrFile).use { output ->
                        bitmap.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, output)
                    }
                    val qrUri = androidx.core.content.FileProvider.getUriForFile(
                        context, context.packageName + ".fileprovider", qrFile
                    )
                    val share = Intent(Intent.ACTION_SEND).apply {
                        type = "image/png"
                        putExtra(Intent.EXTRA_STREAM, qrUri)
                        clipData = ClipData.newUri(context.contentResolver, "Group invite QR code", qrUri)
                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    }
                    context.startActivity(Intent.createChooser(share, "Share QR Code"))
                }.onFailure { error ->
                    Toast.makeText(context, "Gagal berkongsi QR Code: " + (error.message ?: "ralat"), Toast.LENGTH_LONG).show()
                }
            }
        )
    }
}
