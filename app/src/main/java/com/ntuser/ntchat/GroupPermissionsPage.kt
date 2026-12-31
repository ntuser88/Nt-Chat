package com.ntuser.ntchat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class GroupPermissionSettings(
    val canSendText: Boolean = true,
    val canSendAudios: Boolean = true,
    val canSendDocuments: Boolean = true,
    val canSendPhotos: Boolean = true,
    val canSendVideos: Boolean = true,
    val canSendVideoNotes: Boolean = true,
    val canSendVoiceNotes: Boolean = true,
    val canSendPolls: Boolean = true,
    val canSendOtherMessages: Boolean = true,
    val canAddLinkPreviews: Boolean = true,
    val canReactToMessages: Boolean = true,
    val canEditTag: Boolean = false,
    val canChangeInfo: Boolean = false,
    val canInviteUsers: Boolean = true,
    val canPinMessages: Boolean = false,
    val slowModeSeconds: Int = 0,
    val paidMessageStars: Long = 0L,
    val paidMessagesAvailable: Boolean = false,
    val slowModeAvailable: Boolean = true
) {
    val mediaPermissions: List<Boolean>
        get() = listOf(canSendPhotos, canSendVideos, canSendAudios, canSendVoiceNotes,
            canSendVideoNotes, canSendDocuments, canSendPolls, canSendOtherMessages,
            canAddLinkPreviews, canReactToMessages)

    companion object {
        fun from(p: org.drinkless.tdlib.TdApi.ChatPermissions?, slow: Int, paid: Long, paidAllowed: Boolean, slowAvailable: Boolean = true) =
            GroupPermissionSettings(
                canSendText = p?.canSendBasicMessages ?: true,
                canSendAudios = p?.canSendAudios ?: true,
                canSendDocuments = p?.canSendDocuments ?: true,
                canSendPhotos = p?.canSendPhotos ?: true,
                canSendVideos = p?.canSendVideos ?: true,
                canSendVideoNotes = p?.canSendVideoNotes ?: true,
                canSendVoiceNotes = p?.canSendVoiceNotes ?: true,
                canSendPolls = p?.canSendPolls ?: true,
                canSendOtherMessages = p?.canSendOtherMessages ?: true,
                canAddLinkPreviews = p?.canAddLinkPreviews ?: true,
                canReactToMessages = p?.canReactToMessages ?: true,
                canEditTag = p?.canEditTag ?: false,
                canChangeInfo = p?.canChangeInfo ?: false,
                canInviteUsers = p?.canInviteUsers ?: true,
                canPinMessages = p?.canPinMessages ?: false,
                slowModeSeconds = slow,
                paidMessageStars = paid,
                paidMessagesAvailable = paidAllowed,
                slowModeAvailable = slowAvailable
            )
    }
}

@Composable
internal fun GroupPermissionsPage(
    settings: GroupPermissionSettings,
    removedCount: Int,
    busy: Boolean,
    onBack: () -> Unit,
    onSave: (GroupPermissionSettings) -> Unit,
    onRemovedUsers: () -> Unit,
    onSettingsChange: (GroupPermissionSettings) -> Unit
) {
    var searchVisible by remember { mutableStateOf(false) }
    var search by remember { mutableStateOf("") }
    var expandedMedia by remember { mutableStateOf(false) }
    val accent = Color(0xFFC3A4FF)
    val panel = Color(0xFF1A1B20)
    val mediaLabels = listOf("Photos", "Videos", "Music", "Voice Messages", "Video Messages", "Files", "Polls", "Stickers and GIFs", "Link Previews", "Reactions")
    val mediaValues = settings.mediaPermissions
    val allMedia = mediaValues.all { it }
    val mediaCount = mediaValues.count { it }

    fun updateMedia(index: Int, value: Boolean) {
        val next = when (index) {
            0 -> settings.copy(canSendPhotos = value)
            1 -> settings.copy(canSendVideos = value)
            2 -> settings.copy(canSendAudios = value)
            3 -> settings.copy(canSendVoiceNotes = value)
            4 -> settings.copy(canSendVideoNotes = value)
            5 -> settings.copy(canSendDocuments = value)
            6 -> settings.copy(canSendPolls = value)
            7 -> settings.copy(canSendOtherMessages = value)
            8 -> settings.copy(canAddLinkPreviews = value)
            else -> settings.copy(canReactToMessages = value)
        }
        onSettingsChange(next)
    }

    @Composable
    fun PermissionRow(label: String, checked: Boolean, lockedIcon: Boolean = false, onChange: (Boolean) -> Unit) {
        Row(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                .background(if (!checked && (label == "Add Users")) Color(0xFF202126) else panel)
                .padding(start = 13.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(label, color = Color.White, fontSize = 14.sp, modifier = Modifier.weight(1f))
            if (lockedIcon && !checked) Icon(Icons.Default.Lock, contentDescription = "Restricted", tint = Color(0xFF8C8994), modifier = Modifier.size(16.dp))
            else if (checked) Icon(Icons.Default.Check, contentDescription = "Allowed", tint = Color(0xFF70D6A0), modifier = Modifier.size(16.dp))
            else Icon(Icons.Default.Close, contentDescription = "Not allowed", tint = Color(0xFF8D8993), modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(8.dp))
            Switch(checked = checked, onCheckedChange = onChange, enabled = !busy,
                colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = accent))
        }
    }

    Column(Modifier.fillMaxSize().background(Color(0xFF101114))) {
        Row(Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 7.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack, enabled = !busy) { Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White) }
            if (searchVisible) {
                OutlinedTextField(
                    value = search, onValueChange = { search = it }, modifier = Modifier.weight(1f).height(52.dp),
                    singleLine = true, placeholder = { Text("Search permissions", color = Color.Gray) },
                    colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                        focusedBorderColor = accent, unfocusedBorderColor = Color.Transparent, cursorColor = accent)
                )
            } else Text("Permissions", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
            IconButton(onClick = { searchVisible = !searchVisible; search = "" }) {
                Icon(Icons.Default.Search, contentDescription = "Search", tint = accent)
            }
            IconButton(onClick = { onSave(settings) }, enabled = !busy) {
                if (busy) CircularProgressIndicator(Modifier.size(20.dp), color = accent, strokeWidth = 2.dp)
                else Icon(Icons.Default.Check, contentDescription = "Confirm", tint = accent)
            }
        }

        Column(
            Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 14.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("What can members of this group do?", color = accent, fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(start = 3.dp, top = 4.dp, bottom = 2.dp))
            if ("Send Text Messages".contains(search, true)) {
                PermissionRow("Send Text Messages", settings.canSendText) { onSettingsChange(settings.copy(canSendText = it)) }
            }
            if ("Send Media".contains(search, true) || mediaLabels.any { it.contains(search, true) }) {
                Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(panel)) {
                    Row(Modifier.fillMaxWidth().clickable { expandedMedia = !expandedMedia }.padding(start = 13.dp, end = 12.dp, top = 7.dp, bottom = 7.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("Send Media", color = Color.White, fontSize = 14.sp)
                            Text("$mediaCount/10", color = accent, fontSize = 11.sp, modifier = Modifier.padding(top = 2.dp))
                        }
                        if (allMedia) Icon(Icons.Default.Check, contentDescription = null, tint = Color(0xFF70D6A0))
                        else Icon(Icons.Default.Close, contentDescription = null, tint = Color(0xFF8D8993))
                        Switch(checked = allMedia, onCheckedChange = { value ->
                            onSettingsChange(settings.copy(
                                canSendAudios = value, canSendDocuments = value, canSendPhotos = value,
                                canSendVideos = value, canSendVideoNotes = value, canSendVoiceNotes = value,
                                canSendPolls = value, canSendOtherMessages = value, canAddLinkPreviews = value,
                                canReactToMessages = value
                            ))
                        }, enabled = !busy, colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = accent))
                        IconButton(onClick = { expandedMedia = !expandedMedia }) {
                            Icon(if (expandedMedia) Icons.Default.ExpandLess else Icons.Default.ExpandMore, contentDescription = "Expand", tint = Color.LightGray)
                        }
                    }
                    if (expandedMedia) {
                        mediaLabels.forEachIndexed { index, label ->
                            if (label.contains(search, true)) {
                                Row(Modifier.fillMaxWidth().padding(start = 18.dp, end = 10.dp, top = 4.dp, bottom = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically) {
                                    Text(label, color = Color(0xFFD0CFD5), fontSize = 13.sp, modifier = Modifier.weight(1f))
                                    Switch(checked = mediaValues[index], onCheckedChange = { updateMedia(index, it) }, enabled = !busy,
                                        colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = accent))
                                }
                            }
                        }
                    }
                }
            }
            if ("Add Users".contains(search, true)) PermissionRow("Add Users", settings.canInviteUsers) { onSettingsChange(settings.copy(canInviteUsers = it)) }
            if ("Pin Messages".contains(search, true)) PermissionRow("Pin Messages", settings.canPinMessages, true) { onSettingsChange(settings.copy(canPinMessages = it)) }
            if ("Edit Own Tags".contains(search, true)) PermissionRow("Edit Own Tags", settings.canEditTag) { onSettingsChange(settings.copy(canEditTag = it)) }
            if ("Change Chat Info".contains(search, true)) PermissionRow("Change Chat Info", settings.canChangeInfo, true) { onSettingsChange(settings.copy(canChangeInfo = it)) }

            Divider(color = Color.White.copy(alpha = .08f), modifier = Modifier.padding(vertical = 5.dp))
            Text("Charge Stars for messages", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Text("If you turn this on, regular members of the group will have to pay Stars to send messages.",
                color = Color(0xFF9A9BA3), fontSize = 12.sp, lineHeight = 17.sp)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(if (settings.paidMessageStars > 0) "ON" else "OFF", color = if (settings.paidMessageStars > 0) accent else Color.Gray, fontSize = 12.sp, modifier = Modifier.weight(1f))
                Switch(
                    checked = settings.paidMessageStars > 0,
                    onCheckedChange = { onSettingsChange(settings.copy(paidMessageStars = if (it) 1L else 0L)) },
                    enabled = !busy && settings.paidMessagesAvailable,
                    colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = accent)
                )
            }
            if (settings.paidMessageStars > 0) {
                Text("Stars required per message", color = Color(0xFFB9B6C0), fontSize = 12.sp)
                Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                    listOf(1L, 5L, 10L, 25L, 50L, 100L).forEach { amount ->
                        FilterChip(selected = settings.paidMessageStars == amount, onClick = { onSettingsChange(settings.copy(paidMessageStars = amount)) },
                            label = { Text("$amount ⭐") }, enabled = !busy,
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = Color(0xFF3A304D), selectedLabelColor = accent))
                    }
                }
            }
            if (!settings.paidMessagesAvailable) Text("Paid messages tidak tersedia untuk group ini atau memerlukan kelayakan Telegram.", color = Color(0xFF88858F), fontSize = 11.sp)

            Divider(color = Color.White.copy(alpha = .08f), modifier = Modifier.padding(vertical = 5.dp))
            Text("Slow Mode", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Text("Choose how long each member must wait before sending their next message.",
                color = Color(0xFF9A9BA3), fontSize = 12.sp, lineHeight = 17.sp)
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf(0 to "Off", 5 to "5s", 10 to "10s", 30 to "30s", 60 to "1m", 300 to "5m", 900 to "15m", 3600 to "1h").forEach { (seconds, label) ->
                    FilterChip(selected = settings.slowModeSeconds == seconds, onClick = { onSettingsChange(settings.copy(slowModeSeconds = seconds)) },
                        label = { Text(label) }, enabled = !busy && settings.slowModeAvailable,
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = Color(0xFF3A304D), selectedLabelColor = accent))
                }
            }

            Divider(color = Color.White.copy(alpha = .08f), modifier = Modifier.padding(vertical = 5.dp))
            Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(panel).clickable(onClick = onRemovedUsers).padding(14.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Text("Removed Users", color = Color.White, fontSize = 14.sp, modifier = Modifier.weight(1f))
                Text(removedCount.toString(), color = accent, fontSize = 13.sp)
                Spacer(Modifier.width(8.dp))
                Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
            }
            Spacer(Modifier.height(22.dp))
        }
    }
}
