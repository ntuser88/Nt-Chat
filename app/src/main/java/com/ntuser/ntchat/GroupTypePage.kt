package com.ntuser.ntchat

import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.LinkOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.asImageBitmap
import android.graphics.Bitmap
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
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
    onRevokeInviteLink: () -> Unit,
    onShareQrCode: (Bitmap) -> Unit
) {
    var selectedPublic by remember(isPublic) { mutableStateOf(isPublic) }
    var publicUsername by remember(username) { mutableStateOf(username) }
    var inviteMenuExpanded by remember { mutableStateOf(false) }
    var showQrSheet by remember { mutableStateOf(false) }
    val qrBitmap = remember(inviteLink) { if (inviteLink.isNotBlank()) createInviteQrBitmap(inviteLink) else null }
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

        Column(Modifier.weight(1f).fillMaxWidth().navigationBarsPadding().verticalScroll(androidx.compose.foundation.rememberScrollState())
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
                        Box {
                            IconButton(onClick = { inviteMenuExpanded = true }, enabled = inviteLink.isNotBlank() && !busy) {
                                Icon(Icons.Default.MoreVert, contentDescription = "Invite link options", tint = muted)
                            }
                            DropdownMenu(expanded = inviteMenuExpanded, onDismissRequest = { inviteMenuExpanded = false },
                                modifier = Modifier.background(card)) {
                                DropdownMenuItem(
                                    text = { Text("Get QR Code", color = Color.White) },
                                    leadingIcon = { Icon(Icons.Default.QrCode2, null, tint = purple) },
                                    onClick = { inviteMenuExpanded = false; showQrSheet = true }
                                )
                                DropdownMenuItem(
                                    text = { Text("Revoke link", color = Color(0xFFFF8585)) },
                                    leadingIcon = { Icon(Icons.Default.LinkOff, null, tint = Color(0xFFFF8585)) },
                                    onClick = { inviteMenuExpanded = false; onRevokeInviteLink() }
                                )
                            }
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
            Spacer(Modifier.height(24.dp))

        }
    }

    if (showQrSheet) {
        ModalBottomSheet(
            onDismissRequest = { showQrSheet = false },
            containerColor = Color(0xFF19191D),
            scrimColor = Color.Black.copy(alpha = 0.68f),
            dragHandle = { BottomSheetDefaults.DragHandle(color = muted) }
        ) {
            Column(
                Modifier.fillMaxWidth().padding(horizontal = 24.dp).padding(bottom = 20.dp),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Invite by QR Code", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    if (qrBitmap != null) {
                        Box(Modifier.size(224.dp).clip(RoundedCornerShape(22.dp)).background(Color.White).padding(12.dp),
                            contentAlignment = Alignment.Center) {
                            Image(bitmap = qrBitmap.asImageBitmap(), contentDescription = "Group invite QR code",
                                modifier = Modifier.fillMaxSize())
                            Box(Modifier.size(54.dp).clip(RoundedCornerShape(15.dp)).background(Color.White).padding(7.dp),
                                contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.Send, contentDescription = "Telegram", tint = Color(0xFF229ED9),
                                    modifier = Modifier.fillMaxSize())
                            }
                        }
                    } else {
                        CircularProgressIndicator(color = purple)
                    }
                }
                Text("Everyone on Telegram can scan this code to join your group.",
                    color = muted, fontSize = 13.sp, lineHeight = 19.sp)
                Button(
                    onClick = { qrBitmap?.let(onShareQrCode) },
                    enabled = qrBitmap != null,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = purple, contentColor = Color(0xFF17131F))
                ) {
                    Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(9.dp))
                    Text("Share QR Code", fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

private fun createInviteQrBitmap(value: String, size: Int = 760): Bitmap? = runCatching {
    val hints = mapOf(
        EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.H,
        EncodeHintType.MARGIN to 2
    )
    val matrix = QRCodeWriter().encode(value, BarcodeFormat.QR_CODE, size, size, hints)
    val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
    for (y in 0 until size) for (x in 0 until size) {
        bitmap.setPixel(x, y, if (matrix[x, y]) android.graphics.Color.BLACK else android.graphics.Color.WHITE)
    }
    bitmap
}.getOrNull()
