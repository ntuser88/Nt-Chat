package com.ntuser.ntchat

import android.content.Context
import android.os.Build
import androidx.compose.runtime.mutableStateOf
import org.drinkless.tdlib.Client
import org.drinkless.tdlib.TdApi
import java.io.File

object TdLibEngine {
    val statusState = mutableStateOf("TDLib belum dimulakan")
    val authStepState = mutableStateOf("phone")
    val errorState = mutableStateOf("")
    val status: String get() = statusState.value
    private var client: Client? = null

    @Synchronized
    fun start(context: Context): String {
        if (client != null) return status
        if (BuildConfig.TELEGRAM_API_ID <= 0 || BuildConfig.TELEGRAM_API_HASH.isBlank()) {
            statusState.value = "API Telegram belum dikonfigurasi"
            return status
        }
        return try {
            val appContext = context.applicationContext
            val databaseDir = File(appContext.filesDir, "tdlib/database")
            val filesDir = File(appContext.filesDir, "tdlib/files")
            databaseDir.mkdirs()
            filesDir.mkdirs()
            client = Client.create(
                { update ->
                    if (update is TdApi.UpdateAuthorizationState) {
                        when (val state = update.authorizationState) {
                            is TdApi.AuthorizationStateWaitTdlibParameters -> {
                                statusState.value = "Mengkonfigurasi TDLib..."
                                val p = TdApi.SetTdlibParameters()
                                p.useTestDc = false
                                p.databaseDirectory = databaseDir.absolutePath
                                p.filesDirectory = filesDir.absolutePath
                                p.databaseEncryptionKey = byteArrayOf()
                                p.useFileDatabase = true
                                p.useChatInfoDatabase = true
                                p.useMessageDatabase = true
                                p.useSecretChats = true
                                p.apiId = BuildConfig.TELEGRAM_API_ID
                                p.apiHash = BuildConfig.TELEGRAM_API_HASH
                                p.systemLanguageCode = "ms"
                                p.deviceModel = Build.MODEL.ifBlank { "Android" }
                                p.systemVersion = Build.VERSION.RELEASE ?: "Android"
                                p.applicationVersion = BuildConfig.VERSION_NAME
                                client?.send(p) { result -> if (result is TdApi.Error) showError(result) }
                            }
                            is TdApi.AuthorizationStateWaitPhoneNumber -> {
                                authStepState.value = "phone"
                                statusState.value = "Menunggu nombor telefon"
                            }
                            is TdApi.AuthorizationStateWaitCode -> {
                                authStepState.value = "code"
                                statusState.value = "Menunggu kod pengesahan"
                            }
                            is TdApi.AuthorizationStateWaitPassword -> {
                                authStepState.value = "password"
                                statusState.value = "Menunggu kata laluan 2-Step Verification"
                            }
                            is TdApi.AuthorizationStateReady -> {
                                authStepState.value = "ready"
                                errorState.value = ""
                                statusState.value = "Telegram berjaya disambungkan"
                            }
                            is TdApi.AuthorizationStateLoggingOut -> statusState.value = "Sedang log keluar..."
                            is TdApi.AuthorizationStateClosing -> statusState.value = "TDLib sedang ditutup..."
                            is TdApi.AuthorizationStateClosed -> statusState.value = "TDLib ditutup"
                            else -> statusState.value = "TDLib aktif • ${state.javaClass.simpleName}"
                        }
                    }
                },
                { error -> statusState.value = "Ralat TDLib: ${error.message ?: "unknown"}" },
                { error -> statusState.value = "Ralat TDLib: ${error.message ?: "unknown"}" }
            )
            client?.send(TdApi.GetAuthorizationState()) { result -> if (result is TdApi.Error) showError(result) }
            statusState.value = "TDLib native library berjaya dimuatkan"
            status
        } catch (error: Throwable) {
            client = null
            statusState.value = "TDLib gagal dimulakan: ${error.message ?: error.javaClass.simpleName}"
            status
        }
    }

    fun submitPhone(phone: String) {
        val number = phone.trim().replace(" ", "").replace("-", "")
        if (!number.startsWith("+") || number.length < 8) {
            errorState.value = "Masukkan nombor lengkap dengan kod negara, contoh +60123456789."
            return
        }
        errorState.value = ""
        val request = TdApi.SetAuthenticationPhoneNumber()
        request.phoneNumber = number
        request.settings = null
        client?.send(request) { result -> if (result is TdApi.Error) showError(result) }
            ?: run { errorState.value = "TDLib belum bersedia. Cuba sebentar lagi." }
    }

    fun submitCode(code: String) {
        if (code.isBlank()) { errorState.value = "Masukkan kod pengesahan Telegram."; return }
        errorState.value = ""
        client?.send(TdApi.CheckAuthenticationCode(code.trim())) { result ->
            if (result is TdApi.Error) showError(result)
        } ?: run { errorState.value = "TDLib belum bersedia. Cuba sebentar lagi." }
    }

    fun submitPassword(password: String) {
        if (password.isBlank()) { errorState.value = "Masukkan kata laluan 2-Step Verification."; return }
        errorState.value = ""
        client?.send(TdApi.CheckAuthenticationPassword(password)) { result ->
            if (result is TdApi.Error) showError(result)
        } ?: run { errorState.value = "TDLib belum bersedia. Cuba sebentar lagi." }
    }

    private fun showError(error: TdApi.Error) {
        errorState.value = "Ralat ${error.code}: ${error.message}"
    }
}