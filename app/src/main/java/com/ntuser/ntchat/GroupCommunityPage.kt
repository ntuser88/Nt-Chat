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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

@Composable
internal fun GroupCommunityPage(
    chatId: Long,
    onBack: () -> Unit,
    onCreateCommunity: () -> Unit
) {
    val context = LocalContext.current
    val accountName = TdLibEngine.accountInfoState.value?.name.orEmpty()
    val initials = remember(accountName) {
        accountName.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
            .take(2).mapNotNull { it.firstOrNull()?.uppercaseChar() }.joinToString("")
            .ifBlank { "P" }
    }
    val candidates = TdLibEngine.chatsState.value
        .filter { it.isGroup && it.id != chatId }
        .distinctBy { it.id }

    Dialog(
        onDismissRequest = onBack,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
    ) {
        Column(
            Modifier.fillMaxSize().background(Color(0xFF09090B))
                .padding(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 12.dp)
        ) {
            Box(Modifier.fillMaxWidth().height(48.dp), contentAlignment = Alignment.CenterStart) {
                Box(
                    Modifier.size(40.dp).clip(CircleShape).background(Color(0xFF202027))
                        .clickable(onClick = onBack),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                }
            }

            Spacer(Modifier.height(22.dp))
            Box(Modifier.size(82.dp), contentAlignment = Alignment.Center) {
                Box(
                    Modifier.offset(x = 5.dp, y = 5.dp).size(74.dp)
                        .clip(RoundedCornerShape(22.dp)).background(Color(0xFF70475E))
                )
                Box(
                    Modifier.size(74.dp).clip(RoundedCornerShape(22.dp))
                        .background(Color(0xFFFF91B5)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(initials, color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(Modifier.height(18.dp))
            Text("Community", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
            Text(
                "Make your group part of a community with multiple related chats.",
                color = Color(0xFF96969F), fontSize = 14.sp, lineHeight = 20.sp,
                modifier = Modifier.padding(top = 8.dp, bottom = 24.dp)
            )

            Row(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFF1B1B21)).clickable(onClick = onCreateCommunity)
                    .padding(horizontal = 16.dp, vertical = 18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    Modifier.size(42.dp).clip(RoundedCornerShape(13.dp)).background(Color(0xFF30263C)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, tint = Color(0xFFC7A5FF), modifier = Modifier.size(25.dp))
                }
                Text(
                    "Create Community", color = Color(0xFFC7A5FF), fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(start = 14.dp)
                )
            }

            Spacer(Modifier.height(26.dp))
            Text(
                "Add to an existing community", color = Color(0xFFC7A5FF),
                fontSize = 14.sp, fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(start = 2.dp, bottom = 12.dp)
            )

            if (candidates.isEmpty()) {
                Text(
                    "No other groups are available.",
                    color = Color(0xFF777780), fontSize = 13.sp,
                    modifier = Modifier.padding(start = 2.dp, top = 8.dp)
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(candidates, key = { it.id }) { community ->
                        Row(
                            Modifier.fillMaxWidth().clip(RoundedCornerShape(15.dp))
                                .background(Color(0xFF19191F))
                                .clickable {
                                    Toast.makeText(
                                        context,
                                        "Pemilihan komuniti akan disambungkan selepas fungsi pautan komuniti tersedia.",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                                .padding(horizontal = 14.dp, vertical = 13.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                Modifier.size(48.dp).clip(CircleShape).background(Color(0xFF303036)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Groups, contentDescription = null, tint = Color.White, modifier = Modifier.size(25.dp))
                            }
                            Column(Modifier.weight(1f).padding(start = 12.dp)) {
                                Text(
                                    community.title, color = Color.White, fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold, maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text("Group", color = Color(0xFF92929B), fontSize = 12.sp, modifier = Modifier.padding(top = 3.dp))
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.weight(1f))
        }
    }
}
