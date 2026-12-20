package com.ntuser.ntchat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val AppBackground = Color(0xFF0B1220)
private val PanelColor = Color(0xFF172338)
private val AccentColor = Color(0xFF25A8E0)
private val MutedText = Color(0xFF91A4BC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        TdLibEngine.start(applicationContext)
        setContent { MaterialTheme { NtChatApp(tdlibStatus) } }
    }
}

@Composable
private fun NtChatApp() {
    val tdlibStatus by TdLibEngine.statusState
    var selectedTab by remember { mutableIntStateOf(0) }
    Surface(Modifier.fillMaxSize(), color = AppBackground, contentColor = Color.White) {
        Column(Modifier.fillMaxSize()) {
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 22.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    Modifier.size(44.dp).clip(RoundedCornerShape(15.dp)).background(AccentColor),
                    contentAlignment = Alignment.Center
                ) { Icon(Icons.Default.Chat, contentDescription = null, tint = Color.White) }
                Column(Modifier.padding(start = 12.dp)) {
                    Text("NT-CHAT", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text("Your chat, your connection", fontSize = 12.sp, color = MutedText)
                    Text(tdlibStatus, fontSize = 10.sp, color = AccentColor)
                }
            }
            when (selectedTab) {
                0 -> ChatsScreen()
                1 -> SimpleScreen("Contacts", "Kenalan Telegram akan dipaparkan di sini.")
                2 -> SimpleScreen("Groups", "Group dan channel akan dipaparkan di sini.")
                else -> SimpleScreen("Settings", "Tetapan aplikasi NT-CHAT.")
            }
            Spacer(Modifier.weight(1f))
            NavigationBar(containerColor = PanelColor) {
                NavigationBarItem(selectedTab == 0, { selectedTab = 0 }, icon = { Icon(Icons.Default.Chat, null) }, label = { Text("Chats") })
                NavigationBarItem(selectedTab == 1, { selectedTab = 1 }, icon = { Icon(Icons.Default.Person, null) }, label = { Text("Contacts") })
                NavigationBarItem(selectedTab == 2, { selectedTab = 2 }, icon = { Icon(Icons.Default.Groups, null) }, label = { Text("Groups") })
                NavigationBarItem(selectedTab == 3, { selectedTab = 3 }, icon = { Icon(Icons.Default.Settings, null) }, label = { Text("Settings") })
            }
        }
    }
}

@Composable
private fun ChatsScreen() {
    val samples = listOf(
        "Saved Messages" to "Simpan mesej penting di sini",
        "NT-CHAT" to "Selamat datang ke NT-CHAT!",
        "Telegram Updates" to "Paparan chat akan disambungkan ke TDLib"
    )
    Column(Modifier.fillMaxWidth()) {
        Text("Messages", Modifier.padding(start = 20.dp, bottom = 12.dp), color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
        LazyColumn {
            items(samples) { item ->
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(Modifier.size(52.dp).clip(CircleShape).background(PanelColor), contentAlignment = Alignment.Center) {
                        Text(item.first.take(1), color = AccentColor, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                    Column(Modifier.weight(1f).padding(start = 13.dp), verticalArrangement = Arrangement.Center) {
                        Text(item.first, color = Color.White, fontWeight = FontWeight.SemiBold)
                        Text(item.second, color = MutedText, fontSize = 13.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun SimpleScreen(title: String, description: String) {
    Column(Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text(description, Modifier.padding(top = 8.dp), color = MutedText)
    }
}
