package com.ntuser.ntchat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.EmojiEmotions
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun GroupEditPage(
    chatId: Long,
    groupName: String,
    description: String,
    isPublic: Boolean,
    topicsEnabled: Boolean,
    topicsBusy: Boolean = false,
    memberCount: Int,
    adminCount: Int,
    inviteLinkCount: Int,
    onBack: () -> Unit,
    onSave: (String, String) -> Unit,
    onSetPhoto: () -> Unit,
    onTopicsChange: (Boolean) -> Unit,
    onGroupType: () -> Unit,
    onAppearance: () -> Unit,
    onInviteLinks: () -> Unit,
    onAdministrators: () -> Unit,
    onMembers: () -> Unit,
    onStatistics: () -> Unit,
    onRecentActions: () -> Unit,
    onAddCommunity: () -> Unit,
    onDeleteAndLeave: () -> Unit
) {
    var name by remember(groupName) { mutableStateOf(groupName) }
    var about by remember(description) { mutableStateOf(description) }
    var showReactions by remember(chatId) { mutableStateOf(false) }
    var showPermissions by remember(chatId) { mutableStateOf(false) }
    var showAdministrators by remember(chatId) { mutableStateOf(false) }
    var showMembers by remember(chatId) { mutableStateOf(false) }
    var showStatistics by remember(chatId) { mutableStateOf(false) }
    var showRecentActions by remember(chatId) { mutableStateOf(false) }
    var showCommunity by remember(chatId) { mutableStateOf(false) }
    val cardColor = Color(0xFF19191D)
    val softPurple = Color(0xFFC3A4FF)
    val softBlue = Color(0xFF75BFFF)
    val softGreen = Color(0xFF64D99B)
    val danger = Color(0xFFFF858C)

    @Composable
    fun SectionCard(content: @Composable ColumnScope.() -> Unit) {
        Column(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(cardColor).padding(horizontal = 14.dp, vertical = 6.dp),
            content = content
        )
    }

    @Composable
    fun SettingRow(
        icon: androidx.compose.ui.graphics.vector.ImageVector,
        label: String,
        value: String = "",
        iconTint: Color = softPurple,
        badge: String? = null,
        onClick: () -> Unit
    ) {
        Row(
            Modifier.fillMaxWidth().clickable(onClick = onClick).padding(vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(21.dp))
            Text(label, color = Color.White, fontSize = 14.sp, modifier = Modifier.weight(1f).padding(start = 13.dp))
            if (badge != null) {
                Text(badge, color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold,
                    modifier = Modifier.clip(RoundedCornerShape(5.dp)).background(softBlue.copy(alpha = .85f)).padding(horizontal = 5.dp, vertical = 2.dp))
                Spacer(Modifier.width(8.dp))
            }
            if (value.isNotBlank()) Text(value, color = softPurple, fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }

    Column(Modifier.fillMaxSize().background(Color(0xFF0F0F11))) {
        Row(
            Modifier.fillMaxWidth().height(54.dp).padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "Kembali", tint = Color.White) }
            Text("Edit", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            IconButton(onClick = { onSave(name.trim(), about.trim()) }, enabled = name.isNotBlank()) {
                Icon(Icons.Default.Check, contentDescription = "Simpan", tint = softPurple)
            }
        }
        Column(
            Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(13.dp)
        ) {
            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.size(88.dp).clip(RoundedCornerShape(25.dp)).background(softPurple.copy(alpha = .25f)), contentAlignment = Alignment.Center) {
                    Text(name.trim().split(Regex("\\s+")).filter { it.isNotBlank() }.take(2).joinToString("") { it.take(1).uppercase() }.ifBlank { "GR" },
                        color = softPurple, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                }
                Row(Modifier.fillMaxWidth().padding(top = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        modifier = Modifier.weight(1f),
                        singleLine = true,
                        label = { Text("Group name") },
                        trailingIcon = { Icon(Icons.Default.EmojiEmotions, contentDescription = "Emoji", tint = softPurple) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                            focusedBorderColor = softPurple, unfocusedBorderColor = Color(0xFF4A4654),
                            cursorColor = softPurple, focusedLabelColor = softPurple,
                            focusedContainerColor = Color.Transparent, unfocusedContainerColor = Color.Transparent
                        )
                    )
                }
                TextButton(onClick = onSetPhoto, modifier = Modifier.padding(top = 1.dp)) {
                    Icon(Icons.Default.PhotoCamera, contentDescription = null, tint = softPurple, modifier = Modifier.size(17.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Set Photo", color = softPurple)
                }
                OutlinedTextField(
                    value = about,
                    onValueChange = { about = it },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2,
                    maxLines = 4,
                    label = { Text("Description (optional)") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                        focusedBorderColor = softPurple, unfocusedBorderColor = Color(0xFF4A4654),
                        cursorColor = softPurple, focusedLabelColor = softPurple,
                        focusedContainerColor = Color.Transparent, unfocusedContainerColor = Color.Transparent
                    )
                )
            }

            SectionCard {
                SettingRow(Icons.Default.Groups, "Group Type", if (isPublic) "Public" else "Private") { onGroupType() }
                HorizontalDivider(color = Color.White.copy(alpha = .07f))
                SettingRow(Icons.Default.Palette, "Appearance", iconTint = softBlue, badge = "NEW", value = "●") { onAppearance() }
                HorizontalDivider(color = Color.White.copy(alpha = .07f))
                Row(Modifier.fillMaxWidth().padding(vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.ReceiptLong, contentDescription = null, tint = softPurple, modifier = Modifier.size(21.dp))
                    Column(Modifier.weight(1f).padding(start = 13.dp, end = 8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Topics", color = Color.White, fontSize = 14.sp)
                            Spacer(Modifier.width(7.dp))
                            Text("NEW", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold,
                                modifier = Modifier.clip(RoundedCornerShape(5.dp)).background(softBlue.copy(alpha = .85f)).padding(horizontal = 5.dp, vertical = 2.dp))
                        }
                        Text(if (topicsBusy) "Sedang mengemas kini tetapan Topics..." else "The group chat will be divided into topics created by admins or users.", color = Color(0xFF92929A), fontSize = 11.sp, lineHeight = 15.sp, modifier = Modifier.padding(top = 4.dp))
                    }
                    Switch(checked = topicsEnabled, onCheckedChange = onTopicsChange, enabled = !topicsBusy, colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = softPurple, disabledCheckedTrackColor = softPurple.copy(alpha = .45f)))
                }
            }

            SectionCard {
                SettingRow(Icons.Default.FavoriteBorder, "Reactions", "All") { showReactions = true }
                HorizontalDivider(color = Color.White.copy(alpha = .07f))
                SettingRow(Icons.Default.Lock, "Permissions", "12/16") { showPermissions = true }
                HorizontalDivider(color = Color.White.copy(alpha = .07f))
                SettingRow(Icons.Default.Link, "Invite Links", inviteLinkCount.toString()) { onInviteLinks() }
                HorizontalDivider(color = Color.White.copy(alpha = .07f))
                SettingRow(Icons.Default.Star, "Administrators", adminCount.toString()) { showAdministrators = true }
                HorizontalDivider(color = Color.White.copy(alpha = .07f))
                SettingRow(Icons.Default.People, "Members", memberCount.toString()) { showMembers = true }
                HorizontalDivider(color = Color.White.copy(alpha = .07f))
                SettingRow(Icons.Default.BarChart, "Statistics") { showStatistics = true }
                HorizontalDivider(color = Color.White.copy(alpha = .07f))
                SettingRow(Icons.Default.ReceiptLong, "Recent Actions") { showRecentActions = true }
            }

            SectionCard {
                Row(Modifier.fillMaxWidth().clickable { showCommunity = true }.padding(vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Group, contentDescription = null, tint = softPurple, modifier = Modifier.size(22.dp))
                    Column(Modifier.weight(1f).padding(start = 13.dp)) {
                        Text("Add Group to a Community", color = softPurple, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        Text("Make your group part of a community with multiple related chats.", color = Color(0xFF92929A), fontSize = 11.sp, lineHeight = 15.sp, modifier = Modifier.padding(top = 4.dp))
                    }
                }
            }
            TextButton(onClick = onDeleteAndLeave, modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                Text("Delete and leave group", color = danger, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            }
            Spacer(Modifier.height(20.dp))
        }
    }

    GroupReactionsDialogHost(
        visible = showReactions,
        chatId = chatId,
        onDismiss = { showReactions = false }
    )
    GroupPermissionsDialogHost(
        visible = showPermissions,
        chatId = chatId,
        onDismiss = { showPermissions = false }
    )
    GroupAdministratorsDialogHost(
        visible = showAdministrators,
        chatId = chatId,
        onDismiss = { showAdministrators = false }
    )
    GroupBoostStatisticsDialogHost(
        visible = showStatistics,
        chatId = chatId,
        onDismiss = { showStatistics = false }
    )
    GroupRecentActionsDialogHost(
        visible = showRecentActions,
        chatId = chatId,
        onDismiss = { showRecentActions = false }
    )
    GroupMembersDialogHost(
        visible = showMembers,
        chatId = chatId,
        onDismiss = { showMembers = false },
        onOpenInviteLinks = {
            onInviteLinks()
        }
    )
    if (showCommunity) {
        GroupCommunityPage(
            chatId = chatId,
            onBack = { showCommunity = false },
            onCreateCommunity = onAddCommunity
        )
    }
}
