package com.ntuser.ntchat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalFoundationApi::class)
@Composable
internal fun GroupAdministratorsPage(
    admins: List<TelegramContactRow>,
    antiSpamEnabled: Boolean,
    antiSpamCanChange: Boolean,
    loading: Boolean,
    error: String,
    searchResults: List<RemovedGroupUser>,
    searchMessage: String,
    actionBusy: Boolean,
    onBack: () -> Unit,
    onAntiSpamChange: (Boolean) -> Unit,
    onSearch: (String) -> Unit,
    onAddAdmin: (Long) -> Unit,
    onDemoteAdmin: (Long) -> Unit
) {
    var showAddAdmin by remember { mutableStateOf(false) }
    var query by remember { mutableStateOf("") }
    val bg = Color(0xFF0F0F11)
    val card = Color(0xFF19191D)
    val purple = Color(0xFFC3A4FF)
    val muted = Color(0xFF9999A3)

    Column(Modifier.fillMaxSize().background(bg)) {
        Row(Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null, tint = Color.White) }
            Text("Administrators", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        }
        Column(Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(15.dp)).background(card).padding(15.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Shield, null, tint = purple, modifier = Modifier.size(23.dp))
                    Text("Aggressive Anti-Spam", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium,
                        modifier = Modifier.weight(1f).padding(start = 11.dp))
                    Switch(checked = antiSpamEnabled, onCheckedChange = onAntiSpamChange,
                        enabled = antiSpamCanChange && !actionBusy,
                        colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = purple))
                }
                Row(verticalAlignment = Alignment.Top, modifier = Modifier.padding(top = 5.dp)) {
                    Icon(Icons.Default.Lock, null, tint = muted, modifier = Modifier.size(14.dp))
                    Text("Telegram will filter more spam, but may occasionally affect ordinary messages. You can report False Positives in Recent Actions.",
                        color = muted, fontSize = 11.sp, lineHeight = 16.sp, modifier = Modifier.padding(start = 7.dp))
                }
                if (!antiSpamCanChange) Text("Tetapan ini tidak boleh diubah oleh akaun anda atau tidak disokong untuk group ini.",
                    color = muted, fontSize = 10.sp, modifier = Modifier.padding(top = 7.dp))
            }

            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(15.dp)).background(card).padding(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Admins", color = purple, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                    TextButton(onClick = { showAddAdmin = true; query = ""; onSearch("") }, enabled = !actionBusy) {
                        Text("Add Admin", color = purple, fontSize = 13.sp)
                    }
                }
                if (loading) CircularProgressIndicator(color = purple, modifier = Modifier.size(22.dp).align(Alignment.CenterHorizontally))
                if (error.isNotBlank()) Text(error, color = Color(0xFFFF858C), fontSize = 12.sp)
                admins.forEach { admin ->
                    Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                        .combinedClickable(onClick = {}, onLongClick = {
                            if (!admin.isOwner && admin.canBeEdited && !actionBusy) onDemoteAdmin(admin.userId)
                        }).padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(42.dp).clip(CircleShape).background(if (admin.isOwner) Color(0xFF7952D8) else Color(0xFF3D344D)),
                            contentAlignment = Alignment.Center) {
                            Text(admin.name.take(1).uppercase(), color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Column(Modifier.weight(1f).padding(start = 11.dp)) {
                            Text(admin.name, color = Color.White, fontSize = 14.sp)
                            Text(if (admin.isOwner) "Owner" else "Admin", color = if (admin.isOwner) purple else Color(0xFFFFC16C), fontSize = 11.sp)
                        }
                    }
                }
                if (admins.isEmpty() && !loading && error.isBlank()) Text("Tiada pentadbir ditemui.", color = muted, fontSize = 12.sp)
                Text("You can add admins to help you manage your group. Press and hold to remove them.",
                    color = muted, fontSize = 11.sp, lineHeight = 16.sp, modifier = Modifier.padding(top = 8.dp))
            }
        }
    }

    if (showAddAdmin) {
        AlertDialog(
            onDismissRequest = { showAddAdmin = false },
            title = { Text("Add Admin", color = Color.White) },
            text = {
                Column(Modifier.fillMaxWidth()) {
                    OutlinedTextField(value = query, onValueChange = { query = it }, modifier = Modifier.fillMaxWidth(),
                        singleLine = true, label = { Text("Search members") }, trailingIcon = {
                            IconButton(onClick = { onSearch(query) }) { Icon(Icons.Default.Search, null, tint = purple) }
                        })
                    Column(Modifier.heightIn(max = 300.dp).verticalScroll(rememberScrollState())) {
                        if (searchMessage.isNotBlank()) Text(searchMessage, color = muted, fontSize = 11.sp)
                        searchResults.forEach { member ->
                            Row(Modifier.fillMaxWidth().clickable(enabled = !actionBusy) { onAddAdmin(member.userId); showAddAdmin = false }
                                .padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                                Text(member.name, color = Color.White, fontSize = 13.sp, modifier = Modifier.weight(1f))
                                Text("Add", color = purple, fontSize = 12.sp)
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { onSearch(query) }) { Text("Search", color = purple) } },
            dismissButton = { TextButton(onClick = { showAddAdmin = false }) { Text("Close", color = muted) } },
            containerColor = card
        )
    }
}
