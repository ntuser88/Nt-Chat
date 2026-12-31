@file:OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
package com.ntuser.ntchat

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

@Composable
internal fun GroupInfoDialogHost(
    visible: Boolean,
    chatId: Long,
    chatTitle: String,
    groupInfo: TelegramGroupInfo?,
    animationMode: String,
    themePanelAlt: Color,
    themeOutline: Color,
    groupInviteLink: String,
    groupInviteLinks: List<TelegramInviteLinkRow>,
    groupInviteLinksError: String,
    inviteLinkMessage: String,
    inviteLinkBusy: Boolean,
    revokeInviteMessage: String,
    renameDraft: String,
    renameMessage: String,
    renameBusy: Boolean,
    onDismiss: () -> Unit,
    onLoadMoreMembers: () -> Unit,
    onAddMembers: () -> Unit,
    onAdminMember: (TelegramContactRow) -> Unit,
    onRemoveMember: (TelegramContactRow) -> Unit,
    onCopyInviteLink: () -> Unit,
    onShareInviteLink: () -> Unit,
    onCreateInviteLink: () -> Unit,
    onCopySpecificInviteLink: (String) -> Unit,
    onRevokeInviteLink: (TelegramInviteLinkRow) -> Unit,
    onRefreshInviteLinks: () -> Unit,
    onRenameDraftChange: (String) -> Unit,
    onRename: () -> Unit
) {
    if (!visible || chatId == 0L) return
    AlertDialog(
        onDismissRequest = { if (!renameBusy) onDismiss() },
        title = { Text("Group Info", color = ThemeText) },
        text = {
            Column(Modifier.heightIn(max = 480.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(groupInfo?.title ?: chatTitle, color = ThemeText, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                if (groupInfo?.description?.isNotBlank() == true) Text(groupInfo.description, color = MutedText, fontSize = 13.sp)
                if (groupInfo?.loading == true) CircularProgressIndicator(color = AccentColor)
                else {
                    Text("Ahli: ${groupInfo?.memberCount ?: 0}", color = AccentColor, fontWeight = FontWeight.SemiBold)
                    if (groupInfo?.members?.isNotEmpty() == true) {
                        Text("Senarai ahli", color = ThemeText, fontWeight = FontWeight.SemiBold)
                        val memberAnimationDuration = when (animationMode) {
                            "off" -> 0
                            "subtle" -> 160
                            "dynamic" -> 320
                            else -> 220
                        }
                        LazyColumn(Modifier.heightIn(max = 190.dp)) {
                            items(groupInfo.members, key = { it.userId }) { member ->
                                androidx.compose.animation.AnimatedVisibility(
                                    visible = true,
                                    enter = androidx.compose.animation.fadeIn(animationSpec = tween(memberAnimationDuration)) +
                                        androidx.compose.animation.slideInVertically(initialOffsetY = { it / 5 }, animationSpec = tween(memberAnimationDuration)) +
                                        androidx.compose.animation.expandVertically(animationSpec = tween(memberAnimationDuration)),
                                    exit = androidx.compose.animation.fadeOut(animationSpec = tween(memberAnimationDuration)) +
                                        androidx.compose.animation.shrinkVertically(animationSpec = tween(memberAnimationDuration))
                                ) {
                                    Row(
                                        Modifier.fillMaxWidth().animateItemPlacement(animationSpec = tween(memberAnimationDuration))
                                            .animateContentSize(animationSpec = tween(memberAnimationDuration)).padding(vertical = 3.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(Modifier.weight(1f)) {
                                            Text(member.name, color = Color(0xFFE3EAF4), fontSize = 13.sp)
                                            if (member.isOwner) Text("Pemilik", color = AccentColor, fontSize = 10.sp)
                                            else if (member.isAdmin) Text("Admin", color = AccentColor, fontSize = 10.sp)
                                        }
                                        if (!member.isOwner && (!member.isAdmin || member.canBeEdited)) {
                                            TextButton(onClick = { onAdminMember(member) }) {
                                                Text(if (member.isAdmin) "Tarik admin" else "Jadikan admin", color = if (member.isAdmin) Color(0xFFFFC36B) else AccentColor, fontSize = 11.sp)
                                            }
                                        }
                                        if (!member.isOwner) TextButton(onClick = { onRemoveMember(member) }) {
                                            Text("Buang", color = Color(0xFFFF8A80), fontSize = 12.sp)
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (groupInfo != null && groupInfo.members.size < groupInfo.memberCount &&
                        TdLibEngine.canLoadMoreGroupMembers(chatId) && groupInfo.error.isBlank()) {
                        TextButton(enabled = !groupInfo.loading, onClick = onLoadMoreMembers) {
                            Text(if (groupInfo.loading) "Memuatkan..." else "Muat lagi ahli (${groupInfo.members.size}/${groupInfo.memberCount})", color = AccentColor)
                        }
                    }
                    if (!groupInfo?.error.isNullOrBlank()) Text(groupInfo!!.error, color = MutedText, fontSize = 11.sp)
                }
                HorizontalDivider(color = PanelColor)
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text("Senarai ahli", color = AccentColor, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.weight(1f))
                    TextButton(onClick = onAddMembers) { Text("+ Tambah ahli", color = AccentColor) }
                }
                HorizontalDivider(color = PanelColor)
                Text("Pautan Jemputan", color = AccentColor, fontWeight = FontWeight.SemiBold)
                if (groupInviteLink.isNotBlank()) {
                    Text(groupInviteLink, color = Color(0xFFB8DFFF), fontSize = 11.sp)
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        TextButton(onClick = onCopyInviteLink) { Text("Salin", color = AccentColor) }
                        TextButton(onClick = onShareInviteLink) { Text("Kongsi", color = AccentColor) }
                    }
                }
                if (inviteLinkMessage.isNotBlank()) Text(inviteLinkMessage, color = if (inviteLinkMessage.contains("berjaya", true)) Color(0xFF75D69A) else Color(0xFFFF8A80), fontSize = 11.sp)
                TextButton(enabled = !inviteLinkBusy, onClick = onCreateInviteLink) {
                    Text(if (inviteLinkBusy) "Menjana pautan..." else if (groupInviteLink.isBlank()) "＋ Jana pautan jemputan" else "↻ Jana pautan baharu", color = AccentColor)
                }
                Text("Senarai pautan aktif", color = AccentColor, fontWeight = FontWeight.SemiBold)
                if (groupInviteLinksError.isNotBlank()) Text(groupInviteLinksError, color = Color(0xFFFF8A80), fontSize = 11.sp)
                if (groupInviteLinks.isEmpty() && groupInviteLinksError.isBlank()) Text("Belum ada pautan aktif atau pautan tidak dapat dipaparkan.", color = MutedText, fontSize = 12.sp)
                groupInviteLinks.forEach { invite ->
                    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(themePanelAlt).padding(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(if (invite.name.isNotBlank()) invite.name else if (invite.isPrimary) "Pautan utama" else "Pautan jemputan", color = ThemeText, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                        Text(invite.inviteLink, color = Color(0xFFB8DFFF), fontSize = 11.sp)
                        Text("Ahli melalui pautan: ${invite.memberCount}" + if (invite.memberLimit > 0) " • Had: ${invite.memberLimit}" else " • Tiada had", color = MutedText, fontSize = 10.sp)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            TextButton(onClick = { onCopySpecificInviteLink(invite.inviteLink) }) { Text("Salin", color = AccentColor) }
                            TextButton(onClick = { onRevokeInviteLink(invite) }) { Text("Batalkan", color = Color(0xFFFF8A80)) }
                        }
                    }
                }
                if (revokeInviteMessage.isNotBlank()) Text(revokeInviteMessage, color = if (revokeInviteMessage.contains("berjaya", true)) Color(0xFF75D69A) else Color(0xFFFF8A80), fontSize = 11.sp)
                TextButton(onClick = onRefreshInviteLinks) { Text("Muat semula senarai pautan", color = AccentColor) }
                Text("Tukar nama group", color = AccentColor, fontWeight = FontWeight.SemiBold)
                OutlinedTextField(
                    value = renameDraft, onValueChange = onRenameDraftChange, modifier = Modifier.fillMaxWidth(),
                    singleLine = true, placeholder = { Text("Nama baharu", color = MutedText) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White, unfocusedTextColor = Color.White, cursorColor = AccentColor,
                        focusedBorderColor = AccentColor, unfocusedBorderColor = themeOutline,
                        focusedContainerColor = themePanelAlt, unfocusedContainerColor = themePanelAlt
                    )
                )
                if (renameMessage.isNotBlank()) Text(renameMessage, color = if (renameMessage.startsWith("Nama group berjaya")) Color(0xFF75D69A) else Color(0xFFFF8A80), fontSize = 12.sp)
            }
        },
        confirmButton = {
            TextButton(
                enabled = !renameBusy && renameDraft.isNotBlank() && renameDraft.trim() != (groupInfo?.title ?: chatTitle),
                onClick = onRename
            ) { Text(if (renameBusy) "Menyimpan..." else "Simpan nama", color = AccentColor) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Tutup", color = MutedText) } },
        containerColor = PanelColor
    )
}
