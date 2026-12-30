package com.ntuser.ntchat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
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
internal fun GroupTypeSettingsPage(
    isPublic: Boolean,
    username: String,
    inviteLink: String,
    approveNewMembers: Boolean,
    restrictSavingContent: Boolean,
    onBack: () -> Unit,
    onSave: (Boolean, String) -> Unit,
    onCopyInvite: () -> Unit,
    onShareInvite: () -> Unit,
    onRevokeInvite: () -> Unit,
    onManageInviteLinks: () -> Unit,
    onApproveChange: (Boolean) -> Unit,
    onProtectContentChange: (Boolean) -> Unit
) {
    var publicSelected by remember(isPublic) { mutableStateOf(isPublic) }
    var publicUsername by remember(username) { mutableStateOf(username) }
    var showInviteMenu by remember { mutableStateOf(false) }
    val background = Color(0xFF0F0F11)
    val card = Color(0xFF1B1B20)
    val purple = Color(0xFFC3A4FF)
    val secondary = Color(0xFF9B9BA5)

    @Composable
    fun SettingCard(content: @Composable ColumnScope.() -> Unit) {
        Column(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(15.dp)).background(card).padding(15.dp),
            content = content
        )
    }

    @Composable
    fun Description(value: String) {
        Text(value, color = secondary, fontSize = 11.sp, lineHeight = 16.sp, modifier = Modifier.padding(start = 3.dp, top = 8.dp, bottom = 2.dp))
    }

    Column(Modifier.fillMaxSize().background(background)) {
        Row(
            Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "Kembali", tint = Color.White) }
            Text("Group Settings", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            IconButton(onClick = { onSave(publicSelected, publicUsername.trim()) }) {
                Icon(Icons.Default.Check, contentDescription = "Simpan", tint = purple)
            }
        }
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 9.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("Group type", color = purple, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(start = 4.dp))
            SettingCard {
                Row(Modifier.fillMaxWidth().clickable { publicSelected = false }, verticalAlignment = Alignment.Top) {
                    RadioButton(selected = !publicSelected, onClick = { publicSelected = false }, colors = RadioButtonDefaults.colors(selectedColor = purple, unselectedColor = secondary))
                    Column(Modifier.weight(1f).padding(top = 9.dp, start = 6.dp)) {
                        Text("Private Group", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        Text("Private groups can only be joined if you were invited or have an invite link.", color = secondary, fontSize = 11.sp, lineHeight = 16.sp, modifier = Modifier.padding(top = 4.dp))
                    }
                }
                HorizontalDivider(color = Color.White.copy(alpha = .07f), modifier = Modifier.padding(vertical = 9.dp))
                Row(Modifier.fillMaxWidth().clickable { publicSelected = true }, verticalAlignment = Alignment.Top) {
                    RadioButton(selected = publicSelected, onClick = { publicSelected = true }, colors = RadioButtonDefaults.colors(selectedColor = purple, unselectedColor = secondary))
                    Column(Modifier.weight(1f).padding(top = 9.dp, start = 6.dp)) {
                        Text("Public Group", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        Text("Public groups can be found in search, chat history is available to everyone and anyone can join.", color = secondary, fontSize = 11.sp, lineHeight = 16.sp, modifier = Modifier.padding(top = 4.dp))
                    }
                }
                if (publicSelected) {
                    OutlinedTextField(
                        value = publicUsername,
                        onValueChange = { publicUsername = it },
                        modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
                        singleLine = true,
                        label = { Text("Public link username") },
                        leadingIcon = { Text("t.me/", color = secondary, fontSize = 13.sp) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                            focusedBorderColor = purple, unfocusedBorderColor = Color(0xFF494650),
                            cursorColor = purple, focusedLabelColor = purple,
                            focusedContainerColor = Color.Transparent, unfocusedContainerColor = Color.Transparent
                        )
                    )
                }
            }

            Text("Invite Link", color = purple, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(start = 4.dp, top = 3.dp))
            SettingCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        inviteLink.ifBlank { "Invite link is not available" },
                        color = if (inviteLink.isBlank()) secondary else Color(0xFFB9D9FF),
                        fontSize = 12.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Box {
                        IconButton(onClick = { showInviteMenu = true }, enabled = inviteLink.isNotBlank()) {
                            Icon(Icons.Default.MoreVert, contentDescription = "Menu pautan", tint = secondary)
                        }
                        DropdownMenu(expanded = showInviteMenu, onDismissRequest = { showInviteMenu = false }) {
                            DropdownMenuItem(text = { Text("Revoke invite link") }, onClick = { showInviteMenu = false; onRevokeInvite() })
                        }
                    }
                }
                Row(Modifier.fillMaxWidth().padding(top = 12.dp), horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                    Button(onClick = onCopyInvite, enabled = inviteLink.isNotBlank(), modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = purple, contentColor = Color(0xFF211A2C))) {
                        Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(7.dp))
                        Text("Copy")
                    }
                    Button(onClick = onShareInvite, enabled = inviteLink.isNotBlank(), modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = purple, contentColor = Color(0xFF211A2C))) {
                        Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(7.dp))
                        Text("Share")
                    }
                }
            }
            Description("People can join your group by following this link. You can revoke the link at any time.")

            SettingCard {
                Row(Modifier.fillMaxWidth().clickable(onClick = onManageInviteLinks), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Link, contentDescription = null, tint = purple, modifier = Modifier.size(22.dp))
                    Text("Manage Invite Links", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f).padding(start = 12.dp))
                    Text("›", color = secondary, fontSize = 25.sp)
                }
            }
            Description("You can create additional invite links that have a limited time or number of users.")

            SettingCard {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f).padding(end = 10.dp)) {
                        Text("Approve new members", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    }
                    Switch(checked = approveNewMembers, onCheckedChange = onApproveChange,
                        colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = purple))
                }
            }
            Description("An admin must approve users who want to join the group.")

            Text("Content protection", color = purple, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(start = 4.dp, top = 3.dp))
            SettingCard {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f).padding(end = 10.dp)) {
                        Text("Restrict saving content", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    }
                    Switch(checked = restrictSavingContent, onCheckedChange = onProtectContentChange,
                        colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = purple))
                }
            }
            Description("Members won't be able to copy, save or forward content from this group.")
            Spacer(Modifier.height(22.dp))
        }
    }
}
