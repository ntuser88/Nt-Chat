package com.ntuser.ntchat

import android.content.Context
import android.os.Build
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.compose.runtime.mutableStateOf
import org.drinkless.tdlib.Client
import org.drinkless.tdlib.TdApi
import java.io.File
import java.util.concurrent.ConcurrentHashMap

data class TelegramNetworkUsage(
    val sentBytes: Long,
    val receivedBytes: Long,
    val callSentBytes: Long,
    val callReceivedBytes: Long,
    val sinceDate: Int,
    val networks: List<TelegramNetworkUsageByType>,
    val mediaTypes: List<TelegramNetworkUsageByMedia>
)
data class TelegramNetworkUsageByType(val type: String, val sentBytes: Long, val receivedBytes: Long)
data class TelegramNetworkUsageByMedia(val type: String, val sentBytes: Long, val receivedBytes: Long)

data class TelegramGroupActionRow(
    val id: Long,
    val date: Int,
    val actorName: String,
    val action: String
)

data class TelegramGroupBoostStatistics(
    val level: Int,
    val boostCount: Int,
    val currentLevelBoostCount: Int,
    val nextLevelBoostCount: Int,
    val premiumMemberCount: Int,
    val premiumMemberPercentage: Double,
    val boostUrl: String
)

data class TelegramStorageCategory(val type: String, val sizeBytes: Long, val fileCount: Int)
data class TelegramStorageUsage(
    val filesSizeBytes: Long,
    val fileCount: Int,
    val databaseSizeBytes: Long,
    val languagePackSizeBytes: Long,
    val logSizeBytes: Long,
    val categories: List<TelegramStorageCategory>
)

data class TelegramAccountInfo(val name: String, val phoneNumber: String, val username: String, val bio: String, val profilePhotoPath: String = "", val profilePhotoId: Long = 0L)


data class TelegramBlockedUserRow(val userId: Long, val name: String, val username: String = "")

data class TelegramSessionRow(val id: Long, val isCurrent: Boolean, val applicationName: String, val applicationVersion: String, val deviceModel: String, val platform: String, val systemVersion: String, val ipAddress: String, val location: String, val lastActiveDate: Int)

data class TelegramCallHistoryRow(
    val chatId: Long,
    val title: String,
    val outgoing: Boolean,
    val date: Int,
    val durationSeconds: Int,
    val missed: Boolean,
    val video: Boolean
)

data class TelegramVoiceCall(
    val id: Int,
    val userId: Long,
    val outgoing: Boolean,
    val status: String,
    val connected: Boolean = false,
    val error: String = "",
    val isVideo: Boolean = false
)

data class TelegramChatRow(
    val id: Long,
    val title: String,
    val preview: String,
    val unreadCount: Int,
    val isPrivate: Boolean = false,
    val isGroup: Boolean = false,
    val isChannel: Boolean = false,
    val isMuted: Boolean = false,
    val isArchived: Boolean = false,
    val isMarkedAsUnread: Boolean = false,
    val isPinned: Boolean = false,
    val mediaAlbumId: Long = 0L,
    val photoPath: String? = null,
    val isBot: Boolean = false,
    val previewThumbnailPath: String? = null,
    val previewMediaType: String? = null
)

data class TelegramGlobalSearchRow(val chatId: Long, val chatTitle: String, val text: String, val date: Int, val photoPath: String? = null)
data class TelegramStoryChatRow(val chatId: Long, val title: String, val storyCount: Int, val latestDate: Int, val isUnread: Boolean, val photoPath: String? = null, val storyIds: List<Int> = emptyList())
data class TelegramStoryView(val chatId: Long, val storyId: Int, val title: String, val photoPath: String? = null, val videoPath: String? = null, val isVideo: Boolean = false, val canBeDeleted: Boolean = false, val caption: String = "", val canBeForwarded: Boolean = false, val canGetStatistics: Boolean = false, val linkUrl: String = "", val linkLabel: String = "", val musicPath: String? = null, val musicTitle: String = "")
data class TelegramStoryInteractionRow(val actorId: Long, val label: String, val date: Int, val reaction: String = "")
data class TelegramStoryAlbumRow(val id: Int, val name: String)

data class TelegramContactRow(
    val userId: Long,
    val name: String,
    val username: String,
    val isAdmin: Boolean = false,
    val isOwner: Boolean = false,
    val canBeEdited: Boolean = false,
    val lastSeenTime: Long = 0L
)

data class TelegramChatProfile(val userId: Long, val phoneNumber: String = "", val username: String = "", val status: String = "", val isOnline: Boolean = false)
data class TelegramCommonGroupRow(val chatId: Long, val title: String, val photoPath: String? = null)
data class TelegramForumTopicRow(val id: Int, val name: String, val iconColor: Int, val unreadCount: Int, val isClosed: Boolean, val isPinned: Boolean, val lastMessage: String = "")
data class TelegramGroupInfo(val chatId: Long, val title: String, val description: String, val memberCount: Int, val members: List<TelegramContactRow>, val loading: Boolean = false, val error: String = "", val username: String = "")
data class TelegramInviteLinkRow(val inviteLink: String, val name: String, val memberCount: Int, val memberLimit: Int, val isPrimary: Boolean, val createsJoinRequest: Boolean = false, val expirationDate: Int = 0, val creatorUserId: Long = 0L, val date: Int = 0, val creatorName: String = "Admin")

data class TelegramBotButton(val text: String, val type: String, val payload: String = "")
data class TelegramBotCommand(val command: String, val description: String)
data class MiniAppShortcutRequest(val url: String, val buttonText: String, val chatId: Long, val botUserId: Long)
data class TelegramBotInlineResult(val id: String, val title: String, val description: String = "", val type: String = "")

data class TelegramMessageRow(
    val id: Long,
    val chatId: Long = 0L,
    val senderBotUserId: Long? = null,
    val text: String,
    val outgoing: Boolean,
    val date: Int,
    val replyToMessageId: Long? = null,
    val replyPreview: String? = null,
    val isText: Boolean = false,
    val mediaType: String? = null,
    val mediaFileId: Int? = null,
    val mediaPath: String? = null,
    val mediaThumbnailPath: String? = null,
    val mediaFileName: String? = null,
    val stickerFormat: String = "static",
    val waveform: List<Float> = emptyList(),
    val sendingStatus: String? = null,
    val reactions: List<TelegramReactionRow> = emptyList(),
    val isRead: Boolean = false,
    val isPinned: Boolean = false,
    val mediaAlbumId: Long = 0L,
    val isServiceMessage: Boolean = false,
    val locationLatitude: Double? = null,
    val locationLongitude: Double? = null,
    val locationTitle: String = "",
    val locationAddress: String = "",
    val contactName: String = "",
    val contactPhone: String = "",
    val pollOptions: List<TelegramPollOptionRow> = emptyList(),
    val pollTotalVoters: Int = 0,
    val pollIsClosed: Boolean = false,
    val pollIsAnonymous: Boolean = true,
    val pollCanGetVoters: Boolean = false,
    val pollAllowsMultipleAnswers: Boolean = false,
    val pollIsQuiz: Boolean = false,
    val pollExplanation: String = "",
    val linkPreviewTitle: String = "",
    val linkPreviewSite: String = "",
    val linkPreviewDescription: String = "",
    val linkPreviewUrl: String = "",
    val botButtonRows: List<List<TelegramBotButton>> = emptyList()
)

data class TelegramPollOptionRow(
    val text: String,
    val voterCount: Int,
    val votePercentage: Int,
    val isChosen: Boolean,
    val isCorrect: Boolean = false
)

data class TelegramPollVoterRow(val name: String, val date: Int)

data class TelegramStickerRow(val fileId: Int, val emoji: String, val width: Int, val height: Int, val setTitle: String, val path: String? = null, val format: String = "static")
data class TelegramStickerSetBrowseRow(val setId: Long, val title: String, val size: Int, val animated: Boolean, val installed: Boolean, val previewFileId: Int? = null, val previewPath: String? = null, val previewFormat: String = "static")

data class TelegramReactionRow(
    val emoji: String,
    val count: Int,
    val chosen: Boolean
)

data class TelegramMessageActions(
    val canEdit: Boolean,
    val canDeleteForAll: Boolean,
    val canDeleteForSelf: Boolean,
    val canPin: Boolean
)

object TdLibEngine {
    val statusState = mutableStateOf("TDLib belum dimulakan")
    val accountInfoState = mutableStateOf<TelegramAccountInfo?>(null)
    val accountInfoLoadingState = mutableStateOf(false)
    val accountInfoErrorState = mutableStateOf("")
    val authStepState = mutableStateOf("phone")
    val errorState = mutableStateOf("")
    val chatsState = mutableStateOf<List<TelegramChatRow>>(emptyList())
    val storyChatsState = mutableStateOf<List<TelegramStoryChatRow>>(emptyList())
    val storyChatsLoadingState = mutableStateOf(false)
    val storyViewState = mutableStateOf<TelegramStoryView?>(null)
    val storyViewLoadingState = mutableStateOf(false)
    val storyDownloadProgressState = mutableStateOf(0)
    @Volatile private var storyDownloadFileId: Int = 0
    val storyInteractionsState = mutableStateOf<List<TelegramStoryInteractionRow>>(emptyList())
    val storyInteractionsCountState = mutableStateOf(0)
    val storyArchiveState = mutableStateOf<List<TelegramStoryView>>(emptyList())
    val storyAlbumsState = mutableStateOf<List<TelegramStoryAlbumRow>>(emptyList())
    val storyStatisticsState = mutableStateOf<Pair<String, String>?>(null)
    val archivedChatsState = mutableStateOf<List<TelegramChatRow>>(emptyList())
    val chatListActionState = mutableStateOf("")
    val contactsState = mutableStateOf<List<TelegramContactRow>>(emptyList())
    val contactsLoadingState = mutableStateOf(false)
    val contactsErrorState = mutableStateOf("")
    val groupInfoState = mutableStateOf<TelegramGroupInfo?>(null)
    val chatProfileState = mutableStateOf<TelegramChatProfile?>(null)
    val commonGroupsState = mutableStateOf<List<TelegramCommonGroupRow>>(emptyList())
    val commonGroupsLoadingState = mutableStateOf(false)
    val forumTopicsState = mutableStateOf<List<TelegramForumTopicRow>>(emptyList())
    val forumTopicsLoadingState = mutableStateOf(false)
    val forumTopicsErrorState = mutableStateOf("")
    val activeForumTopicIdState = mutableStateOf<Int?>(null)
    val groupInviteLinksState = mutableStateOf<List<TelegramInviteLinkRow>>(emptyList())
    val groupInviteLinksErrorState = mutableStateOf("")
    val activeChatIdState = mutableStateOf<Long?>(null)
    val activeChatTitleState = mutableStateOf("")
    val botCommandsState = mutableStateOf<List<TelegramBotCommand>>(emptyList())
    val activeBotUserIdState = mutableStateOf<Long?>(null)
    val pendingMiniAppShortcutState = mutableStateOf<MiniAppShortcutRequest?>(null)
    val botInlineQueryState = mutableStateOf<String?>(null)
    val botInlineResultsState = mutableStateOf<List<TelegramBotInlineResult>>(emptyList())
    val botInlinePickerState = mutableStateOf(false)
    val botInlineLoadingState = mutableStateOf(false)
    private var activeBotInlineQueryId = 0L
    val chatActionState = mutableStateOf("")
    val messagesState = mutableStateOf<List<TelegramMessageRow>>(emptyList())
    val stickerRowsState = mutableStateOf<List<TelegramStickerRow>>(emptyList())
    val favoriteStickerRowsState = mutableStateOf<List<TelegramStickerRow>>(emptyList())
    val stickersLoadingState = mutableStateOf(false)
    val trendingStickerSetsState = mutableStateOf<List<TelegramStickerSetBrowseRow>>(emptyList())
    val trendingStickersLoadingState = mutableStateOf(false)
    private val stickerRowsByFileId = linkedMapOf<Int, TelegramStickerRow>()
    val pinnedMessageIdState = mutableStateOf<Long?>(null)
    val pinnedMessagesState = mutableStateOf<List<TelegramMessageRow>>(emptyList())
    val pinnedMessagesLoadingState = mutableStateOf(false)
    val chatAutoDeleteTimeState = mutableStateOf(0)
    val defaultAutoDeleteTimeState = mutableStateOf(0)
    val defaultAutoDeleteLoadingState = mutableStateOf(false)
    val defaultAutoDeleteMessageState = mutableStateOf("")
    val messagesLoadingState = mutableStateOf(false)
    val olderMessagesLoadingState = mutableStateOf(false)
    val hasOlderMessagesState = mutableStateOf(false)
    val messageErrorState = mutableStateOf("")
    val pollVotersState = mutableStateOf<List<TelegramPollVoterRow>>(emptyList())
    val pollVotersLoadingState = mutableStateOf(false)
    val pollVotersErrorState = mutableStateOf("")
    val pollVotersHasMoreState = mutableStateOf(false)
    val linkPreviewState = mutableStateOf<TdApi.LinkPreview?>(null)
    private var linkPreviewRequestVersion = 0
    val messageActionsState = mutableStateOf<TelegramMessageActions?>(null)
    val searchResultsState = mutableStateOf<List<TelegramMessageRow>>(emptyList())
    val searchLoadingState = mutableStateOf(false)
    val globalSearchMessagesState = mutableStateOf<List<TelegramGlobalSearchRow>>(emptyList())
    val globalSearchChatsState = mutableStateOf<List<TelegramChatRow>>(emptyList())
    val globalSearchLoadingState = mutableStateOf(false)
    private var globalSearchRequestVersion = 0
    val voiceCallState = mutableStateOf<TelegramVoiceCall?>(null)
    val voiceCallErrorState = mutableStateOf("")
    val remoteVideoAvailableState = mutableStateOf(false)
    val callHistoryState = mutableStateOf<List<TelegramCallHistoryRow>>(emptyList())
    val callHistoryLoadingState = mutableStateOf(false)
    val callHistoryErrorState = mutableStateOf("")
    private var activeVoiceCall: TdApi.Call? = null
    private var voiceEngine: NtChatVoipEngine? = null
    val status: String get() = statusState.value
    private var client: Client? = null
    private val chats = linkedMapOf<Long, TdApi.Chat>()
    private val botUserIds = ConcurrentHashMap.newKeySet<Long>()
    private val pendingBotChecks = ConcurrentHashMap.newKeySet<Long>()
    private val messages = linkedMapOf<Long, TdApi.Message>()
    private val mediaPaths = linkedMapOf<Int, String>()
    private val mediaThumbnailPaths = linkedMapOf<Int, String>()
    private val pendingThumbnailDownloads = ConcurrentHashMap.newKeySet<Int>()
    private val pendingChatPhotoDownloads = ConcurrentHashMap.newKeySet<Int>()
    private val pendingStoryPostCallbacks = ConcurrentHashMap<Int, (Boolean, String) -> Unit>()
    private val pendingBackgroundUploads = ConcurrentHashMap.newKeySet<Long>()
    private val completedBackgroundUploads = ConcurrentHashMap.newKeySet<Long>()
    private val localOutgoingMedia = ConcurrentHashMap<Long, ConcurrentHashMap<Long, TdApi.Message>>()
    private var appContext: Context? = null

    @Synchronized
    fun start(context: Context): String {
        if (client != null) return status
        if (BuildConfig.TELEGRAM_API_ID <= 0 || BuildConfig.TELEGRAM_API_HASH.isBlank()) {
            statusState.value = "API Telegram belum dikonfigurasi"
            return status
        }
        return try {
            val appContext = context.applicationContext
            this.appContext = appContext
            // Initialize WebRTC's Android application context before NTgCalls enumerates media devices.
            org.webrtc.ContextUtils.initialize(appContext)
            val databaseDir = File(appContext.filesDir, "tdlib/database")
            val filesDir = File(appContext.filesDir, "tdlib/files")
            databaseDir.mkdirs()
            filesDir.mkdirs()
            client = Client.create(
                { update ->
                    when (update) {
                        is TdApi.UpdateAuthorizationState -> {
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
                                    p.systemLanguageCode = appContext?.getSharedPreferences("ntchat_language", Context.MODE_PRIVATE)?.getString("language", "ms") ?: "ms"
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
                                    loadAccountInfo()
                                    loadChats()
                                    client?.send(TdApi.LoadChats(TdApi.ChatListArchive(), 100)) { result ->
                                        if (result is TdApi.Error && result.code != 404) showError(result)
                                    }
                                    registerSavedPushToken()
                                    syncAutoDownloadSettings()
                                    loadInstalledStickers()
                                }
                                is TdApi.AuthorizationStateLoggingOut -> statusState.value = "Sedang log keluar..."
                                is TdApi.AuthorizationStateClosing -> statusState.value = "TDLib sedang ditutup..."
                                is TdApi.AuthorizationStateClosed -> statusState.value = "TDLib ditutup"
                                else -> statusState.value = "TDLib aktif • ${state.javaClass.simpleName}"
                            }
                        }
                        is TdApi.UpdateCall -> handleCallUpdate(update.call)
                        is TdApi.UpdateNewCallSignalingData -> {
                            if (activeVoiceCall?.id == update.callId) {
                                try {
                                    voiceEngine?.sendSignalingData(update.data)
                                } catch (error: Throwable) {
                                    voiceCallErrorState.value = "Isyarat panggilan gagal: ${error.message ?: "ralat"}"
                                }
                            }
                        }
                        is TdApi.UpdateStoryPostSucceeded -> {
                            val posted = update.story
                            val callback = pendingStoryPostCallbacks.remove(update.oldStoryId)
                            registerPostedStory(posted)
                            android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({ loadActiveStories() }, 700L)
                            callback?.invoke(true, "Story berjaya diterbitkan dan disahkan oleh Telegram.")
                            android.util.Log.i("NTCHAT_STORY", "Story upload confirmed; old=" + update.oldStoryId + ", final=" + posted.id + ", chat=" + posted.posterChatId)
                        }
                        is TdApi.UpdateStoryPostFailed -> {
                            val failed = update.story
                            val detail = update.error.message
                            pendingStoryPostCallbacks.remove(failed.id)?.invoke(false, "Telegram gagal menerbitkan Story: " + detail)
                            android.util.Log.e("NTCHAT_STORY", "Story upload failed; temp=" + failed.id + ": " + detail)
                        }
                        is TdApi.UpdateChatActiveStories -> {
                            val active = update.activeStories
                            val chatId = active.chatId
                            val chat = chats[chatId]
                            val current = storyChatsState.value.filterNot { it.chatId == chatId }
                            val next = if (active.stories.isNotEmpty()) current + TelegramStoryChatRow(
                                chatId = chatId,
                                title = chat?.title?.takeIf { it.isNotBlank() } ?: "Telegram",
                                storyCount = active.stories.size,
                                latestDate = active.stories.maxOfOrNull { it.date } ?: 0,
                                isUnread = active.stories.any { it.storyId > active.maxReadStoryId },
                                photoPath = chat?.photo?.small?.let { file ->
                                    mediaPaths[file.id] ?: file.local?.takeIf {
                                        it.isDownloadingCompleted && it.path.isNotBlank()
                                    }?.path
                                },
                                storyIds = active.stories.sortedBy { it.date }.map { it.storyId }
                            ) else current
                            storyChatsState.value = next.sortedWith(
                                compareByDescending<TelegramStoryChatRow> { it.isUnread }
                                    .thenByDescending { it.latestDate }
                            )
                            if (active.stories.isNotEmpty()) {
                                if (chat == null) {
                                    client?.send(TdApi.GetChat(chatId)) { chatResult ->
                                        if (chatResult is TdApi.Chat) {
                                            chats[chatId] = chatResult
                                            updateStoryChatAvatar(chatResult)
                                        }
                                    }
                                } else updateStoryChatAvatar(chat)
                            }
                        }
                        is TdApi.UpdateNewChat -> {
                            chats[update.chat.id] = update.chat
                            publishChats()
                        }
                        is TdApi.UpdateChatPhoto -> {
                            chats[update.chatId]?.let { chat ->
                                chat.photo = update.photo
                                publishChats()
                            }
                        }
                        is TdApi.UpdateChatAction -> {
                            if (update.chatId == activeChatIdState.value) {
                                chatActionState.value = when (update.action) {
                                    is TdApi.ChatActionTyping -> "Sedang menaip..."
                                    is TdApi.ChatActionRecordingVoiceNote -> "Sedang merakam suara..."
                                    is TdApi.ChatActionUploadingVoiceNote -> "Menghantar rakaman suara..."
                                    is TdApi.ChatActionUploadingPhoto -> "Menghantar gambar..."
                                    is TdApi.ChatActionUploadingVideo -> "Menghantar video..."
                                    is TdApi.ChatActionCancel -> ""
                                    else -> ""
                                }
                            }
                        }
                        is TdApi.UpdateNewMessage -> {
                            val message = update.message
                            val mediaFile = mediaFileFor(message)
                            android.util.Log.i(
                                "NTCHAT_DOWNLOAD",
                                "UpdateNewMessage chat=${message.chatId} id=${message.id} outgoing=${message.isOutgoing} content=${message.content.javaClass.simpleName} fileId=${mediaFile?.id ?: -1} size=${mediaFile?.size ?: -1L} downloaded=${mediaFile?.local?.isDownloadingCompleted ?: false}"
                            )
                            if (message.isOutgoing && isMediaMessage(message)) rememberLocalOutgoing(message)
                            if (!message.isOutgoing) {
                                autoDownloadIncomingMedia(message)
                                notifyIncomingMessage(message)
                            }
                            if (message.chatId == activeChatIdState.value) {
                                messages[message.id] = message
                                publishMessages()
                            }
                        }
                        is TdApi.UpdateFile -> {
                            val file = update.file
                            if (file.id == storyDownloadFileId && file.local != null) {
                                val total = file.size
                                val downloaded = file.local.downloadedSize
                                storyDownloadProgressState.value = if (total > 0L) ((downloaded * 100L / total).toInt()).coerceIn(0, 99) else 0
                                if (file.local.isDownloadingCompleted) storyDownloadProgressState.value = 100
                            }
                            if (file.local != null && file.local.isDownloadingCompleted && file.local.path.isNotBlank()) {
                                android.util.Log.i("NTCHAT_DOWNLOAD", "Download selesai fileId=${file.id} path=${file.local.path}")
                                mediaPaths[file.id] = file.local.path
                                stickerRowsByFileId[file.id]?.let { sticker ->
                                    stickerRowsByFileId[file.id] = sticker.copy(path = file.local.path)
                                    stickerRowsState.value = stickerRowsByFileId.values.sortedBy { if (it.format == "static") 1 else 0 }
                                }
                                trendingStickerSetsState.value = trendingStickerSetsState.value.map { set ->
                                    if (set.previewFileId == file.id) set.copy(previewPath = file.local.path) else set
                                }
                                val chatPreviewThumbnailReady = pendingThumbnailDownloads.remove(file.id)
                                if (chatPreviewThumbnailReady) {
                                    mediaThumbnailPaths[file.id] = file.local.path
                                    publishChats()
                                }
                                if (messages.values.any { mediaFileFor(it)?.id == file.id || mediaThumbnailFileFor(it)?.id == file.id }) publishMessages()
                                searchResultsState.value = searchResultsState.value.map { result ->
                                    if (result.mediaFileId == file.id) result.copy(mediaPath = file.local.path) else result
                                }
                                val photoChatIds = chats.values.filter { it.photo?.small?.id == file.id }.map { it.id }.toSet()
                                if (pendingChatPhotoDownloads.remove(file.id) || photoChatIds.isNotEmpty()) publishChats()
                                if (photoChatIds.isNotEmpty()) {
                                    globalSearchChatsState.value = globalSearchChatsState.value.map { row -> if (row.id in photoChatIds) row.copy(photoPath = file.local.path) else row }
                                    globalSearchMessagesState.value = globalSearchMessagesState.value.map { row -> if (row.chatId in photoChatIds) row.copy(photoPath = file.local.path) else row }
                                }
                                storyChatsState.value = storyChatsState.value.map { row ->
                                    if (chats[row.chatId]?.photo?.small?.id == file.id) row.copy(photoPath = file.local.path) else row
                                }
                            }
                        }
                        is TdApi.UpdateMessageInteractionInfo -> {
                            if (update.chatId == activeChatIdState.value) {
                                messages[update.messageId]?.interactionInfo = update.interactionInfo
                                publishMessages()
                            }
                        }
                        is TdApi.UpdateMessageEdited -> {
                            if (update.chatId == activeChatIdState.value) {
                                messages[update.messageId]?.let { message ->
                                    message.editDate = update.editDate
                                    message.replyMarkup = update.replyMarkup
                                }
                                publishMessages()
                            }
                        }
                        is TdApi.UpdateMessageContent -> {
                            if (update.chatId == activeChatIdState.value) {
                                messages[update.messageId]?.content = update.newContent
                                publishMessages()
                            }
                        }
                        is TdApi.UpdateDeleteMessages -> {
                            if (update.chatId == activeChatIdState.value) {
                                update.messageIds.forEach { messages.remove(it) }
                                publishMessages()
                            }
                        }
                        is TdApi.UpdateMessageSendSucceeded -> {
                            val message = update.message
                            if (isMediaMessage(message)) finishBackgroundUpload(update.oldMessageId, true)
                            removeLocalOutgoing(message.chatId, update.oldMessageId)
                            if (message.chatId == activeChatIdState.value) {
                                messages.remove(update.oldMessageId)
                                messages[message.id] = message
                                publishMessages()
                            }
                        }
                        is TdApi.UpdateMessageSendFailed -> {
                            val message = update.message
                            if (isMediaMessage(message)) finishBackgroundUpload(message.id, true)
                            if (message.isOutgoing && isMediaMessage(message)) rememberLocalOutgoing(message)
                            if (message.chatId == activeChatIdState.value) {
                                messages[message.id] = message
                                messageErrorState.value = update.error.message ?: "Mesej gagal dihantar."
                                publishMessages()
                            }
                        }
                        is TdApi.UpdateChatMessageAutoDeleteTime -> {
                            if (update.chatId == activeChatIdState.value) chatAutoDeleteTimeState.value = update.messageAutoDeleteTime
                        }
                        is TdApi.UpdateChatNotificationSettings -> {
                            chats[update.chatId]?.notificationSettings = update.notificationSettings
                            publishChats()
                        }
                        is TdApi.UpdateChatIsMarkedAsUnread -> {
                            chats[update.chatId]?.isMarkedAsUnread = update.isMarkedAsUnread
                            publishChats()
                        }
                        is TdApi.UpdateChatTitle -> {
                            chats[update.chatId]?.title = update.title
                            publishChats()
                        }
                        is TdApi.UpdateChatLastMessage -> {
                            chats[update.chatId]?.let {
                                it.lastMessage = update.lastMessage
                                it.positions = update.positions
                            }
                            publishChats()
                        }
                        is TdApi.UpdateChatReadInbox -> {
                            chats[update.chatId]?.let { chat ->
                                chat.lastReadInboxMessageId = update.lastReadInboxMessageId
                                chat.unreadCount = update.unreadCount
                            }
                            publishChats()
                        }
                        is TdApi.UpdateChatReadOutbox -> {
                            chats[update.chatId]?.lastReadOutboxMessageId = update.lastReadOutboxMessageId
                            if (update.chatId == activeChatIdState.value) publishMessages()
                        }
                        is TdApi.UpdateChatPosition -> {
                            chats[update.chatId]?.let { chat ->
                                val old = chat.positions?.filterNot { position ->
                                    (update.position.list is TdApi.ChatListMain && position.list is TdApi.ChatListMain) ||
                                    (update.position.list is TdApi.ChatListArchive && position.list is TdApi.ChatListArchive)
                                } ?: emptyList()
                                chat.positions = if (update.position.order == 0L) old.toTypedArray()
                                    else (old + update.position).toTypedArray()
                            }
                            publishChats()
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

    fun registerPushToken(token: String) {
        val cleanToken = token.trim()
        if (cleanToken.isBlank()) return
        appContext?.getSharedPreferences("ntchat_push", Context.MODE_PRIVATE)
            ?.edit()?.putString("fcm_token", cleanToken)?.apply()
        if (authStepState.value != "ready") return
        val deviceToken = TdApi.DeviceTokenFirebaseCloudMessaging(cleanToken, false)
        client?.send(TdApi.RegisterDevice(deviceToken, longArrayOf())) { result ->
            if (result is TdApi.Error) {
                android.util.Log.e("NTCHAT_PUSH", "RegisterDevice gagal: ${result.code} ${result.message}")
            } else {
                android.util.Log.i("NTCHAT_PUSH", "FCM token berjaya didaftarkan dengan Telegram")
            }
        }
    }

    private fun registerSavedPushToken() {
        val token = appContext?.getSharedPreferences("ntchat_push", Context.MODE_PRIVATE)
            ?.getString("fcm_token", null)
        if (!token.isNullOrBlank()) registerPushToken(token)
        else com.google.firebase.messaging.FirebaseMessaging.getInstance().token
            .addOnSuccessListener { registerPushToken(it) }
            .addOnFailureListener { error ->
                android.util.Log.e("NTCHAT_PUSH", "Gagal mendapatkan FCM token", error)
            }
    }

    fun processPushPayload(context: Context, payload: String) {
        start(context)
        val current = client ?: return
        current.send(TdApi.ProcessPushNotification(payload)) { result ->
            if (result is TdApi.Error && result.code != 406) {
                android.util.Log.e("NTCHAT_PUSH", "ProcessPushNotification gagal: ${result.code} ${result.message}")
            }
        }
    }


    fun loadContacts() {
        contactsLoadingState.value = true
        contactsErrorState.value = ""
        client?.send(TdApi.GetContacts()) { result ->
            if (result is TdApi.Users) {
                val ids = result.userIds
                if (ids.isEmpty()) {
                    contactsState.value = emptyList()
                    contactsLoadingState.value = false
                } else {
                    val rows = ConcurrentHashMap<Long, TelegramContactRow>()
                    val remaining = java.util.concurrent.atomic.AtomicInteger(ids.size)
                    ids.forEach { userId ->
                        client?.send(TdApi.GetUser(userId)) { userResult ->
                            if (userResult is TdApi.User) {
                                val name = listOf(userResult.firstName, userResult.lastName)
                                    .filter { it.isNotBlank() }.joinToString(" ")
                                    .ifBlank { "Pengguna Telegram" }
                                val lastSeen = when (val status = userResult.status) {
                                    is TdApi.UserStatusOnline -> status.expires.toLong()
                                    is TdApi.UserStatusOffline -> status.wasOnline.toLong()
                                    else -> 0L
                                }
                                rows[userId] = TelegramContactRow(userId, name, "", lastSeenTime = lastSeen)
                            }
                            if (remaining.decrementAndGet() == 0) {
                                contactsState.value = rows.values.sortedWith(compareByDescending<TelegramContactRow> { it.lastSeenTime }.thenBy { it.name.lowercase() })
                                contactsLoadingState.value = false
                            }
                        }
                    }
                }
            } else if (result is TdApi.Error) {
                contactsLoadingState.value = false
                contactsErrorState.value = "Gagal memuatkan kenalan (${result.code}): ${result.message}"
            }
        } ?: run {
            contactsLoadingState.value = false
            contactsErrorState.value = "TDLib belum bersedia."
        }
    }

    fun addContact(phoneNumber: String, firstName: String, lastName: String, onResult: (Boolean, String) -> Unit) {
        val cleanPhone = phoneNumber.trim().replace(" ", "").replace("-", "")
        val cleanFirstName = firstName.trim()
        if (cleanPhone.isBlank() || cleanFirstName.isBlank()) {
            onResult(false, "Nama dan nombor telefon perlu diisi.")
            return
        }
        val contact = TdApi.ImportedContact(cleanPhone, cleanFirstName, lastName.trim(), TdApi.FormattedText("", emptyArray()))
        client?.send(TdApi.AddContact(0L, contact, false)) { result ->
            if (result is TdApi.Ok) {
                contactsErrorState.value = ""
                loadContacts()
                onResult(true, "Kenalan berjaya ditambah.")
            } else if (result is TdApi.Error) {
                val message = "Gagal tambah kenalan (${result.code}): ${result.message}"
                contactsErrorState.value = message
                onResult(false, message)
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }
    fun createGroup(title: String, userIds: LongArray, onResult: (Boolean, String) -> Unit) {
        val cleanTitle = title.trim()
        if (cleanTitle.isBlank()) {
            onResult(false, "Nama kumpulan perlu diisi.")
            return
        }
        if (cleanTitle.length > 128) {
            onResult(false, "Nama kumpulan maksimum 128 aksara.")
            return
        }
        client?.send(TdApi.CreateNewSupergroupChat(cleanTitle, false, false, "", null, 0, false)) { result ->
            if (result is TdApi.Chat) {
                chats[result.id] = result
                publishChats()
                if (userIds.isEmpty()) {
                    onResult(true, "Kumpulan berjaya dicipta.")
                } else {
                    client?.send(TdApi.AddChatMembers(result.id, userIds)) { addResult ->
                        if (addResult is TdApi.Error) {
                            onResult(true, "Kumpulan dicipta, tetapi ahli gagal ditambah: ${addResult.message}")
                        } else {
                            onResult(true, "Kumpulan berjaya dicipta bersama ahli terpilih.")
                        }
                        client?.send(TdApi.GetChat(result.id)) { updated ->
                            if (updated is TdApi.Chat) {
                                chats[updated.id] = updated
                                publishChats()
                            }
                        }
                    } ?: onResult(true, "Kumpulan dicipta, tetapi TDLib tidak tersedia untuk menambah ahli.")
                }
            } else if (result is TdApi.Error) {
                onResult(false, "Gagal mencipta kumpulan (${result.code}): ${result.message}")
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun createChannel(title: String, description: String, publicUsername: String, onResult: (Boolean, String) -> Unit) {
        val cleanTitle = title.trim()
        val cleanDescription = description.trim()
        val username = publicUsername.trim().removePrefix("@")
        if (cleanTitle.isBlank()) { onResult(false, "Nama channel perlu diisi."); return }
        if (cleanTitle.length > 128) { onResult(false, "Nama channel maksimum 128 aksara."); return }
        if (username.isNotBlank() && !username.matches(Regex("[A-Za-z][A-Za-z0-9_]{4,31}"))) {
            onResult(false, "Username awam mesti 5–32 aksara, bermula dengan huruf dan hanya mengandungi huruf, nombor atau _ .")
            return
        }
        client?.send(TdApi.CreateNewSupergroupChat(cleanTitle, true, false, cleanDescription, null, 0, false)) { result ->
            if (result is TdApi.Chat) {
                chats[result.id] = result
                publishChats()
                val supergroupId = (result.type as? TdApi.ChatTypeSupergroup)?.supergroupId
                if (username.isBlank() || supergroupId == null) {
                    onResult(true, "Channel berjaya dicipta sebagai peribadi.")
                } else {
                    client?.send(TdApi.SetSupergroupUsername(supergroupId, username)) { usernameResult ->
                        if (usernameResult is TdApi.Ok) {
                            onResult(true, "Channel awam berjaya dicipta: t.me/$username")
                        } else if (usernameResult is TdApi.Error) {
                            onResult(true, "Channel dicipta, tetapi username gagal ditetapkan: ${usernameResult.message}")
                        }
                        client?.send(TdApi.GetChat(result.id)) { updated ->
                            if (updated is TdApi.Chat) { chats[updated.id] = updated; publishChats() }
                        }
                    } ?: onResult(true, "Channel dicipta, tetapi TDLib tidak tersedia untuk menetapkan username.")
                }
            } else if (result is TdApi.Error) {
                onResult(false, "Gagal mencipta channel (${result.code}): ${result.message}")
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun loadGroupInfo(chatId: Long) {
        val chat = chats[chatId]
        if (chat == null) { groupInfoState.value = TelegramGroupInfo(chatId, "", "", 0, emptyList(), error = "Maklumat group tidak ditemui."); return }
        groupInfoState.value = TelegramGroupInfo(chatId, chat.title, "", 0, emptyList(), loading = true)
        fun publishMembers(description: String, count: Int, memberList: Array<TdApi.ChatMember>) {
            val memberById = memberList.mapNotNull { member ->
                val userId = (member.memberId as? TdApi.MessageSenderUser)?.userId ?: return@mapNotNull null
                userId to member
            }.toMap()
            val ids = memberById.keys.toList()
            if (ids.isEmpty()) { groupInfoState.value = TelegramGroupInfo(chatId, chat.title, description, count, emptyList()); return }
            val rows = ConcurrentHashMap<Long, TelegramContactRow>()
            val remaining = java.util.concurrent.atomic.AtomicInteger(ids.size)
            ids.forEach { userId ->
                client?.send(TdApi.GetUser(userId)) { user ->
                    if (user is TdApi.User) {
                        val name = listOf(user.firstName, user.lastName).filter { it.isNotBlank() }.joinToString(" ").ifBlank { "Pengguna Telegram" }
                        val status = memberById[userId]?.status
                        val admin = status as? TdApi.ChatMemberStatusAdministrator
                        val onlineTime = when (val userStatus = user.status) {
                            is TdApi.UserStatusOnline -> userStatus.expires.toLong()
                            is TdApi.UserStatusOffline -> userStatus.wasOnline.toLong()
                            else -> 0L
                        }
                        rows[userId] = TelegramContactRow(userId, name, "", isAdmin = admin != null, isOwner = status is TdApi.ChatMemberStatusCreator, canBeEdited = admin?.canBeEdited == true, lastSeenTime = onlineTime)
                    }
                    if (remaining.decrementAndGet() == 0) groupInfoState.value = TelegramGroupInfo(chatId, chat.title, description, count, rows.values.sortedBy { it.name.lowercase() })
                } ?: run { if (remaining.decrementAndGet() == 0) groupInfoState.value = TelegramGroupInfo(chatId, chat.title, description, count, rows.values.toList()) }
            }
        }
        when (val type = chat.type) {
            is TdApi.ChatTypeSupergroup -> {
                client?.send(TdApi.GetSupergroup(type.supergroupId)) { basic ->
                    if (basic is TdApi.Supergroup && groupInfoState.value?.chatId == chatId) {
                        groupInfoState.value = groupInfoState.value?.copy(username = basic.usernames?.activeUsernames?.firstOrNull().orEmpty())
                    }
                }
                client?.send(TdApi.GetSupergroupFullInfo(type.supergroupId)) { full ->
                if (full is TdApi.SupergroupFullInfo) {
                    if (full.canGetMembers) client?.send(TdApi.GetSupergroupMembers(type.supergroupId, TdApi.SupergroupMembersFilterRecent(), 0, 100)) { members ->
                        if (members is TdApi.ChatMembers) publishMembers(full.description, full.memberCount, members.members)
                        else groupInfoState.value = TelegramGroupInfo(chatId, chat.title, full.description, full.memberCount, emptyList(), error = "Senarai ahli tidak dapat dimuatkan.")
                    } ?: run { groupInfoState.value = TelegramGroupInfo(chatId, chat.title, full.description, full.memberCount, emptyList(), error = "TDLib tidak tersedia.") }
                    else groupInfoState.value = TelegramGroupInfo(chatId, chat.title, full.description, full.memberCount, emptyList(), error = "Telegram tidak membenarkan paparan senarai ahli untuk akaun ini.")
                } else if (full is TdApi.Error) groupInfoState.value = TelegramGroupInfo(chatId, chat.title, "", 0, emptyList(), error = full.message)
            } ?: run { groupInfoState.value = TelegramGroupInfo(chatId, chat.title, "", 0, emptyList(), error = "TDLib belum bersedia.") }
            }
            is TdApi.ChatTypeBasicGroup -> client?.send(TdApi.GetBasicGroupFullInfo(type.basicGroupId)) { full ->
                if (full is TdApi.BasicGroupFullInfo) publishMembers(full.description, full.members.size, full.members)
                else if (full is TdApi.Error) groupInfoState.value = TelegramGroupInfo(chatId, chat.title, "", 0, emptyList(), error = full.message)
            } ?: run { groupInfoState.value = TelegramGroupInfo(chatId, chat.title, "", 0, emptyList(), error = "TDLib belum bersedia.") }
            else -> groupInfoState.value = TelegramGroupInfo(chatId, chat.title, "", 0, emptyList(), error = "Maklumat hanya tersedia untuk group.")
        }
    }

    fun loadAvailableBoostSlots(onResult: (List<TdApi.ChatBoostSlot>, String?) -> Unit) {
        client?.send(TdApi.GetAvailableChatBoostSlots()) { result ->
            if (result is TdApi.ChatBoostSlots) onResult(result.slots.toList(), null)
            else {
                val error = result as? TdApi.Error
                onResult(emptyList(), error?.let { "Gagal mendapatkan slot Boost (${it.code}): ${it.message}" } ?: "Slot Boost tidak dapat dimuatkan.")
            }
        } ?: onResult(emptyList(), "TDLib belum bersedia.")
    }

    fun boostChatWithSlots(chatId: Long, slotIds: IntArray, onResult: (Boolean, String) -> Unit) {
        if (slotIds.isEmpty()) { onResult(false, "Pilih sekurang-kurangnya satu slot Boost."); return }
        client?.send(TdApi.BoostChat(chatId, slotIds.distinct().toIntArray())) { result ->
            if (result is TdApi.ChatBoostSlots) onResult(true, "Boost berjaya dihantar ke chat ini.")
            else {
                val error = result as? TdApi.Error
                onResult(false, error?.let { "Boost gagal (${it.code}): ${it.message}" } ?: "Boost tidak berjaya.")
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun loadGroupRecentActions(chatId: Long, onResult: (List<TelegramGroupActionRow>, String?) -> Unit) {
        val filters = TdApi.ChatEventLogFilters(
            true, true, true, true, true, true, true, true,
            true, true, true, true, true, true, true
        )
        client?.send(TdApi.GetChatEventLog(chatId, "", 0L, 100, filters, longArrayOf())) { result ->
            if (result is TdApi.ChatEvents) {
                val events = result.events
                if (events.isEmpty()) {
                    onResult(emptyList(), null)
                } else {
                    val rows = java.util.Collections.synchronizedList(mutableListOf<TelegramGroupActionRow>())
                    val remaining = java.util.concurrent.atomic.AtomicInteger(events.size)
                    events.forEach { event ->
                        val actionName = when (val action = event.action) {
                            is TdApi.ChatEventMemberJoined -> "Member joined"
                            is TdApi.ChatEventMemberJoinedByInviteLink -> "Member joined via invite link"
                            is TdApi.ChatEventMemberJoinedByRequest -> "Join request approved"
                            is TdApi.ChatEventMemberInvited -> "Member invited"
                            is TdApi.ChatEventMemberLeft -> "Member left"
                            is TdApi.ChatEventMemberPromoted -> "Admin permissions changed"
                            is TdApi.ChatEventMemberRestricted -> "Member permissions changed"
                            is TdApi.ChatEventMessageEdited -> "Message edited"
                            is TdApi.ChatEventMessageDeleted -> "Message deleted"
                            is TdApi.ChatEventMessagePinned -> "Message pinned"
                            is TdApi.ChatEventMessageUnpinned -> "Message unpinned"
                            is TdApi.ChatEventTitleChanged -> "Group name changed"
                            is TdApi.ChatEventDescriptionChanged -> "Group description changed"
                            is TdApi.ChatEventPhotoChanged -> "Group photo changed"
                            is TdApi.ChatEventPermissionsChanged -> "Group permissions changed"
                            is TdApi.ChatEventInviteLinkEdited -> "Invite link edited"
                            is TdApi.ChatEventInviteLinkRevoked -> "Invite link revoked"
                            is TdApi.ChatEventInviteLinkDeleted -> "Invite link deleted"
                            is TdApi.ChatEventSlowModeDelayChanged -> "Slow mode changed"
                            is TdApi.ChatEventAvailableReactionsChanged -> "Reactions changed"
                            is TdApi.ChatEventIsForumToggled -> "Topics setting changed"
                            else -> action?.javaClass?.simpleName?.removePrefix("ChatEvent") ?: "Group action"
                        }
                        val sender = event.memberId
                        if (sender is TdApi.MessageSenderUser) {
                            client?.send(TdApi.GetUser(sender.userId)) { userResult ->
                                val user = userResult as? TdApi.User
                                val actor = user?.let { listOf(it.firstName, it.lastName).filter(String::isNotBlank).joinToString(" ") }
                                    ?.ifBlank { "Admin" } ?: "Admin"
                                rows.add(TelegramGroupActionRow(event.id, event.date, actor, actionName))
                                if (remaining.decrementAndGet() == 0) onResult(rows.sortedByDescending { it.date }, null)
                            } ?: run {
                                rows.add(TelegramGroupActionRow(event.id, event.date, "Admin", actionName))
                                if (remaining.decrementAndGet() == 0) onResult(rows.sortedByDescending { it.date }, null)
                            }
                        } else {
                            rows.add(TelegramGroupActionRow(event.id, event.date, "Admin", actionName))
                            if (remaining.decrementAndGet() == 0) onResult(rows.sortedByDescending { it.date }, null)
                        }
                    }
                }
            } else {
                val error = result as? TdApi.Error
                onResult(emptyList(), error?.let { "Log tindakan tidak dapat dimuatkan (${it.code}): ${it.message}" } ?: "Log tindakan tidak dapat dimuatkan.")
            }
        } ?: onResult(emptyList(), "TDLib belum bersedia.")
    }

    fun loadGroupBoostStatistics(chatId: Long, onResult: (TelegramGroupBoostStatistics?, String?) -> Unit) {
        client?.send(TdApi.GetChatBoostStatus(chatId)) { result ->
            if (result is TdApi.ChatBoostStatus) {
                onResult(
                    TelegramGroupBoostStatistics(
                        level = result.level,
                        boostCount = result.boostCount,
                        currentLevelBoostCount = result.currentLevelBoostCount,
                        nextLevelBoostCount = result.nextLevelBoostCount,
                        premiumMemberCount = result.premiumMemberCount,
                        premiumMemberPercentage = result.premiumMemberPercentage,
                        boostUrl = result.boostUrl
                    ),
                    null
                )
            } else {
                val error = result as? TdApi.Error
                onResult(null, error?.let { "Gagal memuatkan statistik Boost (${it.code}): ${it.message}" } ?: "Statistik Boost tidak dapat dimuatkan.")
            }
        } ?: onResult(null, "TDLib belum bersedia.")
    }

    fun leaveGroup(chatId: Long, onResult: (Boolean, String) -> Unit) {
        client?.send(TdApi.LeaveChat(chatId)) { result ->
            if (result is TdApi.Ok) {
                chats.remove(chatId)
                publishChats()
                if (activeChatIdState.value == chatId) {
                    activeChatIdState.value = null
                    messages.clear()
                    messagesState.value = emptyList()
                }
                onResult(true, "Berjaya keluar daripada group.")
            } else {
                val error = result as? TdApi.Error
                onResult(false, error?.let { "Gagal keluar group (${it.code}): ${it.message}" } ?: "Gagal keluar group.")
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun createGroupVideoChat(chatId: Long, onResult: (Boolean, String) -> Unit) {
        client?.send(TdApi.CreateVideoChat(chatId, "", 0, false)) { result ->
            if (result is TdApi.GroupCallId) onResult(true, "Video chat group berjaya dicipta.")
            else {
                val error = result as? TdApi.Error
                onResult(false, error?.let { "Tidak dapat memulakan video chat (${it.code}): ${it.message}" } ?: "Video chat tidak dapat dimulakan.")
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun canLoadMoreGroupMembers(chatId: Long): Boolean =
        chats[chatId]?.type is TdApi.ChatTypeSupergroup

    fun loadMoreGroupMembers(chatId: Long) {
        val current = groupInfoState.value?.takeIf { it.chatId == chatId } ?: return
        val chat = chats[chatId] ?: return
        val type = chat.type as? TdApi.ChatTypeSupergroup ?: return
        val offset = current.members.size
        if (current.loading || offset >= current.memberCount) return
        groupInfoState.value = current.copy(loading = true, error = "")
        client?.send(TdApi.GetSupergroupMembers(type.supergroupId, TdApi.SupergroupMembersFilterRecent(), offset, 100)) { result ->
            if (result is TdApi.ChatMembers) {
                val memberById = result.members.mapNotNull { member ->
                    val userId = (member.memberId as? TdApi.MessageSenderUser)?.userId ?: return@mapNotNull null
                    userId to member
                }.toMap()
                val ids = memberById.keys.toList()
                if (ids.isEmpty()) {
                    groupInfoState.value = current.copy(loading = false, error = "Tiada lagi ahli untuk dimuatkan.")
                    return@send
                }
                val rows = ConcurrentHashMap<Long, TelegramContactRow>()
                val remaining = java.util.concurrent.atomic.AtomicInteger(ids.size)
                ids.forEach { userId ->
                    client?.send(TdApi.GetUser(userId)) { user ->
                        if (user is TdApi.User) {
                            val name = listOf(user.firstName, user.lastName).filter { it.isNotBlank() }.joinToString(" ").ifBlank { "Pengguna Telegram" }
                            val status = memberById[userId]?.status
                            val admin = status as? TdApi.ChatMemberStatusAdministrator
                            rows[userId] = TelegramContactRow(userId, name, "", isAdmin = admin != null, isOwner = status is TdApi.ChatMemberStatusCreator, canBeEdited = admin?.canBeEdited == true)
                        }
                        if (remaining.decrementAndGet() == 0) {
                            val merged = (current.members + rows.values).distinctBy { it.userId }.sortedBy { it.name.lowercase() }
                            groupInfoState.value = current.copy(members = merged, loading = false, error = "")
                        }
                    } ?: run {
                        if (remaining.decrementAndGet() == 0) groupInfoState.value = current.copy(loading = false)
                    }
                }
            } else if (result is TdApi.Error) {
                groupInfoState.value = current.copy(loading = false, error = "Gagal memuatkan ahli seterusnya: " + result.message)
            }
        } ?: run {
            groupInfoState.value = current.copy(loading = false, error = "TDLib belum bersedia.")
        }
    }
    fun exportGroupInviteLink(chatId: Long, createsJoinRequest: Boolean = false, onResult: (Boolean, String) -> Unit) {
        client?.send(TdApi.CreateChatInviteLink(chatId, "", 0, 0, createsJoinRequest)) { result ->
            if (result is TdApi.ChatInviteLink) onResult(true, result.inviteLink)
            else if (result is TdApi.Error) onResult(false, "Gagal jana pautan jemputan (" + result.code + "): " + result.message)
            else onResult(false, "Respons Telegram tidak dijangka.")
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun loadGroupInviteLinks(chatId: Long) {
        groupInviteLinksErrorState.value = ""
        client?.send(TdApi.GetMe()) { me ->
            if (me is TdApi.User) {
                client?.send(TdApi.GetChatInviteLinks(chatId, me.id, false, 0, "", 100)) { result ->
                    if (result is TdApi.ChatInviteLinks) {
                        groupInviteLinksState.value = result.inviteLinks.orEmpty().filter { !it.isRevoked }
                            .map { TelegramInviteLinkRow(it.inviteLink, it.name, it.memberCount, it.memberLimit, it.isPrimary, it.createsJoinRequest, it.expirationDate, it.creatorUserId, it.date) }
                        groupInviteLinksState.value.filter { it.creatorUserId != 0L }.forEach { row ->
                            client?.send(TdApi.GetUser(row.creatorUserId)) { userResult ->
                                if (userResult is TdApi.User) {
                                    val creatorName = listOf(userResult.firstName, userResult.lastName).filter { it.isNotBlank() }.joinToString(" ").ifBlank { "Admin" }
                                    groupInviteLinksState.value = groupInviteLinksState.value.map { current ->
                                        if (current.inviteLink == row.inviteLink) current.copy(creatorName = creatorName) else current
                                    }
                                }
                            }
                        }
                    } else if (result is TdApi.Error) groupInviteLinksErrorState.value = "Gagal memuatkan pautan (${result.code}): ${result.message}"
                } ?: run { groupInviteLinksErrorState.value = "TDLib belum bersedia." }
            } else if (me is TdApi.Error) groupInviteLinksErrorState.value = "Gagal mendapatkan akaun (${me.code}): ${me.message}"
        } ?: run { groupInviteLinksErrorState.value = "TDLib belum bersedia." }
    }

    fun editGroupInviteLink(
        chatId: Long,
        row: TelegramInviteLinkRow,
        name: String,
        expirationDate: Int,
        createsJoinRequest: Boolean,
        onResult: (Boolean, String) -> Unit
    ) {
        client?.send(TdApi.EditChatInviteLink(chatId, row.inviteLink, name.take(32), expirationDate, 0, createsJoinRequest)) { result ->
            if (result is TdApi.ChatInviteLink) {
                loadGroupInviteLinks(chatId)
                onResult(true, "Invite link berjaya dikemas kini.")
            } else if (result is TdApi.Error) onResult(false, "Gagal mengemas kini pautan (${result.code}): ${result.message}")
            else onResult(false, "Respons Telegram tidak dijangka.")
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun revokeGroupInviteLink(chatId: Long, inviteLink: String, onResult: (Boolean, String) -> Unit) {
        client?.send(TdApi.RevokeChatInviteLink(chatId, inviteLink)) { result ->
            if (result is TdApi.ChatInviteLinks) {
                loadGroupInviteLinks(chatId)
                onResult(true, "Pautan jemputan berjaya dibatalkan.")
            } else if (result is TdApi.Error) onResult(false, "Gagal batalkan pautan (${result.code}): ${result.message}")
            else onResult(false, "Respons Telegram tidak dijangka.")
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun addGroupMembers(chatId: Long, userIds: LongArray, onResult: (Boolean, String) -> Unit) {
        if (userIds.isEmpty()) {
            onResult(false, "Pilih sekurang-kurangnya seorang ahli.")
            return
        }
        val chat = chats[chatId]
        if (chat?.type !is TdApi.ChatTypeSupergroup && chat?.type !is TdApi.ChatTypeBasicGroup) {
            onResult(false, "Jenis chat ini tidak menyokong penambahan ahli.")
            return
        }
        client?.send(TdApi.AddChatMembers(chatId, userIds)) { result ->
            when (result) {
                is TdApi.FailedToAddMembers -> {
                    val failed = result.failedToAddMembers?.size ?: 0
                    val added = userIds.size - failed
                    loadGroupInfo(chatId)
                    if (failed == 0) {
                        onResult(true, "Berjaya menambah $added ahli.")
                    } else if (added > 0) {
                        onResult(true, "$added ahli berjaya ditambah. $failed ahli tidak dapat ditambah kerana tetapan privasi atau had Telegram.")
                    } else {
                        onResult(false, "Telegram tidak membenarkan ahli dipilih ditambah. Semak tetapan privasi atau hak admin group.")
                    }
                }
                is TdApi.Error -> onResult(false, "Gagal menambah ahli (" + result.code + "): " + result.message)
                else -> onResult(false, "Respons Telegram tidak dijangka: " + result.javaClass.simpleName)
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun removeGroupMember(chatId: Long, userId: Long, onResult: (Boolean, String) -> Unit) {
        val chat = chats[chatId]
        if (chat?.type !is TdApi.ChatTypeSupergroup && chat?.type !is TdApi.ChatTypeBasicGroup) { onResult(false, "Jenis chat ini tidak menyokong tindakan tersebut."); return }
        client?.send(TdApi.SetChatMemberStatus(chatId, TdApi.MessageSenderUser(userId), TdApi.ChatMemberStatusLeft())) { result ->
            if (result is TdApi.Ok) { loadGroupInfo(chatId); onResult(true, "Ahli berjaya dikeluarkan daripada group.") }
            else if (result is TdApi.Error) onResult(false, "Gagal buang ahli (" + result.code + "): " + result.message)
            else onResult(false, "Respons Telegram tidak dijangka: " + result.javaClass.simpleName)
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun setGroupMemberAdmin(chatId: Long, userId: Long, makeAdmin: Boolean, onResult: (Boolean, String) -> Unit) {
        val newStatus: TdApi.ChatMemberStatus = if (makeAdmin) {
            // Limited administrator rights: invite members only.
            TdApi.ChatMemberStatusAdministrator(false, TdApi.ChatAdministratorRights(
                false, false, false, false, false, true, false, false, false,
                false, false, false, false, false, false, false, false, false
            ))
        } else TdApi.ChatMemberStatusMember()
        client?.send(TdApi.GetChatMember(chatId, TdApi.MessageSenderUser(userId))) { memberResult ->
            if (memberResult is TdApi.ChatMember) {
                if (memberResult.status is TdApi.ChatMemberStatusCreator) {
                    onResult(false, "Pemilik group tidak boleh diturunkan atau diubah.")
                    return@send
                }
                val existingAdmin = memberResult.status as? TdApi.ChatMemberStatusAdministrator
                if (!makeAdmin && existingAdmin == null) {
                    onResult(false, "Ahli ini bukan admin.")
                    return@send
                }
                if (existingAdmin != null && !existingAdmin.canBeEdited) {
                    onResult(false, "Admin ini tidak boleh diubah oleh akaun anda.")
                    return@send
                }
                client?.send(TdApi.SetChatMemberStatus(chatId, TdApi.MessageSenderUser(userId), newStatus)) { result ->
                    if (result is TdApi.Ok) {
                        loadGroupInfo(chatId)
                        onResult(true, if (makeAdmin) "Ahli berjaya dijadikan admin." else "Hak admin berjaya ditarik balik.")
                    } else if (result is TdApi.Error) onResult(false, "Gagal mengubah admin (" + result.code + "): " + result.message)
                    else onResult(false, "Respons Telegram tidak dijangka.")
                } ?: onResult(false, "TDLib belum bersedia.")
            } else if (memberResult is TdApi.Error) onResult(false, "Gagal mendapatkan status ahli: " + memberResult.message)
            else onResult(false, "Maklumat ahli tidak dapat dibaca.")
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun loadGroupAggressiveAntiSpam(chatId: Long, onResult: (Boolean, Boolean, Boolean, String?) -> Unit) {
        val type = chats[chatId]?.type as? TdApi.ChatTypeSupergroup
        if (type == null || type.isChannel) {
            onResult(false, false, false, "Aggressive Anti-Spam hanya tersedia untuk supergroup.")
            return
        }
        client?.send(TdApi.GetSupergroupFullInfo(type.supergroupId)) { result ->
            if (result is TdApi.SupergroupFullInfo) {
                onResult(result.hasAggressiveAntiSpamEnabled, result.canToggleAggressiveAntiSpam, true, null)
            } else {
                val error = result as? TdApi.Error
                onResult(false, false, false, error?.message ?: "Tetapan Anti-Spam tidak dapat dimuatkan.")
            }
        } ?: onResult(false, false, false, "TDLib belum bersedia.")
    }

    fun setGroupAggressiveAntiSpam(chatId: Long, enabled: Boolean, onResult: (Boolean, String) -> Unit) {
        val type = chats[chatId]?.type as? TdApi.ChatTypeSupergroup
        if (type == null || type.isChannel) {
            onResult(false, "Aggressive Anti-Spam hanya tersedia untuk supergroup.")
            return
        }
        client?.send(TdApi.ToggleSupergroupHasAggressiveAntiSpamEnabled(type.supergroupId, enabled)) { result ->
            if (result is TdApi.Ok) onResult(true, if (enabled) "Aggressive Anti-Spam diaktifkan." else "Aggressive Anti-Spam dimatikan.")
            else {
                val error = result as? TdApi.Error
                onResult(false, error?.let { "Gagal mengubah Aggressive Anti-Spam (${it.code}): ${it.message}" } ?: "Tetapan Anti-Spam tidak dapat diubah.")
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun loadGroupHiddenMembers(chatId: Long, onResult: (Boolean, Boolean, Boolean, String?) -> Unit) {
        val type = chats[chatId]?.type as? TdApi.ChatTypeSupergroup
        if (type == null || type.isChannel) {
            onResult(false, false, false, "Hide Members hanya tersedia untuk supergroup.")
            return
        }
        client?.send(TdApi.GetSupergroupFullInfo(type.supergroupId)) { result ->
            if (result is TdApi.SupergroupFullInfo) {
                onResult(result.hasHiddenMembers, result.canHideMembers, true, null)
            } else {
                val error = result as? TdApi.Error
                onResult(false, false, false, error?.message ?: "Tetapan Hide Members tidak dapat dimuatkan.")
            }
        } ?: onResult(false, false, false, "TDLib belum bersedia.")
    }

    fun setGroupHiddenMembers(chatId: Long, enabled: Boolean, onResult: (Boolean, String) -> Unit) {
        val type = chats[chatId]?.type as? TdApi.ChatTypeSupergroup
        if (type == null || type.isChannel) {
            onResult(false, "Hide Members hanya tersedia untuk supergroup.")
            return
        }
        client?.send(TdApi.ToggleSupergroupHasHiddenMembers(type.supergroupId, enabled)) { result ->
            if (result is TdApi.Ok) onResult(true, if (enabled) "Senarai ahli disembunyikan daripada bukan admin." else "Senarai ahli dipaparkan semula.")
            else {
                val error = result as? TdApi.Error
                onResult(false, error?.let { "Gagal mengubah Hide Members (${it.code}): ${it.message}" } ?: "Tetapan Hide Members tidak dapat diubah.")
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun loadGroupTypeSettings(chatId: Long, onResult: (Boolean, String, Boolean, Boolean) -> Unit) {
        val chat = chats[chatId]
        val type = chat?.type as? TdApi.ChatTypeSupergroup
        if (type == null || type.isChannel) {
            onResult(false, "", false, chat?.hasProtectedContent == true)
            return
        }
        client?.send(TdApi.GetSupergroup(type.supergroupId)) { result ->
            val supergroup = result as? TdApi.Supergroup
            if (supergroup != null) {
                val username = supergroup.usernames?.activeUsernames?.firstOrNull().orEmpty()
                onResult(username.isNotBlank(), username, supergroup.joinByRequest, chats[chatId]?.hasProtectedContent == true)
            } else {
                onResult(false, "", false, chats[chatId]?.hasProtectedContent == true)
            }
        } ?: onResult(false, "", false, chat.hasProtectedContent)
    }

    fun setGroupPublicUsername(chatId: Long, isPublic: Boolean, username: String, onResult: (Boolean, String) -> Unit) {
        val type = chats[chatId]?.type as? TdApi.ChatTypeSupergroup
        if (type == null || type.isChannel) {
            onResult(false, "Tetapan Private/Public hanya tersedia untuk supergroup.")
            return
        }
        val cleanUsername = username.trim().removePrefix("@")
        if (isPublic && !cleanUsername.matches(Regex("[A-Za-z][A-Za-z0-9_]{4,31}"))) {
            onResult(false, "Username awam mesti 5–32 aksara, bermula dengan huruf dan hanya mengandungi huruf, nombor atau garis bawah.")
            return
        }
        client?.send(TdApi.SetSupergroupUsername(type.supergroupId, if (isPublic) cleanUsername else "")) { result ->
            if (result is TdApi.Ok) {
                client?.send(TdApi.GetChat(chatId)) { updated ->
                    if (updated is TdApi.Chat) { chats[chatId] = updated; publishChats() }
                }
                onResult(true, if (isPublic) "Group kini Public: t.me/$cleanUsername" else "Group kini Private.")
            } else {
                val error = result as? TdApi.Error
                onResult(false, error?.let { "Gagal menukar jenis group (${it.code}): ${it.message}" } ?: "Jenis group tidak dapat diubah.")
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun setGroupJoinApproval(chatId: Long, enabled: Boolean, onResult: (Boolean, String) -> Unit) {
        val type = chats[chatId]?.type as? TdApi.ChatTypeSupergroup
        if (type == null || type.isChannel) { onResult(false, "Tetapan ini hanya tersedia untuk supergroup."); return }
        client?.send(TdApi.ToggleSupergroupJoinByRequest(type.supergroupId, enabled, 0, true)) { result ->
            if (result is TdApi.Ok) onResult(true, if (enabled) "Kelulusan ahli baharu diaktifkan." else "Kelulusan ahli baharu dimatikan.")
            else {
                val error = result as? TdApi.Error
                onResult(false, error?.let { "Gagal mengubah kelulusan ahli (${it.code}): ${it.message}" } ?: "Tetapan kelulusan ahli tidak dapat diubah.")
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun setGroupContentProtection(chatId: Long, enabled: Boolean, onResult: (Boolean, String) -> Unit) {
        client?.send(TdApi.ToggleChatHasProtectedContent(chatId, enabled)) { result ->
            if (result is TdApi.Ok) {
                client?.send(TdApi.GetChat(chatId)) { updated ->
                    if (updated is TdApi.Chat) { chats[chatId] = updated; publishChats() }
                }
                onResult(true, if (enabled) "Perlindungan kandungan diaktifkan." else "Perlindungan kandungan dimatikan.")
            } else {
                val error = result as? TdApi.Error
                onResult(false, error?.let { "Gagal mengubah perlindungan kandungan (${it.code}): ${it.message}" } ?: "Perlindungan kandungan tidak dapat diubah.")
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun checkGroupOwner(chatId: Long, onResult: (Boolean) -> Unit) {
        client?.send(TdApi.GetMe()) { me ->
            val user = me as? TdApi.User
            if (user == null) {
                onResult(false)
            } else {
                client?.send(TdApi.GetChatMember(chatId, TdApi.MessageSenderUser(user.id))) { member ->
                    onResult((member as? TdApi.ChatMember)?.status is TdApi.ChatMemberStatusCreator)
                } ?: onResult(false)
            }
        } ?: onResult(false)
    }

    fun checkCanAddGroupMembers(chatId: Long, onResult: (Boolean) -> Unit) {
        client?.send(TdApi.GetMe()) { me ->
            val user = me as? TdApi.User
            if (user == null) {
                onResult(false)
            } else {
                client?.send(TdApi.GetChatMember(chatId, TdApi.MessageSenderUser(user.id))) { result ->
                    val status = (result as? TdApi.ChatMember)?.status
                    val allowed = when (status) {
                        is TdApi.ChatMemberStatusCreator -> true
                        is TdApi.ChatMemberStatusAdministrator -> status.rights.canInviteUsers
                        else -> false
                    }
                    onResult(allowed)
                } ?: onResult(false)
            }
        } ?: onResult(false)
    }

    fun loadGroupTopicsEnabled(chatId: Long, onResult: (Boolean) -> Unit) {
        val chat = chats[chatId]
        val type = chat?.type as? TdApi.ChatTypeSupergroup
        if (type == null || type.isChannel) { onResult(false); return }
        client?.send(TdApi.GetSupergroup(type.supergroupId)) { result ->
            onResult((result as? TdApi.Supergroup)?.isForum == true)
        } ?: onResult(false)
    }

    fun setGroupTopicsEnabled(chatId: Long, enabled: Boolean, onResult: (Boolean, String) -> Unit) {
        val chat = chats[chatId]
        val type = chat?.type as? TdApi.ChatTypeSupergroup
        if (type == null || type.isChannel) {
            onResult(false, "Topics hanya disokong untuk supergroup biasa.")
            return
        }
        client?.send(TdApi.ToggleSupergroupIsForum(type.supergroupId, enabled, false, false)) { result ->
            if (result is TdApi.Ok) {
                // TDLib Ok ialah pengesahan bahawa arahan toggle diterima.
                // Jangan batalkan status ON berdasarkan bacaan GetSupergroup yang mungkin belum segar.
                onResult(true, if (enabled) "Topics berjaya diaktifkan." else "Topics berjaya dinyahaktifkan.")
            } else {
                val error = result as? TdApi.Error
                onResult(false, error?.let { "Gagal mengubah Topics (${it.code}): ${it.message}" } ?: "Tetapan Topics tidak dapat diubah.")
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }


    fun loadGroupPermissions(chatId: Long, onResult: (GroupPermissionSettings?, String?) -> Unit) {
        fun read(chat: TdApi.Chat?) {
            if (chat == null) { onResult(null, "Maklumat group tidak dapat dimuatkan."); return }
            val p = chat.permissions
            val type = chat.type as? TdApi.ChatTypeSupergroup
            if (type == null) {
                onResult(
                    GroupPermissionSettings.from(p, 0, 0, false, false),
                    null
                )
                return
            }
            var delay = 0
            var paid = 0L
            var paidAllowed = false
            val remaining = java.util.concurrent.atomic.AtomicInteger(2)
            fun finish() {
                if (remaining.decrementAndGet() == 0) {
                    onResult(GroupPermissionSettings.from(p, delay, paid, paidAllowed, true), null)
                }
            }
            client?.send(TdApi.GetSupergroupFullInfo(type.supergroupId)) { result ->
                if (result is TdApi.SupergroupFullInfo) {
                    delay = result.slowModeDelay
                    paidAllowed = result.canEnablePaidMessages
                }
                finish()
            } ?: finish()
            client?.send(TdApi.GetSupergroup(type.supergroupId)) { result ->
                if (result is TdApi.Supergroup) paid = result.paidMessageStarCount
                finish()
            } ?: finish()
        }
        val cached = chats[chatId]
        if (cached != null) read(cached)
        else client?.send(TdApi.GetChat(chatId)) { result ->
            val chat = result as? TdApi.Chat
            if (chat != null) chats[chatId] = chat
            read(chat)
        } ?: onResult(null, "TDLib belum bersedia.")
    }

    fun saveGroupPermissions(chatId: Long, settings: GroupPermissionSettings, onResult: (Boolean, String) -> Unit) {
        val chat = chats[chatId]
        val type = chat?.type as? TdApi.ChatTypeSupergroup
        val permissions = TdApi.ChatPermissions(
            settings.canSendText,
            settings.canSendAudios,
            settings.canSendDocuments,
            settings.canSendPhotos,
            settings.canSendVideos,
            settings.canSendVideoNotes,
            settings.canSendVoiceNotes,
            settings.canSendPolls,
            settings.canSendOtherMessages,
            settings.canAddLinkPreviews,
            chat?.permissions?.canReactToMessages ?: true,
            settings.canEditTag,
            settings.canChangeInfo,
            settings.canInviteUsers,
            settings.canPinMessages,
            chat?.permissions?.canCreateTopics ?: true
        )
        client?.send(TdApi.SetChatPermissions(chatId, permissions)) { result ->
            if (result !is TdApi.Ok) {
                val error = result as? TdApi.Error
                onResult(false, error?.let { "Gagal menyimpan Permissions (${it.code}): ${it.message}" } ?: "Permissions gagal disimpan.")
                return@send
            }
            fun savePaid() {
                if (type == null) {
                    onResult(true, "Permissions berjaya disimpan.")
                    return
                }
                client?.send(TdApi.SetChatPaidMessageStarCount(chatId, settings.paidMessageStars)) { paidResult ->
                    if (paidResult is TdApi.Ok) onResult(true, "Permissions berjaya disimpan.")
                    else {
                        val error = paidResult as? TdApi.Error
                        onResult(false, error?.let { "Permissions disimpan tetapi tetapan Stars gagal (${it.code}): ${it.message}" } ?: "Permissions disimpan tetapi tetapan Stars gagal.")
                    }
                } ?: onResult(false, "TDLib belum bersedia untuk menyimpan Stars.")
            }
            if (type == null) {
                onResult(true, "Permissions berjaya disimpan.")
            } else {
                client?.send(TdApi.SetChatSlowModeDelay(chatId, settings.slowModeSeconds)) { slowResult ->
                    if (slowResult is TdApi.Ok) savePaid()
                    else {
                        val error = slowResult as? TdApi.Error
                        onResult(false, error?.let { "Permissions disimpan tetapi Slow Mode gagal (${it.code}): ${it.message}" } ?: "Permissions disimpan tetapi Slow Mode gagal.")
                    }
                } ?: onResult(false, "TDLib belum bersedia untuk menyimpan Slow Mode.")
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun loadRemovedGroupUsers(chatId: Long, onResult: (List<RemovedGroupUser>, String?) -> Unit) {
        val type = chats[chatId]?.type as? TdApi.ChatTypeSupergroup
        if (type == null) {
            onResult(emptyList(), "Senarai Removed Users hanya disokong untuk supergroup.")
            return
        }
        client?.send(TdApi.GetSupergroupMembers(type.supergroupId, TdApi.SupergroupMembersFilterBanned(""), 0, 200)) { result ->
            if (result is TdApi.ChatMembers) {
                val ids = result.members.mapNotNull { (it.memberId as? TdApi.MessageSenderUser)?.userId }.distinct()
                if (ids.isEmpty()) { onResult(emptyList(), null); return@send }
                val rows = ConcurrentHashMap<Long, RemovedGroupUser>()
                val remaining = java.util.concurrent.atomic.AtomicInteger(ids.size)
                ids.forEach { userId ->
                    client?.send(TdApi.GetUser(userId)) { user ->
                        if (user is TdApi.User) {
                            rows[userId] = RemovedGroupUser(
                                userId,
                                listOf(user.firstName, user.lastName).filter { it.isNotBlank() }.joinToString(" ").ifBlank { "Pengguna Telegram" },
                                user.usernames?.activeUsernames?.firstOrNull().orEmpty()
                            )
                        }
                        if (remaining.decrementAndGet() == 0) onResult(rows.values.sortedBy { it.name.lowercase() }, null)
                    } ?: run {
                        if (remaining.decrementAndGet() == 0) onResult(rows.values.sortedBy { it.name.lowercase() }, null)
                    }
                }
            } else {
                val error = result as? TdApi.Error
                onResult(emptyList(), error?.let { "Gagal memuatkan Removed Users (${it.code}): ${it.message}" } ?: "Senarai Removed Users tidak dapat dimuatkan.")
            }
        } ?: onResult(emptyList(), "TDLib belum bersedia.")
    }

    fun searchGroupMembersForRemoval(chatId: Long, query: String, onResult: (List<RemovedGroupUser>, String?) -> Unit) {
        client?.send(TdApi.SearchChatMembers(chatId, query, 50, null)) { result ->
            if (result is TdApi.ChatMembers) {
                val ids = result.members.filter {
                    it.status is TdApi.ChatMemberStatusMember || it.status is TdApi.ChatMemberStatusRestricted
                }.mapNotNull { (it.memberId as? TdApi.MessageSenderUser)?.userId }.distinct()
                if (ids.isEmpty()) { onResult(emptyList(), null); return@send }
                val rows = ConcurrentHashMap<Long, RemovedGroupUser>()
                val remaining = java.util.concurrent.atomic.AtomicInteger(ids.size)
                ids.forEach { userId ->
                    client?.send(TdApi.GetUser(userId)) { user ->
                        if (user is TdApi.User) rows[userId] = RemovedGroupUser(
                            userId,
                            listOf(user.firstName, user.lastName).filter { it.isNotBlank() }.joinToString(" ").ifBlank { "Pengguna Telegram" },
                            user.usernames?.activeUsernames?.firstOrNull().orEmpty()
                        )
                        if (remaining.decrementAndGet() == 0) onResult(rows.values.sortedBy { it.name.lowercase() }, null)
                    } ?: run {
                        if (remaining.decrementAndGet() == 0) onResult(rows.values.sortedBy { it.name.lowercase() }, null)
                    }
                }
            } else {
                val error = result as? TdApi.Error
                onResult(emptyList(), error?.let { "Carian ahli gagal (${it.code}): ${it.message}" } ?: "Ahli group tidak dapat dicari.")
            }
        } ?: onResult(emptyList(), "TDLib belum bersedia.")
    }

    fun removeGroupUser(chatId: Long, userId: Long, onResult: (Boolean, String) -> Unit) {
        client?.send(TdApi.SetChatMemberStatus(chatId, TdApi.MessageSenderUser(userId), TdApi.ChatMemberStatusBanned(0))) { result ->
            if (result is TdApi.Ok) onResult(true, "Ahli berjaya dikeluarkan dan disekat daripada group.")
            else {
                val error = result as? TdApi.Error
                onResult(false, error?.let { "Gagal membuang ahli (${it.code}): ${it.message}" } ?: "Ahli tidak dapat dibuang.")
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun restoreRemovedGroupUser(chatId: Long, userId: Long, onResult: (Boolean, String) -> Unit) {
        client?.send(TdApi.SetChatMemberStatus(chatId, TdApi.MessageSenderUser(userId), TdApi.ChatMemberStatusMember())) { result ->
            if (result is TdApi.Ok) onResult(true, "Sekatan ahli berjaya dibatalkan.")
            else {
                val error = result as? TdApi.Error
                onResult(false, error?.let { "Gagal membenarkan ahli masuk semula (${it.code}): ${it.message}" } ?: "Sekatan tidak dapat dibatalkan.")
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun loadChatAvailableReactions(chatId: Long, onResult: (String, List<String>) -> Unit) {
        fun publish(chat: TdApi.Chat?) {
            val available = chat?.availableReactions
            when (available) {
                is TdApi.ChatAvailableReactionsAll -> onResult("All reactions", emptyList())
                is TdApi.ChatAvailableReactionsSome -> {
                    val emojis = available.reactions.orEmpty().mapNotNull { (it as? TdApi.ReactionTypeEmoji)?.emoji }
                    onResult(if (emojis.isEmpty()) "No reactions" else "Some reactions", emojis)
                }
                else -> onResult("All reactions", emptyList())
            }
        }
        val cached = chats[chatId]
        if (cached != null) {
            publish(cached)
        } else {
            client?.send(TdApi.GetChat(chatId)) { result ->
                val chat = result as? TdApi.Chat
                if (chat != null) chats[chatId] = chat
                publish(chat)
            } ?: onResult("All reactions", emptyList())
        }
    }

    fun setChatAvailableReactions(
        chatId: Long,
        mode: String,
        emojis: List<String>,
        onResult: (Boolean, String) -> Unit
    ) {
        val available: TdApi.ChatAvailableReactions = when (mode) {
            "All reactions" -> TdApi.ChatAvailableReactionsAll(11)
            "No reactions" -> TdApi.ChatAvailableReactionsSome(emptyArray<TdApi.ReactionType>(), 1)
            "Some reactions" -> {
                val clean = emojis.distinct().filter { it.isNotBlank() }
                if (clean.isEmpty()) {
                    onResult(false, "Pilih sekurang-kurangnya satu emoji untuk Some reactions.")
                    return
                }
                val reactions = clean.map { TdApi.ReactionTypeEmoji(it) as TdApi.ReactionType }.toTypedArray()
                TdApi.ChatAvailableReactionsSome(reactions, 11)
            }
            else -> {
                onResult(false, "Pilihan reactions tidak sah.")
                return
            }
        }
        client?.send(TdApi.SetChatAvailableReactions(chatId, available)) { result ->
            if (result is TdApi.Ok) {
                client?.send(TdApi.GetChat(chatId)) { updated ->
                    (updated as? TdApi.Chat)?.let { chats[chatId] = it; publishChats() }
                    onResult(true, "Tetapan reactions berjaya dikemas kini.")
                } ?: onResult(true, "Tetapan reactions berjaya dikemas kini.")
            } else {
                val error = result as? TdApi.Error
                onResult(false, error?.let { "Gagal mengubah reactions (${it.code}): ${it.message}" } ?: "Tetapan reactions gagal dikemas kini.")
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun updateGroupDetails(chatId: Long, newTitle: String, newDescription: String, onResult: (Boolean, String) -> Unit) {
        val cleanTitle = newTitle.trim()
        val cleanDescription = newDescription.trim()
        if (cleanTitle.isBlank() || cleanTitle.length > 128) {
            onResult(false, "Nama group mesti 1 hingga 128 aksara.")
            return
        }
        fun saveDescription() {
            client?.send(TdApi.SetChatDescription(chatId, cleanDescription)) { result ->
                if (result is TdApi.Ok) {
                    client?.send(TdApi.GetChat(chatId)) { updated ->
                        if (updated is TdApi.Chat) { chats[chatId] = updated; publishChats() }
                        groupInfoState.value = groupInfoState.value?.takeIf { it.chatId == chatId }?.copy(title = cleanTitle, description = cleanDescription)
                        onResult(true, "Maklumat group berjaya disimpan.")
                    } ?: onResult(true, "Maklumat group berjaya disimpan.")
                } else {
                    val error = result as? TdApi.Error
                    onResult(false, error?.let { "Gagal menyimpan penerangan (${it.code}): ${it.message}" } ?: "Gagal menyimpan penerangan group.")
                }
            } ?: onResult(false, "TDLib belum bersedia.")
        }
        val currentTitle = chats[chatId]?.title.orEmpty()
        if (cleanTitle == currentTitle) {
            saveDescription()
        } else {
            client?.send(TdApi.SetChatTitle(chatId, cleanTitle)) { result ->
                if (result is TdApi.Ok) saveDescription()
                else {
                    val error = result as? TdApi.Error
                    onResult(false, error?.let { "Gagal menukar nama (${it.code}): ${it.message}" } ?: "Gagal menukar nama group.")
                }
            } ?: onResult(false, "TDLib belum bersedia.")
        }
    }

    fun renameGroup(chatId: Long, newTitle: String, onResult: (Boolean, String) -> Unit) {
        val clean = newTitle.trim()
        if (clean.isBlank() || clean.length > 128) { onResult(false, "Nama group mesti 1 hingga 128 aksara."); return }
        client?.send(TdApi.SetChatTitle(chatId, clean)) { result ->
            if (result is TdApi.Ok) {
                client?.send(TdApi.GetChat(chatId)) { updated ->
                    if (updated is TdApi.Chat) { chats[chatId] = updated; publishChats() }
                    groupInfoState.value = groupInfoState.value?.copy(title = clean)
                    onResult(true, "Nama group berjaya dikemaskini.")
                } ?: onResult(true, "Nama group berjaya dikemaskini.")
            } else if (result is TdApi.Error) onResult(false, "Gagal tukar nama: ${result.message}")
        } ?: onResult(false, "TDLib belum bersedia.")
    }
    fun openSavedMessages(onReady: (Long) -> Unit, onError: (String) -> Unit = { contactsErrorState.value = it }) {
        val tdClient = client ?: run { onError("TDLib belum bersedia."); return }
        tdClient.send(TdApi.GetMe()) { meResult ->
            if (meResult is TdApi.User) {
                val existing = findPrivateChatIdForUser(meResult.id)
                if (existing != null) onReady(existing)
                else tdClient.send(TdApi.CreatePrivateChat(meResult.id, true)) { chatResult ->
                    if (chatResult is TdApi.Chat) { chats[chatResult.id] = chatResult; publishChats(); onReady(chatResult.id) }
                    else if (chatResult is TdApi.Error) onError("Gagal membuka Saved Messages: ${chatResult.message}")
                    else onError("Gagal membuka Saved Messages.")
                }
            } else if (meResult is TdApi.Error) onError("Gagal mendapatkan akaun: ${meResult.message}")
            else onError("Gagal mendapatkan maklumat akaun.")
        }
    }
    fun openPrivateChat(userId: Long, onReady: (Long) -> Unit) {
        val existing = findPrivateChatIdForUser(userId)
        if (existing != null) {
            onReady(existing)
            return
        }
        client?.send(TdApi.CreatePrivateChat(userId, true)) { result ->
            if (result is TdApi.Chat) {
                chats[result.id] = result
                publishChats()
                onReady(result.id)
            } else if (result is TdApi.Error) {
                contactsErrorState.value = "Gagal membuka kenalan: ${result.message}"
            }
        } ?: run { contactsErrorState.value = "TDLib belum bersedia." }
    }

    private fun updateStoryChatAvatar(chat: TdApi.Chat) {
        val photo = chat.photo?.small
        val localPath = photo?.let { file ->
            mediaPaths[file.id] ?: file.local?.takeIf { it.isDownloadingCompleted && it.path.isNotBlank() }?.path
        }
        storyChatsState.value = storyChatsState.value.map { row ->
            if (row.chatId == chat.id) row.copy(title = chat.title.ifBlank { row.title }, photoPath = localPath) else row
        }
        if (photo != null && localPath == null && pendingChatPhotoDownloads.add(photo.id)) {
            client?.send(TdApi.DownloadFile(photo.id, 5, 0L, 0L, false)) { result ->
                if (result is TdApi.Error) pendingChatPhotoDownloads.remove(photo.id)
                else if (result is TdApi.File && result.local?.isDownloadingCompleted == true && result.local.path.isNotBlank()) {
                    mediaPaths[result.id] = result.local.path
                    pendingChatPhotoDownloads.remove(result.id)
                    storyChatsState.value = storyChatsState.value.map { row ->
                        if (row.chatId == chat.id) row.copy(photoPath = result.local.path) else row
                    }
                }
            } ?: pendingChatPhotoDownloads.remove(photo.id)
        }
    }

    private fun registerPostedStory(story: TdApi.Story) {
        val chatId = story.posterChatId
        val chat = chats[chatId]
        val previous = storyChatsState.value.firstOrNull { it.chatId == chatId }
        val ids = (previous?.storyIds.orEmpty() + story.id).distinct()
        val row = TelegramStoryChatRow(
            chatId = chatId,
            title = chat?.title?.takeIf { it.isNotBlank() } ?: previous?.title ?: "Story saya",
            storyCount = maxOf(previous?.storyCount ?: 0, ids.size),
            latestDate = maxOf(previous?.latestDate ?: 0, story.date),
            isUnread = false,
            photoPath = chat?.photo?.small?.let { file ->
                mediaPaths[file.id] ?: file.local?.takeIf { it.isDownloadingCompleted && it.path.isNotBlank() }?.path
            } ?: previous?.photoPath,
            storyIds = ids
        )
        storyChatsState.value = listOf(row) + storyChatsState.value.filterNot { it.chatId == chatId }
        android.util.Log.i("NTCHAT_STORY", "Posted own story inserted into strip; chat=$chatId story=${story.id}")
        if (chat == null) {
            client?.send(TdApi.GetChat(chatId)) { result ->
                if (result is TdApi.Chat) {
                    chats[chatId] = result
                    updateStoryChatAvatar(result)
                }
            }
        } else updateStoryChatAvatar(chat)
    }
    fun loadActiveStories() {
        // Kekalkan cache supaya Story tidak hilang apabila jalur Story ditutup dan dibuka semula.
        if (storyChatsState.value.isEmpty()) storyChatsLoadingState.value = true
        val activeClient = client ?: run {
            storyChatsLoadingState.value = false
            return
        }
        val finished = java.util.concurrent.atomic.AtomicBoolean(false)
        val startedAt = System.currentTimeMillis()

        fun finish() {
            if (finished.compareAndSet(false, true)) {
                storyChatsLoadingState.value = false
                android.util.Log.i("NTCHAT_STORY", "Active story loading finished; rows=${storyChatsState.value.size}")
            }
        }

        fun loadNextPage() {
            if (finished.get()) return
            if (System.currentTimeMillis() - startedAt > 25000L) {
                android.util.Log.w("NTCHAT_STORY", "Active story loading timed out")
                finish()
                return
            }
            activeClient.send(TdApi.LoadActiveStories(TdApi.StoryListMain())) { result ->
                when (result) {
                    is TdApi.Ok -> {
                        android.util.Log.i("NTCHAT_STORY", "LoadActiveStories page loaded; rows=${storyChatsState.value.size}")
                        loadNextPage()
                    }
                    is TdApi.Error -> {
                        if (result.code != 404) {
                            android.util.Log.e("NTCHAT_STORY", "LoadActiveStories failed: ${result.code} ${result.message}")
                        }
                        finish()
                    }
                    else -> {
                        android.util.Log.w("NTCHAT_STORY", "Unexpected LoadActiveStories response: ${result.javaClass.simpleName}")
                        finish()
                    }
                }
            }
        }

        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            if (!finished.get()) {
                android.util.Log.w("NTCHAT_STORY", "Active story loading watchdog fired")
                finish()
            }
        }, 27000L)

        // Muat Story akaun sendiri secara berasingan; senarai utama TDLib
        // tidak semestinya menghantar akaun semasa dalam LoadActiveStories.
        activeClient.send(TdApi.GetMe()) { meResult ->
            val me = meResult as? TdApi.User ?: return@send
            activeClient.send(TdApi.CreatePrivateChat(me.id, true)) { selfChatResult ->
                val selfChat = selfChatResult as? TdApi.Chat ?: return@send
                activeClient.send(TdApi.GetChatActiveStories(selfChat.id)) { ownStoriesResult ->
                    if (ownStoriesResult is TdApi.ChatActiveStories) {
                        val own = ownStoriesResult
                        val existing = storyChatsState.value.filterNot { it.chatId == own.chatId }
                        val ownRow = if (own.stories.isNullOrEmpty()) null else TelegramStoryChatRow(
                            chatId = own.chatId,
                            title = selfChat.title.ifBlank { "Story saya" },
                            storyCount = own.stories.size,
                            latestDate = own.stories.maxOfOrNull { it.date } ?: 0,
                            isUnread = own.stories.any { it.storyId > own.maxReadStoryId },
                            photoPath = selfChat.photo?.small?.let { file ->
                                mediaPaths[file.id] ?: file.local?.takeIf { it.isDownloadingCompleted && it.path.isNotBlank() }?.path
                            },
                            storyIds = own.stories.sortedBy { it.date }.map { it.storyId }
                        )
                        storyChatsState.value = (listOfNotNull(ownRow) + existing)
                            .distinctBy { it.chatId }
                    }
                }
            }
        }

        loadNextPage()
    }

    fun openStory(chatId: Long, storyId: Int) {
        val title = chats[chatId]?.title ?: "Telegram Story"
        val activeClient = client ?: run {
            storyViewLoadingState.value = false
            storyViewState.value = null
            return
        }
        storyViewLoadingState.value = true
        storyDownloadProgressState.value = 0
        storyDownloadFileId = 0
        storyViewState.value = TelegramStoryView(chatId, storyId, title)
        activeClient.send(TdApi.GetStory(chatId, storyId, false)) { result ->
            if (result !is TdApi.Story) {
                storyViewState.value = null
                storyViewLoadingState.value = false
                return@send
            }

            val photoFile = (result.content as? TdApi.StoryContentPhoto)?.photo?.sizes
                ?.maxByOrNull { it.width.toLong() * it.height.toLong() }?.photo
            val video = (result.content as? TdApi.StoryContentVideo)?.video
            val file = photoFile ?: video?.video
            if (file == null) {
                storyViewState.value = null
                storyViewLoadingState.value = false
                return@send
            }

            val linkArea = result.areas?.firstOrNull { it.type is TdApi.StoryAreaTypeLink }
            val storyLinkUrl = (linkArea?.type as? TdApi.StoryAreaTypeLink)?.url.orEmpty()
            val storyLinkLabel = result.caption?.text?.lineSequence()?.lastOrNull().orEmpty()
            val storyMusic = result.music
            val storyMusicFile = storyMusic?.audio
            fun publishStoryFile(path: String) {
                storyViewState.value = TelegramStoryView(
                    chatId = chatId,
                    storyId = storyId,
                    title = title,
                    photoPath = if (video == null) path else null,
                    videoPath = if (video != null) path else null,
                    isVideo = video != null,
                    canBeDeleted = result.canBeDeleted,
                    caption = result.caption?.text.orEmpty(),
                    canBeForwarded = result.canBeForwarded,
                    canGetStatistics = result.canGetStatistics,
                    linkUrl = storyLinkUrl,
                    linkLabel = storyLinkLabel,
                    musicPath = storyMusicFile?.local?.takeIf { it.isDownloadingCompleted && it.path.isNotBlank() }?.path,
                    musicTitle = storyMusic?.title.orEmpty()
                )
                storyViewLoadingState.value = false
                if (storyMusicFile != null && storyMusicFile.local?.isDownloadingCompleted != true) {
                    activeClient.send(TdApi.DownloadFile(storyMusicFile.id, 20, 0L, 0L, false)) { musicDownload ->
                        if (musicDownload is TdApi.File && musicDownload.local?.isDownloadingCompleted == true && !musicDownload.local.path.isNullOrBlank()) {
                            val current = storyViewState.value
                            if (current?.chatId == chatId && current.storyId == storyId) {
                                storyViewState.value = current.copy(musicPath = musicDownload.local.path)
                            }
                        }
                    }
                }
            }

            val local = file.local
            if (local != null && local.isDownloadingCompleted && local.path.isNotBlank()) {
                storyDownloadProgressState.value = 100
                publishStoryFile(local.path)
            } else {
                storyDownloadFileId = file.id
                storyDownloadProgressState.value = if (file.size > 0L && local != null) ((local.downloadedSize * 100L / file.size).toInt()).coerceIn(0, 99) else 0
                activeClient.send(TdApi.DownloadFile(file.id, 20, 0L, 0L, false)) { download ->
                    if (download is TdApi.File && download.local?.isDownloadingCompleted == true &&
                        !download.local.path.isNullOrBlank()
                    ) {
                        storyDownloadProgressState.value = 100
                        storyDownloadFileId = 0
                        publishStoryFile(download.local.path)
                    } else {
                        storyDownloadFileId = 0
                        storyDownloadProgressState.value = 0
                        storyViewState.value = null
                        storyViewLoadingState.value = false
                        val error = download as? TdApi.Error
                        if (error != null) messageErrorState.value =
                            "Gagal memuat turun Story (${error.code}): ${error.message}"
                    }
                }
            }
            activeClient.send(TdApi.OpenStory(chatId, storyId)) { openResult ->
                if (openResult is TdApi.Error) {
                    android.util.Log.w("NTCHAT_STORY", "OpenStory failed chat=$chatId story=$storyId: ${openResult.message}")
                }
            }
        }
    }

    fun deleteStory(chatId: Long, storyId: Int, onResult: (Boolean, String) -> Unit = { _, _ -> }) {
        val tdClient = client ?: run {
            onResult(false, "TDLib belum bersedia.")
            return
        }
        tdClient.send(TdApi.DeleteStory(chatId, storyId)) { result ->
            if (result is TdApi.Ok) {
                storyViewState.value = null
                loadActiveStories()
                onResult(true, "Story berjaya dipadam.")
            } else {
                val error = result as? TdApi.Error
                onResult(false, "Gagal memadam Story (${error?.code ?: "?"}): ${error?.message ?: "ralat"}")
            }
        }
    }

    private fun buildStoryLinkArea(linkUrl: String): TdApi.InputStoryAreas? {
        val url = linkUrl.trim()
        if (!url.startsWith("https://", ignoreCase = true)) return null
        return TdApi.InputStoryAreas(arrayOf(
            TdApi.InputStoryArea(
                TdApi.AreaPosition(50.0, 78.0, 46.0, 12.0, 0.0, 8.0),
                TdApi.InputStoryAreaTypeLink(url)
            )
        ))
    }

    private fun buildStoryMusic(path: String): TdApi.InputAudio? {
        if (path.isBlank()) return null
        val file = File(path)
        if (!file.exists() || file.length() <= 0L) throw IllegalArgumentException("Fail muzik tidak ditemui.")
        val retriever = android.media.MediaMetadataRetriever()
        val metadata = try {
            retriever.setDataSource(file.absolutePath)
            val duration = retriever.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull() ?: 0L
            val title = retriever.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_TITLE).orEmpty()
            val performer = retriever.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_ARTIST).orEmpty()
            if (duration <= 0L || duration > 60000L) throw IllegalArgumentException("Muzik Story mestilah berdurasi tidak melebihi 60 saat.")
            Triple(((duration + 999L) / 1000L).toInt().coerceAtLeast(1), title, performer)
        } finally { retriever.release() }
        return TdApi.InputAudio(TdApi.InputFileLocal(file.absolutePath), null, metadata.first, metadata.second.take(64), metadata.third.take(64))
    }

    fun postVideoStory(path: String, caption: String = "", privacyMode: String = "contacts", linkLabel: String = "", linkUrl: String = "", onResult: (Boolean, String) -> Unit = { _, _ -> }, musicPath: String = "", isCompressedRetry: Boolean = false) {
        val tdClient = client ?: run { onResult(false, "TDLib belum bersedia."); return }
        val source = File(path)
        if (!source.exists() || !source.isFile || source.length() <= 0L) { onResult(false, "Fail video tidak ditemui atau kosong."); return }
        val storyVideoLimitBytes = 28L * 1024L * 1024L
        if (source.length() > storyVideoLimitBytes && !isCompressedRetry) {
            val context = appContext
            if (context == null) { onResult(false, "Pemampatan video tidak tersedia. Mulakan semula aplikasi dan cuba lagi."); return }
            messageErrorState.value = "Video melebihi had Story. Memampatkan video secara automatik..."
            StoryVideoCompressor.compress(context, source.absolutePath, onProgress = { progress ->
                messageErrorState.value = progress
            }) { success, compressedPath ->
                if (!success) {
                    messageErrorState.value = compressedPath
                    onResult(false, compressedPath)
                } else {
                    val compressed = File(compressedPath)
                    if (!compressed.exists() || compressed.length() <= 0L || compressed.length() > storyVideoLimitBytes) {
                        compressed.delete()
                        val error = "Video masih melebihi had 28 MB selepas pemampatan. Cuba video lebih pendek."
                        messageErrorState.value = error
                        onResult(false, error)
                    } else {
                        messageErrorState.value = "Pemampatan selesai. Menghantar Story..."
                        postVideoStory(compressed.absolutePath, caption, privacyMode, linkLabel, linkUrl, { posted, message ->
                            if (!posted) compressed.delete()
                            onResult(posted, message)
                        }, musicPath, true)
                    }
                }
            }
            return
        }
        try {
            val retriever = android.media.MediaMetadataRetriever()
            retriever.setDataSource(source.absolutePath)
            val durationMs = retriever.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull() ?: 0L
            retriever.release()
            val duration = durationMs / 1000.0
            if (duration <= 0.0 || duration > 60.0) { onResult(false, "Video Story mestilah berdurasi 1 hingga 60 saat."); return }
            messageErrorState.value = "Memuat naik video Story..."
            openSavedMessages(onReady = { savedMessagesChatId ->
                val privacy: TdApi.StoryPrivacySettings = when (privacyMode) {
                    "everyone" -> TdApi.StoryPrivacySettingsEveryone()
                    "close_friends" -> TdApi.StoryPrivacySettingsCloseFriends()
                    else -> TdApi.StoryPrivacySettingsContacts()
                }
                val content = TdApi.InputStoryContentVideo(TdApi.InputFileLocal(source.absolutePath), intArrayOf(), duration, 0.0, false)
                val captionText = if (linkLabel.isNotBlank() && linkUrl.startsWith("https://")) (caption.trim() + "\n" + linkLabel.trim()) else caption.trim()
                val captionEntities = if (linkLabel.isNotBlank() && linkUrl.startsWith("https://")) arrayOf(
                    TdApi.TextEntity(caption.trim().length + 1, linkLabel.trim().length, TdApi.TextEntityTypeTextUrl(linkUrl.trim()))
                ) else emptyArray()
                tdClient.send(TdApi.PostStory(savedMessagesChatId, content, buildStoryLinkArea(if (linkLabel.isNotBlank()) linkUrl else ""), TdApi.FormattedText(captionText, captionEntities), buildStoryMusic(musicPath), privacy, intArrayOf(), 86400, null, false, false)) { result ->
                    if (result is TdApi.Story) {
                        messageErrorState.value = "Video diterima Telegram. Menunggu pengesahan muat naik..."
                        val temporaryId = result.id
                        pendingStoryPostCallbacks[temporaryId] = { success, message ->
                            messageErrorState.value = if (success) "" else message
                            onResult(success, message)
                        }
                        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
                            pendingStoryPostCallbacks.remove(temporaryId)?.invoke(false, "Muat naik video belum disahkan oleh Telegram. Cuba semak sambungan dan terbitkan semula.")
                        }, 120000L)
                        android.util.Log.i("NTCHAT_STORY", "Video story accepted temporarily; id=" + temporaryId + ", posting=" + result.isBeingPosted)
                    }
                    else { val error = result as? TdApi.Error; onResult(false, "Gagal menerbitkan video (${error?.code ?: "?"}): ${error?.message ?: "ralat"}") }
                }
            }, onError = { message -> onResult(false, message) })
        } catch (error: Exception) { onResult(false, "Video tidak dapat diproses: ${error.message ?: "ralat"}") }
    }

    fun setStoryReaction(chatId: Long, storyId: Int, emoji: String, onResult: (Boolean, String) -> Unit = { _, _ -> }) {
        val tdClient = client ?: run { onResult(false, "TDLib belum bersedia."); return }
        tdClient.send(TdApi.SetStoryReaction(chatId, storyId, TdApi.ReactionTypeEmoji(emoji), true)) { result ->
            if (result is TdApi.Ok) onResult(true, "Reaksi dihantar.") else { val error = result as? TdApi.Error; onResult(false, "Gagal menghantar reaksi: ${error?.message ?: "ralat"}") }
        }
    }

    fun loadStoryStatistics(chatId: Long, storyId: Int, isDark: Boolean = false) {
        val tdClient = client ?: return
        storyStatisticsState.value = null
        tdClient.send(TdApi.GetStoryStatistics(chatId, storyId, isDark)) { result ->
            if (result is TdApi.StoryStatistics) {
                fun resolveGraph(graph: TdApi.StatisticalGraph, callback: (String) -> Unit) {
                    when (graph) {
                        is TdApi.StatisticalGraphData -> callback(graph.jsonData)
                        is TdApi.StatisticalGraphError -> callback(graph.errorMessage)
                        is TdApi.StatisticalGraphAsync -> tdClient.send(TdApi.GetStatisticalGraph(chatId, graph.token, 0L)) { loaded ->
                            when (loaded) {
                                is TdApi.StatisticalGraphData -> callback(loaded.jsonData)
                                is TdApi.StatisticalGraphError -> callback(loaded.errorMessage)
                                else -> callback("Graf tidak dapat dimuatkan.")
                            }
                        }
                        else -> callback("Tiada data.")
                    }
                }
                resolveGraph(result.storyInteractionGraph) { interactions ->
                    resolveGraph(result.storyReactionGraph) { reactions ->
                        storyStatisticsState.value = interactions to reactions
                    }
                }
            } else {
                val error = result as? TdApi.Error
                storyStatisticsState.value = ("Statistik tidak tersedia: " + (error?.message ?: "ralat")) to ""
            }
        }
    }

    fun forwardStory(chatId: Long, storyId: Int, destinationChatId: Long, onResult: (Boolean, String) -> Unit = { _, _ -> }) {
        val tdClient = client ?: run { onResult(false, "TDLib belum bersedia."); return }
        tdClient.send(TdApi.SendMessage(destinationChatId, null, null, null, null, TdApi.InputMessageStory(chatId, storyId))) { result ->
            if (result is TdApi.Message) onResult(true, "Story berjaya dikongsi.")
            else { val error = result as? TdApi.Error; onResult(false, "Gagal berkongsi Story: " + (error?.message ?: "ralat")) }
        }
    }

    fun saveStoryToGallery(path: String, isVideo: Boolean, onResult: (Boolean, String) -> Unit = { _, _ -> }) {
        try {
            val source = File(path)
            if (!source.exists() || source.length() <= 0L) { onResult(false, "Fail Story tidak tersedia."); return }
            val resolver = appContext?.contentResolver
            if (resolver == null) { onResult(false, "Akses storan tidak tersedia."); return }
            val values = android.content.ContentValues().apply {
                put(android.provider.MediaStore.MediaColumns.DISPLAY_NAME, "NTCHAT_STORY_" + System.currentTimeMillis() + if (isVideo) ".mp4" else ".jpg")
                put(android.provider.MediaStore.MediaColumns.MIME_TYPE, if (isVideo) "video/mp4" else "image/jpeg")
                if (android.os.Build.VERSION.SDK_INT >= 29) put(android.provider.MediaStore.MediaColumns.RELATIVE_PATH, if (isVideo) "Movies/NT-CHAT" else "Pictures/NT-CHAT")
            }
            val collection = if (isVideo) android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI else android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            val uri = resolver.insert(collection, values) ?: throw IllegalStateException("Tidak dapat mencipta fail galeri.")
            resolver.openOutputStream(uri)?.use { output -> source.inputStream().use { input -> input.copyTo(output) } }
                ?: throw IllegalStateException("Tidak dapat menulis ke galeri.")
            onResult(true, "Story disimpan ke galeri.")
        } catch (error: Exception) { onResult(false, "Gagal menyimpan Story: " + (error.message ?: "ralat")) }
    }

    fun loadStoryInteractions(storyId: Int) {
        val tdClient = client ?: return
        tdClient.send(TdApi.GetStoryInteractions(storyId, "", false, false, true, "", 100)) { result ->
            if (result is TdApi.StoryInteractions) {
                storyInteractionsCountState.value = result.totalCount
                storyInteractionsState.value = result.interactions.map { interaction ->
                    val actorId = when (val actor = interaction.actorId) { is TdApi.MessageSenderUser -> actor.userId; is TdApi.MessageSenderChat -> actor.chatId; else -> 0L }
                    val label = when (val type = interaction.type) { is TdApi.StoryInteractionTypeView -> "Dilihat"; is TdApi.StoryInteractionTypeForward -> "Dikongsi"; is TdApi.StoryInteractionTypeRepost -> "Dikongsi semula"; else -> "Interaksi" }
                    val reaction = (interaction.type as? TdApi.StoryInteractionTypeView)?.chosenReactionType?.let { (it as? TdApi.ReactionTypeEmoji)?.emoji }.orEmpty()
                    TelegramStoryInteractionRow(actorId, label, interaction.interactionDate, reaction)
                }
            }
        }
    }

    fun loadStoryArchive() {
        val tdClient = client ?: return
        openSavedMessages(onReady = { savedMessagesChatId -> tdClient.send(TdApi.GetChatArchivedStories(savedMessagesChatId, 0, 100)) { result ->
            if (result is TdApi.Stories) storyArchiveState.value = result.stories.map { story -> TelegramStoryView(savedMessagesChatId, story.id, "Story arkib", canBeDeleted = story.canBeDeleted, caption = story.caption?.text.orEmpty()) }
        } })
    }

    fun loadStoryAlbums() {
        val tdClient = client ?: return
        openSavedMessages(onReady = { savedMessagesChatId -> tdClient.send(TdApi.GetChatStoryAlbums(savedMessagesChatId)) { result ->
            if (result is TdApi.StoryAlbums) storyAlbumsState.value = result.albums.map { TelegramStoryAlbumRow(it.id, it.name) }
        } })
    }

    fun createStoryAlbum(name: String, storyIds: IntArray = intArrayOf(), onResult: (Boolean, String) -> Unit = { _, _ -> }) {
        val tdClient = client ?: run { onResult(false, "TDLib belum bersedia."); return }
        openSavedMessages(onReady = { savedMessagesChatId -> tdClient.send(TdApi.CreateStoryAlbum(savedMessagesChatId, name.trim().take(12), storyIds)) { result ->
            if (result is TdApi.StoryAlbum) { loadStoryAlbums(); onResult(true, "Album Story berjaya dibuat.") }
            else { val error = result as? TdApi.Error; onResult(false, "Gagal membuat album: ${error?.message ?: "ralat"}") }
        } })
    }

    fun setStoryMuted(chatId: Long, muted: Boolean, onResult: (Boolean, String) -> Unit = { _, _ -> }) {
        val tdClient = client ?: run { onResult(false, "TDLib belum bersedia."); return }
        tdClient.send(TdApi.GetChat(chatId)) { result ->
            val chat = result as? TdApi.Chat; val old = chat?.notificationSettings
            if (chat == null || old == null) { onResult(false, "Tetapan notifikasi Story tidak dapat dibaca."); return@send }
            val updated = TdApi.ChatNotificationSettings(old.useDefaultMuteFor, old.muteFor, old.useDefaultSound, old.soundId, old.useDefaultShowPreview, old.showPreview, false, muted, old.useDefaultStorySound, old.storySoundId, old.useDefaultShowStoryPoster, old.showStoryPoster, old.useDefaultDisablePinnedMessageNotifications, old.disablePinnedMessageNotifications, old.useDefaultDisableMentionNotifications, old.disableMentionNotifications)
            tdClient.send(TdApi.SetChatNotificationSettings(chatId, updated)) { saved ->
                if (saved is TdApi.Ok) onResult(true, if (muted) "Story dibisukan." else "Story diaktifkan semula.")
                else { val error = saved as? TdApi.Error; onResult(false, "Gagal mengubah mute Story: ${error?.message ?: "ralat"}") }
            }
        }
    }
    fun closeStory() {
        val story = storyViewState.value
        if (story != null) client?.send(TdApi.CloseStory(story.chatId, story.storyId)) { }
        storyViewState.value = null
    }

    fun postPhotoStory(path: String, caption: String = "", overlayText: String = "", privacyMode: String = "contacts", linkLabel: String = "", linkUrl: String = "", drawingPoints: List<Float> = emptyList(), onResult: (Boolean, String) -> Unit = { _, _ -> }, musicPath: String = "") {
        val tdClient = client ?: run {
            onResult(false, "TDLib belum bersedia.")
            return
        }
        val source = File(path)
        if (!source.exists() || !source.isFile || source.length() <= 0L) {
            onResult(false, "Fail gambar tidak ditemui atau kosong.")
            return
        }

        messageErrorState.value = "Menyediakan gambar Story..."
        try {
            val original = android.graphics.BitmapFactory.decodeFile(source.absolutePath)
                ?: throw IllegalArgumentException("Format gambar tidak dapat dibaca.")
            val targetWidth = 1080
            val targetHeight = 1920
            val scale = maxOf(targetWidth.toFloat() / original.width, targetHeight.toFloat() / original.height)
            val scaledWidth = (original.width * scale).toInt().coerceAtLeast(targetWidth)
            val scaledHeight = (original.height * scale).toInt().coerceAtLeast(targetHeight)
            val scaled = android.graphics.Bitmap.createScaledBitmap(original, scaledWidth, scaledHeight, true)
            val left = ((scaledWidth - targetWidth) / 2).coerceAtLeast(0)
            val top = ((scaledHeight - targetHeight) / 2).coerceAtLeast(0)
            val cropped = android.graphics.Bitmap.createBitmap(scaled, left, top, targetWidth, targetHeight)
            if (drawingPoints.size >= 4) {
                val drawCanvas = android.graphics.Canvas(cropped)
                val drawPaint = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply {
                    color = android.graphics.Color.YELLOW
                    style = android.graphics.Paint.Style.STROKE
                    strokeWidth = 13f
                    strokeCap = android.graphics.Paint.Cap.ROUND
                    strokeJoin = android.graphics.Paint.Join.ROUND
                    setShadowLayer(5f, 0f, 2f, android.graphics.Color.BLACK)
                }
                val drawPath = android.graphics.Path()
                drawPath.moveTo(drawingPoints[0].coerceIn(0f, 1f) * targetWidth, drawingPoints[1].coerceIn(0f, 1f) * targetHeight)
                var index = 2
                while (index + 1 < drawingPoints.size) {
                    val x = drawingPoints[index]
                    val y = drawingPoints[index + 1]
                    if (x.isNaN() || y.isNaN()) {
                        index += 2
                        if (index + 1 < drawingPoints.size) drawPath.moveTo(drawingPoints[index].coerceIn(0f, 1f) * targetWidth, drawingPoints[index + 1].coerceIn(0f, 1f) * targetHeight)
                    } else {
                        drawPath.lineTo(x.coerceIn(0f, 1f) * targetWidth, y.coerceIn(0f, 1f) * targetHeight)
                        index += 2
                    }
                }
                drawCanvas.drawPath(drawPath, drawPaint)
            }
            if (overlayText.isNotBlank()) {
                val canvas = android.graphics.Canvas(cropped)
                val paint = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply {
                    color = android.graphics.Color.WHITE
                    textAlign = android.graphics.Paint.Align.CENTER
                    textSize = 62f
                    typeface = android.graphics.Typeface.create("sans-serif-medium", android.graphics.Typeface.BOLD)
                    setShadowLayer(8f, 0f, 3f, android.graphics.Color.BLACK)
                }
                val lines = mutableListOf<String>()
                var line = ""
                overlayText.trim().split(Regex("\\s+")).forEach { word ->
                    val candidate = if (line.isEmpty()) word else "$line $word"
                    if (paint.measureText(candidate) > 920f && line.isNotEmpty()) {
                        lines.add(line)
                        line = word
                    } else line = candidate
                }
                if (line.isNotEmpty()) lines.add(line)
                val lineHeight = 76f
                val startY = targetHeight * 0.70f - (lines.size - 1) * lineHeight / 2f
                lines.take(5).forEachIndexed { index, value ->
                    canvas.drawText(value, targetWidth / 2f, startY + index * lineHeight, paint)
                }
            }
            val prepared = File(source.parentFile ?: File(android.os.Environment.getExternalStorageDirectory().absolutePath), "ntchat_story_ready_${System.currentTimeMillis()}.jpg")
            prepared.outputStream().use { output ->
                var quality = 92
                do {
                    output.flush()
                    break
                } while (false)
                var success = false
                while (quality >= 65 && !success) {
                    java.io.ByteArrayOutputStream().use { buffer ->
                        cropped.compress(android.graphics.Bitmap.CompressFormat.JPEG, quality, buffer)
                        val bytes = buffer.toByteArray()
                        if (bytes.size <= 9 * 1024 * 1024) {
                            output.write(bytes)
                            success = true
                        } else quality -= 7
                    }
                }
                if (!success) throw IllegalArgumentException("Saiz gambar terlalu besar untuk Story.")
            }
            if (cropped !== scaled) cropped.recycle()
            if (scaled !== original) scaled.recycle()
            original.recycle()

            messageErrorState.value = "Memuat naik Story..."
            openSavedMessages(onReady = { savedMessagesChatId ->
                val captionText = if (linkLabel.isNotBlank() && linkUrl.startsWith("https://")) (caption.trim() + "\n" + linkLabel.trim()) else caption.trim()
                val captionEntities = if (linkLabel.isNotBlank() && linkUrl.startsWith("https://")) arrayOf(
                    TdApi.TextEntity((caption.trim().length + 1), linkLabel.trim().length, TdApi.TextEntityTypeTextUrl(linkUrl.trim()))
                ) else emptyArray()
                val privacy: TdApi.StoryPrivacySettings = when (privacyMode) {
                    "everyone" -> TdApi.StoryPrivacySettingsEveryone()
                    "close_friends" -> TdApi.StoryPrivacySettingsCloseFriends()
                    else -> TdApi.StoryPrivacySettingsContacts()
                }
                val request = TdApi.PostStory(
                    savedMessagesChatId,
                    TdApi.InputStoryContentPhoto(TdApi.InputFileLocal(prepared.absolutePath), intArrayOf()),
                    buildStoryLinkArea(if (linkLabel.isNotBlank()) linkUrl else ""),
                    TdApi.FormattedText(captionText, captionEntities),
                    buildStoryMusic(musicPath),
                    privacy,
                    intArrayOf(),
                    86400,
                    null,
                    false,
                    false
                )
                tdClient.send(request) { result ->
                    if (result is TdApi.Story) {
                        messageErrorState.value = "Story diterima Telegram. Menunggu pengesahan muat naik..."
                        val temporaryId = result.id
                        pendingStoryPostCallbacks[temporaryId] = { success, message ->
                            messageErrorState.value = if (success) "" else message
                            onResult(success, message)
                        }
                        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
                            pendingStoryPostCallbacks.remove(temporaryId)?.invoke(false, "Muat naik Story belum disahkan oleh Telegram. Cuba semak sambungan dan terbitkan semula.")
                        }, 120000L)
                        android.util.Log.i("NTCHAT_STORY", "Photo story accepted temporarily; id=" + temporaryId + ", posting=" + result.isBeingPosted)
                    } else {
                        val error = result as? TdApi.Error
                        val detail = error?.message ?: "Respons TDLib tidak dikenali."
                        messageErrorState.value = "Gagal menerbitkan Story: $detail"
                        onResult(false, "Gagal menerbitkan Story (${error?.code ?: "?"}): $detail")
                    }
                }
            }, onError = { errorMessage ->
                messageErrorState.value = errorMessage
                onResult(false, errorMessage)
            })
        } catch (error: Throwable) {
            messageErrorState.value = "Gagal menyediakan Story: ${error.message ?: "ralat"}"
            onResult(false, messageErrorState.value)
        }
    }

    private fun loadChats() {
        chats.clear()
        chatsState.value = emptyList()
        archivedChatsState.value = emptyList()
        client?.send(TdApi.LoadChats(TdApi.ChatListMain(), 100)) { result ->
            if (result is TdApi.Error && result.code != 404) showError(result)
        }
        client?.send(TdApi.LoadChats(TdApi.ChatListArchive(), 100)) { result ->
            if (result is TdApi.Error && result.code != 404) showError(result)
        }
    }

    fun setChatPinned(chatId: Long, archived: Boolean, pinned: Boolean) {
        val list: TdApi.ChatList = if (archived) TdApi.ChatListArchive() else TdApi.ChatListMain()
        chatListActionState.value = if (pinned) "Mengepin chat..." else "Membuang pin chat..."
        client?.send(TdApi.ToggleChatIsPinned(list, chatId, pinned)) { result ->
            if (result is TdApi.Ok) {
                client?.send(TdApi.GetChat(chatId)) { updated ->
                    if (updated is TdApi.Chat) chats[chatId] = updated
                    publishChats()
                    chatListActionState.value = if (pinned) "Chat berjaya dipin di atas." else "Pin chat dibuang."
                }
            } else if (result is TdApi.Error) {
                chatListActionState.value = "Gagal mengubah pin (" + result.code + "): " + result.message
            }
        } ?: run { chatListActionState.value = "Gagal: TDLib belum bersedia." }
    }

    fun archiveChat(chatId: Long, archived: Boolean) {
        chatListActionState.value = if (archived) "Mengarkibkan chat..." else "Mengeluarkan chat daripada arkib..."
        val targetList: TdApi.ChatList = if (archived) TdApi.ChatListArchive() else TdApi.ChatListMain()
        client?.send(TdApi.AddChatToList(chatId, targetList)) { result ->
            if (result is TdApi.Ok) {
                client?.send(TdApi.GetChat(chatId)) { updated ->
                    if (updated is TdApi.Chat) chats[chatId] = updated
                    publishChats()
                    chatListActionState.value = if (archived) "Chat berjaya diarkibkan." else "Chat dikembalikan ke senarai utama."
                }
            } else if (result is TdApi.Error) {
                chatListActionState.value = "Gagal mengarkibkan chat (${result.code}): ${result.message}"
            }
        } ?: run { chatListActionState.value = "Gagal: TDLib belum bersedia." }
    }

    fun findPrivateChatIdForUser(userId: Long): Long? {
        return chats.values.firstOrNull { chat ->
            (chat.type as? TdApi.ChatTypePrivate)?.userId == userId
        }?.id
    }

    fun loadUserDetails(userId: Long, onResult: (TdApi.User?) -> Unit) {
        client?.send(TdApi.GetUser(userId)) { result ->
            onResult(result as? TdApi.User)
        } ?: onResult(null)
    }

    fun loadGroupsInCommonForUser(userId: Long) {
        commonGroupsState.value = emptyList()
        commonGroupsLoadingState.value = true
        client?.send(TdApi.GetGroupsInCommon(userId, 0L, 100)) { result ->
            if (result is TdApi.Chats) {
                val ids = result.chatIds
                if (ids.isEmpty()) {
                    commonGroupsState.value = emptyList()
                    commonGroupsLoadingState.value = false
                } else {
                    val rows = ConcurrentHashMap<Long, TelegramCommonGroupRow>()
                    val remaining = java.util.concurrent.atomic.AtomicInteger(ids.size)
                    ids.forEach { groupId ->
                        client?.send(TdApi.GetChat(groupId)) { chatResult ->
                            if (chatResult is TdApi.Chat) {
                                val photo = chatResult.photo?.small
                                val path = photo?.local?.takeIf { it.isDownloadingCompleted && it.path.isNotBlank() }?.path
                                rows[groupId] = TelegramCommonGroupRow(groupId, chatResult.title, path)
                            }
                            if (remaining.decrementAndGet() == 0) {
                                commonGroupsState.value = rows.values.sortedBy { it.title.lowercase() }
                                commonGroupsLoadingState.value = false
                            }
                        } ?: run {
                            if (remaining.decrementAndGet() == 0) {
                                commonGroupsState.value = rows.values.sortedBy { it.title.lowercase() }
                                commonGroupsLoadingState.value = false
                            }
                        }
                    }
                }
            } else {
                commonGroupsState.value = emptyList()
                commonGroupsLoadingState.value = false
            }
        } ?: run { commonGroupsLoadingState.value = false }
    }

    fun loadPrivateChatProfile(chatId: Long) {
        chatProfileState.value = null
        commonGroupsState.value = emptyList()
        commonGroupsLoadingState.value = false
        val chat = chats[chatId] ?: return
        val userId = (chat.type as? TdApi.ChatTypePrivate)?.userId ?: return
        client?.send(TdApi.GetUser(userId)) { result ->
            if (activeChatIdState.value != chatId) return@send
            val user = result as? TdApi.User ?: return@send
            val statusText = when (val status = user.status) {
                is TdApi.UserStatusOnline -> "Online"
                is TdApi.UserStatusOffline -> "Last seen " + java.text.SimpleDateFormat("dd MMM, HH:mm", java.util.Locale.getDefault()).format(java.util.Date(status.wasOnline * 1000L))
                is TdApi.UserStatusRecently -> "Last seen recently"
                is TdApi.UserStatusLastWeek -> "Last seen within a week"
                is TdApi.UserStatusLastMonth -> "Last seen within a month"
                else -> "Status unavailable"
            }
            val username = user.usernames?.activeUsernames?.firstOrNull().orEmpty()
            chatProfileState.value = TelegramChatProfile(userId, user.phoneNumber.orEmpty(), username, statusText, user.status is TdApi.UserStatusOnline)
            commonGroupsLoadingState.value = true
            client?.send(TdApi.GetGroupsInCommon(userId, 0L, 100)) { groupsResult ->
                if (activeChatIdState.value != chatId) return@send
                if (groupsResult is TdApi.Chats) {
                    val ids = groupsResult.chatIds
                    if (ids.isEmpty()) {
                        commonGroupsState.value = emptyList()
                        commonGroupsLoadingState.value = false
                    } else {
                        val rows = ConcurrentHashMap<Long, TelegramCommonGroupRow>()
                        val remaining = java.util.concurrent.atomic.AtomicInteger(ids.size)
                        ids.forEach { commonId ->
                            client?.send(TdApi.GetChat(commonId)) { chatResult ->
                                if (chatResult is TdApi.Chat) {
                                    val photo = chatResult.photo?.small
                                    val path = photo?.local?.takeIf { it.isDownloadingCompleted && it.path.isNotBlank() }?.path
                                    rows[commonId] = TelegramCommonGroupRow(commonId, chatResult.title, path)
                                }
                                if (remaining.decrementAndGet() == 0 && activeChatIdState.value == chatId) {
                                    commonGroupsState.value = rows.values.sortedBy { it.title.lowercase() }
                                    commonGroupsLoadingState.value = false
                                }
                            } ?: run { if (remaining.decrementAndGet() == 0) commonGroupsLoadingState.value = false }
                        }
                    }
                } else commonGroupsLoadingState.value = false
            } ?: run { commonGroupsLoadingState.value = false }
        }
    }

    fun loadDefaultAutoDeleteTime() {
        defaultAutoDeleteLoadingState.value = true
        defaultAutoDeleteMessageState.value = ""
        client?.send(TdApi.GetDefaultMessageAutoDeleteTime()) { result ->
            defaultAutoDeleteLoadingState.value = false
            if (result is TdApi.MessageAutoDeleteTime) {
                defaultAutoDeleteTimeState.value = result.time
            } else if (result is TdApi.Error) {
                defaultAutoDeleteMessageState.value = "Gagal memuat tetapan auto-delete: ${result.message}"
            }
        } ?: run {
            defaultAutoDeleteLoadingState.value = false
            defaultAutoDeleteMessageState.value = "TDLib belum bersedia."
        }
    }

    fun setDefaultAutoDeleteTime(seconds: Int) {
        defaultAutoDeleteLoadingState.value = true
        defaultAutoDeleteMessageState.value = ""
        client?.send(TdApi.SetDefaultMessageAutoDeleteTime(TdApi.MessageAutoDeleteTime(seconds))) { result ->
            defaultAutoDeleteLoadingState.value = false
            if (result is TdApi.Ok) {
                defaultAutoDeleteTimeState.value = seconds
                defaultAutoDeleteMessageState.value = if (seconds == 0) "Auto-delete lalai dimatikan untuk chat baharu." else "Auto-delete lalai dikemas kini untuk chat baharu."
            } else if (result is TdApi.Error) {
                defaultAutoDeleteMessageState.value = "Gagal menetapkan auto-delete (${result.code}): ${result.message}"
            }
        } ?: run {
            defaultAutoDeleteLoadingState.value = false
            defaultAutoDeleteMessageState.value = "TDLib belum bersedia."
        }
    }

    fun loadChatAutoDeleteTime(chatId: Long) {
        client?.send(TdApi.GetChat(chatId)) { result ->
            if (activeChatIdState.value != chatId) return@send
            if (result is TdApi.Chat) {
                chats[chatId] = result
                chatAutoDeleteTimeState.value = result.messageAutoDeleteTime
            } else if (result is TdApi.Error) {
                messageErrorState.value = "Gagal memuat tetapan auto-delete: ${result.message}"
            }
        }
    }

    fun setChatAutoDeleteTime(chatId: Long, seconds: Int) {
        messageErrorState.value = ""
        client?.send(TdApi.SetChatMessageAutoDeleteTime(chatId, seconds)) { result ->
            if (result is TdApi.Ok) {
                chatAutoDeleteTimeState.value = seconds
                chatActionState.value = if (seconds == 0) "Auto-delete dimatikan" else "Auto-delete dikemas kini"
                client?.send(TdApi.GetChat(chatId)) { updated ->
                    if (updated is TdApi.Chat) chats[chatId] = updated
                }
            } else if (result is TdApi.Error) {
                messageErrorState.value = "Gagal menetapkan auto-delete (${result.code}): ${result.message}"
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    val botPrivacyPolicyState = mutableStateOf("")
    val botDescriptionState = mutableStateOf("")

    fun loadBotProfile(chatId: Long) {
        botPrivacyPolicyState.value = ""
        botDescriptionState.value = ""
        val userId = (chats[chatId]?.type as? TdApi.ChatTypePrivate)?.userId ?: return
        client?.send(TdApi.GetUserFullInfo(userId)) { result ->
            if (activeChatIdState.value != chatId) return@send
            val info = result as? TdApi.UserFullInfo ?: return@send
            botPrivacyPolicyState.value = info.botInfo?.privacyPolicyUrl.orEmpty()
            botDescriptionState.value = info.botInfo?.shortDescription?.ifBlank { info.botInfo?.description.orEmpty() }.orEmpty()
        }
    }

    fun addBotToGroup(botChatId: Long, targetChatId: Long, onResult: (Boolean, String) -> Unit = { _, _ -> }) {
        val userId = (chats[botChatId]?.type as? TdApi.ChatTypePrivate)?.userId
        if (userId == null || !botUserIds.contains(userId)) {
            onResult(false, "Bot tidak dikenal pasti.")
            return
        }
        client?.send(TdApi.AddChatMember(targetChatId, userId, 0)) { result ->
            when (result) {
                is TdApi.Error -> onResult(false, "Gagal menambah bot (${result.code}): ${result.message}")
                is TdApi.FailedToAddMembers -> onResult(false, "Telegram tidak membenarkan bot ditambah. Semak kebenaran jemput ahli atau hak pentadbir.")
                else -> onResult(true, "Bot berjaya ditambah.")
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }
    fun loadBotCommands(chatId: Long) {
        botCommandsState.value = emptyList()
        activeBotUserIdState.value = null
        val chat = chats[chatId] ?: return
        val privateType = chat.type as? TdApi.ChatTypePrivate ?: return
        client?.send(TdApi.GetUserFullInfo(privateType.userId)) { result ->
            if (activeChatIdState.value != chatId) return@send
            val info = result as? TdApi.UserFullInfo ?: return@send
            val botInfo = info.botInfo ?: return@send
            activeBotUserIdState.value = privateType.userId
            botCommandsState.value = botInfo.commands?.map { TelegramBotCommand(it.command, it.description) } ?: emptyList()
        }
    }

    fun sendBotStart() {
        val chatId = activeChatIdState.value ?: return
        val botUserId = activeBotUserIdState.value ?: return
        client?.send(TdApi.SendBotStartMessage(botUserId, chatId, "")) { result ->
            if (result is TdApi.Error) messageErrorState.value = "Gagal memulakan bot (${result.code}): ${result.message}"
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun sendBotCommand(command: String) {
        if (command.isBlank()) return
        sendText(if (command.startsWith("/")) command else "/$command")
    }

    fun openBotWebApp(url: String, buttonText: String, chatIdOverride: Long? = null, botUserIdOverride: Long? = null) {
        val chatId = chatIdOverride ?: activeChatIdState.value
        val botUserId = botUserIdOverride ?: activeBotUserIdState.value
        if (chatId == null || botUserId == null || url.isBlank()) {
            messageErrorState.value = "Web App bot tidak dapat dibuka dalam chat ini."
            return
        }
        val uri = android.net.Uri.parse(url)
        if (uri.scheme != "https" && uri.scheme != "http") {
            messageErrorState.value = "Pautan Web App tidak sah."
            return
        }
        val parameters = TdApi.WebAppOpenParameters(null, "android", null)
        client?.send(TdApi.OpenWebApp(chatId, botUserId, url, null, null, parameters)) { result ->
            when (result) {
                is TdApi.WebAppInfo -> {
                    val webUrl = result.url?.url.orEmpty()
                    if (webUrl.startsWith("https://") || webUrl.startsWith("http://")) {
                        val payload = org.json.JSONObject()
                            .put("url", webUrl)
                            .put("launchId", result.launchId)
                            .put("botUserId", botUserId)
                            .put("buttonText", buttonText)
                            .put("chatId", chatId)
                        messageErrorState.value = "BOT_URL:" + payload.toString()
                    } else {
                        messageErrorState.value = "Web App bot memulangkan pautan yang tidak sah."
                    }
                }
                is TdApi.Error -> messageErrorState.value = "Gagal membuka Web App (${result.code}): ${result.message}"
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun sendBotMiniAppData(botUserId: Long, buttonText: String, data: String) {
        if (buttonText.isBlank()) {
            messageErrorState.value = "Butang Mini App tiada nama; data tidak dihantar."
            return
        }
        if (data.length > 4096) {
            messageErrorState.value = "Data Mini App melebihi had 4096 aksara."
            return
        }
        client?.send(TdApi.SendWebAppData(botUserId, buttonText, data)) { result ->
            when (result) {
                is TdApi.Ok -> messageErrorState.value = "BOT_NOTICE:Data Mini App berjaya dihantar kepada bot."
                is TdApi.Error -> messageErrorState.value = "Gagal menghantar data Mini App (" + result.code + "): " + result.message
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun checkBotWriteAccess(botUserId: Long, callback: (Boolean) -> Unit) {
        val current = client
        if (current == null) { callback(false); return }
        current.send(TdApi.CanBotSendMessages(botUserId)) { result -> callback(result is TdApi.Ok) }
    }

    fun allowBotWriteAccess(botUserId: Long, callback: (Boolean) -> Unit) {
        val current = client
        if (current == null) { callback(false); return }
        current.send(TdApi.AllowBotToSendMessages(botUserId)) { result -> callback(result is TdApi.Ok) }
    }

    fun sendBotMiniAppPhone(botUserId: Long, callback: (Boolean) -> Unit) {
        val current = client
        if (current == null) { callback(false); return }
        current.send(TdApi.GetMe()) { meResult ->
            val me = meResult as? TdApi.User
            val phone = me?.phoneNumber.orEmpty()
            if (me == null || phone.isBlank()) {
                callback(false)
                return@send
            }
            current.send(TdApi.CreatePrivateChat(botUserId, true)) { chatResult ->
                val botChat = chatResult as? TdApi.Chat
                if (botChat == null) {
                    callback(false)
                    return@send
                }
                val contact = TdApi.Contact(phone, me.firstName.ifBlank { "Telegram" }, me.lastName, "", 0L)
                current.send(TdApi.SendMessage(botChat.id, null, null, null, null, TdApi.InputMessageContact(contact))) { sendResult ->
                    callback(sendResult is TdApi.Message)
                }
            }
        }
    }

    fun closeBotMiniApp(launchId: Long) {
        if (launchId == 0L) return
        client?.send(TdApi.CloseWebApp(launchId)) { result ->
            if (result is TdApi.Error) {
                messageErrorState.value = "Gagal menutup sesi Mini App (" + result.code + "): " + result.message
            }
        }
    }

    fun prepareBotInlineQuery(query: String) {
        val botUserId = activeBotUserIdState.value
        val chatId = activeChatIdState.value
        if (botUserId == null || chatId == null) {
            messageErrorState.value = "Carian inline memerlukan chat peribadi bot yang sedang dibuka."
            return
        }
        botInlinePickerState.value = true
        botInlineLoadingState.value = true
        botInlineResultsState.value = emptyList()
        client?.send(TdApi.GetInlineQueryResults(botUserId, chatId, null, query.trim(), "")) { result ->
            botInlineLoadingState.value = false
            when (result) {
                is TdApi.InlineQueryResults -> {
                    activeBotInlineQueryId = result.inlineQueryId
                    botInlineResultsState.value = result.results.mapNotNull { item ->
                        when (item) {
                            is TdApi.InlineQueryResultArticle -> TelegramBotInlineResult(item.id, item.title, item.description, "Artikel")
                            is TdApi.InlineQueryResultPhoto -> TelegramBotInlineResult(item.id, item.title.ifBlank { "Foto" }, item.description, "Foto")
                            is TdApi.InlineQueryResultVideo -> TelegramBotInlineResult(item.id, item.title, item.description, "Video")
                            is TdApi.InlineQueryResultAnimation -> TelegramBotInlineResult(item.id, item.title.ifBlank { "Animasi" }, "", "GIF")
                            is TdApi.InlineQueryResultAudio -> TelegramBotInlineResult(item.id, item.audio.title.ifBlank { "Audio" }, item.audio.performer, "Audio")
                            is TdApi.InlineQueryResultDocument -> TelegramBotInlineResult(item.id, item.title, item.description, "Fail")
                            is TdApi.InlineQueryResultContact -> TelegramBotInlineResult(item.id, listOf(item.contact.firstName, item.contact.lastName).filter { it.isNotBlank() }.joinToString(" ").ifBlank { "Kenalan" }, item.contact.phoneNumber, "Kenalan")
                            is TdApi.InlineQueryResultLocation -> TelegramBotInlineResult(item.id, item.title, "", "Lokasi")
                            is TdApi.InlineQueryResultVenue -> TelegramBotInlineResult(item.id, item.venue.title, item.venue.address, "Tempat")
                            is TdApi.InlineQueryResultGame -> TelegramBotInlineResult(item.id, item.game.title, item.game.shortName, "Permainan")
                            is TdApi.InlineQueryResultSticker -> TelegramBotInlineResult(item.id, "Pelekat", "", "Pelekat")
                            is TdApi.InlineQueryResultVoiceNote -> TelegramBotInlineResult(item.id, item.title, "", "Voice")
                            else -> null
                        }
                    }
                    if (result.results.isEmpty()) messageErrorState.value = "Bot tidak memberikan keputusan untuk carian ini."
                }
                is TdApi.Error -> messageErrorState.value = "Carian inline gagal (${result.code}): ${result.message}"
            }
        } ?: run {
            botInlineLoadingState.value = false
            messageErrorState.value = "TDLib belum bersedia."
        }
    }

    fun sendBotInlineResult(resultId: String) {
        val chatId = activeChatIdState.value ?: return
        if (activeBotInlineQueryId == 0L) return
        client?.send(TdApi.SendInlineQueryResultMessage(chatId, null, null, null, activeBotInlineQueryId, resultId, false)) { result ->
            when (result) {
                is TdApi.Message -> {
                    messages[result.id] = result
                    publishMessages()
                    botInlinePickerState.value = false
                    botInlineResultsState.value = emptyList()
                    activeBotInlineQueryId = 0L
                }
                is TdApi.Error -> messageErrorState.value = "Gagal menghantar keputusan inline (${result.code}): ${result.message}"
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }


    fun openPublicChat(username: String, startParameter: String? = null) {
        val cleanUsername = username.trim().removePrefix("@")
        if (!cleanUsername.matches(Regex("[A-Za-z][A-Za-z0-9_]{4,31}"))) {
            messageErrorState.value = "Username Telegram tidak sah."
            return
        }
        val tdClient = client
        if (tdClient == null) {
            messageErrorState.value = "TDLib belum bersedia."
            return
        }
        tdClient.send(TdApi.SearchPublicChat(cleanUsername)) { result ->
            when (result) {
                is TdApi.Chat -> {
                    openChat(result.id)
                    val parameter = startParameter?.trim().orEmpty()
                    val privateChat = result.type as? TdApi.ChatTypePrivate
                    if (parameter.isNotBlank() && privateChat != null) {
                        tdClient.send(TdApi.SendBotStartMessage(privateChat.userId, result.id, parameter)) { startResult ->
                            if (startResult is TdApi.Error) {
                                messageErrorState.value = "Gagal menghantar arahan /start kepada @$cleanUsername (${startResult.code}): ${startResult.message}"
                            }
                        }
                    }
                }
                is TdApi.Error -> messageErrorState.value =
                    if (result.code == 404) "Username @$cleanUsername tidak ditemui."
                    else "Gagal membuka @$cleanUsername (${result.code}): ${result.message}"
            }
        }
    }

    fun joinChatByInviteLink(inviteLink: String) {
        val tdClient = client
        if (tdClient == null) {
            messageErrorState.value = "TDLib belum bersedia."
            return
        }

        // Semak dahulu sama ada akaun sudah menjadi ahli. TDLib memulangkan
        // chatId apabila pautan itu merujuk kepada kumpulan yang telah disertai.
        tdClient.send(TdApi.CheckChatInviteLink(inviteLink)) { checkResult ->
            when (checkResult) {
                is TdApi.ChatInviteLinkInfo -> {
                    if (checkResult.chatId != 0L) {
                        openChat(checkResult.chatId)
                    } else {
                        tdClient.send(TdApi.JoinChatByInviteLink(inviteLink)) { joinResult ->
                            when (joinResult) {
                                is TdApi.Chat -> openChat(joinResult.id)
                                is TdApi.Error -> {
                                    // Jika server menyatakan sudah menjadi ahli,
                                    // semak semula pautan untuk mendapatkan chatId.
                                    if (joinResult.message.contains("already", true) ||
                                        joinResult.message.contains("member", true)) {
                                        tdClient.send(TdApi.CheckChatInviteLink(inviteLink)) { retryCheck ->
                                            if (retryCheck is TdApi.ChatInviteLinkInfo && retryCheck.chatId != 0L) {
                                                openChat(retryCheck.chatId)
                                            } else {
                                                messageErrorState.value = "Kumpulan sudah disertai, tetapi chat tidak dapat dikenal pasti. Cuba buka semula pautan."
                                            }
                                        }
                                    } else {
                                        messageErrorState.value = when (joinResult.code) {
                                            429 -> "Terlalu banyak permintaan. Tunggu sebentar sebelum cuba lagi."
                                            406 -> "Pautan jemputan kumpulan telah tamat atau tidak sah."
                                            else -> "Gagal menyertai kumpulan (${joinResult.code}): ${joinResult.message}"
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                is TdApi.Error -> {
                    messageErrorState.value = when (checkResult.code) {
                        429 -> "Terlalu banyak permintaan. Tunggu sebentar sebelum cuba lagi."
                        406 -> "Pautan jemputan kumpulan telah tamat atau tidak sah."
                        else -> "Gagal menyemak pautan kumpulan (${checkResult.code}): ${checkResult.message}"
                    }
                }
            }
        }
    }

    fun enableForumTopics(chatId: Long, callback: (Boolean, String) -> Unit) {
        val chat = chats[chatId] ?: run { callback(false, "Kumpulan tidak ditemui."); return }
        val supergroupId = (chat.type as? TdApi.ChatTypeSupergroup)?.takeIf { !it.isChannel }?.supergroupId
            ?: run { callback(false, "Topics hanya disokong untuk supergroup, bukan group asas atau channel."); return }
        client?.send(TdApi.GetSupergroup(supergroupId)) { result ->
            val supergroup = result as? TdApi.Supergroup
            if (supergroup == null) {
                val error = result as? TdApi.Error
                callback(false, error?.let { "Gagal menyemak kumpulan: ${it.message}" } ?: "Maklumat kumpulan tidak tersedia.")
            } else if (supergroup.isForum) {
                callback(true, "Topics telah diaktifkan.")
            } else {
                client?.send(TdApi.ToggleSupergroupIsForum(supergroupId, true, false, false)) { toggleResult ->
                    if (toggleResult is TdApi.Ok) callback(true, "Topics berjaya diaktifkan.")
                    else {
                        val error = toggleResult as? TdApi.Error
                        callback(false, error?.let { "Tidak dapat mengaktifkan Topics (${it.code}): ${it.message}" } ?: "Tidak dapat mengaktifkan Topics. Pemilik kumpulan diperlukan.")
                    }
                } ?: callback(false, "TDLib belum bersedia.")
            }
        } ?: callback(false, "TDLib belum bersedia.")
    }

    fun loadForumTopics(chatId: Long) {
        forumTopicsLoadingState.value = true
        forumTopicsErrorState.value = ""
        client?.send(TdApi.GetForumTopics(chatId, "", 0L, false, false, 0, 0L, 0, 100)) { result ->
            forumTopicsLoadingState.value = false
            if (result is TdApi.ForumTopics) {
                forumTopicsState.value = result.topics.orEmpty().filterNot { topic -> topic.info.isGeneral }.map { topic ->
                    TelegramForumTopicRow(
                        topic.info.forumTopicId,
                        topic.info.name,
                        topic.info.icon?.color ?: 0,
                        topic.unreadCount,
                        topic.info.isClosed,
                        topic.isPinned,
                        topic.lastMessage?.let { messageBody(it) }.orEmpty()
                    )
                }
            } else {
                val error = result as? TdApi.Error
                forumTopicsErrorState.value = error?.let { "Gagal memuatkan Topics (${it.code}): ${it.message}" } ?: "Senarai Topics tidak tersedia."
                forumTopicsState.value = emptyList()
            }
        } ?: run {
            forumTopicsLoadingState.value = false
            forumTopicsErrorState.value = "TDLib belum bersedia."
        }
    }

    fun createForumTopic(chatId: Long, name: String, callback: (Boolean, String) -> Unit) {
        val cleanName = name.trim()
        if (cleanName.isBlank()) { callback(false, "Nama topik diperlukan."); return }
        client?.send(TdApi.CreateForumTopic(chatId, cleanName, false, TdApi.ForumTopicIcon(0, 0L))) { result ->
            if (result is TdApi.ForumTopicInfo) {
                loadForumTopics(chatId)
                openForumTopic(chatId, result.forumTopicId, result.name)
                callback(true, "Topik berjaya diwujudkan.")
            } else {
                val error = result as? TdApi.Error
                callback(false, error?.let { "Gagal mencipta topik (${it.code}): ${it.message}" } ?: "Gagal mencipta topik.")
            }
        } ?: callback(false, "TDLib belum bersedia.")
    }

    fun openForumTopic(chatId: Long, topicId: Int, topicName: String) {
        activeForumTopicIdState.value = topicId
        activeChatIdState.value = chatId
        activeChatTitleState.value = topicName
        messages.clear()
        messagesState.value = emptyList()
        messagesLoadingState.value = true
        olderMessagesLoadingState.value = false
        hasOlderMessagesState.value = false
        client?.send(TdApi.GetForumTopicHistory(chatId, topicId, 0L, 0, 100)) { result ->
            if (activeChatIdState.value != chatId || activeForumTopicIdState.value != topicId) return@send
            if (result is TdApi.Messages) {
                synchronized(messages) {
                    result.messages.filterNotNull().forEach { messages[it.id] = it }
                    publishMessages()
                    hasOlderMessagesState.value = result.messages.isNotEmpty()
                }
                messagesLoadingState.value = false
            } else {
                messagesLoadingState.value = false
                val error = result as? TdApi.Error
                messageErrorState.value = error?.let { "Gagal membuka topik (${it.code}): ${it.message}" } ?: "Gagal membuka topik."
            }
        } ?: run { messagesLoadingState.value = false; messageErrorState.value = "TDLib belum bersedia." }
    }

    fun leaveForumTopic() {
        activeForumTopicIdState.value = null
        activeChatIdState.value?.let { openChat(it) }
    }

    fun openChat(chatId: Long) {
        activeForumTopicIdState.value = null
        val previousChatId = activeChatIdState.value
        if (previousChatId != null && previousChatId != chatId) client?.send(TdApi.CloseChat(previousChatId)) { }
        client?.send(TdApi.OpenChat(chatId)) { result ->
            if (result is TdApi.Error) messageErrorState.value = "Gagal membuka chat (${result.code}): ${result.message}"
        }
        val chat = chats[chatId]
        activeChatIdState.value = chatId
        chatAutoDeleteTimeState.value = 0
        loadChatAutoDeleteTime(chatId)
        activeChatTitleState.value = chat?.title ?: "Perbualan"
        loadBotCommands(chatId)
        chatActionState.value = ""
        messages.clear()
        mediaPaths.clear()
        localOutgoingMedia[chatId]?.values?.forEach { messages[it.id] = it }
        messagesState.value = emptyList()
        pinnedMessageIdState.value = null
        loadPinnedMessage(chatId)
        messagesLoadingState.value = true
        olderMessagesLoadingState.value = false
        hasOlderMessagesState.value = false
        messageErrorState.value = ""
        val request = TdApi.GetChatHistory(chatId, 0L, 0, 100, false)
        client?.send(request) { result ->
            if (result is TdApi.Messages) {
                synchronized(messages) {
                    result.messages.filterNotNull().forEach { messages[it.id] = it }
                    localOutgoingMedia[chatId]?.values?.forEach { local ->
                        if (local.sendingState is TdApi.MessageSendingStatePending || local.sendingState is TdApi.MessageSendingStateFailed) messages[local.id] = local
                    }
                    publishMessages()
                    hasOlderMessagesState.value = result.messages.isNotEmpty()
                }
                val viewedMessageIds = result.messages.filterNotNull().map { it.id }.toLongArray()
                if (viewedMessageIds.isNotEmpty()) {
                    client?.send(TdApi.ViewMessages(chatId, viewedMessageIds, null, true)) { }
                }
                messagesLoadingState.value = false
            } else if (result is TdApi.Error) {
                messagesLoadingState.value = false
                messageErrorState.value = "Ralat ${result.code}: ${result.message}"
            }
        } ?: run {
            messagesLoadingState.value = false
            messageErrorState.value = "TDLib belum bersedia."
        }
    }

    fun loadOlderMessages() {
        val chatId = activeChatIdState.value ?: return
        val topicId = activeForumTopicIdState.value
        if (!hasOlderMessagesState.value || olderMessagesLoadingState.value || messagesLoadingState.value) return
        val previousOldestId = synchronized(messages) { messages.values.minOfOrNull { it.id } } ?: run { hasOlderMessagesState.value = false; return }
        olderMessagesLoadingState.value = true
        android.util.Log.i("NTCHAT_HISTORY", "Request older chat=$chatId topic=$topicId from=$previousOldestId")
        val request: TdApi.Function<TdApi.Messages> = if (topicId != null) {
            TdApi.GetForumTopicHistory(chatId, topicId, previousOldestId, 0, 100)
        } else {
            TdApi.GetChatHistory(chatId, previousOldestId, 0, 100, false)
        }
        client?.send(request) { result ->
            if (chatId != activeChatIdState.value || topicId != activeForumTopicIdState.value) return@send
            if (result is TdApi.Messages) {
                synchronized(messages) {
                    val before = messages.size
                    val received = result.messages.filterNotNull()
                    received.forEach { messages[it.id] = it }
                    val nextOldestId = received.lastOrNull()?.id
                    publishMessages()
                    hasOlderMessagesState.value = received.isNotEmpty() && nextOldestId != null && nextOldestId != previousOldestId && messages.size > before
                    android.util.Log.i("NTCHAT_HISTORY", "Older history chat=$chatId topic=$topicId received=${received.size} added=${messages.size-before} total=${result.totalCount} oldestBefore=$previousOldestId oldestAfter=$nextOldestId hasMore=${hasOlderMessagesState.value}")
                }
            } else if (result is TdApi.Error) {
                messageErrorState.value = "Gagal memuatkan mesej lama (${result.code}): ${result.message}"
                android.util.Log.e("NTCHAT_HISTORY", "Older history error chat=$chatId topic=$topicId code=${result.code} message=${result.message}")
            }
            olderMessagesLoadingState.value = false
        } ?: run { olderMessagesLoadingState.value = false; android.util.Log.e("NTCHAT_HISTORY", "TDLib client unavailable") }
    }
    fun searchGlobal(query: String) {
        val value = query.trim()
        val version = ++globalSearchRequestVersion
        if (value.isBlank()) {
            globalSearchMessagesState.value = emptyList()
            globalSearchChatsState.value = emptyList()
            globalSearchLoadingState.value = false
            return
        }
        globalSearchLoadingState.value = true
        globalSearchMessagesState.value = emptyList()
        globalSearchChatsState.value = emptyList()
        val tdClient = client ?: run { globalSearchLoadingState.value = false; return }
        tdClient.send(TdApi.SearchMessages(null, value, "", 50, null, null, 0, 0)) { result ->
            if (version != globalSearchRequestVersion) return@send
            if (result is TdApi.FoundMessages) {
                val found = result.messages.filterNotNull()
                globalSearchMessagesState.value = found.map { message ->
                    val chat = chats[message.chatId]
                    val photoFile = chat?.photo?.small
                    val photoPath = photoFile?.let { mediaPaths[it.id] ?: it.local?.takeIf { local -> local.isDownloadingCompleted && local.path.isNotBlank() }?.path }
                    if (photoFile != null && photoPath == null && pendingChatPhotoDownloads.add(photoFile.id)) tdClient.send(TdApi.DownloadFile(photoFile.id, 5, 0L, 0L, false)) { download -> if (download is TdApi.Error) pendingChatPhotoDownloads.remove(photoFile.id) }
                    TelegramGlobalSearchRow(message.chatId, chat?.title ?: "Telegram", messageBody(message), message.date, photoPath)
                }
                found.map { it.chatId }.distinct().filter { chats[it] == null }.forEach { chatId ->
                    tdClient.send(TdApi.GetChat(chatId)) { chatResult ->
                        if (version == globalSearchRequestVersion && chatResult is TdApi.Chat) {
                            chats[chatId] = chatResult
                            val photoFile = chatResult.photo?.small
                            val photoPath = photoFile?.let { mediaPaths[it.id] ?: it.local?.takeIf { local -> local.isDownloadingCompleted && local.path.isNotBlank() }?.path }
                            if (photoFile != null && photoPath == null && pendingChatPhotoDownloads.add(photoFile.id)) tdClient.send(TdApi.DownloadFile(photoFile.id, 5, 0L, 0L, false)) { download -> if (download is TdApi.Error) pendingChatPhotoDownloads.remove(photoFile.id) }
                            globalSearchMessagesState.value = globalSearchMessagesState.value.map {
                                if (it.chatId == chatId) it.copy(chatTitle = chatResult.title.ifBlank { "Telegram" }, photoPath = photoPath) else it
                            }
                        }
                    }
                }
            }
            if (version == globalSearchRequestVersion) globalSearchLoadingState.value = false
        }
        if (value.length >= 5) {
            tdClient.send(TdApi.SearchPublicChats(value, null)) { result ->
                if (version != globalSearchRequestVersion) return@send
                if (result is TdApi.Chats) {
                    result.chatIds.filter { it != 0L }.distinct().forEach { chatId ->
                        tdClient.send(TdApi.GetChat(chatId)) { chatResult ->
                            if (version == globalSearchRequestVersion && chatResult is TdApi.Chat) {
                                chats[chatId] = chatResult
                                val chat = chatResult
                                val photoFile = chat.photo?.small
                                val photoPath = photoFile?.let { mediaPaths[it.id] ?: it.local?.takeIf { local -> local.isDownloadingCompleted && local.path.isNotBlank() }?.path }
                                if (photoFile != null && photoPath == null && pendingChatPhotoDownloads.add(photoFile.id)) tdClient.send(TdApi.DownloadFile(photoFile.id, 5, 0L, 0L, false)) { download -> if (download is TdApi.Error) pendingChatPhotoDownloads.remove(photoFile.id) }
                                val row = TelegramChatRow(
                                    id = chat.id, title = chat.title.ifBlank { "Telegram" },
                                    preview = messagePreview(chat.lastMessage), unreadCount = chat.unreadCount,
                                    isPrivate = chat.type is TdApi.ChatTypePrivate,
                                    isGroup = chat.type is TdApi.ChatTypeBasicGroup ||
                                        ((chat.type as? TdApi.ChatTypeSupergroup)?.isChannel == false),
                                    isChannel = (chat.type as? TdApi.ChatTypeSupergroup)?.isChannel == true,
                                    photoPath = photoPath
                                )
                                globalSearchChatsState.value = globalSearchChatsState.value.filterNot { it.id == row.id } + row
                            }
                        }
                    }
                }
            }
        }
    }

    fun searchMessages(query: String, filter: TdApi.SearchMessagesFilter? = null) {
        val chatId = activeChatIdState.value ?: return
        val value = query.trim()
        if (value.isBlank() && filter == null) {
            searchResultsState.value = emptyList()
            searchLoadingState.value = false
            return
        }
        searchLoadingState.value = true
        searchResultsState.value = emptyList()
        val request = TdApi.SearchChatMessages(chatId, null, value, null, 0L, 0, 100, filter)
        client?.send(request) { result ->
            if (result is TdApi.FoundChatMessages) {
                synchronized(messages) {
                    result.messages.filterNotNull().forEach { messages[it.id] = it }
                    publishMessages()
                    searchResultsState.value = result.messages.filterNotNull().map { message ->
                        requestMediaThumbnail(message)
                        val mediaFile = mediaFileFor(message)
                        TelegramMessageRow(
                            id = message.id,
                            text = messageBody(message),
                            outgoing = message.isOutgoing,
                            date = message.date,
                            isText = message.content is TdApi.MessageText,
                            mediaType = when (message.content) {
                                is TdApi.MessagePhoto -> "photo"
                                is TdApi.MessageVideo -> "video"
                                is TdApi.MessageDocument -> "document"
                                is TdApi.MessageAudio -> "audio"
                                is TdApi.MessageVoiceNote -> "voice"
                                is TdApi.MessageAnimation -> "animation"
                                is TdApi.MessageVideoNote -> "video_note"
                                is TdApi.MessageSticker -> "sticker"
                                else -> null
                            },
                            mediaFileId = mediaFile?.id,
                            mediaPath = mediaFile?.let { file ->
                                mediaPaths[file.id] ?: file.local?.takeIf { it.isDownloadingCompleted }?.path?.takeIf { it.isNotBlank() }
                            },
                            mediaThumbnailPath = mediaThumbnailFileFor(message)?.let { file ->
                                mediaThumbnailPaths[file.id] ?: file.local?.takeIf { it.isDownloadingCompleted }?.path?.takeIf { it.isNotBlank() }
                            },
                            mediaFileName = (message.content as? TdApi.MessageDocument)?.document?.fileName
                                ?: (message.content as? TdApi.MessageAudio)?.audio?.fileName
                                ?: (message.content as? TdApi.MessageAnimation)?.animation?.fileName
                        )
                    }
                }
                searchLoadingState.value = false
            } else if (result is TdApi.Error) {
                searchLoadingState.value = false
                messageErrorState.value = "Carian gagal (${result.code}): ${result.message}"
            }
        } ?: run {
            searchLoadingState.value = false
            messageErrorState.value = "TDLib belum bersedia."
        }
    }

    fun closeChat() {
        val closingChatId = activeChatIdState.value
        if (closingChatId != null) client?.send(TdApi.CloseChat(closingChatId)) { }
        activeChatIdState.value = null
        activeChatTitleState.value = ""
        botCommandsState.value = emptyList()
        activeBotUserIdState.value = null
        chatActionState.value = ""
        messages.clear()
        messagesState.value = emptyList()
        messagesLoadingState.value = false
        olderMessagesLoadingState.value = false
        hasOlderMessagesState.value = false
        searchResultsState.value = emptyList()
        searchLoadingState.value = false
        messageErrorState.value = ""
    }

    fun sendTypingAction() {
        val chatId = activeChatIdState.value ?: return
        client?.send(TdApi.SendChatAction(chatId, null, null, TdApi.ChatActionTyping())) { }
    }

    fun loadLinkPreview(text: String) {
        val value = text.trim()
        val requestVersion = ++linkPreviewRequestVersion
        if (!Regex("https?://\\S+|www\\.\\S+", RegexOption.IGNORE_CASE).containsMatchIn(value)) {
            linkPreviewState.value = null
            return
        }
        client?.send(TdApi.GetLinkPreview(TdApi.FormattedText(value, emptyArray()), null)) { result ->
            if (requestVersion == linkPreviewRequestVersion) {
                linkPreviewState.value = result as? TdApi.LinkPreview
            }
        }
    }

    fun clearLinkPreview() {
        linkPreviewRequestVersion++
        linkPreviewState.value = null
    }

    fun syncChatDraft(chatId: Long, text: String) {
        val value = text.trim()
        val draftMessage = if (value.isEmpty()) {
            null
        } else {
            TdApi.DraftMessage(
                null,
                (System.currentTimeMillis() / 1000L).toInt(),
                TdApi.DraftMessageContentText(
                    TdApi.FormattedText(value, emptyArray()),
                    null
                ),
                0L,
                null
            )
        }
        client?.send(TdApi.SetChatDraftMessage(chatId, null, draftMessage)) { result ->
            if (result is TdApi.Error) {
                messageErrorState.value = "Gagal menyegerakkan draf (${result.code}): ${result.message}"
            }
        }
    }

    fun sendBotKeyboardText(text: String) {
        if (text.isNotBlank()) sendText(text)
    }

    fun sendBotRequestedPhoneNumber() {
        val chatId = activeChatIdState.value ?: return
        client?.send(TdApi.GetMe()) { result ->
            val me = result as? TdApi.User
            val phone = me?.phoneNumber.orEmpty()
            if (phone.isBlank()) {
                messageErrorState.value = "Nombor telefon akaun tidak tersedia."
            } else {
                val name = listOf(me?.firstName.orEmpty(), me?.lastName.orEmpty())
                    .filter { it.isNotBlank() }.joinToString(" ").ifBlank { "Telegram User" }
                val parts = name.split(Regex("\\s+"), limit = 2)
                sendContact(phone, parts.firstOrNull().orEmpty(), parts.getOrNull(1).orEmpty())
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun openBotLoginUrl(messageId: Long, buttonId: Long) {
        val chatId = activeChatIdState.value ?: return
        client?.send(TdApi.GetLoginUrl(chatId, messageId, buttonId, false)) { result ->
            when (result) {
                is TdApi.HttpUrl -> messageErrorState.value = "BOT_EXTERNAL_URL:" + result.url
                is TdApi.Error -> messageErrorState.value = "Butang log masuk gagal (" + result.code + "): " + result.message
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun shareBotRequestedUsers(messageId: Long, buttonId: Int, userIds: List<Long>) {
        val chatId = activeChatIdState.value ?: return
        if (userIds.isEmpty()) return
        val source = TdApi.KeyboardButtonSourceMessage(chatId, messageId)
        client?.send(TdApi.ShareUsersWithBot(source, buttonId, userIds.toLongArray(), false)) { result ->
            when (result) {
                is TdApi.Ok -> messageErrorState.value = "Kenalan berjaya dikongsi dengan bot."
                is TdApi.Error -> messageErrorState.value = "Gagal berkongsi kenalan (${result.code}): ${result.message}"
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun getPreparedMiniAppMessage(botUserId: Long, preparedMessageId: String, callback: (Long?, String?, String?, TdApi.TargetChatTypes?, String?) -> Unit) {
        client?.send(TdApi.GetPreparedInlineMessage(botUserId, preparedMessageId)) { result ->
            if (result is TdApi.PreparedInlineMessage) {
                val resultId = runCatching { result.result.javaClass.getField("id").get(result.result) as? String }.getOrNull()
                if (resultId.isNullOrBlank()) {
                    callback(null, null, null, null, "Prepared message has no valid result ID.")
                } else {
                    val title = runCatching { result.result.javaClass.getField("title").get(result.result) as? String }.getOrNull().orEmpty()
                    val description = runCatching { result.result.javaClass.getField("description").get(result.result) as? String }.getOrNull().orEmpty()
                    val preview = listOf(title, description).filter { it.isNotBlank() }.joinToString("\n")
                    callback(result.inlineQueryId, resultId, preview, result.chatTypes, null)
                }
            } else {
                val error = if (result is TdApi.Error) result.message else "Prepared message is not supported."
                callback(null, null, null, null, error)
            }
        } ?: callback(null, null, null, null, "TDLib is not ready.")
    }

    fun sendMiniAppPreparedMessage(chatId: Long, queryId: Long, resultId: String, callback: (Boolean, String?) -> Unit) {
        client?.send(TdApi.SendInlineQueryResultMessage(chatId, null, null, null, queryId, resultId, false)) { result ->
            when (result) {
                is TdApi.Message -> callback(true, null)
                is TdApi.Error -> callback(false, result.message)
                else -> callback(false, "Unexpected Telegram response.")
            }
        } ?: callback(false, "TDLib is not ready.")
    }

    fun getPreparedMiniAppChatButton(botUserId: Long, preparedButtonId: String, callback: (Int?, Boolean?, String?) -> Unit) {
        client?.send(TdApi.GetPreparedKeyboardButton(botUserId, preparedButtonId)) { result ->
            if (result is TdApi.KeyboardButton && result.type is TdApi.KeyboardButtonTypeRequestChat) {
                val request = result.type as TdApi.KeyboardButtonTypeRequestChat
                callback(request.id, request.chatIsChannel, null)
            } else {
                val error = if (result is TdApi.Error) result.message else "Prepared chat button is not supported."
                callback(null, null, error)
            }
        } ?: callback(null, null, "TDLib is not ready.")
    }

    fun shareMiniAppRequestedChat(botUserId: Long, preparedButtonId: String, buttonId: Int, sharedChatId: Long, callback: (Boolean, String?) -> Unit) {
        val source = TdApi.KeyboardButtonSourceWebApp(botUserId, preparedButtonId)
        client?.send(TdApi.ShareChatWithBot(source, buttonId, sharedChatId, false)) { result ->
            when (result) {
                is TdApi.Ok -> callback(true, null)
                is TdApi.Error -> callback(false, result.message)
                else -> callback(false, "Unexpected Telegram response.")
            }
        } ?: callback(false, "TDLib is not ready.")
    }

    fun shareBotRequestedChat(messageId: Long, buttonId: Int, sharedChatId: Long) {
        val chatId = activeChatIdState.value ?: return
        val source = TdApi.KeyboardButtonSourceMessage(chatId, messageId)
        client?.send(TdApi.ShareChatWithBot(source, buttonId, sharedChatId, false)) { result ->
            when (result) {
                is TdApi.Ok -> messageErrorState.value = "Chat berjaya dikongsi dengan bot."
                is TdApi.Error -> messageErrorState.value = "Gagal berkongsi chat (${result.code}): ${result.message}"
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun pressBotInlineButton(chatId: Long, messageId: Long, encodedData: String, buttonText: String) {
        if (chatId == 0L) {
            messageErrorState.value = "Chat asal butang bot tidak sah."
            return
        }
        val requestedData = try {
            android.util.Base64.decode(encodedData, android.util.Base64.NO_WRAP)
        } catch (_: Exception) {
            messageErrorState.value = "Data butang bot tidak sah."
            return
        }
        val activeClient = client ?: run {
            messageErrorState.value = "TDLib belum bersedia."
            return
        }

        // Re-read the source message so the callback uses its current TDLib payload.
        activeClient.send(TdApi.GetMessage(chatId, messageId)) { messageResult ->
            if (messageResult !is TdApi.Message) {
                val fetchError = messageResult as? TdApi.Error
                messageErrorState.value = if (fetchError != null) {
                    "Gagal menyemak mesej butang (" + fetchError.code + "): " + fetchError.message
                } else {
                    "Mesej asal butang tidak ditemui."
                }
                return@send
            }

            // Keep the local message model synchronized with the latest server copy.
            messages[messageResult.id] = messageResult
            if (messageResult.chatId == activeChatIdState.value) publishMessages()

            val markup = messageResult.replyMarkup as? TdApi.ReplyMarkupInlineKeyboard
            val sourceButton = markup?.rows
                ?.asSequence()
                ?.flatMap { it.asSequence() }
                ?.firstOrNull { it.text.trim().equals(buttonText.trim(), ignoreCase = true) }
            val freshData = when (val type = sourceButton?.type) {
                is TdApi.InlineKeyboardButtonTypeCallback -> type.data
                is TdApi.InlineKeyboardButtonTypeCallbackWithPassword -> type.data
                else -> null
            }

            // Some TDLib message refreshes omit inline markup. In that case use the
            // exact callback bytes captured from the displayed button instead.
            val callbackData = freshData?.takeIf { it.isNotEmpty() } ?: requestedData
            if (callbackData.isEmpty()) {
                val available = markup?.rows?.flatMap { it.toList() }
                    ?.joinToString(", ") { it.text + " [" + it.type.javaClass.simpleName + "]" }
                    ?: "tiada inline keyboard"
                messageErrorState.value = "Data callback kosong. Butang pada mesej: " + available
                return@send
            }

            activeClient.send(
                TdApi.GetCallbackQueryAnswer(chatId, messageId, TdApi.CallbackQueryPayloadData(callbackData))
            ) { result ->
                when (result) {
                    is TdApi.CallbackQueryAnswer -> {
                        if (result.text.isNotBlank()) messageErrorState.value = (if (result.showAlert) "BOT_ALERT:" else "BOT_NOTICE:") + result.text
                        if (result.url.isNotBlank()) messageErrorState.value = "BOT_EXTERNAL_URL:" + result.url
                    }
                    is TdApi.Error -> messageErrorState.value = "Butang bot gagal (" + result.code + "): " + result.message + " [chat=" + chatId + ", mesej=" + messageId + ", data=" + callbackData.size + " bait]"
                }
            }
        }
    }
    fun pressBotInlineButtonWithPassword(chatId: Long, messageId: Long, encodedData: String, password: String) {
        if (chatId == 0L || password.isBlank()) {
            messageErrorState.value = "Chat atau kata laluan tidak sah."
            return
        }
        val data = try {
            android.util.Base64.decode(encodedData, android.util.Base64.NO_WRAP)
        } catch (_: Exception) {
            messageErrorState.value = "Data butang bot tidak sah."
            return
        }
        client?.send(TdApi.GetCallbackQueryAnswer(chatId, messageId, TdApi.CallbackQueryPayloadDataWithPassword(password, data))) { result ->
            when (result) {
                is TdApi.CallbackQueryAnswer -> {
                    messageErrorState.value = when {
                        result.url.isNotBlank() -> "BOT_EXTERNAL_URL:" + result.url
                        result.text.isNotBlank() -> (if (result.showAlert) "BOT_ALERT:" else "BOT_NOTICE:") + result.text
                        else -> ""
                    }
                }
                is TdApi.Error -> messageErrorState.value = "Butang bot gagal (" + result.code + "): " + result.message
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun sendTextToChat(chatId: Long, text: String, callback: (Boolean, String?) -> Unit = { _, _ -> }) {
        val value = text.trim()
        if (value.isEmpty()) {
            callback(false, "EMPTY_MESSAGE")
            return
        }
        val content = TdApi.InputMessageText(
            TdApi.FormattedText(value, emptyArray()),
            TdApi.LinkPreviewOptions(false, "", false, false, false),
            true
        )
        client?.send(TdApi.SendMessage(chatId, null, null, null, null, content)) { result ->
            if (result is TdApi.Message) {
                messages[result.id] = result
                publishMessages()
                callback(true, null)
            } else if (result is TdApi.Error) {
                callback(false, "${result.code}: ${result.message}")
            } else {
                callback(false, "SEND_FAILED")
            }
        } ?: callback(false, "TDLIB_NOT_READY")
    }

    fun sendText(text: String, replyToMessageId: Long? = null, includeLinkPreview: Boolean = true, scheduledDate: Int? = null) {
        val chatId = activeChatIdState.value ?: return
        val value = text.trim()
        if (value.isEmpty()) return
        messageErrorState.value = ""
        val previewOptions = TdApi.LinkPreviewOptions(!includeLinkPreview, "", false, false, false)
        val content = TdApi.InputMessageText(
            TdApi.FormattedText(value, emptyArray()),
            previewOptions,
            true
        )
        val replyTo = replyToMessageId?.let {
            TdApi.InputMessageReplyToMessage(it, null, 0, "")
        }
        val sendOptions = scheduledDate?.let { date ->
            TdApi.MessageSendOptions().apply {
                schedulingState = TdApi.MessageSchedulingStateSendAtDate(date, 0)
            }
        }
        val request = TdApi.SendMessage(chatId, activeForumTopicIdState.value?.let { TdApi.MessageTopicForum(it) }, replyTo, sendOptions, null, content)
        client?.send(request) { result ->
            if (result is TdApi.Error) {
                messageErrorState.value = if (scheduledDate != null) {
                    "Jadual gagal (${result.code}): ${result.message}"
                } else {
                    "Ralat ${result.code}: ${result.message}"
                }
            } else if (result is TdApi.Message) {
                messages[result.id] = result
                publishMessages()
                if (scheduledDate != null) messageErrorState.value = "Mesej berjaya dijadualkan."
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun loadScheduledMessages(chatId: Long, callback: (List<TdApi.Message>) -> Unit) {
        client?.send(TdApi.GetChatScheduledMessages(chatId)) { result ->
            if (result is TdApi.Messages) {
                callback(result.messages.orEmpty().filterNotNull())
            } else {
                if (result is TdApi.Error) {
                    messageErrorState.value = if (result.code == 400 && result.message.contains("Not enough rights", ignoreCase = true)) {
                        "Mesej berjadual tidak tersedia untuk chat ini kerana kebenaran Telegram tidak mencukupi."
                    } else {
                        "Gagal memuatkan mesej berjadual (${result.code}): ${result.message}"
                    }
                }
                callback(emptyList())
            }
        } ?: callback(emptyList())
    }

    fun sendScheduledMessageNow(chatId: Long, messageId: Long, callback: (() -> Unit)? = null) {
        client?.send(TdApi.EditMessageSchedulingState(chatId, messageId, null)) { result ->
            if (result is TdApi.Error) {
                messageErrorState.value = "Gagal hantar sekarang (${result.code}): ${result.message}"
            } else {
                messageErrorState.value = "Mesej dihantar sekarang."
                callback?.invoke()
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun deleteScheduledMessage(chatId: Long, messageId: Long, callback: (() -> Unit)? = null) {
        client?.send(TdApi.DeleteMessages(chatId, longArrayOf(messageId), true)) { result ->
            if (result is TdApi.Error) {
                messageErrorState.value = "Gagal memadam mesej (${result.code}): ${result.message}"
            } else {
                messageErrorState.value = "Mesej berjadual dipadam."
                callback?.invoke()
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }


    fun sendContact(phoneNumber: String, firstName: String, lastName: String = "") {
        val chatId = activeChatIdState.value ?: return
        val phone = phoneNumber.trim()
        val first = firstName.trim().ifBlank { "Contact" }.take(64)
        val last = lastName.trim().take(64)
        if (phone.isBlank()) {
            messageErrorState.value = "Nombor telefon kenalan tidak tersedia."
            return
        }
        messageErrorState.value = ""
        val contact = TdApi.Contact(phone, first, last, "", 0L)
        client?.send(TdApi.SendMessage(chatId, null, null, null, null, TdApi.InputMessageContact(contact))) { result ->
            if (result is TdApi.Error) {
                messageErrorState.value = "Gagal menghantar kenalan (${result.code}): ${result.message}"
            } else if (result is TdApi.Message) {
                messages[result.id] = result
                publishMessages()
                messageErrorState.value = ""
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun sendLocation(latitude: Double, longitude: Double, accuracyMeters: Double = 0.0) {
        val chatId = activeChatIdState.value ?: return
        if (latitude !in -90.0..90.0 || longitude !in -180.0..180.0) {
            messageErrorState.value = "Koordinat lokasi tidak sah."
            return
        }
        messageErrorState.value = ""
        val location = TdApi.Location(latitude, longitude, accuracyMeters.coerceAtLeast(0.0))
        client?.send(TdApi.SendMessage(chatId, null, null, null, null, TdApi.InputMessageLocation(location))) { result ->
            if (result is TdApi.Error) {
                messageErrorState.value = "Gagal menghantar lokasi (${result.code}): ${result.message}"
            } else if (result is TdApi.Message) {
                messages[result.id] = result
                publishMessages()
                messageErrorState.value = ""
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun loadAvailableMessageReactions(messageId: Long, callback: (List<String>) -> Unit) {
        val chatId = activeChatIdState.value ?: run { callback(emptyList()); return }
        client?.send(TdApi.GetMessageAvailableReactions(chatId, messageId, 7)) { result ->
            if (result is TdApi.AvailableReactions) {
                val available = (result.topReactions.orEmpty().asList() +
                    result.recentReactions.orEmpty().asList() +
                    result.popularReactions.orEmpty().asList())
                    .filterNot { it.needsPremium }
                    .mapNotNull { (it.type as? TdApi.ReactionTypeEmoji)?.emoji }
                    .distinct()
                callback(available)
            } else {
                callback(emptyList())
                if (result is TdApi.Error) {
                    messageErrorState.value = "Reaksi tidak tersedia (" + result.code + "): " + result.message
                }
            }
        } ?: callback(emptyList())
    }
    fun toggleMessageReaction(messageId: Long, emoji: String) {
        val chatId = activeChatIdState.value ?: return
        val message = messages[messageId]
        val existing = message?.interactionInfo?.reactions?.reactions
            ?.filterIsInstance<TdApi.MessageReaction>()
            ?.firstOrNull {
                it.isChosen && (it.type as? TdApi.ReactionTypeEmoji)?.emoji == emoji
            }
        val request = if (existing != null) {
            TdApi.RemoveMessageReaction(chatId, messageId, TdApi.ReactionTypeEmoji(emoji))
        } else {
            TdApi.AddMessageReaction(chatId, messageId, TdApi.ReactionTypeEmoji(emoji), false, true)
        }
        client?.send(request) { result ->
            if (result is TdApi.Error) {
                messageErrorState.value = "Reaction gagal (${result.code}): ${result.message}"
            } else {
                messageErrorState.value = ""
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun loadBulkDeletePermissions(chatId: Long, messageIds: LongArray, callback: (Boolean, Boolean) -> Unit) {
        if (messageIds.isEmpty()) {
            callback(false, false)
            return
        }
        var remaining = messageIds.size
        var canDeleteForSelf = true
        var canDeleteForAll = true
        var completed = false
        messageIds.forEach { messageId ->
            client?.send(TdApi.GetMessageProperties(chatId, messageId)) { result ->
                synchronized(messageIds) {
                    if (result is TdApi.MessageProperties) {
                        canDeleteForSelf = canDeleteForSelf && result.canBeDeletedOnlyForSelf
                        canDeleteForAll = canDeleteForAll && result.canBeDeletedForAllUsers
                    } else {
                        canDeleteForSelf = false
                        canDeleteForAll = false
                    }
                    remaining--
                    if (remaining == 0 && !completed) {
                        completed = true
                        callback(canDeleteForSelf, canDeleteForAll)
                    }
                }
            } ?: run {
                synchronized(messageIds) {
                    canDeleteForSelf = false
                    canDeleteForAll = false
                    remaining--
                    if (remaining == 0 && !completed) {
                        completed = true
                        callback(canDeleteForSelf, canDeleteForAll)
                    }
                }
            }
        }
    }

    fun loadMessageActions(chatId: Long, messageId: Long) {
        messageActionsState.value = null
        client?.send(TdApi.GetMessageProperties(chatId, messageId)) { result ->
            if (result is TdApi.MessageProperties) {
                messageActionsState.value = TelegramMessageActions(
                    canEdit = result.canBeEdited,
                    canDeleteForAll = result.canBeDeletedForAllUsers,
                    canDeleteForSelf = result.canBeDeletedOnlyForSelf,
                    canPin = result.canBePinned
                )
            } else if (result is TdApi.Error) {
                messageErrorState.value = "Tidak dapat semak tindakan mesej: ${result.message}"
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun loadPinnedMessages(chatId: Long) {
        pinnedMessagesLoadingState.value = true
        pinnedMessagesState.value = emptyList()
        val request = TdApi.SearchChatMessages(
            chatId, null, "", null, 0L, 0, 100, TdApi.SearchMessagesFilterPinned()
        )
        client?.send(request) { result ->
            if (activeChatIdState.value != chatId) return@send
            if (result is TdApi.FoundChatMessages) {
                val found = result.messages.filterNotNull()
                synchronized(messages) {
                    found.forEach { messages[it.id] = it }
                    publishMessages()
                }
                pinnedMessagesState.value = found.map { message ->
                    TelegramMessageRow(
                        id = message.id,
                        text = messageBody(message),
                        outgoing = message.isOutgoing,
                        date = message.date,
                        isText = message.content is TdApi.MessageText,
                        isPinned = true
                    )
                }
            } else if (result is TdApi.Error) {
                messageErrorState.value = "Gagal memuat senarai pin (${result.code}): ${result.message}"
            }
            pinnedMessagesLoadingState.value = false
        } ?: run {
            pinnedMessagesLoadingState.value = false
            messageErrorState.value = "TDLib belum bersedia."
        }
    }

    fun loadPinnedMessage(chatId: Long) {
        client?.send(TdApi.GetChatPinnedMessage(chatId)) { result ->
            if (activeChatIdState.value != chatId) return@send
            if (result is TdApi.Message) {
                result.isPinned = true
                messages[result.id] = result
                pinnedMessageIdState.value = result.id
                publishMessages()
            } else if (result is TdApi.Error && result.code == 404) {
                pinnedMessageIdState.value = null
            } else if (result is TdApi.Error) {
                pinnedMessageIdState.value = null
            }
        }
    }

    fun setChatMarkedAsUnread(chatId: Long, marked: Boolean) {
        chatListActionState.value = if (marked) "Menandakan chat belum dibaca..." else "Menandakan chat sudah dibaca..."
        client?.send(TdApi.ToggleChatIsMarkedAsUnread(chatId, marked)) { result ->
            if (result is TdApi.Ok) {
                client?.send(TdApi.GetChat(chatId)) { updated ->
                    if (updated is TdApi.Chat) chats[chatId] = updated
                    publishChats()
                    chatListActionState.value = if (marked) "Chat ditandakan belum dibaca." else "Tanda belum dibaca dibuang."
                }
            } else if (result is TdApi.Error) {
                chatListActionState.value = "Gagal mengubah tanda belum dibaca (${result.code}): ${result.message}"
            }
        } ?: run { chatListActionState.value = "Gagal: TDLib belum bersedia." }
    }

    fun clearBotChatHistory(chatId: Long) {
        client?.send(TdApi.DeleteChatHistory(chatId, false, false)) { result ->
            if (result is TdApi.Error) {
                messageErrorState.value = "Gagal mengosongkan sejarah (" + result.code + "): " + result.message
            } else {
                messages.clear()
                messagesState.value = emptyList()
                messageErrorState.value = ""
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun deleteChatFromList(chatId: Long) {
        val chat = chats[chatId]
        val chatType = chat?.type
        val isGroup = chatType is TdApi.ChatTypeBasicGroup ||
            ((chatType as? TdApi.ChatTypeSupergroup)?.isChannel == false)

        // Telegram requires a member to leave a group before it disappears
        // from the chat list. DeleteChat alone is rejected for group chats.
        if (isGroup) {
            client?.send(TdApi.LeaveChat(chatId)) { result ->
                if (result is TdApi.Ok) {
                    chats.remove(chatId)
                    if (activeChatIdState.value == chatId) {
                        activeChatIdState.value = null
                        messages.clear()
                        messagesState.value = emptyList()
                    }
                    publishChats()
                    chatListActionState.value = "Berjaya keluar daripada group dan memadam chat daripada senarai."
                } else if (result is TdApi.Error) {
                    chatListActionState.value = "Gagal keluar dan memadam group (${result.code}): ${result.message}"
                } else {
                    chatListActionState.value = "Gagal keluar dan memadam group: respons Telegram tidak dijangka."
                }
            } ?: run { chatListActionState.value = "Gagal: TDLib belum bersedia." }
            return
        }

        client?.send(TdApi.DeleteChat(chatId)) { result ->
            if (result is TdApi.Error) {
                chatListActionState.value = "Gagal memadam chat (${result.code}): ${result.message}"
            } else {
                chats.remove(chatId)
                publishChats()
                chatListActionState.value = "Chat berjaya dipadam."
            }
        } ?: run { chatListActionState.value = "Gagal: TDLib belum bersedia." }
    }

    fun reportBotChat(chatId: Long) {
        client?.send(TdApi.ReportChat(chatId, byteArrayOf(), longArrayOf(), "")) { result ->
            messageErrorState.value = if (result is TdApi.Error) "Laporan gagal (" + result.code + "): " + result.message else "Laporan bot telah dihantar."
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun disableChatSharing(chatId: Long, onResult: (Boolean, String) -> Unit = { _, _ -> }) {
        client?.send(TdApi.GetChat(chatId)) { result ->
            if (result is TdApi.Chat) {
                chats[chatId] = result
                if (result.hasProtectedContent) { onResult(true, "Perkongsian sudah dinyahaktifkan."); return@send }
                client?.send(TdApi.ToggleChatHasProtectedContent(chatId, true)) { toggle ->
                    if (toggle is TdApi.Error) onResult(false, "Gagal menyahaktifkan perkongsian: ${toggle.message}")
                    else onResult(true, "Perkongsian, salinan dan pemajuan mesej dinyahaktifkan untuk chat ini.")
                } ?: onResult(false, "TDLib belum bersedia.")
            } else onResult(false, if (result is TdApi.Error) result.message else "Gagal membaca tetapan chat.")
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun blockPrivateUser(chatId: Long, onResult: (Boolean, String) -> Unit = { _, _ -> }) {
        val userId = (chats[chatId]?.type as? TdApi.ChatTypePrivate)?.userId
        if (userId == null) { onResult(false, "Pengguna tidak ditemui."); return }
        client?.send(TdApi.SetMessageSenderBlockList(TdApi.MessageSenderUser(userId), TdApi.BlockListMain())) { result ->
            if (result is TdApi.Error) onResult(false, "Gagal menyekat pengguna: ${result.message}")
            else { loadBlockedUsers(); onResult(true, "Pengguna telah disekat.") }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun editPrivateContact(chatId: Long, phoneNumber: String, displayName: String, onResult: (Boolean, String) -> Unit = { _, _ -> }) {
        val userId = (chats[chatId]?.type as? TdApi.ChatTypePrivate)?.userId
        val name = displayName.trim()
        if (userId == null || name.isBlank()) { onResult(false, "Nama kenalan tidak sah."); return }
        val parts = name.split(Regex("\\s+"), limit = 2)
        val contact = TdApi.ImportedContact(phoneNumber.trim(), parts.first(), parts.getOrElse(1) { "" }, TdApi.FormattedText("", emptyArray()))
        client?.send(TdApi.AddContact(userId, contact, false)) { result ->
            if (result is TdApi.Error) onResult(false, "Gagal mengemas kini kenalan: ${result.message}")
            else { loadContacts(); onResult(true, "Kenalan berjaya dikemas kini.") }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun removePrivateContact(chatId: Long, onResult: (Boolean, String) -> Unit = { _, _ -> }) {
        val userId = (chats[chatId]?.type as? TdApi.ChatTypePrivate)?.userId
        if (userId == null) { onResult(false, "Pengguna tidak ditemui."); return }
        client?.send(TdApi.RemoveContacts(longArrayOf(userId))) { result ->
            if (result is TdApi.Error) onResult(false, "Gagal memadam kenalan: ${result.message}") else { loadContacts(); onResult(true, "Kenalan dipadam.") }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun removeContacts(userIds: LongArray, onResult: (Boolean, String) -> Unit = { _, _ -> }) {
        val ids = userIds.distinct().toLongArray()
        if (ids.isEmpty()) { onResult(false, "Tiada kenalan dipilih."); return }
        client?.send(TdApi.RemoveContacts(ids)) { result ->
            if (result is TdApi.Error) onResult(false, "Gagal memadam kenalan: ${result.message}")
            else { loadContacts(); onResult(true, if (ids.size == 1) "Kenalan dipadam." else "${ids.size} kenalan dipadam.") }
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun startSecretChatWithUser(chatId: Long, onResult: (Boolean, Long, String) -> Unit = { _, _, _ -> }) {
        val userId = (chats[chatId]?.type as? TdApi.ChatTypePrivate)?.userId
        if (userId == null) { onResult(false, 0L, "Pengguna tidak ditemui."); return }
        client?.send(TdApi.CreateNewSecretChat(userId)) { result ->
            if (result is TdApi.Chat) onResult(true, result.id, "Secret chat berjaya dimulakan.")
            else onResult(false, 0L, if (result is TdApi.Error) result.message else "Gagal memulakan secret chat.")
        } ?: onResult(false, 0L, "TDLib belum bersedia.")
    }

    fun loadAvailableGifts(onResult: (List<TdApi.AvailableGift>, String) -> Unit) {
        client?.send(TdApi.GetAvailableGifts()) { result ->
            if (result is TdApi.AvailableGifts) onResult(result.gifts?.toList().orEmpty(), "")
            else onResult(emptyList(), if (result is TdApi.Error) result.message else "Gagal memuatkan hadiah.")
        } ?: onResult(emptyList(), "TDLib belum bersedia.")
    }

    fun sendGiftToUser(chatId: Long, giftId: Long, onResult: (Boolean, String) -> Unit = { _, _ -> }) {
        val userId = (chats[chatId]?.type as? TdApi.ChatTypePrivate)?.userId
        if (userId == null) { onResult(false, "Pengguna tidak ditemui."); return }
        client?.send(TdApi.SendGift(giftId, TdApi.MessageSenderUser(userId), TdApi.FormattedText("", emptyArray()), true, false)) { result ->
            if (result is TdApi.Error) onResult(false, "Hadiah gagal dihantar: ${result.message}") else onResult(true, "Hadiah berjaya dihantar.")
        } ?: onResult(false, "TDLib belum bersedia.")
    }

    fun stopBot(chatId: Long, onResult: (Boolean, String) -> Unit = { _, _ -> }) {
        val userId = (chats[chatId]?.type as? TdApi.ChatTypePrivate)?.userId
        if (userId == null || !botUserIds.contains(userId)) { onResult(false, "Chat ini bukan bot."); return }
        client?.send(TdApi.SetMessageSenderBlockList(TdApi.MessageSenderUser(userId), TdApi.BlockListMain())) { result ->
            if (result is TdApi.Error) onResult(false, "Gagal menghentikan bot (${result.code}): ${result.message}")
            else onResult(true, "Bot telah dihentikan dan disekat.")
        } ?: onResult(false, "TDLib belum bersedia.")
    }
    fun deleteAndBlockBot(chatId: Long) {
        val userId = (chats[chatId]?.type as? TdApi.ChatTypePrivate)?.userId
        if (userId == null || !botUserIds.contains(userId)) {
            messageErrorState.value = "Chat ini bukan bot yang dikenal pasti."
            return
        }
        client?.send(TdApi.SetMessageSenderBlockList(TdApi.MessageSenderUser(userId), TdApi.BlockListMain())) { blockResult ->
            if (blockResult is TdApi.Error) {
                messageErrorState.value = "Gagal menyekat bot (" + blockResult.code + "): " + blockResult.message
            } else {
                client?.send(TdApi.DeleteChatHistory(chatId, true, true)) { deleteResult ->
                    if (deleteResult is TdApi.Error) {
                        messageErrorState.value = "Bot disekat, tetapi sejarah chat gagal dipadam: " + deleteResult.message
                    } else {
                        activeChatIdState.value = null
                        messages.clear()
                        messagesState.value = emptyList()
                        chats.remove(chatId)
                        publishChats()
                    }
                }
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }
    fun isChatMuted(chatId: Long): Boolean = (chats[chatId]?.notificationSettings?.muteFor ?: 0) > 0

    fun setChatMute(chatId: Long, muteForSeconds: Int) {
        val chat = chats[chatId] ?: run {
            chatListActionState.value = "Gagal: chat tidak ditemui."
            return
        }
        val old = chat.notificationSettings ?: TdApi.ChatNotificationSettings()
        val settings = TdApi.ChatNotificationSettings(
            false,
            muteForSeconds.coerceAtLeast(0),
            old.useDefaultSound,
            old.soundId,
            old.useDefaultShowPreview,
            old.showPreview,
            old.useDefaultMuteStories,
            old.muteStories,
            old.useDefaultStorySound,
            old.storySoundId,
            old.useDefaultShowStoryPoster,
            old.showStoryPoster,
            old.useDefaultDisablePinnedMessageNotifications,
            old.disablePinnedMessageNotifications,
            old.useDefaultDisableMentionNotifications,
            old.disableMentionNotifications
        )
        chatListActionState.value = "Mengemaskini notifikasi..."
        client?.send(TdApi.SetChatNotificationSettings(chatId, settings)) { result ->
            if (result is TdApi.Ok) {
                client?.send(TdApi.GetChat(chatId)) { updated ->
                    if (updated is TdApi.Chat) {
                        chats[chatId] = updated
                        publishChats()
                    }
                    chatListActionState.value = if (muteForSeconds > 0) {
                        "Notifikasi chat berjaya disenyapkan."
                    } else {
                        "Notifikasi chat telah dibunyikan."
                    }
                }
            } else if (result is TdApi.Error) {
                chatListActionState.value = "Gagal mengubah notifikasi (${result.code}): ${result.message}"
            }
        } ?: run {
            chatListActionState.value = "Gagal: TDLib belum bersedia."
        }
    }

    fun setMessagePinned(chatId: Long, messageId: Long, pinned: Boolean) {
        val request = if (pinned) TdApi.PinChatMessage(chatId, messageId, false, false)
            else TdApi.UnpinChatMessage(chatId, messageId)
        client?.send(request) { result ->
            if (result is TdApi.Ok) {
                messages[messageId]?.let { it.isPinned = pinned }
                publishMessages()
                loadPinnedMessage(chatId)
                messageErrorState.value = if (pinned) "Mesej berjaya dipinkan." else "Pin mesej berjaya dibuang."
            } else if (result is TdApi.Error) {
                messageErrorState.value = (if (pinned) "Pin gagal" else "Nyahpin gagal") + " (${result.code}): ${result.message}"
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun editText(messageId: Long, text: String) {
        val chatId = activeChatIdState.value ?: return
        val value = text.trim()
        if (value.isEmpty()) {
            messageErrorState.value = "Mesej tidak boleh kosong."
            return
        }
        val content = TdApi.InputMessageText(
            TdApi.FormattedText(value, emptyArray()),
            null,
            true
        )
        val currentMessage = messages[messageId]
        val request: TdApi.Function<*> = if (currentMessage?.content is TdApi.MessageText) {
            TdApi.EditMessageText(chatId, messageId, null, content)
        } else {
            TdApi.EditMessageCaption(chatId, messageId, null, TdApi.FormattedText(value, emptyArray()), false)
        }
        client?.send(request) { result ->
            if (result is TdApi.Message) {
                messages[result.id] = result
                publishMessages()
                messageErrorState.value = ""
            } else if (result is TdApi.Error) {
                messageErrorState.value = "Edit gagal (${result.code}): ${result.message}"
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun deleteMessages(messageIds: LongArray, revoke: Boolean) {
        val chatId = activeChatIdState.value ?: return
        if (messageIds.isEmpty()) return
        client?.send(TdApi.DeleteMessages(chatId, messageIds, revoke)) { result ->
            if (result is TdApi.Ok) {
                messageIds.forEach { messages.remove(it) }
                publishMessages()
                messageErrorState.value = ""
            } else if (result is TdApi.Error) messageErrorState.value = "Padam mesej gagal (${result.code}): ${result.message}"
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun forwardMessages(fromChatId: Long, messageIds: LongArray, toChatId: Long) {
        if (messageIds.isEmpty()) return
        messageErrorState.value = ""
        client?.send(TdApi.ForwardMessages(toChatId, null, fromChatId, messageIds, null, false, false)) { result ->
            when (result) {
                is TdApi.Error -> messageErrorState.value = "Forward gagal (${result.code}): ${result.message}"
                is TdApi.Messages -> if (toChatId == activeChatIdState.value) {
                    result.messages.filterNotNull().forEach { messages[it.id] = it }
                    publishMessages()
                }
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun deleteMessage(messageId: Long, revoke: Boolean) {
        val chatId = activeChatIdState.value ?: return
        client?.send(TdApi.DeleteMessages(chatId, longArrayOf(messageId), revoke)) { result ->
            if (result is TdApi.Ok) {
                messages.remove(messageId)
                publishMessages()
                messageErrorState.value = ""
            } else if (result is TdApi.Error) {
                messageErrorState.value = "Padam gagal (${result.code}): ${result.message}"
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }


    fun reportMessage(chatId: Long, messageId: Long) {
        client?.send(
            TdApi.ReportChat(chatId, byteArrayOf(), longArrayOf(messageId), "")
        ) { result ->
            if (result is TdApi.Error) {
                messageErrorState.value = "Laporan gagal (${result.code}): ${result.message}"
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun reportMediaError(message: String) {
        messageErrorState.value = message
    }

    fun sendPoll(question: String, answers: List<String>, allowsMultipleAnswers: Boolean = false, isAnonymous: Boolean = true, isQuiz: Boolean = false, correctOptionId: Int = 0, explanation: String = "") {
        val chatId = activeChatIdState.value ?: return
        val cleanQuestion = question.trim()
        val cleanAnswers = answers.map { it.trim() }.filter { it.isNotEmpty() }
        if (cleanQuestion.isEmpty() || cleanAnswers.size < 2) {
            messageErrorState.value = "Masukkan soalan dan sekurang-kurangnya 2 pilihan."
            return
        }
        val options = cleanAnswers.map {
            TdApi.InputPollOption(TdApi.FormattedText(it, emptyArray()), null)
        }.toTypedArray()
        val content = TdApi.InputMessagePoll(
            TdApi.FormattedText(cleanQuestion, emptyArray()), options, null, null,
            true, allowsMultipleAnswers, false, false, emptyArray(), false, false,
            if (isQuiz) TdApi.InputPollTypeQuiz(intArrayOf(correctOptionId), TdApi.FormattedText(explanation.trim(), emptyArray()), null) else TdApi.InputPollTypeRegular(isAnonymous), 0, 0, false
        )
        messageErrorState.value = ""
        client?.send(TdApi.SendMessage(chatId, null, null, null, null, content)) { result ->
            if (result is TdApi.Error) {
                messageErrorState.value = "Poll gagal (${result.code}): ${result.message}"
            } else if (result is TdApi.Message) {
                messages[result.id] = result
                publishMessages()
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun votePoll(chatId: Long, messageId: Long, optionIds: IntArray) {
        if (optionIds.isEmpty()) return
        client?.send(TdApi.SetPollAnswer(chatId, messageId, optionIds)) { result ->
            if (result is TdApi.Error) {
                messageErrorState.value = "Undian gagal (${result.code}): ${result.message}"
            } else {
                messageErrorState.value = ""
                // Muat semula mesej selepas undian supaya peratusan, jumlah undi
                // dan tanda pilihan dikemas kini serta-merta.
                client?.send(TdApi.GetMessage(chatId, messageId)) { refreshed ->
                    if (refreshed is TdApi.Message) {
                        messages[messageId] = refreshed
                        publishMessages()
                    }
                }
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun loadPollVoters(chatId: Long, messageId: Long, optionId: Int, append: Boolean = false) {
        if (pollVotersLoadingState.value) return
        val offset = if (append) pollVotersState.value.size else 0
        if (!append) {
            pollVotersState.value = emptyList()
            pollVotersHasMoreState.value = false
        }
        pollVotersErrorState.value = ""
        pollVotersLoadingState.value = true
        client?.send(TdApi.GetPollVoters(chatId, messageId, optionId, offset, 50)) { result ->
            if (result is TdApi.Error) {
                pollVotersErrorState.value = "Gagal memuat pengundi (${result.code}): ${result.message}"
                pollVotersLoadingState.value = false
            } else if (result is TdApi.PollVoters) {
                val voters = result.voters.map { voter ->
                    val sender = voter.voterId
                    val name = when (sender) {
                        is TdApi.MessageSenderUser -> userDisplayName(sender.userId)
                        is TdApi.MessageSenderChat -> chats[sender.chatId]?.title ?: "Akaun chat"
                        else -> "Pengguna Telegram"
                    }
                    TelegramPollVoterRow(name, voter.date)
                }
                pollVotersState.value = if (append) pollVotersState.value + voters else voters
                pollVotersHasMoreState.value = offset + voters.size < result.totalCount
                pollVotersLoadingState.value = false
            } else {
                pollVotersErrorState.value = "Senarai pengundi tidak tersedia."
                pollVotersLoadingState.value = false
            }
        } ?: run {
            pollVotersErrorState.value = "TDLib belum bersedia."
            pollVotersLoadingState.value = false
        }
    }

    fun stopPoll(chatId: Long, messageId: Long) {
        client?.send(TdApi.StopPoll(chatId, messageId, null)) { result ->
            if (result is TdApi.Error) {
                messageErrorState.value = "Gagal menutup undian (${result.code}): ${result.message}"
            } else {
                messageErrorState.value = ""
                client?.send(TdApi.GetMessage(chatId, messageId)) { refreshed ->
                    if (refreshed is TdApi.Message) {
                        messages[messageId] = refreshed
                        publishMessages()
                    }
                }
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun downloadMedia(messageId: Long) {
        val message = messages[messageId] ?: return
        val file = mediaFileFor(message) ?: run {
            messageErrorState.value = "Fail media tidak ditemui."
            return
        }
        val local = file.local
        if (local != null && local.isDownloadingCompleted && local.path.isNotBlank()) {
            mediaPaths[file.id] = local.path
            publishMessages()
            val currentSearchRows = searchResultsState.value
            if (currentSearchRows.any { it.id == messageId }) {
                searchResultsState.value = currentSearchRows.map { row ->
                    if (row.id == messageId) row.copy(mediaPath = local.path) else row
                }
            }
            return
        }
        messageErrorState.value = "Memuat turun media..."
        client?.send(TdApi.DownloadFile(file.id, 20, 0L, 0L, false)) { result ->
            if (result is TdApi.Error) {
                messageErrorState.value = "Muat turun gagal (${result.code}): ${result.message}"
            } else if (result is TdApi.File && result.local != null && result.local.isDownloadingCompleted) {
                mediaPaths[result.id] = result.local.path
                publishMessages()
                val currentSearchRows = searchResultsState.value
                if (currentSearchRows.any { it.id == messageId }) {
                    searchResultsState.value = currentSearchRows.map { row ->
                        if (row.id == messageId) row.copy(mediaPath = result.local.path) else row
                    }
                }
                messageErrorState.value = ""
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    private fun notifyIncomingMessage(message: TdApi.Message) {
        val context = appContext ?: return
        val prefs = context.getSharedPreferences("ntchat_notifications", Context.MODE_PRIVATE)

        fun deliver(chat: TdApi.Chat) {
            val isPrivate = chat.type is TdApi.ChatTypePrivate
            val enabled = prefs.getBoolean(if (isPrivate) "messages_enabled" else "groups_enabled", true)
            if (!enabled) return

            val body = when (val content = message.content) {
                is TdApi.MessageText -> content.text.text
                is TdApi.MessagePhoto -> content.caption.text.ifBlank { "Menghantar foto" }
                is TdApi.MessageVideo -> content.caption.text.ifBlank { "Menghantar video" }
                is TdApi.MessageDocument -> content.caption.text.ifBlank { content.document.fileName.ifBlank { "Menghantar fail" } }
                is TdApi.MessageVoiceNote -> "Mesej suara"
                is TdApi.MessageAnimation -> content.caption.text.ifBlank { "GIF" }
                else -> "Mesej baharu"
            }.ifBlank { "Mesej baharu" }

            MessageNotifier.show(
                context = context,
                chatId = chat.id,
                messageId = message.id,
                title = chat.title.ifBlank { "Telegram" },
                body = body,
                unreadCount = chat.unreadCount,
                isPrivate = isPrivate
            )
        }

        val existing = chats[message.chatId]
        if (existing != null) {
            deliver(existing)
        } else {
            client?.send(TdApi.GetChat(message.chatId)) { chatResult ->
                if (chatResult is TdApi.Chat) {
                    chats[chatResult.id] = chatResult
                    deliver(chatResult)
                }
            }
        }
    }

    /** Dapatkan statistik storan terperinci terus daripada TDLib. */
    fun getStorageUsage(callback: (TelegramStorageUsage?) -> Unit) {
        val tdClient = client
        val mainHandler = android.os.Handler(android.os.Looper.getMainLooper())
        if (tdClient == null) {
            mainHandler.post { callback(null) }
            return
        }
        tdClient.send(TdApi.GetStorageStatistics(0)) { result ->
            if (result !is TdApi.StorageStatistics) {
                android.util.Log.e("NTCHAT_STORAGE", "GetStorageStatistics gagal: $result")
                mainHandler.post { callback(null) }
                return@send
            }
            val categories = result.byChat
                .orEmpty()
                .flatMap { it.byFileType.orEmpty().asList() }
                .groupBy { it.fileType?.javaClass?.simpleName ?: "FileTypeUnknown" }
                .map { (type, rows) ->
                    TelegramStorageCategory(type, rows.sumOf { it.size }, rows.sumOf { it.count })
                }
                .sortedByDescending { it.sizeBytes }
            val filesSize = result.size
            val fileCount = result.count
            tdClient.send(TdApi.GetStorageStatisticsFast()) { fast ->
                val usage = if (fast is TdApi.StorageStatisticsFast) {
                    TelegramStorageUsage(filesSize, fileCount, fast.databaseSize, fast.languagePackDatabaseSize, fast.logSize, categories)
                } else {
                    android.util.Log.w("NTCHAT_STORAGE", "GetStorageStatisticsFast tidak tersedia: $fast")
                    TelegramStorageUsage(filesSize, fileCount, 0L, 0L, 0L, categories)
                }
                mainHandler.post { callback(usage) }
            }
        }
    }

    /** Dapatkan statistik penggunaan rangkaian daripada TDLib. */
    fun getNetworkUsage(callback: (TelegramNetworkUsage?) -> Unit) {
        val tdClient = client
        val mainHandler = android.os.Handler(android.os.Looper.getMainLooper())
        if (tdClient == null) {
            mainHandler.post { callback(null) }
            return
        }
        tdClient.send(TdApi.GetNetworkStatistics(false)) { result ->
            if (result !is TdApi.NetworkStatistics) {
                android.util.Log.e("NTCHAT_NETWORK", "GetNetworkStatistics gagal: $result")
                mainHandler.post { callback(null) }
                return@send
            }
            val entries = result.entries.orEmpty()
            val files = entries.filterIsInstance<TdApi.NetworkStatisticsEntryFile>()
            val calls = entries.filterIsInstance<TdApi.NetworkStatisticsEntryCall>()
            val networks = files.groupBy { it.networkType?.javaClass?.simpleName ?: "NetworkTypeUnknown" }
                .map { (type, rows) ->
                    TelegramNetworkUsageByType(type, rows.sumOf { it.sentBytes }, rows.sumOf { it.receivedBytes })
                }.sortedByDescending { it.sentBytes + it.receivedBytes }
            val mediaTypes = files.groupBy { it.fileType?.javaClass?.simpleName ?: "FileTypeUnknown" }
                .map { (type, rows) ->
                    TelegramNetworkUsageByMedia(type, rows.sumOf { it.sentBytes }, rows.sumOf { it.receivedBytes })
                }.sortedByDescending { it.sentBytes + it.receivedBytes }
            val usage = TelegramNetworkUsage(
                files.sumOf { it.sentBytes },
                files.sumOf { it.receivedBytes },
                calls.sumOf { it.sentBytes },
                calls.sumOf { it.receivedBytes },
                result.sinceDate,
                networks,
                mediaTypes
            )
            mainHandler.post { callback(usage) }
        }
    }

    /** Reset statistik rangkaian TDLib selepas pengesahan pengguna. */
    fun resetNetworkUsage(callback: (Boolean) -> Unit) {
        val tdClient = client
        val mainHandler = android.os.Handler(android.os.Looper.getMainLooper())
        if (tdClient == null) {
            mainHandler.post { callback(false) }
            return
        }
        tdClient.send(TdApi.ResetNetworkStatistics()) { result ->
            mainHandler.post { callback(result is TdApi.Ok) }
        }
    }

    /** Padam cache media TDLib mengikut kategori tanpa menyentuh mesej atau pangkalan data. */
    fun clearStorageCategory(type: String, callback: (Boolean) -> Unit) {
        val tdClient = client
        val mainHandler = android.os.Handler(android.os.Looper.getMainLooper())
        if (tdClient == null) {
            mainHandler.post { callback(false) }
            return
        }
        val fileType: TdApi.FileType = when (type) {
            "FileTypePhoto" -> TdApi.FileTypePhoto()
            "FileTypeVideo" -> TdApi.FileTypeVideo()
            "FileTypeDocument" -> TdApi.FileTypeDocument()
            "FileTypeAudio" -> TdApi.FileTypeAudio()
            "FileTypeVoiceNote" -> TdApi.FileTypeVoiceNote()
            "FileTypeVideoNote" -> TdApi.FileTypeVideoNote()
            "FileTypeAnimation" -> TdApi.FileTypeAnimation()
            "FileTypeProfilePhoto" -> TdApi.FileTypeProfilePhoto()
            "FileTypeWallpaper" -> TdApi.FileTypeWallpaper()
            "FileTypeSticker" -> TdApi.FileTypeSticker()
            else -> {
                mainHandler.post { callback(false) }
                return
            }
        }
        val request = TdApi.OptimizeStorage().apply {
            size = 0L
            ttl = 0
            count = 0
            immunityDelay = 0
            fileTypes = arrayOf(fileType)
            returnDeletedFileStatistics = true
            chatLimit = 0
        }
        tdClient.send(request) { result ->
            val success = result is TdApi.StorageStatistics
            if (!success) android.util.Log.e("NTCHAT_STORAGE", "OptimizeStorage gagal untuk $type: $result")
            mainHandler.post { callback(success) }
        }
    }

    /** Selaraskan suis Data & Storage dengan auto-download asli TDLib. */
    fun syncAutoDownloadSettings() {
        val context = appContext
        val tdClient = client
        if (context == null || tdClient == null) {
            android.util.Log.e("NTCHAT_DOWNLOAD", "Sync dibatalkan: context=${context != null}, client=${tdClient != null}, auth=${authStepState.value}")
            return
        }
        val prefs = context.getSharedPreferences("ntchat_data_storage", Context.MODE_PRIVATE)
        fun settings(profile: String, wifi: Boolean): TdApi.AutoDownloadSettings {
            if (isPowerSavingActive(context)) {
                return TdApi.AutoDownloadSettings(false, 0, 0L, 0L, 0, false, false, false, false)
            }
            val photoEnabled = prefs.getBoolean("auto_photo_$profile", profile != "roaming")
            val videoEnabled = prefs.getBoolean("auto_video_$profile", wifi)
            val fileEnabled = prefs.getBoolean("auto_file_$profile", false)
            val photoLimit = if (!photoEnabled) 0 else prefs.getInt("limit_photo_${profile}_mb", if (wifi) 20 else 5).coerceIn(0, 2047) * 1024 * 1024
            val videoLimit = if (!videoEnabled) 0L else prefs.getInt("limit_video_${profile}_mb", if (wifi) 50 else 15).coerceIn(0, 2047).toLong() * 1024L * 1024L
            val fileLimit = if (!fileEnabled) 0L else prefs.getInt("limit_file_${profile}_mb", if (wifi) 25 else 8).coerceIn(0, 2047).toLong() * 1024L * 1024L
            val enabled = photoLimit > 0 || videoLimit > 0L || fileLimit > 0L
            return TdApi.AutoDownloadSettings(enabled, photoLimit, videoLimit, fileLimit, 0, false, false, false, false)
        }
        val wifiSettings = settings("wifi", true)
        val mobileSettings = settings("mobile", false)
        val roamingSettings = settings("roaming", false)
        android.util.Log.i("NTCHAT_DOWNLOAD", "Mula sync auth=${authStepState.value}; WiFi=$wifiSettings; Mobile=$mobileSettings; Roaming=$roamingSettings")
        fun setAndRead(network: TdApi.NetworkType, label: String, value: TdApi.AutoDownloadSettings) {
            tdClient.send(TdApi.SetAutoDownloadSettings(value, network)) { result ->
                if (result is TdApi.Error) {
                    android.util.Log.e("NTCHAT_DOWNLOAD", "SetAutoDownloadSettings $label ERROR ${result.code}: ${result.message}")
                } else {
                    android.util.Log.i("NTCHAT_DOWNLOAD", "SetAutoDownloadSettings $label OK: $result")
                }
            }
        }
        setAndRead(TdApi.NetworkTypeWiFi(), "WiFi", wifiSettings)
        setAndRead(TdApi.NetworkTypeMobile(), "Mobile", mobileSettings)
        setAndRead(TdApi.NetworkTypeMobileRoaming(), "Roaming", roamingSettings)
    }

    /** Semak tetapan jimat kuasa manual dan automatik berdasarkan paras bateri. */
    private fun isPowerSavingActive(context: Context): Boolean {
        val prefs = context.getSharedPreferences("ntchat_power_saving", Context.MODE_PRIVATE)
        if (prefs.getBoolean("enabled", false)) return true
        if (!prefs.getBoolean("auto", true)) return false
        val powerManager = context.getSystemService(Context.POWER_SERVICE) as? android.os.PowerManager
        if (powerManager?.isPowerSaveMode == true) return true
        val battery = context.registerReceiver(null, android.content.IntentFilter(android.content.Intent.ACTION_BATTERY_CHANGED))
        val level = battery?.getIntExtra(android.os.BatteryManager.EXTRA_LEVEL, -1) ?: -1
        val scale = battery?.getIntExtra(android.os.BatteryManager.EXTRA_SCALE, 100) ?: 100
        if (level < 0 || scale <= 0) return false
        val percent = level * 100 / scale
        return percent <= prefs.getInt("threshold", 20)
    }

    /** Fallback auto-download untuk mesej masuk; ikut suis Data & Storage dan jimat kuasa. */
    private fun autoDownloadIncomingMedia(message: TdApi.Message) {
        val context = appContext ?: return
        if (isPowerSavingActive(context)) {
            android.util.Log.i("NTCHAT_DOWNLOAD", "Auto-download skip: power saving active")
            return
        }
        val file = mediaFileFor(message) ?: return
        val local = file.local ?: return
        if (local.isDownloadingCompleted || local.isDownloadingActive) return

        val connectivity = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager ?: return
        val network = connectivity.activeNetwork ?: return
        val capabilities = connectivity.getNetworkCapabilities(network) ?: return
        val wifi = capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)
        val roaming = !wifi &&
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) &&
            !capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_ROAMING)
        val profile = if (wifi) "wifi" else if (roaming) "roaming" else "mobile"
        val prefs = context.getSharedPreferences("ntchat_data_storage", Context.MODE_PRIVATE)
        val content = message.content
        val enabled: Boolean
        val limit: Long
        when (content) {
            is TdApi.MessagePhoto -> {
                enabled = prefs.getBoolean("auto_photo_$profile", true)
                limit = prefs.getInt("limit_photo_${profile}_mb", if (wifi) 20 else 5).coerceIn(0, 2047).toLong() * 1024L * 1024L
            }
            is TdApi.MessageVideo -> {
                enabled = prefs.getBoolean("auto_video_$profile", wifi)
                limit = prefs.getInt("limit_video_${profile}_mb", if (wifi) 50 else 15).coerceIn(0, 2047).toLong() * 1024L * 1024L
            }
            is TdApi.MessageDocument, is TdApi.MessageAnimation -> {
                enabled = prefs.getBoolean("auto_file_$profile", false)
                limit = prefs.getInt("limit_file_${profile}_mb", if (wifi) 25 else 8).coerceIn(0, 2047).toLong() * 1024L * 1024L
            }
            else -> return
        }
        if (!enabled || file.size <= 0L || file.size > limit) {
            android.util.Log.i("NTCHAT_DOWNLOAD", "Auto-download skip fileId=${file.id} profile=$profile enabled=$enabled size=${file.size} limit=$limit")
            return
        }
        android.util.Log.i("NTCHAT_DOWNLOAD", "Auto-download start chat=${message.chatId} message=${message.id} fileId=${file.id} profile=$profile size=${file.size} limit=$limit")
        client?.send(TdApi.DownloadFile(file.id, 20, 0L, 0L, false)) { result ->
            if (result is TdApi.Error) {
                android.util.Log.e("NTCHAT_DOWNLOAD", "Auto-download ERROR fileId=${file.id}: ${result.code} ${result.message}")
            } else {
                android.util.Log.i("NTCHAT_DOWNLOAD", "Auto-download request OK fileId=${file.id}: $result")
            }
        }
    }

    private fun mediaThumbnailFileFor(message: TdApi.Message): TdApi.File? {
        return when (val content = message.content) {
            is TdApi.MessagePhoto -> content.photo?.sizes
                ?.filter { it.width > 0 && it.height > 0 }
                ?.minByOrNull { it.width.toLong() * it.height.toLong() }?.photo
            is TdApi.MessageVideo -> content.video?.thumbnail?.file
            is TdApi.MessageDocument -> content.document?.thumbnail?.file
            else -> null
        }
    }

    private fun requestMediaThumbnail(message: TdApi.Message) {
        val file = mediaThumbnailFileFor(message) ?: return
        val local = file.local
        if (local != null && local.isDownloadingCompleted && local.path.isNotBlank()) {
            mediaThumbnailPaths[file.id] = local.path
            return
        }
        if (!pendingThumbnailDownloads.add(file.id)) return
        client?.send(TdApi.DownloadFile(file.id, 1, 0L, 0L, false)) { result ->
            if (result is TdApi.Error) {
                pendingThumbnailDownloads.remove(file.id)
                android.util.Log.w("NTCHAT_THUMB", "Thumbnail gagal fileId=${file.id}: ${result.message}")
            } else if (result is TdApi.File && result.local != null &&
                result.local.isDownloadingCompleted && result.local.path.isNotBlank()) {
                mediaThumbnailPaths[result.id] = result.local.path
                pendingThumbnailDownloads.remove(result.id)
                publishChats()
                if (messages[message.id] != null) publishMessages()
                val current = searchResultsState.value
                if (current.any { it.id == message.id }) {
                    searchResultsState.value = current.map { row ->
                        if (row.id == message.id) row.copy(mediaThumbnailPath = result.local.path) else row
                    }
                }
            }
        }
    }

    private fun mediaFileFor(message: TdApi.Message): TdApi.File? {
        return when (val content = message.content) {
            is TdApi.MessagePhoto -> content.photo?.sizes?.maxByOrNull { it.width.toLong() * it.height.toLong() }?.photo
            is TdApi.MessageVideo -> content.video?.video
            is TdApi.MessageDocument -> content.document?.document
            is TdApi.MessageAnimation -> content.animation?.animation
            is TdApi.MessageVoiceNote -> content.voiceNote?.voice
            is TdApi.MessageAudio -> content.audio?.audio
            is TdApi.MessageVideoNote -> content.videoNote?.video
            is TdApi.MessageSticker -> content.sticker?.sticker
            else -> null
        }
    }

    private fun isMediaMessage(message: TdApi.Message): Boolean {
        return message.content is TdApi.MessagePhoto ||
            message.content is TdApi.MessageVideo ||
            message.content is TdApi.MessageVoiceNote
    }

    private fun rememberLocalOutgoing(message: TdApi.Message) {
        val byId = localOutgoingMedia.getOrPut(message.chatId) { ConcurrentHashMap() }
        byId[message.id] = message
    }

    private fun removeLocalOutgoing(chatId: Long, messageId: Long) {
        localOutgoingMedia[chatId]?.remove(messageId)
    }

    private fun startBackgroundUpload() {
        appContext?.let { BackgroundUploadService.start(it) }
    }

    private fun finishBackgroundUpload(messageId: Long, updateIsTerminal: Boolean = false) {
        if (updateIsTerminal) completedBackgroundUploads.add(messageId)
        pendingBackgroundUploads.remove(messageId)
        stopBackgroundUploadIfIdle()
    }

    private fun trackBackgroundUpload(message: TdApi.Message) {
        // Keep the foreground service alive until TDLib reports a terminal
        // UpdateMessageSendSucceeded or UpdateMessageSendFailed update.
        // The SendMessage callback can arrive before TDLib exposes Pending.
        if (completedBackgroundUploads.remove(message.id)) {
            stopBackgroundUploadIfIdle()
            return
        }
        pendingBackgroundUploads.add(message.id)
        rememberLocalOutgoing(message)
    }

    private fun stopBackgroundUploadIfIdle() {
        if (pendingBackgroundUploads.isEmpty()) {
            appContext?.let { BackgroundUploadService.stop(it) }
        }
    }

    private fun encodeVoiceWaveform(samples: List<Float>): ByteArray {
        if (samples.isEmpty()) return ByteArray(0)
        val output = ByteArray((samples.size * 5 + 7) / 8)
        samples.forEachIndexed { index, sample ->
            val value = (sample.coerceIn(0f, 1f) * 31f).toInt()
            val bitOffset = index * 5
            val byteIndex = bitOffset / 8
            val shift = bitOffset % 8
            output[byteIndex] = (output[byteIndex].toInt() or (value shl shift)).toByte()
            if (shift > 3 && byteIndex + 1 < output.size) {
                output[byteIndex + 1] = (output[byteIndex + 1].toInt() or (value ushr (8 - shift))).toByte()
            }
        }
        return output
    }

    fun loadInstalledStickers() {
        val activeClient = client ?: return
        stickersLoadingState.value = true
        activeClient.send(TdApi.GetInstalledStickerSets(TdApi.StickerTypeRegular())) { result ->
            if (result is TdApi.StickerSets) {
                val setIds = result.sets.orEmpty().map { it.id }
                if (setIds.isEmpty()) {
                    stickerRowsByFileId.clear()
                    stickerRowsState.value = emptyList()
                    stickersLoadingState.value = false
                } else {
                    val pending = java.util.concurrent.atomic.AtomicInteger(setIds.size)
                    setIds.forEach { setId ->
                        activeClient.send(TdApi.GetStickerSet(setId)) { setResult ->
                            if (setResult is TdApi.StickerSet) {
                                synchronized(stickerRowsByFileId) {
                                    setResult.stickers.orEmpty().forEach { sticker ->
                                        val file = sticker.sticker
                                        if (file != null && file.id > 0) {
                                            val old = stickerRowsByFileId[file.id]
                                            val stickerFormat = when (sticker.format?.javaClass?.simpleName.orEmpty()) {
                                                "StickerFormatWebm" -> "webm"
                                                "StickerFormatTgs" -> "tgs"
                                                else -> "static"
                                            }
                                            stickerRowsByFileId[file.id] = TelegramStickerRow(file.id, sticker.emoji.orEmpty(), sticker.width.coerceAtLeast(1), sticker.height.coerceAtLeast(1), setResult.title.orEmpty(), old?.path ?: file.local?.takeIf { it.isDownloadingCompleted }?.path, stickerFormat)
                                        }
                                    }
                                    stickerRowsState.value = stickerRowsByFileId.values.toList()
                                }
                            }
                            if (pending.decrementAndGet() == 0) {
                                stickersLoadingState.value = false
                                stickerRowsState.value.take(48).forEach { row ->
                                    if (row.path.isNullOrBlank()) activeClient.send(TdApi.DownloadFile(row.fileId, 2, 0L, 0L, false)) { }
                                }
                            }
                        }
                    }
                }
            } else {
                stickersLoadingState.value = false
                if (result is TdApi.Error) messageErrorState.value = "Gagal memuatkan sticker (" + result.code + "): " + result.message
            }
        }
    }

    fun loadFavoriteStickers() {
        val activeClient = client ?: return
        activeClient.send(TdApi.GetFavoriteStickers()) { result ->
            if (result is TdApi.Stickers) {
                val rows = result.stickers.orEmpty().mapNotNull { sticker ->
                    val file = sticker.sticker ?: return@mapNotNull null
                    if (file.id <= 0) return@mapNotNull null
                    val format = when (sticker.format?.javaClass?.simpleName.orEmpty()) {
                        "StickerFormatWebm" -> "webm"
                        "StickerFormatTgs" -> "tgs"
                        else -> "static"
                    }
                    TelegramStickerRow(
                        file.id, sticker.emoji.orEmpty(), sticker.width.coerceAtLeast(1),
                        sticker.height.coerceAtLeast(1), "⭐ Favorites",
                        file.local?.takeIf { it.isDownloadingCompleted }?.path, format
                    )
                }
                favoriteStickerRowsState.value = rows
                rows.filter { it.path.isNullOrBlank() }.forEach { downloadSticker(it) }
            } else if (result is TdApi.Error) {
                messageErrorState.value = "Gagal memuatkan sticker kegemaran (" + result.code + "): " + result.message
            }
        }
    }

    fun toggleFavoriteSticker(sticker: TelegramStickerRow) {
        val activeClient = client ?: return
        val alreadyFavorite = favoriteStickerRowsState.value.any { it.fileId == sticker.fileId }
        val inputFile = TdApi.InputFileId(sticker.fileId)
        val request = if (alreadyFavorite) TdApi.RemoveFavoriteSticker(inputFile)
            else TdApi.AddFavoriteSticker(inputFile)
        activeClient.send(request) { result ->
            if (result is TdApi.Ok) {
                loadFavoriteStickers()
            } else if (result is TdApi.Error) {
                messageErrorState.value = "Gagal mengemas kini sticker kegemaran (" + result.code + "): " + result.message
            }
        }
    }

    fun loadTrendingStickerSets() {
        val activeClient = client ?: return
        trendingStickersLoadingState.value = true
        activeClient.send(TdApi.GetTrendingStickerSets(TdApi.StickerTypeRegular(), 0, 50)) { result ->
            if (result is TdApi.TrendingStickerSets) {
                trendingStickerSetsState.value = result.sets.orEmpty().map { set ->
                    val cover = set.covers.orEmpty().firstOrNull()
                    val format = cover?.format?.javaClass?.simpleName.orEmpty()
                    val animated = set.covers.orEmpty().any { sticker ->
                        val stickerFormat = sticker.format?.javaClass?.simpleName.orEmpty()
                        stickerFormat == "StickerFormatTgs" || stickerFormat == "StickerFormatWebm"
                    }
                    val coverFile = cover?.sticker
                    val coverPath = coverFile?.local?.takeIf { it.isDownloadingCompleted && it.path.isNotBlank() }?.path
                    if (coverFile != null && coverPath == null) activeClient.send(TdApi.DownloadFile(coverFile.id, 2, 0L, 0L, false)) { }
                    TelegramStickerSetBrowseRow(
                        set.id, set.title.orEmpty(), set.size, animated, set.isInstalled,
                        coverFile?.id, coverPath,
                        if (format == "StickerFormatTgs") "tgs" else if (format == "StickerFormatWebm") "webm" else "static"
                    )
                }.sortedByDescending { it.animated }
            } else if (result is TdApi.Error) {
                messageErrorState.value = "Gagal memuatkan sticker popular (" + result.code + "): " + result.message
            }
            trendingStickersLoadingState.value = false
        }
    }

    fun installStickerSet(setId: Long) {
        val activeClient = client ?: return
        activeClient.send(TdApi.ChangeStickerSet(setId, true, false)) { result ->
            if (result is TdApi.Ok) {
                loadInstalledStickers()
                loadTrendingStickerSets()
            } else if (result is TdApi.Error) {
                messageErrorState.value = "Gagal memasang sticker (" + result.code + "): " + result.message
            }
        }
    }
    fun downloadSticker(sticker: TelegramStickerRow) {
        if (!sticker.path.isNullOrBlank()) return
        client?.send(TdApi.DownloadFile(sticker.fileId, 2, 0L, 0L, false)) { result ->
            if (result is TdApi.Error) {
                messageErrorState.value = "Sticker gagal dimuat turun (" + result.code + "): " + result.message
            }
        }
    }

    fun sendSticker(sticker: TelegramStickerRow) {
        val chatId = activeChatIdState.value ?: return
        messageErrorState.value = ""
        val inputSticker = TdApi.InputSticker(TdApi.InputFileId(sticker.fileId), null, sticker.width, sticker.height)
        val content = TdApi.InputMessageSticker(inputSticker, sticker.emoji)
        client?.send(TdApi.SendMessage(chatId, null, null, null, null, content)) { result ->
            when (result) {
                is TdApi.Error -> messageErrorState.value = "Sticker gagal dihantar (" + result.code + "): " + result.message
                is TdApi.Message -> { messages[result.id] = result; publishMessages() }
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }

    fun sendVoice(path: String, durationSeconds: Int, waveform: List<Float> = emptyList()) {
        val chatId = activeChatIdState.value ?: return
        messageErrorState.value = ""
        val audioFile = File(path)
        if (!audioFile.isFile || audioFile.length() <= 0L) {
            messageErrorState.value = "Fail rakaman tidak sah atau kosong."
            return
        }
        val voice = TdApi.InputVoiceNote(TdApi.InputFileLocal(audioFile.absolutePath), durationSeconds.coerceAtLeast(1), encodeVoiceWaveform(waveform))
        val content = TdApi.InputMessageVoiceNote(voice, null, null)
        client?.send(TdApi.SendChatAction(chatId, null, null, TdApi.ChatActionUploadingVoiceNote(0))) { }
        startBackgroundUpload()
        client?.send(TdApi.SendMessage(chatId, null, null, null, null, content)) { result ->
            if (result is TdApi.Error) {
                messageErrorState.value = "Voice message gagal dihantar (${result.code}): ${result.message}"
                stopBackgroundUploadIfIdle()
            } else if (result is TdApi.Message) {
                trackBackgroundUpload(result)
                messages[result.id] = result
                publishMessages()
            }
        } ?: run {
            messageErrorState.value = "TDLib belum bersedia."
            stopBackgroundUploadIfIdle()
        }
    }

    fun sendDocument(path: String, fileName: String) {
        val chatId = activeChatIdState.value ?: return
        val source = File(path)
        if (!source.isFile || source.length() <= 0L) {
            messageErrorState.value = "Fail dokumen tidak sah atau kosong."
            return
        }
        messageErrorState.value = ""
        val inputDocument = TdApi.InputDocument(
            TdApi.InputFileLocal(source.absolutePath),
            null,
            false
        )
        val content = TdApi.InputMessageDocument(
            inputDocument,
            TdApi.FormattedText("", emptyArray())
        )
        client?.send(TdApi.SendChatAction(chatId, null, null, TdApi.ChatActionUploadingDocument(0))) { }
        startBackgroundUpload()
        client?.send(TdApi.SendMessage(chatId, null, null, null, null, content)) { result ->
            when (result) {
                is TdApi.Error -> {
                    messageErrorState.value = "Dokumen gagal dihantar (${result.code}): ${result.message}"
                    stopBackgroundUploadIfIdle()
                }
                is TdApi.Message -> {
                    trackBackgroundUpload(result)
                    messages[result.id] = result
                    publishMessages()
                }
            }
        } ?: run {
            messageErrorState.value = "TDLib belum bersedia."
            stopBackgroundUploadIfIdle()
        }
    }

    fun sendMedia(path: String, isVideo: Boolean) {
        val chatId = activeChatIdState.value ?: return
        messageErrorState.value = ""
        val inputFile = TdApi.InputFileLocal(path)
        val content: TdApi.InputMessageContent = if (isVideo) {
            TdApi.InputMessageVideo(
                TdApi.InputVideo(inputFile, null, null, 0, IntArray(0), 0, 0, 0, true),
                null, false, null, false
            )
        } else {
            TdApi.InputMessagePhoto(
                TdApi.InputPhoto(inputFile, null, null, IntArray(0), 0, 0),
                null, false, null, false
            )
        }
        client?.send(
            TdApi.SendChatAction(
                chatId, null, null,
                if (isVideo) TdApi.ChatActionUploadingVideo(0) else TdApi.ChatActionUploadingPhoto(0)
            )
        ) { }
        startBackgroundUpload()
        client?.send(TdApi.SendMessage(chatId, null, null, null, null, content)) { result ->
            if (result is TdApi.Error) {
                messageErrorState.value = "Media gagal dihantar (${result.code}): ${result.message}"
                stopBackgroundUploadIfIdle()
            } else if (result is TdApi.Message) {
                trackBackgroundUpload(result)
                messages[result.id] = result
                publishMessages()
            }
        } ?: run {
            messageErrorState.value = "TDLib belum bersedia."
            stopBackgroundUploadIfIdle()
        }
    }

    fun sendMediaAlbum(media: List<Pair<String, Boolean>>) {
        val chatId = activeChatIdState.value ?: return
        val validMedia = media.filter { (path, _) -> File(path).isFile && File(path).length() > 0L }
        if (validMedia.size < 2) {
            validMedia.firstOrNull()?.let { sendMedia(it.first, it.second) }
            return
        }
        messageErrorState.value = ""
        startBackgroundUpload()
        client?.send(TdApi.SendChatAction(chatId, null, null, TdApi.ChatActionUploadingPhoto(0))) { }
        validMedia.chunked(10).forEach { batch ->
            if (batch.size == 1) {
                val (path, isVideo) = batch.first()
                val inputFile = TdApi.InputFileLocal(path)
                val content: TdApi.InputMessageContent = if (isVideo) {
                    TdApi.InputMessageVideo(TdApi.InputVideo(inputFile, null, null, 0, IntArray(0), 0, 0, 0, true), null, false, null, false)
                } else {
                    TdApi.InputMessagePhoto(TdApi.InputPhoto(inputFile, null, null, IntArray(0), 0, 0), null, false, null, false)
                }
                client?.send(TdApi.SendMessage(chatId, null, null, null, null, content)) { result ->
                    if (result is TdApi.Message) {
                        trackBackgroundUpload(result)
                        messages[result.id] = result
                        publishMessages()
                    } else if (result is TdApi.Error) {
                        messageErrorState.value = "Media gagal dihantar (${result.code}): ${result.message}"
                        stopBackgroundUploadIfIdle()
                    }
                }
            } else {
                val contents = batch.map { (path, isVideo) ->
                    val inputFile = TdApi.InputFileLocal(path)
                    if (isVideo) {
                        TdApi.InputMessageVideo(TdApi.InputVideo(inputFile, null, null, 0, IntArray(0), 0, 0, 0, true), null, false, null, false)
                    } else {
                        TdApi.InputMessagePhoto(TdApi.InputPhoto(inputFile, null, null, IntArray(0), 0, 0), null, false, null, false)
                    }
                }.toTypedArray()
                client?.send(TdApi.SendMessageAlbum(chatId, null, null, null, contents)) { result ->
                    when (result) {
                        is TdApi.Messages -> {
                            result.messages.filterNotNull().forEach { sent ->
                                trackBackgroundUpload(sent)
                                messages[sent.id] = sent
                            }
                            publishMessages()
                        }
                        is TdApi.Error -> {
                            messageErrorState.value = "Album media gagal dihantar (${result.code}): ${result.message}"
                            stopBackgroundUploadIfIdle()
                        }
                    }
                }
            }
        }
        if (client == null) {
            messageErrorState.value = "TDLib belum bersedia."
            stopBackgroundUploadIfIdle()
        }
    }

    fun forwardMessage(fromChatId: Long, messageId: Long, toChatId: Long) {
        messageErrorState.value = ""
        val request = TdApi.ForwardMessages(toChatId, null, fromChatId, longArrayOf(messageId), null, false, false)
        client?.send(request) { result ->
            when (result) {
                is TdApi.Error -> messageErrorState.value = "Forward gagal (" + result.code + "): " + result.message
                is TdApi.Messages -> {
                    if (toChatId == activeChatIdState.value) {
                        result.messages.filterNotNull().forEach { messages[it.id] = it }
                        publishMessages()
                    }
                }
            }
        } ?: run { messageErrorState.value = "TDLib belum bersedia." }
    }
    private fun publishMessages() {
        messagesState.value = messages.values
            .filterNot { message ->
                val text = (message.content as? TdApi.MessageText)?.text?.text
                text != null && text.isBlank()
            }
            .sortedWith(compareBy<TdApi.Message> { it.date }.thenBy { it.id })
            .map { message ->
                requestMediaThumbnail(message)
                val thumbnailFile = mediaThumbnailFileFor(message)
                TelegramMessageRow(
                    id = message.id,
                    chatId = message.chatId,
                    senderBotUserId = (message.senderId as? TdApi.MessageSenderUser)?.userId,
                    text = messageBody(message),
                    outgoing = message.isOutgoing,
                    date = message.date,
                    replyToMessageId = (message.replyTo as? TdApi.MessageReplyToMessage)?.messageId,
                    replyPreview = (message.replyTo as? TdApi.MessageReplyToMessage)?.let { reply ->
                        messages[reply.messageId]?.let { messageBody(it) } ?: "Mesej"
                    },
                    isText = message.content is TdApi.MessageText,
                    mediaType = when (message.content) {
                        is TdApi.MessagePhoto -> "photo"
                        is TdApi.MessageVideo -> "video"
                        is TdApi.MessageVoiceNote -> "voice"
                        is TdApi.MessageCall -> "call"
                        is TdApi.MessageDocument -> "document"
                        is TdApi.MessageAnimation -> "animation"
                        is TdApi.MessageAudio -> "audio"
                        is TdApi.MessageVideoNote -> "video_note"
                        is TdApi.MessageSticker -> "sticker"
                        is TdApi.MessageLocation -> "location"
                        is TdApi.MessageLiveLocation -> "live_location"
                        is TdApi.MessageVenue -> "venue"
                        is TdApi.MessageContact -> "contact"
                        is TdApi.MessagePoll -> "poll"
                        is TdApi.MessageDice -> "dice"
                        is TdApi.MessageChatAddMembers,
                        is TdApi.MessageChatDeleteMember,
                        is TdApi.MessageBasicGroupChatCreate,
                        is TdApi.MessageSupergroupChatCreate,
                        is TdApi.MessageChatChangeTitle,
                        is TdApi.MessageChatChangePhoto,
                        is TdApi.MessageChatDeletePhoto,
                        is TdApi.MessagePinMessage,
                        is TdApi.MessageChatJoinByLink,
                        is TdApi.MessageChatJoinByRequest,
                        is TdApi.MessageChatOwnerLeft,
                        is TdApi.MessageChatOwnerChanged,
                        is TdApi.MessageChatHasProtectedContentToggled,
                        is TdApi.MessageChatHasProtectedContentDisableRequested,
                        is TdApi.MessageChatJoinFromCommunity,
                        is TdApi.MessageChatAddedToCommunity,
                        is TdApi.MessageChatRemovedFromCommunity,
                        is TdApi.MessageChatUpgradeTo,
                        is TdApi.MessageChatUpgradeFrom,
                        is TdApi.MessageScreenshotTaken,
                        is TdApi.MessageChatSetBackground,
                        is TdApi.MessageChatSetTheme,
                        is TdApi.MessageChatSetMessageAutoDeleteTime,
                        is TdApi.MessageChatBoost,
                        is TdApi.MessageForumTopicCreated,
                        is TdApi.MessageForumTopicEdited,
                        is TdApi.MessageForumTopicIsClosedToggled,
                        is TdApi.MessageForumTopicIsHiddenToggled,
                        is TdApi.MessageVideoChatScheduled,
                        is TdApi.MessageVideoChatStarted,
                        is TdApi.MessageVideoChatEnded,
                        is TdApi.MessageInviteVideoChatParticipants,
                        is TdApi.MessageContactRegistered,
                        is TdApi.MessageCustomServiceAction -> "service"
                        else -> null
                    },
                    mediaAlbumId = message.mediaAlbumId,
                    mediaFileId = mediaFileFor(message)?.id,
                    mediaPath = mediaFileFor(message)?.let { mediaPaths[it.id] ?: it.local?.takeIf { local -> local.isDownloadingCompleted }?.path?.takeIf { path -> path.isNotBlank() } },
                    mediaThumbnailPath = thumbnailFile?.let { mediaThumbnailPaths[it.id] ?: it.local?.takeIf { local -> local.isDownloadingCompleted }?.path?.takeIf { path -> path.isNotBlank() } },
                    mediaFileName = (message.content as? TdApi.MessageDocument)?.document?.fileName
                        ?: (message.content as? TdApi.MessageAnimation)?.animation?.fileName,
                    stickerFormat = when ((message.content as? TdApi.MessageSticker)?.sticker?.format?.javaClass?.simpleName) {
                        "StickerFormatWebm" -> "webm"
                        "StickerFormatTgs" -> "tgs"
                        else -> "static"
                    },
                    locationLatitude = when (val content = message.content) {
                        is TdApi.MessageLocation -> content.location.latitude
                        is TdApi.MessageLiveLocation -> content.location.location.latitude
                        is TdApi.MessageVenue -> content.venue.location.latitude
                        else -> null
                    },
                    locationLongitude = when (val content = message.content) {
                        is TdApi.MessageLocation -> content.location.longitude
                        is TdApi.MessageLiveLocation -> content.location.location.longitude
                        is TdApi.MessageVenue -> content.venue.location.longitude
                        else -> null
                    },
                    locationTitle = (message.content as? TdApi.MessageVenue)?.venue?.title.orEmpty(),
                    locationAddress = (message.content as? TdApi.MessageVenue)?.venue?.address.orEmpty(),
                    contactName = (message.content as? TdApi.MessageContact)?.contact?.let { contact ->
                        listOf(contact.firstName, contact.lastName).filter { it.isNotBlank() }.joinToString(" ")
                    }.orEmpty(),
                    contactPhone = (message.content as? TdApi.MessageContact)?.contact?.phoneNumber.orEmpty(),
                    pollOptions = (message.content as? TdApi.MessagePoll)?.poll?.options
                        ?.map { option ->
                            TelegramPollOptionRow(
                                text = option.text.text,
                                voterCount = option.voterCount,
                                votePercentage = option.votePercentage,
                                isChosen = option.isChosen,
                                isCorrect = ((message.content as? TdApi.MessagePoll)?.poll?.type as? TdApi.PollTypeQuiz)
                                    ?.correctOptionIds?.contains((message.content as? TdApi.MessagePoll)?.poll?.options?.indexOf(option) ?: -1) == true
                            )
                        } ?: emptyList(),
                    pollIsQuiz = ((message.content as? TdApi.MessagePoll)?.poll?.type is TdApi.PollTypeQuiz),
                    pollExplanation = (((message.content as? TdApi.MessagePoll)?.poll?.type as? TdApi.PollTypeQuiz)?.explanation?.text).orEmpty(),
                    pollTotalVoters = (message.content as? TdApi.MessagePoll)?.poll?.totalVoterCount ?: 0,
                    pollIsClosed = (message.content as? TdApi.MessagePoll)?.poll?.isClosed ?: false,
                    pollIsAnonymous = (message.content as? TdApi.MessagePoll)?.poll?.isAnonymous ?: true,
                    pollCanGetVoters = (message.content as? TdApi.MessagePoll)?.poll?.canGetVoters ?: false,
                    pollAllowsMultipleAnswers = (message.content as? TdApi.MessagePoll)?.poll?.allowsMultipleAnswers ?: false,
                    linkPreviewTitle = (message.content as? TdApi.MessageText)?.linkPreview?.title.orEmpty(),
                    linkPreviewSite = (message.content as? TdApi.MessageText)?.linkPreview?.siteName.orEmpty(),
                    linkPreviewDescription = (message.content as? TdApi.MessageText)?.linkPreview?.description?.text.orEmpty(),
                    linkPreviewUrl = (message.content as? TdApi.MessageText)?.linkPreview?.displayUrl.orEmpty(),
                    botButtonRows = when (val markup = message.replyMarkup) {
                        is TdApi.ReplyMarkupShowKeyboard -> markup.rows?.map { row ->
                            row.mapNotNull { button ->
                                when (val type = button.type) {
                                    is TdApi.KeyboardButtonTypeText -> TelegramBotButton(button.text, "text")
                                    is TdApi.KeyboardButtonTypeRequestPhoneNumber -> TelegramBotButton(button.text, "request_phone")
                                    is TdApi.KeyboardButtonTypeRequestLocation -> TelegramBotButton(button.text, "request_location")
                                    is TdApi.KeyboardButtonTypeRequestPoll -> TelegramBotButton(button.text, "request_poll", "${type.forceRegular},${type.forceQuiz}")
                                    is TdApi.KeyboardButtonTypeRequestUsers -> TelegramBotButton(button.text, "request_users", "${type.id},${type.maxQuantity}")
                                    is TdApi.KeyboardButtonTypeRequestChat -> TelegramBotButton(button.text, "request_chat", "${type.id},${type.chatIsChannel}")
                                    else -> null
                                }
                            }
                        } ?: emptyList()
                        is TdApi.ReplyMarkupInlineKeyboard -> markup.rows?.map { row ->
                            row.mapNotNull { button ->
                                when (val type = button.type) {
                                    is TdApi.InlineKeyboardButtonTypeCallback -> TelegramBotButton(button.text, "callback", android.util.Base64.encodeToString(type.data ?: byteArrayOf(), android.util.Base64.NO_WRAP))
                                    is TdApi.InlineKeyboardButtonTypeCallbackWithPassword -> TelegramBotButton(button.text, "callback_password", android.util.Base64.encodeToString(type.data ?: byteArrayOf(), android.util.Base64.NO_WRAP))
                                    is TdApi.InlineKeyboardButtonTypeUrl -> TelegramBotButton(button.text, "url", type.url)
                                    is TdApi.InlineKeyboardButtonTypeCopyText -> TelegramBotButton(button.text, "copy", type.text)
                                    is TdApi.InlineKeyboardButtonTypeLoginUrl -> TelegramBotButton(button.text, "login_url", type.id.toString())
                                    is TdApi.InlineKeyboardButtonTypeSwitchInline -> TelegramBotButton(button.text, "switch_inline", type.query)
                                    is TdApi.InlineKeyboardButtonTypeWebApp -> TelegramBotButton(button.text, "web_app", type.url)
                                    else -> null
                                }
                            }
                        } ?: emptyList()
                        else -> emptyList()
                    },
                    waveform = (message.content as? TdApi.MessageVoiceNote)?.voiceNote?.waveform?.let { decodeVoiceWaveform(it) } ?: emptyList(),
                    sendingStatus = when (val state = message.sendingState) {
                        is TdApi.MessageSendingStatePending -> "Menghantar ke Telegram..."
                        is TdApi.MessageSendingStateFailed -> "Gagal: " + state.error.message
                        else -> null
                    },
                    reactions = message.interactionInfo?.reactions?.reactions
                        ?.filterIsInstance<TdApi.MessageReaction>()
                        ?.mapNotNull { reaction ->
                            val emoji = (reaction.type as? TdApi.ReactionTypeEmoji)?.emoji
                            if (emoji.isNullOrBlank()) null else TelegramReactionRow(emoji, reaction.totalCount, reaction.isChosen)
                        } ?: emptyList(),
                    isRead = message.isOutgoing &&
                        message.id <= (chats[message.chatId]?.lastReadOutboxMessageId ?: 0L),
                    isPinned = message.isPinned,
                    isServiceMessage = message.content is TdApi.MessageChatAddMembers ||
                        message.content is TdApi.MessageChatDeleteMember ||
                        message.content is TdApi.MessageBasicGroupChatCreate ||
                        message.content is TdApi.MessageSupergroupChatCreate ||
                        message.content is TdApi.MessageChatChangeTitle ||
                        message.content is TdApi.MessageChatChangePhoto ||
                        message.content is TdApi.MessageChatDeletePhoto ||
                        message.content is TdApi.MessagePinMessage ||
                        message.content is TdApi.MessageChatJoinByLink ||
                        message.content is TdApi.MessageChatJoinByRequest ||
                        message.content is TdApi.MessageChatOwnerLeft ||
                        message.content is TdApi.MessageChatOwnerChanged ||
                        message.content is TdApi.MessageChatHasProtectedContentToggled ||
                        message.content is TdApi.MessageChatHasProtectedContentDisableRequested ||
                        message.content is TdApi.MessageChatJoinFromCommunity ||
                        message.content is TdApi.MessageChatAddedToCommunity ||
                        message.content is TdApi.MessageChatRemovedFromCommunity ||
                        message.content is TdApi.MessageChatUpgradeTo ||
                        message.content is TdApi.MessageChatUpgradeFrom ||
                        message.content is TdApi.MessageScreenshotTaken ||
                        message.content is TdApi.MessageChatSetBackground ||
                        message.content is TdApi.MessageChatSetTheme ||
                        message.content is TdApi.MessageChatSetMessageAutoDeleteTime ||
                        message.content is TdApi.MessageChatBoost ||
                        message.content is TdApi.MessageForumTopicCreated ||
                        message.content is TdApi.MessageForumTopicEdited ||
                        message.content is TdApi.MessageForumTopicIsClosedToggled ||
                        message.content is TdApi.MessageForumTopicIsHiddenToggled ||
                        message.content is TdApi.MessageVideoChatScheduled ||
                        message.content is TdApi.MessageVideoChatStarted ||
                        message.content is TdApi.MessageVideoChatEnded ||
                        message.content is TdApi.MessageInviteVideoChatParticipants ||
                        message.content is TdApi.MessageContactRegistered ||
                        message.content is TdApi.MessageCustomServiceAction
                )
            }
    }

    private fun decodeVoiceWaveform(data: ByteArray): List<Float> {
        if (data.isEmpty()) return emptyList()
        val samples = ArrayList<Float>(data.size * 8 / 5)
        val sampleCount = data.size * 8 / 5
        for (index in 0 until sampleCount) {
            val bitOffset = index * 5
            val byteIndex = bitOffset / 8
            val shift = bitOffset % 8
            var value = (data[byteIndex].toInt() and 0xFF) ushr shift
            if (shift > 3 && byteIndex + 1 < data.size) {
                value = value or ((data[byteIndex + 1].toInt() and 0xFF) shl (8 - shift))
            }
            samples.add((value and 0x1F) / 31f)
        }
        return samples
    }

    private fun serviceText(malay: String, english: String): String =
        if (appContext?.getSharedPreferences("ntchat_language", Context.MODE_PRIVATE)?.getString("language", "ms") == "en") english else malay

    private fun messageBody(message: TdApi.Message): String {
        return when (val content = message.content) {
            is TdApi.MessageText -> content.text.text
            is TdApi.MessagePhoto -> content.caption.text.ifBlank { "Foto" }
            is TdApi.MessageVideo -> content.caption.text.ifBlank { "Video" }
            is TdApi.MessageDocument -> content.caption.text.ifBlank { content.document.fileName.ifBlank { "📎 Fail" } }
            is TdApi.MessageSticker -> "Pelekat"
            is TdApi.MessageAnimation -> content.caption.text.ifBlank { "GIF" }
            is TdApi.MessageAudio -> content.caption.text.ifBlank { "Audio" }
            is TdApi.MessageVoiceNote -> "Mesej suara"
            is TdApi.MessageCall -> { val reason = content.discardReason?.javaClass?.simpleName.orEmpty(); val label = if (message.isOutgoing) "Panggilan keluar" else if (reason.contains("Missed", true)) "Panggilan tidak dijawab" else if (reason.contains("Declined", true)) "Panggilan ditolak" else "Panggilan masuk"; if (content.duration > 0) "$label • ${content.duration / 60}:${(content.duration % 60).toString().padStart(2, '0')}" else label }
            is TdApi.MessageVideoNote -> "Video bulat"
            is TdApi.MessageLocation -> {
                val location = content.location
                serviceText("Lokasi: %.5f, %.5f".format(java.util.Locale.ROOT, location.latitude, location.longitude),
                    "Location: %.5f, %.5f".format(java.util.Locale.ROOT, location.latitude, location.longitude))
            }
            is TdApi.MessageLiveLocation -> {
                val location = content.location.location
                serviceText("Lokasi langsung: %.5f, %.5f".format(java.util.Locale.ROOT, location.latitude, location.longitude),
                    "Live location: %.5f, %.5f".format(java.util.Locale.ROOT, location.latitude, location.longitude))
            }
            is TdApi.MessageVenue -> serviceText("Tempat: ${content.venue.title}\n${content.venue.address}", "Place: ${content.venue.title}\n${content.venue.address}")
            is TdApi.MessageContact -> {
                val contact = content.contact
                val name = listOf(contact.firstName, contact.lastName).filter { it.isNotBlank() }.joinToString(" ")
                serviceText("Kenalan: $name\nTelefon: ${contact.phoneNumber}", "Contact: $name\nPhone: ${contact.phoneNumber}")
            }
            is TdApi.MessagePoll -> content.poll.question.text
            is TdApi.MessageDice -> "${content.emoji} ${content.value}"
            is TdApi.MessageContactRegistered -> {
                val senderUserId = (message.senderId as? TdApi.MessageSenderUser)?.userId
                val name = senderUserId?.let { userDisplayName(it) }?.takeIf { it.isNotBlank() }
                    ?: "Kenalan baru"
                serviceText("$name kini menyertai Telegram", "$name joined Telegram")
            }
            is TdApi.MessageBasicGroupChatCreate -> serviceText("Kumpulan \"${content.title}\" telah diwujudkan", "Group \"${content.title}\" was created")
            is TdApi.MessageSupergroupChatCreate -> serviceText("Kumpulan \"${content.title}\" telah diwujudkan", "Group \"${content.title}\" was created")
            is TdApi.MessageChatChangeTitle -> {
                val actorId = (message.senderId as? TdApi.MessageSenderUser)?.userId
                val actor = actorId?.let { userDisplayName(it) } ?: "Ahli"
                serviceText("$actor telah menukar nama kumpulan kepada \"${content.title}\"", "$actor changed the group name to \"${content.title}\"")
            }
            is TdApi.MessageChatChangePhoto -> {
                val actorId = (message.senderId as? TdApi.MessageSenderUser)?.userId
                val actor = actorId?.let { userDisplayName(it) } ?: "Ahli"
                serviceText("$actor telah menukar gambar kumpulan", "$actor changed the group photo")
            }
            is TdApi.MessageChatDeletePhoto -> {
                val actorId = (message.senderId as? TdApi.MessageSenderUser)?.userId
                val actor = actorId?.let { userDisplayName(it) } ?: "Ahli"
                serviceText("$actor telah membuang gambar kumpulan", "$actor removed the group photo")
            }
            is TdApi.MessagePinMessage -> {
                val actorId = (message.senderId as? TdApi.MessageSenderUser)?.userId
                val actor = actorId?.let { userDisplayName(it) } ?: "Ahli"
                serviceText("$actor telah menyematkan mesej", "$actor pinned a message")
            }
            is TdApi.MessageChatJoinByLink -> {
                val actorId = (message.senderId as? TdApi.MessageSenderUser)?.userId
                val actor = actorId?.let { userDisplayName(it) } ?: "Ahli"
                serviceText("$actor telah menyertai kumpulan melalui pautan jemputan", "$actor joined the group via an invite link")
            }
            is TdApi.MessageChatJoinByRequest -> {
                val actorId = (message.senderId as? TdApi.MessageSenderUser)?.userId
                val actor = actorId?.let { userDisplayName(it) } ?: "Ahli"
                serviceText("$actor telah menyertai kumpulan selepas permohonan diluluskan", "$actor joined the group after the join request was approved")
            }
            is TdApi.MessageChatAddMembers -> {
                val actorId = (message.senderId as? TdApi.MessageSenderUser)?.userId
                val actor = actorId?.let { userDisplayName(it) } ?: "Ahli"
                val added = content.memberUserIds.map { userDisplayName(it) }
                if (added.isEmpty()) serviceText("$actor telah menambah ahli ke kumpulan", "$actor added a member to the group")
                else if (added.size == 1) serviceText("$actor telah menambah ${added.first()} ke kumpulan", "$actor added ${added.first()} to the group")
                else serviceText("$actor telah menambah ${added.size} ahli ke kumpulan: ${added.joinToString(", ")}", "$actor added ${added.size} members to the group: ${added.joinToString(", ")}")
            }
            is TdApi.MessageChatDeleteMember -> {
                val actorId = (message.senderId as? TdApi.MessageSenderUser)?.userId
                val actor = actorId?.let { userDisplayName(it) } ?: "Ahli"
                val removed = userDisplayName(content.userId)
                if (actorId == content.userId) serviceText("$removed telah keluar dari kumpulan", "$removed left the group")
                else serviceText("$actor telah membuang $removed dari kumpulan", "$actor removed $removed from the group")
            }
            is TdApi.MessageChatOwnerLeft -> {
                val newOwner = content.newOwnerUserId.takeIf { it != 0L }?.let { userDisplayName(it) }
                if (newOwner == null) serviceText("Pemilik kumpulan telah keluar", "The group owner left")
                else serviceText("Pemilik kumpulan telah keluar. Pemilik baharu: $newOwner", "The group owner left. New owner: $newOwner")
            }
            is TdApi.MessageChatOwnerChanged -> {
                val newOwner = userDisplayName(content.newOwnerUserId)
                serviceText("Pemilikan kumpulan telah dipindahkan kepada $newOwner", "Group ownership was transferred to $newOwner")
            }
            is TdApi.MessageChatHasProtectedContentToggled ->
                if (content.newHasProtectedContent) serviceText("Perlindungan kandungan kumpulan diaktifkan", "Group content protection was enabled")
                else serviceText("Perlindungan kandungan kumpulan dinyahaktifkan", "Group content protection was disabled")
            is TdApi.MessageChatHasProtectedContentDisableRequested ->
                serviceText("Permintaan untuk menyahaktifkan perlindungan kandungan", "A request to disable content protection")
            is TdApi.MessageChatJoinFromCommunity -> {
                val actor = (message.senderId as? TdApi.MessageSenderUser)?.userId?.let { userDisplayName(it) } ?: "Ahli"
                serviceText("$actor menyertai kumpulan melalui komuniti", "$actor joined the group from the community")
            }
            is TdApi.MessageChatAddedToCommunity ->
                serviceText("Kumpulan ini telah ditambahkan ke komuniti", "This group was added to a community")
            is TdApi.MessageChatRemovedFromCommunity ->
                serviceText("Kumpulan ini telah dikeluarkan daripada komuniti", "This group was removed from the community")
            is TdApi.MessageChatUpgradeTo ->
                serviceText("Kumpulan telah dinaik taraf menjadi supergroup", "The group was upgraded to a supergroup")
            is TdApi.MessageChatUpgradeFrom ->
                serviceText("Supergroup ini berasal daripada kumpulan \"${content.title}\"", "This supergroup was upgraded from group \"${content.title}\"")
            is TdApi.MessageScreenshotTaken ->
                serviceText("Tangkapan skrin diambil", "A screenshot was taken")
            is TdApi.MessageChatSetBackground ->
                if (content.onlyForSelf) serviceText("Anda menukar latar chat untuk diri sendiri", "You changed the chat background for yourself")
                else serviceText("Latar chat telah dikemaskini", "The chat background was changed")
            is TdApi.MessageChatSetTheme ->
                serviceText("Tema chat telah ditukar", "The chat theme was changed")
            is TdApi.MessageChatSetMessageAutoDeleteTime -> {
                val seconds = content.messageAutoDeleteTime
                val duration = when {
                    seconds <= 0 -> serviceText("dimatikan", "disabled")
                    seconds % 86400 == 0 -> "${seconds / 86400} hari"
                    seconds % 3600 == 0 -> "${seconds / 3600} jam"
                    seconds % 60 == 0 -> "${seconds / 60} minit"
                    else -> "$seconds saat"
                }
                serviceText("Masa auto-padam mesej: $duration", "Message auto-delete timer: $duration")
            }
            is TdApi.MessageChatBoost ->
                serviceText("Kumpulan menerima ${content.boostCount} boost", "The group received ${content.boostCount} boosts")
            is TdApi.MessageForumTopicCreated ->
                serviceText("Topik forum \"${content.name}\" telah diwujudkan", "Forum topic \"${content.name}\" was created")
            is TdApi.MessageForumTopicEdited ->
                serviceText("Topik forum telah dikemaskini: \"${content.name}\"", "Forum topic was updated: \"${content.name}\"")
            is TdApi.MessageForumTopicIsClosedToggled ->
                if (content.isClosed) serviceText("Topik forum telah ditutup", "The forum topic was closed")
                else serviceText("Topik forum dibuka semula", "The forum topic was reopened")
            is TdApi.MessageForumTopicIsHiddenToggled ->
                if (content.isHidden) serviceText("Topik forum disembunyikan", "The forum topic was hidden")
                else serviceText("Topik forum dipaparkan semula", "The forum topic was unhidden")
            is TdApi.MessageVideoChatScheduled ->
                serviceText("Sembang video kumpulan telah dijadualkan", "A group video chat was scheduled")
            is TdApi.MessageVideoChatStarted ->
                serviceText("Sembang video kumpulan telah bermula", "The group video chat started")
            is TdApi.MessageVideoChatEnded ->
                serviceText("Sembang video kumpulan tamat", "The group video chat ended")
            is TdApi.MessageInviteVideoChatParticipants -> {
                val invited = content.userIds.map { userDisplayName(it) }
                if (invited.isEmpty()) serviceText("Ahli dijemput ke sembang video", "Members were invited to the video chat")
                else serviceText("Menjemput ke sembang video: ${invited.joinToString(", ")}", "Invited to the video chat: ${invited.joinToString(", ")}")
            }
            is TdApi.MessageCustomServiceAction -> content.text
            else -> "Mesej"
        }
    }

    private val cachedUserNames = ConcurrentHashMap<Long, String>()
    private val pendingUserNameLoads = ConcurrentHashMap.newKeySet<Long>()

    private fun userDisplayName(userId: Long): String {
        cachedUserNames[userId]?.takeIf { it.isNotBlank() }?.let { return it }

        val contactName = contactsState.value.firstOrNull { it.userId == userId }?.name
        val memberName = groupInfoState.value?.members?.firstOrNull { it.userId == userId }?.name
        val knownName = contactName?.takeIf { it.isNotBlank() }
            ?: memberName?.takeIf { it.isNotBlank() }

        if (knownName != null) {
            cachedUserNames[userId] = knownName
            return knownName
        }

        // Service messages can reference users outside the local contacts/member list.
        // Fetch their Telegram profile so add/remove notices show real names.
        if (pendingUserNameLoads.add(userId)) {
            val activeClient = client
            if (activeClient == null) {
                pendingUserNameLoads.remove(userId)
            } else {
                activeClient.send(TdApi.GetUser(userId)) { result ->
                    if (result is TdApi.User) {
                        val fetchedName = listOf(result.firstName, result.lastName)
                            .filter { it.isNotBlank() }
                            .joinToString(" ")
                            .ifBlank { "Pengguna Telegram" }
                        cachedUserNames[userId] = fetchedName
                        publishMessages()
                    }
                    pendingUserNameLoads.remove(userId)
                }
            }
        }
        return "Pengguna Telegram"
    }

    private fun publishChats() {
        chats.values.forEach { chat ->
            val userId = (chat.type as? TdApi.ChatTypePrivate)?.userId
            if (userId != null && !botUserIds.contains(userId) && pendingBotChecks.add(userId)) {
                client?.send(TdApi.GetUser(userId)) { userResult ->
                    if (userResult is TdApi.User && userResult.type is TdApi.UserTypeBot) {
                        botUserIds.add(userId)
                        publishChats()
                    }
                    pendingBotChecks.remove(userId)
                } ?: pendingBotChecks.remove(userId)
            }
        }
        fun rowsFor(archived: Boolean): List<TelegramChatRow> {
            val list: TdApi.ChatList = if (archived) TdApi.ChatListArchive() else TdApi.ChatListMain()
            return chats.values
                .filter { chat ->
                    // Do not surface Telegram's "contact joined" service event as a chat-list entry.
                    chat.lastMessage?.content !is TdApi.MessageContactRegistered &&
                        chat.positions?.any { it.list.javaClass == list.javaClass && it.order != 0L } == true
                }
                .sortedWith(
                    compareByDescending<TdApi.Chat> { chat ->
                        chat.positions?.filter { it.list.javaClass == list.javaClass }?.maxOfOrNull { it.order } ?: 0L
                    }.thenByDescending { it.id }
                )
                .map { chat ->
                    val photoFile = chat.photo?.small
                    val photoPath = photoFile?.let { file ->
                        mediaPaths[file.id]
                            ?: file.local?.takeIf { it.isDownloadingCompleted && it.path.isNotBlank() }?.path
                    }
                    if (photoFile != null && photoPath == null &&
                        photoFile.id > 0 && pendingChatPhotoDownloads.add(photoFile.id)
                    ) {
                        client?.send(TdApi.DownloadFile(photoFile.id, 5, 0L, 0L, false)) { result ->
                            if (result is TdApi.Error) pendingChatPhotoDownloads.remove(photoFile.id)
                        } ?: pendingChatPhotoDownloads.remove(photoFile.id)
                    }
                    val lastMessage = chat.lastMessage
                    val thumbnailFile = lastMessage?.let { message ->
                        mediaThumbnailFileFor(message)?.also { requestMediaThumbnail(message) }
                    }
                    val previewThumbnailPath = thumbnailFile?.let { file ->
                        mediaThumbnailPaths[file.id]
                            ?: file.local?.takeIf { it.isDownloadingCompleted && it.path.isNotBlank() }?.path
                    }
                    val previewMediaType = when (lastMessage?.content) {
                        is TdApi.MessagePhoto -> "photo"
                        is TdApi.MessageVideo -> "video"
                        is TdApi.MessageAnimation -> "animation"
                        else -> null
                    }
                    TelegramChatRow(
                        id = chat.id,
                        title = chat.title.ifBlank { "Telegram" },
                        preview = messagePreview(lastMessage),
                        unreadCount = chat.unreadCount,
                        isPrivate = chat.type is TdApi.ChatTypePrivate,
                        isGroup = chat.type is TdApi.ChatTypeBasicGroup ||
                            ((chat.type as? TdApi.ChatTypeSupergroup)?.isChannel == false),
                        isChannel = (chat.type as? TdApi.ChatTypeSupergroup)?.isChannel == true,
                        isMuted = chat.notificationSettings?.muteFor?.let { it > 0 } == true,
                        isArchived = archived,
                        isMarkedAsUnread = chat.isMarkedAsUnread,
                        isPinned = chat.positions?.any { it.list.javaClass == list.javaClass && it.isPinned } == true,
                        photoPath = photoPath,
                        isBot = (chat.type as? TdApi.ChatTypePrivate)?.userId?.let { botUserIds.contains(it) } == true,
                        previewThumbnailPath = previewThumbnailPath,
                        previewMediaType = previewMediaType
                    )
                }
        }
        chatsState.value = rowsFor(false)
        archivedChatsState.value = rowsFor(true)
    }

    private fun messagePreview(message: TdApi.Message?): String {
        if (message == null) return "Tiada mesej"
        // Reuse the full formatter so TDLib service events remain readable in chat-list previews.
        return messageBody(message)
            .ifBlank { "Mesej" }
            .replace("\n", " ")
            .take(100)
    }

    val accountActionState = mutableStateOf("")
    val phoneChangeLoadingState = mutableStateOf(false)
    val phoneChangeStepState = mutableStateOf("idle")
    val phoneChangeMessageState = mutableStateOf("")
    val phoneChangeNumberState = mutableStateOf("")

    fun resetPhoneChange() {
        phoneChangeLoadingState.value = false
        phoneChangeStepState.value = "idle"
        phoneChangeMessageState.value = ""
        phoneChangeNumberState.value = ""
    }

    fun requestPhoneNumberChange(phone: String) {
        val number = phone.trim().replace(" ", "").replace("-", "").replace("(", "").replace(")", "")
        if (!number.startsWith("+") || number.count { it.isDigit() } < 8) {
            phoneChangeMessageState.value = "Masukkan nombor lengkap dengan kod negara, contoh +60123456789."
            return
        }
        phoneChangeLoadingState.value = true
        phoneChangeMessageState.value = "Meminta kod pengesahan Telegram..."
        client?.send(TdApi.SendPhoneNumberCode(number, null, TdApi.PhoneNumberCodeTypeChange())) { result ->
            phoneChangeLoadingState.value = false
            if (result is TdApi.AuthenticationCodeInfo) {
                phoneChangeNumberState.value = number
                phoneChangeStepState.value = "code"
                phoneChangeMessageState.value = "Kod pengesahan telah diminta untuk nombor baharu."
            } else {
                val error = result as? TdApi.Error
                phoneChangeMessageState.value = if (error != null) "Telegram tidak membenarkan permintaan ini (" + error.code + "): " + error.message else "Gagal meminta kod pengesahan."
            }
        } ?: run {
            phoneChangeLoadingState.value = false
            phoneChangeMessageState.value = "TDLib belum bersedia."
        }
    }

    fun confirmPhoneNumberChange(code: String) {
        if (code.isBlank()) {
            phoneChangeMessageState.value = "Masukkan kod pengesahan."
            return
        }
        phoneChangeLoadingState.value = true
        phoneChangeMessageState.value = "Mengesahkan nombor baharu..."
        client?.send(TdApi.CheckPhoneNumberCode(code.trim())) { result ->
            phoneChangeLoadingState.value = false
            if (result is TdApi.Ok) {
                phoneChangeStepState.value = "idle"
                phoneChangeMessageState.value = "Nombor telefon berjaya ditukar."
                loadAccountInfo()
            } else {
                val error = result as? TdApi.Error
                phoneChangeMessageState.value = if (error != null) "Kod tidak berjaya disahkan (" + error.code + "): " + error.message else "Gagal mengesahkan nombor telefon."
            }
        } ?: run {
            phoneChangeLoadingState.value = false
            phoneChangeMessageState.value = "TDLib belum bersedia."
        }
    }
    val twoStepPasswordState = mutableStateOf<TdApi.PasswordState?>(null)
    val twoStepPasswordLoadingState = mutableStateOf(false)
    val twoStepPasswordMessageState = mutableStateOf("")
    val twoStepPasswordCodePendingState = mutableStateOf(false)

    fun loadTwoStepPasswordState() {
        twoStepPasswordLoadingState.value = true
        twoStepPasswordMessageState.value = ""
        client?.send(TdApi.GetPasswordState()) { result ->
            twoStepPasswordLoadingState.value = false
            if (result is TdApi.PasswordState) {
                twoStepPasswordState.value = result
                twoStepPasswordCodePendingState.value = result.recoveryEmailAddressCodeInfo != null
            } else {
                val error = result as? TdApi.Error
                twoStepPasswordMessageState.value = if (error != null) "Gagal memuatkan status: " + error.message else "Tidak dapat membaca status pengesahan 2 langkah."
            }
        } ?: run { twoStepPasswordLoadingState.value = false; twoStepPasswordMessageState.value = "TDLib belum bersedia." }
    }

    fun updateTwoStepPassword(oldPassword: String, newPassword: String, hint: String, recoveryEmail: String) {
        if (newPassword.isNotEmpty() && newPassword.length < 4) { twoStepPasswordMessageState.value = "Kata laluan baharu mesti sekurang-kurangnya 4 aksara."; return }
        twoStepPasswordLoadingState.value = true
        twoStepPasswordMessageState.value = ""
        client?.send(TdApi.SetPassword(oldPassword, newPassword, hint, recoveryEmail.isNotBlank(), recoveryEmail.trim())) { result ->
            twoStepPasswordLoadingState.value = false
            if (result is TdApi.PasswordState) {
                twoStepPasswordState.value = result
                twoStepPasswordCodePendingState.value = result.recoveryEmailAddressCodeInfo != null
                twoStepPasswordMessageState.value = if (result.recoveryEmailAddressCodeInfo != null) "Kod pengesahan telah dihantar ke e-mel pemulihan. Masukkan kod untuk mengesahkan." else "Tetapan pengesahan 2 langkah berjaya dikemas kini."
            } else {
                val error = result as? TdApi.Error
                twoStepPasswordMessageState.value = if (error != null) "Gagal mengemas kini (" + error.code + "): " + error.message else "Tetapan tidak berjaya dikemas kini."
            }
        } ?: run { twoStepPasswordLoadingState.value = false; twoStepPasswordMessageState.value = "TDLib belum bersedia." }
    }

    fun submitTwoStepRecoveryEmailCode(code: String) {
        if (code.isBlank()) { twoStepPasswordMessageState.value = "Masukkan kod pengesahan e-mel."; return }
        twoStepPasswordLoadingState.value = true
        client?.send(TdApi.CheckRecoveryEmailAddressCode(code.trim())) { result ->
            twoStepPasswordLoadingState.value = false
            if (result is TdApi.PasswordState) {
                twoStepPasswordState.value = result
                twoStepPasswordCodePendingState.value = result.recoveryEmailAddressCodeInfo != null
                twoStepPasswordMessageState.value = if (result.recoveryEmailAddressCodeInfo == null) "E-mel pemulihan berjaya disahkan." else "Kod belum dapat disahkan."
            } else {
                val error = result as? TdApi.Error
                twoStepPasswordMessageState.value = if (error != null) "Kod tidak sah (" + error.code + "): " + error.message else "Kod pengesahan tidak sah."
            }
        } ?: run { twoStepPasswordLoadingState.value = false; twoStepPasswordMessageState.value = "TDLib belum bersedia." }
    }
    val phoneNumberPrivacyState = mutableStateOf("Nobody")
    val phoneFindingPrivacyState = mutableStateOf("Contacts")
    val phoneAllowExceptionsState = mutableStateOf<List<Long>>(emptyList())
    val phoneRestrictExceptionsState = mutableStateOf<List<Long>>(emptyList())
    val phonePrivacyLoadingState = mutableStateOf(false)
    val phonePrivacyMessageState = mutableStateOf("")

    fun loadPhoneNumberPrivacy() {
        phonePrivacyLoadingState.value = true
        phonePrivacyMessageState.value = ""
        var pending = 2
        fun done() { pending--; if (pending <= 0) phonePrivacyLoadingState.value = false }
        client?.send(TdApi.GetUserPrivacySettingRules(TdApi.UserPrivacySettingShowPhoneNumber())) { result ->
            if (result is TdApi.UserPrivacySettingRules) {
                val rules = result.rules.orEmpty()
                phoneAllowExceptionsState.value = rules.filterIsInstance<TdApi.UserPrivacySettingRuleAllowUsers>().flatMap { it.userIds.toList() }.distinct()
                phoneRestrictExceptionsState.value = rules.filterIsInstance<TdApi.UserPrivacySettingRuleRestrictUsers>().flatMap { it.userIds.toList() }.distinct()
                phoneNumberPrivacyState.value = when {
                    rules.any { it is TdApi.UserPrivacySettingRuleAllowAll } -> "Everyone"
                    rules.any { it is TdApi.UserPrivacySettingRuleAllowContacts } -> "Contacts"
                    else -> "Nobody"
                }
            } else phonePrivacyMessageState.value = (result as? TdApi.Error)?.message ?: "Gagal memuatkan tetapan nombor telefon."
            done()
        }
        client?.send(TdApi.GetUserPrivacySettingRules(TdApi.UserPrivacySettingAllowFindingByPhoneNumber())) { result ->
            if (result is TdApi.UserPrivacySettingRules) {
                val rules = result.rules.orEmpty()
                phoneFindingPrivacyState.value = when {
                    rules.any { it is TdApi.UserPrivacySettingRuleAllowAll } -> "Everyone"
                    rules.any { it is TdApi.UserPrivacySettingRuleAllowContacts } -> "Contacts"
                    else -> "Nobody"
                }
            } else phonePrivacyMessageState.value = (result as? TdApi.Error)?.message ?: "Gagal memuatkan tetapan carian nombor."
            done()
        }
        if (client == null) { phonePrivacyLoadingState.value = false; phonePrivacyMessageState.value = "TDLib belum bersedia." }
    }

    fun updatePhonePrivacy(show: String, find: String, allowIds: List<Long> = emptyList(), restrictIds: List<Long> = emptyList()) {
        if (show !in listOf("Everyone", "Contacts", "Nobody") || find !in listOf("Everyone", "Contacts", "Nobody")) return
        phonePrivacyLoadingState.value = true
        phonePrivacyMessageState.value = "Menyimpan tetapan..."
        fun rules(value: String): TdApi.UserPrivacySettingRules {
            val entries = mutableListOf<TdApi.UserPrivacySettingRule>()
            if (allowIds.isNotEmpty()) entries.add(TdApi.UserPrivacySettingRuleAllowUsers(allowIds.distinct().toLongArray()))
            if (restrictIds.isNotEmpty()) entries.add(TdApi.UserPrivacySettingRuleRestrictUsers(restrictIds.distinct().toLongArray()))
            when (value) {
                "Everyone" -> entries.add(TdApi.UserPrivacySettingRuleAllowAll())
                "Contacts" -> { entries.add(TdApi.UserPrivacySettingRuleAllowContacts()); entries.add(TdApi.UserPrivacySettingRuleRestrictAll()) }
                else -> entries.add(TdApi.UserPrivacySettingRuleRestrictAll())
            }
            return TdApi.UserPrivacySettingRules(entries.toTypedArray())
        }
        var remaining = 2
        var failed = false
        fun finish(error: TdApi.Error?) {
            if (error != null) { failed = true; phonePrivacyMessageState.value = "Gagal (${error.code}): ${error.message}" }
            remaining--
            if (remaining == 0) {
                phonePrivacyLoadingState.value = false
                if (!failed) { phoneAllowExceptionsState.value = allowIds.distinct(); phoneRestrictExceptionsState.value = restrictIds.distinct(); phonePrivacyMessageState.value = "Tetapan nombor telefon berjaya disimpan."; loadPhoneNumberPrivacy() }
            }
        }
        client?.send(TdApi.SetUserPrivacySettingRules(TdApi.UserPrivacySettingShowPhoneNumber(), rules(show))) { result -> finish(result as? TdApi.Error) }
        client?.send(TdApi.SetUserPrivacySettingRules(TdApi.UserPrivacySettingAllowFindingByPhoneNumber(), rules(find))) { result -> finish(result as? TdApi.Error) }
    }

    val lastSeenPrivacyState = mutableStateOf("Contacts")
    val lastSeenReadDateState = mutableStateOf(true)
    val lastSeenReadDateLoadingState = mutableStateOf(false)
    val lastSeenReadDateMessageState = mutableStateOf("")
    val lastSeenAllowExceptionsState = mutableStateOf<List<Long>>(emptyList())
    val lastSeenRestrictExceptionsState = mutableStateOf<List<Long>>(emptyList())

    val profilePhotoPrivacyState = mutableStateOf("Contacts")
    val profilePhotoPrivacyLoadingState = mutableStateOf(false)
    val profilePhotoPrivacyMessageState = mutableStateOf("")
    val profilePhotoAllowExceptionsState = mutableStateOf<List<Long>>(emptyList())
    val profilePhotoRestrictExceptionsState = mutableStateOf<List<Long>>(emptyList())
    val publicProfilePhotoLoadingState = mutableStateOf(false)
    val publicProfilePhotoMessageState = mutableStateOf("")

    val forwardedLinkPrivacyState = mutableStateOf("Contacts")
    val forwardedLinkPrivacyLoadingState = mutableStateOf(false)
    val forwardedLinkPrivacyMessageState = mutableStateOf("")
    val forwardedLinkAllowExceptionsState = mutableStateOf<List<Long>>(emptyList())
    val forwardedLinkRestrictExceptionsState = mutableStateOf<List<Long>>(emptyList())
    val callPrivacyState = mutableStateOf("Contacts")
    val callPrivacyLoadingState = mutableStateOf(false)
    val callPrivacyMessageState = mutableStateOf("")
    val callAllowExceptionsState = mutableStateOf<List<Long>>(emptyList())
    val callRestrictExceptionsState = mutableStateOf<List<Long>>(emptyList())
    val peerToPeerPrivacyState = mutableStateOf("Contacts")
    val peerToPeerPrivacyLoadingState = mutableStateOf(false)
    val peerToPeerPrivacyMessageState = mutableStateOf("")
    val peerToPeerAllowExceptionsState = mutableStateOf<List<Long>>(emptyList())
    val peerToPeerRestrictExceptionsState = mutableStateOf<List<Long>>(emptyList())

    fun loadForwardedLinkPrivacy() {
        forwardedLinkPrivacyLoadingState.value = true
        forwardedLinkPrivacyMessageState.value = ""
        client?.send(TdApi.GetUserPrivacySettingRules(TdApi.UserPrivacySettingShowLinkInForwardedMessages())) { result ->
            forwardedLinkPrivacyLoadingState.value = false
            if (result is TdApi.UserPrivacySettingRules) {
                val rules = result.rules.orEmpty()
                forwardedLinkAllowExceptionsState.value = rules.filterIsInstance<TdApi.UserPrivacySettingRuleAllowUsers>().flatMap { it.userIds.toList() }.distinct()
                forwardedLinkRestrictExceptionsState.value = rules.filterIsInstance<TdApi.UserPrivacySettingRuleRestrictUsers>().flatMap { it.userIds.toList() }.distinct()
                forwardedLinkPrivacyState.value = when {
                    rules.any { it is TdApi.UserPrivacySettingRuleAllowAll } -> "Everyone"
                    rules.any { it is TdApi.UserPrivacySettingRuleAllowContacts } -> "Contacts"
                    else -> "Nobody"
                }
            } else {
                forwardedLinkPrivacyMessageState.value = (result as? TdApi.Error)?.message ?: "Tetapan pautan akaun dalam mesej forward tidak dapat dimuatkan."
            }
        } ?: run {
            forwardedLinkPrivacyLoadingState.value = false
            forwardedLinkPrivacyMessageState.value = "TDLib belum bersedia."
        }
    }

    fun updateForwardedLinkPrivacy(value: String, allowIds: List<Long> = forwardedLinkAllowExceptionsState.value, restrictIds: List<Long> = forwardedLinkRestrictExceptionsState.value) {
        if (value !in listOf("Everyone", "Contacts", "Nobody")) return
        forwardedLinkPrivacyLoadingState.value = true
        forwardedLinkPrivacyMessageState.value = "Menyimpan tetapan pautan forward..."
        val entries = mutableListOf<TdApi.UserPrivacySettingRule>()
        if (allowIds.isNotEmpty()) entries.add(TdApi.UserPrivacySettingRuleAllowUsers(allowIds.distinct().toLongArray()))
        if (restrictIds.isNotEmpty()) entries.add(TdApi.UserPrivacySettingRuleRestrictUsers(restrictIds.distinct().toLongArray()))
        when (value) {
            "Everyone" -> entries.add(TdApi.UserPrivacySettingRuleAllowAll())
            "Contacts" -> { entries.add(TdApi.UserPrivacySettingRuleAllowContacts()); entries.add(TdApi.UserPrivacySettingRuleRestrictAll()) }
            else -> entries.add(TdApi.UserPrivacySettingRuleRestrictAll())
        }
        client?.send(TdApi.SetUserPrivacySettingRules(TdApi.UserPrivacySettingShowLinkInForwardedMessages(), TdApi.UserPrivacySettingRules(entries.toTypedArray()))) { result ->
            forwardedLinkPrivacyLoadingState.value = false
            if (result is TdApi.Ok) {
                forwardedLinkPrivacyState.value = value
                forwardedLinkAllowExceptionsState.value = allowIds.distinct()
                forwardedLinkRestrictExceptionsState.value = restrictIds.distinct()
                forwardedLinkPrivacyMessageState.value = "Tetapan pautan akaun ketika forward berjaya disimpan."
                loadForwardedLinkPrivacy()
            } else {
                val err = result as? TdApi.Error
                forwardedLinkPrivacyMessageState.value = if (err != null) "Gagal (${err.code}): ${err.message}" else "Gagal menyimpan tetapan pautan forward."
            }
        } ?: run {
            forwardedLinkPrivacyLoadingState.value = false
            forwardedLinkPrivacyMessageState.value = "TDLib belum bersedia."
        }
    }


    fun loadCallPrivacy() {
        callPrivacyLoadingState.value = true
        callPrivacyMessageState.value = ""
        client?.send(TdApi.GetUserPrivacySettingRules(TdApi.UserPrivacySettingAllowCalls())) { result ->
            callPrivacyLoadingState.value = false
            if (result is TdApi.UserPrivacySettingRules) {
                val rules = result.rules.orEmpty()
                callAllowExceptionsState.value = rules.filterIsInstance<TdApi.UserPrivacySettingRuleAllowUsers>().flatMap { it.userIds.toList() }.distinct()
                callRestrictExceptionsState.value = rules.filterIsInstance<TdApi.UserPrivacySettingRuleRestrictUsers>().flatMap { it.userIds.toList() }.distinct()
                callPrivacyState.value = when {
                    rules.any { it is TdApi.UserPrivacySettingRuleAllowAll } -> "Everyone"
                    rules.any { it is TdApi.UserPrivacySettingRuleAllowContacts } -> "Contacts"
                    else -> "Nobody"
                }
            } else {
                callPrivacyMessageState.value = (result as? TdApi.Error)?.message ?: "Tetapan panggilan tidak dapat dimuatkan."
            }
        } ?: run {
            callPrivacyLoadingState.value = false
            callPrivacyMessageState.value = "TDLib belum bersedia."
        }
    }

    fun updateCallPrivacy(value: String, allowIds: List<Long> = callAllowExceptionsState.value, restrictIds: List<Long> = callRestrictExceptionsState.value) {
        if (value !in listOf("Everyone", "Contacts", "Nobody")) return
        callPrivacyLoadingState.value = true
        callPrivacyMessageState.value = "Menyimpan tetapan panggilan..."
        val entries = mutableListOf<TdApi.UserPrivacySettingRule>()
        if (allowIds.isNotEmpty()) entries.add(TdApi.UserPrivacySettingRuleAllowUsers(allowIds.distinct().toLongArray()))
        if (restrictIds.isNotEmpty()) entries.add(TdApi.UserPrivacySettingRuleRestrictUsers(restrictIds.distinct().toLongArray()))
        when (value) {
            "Everyone" -> entries.add(TdApi.UserPrivacySettingRuleAllowAll())
            "Contacts" -> { entries.add(TdApi.UserPrivacySettingRuleAllowContacts()); entries.add(TdApi.UserPrivacySettingRuleRestrictAll()) }
            else -> entries.add(TdApi.UserPrivacySettingRuleRestrictAll())
        }
        client?.send(TdApi.SetUserPrivacySettingRules(TdApi.UserPrivacySettingAllowCalls(), TdApi.UserPrivacySettingRules(entries.toTypedArray()))) { result ->
            callPrivacyLoadingState.value = false
            if (result is TdApi.Ok) {
                callPrivacyState.value = value
                callAllowExceptionsState.value = allowIds.distinct()
                callRestrictExceptionsState.value = restrictIds.distinct()
                callPrivacyMessageState.value = "Tetapan panggilan berjaya disimpan."
                loadCallPrivacy()
            } else {
                val err = result as? TdApi.Error
                callPrivacyMessageState.value = if (err != null) "Gagal (${err.code}): ${err.message}" else "Gagal menyimpan tetapan panggilan."
            }
        } ?: run {
            callPrivacyLoadingState.value = false
            callPrivacyMessageState.value = "TDLib belum bersedia."
        }
    }

    fun loadPeerToPeerPrivacy() {
        peerToPeerPrivacyLoadingState.value = true
        peerToPeerPrivacyMessageState.value = ""
        client?.send(TdApi.GetUserPrivacySettingRules(TdApi.UserPrivacySettingAllowPeerToPeerCalls())) { result ->
            peerToPeerPrivacyLoadingState.value = false
            if (result is TdApi.UserPrivacySettingRules) {
                val rules = result.rules.orEmpty()
                peerToPeerAllowExceptionsState.value = rules.filterIsInstance<TdApi.UserPrivacySettingRuleAllowUsers>().flatMap { it.userIds.toList() }.distinct()
                peerToPeerRestrictExceptionsState.value = rules.filterIsInstance<TdApi.UserPrivacySettingRuleRestrictUsers>().flatMap { it.userIds.toList() }.distinct()
                peerToPeerPrivacyState.value = when {
                    rules.any { it is TdApi.UserPrivacySettingRuleAllowAll } -> "Everyone"
                    rules.any { it is TdApi.UserPrivacySettingRuleAllowContacts } -> "Contacts"
                    else -> "Nobody"
                }
            } else {
                peerToPeerPrivacyMessageState.value = (result as? TdApi.Error)?.message ?: "Tetapan peer-to-peer tidak dapat dimuatkan."
            }
        } ?: run {
            peerToPeerPrivacyLoadingState.value = false
            peerToPeerPrivacyMessageState.value = "TDLib belum bersedia."
        }
    }

    fun updatePeerToPeerPrivacy(value: String, allowIds: List<Long> = peerToPeerAllowExceptionsState.value, restrictIds: List<Long> = peerToPeerRestrictExceptionsState.value) {
        if (value !in listOf("Everyone", "Contacts", "Nobody")) return
        peerToPeerPrivacyLoadingState.value = true
        peerToPeerPrivacyMessageState.value = "Menyimpan tetapan peer-to-peer..."
        val entries = mutableListOf<TdApi.UserPrivacySettingRule>()
        if (allowIds.isNotEmpty()) entries.add(TdApi.UserPrivacySettingRuleAllowUsers(allowIds.distinct().toLongArray()))
        if (restrictIds.isNotEmpty()) entries.add(TdApi.UserPrivacySettingRuleRestrictUsers(restrictIds.distinct().toLongArray()))
        when (value) {
            "Everyone" -> entries.add(TdApi.UserPrivacySettingRuleAllowAll())
            "Contacts" -> { entries.add(TdApi.UserPrivacySettingRuleAllowContacts()); entries.add(TdApi.UserPrivacySettingRuleRestrictAll()) }
            else -> entries.add(TdApi.UserPrivacySettingRuleRestrictAll())
        }
        client?.send(TdApi.SetUserPrivacySettingRules(TdApi.UserPrivacySettingAllowPeerToPeerCalls(), TdApi.UserPrivacySettingRules(entries.toTypedArray()))) { result ->
            peerToPeerPrivacyLoadingState.value = false
            if (result is TdApi.Ok) {
                peerToPeerPrivacyState.value = value
                peerToPeerAllowExceptionsState.value = allowIds.distinct()
                peerToPeerRestrictExceptionsState.value = restrictIds.distinct()
                peerToPeerPrivacyMessageState.value = "Tetapan peer-to-peer berjaya disimpan."
                loadPeerToPeerPrivacy()
            } else {
                val err = result as? TdApi.Error
                peerToPeerPrivacyMessageState.value = if (err != null) "Gagal (${err.code}): ${err.message}" else "Gagal menyimpan tetapan peer-to-peer."
            }
        } ?: run {
            peerToPeerPrivacyLoadingState.value = false
            peerToPeerPrivacyMessageState.value = "TDLib belum bersedia."
        }
    }


    fun loadProfilePhotoPrivacy() {
        profilePhotoPrivacyLoadingState.value = true
        profilePhotoPrivacyMessageState.value = ""
        client?.send(TdApi.GetUserPrivacySettingRules(TdApi.UserPrivacySettingShowProfilePhoto())) { result ->
            profilePhotoPrivacyLoadingState.value = false
            if (result is TdApi.UserPrivacySettingRules) {
                val rules = result.rules.orEmpty()
                profilePhotoAllowExceptionsState.value = rules.filterIsInstance<TdApi.UserPrivacySettingRuleAllowUsers>().flatMap { it.userIds.toList() }.distinct()
                profilePhotoRestrictExceptionsState.value = rules.filterIsInstance<TdApi.UserPrivacySettingRuleRestrictUsers>().flatMap { it.userIds.toList() }.distinct()
                profilePhotoPrivacyState.value = when {
                    rules.any { it is TdApi.UserPrivacySettingRuleAllowAll } -> "Everyone"
                    rules.any { it is TdApi.UserPrivacySettingRuleAllowContacts } -> "Contacts"
                    else -> "Nobody"
                }
            } else {
                profilePhotoPrivacyMessageState.value = (result as? TdApi.Error)?.message ?: "Tetapan gambar profil tidak dapat dimuatkan."
            }
        } ?: run {
            profilePhotoPrivacyLoadingState.value = false
            profilePhotoPrivacyMessageState.value = "TDLib belum bersedia."
        }
    }

    fun updateProfilePhotoPrivacy(value: String, allowIds: List<Long> = profilePhotoAllowExceptionsState.value, restrictIds: List<Long> = profilePhotoRestrictExceptionsState.value) {
        if (value !in listOf("Everyone", "Contacts", "Nobody")) return
        profilePhotoPrivacyLoadingState.value = true
        profilePhotoPrivacyMessageState.value = "Menyimpan tetapan gambar profil..."
        val entries = mutableListOf<TdApi.UserPrivacySettingRule>()
        if (allowIds.isNotEmpty()) entries.add(TdApi.UserPrivacySettingRuleAllowUsers(allowIds.distinct().toLongArray()))
        if (restrictIds.isNotEmpty()) entries.add(TdApi.UserPrivacySettingRuleRestrictUsers(restrictIds.distinct().toLongArray()))
        when (value) {
            "Everyone" -> entries.add(TdApi.UserPrivacySettingRuleAllowAll())
            "Contacts" -> { entries.add(TdApi.UserPrivacySettingRuleAllowContacts()); entries.add(TdApi.UserPrivacySettingRuleRestrictAll()) }
            else -> entries.add(TdApi.UserPrivacySettingRuleRestrictAll())
        }
        client?.send(TdApi.SetUserPrivacySettingRules(TdApi.UserPrivacySettingShowProfilePhoto(), TdApi.UserPrivacySettingRules(entries.toTypedArray()))) { result ->
            profilePhotoPrivacyLoadingState.value = false
            if (result is TdApi.Ok) {
                profilePhotoPrivacyState.value = value
                profilePhotoAllowExceptionsState.value = allowIds.distinct()
                profilePhotoRestrictExceptionsState.value = restrictIds.distinct()
                profilePhotoPrivacyMessageState.value = "Tetapan gambar profil berjaya disimpan."
                loadProfilePhotoPrivacy()
            } else {
                val err = result as? TdApi.Error
                profilePhotoPrivacyMessageState.value = if (err != null) "Gagal (${err.code}): ${err.message}" else "Gagal menyimpan tetapan gambar profil."
            }
        } ?: run {
            profilePhotoPrivacyLoadingState.value = false
            profilePhotoPrivacyMessageState.value = "TDLib belum bersedia."
        }
    }

    fun setCurrentProfilePhotoAsPublic() {
        publicProfilePhotoLoadingState.value = true
        publicProfilePhotoMessageState.value = "Menetapkan gambar profil awam..."
        client?.send(TdApi.GetMe()) { me ->
            val user = me as? TdApi.User
            val photoId = user?.profilePhoto?.id ?: 0L
            if (photoId == 0L) {
                publicProfilePhotoLoadingState.value = false
                publicProfilePhotoMessageState.value = "Tiada gambar profil untuk dijadikan gambar awam."
                return@send
            }
            client?.send(TdApi.SetProfilePhoto(TdApi.InputChatPhotoPrevious(photoId), true)) { result ->
                publicProfilePhotoLoadingState.value = false
                publicProfilePhotoMessageState.value = if (result is TdApi.Ok) {
                    "Gambar profil semasa berjaya ditetapkan sebagai gambar awam."
                } else {
                    "Gagal menetapkan gambar awam: ${(result as? TdApi.Error)?.message ?: "ralat tidak diketahui"}"
                }
            } ?: run {
                publicProfilePhotoLoadingState.value = false
                publicProfilePhotoMessageState.value = "TDLib belum bersedia."
            }
        } ?: run {
            publicProfilePhotoLoadingState.value = false
            publicProfilePhotoMessageState.value = "TDLib belum bersedia."
        }
    }


    val blockedUsersState = mutableStateOf<List<TelegramBlockedUserRow>>(emptyList())
    val blockedUsersLoadingState = mutableStateOf(false)
    val blockedUsersMessageState = mutableStateOf("")

    fun loadBlockedUsers() {
        blockedUsersLoadingState.value = true
        blockedUsersMessageState.value = ""
        client?.send(TdApi.GetBlockedMessageSenders(TdApi.BlockListMain(), 0, 100)) { result ->
            if (result is TdApi.MessageSenders) {
                val ids = result.senders.orEmpty().mapNotNull { (it as? TdApi.MessageSenderUser)?.userId }.distinct()
                if (ids.isEmpty()) {
                    blockedUsersState.value = emptyList()
                    blockedUsersLoadingState.value = false
                    blockedUsersMessageState.value = "Tiada pengguna disekat."
                } else {
                    val rows = ConcurrentHashMap<Long, TelegramBlockedUserRow>()
                    val remaining = java.util.concurrent.atomic.AtomicInteger(ids.size)
                    ids.forEach { userId ->
                        client?.send(TdApi.GetUser(userId)) { userResult ->
                            if (userResult is TdApi.User) {
                                val name = listOf(userResult.firstName, userResult.lastName)
                                    .filter { it.isNotBlank() }.joinToString(" ")
                                    .ifBlank { "Pengguna Telegram" }
                                val username = userResult.usernames?.activeUsernames?.firstOrNull().orEmpty()
                                rows[userId] = TelegramBlockedUserRow(userId, name, username)
                            }
                            if (remaining.decrementAndGet() == 0) {
                                blockedUsersState.value = rows.values.sortedBy { it.name.lowercase() }
                                blockedUsersLoadingState.value = false
                                if (blockedUsersState.value.isEmpty()) blockedUsersMessageState.value = "Maklumat pengguna yang disekat tidak dapat dimuatkan."
                            }
                        } ?: run {
                            if (remaining.decrementAndGet() == 0) {
                                blockedUsersState.value = rows.values.sortedBy { it.name.lowercase() }
                                blockedUsersLoadingState.value = false
                            }
                        }
                    }
                }
            } else {
                blockedUsersLoadingState.value = false
                blockedUsersMessageState.value = if (result is TdApi.Error) "Gagal memuatkan senarai sekatan: ${result.message}" else "Senarai pengguna disekat tidak dapat dibaca."
            }
        } ?: run {
            blockedUsersLoadingState.value = false
            blockedUsersMessageState.value = "TDLib belum bersedia."
        }
    }

    fun unblockUser(userId: Long, onResult: (Boolean, String) -> Unit = { _, _ -> }) {
        client?.send(TdApi.SetMessageSenderBlockList(TdApi.MessageSenderUser(userId), null)) { result ->
            if (result is TdApi.Error) {
                onResult(false, "Gagal membuka sekatan: ${result.message}")
            } else {
                blockedUsersState.value = blockedUsersState.value.filterNot { it.userId == userId }
                blockedUsersMessageState.value = if (blockedUsersState.value.isEmpty()) "Tiada pengguna disekat." else ""
                onResult(true, "Sekatan pengguna berjaya dibuka.")
            }
        } ?: onResult(false, "TDLib belum bersedia.")
    }
    val lastSeenPrivacyLoadingState = mutableStateOf(false)
    val lastSeenPrivacyMessageState = mutableStateOf("")
    val activeSessionsState = mutableStateOf<List<TelegramSessionRow>>(emptyList())
    val activeSessionsLoadingState = mutableStateOf(false)
    val activeSessionsMessageState = mutableStateOf("")

    fun loadActiveSessions() {
        activeSessionsLoadingState.value = true
        activeSessionsMessageState.value = ""
        client?.send(TdApi.GetActiveSessions()) { result ->
            activeSessionsLoadingState.value = false
            if (result is TdApi.Sessions) {
                activeSessionsState.value = result.sessions.orEmpty().map { session ->
                    TelegramSessionRow(session.id, session.isCurrent, session.applicationName.orEmpty(), session.applicationVersion.orEmpty(), session.deviceModel.orEmpty(), session.platform.orEmpty(), session.systemVersion.orEmpty(), session.ipAddress.orEmpty(), session.location.orEmpty(), session.lastActiveDate)
                }
                if (activeSessionsState.value.isEmpty()) activeSessionsMessageState.value = "Tiada sesi aktif ditemui."
            } else {
                val error = result as? TdApi.Error
                activeSessionsMessageState.value = if (error != null) "Gagal (${error.code}): ${error.message}" else "Tidak dapat memuatkan sesi aktif."
            }
        } ?: run {
            activeSessionsLoadingState.value = false
            activeSessionsMessageState.value = "TDLib belum bersedia."
        }
    }

    fun terminateActiveSession(sessionId: Long) {
        val session = activeSessionsState.value.firstOrNull { it.id == sessionId }
        if (session == null || session.isCurrent) {
            activeSessionsMessageState.value = "Sesi peranti ini tidak boleh ditamatkan dari sini."
            return
        }
        activeSessionsLoadingState.value = true
        activeSessionsMessageState.value = "Menamatkan sesi..."
        client?.send(TdApi.TerminateSession(sessionId)) { result ->
            if (result is TdApi.Ok) {
                activeSessionsMessageState.value = "Sesi berjaya ditamatkan."
                loadActiveSessions()
            } else {
                activeSessionsLoadingState.value = false
                val error = result as? TdApi.Error
                activeSessionsMessageState.value = if (error != null) "Gagal (${error.code}): ${error.message}" else "Gagal menamatkan sesi."
            }
        } ?: run {
            activeSessionsLoadingState.value = false
            activeSessionsMessageState.value = "TDLib belum bersedia."
        }
    }

    fun confirmQrCodeAuthentication(link: String) {
        if (!link.startsWith("tg://login") && !link.startsWith("https://t.me/login")) {
            activeSessionsMessageState.value = "Pautan QR Telegram tidak sah."
            return
        }
        activeSessionsLoadingState.value = true
        activeSessionsMessageState.value = "Mengesahkan peranti baharu..."
        client?.send(TdApi.ConfirmQrCodeAuthentication(link)) { result ->
            if (result is TdApi.Session) {
                activeSessionsMessageState.value = "Peranti baharu berjaya disambungkan."
                loadActiveSessions()
            } else {
                activeSessionsLoadingState.value = false
                val error = result as? TdApi.Error
                activeSessionsMessageState.value = if (error != null) "Gagal menambah peranti (${error.code}): ${error.message}" else "Gagal mengesahkan peranti baharu."
            }
        } ?: run {
            activeSessionsLoadingState.value = false
            activeSessionsMessageState.value = "TDLib belum bersedia."
        }
    }

    fun getContactJoinedNotificationsDisabled(callback: (Boolean) -> Unit) {
        client?.send(TdApi.GetOption("disable_contact_registered_notifications")) { result ->
            callback((result as? TdApi.OptionValueBoolean)?.value ?: false)
        } ?: callback(false)
    }

    fun setContactJoinedNotificationsDisabled(disabled: Boolean, callback: (Boolean) -> Unit = {}) {
        client?.send(
            TdApi.SetOption(
                "disable_contact_registered_notifications",
                TdApi.OptionValueBoolean(disabled)
            )
        ) { result ->
            callback(result is TdApi.Ok)
        } ?: callback(false)
    }

    fun logOutAccount() {
        accountActionState.value = "Sedang log keluar..."
        client?.send(TdApi.LogOut()) { result ->
            if (result is TdApi.Ok) {
                accountInfoState.value = null
                chatsState.value = emptyList()
                contactsState.value = emptyList()
                authStepState.value = "phone"
                statusState.value = "Log keluar berjaya"
            } else {
                accountActionState.value = (result as? TdApi.Error)?.let { "Gagal log keluar: ${it.message}" } ?: "Gagal log keluar."
            }
        } ?: run { accountActionState.value = "TDLib belum bersedia." }
    }

    fun updateAccountName(fullName: String) {
        val parts = fullName.trim().split(Regex("\\s+"), limit = 2)
        val first = parts.firstOrNull().orEmpty()
        val last = parts.getOrNull(1).orEmpty()
        if (first.isBlank()) { accountActionState.value = "Nama pertama tidak boleh kosong."; return }
        if (first.length > 64 || last.length > 64) { accountActionState.value = "Nama maksimum 64 aksara."; return }
        accountActionState.value = "Mengemaskini nama..."
        client?.send(TdApi.SetName(first, last)) { result ->
            if (result is TdApi.Ok) {
                accountActionState.value = "Nama berjaya dikemaskini."
                loadAccountInfo()
            } else accountActionState.value = (result as? TdApi.Error)?.let { "Gagal (${it.code}): ${it.message}" } ?: "Gagal mengemaskini nama."
        } ?: run { accountActionState.value = "TDLib belum bersedia." }
    }

    fun updateAccountBio(bio: String) {
        val value = bio.trim().replace("\\n", " ")
        if (value.length > 70) { accountActionState.value = "Bio melebihi had 70 aksara."; return }
        accountActionState.value = "Mengemaskini bio..."
        client?.send(TdApi.SetBio(value)) { result ->
            if (result is TdApi.Ok) {
                accountActionState.value = "Bio berjaya dikemaskini."
                loadAccountInfo()
            } else accountActionState.value = (result as? TdApi.Error)?.let { "Gagal (${it.code}): ${it.message}" } ?: "Gagal mengemaskini bio."
        } ?: run { accountActionState.value = "TDLib belum bersedia." }
    }

    fun updateAccountUsername(username: String) {
        val value = username.trim().removePrefix("@")
        if (value.isNotEmpty() && !Regex("^[A-Za-z][A-Za-z0-9_]{4,31}$").matches(value)) {
            accountActionState.value = "Username mesti 5–32 aksara, bermula huruf dan hanya huruf, nombor atau garis bawah."
            return
        }
        accountActionState.value = "Menyimpan username..."
        client?.send(TdApi.SetUsername(value)) { result ->
            if (result is TdApi.Ok) {
                accountActionState.value = "Username berjaya dikemaskini."
                loadAccountInfo()
            } else accountActionState.value = (result as? TdApi.Error)?.let { "Username tidak dapat digunakan: ${it.message}" } ?: "Gagal mengemaskini username."
        } ?: run { accountActionState.value = "TDLib belum bersedia." }
    }

    fun setAccountProfilePhoto(path: String) {
        if (path.isBlank() || !File(path).exists()) { accountActionState.value = "Fail gambar tidak ditemui."; return }
        accountActionState.value = "Memuat naik gambar profil..."
        client?.send(TdApi.SetProfilePhoto(TdApi.InputChatPhotoStatic(TdApi.InputFileLocal(path)), false)) { result ->
            if (result is TdApi.Ok) { accountActionState.value = "Gambar profil berjaya dikemaskini."; loadAccountInfo() }
            else accountActionState.value = (result as? TdApi.Error)?.let { "Gagal memuat naik gambar: ${it.message}" } ?: "Gagal mengemaskini gambar profil."
        } ?: run { accountActionState.value = "TDLib belum bersedia." }
    }

    fun deleteAccountProfilePhoto() {
        val photoId = accountInfoState.value?.profilePhotoId ?: 0L
        if (photoId == 0L) { accountActionState.value = "Tiada gambar profil untuk dibuang."; return }
        accountActionState.value = "Membuang gambar profil..."
        client?.send(TdApi.DeleteProfilePhoto(photoId)) { result ->
            if (result is TdApi.Ok) { accountActionState.value = "Gambar profil berjaya dibuang."; loadAccountInfo() }
            else accountActionState.value = (result as? TdApi.Error)?.let { "Gagal membuang gambar: ${it.message}" } ?: "Gagal membuang gambar profil."
        } ?: run { accountActionState.value = "TDLib belum bersedia." }
    }

    fun loadReadDatePrivacy() {
        lastSeenReadDateLoadingState.value = true
        lastSeenReadDateMessageState.value = ""
        client?.send(TdApi.GetReadDatePrivacySettings()) { result ->
            lastSeenReadDateLoadingState.value = false
            if (result is TdApi.ReadDatePrivacySettings) {
                lastSeenReadDateState.value = result.showReadDate
            } else {
                val error = result as? TdApi.Error
                lastSeenReadDateMessageState.value = if (error != null) "Gagal memuatkan Hide Read Time: ${error.message}" else "Tetapan Hide Read Time tidak dapat dimuatkan."
            }
        } ?: run {
            lastSeenReadDateLoadingState.value = false
            lastSeenReadDateMessageState.value = "TDLib belum bersedia."
        }
    }

    fun updateReadDatePrivacy(showReadDate: Boolean) {
        lastSeenReadDateLoadingState.value = true
        lastSeenReadDateMessageState.value = "Menyimpan tetapan Hide Read Time..."
        client?.send(TdApi.SetReadDatePrivacySettings(TdApi.ReadDatePrivacySettings(showReadDate))) { result ->
            lastSeenReadDateLoadingState.value = false
            if (result is TdApi.Ok) {
                lastSeenReadDateState.value = showReadDate
                lastSeenReadDateMessageState.value = "Tetapan Hide Read Time berjaya disimpan."
            } else {
                val error = result as? TdApi.Error
                lastSeenReadDateMessageState.value = if (error != null) "Gagal menyimpan Hide Read Time: ${error.message}" else "Gagal menyimpan tetapan Hide Read Time."
                loadReadDatePrivacy()
            }
        } ?: run {
            lastSeenReadDateLoadingState.value = false
            lastSeenReadDateMessageState.value = "TDLib belum bersedia."
        }
    }

    fun loadLastSeenPrivacy() {
        lastSeenPrivacyLoadingState.value = true
        lastSeenPrivacyMessageState.value = ""
        client?.send(TdApi.GetUserPrivacySettingRules(TdApi.UserPrivacySettingShowStatus())) { result ->
            lastSeenPrivacyLoadingState.value = false
            if (result is TdApi.UserPrivacySettingRules) {
                val rules = result.rules.orEmpty()
                lastSeenAllowExceptionsState.value = rules.filterIsInstance<TdApi.UserPrivacySettingRuleAllowUsers>().flatMap { it.userIds.toList() }.distinct()
                lastSeenRestrictExceptionsState.value = rules.filterIsInstance<TdApi.UserPrivacySettingRuleRestrictUsers>().flatMap { it.userIds.toList() }.distinct()
                lastSeenPrivacyState.value = when {
                    rules.any { it is TdApi.UserPrivacySettingRuleAllowAll } -> "Everyone"
                    rules.any { it is TdApi.UserPrivacySettingRuleAllowContacts } -> "Contacts"
                    else -> "Nobody"
                }
            } else {
                lastSeenPrivacyMessageState.value = (result as? TdApi.Error)?.message ?: "Tetapan privasi tidak dapat dimuatkan."
            }
        } ?: run {
            lastSeenPrivacyLoadingState.value = false
            lastSeenPrivacyMessageState.value = "TDLib belum bersedia."
        }
    }

    fun updateLastSeenPrivacy(value: String, allowIds: List<Long> = lastSeenAllowExceptionsState.value, restrictIds: List<Long> = lastSeenRestrictExceptionsState.value) {
        if (value !in listOf("Everyone", "Contacts", "Nobody")) return
        lastSeenPrivacyLoadingState.value = true
        lastSeenPrivacyMessageState.value = "Menyimpan tetapan..."
        val entries = mutableListOf<TdApi.UserPrivacySettingRule>()
        if (allowIds.isNotEmpty()) entries.add(TdApi.UserPrivacySettingRuleAllowUsers(allowIds.distinct().toLongArray()))
        if (restrictIds.isNotEmpty()) entries.add(TdApi.UserPrivacySettingRuleRestrictUsers(restrictIds.distinct().toLongArray()))
        when (value) {
            "Everyone" -> entries.add(TdApi.UserPrivacySettingRuleAllowAll())
            "Contacts" -> { entries.add(TdApi.UserPrivacySettingRuleAllowContacts()); entries.add(TdApi.UserPrivacySettingRuleRestrictAll()) }
            else -> entries.add(TdApi.UserPrivacySettingRuleRestrictAll())
        }
        client?.send(TdApi.SetUserPrivacySettingRules(TdApi.UserPrivacySettingShowStatus(), TdApi.UserPrivacySettingRules(entries.toTypedArray()))) { result ->
            lastSeenPrivacyLoadingState.value = false
            if (result is TdApi.Ok) {
                lastSeenPrivacyState.value = value
                lastSeenAllowExceptionsState.value = allowIds.distinct()
                lastSeenRestrictExceptionsState.value = restrictIds.distinct()
                lastSeenPrivacyMessageState.value = "Tetapan Last Seen & Online berjaya disimpan."
                loadLastSeenPrivacy()
            } else {
                val err = result as? TdApi.Error
                lastSeenPrivacyMessageState.value = if (err != null) "Gagal (" + err.code + "): " + err.message else "Gagal menyimpan tetapan."
            }
        } ?: run { lastSeenPrivacyLoadingState.value = false; lastSeenPrivacyMessageState.value = "TDLib belum bersedia." }
    }

    fun loadAccountInfo() {
        accountInfoLoadingState.value = true
        accountInfoErrorState.value = ""
        client?.send(TdApi.GetMe()) { result ->
            if (result is TdApi.User) {
                val name = listOf(result.firstName, result.lastName).filter { it.isNotBlank() }.joinToString(" ")
                val username = result.usernames?.activeUsernames?.firstOrNull().orEmpty()
                val phone = result.phoneNumber.orEmpty()
                val photo = result.profilePhoto
                fun publishAccount(bio: String, photoPath: String = photo?.big?.local?.path.orEmpty()) {
                    accountInfoState.value = TelegramAccountInfo(name, phone, username, bio, photoPath, photo?.id ?: 0L)
                    accountInfoLoadingState.value = false
                }
                if (photo != null && !photo.big.local.isDownloadingCompleted) {
                    client?.send(TdApi.DownloadFile(photo.big.id, 32, 0, 0, true)) { downloaded ->
                        val path = (downloaded as? TdApi.File)?.local?.path.orEmpty()
                        client?.send(TdApi.GetUserFullInfo(result.id)) { full ->
                            publishAccount((full as? TdApi.UserFullInfo)?.bio?.text.orEmpty(), path)
                            if (full is TdApi.Error) accountInfoErrorState.value = full.message
                        } ?: publishAccount("")
                    }
                } else {
                    client?.send(TdApi.GetUserFullInfo(result.id)) { full ->
                        publishAccount((full as? TdApi.UserFullInfo)?.bio?.text.orEmpty())
                        if (full is TdApi.Error) accountInfoErrorState.value = full.message
                    } ?: publishAccount("")
                }
            } else {
                accountInfoLoadingState.value = false
                accountInfoErrorState.value = (result as? TdApi.Error)?.message ?: "Maklumat akaun tidak dapat dimuatkan."
            }
        } ?: run {
            accountInfoLoadingState.value = false
            accountInfoErrorState.value = "TDLib belum bersedia."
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

    private fun callProtocol(): TdApi.CallProtocol {
        val protocol = io.github.pytgcalls.NTgCalls.getProtocol()
        return TdApi.CallProtocol(
            protocol.udp_p2p,
            protocol.udp_reflector,
            protocol.min_layer,
            protocol.max_layer,
            protocol.library_versions.toTypedArray()
        )
    }

    fun loadCallHistory(onlyMissed: Boolean = false) {
        callHistoryLoadingState.value = true
        callHistoryErrorState.value = ""
        client?.send(TdApi.SearchCallMessages("", 100, onlyMissed)) { result ->
            if (result is TdApi.FoundMessages) {
                val rows = result.messages.filterNotNull().mapNotNull { message ->
                    val content = message.content as? TdApi.MessageCall ?: return@mapNotNull null
                    val reason = content.discardReason
                    val missed = reason is TdApi.CallDiscardReasonMissed ||
                        reason is TdApi.CallDiscardReasonDeclined
                    TelegramCallHistoryRow(
                        chatId = message.chatId,
                        title = chats[message.chatId]?.title ?: "Memuatkan nama...",
                        outgoing = message.isOutgoing,
                        date = message.date,
                        durationSeconds = content.duration,
                        missed = missed,
                        video = content.isVideo
                    )
                }
                callHistoryState.value = rows
                callHistoryLoadingState.value = false
                rows.map { it.chatId }.distinct().filter { chats[it] == null }.forEach { chatId ->
                    client?.send(TdApi.GetChat(chatId)) { chatResult ->
                        if (chatResult is TdApi.Chat) {
                            chats[chatId] = chatResult
                            callHistoryState.value = callHistoryState.value.map { row ->
                                if (row.chatId == chatId) row.copy(title = chatResult.title.ifBlank { "Telegram" }) else row
                            }
                        }
                    }
                }
            } else if (result is TdApi.Error) {
                callHistoryLoadingState.value = false
                callHistoryErrorState.value = "Gagal memuatkan sejarah panggilan: ${result.message}"
            }
        } ?: run {
            callHistoryLoadingState.value = false
            callHistoryErrorState.value = "TDLib belum bersedia."
        }
    }

    fun startVoiceCallToChat(chatId: Long) {
        val existing = chats[chatId]
        if (existing != null) {
            val privateType = existing.type as? TdApi.ChatTypePrivate
            val userId = privateType?.userId
            if (userId == null || userId == 0L) {
                voiceCallErrorState.value = "Panggilan suara hanya tersedia untuk chat peribadi."
                return
            }
            startVoiceCallToUser(userId)
        } else {
            client?.send(TdApi.GetChat(chatId)) { result ->
                if (result is TdApi.Chat) {
                    chats[chatId] = result
                    val privateType = result.type as? TdApi.ChatTypePrivate
                    val userId = privateType?.userId
                    if (userId != null && userId != 0L) startVoiceCallToUser(userId)
                    else voiceCallErrorState.value = "Panggilan suara hanya tersedia untuk chat peribadi."
                } else if (result is TdApi.Error) {
                    voiceCallErrorState.value = "Chat tidak dapat dibuka: ${result.message}"
                }
            } ?: run { voiceCallErrorState.value = "TDLib belum bersedia." }
        }
    }

    fun startContactCall(userId: Long, isVideo: Boolean = false) {
        startVoiceCallToUser(userId, isVideo)
    }

    private fun startVoiceCallToUser(userId: Long, isVideo: Boolean = false) {
        if (voiceCallState.value != null) {
            voiceCallErrorState.value = "Panggilan lain masih aktif."
            return
        }
        voiceCallErrorState.value = ""
        client?.send(TdApi.CreateCall(userId, callProtocol(), isVideo)) { result ->
            if (result is TdApi.Error) {
                voiceCallErrorState.value = "Gagal memulakan panggilan (${result.code}): ${result.message}"
            }
        } ?: run { voiceCallErrorState.value = "TDLib belum bersedia." }
    }

    fun startVoiceCall(isVideo: Boolean = false) {
        val chatId = activeChatIdState.value ?: return
        val chat = chats[chatId]
        val privateType = chat?.type as? TdApi.ChatTypePrivate
        val userId = privateType?.userId
        if (userId == null || userId == 0L) {
            voiceCallErrorState.value = "Panggilan suara hanya tersedia untuk chat peribadi buat masa ini."
            return
        }
        if (voiceCallState.value != null) {
            voiceCallErrorState.value = "Panggilan lain masih aktif."
            return
        }
        voiceCallErrorState.value = ""
        client?.send(TdApi.CreateCall(userId, callProtocol(), isVideo)) { result ->
            if (result is TdApi.Error) {
                voiceCallErrorState.value = "Gagal memulakan panggilan (${result.code}): ${result.message}"
            } else {
                voiceCallErrorState.value = ""
            }
        } ?: run { voiceCallErrorState.value = "TDLib belum bersedia." }
    }

    fun acceptVoiceCall() {
        val call = activeVoiceCall ?: return
        voiceCallErrorState.value = ""
        client?.send(TdApi.AcceptCall(call.id, callProtocol())) { result ->
            if (result is TdApi.Error) {
                voiceCallErrorState.value = "Gagal menjawab panggilan (${result.code}): ${result.message}"
            }
        }
    }

    fun declineVoiceCall() {
        val call = activeVoiceCall ?: return
        client?.send(TdApi.DiscardCall(call.id, false, null, 0, false, 0)) { result ->
            if (result is TdApi.Error) voiceCallErrorState.value = "Gagal menolak panggilan: ${result.message}"
        }
    }

    fun endVoiceCall() {
        val call = activeVoiceCall ?: return
        voiceEngine?.stop()
        voiceEngine = null
        client?.send(TdApi.DiscardCall(call.id, false, null, 0, false, 0)) { result ->
            if (result is TdApi.Error) voiceCallErrorState.value = "Gagal menamatkan panggilan: ${result.message}"
        }
    }

    fun attachRemoteVideoRenderer(renderer: org.webrtc.TextureViewRenderer?) { voiceEngine?.attachRemoteVideoRenderer(renderer) }

    fun setVoiceCallCameraEnabled(enabled: Boolean) {
        try {
            voiceEngine?.setCameraEnabled(enabled)
        } catch (error: Throwable) {
            voiceCallErrorState.value = "Kamera: " + (error.message ?: "ralat")
        }
    }

    fun switchVoiceCallCamera() {
        try {
            voiceEngine?.switchCamera()
        } catch (error: Throwable) {
            voiceCallErrorState.value = "Kamera: " + (error.message ?: "ralat")
        }
    }

    fun setVoiceCallMuted(muted: Boolean) {
        try {
            voiceEngine?.setMuted(muted)
        } catch (error: Throwable) {
            voiceCallErrorState.value = "Tidak dapat menukar mikrofon: ${error.message ?: "ralat"}"
        }
    }

    private fun handleCallUpdate(call: TdApi.Call) {
        activeVoiceCall = call
        when (val state = call.state) {
            is TdApi.CallStatePending -> {
                voiceCallState.value = TelegramVoiceCall(
                    call.id, call.userId, call.isOutgoing,
                    if (call.isOutgoing) {
                        if (state.isReceived) "Berdering..." else "Memanggil..."
                    } else "Panggilan masuk",
                    isVideo = call.isVideo
                )
                if (!call.isOutgoing) {
                    val callerName = chats.values.firstOrNull {
                        (it.type as? TdApi.ChatTypePrivate)?.userId == call.userId
                    }?.title ?: "Panggilan Telegram"
                    appContext?.let {
                        IncomingCallNotifier.show(it, call.id, callerName, call.isVideo)
                    }
                }
            }
            is TdApi.CallStateExchangingKeys -> {
                IncomingCallNotifier.cancel(appContext)
                voiceCallState.value = TelegramVoiceCall(call.id, call.userId, call.isOutgoing, "Menyediakan sambungan...", isVideo = call.isVideo)
            }
            is TdApi.CallStateReady -> {
                try {
                    if (voiceEngine == null) {
                        voiceEngine = NtChatVoipEngine(
                            onSignalingData = { data ->
                                client?.send(TdApi.SendCallSignalingData(call.id, data)) { result ->
                                    if (result is TdApi.Error) voiceCallErrorState.value = "Isyarat keluar gagal: ${result.message}"
                                }
                            },
                            onConnectionChanged = { connected ->
                                val current = voiceCallState.value
                                if (current?.id == call.id) {
                                    voiceCallState.value = current.copy(
                                        status = if (connected) "Panggilan bersambung" else "Menyambung...",
                                        connected = connected
                                    )
                                }
                            }
                        )
                        voiceEngine?.start(call, state) { available ->
                            android.os.Handler(android.os.Looper.getMainLooper()).post {
                                if (activeVoiceCall?.id == call.id) remoteVideoAvailableState.value = available
                            }
                        }
                    }
                    voiceCallState.value = TelegramVoiceCall(call.id, call.userId, call.isOutgoing, "Menyambung...", isVideo = call.isVideo)
                } catch (error: Throwable) {
                    voiceCallErrorState.value = "Enjin audio gagal dimulakan: ${error.message ?: error.javaClass.simpleName}"
                    voiceCallState.value = TelegramVoiceCall(call.id, call.userId, call.isOutgoing, "Gagal menyambung", error = voiceCallErrorState.value)
                    voiceEngine?.stop()
                    voiceEngine = null
                }
            }
            is TdApi.CallStateHangingUp -> {
                voiceCallState.value = TelegramVoiceCall(call.id, call.userId, call.isOutgoing, "Menamatkan panggilan...", isVideo = call.isVideo)
            }
            is TdApi.CallStateDiscarded -> {
                IncomingCallNotifier.cancel(appContext)
                voiceEngine?.stop()
                voiceEngine = null
                activeVoiceCall = null
                remoteVideoAvailableState.value = false
                voiceCallState.value = null
            }
            is TdApi.CallStateError -> {
                IncomingCallNotifier.cancel(appContext)
                voiceEngine?.stop()
                voiceEngine = null
                activeVoiceCall = null
                remoteVideoAvailableState.value = false
                val message = state.error?.message ?: "Panggilan gagal."
                voiceCallErrorState.value = message
                voiceCallState.value = null
            }
        }
    }


}
