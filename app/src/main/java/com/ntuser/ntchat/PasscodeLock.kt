package com.ntuser.ntchat

import android.content.Context
import android.util.Base64
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.security.MessageDigest
import java.security.SecureRandom
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec

internal object NtPasscodeStore {
    private const val PREFS = "ntchat_passcode"
    private const val SALT = "salt"
    private const val HASH = "hash"

    fun isEnabled(context: Context): Boolean =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).contains(HASH)

    fun set(context: Context, pin: String) {
        val salt = ByteArray(16).also { SecureRandom().nextBytes(it) }
        val hash = derive(pin, salt)
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
            .putString(SALT, Base64.encodeToString(salt, Base64.NO_WRAP))
            .putString(HASH, Base64.encodeToString(hash, Base64.NO_WRAP))
            .apply()
    }

    fun verify(context: Context, pin: String): Boolean {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val salt = runCatching { Base64.decode(prefs.getString(SALT, null), Base64.NO_WRAP) }.getOrNull() ?: return false
        val expected = runCatching { Base64.decode(prefs.getString(HASH, null), Base64.NO_WRAP) }.getOrNull() ?: return false
        return MessageDigest.isEqual(expected, derive(pin, salt))
    }

    fun clear(context: Context) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().clear().apply()
    }

    private fun derive(pin: String, salt: ByteArray): ByteArray {
        val spec = PBEKeySpec(pin.toCharArray(), salt, 120_000, 256)
        return try { SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).encoded }
        finally { spec.clearPassword() }
    }
}

@Composable
internal fun PasscodeSettings(appLanguage: String, context: Context) {
    val enabled = remember { mutableStateOf(NtPasscodeStore.isEnabled(context)) }
    var currentPin by remember { mutableStateOf("") }
    var newPin by remember { mutableStateOf("") }
    var confirmPin by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    val ms = appLanguage != "en"
    Column(
        Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(16.dp)).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(if (ms) "Kunci Passcode" else "Passcode Lock", color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(
            if (enabled.value) (if (ms) "Kunci aplikasi diaktifkan. NT-CHAT akan meminta passcode apabila aplikasi dibuka semula selepas berada di latar belakang." else "App lock is enabled. NT-CHAT will request your passcode when reopened after being in the background.")
            else (if (ms) "Tetapkan PIN 6 digit untuk mengunci aplikasi NT-CHAT." else "Set a 6-digit PIN to lock NT-CHAT."),
            color = MutedText, fontSize = 12.sp
        )
        if (enabled.value) {
            OutlinedTextField(
                value = currentPin, onValueChange = { currentPin = it.filter(Char::isDigit).take(6); message = "" },
                modifier = Modifier.fillMaxWidth(), singleLine = true,
                label = { Text(if (ms) "Passcode semasa" else "Current passcode") },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
            )
            Button(onClick = {
                if (!NtPasscodeStore.verify(context, currentPin)) message = if (ms) "Passcode semasa tidak betul." else "Current passcode is incorrect."
                else {
                    NtPasscodeStore.clear(context)
                    enabled.value = false
                    currentPin = ""
                    message = if (ms) "Kunci passcode telah dimatikan." else "Passcode lock disabled."
                }
            }, enabled = currentPin.length == 6, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = AccentColor)) {
                Text(if (ms) "Matikan Kunci Passcode" else "Turn Off Passcode", color = ThemeText)
            }
        } else {
            OutlinedTextField(
                value = newPin, onValueChange = { newPin = it.filter(Char::isDigit).take(6); message = "" },
                modifier = Modifier.fillMaxWidth(), singleLine = true,
                label = { Text(if (ms) "Passcode baharu (6 digit)" else "New passcode (6 digits)") },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
            )
            OutlinedTextField(
                value = confirmPin, onValueChange = { confirmPin = it.filter(Char::isDigit).take(6); message = "" },
                modifier = Modifier.fillMaxWidth(), singleLine = true,
                label = { Text(if (ms) "Sahkan passcode" else "Confirm passcode") },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
            )
            Button(onClick = {
                if (newPin.length != 6) message = if (ms) "Passcode mesti 6 digit." else "Passcode must contain 6 digits."
                else if (newPin != confirmPin) message = if (ms) "Passcode tidak sepadan." else "Passcodes do not match."
                else {
                    NtPasscodeStore.set(context, newPin)
                    enabled.value = true
                    newPin = ""
                    confirmPin = ""
                    message = if (ms) "Kunci passcode berjaya diaktifkan." else "Passcode lock enabled."
                }
            }, enabled = newPin.length == 6 && confirmPin.length == 6, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = AccentColor)) {
                Text(if (ms) "Aktifkan Passcode" else "Enable Passcode", color = ThemeText)
            }
        }
        if (message.isNotBlank()) Text(message, color = if (message.contains("tidak") || message.contains("not") || message.contains("sepadan")) Color(0xFFFF8A80) else AccentColor, fontSize = 12.sp)
    }
}

@Composable
internal fun PasscodeUnlockScreen(appLanguage: String, context: Context, onUnlock: () -> Unit) {
    var pin by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    val ms = appLanguage != "en"
    Column(
        Modifier.fillMaxSize().background(AppBackground).padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("NT-CHAT", color = ThemeText, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Icon(Icons.Default.Lock, contentDescription = null, tint = AccentColor, modifier = Modifier.size(42.dp))
        Spacer(Modifier.height(16.dp))
        Text(if (ms) "Masukkan Passcode" else "Enter Passcode", color = ThemeText, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        Text(if (ms) "Aplikasi dikunci untuk melindungi privasi anda." else "The app is locked to protect your privacy.", color = MutedText, fontSize = 13.sp)
        Spacer(Modifier.height(20.dp))
        OutlinedTextField(
            value = pin,
            onValueChange = { value ->
                val entered = value.filter(Char::isDigit).take(6)
                pin = entered
                message = ""
                if (entered.length == 6) {
                    if (NtPasscodeStore.verify(context, entered)) {
                        onUnlock()
                    } else {
                        pin = ""
                        message = if (ms) "Passcode tidak betul. Cuba lagi." else "Incorrect passcode. Try again."
                    }
                }
            },
            singleLine = true, label = { Text(if (ms) "Passcode 6 digit" else "6-digit passcode") },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
        )
        if (message.isNotBlank()) Text(message, color = Color(0xFFFF8A80), modifier = Modifier.padding(top = 8.dp))
    }
}
