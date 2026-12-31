package com.ntuser.ntchat

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.LinkOff
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ManageInviteLinksPage(
    links: List<TelegramInviteLinkRow>,
    error: String,
    creating: Boolean,
    onBack: () -> Unit,
    onCopy: (String) -> Unit,
    onShare: (String) -> Unit,
    onCreateNewLink: () -> Unit,
    onRevoke: (TelegramInviteLinkRow) -> Unit,
    onEdit: (TelegramInviteLinkRow, String, Int, Boolean) -> Unit,
    onShareQrCode: (Bitmap) -> Unit
) {
    val bg = Color(0xFF0F0F11)
    val card = Color(0xFF19191D)
    val purple = Color(0xFFC3A4FF)
    val muted = Color(0xFF9999A3)
    val primary = links.firstOrNull { it.isPrimary } ?: links.firstOrNull()
    var menuLink by remember { mutableStateOf<TelegramInviteLinkRow?>(null) }
    var qrLink by remember { mutableStateOf<TelegramInviteLinkRow?>(null) }
    var showQr by remember { mutableStateOf(false) }
    var selectedLink by remember { mutableStateOf<TelegramInviteLinkRow?>(null) }
    var editingLink by remember { mutableStateOf<TelegramInviteLinkRow?>(null) }
    var detailMenuExpanded by remember { mutableStateOf(false) }
    val qrBitmap = remember(qrLink?.inviteLink) {
        qrLink?.inviteLink?.takeIf { it.isNotBlank() }?.let { createManageInviteQr(it) }
    }

    Column(Modifier.fillMaxSize().background(bg)) {
        if (editingLink == null && selectedLink == null) {
            Row(Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Back", tint = Color.White) }
                Text("Invite Links", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            }
        }
        if (editingLink != null) {
            EditInviteLinkPage(
                link = editingLink!!,
                onBack = { editingLink = null },
                onSave = { name, expirationDate, approval ->
                    onEdit(editingLink!!, name, expirationDate, approval)
                    editingLink = null
                    selectedLink = null
                },
                onRevoke = {
                    val target = editingLink!!
                    editingLink = null
                    selectedLink = null
                    onRevoke(target)
                }
            )
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth().navigationBarsPadding(),
                contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 8.dp, bottom = 40.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Column(Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🦆🎉🎈", fontSize = 48.sp)
                        Spacer(Modifier.height(10.dp))
                        Text("Anyone on Telegram will be able to join your group by following this link.",
                            color = Color(0xFFE2E0E8), fontSize = 13.sp, lineHeight = 19.sp,
                            modifier = Modifier.padding(horizontal = 12.dp))
                    }
                }
                item {
                    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(card).padding(15.dp)) {
                        Text("Invite Link", color = purple, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(9.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(primary?.inviteLink ?: "Invite link unavailable", color = Color.White, fontSize = 13.sp,
                                modifier = Modifier.weight(1f), maxLines = 1)
                            Box {
                                IconButton(onClick = { menuLink = primary }, enabled = primary != null) {
                                    Icon(Icons.Default.MoreVert, "Invite link options", tint = muted)
                                }
                                DropdownMenu(expanded = menuLink != null, onDismissRequest = { menuLink = null },
                                    modifier = Modifier.background(card)) {
                                    DropdownMenuItem(
                                        text = { Text("Get QR Code", color = Color.White) },
                                        leadingIcon = { Icon(Icons.Default.QrCode2, null, tint = purple) },
                                        onClick = { qrLink = menuLink; menuLink = null; showQr = true }
                                    )
                                    DropdownMenuItem(
                                        text = { Text("Revoke link", color = Color(0xFFFF8585)) },
                                        leadingIcon = { Icon(Icons.Default.LinkOff, null, tint = Color(0xFFFF8585)) },
                                        onClick = { menuLink?.let(onRevoke); menuLink = null }
                                    )
                                }
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(onClick = { primary?.let { onCopy(it.inviteLink) } }, enabled = primary != null,
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = purple, contentColor = Color(0xFF17131F))) {
                                Icon(Icons.Default.ContentCopy, null, modifier = Modifier.size(17.dp))
                                Spacer(Modifier.width(6.dp)); Text("Copy")
                            }
                            Button(onClick = { primary?.let { onShare(it.inviteLink) } }, enabled = primary != null,
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = purple, contentColor = Color(0xFF17131F))) {
                                Icon(Icons.Default.Share, null, modifier = Modifier.size(17.dp))
                                Spacer(Modifier.width(6.dp)); Text("Share")
                            }
                        }
                    }
                }
                item {
                    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(card).padding(15.dp)) {
                        Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                            .clickable(enabled = !creating, onClick = onCreateNewLink).padding(vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(34.dp).clip(CircleShape).background(purple), contentAlignment = Alignment.Center) {
                                if (creating) CircularProgressIndicator(Modifier.size(17.dp), color = Color(0xFF17131F), strokeWidth = 2.dp)
                                else Icon(Icons.Default.Add, null, tint = Color(0xFF17131F))
                            }
                            Text("Create a New Link", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium,
                                modifier = Modifier.padding(start = 12.dp))
                        }
                        val extraLinks = links.filterNot { it.isPrimary }
                        if (extraLinks.isNotEmpty()) {
                            HorizontalDivider(color = Color.White.copy(alpha = .08f), modifier = Modifier.padding(vertical = 8.dp))
                            extraLinks.forEachIndexed { index, link ->
                                Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable { selectedLink = link }.padding(vertical = 9.dp),
                                    verticalAlignment = Alignment.CenterVertically) {
                                    Box(Modifier.size(34.dp).clip(CircleShape).background(Color(0xFF30283D)), contentAlignment = Alignment.Center) {
                                        Icon(Icons.Default.Link, null, tint = purple, modifier = Modifier.size(18.dp))
                                    }
                                    Column(Modifier.weight(1f).padding(start = 11.dp)) {
                                        Text(link.inviteLink, color = Color.White, fontSize = 12.sp, maxLines = 1)
                                        val joined = if (link.memberCount == 0) "No one joined" else "${link.memberCount} joined"
                                        val approval = if (link.createsJoinRequest) "approval required" else "anyone can join"
                                        Text("$joined • $approval", color = muted, fontSize = 11.sp, modifier = Modifier.padding(top = 4.dp))
                                    }
                                    Icon(Icons.Default.ArrowBack, null, tint = muted.copy(alpha = .6f), modifier = Modifier.size(16.dp))
                                }
                                if (index < extraLinks.lastIndex) HorizontalDivider(color = Color.White.copy(alpha = .06f))
                            }
                        }
                        if (error.isNotBlank()) Text(error, color = Color(0xFFFF8585), fontSize = 11.sp, modifier = Modifier.padding(top = 8.dp))
                        if (links.isEmpty() && error.isBlank()) Text("No invite links available.", color = muted, fontSize = 12.sp)
                    }
                }
                item {
                    Text("You can create additional invite links that have limited time and number of users.",
                        color = muted, fontSize = 11.sp, lineHeight = 16.sp, modifier = Modifier.padding(horizontal = 4.dp))
                }
            }
        }
    }

    if (selectedLink != null && editingLink == null) {
        ModalBottomSheet(
            onDismissRequest = { selectedLink = null; detailMenuExpanded = false },
            containerColor = card,
            scrimColor = Color.Black.copy(alpha = .68f),
            dragHandle = { BottomSheetDefaults.DragHandle(color = muted) }
        ) {
            InviteLinkDetailPage(
                link = selectedLink!!,
                onBack = { selectedLink = null },
                onCopy = { onCopy(selectedLink!!.inviteLink) },
                onShare = { onShare(selectedLink!!.inviteLink) },
                menuExpanded = detailMenuExpanded,
                onMenuChange = { detailMenuExpanded = it },
                onEdit = { detailMenuExpanded = false; editingLink = selectedLink },
                onQr = { qrLink = selectedLink; detailMenuExpanded = false; showQr = true },
                onRevoke = { val target = selectedLink!!; detailMenuExpanded = false; selectedLink = null; onRevoke(target) }
            )
        }
    }

    if (showQr) {
        ModalBottomSheet(onDismissRequest = { showQr = false; qrLink = null },
            containerColor = card, scrimColor = Color.Black.copy(alpha = .68f),
            dragHandle = { BottomSheetDefaults.DragHandle(color = muted) }) {
            Column(Modifier.fillMaxWidth().padding(horizontal = 24.dp).padding(bottom = 20.dp),
                horizontalAlignment = Alignment.Start, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Invite by QR Code", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    if (qrBitmap != null) {
                        Box(Modifier.size(224.dp).clip(RoundedCornerShape(22.dp)).background(Color.White).padding(12.dp),
                            contentAlignment = Alignment.Center) {
                            Image(qrBitmap.asImageBitmap(), "Group invite QR code", Modifier.fillMaxSize())
                            Box(Modifier.size(54.dp).clip(RoundedCornerShape(15.dp)).background(Color.White).padding(7.dp),
                                contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.Send, "Telegram", tint = Color(0xFF229ED9), modifier = Modifier.fillMaxSize())
                            }
                        }
                    }
                }
                Text("Everyone on Telegram can scan this code to join your group.",
                    color = muted, fontSize = 13.sp, lineHeight = 19.sp)
                Button(onClick = { qrBitmap?.let(onShareQrCode) }, enabled = qrBitmap != null,
                    modifier = Modifier.fillMaxWidth().height(50.dp), shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = purple, contentColor = Color(0xFF17131F))) {
                    Icon(Icons.Default.Share, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(9.dp)); Text("Share QR Code", fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
private fun InviteLinkDetailPage(
    link: TelegramInviteLinkRow,
    onBack: () -> Unit,
    onCopy: () -> Unit,
    onShare: () -> Unit,
    menuExpanded: Boolean,
    onMenuChange: (Boolean) -> Unit,
    onEdit: () -> Unit,
    onQr: () -> Unit,
    onRevoke: () -> Unit
) {
    val purple = Color(0xFFC3A4FF)
    val card = Color(0xFF19191D)
    val muted = Color(0xFF9999A3)
    Column(Modifier.fillMaxWidth().fillMaxHeight(0.55f).background(Color(0xFF0F0F11)).verticalScroll(rememberScrollState())) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 10.dp)) {
            Text("Invite Link", color = purple, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(bottom = 8.dp))
            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(card).padding(15.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(link.inviteLink, color = Color.White, fontSize = 13.sp, modifier = Modifier.weight(1f), maxLines = 1)
                    Box {
                        IconButton(onClick = { onMenuChange(true) }) { Icon(Icons.Default.MoreVert, "More options", tint = muted) }
                        DropdownMenu(expanded = menuExpanded, onDismissRequest = { onMenuChange(false) }, modifier = Modifier.background(card)) {
                            DropdownMenuItem(text = { Text("Edit link", color = Color.White) }, leadingIcon = { Icon(Icons.Default.Edit, null, tint = purple) }, onClick = onEdit)
                            DropdownMenuItem(text = { Text("Get QR Code", color = Color.White) }, leadingIcon = { Icon(Icons.Default.QrCode2, null, tint = purple) }, onClick = onQr)
                            DropdownMenuItem(text = { Text("Revoke link", color = Color(0xFFFF8585)) }, leadingIcon = { Icon(Icons.Default.LinkOff, null, tint = Color(0xFFFF8585)) }, onClick = onRevoke)
                        }
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(onClick = onCopy, modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = purple, contentColor = Color(0xFF17131F))) {
                        Icon(Icons.Default.ContentCopy, null, modifier = Modifier.size(17.dp)); Spacer(Modifier.width(6.dp)); Text("Copy")
                    }
                    Button(onClick = onShare, modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = purple, contentColor = Color(0xFF17131F))) {
                        Icon(Icons.Default.Share, null, modifier = Modifier.size(17.dp)); Spacer(Modifier.width(6.dp)); Text("Share")
                    }
                }
            }
            Text("Link created by", color = muted, fontSize = 12.sp, modifier = Modifier.padding(top = 18.dp, bottom = 10.dp))
            Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(card).padding(13.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(42.dp).clip(CircleShape).background(Color(0xFF51416C)), contentAlignment = Alignment.Center) {
                    Text(link.creatorName.trim().take(1).uppercase(), color = Color.White, fontWeight = FontWeight.Bold)
                }
                Column(Modifier.weight(1f).padding(start = 11.dp)) {
                    Text(link.creatorName, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    val stamp = if (link.date > 0) java.text.SimpleDateFormat("MMM d 'at' h:mm a", java.util.Locale.US).format(java.util.Date(link.date * 1000L)) else "Creation date unavailable"
                    Text(stamp, color = muted, fontSize = 11.sp, modifier = Modifier.padding(top = 3.dp))
                }
                Text("Owner", color = purple, fontSize = 11.sp, fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clip(RoundedCornerShape(30.dp)).background(Color(0xFF30243F)).padding(horizontal = 12.dp, vertical = 7.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EditInviteLinkPage(
    link: TelegramInviteLinkRow,
    onBack: () -> Unit,
    onSave: (String, Int, Boolean) -> Unit,
    onRevoke: () -> Unit
) {
    val purple = Color(0xFFC3A4FF)
    val card = Color(0xFF19191D)
    val muted = Color(0xFF9999A3)
    val now = System.currentTimeMillis() / 1000L
    val initialRemaining = (link.expirationDate.toLong() - now).coerceAtLeast(0L)
    var duration by remember(link.inviteLink) { mutableStateOf(if (link.expirationDate == 0) 0L else initialRemaining) }
    var customHours by remember(link.inviteLink) { mutableStateOf(if (duration > 0) ((duration + 3599) / 3600).toString() else "") }
    var customMode by remember(link.inviteLink) { mutableStateOf(false) }
    var approval by remember(link.inviteLink) { mutableStateOf(link.createsJoinRequest) }
    var name by remember(link.inviteLink) { mutableStateOf(link.name) }
    Column(Modifier.fillMaxSize().background(Color(0xFF0F0F11))) {
        Row(Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Back", tint = Color.White) }
            Text("Edit link", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
            Button(onClick = {
                val expiry = if (duration <= 0L) 0 else (System.currentTimeMillis() / 1000L + duration).toInt()
                onSave(name.trim(), expiry, approval)
            }, shape = RoundedCornerShape(24.dp), colors = ButtonDefaults.buttonColors(containerColor = purple, contentColor = Color(0xFF17131F))) {
                Text("Save", fontWeight = FontWeight.SemiBold)
            }
        }
        Column(Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Limit by time period", color = purple, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(card).padding(14.dp)) {
                val options = listOf("1 hour" to 3600L, "1 day" to 86400L, "1 week" to 604800L, "No limit" to 0L)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    options.forEach { option ->
                        val active = !customMode && duration == option.second
                        Column(Modifier.weight(1f).clip(RoundedCornerShape(10.dp))
                            .background(if (active) Color(0xFF382B4A) else Color.Transparent)
                            .clickable { duration = option.second; customMode = false }.padding(vertical = 11.dp),
                            horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(Modifier.size(10.dp).clip(CircleShape).background(if (active) purple else muted.copy(alpha = .55f)))
                            Text(option.first, color = if (active) purple else muted, fontSize = 10.sp, modifier = Modifier.padding(top = 7.dp), maxLines = 1)
                        }
                    }
                }
                HorizontalDivider(color = Color.White.copy(alpha = .08f), modifier = Modifier.padding(vertical = 10.dp))
                Text("Set custom duration", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                OutlinedTextField(value = customHours, onValueChange = { value ->
                    customHours = value.filter(Char::isDigit).take(5)
                    customMode = true
                    duration = customHours.toLongOrNull()?.coerceIn(1, 876000)?.times(3600L) ?: 0L
                },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp), singleLine = true, label = { Text("Duration in hours") },
                    placeholder = { Text("Enter hours") }, colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = purple, unfocusedBorderColor = muted.copy(alpha = .5f),
                        focusedLabelColor = purple, cursorColor = purple, focusedTextColor = Color.White, unfocusedTextColor = Color.White))
                if (customMode) {
                    Text("Custom duration selected", color = purple, fontSize = 11.sp, modifier = Modifier.padding(top = 5.dp))
                }
            }
            Text("You can make the link expire after a certain time.", color = muted, fontSize = 11.sp, lineHeight = 16.sp)
            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(card).clickable { approval = !approval }.padding(15.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Approve New Members", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
                    Switch(checked = approval, onCheckedChange = { approval = it }, colors = SwitchDefaults.colors(checkedThumbColor = purple, checkedTrackColor = Color(0xFF594477)))
                }
                Text("Require admin approval for people joining through this link.", color = muted, fontSize = 11.sp, lineHeight = 16.sp, modifier = Modifier.padding(top = 5.dp))
            }
            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(card).padding(15.dp)) {
                Text("Link Name (Optional)", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                OutlinedTextField(value = name, onValueChange = { name = it.take(32) }, modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    singleLine = true, placeholder = { Text("Link name") }, colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = purple, unfocusedBorderColor = muted.copy(alpha = .5f), cursorColor = purple,
                        focusedTextColor = Color.White, unfocusedTextColor = Color.White))
                Text("Only admins will see this name.", color = muted, fontSize = 11.sp, modifier = Modifier.padding(top = 6.dp))
            }
            TextButton(onClick = onRevoke, modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(card)) {
                Icon(Icons.Default.LinkOff, null, tint = Color(0xFFFF8585)); Spacer(Modifier.width(9.dp))
                Text("Revoke Link", color = Color(0xFFFF8585), fontWeight = FontWeight.SemiBold)
            }
            Spacer(Modifier.height(20.dp))
        }
    }
}

private fun createManageInviteQr(value: String, size: Int = 760): Bitmap? = runCatching {
    val hints = mapOf(EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.H, EncodeHintType.MARGIN to 2)
    val matrix = QRCodeWriter().encode(value, BarcodeFormat.QR_CODE, size, size, hints)
    Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888).also { bitmap ->
        for (y in 0 until size) for (x in 0 until size) {
            bitmap.setPixel(x, y, if (matrix[x, y]) android.graphics.Color.BLACK else android.graphics.Color.WHITE)
        }
    }
}.getOrNull()

@Composable
internal fun ManageInviteLinksDialog(
    chatId: Long,
    links: List<TelegramInviteLinkRow>,
    error: String,
    creating: Boolean,
    onDismiss: () -> Unit,
    onBack: () -> Unit,
    onCreateBusyChange: (Boolean) -> Unit,
    onRevoke: (TelegramInviteLinkRow) -> Unit
) {
    val context = LocalContext.current
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        ManageInviteLinksPage(
            links = links,
            error = error,
            creating = creating,
            onBack = onBack,
            onCopy = { link ->
                val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
                clipboard.setPrimaryClip(android.content.ClipData.newPlainText("Invite link", link))
                android.widget.Toast.makeText(context, "Invite link copied.", android.widget.Toast.LENGTH_SHORT).show()
            },
            onShare = { link ->
                val share = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(android.content.Intent.EXTRA_TEXT, link)
                }
                context.startActivity(android.content.Intent.createChooser(share, "Share invite link"))
            },
            onCreateNewLink = {
                if (!creating) {
                    onCreateBusyChange(true)
                    TdLibEngine.exportGroupInviteLink(chatId, createsJoinRequest = true) { success, value ->
                        onCreateBusyChange(false)
                        if (success) {
                            TdLibEngine.loadGroupInviteLinks(chatId)
                            android.widget.Toast.makeText(context, "Invite link created.", android.widget.Toast.LENGTH_SHORT).show()
                        } else {
                            android.widget.Toast.makeText(context, value, android.widget.Toast.LENGTH_LONG).show()
                        }
                    }
                }
            },
            onRevoke = onRevoke,
            onEdit = { row, name, expirationDate, approval ->
                TdLibEngine.editGroupInviteLink(chatId, row, name, expirationDate, approval) { success, message ->
                    android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_LONG).show()
                }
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
                    val share = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                        type = "image/png"
                        putExtra(android.content.Intent.EXTRA_STREAM, qrUri)
                        clipData = android.content.ClipData.newUri(context.contentResolver, "Group invite QR code", qrUri)
                        addFlags(android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    }
                    context.startActivity(android.content.Intent.createChooser(share, "Share QR Code"))
                }.onFailure { failure ->
                    android.widget.Toast.makeText(context, "Gagal berkongsi QR Code: " + (failure.message ?: "ralat"), android.widget.Toast.LENGTH_LONG).show()
                }
            }
        )
    }
}
