package com.ntuser.ntchat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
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
internal fun GroupAddMembersPage(
    contacts: List<TelegramContactRow>,
    existingMemberIds: Set<Long>,
    loading: Boolean,
    error: String,
    actionBusy: Boolean,
    onBack: () -> Unit,
    onInviteViaLink: () -> Unit,
    onAddMembers: (LongArray) -> Unit
) {
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf(setOf<Long>()) }
    val bg = Color(0xFF101013)
    val card = Color(0xFF1C1C22)
    val purple = Color(0xFFC3A4FF)
    val muted = Color(0xFF9999A3)
    val visibleContacts = remember(contacts, query) {
        contacts.filter { query.isBlank() || it.name.contains(query, true) || it.username.contains(query, true) }
    }

    Box(Modifier.fillMaxSize().background(bg)) {
        Column(Modifier.fillMaxSize()) {
        Row(
            Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, enabled = !actionBusy) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Text("Add Members", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        }

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            singleLine = true,
            placeholder = { Text("Search for people...", color = muted, fontSize = 14.sp) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = muted) },
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                focusedBorderColor = purple, unfocusedBorderColor = Color.Transparent,
                focusedContainerColor = card, unfocusedContainerColor = card,
                cursorColor = purple
            )
        )

        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 5.dp)
                .clip(RoundedCornerShape(13.dp)).background(card)
                .clickable(enabled = !actionBusy, onClick = onInviteViaLink)
                .padding(horizontal = 15.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Link, contentDescription = null, tint = purple, modifier = Modifier.size(22.dp))
            Text("Invite to Group via Link", color = purple, fontSize = 14.sp, fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f).padding(start = 12.dp))
            Box(Modifier.width(3.dp).height(24.dp).clip(RoundedCornerShape(4.dp)).background(Color(0xFF66666F)))
        }

        Text("Contacts", color = purple, fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(start = 18.dp, top = 15.dp, bottom = 5.dp))

        if (loading) {
            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = purple)
            }
        } else if (error.isNotBlank()) {
            Box(Modifier.weight(1f).fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                Text(error, color = Color(0xFFFF858C), fontSize = 13.sp)
            }
        } else {
            LazyColumn(Modifier.weight(1f).fillMaxWidth(), contentPadding = PaddingValues(bottom = 88.dp)) {
                items(visibleContacts, key = { it.userId }) { contact ->
                    val alreadyAdded = contact.userId in existingMemberIds
                    val isSelected = contact.userId in selected
                    Row(
                        Modifier.fillMaxWidth().clickable(enabled = !alreadyAdded && !actionBusy) {
                            selected = if (isSelected) selected - contact.userId else selected + contact.userId
                        }.padding(horizontal = 17.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(Modifier.size(46.dp), contentAlignment = Alignment.Center) {
                            Box(Modifier.size(44.dp).clip(CircleShape)
                                .background(Color(0xFF51416E)), contentAlignment = Alignment.Center) {
                                Text(contact.name.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
                                    .take(2).joinToString("") { it.take(1).uppercase() }.ifBlank { "?" },
                                    color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            }
                            if (alreadyAdded || isSelected) {
                                Box(Modifier.size(18.dp).align(Alignment.BottomEnd).clip(CircleShape)
                                    .background(if (alreadyAdded) Color(0xFF303038) else purple),
                                    contentAlignment = Alignment.Center) {
                                    Icon(Icons.Default.Check, contentDescription = null,
                                        tint = if (alreadyAdded) Color.White else Color(0xFF17131F),
                                        modifier = Modifier.size(12.dp))
                                }
                            }
                        }
                        Column(Modifier.weight(1f).padding(start = 12.dp)) {
                            Text(contact.name, color = if (alreadyAdded) muted else Color.White, fontSize = 14.sp,
                                fontWeight = FontWeight.Medium)
                            Text(lastSeenLabel(contact.lastSeenTime), color = muted, fontSize = 11.sp,
                                modifier = Modifier.padding(top = 3.dp))
                        }
                        if (alreadyAdded) {
                            Text("Added", color = muted, fontSize = 11.sp)
                        } else if (isSelected) {
                            Icon(Icons.Default.Check, contentDescription = "Selected", tint = purple)
                        }
                    }
                }
                if (visibleContacts.isEmpty()) {
                    item {
                        Text(if (query.isBlank()) "No contacts available." else "No people found.",
                            color = muted, fontSize = 13.sp, modifier = Modifier.padding(20.dp))
                    }
                }
            }
        }

        }
        if (selected.isNotEmpty()) {
            FloatingActionButton(
                onClick = { onAddMembers(selected.toLongArray()) },
                modifier = Modifier.align(Alignment.BottomEnd).padding(end = 20.dp, bottom =  40.dp),
                shape = CircleShape,
                containerColor = Color(0xFF25C76A),
                contentColor = Color.White
            ) {
                if (actionBusy) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = Color.White,
                        strokeWidth = 2.dp
                    )
                } else {
                    Icon(
                        Icons.Default.Check,
                        contentDescription = "Add ${selected.size} members",
                        modifier = Modifier.size(27.dp),
                        tint = Color.White
                    )
                }
            }
        }
    }
}

private fun lastSeenLabel(timestamp: Long): String {
    if (timestamp <= 0L) return "last seen a long time ago"
    val now = System.currentTimeMillis() / 1000L
    if (timestamp > now) return "online"
    val age = now - timestamp
    return when {
        age < 60 -> "last seen just now"
        age < 3600 -> "last seen ${age / 60} minutes ago"
        age < 86400 -> "last seen ${age / 3600} hours ago"
        age < 604800 -> "last seen ${age / 86400} days ago"
        else -> "last seen recently"
    }
}
