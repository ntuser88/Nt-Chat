package com.ntuser.ntchat

import org.drinkless.tdlib.Client
import org.drinkless.tdlib.TdApi

object TdLibEngine {
    @Volatile
    var status: String = "TDLib belum dimulakan"
        private set

    private var client: Client? = null

    @Synchronized
    fun start(): String {
        if (client != null) return status

        return try {
            client = Client.create(
                { update ->
                    if (update is TdApi.UpdateAuthorizationState) {
                        status = "TDLib aktif • ${update.authorizationState.javaClass.simpleName}"
                    }
                },
                { error ->
                    status = "Ralat TDLib: ${error.message ?: "unknown"}"
                },
                { error ->
                    status = "Ralat TDLib: ${error.message ?: "unknown"}"
                }
            )

            client?.send(TdApi.GetAuthorizationState()) { result ->
                status = when (result) {
                    is TdApi.Error -> "TDLib aktif • Ralat ${result.code}: ${result.message}"
                    is TdApi.AuthorizationState -> "TDLib aktif • ${result.javaClass.simpleName}"
                    else -> "TDLib aktif"
                }
            }

            status = "TDLib native library berjaya dimuatkan"
            status
        } catch (error: Throwable) {
            client = null
            status = "TDLib gagal dimulakan: ${error.message ?: error.javaClass.simpleName}"
            status
        }
    }
}
