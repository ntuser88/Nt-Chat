package com.ntuser.ntchat

import android.content.Context
import android.os.Build
import androidx.compose.runtime.mutableStateOf
import org.drinkless.tdlib.Client
import org.drinkless.tdlib.TdApi
import java.io.File

object TdLibEngine {
    val statusState = mutableStateOf("TDLib belum dimulakan")
    val status: String
        get() = statusState.value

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
                        val state = update.authorizationState
                        when (state) {
                            is TdApi.AuthorizationStateWaitTdlibParameters -> {
                                statusState.value = "Mengkonfigurasi TDLib..."
                                val parameters = TdApi.SetTdlibParameters()
                                parameters.useTestDc = false
                                parameters.databaseDirectory = databaseDir.absolutePath
                                parameters.filesDirectory = filesDir.absolutePath
                                parameters.databaseEncryptionKey = byteArrayOf()
                                parameters.useFileDatabase = true
                                parameters.useChatInfoDatabase = true
                                parameters.useMessageDatabase = true
                                parameters.useSecretChats = true
                                parameters.apiId = BuildConfig.TELEGRAM_API_ID
                                parameters.apiHash = BuildConfig.TELEGRAM_API_HASH
                                parameters.systemLanguageCode = "ms"
                                parameters.deviceModel = Build.MODEL.ifBlank { "Android" }
                                parameters.systemVersion = Build.VERSION.RELEASE ?: "Android"
                                parameters.applicationVersion = BuildConfig.VERSION_NAME
                                client?.send(parameters) { result ->
                                    if (result is TdApi.Error) {
                                        statusState.value = "Ralat konfigurasi TDLib: ${result.code} ${result.message}"
                                    }
                                }
                            }
                            is TdApi.AuthorizationStateWaitPhoneNumber ->
                                statusState.value = "TDLib sedia • Menunggu nombor telefon"
                            is TdApi.AuthorizationStateWaitCode ->
                                statusState.value = "Kod pengesahan diperlukan"
                            is TdApi.AuthorizationStateWaitPassword ->
                                statusState.value = "Kata laluan 2-Step Verification diperlukan"
                            is TdApi.AuthorizationStateReady ->
                                statusState.value = "Telegram berjaya disambungkan"
                            is TdApi.AuthorizationStateLoggingOut ->
                                statusState.value = "Sedang log keluar..."
                            is TdApi.AuthorizationStateClosing ->
                                statusState.value = "TDLib sedang ditutup..."
                            is TdApi.AuthorizationStateClosed ->
                                statusState.value = "TDLib ditutup"
                            else ->
                                statusState.value = "TDLib aktif • ${state.javaClass.simpleName}"
                        }
                    }
                },
                { error ->
                    statusState.value = "Ralat TDLib: ${error.message ?: "unknown"}"
                },
                { error ->
                    statusState.value = "Ralat TDLib: ${error.message ?: "unknown"}"
                }
            )

            client?.send(TdApi.GetAuthorizationState()) { result ->
                if (result is TdApi.Error) {
                    statusState.value = "Ralat TDLib: ${result.code} ${result.message}"
                }
            }
            statusState.value = "TDLib native library berjaya dimuatkan"
            status
        } catch (error: Throwable) {
            client = null
            statusState.value = "TDLib gagal dimulakan: ${error.message ?: error.javaClass.simpleName}"
            status
        }
    }
}
