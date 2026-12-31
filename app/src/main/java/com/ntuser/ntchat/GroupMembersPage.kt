package com.ntuser.ntchat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Link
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

@Composable
internal fun GroupMembersPage(
    members: List<TelegramContactRow>,
    memberCount: Int,
    hideMembers: Boolean,
    canHideMembers: Boolean,
    loading: Boolean,
    error: String,
    searchResults: List<RemovedGroupUser>,
    searchMessage: String,
    inviteLink: String,
    actionBusy: Boolean,
    onBack: () -> Unit,
    onHideMembersChange: (Boolean) -> Unit,
    onSearch: (String) -> Unit,
    onAddMembers: (LongArray) -> Unit,
    onInviteLink: () -> Unit,
    onCopyInviteLink: () -> Unit
) {
    var searchOpen by remember { mutableStateOf(false) }
    var searchText by remember { mutableStateOf("") }
    var showAdd by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf(setOf<Long>()) }
    var showInvite by remember { mutableStateOf(false) }
    val bg = Color(0xFF101013)
    val card = Color(0xFF1B1B20)
    val purple = Color(0xFFC3A4FF)
    val muted = Color(0xFF9999A3)

    Column(Modifier.fillMaxSize().background(bg)) {
        Row(Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null, tint = Color.White) }
            if (searchOpen) {
                OutlinedTextField(
                    value = searchText, onValueChange = { searchText = it; onSearch(it) },
                    modifier = Modifier.weight(1f).height(52.dp), singleLine = true,
                    placeholder = { Text("Search members", color = muted) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                        focusedBorderColor = purple, unfocusedBorderColor = Color.Transparent
                    )
                )
            } else {
                Text("Members", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
            }
            IconButton(onClick = { searchOpen = !searchOpen; searchText = ""; if (!searchOpen) onSearch("") }) {
                Icon(Icons.Default.Search, null, tint = Color.White)
            }
        }
        Column(Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(15.dp)).background(card).padding(15.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Hide Members", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
                    Switch(checked = hideMembers, onCheckedChange = onHideMembersChange,
                        enabled = canHideMembers && !actionBusy,
                        colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = purple))
                }
                Row(verticalAlignment = Alignment.Top, modifier = Modifier.padding(top = 5.dp)) {
                    Icon(Icons.Default.Lock, null, tint = muted, modifier = Modifier.size(14.dp))
                    Text("Switch on to hide the list of members in this group. Admins will remain visible.",
                        color = muted, fontSize = 11.sp, lineHeight = 16.sp, modifier = Modifier.padding(start = 7.dp))
                }
                if (!canHideMembers) Text("Tetapan ini tidak tersedia atau akaun anda tiada kebenaran untuk mengubahnya.",
                    color = muted, fontSize = 10.sp, modifier = Modifier.padding(top = 7.dp))
            }
            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(15.dp)).background(card).padding(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Members", color = purple, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                    Text(memberCount.toString(), color = muted, fontSize = 12.sp)
                }
                Row(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = { showAdd = true; selected = emptySet(); onSearch("") },
                        enabled = !actionBusy, modifier = Modifier.weight(1f), contentPadding = PaddingValues(horizontal = 8.dp)) {
                        Icon(Icons.Default.PersonAdd, null, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(5.dp))
                        Text("Add Members", fontSize = 12.sp)
                    }
                    OutlinedButton(onClick = { showInvite = true; onInviteLink() },
                        enabled = !actionBusy, modifier = Modifier.weight(1f), contentPadding = PaddingValues(horizontal = 8.dp)) {
                        Icon(Icons.Default.Link, null, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(5.dp))
                        Text("Invite via Link", fontSize = 12.sp)
                    }
                }
                if (loading) CircularProgressIndicator(color = purple, modifier = Modifier.size(22.dp).align(Alignment.CenterHorizontally))
                if (error.isNotBlank()) Text(error, color = Color(0xFFFF858C), fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp))
                members.filter { !searchOpen || searchText.isBlank() || it.name.contains(searchText, ignoreCase = true) }.forEach { member ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(42.dp).clip(CircleShape).background(Color(0xFF51416E)), contentAlignment = Alignment.Center) {
                            Text(member.name.firstOrNull()?.uppercase() ?: "?", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Column(Modifier.weight(1f).padding(start = 11.dp)) {
                            Text(member.name, color = Color.White, fontSize = 14.sp)
                            val online = member.lastSeenTime > (System.currentTimeMillis() / 1000L)
                            Text(if (online) "online" else "member", color = if (online) Color(0xFF73C991) else muted, fontSize = 11.sp)
                        }
                    }
                }
                if (members.isEmpty() && !loading && error.isBlank()) Text("Tiada ahli untuk dipaparkan.", color = muted, fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp))
            }
        }
    }

    if (showAdd) AlertDialog(
        onDismissRequest = { showAdd = false },
        title = { Text("Add Members", color = Color.White) },
        text = {
            Column(Modifier.fillMaxWidth()) {
                OutlinedTextField(value = searchText, onValueChange = { searchText = it; onSearch(it) },
                    modifier = Modifier.fillMaxWidth(), singleLine = true, placeholder = { Text("Search name or username") })
                if (searchMessage.isNotBlank()) Text(searchMessage, color = muted, fontSize = 11.sp, modifier = Modifier.padding(top = 6.dp))
                Column(Modifier.heightIn(max = 280.dp).verticalScroll(rememberScrollState())) {
                    searchResults.forEach { user ->
                        Row(Modifier.fillMaxWidth().clickable {
                            selected = if (user.userId in selected) selected - user.userId else selected + user.userId
                        }.padding(vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = user.userId in selected, onCheckedChange = {
                                selected = if (it) selected + user.userId else selected - user.userId
                            })
                            Text(user.name, color = Color.White, fontSize = 13.sp)
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = { onAddMembers(selected.toLongArray()); showAdd = false }, enabled = selected.isNotEmpty() && !actionBusy) { Text("Add") } },
        dismissButton = { TextButton(onClick = { showAdd = false }) { Text("Cancel") } },
        containerColor = card
    )

    if (showInvite) AlertDialog(
        onDismissRequest = { showInvite = false },
        title = { Text("Invite via Link", color = Color.White) },
        text = { Text(if (inviteLink.isBlank()) "Menjana pautan jemputan..." else inviteLink, color = Color.White) },
        confirmButton = {
            Row {
                if (inviteLink.isNotBlank()) TextButton(onClick = onCopyInviteLink) { Text("Copy") }
                TextButton(onClick = { showInvite = false }) { Text("Close") }
            }
        },
        containerColor = card
    )
}
