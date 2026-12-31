package com.ntuser.ntchat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun ReactionsPage(
    selected: String,
    onBack: () -> Unit,
    onSelect: (String) -> Unit
) {
    val background = Color(0xFF0F0F11)
    val card = Color(0xFF19191D)
    val purple = Color(0xFFC3A4FF)
    val options = listOf("All reactions", "Some reactions", "No reactions")

    Column(Modifier.fillMaxSize().background(background)) {
        Row(
            Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier.size(44.dp).clip(CircleShape).clickable(onClick = onBack),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Text("Reactions", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        }

        Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(top = 14.dp)) {
            Column(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(card).padding(horizontal = 16.dp)
            ) {
                options.forEachIndexed { index, option ->
                    Row(
                        Modifier.fillMaxWidth().clickable { onSelect(option) }.padding(vertical = 17.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(option, color = Color.White, fontSize = 15.sp, modifier = Modifier.weight(1f))
                        if (selected == option) {
                            Box(
                                Modifier.size(23.dp).clip(CircleShape).background(purple),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Check, contentDescription = "Selected", tint = Color(0xFF17121F), modifier = Modifier.size(16.dp))
                            }
                        } else {
                            Box(Modifier.size(23.dp).clip(CircleShape).background(Color.Transparent))
                        }
                    }
                    if (index != options.lastIndex) {
                        Spacer(Modifier.fillMaxWidth().height(1.dp).background(Color.White.copy(alpha = .07f)))
                    }
                }
            }
            val description = when (selected) {
                "Some reactions" -> "Members of the group can use only the reactions selected by the group admins."
                "No reactions" -> "Members of the group cannot react to messages."
                else -> "Members of the group can use any emoji as reactions to messages."
            }
            Text(
                description,
                color = Color(0xFF92929A),
                fontSize = 12.sp,
                lineHeight = 17.sp,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp)
            )
        }
    }
}


@Composable
internal fun GroupReactionsDialog(
    visible: Boolean,
    selected: String,
    onDismiss: () -> Unit,
    onSelect: (String) -> Unit
) {
    if (!visible) return
    androidx.compose.ui.window.Dialog(
        onDismissRequest = onDismiss,
        properties = androidx.compose.ui.window.DialogProperties(usePlatformDefaultWidth = false)
    ) {
        ReactionsPage(
            selected = selected,
            onBack = onDismiss,
            onSelect = onSelect
        )
    }
}
