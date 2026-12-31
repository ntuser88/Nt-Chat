package com.ntuser.ntchat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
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
internal fun GroupReactionsPage(
    selectedMode: String,
    selectedEmojis: List<String>,
    busy: Boolean,
    onBack: () -> Unit,
    onApply: (String, List<String>) -> Unit
) {
    var mode by remember(selectedMode) { mutableStateOf(selectedMode) }
    val chosen = remember(selectedEmojis) { mutableStateListOf<String>().apply { addAll(selectedEmojis) } }
    val options = listOf("All reactions", "Some reactions", "No reactions")
    val emojiOptions = listOf("👍", "❤️", "🔥", "🥰", "👏", "😁", "🤔", "🤯", "😱", "🤬", "😢", "🎉", "🤩", "🙏", "👌", "🕊️", "💯", "🤣", "💔", "⚡", "🍌", "💩", "👎", "🤮")

    Column(
        Modifier.fillMaxSize().background(Color(0xFF101114))
    ) {
        Row(
            Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, enabled = !busy) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Text(
                "Reactions",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f)
            )
            if (busy) {
                CircularProgressIndicator(
                    modifier = Modifier.size(21.dp).padding(end = 3.dp),
                    color = Color(0xFFC3A4FF),
                    strokeWidth = 2.dp
                )
            }
        }
        Column(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            options.forEach { option ->
                val active = mode == option
                Row(
                    Modifier.fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (active) Color(0xFF292333) else Color(0xFF1A1C21))
                        .clickable(enabled = !busy) {
                            mode = option
                            if (option == "All reactions" || option == "No reactions") {
                                onApply(option, emptyList())
                            }
                        }
                        .padding(horizontal = 14.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(option, color = if (active) Color(0xFFC3A4FF) else Color.White,
                        fontSize = 15.sp, modifier = Modifier.weight(1f))
                    if (active) {
                        Icon(Icons.Default.Check, contentDescription = "Selected",
                            tint = Color(0xFFC3A4FF), modifier = Modifier.size(20.dp))
                    }
                }
                Spacer(Modifier.height(8.dp))
            }

            Text(
                "Members of the group can use any emoji as reactions to messages.",
                color = Color(0xFF9A9BA3),
                fontSize = 13.sp,
                lineHeight = 19.sp,
                modifier = Modifier.padding(top = 9.dp, bottom = 12.dp)
            )

            if (mode == "Some reactions") {
                Text("Choose available reactions", color = Color(0xFFC3A4FF),
                    fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(bottom = 10.dp))
                Column(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFF1A1C21)).padding(12.dp)
                ) {
                    emojiOptions.chunked(4).forEach { rowEmojis ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            rowEmojis.forEach { emoji ->
                                val active = emoji in chosen
                                Box(
                                    Modifier.weight(1f).padding(3.dp).size(48.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (active) Color(0xFF3A304D) else Color(0xFF252830))
                                        .clickable(enabled = !busy) {
                                            if (active) chosen.remove(emoji) else chosen.add(emoji)
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(emoji, fontSize = 24.sp)
                                }
                            }
                            repeat(4 - rowEmojis.size) { Spacer(Modifier.weight(1f)) }
                        }
                    }
                }
                Text("${chosen.size} reactions selected", color = Color(0xFF9A9BA3),
                    fontSize = 12.sp, modifier = Modifier.padding(top = 9.dp))
                Button(
                    onClick = { onApply("Some reactions", chosen.toList()) },
                    enabled = !busy && chosen.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth().padding(top = 14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC3A4FF), contentColor = Color(0xFF17131F)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Save", fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}
