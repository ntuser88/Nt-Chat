package com.ntuser.ntchat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
internal fun GroupRecentActionsPage(
    actions: List<TelegramGroupActionRow>,
    loading: Boolean,
    error: String,
    onBack: () -> Unit,
    onSettings: () -> Unit,
    onHelp: () -> Unit
) {
    val background = Color(0xFF101014)
    val card = Color(0xFF25232D)
    val purple = Color(0xFFC6A6FF)
    val muted = Color(0xFF96939F)

    Box(Modifier.fillMaxSize().background(background)) {
        Column(
            Modifier.fillMaxSize().padding(horizontal = 15.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                Modifier.fillMaxWidth().height(66.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.size(42.dp).clip(CircleShape).background(Color(0xFF24232A))
                ) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                }
                Spacer(Modifier.width(9.dp))
                Row(
                    Modifier.weight(1f).clip(RoundedCornerShape(28.dp)).background(Color(0xFF24232A)).padding(horizontal = 10.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(Modifier.size(37.dp).clip(CircleShape).background(Color(0xFFE98CB8)), contentAlignment = Alignment.Center) {
                        Text("P", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    }
                    Column(Modifier.weight(1f).padding(start = 9.dp)) {
                        Text("pemilik akaun support", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
                        Text("All actions", color = muted, fontSize = 11.sp)
                    }
                }
            }

            if (loading) {
                Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = purple)
                }
            } else if (actions.isEmpty() && error.isBlank()) {
                Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Column(
                        Modifier.fillMaxWidth().padding(horizontal = 20.dp).clip(RoundedCornerShape(22.dp)).background(card).padding(horizontal = 22.dp, vertical = 28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(Modifier.size(54.dp).clip(CircleShape).background(Color(0xFF3A3546)), contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Assignment, contentDescription = null, tint = Color.White, modifier = Modifier.size(28.dp))
                        }
                        Text("No actions here yet", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center, modifier = Modifier.padding(top = 17.dp))
                        Text(
                            "The group's members and admins have not taken any service actions in the last 48 hours.",
                            color = Color(0xFFB2AFBA), fontSize = 12.sp, lineHeight = 18.sp,
                            textAlign = TextAlign.Center, modifier = Modifier.padding(top = 9.dp)
                        )
                    }
                }
            } else if (error.isNotBlank()) {
                Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text(error, color = Color(0xFFFF9A9A), fontSize = 13.sp, textAlign = TextAlign.Center)
                }
            } else {
                LazyColumn(
                    Modifier.weight(1f).fillMaxWidth(),
                    contentPadding = PaddingValues(top = 10.dp, bottom = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(9.dp)
                ) {
                    items(actions, key = { it.id }) { item ->
                        Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(13.dp)).background(card).padding(13.dp)) {
                            Text(item.action, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                            Text(item.actorName, color = purple, fontSize = 12.sp, modifier = Modifier.padding(top = 5.dp))
                            Text(
                                SimpleDateFormat("dd MMM, HH:mm", Locale.getDefault()).format(Date(item.date * 1000L)),
                                color = muted, fontSize = 10.sp, modifier = Modifier.padding(top = 3.dp)
                            )
                        }
                    }
                }
            }

            Row(
                Modifier.fillMaxWidth().height(62.dp).padding(bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                FilledTonalButton(
                    onClick = onSettings,
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.filledTonalButtonColors(containerColor = Color(0xFF292631), contentColor = purple)
                ) {
                    Icon(Icons.Default.Settings, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(7.dp))
                    Text("Settings", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                }
                Spacer(Modifier.width(12.dp))
                IconButton(
                    onClick = onHelp,
                    modifier = Modifier.size(38.dp).clip(CircleShape).background(Color(0xFF292631))
                ) {
                    Icon(Icons.Default.HelpOutline, contentDescription = "Help", tint = purple)
                }
            }
        }

        Column(
            Modifier.align(Alignment.Center).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("✦   ♡   ☁     ◇     ♧", color = Color.White.copy(alpha = .025f), fontSize = 25.sp)
        }
    }
}
