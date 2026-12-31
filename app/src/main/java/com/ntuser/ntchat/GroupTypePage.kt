package com.ntuser.ntchat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun GroupTypePage(
    isPublic: Boolean,
    username: String,
    inviteLink: String,
    approveNewMembers: Boolean,
    restrictSavingContent: Boolean,
    busy: Boolean = false,
    onBack: () -> Unit,
    onSaveType: (Boolean, String) -> Unit,
    onManageInviteLinks: () -> Unit,
    onApproveChange: (Boolean) -> Unit,
    onProtectionChange: (Boolean) -> Unit,
    onCopyInviteLink: () -> Unit,
    onShareInviteLink: () -> Unit,
    onInviteLinkMenu: () -> Unit
) {
    var selectedPublic by remember(isPublic) { mutableStateOf(isPublic) }
    var publicUsername by remember(username) { mutableStateOf(username) }
    val background = Color(0xFF0F0F11)
    val card = Color(0xFF19191D)
    val purple = Color(0xFFC3A4FF)
    val muted = Color(0xFF9999A3)

    @Composable
    fun SectionTitle(value: String) {
        Text(value, color = purple, fontSize = 14.sp, fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(start = 3.dp, bottom = 8.dp))
    }

    @Composable
    fun Note(value: String) {
        Text(value, color = muted, fontSize = 11.sp, lineHeight = 16.sp,
            modifier = Modifier.padding(start = 4.dp, end = 4.dp, top = 7.dp))
    }

    @Composable
    fun Card(content: @Composable ColumnScope.() -> Unit) {
        Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(card).padding(14.dp), content = content)
    }

    Column(Modifier.fillMaxSize().background(background)) {
        Row(Modifier.fillMaxWidth().height(54.dp).padding(horizontal = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack, enabled = !busy) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Text("Group Settings", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            IconButton(onClick = { onSaveType(selectedPublic, publicUsername.trim()) }, enabled = !busy && (!selectedPublic || publicUsername.isNotBlank())) {
                Icon(Icons.Default.Check, contentDescription = "Save", tint = purple)
            }
        }

        Column(Modifier.weight(1f).fillMaxWidth().verticalScroll(androidx.compose.foundation.rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(15.dp)) {

            Column {
                SectionTitle("Group type")
                Card {
                    Row(Modifier.fillMaxWidth().clickable(enabled = !busy) { selectedPublic = false }.padding(vertical = 7.dp),
                        verticalAlignment = Alignment.Top) {
                        RadioButton(selected = !selectedPublic, onClick = { selectedPublic = false },
                            enabled = !busy, colors = RadioButtonDefaults.colors(selectedColor = purple, unselectedColor = muted))
                        Column(Modifier.weight(1f).padding(start = 8.dp, top = 5.dp)) {
                            Text("Private Group", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                            Text("Private groups can only be joined if you were invited or have an invite link.",
                                color = muted, fontSize = 11.sp, lineHeight = 16.sp, modifier = Modifier.padding(top = 4.dp))
                        }
                    }
                    HorizontalDivider(color = Color.White.copy(alpha = .07f))
                    Row(Modifier.fillMaxWidth().clickable(enabled = !busy) { selectedPublic = true }.padding(vertical = 7.dp),
                        verticalAlignment = Alignment.Top) {
                        RadioButton(selected = selectedPublic, onClick = { selectedPublic = true },
                            enabled = !busy, colors = RadioButtonDefaults.colors(selectedColor = purple, unselectedColor = muted))
                        Column(Modifier.weight(1f).padding(start = 8.dp, top = 5.dp)) {
                            Text("Public Group", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                            Text("Public groups can be found in search, chat history is available to everyone and anyone can join.",
                                color = muted, fontSize = 11.sp, lineHeight = 16.sp, modifier = Modifier.padding(top = 4.dp))
                        }
                    }
                    if (selectedPublic) {
                        OutlinedTextField(value = publicUsername, onValueChange = { publicUsername = it },
                            modifier = Modifier.fillMaxWidth().padding(top = 8.dp), singleLine = true,
                            label = { Text("Public link username") }, placeholder = { Text("your_group_name") },
                            colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                                focusedBorderColor = purple, unfocusedBorderColor = Color(0xFF4A4654),
                                focusedLabelColor = purple, cursorColor = purple))
                    }
                }
            }

            Column {
                SectionTitle("Invite Link")
                Card {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(inviteLink.ifBlank { "Invite link is not available" }, color = Color.White, fontSize = 13.sp,
                            modifier = Modifier.weight(1f), maxLines = 1)
                        IconButton(onClick = onInviteLinkMenu, enabled = inviteLink.isNotBlank() && !busy) {
                            Icon(Icons.Default.MoreVert, contentDescription = "Invite link options", tint = muted)
                        }
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(onClick = onCopyInviteLink, enabled = inviteLink.isNotBlank() && !busy,
                            modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = purple, contentColor = Color(0xFF17131F))) {
                            Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(17.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Copy")
                        }
                        Button(onClick = onShareInviteLink, enabled = inviteLink.isNotBlank() && !busy,
                            modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = purple, contentColor = Color(0xFF17131F))) {
                            Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(17.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Share")
                        }
                    }
                }
                Note("People can join your group by following this link. You can revoke the link at any time.")
            }

            Column {
                Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(card).clickable(enabled = !busy, onClick = onManageInviteLinks).padding(15.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Link, contentDescription = null, tint = purple, modifier = Modifier.size(21.dp))
                    Text("Manage Invite Links", color = Color.White, fontSize = 14.sp, modifier = Modifier.padding(start = 12.dp).weight(1f))
                }
                Note("You can create additional invite links that have a limited time or number of users.")
            }

            Column {
                Card {
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f).padding(end = 12.dp)) {
                            Text("Approve new members", color = Color.White, fontSize = 14.sp)
                        }
                        Switch(checked = approveNewMembers, onCheckedChange = onApproveChange, enabled = !busy,
                            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = purple))
                    }
                }
                Note("An admin must approve users who want to join the group.")
            }

            Column {
                SectionTitle("Content protection")
                Card {
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f).padding(end = 12.dp)) {
                            Text("Restrict saving content", color = Color.White, fontSize = 14.sp)
                        }
                        Switch(checked = restrictSavingContent, onCheckedChange = onProtectionChange, enabled = !busy,
                            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = purple))
                    }
                }
                Note("Members won't be able to copy, save or forward content from this group.")
            }
            if (busy) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                    CircularProgressIndicator(color = purple, modifier = Modifier.size(22.dp), strokeWidth = 2.dp)
                }
            }
        }
    }
}
