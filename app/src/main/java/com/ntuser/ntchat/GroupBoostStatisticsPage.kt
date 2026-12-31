package com.ntuser.ntchat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Share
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

@Composable
internal fun GroupBoostStatisticsPage(
    stats: TelegramGroupBoostStatistics?,
    loading: Boolean,
    error: String,
    onBack: () -> Unit,
    onBoost: () -> Unit,
    onGiveaway: () -> Unit,
    onFeatures: () -> Unit,
    onCopy: () -> Unit,
    onShare: () -> Unit
) {
    val background = Color(0xFF101014)
    val card = Color(0xFF1B1B22)
    val purple = Color(0xFFC4A2FF)
    val muted = Color(0xFF96939F)
    val level = stats?.level ?: 0
    val boostCount = stats?.boostCount ?: 0
    val next = stats?.nextLevelBoostCount ?: 0
    val current = stats?.currentLevelBoostCount ?: 0
    val progress = if (next > 0) (current.toFloat() / (current + next).toFloat()).coerceIn(0f, 1f) else if (level > 0) 1f else 0f

    @Composable
    fun StatCard(value: String, label: String, modifier: Modifier) {
        Column(
            modifier.clip(RoundedCornerShape(14.dp)).background(card).padding(horizontal = 13.dp, vertical = 15.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(value, color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
            Text(label, color = muted, fontSize = 11.sp, lineHeight = 15.sp, modifier = Modifier.padding(top = 5.dp))
        }
    }

    Column(Modifier.fillMaxSize().background(background)) {
        Row(
            Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Spacer(Modifier.weight(1f))
            Row(
                Modifier.clip(RoundedCornerShape(30.dp)).background(Color.White).padding(horizontal = 13.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Bolt, contentDescription = null, tint = Color(0xFF8D55E8), modifier = Modifier.size(17.dp))
                Text("  $boostCount", color = Color(0xFF292431), fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(8.dp))
        }

        Column(
            Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text("Level $level", color = muted, fontSize = 11.sp)
                Spacer(Modifier.weight(1f))
                Text("Level ${level + 1}", color = muted, fontSize = 11.sp)
            }
            LinearProgressIndicator(
                progress = progress,
                modifier = Modifier.fillMaxWidth().height(6.dp).clip(CircleShape),
                color = purple,
                trackColor = Color(0xFF34313C)
            )

            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Boosts for Groups", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                Text(
                    "Members of your group can boost it so that it levels up and gets exclusive features.",
                    color = muted, fontSize = 12.sp, lineHeight = 17.sp, textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 7.dp, start = 8.dp, end = 8.dp)
                )
            }

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                ActionButton("Boost", Icons.Default.Bolt, Modifier.weight(1f), onBoost)
                ActionButton("Giveaway", Icons.Default.CardGiftcard, Modifier.weight(1f), onGiveaway)
                ActionButton("Features", Icons.Default.Info, Modifier.weight(1f), onFeatures)
            }

            Text("Overview", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatCard(level.toString(), "Level", Modifier.weight(1f))
                StatCard("~${stats?.premiumMemberCount ?: 0} ${"%.0f".format(stats?.premiumMemberPercentage ?: 0.0)}%", "Premium members", Modifier.weight(1f))
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatCard(boostCount.toString(), "Active Boosts", Modifier.weight(1f))
                StatCard(if (next > 0) next.toString() else "0", "Boosts to level up", Modifier.weight(1f))
            }

            Column(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(15.dp)).background(card).padding(17.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("$boostCount Boosts", color = purple, fontSize = 11.sp, fontWeight = FontWeight.Bold,
                    modifier = Modifier.clip(RoundedCornerShape(20.dp)).background(purple.copy(alpha = .13f)).padding(horizontal = 12.dp, vertical = 6.dp))
                Spacer(Modifier.height(17.dp))
                if (loading) {
                    CircularProgressIndicator(color = purple, modifier = Modifier.size(25.dp), strokeWidth = 2.dp)
                } else if (boostCount == 0) {
                    Text("No users currently boost your group", color = Color.White, fontSize = 13.sp, textAlign = TextAlign.Center)
                } else {
                    Text("$boostCount users currently boost your group", color = Color.White, fontSize = 13.sp, textAlign = TextAlign.Center)
                }
                if (error.isNotBlank()) {
                    Text(error, color = Color(0xFFFF9A9A), fontSize = 11.sp, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 9.dp))
                }
            }

            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(15.dp)).background(card).padding(15.dp)) {
                    Text("Link for boosting", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    Text(
                        stats?.boostUrl?.ifBlank { "Boost link is not available" } ?: "Loading boost link…",
                        color = purple, fontSize = 12.sp, modifier = Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 13.dp)
                    )
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        FilledTonalButton(onClick = onCopy, enabled = !stats?.boostUrl.isNullOrBlank(), modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.filledTonalButtonColors(containerColor = purple, contentColor = Color(0xFF241B31))) {
                            Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Copy")
                        }
                        FilledTonalButton(onClick = onShare, enabled = !stats?.boostUrl.isNullOrBlank(), modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.filledTonalButtonColors(containerColor = purple, contentColor = Color(0xFF241B31))) {
                            Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Share")
                        }
                    }
                }
                Text("Share this link with your members to get more boosts.", color = muted, fontSize = 11.sp, lineHeight = 15.sp,
                    textAlign = TextAlign.Center, modifier = Modifier.padding(top = 9.dp, start = 12.dp, end = 12.dp))
            }

            Row(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(15.dp)).background(card).clickable(onClick = onGiveaway).padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(Modifier.size(42.dp).clip(RoundedCornerShape(12.dp)).background(purple.copy(alpha = .15f)), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.CardGiftcard, contentDescription = null, tint = purple, modifier = Modifier.size(23.dp))
                }
                Column(Modifier.weight(1f).padding(start = 12.dp)) {
                    Text("Get Boosts via Gifts", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    Text("Get more boosts for your group by gifting Premium to your members.", color = muted, fontSize = 11.sp, lineHeight = 15.sp,
                        modifier = Modifier.padding(top = 5.dp))
                }
            }
            if (loading) Spacer(Modifier.height(8.dp))
            Spacer(Modifier.height(14.dp))
        }
    }
}

@Composable
private fun ActionButton(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier,
    onClick: () -> Unit
) {
    FilledTonalButton(
        onClick = onClick,
        modifier = modifier.height(43.dp),
        contentPadding = PaddingValues(horizontal = 5.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.filledTonalButtonColors(containerColor = Color(0xFF30243F), contentColor = Color(0xFFC4A2FF))
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(4.dp))
        Text(label, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
    }
}
