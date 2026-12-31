package com.ntuser.ntchat

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PersonRemove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

internal data class RemovedGroupUser(val userId: Long, val name: String, val username: String = "")

@Composable
internal fun RemovedUsersPage(
    chatId: Long,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val accent = Color(0xFFC3A4FF)
    var removed by remember(chatId) { mutableStateOf<List<RemovedGroupUser>>(emptyList()) }
    var loading by remember(chatId) { mutableStateOf(true) }
    var error by remember(chatId) { mutableStateOf<String?>(null) }
    var showPicker by remember { mutableStateOf(false) }
    var query by remember { mutableStateOf("") }
    var candidates by remember { mutableStateOf<List<RemovedGroupUser>>(emptyList()) }
    var searching by remember { mutableStateOf(false) }
    var actionBusy by remember { mutableStateOf(false) }

    fun refresh() {
        loading = true
        TdLibEngine.loadRemovedGroupUsers(chatId) { rows, message ->
            removed = rows
            error = message
            loading = false
        }
    }

    LaunchedEffect(chatId) { refresh() }

    Column(Modifier.fillMaxSize().background(Color(0xFF101114))) {
        Row(Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack, enabled = !actionBusy) { Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White) }
            Text("Removed Users", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
        }
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
                .clip(RoundedCornerShape(12.dp)).background(Color(0xFF24202E))
                .clickable(enabled = !actionBusy) { showPicker = true; query = ""; candidates = emptyList() }
                .padding(horizontal = 14.dp, vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.PersonRemove, contentDescription = null, tint = accent)
            Spacer(Modifier.width(10.dp))
            Text("Remove User", color = accent, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
        }
        when {
            loading -> Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = accent)
            }
            error != null -> Box(Modifier.fillMaxWidth().weight(1f).padding(24.dp), contentAlignment = Alignment.Center) {
                Text(error.orEmpty(), color = Color(0xFFFF9A9A), fontSize = 13.sp)
            }
            removed.isEmpty() -> Box(Modifier.fillMaxWidth().weight(1f).padding(horizontal = 28.dp), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.PersonRemove, contentDescription = null, tint = Color(0xFF77737F), modifier = Modifier.size(42.dp))
                    Text("No removed users", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(top = 12.dp))
                    Text("Users removed from the group by admins can't rejoin via invite links.",
                        color = Color(0xFF92929A), fontSize = 12.sp, lineHeight = 18.sp,
                        modifier = Modifier.padding(top = 7.dp))
                }
            }
            else -> LazyColumn(Modifier.fillMaxSize().padding(horizontal = 14.dp)) {
                items(removed, key = { it.userId }) { user ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(42.dp).clip(CircleShape).background(Color(0xFF332B42)), contentAlignment = Alignment.Center) {
                            Text(user.name.take(1).uppercase(), color = accent, fontWeight = FontWeight.Bold)
                        }
                        Column(Modifier.weight(1f).padding(start = 11.dp)) {
                            Text(user.name, color = Color.White, fontSize = 14.sp)
                            if (user.username.isNotBlank()) Text("@${user.username}", color = Color(0xFF92929A), fontSize = 11.sp)
                        }
                        TextButton(enabled = !actionBusy, onClick = {
                            actionBusy = true
                            TdLibEngine.restoreRemovedGroupUser(chatId, user.userId) { success, message ->
                                actionBusy = false
                                Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                                if (success) refresh()
                            }
                        }) { Text("Unban", color = accent) }
                    }
                    HorizontalDivider(color = Color.White.copy(alpha = .07f))
                }
            }
        }
    }

    if (showPicker) {
        AlertDialog(
            onDismissRequest = { if (!actionBusy) showPicker = false },
            containerColor = Color(0xFF1B1B20),
            title = { Text("Remove User", color = Color.White) },
            text = {
                Column(Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = query,
                        onValueChange = { value ->
                            query = value
                            searching = true
                            TdLibEngine.searchGroupMembersForRemoval(chatId, value) { rows, message ->
                                candidates = rows
                                searching = false
                                if (message != null) error = message
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        placeholder = { Text("Search group members") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = accent) },
                        colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                            focusedBorderColor = accent, unfocusedBorderColor = Color(0xFF494650), cursorColor = accent)
                    )
                    if (searching) LinearProgressIndicator(Modifier.fillMaxWidth().padding(top = 10.dp), color = accent)
                    LazyColumn(Modifier.fillMaxWidth().heightIn(max = 300.dp)) {
                        items(candidates, key = { it.userId }) { user ->
                            Row(Modifier.fillMaxWidth().clickable(enabled = !actionBusy) {
                                actionBusy = true
                                TdLibEngine.removeGroupUser(chatId, user.userId) { success, message ->
                                    actionBusy = false
                                    Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                                    if (success) {
                                        showPicker = false
                                        refresh()
                                    }
                                }
                            }.padding(vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text(user.name, color = Color.White, fontSize = 14.sp)
                                    if (user.username.isNotBlank()) Text("@${user.username}", color = Color(0xFF92929A), fontSize = 11.sp)
                                }
                                Text("Remove", color = Color(0xFFFF9298), fontSize = 12.sp)
                            }
                            HorizontalDivider(color = Color.White.copy(alpha = .06f))
                        }
                    }
                    if (!searching && candidates.isEmpty()) Text("Search and select a member to remove.", color = Color(0xFF92929A), fontSize = 12.sp, modifier = Modifier.padding(top = 10.dp))
                }
            },
            confirmButton = { TextButton(onClick = { showPicker = false }, enabled = !actionBusy) { Text("Close", color = accent) } }
        )
    }
}
