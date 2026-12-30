package com.ntuser.ntchat

import org.drinkless.tdlib.TdApi

import android.os.Bundle
import android.app.Activity
import android.os.Build
import org.json.JSONObject
import android.util.Base64
import android.content.Intent
import android.content.ClipData
import android.content.ClipboardManager
import android.os.SystemClock
import android.content.pm.PackageManager
import android.content.pm.ShortcutInfo
import android.content.pm.ShortcutManager
import android.graphics.drawable.Icon as AndroidIcon
import android.net.Uri
import android.graphics.BitmapFactory
import android.media.AudioManager
import android.media.MediaPlayer
import android.media.MediaRecorder
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.Manifest
import android.widget.MediaController
import android.widget.VideoView
import org.webrtc.TextureViewRenderer
import org.webrtc.RendererCommon
import io.github.pytgcalls.devices.JavaVideoCapturerModule
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import kotlin.math.roundToInt
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.InsertDriveFile
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.GroupAdd
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Security

import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.filled.VideocamOff
import androidx.compose.material.icons.filled.FlipCameraAndroid
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Calendar
import java.util.Locale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.collect
import androidx.compose.runtime.snapshotFlow
import kotlinx.coroutines.withContext
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay


internal var AppBackground by mutableStateOf(Color(0xFF0B1220))
internal var PanelColor by mutableStateOf(Color(0xFF17202E))
internal var AccentColor by mutableStateOf(Color(0xFF25A8E0))
internal var MutedText by mutableStateOf(Color(0xFF91A4BC))
internal var ThemeText by mutableStateOf(Color.White)
private var ThemePanelAlt by mutableStateOf(Color(0xFF202B3B))
private var ThemeOutline by mutableStateOf(Color(0xFF52647D))
private var ThemeDivider by mutableStateOf(Color(0xFF293A52))
private var ThemeAvatar by mutableStateOf(Color(0xFF263B55))
private var ThemeSelected by mutableStateOf(Color(0xFF173B55))
private var IsLightAppearance by mutableStateOf(false)
private var AnimationMode by mutableStateOf("standard")

private data class NtChatThemePreset(
    val id: String,
    val name: String,
    val accent: Color,
    val darkBackground: Color,
    val darkPanel: Color,
    val darkPanelAlt: Color
)

private val NtChatThemePresets = listOf(
    NtChatThemePreset("ocean", "Ocean Blue", Color(0xFF25A8E0), Color(0xFF0B1420), Color(0xFF172638), Color(0xFF203449)),
    NtChatThemePreset("purple", "Royal Purple", Color(0xFFB18AFF), Color(0xFF14111F), Color(0xFF211C30), Color(0xFF302844)),
    NtChatThemePreset("emerald", "Emerald Green", Color(0xFF35C99A), Color(0xFF0D1917), Color(0xFF192A25), Color(0xFF263C34)),
    NtChatThemePreset("rose", "Rose Pink", Color(0xFFFF82B5), Color(0xFF1B121A), Color(0xFF2A202B), Color(0xFF3B2B3A)),
    NtChatThemePreset("sunset", "Sunset Orange", Color(0xFFFFA45C), Color(0xFF1C1510), Color(0xFF2B241D), Color(0xFF3D3024)),
    NtChatThemePreset("teal", "Teal", Color(0xFF42D2C5), Color(0xFF0D191D), Color(0xFF192B30), Color(0xFF263E43)),
    NtChatThemePreset("amoled", "AMOLED Black", Color(0xFF42BFFF), Color(0xFF000000), Color(0xFF101010), Color(0xFF1B1B1B))
)


@Composable
private fun AnimatedPressSurface(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val duration = when (AnimationMode) {
        "off" -> 0
        "subtle" -> 90
        "dynamic" -> 190
        else -> 140
    }
    val pressedScale = when (AnimationMode) {
        "off" -> 1f
        "subtle" -> 0.985f
        "dynamic" -> 0.955f
        else -> 0.97f
    }
    val scale by animateFloatAsState(
        targetValue = if (pressed) pressedScale else 1f,
        animationSpec = tween(durationMillis = duration),
        label = "surfacePressScale"
    )
    Box(
        modifier = modifier
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .clickable(interactionSource = interactionSource, indication = null, onClick = onClick)
    ) {
        content()
    }
}

@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
private fun AnimatedPressIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onLongClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val duration = when (AnimationMode) {
        "off" -> 0
        "subtle" -> 90
        "dynamic" -> 190
        else -> 140
    }
    val pressedScale = when (AnimationMode) {
        "off" -> 1f
        "subtle" -> 0.96f
        "dynamic" -> 0.88f
        else -> 0.92f
    }
    val scale by animateFloatAsState(
        targetValue = if (pressed && enabled) pressedScale else 1f,
        animationSpec = tween(durationMillis = duration),
        label = "iconButtonPressScale"
    )
    if (onLongClick == null) {
        IconButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            interactionSource = interactionSource
        ) {
            Box(Modifier.graphicsLayer {
                scaleX = scale
                scaleY = scale
            }) {
                content()
            }
        }
    } else {
        Box(
            modifier = modifier.combinedClickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                onClick = onClick,
                onLongClick = onLongClick
            ),
            contentAlignment = Alignment.Center
        ) {
            Box(Modifier.graphicsLayer {
                scaleX = scale
                scaleY = scale
            }) {
                content()
            }
        }
    }
}

@Composable
private fun AnimatedSettingSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val duration = when (AnimationMode) {
        "off" -> 0
        "subtle" -> 110
        "dynamic" -> 220
        else -> 160
    }
    val scale by animateFloatAsState(
        targetValue = if (checked) 1.04f else 1f,
        animationSpec = tween(durationMillis = duration),
        label = "settingSwitchScale"
    )
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier.graphicsLayer { scaleX = scale; scaleY = scale }
    )
}

private fun applyNtChatTheme(preset: NtChatThemePreset, lightMode: Boolean = IsLightAppearance) {
    IsLightAppearance = lightMode
    AccentColor = preset.accent
    if (lightMode) {
        AppBackground = Color(0xFFF3F5F9)
        PanelColor = Color(0xFFFFFFFF)
        ThemePanelAlt = Color(0xFFF0F3F8)
        ThemeText = Color(0xFF182230)
        MutedText = Color(0xFF68758A)
        ThemeOutline = Color(0xFFD2D9E4)
        ThemeDivider = Color(0xFFE6EAF0)
        ThemeAvatar = Color(0xFFE7EDF5)
        ThemeSelected = preset.accent.copy(alpha = 0.16f)
    } else {
        // Neutral charcoal surfaces keep the dark UI consistent across every accent theme.
        AppBackground = Color(0xFF101216)
        PanelColor = Color(0xFF191C22)
        ThemePanelAlt = Color(0xFF232730)
        ThemeText = Color(0xFFF4F6FA)
        MutedText = Color(0xFFA0A6B2)
        ThemeOutline = Color(0xFF3A404B)
        ThemeDivider = Color(0xFF2B3039)
        ThemeAvatar = Color(0xFF292E38)
        ThemeSelected = preset.accent.copy(alpha = 0.20f)
    }
}


private fun messageBubbleShape(style: String, outgoing: Boolean = false): Shape {
    return when (style) {
        "pill", "split_pill" -> RoundedCornerShape(50)
        "squircle", "glass" -> RoundedCornerShape(26.dp)
        "grouped" -> RoundedCornerShape(
            topStart = 16.dp, topEnd = 16.dp,
            bottomEnd = if (outgoing) 4.dp else 16.dp,
            bottomStart = if (outgoing) 16.dp else 4.dp
        )
        "speech" -> GenericShape { size, _ ->
            val w = size.width; val h = size.height
            moveTo(14f, 0f); lineTo(w - 14f, 0f); quadraticBezierTo(w, 0f, w, 14f)
            lineTo(w, h - 14f); quadraticBezierTo(w, h, w - 14f, h)
            if (outgoing) { lineTo(25f, h); lineTo(15f, h + 9f); lineTo(17f, h) }
            else { lineTo(14f, h); lineTo(3f, h + 9f); lineTo(8f, h) }
            lineTo(14f, h); quadraticBezierTo(0f, h, 0f, h - 14f)
            lineTo(0f, 14f); quadraticBezierTo(0f, 0f, 14f, 0f); close()
        }
        "chamfer", "corner_cut" -> GenericShape { size, _ ->
            val w = size.width; val h = size.height; val c = if (style == "corner_cut") 22f else 12f
            moveTo(c, 0f); lineTo(w, 0f); lineTo(w, h - c); lineTo(w - c, h); lineTo(0f, h); lineTo(0f, c); close()
        }
        "ticket", "stamp" -> GenericShape { size, _ ->
            val w = size.width; val h = size.height
            moveTo(10f, 0f); lineTo(w - 10f, 0f); quadraticBezierTo(w, 0f, w, 10f)
            lineTo(w, h * .38f); quadraticBezierTo(w - 10f, h * .5f, w, h * .62f)
            lineTo(w, h - 10f); quadraticBezierTo(w, h, w - 10f, h)
            lineTo(10f, h); quadraticBezierTo(0f, h, 0f, h - 10f)
            lineTo(0f, h * .62f); quadraticBezierTo(10f, h * .5f, 0f, h * .38f)
            lineTo(0f, 10f); quadraticBezierTo(0f, 0f, 10f, 0f); close()
        }
        "hexagon", "diamond", "octagon", "chevron" -> GenericShape { size, _ ->
            val w = size.width; val h = size.height
            when (style) {
                "hexagon" -> { moveTo(w * .18f, 0f); lineTo(w * .82f, 0f); lineTo(w, h * .5f); lineTo(w * .82f, h); lineTo(w * .18f, h); lineTo(0f, h * .5f) }
                "diamond" -> { moveTo(w * .5f, 0f); lineTo(w, h * .5f); lineTo(w * .5f, h); lineTo(0f, h * .5f) }
                "octagon" -> { moveTo(w * .25f, 0f); lineTo(w * .75f, 0f); lineTo(w, h * .25f); lineTo(w, h * .75f); lineTo(w * .75f, h); lineTo(w * .25f, h); lineTo(0f, h * .75f); lineTo(0f, h * .25f) }
                else -> { moveTo(0f, 0f); lineTo(w * .78f, 0f); lineTo(w, h * .5f); lineTo(w * .78f, h); lineTo(0f, h); lineTo(w * .2f, h * .5f) }
            }; close()
        }
        "zigzag", "scalloped" -> GenericShape { size, _ ->
            val w = size.width; val h = size.height
            moveTo(0f, 8f)
            var x = 0f
            while (x < w) { lineTo((x + 8f).coerceAtMost(w), if (style == "zigzag") 0f else 5f); lineTo((x + 16f).coerceAtMost(w), 8f); x += 16f }
            lineTo(w, h - 8f); x = w
            while (x > 0f) { lineTo((x - 8f).coerceAtLeast(0f), h); lineTo((x - 16f).coerceAtLeast(0f), h - 8f); x -= 16f }
            close()
        }
        "cloud", "blob", "teardrop" -> GenericShape { size, _ ->
            val w = size.width; val h = size.height
            if (style == "teardrop") {
                moveTo(w * .5f, 0f); cubicTo(w * .8f, h * .28f, w, h * .55f, w * .82f, h * .8f)
                cubicTo(w * .62f, h * 1.05f, w * .22f, h * 1.02f, w * .1f, h * .76f)
                cubicTo(-w * .05f, h * .48f, w * .22f, h * .18f, w * .5f, 0f)
            } else if (style == "cloud") {
                moveTo(w * .2f, h * .78f); cubicTo(-w * .02f, h * .7f, 0f, h * .4f, w * .2f, h * .38f)
                cubicTo(w * .22f, h * .08f, w * .55f, h * .08f, w * .62f, h * .3f)
                cubicTo(w * .9f, h * .15f, w * 1.05f, h * .45f, w * .86f, h * .62f)
                cubicTo(w * 1.02f, h * .9f, w * .72f, h * 1.02f, w * .56f, h * .82f)
                cubicTo(w * .4f, h * 1.02f, w * .22f, h * .98f, w * .2f, h * .78f)
            } else {
                moveTo(w * .08f, h * .2f); cubicTo(w * .35f, -h * .05f, w * .58f, h * .18f, w * .78f, h * .08f)
                cubicTo(w * 1.08f, h * .3f, w * .88f, h * .55f, w * .98f, h * .78f)
                cubicTo(w * .72f, h * 1.08f, w * .48f, h * .82f, w * .28f, h * .98f)
                cubicTo(-w * .02f, h * .78f, w * .18f, h * .48f, w * .08f, h * .2f)
            }; close()
        }
        "folder" -> GenericShape { size, _ ->
            val w = size.width; val h = size.height
            moveTo(0f, 12f); lineTo(w * .28f, 12f); lineTo(w * .38f, 0f); lineTo(w * .68f, 0f)
            lineTo(w * .76f, 12f); lineTo(w - 10f, 12f); quadraticBezierTo(w, 12f, w, 22f)
            lineTo(w, h - 10f); quadraticBezierTo(w, h, w - 10f, h); lineTo(10f, h)
            quadraticBezierTo(0f, h, 0f, h - 10f); close()
        }
        "bracket" -> GenericShape { size, _ ->
            val w = size.width; val h = size.height
            moveTo(14f, 0f); lineTo(0f, 0f); lineTo(0f, h); lineTo(14f, h)
            lineTo(14f, h - 7f); lineTo(7f, h - 7f); lineTo(7f, 7f); lineTo(14f, 7f)
            lineTo(w - 14f, 7f); lineTo(w - 7f, 7f); lineTo(w - 7f, h - 7f); lineTo(w - 14f, h - 7f)
            lineTo(w, h); lineTo(w, 0f); lineTo(w - 14f, 0f); close()
        }
        "offset", "postit", "terminal", "envelope", "ribbon" -> RoundedCornerShape(7.dp)
        "underline", "floating", "cutout" -> RoundedCornerShape(0.dp)
        "double_border", "neon", "split_tone", "inset" -> RoundedCornerShape(16.dp)
        else -> RoundedCornerShape(16.dp)
    }
}

private fun isEmojiOnlyMessageText(text: String): Boolean {
    if (text.isBlank()) return false
    val points = text.codePoints().toArray()
    val hasEmoji = points.any { it in 0x1F000..0x1FAFF || it in 0x2600..0x27BF }
    if (!hasEmoji) return false
    return points.all { point ->
        val type = Character.getType(point)
        Character.isWhitespace(point) ||
            type == Character.OTHER_SYMBOL.toInt() ||
            type == Character.MODIFIER_SYMBOL.toInt() ||
            type == Character.NON_SPACING_MARK.toInt() ||
            type == Character.ENCLOSING_MARK.toInt() ||
            type == Character.FORMAT.toInt() ||
            point in 0x1F3FB..0x1F3FF ||
            point in 0xE0020..0xE007F
    }
}

@Composable
private fun AnimatedWebmStickerPreview(path: String) {
    val context = LocalContext.current
    val player = remember(path) {
        androidx.media3.exoplayer.ExoPlayer.Builder(context).build().apply {
            repeatMode = androidx.media3.common.Player.REPEAT_MODE_ONE
            setMediaItem(androidx.media3.common.MediaItem.fromUri(Uri.fromFile(java.io.File(path))))
            playWhenReady = true
            prepare()
        }
    }
    DisposableEffect(player) {
        onDispose { player.release() }
    }
    AndroidView(
        factory = { viewContext ->
            androidx.media3.ui.PlayerView(viewContext).apply {
                useController = false
                this.player = player
            }
        },
        update = { it.player = player },
        modifier = Modifier.fillMaxSize()
    )
}

@Composable
private fun StickerSetCoverPreview(set: TelegramStickerSetBrowseRow) {
    val path = set.previewPath
    val bitmap by produceState<android.graphics.Bitmap?>(initialValue = null, path) {
        value = if (path.isNullOrBlank() || set.previewFormat != "static") null
        else withContext(Dispatchers.IO) { BitmapFactory.decodeFile(path) }
    }
    Box(Modifier.size(52.dp), contentAlignment = Alignment.Center) {
        if (!path.isNullOrBlank() && set.previewFormat == "webm") {
            AnimatedWebmStickerPreview(path)
        } else if (!path.isNullOrBlank() && set.previewFormat == "tgs") {
            AnimatedTgsStickerPreview(path)
        } else if (bitmap != null) {
            Image(bitmap = bitmap!!.asImageBitmap(), contentDescription = set.title, modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Fit)
        } else {
            Text(if (set.animated) "🎞️" else "🎨", fontSize = 25.sp)
        }
    }
}

@Composable
private fun AnimatedTgsStickerPreview(path: String) {
    val context = LocalContext.current
    val jsonPath by produceState<String?>(initialValue = null, path) {
        value = withContext(Dispatchers.IO) {
            runCatching {
                val source = java.io.File(path)
                if (!source.exists() || source.length() <= 0L) return@runCatching null
                val target = java.io.File(context.cacheDir, "ntchat_tgs_${path.hashCode()}.json")
                if (!target.exists() || target.length() <= 0L) {
                    java.io.FileInputStream(source).use { raw ->
                        val input = java.io.BufferedInputStream(raw)
                        input.mark(2)
                        val first = input.read()
                        val second = input.read()
                        input.reset()
                        target.outputStream().use { output ->
                            if (first == 0x1f && second == 0x8b) java.util.zip.GZIPInputStream(input).use { it.copyTo(output) }
                            else input.use { it.copyTo(output) }
                        }
                    }
                }
                target.absolutePath.takeIf { target.exists() && target.length() > 0L }
            }.getOrNull()
        }
    }
    if (jsonPath != null) {
        val composition by com.airbnb.lottie.compose.rememberLottieComposition(com.airbnb.lottie.compose.LottieCompositionSpec.File(jsonPath!!))
        com.airbnb.lottie.compose.LottieAnimation(composition = composition, iterations = com.airbnb.lottie.compose.LottieConstants.IterateForever, modifier = Modifier.fillMaxSize())
    } else CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp, color = AccentColor)
}
class MainActivity : ComponentActivity() {
    private var passcodeLocked by mutableStateOf(false)
    private var lockOnNextStart = false
    private var pendingNotificationAnswer by mutableStateOf<Int?>(null)
    private var pendingTelegramLink by mutableStateOf<String?>(null)
    private var pendingChatShortcutId by mutableStateOf<Long?>(null)

    private fun handleChatShortcutIntent(source: Intent?) {
        if (source?.action != "com.ntuser.ntchat.OPEN_CHAT_SHORTCUT") return
        pendingChatShortcutId = source.getLongExtra("chat_id", 0L).takeIf { it != 0L }
        source.action = null
    }

    private fun handleTelegramLinkIntent(source: Intent?) {
        if (source?.action != Intent.ACTION_VIEW) return
        val uri = source.data ?: return
        val host = uri.host?.lowercase(Locale.ROOT).orEmpty()
        if (host == "t.me" || host == "www.t.me" || host == "m.t.me" || host == "telegram.me" || host == "www.telegram.me" || uri.scheme == "tg") {
            pendingTelegramLink = uri.toString()
            source.data = null
            source.action = null
        }
    }

    private fun readCallAction(intent: android.content.Intent?) {
        if (intent?.action == IncomingCallNotifier.ACTION_ANSWER) {
            pendingNotificationAnswer = intent.getIntExtra("call_id", -1).takeIf { it >= 0 }
        }
        if (intent?.action == IncomingCallNotifier.ACTION_SHOW ||
            intent?.action == IncomingCallNotifier.ACTION_ANSWER
        ) {
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O_MR1) {
                setShowWhenLocked(true)
                setTurnScreenOn(true)
            } else {
                @Suppress("DEPRECATION")
                window.addFlags(
                    android.view.WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
                        android.view.WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON
                )
            }
        }
    }

    private fun handleMiniAppShortcutIntent(source: android.content.Intent?) {
        if (source?.action != "com.ntuser.ntchat.OPEN_MINI_APP_SHORTCUT") return
        val url = source.getStringExtra("mini_app_url").orEmpty()
        val chatId = source.getLongExtra("mini_app_chat_id", 0L)
        val botUserId = source.getLongExtra("mini_app_bot_user_id", 0L)
        val buttonText = source.getStringExtra("mini_app_button_text").orEmpty()
        val uri = Uri.parse(url)
        if (uri.scheme == "https" && !uri.host.isNullOrBlank() && chatId != 0L && botUserId != 0L) {
            TdLibEngine.pendingMiniAppShortcutState.value = MiniAppShortcutRequest(url, buttonText, chatId, botUserId)
        } else {
            android.widget.Toast.makeText(this, "Pintasan Mini App tidak sah.", android.widget.Toast.LENGTH_LONG).show()
        }
        source.action = null
    }

    override fun onStart() {
        super.onStart()
        if (lockOnNextStart && NtPasscodeStore.isEnabled(this)) passcodeLocked = true
        lockOnNextStart = false
    }

    override fun onStop() {
        if (NtPasscodeStore.isEnabled(this)) lockOnNextStart = true
        super.onStop()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        passcodeLocked = NtPasscodeStore.isEnabled(this)
        readCallAction(intent)
        handleMiniAppShortcutIntent(intent)
        handleChatShortcutIntent(intent)
        handleTelegramLinkIntent(intent)
        if (android.os.Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 4102)
        }
        TdLibEngine.start(applicationContext)
        setContent {
            MaterialTheme(
                colorScheme = if (IsLightAppearance) lightColorScheme(
                    primary = AccentColor,
                    secondary = AccentColor,
                    background = AppBackground,
                    surface = PanelColor,
                    onPrimary = Color.White,
                    onSecondary = Color.White,
                    onBackground = ThemeText,
                    onSurface = ThemeText,
                    surfaceVariant = ThemePanelAlt,
                    onSurfaceVariant = MutedText,
                    outline = ThemeOutline
                ) else darkColorScheme(
                    primary = AccentColor,
                    secondary = AccentColor,
                    background = AppBackground,
                    surface = PanelColor,
                    onPrimary = Color.White,
                    onSecondary = Color.White,
                    onBackground = ThemeText,
                    onSurface = ThemeText,
                    surfaceVariant = ThemePanelAlt,
                    onSurfaceVariant = MutedText,
                    outline = ThemeOutline
                )
            ) {
                NtChatApp(
                    autoAnswerCallId = pendingNotificationAnswer,
                    onAutoAnswerHandled = { pendingNotificationAnswer = null },
                    pendingTelegramLink = pendingTelegramLink,
                    onTelegramLinkHandled = { pendingTelegramLink = null },
                    pendingChatShortcutId = pendingChatShortcutId,
                    onChatShortcutHandled = { pendingChatShortcutId = null },
                    isPasscodeLocked = passcodeLocked,
                    onPasscodeUnlocked = { passcodeLocked = false }
                )
            }
        }
    }

    override fun onNewIntent(intent: android.content.Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        readCallAction(intent)
        handleMiniAppShortcutIntent(intent)
        handleChatShortcutIntent(intent)
        handleTelegramLinkIntent(intent)
    }
}

@Composable
private fun NtChatApp(
    autoAnswerCallId: Int?,
    onAutoAnswerHandled: () -> Unit,
    pendingTelegramLink: String?,
    onTelegramLinkHandled: () -> Unit,
    pendingChatShortcutId: Long?,
    onChatShortcutHandled: () -> Unit,
    isPasscodeLocked: Boolean,
    onPasscodeUnlocked: () -> Unit
) {
    val tdlibStatus by TdLibEngine.statusState
    val authStep by TdLibEngine.authStepState
    val authError by TdLibEngine.errorState
    val appContext = LocalContext.current
    var selectedTab by remember { mutableIntStateOf(0) }
    val languagePrefs = remember { appContext.getSharedPreferences("ntchat_language", android.content.Context.MODE_PRIVATE) }
    var appLanguage by remember { mutableStateOf(languagePrefs.getString("language", "ms") ?: "ms") }
    val chatListPrefs = remember { appContext.getSharedPreferences("ntchat_chat_settings", android.content.Context.MODE_PRIVATE) }
    var chatListLines by remember { mutableIntStateOf(chatListPrefs.getInt("chat_list_lines", 2).coerceIn(2, 3)) }
    var openChatId by remember { mutableStateOf<Long?>(null) }
    var showStoryList by remember { mutableStateOf(false) }
    LaunchedEffect(showStoryList) {
        if (showStoryList) {
            delay(18000L)
            showStoryList = false
        }
    }
    val storyChats by TdLibEngine.storyChatsState
    val storyChatsLoading by TdLibEngine.storyChatsLoadingState
    val storyView by TdLibEngine.storyViewState
    val storyViewLoading by TdLibEngine.storyViewLoadingState
    val storyDownloadProgress by TdLibEngine.storyDownloadProgressState
    var storyDraftPath by remember { mutableStateOf<String?>(null) }
    var storySourcePhotoPath by remember { mutableStateOf<String?>(null) }
    var storyEditorOpen by remember { mutableStateOf(false) }
    var storyEditorStage by remember { mutableStateOf("edit") }
    var storyProgressMessage by remember { mutableStateOf("") }
    var storyDraftIsVideo by remember { mutableStateOf(false) }
    var storyCreateWithMusic by remember { mutableStateOf(false) }
    var storyDraftAudioPath by remember { mutableStateOf<String?>(null) }
    var storyComposerBusy by remember { mutableStateOf(false) }
    var storyPrivacyMode by remember { mutableStateOf("contacts") }
    var storyPrivacyExpanded by remember { mutableStateOf(false) }
    var showStoryCreateMenu by remember { mutableStateOf(false) }
    var storyDraftCaption by remember { mutableStateOf("") }
    var storyDraftOverlay by remember { mutableStateOf("") }
    var showStoryDeleteConfirm by remember { mutableStateOf(false) }
    var showStoryToolsDialog by remember { mutableStateOf(false) }
    var showStoryViewersDialog by remember { mutableStateOf(false) }
    var storyAlbumName by remember { mutableStateOf("") }
    var storyLinkLabel by remember { mutableStateOf("") }
    var storyLinkUrl by remember { mutableStateOf("") }
    var storyMusicPath by remember { mutableStateOf<String?>(null) }
    var storyDrawingEnabled by remember { mutableStateOf(false) }
    val storyDrawingPoints = remember { mutableStateListOf<Offset>() }
    var showStoryStatsDialog by remember { mutableStateOf(false) }
    var showStoryForwardDialog by remember { mutableStateOf(false) }
    val storyStatistics by TdLibEngine.storyStatisticsState
    val storyInteractions by TdLibEngine.storyInteractionsState
    val storyInteractionsCount by TdLibEngine.storyInteractionsCountState
    val storyArchive by TdLibEngine.storyArchiveState
    val storyAlbums by TdLibEngine.storyAlbumsState
    var storyPosting by remember { mutableStateOf(false) }
    var storyEditorError by remember { mutableStateOf("") }
    var storyPreviewVideoView by remember { mutableStateOf<VideoView?>(null) }
    val incomingCall by TdLibEngine.voiceCallState
    val storyPhotoPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            runCatching {
                val storyFile = java.io.File.createTempFile("ntchat_story_", ".jpg", appContext.cacheDir)
                appContext.contentResolver.openInputStream(uri)?.use { input ->
                    storyFile.outputStream().use { output -> input.copyTo(output) }
                } ?: throw IllegalStateException("Fail gambar tidak dapat dibaca.")
                storyDraftPath = storyFile.absolutePath
                if (storyCreateWithMusic) storySourcePhotoPath = storyFile.absolutePath
                storyDraftCaption = ""
                storyDraftOverlay = ""
            }.onFailure {
                android.widget.Toast.makeText(appContext, "Gagal menyediakan Story: ${it.message ?: "ralat"}", android.widget.Toast.LENGTH_LONG).show()
            }
        }
    }
    val storyMusicPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            runCatching {
                val musicFile = java.io.File.createTempFile("ntchat_story_music_", ".m4a", appContext.cacheDir)
                appContext.contentResolver.openInputStream(uri)?.use { input -> musicFile.outputStream().use { output -> input.copyTo(output) } }
                    ?: throw IllegalStateException("Fail muzik tidak dapat dibaca.")
                val retriever = android.media.MediaMetadataRetriever()
                val durationMs = try {
                    retriever.setDataSource(musicFile.absolutePath)
                    retriever.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull() ?: 0L
                } finally { retriever.release() }
                if (durationMs <= 0L || durationMs > 60000L) throw IllegalArgumentException("Pilih muzik yang berdurasi tidak melebihi 60 saat.")
                storyMusicPath = musicFile.absolutePath
            }.onFailure { android.widget.Toast.makeText(appContext, "Gagal membaca muzik: " + (it.message ?: "ralat"), android.widget.Toast.LENGTH_LONG).show() }
        }
    }
    val storyAudioPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            runCatching {
                val mime = appContext.contentResolver.getType(uri).orEmpty()
                val extension = when {
                    mime.contains("mpeg") -> ".mp3"
                    mime.contains("aac") -> ".aac"
                    mime.contains("mp4") || mime.contains("m4a") -> ".m4a"
                    mime.contains("wav") -> ".wav"
                    else -> ".audio"
                }
                val audioFile = java.io.File.createTempFile("ntchat_story_audio_", extension, appContext.cacheDir)
                appContext.contentResolver.openInputStream(uri)?.use { input ->
                    audioFile.outputStream().use { output -> input.copyTo(output) }
                } ?: throw IllegalStateException("Fail muzik tidak dapat dibaca.")
                storyDraftAudioPath = audioFile.absolutePath
            }.onFailure {
                android.widget.Toast.makeText(appContext, "Gagal membaca muzik: ${it.message ?: "ralat"}", android.widget.Toast.LENGTH_LONG).show()
            }
        }
    }
    val storyVideoPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            runCatching {
                val storyFile = java.io.File.createTempFile("ntchat_story_video_", ".mp4", appContext.cacheDir)
                appContext.contentResolver.openInputStream(uri)?.use { input -> storyFile.outputStream().use { output -> input.copyTo(output) } }
                    ?: throw IllegalStateException("Tidak dapat membaca video.")
                storyDraftPath = storyFile.absolutePath
                storyDraftIsVideo = true
                storyDraftCaption = ""
                storyDraftOverlay = ""
            }.onFailure { android.widget.Toast.makeText(appContext, "Gagal menyediakan video Story: " + (it.message ?: "ralat"), android.widget.Toast.LENGTH_LONG).show() }
        }
    }
    LaunchedEffect(Unit) {
        val prefs = appContext.getSharedPreferences("ntchat_story_drafts", android.content.Context.MODE_PRIVATE)
        val savedPath = prefs.getString("path", null)
        if (!savedPath.isNullOrBlank() && java.io.File(savedPath).exists()) {
            storyDraftPath = savedPath
            storyDraftIsVideo = prefs.getBoolean("video", false)
            storyDraftCaption = prefs.getString("caption", "").orEmpty()
            storyDraftOverlay = prefs.getString("overlay", "").orEmpty()
        }
    }
    LaunchedEffect(storyView?.chatId, storyView?.storyId, storyView?.canBeDeleted) {
        val current = storyView
        if (current != null && current.canBeDeleted) TdLibEngine.loadStoryInteractions(current.storyId)
    }
    LaunchedEffect(pendingChatShortcutId, authStep) {
        val chatId = pendingChatShortcutId
        if (chatId != null && authStep == "ready") {
            selectedTab = 0
            openChatId = chatId
            TdLibEngine.openChat(chatId)
            onChatShortcutHandled()
        }
    }
    LaunchedEffect(pendingTelegramLink, authStep) {
        val raw = pendingTelegramLink
        if (!raw.isNullOrBlank() && authStep == "ready") {
            val uri = Uri.parse(raw)
            val host = uri.host?.lowercase(Locale.ROOT).orEmpty()
            val username = if (uri.scheme == "tg" && host == "resolve") {
                uri.getQueryParameter("domain")
            } else {
                uri.pathSegments.firstOrNull { it.isNotBlank() && it != "s" && it != "share" }
            }
            val startParameter = uri.getQueryParameter("start")
                ?: uri.getQueryParameter("startapp")
            if (!username.isNullOrBlank() && username.matches(Regex("[A-Za-z][A-Za-z0-9_]{4,31}"))) {
                TdLibEngine.openPublicChat(username, startParameter)
            } else {
                android.widget.Toast.makeText(appContext, "Pautan Telegram ini belum disokong atau tidak sah.", android.widget.Toast.LENGTH_LONG).show()
            }
            onTelegramLinkHandled()
        }
    }
    val themePrefs = remember { appContext.getSharedPreferences("ntchat_appearance", android.content.Context.MODE_PRIVATE) }
    val animationPrefs = remember { appContext.getSharedPreferences("ntchat_animation", android.content.Context.MODE_PRIVATE) }
    LaunchedEffect(Unit) {
        AnimationMode = animationPrefs.getString("animation_mode", "standard") ?: "standard"
    }
    LaunchedEffect(Unit) {
        val savedTheme = themePrefs.getString("theme_preset", "ocean")
        val savedAppearance = themePrefs.getString("appearance_mode", "dark") ?: "dark"
        applyNtChatTheme(
            NtChatThemePresets.firstOrNull { it.id == savedTheme } ?: NtChatThemePresets.first(),
            savedAppearance == "light"
        )
    }
    LaunchedEffect(incomingCall?.id) {
        val call = incomingCall
        if (call != null && !call.outgoing && authStep == "ready") {
            val callerChatId = TdLibEngine.findPrivateChatIdForUser(call.userId)
            if (callerChatId != null && openChatId != callerChatId) {
                if (openChatId != null) TdLibEngine.closeChat()
                selectedTab = 0
                openChatId = callerChatId
                TdLibEngine.openChat(callerChatId)
            }
        }
    }
    LaunchedEffect(selectedTab) {
        if ((selectedTab == 1 || selectedTab == 4) && authStep == "ready") TdLibEngine.loadContacts()
    }
    BackHandler(enabled = openChatId != null) {
        TdLibEngine.closeChat()
        openChatId = null
    }
    BackHandler(enabled = openChatId == null && selectedTab == 4) {
        selectedTab = 0
    }
    Surface(Modifier.fillMaxSize(), color = AppBackground, contentColor = ThemeText) {
        if (isPasscodeLocked) {
            PasscodeUnlockScreen(appLanguage, appContext, onPasscodeUnlocked)
        } else if (authStep != "ready") {
            LoginScreen(appLanguage, authStep, authError)
        } else {
            Column(Modifier.fillMaxSize()) {
                val headerAccount = TdLibEngine.accountInfoState.value
                val headerPhoto = remember(headerAccount?.profilePhotoPath) {
                    headerAccount?.profilePhotoPath?.takeIf { it.isNotBlank() }?.let { BitmapFactory.decodeFile(it)?.asImageBitmap() }
                }
                if (openChatId == null) {
                    Row(
                        Modifier.fillMaxWidth().statusBarsPadding().padding(horizontal = 20.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(Modifier.size(42.dp), contentAlignment = Alignment.Center) {
                            Box(
                                Modifier.fillMaxSize().clip(CircleShape)
                                    .background(AccentColor.copy(alpha = 0.82f))
                                    .clickable {
                                        showStoryList = !showStoryList
                                        if (showStoryList) TdLibEngine.loadActiveStories()
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                if (headerPhoto != null) {
                                    Image(
                                        bitmap = headerPhoto,
                                        contentDescription = "Gambar profil akaun",
                                        modifier = Modifier.fillMaxSize().clip(CircleShape),
                                        contentScale = ContentScale.Crop
                                    )
                                } else {
                                    val initials = headerAccount?.name.orEmpty().trim().split(Regex("\\s+"))
                                        .filter { it.isNotBlank() }.take(2).mapNotNull { it.firstOrNull()?.uppercaseChar() }.joinToString("")
                                    Text(initials.ifBlank { "N" }, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                            Box(
                                Modifier.size(19.dp).align(Alignment.BottomEnd).clip(CircleShape)
                                    .background(AccentColor).border(1.5.dp, AppBackground, CircleShape)
                                    .clickable { showStoryCreateMenu = true },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Add, contentDescription = "Buat Story", tint = Color.White, modifier = Modifier.size(14.dp))
                            }
                        }
                        Column(Modifier.padding(start = 10.dp), verticalArrangement = Arrangement.Center) {
                            Text(
                                headerAccount?.name?.takeIf { it.isNotBlank() } ?: localizedText(appLanguage, "Akaun Telegram", "Telegram account"),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1
                            )
                            Text(
                                headerAccount?.username?.takeIf { it.isNotBlank() }?.let { "@$it" }
                                    ?: headerAccount?.phoneNumber?.takeIf { it.isNotBlank() }
                                    ?: localizedText(appLanguage, "Akaun disambungkan", "Connected account"),
                                fontSize = 11.sp,
                                color = MutedText,
                                maxLines = 1
                            )
                        }
                    }
                    if (showStoryList) {
                            Row(
                                Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                if (storyChatsLoading && storyChats.isEmpty()) {
                                    CircularProgressIndicator(Modifier.size(20.dp), color = AccentColor, strokeWidth = 2.dp)
                                } else if (storyChats.isEmpty()) {
                                    Text("Tiada Story", color = MutedText, fontSize = 11.sp, maxLines = 1)
                                } else {
                                    storyChats.forEach { storyChat ->
                                        Column(
                                            Modifier.width(54.dp).clickable {
                                                storyChat.storyIds.lastOrNull()?.let { TdLibEngine.openStory(storyChat.chatId, it) }
                                            },
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.Center
                                        ) {
                                            Box(
                                                Modifier.size(40.dp).border(
                                                    width = 2.dp,
                                                    color = if (storyChat.isUnread) AccentColor else MutedText.copy(alpha = 0.5f),
                                                    shape = CircleShape
                                                ).padding(3.dp).clip(CircleShape).background(ThemePanelAlt),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                val avatarBitmap by produceState<android.graphics.Bitmap?>(initialValue = null, storyChat.photoPath) {
                                                    value = withContext(Dispatchers.IO) { storyChat.photoPath?.let { BitmapFactory.decodeFile(it) } }
                                                }
                                                if (avatarBitmap != null) {
                                                    Image(avatarBitmap!!.asImageBitmap(), contentDescription = storyChat.title, modifier = Modifier.fillMaxSize().clip(CircleShape), contentScale = ContentScale.Crop)
                                                } else {
                                                    val avatarColors = listOf(
                                                        Color(0xFF6C63FF), Color(0xFF00897B), Color(0xFFE67E22),
                                                        Color(0xFFAD4D8C), Color(0xFF3977B8), Color(0xFF668B3D)
                                                    )
                                                    val avatarColor = avatarColors[Math.floorMod(storyChat.chatId, avatarColors.size.toLong()).toInt()]
                                                    val initials = storyChat.title.trim().split(Regex("\\s+"))
                                                        .filter { it.isNotBlank() }.take(2)
                                                        .mapNotNull { it.firstOrNull()?.uppercaseChar() }.joinToString("")
                                                    Box(Modifier.fillMaxSize().background(avatarColor, CircleShape), contentAlignment = Alignment.Center) {
                                                        Text(initials.ifBlank { "?" }, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                                                    }
                                                }
                                            }
                                            Text(storyChat.title, color = ThemeText, fontSize = 9.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                        }
                                    }
                                    Column(Modifier.width(58.dp).clickable {
                                        TdLibEngine.loadStoryArchive()
                                        TdLibEngine.loadStoryAlbums()
                                        showStoryToolsDialog = true
                                    }, horizontalAlignment = Alignment.CenterHorizontally) {
                                        Box(Modifier.size(40.dp).clip(CircleShape).background(ThemePanelAlt), contentAlignment = Alignment.Center) {
                                            Icon(Icons.Default.Archive, contentDescription = "Arkib Story", tint = AccentColor)
                                        }
                                        Text("Arkib", color = ThemeText, fontSize = 9.sp)
                                    }
                                }
                            }
                    }
    
                }
                if (storyEditorOpen || storyDraftPath != null) {
                    Dialog(
                        onDismissRequest = { if (!storyPosting) { storyDraftPath = null; storyEditorOpen = false; storyEditorStage = "edit" } },
                        properties = DialogProperties(usePlatformDefaultWidth = false)
                    ) {
                        val draftPath = storyDraftPath
                        BoxWithConstraints(Modifier.fillMaxSize().background(Color.Black)) {
                            if (storyCreateWithMusic && storyEditorStage != "review") {
                                Column(Modifier.fillMaxSize().imePadding().background(Color(0xFF151922)).navigationBarsPadding().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 18.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
                                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                        Column(Modifier.weight(1f)) { Text(localizedText(appLanguage, "EDITOR STORY", "STORY EDITOR"), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp); Text(localizedText(appLanguage, "Foto + Muzik", "Photo + Music"), color = Color(0xFFADB8CA), fontSize = 12.sp) }
                                        IconButton(onClick = { storyDraftPath = null; storyDraftAudioPath = null; storyEditorOpen = false; storyEditorStage = "edit"; storyCreateWithMusic = false }) { Icon(Icons.Default.Close, contentDescription = localizedText(appLanguage, "Tutup editor", "Close editor"), tint = Color.White) }
                                    }
                                    Text(localizedText(appLanguage, "1. MUAT NAIK GAMBAR", "1. UPLOAD PHOTO"), color = AccentColor, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    OutlinedButton(onClick = { storyPhotoPicker.launch("image/*") }, enabled = !storyPosting && !storyComposerBusy, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) { Icon(Icons.Default.Image, null); Spacer(Modifier.width(8.dp)); Text(if (storyDraftPath == null) localizedText(appLanguage, "Pilih gambar", "Choose photo") else localizedText(appLanguage, "Tukar gambar", "Change photo")) }
                                    Text(storyDraftPath?.let { java.io.File(it).name } ?: localizedText(appLanguage, "Tiada gambar dipilih", "No photo selected"), color = Color.LightGray, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Text(localizedText(appLanguage, "2. PILIH MUZIK", "2. SELECT MUSIC"), color = AccentColor, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    OutlinedButton(onClick = { storyAudioPicker.launch("audio/*") }, enabled = !storyPosting && !storyComposerBusy, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) { Icon(Icons.Default.MusicNote, null); Spacer(Modifier.width(8.dp)); Text(if (storyDraftAudioPath == null) localizedText(appLanguage, "Pilih muzik", "Choose music") else localizedText(appLanguage, "Tukar muzik", "Change music")) }
                                    Text(storyDraftAudioPath?.let { java.io.File(it).name } ?: localizedText(appLanguage, "Tiada muzik dipilih", "No music selected"), color = Color.LightGray, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Text(localizedText(appLanguage, "3. TEKS", "3. TEXT"), color = AccentColor, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    OutlinedTextField(value = storyDraftOverlay, onValueChange = { storyDraftOverlay = it }, modifier = Modifier.fillMaxWidth(), placeholder = { Text(localizedText(appLanguage, "Taip teks untuk video...", "Type text for the video...")) }, minLines = 2, maxLines = 4, enabled = !storyPosting && !storyComposerBusy, shape = RoundedCornerShape(12.dp))
                                    Text(localizedText(appLanguage, "4. KETERANGAN", "4. CAPTION"), color = AccentColor, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    OutlinedTextField(value = storyDraftCaption, onValueChange = { storyDraftCaption = it }, modifier = Modifier.fillMaxWidth(), placeholder = { Text(localizedText(appLanguage, "Taip keterangan Story...", "Type a Story caption...")) }, minLines = 2, maxLines = 4, enabled = !storyPosting && !storyComposerBusy, shape = RoundedCornerShape(12.dp))
                                    Button(onClick = {
                                        val photo=storyDraftPath ?: return@Button
                                        val audio=storyDraftAudioPath ?: return@Button
                                        storyComposerBusy=true
                                        storyProgressMessage=localizedText(appLanguage, "Sedang menyediakan gambar dan muzik...", "Preparing photo and music...")
                                        StoryVideoComposer.composePhotoWithMusic(appContext,photo,audio,overlayText=storyDraftOverlay,captionText=storyDraftCaption,onProgress={ message ->
                                            if(message.isNotBlank()) android.os.Handler(android.os.Looper.getMainLooper()).post { storyProgressMessage=message }
                                        }) { success,result ->
                                            android.os.Handler(android.os.Looper.getMainLooper()).post {
                                                storyComposerBusy=false
                                                if(success) { storyDraftPath=result; storyDraftIsVideo=true; storyEditorStage="review"; storyProgressMessage=localizedText(appLanguage, "Video siap. Semak sebelum diterbitkan.", "Video is ready. Review before publishing.") }
                                                else { storyEditorError=result; storyProgressMessage=localizedText(appLanguage, "Gagal menjana video.", "Failed to generate video.") }
                                            }
                                        }
                                    }, enabled=!storyPosting && !storyComposerBusy && !storyDraftPath.isNullOrBlank() && !storyDraftAudioPath.isNullOrBlank(), modifier=Modifier.fillMaxWidth().height(52.dp), shape=RoundedCornerShape(12.dp)) {
                                        if(storyComposerBusy) { CircularProgressIndicator(Modifier.size(18.dp),color=Color.White,strokeWidth=2.dp); Spacer(Modifier.width(8.dp)); Text(localizedText(appLanguage, "Sedang menjana...", "Generating...")) }
                                        else { Icon(Icons.Default.Movie,null); Spacer(Modifier.width(8.dp)); Text(localizedText(appLanguage, "Jana video", "Generate video")) }
                                    }

                                    if(storyEditorError.isNotBlank()) Text(storyEditorError,color=Color(0xFFFF8A80),fontSize=12.sp)
                                }
                            } else {
                                val reviewFile = storyDraftPath?.let { java.io.File(it) }
                                val tooLarge = (reviewFile?.length() ?: 0L) > 28L * 1024L * 1024L
                                Column(Modifier.fillMaxSize()) {
                                    // Preview mengambil ruang yang tinggal; panel tindakan berada dalam aliran
                                    // layout supaya ia tidak boleh ditindih atau terkeluar di bawah skrin.
                                    Box(
                                        Modifier.weight(1f).fillMaxWidth(),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (storyDraftIsVideo && !draftPath.isNullOrBlank()) {
                                            AndroidView(
                                                modifier = Modifier.fillMaxSize(),
                                                factory = { ctx -> VideoView(ctx).apply {
                                                    tag = draftPath
                                                    setVideoPath(draftPath)
                                                    setOnPreparedListener { player -> player.isLooping = true; this@apply.start() }
                                                    storyPreviewVideoView = this
                                                } },
                                                update = { view ->
                                                    if (view.tag != draftPath) {
                                                        view.tag = draftPath
                                                        view.setVideoPath(draftPath)
                                                        view.setOnPreparedListener { player -> player.isLooping = true; view.start() }
                                                    }
                                                    storyPreviewVideoView = view
                                                }
                                            )
                                        } else {
                                            val draftBitmap by produceState<android.graphics.Bitmap?>(initialValue = null, draftPath) {
                                                value = withContext(Dispatchers.IO) { draftPath?.let { BitmapFactory.decodeFile(it) } }
                                            }
                                            draftBitmap?.let {
                                                Image(it.asImageBitmap(), contentDescription = localizedText(appLanguage, "Pratonton Story", "Story preview"), modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Fit)
                                            }
                                        }
                                        // Butang tindakan terapung sentiasa kelihatan di atas preview.
                                        Row(
                                            Modifier.align(Alignment.BottomCenter)
                                                .fillMaxWidth()
                                                .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Bottom))
                                                .padding(horizontal = 18.dp, vertical = 14.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            FloatingActionButton(
                                                onClick = {
                                                    storyDraftPath = storySourcePhotoPath
                                                    storyEditorStage = "edit"
                                                    storyDraftIsVideo = false
                                                    storyProgressMessage = localizedText(appLanguage, "Kembali ke editor.", "Back to editor.")
                                                },
                                                modifier = Modifier.size(54.dp),
                                                shape = CircleShape,
                                                containerColor = Color(0xFF343B46),
                                                contentColor = Color.White
                                            ) {
                                                Icon(Icons.Default.ArrowBack, contentDescription = localizedText(appLanguage, "Kembali ke editor", "Back to editor"))
                                            }
                                            FloatingActionButton(
                                                onClick = {
                                                    val path = storyDraftPath ?: return@FloatingActionButton
                                                    storyPosting = true
                                                    storyProgressMessage = localizedText(appLanguage, "Sedang menerbitkan Story...", "Publishing Story...")
                                                    val callback: (Boolean, String) -> Unit = { success, message ->
                                                        android.os.Handler(android.os.Looper.getMainLooper()).post {
                                                            storyPosting = false
                                                            storyProgressMessage = if (success) localizedText(appLanguage, "Story berjaya diterbitkan.", "Story published successfully.") else localizedText(appLanguage, "Penerbitan gagal: $message", "Failed to publish: $message")
                                                            if (success) {
                                                                storyEditorError = ""
                                                                storyDraftPath = null
                                                                storyEditorOpen = false
                                                                storyEditorStage = "edit"
                                                                storyDraftAudioPath = null
                                                                storyCreateWithMusic = false
                                                                storySourcePhotoPath = null
                                                                appContext.getSharedPreferences("ntchat_story_drafts", android.content.Context.MODE_PRIVATE).edit().clear().apply()
                                                            } else storyEditorError = message
                                                            android.widget.Toast.makeText(appContext, message, android.widget.Toast.LENGTH_LONG).show()
                                                        }
                                                    }
                                                    TdLibEngine.postVideoStory(path, storyDraftCaption, storyPrivacyMode, onResult = callback)
                                                },
                                                modifier = Modifier.size(58.dp),
                                                shape = CircleShape,
                                                containerColor = AccentColor,
                                                contentColor = Color.White
                                            ) {
                                                if (storyPosting) CircularProgressIndicator(Modifier.size(23.dp), color = Color.White, strokeWidth = 2.dp)
                                                else Icon(Icons.Default.Send, contentDescription = localizedText(appLanguage, "Terbitkan Story", "Publish Story"))
                                            }
                                        }
                                    }
                                    Column(
                                        Modifier.fillMaxWidth()
                                            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Bottom))
                                            .heightIn(max = 360.dp)
                                            .verticalScroll(rememberScrollState())
                                            .background(Color(0xF0181D26))
                                            .padding(horizontal = 12.dp, vertical = 8.dp),
                                        verticalArrangement = Arrangement.spacedBy(7.dp)
                                    ) {
                                    if (storyProgressMessage.isNotBlank()) Text(storyProgressMessage, color = Color(0xFFB9C5D5), fontSize = 11.sp)
                                    if (tooLarge) {
                                        Text(localizedText(appLanguage, "Video melebihi sasaran selamat 28 MB (", "Video exceeds the safe 28 MB target (") + android.text.format.Formatter.formatShortFileSize(appContext, reviewFile!!.length()) + localizedText(appLanguage, "). Compress dahulu sebelum terbitkan.", "). Compress it before publishing."), color = Color(0xFFFFB86B), fontSize = 11.sp)
                                        OutlinedButton(onClick = {
                                            val source = storyDraftPath ?: return@OutlinedButton
                                            storyComposerBusy = true
                                            storyProgressMessage = localizedText(appLanguage, "Sedang memampatkan video...", "Compressing video...")
                                            StoryVideoCompressor.compress(appContext, source, onProgress = { message ->
                                                if (message.isNotBlank()) android.os.Handler(android.os.Looper.getMainLooper()).post { storyProgressMessage = message }
                                            }) { success, result ->
                                                android.os.Handler(android.os.Looper.getMainLooper()).post {
                                                    storyComposerBusy = false
                                                    if (success) {
                                                        storyDraftPath = result
                                                        storyProgressMessage = localizedText(appLanguage, "Pemampatan selesai. Saiz baharu: ", "Compression complete. New size: ") + android.text.format.Formatter.formatShortFileSize(appContext, java.io.File(result).length())
                                                    } else {
                                                        storyEditorError = result
                                                        storyProgressMessage = localizedText(appLanguage, "Pemampatan gagal.", "Compression failed.")
                                                    }
                                                }
                                            }
                                        }, enabled = !storyPosting && !storyComposerBusy, modifier = Modifier.fillMaxWidth()) {
                                            if (storyComposerBusy) CircularProgressIndicator(Modifier.size(16.dp), color = AccentColor, strokeWidth = 2.dp)
                                            else { Icon(Icons.Default.FlashOn, contentDescription = null); Spacer(Modifier.width(7.dp)); Text(if (storyComposerBusy) localizedText(appLanguage, "Sedang memampatkan...", "Compressing...") else localizedText(appLanguage, "Mampatkan video", "Compress video")) }
                                        }
                                    }
                                    if (storyEditorError.isNotBlank()) Text(storyEditorError, color = Color(0xFFFF8A80), fontSize = 11.sp)

                                    }
                                }
                            }
                            if (storyEditorStage == "review") {
                                IconButton(
                                    onClick = { storyDraftPath = null; storyEditorOpen = false; storyEditorStage = "edit" },
                                    modifier = Modifier.align(Alignment.TopEnd).statusBarsPadding().padding(8.dp),
                                    enabled = !storyPosting
                                ) { Icon(Icons.Default.Close, contentDescription = "Tutup editor", tint = Color.White) }
                            }
                        }
                    }
                }
                if (showStoryCreateMenu) {
                    Dialog(
                        onDismissRequest = { showStoryCreateMenu = false },
                        properties = DialogProperties(
                            usePlatformDefaultWidth = false,
                            decorFitsSystemWindows = false
                        )
                    ) {
                        Box(
                            Modifier.fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.38f))
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null
                                ) { showStoryCreateMenu = false },
                            contentAlignment = Alignment.Center
                        ) {
                            Surface(
                                modifier = Modifier
                                    .padding(horizontal = 28.dp)
                                    .widthIn(min = 240.dp, max = 300.dp)
                                    .clickable(
                                        interactionSource = remember { MutableInteractionSource() },
                                        indication = null
                                    ) { },
                                color = ThemePanelAlt,
                                shape = RoundedCornerShape(18.dp),
                                shadowElevation = 18.dp
                            ) {
                                Column(
                                    Modifier.padding(vertical = 12.dp, horizontal = 10.dp),
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Text(
                                        localizedText(appLanguage, "Cipta Story", "Create Story"),
                                        modifier = Modifier.padding(start = 12.dp, top = 5.dp, bottom = 8.dp),
                                        color = ThemeText,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Row(
                                        Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                                            .clickable {
                                                showStoryCreateMenu = false
                                                storyCreateWithMusic = false
                                                storyDraftIsVideo = false
                                                storyDraftAudioPath = null
                                                storyPhotoPicker.launch("image/*")
                                            }.heightIn(min = 50.dp).padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Default.Image, contentDescription = null, tint = AccentColor, modifier = Modifier.size(22.dp))
                                        Spacer(Modifier.width(14.dp))
                                        Text(localizedText(appLanguage, "Foto", "Photo"), color = ThemeText, fontSize = 14.sp)
                                    }
                                    Row(
                                        Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                                            .clickable {
                                                showStoryCreateMenu = false
                                                storyCreateWithMusic = true
                                                storyDraftIsVideo = false
                                                storyDraftAudioPath = null
                                                storyEditorOpen = true
                                                storyEditorStage = "edit"
                                                storyProgressMessage = "Sediakan gambar, teks, caption dan muzik."
                                            }.heightIn(min = 50.dp).padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Default.MusicNote, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
                                        Spacer(Modifier.width(14.dp))
                                        Text(localizedText(appLanguage, "Foto dengan muzik", "Photo with music"), color = ThemeText, fontSize = 14.sp)
                                    }
                                    Row(
                                        Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                                            .clickable {
                                                showStoryCreateMenu = false
                                                storyCreateWithMusic = false
                                                storyVideoPicker.launch("video/*")
                                            }.heightIn(min = 50.dp).padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Default.Movie, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
                                        Spacer(Modifier.width(14.dp))
                                        Text(localizedText(appLanguage, "Video", "Video"), color = ThemeText, fontSize = 14.sp)
                                    }
                                }
                            }
                        }
                    }
                }
                if (showStoryStatsDialog) {
                    AlertDialog(
                        onDismissRequest = { showStoryStatsDialog = false },
                        title = { Text("Statistik Story") },
                        text = {
                            Column(Modifier.heightIn(max = 420.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("Jumlah penonton dan interaksi: " + storyInteractionsCount, color = ThemeText, fontWeight = FontWeight.SemiBold)
                                val reactionSummary = storyInteractions.filter { it.reaction.isNotBlank() }.groupingBy { it.reaction }.eachCount()
                                if (reactionSummary.isNotEmpty()) {
                                    Text("Ringkasan reaksi", color = ThemeText, fontWeight = FontWeight.Bold)
                                    reactionSummary.entries.sortedByDescending { it.value }.forEach { entry ->
                                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                            Text(entry.key, color = ThemeText)
                                            Text(entry.value.toString(), color = MutedText)
                                        }
                                    }
                                }
                                if (storyStatistics == null) {
                                    CircularProgressIndicator(color = AccentColor)
                                } else {
                                    Text("Graf tontonan dan perkongsian", color = ThemeText, fontWeight = FontWeight.Bold)
                                    Text(storyStatistics?.first.orEmpty(), color = MutedText, fontSize = 11.sp)
                                    Text("Graf reaksi", color = ThemeText, fontWeight = FontWeight.Bold)
                                    Text(storyStatistics?.second.orEmpty(), color = MutedText, fontSize = 11.sp)
                                }
                            }
                        },
                        confirmButton = { TextButton(onClick = { showStoryStatsDialog = false }) { Text("Tutup") } }
                    )
                }
                if (showStoryForwardDialog) {
                    AlertDialog(
                        onDismissRequest = { showStoryForwardDialog = false },
                        title = { Text("Kongsi Story ke chat") },
                        text = {
                            Column(Modifier.heightIn(max = 420.dp).verticalScroll(rememberScrollState())) {
                                TdLibEngine.chatsState.value.filter { it.id != storyView?.chatId }.take(40).forEach { chat ->
                                    TextButton(
                                        onClick = {
                                            val current = storyView
                                            if (current != null) TdLibEngine.forwardStory(current.chatId, current.storyId, chat.id) { _, message ->
                                                android.os.Handler(android.os.Looper.getMainLooper()).post { android.widget.Toast.makeText(appContext, message, android.widget.Toast.LENGTH_LONG).show() }
                                            }
                                            showStoryForwardDialog = false
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    ) { Text(chat.title, color = ThemeText) }
                                }
                            }
                        },
                        confirmButton = { TextButton(onClick = { showStoryForwardDialog = false }) { Text("Batal") } }
                    )
                }
                if (showStoryToolsDialog) {
                    AlertDialog(
                        onDismissRequest = { showStoryToolsDialog = false },
                        title = { Text("Pengurusan Story") },
                        text = {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("Arkib: " + storyArchive.size + " Story", color = ThemeText)
                                storyArchive.take(4).forEach { archived ->
                                    TextButton(onClick = { showStoryToolsDialog = false; TdLibEngine.openStory(archived.chatId, archived.storyId) }) {
                                        Text("Buka arkib #" + archived.storyId, color = ThemeText)
                                    }
                                }
                                Text("Album: " + storyAlbums.size, color = ThemeText)
                                storyAlbums.forEach { album -> Text("• " + album.name, color = MutedText, fontSize = 12.sp) }
                                OutlinedTextField(value = storyAlbumName, onValueChange = { storyAlbumName = it.take(12) }, label = { Text("Nama album baharu") }, singleLine = true)
                            }
                        },
                        confirmButton = {
                            TextButton(onClick = {
                                val name = storyAlbumName.trim()
                                if (name.isNotEmpty()) TdLibEngine.createStoryAlbum(name) { _, message ->
                                    android.os.Handler(android.os.Looper.getMainLooper()).post { android.widget.Toast.makeText(appContext, message, android.widget.Toast.LENGTH_LONG).show() }
                                }
                                storyAlbumName = ""
                                showStoryToolsDialog = false
                            }) { Text("Cipta album") }
                        },
                        dismissButton = {
                            TextButton(onClick = {
                                TdLibEngine.loadStoryArchive()
                                TdLibEngine.loadStoryAlbums()
                                showStoryToolsDialog = false
                            }) { Text("Muat semula arkib") }
                        }
                    )
                }
                if (showStoryViewersDialog) {
                    AlertDialog(
                        onDismissRequest = { showStoryViewersDialog = false },
                        title = { Text("Penonton & Interaksi (" + storyInteractionsCount + ")") },
                        text = {
                            if (storyInteractions.isEmpty()) Text("Belum ada data penonton atau interaksi.", color = ThemeText)
                            else Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                storyInteractions.take(30).forEach { item ->
                                    Text(item.label + " • " + item.actorId + if (item.reaction.isNotBlank()) " • " + item.reaction else "", color = ThemeText, fontSize = 12.sp)
                                }
                            }
                        },
                        confirmButton = { TextButton(onClick = { showStoryViewersDialog = false }) { Text("Tutup") } }
                    )
                }
                if (showStoryDeleteConfirm) {
                    AlertDialog(
                        onDismissRequest = { showStoryDeleteConfirm = false },
                        title = { Text("Padam Story?") },
                        text = { Text("Story ini akan dipadam dan tidak lagi dapat dilihat.") },
                        confirmButton = {
                            TextButton(onClick = {
                                val current = storyView
                                showStoryDeleteConfirm = false
                                if (current != null) TdLibEngine.deleteStory(current.chatId, current.storyId) { _, message ->
                                    android.os.Handler(android.os.Looper.getMainLooper()).post {
                                        android.widget.Toast.makeText(appContext, message, android.widget.Toast.LENGTH_LONG).show()
                                    }
                                }
                            }) { Text("Padam", color = Color.Red) }
                        },
                        dismissButton = { TextButton(onClick = { showStoryDeleteConfirm = false }) { Text("Batal") } }
                    )
                }
                if (storyView != null || storyViewLoading) {
                    Dialog(
                        onDismissRequest = { TdLibEngine.closeStory() },
                        properties = DialogProperties(usePlatformDefaultWidth = false)
                    ) {
                        DisposableEffect(storyView?.musicPath) {
                            val musicPath = storyView?.musicPath
                            var player: MediaPlayer? = null
                            if (!musicPath.isNullOrBlank()) {
                                player = runCatching {
                                    MediaPlayer().apply {
                                        setDataSource(musicPath)
                                        isLooping = true
                                        setOnPreparedListener { it.start() }
                                        prepareAsync()
                                    }
                                }.getOrNull()
                            }
                            onDispose {
                                player?.let {
                                    runCatching { if (it.isPlaying) it.stop() }
                                    runCatching { it.release() }
                                }
                            }
                        }
                        Box(
                            Modifier.fillMaxSize()
                                .background(Color.Black)
                                .pointerInput(storyView?.chatId, storyView?.storyId, storyChats) {
                                    var totalDrag = 0f
                                    detectHorizontalDragGestures(
                                        onHorizontalDrag = { change, dragAmount ->
                                            totalDrag += dragAmount
                                            change.consume()
                                        },
                                        onDragEnd = {
                                            val current = storyView
                                            if (current != null && kotlin.math.abs(totalDrag) > 80f) {
                                                val rows = storyChats
                                                val chatIndex = rows.indexOfFirst { it.chatId == current.chatId }
                                                if (chatIndex >= 0) {
                                                    val ids = rows[chatIndex].storyIds
                                                    val storyIndex = ids.indexOf(current.storyId)
                                                    if (totalDrag < 0f) {
                                                        if (storyIndex >= 0 && storyIndex < ids.lastIndex) {
                                                            TdLibEngine.openStory(current.chatId, ids[storyIndex + 1])
                                                        } else if (chatIndex < rows.lastIndex) {
                                                            val nextRow = rows[chatIndex + 1]
                                                            nextRow.storyIds.firstOrNull()?.let { TdLibEngine.openStory(nextRow.chatId, it) }
                                                        }
                                                    } else {
                                                        if (storyIndex > 0) {
                                                            TdLibEngine.openStory(current.chatId, ids[storyIndex - 1])
                                                        } else if (chatIndex > 0) {
                                                            val previousRow = rows[chatIndex - 1]
                                                            previousRow.storyIds.lastOrNull()?.let { TdLibEngine.openStory(previousRow.chatId, it) }
                                                        }
                                                    }
                                                }
                                            }
                                            totalDrag = 0f
                                        },
                                        onDragCancel = { totalDrag = 0f }
                                    )
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            val storyPath = storyView?.photoPath ?: storyView?.videoPath
                            if (!storyPath.isNullOrBlank() && storyView?.isVideo == false) {
                                val storyBitmap by produceState<android.graphics.Bitmap?>(initialValue = null, storyPath) {
                                    value = withContext(Dispatchers.IO) { BitmapFactory.decodeFile(storyPath) }
                                }
                                storyBitmap?.let { Image(it.asImageBitmap(), contentDescription = "Telegram Story", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Fit) }
                            } else if (!storyPath.isNullOrBlank() && storyView?.isVideo == true) {
                                AndroidView(
                                    modifier = Modifier.fillMaxSize(),
                                    factory = { ctx -> VideoView(ctx).apply { setVideoPath(storyPath); setOnPreparedListener { it.isLooping = true; start() } } },
                                    update = { view -> if (view.tag != storyPath) { view.tag = storyPath; view.setVideoPath(storyPath); view.start() } }
                                )
                            } else if (storyViewLoading) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    CircularProgressIndicator(progress = { storyDownloadProgress / 100f }, color = AccentColor, trackColor = Color.White.copy(alpha = 0.22f), strokeWidth = 4.dp)
                                    Text(if (storyDownloadProgress > 0) "Memuat turun Story... $storyDownloadProgress%" else "Menyediakan Story...", color = Color.White, fontSize = 13.sp)
                                }
                            } else {
                                Text("Story tidak dapat dipaparkan.", color = Color.White)
                            }
                            if (!storyView?.musicTitle.isNullOrBlank()) {
                                Text(
                                    "♫ " + storyView?.musicTitle.orEmpty(),
                                    color = Color.White,
                                    fontSize = 11.sp,
                                    modifier = Modifier.align(Alignment.TopCenter).statusBarsPadding().padding(top = 56.dp)
                                        .background(Color(0x99000000), RoundedCornerShape(18.dp)).padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                            Row(Modifier.align(Alignment.TopStart).fillMaxWidth().statusBarsPadding().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Text(storyView?.title ?: "Telegram Story", color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                                if (storyView?.canBeDeleted == true) {
                                    IconButton(onClick = { showStoryDeleteConfirm = true }) {
                                        Icon(Icons.Default.Delete, contentDescription = "Padam Story", tint = Color.White)
                                    }
                                }
                                IconButton(onClick = { TdLibEngine.closeStory() }) {
                                    Icon(Icons.Default.Close, contentDescription = "Tutup Story", tint = Color.White)
                                }
                            }
                            if (!storyView?.caption.isNullOrBlank()) {
                                Text(
                                    storyView?.caption.orEmpty(),
                                    color = Color.White,
                                    modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 76.dp, start = 24.dp, end = 24.dp)
                                        .background(Color(0x88000000), RoundedCornerShape(12.dp)).padding(12.dp)
                                )
                            }
                            if (!storyView?.linkUrl.isNullOrBlank()) {
                                TextButton(
                                    onClick = {
                                        val url = storyView?.linkUrl.orEmpty()
                                        runCatching { appContext.startActivity(android.content.Intent(android.content.Intent.ACTION_VIEW, Uri.parse(url))) }
                                            .onFailure { android.widget.Toast.makeText(appContext, "Pautan tidak dapat dibuka.", android.widget.Toast.LENGTH_SHORT).show() }
                                    },
                                    modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 132.dp)
                                        .background(Color(0xDD17191F), RoundedCornerShape(24.dp))
                                ) {
                                    Text("🔗 " + (storyView?.linkLabel?.ifBlank { "Buka pautan" } ?: "Buka pautan"), color = Color.White, fontSize = 12.sp)
                                }
                            }
                            Row(
                                Modifier.align(Alignment.BottomCenter).fillMaxWidth().navigationBarsPadding()
                                    .background(Color(0x99000000)).padding(horizontal = 8.dp, vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                val currentStory = storyView
                                if (currentStory?.canBeDeleted == true) {
                                    TextButton(onClick = { TdLibEngine.loadStoryInteractions(currentStory.storyId); showStoryViewersDialog = true }) {
                                        Text("👁 " + storyInteractionsCount, color = Color.White, fontSize = 12.sp)
                                    }
                                    if (currentStory.canGetStatistics) {
                                        TextButton(onClick = { TdLibEngine.loadStoryStatistics(currentStory.chatId, currentStory.storyId, !IsLightAppearance); showStoryStatsDialog = true }) {
                                            Text("📊 Statistik", color = Color.White, fontSize = 11.sp)
                                        }
                                    }
                                } else {
                                    listOf("❤️", "🔥", "😂", "😍").forEach { emoji ->
                                        TextButton(onClick = {
                                            val current = storyView ?: return@TextButton
                                            TdLibEngine.setStoryReaction(current.chatId, current.storyId, emoji) { _, message ->
                                                android.os.Handler(android.os.Looper.getMainLooper()).post {
                                                    android.widget.Toast.makeText(appContext, message, android.widget.Toast.LENGTH_SHORT).show()
                                                }
                                            }
                                        }) { Text(emoji, fontSize = 20.sp) }
                                    }
                                    TextButton(onClick = {
                                        val current = storyView ?: return@TextButton
                                        TdLibEngine.setStoryMuted(current.chatId, true) { _, message ->
                                            android.os.Handler(android.os.Looper.getMainLooper()).post {
                                                android.widget.Toast.makeText(appContext, message, android.widget.Toast.LENGTH_SHORT).show()
                                            }
                                        }
                                    }) { Text("Bisukan", color = Color.White, fontSize = 11.sp) }
                                }
                                if (currentStory?.canBeForwarded == true) {
                                    TextButton(onClick = { showStoryForwardDialog = true }) { Text("↗ Forward", color = Color.White, fontSize = 11.sp) }
                                    TextButton(onClick = {
                                        val mediaPath = currentStory.photoPath ?: currentStory.videoPath
                                        if (!mediaPath.isNullOrBlank()) TdLibEngine.saveStoryToGallery(mediaPath, currentStory.isVideo) { _, message ->
                                            android.os.Handler(android.os.Looper.getMainLooper()).post { android.widget.Toast.makeText(appContext, message, android.widget.Toast.LENGTH_LONG).show() }
                                        } else android.widget.Toast.makeText(appContext, "Fail media Story belum tersedia untuk disimpan.", android.widget.Toast.LENGTH_SHORT).show()
                                    }) { Text("⬇ Simpan", color = Color.White, fontSize = 11.sp) }
                                }
                            }
                        }
                    }
                }
                AnimatedContent(
                    targetState = openChatId,
                    modifier = Modifier.weight(1f),
                    transitionSpec = {
                        val duration = when (AnimationMode) {
                            "off" -> 0
                            "subtle" -> 120
                            "dynamic" -> 280
                            else -> 200
                        }
                        (fadeIn(tween(duration)) + slideInHorizontally(tween(duration)) { it / 10 }) togetherWith
                            (fadeOut(tween(duration)) + slideOutHorizontally(tween(duration)) { -it / 10 })
                    },
                    label = "chatNavigationAnimation"
                ) { chatId ->
                    if (chatId != null) {
                        ChatScreen(
                            appLanguage = appLanguage,
                            onBack = {
                                TdLibEngine.closeChat()
                                openChatId = null
                            },
                            autoAnswerCallId = autoAnswerCallId,
                            onAutoAnswerHandled = onAutoAnswerHandled
                        )
                    } else {
                    Column(Modifier.fillMaxSize()) {
                    AnimatedContent(
                        targetState = selectedTab,
                        modifier = Modifier.weight(1f),
                        transitionSpec = {
                            val duration = when (AnimationMode) {
                                "off" -> 0
                                "subtle" -> 120
                                "dynamic" -> 280
                                else -> 200
                            }
                            (fadeIn(tween(duration)) + slideInHorizontally(tween(duration)) { it / 18 }) togetherWith
                                (fadeOut(tween(duration)) + slideOutHorizontally(tween(duration)) { -it / 18 })
                        },
                        label = "mainTabAnimation"
                    ) { tab ->
                        Column(Modifier.fillMaxSize()) {
                    when (tab) {
                        0 -> ChatsScreen(appLanguage = appLanguage, chatListLines = chatListLines, onChatClick = { chat ->
                            openChatId = chat.id
                            TdLibEngine.openChat(chat.id)
                        }, onOpenCreateMenu = { selectedTab = 4 }, onSetAppearance = { light ->
                            val preset = NtChatThemePresets.firstOrNull { it.id == (themePrefs.getString("theme_preset", "ocean") ?: "ocean") } ?: NtChatThemePresets.first()
                            themePrefs.edit().putString("appearance_mode", if (light) "light" else "dark").apply()
                            applyNtChatTheme(preset, light)
                        }, onOpenSavedMessages = {
                            TdLibEngine.openSavedMessages(onReady = { savedChatId ->
                                openChatId = savedChatId
                                TdLibEngine.openChat(savedChatId)
                            })
                        })
                        1 -> ContactsScreen(
                            appLanguage = appLanguage,
                            onContactClick = { contact ->
                                TdLibEngine.openPrivateChat(contact.userId) { chatId ->
                                    openChatId = chatId
                                    TdLibEngine.openChat(chatId)
                                }
                            }
                        )
                        2 -> CallHistoryScreen(appLanguage)
                        3 -> SettingsScreen(appLanguage, onLanguageChange = { appLanguage = it }, chatListLines = chatListLines, onChatListLinesChange = { lines -> chatListLines = lines; chatListPrefs.edit().putInt("chat_list_lines", lines).apply() })
                        4 -> GroupsScreen(
                            onBack = { selectedTab = 0 },
                            onContactClick = { contact ->
                                TdLibEngine.openPrivateChat(contact.userId) { chatId ->
                                    openChatId = chatId
                                    TdLibEngine.openChat(chatId)
                                }
                            }
                        )
                        else -> ChatsScreen(appLanguage = appLanguage, chatListLines = chatListLines, onChatClick = { chat ->
                            openChatId = chat.id
                            TdLibEngine.openChat(chat.id)
                        }, onOpenCreateMenu = { selectedTab = 4 }, onSetAppearance = { light ->
                            val preset = NtChatThemePresets.firstOrNull { it.id == (themePrefs.getString("theme_preset", "ocean") ?: "ocean") } ?: NtChatThemePresets.first()
                            themePrefs.edit().putString("appearance_mode", if (light) "light" else "dark").apply()
                            applyNtChatTheme(preset, light)
                        }, onOpenSavedMessages = {
                            TdLibEngine.openSavedMessages(onReady = { savedChatId ->
                                openChatId = savedChatId
                                TdLibEngine.openChat(savedChatId)
                            })
                        })
                    }
                        }
                    }
                    if (selectedTab != 4) {
                        NavigationBar(containerColor = PanelColor) {
                            NavigationBarItem(selectedTab == 0, { selectedTab = 0 }, icon = { Icon(Icons.Default.Chat, null, tint = Color(0xFF4DA3FF)) }, label = { Text(localizedText(appLanguage, "Chats", "Chats")) })
                            NavigationBarItem(selectedTab == 1, { selectedTab = 1 }, icon = { Icon(Icons.Default.Person, null, tint = Color(0xFF35C98A)) }, label = { Text(localizedText(appLanguage, "Contacts", "Contacts")) })
                            NavigationBarItem(selectedTab == 2, { selectedTab = 2 }, icon = { Icon(Icons.Default.Call, null, tint = Color(0xFFFFA45C)) }, label = { Text(localizedText(appLanguage, "Panggilan", "Calls")) })
                            NavigationBarItem(selectedTab == 3, { selectedTab = 3 }, icon = { Icon(Icons.Default.Settings, null, tint = Color(0xFFB18AFF)) }, label = { Text(localizedText(appLanguage, "Tetapan", "Settings")) })
                        }
                    }
                    }
                    }
                }
            }
        }
    }
}

@Composable
private fun LoginScreen(appLanguage: String, step: String, error: String) {
    var phone by remember { mutableStateOf("+60") }
    var code by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    Column(
        Modifier.fillMaxSize().padding(horizontal = 26.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            Modifier.size(68.dp).clip(RoundedCornerShape(22.dp)).background(AccentColor),
            contentAlignment = Alignment.Center
        ) { Icon(Icons.Default.Chat, contentDescription = null, tint = Color.White, modifier = Modifier.size(34.dp)) }
        Text("NT-CHAT", Modifier.padding(top = 18.dp), fontSize = 27.sp, fontWeight = FontWeight.Bold, color = ThemeText)
        Text(localizedText(appLanguage, "Log masuk ke akaun Telegram anda", "Log in to your Telegram account"), Modifier.padding(top = 6.dp, bottom = 28.dp), color = MutedText)
        when (step) {
            "phone" -> {
                Text(localizedText(appLanguage, "Nombor telefon", "Phone number"), color = ThemeText, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                Text(localizedText(appLanguage, "Gunakan format antarabangsa, contohnya +60123456789", "Use international format, for example +60123456789"), Modifier.padding(top = 8.dp, bottom = 16.dp), color = MutedText, fontSize = 13.sp)
                OutlinedTextField(value = phone, onValueChange = { phone = it }, modifier = Modifier.fillMaxWidth(), label = { Text(localizedText(appLanguage, "Nombor telefon", "Phone number")) }, singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
                Button(onClick = { TdLibEngine.submitPhone(phone) }, Modifier.fillMaxWidth().padding(top = 18.dp)) { Text(localizedText(appLanguage, "Hantar kod", "Send code")) }
            }
            "code" -> {
                Text(localizedText(appLanguage, "Kod pengesahan", "Verification code"), color = ThemeText, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                Text(localizedText(appLanguage, "Masukkan kod yang dihantar oleh Telegram kepada anda.", "Enter the code sent to you by Telegram."), Modifier.padding(top = 8.dp, bottom = 16.dp), color = MutedText, fontSize = 13.sp)
                OutlinedTextField(value = code, onValueChange = { code = it }, modifier = Modifier.fillMaxWidth(), label = { Text(localizedText(appLanguage, "Kod Telegram", "Telegram code")) }, singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
                Button(onClick = { TdLibEngine.submitCode(code) }, Modifier.fillMaxWidth().padding(top = 18.dp)) { Text(localizedText(appLanguage, "Sahkan kod", "Verify code")) }
            }
            "password" -> {
                Text(localizedText(appLanguage, "Pengesahan 2 langkah", "Two-step verification"), color = ThemeText, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                Text(localizedText(appLanguage, "Masukkan kata laluan 2-Step Verification Telegram anda.", "Enter your Telegram Two-Step Verification password."), Modifier.padding(top = 8.dp, bottom = 16.dp), color = MutedText, fontSize = 13.sp)
                OutlinedTextField(value = password, onValueChange = { password = it }, modifier = Modifier.fillMaxWidth(), label = { Text(localizedText(appLanguage, "Kata laluan", "Password")) }, singleLine = true, visualTransformation = PasswordVisualTransformation())
                Button(onClick = { TdLibEngine.submitPassword(password) }, Modifier.fillMaxWidth().padding(top = 18.dp)) { Text(localizedText(appLanguage, "Log masuk", "Log in")) }
            }
            else -> {
                CircularProgressIndicator(color = AccentColor)
                Text(TdLibEngine.status, Modifier.padding(top = 14.dp), color = MutedText)
            }
        }
        if (error.isNotBlank()) Text(error, Modifier.fillMaxWidth().padding(top = 16.dp), color = Color(0xFFFF8A80), fontSize = 13.sp)
        Text(localizedText(appLanguage, "Sambungan selamat melalui Telegram TDLib", "Secure connection powered by Telegram TDLib"), Modifier.padding(top = 30.dp), color = MutedText, fontSize = 11.sp)
    }
}

@Composable
@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
private fun ColumnScope.ChatsScreen(appLanguage: String, chatListLines: Int, onChatClick: (TelegramChatRow) -> Unit, onOpenCreateMenu: () -> Unit, onSetAppearance: (Boolean) -> Unit, onOpenSavedMessages: () -> Unit) {
    val chats by TdLibEngine.chatsState
    var searchQuery by remember { mutableStateOf("") }
    var globalSearchMode by remember { mutableStateOf(false) }
    var globalSearchQuery by remember { mutableStateOf("") }
    var showMainMenu by remember { mutableStateOf(false) }
    val globalSearchMessages by TdLibEngine.globalSearchMessagesState
    val globalSearchChats by TdLibEngine.globalSearchChatsState
    val globalSearchLoading by TdLibEngine.globalSearchLoadingState
    var selectedChatForMute by remember { mutableStateOf<TelegramChatRow?>(null) }
    var selectedChatIds by remember { mutableStateOf<Set<Long>>(emptySet()) }
    var showSelectionActions by remember { mutableStateOf(false) }
    var showFolderPicker by remember { mutableStateOf(false) }
    var showClearSelectionConfirm by remember { mutableStateOf(false) }
    var showDeleteSelectionConfirm by remember { mutableStateOf(false) }
    fun clearChatSelection() {
        selectedChatIds = emptySet()
        showSelectionActions = false
    }
    fun toggleChatSelection(chat: TelegramChatRow) {
        selectedChatIds = if (chat.id in selectedChatIds) selectedChatIds - chat.id else selectedChatIds + chat.id
        if (selectedChatIds.isEmpty()) showSelectionActions = false
    }
    var showingArchived by remember { mutableStateOf(false) }
    val folderPrefs = LocalContext.current.getSharedPreferences("ntchat_folders", android.content.Context.MODE_PRIVATE)
    var selectedCategory by remember {
        mutableStateOf(folderPrefs.getString("last_selected_category", "Semua") ?: "Semua")
    }
    val categoryDefaults = listOf("Semua", "Peribadi", "Kumpulan", "Saluran", "Bot")
    val displayOrder = remember {
        val saved = folderPrefs.getString("display_order", null)?.split("|")?.filter { it.startsWith("C:") || it.startsWith("F:") }
        if (!saved.isNullOrEmpty()) saved + categoryDefaults.filterNot { category -> saved.contains("C:$category") }.map { "C:$it" } else {
            val cats = folderPrefs.getString("category_order", null)?.split("|")?.filter { it in categoryDefaults }?.let { it + categoryDefaults.filterNot(it::contains) } ?: categoryDefaults
            val fs = folderPrefs.getString("folder_order", null)?.split("|")?.filter { it.isNotBlank() }?.let { it + folderPrefs.getStringSet("names", emptySet<String>()).orEmpty().filterNot(it::contains) } ?: folderPrefs.getStringSet("names", emptySet<String>())?.toList().orEmpty()
            cats.map { "C:$it" } + fs.map { "F:$it" }
        }
    }
    val categories = displayOrder.filter { it.startsWith("C:") }.map { it.drop(2) }
    val folders = displayOrder.filter { it.startsWith("F:") }.map { it.drop(2) }
    var chatFolders by remember {
        mutableStateOf<Map<Long, String>>(folderPrefs.getString("assignments", "").orEmpty().split("\n").mapNotNull { line ->
            val parts = line.split("|", limit = 2)
            if (parts.size == 2) parts[0].toLongOrNull()?.let { it to parts[1] } else null
        }.toMap())
    }
    var selectedFolder by remember {
        mutableStateOf(folderPrefs.getString("last_selected_folder", "") ?: "")
    }

    BackHandler(enabled = showingArchived || selectedChatIds.isNotEmpty()) {
        if (selectedChatIds.isNotEmpty()) {
            clearChatSelection()
        } else {
            showingArchived = false
            searchQuery = ""
            globalSearchMode = false
            selectedCategory = "Semua"
            selectedFolder = ""
            folderPrefs.edit().putString("last_selected_category", "Semua").putString("last_selected_folder", "").apply()
        }
    }
    fun saveFolderAssignments(updated: Map<Long, String>) {
        chatFolders = updated
        folderPrefs.edit().putString("assignments", updated.entries.joinToString("\n") { "${it.key}|${it.value}" }).apply()
    }
    val archivedChats by TdLibEngine.archivedChatsState
    val visibleChats = if (showingArchived) archivedChats else chats
    val selectedChats = visibleChats.filter { it.id in selectedChatIds }
    val chatListAction by TdLibEngine.chatListActionState
    LaunchedEffect(chatListAction) {
        if (chatListAction.isNotBlank()) {
            val message = chatListAction
            delay(2000)
            if (TdLibEngine.chatListActionState.value == message) {
                TdLibEngine.chatListActionState.value = ""
            }
        }
    }
    val categoryChats = remember(visibleChats, selectedCategory, selectedFolder, chatFolders) {
        val byCategory = when (selectedCategory) {
            "Peribadi" -> visibleChats.filter { it.isPrivate }
            "Kumpulan" -> visibleChats.filter { it.isGroup }
            "Saluran" -> visibleChats.filter { it.isChannel }
            "Bot" -> visibleChats.filter { it.isBot }
            else -> visibleChats
        }
        if (selectedFolder.isNotBlank()) byCategory.filter { chatFolders[it.id] == selectedFolder } else byCategory
    }
    val filteredChats = remember(categoryChats, searchQuery) {
        val query = searchQuery.trim()
        if (query.isEmpty()) categoryChats
        else categoryChats.filter { chat ->
            chat.title.contains(query, ignoreCase = true) ||
                chat.preview.contains(query, ignoreCase = true)
        }
    }
    Box(Modifier.fillMaxWidth().weight(1f)) {
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth().height(52.dp).padding(horizontal = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            if (selectedChatIds.isNotEmpty()) {
                IconButton(onClick = { clearChatSelection() }) { Icon(Icons.Default.Close, contentDescription = "Batal pilihan", tint = ThemeText) }
                Text("${selectedChatIds.size}", color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.weight(1f))
                IconButton(onClick = {
                    if (selectedChats.isNotEmpty() && selectedChats.all { it.isMuted }) {
                        selectedChats.forEach { TdLibEngine.setChatMute(it.id, 0) }
                        clearChatSelection()
                    } else {
                        selectedChats.firstOrNull()?.let { selectedChatForMute = it }
                    }
                }) {
                    Icon(if (selectedChats.isNotEmpty() && selectedChats.all { it.isMuted }) Icons.Default.VolumeUp else Icons.Default.VolumeOff, contentDescription = "Mute / Unmute", tint = ThemeText)
                }
                IconButton(onClick = {
                    selectedChats.forEach { TdLibEngine.archiveChat(it.id, !it.isArchived) }
                    clearChatSelection()
                }) { Icon(Icons.Default.Archive, contentDescription = "Arkib", tint = ThemeText) }
                IconButton(onClick = { showDeleteSelectionConfirm = true }) { Icon(Icons.Default.Delete, contentDescription = "Padam", tint = Color(0xFFFF7777)) }
                Box {
                    IconButton(onClick = { showSelectionActions = true }) { Icon(Icons.Default.MoreVert, contentDescription = "Lagi tindakan", tint = ThemeText) }
                    DropdownMenu(expanded = showSelectionActions, onDismissRequest = { showSelectionActions = false }) {
                        DropdownMenuItem(text = { Text(if (selectedChats.all { it.isPinned }) "Buang pin" else "Pin") }, leadingIcon = { Icon(Icons.Default.PushPin, contentDescription = null) }, onClick = {
                            val pinAll = !selectedChats.all { it.isPinned }
                            selectedChats.forEach { TdLibEngine.setChatPinned(it.id, it.isArchived, pinAll) }
                            clearChatSelection()
                        })
                        DropdownMenuItem(text = { Text("Tambah ke folder") }, leadingIcon = { Icon(Icons.Default.Folder, contentDescription = null) }, onClick = { showSelectionActions = false; showFolderPicker = true })
                        DropdownMenuItem(text = { Text(if (selectedChats.all { it.isMarkedAsUnread }) "Tandakan sudah dibaca" else "Tandakan belum dibaca") }, leadingIcon = { Icon(Icons.Default.DoneAll, contentDescription = null) }, onClick = {
                            val markUnread = !selectedChats.all { it.isMarkedAsUnread }
                            selectedChats.forEach { TdLibEngine.setChatMarkedAsUnread(it.id, markUnread) }
                            clearChatSelection()
                        })
                        DropdownMenuItem(text = { Text("Kosongkan sejarah") }, leadingIcon = { Icon(Icons.Default.DeleteSweep, contentDescription = null) }, onClick = { showSelectionActions = false; showClearSelectionConfirm = true })
                    }
                }
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(if (showingArchived) localizedText(appLanguage, "Arkib", "Archived Chats") else localizedText(appLanguage, "Mesej", "Messages"), color = ThemeText, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
                    Text("${visibleChats.size}", Modifier.padding(start = 7.dp), color = MutedText, fontSize = 12.sp)
                }
                Spacer(Modifier.weight(1f))
                if (!showingArchived) {
                    IconButton(onClick = { showingArchived = true; searchQuery = ""; globalSearchMode = false; selectedCategory = "Semua" }) { Icon(Icons.Default.Archive, contentDescription = "Arkib", tint = ThemeText) }
                    IconButton(onClick = { globalSearchMode = !globalSearchMode; globalSearchQuery = ""; TdLibEngine.searchGlobal("") }) { Icon(Icons.Default.Search, contentDescription = "Global search", tint = ThemeText) }
                    Box {
                        IconButton(onClick = { showMainMenu = true }) { Icon(Icons.Default.MoreVert, contentDescription = "Menu utama", tint = ThemeText) }
                        DropdownMenu(expanded = showMainMenu, onDismissRequest = { showMainMenu = false }) {
                            DropdownMenuItem(text = { Text("Day mode") }, leadingIcon = { Icon(Icons.Default.LightMode, contentDescription = null) }, onClick = { showMainMenu = false; onSetAppearance(true) })
                            DropdownMenuItem(text = { Text("Night mode") }, leadingIcon = { Icon(Icons.Default.DarkMode, contentDescription = null) }, onClick = { showMainMenu = false; onSetAppearance(false) })
                            DropdownMenuItem(text = { Text("New Group") }, leadingIcon = { Icon(Icons.Default.GroupAdd, contentDescription = null) }, onClick = { showMainMenu = false; onOpenCreateMenu() })
                            DropdownMenuItem(text = { Text("Save messages") }, leadingIcon = { Icon(Icons.Default.Bookmark, contentDescription = null) }, onClick = { showMainMenu = false; onOpenSavedMessages() })
                        }
                    }
                } else {
                    IconButton(onClick = { showingArchived = false }) { Icon(Icons.Default.ArrowBack, contentDescription = "Kembali", tint = ThemeText) }
                }
            }
        }
        if (!showingArchived) {
            Row(
                Modifier.fillMaxWidth().height(48.dp).padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    Modifier.weight(1f).fillMaxHeight().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    displayOrder.forEach { item ->
                        if (item.startsWith("C:")) {
                            val category = item.drop(2)
                            val categoryLabel = when (category) {
                                "Semua" -> localizedText(appLanguage, "Semua", "All")
                                "Peribadi" -> localizedText(appLanguage, "Peribadi", "Private")
                                "Kumpulan" -> localizedText(appLanguage, "Kumpulan", "Groups")
                                "Saluran" -> localizedText(appLanguage, "Saluran", "Channels")
                                else -> category
                            }
                            val isSelected = selectedCategory == category && selectedFolder.isBlank()
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    selectedCategory = category
                                    selectedFolder = ""
                                    folderPrefs.edit().putString("last_selected_category", category).putString("last_selected_folder", "").apply()
                                },
                                modifier = Modifier.animateContentSize(animationSpec = tween(when (AnimationMode) { "off" -> 0; "subtle" -> 120; "dynamic" -> 280; else -> 200 })),
                                leadingIcon = if (isSelected) ({ Text("✓", fontSize = 11.sp, fontWeight = FontWeight.Bold) }) else null,
                                label = { Text(categoryLabel, maxLines = 1) },
                                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = AccentColor, selectedLabelColor = Color.White, labelColor = MutedText)
                            )
                        } else if (item.startsWith("F:")) {
                            val folder = item.drop(2)
                            val isSelected = selectedFolder == folder
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    selectedFolder = if (isSelected) "" else folder
                                    folderPrefs.edit().putString("last_selected_folder", selectedFolder).apply()
                                },
                                modifier = Modifier.animateContentSize(animationSpec = tween(when (AnimationMode) { "off" -> 0; "subtle" -> 120; "dynamic" -> 280; else -> 200 })),
                                leadingIcon = if (isSelected) ({ Text("✓", fontSize = 11.sp, fontWeight = FontWeight.Bold) }) else null,
                                label = { Text(folder, maxLines = 1, softWrap = false) },
                                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = AccentColor, selectedLabelColor = Color.White, labelColor = MutedText)
                            )
                        }
                    }
                }
            }
        }
        if (!globalSearchMode) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                singleLine = true,
                placeholder = { Text(localizedText(appLanguage, "Cari chat sedia ada...", "Search existing chats..."), color = MutedText) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Cari", tint = MutedText) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        AnimatedPressIconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Default.Close, contentDescription = "Kosongkan carian", tint = MutedText)
                        }
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = AccentColor,
                    unfocusedBorderColor = PanelColor,
                    cursorColor = AccentColor
                )
            )
    
        }
        if (globalSearchMode && !showingArchived) {
            OutlinedTextField(
                value = globalSearchQuery,
                onValueChange = { globalSearchQuery = it; TdLibEngine.searchGlobal(it) },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                singleLine = true,
                placeholder = { Text("Cari seluruh Telegram...", color = MutedText) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = AccentColor) },
                trailingIcon = { IconButton(onClick = { globalSearchMode = false; globalSearchQuery = ""; TdLibEngine.searchGlobal("") }) { Icon(Icons.Default.Close, contentDescription = "Tutup carian global", tint = MutedText) } },
                colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedBorderColor = AccentColor, unfocusedBorderColor = PanelColor, cursorColor = AccentColor)
            )
        }
        if (chatListAction.isNotBlank()) {
            Text(chatListAction, Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 4.dp), color = if (chatListAction.startsWith("Gagal")) Color(0xFFFF8A80) else AccentColor, fontSize = 12.sp)
        }
        if (visibleChats.isEmpty() && searchQuery.isBlank()) {
            Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = AccentColor, modifier = Modifier.size(28.dp), strokeWidth = 2.dp)
                    Text(if (showingArchived) localizedText(appLanguage, "Tiada chat dalam arkib.", "No archived chats.") else localizedText(appLanguage, "Memuatkan perbualan Telegram...", "Loading Telegram chats..."), Modifier.padding(top = 14.dp), color = MutedText, fontSize = 13.sp)
                }
            }
        } else if (filteredChats.isEmpty() && globalSearchChats.isEmpty() && globalSearchMessages.isEmpty() && !globalSearchLoading) {
            Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                Text(localizedText(appLanguage, "Tiada chat atau mesej yang sepadan.", "No matching chats or messages."), color = MutedText, fontSize = 13.sp)
            }
        } else {
            LazyColumn(
                Modifier.fillMaxWidth().weight(1f).then(
                    if (!showingArchived) Modifier.pointerInput(selectedCategory) {
                        var dragDistance = 0f
                        detectHorizontalDragGestures(
                            onHorizontalDrag = { change, amount ->
                                change.consume()
                                dragDistance += amount
                            },
                            onDragEnd = {
                                val currentIndex = categories.indexOf(selectedCategory).coerceAtLeast(0)
                                if (dragDistance < -70f) {
                                    selectedCategory = categories[(currentIndex + 1) % categories.size]
                                } else if (dragDistance > 70f) {
                                    selectedCategory = categories[(currentIndex - 1 + categories.size) % categories.size]
                                }
                                dragDistance = 0f
                            },
                            onDragCancel = { dragDistance = 0f }
                        )
                    } else Modifier
                )
            ) {
                if (globalSearchMode && globalSearchQuery.isNotBlank()) {
                    if (globalSearchLoading) {
                        item { Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            CircularProgressIndicator(color = AccentColor, modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                            Text("Mencari di seluruh Telegram...", Modifier.padding(start = 10.dp), color = MutedText, fontSize = 12.sp)
                        } }
                    }
                    if (globalSearchChats.isNotEmpty()) {
                        item { Text("Chat awam & channel", Modifier.fillMaxWidth().padding(start = 20.dp, top = 12.dp, bottom = 4.dp), color = AccentColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold) }
                        items(globalSearchChats, key = { "global-chat-${it.id}" }) { chat ->
                            Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp).clip(RoundedCornerShape(14.dp))
                                .combinedClickable(onClick = { onChatClick(chat) }, onLongClick = { selectedChatForMute = chat }).padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                val avatarBitmap = remember(chat.photoPath) { chat.photoPath?.takeIf { it.isNotBlank() }?.let { BitmapFactory.decodeFile(it)?.asImageBitmap() } }
                                if (avatarBitmap != null) Image(bitmap = avatarBitmap, contentDescription = "Gambar profil ${chat.title}", modifier = Modifier.size(44.dp).clip(CircleShape), contentScale = ContentScale.Crop)
                                else Box(Modifier.size(44.dp).clip(CircleShape).background(AccentColor.copy(alpha = 0.16f)), contentAlignment = Alignment.Center) { Text(chat.title.firstOrNull()?.uppercase() ?: "?", color = AccentColor, fontWeight = FontWeight.SemiBold) }
                                Column(Modifier.weight(1f).padding(start = 12.dp)) {
                                    Text(chat.title, color = ThemeText, fontWeight = FontWeight.Medium, maxLines = 1)
                                    Text(chat.preview.ifBlank { "Chat awam Telegram" }, color = MutedText, fontSize = 12.sp, maxLines = 1)
                                }
                            }
                        }
                    }
                    if (globalSearchMessages.isNotEmpty()) {
                        item { Text("Mesej dari semua chat", Modifier.fillMaxWidth().padding(start = 20.dp, top = 12.dp, bottom = 4.dp), color = AccentColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold) }
                        items(globalSearchMessages, key = { "global-message-${it.chatId}-${it.date}-${it.text.hashCode()}" }) { result ->
                            val target = TelegramChatRow(result.chatId, result.chatTitle, result.text, 0, photoPath = result.photoPath)
                            Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 5.dp).clip(RoundedCornerShape(12.dp))
                                .combinedClickable(onClick = { onChatClick(target) }, onLongClick = {}).padding(horizontal = 12.dp, vertical = 9.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                val avatarBitmap = remember(result.photoPath) { result.photoPath?.takeIf { it.isNotBlank() }?.let { BitmapFactory.decodeFile(it)?.asImageBitmap() } }
                                if (avatarBitmap != null) Image(bitmap = avatarBitmap, contentDescription = "Gambar profil ${result.chatTitle}", modifier = Modifier.size(44.dp).clip(CircleShape), contentScale = ContentScale.Crop)
                                else Box(Modifier.size(44.dp).clip(CircleShape).background(AccentColor.copy(alpha = 0.16f)), contentAlignment = Alignment.Center) { Text(result.chatTitle.firstOrNull()?.uppercase() ?: "?", color = AccentColor, fontWeight = FontWeight.SemiBold) }
                                Column(Modifier.weight(1f).padding(start = 12.dp)) {
                                    Text(result.chatTitle, color = ThemeText, fontWeight = FontWeight.Medium, maxLines = 1)
                                    Text(result.text.ifBlank { "Mesej" }, color = MutedText, fontSize = 12.sp, maxLines = 2)
                                }
                            }
                        }
                    }
                    if (globalSearchChats.isEmpty() && globalSearchMessages.isEmpty() && !globalSearchLoading) {
                        item { Text("Tiada hasil carian global.", Modifier.fillMaxWidth().padding(20.dp), color = MutedText, fontSize = 13.sp) }
                    }
                }
                if (!globalSearchMode) items(filteredChats, key = { it.id }) { chat ->
                    val chatItemAnimationDuration = when (AnimationMode) {
                        "off" -> 0
                        "subtle" -> 120
                        "dynamic" -> 280
                        else -> 200
                    }
                    androidx.compose.animation.AnimatedVisibility(
                        modifier = Modifier.animateItemPlacement(animationSpec = tween(chatItemAnimationDuration)),
                        visible = true,
                        enter = androidx.compose.animation.fadeIn(animationSpec = tween(chatItemAnimationDuration)) +
                            androidx.compose.animation.slideInVertically(
                                initialOffsetY = { if (AnimationMode == "dynamic") it / 3 else it / 6 },
                                animationSpec = tween(chatItemAnimationDuration)
                            ) +
                            androidx.compose.animation.expandVertically(animationSpec = tween(chatItemAnimationDuration)),
                        exit = androidx.compose.animation.fadeOut(animationSpec = tween(chatItemAnimationDuration)) +
                            androidx.compose.animation.shrinkVertically(animationSpec = tween(chatItemAnimationDuration))
                    ) {
                    Row(
                        Modifier
                            .animateContentSize(animationSpec = tween(chatItemAnimationDuration))
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 7.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .combinedClickable(onClick = { if (selectedChatIds.isNotEmpty()) toggleChatSelection(chat) else onChatClick(chat) }, onLongClick = { toggleChatSelection(chat) })
                            .background(if (chat.id in selectedChatIds) AccentColor.copy(alpha = 0.14f) else Color.Transparent, RoundedCornerShape(14.dp))
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val chatAvatarBitmap = remember(chat.photoPath) {
                            chat.photoPath?.takeIf { it.isNotBlank() }?.let { BitmapFactory.decodeFile(it)?.asImageBitmap() }
                        }
                        val chatAvatarColor = contactAvatarColor(chat.id)
                        Box(
                            Modifier.size(52.dp).clip(CircleShape)
                                .background(chatAvatarColor),
                            contentAlignment = Alignment.Center
                        ) {
                            if (chatAvatarBitmap != null) {
                                Image(
                                    bitmap = chatAvatarBitmap,
                                    contentDescription = localizedText(appLanguage, "Gambar profil ${chat.title}", "Profile picture of ${chat.title}"),
                                    modifier = Modifier.fillMaxSize().clip(CircleShape),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                Text(
                                    chat.title.trim().take(1).uppercase().ifBlank { "T" },
                                    color = Color.White,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        val previewThumbBitmap = remember(chat.previewThumbnailPath) {
                            chat.previewThumbnailPath?.takeIf { it.isNotBlank() }?.let { BitmapFactory.decodeFile(it)?.asImageBitmap() }
                        }
                        if (previewThumbBitmap != null) {
                            Box(Modifier.padding(start = 8.dp).size(48.dp).clip(RoundedCornerShape(8.dp))) {
                                Image(
                                    bitmap = previewThumbBitmap,
                                    contentDescription = if (chat.previewMediaType == "video") "Thumbnail video" else "Thumbnail media",
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                                if (chat.previewMediaType == "video" || chat.previewMediaType == "animation") {
                                    Box(Modifier.align(Alignment.Center).size(22.dp).clip(CircleShape).background(Color.Black.copy(alpha = 0.55f)), contentAlignment = Alignment.Center) {
                                        Icon(Icons.Default.PlayArrow, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                                    }
                                }
                            }
                        }
                        Column(Modifier.weight(1f).padding(start = 13.dp), verticalArrangement = Arrangement.Center) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(chat.title, color = ThemeText, fontWeight = FontWeight.SemiBold, maxLines = 1)
                                if (chat.isMuted) Icon(Icons.Default.NotificationsOff, contentDescription = localizedText(appLanguage, "Notifikasi disenyapkan", "Notifications muted"), tint = MutedText, modifier = Modifier.padding(start = 5.dp).size(15.dp))
                                if (chat.isArchived) Text("  📦", fontSize = 12.sp)
                                if (chat.isPinned) Text("  📌", fontSize = 12.sp)
                                if (chat.isMarkedAsUnread) Text("  • ${localizedText(appLanguage, "Belum dibaca", "Unread")}", color = AccentColor, fontSize = 11.sp)
                            }
                            Text(chat.preview, color = MutedText, fontSize = 13.sp, maxLines = if (chatListLines == 3) 2 else 1, lineHeight = 16.sp)
                        }
                        if (chat.unreadCount > 0) {
                            Box(Modifier.padding(start = 8.dp).defaultMinSize(minWidth = 22.dp).clip(CircleShape).background(AccentColor).padding(horizontal = 6.dp, vertical = 3.dp), contentAlignment = Alignment.Center) {
                                androidx.compose.animation.AnimatedContent(
                                    targetState = chat.unreadCount.coerceAtMost(999),
                                    transitionSpec = {
                                        (androidx.compose.animation.fadeIn(tween(when (AnimationMode) { "off" -> 0; "subtle" -> 100; "dynamic" -> 220; else -> 160 })) +
                                            androidx.compose.animation.scaleIn(initialScale = 0.75f, animationSpec = tween(when (AnimationMode) { "off" -> 0; "subtle" -> 100; "dynamic" -> 220; else -> 160 }))) togetherWith
                                            androidx.compose.animation.fadeOut(tween(when (AnimationMode) { "off" -> 0; "subtle" -> 80; "dynamic" -> 180; else -> 130 }))
                                    },
                                    label = "unreadBadgeCount"
                                ) { count ->
                                    Text(count.toString(), color = ThemeText, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                    }
                }
            }
        }
    }
    Box(Modifier.align(Alignment.BottomEnd).padding(end = 20.dp, bottom = 18.dp)) {
        FloatingActionButton(
            onClick = onOpenCreateMenu,
            containerColor = AccentColor,
            contentColor = Color.White,
            shape = CircleShape
        ) {
            Icon(Icons.Default.Add, contentDescription = localizedText(appLanguage, "Mesej baharu", "New message"))
        }
    }
    }
    if (showFolderPicker) {
        AlertDialog(onDismissRequest = { showFolderPicker = false }, title = { Text("Tambah ke folder") }, text = {
            Column(Modifier.fillMaxWidth().heightIn(max = 360.dp).verticalScroll(rememberScrollState())) {
                folders.forEach { folder ->
                    TextButton(onClick = {
                        val updated = chatFolders.toMutableMap()
                        selectedChats.forEach { chat -> if (updated[chat.id] == folder) updated.remove(chat.id) else updated[chat.id] = folder }
                        saveFolderAssignments(updated)
                        showFolderPicker = false
                        clearChatSelection()
                    }, modifier = Modifier.fillMaxWidth()) { Text(folder, modifier = Modifier.fillMaxWidth()) }
                }
                if (folders.isEmpty()) Text("Belum ada folder. Cipta folder melalui Tetapan.", color = MutedText)
            }
        }, confirmButton = { TextButton(onClick = { showFolderPicker = false }) { Text("Tutup") } })
    }
    if (showClearSelectionConfirm) {
        AlertDialog(onDismissRequest = { showClearSelectionConfirm = false }, title = { Text("Kosongkan sejarah chat?") },
            text = { Text("Sejarah mesej bagi ${selectedChatIds.size} chat yang dipilih akan dikosongkan.") },
            confirmButton = { TextButton(onClick = {
                selectedChats.forEach { TdLibEngine.clearBotChatHistory(it.id) }
                showClearSelectionConfirm = false
                clearChatSelection()
            }) { Text("Kosongkan") } },
            dismissButton = { TextButton(onClick = { showClearSelectionConfirm = false }) { Text("Batal") } })
    }
    if (showDeleteSelectionConfirm) {
        AlertDialog(onDismissRequest = { showDeleteSelectionConfirm = false }, title = { Text("Padam chat?") },
            text = { Text("Chat yang dipilih akan dipadam daripada senarai dan sejarahnya akan dibuang.") },
            confirmButton = { TextButton(onClick = {
                selectedChats.forEach { TdLibEngine.deleteChatFromList(it.id) }
                showDeleteSelectionConfirm = false
                clearChatSelection()
            }) { Text("Padam", color = Color(0xFFFF7777)) } },
            dismissButton = { TextButton(onClick = { showDeleteSelectionConfirm = false }) { Text("Batal") } })
    }
    selectedChatForMute?.let { selectedChat ->
        val muteTargetIds = selectedChatIds.takeIf { it.size > 1 && selectedChat.id in it } ?: setOf(selectedChat.id)
        AlertDialog(
            onDismissRequest = { selectedChatForMute = null },
            title = { Text(localizedText(appLanguage, "Notifikasi chat", "Chat notifications")) },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 420.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(if (muteTargetIds.size > 1) "${muteTargetIds.size} chat dipilih" else selectedChat.title, color = MutedText, fontSize = 13.sp)
                    Text(localizedText(appLanguage, "Senyapkan notifikasi:", "Mute notifications:"))
                    TextButton(onClick = {
                        muteTargetIds.forEach { TdLibEngine.setChatMute(it, 60 * 60) }
                        selectedChatForMute = null
                        clearChatSelection()
                    }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "1 jam", "1 hour")) }
                    TextButton(onClick = {
                        muteTargetIds.forEach { TdLibEngine.setChatMute(it, 8 * 60 * 60) }
                        selectedChatForMute = null
                        clearChatSelection()
                    }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "8 jam", "8 hours")) }
                    TextButton(onClick = {
                        muteTargetIds.forEach { TdLibEngine.setChatMute(it, 2 * 24 * 60 * 60) }
                        selectedChatForMute = null
                        clearChatSelection()
                    }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "2 hari", "2 days")) }
                    TextButton(onClick = {
                        muteTargetIds.forEach { TdLibEngine.setChatMute(it, 366 * 24 * 60 * 60) }
                        selectedChatForMute = null
                        clearChatSelection()
                    }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "Selamanya", "Forever")) }
                    if (selectedChat.isMuted) {
                        TextButton(onClick = {
                            muteTargetIds.forEach { TdLibEngine.setChatMute(it, 0) }
                            selectedChatForMute = null
                            clearChatSelection()
                        }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "Bunyikan notifikasi", "Unmute notifications")) }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { selectedChatForMute = null
                        if (muteTargetIds.size > 1) clearChatSelection() }) { Text(localizedText(appLanguage, "Tutup", "Close")) }
            }
        )
    }
}

@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
private fun ColumnScope.CallHistoryScreen(appLanguage: String) {
    var missedOnly by remember { mutableStateOf(false) }
    var showNewCallPicker by remember { mutableStateOf(false) }
    val calls by TdLibEngine.callHistoryState
    val loading by TdLibEngine.callHistoryLoadingState
    val error by TdLibEngine.callHistoryErrorState
    LaunchedEffect(missedOnly) { TdLibEngine.loadCallHistory(missedOnly) }
    Box(Modifier.fillMaxWidth().weight(1f)) {
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(localizedText(appLanguage, "Sejarah panggilan", "Call history"), color = ThemeText, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.weight(1f))
            AnimatedPressIconButton(onClick = { TdLibEngine.loadCallHistory(missedOnly) }) { Icon(Icons.Default.Refresh, contentDescription = localizedText(appLanguage, "Muat semula", "Refresh"), tint = AccentColor) }
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = !missedOnly, onClick = { missedOnly = false }, label = { Text(localizedText(appLanguage, "Semua", "All")) })
            FilterChip(selected = missedOnly, onClick = { missedOnly = true }, label = { Text(localizedText(appLanguage, "Tidak dijawab", "Missed")) })
        }
        when {
            loading && calls.isEmpty() -> Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = AccentColor) }
            error.isNotBlank() -> Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) { Text(error, color = Color(0xFFFF8A80), modifier = Modifier.padding(20.dp)) }
            calls.isEmpty() -> Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) { Text(if (missedOnly) localizedText(appLanguage, "Tiada panggilan tidak dijawab.", "No missed calls.") else localizedText(appLanguage, "Belum ada sejarah panggilan.", "No call history yet."), color = MutedText) }
            else -> LazyColumn(Modifier.fillMaxWidth().weight(1f)) {
                items(calls, key = { it.chatId.toString() + "_" + it.date.toString() + "_" + it.outgoing.toString() }) { call ->
                    val time = remember(call.date) { SimpleDateFormat("dd MMM, HH:mm", Locale.getDefault()).format(Date(call.date * 1000L)) }
                    val callAnimationDuration = when (AnimationMode) {
                        "off" -> 0
                        "subtle" -> 110
                        "dynamic" -> 240
                        else -> 170
                    }
                    androidx.compose.animation.AnimatedVisibility(
                        visible = true,
                        enter = androidx.compose.animation.fadeIn(tween(callAnimationDuration)) +
                            androidx.compose.animation.slideInVertically(tween(callAnimationDuration)) { it / 5 } +
                            androidx.compose.animation.expandVertically(tween(callAnimationDuration)),
                        exit = androidx.compose.animation.fadeOut(tween(callAnimationDuration)) +
                            androidx.compose.animation.shrinkVertically(tween(callAnimationDuration))
                    ) {
                        Column(
                            Modifier.fillMaxWidth()
                                .animateItemPlacement(animationSpec = tween(callAnimationDuration))
                                .animateContentSize(animationSpec = tween(callAnimationDuration))
                        ) {
                            Row(Modifier.fillMaxWidth().clickable { TdLibEngine.startVoiceCallToChat(call.chatId) }.padding(horizontal = 18.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Box(Modifier.size(48.dp).clip(CircleShape).background(PanelColor), contentAlignment = Alignment.Center) { Icon(if (call.missed) Icons.Default.CallEnd else Icons.Default.Call, contentDescription = null, tint = if (call.missed) Color(0xFFFF7777) else Color(0xFF69D99A)) }
                                Column(Modifier.weight(1f).padding(start = 13.dp)) {
                                    Text(call.title, color = ThemeText, fontWeight = FontWeight.SemiBold, maxLines = 1)
                                    Text(when { call.missed && !call.outgoing -> localizedText(appLanguage, "Panggilan tidak dijawab", "Missed call"); call.missed && call.outgoing -> localizedText(appLanguage, "Panggilan dibatalkan", "Cancelled call"); call.outgoing -> localizedText(appLanguage, "Panggilan keluar", "Outgoing call"); else -> localizedText(appLanguage, "Panggilan masuk", "Incoming call") }, color = if (call.missed) Color(0xFFFF8A80) else MutedText, fontSize = 12.sp)
                                    Text(time, color = MutedText, fontSize = 11.sp)
                                }
                                Text(if (call.durationSeconds > 0) String.format(Locale.getDefault(), "%d:%02d", call.durationSeconds / 60, call.durationSeconds % 60) else if (call.missed) "—" else "0:00", color = MutedText, fontSize = 12.sp)
                            }
                            HorizontalDivider(color = PanelColor, thickness = 0.7.dp)
                        }
                    }
                }
            }
        }
    }
    Box(Modifier.align(Alignment.BottomEnd).padding(end = 20.dp, bottom = 18.dp)) {
        FloatingActionButton(onClick = { TdLibEngine.loadContacts(); showNewCallPicker = true }, containerColor = AccentColor, contentColor = Color.White, shape = CircleShape) {
            Icon(Icons.Default.Add, contentDescription = localizedText(appLanguage, "Panggilan baharu", "New call"))
        }
    }
    }
    if (showNewCallPicker) {
        val contacts by TdLibEngine.contactsState
        AlertDialog(
            onDismissRequest = { showNewCallPicker = false },
            title = { Text(localizedText(appLanguage, "Panggilan baharu", "New call"), color = ThemeText) },
            text = {
                if (contacts.isEmpty()) {
                    Text(localizedText(appLanguage, "Tiada kenalan Telegram. Tambah kenalan dahulu.", "No Telegram contacts. Add a contact first."), color = MutedText)
                } else {
                    LazyColumn(Modifier.heightIn(max = 360.dp)) {
                        items(contacts, key = { it.userId }) { contact ->
                            Row(
                                Modifier.fillMaxWidth().clickable {
                                    showNewCallPicker = false
                                    TdLibEngine.openPrivateChat(contact.userId) { chatId -> TdLibEngine.startVoiceCallToChat(chatId) }
                                }.padding(vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(Modifier.size(38.dp).clip(CircleShape).background(PanelColor), contentAlignment = Alignment.Center) {
                                    Text(contact.name.take(1).uppercase(), color = AccentColor)
                                }
                                Text(contact.name, color = ThemeText, modifier = Modifier.padding(start = 12.dp))
                                Spacer(Modifier.weight(1f))
                                Icon(Icons.Default.Call, contentDescription = null, tint = AccentColor)
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showNewCallPicker = false }) { Text(localizedText(appLanguage, "Tutup", "Close"), color = AccentColor) } },
            containerColor = PanelColor
        )
    }
}
@Composable
private fun MediaAlbumGrid(
    media: List<TelegramMessageRow>,
    onImageClick: (TelegramMessageRow) -> Unit,
    expanded: Boolean = false,
    onExpandClick: (() -> Unit)? = null
) {
    val visibleMedia = if (expanded) media else media.take(4)
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(2.dp)) {
        visibleMedia.chunked(2).forEachIndexed { rowIndex, rowItems ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                rowItems.forEachIndexed { columnIndex, item ->
                    val itemIndex = rowIndex * 2 + columnIndex
                    Box(
                        Modifier.weight(1f).height(142.dp).clip(RoundedCornerShape(5.dp))
                            .background(Color(0xFF101820)),
                        contentAlignment = Alignment.Center
                    ) {
                        val path = item.mediaPath
                        val previewPath = path ?: item.mediaThumbnailPath
                        if (!previewPath.isNullOrBlank()) {
                            val bitmap by produceState<android.graphics.Bitmap?>(initialValue = null, previewPath) {
                                value = withContext(Dispatchers.IO) { BitmapFactory.decodeFile(previewPath) }
                            }
                            if (bitmap != null) {
                                Box(Modifier.fillMaxSize().clickable { onImageClick(item) }) {
                                    Image(
                                        bitmap = bitmap!!.asImageBitmap(),
                                        contentDescription = if (item.mediaType == "video") "Thumbnail video" else "Gambar dalam album",
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = ContentScale.Crop
                                    )
                                    if (item.mediaType == "video") {
                                        Box(
                                            Modifier.align(Alignment.Center).size(38.dp)
                                                .clip(CircleShape).background(Color.Black.copy(alpha = 0.55f)),
                                            contentAlignment = Alignment.Center
                                        ) { Text("▶", color = Color.White, fontSize = 17.sp) }
                                    }
                                }
                            } else CircularProgressIndicator(color = Color.White)
                        } else {
                            Box(Modifier.fillMaxSize().clickable { onImageClick(item) }, contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.Download, contentDescription = "Muat turun", tint = Color.White)
                            }
                        }
                        if (item.mediaPath.isNullOrBlank() && !item.mediaThumbnailPath.isNullOrBlank()) {
                            Box(
                                Modifier.align(Alignment.BottomEnd).padding(7.dp)
                                    .size(30.dp).clip(CircleShape)
                                    .background(Color.Black.copy(alpha = 0.68f))
                                    .clickable { TdLibEngine.downloadMedia(item.id) },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Download, contentDescription = "Muat turun media", tint = Color.White, modifier = Modifier.size(18.dp))
                            }
                        }
                        if (!expanded && itemIndex == 3 && media.size > 4) {
                            Box(
                                Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.62f))
                                    .clickable {
                                        if (onExpandClick != null) onExpandClick() else onImageClick(item)
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text("+${media.size - 4}", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
                if (rowItems.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
private fun ColumnScope.ChatScreen(
    appLanguage: String,
    onBack: () -> Unit,
    autoAnswerCallId: Int?,
    onAutoAnswerHandled: () -> Unit
) {
    val appContext = LocalContext.current
    val title by TdLibEngine.activeChatTitleState
    val chatAction by TdLibEngine.chatActionState
    val voiceCall by TdLibEngine.voiceCallState
    val voiceCallError by TdLibEngine.voiceCallErrorState
    var voiceMuted by remember { mutableStateOf(false) }
    var callPermissionAction by remember { mutableStateOf("start") }
    val activeChatId by TdLibEngine.activeChatIdState
    val botCommands by TdLibEngine.botCommandsState
    val stickerRows by TdLibEngine.stickerRowsState
    val favoriteStickerRows by TdLibEngine.favoriteStickerRowsState
    val stickersLoading by TdLibEngine.stickersLoadingState
    val trendingStickerSets by TdLibEngine.trendingStickerSetsState
    val trendingStickersLoading by TdLibEngine.trendingStickersLoadingState
    var showBotCommands by remember { mutableStateOf(false) }
    var showBotReplyKeyboard by remember(activeChatId) { mutableStateOf(true) }
    val messages by TdLibEngine.messagesState
    var activeVoicePath by remember(activeChatId) { mutableStateOf<String?>(null) }
    var activeVoicePlaying by remember(activeChatId) { mutableStateOf(false) }
    var activeVoicePrepared by remember(activeChatId) { mutableStateOf(false) }
    var activeVoiceDuration by remember(activeChatId) { mutableIntStateOf(0) }
    var activeVoicePosition by remember(activeChatId) { mutableIntStateOf(0) }
    var activeVoiceSpeedIndex by remember(activeChatId) { mutableIntStateOf(0) }
    val activeVoiceSpeeds = listOf(1f, 1.5f, 2f)
    val activeVoicePlayer = remember(activeChatId) { MediaPlayer() }
    fun toggleVoicePlayback(path: String) {
        try {
            if (activeVoicePath == path && activeVoicePrepared) {
                if (activeVoicePlaying) { activeVoicePlayer.pause(); activeVoicePlaying = false }
                else {
                    if (activeVoicePosition >= activeVoiceDuration) activeVoicePlayer.seekTo(0)
                    activeVoicePlayer.start(); activeVoicePlaying = true
                }
            } else {
                activeVoicePlayer.reset()
                activeVoicePath = path; activeVoicePrepared = false; activeVoicePlaying = false
                activeVoicePosition = 0; activeVoiceDuration = 0
                activeVoicePlayer.setDataSource(path)
                activeVoicePlayer.setOnPreparedListener { media ->
                    activeVoiceDuration = media.duration.coerceAtLeast(1)
                    activeVoicePrepared = true; media.start(); activeVoicePlaying = true
                }
                activeVoicePlayer.setOnCompletionListener {
                    activeVoicePlaying = false; activeVoicePosition = 0; it.seekTo(0)
                }
                activeVoicePlayer.prepareAsync()
            }
        } catch (_: Exception) { activeVoicePlaying = false; activeVoicePrepared = false }
    }
    DisposableEffect(activeVoicePlayer) { onDispose { runCatching { activeVoicePlayer.release() } } }
    LaunchedEffect(activeVoicePlaying, activeVoicePrepared) {
        while (activeVoicePlaying && activeVoicePrepared) {
            runCatching {
                activeVoicePosition = activeVoicePlayer.currentPosition
                if (!activeVoicePlayer.isPlaying) activeVoicePlaying = false
            }
            delay(100)
        }
    }
    LaunchedEffect(activeVoiceSpeedIndex, activeVoicePrepared) {
        if (activeVoicePrepared && Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            runCatching { activeVoicePlayer.playbackParams = activeVoicePlayer.playbackParams.setSpeed(activeVoiceSpeeds[activeVoiceSpeedIndex]) }
        }
    }
    val botReplyKeyboardRows = messages.lastOrNull { message -> message.botButtonRows.any { row -> row.any { it.type == "text" } } }?.botButtonRows?.filter { row -> row.isNotEmpty() && row.all { it.type == "text" } }.orEmpty()
    val pollVoters by TdLibEngine.pollVotersState
    val pollVotersLoading by TdLibEngine.pollVotersLoadingState
    val pollVotersError by TdLibEngine.pollVotersErrorState
    val pollVotersHasMore by TdLibEngine.pollVotersHasMoreState
    val pinnedMessageId by TdLibEngine.pinnedMessageIdState
    val pinnedMessages by TdLibEngine.pinnedMessagesState
    val pinnedMessagesLoading by TdLibEngine.pinnedMessagesLoadingState
    var showPinnedMessages by remember { mutableStateOf(false) }
    var showAutoDeleteDialog by remember { mutableStateOf(false) }
    var showChatOptionsMenu by remember { mutableStateOf(false) }
    var showMuteOptionsDialog by remember { mutableStateOf(false) }
    var showBotClearHistoryConfirm by remember { mutableStateOf(false) }
    var showClearChatConfirm by remember { mutableStateOf(false) }
    var showDeleteChatConfirm by remember { mutableStateOf(false) }
    var showBotDeleteBlockConfirm by remember { mutableStateOf(false) }
    var showFullStoryErrorDialog by remember { mutableStateOf(false) }
    val chatAutoDeleteTime by TdLibEngine.chatAutoDeleteTimeState
    val loading by TdLibEngine.messagesLoadingState
    val error by TdLibEngine.messageErrorState
    fun openBotExternalUrl(rawUrl: String) {
        val trimmedUrl = rawUrl.trim()
        val normalizedUrl = when {
            trimmedUrl.startsWith("//") -> "https:$trimmedUrl"
            trimmedUrl.matches(Regex("^[A-Za-z][A-Za-z0-9+.-]*:.*")) -> trimmedUrl
            else -> "https://$trimmedUrl"
        }
        val uri = runCatching { Uri.parse(normalizedUrl) }.getOrNull()
        if (uri == null) {
            android.widget.Toast.makeText(appContext, "Pautan bot tidak sah.", android.widget.Toast.LENGTH_SHORT).show()
            return
        }
        val host = uri.host?.lowercase(Locale.ROOT).orEmpty()
        val isTelegramLink = uri.scheme.equals("tg", true) || host == "t.me" || host == "www.t.me" || host == "m.t.me" || host == "telegram.me" || host == "www.telegram.me"
        if (isTelegramLink) {
            val path = uri.path.orEmpty().trim('/')
            val inviteHash = when {
                uri.scheme.equals("tg", true) && host == "join" -> uri.getQueryParameter("invite")
                uri.scheme.equals("tg", true) && host == "resolve" -> null
                path.startsWith("+") -> path.removePrefix("+").substringBefore('/')
                path.startsWith("joinchat/") -> path.substringAfter("joinchat/").substringBefore('/')
                else -> null
            }
            if (!inviteHash.isNullOrBlank()) {
                TdLibEngine.joinChatByInviteLink("https://t.me/+" + inviteHash)
                return
            }
            if (path == "share/url" || (uri.scheme.equals("tg", true) && host == "msg_url")) {
                val sharedUrl = uri.getQueryParameter("url").orEmpty()
                val sharedText = uri.getQueryParameter("text").orEmpty()
                val content = listOf(sharedText, sharedUrl).filter { it.isNotBlank() }.joinToString("\n")
                if (content.isNotBlank()) {
                    val sendIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, content)
                    }
                    runCatching { appContext.startActivity(Intent.createChooser(sendIntent, "Kongsi pautan")) }
                        .onFailure { android.widget.Toast.makeText(appContext, "Tidak dapat membuka perkongsian.", android.widget.Toast.LENGTH_SHORT).show() }
                } else {
                    android.widget.Toast.makeText(appContext, "Pautan perkongsian kosong.", android.widget.Toast.LENGTH_SHORT).show()
                }
                return
            }
            val username = if (uri.scheme.equals("tg", true) && host == "resolve") uri.getQueryParameter("domain")
                else uri.pathSegments.firstOrNull { it.isNotBlank() && it != "s" && it != "share" }
            val startParameter = uri.getQueryParameter("start")
                ?: uri.getQueryParameter("startapp")
            if (!username.isNullOrBlank() && username.matches(Regex("[A-Za-z][A-Za-z0-9_]{4,31}"))) {
                TdLibEngine.openPublicChat(username, startParameter)
            } else {
                android.widget.Toast.makeText(appContext, "Pautan Telegram ini belum disokong.", android.widget.Toast.LENGTH_LONG).show()
            }
            return
        }
        if (uri.scheme != "https" && uri.scheme != "http") {
            android.widget.Toast.makeText(appContext, "Jenis pautan tidak disokong.", android.widget.Toast.LENGTH_SHORT).show()
            return
        }
        runCatching { appContext.startActivity(Intent(Intent.ACTION_VIEW, uri)) }.onFailure {
            android.widget.Toast.makeText(appContext, "Pautan bot tidak dapat dibuka.", android.widget.Toast.LENGTH_SHORT).show()
        }
    }
    var botAlertText by remember { mutableStateOf("") }
    var botMiniAppLaunch by remember { mutableStateOf<BotMiniAppLaunch?>(null) }
    val pendingMiniAppShortcut = TdLibEngine.pendingMiniAppShortcutState.value
    LaunchedEffect(TdLibEngine.authStepState.value, pendingMiniAppShortcut) {
        if (TdLibEngine.authStepState.value == "ready" && pendingMiniAppShortcut != null) {
            TdLibEngine.pendingMiniAppShortcutState.value = null
            TdLibEngine.openBotWebApp(
                pendingMiniAppShortcut.url,
                pendingMiniAppShortcut.buttonText,
                pendingMiniAppShortcut.chatId,
                pendingMiniAppShortcut.botUserId
            )
        }
    }
    LaunchedEffect(error) {
        if (error.startsWith("BOT_EXTERNAL_URL:")) {
            val target = error.removePrefix("BOT_EXTERNAL_URL:").trim()
            TdLibEngine.messageErrorState.value = ""
            openBotExternalUrl(target)
        } else if (error.startsWith("BOT_ALERT:")) {
            botAlertText = error.removePrefix("BOT_ALERT:").trim()
            TdLibEngine.messageErrorState.value = ""
        } else if (error.startsWith("BOT_NOTICE:")) {
            val notice = error.removePrefix("BOT_NOTICE:").trim()
            TdLibEngine.messageErrorState.value = ""
            if (notice.isNotBlank()) android.widget.Toast.makeText(appContext, notice, android.widget.Toast.LENGTH_LONG).show()
        } else if (error.startsWith("BOT_URL:")) {
            val payload = error.removePrefix("BOT_URL:").trim()
            TdLibEngine.messageErrorState.value = ""
            try {
                val launch = JSONObject(payload)
                val botUrl = launch.getString("url")
                val uri = Uri.parse(botUrl)
                if ((uri.scheme == "https" || uri.scheme == "http") && !uri.host.isNullOrBlank()) {
                    botMiniAppLaunch = BotMiniAppLaunch(
                        url = botUrl,
                        launchId = launch.getLong("launchId"),
                        botUserId = launch.getLong("botUserId"),
                        buttonText = launch.optString("buttonText"),
                        chatId = launch.optLong("chatId", TdLibEngine.activeChatIdState.value ?: 0L)
                    )
                } else {
                    android.widget.Toast.makeText(appContext, "Pautan Mini App tidak sah.", android.widget.Toast.LENGTH_SHORT).show()
                }
            } catch (_: Exception) {
                android.widget.Toast.makeText(appContext, "Maklumat Mini App tidak sah.", android.widget.Toast.LENGTH_SHORT).show()
            }
        }
    }
    botMiniAppLaunch?.let { launch ->
        BotMiniAppDialog(
            launch = launch,
            onDismiss = {
                TdLibEngine.closeBotMiniApp(launch.launchId)
                botMiniAppLaunch = null
            }
        )
    }
    val botInlineResults by TdLibEngine.botInlineResultsState
    val botInlineLoading by TdLibEngine.botInlineLoadingState
    val showBotInlinePicker by TdLibEngine.botInlinePickerState
    if (showBotInlinePicker) {
        AlertDialog(
            onDismissRequest = { TdLibEngine.botInlinePickerState.value = false },
            title = { Text("Keputusan inline bot", color = ThemeText) },
            text = {
                Column(Modifier.fillMaxWidth().heightIn(max = 420.dp)) {
                    if (botInlineLoading) {
                        Row(Modifier.fillMaxWidth().padding(20.dp), horizontalArrangement = Arrangement.Center) {
                            CircularProgressIndicator(color = AccentColor)
                        }
                    } else if (botInlineResults.isEmpty()) {
                        Text("Tiada keputusan untuk dipaparkan.", color = MutedText, modifier = Modifier.padding(vertical = 16.dp))
                    } else {
                        LazyColumn(Modifier.heightIn(max = 380.dp)) {
                            items(botInlineResults, key = { it.id }) { item ->
                                Column(
                                    Modifier.fillMaxWidth().clickable { TdLibEngine.sendBotInlineResult(item.id) }.padding(vertical = 9.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(item.title.ifBlank { item.type }, color = ThemeText, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                                        Text(item.type, color = AccentColor, fontSize = 10.sp)
                                    }
                                    if (item.description.isNotBlank()) Text(item.description, color = MutedText, fontSize = 12.sp, maxLines = 2)
                                }
                                HorizontalDivider(color = ThemeOutline.copy(alpha = 0.45f))
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { TdLibEngine.botInlinePickerState.value = false }) { Text("Tutup", color = AccentColor) }
            },
            containerColor = PanelColor,
            titleContentColor = ThemeText,
            textContentColor = ThemeText
        )
    }
    if (botAlertText.isNotBlank()) {
        AlertDialog(
            onDismissRequest = { botAlertText = "" },
            title = { Text("Mesej bot") },
            text = { Text(botAlertText) },
            confirmButton = {
                TextButton(onClick = { botAlertText = "" }) { Text("OK") }
            }
        )
    }
    var draft by remember { mutableStateOf("") }
    var draftLoadedForChatId by remember { mutableStateOf<Long?>(null) }
    var draftUserEdited by remember { mutableStateOf(false) }
    val botInlineQuery by TdLibEngine.botInlineQueryState
    LaunchedEffect(botInlineQuery) {
        val inlineText = botInlineQuery
        if (!inlineText.isNullOrBlank()) {
            draft = inlineText
            draftUserEdited = true
            TdLibEngine.botInlineQueryState.value = null
        }
    }
    val draftPrefs = remember(appContext) {
        appContext.getSharedPreferences("ntchat_message_drafts", android.content.Context.MODE_PRIVATE)
    }
    val latestDraft by rememberUpdatedState(draft)
    LaunchedEffect(activeChatId) {
        val chatId = activeChatId
        if (chatId != null) {
            draftLoadedForChatId = null
            draftUserEdited = false
            draft = draftPrefs.getString("chat_$chatId", "").orEmpty()
            draftLoadedForChatId = chatId
        } else {
            draft = ""
            draftLoadedForChatId = null
        }
    }
    LaunchedEffect(draft, activeChatId, draftLoadedForChatId) {
        val chatId = activeChatId
        if (chatId != null && draftLoadedForChatId == chatId) {
            delay(250)
            if (activeChatId == chatId && draftLoadedForChatId == chatId) {
                draftPrefs.edit().putString("chat_$chatId", draft).apply()
            }
        }
    }
    DisposableEffect(activeChatId) {
        val chatId = activeChatId
        onDispose {
            if (chatId != null && draftLoadedForChatId == chatId) {
                draftPrefs.edit().putString("chat_$chatId", latestDraft).apply()
            }
        }
    }
    LaunchedEffect(draft, activeChatId, draftLoadedForChatId, draftUserEdited) {
        val chatId = activeChatId
        if (chatId != null && draftLoadedForChatId == chatId && draftUserEdited) {
            delay(700)
            if (activeChatId == chatId && draftLoadedForChatId == chatId && draftUserEdited) {
                TdLibEngine.syncChatDraft(chatId, draft)
            }
        }
    }
    val linkPreview by TdLibEngine.linkPreviewState
    var includeLinkPreview by remember { mutableStateOf(true) }
    var showAttachmentMenu by remember { mutableStateOf(false) }
    var showEmojiPicker by remember { mutableStateOf(false) }
    var showStickerPicker by remember { mutableStateOf(false) }
    var showStickerPickerExpanded by remember { mutableStateOf(false) }
    var selectedEmojiCategory by remember { mutableStateOf(0) }
    var emojiSearchQuery by remember { mutableStateOf("") }
    var recentEmojis by remember { mutableStateOf<List<String>>(emptyList()) }
    var selectedStickerSet by remember { mutableStateOf("") }
    var showTrendingStickerSets by remember { mutableStateOf(false) }
    var showCreatePoll by remember { mutableStateOf(false) }
    var showScheduledMessages by remember { mutableStateOf(false) }
    var scheduledMessages by remember { mutableStateOf<List<TdApi.Message>>(emptyList()) }
    LaunchedEffect(activeChatId) {
        scheduledMessages = emptyList()
        showScheduledMessages = false
        activeChatId?.let { chatId ->
            TdLibEngine.loadScheduledMessages(chatId) { loaded ->
                if (activeChatId == chatId) scheduledMessages = loaded
            }
        }
    }
    var showPollVotersDialog by remember { mutableStateOf(false) }
    var selectedPollOptionName by remember { mutableStateOf("") }
    var selectedPollChatId by remember { mutableStateOf<Long?>(null) }
    var selectedPollMessageId by remember { mutableStateOf<Long?>(null) }
    var selectedPollOptionId by remember { mutableIntStateOf(0) }
    var showArticleLinkDialog by remember { mutableStateOf(false) }
    var articleUrlDraft by remember { mutableStateOf("") }
    var showChecklistDialog by remember { mutableStateOf(false) }
    var checklistDraft by remember { mutableStateOf("") }
    var pollQuestionDraft by remember { mutableStateOf("") }
    val pollAnswerDrafts = remember { mutableStateListOf("", "") }
    var pollMultipleAnswers by remember { mutableStateOf(false) }
    var pollAnonymous by remember { mutableStateOf(true) }
    var pollIsQuiz by remember { mutableStateOf(false) }
    var botPollForceRegular by remember { mutableStateOf(false) }
    var botPollForceQuiz by remember { mutableStateOf(false) }
    var showBotUsersPicker by remember { mutableStateOf(false) }
    var botUsersMessageId by remember { mutableLongStateOf(0L) }
    var botUsersButtonId by remember { mutableIntStateOf(0) }
    var botUsersMaxQuantity by remember { mutableIntStateOf(1) }
    val botSelectedUserIds = remember { mutableStateListOf<Long>() }
    var showBotChatPicker by remember { mutableStateOf(false) }
    var showBotCallbackPassword by remember { mutableStateOf(false) }
    var botCallbackPassword by remember { mutableStateOf("") }
    var botCallbackChatId by remember { mutableLongStateOf(0L) }
    var botCallbackMessageId by remember { mutableLongStateOf(0L) }
    var botCallbackData by remember { mutableStateOf("") }
    var botChatMessageId by remember { mutableLongStateOf(0L) }
    var botChatButtonId by remember { mutableIntStateOf(0) }
    var botChatRequiresChannel by remember { mutableStateOf(false) }
    var pollCorrectOption by remember { mutableIntStateOf(0) }
    var pollExplanationDraft by remember { mutableStateOf("") }
    var replyingTo by remember { mutableStateOf<TelegramMessageRow?>(null) }
    var forwardingTo by remember { mutableStateOf<TelegramMessageRow?>(null) }
    val chatList by TdLibEngine.chatsState
    val currentChat = chatList.firstOrNull { it.id == activeChatId }
    val profileActionContext = LocalContext.current
    val isGroupChat = currentChat?.isGroup == true || currentChat?.isChannel == true
    val isBotChat = currentChat?.isBot == true
    val groupInfo by TdLibEngine.groupInfoState
    val botPrivacyPolicy by TdLibEngine.botPrivacyPolicyState
    val botDescription by TdLibEngine.botDescriptionState
    val availableContacts by TdLibEngine.contactsState
    val contactsLoading by TdLibEngine.contactsLoadingState
    var showAddMembers by remember { mutableStateOf(false) }
    var addMembersQuery by remember { mutableStateOf("") }
    var memberToRemove by remember { mutableStateOf<TelegramContactRow?>(null) }
    var removeMemberBusy by remember { mutableStateOf(false) }
    var removeMemberMessage by remember { mutableStateOf("") }
    var adminMemberTarget by remember { mutableStateOf<TelegramContactRow?>(null) }
    var adminActionBusy by remember { mutableStateOf(false) }
    var adminActionMessage by remember { mutableStateOf("") }
    val selectedMemberIds = remember { mutableStateListOf<Long>() }
    var addMembersBusy by remember { mutableStateOf(false) }
    var addMembersMessage by remember { mutableStateOf("") }
    var showGroupInfo by remember { mutableStateOf(false) }
    var renameDraft by remember { mutableStateOf("") }
    var renameBusy by remember { mutableStateOf(false) }
    var renameMessage by remember { mutableStateOf("") }
    var groupInviteLink by remember { mutableStateOf("") }
    var inviteLinkBusy by remember { mutableStateOf(false) }
    var inviteLinkMessage by remember { mutableStateOf("") }
    val groupInviteLinks by TdLibEngine.groupInviteLinksState
    val groupInviteLinksError by TdLibEngine.groupInviteLinksErrorState
    var inviteLinkToRevoke by remember { mutableStateOf<TelegramInviteLinkRow?>(null) }
    var revokeInviteBusy by remember { mutableStateOf(false) }
    var revokeInviteMessage by remember { mutableStateOf("") }
    val messageActions by TdLibEngine.messageActionsState
    var selectedForActions by remember { mutableStateOf<TelegramMessageRow?>(null) }
    fun openMessageActions(message: TelegramMessageRow) {
        if (showAttachmentMenu) {
            showAttachmentMenu = false
            return
        }
        selectedForActions = message
        activeChatId?.let { TdLibEngine.loadMessageActions(it, message.id) }
    }
    var actionReactionEmojis by remember { mutableStateOf<List<String>>(emptyList()) }
    LaunchedEffect(selectedForActions?.id) {
        val target = selectedForActions
        actionReactionEmojis = emptyList()
        if (target != null) {
            TdLibEngine.loadAvailableMessageReactions(target.id) { emojis ->
                if (selectedForActions?.id == target.id) actionReactionEmojis = emojis
            }
        }
    }
    var reactionPickerMessage by remember { mutableStateOf<TelegramMessageRow?>(null) }
    var reactionPickerEmojis by remember { mutableStateOf<List<String>>(emptyList()) }
    var reactionPickerLoading by remember { mutableStateOf(false) }
    val selectedMessageIds = remember { mutableStateListOf<Long>() }
    val pendingMessageRemovalIds = remember { mutableStateListOf<Long>() }
    var showBulkDeleteConfirm by remember { mutableStateOf(false) }
    var bulkCanDeleteForSelf by remember { mutableStateOf(false) }
    var bulkCanDeleteForAll by remember { mutableStateOf(false) }
    var bulkDeletePermissionsLoading by remember { mutableStateOf(false) }
    var showBulkForwardPicker by remember { mutableStateOf(false) }
    var editingMessage by remember { mutableStateOf<TelegramMessageRow?>(null) }
    var editDraft by remember { mutableStateOf("") }
    var deletingMessage by remember { mutableStateOf<TelegramMessageRow?>(null) }
    var expandedMedia by remember { mutableStateOf<List<TelegramMessageRow>>(emptyList()) }
    var expandedMediaIndex by remember { mutableIntStateOf(0) }
    val expandedMediaAlbumIds = remember { mutableStateListOf<Long>() }
    var mediaFullscreen by remember { mutableStateOf(false) }
    var showChatMediaGallery by remember { mutableStateOf(false) }
    var mediaGalleryTab by remember { mutableIntStateOf(0) }
    var selectedGalleryMember by remember { mutableStateOf<TdApi.User?>(null) }
    var showContactMuteDialog by remember { mutableStateOf(false) }
    var contactMuteChatId by remember { mutableStateOf<Long?>(null) }
    var galleryMemberLoading by remember { mutableStateOf(false) }
    var showGroupProfileMenu by remember { mutableStateOf(false) }
    var showBotProfileMenu by remember { mutableStateOf(false) }
    var showPrivateProfileMenu by remember { mutableStateOf(false) }
    var showPrivateBlockConfirm by remember { mutableStateOf(false) }
    var showPrivateDeleteContactConfirm by remember { mutableStateOf(false) }
    var showEditContactDialog by remember { mutableStateOf(false) }
    var editContactName by remember { mutableStateOf("") }
    var editContactPhone by remember { mutableStateOf("") }
    var showGiftDialog by remember { mutableStateOf(false) }
    var giftLoading by remember { mutableStateOf(false) }
    var availableGifts by remember { mutableStateOf<List<TdApi.AvailableGift>>(emptyList()) }

    var showBotAddGroupDialog by remember { mutableStateOf(false) }
    var showGroupMemberSearch by remember { mutableStateOf(false) }
    var groupMemberSearchQuery by remember { mutableStateOf("") }
    var showLeaveGroupConfirm by remember { mutableStateOf(false) }
    var showBoostDialog by remember { mutableStateOf(false) }
    var boostSlots by remember { mutableStateOf<List<TdApi.ChatBoostSlot>>(emptyList()) }
    var selectedBoostSlotIds by remember { mutableStateOf<Set<Int>>(emptySet()) }
    var boostLoading by remember { mutableStateOf(false) }
    var boostSubmitting by remember { mutableStateOf(false) }
    var boostError by remember { mutableStateOf("") }
    var mediaMenuExpanded by remember { mutableStateOf(false) }
    var showMediaInfo by remember { mutableStateOf(false) }
    var showMessageSearch by remember { mutableStateOf(false) }
    var messageSearchQuery by remember { mutableStateOf("") }
    var messageSearchMediaFilter by remember { mutableStateOf("all") }
    var searchDateFrom by remember { mutableStateOf<Long?>(null) }
    var searchDateTo by remember { mutableStateOf<Long?>(null) }
    var pendingPinnedScroll by remember { mutableStateOf<Long?>(null) }
    val searchResults by TdLibEngine.searchResultsState
    val searchLoading by TdLibEngine.searchLoadingState
        if (showMuteOptionsDialog && currentChat != null) {
                AlertDialog(
                    onDismissRequest = { showMuteOptionsDialog = false },
                    title = { Text(if (currentChat.isMuted) "Tetapan notifikasi" else "Senyapkan notifikasi", color = ThemeText) },
                    text = {
                        Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(currentChat.title, color = MutedText, fontSize = 13.sp)
                            listOf("1 jam" to 3600, "8 jam" to 28800, "2 hari" to 172800, "Selamanya" to 31536000).forEach { (label, seconds) ->
                                TextButton(onClick = {
                                    TdLibEngine.setChatMute(currentChat.id, seconds)
                                    showMuteOptionsDialog = false
                                }, modifier = Modifier.fillMaxWidth()) { Text(label, color = ThemeText) }
                            }
                            if (currentChat.isMuted) {
                                HorizontalDivider(color = PanelColor)
                                TextButton(onClick = {
                                    TdLibEngine.setChatMute(currentChat.id, 0)
                                    showMuteOptionsDialog = false
                                }, modifier = Modifier.fillMaxWidth()) { Text("Bunyikan notifikasi", color = AccentColor) }
                            }
                        }
                    },
                    confirmButton = { TextButton(onClick = { showMuteOptionsDialog = false }) { Text("Tutup", color = AccentColor) } }
                )
            }
            if (showBotClearHistoryConfirm) {
            AlertDialog(
                onDismissRequest = { showBotClearHistoryConfirm = false },
                title = { Text("Clear history?", color = ThemeText) },
                text = { Text("Semua mesej dalam perbualan bot ini akan dipadam.", color = MutedText) },
                confirmButton = {
                    TextButton(onClick = {
                        showBotClearHistoryConfirm = false
                        activeChatId?.let { TdLibEngine.clearBotChatHistory(it) }
                    }) { Text("Clear", color = Color(0xFFFF7777)) }
                },
                dismissButton = { TextButton(onClick = { showBotClearHistoryConfirm = false }) { Text("Cancel", color = AccentColor) } },
                containerColor = PanelColor
            )
        }
        if (showClearChatConfirm && currentChat != null) {
            AlertDialog(
                onDismissRequest = { showClearChatConfirm = false },
                title = { Text("Clear history?", color = ThemeText) },
                text = { Text("Semua mesej dalam perbualan ini akan dikosongkan.", color = MutedText) },
                confirmButton = { TextButton(onClick = { showClearChatConfirm = false; activeChatId?.let { TdLibEngine.clearBotChatHistory(it) } }) { Text("Clear", color = Color(0xFFFF7777)) } },
                dismissButton = { TextButton(onClick = { showClearChatConfirm = false }) { Text("Cancel", color = AccentColor) } },
                containerColor = PanelColor
            )
        }
        if (showDeleteChatConfirm && currentChat != null) {
            AlertDialog(
                onDismissRequest = { showDeleteChatConfirm = false },
                title = { Text("Delete chat?", color = ThemeText) },
                text = { Text("Chat ${currentChat.title} dan sejarah perbualannya akan dipadam daripada senarai chat.", color = MutedText) },
                confirmButton = { TextButton(onClick = { showDeleteChatConfirm = false; TdLibEngine.deleteChatFromList(currentChat.id); onBack() }) { Text("Delete", color = Color(0xFFFF7777)) } },
                dismissButton = { TextButton(onClick = { showDeleteChatConfirm = false }) { Text("Cancel", color = AccentColor) } },
                containerColor = PanelColor
            )
        }
        if (showBotDeleteBlockConfirm) {
            AlertDialog(
                onDismissRequest = { showBotDeleteBlockConfirm = false },
                title = { Text("Delete and block bot?", color = ThemeText) },
                text = { Text("Bot ini akan disekat dan sejarah perbualan dipadam. Tindakan ini tidak boleh dibuat asal secara automatik.", color = MutedText) },
                confirmButton = {
                    TextButton(onClick = {
                        showBotDeleteBlockConfirm = false
                        activeChatId?.let { TdLibEngine.deleteAndBlockBot(it) }
                    }) { Text("Delete and block", color = Color(0xFFFF7777)) }
                },
                dismissButton = { TextButton(onClick = { showBotDeleteBlockConfirm = false }) { Text("Cancel", color = AccentColor) } },
                containerColor = PanelColor
            )
        }

        if (showPrivateBlockConfirm && currentChat != null) {
            AlertDialog(onDismissRequest = { showPrivateBlockConfirm = false },
                title = { Text("Block user?", color = ThemeText) },
                text = { Text("Pengguna ini tidak lagi boleh menghubungi anda melalui Telegram.", color = MutedText) },
                confirmButton = { TextButton(onClick = {
                    showPrivateBlockConfirm = false
                    TdLibEngine.blockPrivateUser(currentChat.id) { _, message -> android.widget.Toast.makeText(profileActionContext, message, android.widget.Toast.LENGTH_LONG).show() }
                }) { Text("Block", color = Color(0xFFFF7777)) } },
                dismissButton = { TextButton(onClick = { showPrivateBlockConfirm = false }) { Text("Cancel", color = AccentColor) } },
                containerColor = PanelColor)
        }
        if (showPrivateDeleteContactConfirm && currentChat != null) {
            AlertDialog(onDismissRequest = { showPrivateDeleteContactConfirm = false },
                title = { Text("Delete contact?", color = ThemeText) },
                text = { Text("Kenalan ini akan dibuang daripada senarai kenalan Telegram. Sejarah chat tidak dipadam.", color = MutedText) },
                confirmButton = { TextButton(onClick = {
                    showPrivateDeleteContactConfirm = false
                    TdLibEngine.removePrivateContact(currentChat.id) { _, message -> android.widget.Toast.makeText(profileActionContext, message, android.widget.Toast.LENGTH_LONG).show() }
                }) { Text("Delete contact", color = Color(0xFFFF7777)) } },
                dismissButton = { TextButton(onClick = { showPrivateDeleteContactConfirm = false }) { Text("Cancel", color = AccentColor) } },
                containerColor = PanelColor)
        }
        if (showEditContactDialog && currentChat != null) {
            AlertDialog(onDismissRequest = { showEditContactDialog = false },
                title = { Text("Edit Contact", color = ThemeText) },
                text = { Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(value = editContactName, onValueChange = { editContactName = it }, label = { Text("Name") }, singleLine = true)
                    OutlinedTextField(value = editContactPhone, onValueChange = { editContactPhone = it }, label = { Text("Phone number") }, singleLine = true)
                } },
                confirmButton = { TextButton(onClick = {
                    if (editContactName.isNotBlank()) {
                        TdLibEngine.editPrivateContact(currentChat.id, editContactPhone, editContactName) { _, message -> android.widget.Toast.makeText(profileActionContext, message, android.widget.Toast.LENGTH_LONG).show() }
                        showEditContactDialog = false
                    }
                }) { Text("Save", color = AccentColor) } },
                dismissButton = { TextButton(onClick = { showEditContactDialog = false }) { Text("Cancel", color = MutedText) } },
                containerColor = PanelColor)
        }
        if (showGiftDialog) {
            AlertDialog(onDismissRequest = { showGiftDialog = false },
                title = { Text("Send a gift", color = ThemeText) },
                text = { Column(Modifier.heightIn(max = 420.dp)) {
                    if (giftLoading) CircularProgressIndicator(color = AccentColor, modifier = Modifier.align(Alignment.CenterHorizontally))
                    else if (availableGifts.isEmpty()) Text("Tiada hadiah tersedia buat masa ini.", color = MutedText)
                    else LazyColumn {
                        items(availableGifts.filter { it.gift != null && it.gift.starCount > 0 }) { item ->
                            val gift = item.gift
                            Row(Modifier.fillMaxWidth().clickable {
                                currentChat?.id?.let { chatId -> TdLibEngine.sendGiftToUser(chatId, gift.id) { _, message -> android.widget.Toast.makeText(profileActionContext, message, android.widget.Toast.LENGTH_LONG).show() } }
                                showGiftDialog = false
                            }.padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.CardGiftcard, contentDescription = null, tint = AccentColor)
                                Column(Modifier.weight(1f).padding(start = 12.dp)) {
                                    Text("Telegram Gift", color = ThemeText)
                                    Text("${gift.starCount} Stars", color = MutedText, fontSize = 12.sp)
                                }
                                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MutedText)
                            }
                        }
                    }
                } },
                confirmButton = { TextButton(onClick = { showGiftDialog = false }) { Text("Close", color = AccentColor) } },
                containerColor = PanelColor)
        }

        if (showAutoDeleteDialog) {
            val options = listOf(
                0 to "Matikan",
                86400 to "1 hari",
                604800 to "7 hari",
                2592000 to "30 hari"
            )
            AlertDialog(
                onDismissRequest = { showAutoDeleteDialog = false },
                title = { Text("Auto-Delete Messages", color = ThemeText, fontWeight = FontWeight.Bold) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Mesej baharu dalam chat ini akan dipadam secara automatik selepas tempoh yang dipilih.", color = MutedText, fontSize = 13.sp)
                        options.forEach { (seconds, label) ->
                            Row(
                                Modifier.fillMaxWidth().clip(RoundedCornerShape(9.dp))
                                    .clickable {
                                        val chatId = activeChatId
                                        if (chatId != null) TdLibEngine.setChatAutoDeleteTime(chatId, seconds)
                                        showAutoDeleteDialog = false
                                    }.padding(horizontal = 10.dp, vertical = 11.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(label, modifier = Modifier.weight(1f), color = ThemeText)
                                if (chatAutoDeleteTime == seconds) Icon(Icons.Default.Check, contentDescription = "Dipilih", tint = AccentColor)
                            }
                        }
                        Text(
                            if (chatAutoDeleteTime == 0) "Status: Dimatikan" else "Status: " + options.firstOrNull { it.first == chatAutoDeleteTime }?.second.orEmpty().ifBlank { "Tempoh tersuai" },
                            color = AccentColor, fontSize = 12.sp
                        )
                    }
                },
                confirmButton = { TextButton(onClick = { showAutoDeleteDialog = false }) { Text("Tutup", color = AccentColor) } },
                containerColor = PanelColor
            )
        }

    LaunchedEffect(showChatMediaGallery, mediaGalleryTab, activeChatId, isGroupChat, isBotChat) {
        if (showChatMediaGallery) {
            if (isBotChat) activeChatId?.let { TdLibEngine.loadBotProfile(it); TdLibEngine.loadPrivateChatProfile(it) }
            if ((isGroupChat && mediaGalleryTab == 0) || (isBotChat && mediaGalleryTab == 2) || (!isGroupChat && !isBotChat && mediaGalleryTab == 4)) return@LaunchedEffect
            val filter = if (isGroupChat) when (mediaGalleryTab) {
                1 -> TdApi.SearchMessagesFilterPhoto()
                2 -> TdApi.SearchMessagesFilterVideo()
                3 -> TdApi.SearchMessagesFilterDocument()
                4 -> TdApi.SearchMessagesFilterUrl()
                5 -> TdApi.SearchMessagesFilterAudio()
                else -> TdApi.SearchMessagesFilterVoiceNote()
            } else if (isBotChat) when (mediaGalleryTab) {
                0 -> TdApi.SearchMessagesFilterPhotoAndVideo()
                else -> TdApi.SearchMessagesFilterUrl()
            } else when (mediaGalleryTab) {
                0 -> TdApi.SearchMessagesFilterPhoto()
                1 -> TdApi.SearchMessagesFilterVideo()
                2 -> TdApi.SearchMessagesFilterDocument()
                3 -> TdApi.SearchMessagesFilterUrl()
                5 -> TdApi.SearchMessagesFilterAudio()
                else -> TdApi.SearchMessagesFilterVoiceNote()
            }
            TdLibEngine.searchMessages("", filter)
        }
    }
    val listState = rememberLazyListState()
    val imeVisible = WindowInsets.ime.getBottom(androidx.compose.ui.platform.LocalDensity.current) > 0
    val chatCoroutineScope = rememberCoroutineScope()
    val showScrollToBottom by remember(listState) {
        androidx.compose.runtime.derivedStateOf {
            val layoutInfo = listState.layoutInfo
            val lastVisibleIndex = layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: -1
            layoutInfo.totalItemsCount > 0 && lastVisibleIndex < layoutInfo.totalItemsCount - 2
        }
    }
    val context = LocalContext.current
    val wallpaperPrefs = remember { context.getSharedPreferences("ntchat_chat_settings", android.content.Context.MODE_PRIVATE) }
    val wallpaperPath = wallpaperPrefs.getString("wallpaper_path_$activeChatId", wallpaperPrefs.getString("wallpaper_path", null))
    val chatWallpaperPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null && activeChatId != null) {
            runCatching {
                val target = java.io.File(context.filesDir, "ntchat_chat_wallpaper_${activeChatId}.jpg")
                context.contentResolver.openInputStream(uri)?.use { input -> target.outputStream().use { output -> input.copyTo(output) } }
                    ?: throw IllegalStateException("Fail gambar tidak dapat dibaca.")
                wallpaperPrefs.edit().putString("wallpaper_path_${activeChatId}", target.absolutePath).apply()
                android.widget.Toast.makeText(context, "Wallpaper chat berjaya ditukar.", android.widget.Toast.LENGTH_SHORT).show()
            }.onFailure { android.widget.Toast.makeText(context, "Gagal menukar wallpaper: ${it.message ?: "ralat"}", android.widget.Toast.LENGTH_LONG).show() }
        }
    }
    val chatTextSize = when (wallpaperPrefs.getString("chat_text_size", "medium")) { "small" -> 13.sp; "large" -> 17.sp; else -> 15.sp }
    val outgoingBubbleColor = Color(android.graphics.Color.parseColor(wallpaperPrefs.getString("bubble_outgoing_color", "#245A82")))
    val incomingBubbleColor = Color(android.graphics.Color.parseColor(wallpaperPrefs.getString("bubble_incoming_color", "#263342")))
    val chatBubbleStyle = wallpaperPrefs.getString("chat_bubble_style", "classic") ?: "classic"
    val chatSpacing = if (wallpaperPrefs.getString("chat_spacing", "comfortable") == "compact") 4.dp else 8.dp
    val chatBubbleVerticalPadding = if (wallpaperPrefs.getString("chat_spacing", "comfortable") == "compact") 6.dp else 9.dp
    val wallpaperBitmap by produceState<android.graphics.Bitmap?>(initialValue = null, wallpaperPath) {
        value = if (!wallpaperPath.isNullOrBlank()) withContext(Dispatchers.IO) { BitmapFactory.decodeFile(wallpaperPath) } else null
    }
    var isRecording by remember { mutableStateOf(false) }
    var isRecordingLocked by remember { mutableStateOf(false) }
    var isRecordingPaused by remember { mutableStateOf(false) }
    var recordingPausedTotalMillis by remember { mutableLongStateOf(0L) }
    var recordingPauseStartedAt by remember { mutableLongStateOf(0L) }
    var recordingFile by remember { mutableStateOf<java.io.File?>(null) }
    var previewVoiceFile by remember { mutableStateOf<java.io.File?>(null) }
    var previewVoiceDuration by remember { mutableIntStateOf(0) }
    var previewVoiceWaveform by remember { mutableStateOf<List<Float>>(emptyList()) }
    var recorder by remember { mutableStateOf<MediaRecorder?>(null) }
    var recordingStartedAt by remember { mutableLongStateOf(0L) }
    var recordingElapsedSeconds by remember { mutableIntStateOf(0) }
    var cancelSwipeProgress by remember { mutableFloatStateOf(0f) }
    var lockSwipeProgress by remember { mutableFloatStateOf(0f) }
    val animatedLockProgress by animateFloatAsState(targetValue = lockSwipeProgress, animationSpec = tween(140), label = "voiceLockSwipe")
    val animatedCancelProgress by animateFloatAsState(targetValue = cancelSwipeProgress, animationSpec = tween(120), label = "voiceCancelSwipe")
    val recordingWaveform = remember { mutableStateListOf<Float>() }
    fun startVoiceRecording() {
        try {
            val file = java.io.File.createTempFile("ntchat_voice_", ".m4a", context.cacheDir)
            val newRecorder = MediaRecorder().apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
                setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
                setAudioEncodingBitRate(64000)
                setAudioSamplingRate(44100)
                setOutputFile(file.absolutePath)
                prepare()
                start()
            }
            recordingFile = file
            recorder = newRecorder
            recordingStartedAt = SystemClock.elapsedRealtime()
            recordingPausedTotalMillis = 0L
            recordingPauseStartedAt = 0L
            isRecordingPaused = false
            isRecording = true
            TdLibEngine.reportMediaError("")
        } catch (e: Exception) {
            recorder?.release()
            recorder = null
            isRecording = false
            TdLibEngine.reportMediaError("Gagal memulakan rakaman: ${e.message}")
        }
    }
    val locationPermissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
        val granted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (!granted) {
            TdLibEngine.reportMediaError(localizedText(appLanguage, "Kebenaran lokasi diperlukan untuk berkongsi lokasi semasa.", "Location permission is required to share your current location."))
        } else {
            val manager = context.getSystemService(android.content.Context.LOCATION_SERVICE) as android.location.LocationManager
            val provider = listOf(
                android.location.LocationManager.NETWORK_PROVIDER,
                android.location.LocationManager.GPS_PROVIDER
            ).firstOrNull { name -> runCatching { manager.isProviderEnabled(name) }.getOrDefault(false) }
            if (provider == null) {
                TdLibEngine.reportMediaError(localizedText(appLanguage, "Sila hidupkan perkhidmatan lokasi telefon.", "Please turn on your phone's location services."))
            } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                TdLibEngine.reportMediaError(localizedText(appLanguage, "Mendapatkan lokasi semasa...", "Getting current location..."))
                manager.getCurrentLocation(provider, null, context.mainExecutor) { location ->
                    if (location != null) {
                        TdLibEngine.sendLocation(location.latitude, location.longitude, location.accuracy.toDouble())
                    } else {
                        TdLibEngine.reportMediaError(localizedText(appLanguage, "Lokasi tidak dapat dikesan. Cuba lagi di kawasan terbuka.", "Could not determine your location. Try again in an open area."))
                    }
                }
            } else {
                val location = runCatching { manager.getLastKnownLocation(provider) }.getOrNull()
                if (location != null) {
                    TdLibEngine.sendLocation(location.latitude, location.longitude, location.accuracy.toDouble())
                } else {
                    TdLibEngine.reportMediaError(localizedText(appLanguage, "Lokasi semasa tidak tersedia pada peranti ini.", "Current location is unavailable on this device."))
                }
            }
        }
    }

    val microphonePermission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) startVoiceRecording() else TdLibEngine.reportMediaError("Kebenaran mikrofon diperlukan untuk rakaman suara.")
    }

    fun pauseOrResumeVoiceRecording() {
        val activeRecorder = recorder ?: return
        try {
            if (isRecordingPaused) {
                activeRecorder.resume()
                recordingPausedTotalMillis += SystemClock.elapsedRealtime() - recordingPauseStartedAt
                recordingPauseStartedAt = 0L
                isRecordingPaused = false
            } else {
                activeRecorder.pause()
                recordingPauseStartedAt = SystemClock.elapsedRealtime()
                isRecordingPaused = true
            }
        } catch (error: Exception) {
            TdLibEngine.reportMediaError("Rakaman tidak dapat dikemaskini: ${error.message ?: "ralat"}")
        }
    }

    fun finishVoiceRecording(cancelled: Boolean) {
        val file = recordingFile
        val activeRecorder = recorder
        try {
            activeRecorder?.stop()
        } catch (_: Exception) {
            if (!cancelled) TdLibEngine.reportMediaError("Rakaman terlalu pendek. Cuba rakam sekurang-kurangnya satu saat.")
        } finally {
            activeRecorder?.release()
            recorder = null
            isRecording = false
            isRecordingLocked = false
            isRecordingPaused = false
            recordingPausedTotalMillis = 0L
            recordingPauseStartedAt = 0L
            recordingFile = null
        }
        if (cancelled) {
            file?.delete()
            TdLibEngine.reportMediaError("Rakaman dibatalkan.")
        } else if (file != null && file.exists() && file.length() > 0L) {
            previewVoiceFile = file
            previewVoiceDuration = recordingElapsedSeconds.coerceAtLeast(1)
            previewVoiceWaveform = recordingWaveform.toList()
            TdLibEngine.reportMediaError("")
        } else {
            file?.delete()
        }
        recordingWaveform.clear()
        recordingElapsedSeconds = 0
        lockSwipeProgress = 0f
    }

    LaunchedEffect(isRecording, isRecordingPaused) {
        while (isRecording && !isRecordingPaused) {
            val activeMillis = SystemClock.elapsedRealtime() - recordingStartedAt - recordingPausedTotalMillis
            recordingElapsedSeconds = (activeMillis / 1000L).toInt()
            val amplitude = try { recorder?.maxAmplitude ?: 0 } catch (_: Exception) { 0 }
            // Sampel baharu ditambah di kanan; sampel paling lama dibuang dari kiri.
            recordingWaveform.add((amplitude / 32767f).coerceIn(0.08f, 1f))
            if (recordingWaveform.size > 24) recordingWaveform.removeAt(0)
            delay(100)
        }
    }
    val callMicrophonePermission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) {
            if (callPermissionAction == "accept") TdLibEngine.acceptVoiceCall()
            else TdLibEngine.startVoiceCall()
        } else {
            TdLibEngine.voiceCallErrorState.value = "Kebenaran mikrofon diperlukan untuk panggilan suara."
        }
    }
    val callVideoPermission = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
        if (permissions[Manifest.permission.RECORD_AUDIO] == true && permissions[Manifest.permission.CAMERA] == true) {
            if (callPermissionAction == "accept") TdLibEngine.acceptVoiceCall()
            else TdLibEngine.startVoiceCall(isVideo = true)
        } else {
            TdLibEngine.voiceCallErrorState.value = "Kebenaran kamera dan mikrofon diperlukan untuk panggilan video."
        }
    }

    NotificationAutoAnswer(
        callId = autoAnswerCallId,
        voiceCall = voiceCall,
        onHandled = onAutoAnswerHandled
    )

    val contactPicker = rememberLauncherForActivityResult(ActivityResultContracts.PickContact()) { contactUri ->
        if (contactUri != null) {
            try {
                val resolver = context.contentResolver
                val resolvedUri = android.provider.ContactsContract.Contacts.lookupContact(resolver, contactUri)
                    ?: throw IllegalStateException("Kenalan tidak dapat dikenal pasti.")
                val contactId = resolvedUri.lastPathSegment
                    ?: throw IllegalStateException("ID kenalan tidak tersedia.")
                val displayName = resolver.query(
                    resolvedUri,
                    arrayOf(android.provider.ContactsContract.Contacts.DISPLAY_NAME),
                    null, null, null
                )?.use { cursor ->
                    if (cursor.moveToFirst()) cursor.getString(0).orEmpty() else ""
                }.orEmpty()
                val phone = resolver.query(
                    android.provider.ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
                    arrayOf(android.provider.ContactsContract.CommonDataKinds.Phone.NUMBER),
                    android.provider.ContactsContract.CommonDataKinds.Phone.CONTACT_ID + " = ?",
                    arrayOf(contactId), null
                )?.use { cursor ->
                    if (cursor.moveToFirst()) cursor.getString(0).orEmpty() else ""
                }.orEmpty()
                if (phone.isBlank()) {
                    TdLibEngine.reportMediaError(localizedText(appLanguage, "Kenalan ini tiada nombor telefon.", "This contact has no phone number."))
                } else {
                    val nameParts = displayName.trim().split(Regex("\\s+"), limit = 2)
                    val firstName = (nameParts.firstOrNull().orEmpty().ifBlank { "Contact" }).take(64)
                    val lastName = nameParts.getOrNull(1).orEmpty().take(64)
                    TdLibEngine.sendContact(phone, firstName, lastName)
                }
            } catch (error: Exception) {
                TdLibEngine.reportMediaError(localizedText(appLanguage, "Gagal membaca kenalan: ", "Could not read contact: ") + (error.message ?: ""))
            }
        }
    }

    val contactPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            contactPicker.launch(null)
        } else {
            TdLibEngine.reportMediaError(
                localizedText(
                    appLanguage,
                    "Kebenaran membaca kenalan diperlukan untuk berkongsi nombor telefon.",
                    "Contacts permission is required to share a phone number."
                )
            )
        }
    }

    val mediaPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetMultipleContents()) { uris: List<Uri> ->
        if (uris.isNotEmpty()) {
            try {
                val selectedMedia = uris.mapNotNull { uri ->
                    val mime = context.contentResolver.getType(uri) ?: ""
                    val isVideo = mime.startsWith("video/")
                    if (!mime.startsWith("image/") && !isVideo) return@mapNotNull null
                    val extension = if (isVideo) ".mp4" else ".jpg"
                    val file = java.io.File.createTempFile("ntchat_media_", extension, context.cacheDir)
                    context.contentResolver.openInputStream(uri)?.use { input ->
                        file.outputStream().use { output -> input.copyTo(output) }
                    } ?: throw IllegalStateException("Fail tidak dapat dibaca.")
                    file.absolutePath to isVideo
                }
                when {
                    selectedMedia.isEmpty() -> TdLibEngine.reportMediaError("Pilih fail gambar atau video sahaja.")
                    selectedMedia.size == 1 -> TdLibEngine.sendMedia(selectedMedia.first().first, selectedMedia.first().second)
                    else -> TdLibEngine.sendMediaAlbum(selectedMedia)
                }
            } catch (error: Exception) {
                TdLibEngine.reportMediaError("Gagal membaca media: ${error.message ?: "ralat"}")
            }
        }
    }

    val documentPicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenMultipleDocuments()) { uris: List<Uri> ->
        if (uris.isNotEmpty()) {
            try {
                uris.forEach { uri ->
                    val fileName = context.contentResolver.query(uri, arrayOf(android.provider.OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
                        if (cursor.moveToFirst()) cursor.getString(0) else null
                    }?.takeIf { it.isNotBlank() } ?: "document"
                    val extension = fileName.substringAfterLast('.', "").takeIf { fileName.contains('.') && it.isNotBlank() }
                        ?: android.webkit.MimeTypeMap.getSingleton().getExtensionFromMimeType(context.contentResolver.getType(uri)).orEmpty()
                    val suffix = if (extension.isBlank()) ".bin" else ".${extension}"
                    val file = java.io.File.createTempFile("ntchat_document_", suffix, context.cacheDir)
                    context.contentResolver.openInputStream(uri)?.use { input ->
                        file.outputStream().use { output -> input.copyTo(output) }
                    } ?: throw IllegalStateException("Fail tidak dapat dibaca: $fileName")
                    TdLibEngine.sendDocument(file.absolutePath, fileName)
                }
            } catch (error: Exception) {
                TdLibEngine.reportMediaError("Gagal membaca dokumen: ${error.message ?: "ralat"}")
            }
        }
    }

    var didInitialScroll by remember(activeChatId) { mutableStateOf(false) }

    LaunchedEffect(activeChatId) {
        snapshotFlow { listState.firstVisibleItemIndex to messages.size }
            .distinctUntilChanged()
            .collect { (firstVisibleIndex, messageCount) ->
                if (messageCount > 0 && firstVisibleIndex <= 3) {
                    TdLibEngine.loadOlderMessages()
                }
            }
    }

    LaunchedEffect(pendingPinnedScroll, showMessageSearch, messages.size) {
        val targetId = pendingPinnedScroll
        if (targetId != null && !showMessageSearch) {
            val index = messages.indexOfFirst { it.id == targetId }
            if (index >= 0) listState.animateScrollToItem(index)
            pendingPinnedScroll = null
        }
    }

    LaunchedEffect(draft, activeChatId) {
        delay(700)
        if (draft.isNotBlank()) TdLibEngine.loadLinkPreview(draft)
        else TdLibEngine.clearLinkPreview()
    }

    LaunchedEffect(activeChatId, loading, messages.size) {
        if (messages.isNotEmpty() && !loading) {
            // Use the actual LazyColumn item count: albums are collapsed into
            // one displayed row, so messages.lastIndex is not a valid UI index.
            repeat(4) { androidx.compose.runtime.withFrameNanos { } }
            val lastDisplayedIndex = (listState.layoutInfo.totalItemsCount - 1).coerceAtLeast(0)
            if (!didInitialScroll) {
                listState.scrollToItem(lastDisplayedIndex)
                didInitialScroll = true
            } else {
                val layoutInfo = listState.layoutInfo
                val lastVisibleIndex = layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: -1
                val nearBottom = lastVisibleIndex >= layoutInfo.totalItemsCount - 3
                if (nearBottom && layoutInfo.totalItemsCount > 0) {
                    listState.animateScrollToItem(lastDisplayedIndex)
                }
            }
        }
    }

    LaunchedEffect(isBotChat, showBotReplyKeyboard, botReplyKeyboardRows.size, activeChatId) {
        if (isBotChat && showBotReplyKeyboard && botReplyKeyboardRows.isNotEmpty() && messages.isNotEmpty()) {
            // Wait for the reply keyboard's expand animation and LazyColumn
            // remeasurement, then scroll to the final displayed row.
            repeat(8) { androidx.compose.runtime.withFrameNanos { } }
            val lastDisplayedIndex = (listState.layoutInfo.totalItemsCount - 1).coerceAtLeast(0)
            if (listState.layoutInfo.totalItemsCount > 0) {
                listState.scrollToItem(lastDisplayedIndex)
            }
        }
    }

    LaunchedEffect(imeVisible, activeChatId) {
        if (messages.isNotEmpty() && !loading) {
            // Keep the newest message attached to the composer when the
            // Android IME changes the available height of the chat list.
            repeat(5) { androidx.compose.runtime.withFrameNanos { } }
            val lastDisplayedIndex = listState.layoutInfo.totalItemsCount - 1
            if (lastDisplayedIndex >= 0) {
                listState.scrollToItem(lastDisplayedIndex)
            }
        }
    }

    Column(Modifier.fillMaxWidth().weight(1f).statusBarsPadding().imePadding()) {

        Row(
            Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (selectedMessageIds.isNotEmpty()) {
                AnimatedPressIconButton(onClick = { selectedMessageIds.clear() }) { Icon(Icons.Default.Close, contentDescription = "Batal pilih", tint = ThemeText) }
                Text("${selectedMessageIds.size} dipilih", modifier = Modifier.weight(1f), color = ThemeText, fontWeight = FontWeight.SemiBold)
                AnimatedPressIconButton(onClick = { showBulkForwardPicker = true }) { Icon(Icons.Default.Send, contentDescription = "Forward pilihan", tint = AccentColor) }
                AnimatedPressIconButton(onClick = {
                    val chatId = activeChatId
                    if (chatId != null) {
                        bulkDeletePermissionsLoading = true
                        bulkCanDeleteForSelf = false
                        bulkCanDeleteForAll = false
                        showBulkDeleteConfirm = true
                        TdLibEngine.loadBulkDeletePermissions(chatId, selectedMessageIds.toLongArray()) { canSelf, canAll ->
                            bulkCanDeleteForSelf = canSelf
                            bulkCanDeleteForAll = canAll
                            bulkDeletePermissionsLoading = false
                        }
                    }
                }) { Icon(Icons.Default.Delete, contentDescription = "Padam pilihan", tint = Color(0xFFFF8A80)) }
                AnimatedPressIconButton(onClick = {
                    val selectedText = messages.filter { selectedMessageIds.contains(it.id) }.map { it.text }.filter { it.isNotBlank() }.joinToString("\n")
                    if (selectedText.isNotBlank()) {
                        val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as ClipboardManager
                        clipboard.setPrimaryClip(ClipData.newPlainText("Nt-Chat", selectedText))
                        android.widget.Toast.makeText(context, "Mesej disalin.", android.widget.Toast.LENGTH_SHORT).show()
                    }
                    selectedMessageIds.clear()
                }) { Icon(Icons.Default.ContentCopy, contentDescription = "Salin pilihan", tint = AccentColor) }
            } else {
            AnimatedPressIconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Kembali", tint = Color.White)
            }
            Column(Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).combinedClickable(
                onClick = {
                    showGroupInfo = false
                    showChatMediaGallery = true
                    mediaGalleryTab = 0
                    if (currentChat?.isPrivate == true) activeChatId?.let { TdLibEngine.loadPrivateChatProfile(it) }
                    else if (isGroupChat) activeChatId?.let { TdLibEngine.loadGroupInfo(it) }
                },
                onLongClick = {
                    if (isGroupChat && activeChatId != null) {
                        showChatMediaGallery = false
                        renameDraft = title
                        renameMessage = ""
                        showGroupInfo = true
                        groupInviteLink = ""
                        inviteLinkMessage = ""
                        revokeInviteMessage = ""
                        activeChatId?.let {
                            TdLibEngine.loadGroupInfo(it)
                            TdLibEngine.loadGroupInviteLinks(it)
                        }
                    }
                }
            ).padding(vertical = 4.dp)) {
                Text(title, color = ThemeText, fontSize = 17.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
                val chatStatusAnimationDuration = when (AnimationMode) {
                    "off" -> 0
                    "subtle" -> 110
                    "dynamic" -> 240
                    else -> 170
                }
                androidx.compose.animation.AnimatedContent(
                    targetState = chatAction.ifBlank { if (isGroupChat) "Maklumat group" else "Telegram" },
                    transitionSpec = {
                        (androidx.compose.animation.fadeIn(tween(chatStatusAnimationDuration)) +
                            androidx.compose.animation.slideInVertically(tween(chatStatusAnimationDuration)) { it / 3 })
                            .togetherWith(
                                androidx.compose.animation.fadeOut(tween(chatStatusAnimationDuration)) +
                                    androidx.compose.animation.slideOutVertically(tween(chatStatusAnimationDuration)) { -it / 3 }
                            )
                    },
                    label = "chatHeaderStatus"
                ) { status ->
                    if (status == "Sedang menaip..." && AnimationMode != "off") {
                        val typingTransition = androidx.compose.animation.core.rememberInfiniteTransition(label = "typingDots")
                        val typingDotAlpha by typingTransition.animateFloat(
                            initialValue = 0.25f,
                            targetValue = 1f,
                            animationSpec = androidx.compose.animation.core.infiniteRepeatable(
                                animation = tween(if (AnimationMode == "subtle") 850 else if (AnimationMode == "dynamic") 420 else 650),
                                repeatMode = androidx.compose.animation.core.RepeatMode.Reverse
                            ),
                            label = "typingDotAlpha"
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Sedang menaip", color = AccentColor, fontSize = 11.sp, maxLines = 1)
                            repeat(3) {
                                Text(
                                    " •",
                                    color = AccentColor,
                                    fontSize = 11.sp,
                                    modifier = Modifier.graphicsLayer { alpha = typingDotAlpha }
                                )
                            }
                        }
                    } else {
                        Text(
                            status,
                            color = if (chatAction.isNotBlank() || isGroupChat) AccentColor else MutedText,
                            fontSize = 11.sp,
                            maxLines = 1
                        )
                    }
                }
            }
            if (currentChat?.isPrivate == true && !isBotChat) {
                AnimatedPressIconButton(onClick = {
                    callPermissionAction = "start"
                    if (context.checkSelfPermission(Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) TdLibEngine.startVoiceCall()
                    else callMicrophonePermission.launch(Manifest.permission.RECORD_AUDIO)
                }) { Icon(Icons.Default.Call, contentDescription = "Panggilan suara", tint = AccentColor) }
            }
            Box {
                AnimatedPressIconButton(onClick = { showChatOptionsMenu = true }) {
                    Icon(Icons.Default.MoreVert, contentDescription = "Menu chat", tint = AccentColor)
                }
                DropdownMenu(expanded = showChatOptionsMenu, onDismissRequest = { showChatOptionsMenu = false }) {
                    if (isBotChat) {
                        DropdownMenuItem(text = { Text(if (currentChat?.isMuted == true) "Unmute" else "Mute", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.NotificationsOff, null, tint = AccentColor) }, onClick = {
                            showChatOptionsMenu = false
                            if (currentChat?.isMuted == true) currentChat?.let { TdLibEngine.setChatMute(it.id, 0) }
                            else showMuteOptionsDialog = true
                        })
                        DropdownMenuItem(text = { Text("Search", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.Search, null, tint = AccentColor) }, onClick = {
                            showChatOptionsMenu = false; showMessageSearch = true; messageSearchQuery = ""; messageSearchMediaFilter = "all"; searchDateFrom = null; searchDateTo = null; TdLibEngine.searchMessages("")
                        })
                        DropdownMenuItem(text = { Text("Clear history", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.DeleteSweep, null, tint = AccentColor) }, onClick = { showChatOptionsMenu = false; showBotClearHistoryConfirm = true })
                        DropdownMenuItem(text = { Text("Report", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.Flag, null, tint = Color(0xFFFFA45B)) }, onClick = { showChatOptionsMenu = false; activeChatId?.let { TdLibEngine.reportBotChat(it) } })
                        DropdownMenuItem(text = { Text("Delete and block", color = Color(0xFFFF7777)) }, leadingIcon = { Icon(Icons.Default.Block, null, tint = Color(0xFFFF7777)) }, onClick = { showChatOptionsMenu = false; showBotDeleteBlockConfirm = true })
                    } else {
                        DropdownMenuItem(text = { Text(if (currentChat?.isMuted == true) "Notification settings" else "Mute", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.NotificationsOff, null, tint = AccentColor) }, onClick = {
                            showChatOptionsMenu = false
                            showMuteOptionsDialog = true
                        })
                        if (currentChat?.isPrivate == true) {
                            DropdownMenuItem(text = { Text("Video Call", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.Videocam, null, tint = AccentColor) }, onClick = {
                                showChatOptionsMenu = false
                                callPermissionAction = "start_video"
                                val audioGranted = context.checkSelfPermission(Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
                                val cameraGranted = context.checkSelfPermission(Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
                                if (audioGranted && cameraGranted) TdLibEngine.startVoiceCall(isVideo = true)
                                else callVideoPermission.launch(arrayOf(Manifest.permission.RECORD_AUDIO, Manifest.permission.CAMERA))
                            })
                        }
                        DropdownMenuItem(text = { Text("Search", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.Search, null, tint = AccentColor) }, onClick = {
                            showChatOptionsMenu = false; showMessageSearch = true; messageSearchQuery = ""; messageSearchMediaFilter = "all"; searchDateFrom = null; searchDateTo = null; TdLibEngine.searchMessages("")
                        })
                        if (currentChat?.isPrivate == true) {
                            DropdownMenuItem(text = { Text("Change wallpaper", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.Image, null, tint = AccentColor) }, onClick = { showChatOptionsMenu = false; chatWallpaperPicker.launch("image/*") })
                        }
                        if (currentChat?.isGroup == true) {
                            DropdownMenuItem(text = { Text("Boost Group", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.FlashOn, null, tint = AccentColor) }, onClick = {
                                showChatOptionsMenu = false
                                val targetChatId = activeChatId
                                if (targetChatId != null) {
                                    boostLoading = true
                                    boostError = ""
                                    showBoostDialog = true
                                    TdLibEngine.loadAvailableBoostSlots { slots, error ->
                                        boostSlots = slots
                                        val now = (System.currentTimeMillis() / 1000L).toInt()
                                        selectedBoostSlotIds = slots.filter { it.cooldownUntilDate <= now && it.currentlyBoostedChatId != targetChatId }.map { it.slotId }.toSet()
                                        boostError = error.orEmpty()
                                        boostLoading = false
                                    }
                                }
                            })
                            DropdownMenuItem(text = { Text("Report", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.Flag, null, tint = Color(0xFFFFA45B)) }, onClick = { showChatOptionsMenu = false; activeChatId?.let { TdLibEngine.reportBotChat(it) } })
                        }
                        if (currentChat?.isChannel == true) {
                            DropdownMenuItem(text = { Text("Boost Channel", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.FlashOn, null, tint = AccentColor) }, onClick = {
                                showChatOptionsMenu = false
                                val targetChatId = activeChatId
                                if (targetChatId != null) {
                                    boostLoading = true
                                    boostError = ""
                                    showBoostDialog = true
                                    TdLibEngine.loadAvailableBoostSlots { slots, error ->
                                        boostSlots = slots
                                        val now = (System.currentTimeMillis() / 1000L).toInt()
                                        selectedBoostSlotIds = slots.filter { it.cooldownUntilDate <= now && it.currentlyBoostedChatId != targetChatId }.map { it.slotId }.toSet()
                                        boostError = error.orEmpty()
                                        boostLoading = false
                                    }
                                }
                            })
                        }
                        DropdownMenuItem(text = { Text("Clear history", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.DeleteSweep, null, tint = AccentColor) }, onClick = { showChatOptionsMenu = false; showClearChatConfirm = true })
                        if (currentChat?.isGroup == true) {
                            DropdownMenuItem(text = { Text("Leave Group", color = Color(0xFFFF7777)) }, leadingIcon = { Icon(Icons.Default.ExitToApp, null, tint = Color(0xFFFF7777)) }, onClick = { showChatOptionsMenu = false; showLeaveGroupConfirm = true })
                        }
                        if (currentChat?.isPrivate == true) {
                            DropdownMenuItem(text = { Text("Delete Chat", color = Color(0xFFFF7777)) }, leadingIcon = { Icon(Icons.Default.Delete, null, tint = Color(0xFFFF7777)) }, onClick = { showChatOptionsMenu = false; showDeleteChatConfirm = true })
                        }
                    }
                }
            }
            }
        }
        if (activeVoicePath != null) {
            Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 5.dp)
                .clip(RoundedCornerShape(12.dp)).background(ThemePanelAlt).padding(horizontal = 10.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                IconButton(onClick = { activeVoicePath?.let { toggleVoicePlayback(it) } }, modifier = Modifier.size(34.dp)) {
                    Text(if (activeVoicePlaying) "Ⅱ" else "▶", color = AccentColor, fontSize = 18.sp)
                }
                Slider(value = activeVoicePosition.toFloat().coerceIn(0f, activeVoiceDuration.coerceAtLeast(1).toFloat()),
                    onValueChange = { activeVoicePosition = it.toInt() },
                    onValueChangeFinished = { runCatching { if (activeVoicePrepared) activeVoicePlayer.seekTo(activeVoicePosition) } },
                    valueRange = 0f..activeVoiceDuration.coerceAtLeast(1).toFloat(), enabled = activeVoicePrepared,
                    modifier = Modifier.weight(1f).height(28.dp),
                    colors = SliderDefaults.colors(thumbColor = Color.White, activeTrackColor = Color.White, inactiveTrackColor = Color.White.copy(alpha = 0.38f)))
                Text(when (activeVoiceSpeeds[activeVoiceSpeedIndex]) { 1f -> "1×"; 1.5f -> "1.5×"; else -> "2×" },
                    color = AccentColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable { activeVoiceSpeedIndex = (activeVoiceSpeedIndex + 1) % activeVoiceSpeeds.size }.padding(4.dp))
                IconButton(onClick = {
                    activeVoicePlaying = false; activeVoicePath = null; activeVoicePrepared = false; activeVoicePosition = 0
                    runCatching { activeVoicePlayer.stop(); activeVoicePlayer.reset() }
                }, modifier = Modifier.size(30.dp)) { Icon(Icons.Default.Close, contentDescription = "Tutup pemain audio", tint = MutedText, modifier = Modifier.size(18.dp)) }
            }
        }
        if (showChatMediaGallery) {
            val galleryTabs = if (isBotChat) {
                if (appLanguage == "en") listOf("Media", "Links", "Group") else listOf("Media", "Pautan", "Kumpulan")
            } else if (isGroupChat) {
                if (appLanguage == "en") listOf("Members", "Photos", "Videos", "Files", "Links", "Music", "Voice") else listOf("Ahli", "Foto", "Video", "Fail", "Pautan", "Muzik", "Suara")
            } else if (appLanguage == "en") listOf("Photos", "Videos", "Files", "Links", "Groups", "Music", "Voice") else listOf("Foto", "Video", "Fail", "Pautan", "Kumpulan", "Muzik", "Suara")
            val galleryItems = searchResults
            val privateProfile = TdLibEngine.chatProfileState.value
            val commonGroups = TdLibEngine.commonGroupsState.value
            val commonGroupsLoading = TdLibEngine.commonGroupsLoadingState.value
            Dialog(
                onDismissRequest = { showChatMediaGallery = false; TdLibEngine.searchMessages("") },
                properties = DialogProperties(usePlatformDefaultWidth = false)
            ) {
                Column(
                    Modifier.fillMaxSize().background(PanelColor)
                        .padding(top = 8.dp, bottom = 8.dp)
                ) {
                    Row(
                        Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AnimatedPressIconButton(onClick = {
                            showChatMediaGallery = false
                            TdLibEngine.searchMessages("")
                        }) { Icon(Icons.Default.ArrowBack, contentDescription = "Kembali", tint = ThemeText) }
                        Column(Modifier.weight(1f)) {
                            Text(title, color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
                            Text(localizedText(appLanguage, "Media dikongsi", "Shared media"), color = MutedText, fontSize = 11.sp)
                        }
                        if (searchLoading) CircularProgressIndicator(Modifier.size(20.dp), color = AccentColor, strokeWidth = 2.dp)
                        if (isGroupChat && currentChat != null) {
                            Box {
                                AnimatedPressIconButton(onClick = { showGroupProfileMenu = true }) { Icon(Icons.Default.MoreVert, contentDescription = "Menu group", tint = AccentColor) }
                                DropdownMenu(expanded = showGroupProfileMenu, onDismissRequest = { showGroupProfileMenu = false }) {
                                    DropdownMenuItem(text = { Text("Search member", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.Search, null, tint = AccentColor) }, onClick = { showGroupProfileMenu = false; groupMemberSearchQuery = ""; showGroupMemberSearch = true })
                                    DropdownMenuItem(text = { Text("Add to home screen", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.Home, null, tint = AccentColor) }, onClick = {
                                        showGroupProfileMenu = false
                                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                            val manager = context.getSystemService(ShortcutManager::class.java)
                                            if (manager != null && manager.isRequestPinShortcutSupported) {
                                                val shortcutIntent = Intent(context, MainActivity::class.java).apply { action = "com.ntuser.ntchat.OPEN_CHAT_SHORTCUT"; putExtra("chat_id", currentChat.id); flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP }
                                                val shortcut = ShortcutInfo.Builder(context, "ntchat_group_${currentChat.id}").setShortLabel(currentChat.title.take(25)).setLongLabel(currentChat.title).setIcon(AndroidIcon.createWithResource(context, android.R.drawable.sym_def_app_icon)).setIntent(shortcutIntent).build()
                                                manager.requestPinShortcut(shortcut, null)
                                            } else android.widget.Toast.makeText(context, "Pelancar tidak menyokong pintasan skrin utama.", android.widget.Toast.LENGTH_SHORT).show()
                                        } else android.widget.Toast.makeText(context, "Pintasan memerlukan Android 8.0 atau lebih baharu.", android.widget.Toast.LENGTH_SHORT).show()
                                    })
                                    DropdownMenuItem(text = { Text("Leave group", color = Color(0xFFFF7777)) }, leadingIcon = { Icon(Icons.Default.ExitToApp, null, tint = Color(0xFFFF7777)) }, onClick = { showGroupProfileMenu = false; showLeaveGroupConfirm = true })
                                }
                            }
                        }
                        if (isBotChat && currentChat != null) {
                            Box {
                                AnimatedPressIconButton(onClick = { showBotProfileMenu = true }) { Icon(Icons.Default.MoreVert, contentDescription = "Menu bot", tint = AccentColor) }
                                DropdownMenu(expanded = showBotProfileMenu, onDismissRequest = { showBotProfileMenu = false }) {
                                    DropdownMenuItem(text = { Text("Auto delete", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.DeleteSweep, null, tint = AccentColor) }, onClick = { showBotProfileMenu = false; TdLibEngine.loadChatAutoDeleteTime(currentChat.id); showAutoDeleteDialog = true })
                                    DropdownMenuItem(text = { Text("Add to home screen", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.Home, null, tint = AccentColor) }, onClick = {
                                        showBotProfileMenu = false
                                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                            val manager = context.getSystemService(ShortcutManager::class.java)
                                            if (manager != null && manager.isRequestPinShortcutSupported) {
                                                val shortcutIntent = Intent(context, MainActivity::class.java).apply { action = "com.ntuser.ntchat.OPEN_CHAT_SHORTCUT"; putExtra("chat_id", currentChat.id); flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP }
                                                val shortcut = ShortcutInfo.Builder(context, "ntchat_bot_${currentChat.id}").setShortLabel(currentChat.title.take(25)).setLongLabel(currentChat.title.take(40)).setIcon(AndroidIcon.createWithResource(context, android.R.drawable.sym_def_app_icon)).setIntent(shortcutIntent).build()
                                                manager.requestPinShortcut(shortcut, null)
                                            }
                                        }
                                    })
                                    DropdownMenuItem(text = { Text("Share", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.Share, null, tint = AccentColor) }, onClick = {
                                        showBotProfileMenu = false
                                        val link = privateProfile?.username?.takeIf { it.isNotBlank() }?.let { "https://t.me/$it" } ?: "https://t.me/"
                                        context.startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, link), "Share bot"))
                                    })
                                    DropdownMenuItem(text = { Text("Privacy policy", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.Lock, null, tint = AccentColor) }, onClick = {
                                        showBotProfileMenu = false
                                        runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(botPrivacyPolicy.ifBlank { "https://telegram.org/privacy-tpa" }))) }
                                    })
                                    DropdownMenuItem(text = { Text("Report", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.Flag, null, tint = Color(0xFFFFA45B)) }, onClick = { showBotProfileMenu = false; TdLibEngine.reportBotChat(currentChat.id) })
                                    DropdownMenuItem(text = { Text("Delete and block", color = Color(0xFFFF7777)) }, leadingIcon = { Icon(Icons.Default.Block, null, tint = Color(0xFFFF7777)) }, onClick = { showBotProfileMenu = false; showBotDeleteBlockConfirm = true })
                                }
                            }
                        }
                        if (currentChat?.isPrivate == true && !isBotChat) {
                            Box {
                                AnimatedPressIconButton(onClick = { showPrivateProfileMenu = true }) { Icon(Icons.Default.MoreVert, contentDescription = "Menu profil", tint = AccentColor) }
                                DropdownMenu(expanded = showPrivateProfileMenu, onDismissRequest = { showPrivateProfileMenu = false }) {
                                    DropdownMenuItem(text = { Text("Auto delete", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.DeleteSweep, null, tint = AccentColor) }, onClick = { showPrivateProfileMenu = false; TdLibEngine.loadChatAutoDeleteTime(currentChat.id); showAutoDeleteDialog = true })
                                    DropdownMenuItem(text = { Text("Share contact", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.Share, null, tint = AccentColor) }, onClick = {
                                        showPrivateProfileMenu = false
                                        val details = buildString {
                                            append(currentChat.title)
                                            privateProfile?.phoneNumber?.takeIf { it.isNotBlank() }?.let { append("\n").append(it) }
                                            privateProfile?.username?.takeIf { it.isNotBlank() }?.let { append("\n@").append(it) }
                                        }
                                        context.startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, details), "Share contact"))
                                    })
                                    DropdownMenuItem(text = { Text("Block User", color = Color(0xFFFF7777)) }, leadingIcon = { Icon(Icons.Default.Block, null, tint = Color(0xFFFF7777)) }, onClick = { showPrivateProfileMenu = false; showPrivateBlockConfirm = true })
                                    DropdownMenuItem(text = { Text("Edit Contact", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.Edit, null, tint = AccentColor) }, onClick = { showPrivateProfileMenu = false; editContactName = currentChat.title; editContactPhone = privateProfile?.phoneNumber.orEmpty(); showEditContactDialog = true })
                                    DropdownMenuItem(text = { Text("Delete contact", color = Color(0xFFFF7777)) }, leadingIcon = { Icon(Icons.Default.Delete, null, tint = Color(0xFFFF7777)) }, onClick = { showPrivateProfileMenu = false; showPrivateDeleteContactConfirm = true })
                                    DropdownMenuItem(text = { Text("Send a gift", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.CardGiftcard, null, tint = AccentColor) }, onClick = {
                                        showPrivateProfileMenu = false; showGiftDialog = true; giftLoading = true
                                        TdLibEngine.loadAvailableGifts { gifts, error ->
                                            availableGifts = gifts; giftLoading = false
                                            if (error.isNotBlank()) android.widget.Toast.makeText(context, error, android.widget.Toast.LENGTH_LONG).show()
                                        }
                                    })
                                    DropdownMenuItem(text = { Text("Start secret chat", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.Lock, null, tint = AccentColor) }, onClick = {
                                        showPrivateProfileMenu = false
                                        TdLibEngine.startSecretChatWithUser(currentChat.id) { ok, secretChatId, message ->
                                            android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_LONG).show()
                                            if (ok) TdLibEngine.openChat(secretChatId)
                                        }
                                    })
                                    DropdownMenuItem(text = { Text("Disable sharing", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.Security, null, tint = AccentColor) }, onClick = {
                                        showPrivateProfileMenu = false
                                        TdLibEngine.disableChatSharing(currentChat.id) { _, message ->
                                            android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_LONG).show()
                                        }
                                    })
                                    DropdownMenuItem(text = { Text("Add to home screen", color = ThemeText) }, leadingIcon = { Icon(Icons.Default.Home, null, tint = AccentColor) }, onClick = {
                                        showPrivateProfileMenu = false
                                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                            val manager = context.getSystemService(ShortcutManager::class.java)
                                            if (manager != null && manager.isRequestPinShortcutSupported) {
                                                val shortcutIntent = Intent(context, MainActivity::class.java).apply { action = "com.ntuser.ntchat.OPEN_CHAT_SHORTCUT"; putExtra("chat_id", currentChat.id); flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP }
                                                val shortcut = ShortcutInfo.Builder(context, "ntchat_contact_${currentChat.id}").setShortLabel(currentChat.title.take(25)).setLongLabel(currentChat.title.take(40)).setIcon(AndroidIcon.createWithResource(context, android.R.drawable.sym_def_app_icon)).setIntent(shortcutIntent).build()
                                                manager.requestPinShortcut(shortcut, null)
                                            } else android.widget.Toast.makeText(context, "Pelancar tidak menyokong pintasan skrin utama.", android.widget.Toast.LENGTH_SHORT).show()
                                        } else android.widget.Toast.makeText(context, "Pintasan memerlukan Android 8.0 atau lebih baharu.", android.widget.Toast.LENGTH_SHORT).show()
                                    })
                                }
                            }
                        }

                    }

                    if (currentChat?.isPrivate == true && !isBotChat) {
                        val avatarBitmap = remember(currentChat.photoPath) {
                            currentChat.photoPath?.takeIf { it.isNotBlank() }?.let { BitmapFactory.decodeFile(it)?.asImageBitmap() }
                        }
                        Column(
                            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Box(Modifier.size(76.dp).clip(CircleShape).background(ThemePanelAlt), contentAlignment = Alignment.Center) {
                                if (avatarBitmap != null) Image(bitmap = avatarBitmap, contentDescription = "Gambar profil", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                                else Text(currentChat.title.take(1).uppercase(), color = AccentColor, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                            }
                            Text(currentChat.title, color = ThemeText, fontSize = 19.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                            Text(
                                privateProfile?.status ?: "Memuatkan status...",
                                color = if (privateProfile?.isOnline == true) Color(0xFF4CAF50) else MutedText,
                                fontSize = 12.sp
                            )
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
                                @Composable fun ProfileAction(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit) {
                                    Column(Modifier.width(64.dp).clickable(onClick = onClick).padding(vertical = 6.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                        Icon(icon, contentDescription = label, tint = AccentColor)
                                        Text(label, color = ThemeText, fontSize = 10.sp, maxLines = 1)
                                    }
                                }
                                ProfileAction(Icons.Default.Chat, "Message") { showChatMediaGallery = false }
                                ProfileAction(if (currentChat.isMuted) Icons.Default.NotificationsOff else Icons.Default.Notifications, if (currentChat.isMuted) "Unmute" else "Mute") { if (currentChat.isMuted) TdLibEngine.setChatMute(currentChat.id, 0) else showMuteOptionsDialog = true }
                                if (!currentChat.isBot) {
                                    ProfileAction(Icons.Default.Call, "Call") {
                                        showChatMediaGallery = false
                                        callPermissionAction = "start"
                                        if (context.checkSelfPermission(Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) TdLibEngine.startVoiceCall()
                                        else callMicrophonePermission.launch(Manifest.permission.RECORD_AUDIO)
                                    }
                                    ProfileAction(Icons.Default.Videocam, "Video") {
                                        showChatMediaGallery = false
                                        callPermissionAction = "start_video"
                                        val audioGranted = context.checkSelfPermission(Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
                                        val cameraGranted = context.checkSelfPermission(Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
                                        if (audioGranted && cameraGranted) TdLibEngine.startVoiceCall(isVideo = true)
                                        else callVideoPermission.launch(arrayOf(Manifest.permission.RECORD_AUDIO, Manifest.permission.CAMERA))
                                    }
                                }
                            }
                            if (!privateProfile?.phoneNumber.isNullOrBlank()) {
                                Row(Modifier.fillMaxWidth().padding(top = 3.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Call, contentDescription = null, tint = MutedText, modifier = Modifier.size(17.dp))
                                    Text(privateProfile!!.phoneNumber, color = ThemeText, fontSize = 12.sp, modifier = Modifier.padding(start = 10.dp))
                                }
                            }
                            if (!privateProfile?.username.isNullOrBlank()) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Person, contentDescription = null, tint = MutedText, modifier = Modifier.size(17.dp))
                                    Text("@${privateProfile!!.username}", color = ThemeText, fontSize = 12.sp, modifier = Modifier.padding(start = 10.dp))
                                }
                            }
                        }
                        HorizontalDivider(color = ThemeOutline.copy(alpha = 0.35f))
                    }
                    if (isBotChat && currentChat != null) {
                        val botAvatar = remember(currentChat.photoPath) { currentChat.photoPath?.takeIf { it.isNotBlank() }?.let { BitmapFactory.decodeFile(it)?.asImageBitmap() } }
                        Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(5.dp)) {
                            Box(Modifier.size(78.dp).clip(CircleShape).background(ThemePanelAlt), contentAlignment = Alignment.Center) {
                                if (botAvatar != null) Image(bitmap = botAvatar, contentDescription = "Gambar profil bot", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                                else Icon(Icons.Default.Person, contentDescription = null, tint = AccentColor, modifier = Modifier.size(38.dp))
                            }
                            Text(currentChat.title, color = ThemeText, fontSize = 19.sp, fontWeight = FontWeight.Bold, maxLines = 2, textAlign = TextAlign.Center)
                            Text("Bot Telegram • Ahli: tidak dipaparkan", color = MutedText, fontSize = 12.sp)
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
                                @Composable fun BotAction(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit) {
                                    Column(Modifier.width(72.dp).clickable(onClick = onClick).padding(vertical = 6.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                        Icon(icon, contentDescription = label, tint = AccentColor)
                                        Text(label, color = ThemeText, fontSize = 10.sp, maxLines = 1)
                                    }
                                }
                                BotAction(Icons.Default.Chat, "Message") { showChatMediaGallery = false; TdLibEngine.searchMessages("") }
                                BotAction(if (currentChat.isMuted) Icons.Default.NotificationsOff else Icons.Default.Notifications, if (currentChat.isMuted) "Unmute" else "Mute") { if (currentChat.isMuted) TdLibEngine.setChatMute(currentChat.id, 0) else showMuteOptionsDialog = true }
                                BotAction(Icons.Default.Share, "Share") {
                                    val link = privateProfile?.username?.takeIf { it.isNotBlank() }?.let { "https://t.me/$it" } ?: "https://t.me/"
                                    context.startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, link), "Share bot"))
                                }
                                BotAction(Icons.Default.Stop, "Stop") {
                                    TdLibEngine.stopBot(currentChat.id) { _, message -> android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_LONG).show() }
                                }
                            }
                            if (!privateProfile?.username.isNullOrBlank()) Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Person, contentDescription = null, tint = MutedText, modifier = Modifier.size(17.dp))
                                Text("@${privateProfile!!.username}", color = ThemeText, fontSize = 12.sp, modifier = Modifier.padding(start = 10.dp))
                            }
                            if (botDescription.isNotBlank()) Text(botDescription, color = MutedText, fontSize = 12.sp, modifier = Modifier.fillMaxWidth())
                            Text("Kumpulan bersama: ${commonGroups.size}", color = MutedText, fontSize = 12.sp, modifier = Modifier.fillMaxWidth())
                            OutlinedButton(onClick = { showBotAddGroupDialog = true }, modifier = Modifier.fillMaxWidth()) {
                                Icon(Icons.Default.Groups, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(7.dp))
                                Text("Add to group or channel")
                            }
                        }
                        HorizontalDivider(color = ThemeOutline.copy(alpha = 0.35f))
                    }
                    if (isGroupChat && currentChat != null) {
                        val groupAvatar = remember(currentChat.photoPath) { currentChat.photoPath?.takeIf { it.isNotBlank() }?.let { BitmapFactory.decodeFile(it)?.asImageBitmap() } }
                        val info = groupInfo?.takeIf { it.chatId == currentChat.id }
                        Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(5.dp)) {
                            Box(Modifier.size(78.dp).clip(CircleShape).background(ThemePanelAlt), contentAlignment = Alignment.Center) {
                                if (groupAvatar != null) Image(bitmap = groupAvatar, contentDescription = "Gambar group", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                                else Icon(Icons.Default.Groups, contentDescription = null, tint = AccentColor, modifier = Modifier.size(38.dp))
                            }
                            Text(info?.title ?: currentChat.title, color = ThemeText, fontSize = 19.sp, fontWeight = FontWeight.Bold, maxLines = 2, textAlign = TextAlign.Center)
                            Text(if ((info?.memberCount ?: 0) > 0) "${info!!.memberCount} ahli" else if (info?.loading == true) "Memuatkan jumlah ahli..." else "Jumlah ahli tidak tersedia", color = MutedText, fontSize = 12.sp)
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
                                @Composable fun GroupAction(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, tint: Color = AccentColor, onClick: () -> Unit) {
                                    Column(Modifier.width(72.dp).clickable(onClick = onClick).padding(vertical = 6.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                        Icon(icon, contentDescription = label, tint = tint)
                                        Text(label, color = ThemeText, fontSize = 10.sp, maxLines = 1)
                                    }
                                }
                                GroupAction(Icons.Default.Chat, "Message") { showChatMediaGallery = false; TdLibEngine.searchMessages("") }
                                GroupAction(if (currentChat.isMuted) Icons.Default.NotificationsOff else Icons.Default.Notifications, if (currentChat.isMuted) "Unmute" else "Mute") { if (currentChat.isMuted) TdLibEngine.setChatMute(currentChat.id, 0) else showMuteOptionsDialog = true }
                                GroupAction(Icons.Default.Videocam, "Video chat") { TdLibEngine.createGroupVideoChat(currentChat.id) { _, message -> android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_LONG).show() } }
                                GroupAction(Icons.Default.ExitToApp, "Leave", Color(0xFFFF7777)) { showLeaveGroupConfirm = true }
                            }
                            if (!info?.username.isNullOrBlank()) Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Person, contentDescription = null, tint = MutedText, modifier = Modifier.size(17.dp))
                                Text("@${info!!.username}", color = ThemeText, fontSize = 12.sp, modifier = Modifier.padding(start = 10.dp))
                            }
                            if (info?.description?.isNotBlank() == true) Text(info.description, color = MutedText, fontSize = 12.sp, modifier = Modifier.fillMaxWidth())
                        }
                        HorizontalDivider(color = ThemeOutline.copy(alpha = 0.35f))
                    }
                    ScrollableTabRow(
                        selectedTabIndex = mediaGalleryTab,
                        containerColor = PanelColor,
                        contentColor = AccentColor,
                        edgePadding = 8.dp
                    ) {
                        galleryTabs.forEachIndexed { index, label ->
                            Tab(
                                selected = mediaGalleryTab == index,
                                onClick = { mediaGalleryTab = index },
                                text = { Text(label, maxLines = 1, fontSize = 12.sp) }
                            )
                        }
                    }
                    val gallerySwipeThreshold = with(androidx.compose.ui.platform.LocalDensity.current) { 60.dp.toPx() }
                    Box(
                        Modifier.fillMaxWidth().weight(1f).pointerInput(mediaGalleryTab, galleryTabs.size) {
                            var horizontalDrag = 0f
                            detectHorizontalDragGestures(
                                onHorizontalDrag = { change, dragAmount ->
                                    change.consume()
                                    horizontalDrag += dragAmount
                                },
                                onDragEnd = {
                                    if (horizontalDrag > gallerySwipeThreshold) {
                                        mediaGalleryTab = (mediaGalleryTab - 1 + galleryTabs.size) % galleryTabs.size
                                    } else if (horizontalDrag < -gallerySwipeThreshold) {
                                        mediaGalleryTab = (mediaGalleryTab + 1) % galleryTabs.size
                                    }
                                    horizontalDrag = 0f
                                },
                                onDragCancel = { horizontalDrag = 0f }
                            )
                        }
                    ) {
                    if (isGroupChat && currentChat != null && mediaGalleryTab == 0) {
                        val profileMembers = groupInfo?.takeIf { it.chatId == currentChat.id }?.members.orEmpty()
                        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 14.dp)) {
                            items(profileMembers, key = { it.userId }) { member ->
                                Row(Modifier.fillMaxWidth().clickable {
                                    galleryMemberLoading = true
                                    selectedGalleryMember = null
                                    TdLibEngine.loadUserDetails(member.userId) { user ->
                                        selectedGalleryMember = user
                                        galleryMemberLoading = false
                                    }
                                }.padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Box(Modifier.size(38.dp).clip(CircleShape).background(ThemePanelAlt), contentAlignment = Alignment.Center) { Text(member.name.take(1).uppercase(), color = AccentColor, fontWeight = FontWeight.Bold) }
                                    Column(Modifier.weight(1f).padding(start = 10.dp)) { Text(member.name, color = ThemeText, fontSize = 13.sp); Text(if (member.isOwner) "Pemilik" else if (member.isAdmin) "Admin" else "Ahli", color = MutedText, fontSize = 10.sp) }
                                    Icon(Icons.Default.ChevronRight, contentDescription = "Maklumat kontak", tint = MutedText)
                                }
                                HorizontalDivider(color = ThemeOutline.copy(alpha = 0.25f))
                            }
                            if (profileMembers.isEmpty()) item { Box(Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) { Text(if (groupInfo?.loading == true) "Memuatkan ahli..." else groupInfo?.error ?: "Senarai ahli tidak tersedia.", color = MutedText) } }
                            if (groupInfo?.chatId == currentChat.id && profileMembers.size < (groupInfo?.memberCount ?: 0) && TdLibEngine.canLoadMoreGroupMembers(currentChat.id)) item { TextButton(onClick = { TdLibEngine.loadMoreGroupMembers(currentChat.id) }, modifier = Modifier.fillMaxWidth()) { Text("Muat lagi ahli", color = AccentColor) } }
                        }
                    } else if (isBotChat && mediaGalleryTab == 2) {
                        when {
                            commonGroupsLoading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = AccentColor) }
                            commonGroups.isEmpty() -> Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) { Text("Tiada kumpulan bersama.", color = MutedText, textAlign = TextAlign.Center) }
                            else -> LazyColumn(Modifier.fillMaxSize().padding(horizontal = 12.dp)) {
                                items(commonGroups, key = { it.chatId }) { group ->
                                    Row(Modifier.fillMaxWidth().clickable { showChatMediaGallery = false; TdLibEngine.openChat(group.chatId) }.padding(vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Box(Modifier.size(42.dp).clip(CircleShape).background(ThemePanelAlt), contentAlignment = Alignment.Center) {
                                            val bitmap = remember(group.photoPath) { group.photoPath?.let { BitmapFactory.decodeFile(it)?.asImageBitmap() } }
                                            if (bitmap != null) Image(bitmap = bitmap, contentDescription = null, modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop) else Icon(Icons.Default.Groups, contentDescription = null, tint = AccentColor)
                                        }
                                        Text(group.title, color = ThemeText, fontSize = 14.sp, modifier = Modifier.weight(1f).padding(start = 12.dp))
                                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MutedText)
                                    }
                                    HorizontalDivider(color = ThemeOutline.copy(alpha = 0.3f))
                                }
                            }
                        }
                    } else if (!isGroupChat && mediaGalleryTab == 4) {
                        when {
                            commonGroupsLoading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = AccentColor) }
                            commonGroups.isEmpty() -> Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                                Text("Tiada kumpulan bersama.", color = MutedText, textAlign = TextAlign.Center)
                            }
                            else -> LazyColumn(Modifier.fillMaxSize().padding(horizontal = 12.dp)) {
                                items(commonGroups, key = { it.chatId }) { group ->
                                    Row(
                                        Modifier.fillMaxWidth().clickable {
                                            showChatMediaGallery = false
                                            TdLibEngine.openChat(group.chatId)
                                        }.padding(vertical = 9.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(Modifier.size(42.dp).clip(CircleShape).background(ThemePanelAlt), contentAlignment = Alignment.Center) {
                                            val bitmap = remember(group.photoPath) { group.photoPath?.let { BitmapFactory.decodeFile(it)?.asImageBitmap() } }
                                            if (bitmap != null) Image(bitmap = bitmap, contentDescription = null, modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                                            else Icon(Icons.Default.Groups, contentDescription = null, tint = AccentColor)
                                        }
                                        Text(group.title, color = ThemeText, fontSize = 14.sp, modifier = Modifier.weight(1f).padding(start = 12.dp))
                                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MutedText)
                                    }
                                    HorizontalDivider(color = ThemeOutline.copy(alpha = 0.3f))
                                }
                            }
                        }
                    } else if (searchLoading && galleryItems.isEmpty()) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = AccentColor)
                        }
                    } else if (galleryItems.isEmpty()) {
                        Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    listOf("▧", "▶", "📎", "🔗", "👥", "♫", "🎙")[mediaGalleryTab],
                                    fontSize = 38.sp
                                )
                                Text("Belum ada kandungan", color = ThemeText, fontWeight = FontWeight.SemiBold)
                                Text("Media yang dikongsi dalam chat ini akan dipaparkan di sini.", color = MutedText, fontSize = 12.sp, textAlign = TextAlign.Center)
                            }
                        }
                    } else if (mediaGalleryTab == 0 || mediaGalleryTab == 1) {
                        LazyColumn(
                            Modifier.fillMaxSize().padding(horizontal = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            items(galleryItems.chunked(2), key = { chunk -> chunk.firstOrNull()?.id ?: 0L }) { chunk ->
                                MediaAlbumGrid(chunk, onImageClick = { item ->
                                    val playable = galleryItems.filter {
                                        (it.mediaType == "photo" || it.mediaType == "video") && !it.mediaPath.isNullOrBlank()
                                    }
                                    val selected = playable.indexOfFirst { it.id == item.id }
                                    if (item.mediaPath.isNullOrBlank()) TdLibEngine.downloadMedia(item.id)
                                    else if (playable.isNotEmpty()) {
                                        expandedMedia = playable
                                        expandedMediaIndex = selected.coerceAtLeast(0)
                                    }
                                })
                            }
                        }
                    } else {
                        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 12.dp)) {
                            items(galleryItems, key = { it.id }) { item ->
                                Row(
                                    Modifier.fillMaxWidth().clickable {
                                        val path = item.mediaPath
                                        if (mediaGalleryTab == 3) {
                                            val url = Regex("(https?://[^\\s]+|www\\.[^\\s]+)", RegexOption.IGNORE_CASE)
                                                .find(item.text)?.value
                                            if (!url.isNullOrBlank()) {
                                                runCatching {
                                                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(if (url.startsWith("www.")) "https://$url" else url)))
                                                }
                                            }
                                        } else if (path.isNullOrBlank()) {
                                            TdLibEngine.downloadMedia(item.id)
                                        } else {
                                            runCatching {
                                                val file = java.io.File(path)
                                                val uri = androidx.core.content.FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
                                                val mime = android.webkit.MimeTypeMap.getSingleton()
                                                    .getMimeTypeFromExtension(file.extension.lowercase(Locale.ROOT)) ?: "*/*"
                                                context.startActivity(Intent(Intent.ACTION_VIEW).apply {
                                                    setDataAndType(uri, mime)
                                                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                                })
                                            }
                                        }
                                    }.padding(vertical = 10.dp, horizontal = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(Modifier.size(46.dp).clip(RoundedCornerShape(10.dp)).background(ThemePanelAlt), contentAlignment = Alignment.Center) {
                                        val thumbnailPath = item.mediaThumbnailPath ?: item.mediaPath?.takeIf { item.mediaType == "photo" || item.mediaType == "video" }
                                        val thumbnail by produceState<android.graphics.Bitmap?>(initialValue = null, thumbnailPath) {
                                            value = withContext(Dispatchers.IO) { thumbnailPath?.let { BitmapFactory.decodeFile(it) } }
                                        }
                                        if (thumbnail != null) {
                                            Image(bitmap = thumbnail!!.asImageBitmap(), contentDescription = "Thumbnail fail", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                                        } else {
                                            Icon(
                                                when (item.mediaType) {
                                                    "photo" -> Icons.Default.Image
                                                    "video" -> Icons.Default.Videocam
                                                    "audio", "voice" -> Icons.Default.MusicNote
                                                    else -> Icons.Default.InsertDriveFile
                                                },
                                                contentDescription = "Jenis fail",
                                                tint = AccentColor,
                                                modifier = Modifier.size(23.dp)
                                            )
                                        }
                                    }
                                    Column(Modifier.weight(1f).padding(start = 12.dp)) {
                                        Text(
                                            item.mediaFileName?.takeIf { it.isNotBlank() }
                                                ?: item.text.takeIf { it.isNotBlank() && it != "Media" }?.take(70)
                                                ?: when (item.mediaType) {
                                                    "photo" -> "Foto"
                                                    "video" -> "Video"
                                                    "animation" -> "GIF"
                                                    "audio" -> "Audio"
                                                    "voice" -> "Mesej suara"
                                                    "video_note" -> "Video bulat"
                                                    "document" -> "Dokumen"
                                                    "url" -> "Pautan"
                                                    else -> "Media"
                                                },
                                            color = ThemeText, fontSize = 13.sp, maxLines = 2
                                        )
                                        Text(Date(item.date * 1000L).let { SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(it) }, color = MutedText, fontSize = 10.sp)
                                    }
                                    if (item.mediaPath.isNullOrBlank() && mediaGalleryTab != 3) {
                                        Icon(Icons.Default.Download, contentDescription = "Muat turun", tint = AccentColor)
                                    } else {
                                        Icon(Icons.Default.ArrowBack, contentDescription = "Buka", tint = MutedText, modifier = Modifier.graphicsLayer { rotationZ = 180f })
                                    }
                                }
                                HorizontalDivider(color = ThemeOutline.copy(alpha = 0.35f))
                            }
                        }
                    }
                    }
                }
            }
        }
        if (galleryMemberLoading || selectedGalleryMember != null) {
            val user = selectedGalleryMember
            val contactName = user?.let { listOf(it.firstName, it.lastName).filter { part -> part.isNotBlank() }.joinToString(" ") }.orEmpty().ifBlank { "Pengguna Telegram" }
            val contactUsername = user?.usernames?.activeUsernames?.firstOrNull().orEmpty()
            val contactChatId = user?.let { TdLibEngine.findPrivateChatIdForUser(it.id) }
            val contactStatus = user?.let { u -> when (u.status) {
                is TdApi.UserStatusOnline -> "online"
                is TdApi.UserStatusOffline -> "last seen recently"
                is TdApi.UserStatusRecently -> "last seen recently"
                is TdApi.UserStatusLastWeek -> "last seen within a week"
                is TdApi.UserStatusLastMonth -> "last seen within a month"
                else -> "status unavailable"
            } }.orEmpty()
            Dialog(
                onDismissRequest = { galleryMemberLoading = false; selectedGalleryMember = null },
                properties = DialogProperties(usePlatformDefaultWidth = false)
            ) {
                var contactInfoTab by remember(user?.id) { mutableIntStateOf(0) }
                Column(Modifier.fillMaxSize().background(Color.Black).padding(top = 8.dp, bottom = 8.dp)) {
                    Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { galleryMemberLoading = false; selectedGalleryMember = null }) { Icon(Icons.Default.ArrowBack, contentDescription = "Kembali", tint = Color.White) }
                        Spacer(Modifier.weight(1f))
                        IconButton(onClick = { }) { Icon(Icons.Default.MoreVert, contentDescription = "Menu", tint = Color.White) }
                    }
                    if (galleryMemberLoading) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = AccentColor) }
                    } else if (user != null) {
                        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Spacer(Modifier.height(12.dp))
                            Box(Modifier.size(148.dp).clip(CircleShape).background(ThemePanelAlt), contentAlignment = Alignment.Center) {
                                Text(contactName.take(1).uppercase(), color = AccentColor, fontSize = 54.sp, fontWeight = FontWeight.Bold)
                            }
                            Spacer(Modifier.height(24.dp))
                            Text(contactName, color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.SemiBold)
                            Text(contactStatus, color = MutedText, fontSize = 16.sp, modifier = Modifier.padding(top = 3.dp))
                            Spacer(Modifier.height(42.dp))
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                @Composable fun ContactAction(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, action: () -> Unit) {
                                    Column(Modifier.weight(1f).clip(RoundedCornerShape(20.dp)).background(ThemePanelAlt).clickable(onClick = action).padding(vertical = 13.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                        Icon(icon, contentDescription = label, tint = Color.White, modifier = Modifier.size(25.dp))
                                        Text(label, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(top = 5.dp))
                                    }
                                }
                                ContactAction(Icons.Default.Chat, "Message") {
                                    TdLibEngine.openPrivateChat(user.id) { id ->
                                        galleryMemberLoading = false
                                        selectedGalleryMember = null
                                        showChatMediaGallery = false
                                        TdLibEngine.openChat(id)
                                    }
                                }
                                ContactAction(if (contactChatId?.let { TdLibEngine.isChatMuted(it) } == true) Icons.Default.NotificationsOff else Icons.Default.Notifications, "Mute") {
                                    TdLibEngine.openPrivateChat(user.id) { id ->
                                        contactMuteChatId = id
                                        showContactMuteDialog = true
                                    }
                                }
                                ContactAction(Icons.Default.Call, "Call") {
                                    TdLibEngine.startContactCall(user.id, false)
                                }
                                ContactAction(Icons.Default.Videocam, "Video") {
                                    TdLibEngine.startContactCall(user.id, true)
                                }
                            }
                            Spacer(Modifier.height(30.dp))
                            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(ThemePanelAlt).padding(16.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
                                if (user.phoneNumber.isNotBlank()) Column {
                                    Text(user.phoneNumber, color = Color.White, fontSize = 18.sp)
                                    Text("Mobile", color = MutedText, fontSize = 14.sp)
                                }
                                if (contactUsername.isNotBlank()) Column {
                                    Text("@${contactUsername}", color = Color.White, fontSize = 18.sp)
                                    Text("Username", color = MutedText, fontSize = 14.sp)
                                }
                            }
                            Spacer(Modifier.height(28.dp))
                            Row(Modifier.clip(RoundedCornerShape(28.dp)).background(ThemePanelAlt).padding(4.dp), horizontalArrangement = Arrangement.Center) {
                                listOf("Files", "Groups").forEachIndexed { index, label ->
                                    Text(label, color = if (contactInfoTab == index) AccentColor else MutedText,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.clip(RoundedCornerShape(22.dp))
                                            .background(if (contactInfoTab == index) AccentColor.copy(alpha = 0.18f) else Color.Transparent)
                                            .clickable {
                                                contactInfoTab = index
                                                if (index == 1) TdLibEngine.loadGroupsInCommonForUser(user.id)
                                            }
                                            .padding(horizontal = 22.dp, vertical = 9.dp))
                                }
                            }
                            Spacer(Modifier.height(12.dp))
                            if (contactInfoTab == 0) {
                                Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(ThemePanelAlt).clickable {
                                    TdLibEngine.openPrivateChat(user.id) { id ->
                                        TdLibEngine.openChat(id)
                                        galleryMemberLoading = false
                                        selectedGalleryMember = null
                                        showChatMediaGallery = true
                                        mediaGalleryTab = 3
                                        TdLibEngine.searchMessages("", TdApi.SearchMessagesFilterDocument())
                                    }
                                }.padding(16.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.InsertDriveFile, contentDescription = null, tint = AccentColor)
                                        Column(Modifier.weight(1f).padding(start = 12.dp)) {
                                            Text("Shared files", color = ThemeText, fontWeight = FontWeight.SemiBold)
                                            Text("Tekan untuk melihat dan membuka semua fail dalam chat ini", color = MutedText, fontSize = 11.sp)
                                        }
                                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MutedText)
                                    }
                                }
                            } else {
                                val contactGroups = TdLibEngine.commonGroupsState.value
                                when {
                                    TdLibEngine.commonGroupsLoadingState.value -> CircularProgressIndicator(color = AccentColor)
                                    contactGroups.isEmpty() -> Text("Tiada kumpulan bersama.", color = MutedText, fontSize = 12.sp)
                                    else -> contactGroups.forEach { group ->
                                        Row(Modifier.fillMaxWidth().clickable {
                                            galleryMemberLoading = false
                                            selectedGalleryMember = null
                                            showChatMediaGallery = false
                                            TdLibEngine.openChat(group.chatId)
                                        }.padding(vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Box(Modifier.size(42.dp).clip(CircleShape).background(ThemePanelAlt), contentAlignment = Alignment.Center) {
                                                val groupBitmap = remember(group.photoPath) { group.photoPath?.let { BitmapFactory.decodeFile(it)?.asImageBitmap() } }
                                                if (groupBitmap != null) Image(bitmap = groupBitmap, contentDescription = null, modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                                                else Icon(Icons.Default.Groups, contentDescription = null, tint = AccentColor)
                                            }
                                            Text(group.title, color = ThemeText, fontSize = 13.sp, modifier = Modifier.weight(1f).padding(start = 12.dp))
                                            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MutedText)
                                        }
                                        HorizontalDivider(color = ThemeOutline.copy(alpha = 0.3f))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (showContactMuteDialog && contactMuteChatId != null) {
            AlertDialog(
                onDismissRequest = { showContactMuteDialog = false },
                title = { Text("Mute notifications", color = ThemeText) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        listOf("1 jam" to 3600, "8 jam" to 28800, "2 hari" to 172800, "Selamanya" to 31536000).forEach { (label, seconds) ->
                            TextButton(onClick = {
                                contactMuteChatId?.let { TdLibEngine.setChatMute(it, seconds) }
                                showContactMuteDialog = false
                            }, modifier = Modifier.fillMaxWidth()) { Text(label, color = ThemeText) }
                        }
                        TextButton(onClick = {
                            contactMuteChatId?.let { TdLibEngine.setChatMute(it, 0) }
                            showContactMuteDialog = false
                        }, modifier = Modifier.fillMaxWidth()) { Text("Unmute", color = AccentColor) }
                    }
                },
                confirmButton = { TextButton(onClick = { showContactMuteDialog = false }) { Text("Tutup", color = AccentColor) } },
                containerColor = PanelColor
            )
        }
        if (showGroupInfo && currentChat != null) {
            AlertDialog(
                onDismissRequest = { if (!renameBusy) showGroupInfo = false },
                title = { Text("Group Info", color = ThemeText) },
                text = {
                    Column(Modifier.heightIn(max = 480.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(groupInfo?.title ?: currentChat.title, color = ThemeText, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        if (groupInfo?.description?.isNotBlank() == true) Text(groupInfo!!.description, color = MutedText, fontSize = 13.sp)
                        if (groupInfo?.loading == true) CircularProgressIndicator(color = AccentColor)
                        else {
                            Text("Ahli: ${groupInfo?.memberCount ?: 0}", color = AccentColor, fontWeight = FontWeight.SemiBold)
                            if (groupInfo?.members?.isNotEmpty() == true) {
                                Text("Senarai ahli", color = ThemeText, fontWeight = FontWeight.SemiBold)
                                val memberAnimationDuration = when (AnimationMode) {
                                    "off" -> 0
                                    "subtle" -> 160
                                    "dynamic" -> 320
                                    else -> 220
                                }
                                LazyColumn(Modifier.heightIn(max = 190.dp)) {
                                    items(groupInfo!!.members, key = { it.userId }) { member ->
                                        androidx.compose.animation.AnimatedVisibility(
                                            visible = true,
                                            enter = androidx.compose.animation.fadeIn(animationSpec = tween(memberAnimationDuration)) +
                                                androidx.compose.animation.slideInVertically(
                                                    initialOffsetY = { it / 5 },
                                                    animationSpec = tween(memberAnimationDuration)
                                                ) +
                                                androidx.compose.animation.expandVertically(animationSpec = tween(memberAnimationDuration)),
                                            exit = androidx.compose.animation.fadeOut(animationSpec = tween(memberAnimationDuration)) +
                                                androidx.compose.animation.shrinkVertically(animationSpec = tween(memberAnimationDuration))
                                        ) {
                                            Row(
                                                Modifier.fillMaxWidth()
                                                    .animateItemPlacement(animationSpec = tween(memberAnimationDuration))
                                                    .animateContentSize(animationSpec = tween(memberAnimationDuration))
                                                    .padding(vertical = 3.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Column(Modifier.weight(1f)) {
                                                    Text(member.name, color = Color(0xFFE3EAF4), fontSize = 13.sp)
                                                    if (member.isOwner) Text("Pemilik", color = AccentColor, fontSize = 10.sp)
                                                    else if (member.isAdmin) Text("Admin", color = AccentColor, fontSize = 10.sp)
                                                }
                                                if (!member.isOwner && (!member.isAdmin || member.canBeEdited)) {
                                                    TextButton(onClick = { adminMemberTarget = member; adminActionMessage = "" }) {
                                                        Text(if (member.isAdmin) "Tarik admin" else "Jadikan admin", color = if (member.isAdmin) Color(0xFFFFC36B) else AccentColor, fontSize = 11.sp)
                                                    }
                                                }
                                                if (!member.isOwner) TextButton(onClick = { memberToRemove = member; removeMemberMessage = "" }) { Text("Buang", color = Color(0xFFFF8A80), fontSize = 12.sp) }
                                            }
                                        }
                                    }
                                }
                            }
                            if (groupInfo != null && groupInfo!!.members.size < groupInfo!!.memberCount && TdLibEngine.canLoadMoreGroupMembers(currentChat.id) && groupInfo!!.error.isBlank()) {
                                TextButton(
                                    enabled = !groupInfo!!.loading,
                                    onClick = { TdLibEngine.loadMoreGroupMembers(currentChat.id) }
                                ) {
                                    Text(if (groupInfo!!.loading) "Memuatkan..." else "Muat lagi ahli (" + groupInfo!!.members.size + "/" + groupInfo!!.memberCount + ")", color = AccentColor)
                                }
                            }
                            if (!groupInfo?.error.isNullOrBlank()) Text(groupInfo!!.error, color = MutedText, fontSize = 11.sp)
                        }
                        HorizontalDivider(color = PanelColor)
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Text("Senarai ahli", color = AccentColor, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.weight(1f))
                            TextButton(onClick = {
                                selectedMemberIds.clear()
                                addMembersQuery = ""
                                addMembersMessage = ""
                                showAddMembers = true
                                if (availableContacts.isEmpty()) TdLibEngine.loadContacts()
                            }) { Text("+ Tambah ahli", color = AccentColor) }
                        }
                        HorizontalDivider(color = PanelColor)
                        Text("Pautan Jemputan", color = AccentColor, fontWeight = FontWeight.SemiBold)
                        if (groupInviteLink.isNotBlank()) {
                            Text(groupInviteLink, color = Color(0xFFB8DFFF), fontSize = 11.sp)
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                TextButton(onClick = {
                                    val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as ClipboardManager
                                    clipboard.setPrimaryClip(ClipData.newPlainText("Pautan jemputan group", groupInviteLink))
                                    inviteLinkMessage = "Pautan berjaya disalin."
                                }) { Text("Salin", color = AccentColor) }
                                TextButton(onClick = {
                                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                        type = "text/plain"
                                        putExtra(Intent.EXTRA_TEXT, groupInviteLink)
                                    }
                                    context.startActivity(Intent.createChooser(shareIntent, "Kongsi pautan group"))
                                }) { Text("Kongsi", color = AccentColor) }
                            }
                        }
                        if (inviteLinkMessage.isNotBlank()) Text(inviteLinkMessage, color = if (inviteLinkMessage.contains("berjaya", true)) Color(0xFF75D69A) else Color(0xFFFF8A80), fontSize = 11.sp)
                        TextButton(enabled = !inviteLinkBusy, onClick = {
                            inviteLinkBusy = true
                            inviteLinkMessage = ""
                            TdLibEngine.exportGroupInviteLink(currentChat.id) { success, value ->
                                inviteLinkBusy = false
                                if (success) { groupInviteLink = value; inviteLinkMessage = "Pautan jemputan berjaya dijana."; TdLibEngine.loadGroupInviteLinks(currentChat.id) }
                                else inviteLinkMessage = value
                            }
                        }) { Text(if (inviteLinkBusy) "Menjana pautan..." else if (groupInviteLink.isBlank()) "＋ Jana pautan jemputan" else "↻ Jana pautan baharu", color = AccentColor) }
                        Text("Senarai pautan aktif", color = AccentColor, fontWeight = FontWeight.SemiBold)
                        if (groupInviteLinksError.isNotBlank()) Text(groupInviteLinksError, color = Color(0xFFFF8A80), fontSize = 11.sp)
                        if (groupInviteLinks.isEmpty() && groupInviteLinksError.isBlank()) Text("Belum ada pautan aktif atau pautan tidak dapat dipaparkan.", color = MutedText, fontSize = 12.sp)
                        groupInviteLinks.forEach { invite ->
                            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(ThemePanelAlt).padding(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(if (invite.name.isNotBlank()) invite.name else if (invite.isPrimary) "Pautan utama" else "Pautan jemputan", color = ThemeText, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                                Text(invite.inviteLink, color = Color(0xFFB8DFFF), fontSize = 11.sp)
                                Text("Ahli melalui pautan: ${invite.memberCount}" + if (invite.memberLimit > 0) " • Had: ${invite.memberLimit}" else " • Tiada had", color = MutedText, fontSize = 10.sp)
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    TextButton(onClick = {
                                        val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as ClipboardManager
                                        clipboard.setPrimaryClip(ClipData.newPlainText("Pautan jemputan group", invite.inviteLink))
                                        inviteLinkMessage = "Pautan berjaya disalin."
                                    }) { Text("Salin", color = AccentColor) }
                                    TextButton(onClick = { inviteLinkToRevoke = invite }) { Text("Batalkan", color = Color(0xFFFF8A80)) }
                                }
                            }
                        }
                        if (revokeInviteMessage.isNotBlank()) Text(revokeInviteMessage, color = if (revokeInviteMessage.contains("berjaya", true)) Color(0xFF75D69A) else Color(0xFFFF8A80), fontSize = 11.sp)
                        TextButton(onClick = { TdLibEngine.loadGroupInviteLinks(currentChat.id) }) { Text("Muat semula senarai pautan", color = AccentColor) }
                        Text("Tukar nama group", color = AccentColor, fontWeight = FontWeight.SemiBold)
                        OutlinedTextField(value = renameDraft, onValueChange = { renameDraft = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, placeholder = { Text("Nama baharu", color = MutedText) }, colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, cursorColor = AccentColor, focusedBorderColor = AccentColor, unfocusedBorderColor = ThemeOutline, focusedContainerColor = ThemePanelAlt, unfocusedContainerColor = ThemePanelAlt))
                        if (renameMessage.isNotBlank()) Text(renameMessage, color = if (renameMessage.startsWith("Nama group berjaya")) Color(0xFF75D69A) else Color(0xFFFF8A80), fontSize = 12.sp)
                    }
                },
                confirmButton = { TextButton(enabled = !renameBusy && renameDraft.isNotBlank() && renameDraft.trim() != (groupInfo?.title ?: currentChat.title), onClick = { renameBusy = true; TdLibEngine.renameGroup(currentChat.id, renameDraft) { _, msg -> renameBusy = false; renameMessage = msg; renameDraft = renameDraft.trim() } }) { Text(if (renameBusy) "Menyimpan..." else "Simpan nama", color = AccentColor) } },
                dismissButton = { TextButton(onClick = { showGroupInfo = false }) { Text("Tutup", color = MutedText) } },
                containerColor = PanelColor
            )
        }
        if (showBotAddGroupDialog) {
            val botTargets = chatList.filter { it.isGroup || it.isChannel }
            AlertDialog(
                onDismissRequest = { showBotAddGroupDialog = false },
                title = { Text("Add bot to group or channel", color = ThemeText) },
                text = {
                    if (botTargets.isEmpty()) Text("Tiada group atau channel tersedia dalam senarai chat.", color = MutedText)
                    else LazyColumn(Modifier.heightIn(max = 360.dp)) {
                        items(botTargets, key = { it.id }) { target ->
                            Row(Modifier.fillMaxWidth().clickable {
                                val botId = activeChatId
                                showBotAddGroupDialog = false
                                if (botId != null) TdLibEngine.addBotToGroup(botId, target.id) { _, message ->
                                    android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_LONG).show()
                                }
                            }.padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Groups, contentDescription = null, tint = AccentColor)
                                Text(target.title, color = ThemeText, modifier = Modifier.padding(start = 12.dp))
                            }
                        }
                    }
                },
                confirmButton = { TextButton(onClick = { showBotAddGroupDialog = false }) { Text("Tutup", color = AccentColor) } },
                containerColor = PanelColor
            )
        }
        if (showGroupMemberSearch && currentChat != null) {
            val matchingMembers = groupInfo?.takeIf { it.chatId == currentChat.id }?.members.orEmpty().filter { it.name.contains(groupMemberSearchQuery, true) || it.username.contains(groupMemberSearchQuery, true) }
            AlertDialog(onDismissRequest = { showGroupMemberSearch = false }, title = { Text("Search member", color = ThemeText) }, text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = groupMemberSearchQuery, onValueChange = { groupMemberSearchQuery = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, placeholder = { Text("Nama ahli...", color = MutedText) }, leadingIcon = { Icon(Icons.Default.Search, null, tint = MutedText) })
                    LazyColumn(Modifier.heightIn(max = 320.dp)) { items(matchingMembers, key = { it.userId }) { member ->
                        Row(Modifier.fillMaxWidth().padding(vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Default.Person, null, tint = AccentColor); Text(member.name, color = ThemeText, modifier = Modifier.padding(start = 10.dp)) }
                    }; if (matchingMembers.isEmpty()) item { Text("Tiada ahli ditemui. Pastikan senarai ahli sudah dimuatkan.", color = MutedText, fontSize = 12.sp, modifier = Modifier.padding(12.dp)) } }
                }
            }, confirmButton = { TextButton(onClick = { showGroupMemberSearch = false }) { Text("Tutup", color = AccentColor) } }, containerColor = PanelColor)
        }
        if (showBoostDialog && currentChat != null) {
            val now = (System.currentTimeMillis() / 1000L).toInt()
            val usableBoostSlots = boostSlots.filter { it.cooldownUntilDate <= now && it.currentlyBoostedChatId != currentChat.id }
            AlertDialog(
                onDismissRequest = { if (!boostSubmitting) showBoostDialog = false },
                title = { Text(if (currentChat.isChannel) "Boost Channel" else "Boost Group", color = ThemeText) },
                text = {
                    Column(Modifier.fillMaxWidth().heightIn(max = 360.dp).verticalScroll(rememberScrollState())) {
                        Text("Pilih slot Telegram Premium yang ingin digunakan untuk boost chat ini.", color = MutedText, fontSize = 13.sp)
                        Spacer(Modifier.height(10.dp))
                        if (boostLoading) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) { CircularProgressIndicator(color = AccentColor) }
                        } else if (boostError.isNotBlank()) {
                            Text(boostError, color = Color(0xFFFF7777), fontSize = 13.sp)
                        } else if (usableBoostSlots.isEmpty()) {
                            Text(
                                if (boostSlots.isEmpty()) "Akaun ini belum mempunyai slot Boost yang tersedia. Boost memerlukan Telegram Premium."
                                else "Tiada slot Boost yang boleh digunakan sekarang. Slot yang sedang digunakan mungkin masih dalam tempoh cooldown.",
                                color = MutedText,
                                fontSize = 13.sp
                            )
                        } else {
                            Text("Slot tersedia: ${usableBoostSlots.size}", color = AccentColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            usableBoostSlots.forEach { slot ->
                                Row(
                                    Modifier.fillMaxWidth().clickable {
                                        selectedBoostSlotIds = if (slot.slotId in selectedBoostSlotIds) selectedBoostSlotIds - slot.slotId else selectedBoostSlotIds + slot.slotId
                                    }.padding(vertical = 7.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Checkbox(
                                        checked = slot.slotId in selectedBoostSlotIds,
                                        onCheckedChange = { checked -> selectedBoostSlotIds = if (checked) selectedBoostSlotIds + slot.slotId else selectedBoostSlotIds - slot.slotId },
                                        colors = CheckboxDefaults.colors(checkedColor = AccentColor)
                                    )
                                    Column(Modifier.weight(1f)) {
                                        Text("Slot Boost #${slot.slotId}", color = ThemeText, fontSize = 14.sp)
                                        Text(if (slot.currentlyBoostedChatId == 0L) "Belum digunakan" else "Boleh dipindahkan daripada chat lain", color = MutedText, fontSize = 11.sp)
                                    }
                                }
                            }
                        }
                    }
                },
                confirmButton = {
                    TextButton(
                        enabled = !boostLoading && !boostSubmitting && usableBoostSlots.isNotEmpty() && selectedBoostSlotIds.isNotEmpty(),
                        onClick = {
                            boostSubmitting = true
                            TdLibEngine.boostChatWithSlots(currentChat.id, selectedBoostSlotIds.toIntArray()) { success, message ->
                                boostSubmitting = false
                                boostError = if (success) "" else message
                                if (success) {
                                    showBoostDialog = false
                                    android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_LONG).show()
                                } else {
                                    android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_LONG).show()
                                }
                            }
                        }
                    ) { Text(if (boostSubmitting) "Menghantar..." else "Boost", color = AccentColor) }
                },
                dismissButton = { TextButton(enabled = !boostSubmitting, onClick = { showBoostDialog = false }) { Text("Batal", color = MutedText) } },
                containerColor = PanelColor
            )
        }
        if (showLeaveGroupConfirm && currentChat != null) {
            AlertDialog(onDismissRequest = { showLeaveGroupConfirm = false }, title = { Text("Leave group?", color = ThemeText) }, text = { Text("Anda pasti mahu keluar daripada ${currentChat.title}?", color = MutedText) },
                confirmButton = { TextButton(onClick = { showLeaveGroupConfirm = false; showChatMediaGallery = false; TdLibEngine.leaveGroup(currentChat.id) { success, message -> android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_LONG).show(); if (success) onBack() } }) { Text("Leave group", color = Color(0xFFFF7777)) } },
                dismissButton = { TextButton(onClick = { showLeaveGroupConfirm = false }) { Text("Cancel", color = AccentColor) } }, containerColor = PanelColor)
        }
        if (inviteLinkToRevoke != null && currentChat != null) {
            val targetLink = inviteLinkToRevoke!!
            AlertDialog(
                onDismissRequest = { if (!revokeInviteBusy) inviteLinkToRevoke = null },
                title = { Text("Batalkan pautan jemputan?", color = ThemeText) },
                text = { Text("Pautan ini tidak lagi boleh digunakan untuk menyertai group. Tindakan ini tidak boleh diundur.", color = Color(0xFFE3EAF4)) },
                confirmButton = {
                    TextButton(enabled = !revokeInviteBusy, onClick = {
                        revokeInviteBusy = true
                        TdLibEngine.revokeGroupInviteLink(currentChat.id, targetLink.inviteLink) { success, message ->
                            revokeInviteBusy = false
                            revokeInviteMessage = message
                            if (success) inviteLinkToRevoke = null
                        }
                    }) { Text(if (revokeInviteBusy) "Membatalkan..." else "Ya, batalkan", color = Color(0xFFFF8A80)) }
                },
                dismissButton = { TextButton(enabled = !revokeInviteBusy, onClick = { inviteLinkToRevoke = null }) { Text("Kembali", color = MutedText) } },
                containerColor = PanelColor
            )
        }
        if (adminMemberTarget != null && currentChat != null) {
            val target = adminMemberTarget!!
            val promote = !target.isAdmin
            AlertDialog(
                onDismissRequest = { if (!adminActionBusy) adminMemberTarget = null },
                title = { Text(if (promote) "Jadikan Admin?" else "Tarik Hak Admin?", color = ThemeText) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(if (promote) "Jadikan " + target.name + " sebagai admin? Admin baharu hanya diberi hak menjemput ahli." else "Tarik hak admin " + target.name + " dan jadikan ahli biasa?", color = Color(0xFFE3EAF4))
                        if (adminActionMessage.isNotBlank()) Text(adminActionMessage, color = if (adminActionMessage.contains("berjaya", true)) Color(0xFF75D69A) else Color(0xFFFF8A80), fontSize = 12.sp)
                    }
                },
                confirmButton = {
                    TextButton(enabled = !adminActionBusy, onClick = {
                        adminActionBusy = true
                        TdLibEngine.setGroupMemberAdmin(currentChat.id, target.userId, promote) { success, message ->
                            adminActionBusy = false
                            adminActionMessage = message
                            if (success) {
                                adminMemberTarget = null
                                TdLibEngine.loadGroupInfo(currentChat.id)
                            }
                        }
                    }) { Text(if (adminActionBusy) "Mengemaskini..." else "Ya, teruskan", color = AccentColor) }
                },
                dismissButton = { TextButton(enabled = !adminActionBusy, onClick = { adminMemberTarget = null }) { Text(localizedText(appLanguage, "Batal", "Cancel"), color = MutedText) } },
                containerColor = PanelColor
            )
        }
        if (memberToRemove != null && currentChat != null) {
            AlertDialog(
                onDismissRequest = { if (!removeMemberBusy) memberToRemove = null },
                title = { Text("Buang ahli group?", color = ThemeText) },
                text = { Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Anda pasti mahu mengeluarkan " + (memberToRemove?.name ?: "ahli ini") + " daripada group?", color = Color(0xFFE3EAF4))
                    if (removeMemberMessage.isNotBlank()) Text(removeMemberMessage, color = if (removeMemberMessage.startsWith("Ahli berjaya")) Color(0xFF75D69A) else Color(0xFFFF8A80), fontSize = 12.sp)
                } },
                confirmButton = { TextButton(enabled = !removeMemberBusy, onClick = {
                    val target = memberToRemove ?: return@TextButton
                    removeMemberBusy = true
                    TdLibEngine.removeGroupMember(currentChat.id, target.userId) { success, message ->
                        removeMemberBusy = false
                        removeMemberMessage = message
                        if (success) { memberToRemove = null; TdLibEngine.loadGroupInfo(currentChat.id) }
                    }
                }) { Text(if (removeMemberBusy) "Membuang..." else "Ya, buang", color = Color(0xFFFF8A80)) } },
                dismissButton = { TextButton(enabled = !removeMemberBusy, onClick = { memberToRemove = null }) { Text("Batal", color = MutedText) } },
                containerColor = PanelColor
            )
        }
        if (showAddMembers && currentChat != null) {
            val addableContacts = availableContacts.filter { member ->
                groupInfo?.members?.none { it.userId == member.userId } != false
            }.filter { contact ->
                addMembersQuery.isBlank() ||
                    contact.name.contains(addMembersQuery, ignoreCase = true) ||
                    contact.username.contains(addMembersQuery, ignoreCase = true)
            }
            AlertDialog(
                onDismissRequest = { if (!addMembersBusy) showAddMembers = false },
                title = { Text("Tambah Ahli Group", color = ThemeText) },
                text = {
                    Column(Modifier.heightIn(max = 420.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Pilih kenalan untuk ditambah ke group.", color = MutedText, fontSize = 12.sp)
                        OutlinedTextField(
                            value = addMembersQuery,
                            onValueChange = { addMembersQuery = it },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            placeholder = { Text("Cari nama atau username...", color = MutedText) },
                            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = MutedText) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                cursorColor = AccentColor,
                                focusedBorderColor = AccentColor,
                                unfocusedBorderColor = ThemeOutline,
                                focusedContainerColor = ThemePanelAlt,
                                unfocusedContainerColor = ThemePanelAlt
                            )
                        )
                        if (contactsLoading && availableContacts.isEmpty()) {
                            Box(Modifier.fillMaxWidth().height(100.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = AccentColor) }
                        } else if (availableContacts.isEmpty()) {
                            Text("Tiada kenalan tersedia. Tambah kenalan dahulu.", color = MutedText)
                        } else if (addableContacts.isEmpty()) {
                            Text("Tiada kenalan sepadan.", color = MutedText, modifier = Modifier.padding(vertical = 12.dp))
                        } else {
                            LazyColumn(Modifier.weight(1f, fill = false)) {
                                items(addableContacts, key = { it.userId }) { contact ->
                                    val addMemberAnimationDuration = when (AnimationMode) {
                                        "off" -> 0
                                        "subtle" -> 110
                                        "dynamic" -> 240
                                        else -> 170
                                    }
                                    val isMemberSelected = selectedMemberIds.contains(contact.userId)
                                    val memberSelectionScale by androidx.compose.animation.core.animateFloatAsState(
                                        targetValue = if (isMemberSelected) 1.12f else 1f,
                                        animationSpec = tween(if (AnimationMode == "off") 0 else addMemberAnimationDuration),
                                        label = "memberSelectionScale"
                                    )
                                    AnimatedVisibility(
                                        visible = true,
                                        enter = fadeIn(tween(addMemberAnimationDuration)) +
                                            slideInVertically(tween(addMemberAnimationDuration)) { it / 5 } +
                                            expandVertically(tween(addMemberAnimationDuration)),
                                        exit = fadeOut(tween(addMemberAnimationDuration)) +
                                            shrinkVertically(tween(addMemberAnimationDuration))
                                    ) {
                                        Row(
                                            Modifier.fillMaxWidth()
                                                .animateItemPlacement(animationSpec = tween(addMemberAnimationDuration))
                                                .animateContentSize(animationSpec = tween(addMemberAnimationDuration))
                                                .clickable {
                                                    if (selectedMemberIds.contains(contact.userId)) selectedMemberIds.remove(contact.userId)
                                                    else selectedMemberIds.add(contact.userId)
                                                }.padding(vertical = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Checkbox(
                                                checked = isMemberSelected,
                                                onCheckedChange = { checked ->
                                                    if (checked) selectedMemberIds.add(contact.userId) else selectedMemberIds.remove(contact.userId)
                                                },
                                                modifier = Modifier.graphicsLayer { scaleX = memberSelectionScale; scaleY = memberSelectionScale },
                                                colors = CheckboxDefaults.colors(checkedColor = AccentColor)
                                            )
                                            Text(contact.name, color = ThemeText, modifier = Modifier.weight(1f))
                                        }
                                    }
                                }
                            }
                        }
                        AnimatedContent(
                            targetState = selectedMemberIds.size,
                            transitionSpec = {
                                (fadeIn(tween(140)) + slideInVertically(tween(140)) { it / 2 })
                                    .togetherWith(fadeOut(tween(100)) + slideOutVertically(tween(100)) { -it / 2 })
                            },
                            label = "selectedMemberCount"
                        ) { count ->
                            Text("$count dipilih", color = AccentColor, fontSize = 11.sp)
                        }
                        if (addMembersMessage.isNotBlank()) Text(addMembersMessage, color = if (addMembersMessage.startsWith("Ahli berjaya")) Color(0xFF75D69A) else Color(0xFFFF8A80), fontSize = 12.sp)
                    }
                },
                confirmButton = {
                    TextButton(enabled = !addMembersBusy && selectedMemberIds.isNotEmpty(), onClick = {
                        addMembersBusy = true
                        TdLibEngine.addGroupMembers(currentChat.id, selectedMemberIds.toLongArray()) { success, message ->
                            addMembersBusy = false
                            addMembersMessage = message
                            if (success) {
                                showAddMembers = false
                                TdLibEngine.loadGroupInfo(currentChat.id)
                            }
                        }
                    }) { Text(if (addMembersBusy) "Menambah..." else "Tambah", color = AccentColor) }
                },
                dismissButton = { TextButton(enabled = !addMembersBusy, onClick = { showAddMembers = false }) { Text("Batal", color = MutedText) } },
                containerColor = PanelColor
            )
        }
        if (showMessageSearch) {
            OutlinedTextField(
                value = messageSearchQuery,
                onValueChange = { value ->
                    messageSearchQuery = value
                    TdLibEngine.searchMessages(value)
                },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 4.dp),
                singleLine = true,
                placeholder = { Text("Cari dalam perbualan...", color = MutedText) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = MutedText) },
                trailingIcon = {
                    if (messageSearchQuery.isNotEmpty()) AnimatedPressIconButton(onClick = {
                        messageSearchQuery = ""
                        TdLibEngine.searchMessages("")
                    }) { Icon(Icons.Default.Close, contentDescription = "Kosongkan", tint = MutedText) }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = AccentColor,
                    focusedBorderColor = AccentColor,
                    unfocusedBorderColor = ThemeOutline,
                    focusedContainerColor = ThemePanelAlt,
                    unfocusedContainerColor = ThemePanelAlt
                )
            )
        }
        if (showMessageSearch) {
            Row(
                Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 12.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                listOf(
                    "all" to "Semua",
                    "photo_video" to "Foto & video",
                    "document" to "Fail",
                    "audio" to "Audio",
                    "voice" to "Suara",
                    "video_note" to "Video bulat",
                    "animation" to "GIF"
                ).forEach { (key, label) ->
                    FilterChip(
                        selected = messageSearchMediaFilter == key,
                        onClick = {
                            messageSearchMediaFilter = key
                            TdLibEngine.searchMessages(messageSearchQuery, when (key) {
                                "photo_video" -> TdApi.SearchMessagesFilterPhotoAndVideo()
                                "document" -> TdApi.SearchMessagesFilterDocument()
                                "audio" -> TdApi.SearchMessagesFilterAudio()
                                "voice" -> TdApi.SearchMessagesFilterVoiceNote()
                                "video_note" -> TdApi.SearchMessagesFilterVideoNote()
                                "animation" -> TdApi.SearchMessagesFilterAnimation()
                                else -> null
                            })
                        },
                        label = { Text(label, maxLines = 1) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = AccentColor,
                            selectedLabelColor = Color.White,
                            labelColor = MutedText
                        )
                    )
                }
            }
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 2.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val dateFormat = remember { SimpleDateFormat("dd MMM yyyy", Locale.getDefault()) }
                TextButton(onClick = {
                    val initial = java.util.Calendar.getInstance().apply {
                        searchDateFrom?.let { timeInMillis = it * 1000L }
                    }
                    android.app.DatePickerDialog(
                        context,
                        { _, year, month, day ->
                            val selected = java.util.Calendar.getInstance().apply {
                                set(year, month, day, 0, 0, 0)
                                set(java.util.Calendar.MILLISECOND, 0)
                            }.timeInMillis / 1000L
                            searchDateFrom = selected
                        },
                        initial.get(java.util.Calendar.YEAR),
                        initial.get(java.util.Calendar.MONTH),
                        initial.get(java.util.Calendar.DAY_OF_MONTH)
                    ).show()
                }) {
                    Text(searchDateFrom?.let { "Dari: ${dateFormat.format(Date(it * 1000L))}" } ?: "Tarikh mula", color = AccentColor, fontSize = 12.sp)
                }
                TextButton(onClick = {
                    val initial = java.util.Calendar.getInstance().apply {
                        searchDateTo?.let { timeInMillis = it * 1000L }
                    }
                    android.app.DatePickerDialog(
                        context,
                        { _, year, month, day ->
                            val selected = java.util.Calendar.getInstance().apply {
                                set(year, month, day, 23, 59, 59)
                                set(java.util.Calendar.MILLISECOND, 999)
                            }.timeInMillis / 1000L
                            searchDateTo = selected
                        },
                        initial.get(java.util.Calendar.YEAR),
                        initial.get(java.util.Calendar.MONTH),
                        initial.get(java.util.Calendar.DAY_OF_MONTH)
                    ).show()
                }) {
                    Text(searchDateTo?.let { "Hingga: ${dateFormat.format(Date(it * 1000L))}" } ?: "Tarikh akhir", color = AccentColor, fontSize = 12.sp)
                }
                if (searchDateFrom != null || searchDateTo != null) {
                    TextButton(onClick = { searchDateFrom = null; searchDateTo = null }) {
                        Text("Reset", color = MutedText, fontSize = 12.sp)
                    }
                }
            }
        }
        val filteredSearchResults = searchResults.filter { result ->
            (searchDateFrom == null || result.date.toLong() >= searchDateFrom!!) &&
                (searchDateTo == null || result.date.toLong() <= searchDateTo!!)
        }
        val pinnedMessage = messages.firstOrNull { it.id == pinnedMessageId }
        if (pinnedMessageId != null && pinnedMessage != null) {
            Row(
                Modifier.fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 6.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(ThemePanelAlt)
                    .clickable {
                        showPinnedMessages = true
                        activeChatId?.let { TdLibEngine.loadPinnedMessages(it) }
                    }
                    .padding(horizontal = 12.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("📌", fontSize = 18.sp)
                Column(Modifier.weight(1f).padding(start = 10.dp)) {
                    Text("Mesej dipinkan", color = Color(0xFFFFD166), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(
                        pinnedMessage.text.ifBlank { "Mesej" }.replace("\n", " "),
                        color = ThemeText,
                        fontSize = 12.sp,
                        maxLines = 1
                    )
                }
                Icon(Icons.Default.ArrowBack, contentDescription = "Pergi ke mesej dipinkan", tint = AccentColor, modifier = Modifier.size(16.dp))
            }
        }
        if (showPinnedMessages) {
            AlertDialog(
                onDismissRequest = { showPinnedMessages = false },
                title = { Text("Mesej dipinkan", color = ThemeText, fontWeight = FontWeight.Bold) },
                text = {
                    Column(Modifier.fillMaxWidth().heightIn(max = 420.dp)) {
                        when {
                            pinnedMessagesLoading -> Box(Modifier.fillMaxWidth().height(100.dp), contentAlignment = Alignment.Center) {
                                CircularProgressIndicator(color = AccentColor)
                            }
                            pinnedMessages.isEmpty() -> Text("Tiada mesej dipinkan.", color = MutedText)
                            else -> LazyColumn(
                                Modifier.fillMaxWidth().heightIn(max = 420.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                items(pinnedMessages, key = { it.id }) { pinned ->
                                    val pinnedAnimationDuration = when (AnimationMode) {
                                        "off" -> 0
                                        "subtle" -> 110
                                        "dynamic" -> 240
                                        else -> 170
                                    }
                                    androidx.compose.animation.AnimatedVisibility(
                                        visible = true,
                                        enter = androidx.compose.animation.fadeIn(tween(pinnedAnimationDuration)) +
                                            androidx.compose.animation.slideInVertically(tween(pinnedAnimationDuration)) { it / 5 } +
                                            androidx.compose.animation.expandVertically(tween(pinnedAnimationDuration)),
                                        exit = androidx.compose.animation.fadeOut(tween(pinnedAnimationDuration)) +
                                            androidx.compose.animation.shrinkVertically(tween(pinnedAnimationDuration))
                                    ) {
                                        Column(
                                            Modifier.fillMaxWidth()
                                                .animateItemPlacement(animationSpec = tween(pinnedAnimationDuration))
                                                .animateContentSize(animationSpec = tween(pinnedAnimationDuration))
                                                .clip(RoundedCornerShape(9.dp))
                                                .background(ThemePanelAlt)
                                                .clickable {
                                                    showPinnedMessages = false
                                                    if (showMessageSearch) {
                                                        showMessageSearch = false
                                                        messageSearchQuery = ""
                                                        TdLibEngine.searchMessages("")
                                                    }
                                                    pendingPinnedScroll = pinned.id
                                                }
                                                .padding(10.dp)
                                        ) {
                                            Text(
                                                pinned.text.ifBlank { "Mesej" }.replace("\n", " "),
                                                color = ThemeText,
                                                maxLines = 3,
                                                fontSize = 13.sp
                                            )
                                            Text(
                                                SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(Date(pinned.date * 1000L)),
                                                color = MutedText,
                                                fontSize = 10.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = { showPinnedMessages = false }) {
                        Text(localizedText(appLanguage, "Tutup", "Close"), color = AccentColor)
                    }
                },
                containerColor = ThemePanelAlt
            )
        }
        Divider(color = PanelColor)
        if (showMessageSearch && (messageSearchQuery.isNotBlank() || messageSearchMediaFilter != "all" || searchDateFrom != null || searchDateTo != null)) {
            when {
                searchLoading -> Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = AccentColor)
                }
                filteredSearchResults.isEmpty() -> Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                    Text("Tiada mesej ditemui.", color = MutedText, fontSize = 13.sp)
                }
                else -> LazyColumn(Modifier.fillMaxWidth().weight(1f).padding(horizontal = 12.dp)) {
                    items(filteredSearchResults, key = { it.id }) { result ->
                        Column(
                            Modifier.animateContentSize(animationSpec = tween(when (AnimationMode) { "off" -> 0; "subtle" -> 120; "dynamic" -> 280; else -> 200 }))
                                .fillMaxWidth().padding(vertical = 5.dp)
                                .clip(RoundedCornerShape(12.dp)).background(PanelColor)
                                .clickable {
                                    val isPhotoOrVideo = result.mediaType == "photo" || result.mediaType == "video"
                                    val isDirectFile = result.mediaType == "document" || result.mediaType == "audio"
                                    if (isPhotoOrVideo) {
                                        val path = result.mediaPath
                                        if (path.isNullOrBlank()) {
                                            TdLibEngine.downloadMedia(result.id)
                                            android.widget.Toast.makeText(
                                                context,
                                                if (result.mediaType == "photo") "Memuat turun foto..." else "Memuat turun video...",
                                                android.widget.Toast.LENGTH_SHORT
                                            ).show()
                                        } else if (java.io.File(path).exists()) {
                                            expandedMedia = listOf(result)
                                            expandedMediaIndex = 0
                                        } else {
                                            TdLibEngine.downloadMedia(result.id)
                                        }
                                    } else if (isDirectFile) {
                                        val path = result.mediaPath
                                        if (path.isNullOrBlank()) {
                                            TdLibEngine.downloadMedia(result.id)
                                        } else {
                                            try {
                                                val file = java.io.File(path)
                                                val uri = androidx.core.content.FileProvider.getUriForFile(
                                                    context, "${context.packageName}.fileprovider", file
                                                )
                                                val mime = android.webkit.MimeTypeMap.getSingleton()
                                                    .getMimeTypeFromExtension(file.extension.lowercase(Locale.ROOT)) ?: "*/*"
                                                val intent = Intent(Intent.ACTION_VIEW).setDataAndType(uri, mime)
                                                    .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                                context.startActivity(intent)
                                            } catch (_: Exception) {
                                                android.widget.Toast.makeText(context, "Tiada aplikasi yang boleh membuka fail ini.", android.widget.Toast.LENGTH_SHORT).show()
                                            }
                                        }
                                    } else {
                                        showMessageSearch = false
                                        val visibleMessages = messages.filter { candidate ->
                                            candidate.mediaAlbumId == 0L ||
                                                messages.firstOrNull { it.mediaAlbumId == candidate.mediaAlbumId }?.id == candidate.id
                                        }
                                        val index = visibleMessages.indexOfFirst { it.id == result.id }
                                        if (index >= 0 && visibleMessages.isNotEmpty()) {
                                            kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.Main).launch {
                                                val safeIndex = index.coerceIn(0, visibleMessages.lastIndex)
                                                listState.animateScrollToItem(safeIndex)
                                            }
                                        }
                                    }
                                }.padding(12.dp)
                        ) {
                            if (result.mediaType == "photo" || result.mediaType == "video") {
                                val mediaPath = result.mediaPath
                                Row(
                                    Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                                        .background(ThemePanelAlt).padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Box(
                                        Modifier.size(58.dp).clip(RoundedCornerShape(8.dp))
                                            .background(AccentColor.copy(alpha = 0.16f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (result.mediaType == "photo" && !mediaPath.isNullOrBlank()) {
                                            val previewBitmap by produceState<android.graphics.Bitmap?>(initialValue = null, mediaPath) {
                                                value = withContext(Dispatchers.IO) { BitmapFactory.decodeFile(mediaPath) }
                                            }
                                            if (previewBitmap != null) {
                                                Image(
                                                    bitmap = previewBitmap!!.asImageBitmap(),
                                                    contentDescription = "Pratonton foto",
                                                    modifier = Modifier.fillMaxSize(),
                                                    contentScale = ContentScale.Crop
                                                )
                                            } else Icon(Icons.Default.InsertDriveFile, null, tint = AccentColor)
                                        } else {
                                            Text(if (result.mediaType == "video") "▶" else "▧", color = AccentColor, fontSize = 24.sp)
                                        }
                                    }
                                    Column(Modifier.weight(1f)) {
                                        Text(if (result.mediaType == "photo") "Foto" else "Video", color = ThemeText, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                                        Text(
                                            when {
                                                mediaPath.isNullOrBlank() -> "Tekan untuk muat turun"
                                                java.io.File(mediaPath).exists() -> "Tekan untuk buka media"
                                                else -> "Media belum tersedia"
                                            },
                                            color = MutedText, fontSize = 11.sp
                                        )
                                    }
                                    Text(if (mediaPath.isNullOrBlank()) "↓" else "Buka", color = AccentColor, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                            if (result.mediaType == "document" || result.mediaType == "audio") {
                                val fileName = result.mediaFileName?.takeIf { it.isNotBlank() }
                                    ?: result.text.takeIf { it.isNotBlank() } ?: "Fail Telegram"
                                val extension = fileName.substringAfterLast(".", "").uppercase(Locale.ROOT)
                                Row(
                                    Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                                        .background(ThemePanelAlt).padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Box(Modifier.size(42.dp).clip(RoundedCornerShape(9.dp)).background(AccentColor.copy(alpha = 0.16f)), contentAlignment = Alignment.Center) {
                                        Icon(Icons.Default.InsertDriveFile, contentDescription = "Fail", tint = AccentColor)
                                    }
                                    Column(Modifier.weight(1f)) {
                                        Text(fileName, color = ThemeText, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 2)
                                        Text(if (result.mediaPath.isNullOrBlank()) "Tekan untuk muat turun dan buka" else "Fail sedia dibuka", color = MutedText, fontSize = 11.sp)
                                    }
                                    Text(if (result.mediaPath.isNullOrBlank()) "↓" else "Buka", color = AccentColor, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                            val highlightedText = buildAnnotatedString {
                                val query = messageSearchQuery.trim()
                                if (query.isEmpty()) {
                                    append(result.text)
                                } else {
                                    var startIndex = 0
                                    while (startIndex < result.text.length) {
                                        val matchIndex = result.text.indexOf(query, startIndex, ignoreCase = true)
                                        if (matchIndex < 0) {
                                            append(result.text.substring(startIndex))
                                            break
                                        }
                                        append(result.text.substring(startIndex, matchIndex))
                                        withStyle(
                                            SpanStyle(
                                                color = ThemePanelAlt,
                                                background = Color(0xFFFFD54F),
                                                fontWeight = FontWeight.Bold
                                            )
                                        ) {
                                            append(result.text.substring(matchIndex, matchIndex + query.length))
                                        }
                                        startIndex = matchIndex + query.length
                                    }
                                }
                            }
                            Text(highlightedText, color = ThemeText, maxLines = 3)
                            Text(if (result.outgoing) "Anda" else "Mesej diterima", color = MutedText, fontSize = 11.sp)
                        }
                    }
                }
            }
        } else if (loading && messages.isEmpty()) {
            Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = AccentColor)
            }
        } else if (messages.isEmpty() || (currentChat?.isPrivate == true && messages.none { !it.isServiceMessage })) {
            Box(
                Modifier.fillMaxWidth().weight(1f),
                contentAlignment = Alignment.Center
            ) {
                if (currentChat?.isPrivate == true) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)
                    ) {
                        Text(
                            localizedText(appLanguage, "Belum ada mesej di sini", "No messages here yet"),
                            color = ThemeText,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            localizedText(appLanguage, "Hantar mesej atau pilih ucapan di bawah.", "Send a message or tap a greeting below."),
                            color = MutedText,
                            fontSize = 13.sp,
                            textAlign = TextAlign.Center
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            listOf(
                                localizedText(appLanguage, "Hai 👋", "Hi 👋"),
                                localizedText(appLanguage, "Apa khabar?", "How are you?"),
                                localizedText(appLanguage, "Salam!", "Hello!")
                            ).forEach { greeting ->
                                Surface(
                                    onClick = { TdLibEngine.sendText(greeting) },
                                    shape = RoundedCornerShape(18.dp),
                                    color = ThemePanelAlt,
                                    border = BorderStroke(1.dp, ThemeOutline)
                                ) {
                                    Text(
                                        greeting,
                                        color = AccentColor,
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                    )
                                }
                            }
                        }
                    }
                } else {
                    Text(
                        localizedText(appLanguage, "Belum ada mesej. Mulakan perbualan di bawah.", "No messages yet. Start the conversation below."),
                        color = MutedText,
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            Box(Modifier.fillMaxWidth().weight(1f)) {
                if (wallpaperBitmap != null) {
                    Image(
                        bitmap = wallpaperBitmap!!.asImageBitmap(),
                        contentDescription = "Latar belakang chat",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp)
                        .clickable(enabled = showAttachmentMenu) { showAttachmentMenu = false },
                    state = listState,
                    verticalArrangement = Arrangement.spacedBy(0.dp, Alignment.Bottom),
                    contentPadding = PaddingValues(vertical = if (chatSpacing == 4.dp) 8.dp else 12.dp)
                ) {
                    items(
                        messages.filter { candidate ->
                            candidate.mediaAlbumId == 0L ||
                                messages.firstOrNull { it.mediaAlbumId == candidate.mediaAlbumId }?.id == candidate.id
                        },
                        key = { it.id }
                    ) { message ->
                        val albumMessages = remember(messages, message.mediaAlbumId) {
                            if (message.mediaAlbumId == 0L) listOf(message)
                            else messages.filter { it.mediaAlbumId == message.mediaAlbumId }
                                .filter { it.mediaType == "photo" || it.mediaType == "video" }
                        }
                        val isMessageSelected = selectedMessageIds.contains(message.id)
                        val itemAnimationDuration = when (AnimationMode) {
                            "off" -> 0
                            "subtle" -> 120
                            "dynamic" -> 280
                            else -> 200
                        }
                        val messageSelectionColor by androidx.compose.animation.animateColorAsState(
                            targetValue = if (isMessageSelected) AccentColor.copy(alpha = 0.22f)
                                else Color.Transparent,
                            animationSpec = tween(itemAnimationDuration),
                            label = "messageSelectionColor"
                        )
                        val messageSelectionScale by androidx.compose.animation.core.animateFloatAsState(
                            targetValue = if (isMessageSelected && AnimationMode != "off") 0.985f else 1f,
                            animationSpec = tween(itemAnimationDuration),
                            label = "messageSelectionScale"
                        )
                        androidx.compose.animation.AnimatedVisibility(
                            modifier = Modifier.animateItemPlacement(animationSpec = tween(itemAnimationDuration)),
                            visible = !pendingMessageRemovalIds.contains(message.id),
                            enter = androidx.compose.animation.fadeIn(animationSpec = tween(itemAnimationDuration)) +
                                androidx.compose.animation.slideInVertically(
                                    initialOffsetY = { if (AnimationMode == "dynamic") it / 5 else it / 10 },
                                    animationSpec = tween(itemAnimationDuration)
                                ),
                            exit = androidx.compose.animation.fadeOut(animationSpec = tween(itemAnimationDuration)) +
                                androidx.compose.animation.slideOutVertically(
                                    targetOffsetY = { if (AnimationMode == "dynamic") -it / 6 else -it / 10 },
                                    animationSpec = tween(itemAnimationDuration)
                                ) +
                                androidx.compose.animation.shrinkVertically(animationSpec = tween(itemAnimationDuration))
                        ) {
                    val isFramelessStickerOrEmoji = message.mediaType == "sticker" || (message.isText && isEmojiOnlyMessageText(message.text))
                    val chatBubbleShape = messageBubbleShape(chatBubbleStyle, message.outgoing)
                    val isFramelessSystemMessage = message.isServiceMessage
                    Row(
                        Modifier.fillMaxWidth()
                            .padding(vertical = if (isFramelessSystemMessage) 0.dp else chatSpacing / 2)
                            .clickable {
                            if (selectedMessageIds.isNotEmpty()) {
                                if (selectedMessageIds.contains(message.id)) selectedMessageIds.remove(message.id) else selectedMessageIds.add(message.id)
                            } else {
                                openMessageActions(message)
                            }
                        },
                        horizontalArrangement = if (message.isServiceMessage) Arrangement.Center else if (message.outgoing) Arrangement.End else Arrangement.Start
                    ) {
                        Column(
                            Modifier.widthIn(max = 320.dp)
                                .graphicsLayer {
                                    scaleX = messageSelectionScale
                                    scaleY = messageSelectionScale
                                }
                                 .then(if (isFramelessStickerOrEmoji || isFramelessSystemMessage) Modifier else Modifier.clip(chatBubbleShape))
                                .then(if (isFramelessStickerOrEmoji || isFramelessSystemMessage) Modifier else Modifier.border(1.dp, ThemeOutline.copy(alpha = 0.35f), chatBubbleShape))
                                .combinedClickable(
                                    onClick = {
                                        if (selectedMessageIds.isNotEmpty()) {
                                            if (selectedMessageIds.contains(message.id)) selectedMessageIds.remove(message.id) else selectedMessageIds.add(message.id)
                                        } else if (message.isText) {
                                            openMessageActions(message)
                                        }
                                    },
                                    onLongClick = {
                                        if (selectedMessageIds.contains(message.id)) selectedMessageIds.remove(message.id) else selectedMessageIds.add(message.id)
                                    }
                                )
                                .background(
                                    when {
                                        isMessageSelected -> messageSelectionColor
                                        isFramelessStickerOrEmoji || isFramelessSystemMessage -> Color.Transparent
                                        message.outgoing -> outgoingBubbleColor
                                        else -> incomingBubbleColor
                                    }
                                )
                                .padding(
                                    horizontal = if (isFramelessStickerOrEmoji || isFramelessSystemMessage) 0.dp else if (message.mediaType == "voice") 6.dp else 7.dp,
                                    vertical = if (isFramelessStickerOrEmoji || isFramelessSystemMessage) 0.dp else if (message.mediaType == "voice") 2.dp else chatBubbleVerticalPadding
                                )
                        ) {
                            if (message.isServiceMessage) {
                                Text(
                                    message.text,
                                    color = MutedText,
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp)
                                )
                            } else {
                            if (isMessageSelected) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                    Icon(Icons.Default.CheckCircle, contentDescription = "Dipilih", tint = AccentColor, modifier = Modifier.size(16.dp))
                                    Text("Dipilih", color = AccentColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                            if (message.isPinned) {
                                Text("📌 Mesej dipinkan", color = Color(0xFFFFD166), fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
                            }
                            if (message.replyToMessageId != null) {
                                Text(
                                    "↪ ${message.replyPreview ?: "Mesej"}",
                                    color = AccentColor,
                                    fontSize = 11.sp,
                                    maxLines = 1
                                )
                            }
                            if (albumMessages.size > 1) {
                                MediaAlbumGrid(
                                    media = albumMessages,
                                    expanded = message.mediaAlbumId != 0L && expandedMediaAlbumIds.contains(message.mediaAlbumId),
                                    onExpandClick = {
                                        if (message.mediaAlbumId != 0L && !expandedMediaAlbumIds.contains(message.mediaAlbumId)) {
                                            expandedMediaAlbumIds.add(message.mediaAlbumId)
                                        }
                                    },
                                    onImageClick = { tapped ->
                                        if (tapped.mediaPath.isNullOrBlank()) {
                                            TdLibEngine.downloadMedia(tapped.id)
                                        } else {
                                            expandedMedia = albumMessages
                                            expandedMediaIndex = albumMessages.indexOfFirst { it.id == tapped.id }.coerceAtLeast(0)
                                        }
                                    }
                                )
                            } else if (message.mediaType == "photo" || message.mediaType == "video" || message.mediaType == "voice") {
                                val mediaPath = message.mediaPath
                                val previewPath = mediaPath ?: message.mediaThumbnailPath
                                if (message.mediaType == "photo" && !previewPath.isNullOrBlank()) {
                                    val bitmap by produceState<android.graphics.Bitmap?>(initialValue = null, previewPath) {
                                        value = withContext(Dispatchers.IO) { BitmapFactory.decodeFile(previewPath) }
                                    }
                                    val mediaRevealDuration = when (AnimationMode) {
                                        "off" -> 0
                                        "subtle" -> 160
                                        "dynamic" -> 320
                                        else -> 220
                                    }
                                    val mediaReveal by androidx.compose.animation.core.animateFloatAsState(
                                        targetValue = if (bitmap != null) 1f else 0f,
                                        animationSpec = tween(mediaRevealDuration),
                                        label = "photoReveal"
                                    )
                                    if (bitmap != null) {
                                        Box {
                                            Image(
                                                bitmap = bitmap!!.asImageBitmap(),
                                                contentDescription = "Gambar Telegram",
                                                modifier = Modifier.fillMaxWidth().heightIn(max = 240.dp)
                                                    .graphicsLayer { alpha = mediaReveal; scaleX = 0.96f + (0.04f * mediaReveal); scaleY = 0.96f + (0.04f * mediaReveal) }
                                                    .clip(RoundedCornerShape(10.dp)).clickable {
                                                        if (mediaPath.isNullOrBlank()) TdLibEngine.downloadMedia(message.id)
                                                        else {
                                                            expandedMedia = messages.filter { (it.mediaType == "photo" || it.mediaType == "video") && !it.mediaPath.isNullOrBlank() }
                                                            expandedMediaIndex = expandedMedia.indexOfFirst { it.id == message.id }.coerceAtLeast(0)
                                                        }
                                                    },
                                                contentScale = ContentScale.Crop
                                            )
                                            if (mediaPath.isNullOrBlank()) {
                                                Box(
                                                    Modifier.align(Alignment.BottomEnd).padding(8.dp).size(32.dp)
                                                        .clip(CircleShape).background(Color.Black.copy(alpha = 0.68f))
                                                        .clickable { TdLibEngine.downloadMedia(message.id) },
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Icon(Icons.Default.Download, contentDescription = "Muat turun gambar", tint = Color.White, modifier = Modifier.size(19.dp))
                                                }
                                            }
                                        }
                                    }
                                } else if (message.mediaType == "photo" && mediaPath.isNullOrBlank()) {
                                    Box(
                                        Modifier.fillMaxWidth().height(150.dp).clip(RoundedCornerShape(10.dp))
                                            .background(ThemePanelAlt)
                                            .clickable { TdLibEngine.downloadMedia(message.id) },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Icon(Icons.Default.Download, contentDescription = "Muat turun gambar", tint = AccentColor, modifier = Modifier.size(30.dp))
                                            Text(localizedText(appLanguage, "Muat turun gambar", "Download photo"), color = MutedText, fontSize = 11.sp)
                                        }
                                    }
                                } else if (message.mediaType == "video" && mediaPath.isNullOrBlank()) {
                                    val thumbPath = message.mediaThumbnailPath
                                    Box(
                                        Modifier.fillMaxWidth().height(190.dp).clip(RoundedCornerShape(10.dp))
                                            .background(Color(0xFF101820))
                                            .clickable { TdLibEngine.downloadMedia(message.id) },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (!thumbPath.isNullOrBlank()) {
                                            val videoThumb by produceState<android.graphics.Bitmap?>(initialValue = null, thumbPath) {
                                                value = withContext(Dispatchers.IO) { BitmapFactory.decodeFile(thumbPath) }
                                            }
                                            videoThumb?.let {
                                                Image(bitmap = it.asImageBitmap(), contentDescription = "Thumbnail video",
                                                    modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                                            }
                                        }
                                        Box(Modifier.size(48.dp).clip(CircleShape).background(Color.Black.copy(alpha = 0.58f)),
                                            contentAlignment = Alignment.Center) {
                                            Text("▶", color = Color.White, fontSize = 22.sp)
                                        }
                                        Box(
                                            Modifier.align(Alignment.BottomEnd).padding(8.dp).size(32.dp)
                                                .clip(CircleShape).background(Color.Black.copy(alpha = 0.68f))
                                                .clickable { TdLibEngine.downloadMedia(message.id) },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(Icons.Default.Download, contentDescription = "Muat turun video", tint = Color.White, modifier = Modifier.size(19.dp))
                                        }
                                    }
                                } else if (message.mediaType == "video") {
                                    AnimatedVisibility(
                                        visible = true,
                                        enter = if (AnimationMode == "off") fadeIn(tween(0)) else fadeIn(tween(
                                            when (AnimationMode) { "subtle" -> 160; "dynamic" -> 320; else -> 220 }
                                        ))
                                    ) {
                                        AndroidView(
                                            modifier = Modifier.fillMaxWidth().height(190.dp).clip(RoundedCornerShape(10.dp)).clickable {
                                                expandedMedia = messages.filter { (it.mediaType == "photo" || it.mediaType == "video") && !it.mediaPath.isNullOrBlank() }
                                                expandedMediaIndex = expandedMedia.indexOfFirst { it.id == message.id }.coerceAtLeast(0)
                                            },
                                            factory = { viewContext ->
                                                VideoView(viewContext).apply {
                                                    tag = mediaPath
                                                    setMediaController(MediaController(viewContext))
                                                    setVideoPath(mediaPath)
                                                }
                                            },
                                            update = { videoView ->
                                                if (videoView.tag != mediaPath) {
                                                    videoView.tag = mediaPath
                                                    videoView.setVideoPath(mediaPath)
                                                }
                                            }
                                        )
                                    }
                                } else if (message.mediaType == "voice") {
                                    if (!mediaPath.isNullOrBlank()) VoiceNotePlayer(path = mediaPath, isActive = activeVoicePath == mediaPath, isPlaying = activeVoicePath == mediaPath && activeVoicePlaying, progress = if (activeVoicePath == mediaPath && activeVoiceDuration > 0) activeVoicePosition.toFloat() / activeVoiceDuration else 0f, onPlay = { toggleVoicePlayback(mediaPath) }, onSeek = { fraction -> if (activeVoicePath == mediaPath && activeVoicePrepared) { activeVoicePosition = (fraction * activeVoiceDuration).toInt(); runCatching { activeVoicePlayer.seekTo(activeVoicePosition) } } })
                                    else Icon(Icons.Default.Download, contentDescription = "Muat turun nota suara",
                                        tint = AccentColor, modifier = Modifier.clickable { TdLibEngine.downloadMedia(message.id) }.size(22.dp))
                                }
                            }
                            if (message.mediaType == "call") {
                                Row(
                                    modifier = Modifier.fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(ThemePanelAlt)
                                        .padding(horizontal = 10.dp, vertical = 9.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(9.dp)
                                ) {
                                    Text("☎", color = if (message.text.contains("tidak dijawab", true) || message.text.contains("ditolak", true)) Color(0xFFFF8A80) else AccentColor, fontSize = 21.sp)
                                    Column {
                                        Text(message.text, color = if (message.text.contains("tidak dijawab", true) || message.text.contains("ditolak", true)) Color(0xFFFF8A80) else ThemeText, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                                        Text("Rekod panggilan", color = MutedText, fontSize = 10.sp)
                                    }
                                }
                            }
                            if (message.mediaType == "sticker") {
                                val stickerPath = message.mediaPath
                                if (stickerPath.isNullOrBlank()) {
                                    Row(
                                        Modifier.clip(RoundedCornerShape(12.dp)).clickable { TdLibEngine.downloadMedia(message.id) }.padding(10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text("🎭", fontSize = 24.sp)
                                        Text("Muat turun pelekat", color = AccentColor, fontSize = 12.sp)
                                        Icon(Icons.Default.Download, contentDescription = "Muat turun pelekat", tint = AccentColor)
                                    }
                                } else if (message.stickerFormat == "webm" || message.stickerFormat == "tgs") {
                                    key(message.id, stickerPath) {
                                        Box(modifier = Modifier.sizeIn(maxWidth = 190.dp, maxHeight = 190.dp)) {
                                            if (message.stickerFormat == "webm") AnimatedWebmStickerPreview(stickerPath)
                                            else AnimatedTgsStickerPreview(stickerPath)
                                        }
                                    }
                                } else {
                                    val stickerBitmap by produceState<android.graphics.Bitmap?>(initialValue = null, stickerPath) {
                                        value = withContext(Dispatchers.IO) { BitmapFactory.decodeFile(stickerPath) }
                                    }
                                    if (stickerBitmap != null) {
                                        Image(
                                            bitmap = stickerBitmap!!.asImageBitmap(),
                                            contentDescription = "Pelekat Telegram",
                                            modifier = Modifier.sizeIn(maxWidth = 190.dp, maxHeight = 190.dp),
                                            contentScale = ContentScale.Fit
                                        )
                                    } else {
                                        Text("Pelekat Telegram", color = MutedText, fontSize = 12.sp)
                                    }
                                }
                            }
                            if (message.mediaType == "animation") {
                                val animationPath = message.mediaPath
                                if (animationPath.isNullOrBlank()) {
                                    Row(
                                        Modifier.clip(RoundedCornerShape(12.dp)).clickable { TdLibEngine.downloadMedia(message.id) }.padding(10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text("GIF", color = AccentColor, fontWeight = FontWeight.Bold)
                                        Text("Muat turun GIF", color = AccentColor, fontSize = 12.sp)
                                        Icon(Icons.Default.Download, contentDescription = "Muat turun GIF", tint = AccentColor)
                                    }
                                } else {
                                    key(message.id, animationPath) {
                                        AndroidView(
                                            modifier = Modifier.fillMaxWidth().heightIn(max = 230.dp).clip(RoundedCornerShape(10.dp)),
                                            factory = { viewContext ->
                                                VideoView(viewContext).apply {
                                                    tag = animationPath
                                                    setOnPreparedListener { player ->
                                                        player.isLooping = true
                                                        player.setVolume(0f, 0f)
                                                        start()
                                                    }
                                                    setVideoPath(animationPath)
                                                }
                                            },
                                            update = { videoView ->
                                                if (videoView.tag != animationPath) {
                                                    videoView.tag = animationPath
                                                    videoView.setOnPreparedListener { player ->
                                                        player.isLooping = true
                                                        player.setVolume(0f, 0f)
                                                        videoView.start()
                                                    }
                                                    videoView.setVideoPath(animationPath)
                                                }
                                            }
                                        )
                                    }
                                }
                            }
                            if (message.mediaType == "location" || message.mediaType == "live_location" || message.mediaType == "venue") {
                                val latitude = message.locationLatitude
                                val longitude = message.locationLongitude
                                Column(
                                    Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                                        .background(ThemePanelAlt.copy(alpha = 0.72f))
                                        .padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Text("📍", fontSize = 22.sp)
                                        Column(Modifier.weight(1f)) {
                                            Text(
                                                message.locationTitle.ifBlank {
                                                    if (message.mediaType == "live_location") "Lokasi langsung" else "Lokasi Telegram"
                                                },
                                                color = ThemeText, fontWeight = FontWeight.SemiBold, fontSize = 14.sp
                                            )
                                            if (message.locationAddress.isNotBlank()) {
                                                Text(message.locationAddress, color = MutedText, fontSize = 12.sp)
                                            } else if (latitude != null && longitude != null) {
                                                Text("%.5f, %.5f".format(Locale.ROOT, latitude, longitude), color = MutedText, fontSize = 11.sp)
                                            }
                                        }
                                    }
                                    if (latitude != null && longitude != null) {
                                        Text(
                                            "Buka dalam peta",
                                            color = AccentColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                                            modifier = Modifier.clickable {
                                                val mapUri = Uri.parse("geo:$latitude,$longitude?q=$latitude,$longitude")
                                                val mapIntent = Intent(Intent.ACTION_VIEW, mapUri)
                                                runCatching { appContext.startActivity(mapIntent) }
                                            }.padding(vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                            if (message.mediaType == "contact") {
                                Column(
                                    Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                                        .background(ThemePanelAlt.copy(alpha = 0.72f)).padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                                        Icon(Icons.Default.Person, contentDescription = null, tint = AccentColor, modifier = Modifier.size(30.dp))
                                        Column(Modifier.weight(1f)) {
                                            Text(message.contactName.ifBlank { "Kenalan Telegram" }, color = ThemeText, fontWeight = FontWeight.SemiBold)
                                            Text(message.contactPhone, color = MutedText, fontSize = 12.sp)
                                        }
                                    }
                                    if (message.contactPhone.isNotBlank()) {
                                        Text(
                                            "Hubungi",
                                            color = AccentColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                                            modifier = Modifier.clickable {
                                                val dialIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${Uri.encode(message.contactPhone)}"))
                                                runCatching { appContext.startActivity(dialIntent) }
                                            }.padding(vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                            if (message.mediaType == "poll") {
                                Column(
                                    Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                                        .background(ThemePanelAlt.copy(alpha = 0.72f)).padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(9.dp)
                                ) {
                                    Row(
                                        Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            when {
                                                message.pollIsQuiz -> localizedText(appLanguage, "KUIZ", "QUIZ")
                                                message.pollAllowsMultipleAnswers -> localizedText(appLanguage, "UNDIAN · PILIH BEBERAPA", "POLL · MULTIPLE ANSWERS")
                                                else -> localizedText(appLanguage, "UNDIAN", "POLL")
                                            },
                                            color = AccentColor, fontSize = 10.sp, fontWeight = FontWeight.Bold
                                        )
                                        if (message.pollIsClosed) {
                                            Text(localizedText(appLanguage, "Ditutup", "Closed"), color = MutedText, fontSize = 11.sp)
                                        }
                                    }
                                    message.pollOptions.forEachIndexed { optionIndex, option ->
                                        val canVote = !message.pollIsClosed
                                        Column(
                                            Modifier.fillMaxWidth()
                                                .clip(RoundedCornerShape(9.dp))
                                                .background(
                                                    when {
                                                        message.pollIsQuiz && option.isCorrect -> Color(0xFF2E9B62).copy(alpha = 0.18f)
                                                        message.pollIsQuiz && option.isChosen && !option.isCorrect -> Color(0xFFE05252).copy(alpha = 0.18f)
                                                        option.isChosen -> AccentColor.copy(alpha = 0.14f)
                                                        else -> PanelColor.copy(alpha = 0.55f)
                                                    }
                                                )
                                                .clickable(enabled = canVote) {
                                                    val selected = message.pollOptions.mapIndexedNotNull { index, item ->
                                                        if (item.isChosen) index else null
                                                    }.toMutableSet()
                                                    if (message.pollAllowsMultipleAnswers) {
                                                        if (!selected.add(optionIndex)) selected.remove(optionIndex)
                                                    } else {
                                                        selected.clear()
                                                        selected.add(optionIndex)
                                                    }
                                                    activeChatId?.let { chatId ->
                                                        if (selected.isNotEmpty()) {
                                                            TdLibEngine.votePoll(chatId, message.id, selected.sorted().toIntArray())
                                                        }
                                                    }
                                                }
                                                .padding(horizontal = 10.dp, vertical = 8.dp),
                                            verticalArrangement = Arrangement.spacedBy(5.dp)
                                        ) {
                                            Row(
                                                Modifier.fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Text(
                                                    (when {
                                                        message.pollIsQuiz && option.isCorrect -> "✓ "
                                                        message.pollIsQuiz && option.isChosen -> "✕ "
                                                        option.isChosen -> "✓ "
                                                        else -> ""
                                                    }) + option.text,
                                                    color = when {
                                                        message.pollIsQuiz && option.isCorrect -> Color(0xFF36B875)
                                                        message.pollIsQuiz && option.isChosen && !option.isCorrect -> Color(0xFFE05252)
                                                        else -> ThemeText
                                                    }, fontSize = 13.sp, modifier = Modifier.weight(1f)
                                                )
                                                TextButton(
                                                    onClick = {
                                                        if (!message.pollIsAnonymous && message.pollCanGetVoters) {
                                                            selectedPollOptionName = option.text
                                                            selectedPollOptionId = optionIndex
                                                            selectedPollMessageId = message.id
                                                            activeChatId?.let { chatId ->
                                                                selectedPollChatId = chatId
                                                                TdLibEngine.loadPollVoters(chatId, message.id, optionIndex)
                                                                showPollVotersDialog = true
                                                            }
                                                        }
                                                    },
                                                    enabled = !message.pollIsAnonymous && message.pollCanGetVoters,
                                                    contentPadding = PaddingValues(horizontal = 0.dp, vertical = 0.dp)
                                                ) {
                                                    Text("${option.votePercentage.coerceIn(0, 100)}% · ${option.voterCount} " + localizedText(appLanguage, "undi", "votes"), color = if (!message.pollIsAnonymous && message.pollCanGetVoters) AccentColor else MutedText, fontSize = 12.sp)
                                                }
                                            }
                                            Box(
                                                Modifier.fillMaxWidth().height(5.dp)
                                                    .clip(RoundedCornerShape(5.dp))
                                                    .background(PanelColor)
                                            ) {
                                                Box(
                                                    Modifier.fillMaxWidth((option.votePercentage.coerceIn(0, 100) / 100f))
                                                        .height(5.dp).clip(RoundedCornerShape(5.dp))
                                                        .background(
                                                            when {
                                                                message.pollIsQuiz && option.isCorrect -> Color(0xFF36B875)
                                                                message.pollIsQuiz && option.isChosen && !option.isCorrect -> Color(0xFFE05252)
                                                                else -> AccentColor
                                                            }
                                                        )
                                                )
                                            }
                                        }
                                    }
                                    if (message.pollIsQuiz && message.pollOptions.any { it.isChosen } && message.pollExplanation.isNotBlank()) {
                                        Text(
                                            localizedText(appLanguage, "Penjelasan: ", "Explanation: ") + message.pollExplanation,
                                            color = MutedText, fontSize = 12.sp
                                        )
                                    }
                                    Text(
                                        "${message.pollTotalVoters} " + localizedText(appLanguage, "undian", "votes"),
                                        color = MutedText, fontSize = 11.sp
                                    )
                                    if (message.outgoing && !message.pollIsClosed) {
                                        TextButton(
                                            onClick = {
                                                activeChatId?.let { chatId ->
                                                    TdLibEngine.stopPoll(chatId, message.id)
                                                }
                                            },
                                            contentPadding = PaddingValues(horizontal = 0.dp, vertical = 2.dp)
                                        ) {
                                            Text(localizedText(appLanguage, "Tutup undian", "Close poll"), color = AccentColor, fontSize = 12.sp)
                                        }
                                    }
                                }
                            }
                            if (message.mediaType == "document" ||
                                message.mediaType == "audio" || message.mediaType == "video_note") {
                                val fileName = message.mediaFileName?.takeIf { it.isNotBlank() }.orEmpty()
                                val extension = fileName.substringAfterLast(".", "").uppercase(Locale.ROOT)
                                Row(
                                    Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                                        .background(ThemePanelAlt).clickable {
                                            val path = message.mediaPath
                                            if (path.isNullOrBlank()) {
                                                TdLibEngine.downloadMedia(message.id)
                                            } else {
                                                try {
                                                    val file = java.io.File(path)
                                                    val uri = androidx.core.content.FileProvider.getUriForFile(
                                                        context, "${context.packageName}.fileprovider", file
                                                    )
                                                    val mime = android.webkit.MimeTypeMap.getSingleton()
                                                        .getMimeTypeFromExtension(file.extension.lowercase(Locale.ROOT)) ?: "*/*"
                                                    val intent = Intent(Intent.ACTION_VIEW).setDataAndType(uri, mime)
                                                        .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                                    context.startActivity(intent)
                                                } catch (_: Exception) {
                                                    android.widget.Toast.makeText(context, "Tiada aplikasi yang boleh membuka fail ini.", android.widget.Toast.LENGTH_SHORT).show()
                                                }
                                            }
                                        }.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Box(Modifier.size(44.dp).clip(RoundedCornerShape(9.dp)).background(AccentColor.copy(alpha = 0.16f)), contentAlignment = Alignment.Center) {
                                        Text(if (extension.isNotBlank()) extension.take(4) else "FILE", color = AccentColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                    }
                                    Column(Modifier.weight(1f)) {
                                        if (!message.mediaPath.isNullOrBlank()) {
                                            Text("Fail telah dimuat turun", color = AccentColor, fontSize = 10.sp)
                                        }
                                    }
                                    if (message.mediaPath.isNullOrBlank()) {
                                        AnimatedPressIconButton(
                                            onClick = { TdLibEngine.downloadMedia(message.id) },
                                            modifier = Modifier.size(34.dp)
                                        ) {
                                            Icon(
                                                Icons.Default.Download,
                                                contentDescription = "Muat turun fail",
                                                tint = AccentColor,
                                                modifier = Modifier.size(22.dp)
                                            )
                                        }
                                    } else {
                                        AnimatedPressIconButton(
                                            onClick = {
                                                try {
                                                    val file = java.io.File(message.mediaPath!!)
                                                    val uri = androidx.core.content.FileProvider.getUriForFile(
                                                        context, "${context.packageName}.fileprovider", file
                                                    )
                                                    val mime = android.webkit.MimeTypeMap.getSingleton()
                                                        .getMimeTypeFromExtension(file.extension.lowercase(Locale.ROOT)) ?: "*/*"
                                                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                                        type = mime
                                                        putExtra(Intent.EXTRA_STREAM, uri)
                                                        clipData = ClipData.newUri(context.contentResolver, file.name, uri)
                                                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                                    }
                                                    context.startActivity(Intent.createChooser(shareIntent, "Kongsi fail"))
                                                } catch (_: Exception) {
                                                    android.widget.Toast.makeText(context, "Fail tidak dapat dikongsi.", android.widget.Toast.LENGTH_SHORT).show()
                                                }
                                            },
                                            modifier = Modifier.size(34.dp)
                                        ) {
                                            Icon(
                                                Icons.Default.Share,
                                                contentDescription = "Kongsi fail",
                                                tint = AccentColor,
                                                modifier = Modifier.size(21.dp)
                                            )
                                        }
                                    }
                                }
                            }
                            if (message.linkPreviewUrl.isNotBlank()) {
                                Column(
                                    Modifier.fillMaxWidth().padding(bottom = 8.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(ThemePanelAlt)
                                        .clickable {
                                            val target = if (message.linkPreviewUrl.startsWith("http", true)) message.linkPreviewUrl else "https://" + message.linkPreviewUrl
                                            try { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(target))) } catch (_: Exception) { }
                                        }
                                        .padding(10.dp)
                                ) {
                                    if (message.linkPreviewSite.isNotBlank()) {
                                        Text(message.linkPreviewSite, color = AccentColor, fontSize = 10.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                                    }
                                    if (message.linkPreviewTitle.isNotBlank()) {
                                        Text(message.linkPreviewTitle, color = ThemeText, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 3)
                                    }
                                    if (message.linkPreviewDescription.isNotBlank()) {
                                        Text(message.linkPreviewDescription, color = MutedText, fontSize = 11.sp, maxLines = 3)
                                    }
                                    Text(message.linkPreviewUrl, color = AccentColor, fontSize = 10.sp, maxLines = 1)
                                }
                            }
                            if (!(message.mediaType == "photo" && message.text == "📷 Foto") &&
                                !(message.mediaType == "video" && message.text == "🎥 Video") &&
                                message.mediaType != "document" &&
                                message.mediaType != "animation" &&
                                message.mediaType != "audio" &&
                                !(message.mediaType == "voice" && message.text == "Mesej suara") &&
                                message.mediaType != "sticker" &&
                                message.mediaType != "video_note" &&
                                message.mediaType != "call" &&
                                message.mediaType != "service") {
                                val annotatedMessage = buildAnnotatedString {
                                    val linkPattern = Regex("(https?://\\S+|www\\.\\S+|(?<![A-Za-z0-9_])@[A-Za-z][A-Za-z0-9_]{4,31})", RegexOption.IGNORE_CASE)
                                    var lastIndex = 0
                                    linkPattern.findAll(message.text).forEach { match ->
                                        val rawLink = match.value.trimEnd('.', ',', ')', ']', '!', '?')
                                        val endIndex = match.range.first + rawLink.length
                                        append(message.text.substring(lastIndex, match.range.first))
                                        pushStyle(SpanStyle(color = AccentColor, textDecoration = TextDecoration.Underline))
                                        if (rawLink.startsWith("@")) {
                                            pushStringAnnotation(tag = "USERNAME", annotation = rawLink.removePrefix("@"))
                                        } else {
                                            pushStringAnnotation(
                                                tag = "URL",
                                                annotation = if (rawLink.startsWith("www.", true)) "https://$rawLink" else rawLink
                                            )
                                        }
                                        append(rawLink)
                                        pop()
                                        pop()
                                        lastIndex = endIndex
                                    }
                                    append(message.text.substring(lastIndex))
                                }
                                androidx.compose.foundation.text.ClickableText(
                                    text = annotatedMessage,
                                    style = androidx.compose.ui.text.TextStyle(color = ThemeText, fontSize = chatTextSize),
                                    onClick = { offset ->
                                        val username = annotatedMessage.getStringAnnotations("USERNAME", offset, offset)
                                            .firstOrNull()
                                        val link = annotatedMessage.getStringAnnotations("URL", offset, offset)
                                            .firstOrNull()
                                        if (username != null) {
                                            TdLibEngine.openPublicChat(username.item)
                                        } else if (link != null) {
                                            openBotExternalUrl(link.item)
                                        } else {
                                            val lines = message.text.lines().toMutableList()
                                            val safeOffset = offset.coerceIn(0, annotatedMessage.length)
                                            val lineIndex = annotatedMessage.text.substring(0, safeOffset).count { it == '\n' }
                                            val line = lines.getOrNull(lineIndex)
                                            if (line != null && (line.trimStart().startsWith("☐") || line.trimStart().startsWith("☑"))) {
                                                val checkboxIndex = line.indexOfFirst { it == '☐' || it == '☑' }
                                                if (checkboxIndex >= 0) {
                                                    val checked = line[checkboxIndex] == '☑'
                                                    lines[lineIndex] = line.substring(0, checkboxIndex) + (if (checked) "☐" else "☑") + line.substring(checkboxIndex + 1)
                                                    TdLibEngine.editText(message.id, lines.joinToString("\n"))
                                                }
                                            } else if (selectedMessageIds.isNotEmpty()) {
                                                if (selectedMessageIds.contains(message.id)) selectedMessageIds.remove(message.id)
                                                else selectedMessageIds.add(message.id)
                                            } else {
                                                openMessageActions(message)
                                            }
                                        }
                                    }
                                )
                            }
                            if (message.botButtonRows.any { row -> row.any { it.type != "text" } }) {
                                Column(
                                    Modifier.fillMaxWidth().padding(top = 6.dp),
                                    verticalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    message.botButtonRows.forEach { buttonRow ->
                                        Row(
                                            Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                                        ) {
                                            buttonRow.forEach { botButton ->
                                                Surface(
                                                    onClick = {
                                                        when (botButton.type) {
                                                            "text" -> TdLibEngine.sendBotKeyboardText(botButton.text)
                                                            "request_phone" -> TdLibEngine.sendBotRequestedPhoneNumber()
                                                            "request_location" -> locationPermissionLauncher.launch(arrayOf(
                                                                Manifest.permission.ACCESS_FINE_LOCATION,
                                                                Manifest.permission.ACCESS_COARSE_LOCATION
                                                            ))
                                                            "request_users" -> {
                                                                val values = botButton.payload.split(",")
                                                                botUsersButtonId = values.getOrNull(0)?.toIntOrNull() ?: 0
                                                                botUsersMaxQuantity = (values.getOrNull(1)?.toIntOrNull() ?: 1).coerceIn(1, 10)
                                                                botUsersMessageId = message.id
                                                                botSelectedUserIds.clear()
                                                                TdLibEngine.loadContacts()
                                                                showBotUsersPicker = true
                                                            }
                                                            "request_chat" -> {
                                                                val values = botButton.payload.split(",")
                                                                botChatButtonId = values.getOrNull(0)?.toIntOrNull() ?: 0
                                                                botChatRequiresChannel = values.getOrNull(1).toBoolean()
                                                                botChatMessageId = message.id
                                                                showBotChatPicker = true
                                                            }
                                                            "request_poll" -> {
                                                                val flags = botButton.payload.split(",")
                                                                botPollForceRegular = flags.getOrNull(0).toBoolean()
                                                                botPollForceQuiz = flags.getOrNull(1).toBoolean()
                                                                pollQuestionDraft = ""
                                                                pollAnswerDrafts.clear()
                                                                pollAnswerDrafts.addAll(listOf("", ""))
                                                                pollMultipleAnswers = false
                                                                pollAnonymous = true
                                                                pollIsQuiz = botPollForceQuiz
                                                                pollCorrectOption = 0
                                                                pollExplanationDraft = ""
                                                                showCreatePoll = true
                                                            }
                                                            "callback" -> TdLibEngine.pressBotInlineButton(message.chatId, message.id, botButton.payload, botButton.text)
                                                            "callback_password" -> {
                                                                botCallbackChatId = message.chatId
                                                                botCallbackMessageId = message.id
                                                                botCallbackData = botButton.payload
                                                                botCallbackPassword = ""
                                                                showBotCallbackPassword = true
                                                            }
                                                            "copy" -> {
                                                                val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
                                                                clipboard.setPrimaryClip(android.content.ClipData.newPlainText("Telegram bot", botButton.payload))
                                                                android.widget.Toast.makeText(context, "Teks disalin.", android.widget.Toast.LENGTH_SHORT).show()
                                                            }
                                                            "login_url" -> botButton.payload.toLongOrNull()?.let { TdLibEngine.openBotLoginUrl(message.id, it) }
                                                            "web_app" -> TdLibEngine.openBotWebApp(botButton.payload, botButton.text, message.chatId, message.senderBotUserId)
                                                            "switch_inline" -> {
                                                                val query = botButton.payload.substringAfter("|", botButton.payload)
                                                                TdLibEngine.prepareBotInlineQuery(query)
                                                            }
                                                            "url" -> openBotExternalUrl(botButton.payload)
                                                        }
                                                    },
                                                    modifier = Modifier.weight(1f),
                                                    shape = RoundedCornerShape(8.dp),
                                                    color = ThemePanelAlt,
                                                    border = BorderStroke(1.dp, ThemeOutline)
                                                ) {
                                                    Text(
                                                        botButton.text,
                                                        modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 9.dp),
                                                        color = AccentColor,
                                                        fontSize = 12.sp,
                                                        fontWeight = FontWeight.SemiBold,
                                                        textAlign = TextAlign.Center
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (message.reactions.isNotEmpty()) {
                                Row(
                                    modifier = Modifier.padding(top = 5.dp),
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    message.reactions.forEach { reaction ->
                                        val reactionDuration = when (AnimationMode) { "off" -> 0; "subtle" -> 120; "dynamic" -> 280; else -> 200 }
                                        val reactionBackground by androidx.compose.animation.animateColorAsState(
                                            targetValue = if (reaction.chosen) ThemeSelected else ThemePanelAlt,
                                            animationSpec = tween(reactionDuration),
                                            label = "reactionBackground"
                                        )
                                        val reactionTextColor by androidx.compose.animation.animateColorAsState(
                                            targetValue = if (reaction.chosen) Color(0xFFFFE082) else Color.White,
                                            animationSpec = tween(reactionDuration),
                                            label = "reactionTextColor"
                                        )
                                        Row(
                                            modifier = Modifier
                                                .animateContentSize(animationSpec = tween(reactionDuration))
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(reactionBackground)
                                                .clickable { TdLibEngine.toggleMessageReaction(message.id, reaction.emoji) }
                                                .padding(horizontal = 8.dp, vertical = 3.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(reaction.emoji, color = reactionTextColor, fontSize = 12.sp)
                                            androidx.compose.animation.AnimatedContent(
                                                targetState = reaction.count,
                                                transitionSpec = {
                                                    (androidx.compose.animation.fadeIn(tween(reactionDuration)) +
                                                        androidx.compose.animation.slideInVertically(tween(reactionDuration)) { it / 2 }) togetherWith
                                                        (androidx.compose.animation.fadeOut(tween(reactionDuration)) +
                                                            androidx.compose.animation.slideOutVertically(tween(reactionDuration)) { -it / 2 })
                                                },
                                                label = "reactionCount"
                                            ) { count ->
                                                Text(" $count", color = reactionTextColor, fontSize = 12.sp)
                                            }
                                        }
                                    }
                                }
                            }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(top = if (message.isServiceMessage || message.mediaType == "voice") 0.dp else 4.dp),
                                horizontalArrangement = Arrangement.End,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                if (!message.isServiceMessage) Text(
                                    SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date(message.date * 1000L)),
                                    color = MutedText,
                                    fontSize = 10.sp,
                                    modifier = Modifier.padding(end = if (message.outgoing) 4.dp else 0.dp)
                                )
                                if (message.outgoing && !message.isServiceMessage) {
                                    val statusText = message.sendingStatus ?: if (message.isRead) "✓✓" else "✓"
                                    androidx.compose.animation.AnimatedContent(
                                        targetState = statusText,
                                        transitionSpec = {
                                            (androidx.compose.animation.fadeIn(tween(when (AnimationMode) { "off" -> 0; "subtle" -> 100; "dynamic" -> 220; else -> 160 })) +
                                                androidx.compose.animation.scaleIn(initialScale = 0.75f, animationSpec = tween(when (AnimationMode) { "off" -> 0; "subtle" -> 100; "dynamic" -> 220; else -> 160 }))) togetherWith
                                                androidx.compose.animation.fadeOut(tween(when (AnimationMode) { "off" -> 0; "subtle" -> 80; "dynamic" -> 180; else -> 130 }))
                                        },
                                        label = "messageDeliveryStatus"
                                    ) { animatedStatus ->
                                        Text(
                                            animatedStatus,
                                            color = when {
                                                animatedStatus.startsWith("Gagal:") -> Color(0xFFFF8A80)
                                                animatedStatus == "✓✓" -> Color(0xFF65D6FF)
                                                animatedStatus == "✓" -> MutedText
                                                else -> Color(0xFFFFD180)
                                            },
                                            fontSize = if (animatedStatus.startsWith("Gagal:") || animatedStatus.startsWith("Menghantar")) 9.sp else 11.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                        if (message.mediaType == "photo" || message.mediaType == "video" || message.mediaType == "document") {
                            AnimatedPressIconButton(
                                onClick = {
                                    openMessageActions(message)
                                },
                                modifier = Modifier.size(34.dp)
                            ) {
                                Icon(Icons.Default.MoreVert, contentDescription = "Tindakan mesej", tint = MutedText)
                            }
                        }
                    }
                        }
                    }
                }
                androidx.compose.animation.AnimatedVisibility(
                    visible = showScrollToBottom,
                    modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp),
                    enter = androidx.compose.animation.fadeIn(tween(when (AnimationMode) { "off" -> 0; "subtle" -> 100; "dynamic" -> 220; else -> 160 })) +
                        androidx.compose.animation.scaleIn(initialScale = 0.75f, animationSpec = tween(when (AnimationMode) { "off" -> 0; "subtle" -> 100; "dynamic" -> 220; else -> 160 })),
                    exit = androidx.compose.animation.fadeOut(tween(when (AnimationMode) { "off" -> 0; "subtle" -> 80; "dynamic" -> 180; else -> 130 }))
                ) {
                    Box(
                        Modifier.size(44.dp).clip(CircleShape).background(AccentColor)
                            .clickable {
                                chatCoroutineScope.launch {
                                    val lastVisibleListIndex = listState.layoutInfo.totalItemsCount - 1
                                    if (lastVisibleListIndex >= 0) {
                                        listState.animateScrollToItem(lastVisibleListIndex)
                                    }
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("↓", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
        if (expandedMedia.isNotEmpty()) {
            val currentMedia = expandedMedia.getOrNull(expandedMediaIndex)
            val mediaPath = currentMedia?.mediaPath.orEmpty()
            Dialog(onDismissRequest = { expandedMedia = emptyList(); mediaFullscreen = false }, properties = DialogProperties(usePlatformDefaultWidth = false)) {
                AnimatedVisibility(
                    visible = true,
                    enter = fadeIn(tween(when (AnimationMode) { "off" -> 0; "subtle" -> 120; "dynamic" -> 280; else -> 190 })) +
                        androidx.compose.animation.scaleIn(initialScale = 0.92f, animationSpec = tween(when (AnimationMode) { "off" -> 0; "subtle" -> 120; "dynamic" -> 280; else -> 190 }))
                ) {
                Box(
                    Modifier.fillMaxSize().background(Color.Black)
                        .pointerInput(expandedMediaIndex, expandedMedia.size) {
                            var dragDistance = 0f
                            detectHorizontalDragGestures(
                                onHorizontalDrag = { _, amount -> dragDistance += amount },
                                onDragEnd = {
                                    if (dragDistance < -70f && expandedMediaIndex < expandedMedia.lastIndex) expandedMediaIndex++
                                    else if (dragDistance > 70f && expandedMediaIndex > 0) expandedMediaIndex--
                                    dragDistance = 0f
                                },
                                onDragCancel = { dragDistance = 0f }
                            )
                        },
                    contentAlignment = Alignment.Center
                ) {
                    AnimatedContent(
                        targetState = expandedMediaIndex,
                        transitionSpec = {
                            val duration = when (AnimationMode) { "off" -> 0; "subtle" -> 140; "dynamic" -> 300; else -> 210 }
                            val direction = if (targetState > initialState) 1 else -1
                            (fadeIn(tween(duration)) + slideInHorizontally(tween(duration)) { direction * it / 10 }) togetherWith
                                (fadeOut(tween(duration)) + slideOutHorizontally(tween(duration)) { -direction * it / 10 })
                        },
                        label = "mediaViewerPage"
                    ) { pageIndex ->
                        val pageMedia = expandedMedia.getOrNull(pageIndex)
                        val pagePath = pageMedia?.mediaPath.orEmpty()
                        if (pageMedia?.mediaType == "video" && pagePath.isNotBlank()) {
                            VideoMediaPlayer(pagePath = pagePath, onFullscreenChange = { mediaFullscreen = it })
                        } else {
                            ZoomableMediaImage(pagePath = pagePath)
                        }
                    }
                    if (!mediaFullscreen) Row(
                        Modifier.align(Alignment.TopCenter).fillMaxWidth()
                            .background(Color(0x99000000)).padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("${expandedMediaIndex + 1} / ${expandedMedia.size}", color = Color.White, modifier = Modifier.weight(1f))
                        AnimatedPressIconButton(
                            onClick = {
                                val item = expandedMedia.getOrNull(expandedMediaIndex)
                                val mediaPath = item?.mediaPath
                                if (!mediaPath.isNullOrBlank()) {
                                    try {
                                        val file = java.io.File(mediaPath)
                                        val uri = androidx.core.content.FileProvider.getUriForFile(
                                            context, "${context.packageName}.fileprovider", file
                                        )
                                        val mime = android.webkit.MimeTypeMap.getSingleton()
                                            .getMimeTypeFromExtension(file.extension.lowercase(Locale.ROOT))
                                            ?: if (item?.mediaType == "video") "video/*" else "image/*"
                                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                            type = mime
                                            putExtra(Intent.EXTRA_STREAM, uri)
                                            clipData = ClipData.newUri(context.contentResolver, file.name, uri)
                                            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                        }
                                        context.startActivity(Intent.createChooser(shareIntent, localizedText(appLanguage, "Kongsi media", "Share media")))
                                    } catch (_: Exception) {
                                        android.widget.Toast.makeText(context, localizedText(appLanguage, "Media tidak dapat dikongsi.", "Unable to share media."), android.widget.Toast.LENGTH_SHORT).show()
                                    }
                                }
                            },
                            modifier = Modifier.size(42.dp).background(Color.White.copy(alpha = 0.16f), CircleShape)
                        ) { Icon(Icons.Default.Share, contentDescription = "Kongsi media", tint = Color.White, modifier = Modifier.size(21.dp)) }
                        Box {
                            AnimatedPressIconButton(
                                onClick = { mediaMenuExpanded = true },
                                modifier = Modifier.size(42.dp).background(Color.White.copy(alpha = 0.16f), CircleShape)
                            ) { Icon(Icons.Default.MoreVert, contentDescription = "Lagi", tint = Color.White) }
                            DropdownMenu(
                                expanded = mediaMenuExpanded,
                                onDismissRequest = { mediaMenuExpanded = false },
                                modifier = Modifier.background(PanelColor)
                            ) {
                                DropdownMenuItem(
                                    text = { Text(localizedText(appLanguage, "Simpan ke Galeri", "Save to Gallery"), color = ThemeText) },
                                    onClick = {
                                        mediaMenuExpanded = false
                                        val item = expandedMedia.getOrNull(expandedMediaIndex)
                                        val mediaPath = item?.mediaPath
                                        if (!mediaPath.isNullOrBlank()) {
                                            var savedUri: Uri? = null
                                            try {
                                                val file = java.io.File(mediaPath)
                                                val isVideo = item?.mediaType == "video"
                                                val mime = android.webkit.MimeTypeMap.getSingleton()
                                                    .getMimeTypeFromExtension(file.extension.lowercase(Locale.ROOT))
                                                    ?: if (isVideo) "video/*" else "image/*"
                                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                                                    val collection = if (isVideo)
                                                        android.provider.MediaStore.Video.Media.getContentUri(android.provider.MediaStore.VOLUME_EXTERNAL_PRIMARY)
                                                    else
                                                        android.provider.MediaStore.Images.Media.getContentUri(android.provider.MediaStore.VOLUME_EXTERNAL_PRIMARY)
                                                    val values = android.content.ContentValues().apply {
                                                        put(android.provider.MediaStore.MediaColumns.DISPLAY_NAME, file.name)
                                                        put(android.provider.MediaStore.MediaColumns.MIME_TYPE, mime)
                                                        put(
                                                            android.provider.MediaStore.MediaColumns.RELATIVE_PATH,
                                                            (if (isVideo) android.os.Environment.DIRECTORY_MOVIES else android.os.Environment.DIRECTORY_PICTURES) + "/NT-CHAT"
                                                        )
                                                        put(android.provider.MediaStore.MediaColumns.IS_PENDING, 1)
                                                    }
                                                    savedUri = context.contentResolver.insert(collection, values)
                                                        ?: throw IllegalStateException(localizedText(appLanguage, "Tidak dapat mencipta fail galeri", "Unable to create gallery file"))
                                                    context.contentResolver.openOutputStream(savedUri!!)?.use { output ->
                                                        file.inputStream().use { input -> input.copyTo(output) }
                                                    } ?: throw IllegalStateException(localizedText(appLanguage, "Tidak dapat menulis fail galeri", "Unable to write gallery file"))
                                                    val ready = android.content.ContentValues().apply {
                                                        put(android.provider.MediaStore.MediaColumns.IS_PENDING, 0)
                                                    }
                                                    context.contentResolver.update(savedUri!!, ready, null, null)
                                                    android.widget.Toast.makeText(context, localizedText(appLanguage, "Media disimpan ke Galeri.", "Media saved to Gallery."), android.widget.Toast.LENGTH_SHORT).show()
                                                } else {
                                                    throw IllegalStateException(localizedText(appLanguage, "Simpan ke Galeri memerlukan Android 10 atau lebih baharu.", "Saving to Gallery requires Android 10 or later."))
                                                }
                                            } catch (e: Exception) {
                                                savedUri?.let { runCatching { context.contentResolver.delete(it, null, null) } }
                                                android.widget.Toast.makeText(context, localizedText(appLanguage, "Media tidak dapat disimpan.", "Unable to save media."), android.widget.Toast.LENGTH_LONG).show()
                                            }
                                        }
                                    }
                                )
                                if (expandedMedia.getOrNull(expandedMediaIndex)?.mediaType == "photo") {
                                    DropdownMenuItem(
                                        text = { Text(localizedText(appLanguage, "Tetapkan sebagai", "Set As"), color = ThemeText) },
                                        onClick = {
                                            mediaMenuExpanded = false
                                            val file = expandedMedia.getOrNull(expandedMediaIndex)?.mediaPath?.let { java.io.File(it) }
                                            if (file != null && file.exists()) {
                                                try {
                                                    val uri = androidx.core.content.FileProvider.getUriForFile(
                                                        context, "${context.packageName}.fileprovider", file
                                                    )
                                                    val mime = android.webkit.MimeTypeMap.getSingleton()
                                                        .getMimeTypeFromExtension(file.extension.lowercase(Locale.ROOT)) ?: "image/*"
                                                    val intent = Intent(Intent.ACTION_ATTACH_DATA).apply {
                                                        setDataAndType(uri, mime)
                                                        addCategory(Intent.CATEGORY_DEFAULT)
                                                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                                    }
                                                    context.startActivity(Intent.createChooser(intent, localizedText(appLanguage, "Tetapkan gambar", "Set image")))
                                                } catch (_: Exception) {
                                                    android.widget.Toast.makeText(context, localizedText(appLanguage, "Tiada aplikasi yang boleh menetapkan gambar ini.", "No app can set this image."), android.widget.Toast.LENGTH_SHORT).show()
                                                }
                                            }
                                        }
                                    )
                                }
                                DropdownMenuItem(
                                    text = { Text(localizedText(appLanguage, "Maklumat media", "Media info"), color = ThemeText) },
                                    onClick = { mediaMenuExpanded = false; showMediaInfo = true }
                                )
                            }
                        }
                        AnimatedPressIconButton(
                            onClick = { mediaMenuExpanded = false; expandedMedia = emptyList() },
                            modifier = Modifier.size(42.dp).background(Color.White.copy(alpha = 0.16f), CircleShape)
                        ) { Icon(Icons.Default.Close, contentDescription = "Tutup", tint = Color.White) }
                    }
                    if (expandedMediaIndex > 0) AnimatedPressIconButton(onClick = { expandedMediaIndex-- }, modifier = Modifier.align(Alignment.CenterStart)) { Icon(Icons.Default.ArrowBack, contentDescription = "Sebelumnya", tint = Color.White) }
                    if (expandedMediaIndex < expandedMedia.lastIndex) AnimatedPressIconButton(onClick = { expandedMediaIndex++ }, modifier = Modifier.align(Alignment.CenterEnd)) { Icon(Icons.Default.ArrowBack, contentDescription = "Seterusnya", tint = Color.White, modifier = Modifier.graphicsLayer(rotationZ = 180f)) }
                }
                }
            }
        }
        if (showMediaInfo) {
            val infoItem = expandedMedia.getOrNull(expandedMediaIndex)
            val infoFile = infoItem?.mediaPath?.let { java.io.File(it) }
            AlertDialog(
                onDismissRequest = { showMediaInfo = false },
                containerColor = PanelColor,
                title = { Text(localizedText(appLanguage, "Maklumat media", "Media info"), color = ThemeText) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(localizedText(appLanguage, "Nama: ${infoFile?.name ?: "Tidak diketahui"}", "Name: ${infoFile?.name ?: "Unknown"}"), color = ThemeText)
                        Text(localizedText(appLanguage, "Jenis: ${if (infoItem?.mediaType == "video") "Video" else "Gambar"}", "Type: ${if (infoItem?.mediaType == "video") "Video" else "Photo"}"), color = MutedText)
                        Text(localizedText(appLanguage, "Saiz: ${infoFile?.takeIf { it.exists() }?.let { String.format(Locale.getDefault(), "%.2f MB", it.length() / 1048576.0) } ?: "Tidak diketahui"}", "Size: ${infoFile?.takeIf { it.exists() }?.let { String.format(Locale.getDefault(), "%.2f MB", it.length() / 1048576.0) } ?: "Unknown"}"), color = MutedText)
                        Text(localizedText(appLanguage, "Lokasi: ${infoFile?.parent ?: "Tidak diketahui"}", "Location: ${infoFile?.parent ?: "Unknown"}"), color = MutedText)
                    }
                },
                confirmButton = { TextButton(onClick = { showMediaInfo = false }) { Text(localizedText(appLanguage, "Tutup", "Close"), color = AccentColor) } }
            )
        }
        if (error.isNotBlank() && !error.startsWith("BOT_URL:") && !error.startsWith("BOT_ALERT:") && !error.startsWith("BOT_NOTICE:")) {
            Column(
                Modifier.fillMaxWidth().clickable { showFullStoryErrorDialog = true }
                    .padding(horizontal = 14.dp, vertical = 4.dp)
            ) {
                Text(
                    error,
                    color = Color(0xFFFF8A80),
                    fontSize = 12.sp,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    "Tekan di sini untuk lihat dan salin ralat penuh",
                    color = AccentColor,
                    fontSize = 11.sp
                )
            }
        }
        if (showFullStoryErrorDialog) {
            AlertDialog(
                onDismissRequest = { showFullStoryErrorDialog = false },
                containerColor = PanelColor,
                title = { Text("Butiran ralat penuh", color = ThemeText) },
                text = {
                    Column(
                        Modifier.fillMaxWidth().heightIn(max = 360.dp).verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        SelectionContainer {
                            Text(error, color = MutedText, fontSize = 13.sp)
                        }
                        TextButton(
                            onClick = {
                                try {
                                    val clipboard = appContext.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as ClipboardManager
                                    clipboard.setPrimaryClip(ClipData.newPlainText("NT-Chat error", error))
                                    android.widget.Toast.makeText(appContext, "Ralat penuh disalin.", android.widget.Toast.LENGTH_SHORT).show()
                                } catch (e: Exception) {
                                    android.widget.Toast.makeText(appContext, "Gagal menyalin: ${e.message ?: "ralat"}", android.widget.Toast.LENGTH_LONG).show()
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Salin semua ralat", color = AccentColor)
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = { showFullStoryErrorDialog = false }) {
                        Text("Tutup", color = AccentColor)
                    }
                }
            )
        }
        if (showBulkDeleteConfirm) {
            AlertDialog(onDismissRequest = { showBulkDeleteConfirm = false }, containerColor = PanelColor,
                title = { Text(localizedText(appLanguage, "Padam mesej dipilih?", "Delete selected messages?"), color = ThemeText) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(localizedText(appLanguage, "${selectedMessageIds.size} mesej dipilih.", "${selectedMessageIds.size} messages selected."), color = MutedText)
                        if (bulkDeletePermissionsLoading) {
                            CircularProgressIndicator(modifier = Modifier.size(22.dp), color = AccentColor, strokeWidth = 2.dp)
                        } else if (!bulkCanDeleteForSelf && !bulkCanDeleteForAll) {
                            Text(localizedText(appLanguage, "Mesej yang dipilih tidak boleh dipadam.", "The selected messages cannot be deleted."), color = MutedText)
                        }
                    }
                },
                confirmButton = {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        if (bulkCanDeleteForSelf) {
                            TextButton(enabled = !bulkDeletePermissionsLoading, onClick = {
                                val ids = selectedMessageIds.toList()
                                pendingMessageRemovalIds.addAll(ids.filterNot { pendingMessageRemovalIds.contains(it) })
                                selectedMessageIds.clear()
                                showBulkDeleteConfirm = false
                                chatCoroutineScope.launch {
                                    val delayMs = when (AnimationMode) { "off" -> 0L; "subtle" -> 120L; "dynamic" -> 280L; else -> 200L }
                                    if (delayMs > 0L) kotlinx.coroutines.delay(delayMs)
                                    TdLibEngine.deleteMessages(ids.toLongArray(), false)
                                    pendingMessageRemovalIds.removeAll(ids.toSet())
                                }
                            }) { Text(localizedText(appLanguage, "Untuk saya", "For me"), color = AccentColor) }
                        }
                        if (bulkCanDeleteForAll) {
                            TextButton(enabled = !bulkDeletePermissionsLoading, onClick = {
                                val ids = selectedMessageIds.toList()
                                pendingMessageRemovalIds.addAll(ids.filterNot { pendingMessageRemovalIds.contains(it) })
                                selectedMessageIds.clear()
                                showBulkDeleteConfirm = false
                                chatCoroutineScope.launch {
                                    val delayMs = when (AnimationMode) { "off" -> 0L; "subtle" -> 120L; "dynamic" -> 280L; else -> 200L }
                                    if (delayMs > 0L) kotlinx.coroutines.delay(delayMs)
                                    TdLibEngine.deleteMessages(ids.toLongArray(), true)
                                    pendingMessageRemovalIds.removeAll(ids.toSet())
                                }
                            }) { Text(localizedText(appLanguage, "Untuk semua", "For everyone"), color = Color(0xFFFF8A80)) }
                        }
                    }
                },
                dismissButton = { TextButton(onClick = { showBulkDeleteConfirm = false }) { Text(localizedText(appLanguage, "Batal", "Cancel"), color = AccentColor) } }
            )
        }
        if (showBulkForwardPicker) {
            AlertDialog(onDismissRequest = { showBulkForwardPicker = false }, containerColor = PanelColor,
                title = { Text(localizedText(appLanguage, "Forward ${selectedMessageIds.size} mesej ke...", "Forward ${selectedMessageIds.size} messages to..."), color = ThemeText) },
                text = {
                    LazyColumn(Modifier.heightIn(max = 420.dp)) {
                        items(chatList.filter { it.id != activeChatId }, key = { it.id }) { chat ->
                            TextButton(onClick = {
                                activeChatId?.let { TdLibEngine.forwardMessages(it, selectedMessageIds.toLongArray(), chat.id) }
                                selectedMessageIds.clear()
                                showBulkForwardPicker = false
                            }, modifier = Modifier.fillMaxWidth()) { Text(chat.title, color = ThemeText, maxLines = 1) }
                        }
                    }
                },
                confirmButton = { TextButton(onClick = { showBulkForwardPicker = false }) { Text(localizedText(appLanguage, "Batal", "Cancel"), color = AccentColor) } }
            )
        }
        if (reactionPickerMessage != null) {
            val reactionTarget = reactionPickerMessage!!
            Dialog(onDismissRequest = { reactionPickerMessage = null }) {
                Column(
                    modifier = Modifier
                        .background(PanelColor, RoundedCornerShape(20.dp))
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        localizedText(appLanguage, "Beri reaksi", "Add reaction"),
                        color = ThemeText,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (reactionPickerLoading) {
                            CircularProgressIndicator(color = AccentColor, modifier = Modifier.size(22.dp), strokeWidth = 2.dp)
                        } else if (reactionPickerEmojis.isEmpty()) {
                            Text(localizedText(appLanguage, "Tiada reaksi dibenarkan untuk mesej ini", "No reactions are available for this message"), color = MutedText, fontSize = 12.sp)
                        } else {
                        reactionPickerEmojis.forEach { emoji ->
                            Text(
                                text = emoji,
                                fontSize = 25.sp,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable {
                                        TdLibEngine.toggleMessageReaction(reactionTarget.id, emoji)
                                        reactionPickerMessage = null
                                    }
                                    .padding(4.dp)
                            )
                        }
                        }
                    }
                }
            }
        }
        if (selectedForActions != null && messageActions == null) {
            AlertDialog(
                onDismissRequest = { selectedForActions = null },
                containerColor = PanelColor,
                title = { Text(localizedText(appLanguage, "Tindakan mesej", "Message actions"), color = ThemeText, fontSize = 16.sp) },
                text = { Row(verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator(color = AccentColor, modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                    Text(" " + localizedText(appLanguage, "Menyemak pilihan...", "Checking actions..."), color = MutedText, fontSize = 12.sp)
                } },
                confirmButton = { TextButton(onClick = { selectedForActions = null }) { Text(localizedText(appLanguage, "Tutup", "Close"), color = AccentColor) } }
            )
        }
        if (selectedForActions != null && messageActions != null) {
            val selected = selectedForActions!!
            val available = messageActions!!
            Dialog(onDismissRequest = { selectedForActions = null }) {
                Box(
                    Modifier.fillMaxSize().clickable(
                        indication = null,
                        interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
                    ) { selectedForActions = null },
                    contentAlignment = Alignment.BottomEnd
                ) {
                    val dialogDuration = when (AnimationMode) {
                        "off" -> 0
                        "subtle" -> 120
                        "dynamic" -> 260
                        else -> 190
                    }
                    androidx.compose.animation.AnimatedVisibility(
                        visible = true,
                        enter = androidx.compose.animation.fadeIn(tween(dialogDuration)) +
                            androidx.compose.animation.scaleIn(
                                initialScale = if (AnimationMode == "dynamic") 0.88f else 0.96f,
                                animationSpec = tween(dialogDuration)
                            ) +
                            androidx.compose.animation.slideInVertically(
                                initialOffsetY = { if (AnimationMode == "dynamic") it / 8 else it / 18 },
                                animationSpec = tween(dialogDuration)
                            )
                    ) {
                    Column(
                        Modifier.padding(end = 12.dp, bottom = 112.dp),
                        horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        if (actionReactionEmojis.isNotEmpty()) {
                            Row(
                                modifier = Modifier.widthIn(max = 260.dp),
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                actionReactionEmojis.forEach { emoji ->
                                    Text(
                                        text = emoji,
                                        fontSize = 21.sp,
                                        modifier = Modifier.size(29.dp).clickable {
                                            TdLibEngine.toggleMessageReaction(selected.id, emoji)
                                            selectedForActions = null
                                        },
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                        Column(
                            Modifier.widthIn(max = 220.dp)
                                .background(PanelColor, RoundedCornerShape(14.dp))
                                .padding(horizontal = 8.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(0.dp)
                        ) {
                        TextButton(
                            onClick = {
                                replyingTo = selected
                                selectedForActions = null
                            },
                            modifier = Modifier.fillMaxWidth().height(36.dp),
                            contentPadding = PaddingValues(horizontal = 0.dp, vertical = 0.dp)
                        ) {
                            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Default.Chat, contentDescription = null, tint = AccentColor, modifier = Modifier.size(15.dp))
                                Text(localizedText(appLanguage, "Balas", "Reply"), color = ThemeText, fontSize = 14.sp)
                            }
                        }
                        if (available.canEdit && selected.outgoing) {
                            TextButton(
                                onClick = {
                                    editDraft = selected.text
                                    editingMessage = selected
                                    selectedForActions = null
                                },
                                modifier = Modifier.fillMaxWidth().height(36.dp),
                                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 0.dp)
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("✏️", fontSize = 14.sp)
                                    Text(localizedText(appLanguage, "Edit", "Edit"), color = ThemeText, fontSize = 14.sp)
                                }
                            }
                        }
                        if (selected.text.isNotBlank()) {
                            TextButton(
                                onClick = {
                                    val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as ClipboardManager
                                    clipboard.setPrimaryClip(ClipData.newPlainText("NT-CHAT", selected.text))
                                    android.widget.Toast.makeText(context, localizedText(appLanguage, "Mesej disalin.", "Message copied."), android.widget.Toast.LENGTH_SHORT).show()
                                    selectedForActions = null
                                },
                                modifier = Modifier.fillMaxWidth().height(36.dp),
                                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 0.dp)
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Icon(Icons.Default.Check, contentDescription = null, tint = AccentColor, modifier = Modifier.size(15.dp))
                                    Text(localizedText(appLanguage, "Salin", "Copy"), color = ThemeText, fontSize = 14.sp)
                                }
                            }
                        }
                        TextButton(
                            onClick = {
                                forwardingTo = selected
                                selectedForActions = null
                            },
                            modifier = Modifier.fillMaxWidth().height(36.dp),
                            contentPadding = PaddingValues(horizontal = 0.dp, vertical = 0.dp)
                        ) {
                            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Default.Send, contentDescription = null, tint = AccentColor, modifier = Modifier.size(15.dp))
                                Text(localizedText(appLanguage, "Majukan", "Forward"), color = ThemeText, fontSize = 14.sp)
                            }
                        }
                        if (available.canPin) {
                            TextButton(
                                onClick = {
                                    activeChatId?.let { TdLibEngine.setMessagePinned(it, selected.id, !selected.isPinned) }
                                    selectedForActions = null
                                },
                                modifier = Modifier.fillMaxWidth().height(36.dp),
                                contentPadding = PaddingValues(horizontal = 3.dp, vertical = 0.dp)
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Icon(Icons.Default.Lock, contentDescription = null, tint = AccentColor, modifier = Modifier.size(15.dp))
                                    Text(if (selected.isPinned) localizedText(appLanguage, "Nyahpin", "Unpin") else "Pin", color = ThemeText, fontSize = 14.sp)
                                }
                            }
                        }
                        if (isGroupChat) {
                            TextButton(
                                onClick = {
                                    activeChatId?.let { chatId ->
                                        TdLibEngine.reportMessage(chatId, selected.id)
                                        android.widget.Toast.makeText(context, localizedText(appLanguage, "Menghantar laporan...", "Sending report..."), android.widget.Toast.LENGTH_SHORT).show()
                                    }
                                    selectedForActions = null
                                },
                                modifier = Modifier.fillMaxWidth().height(36.dp),
                                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 0.dp)
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Icon(Icons.Default.Flag, contentDescription = null, tint = Color(0xFFFFA726), modifier = Modifier.size(15.dp))
                                    Text(localizedText(appLanguage, "Laporkan", "Report"), color = Color(0xFFFFA726), fontSize = 14.sp)
                                }
                            }
                        }
                        if (available.canDeleteForAll || available.canDeleteForSelf) {
                            TextButton(
                                onClick = {
                                    deletingMessage = selected
                                    selectedForActions = null
                                },
                                modifier = Modifier.fillMaxWidth().height(36.dp),
                                contentPadding = PaddingValues(horizontal = 3.dp, vertical = 0.dp)
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Icon(Icons.Default.Close, contentDescription = null, tint = Color(0xFFFF8A80), modifier = Modifier.size(15.dp))
                                    Text(localizedText(appLanguage, "Padam", "Delete"), color = Color(0xFFFF8A80), fontSize = 14.sp)
                                }
                            }
                        }
                        TextButton(
                            onClick = { selectedForActions = null },
                            modifier = Modifier.fillMaxWidth().height(34.dp),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text(localizedText(appLanguage, "Tutup", "Close"), color = AccentColor, fontSize = 14.sp)
                        }
                        }
                    }
                    }
                }
            }
        }
        if (editingMessage != null) {
            AlertDialog(
                onDismissRequest = { editingMessage = null },
                containerColor = PanelColor,
                title = { Text(localizedText(appLanguage, "Edit mesej", "Edit message"), color = ThemeText) },
                text = {
                    OutlinedTextField(
                        value = editDraft,
                        onValueChange = { editDraft = it },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            cursorColor = AccentColor,
                            focusedBorderColor = AccentColor,
                            unfocusedBorderColor = MutedText
                        )
                    )
                },
                confirmButton = {
                    TextButton(onClick = {
                        editingMessage?.let { TdLibEngine.editText(it.id, editDraft) }
                        editingMessage = null
                    }) { Text(localizedText(appLanguage, "Simpan", "Save"), color = AccentColor) }
                },
                dismissButton = { TextButton(onClick = { editingMessage = null }) { Text("Batal", color = MutedText) } }
            )
        }
        if (deletingMessage != null) {
            val canDeleteForAll = messageActions?.canDeleteForAll == true
            val canDeleteForSelf = messageActions?.canDeleteForSelf == true
            fun confirmMessageDelete(forEveryone: Boolean) {
                deletingMessage?.let { target ->
                    pendingMessageRemovalIds.add(target.id)
                    chatCoroutineScope.launch {
                        val exitDuration = when (AnimationMode) { "off" -> 0L; "subtle" -> 120L; "dynamic" -> 280L; else -> 200L }
                        if (exitDuration > 0L) kotlinx.coroutines.delay(exitDuration)
                        TdLibEngine.deleteMessage(target.id, forEveryone)
                        pendingMessageRemovalIds.remove(target.id)
                    }
                }
                deletingMessage = null
            }
            AlertDialog(
                onDismissRequest = { deletingMessage = null },
                containerColor = PanelColor,
                title = { Text(localizedText(appLanguage, "Padam mesej?", "Delete message?"), color = ThemeText) },
                text = {
                    Text(
                        localizedText(appLanguage, "Pilih cara mesej ini dipadam.", "Choose how you want to delete this message."),
                        color = MutedText
                    )
                },
                confirmButton = {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        if (canDeleteForSelf) {
                            TextButton(onClick = { confirmMessageDelete(false) }) {
                                Text(localizedText(appLanguage, "Untuk saya", "For me"), color = AccentColor)
                            }
                        }
                        if (canDeleteForAll) {
                            TextButton(onClick = { confirmMessageDelete(true) }) {
                                Text(localizedText(appLanguage, "Untuk semua", "For everyone"), color = Color(0xFFFF8A80))
                            }
                        }
                    }
                },
                dismissButton = {
                    TextButton(onClick = { deletingMessage = null }) {
                        Text(localizedText(appLanguage, "Batal", "Cancel"), color = MutedText)
                    }
                }
            )
        }
        if (forwardingTo != null) {
            AlertDialog(
                onDismissRequest = { forwardingTo = null },
                containerColor = PanelColor,
                title = { Text(localizedText(appLanguage, "Forward mesej", "Forward message"), color = ThemeText) },
                text = {
                    Column {
                        Text(localizedText(appLanguage, "Pilih perbualan penerima:", "Choose a recipient chat:"), color = MutedText, fontSize = 13.sp)
                        Spacer(Modifier.height(8.dp))
                        LazyColumn(Modifier.heightIn(max = 320.dp)) {
                            items(chatList.filter { it.id != activeChatId }, key = { it.id }) { chat ->
                                Text(
                                    chat.title,
                                    Modifier.fillMaxWidth().clickable {
                                        val selected = forwardingTo
                                        val source = activeChatId
                                        if (selected != null && source != null) TdLibEngine.forwardMessage(source, selected.id, chat.id)
                                        forwardingTo = null
                                    }.padding(vertical = 13.dp, horizontal = 6.dp),
                                    color = ThemeText, fontSize = 14.sp
                                )
                                Divider(color = ThemePanelAlt)
                            }
                        }
                    }
                },
                confirmButton = { TextButton(onClick = { forwardingTo = null }) { Text(localizedText(appLanguage, "Batal", "Cancel"), color = AccentColor) } }
            )
        }
        val composerPanelAnimationDuration = when (AnimationMode) {
            "off" -> 0
            "subtle" -> 120
            "dynamic" -> 260
            else -> 190
        }
        androidx.compose.animation.AnimatedVisibility(
            visible = linkPreview != null,
            enter = androidx.compose.animation.fadeIn(tween(composerPanelAnimationDuration)) +
                androidx.compose.animation.expandVertically(tween(composerPanelAnimationDuration), expandFrom = Alignment.Top) +
                androidx.compose.animation.slideInVertically(tween(composerPanelAnimationDuration)) { -it / 5 },
            exit = androidx.compose.animation.fadeOut(tween(composerPanelAnimationDuration)) +
                androidx.compose.animation.shrinkVertically(tween(composerPanelAnimationDuration), shrinkTowards = Alignment.Top) +
                androidx.compose.animation.slideOutVertically(tween(composerPanelAnimationDuration)) { -it / 5 }
        ) {
            Row(
                Modifier.fillMaxWidth().background(ThemePanelAlt).padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(linkPreview?.siteName?.ifBlank { linkPreview?.displayUrl.orEmpty() } ?: "Pautan", color = AccentColor, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    if (includeLinkPreview) {
                        Text(linkPreview?.title?.ifBlank { "Pratonton pautan" } ?: "Pratonton pautan", color = ThemeText, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 2)
                        val description = linkPreview?.description?.text.orEmpty()
                        if (description.isNotBlank()) Text(description, color = MutedText, fontSize = 11.sp, maxLines = 2)
                    }
                    Text(linkPreview?.displayUrl.orEmpty(), color = MutedText, fontSize = 10.sp, maxLines = 1)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Switch(checked = includeLinkPreview, onCheckedChange = { includeLinkPreview = it })
                    Text(if (includeLinkPreview) "Preview" else "Tanpa", color = MutedText, fontSize = 9.sp)
                }
            }
        }
        androidx.compose.animation.AnimatedVisibility(
            visible = previewVoiceFile != null,
            enter = androidx.compose.animation.fadeIn(tween(composerPanelAnimationDuration)) +
                androidx.compose.animation.expandVertically(tween(composerPanelAnimationDuration), expandFrom = Alignment.Bottom) +
                androidx.compose.animation.slideInVertically(tween(composerPanelAnimationDuration)) { it / 5 },
            exit = androidx.compose.animation.fadeOut(tween(composerPanelAnimationDuration)) +
                androidx.compose.animation.shrinkVertically(tween(composerPanelAnimationDuration), shrinkTowards = Alignment.Bottom) +
                androidx.compose.animation.slideOutVertically(tween(composerPanelAnimationDuration)) { it / 5 }
        ) {
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 6.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(ThemePanelAlt)
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val voicePreviewPath = previewVoiceFile?.absolutePath.orEmpty()
                VoiceRecordingPreview(
                    path = voicePreviewPath,
                    duration = previewVoiceDuration,
                    waveform = previewVoiceWaveform,
                    onSend = {
                        val file = previewVoiceFile
                        if (file != null && file.exists()) {
                            TdLibEngine.sendVoice(file.absolutePath, previewVoiceDuration.coerceAtLeast(1), previewVoiceWaveform)
                            previewVoiceFile = null
                            previewVoiceDuration = 0
                            previewVoiceWaveform = emptyList()
                        }
                    },
                    onDelete = {
                        previewVoiceFile?.delete()
                        previewVoiceFile = null
                        previewVoiceDuration = 0
                        previewVoiceWaveform = emptyList()
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        }
        val replyPanelAnimationDuration = when (AnimationMode) {
            "off" -> 0
            "subtle" -> 120
            "dynamic" -> 260
            else -> 190
        }
        androidx.compose.animation.AnimatedVisibility(
            visible = replyingTo != null,
            enter = androidx.compose.animation.fadeIn(tween(replyPanelAnimationDuration)) +
                androidx.compose.animation.expandVertically(tween(replyPanelAnimationDuration), expandFrom = Alignment.Top) +
                androidx.compose.animation.slideInVertically(tween(replyPanelAnimationDuration)) { -it / 5 },
            exit = androidx.compose.animation.fadeOut(tween(replyPanelAnimationDuration)) +
                androidx.compose.animation.shrinkVertically(tween(replyPanelAnimationDuration), shrinkTowards = Alignment.Top) +
                androidx.compose.animation.slideOutVertically(tween(replyPanelAnimationDuration)) { -it / 5 }
        ) {
            Row(
                Modifier.fillMaxWidth().background(ThemePanelAlt).padding(horizontal = 14.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(localizedText(appLanguage, "Membalas mesej", "Replying to message"), color = AccentColor, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(replyingTo?.text ?: "", color = ThemeText, fontSize = 12.sp, maxLines = 1)
                }
                TextButton(onClick = { replyingTo = null }) {
                    Text("Batal", color = MutedText)
                }
            }
        }
        if (showChecklistDialog) {
            AlertDialog(
                onDismissRequest = { showChecklistDialog = false },
                title = { Text(localizedText(appLanguage, "Senarai semak", "Checklist"), color = ThemeText) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            localizedText(appLanguage, "Masukkan satu tugasan pada setiap baris. Senarai akan dihantar sebagai mesej.", "Enter one task per line. The checklist will be sent as a message."),
                            color = MutedText,
                            fontSize = 13.sp
                        )
                        OutlinedTextField(
                            value = checklistDraft,
                            onValueChange = { checklistDraft = it.take(4000) },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 3,
                            maxLines = 8,
                            placeholder = { Text("Contoh: Beli barang\nSiapkan kerja\nHantar laporan") }
                        )
                    }
                },
                confirmButton = {
                    TextButton(
                        enabled = checklistDraft.lines().any { it.isNotBlank() },
                        onClick = {
                            val items = checklistDraft.lines().map { it.trim() }.filter { it.isNotEmpty() }
                            val checklist = items.joinToString("\n") { "☐ $it" }
                            draft = if (draft.isBlank()) checklist else draft.trimEnd() + "\n" + checklist
                            showChecklistDialog = false
                        }
                    ) { Text(localizedText(appLanguage, "Masukkan", "Insert"), color = AccentColor) }
                },
                dismissButton = {
                    TextButton(onClick = { showChecklistDialog = false }) {
                        Text(localizedText(appLanguage, "Batal", "Cancel"), color = MutedText)
                    }
                },
                containerColor = ThemePanelAlt
            )
        }
        if (showArticleLinkDialog) {
            AlertDialog(
                onDismissRequest = { showArticleLinkDialog = false },
                title = { Text(localizedText(appLanguage, "Kongsi artikel", "Share article"), color = ThemeText) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            localizedText(appLanguage, "Masukkan pautan laman web. Preview tajuk dan maklumat pautan akan dipaparkan sebelum dihantar.", "Paste a webpage link. The link title and preview details will appear before sending."),
                            color = MutedText,
                            fontSize = 13.sp
                        )
                        OutlinedTextField(
                            value = articleUrlDraft,
                            onValueChange = { articleUrlDraft = it.take(2048) },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            label = { Text(localizedText(appLanguage, "Pautan artikel", "Article URL")) },
                            placeholder = { Text("https://example.com/article") }
                        )
                    }
                },
                confirmButton = {
                    TextButton(
                        enabled = articleUrlDraft.trim().isNotBlank(),
                        onClick = {
                            val rawUrl = articleUrlDraft.trim()
                            val articleUrl = if (rawUrl.startsWith("https://", true) || rawUrl.startsWith("http://", true)) rawUrl else "https://" + rawUrl
                            draft = if (draft.isBlank()) articleUrl else draft.trimEnd() + "\n" + articleUrl
                            includeLinkPreview = true
                            showArticleLinkDialog = false
                        }
                    ) { Text(localizedText(appLanguage, "Seterusnya", "Next"), color = AccentColor) }
                },
                dismissButton = {
                    TextButton(onClick = { showArticleLinkDialog = false }) {
                        Text(localizedText(appLanguage, "Batal", "Cancel"), color = MutedText)
                    }
                },
                containerColor = PanelColor,
                titleContentColor = ThemeText,
                textContentColor = ThemeText
            )
        }
        if (showPollVotersDialog) {
            AlertDialog(
                onDismissRequest = { showPollVotersDialog = false },
                title = { Text(localizedText(appLanguage, "Pengundi: $selectedPollOptionName", "Voters: $selectedPollOptionName"), color = ThemeText) },
                text = {
                    Column(
                        Modifier.fillMaxWidth().heightIn(max = 360.dp).verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        when {
                            pollVotersLoading -> Text(localizedText(appLanguage, "Memuatkan senarai pengundi...", "Loading voters..."), color = MutedText)
                            pollVotersError.isNotBlank() -> Text(pollVotersError, color = MutedText)
                            pollVoters.isEmpty() -> Text(localizedText(appLanguage, "Belum ada pengundi untuk pilihan ini.", "No voters for this option yet."), color = MutedText)
                            else -> {
                                pollVoters.forEach { voter ->
                                    Row(
                                        Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Box(
                                            Modifier.size(34.dp).clip(CircleShape).background(AccentColor.copy(alpha = 0.16f)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(voter.name.take(1).uppercase(), color = AccentColor, fontWeight = FontWeight.Bold)
                                        }
                                        Text(voter.name, color = ThemeText, fontSize = 13.sp)
                                    }
                                }
                                if (pollVotersHasMore || pollVotersLoading) {
                                    TextButton(
                                        onClick = {
                                            selectedPollChatId?.let { chatId ->
                                                selectedPollMessageId?.let { messageId ->
                                                    TdLibEngine.loadPollVoters(chatId, messageId, selectedPollOptionId, true)
                                                }
                                            }
                                        },
                                        enabled = !pollVotersLoading && pollVotersHasMore,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            if (pollVotersLoading) localizedText(appLanguage, "Memuatkan...", "Loading...") else localizedText(appLanguage, "Muat lagi pengundi", "Load more voters"),
                                            color = AccentColor
                                        )
                                    }
                                }
                            }
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = { showPollVotersDialog = false }) {
                        Text(localizedText(appLanguage, "Tutup", "Close"), color = AccentColor)
                    }
                },
                containerColor = PanelColor,
                titleContentColor = ThemeText,
                textContentColor = ThemeText
            )
        }
        if (showBotUsersPicker) {
            val botContacts by TdLibEngine.contactsState
            val botContactsLoading by TdLibEngine.contactsLoadingState
            AlertDialog(
                onDismissRequest = { showBotUsersPicker = false; botSelectedUserIds.clear() },
                title = { Text(localizedText(appLanguage, "Pilih kenalan", "Select users"), color = ThemeText) },
                text = {
                    Column(Modifier.fillMaxWidth().heightIn(max = 420.dp)) {
                        Text(
                            localizedText(appLanguage, "Pilih sehingga $botUsersMaxQuantity pengguna.", "Select up to $botUsersMaxQuantity users."),
                            color = MutedText, fontSize = 12.sp
                        )
                        if (botContactsLoading) {
                            CircularProgressIndicator(Modifier.padding(16.dp), color = AccentColor)
                        } else if (botContacts.isEmpty()) {
                            Text(localizedText(appLanguage, "Tiada kenalan Telegram tersedia.", "No Telegram contacts available."), color = MutedText, modifier = Modifier.padding(vertical = 16.dp))
                        } else {
                            LazyColumn(Modifier.heightIn(max = 350.dp)) {
                                items(botContacts, key = { it.userId }) { contact ->
                                    val checked = botSelectedUserIds.contains(contact.userId)
                                    Row(
                                        Modifier.fillMaxWidth().clickable {
                                            if (checked) botSelectedUserIds.remove(contact.userId)
                                            else if (botSelectedUserIds.size < botUsersMaxQuantity) botSelectedUserIds.add(contact.userId)
                                        }.padding(vertical = 7.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Checkbox(
                                            checked = checked,
                                            onCheckedChange = { value ->
                                                if (value && !checked && botSelectedUserIds.size < botUsersMaxQuantity) botSelectedUserIds.add(contact.userId)
                                                else if (!value) botSelectedUserIds.remove(contact.userId)
                                            }
                                        )
                                        Text(contact.name, color = ThemeText, fontSize = 14.sp)
                                    }
                                }
                            }
                        }
                    }
                },
                confirmButton = {
                    TextButton(
                        enabled = botSelectedUserIds.isNotEmpty() && !botContactsLoading,
                        onClick = {
                            TdLibEngine.shareBotRequestedUsers(botUsersMessageId, botUsersButtonId, botSelectedUserIds.toList())
                            showBotUsersPicker = false
                            botSelectedUserIds.clear()
                        }
                    ) { Text(localizedText(appLanguage, "Kongsi", "Share")) }
                },
                dismissButton = { TextButton(onClick = { showBotUsersPicker = false; botSelectedUserIds.clear() }) { Text(localizedText(appLanguage, "Batal", "Cancel")) } },
                containerColor = PanelColor,
                titleContentColor = ThemeText,
                textContentColor = ThemeText
            )
        }
        if (showBotChatPicker) {
            val eligibleBotChats = chatList.filter { if (botChatRequiresChannel) it.isChannel else it.isGroup }
            AlertDialog(
                onDismissRequest = { showBotChatPicker = false },
                title = { Text(if (botChatRequiresChannel) localizedText(appLanguage, "Pilih channel", "Select a channel") else localizedText(appLanguage, "Pilih kumpulan", "Select a group"), color = ThemeText) },
                text = {
                    if (eligibleBotChats.isEmpty()) {
                        Text(if (botChatRequiresChannel) localizedText(appLanguage, "Tiada channel tersedia dalam senarai chat.", "No channels available in the chat list.") else localizedText(appLanguage, "Tiada kumpulan tersedia dalam senarai chat.", "No groups available in the chat list."), color = MutedText)
                    } else {
                        LazyColumn(Modifier.heightIn(max = 380.dp)) {
                            items(eligibleBotChats, key = { it.id }) { item ->
                                Row(
                                    Modifier.fillMaxWidth().clickable {
                                        TdLibEngine.shareBotRequestedChat(botChatMessageId, botChatButtonId, item.id)
                                        showBotChatPicker = false
                                    }.padding(vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(item.title, color = ThemeText, fontSize = 14.sp)
                                }
                            }
                        }
                    }
                },
                confirmButton = {},
                dismissButton = { TextButton(onClick = { showBotChatPicker = false }) { Text(localizedText(appLanguage, "Tutup", "Close")) } },
                containerColor = PanelColor,
                titleContentColor = ThemeText,
                textContentColor = ThemeText
            )
        }
        if (showBotCallbackPassword) {
            AlertDialog(
                onDismissRequest = { showBotCallbackPassword = false; botCallbackPassword = "" },
                title = { Text("Pengesahan Bot", color = ThemeText) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Bot ini memerlukan kata laluan 2-Step Verification Telegram. Masukkan kata laluan dalam ruang ini sahaja.", color = MutedText, fontSize = 13.sp)
                        OutlinedTextField(
                            value = botCallbackPassword,
                            onValueChange = { botCallbackPassword = it },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            visualTransformation = PasswordVisualTransformation(),
                            label = { Text("Kata laluan 2-Step Verification") }
                        )
                    }
                },
                confirmButton = {
                    TextButton(enabled = botCallbackPassword.isNotBlank(), onClick = {
                        TdLibEngine.pressBotInlineButtonWithPassword(botCallbackChatId, botCallbackMessageId, botCallbackData, botCallbackPassword)
                        showBotCallbackPassword = false
                        botCallbackPassword = ""
                    }) { Text("Teruskan") }
                },
                dismissButton = { TextButton(onClick = { showBotCallbackPassword = false; botCallbackPassword = "" }) { Text("Batal") } },
                containerColor = PanelColor,
                titleContentColor = ThemeText,
                textContentColor = ThemeText
            )
        }
        if (showCreatePoll) {
            AlertDialog(
                onDismissRequest = { showCreatePoll = false; botPollForceRegular = false; botPollForceQuiz = false },
                title = { Text(localizedText(appLanguage, "Cipta Poll / Undian", "Create Poll"), color = ThemeText) },
                text = {
                    Column(
                        modifier = Modifier.fillMaxWidth().heightIn(max = 440.dp).verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(9.dp)
                    ) {
                        OutlinedTextField(
                            value = pollQuestionDraft,
                            onValueChange = { pollQuestionDraft = it.take(255) },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text(localizedText(appLanguage, "Soalan", "Question")) }
                        )
                        pollAnswerDrafts.forEachIndexed { index, answer ->
                            OutlinedTextField(
                                value = answer,
                                onValueChange = { pollAnswerDrafts[index] = it.take(100) },
                                modifier = Modifier.fillMaxWidth(),
                                label = { Text(localizedText(appLanguage, "Pilihan ${index + 1}", "Option ${index + 1}")) },
                                singleLine = true
                            )
                        }
                        if (pollIsQuiz) {
                            Text(localizedText(appLanguage, "Pilih jawapan yang betul", "Select the correct answer"), color = ThemeText, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                            pollAnswerDrafts.forEachIndexed { index, answer ->
                                Row(Modifier.fillMaxWidth().clickable { pollCorrectOption = index }, verticalAlignment = Alignment.CenterVertically) {
                                    RadioButton(selected = pollCorrectOption == index, onClick = { pollCorrectOption = index })
                                    Text(answer.ifBlank { localizedText(appLanguage, "Pilihan ${index + 1}", "Option ${index + 1}") }, color = ThemeText, fontSize = 13.sp)
                                }
                            }
                            OutlinedTextField(value = pollExplanationDraft, onValueChange = { pollExplanationDraft = it.take(200) }, modifier = Modifier.fillMaxWidth(), label = { Text(localizedText(appLanguage, "Penjelasan (pilihan)", "Explanation (optional)")) })
                        }
                        TextButton(enabled = pollAnswerDrafts.size < 10, onClick = { pollAnswerDrafts.add("") }) {
                            Text(localizedText(appLanguage, "+ Tambah pilihan", "+ Add option"))
                        }
                        if (!botPollForceRegular && !botPollForceQuiz) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(checked = pollIsQuiz, onCheckedChange = { pollIsQuiz = it; if (it) pollMultipleAnswers = false })
                                Text(localizedText(appLanguage, "Mod kuiz", "Quiz mode"), color = ThemeText, fontSize = 13.sp)
                            }
                        } else {
                            Text(
                                if (botPollForceQuiz) localizedText(appLanguage, "Bot meminta undian mod kuiz.", "Bot requested a quiz poll.") else localizedText(appLanguage, "Bot meminta undian biasa.", "Bot requested a regular poll."),
                                color = MutedText, fontSize = 12.sp
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = pollMultipleAnswers, enabled = !pollIsQuiz, onCheckedChange = { pollMultipleAnswers = it })
                            Text(localizedText(appLanguage, "Benarkan beberapa jawapan", "Allow multiple answers"), color = ThemeText, fontSize = 13.sp)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = pollAnonymous, onCheckedChange = { pollAnonymous = it })
                            Text(localizedText(appLanguage, "Undian tanpa nama", "Anonymous poll"), color = ThemeText, fontSize = 13.sp)
                        }
                        Text(
                            localizedText(appLanguage, "Jika dimatikan, nama pengundi akan kelihatan kepada ahli chat.", "When disabled, voters' names will be visible to chat members."),
                            color = MutedText, fontSize = 11.sp
                        )
                    }
                },
                confirmButton = {
                    TextButton(
                        enabled = pollQuestionDraft.isNotBlank() && pollAnswerDrafts.count { it.isNotBlank() } >= 2,
                        onClick = {
                            TdLibEngine.sendPoll(pollQuestionDraft, pollAnswerDrafts.toList(), pollMultipleAnswers, pollAnonymous, pollIsQuiz, pollCorrectOption.coerceIn(0, pollAnswerDrafts.lastIndex), pollExplanationDraft)
                            showCreatePoll = false
                            pollIsQuiz = false
                            botPollForceRegular = false
                            botPollForceQuiz = false
                            pollCorrectOption = 0
                            pollExplanationDraft = ""
                        }
                    ) { Text(localizedText(appLanguage, "Hantar", "Send")) }
                },
                dismissButton = { TextButton(onClick = { showCreatePoll = false; botPollForceRegular = false; botPollForceQuiz = false }) { Text(localizedText(appLanguage, "Batal", "Cancel")) } },
                containerColor = PanelColor,
                titleContentColor = ThemeText,
                textContentColor = ThemeText
            )
        }
        Column(Modifier.fillMaxWidth().background(PanelColor)) {
            AnimatedVisibility(visible = showEmojiPicker, enter = fadeIn() + expandVertically(), exit = fadeOut() + shrinkVertically()) {
                val emojiCategories = listOf(
                    localizedText(appLanguage, "Muka", "Smileys") to listOf("😀","😃","😄","😁","😆","😅","😂","🤣","😊","😇","🙂","🙃","😉","😍","🥰","😘","😋","😎","🤩","🥳","😭","😢","🥺","😡","🤔","🤗","🤭","🫡","😴","🤤","😱","🤯"),
                    localizedText(appLanguage, "Haiwan", "Animals") to listOf("🐶","🐱","🐭","🐹","🐰","🦊","🐻","🐼","🐨","🐯","🦁","🐮","🐷","🐸","🐵","🐔","🐧","🐦","🦆","🦉","🦋","🐝","🐢","🐍","🦖","🐬","🐳","🦈","🐘","🦒","🦄","🐴"),
                    localizedText(appLanguage, "Isyarat", "Gestures") to listOf("👍","👎","👏","🙌","🙏","🤝","💪","🫶","👋","👌","✌️","🤞","🤟","🤘","🤙","☝️","👇","👆","✋","🖐️","🤚","👊","✊","🤛","🤜","🫰","🫵","💅","🙏🏻","👏🏻"),
                    localizedText(appLanguage, "Hati", "Hearts") to listOf("❤️","🧡","💛","💚","💙","💜","🖤","🤍","🤎","💔","❣️","💕","💞","💓","💗","💖","💘","💝","💟","♥️"),
                    localizedText(appLanguage, "Alam", "Nature") to listOf("🔥","✨","🌹","🌸","🌺","🌻","🌼","💐","🍀","🌿","🌱","🌴","🌳","🌙","☀️","⭐","🌈","❄️","☁️","🌊"),
                    localizedText(appLanguage, "Makanan", "Food") to listOf("🍎","🍊","🍋","🍉","🍇","🍓","🍒","🥭","🍍","🥑","🍕","🍔","🍟","🌭","🍿","🍩","🍰","☕","🧋","🍜"),
                    localizedText(appLanguage, "Aktiviti", "Activities") to listOf("⚽","🏀","🏈","⚾","🎾","🏐","🏓","🏸","🥊","🥋","🎯","🎮","🎲","🎸","🎹","🥁","🎤","🎧","🏆","🚴","🏃","🏊","🧘","🏋️"),
                    localizedText(appLanguage, "Simbol", "Symbols") to listOf("🎉","🎊","💯","💡","🎵","🎶","🚀","🎁","🏆","📌","❤️‍🔥","✅","❌","⭐","🔔","💬","📷","💎","✉️","♻️","⚠️","🔒"),
                    localizedText(appLanguage, "Terbaru", "Recent") to recentEmojis
                )
                val emojiSearchTerms = mapOf(
                    "senyum" to listOf("😀","😃","😄","😁","😊","🙂"), "smile" to listOf("😀","😃","😄","😁","😊","🙂"),
                    "ketawa" to listOf("😂","🤣","😆","😅"), "laugh" to listOf("😂","🤣","😆","😅"),
                    "sedih" to listOf("😭","😢","🥺"), "cry" to listOf("😭","😢","🥺"),
                    "marah" to listOf("😡","🤬"), "angry" to listOf("😡","🤬"),
                    "love" to listOf("❤️","😍","🥰","😘","💕","💖"), "cinta" to listOf("❤️","😍","🥰","😘","💕","💖"),
                    "kucing" to listOf("🐱"), "cat" to listOf("🐱"), "anjing" to listOf("🐶"), "dog" to listOf("🐶"),
                    "monyet" to listOf("🐵"), "monkey" to listOf("🐵"), "beruang" to listOf("🐻"), "bear" to listOf("🐻"),
                    "makan" to listOf("🍎","🍕","🍔","🍟","🍜"), "food" to listOf("🍎","🍕","🍔","🍟","🍜"),
                    "bola" to listOf("⚽","🏀","🏈","⚾"), "sport" to listOf("⚽","🏀","🏈","⚾"),
                    "api" to listOf("🔥"), "fire" to listOf("🔥"), "bunga" to listOf("🌹","🌸","🌺","🌻"), "flower" to listOf("🌹","🌸","🌺","🌻"),
                    "kereta" to listOf("🚗"), "car" to listOf("🚗"), "kapal terbang" to listOf("✈️"), "airplane" to listOf("✈️"),
                    "hati" to listOf("❤️","🧡","💛","💚","💙","💜","🖤","🤍","🤎"), "heart" to listOf("❤️","🧡","💛","💚","💙","💜","🖤","🤍","🤎")
                )
                val searchKey = emojiSearchQuery.trim().lowercase(Locale.ROOT)
                val searchResults = if (searchKey.isBlank()) emptyList() else
                    emojiSearchTerms.filterKeys { it.contains(searchKey) }.values.flatten().distinct()
                        .ifEmpty { emojiCategories.flatMap { it.second }.filter { it.contains(searchKey) } }
                val safeCategory = selectedEmojiCategory.coerceIn(0, emojiCategories.lastIndex)
                Column(
                    Modifier.fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 8.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(ThemePanelAlt)
                        .padding(8.dp)
                ) {
                    OutlinedTextField(
                        value = emojiSearchQuery,
                        onValueChange = { emojiSearchQuery = it },
                        modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp, max = 54.dp),
                        singleLine = true,
                        placeholder = { Text(localizedText(appLanguage, "Cari emoji", "Search emoji"), fontSize = 13.sp, color = MutedText) },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = MutedText, modifier = Modifier.size(18.dp)) },
                        trailingIcon = {
                            if (emojiSearchQuery.isNotBlank()) {
                                IconButton(onClick = { emojiSearchQuery = "" }) {
                                    Icon(Icons.Default.Close, contentDescription = localizedText(appLanguage, "Padam carian", "Clear search"), tint = MutedText)
                                }
                            }
                        },
                        textStyle = androidx.compose.ui.text.TextStyle(fontSize = 14.sp, color = ThemeText),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AccentColor,
                            unfocusedBorderColor = ThemeOutline,
                            cursorColor = AccentColor
                        )
                    )
                    Spacer(Modifier.height(6.dp))
                    if (emojiSearchQuery.isBlank()) {
                        Row(
                            Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            emojiCategories.forEachIndexed { index, category ->
                                Text(
                                    category.first,
                                    color = if (safeCategory == index) AccentColor else MutedText,
                                    fontSize = 11.sp,
                                    fontWeight = if (safeCategory == index) FontWeight.Bold else FontWeight.Normal,
                                    modifier = Modifier.clip(RoundedCornerShape(10.dp))
                                        .background(if (safeCategory == index) AccentColor.copy(alpha = 0.12f) else Color.Transparent)
                                        .clickable { selectedEmojiCategory = index }
                                        .padding(horizontal = 10.dp, vertical = 7.dp)
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    val visibleEmojis = if (emojiSearchQuery.isBlank()) emojiCategories[safeCategory].second else searchResults
                    if (emojiSearchQuery.isBlank() && safeCategory == emojiCategories.lastIndex && visibleEmojis.isEmpty()) {
                        Text(
                            localizedText(appLanguage, "Emoji yang digunakan akan muncul di sini.", "Recently used emoji will appear here."),
                            color = MutedText,
                            fontSize = 12.sp,
                            modifier = Modifier.fillMaxWidth().padding(vertical = 20.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                    Column(
                        Modifier.fillMaxWidth().heightIn(max = 190.dp)
                            .pointerInput(safeCategory, emojiCategories.size, emojiSearchQuery) {
                                if (emojiSearchQuery.isBlank()) {
                                    var dragDistance = 0f
                                    detectHorizontalDragGestures(
                                        onHorizontalDrag = { change, amount ->
                                            change.consume()
                                            dragDistance += amount
                                        },
                                        onDragEnd = {
                                            if (dragDistance < -55f) selectedEmojiCategory = (safeCategory + 1) % emojiCategories.size
                                            else if (dragDistance > 55f) selectedEmojiCategory = (safeCategory - 1 + emojiCategories.size) % emojiCategories.size
                                            dragDistance = 0f
                                        }
                                    )
                                }
                            }
                            .verticalScroll(rememberScrollState())
                    ) {
                        visibleEmojis.chunked(8).forEach { emojiRow ->
                            Row(
                                Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceAround
                            ) {
                                emojiRow.forEach { emoji ->
                                    Text(
                                        emoji,
                                        fontSize = 25.sp,
                                        modifier = Modifier.size(40.dp).clickable {
                                            recentEmojis = (listOf(emoji) + recentEmojis.filterNot { it == emoji }).take(32)
                                            draft += emoji
                                            draftUserEdited = true
                                            showEmojiPicker = false
                                        },
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                }
            }
            AnimatedVisibility(visible = showStickerPicker && !showAttachmentMenu, enter = fadeIn() + expandVertically(), exit = fadeOut() + shrinkVertically()) {
                Column(
                    Modifier.fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(ThemePanelAlt)
                        .padding(8.dp)
                ) {
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text(localizedText(appLanguage, "Sticker Telegram", "Telegram stickers"), color = ThemeText, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                        IconButton(
                            onClick = { showStickerPickerExpanded = !showStickerPickerExpanded },
                            modifier = Modifier.size(36.dp).clip(CircleShape)
                                .background(AccentColor.copy(alpha = 0.14f))
                        ) {
                            Icon(
                                imageVector = if (showStickerPickerExpanded) Icons.Default.KeyboardArrowDown else Icons.Default.KeyboardArrowUp,
                                contentDescription = if (showStickerPickerExpanded) localizedText(appLanguage, "Kecilkan panel sticker", "Collapse sticker panel") else localizedText(appLanguage, "Besarkan panel sticker", "Expand sticker panel"),
                                tint = AccentColor
                            )
                        }
                        TextButton(onClick = {
                            showTrendingStickerSets = !showTrendingStickerSets
                            if (showTrendingStickerSets && trendingStickerSets.isEmpty()) TdLibEngine.loadTrendingStickerSets()
                        }) {
                            Text(localizedText(appLanguage, "Teroka", "Explore"), color = AccentColor, fontSize = 11.sp)
                        }
                        if (stickersLoading) CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = AccentColor)
                        TextButton(onClick = {
                            if (showTrendingStickerSets) TdLibEngine.loadTrendingStickerSets() else TdLibEngine.loadInstalledStickers()
                        }) {
                            Text(localizedText(appLanguage, "Muat semula", "Refresh"), color = AccentColor, fontSize = 11.sp)
                        }
                    }
                    if (showTrendingStickerSets) {
                        if (trendingStickersLoading) {
                            Row(Modifier.fillMaxWidth().padding(14.dp), horizontalArrangement = Arrangement.Center) {
                                CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp, color = AccentColor)
                            }
                        } else if (trendingStickerSets.isEmpty()) {
                            Text(localizedText(appLanguage, "Tiada sticker popular ditemui.", "No trending sticker packs found."), color = MutedText, fontSize = 12.sp, modifier = Modifier.padding(12.dp))
                        } else {
                            Column(Modifier.fillMaxWidth().heightIn(max = if (showStickerPickerExpanded) 440.dp else 220.dp).verticalScroll(rememberScrollState())) {
                                trendingStickerSets.forEach { set ->
                                    Row(
                                        Modifier.fillMaxWidth().clickable { if (!set.installed) TdLibEngine.installStickerSet(set.setId) }.padding(horizontal = 8.dp, vertical = 9.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        StickerSetCoverPreview(set)
                                        Column(Modifier.weight(1f)) {
                                            Text(set.title, color = ThemeText, fontSize = 13.sp, maxLines = 1)
                                            Text("${set.size} ${localizedText(appLanguage, "sticker", "stickers")}", color = MutedText, fontSize = 10.sp)
                                        }
                                        Text(
                                            if (set.installed) localizedText(appLanguage, "Dipasang", "Added") else localizedText(appLanguage, "Tambah", "Add"),
                                            color = if (set.installed) MutedText else AccentColor,
                                            fontSize = 11.sp
                                        )
                                    }
                                    Divider(color = ThemeDivider, thickness = 0.5.dp)
                                }
                            }
                        }
                    } else if (stickerRows.isEmpty() && favoriteStickerRows.isEmpty() && !stickersLoading) {
                        Text(
                            localizedText(appLanguage, "Belum ada sticker dipasang. Tambah sticker pack dalam Telegram dahulu.", "No installed sticker packs. Add a sticker pack in Telegram first."),
                            color = MutedText,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(vertical = 12.dp)
                        )
                    } else {
                        val stickerSetTitles = stickerRows.map { it.setTitle }.filter { it.isNotBlank() }.distinct()
                        val visibleStickerRows = when (selectedStickerSet) {
                            "__favorites__" -> favoriteStickerRows
                            else -> stickerRows.filter { selectedStickerSet.isBlank() || it.setTitle == selectedStickerSet }
                        }
                        if (stickerSetTitles.size > 1 || favoriteStickerRows.isNotEmpty()) {
                            Row(
                                Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                val stickerTabs = buildList {
                                    if (favoriteStickerRows.isNotEmpty()) add("⭐ Favorites" to "__favorites__")
                                    add(localizedText(appLanguage, "Semua", "All") to "")
                                    stickerSetTitles.forEach { add(it to it) }
                                }
                                stickerTabs.forEach { (label, key) ->
                                    val selected = selectedStickerSet == key
                                    Text(
                                        label,
                                        color = if (selected) AccentColor else MutedText,
                                        fontSize = 11.sp,
                                        maxLines = 1,
                                        modifier = Modifier.clip(RoundedCornerShape(10.dp))
                                            .background(if (selected) AccentColor.copy(alpha = 0.14f) else Color.Transparent)
                                            .clickable { selectedStickerSet = key }
                                            .padding(horizontal = 10.dp, vertical = 7.dp)
                                    )
                                }
                            }
                            Spacer(Modifier.height(6.dp))
                        }
                        LazyColumn(
                            modifier = Modifier.fillMaxWidth().heightIn(max = if (showStickerPickerExpanded) 440.dp else 220.dp)
                                .pointerInput(selectedStickerSet, stickerSetTitles) {
                                    if (stickerSetTitles.size > 1) {
                                        var dragDistance = 0f
                                        detectHorizontalDragGestures(
                                            onHorizontalDrag = { change, amount ->
                                                change.consume()
                                                dragDistance += amount
                                            },
                                            onDragEnd = {
                                                val currentIndex = if (selectedStickerSet.isBlank()) 0 else stickerSetTitles.indexOf(selectedStickerSet).plus(1).coerceAtLeast(0)
                                                val lastIndex = stickerSetTitles.size
                                                val nextIndex = when {
                                                    dragDistance < -55f -> (currentIndex + 1).coerceAtMost(lastIndex)
                                                    dragDistance > 55f -> (currentIndex - 1).coerceAtLeast(0)
                                                    else -> currentIndex
                                                }
                                                selectedStickerSet = if (nextIndex == 0) "" else stickerSetTitles[nextIndex - 1]
                                                dragDistance = 0f
                                            }
                                        )
                                    }
                                }
                        ) {
                            items(visibleStickerRows.chunked(4)) { stickerRow ->
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                                    stickerRow.forEach { sticker ->
                                        Box(
                                            Modifier.size(68.dp).clip(RoundedCornerShape(10.dp))
                                                .combinedClickable(
                                                    onClick = {
                                                        TdLibEngine.sendSticker(sticker)
                                                        showStickerPicker = false
                                                        showStickerPickerExpanded = false
                                                    },
                                                    onLongClick = { TdLibEngine.toggleFavoriteSticker(sticker) }
                                                ).padding(4.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            LaunchedEffect(sticker.fileId, sticker.path) {
                                                if (sticker.path.isNullOrBlank()) TdLibEngine.downloadSticker(sticker)
                                            }
                                            val stickerBitmap by produceState<android.graphics.Bitmap?>(initialValue = null, sticker.path) {
                                                value = if (sticker.path.isNullOrBlank() || sticker.format == "webm" || sticker.format == "tgs") null
                                                else withContext(Dispatchers.IO) { BitmapFactory.decodeFile(sticker.path) }
                                            }
                                            // LazyColumn keeps only visible sticker tiles composed, so real animated
                                            // previews can be shown without creating players for the entire pack.
                                            when {
                                                sticker.path.isNullOrBlank() -> CircularProgressIndicator(
                                                    modifier = Modifier.size(20.dp),
                                                    strokeWidth = 2.dp,
                                                    color = AccentColor
                                                )
                                                sticker.format == "webm" -> AnimatedWebmStickerPreview(sticker.path)
                                                sticker.format == "tgs" -> AnimatedTgsStickerPreview(sticker.path)
                                                stickerBitmap != null -> Image(
                                                    bitmap = stickerBitmap!!.asImageBitmap(),
                                                    contentDescription = sticker.emoji,
                                                    modifier = Modifier.fillMaxSize(),
                                                    contentScale = ContentScale.Fit
                                                )
                                                else -> Text(sticker.emoji.ifBlank { "🎨" }, fontSize = 27.sp, textAlign = TextAlign.Center)
                                            }
                                        }
                                    }
                                    repeat((4 - stickerRow.size).coerceAtLeast(0)) { Spacer(Modifier.size(68.dp)) }
                                }
                            }
                        }
                    }
                }
            }
            AnimatedVisibility(visible = showAttachmentMenu, enter = fadeIn() + expandVertically(), exit = fadeOut() + shrinkVertically()) {
                Row(
                    Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 6.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    @Composable fun AttachmentAction(emoji: String, label: String, action: () -> Unit) {
                        Column(
                            modifier = Modifier.width(42.dp).clip(RoundedCornerShape(12.dp)).clickable { action() }.padding(vertical = 2.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Box(Modifier.size(32.dp).background(ThemePanelAlt, CircleShape), contentAlignment = Alignment.Center) {
                                Text(emoji, fontSize = 18.sp)
                            }
                            Text(label, color = ThemeText, fontSize = 8.sp, maxLines = 1)
                        }
                    }
                    AttachmentAction("🖼️", localizedText(appLanguage, "Galeri", "Gallery")) { showAttachmentMenu = false; mediaPicker.launch("image/*") }
                    AttachmentAction("📁", localizedText(appLanguage, "Fail", "File")) { showAttachmentMenu = false; documentPicker.launch(arrayOf("*/*")) }
                    AttachmentAction("📍", localizedText(appLanguage, "Lokasi", "Location")) {
                        showAttachmentMenu = false
                        locationPermissionLauncher.launch(arrayOf(
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                        ))
                    }
                    AttachmentAction("📰", localizedText(appLanguage, "Artikel", "Article")) {
                        showAttachmentMenu = false
                        articleUrlDraft = ""
                        showArticleLinkDialog = true
                    }
                    AttachmentAction("📊", localizedText(appLanguage, "Undian", "Poll")) {
                        showAttachmentMenu = false
                        pollQuestionDraft = ""
                        pollAnswerDrafts.clear()
                        pollAnswerDrafts.addAll(listOf("", ""))
                        pollMultipleAnswers = false
                        pollAnonymous = true
                        showCreatePoll = true
                    }
                    AttachmentAction("☑️", localizedText(appLanguage, "Senarai semak", "Checklist")) {
                        showAttachmentMenu = false
                        checklistDraft = ""
                        showChecklistDialog = true
                    }
                    AttachmentAction("👤", localizedText(appLanguage, "Kenalan", "Contact")) {
                        showAttachmentMenu = false
                        if (androidx.core.content.ContextCompat.checkSelfPermission(
                                context, Manifest.permission.READ_CONTACTS
                            ) == PackageManager.PERMISSION_GRANTED
                        ) {
                            contactPicker.launch(null)
                        } else {
                            contactPermissionLauncher.launch(Manifest.permission.READ_CONTACTS)
                        }
                    }
                    AttachmentAction("🎵", localizedText(appLanguage, "Muzik", "Music")) { showAttachmentMenu = false; mediaPicker.launch("audio/*") }
                }
            }
            AnimatedVisibility(visible = showBotCommands && botCommands.isNotEmpty() && !showAttachmentMenu, enter = fadeIn() + expandVertically(), exit = fadeOut() + shrinkVertically()) {
                Column(
                    Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp)
                        .clip(RoundedCornerShape(12.dp)).background(ThemePanelAlt).padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text("Arahan bot", color = MutedText, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                    botCommands.forEach { botCommand ->
                        Row(
                            Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp))
                                .clickable {
                                    if (botCommand.command.equals("start", true)) TdLibEngine.sendBotStart()
                                    else TdLibEngine.sendBotCommand("/" + botCommand.command)
                                    showBotCommands = false
                                }.padding(horizontal = 8.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("/" + botCommand.command, color = AccentColor, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            if (botCommand.description.isNotBlank()) {
                                Text(botCommand.description, color = MutedText, fontSize = 11.sp, modifier = Modifier.padding(start = 10.dp), maxLines = 1)
                            }
                        }
                    }
                }
            }
            AnimatedVisibility(visible = !showAttachmentMenu, enter = fadeIn() + expandVertically(), exit = fadeOut() + shrinkVertically()) {
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (botCommands.isNotEmpty()) {
                    AnimatedPressIconButton(onClick = {
                        showBotCommands = !showBotCommands
                        if (showBotCommands) { showEmojiPicker = false; showAttachmentMenu = false }
                    }, modifier = Modifier.size(34.dp)) {
                        Text("☷", color = if (showBotCommands) AccentColor else ThemeText, fontSize = 22.sp)
                    }
                }
                AnimatedPressIconButton(onClick = {
                    showEmojiPicker = !showEmojiPicker
                    if (showEmojiPicker) {
                        showStickerPicker = false
                        showAttachmentMenu = false
                    }
                }, modifier = Modifier.size(38.dp)) {
                    Text("😊", fontSize = 23.sp)
                }
                AnimatedPressIconButton(onClick = {
                    showStickerPicker = !showStickerPicker
                    if (showStickerPicker) {
                        showEmojiPicker = false
                        showAttachmentMenu = false
                        TdLibEngine.loadInstalledStickers()
                        TdLibEngine.loadFavoriteStickers()
                    }
                }, modifier = Modifier.size(38.dp)) {
                    Text("🎭", fontSize = 22.sp)
                }
            OutlinedTextField(
                value = draft,
                onValueChange = {
                    draft = it
                    draftUserEdited = true
                    if (it.isNotBlank()) TdLibEngine.sendTypingAction()
                },
                modifier = Modifier.weight(1f),
                placeholder = { Text(localizedText(appLanguage, "Mesej...", "Message..."), color = MutedText) },
                maxLines = 4,
                trailingIcon = {
                    if (isBotChat && botReplyKeyboardRows.isNotEmpty()) {
                        AnimatedPressIconButton(
                            onClick = { showBotReplyKeyboard = !showBotReplyKeyboard },
                            modifier = Modifier.size(34.dp)
                        ) {
                            Icon(
                                Icons.Default.KeyboardArrowUp,
                                contentDescription = if (showBotReplyKeyboard) "Sembunyikan papan kekunci bot" else "Buka papan kekunci bot",
                                tint = if (showBotReplyKeyboard) AccentColor else MutedText,
                                modifier = Modifier.graphicsLayer { rotationZ = if (showBotReplyKeyboard) 180f else 0f }
                            )
                        }
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    disabledTextColor = MutedText,
                    cursorColor = AccentColor,
                    focusedBorderColor = AccentColor,
                    unfocusedBorderColor = ThemeOutline,
                    focusedContainerColor = ThemePanelAlt,
                    unfocusedContainerColor = ThemePanelAlt
                )
            )

                AnimatedPressIconButton(onClick = { showAttachmentMenu = !showAttachmentMenu }, modifier = Modifier.size(40.dp)) {
                    Icon(Icons.Default.AttachFile, contentDescription = "Lampiran", tint = if (showAttachmentMenu) AccentColor else ThemeText)
                }
            if (isRecordingLocked) {
                Row(
                    modifier = Modifier.padding(end = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    AnimatedPressIconButton(
                        onClick = { finishVoiceRecording(cancelled = true) },
                        modifier = Modifier.size(42.dp)
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Batal rakaman", tint = Color(0xFFFF6B6B))
                    }
                    AnimatedPressIconButton(
                        onClick = { pauseOrResumeVoiceRecording() },
                        modifier = Modifier.size(42.dp)
                    ) {
                        Icon(
                            if (isRecordingPaused) Icons.Default.PlayArrow else Icons.Default.Pause,
                            contentDescription = if (isRecordingPaused) "Sambung rakaman" else "Jeda rakaman",
                            tint = AccentColor
                        )
                    }
                    AnimatedPressIconButton(
                        onClick = { finishVoiceRecording(cancelled = false) },
                        modifier = Modifier.size(42.dp)
                            .background(AccentColor, CircleShape)
                    ) {
                        Icon(Icons.Default.Send, contentDescription = "Hantar rakaman", tint = Color.White)
                    }
                }
            } else {
                Box(
                    modifier = Modifier.size(48.dp)
                        .clip(CircleShape)
                        .graphicsLayer { translationX = -animatedCancelProgress * 18f; scaleX = 1f + animatedCancelProgress * 0.12f; scaleY = 1f + animatedCancelProgress * 0.12f }
                        .background(if (isRecording) Color(0x33FF6B6B).copy(alpha = 0.35f + animatedCancelProgress * 0.65f) else ThemePanelAlt)
                        .pointerInput(isRecordingLocked) {
                            awaitEachGesture {
                                val down = awaitFirstDown(requireUnconsumed = false)
                                if (context.checkSelfPermission(Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
                                    startVoiceRecording()
                                    var dragX = 0f
                                    var dragY = 0f
                                    var cancelRecording = false
                                    var lockRecording = false
                                    cancelSwipeProgress = 0f
                                    lockSwipeProgress = 0f
                                    while (true) {
                                        val event = awaitPointerEvent()
                                        val change = event.changes.firstOrNull { it.id == down.id } ?: break
                                        val delta = change.positionChange()
                                        dragX += delta.x
                                        dragY += delta.y
                                        lockSwipeProgress = (-dragY / 110f).coerceIn(0f, 1f)
                                        cancelSwipeProgress = (-dragX / 110f).coerceIn(0f, 1f)
                                        if (dragY < -85f) {
                                            lockRecording = true
                                            isRecordingLocked = true
                                        }
                                        if (dragX < -72f) cancelRecording = true
                                        if (!change.pressed) break
                                        change.consume()
                                    }
                                    if (isRecording && !lockRecording) finishVoiceRecording(cancelRecording)
                                    cancelSwipeProgress = 0f
                                    lockSwipeProgress = 0f
                                } else {
                                    microphonePermission.launch(Manifest.permission.RECORD_AUDIO)
                                }
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Mic,
                        contentDescription = "Tekan dan tahan untuk rakam; leret ke atas untuk kunci",
                        tint = if (isRecording) Color(0xFFFF6B6B) else AccentColor
                    )
                    if (isRecording && animatedLockProgress > 0.01f) {
                        Icon(
                            Icons.Default.KeyboardArrowUp,
                            contentDescription = "Anak panah kunci rakaman",
                            tint = AccentColor.copy(alpha = animatedLockProgress),
                            modifier = Modifier
                                .align(Alignment.Center)
                                .offset(y = (-animatedLockProgress * 24f).dp)
                                .size(25.dp)
                        )
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopCenter)
                                .offset(y = (-22).dp)
                                .size(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Default.LockOpen,
                                contentDescription = "Kunci terbuka",
                                tint = AccentColor.copy(alpha = 1f - animatedLockProgress),
                                modifier = Modifier.size(21.dp)
                            )
                            Icon(
                                Icons.Default.Lock,
                                contentDescription = "Kunci tertutup",
                                tint = AccentColor.copy(alpha = animatedLockProgress),
                                modifier = Modifier.size(21.dp)
                            )
                        }
                    }
                }
            }
            if (isRecording) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text(
                        (if (isRecordingPaused) "Ⅱ PAUSE" else "● REC") + " %02d:%02d".format(recordingElapsedSeconds / 60, recordingElapsedSeconds % 60),
                        color = Color(0xFFFF6B6B),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Row(
                        modifier = Modifier.height(26.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        // Sampel baharu di kanan; bar lama bergerak ke kiri.
                        recordingWaveform.forEach { level ->
                            Box(
                                Modifier.width(3.dp)
                                    .height((5f + level * 19f).dp)
                                    .clip(CircleShape)
                                    .background(AccentColor)
                            )
                        }
                    }
                    Text(
                        if (isRecordingPaused) "Rakaman dijeda" else if (animatedCancelProgress >= 0.65f) "Lepas untuk batal" else if (animatedLockProgress >= 0.45f) "Lepas untuk kunci" else "Leret ↑ untuk kunci · Batal ←",
                        color = if (isRecordingPaused) AccentColor else if (animatedCancelProgress >= 0.65f) Color(0xFFFF6B6B) else if (animatedLockProgress >= 0.45f) AccentColor else MutedText,
                        fontSize = 10.sp,
                        fontWeight = if (animatedCancelProgress >= 0.65f) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }

                if (!isRecording) {
                    if (draft.isNotBlank()) {
                        AnimatedPressIconButton(
                            onClick = {
                                TdLibEngine.sendText(draft, replyingTo?.id, includeLinkPreview)
                                draft = ""
                                                     activeChatId?.let { draftPrefs.edit().remove("chat_$it").apply() }
                                                     replyingTo = null
                            },
                            onLongClick = {
                                val now = java.util.Calendar.getInstance()
                                android.app.DatePickerDialog(
                                    appContext,
                                    { _, year, month, day ->
                                        val chosen = java.util.Calendar.getInstance().apply {
                                            set(java.util.Calendar.YEAR, year)
                                            set(java.util.Calendar.MONTH, month)
                                            set(java.util.Calendar.DAY_OF_MONTH, day)
                                        }
                                        android.app.TimePickerDialog(
                                            appContext,
                                            { _, hour, minute ->
                                                chosen.set(java.util.Calendar.HOUR_OF_DAY, hour)
                                                chosen.set(java.util.Calendar.MINUTE, minute)
                                                chosen.set(java.util.Calendar.SECOND, 0)
                                                chosen.set(java.util.Calendar.MILLISECOND, 0)
                                                val sendAt = (chosen.timeInMillis / 1000L).toInt()
                                                if (sendAt <= System.currentTimeMillis() / 1000L) {
                                                    TdLibEngine.messageErrorState.value = "Pilih masa yang akan datang."
                                                } else {
                                                    TdLibEngine.sendText(draft, replyingTo?.id, includeLinkPreview, sendAt)
                                                    activeChatId?.let { chatId ->
                                                        TdLibEngine.loadScheduledMessages(chatId) { loaded ->
                                                            if (activeChatId == chatId) scheduledMessages = loaded
                                                        }
                                                    }
                                                    draft = ""
                                                     activeChatId?.let { draftPrefs.edit().remove("chat_$it").apply() }
                                                     replyingTo = null
                                                }
                                            },
                                            now.get(java.util.Calendar.HOUR_OF_DAY),
                                            now.get(java.util.Calendar.MINUTE),
                                            true
                                        ).show()
                                    },
                                    now.get(java.util.Calendar.YEAR),
                                    now.get(java.util.Calendar.MONTH),
                                    now.get(java.util.Calendar.DAY_OF_MONTH)
                                ).apply {
                                    datePicker.minDate = System.currentTimeMillis()
                                }.show()
                            },
                            modifier = Modifier.size(42.dp).background(AccentColor, CircleShape)
                        ) {
                            Icon(Icons.Default.Send, contentDescription = "Hantar (tekan lama untuk jadual)", tint = Color.White)
                        }
                    }
                    AnimatedVisibility(
                        visible = scheduledMessages.isNotEmpty(),
                        enter = fadeIn(),
                        exit = fadeOut()
                    ) {
                        AnimatedPressIconButton(
                            onClick = {
                                val chatId = activeChatId
                                if (chatId != null) {
                                    TdLibEngine.loadScheduledMessages(chatId) { loaded ->
                                        scheduledMessages = loaded
                                        showScheduledMessages = true
                                    }
                                }
                            },
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                Icons.Default.Schedule,
                                contentDescription = localizedText(appLanguage, "Mesej berjadual", "Scheduled messages"),
                                tint = AccentColor,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }
            }
            }
            AnimatedVisibility(visible = isBotChat && showBotReplyKeyboard && botReplyKeyboardRows.isNotEmpty() && !showAttachmentMenu, enter = fadeIn() + expandVertically(), exit = fadeOut() + shrinkVertically()) {
                Column(
                    Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 0.dp)
                        .clip(RoundedCornerShape(10.dp)).background(ThemePanelAlt).padding(0.dp),
                    verticalArrangement = Arrangement.spacedBy(0.dp)
                ) {
                    botReplyKeyboardRows.forEach { buttonRow ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(0.dp)) {
                            buttonRow.forEach { botButton ->
                                Surface(
                                    onClick = { TdLibEngine.sendBotKeyboardText(botButton.text) },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(8.dp),
                                    color = ThemePanelAlt,
                                    border = BorderStroke(1.dp, ThemeOutline)
                                ) {
                                    Text(
                                        botButton.text,
                                        modifier = Modifier.fillMaxWidth().padding(horizontal = 6.dp, vertical = 8.dp),
                                        color = AccentColor,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    if (showScheduledMessages) {
        AlertDialog(
            onDismissRequest = { showScheduledMessages = false },
            title = { Text(localizedText(appLanguage, "Mesej Berjadual", "Scheduled Messages"), color = ThemeText) },
            text = {
                if (scheduledMessages.isEmpty()) {
                    Text(localizedText(appLanguage, "Tiada mesej berjadual dalam chat ini.", "No scheduled messages in this chat."), color = MutedText)
                } else {
                    Column(
                        modifier = Modifier.fillMaxWidth().heightIn(max = 420.dp).verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        scheduledMessages.forEach { scheduled ->
                            val body = (scheduled.content as? TdApi.MessageText)?.text?.text
                                ?: localizedText(appLanguage, "Mesej berjadual", "Scheduled message")
                            val sendDate = (scheduled.schedulingState as? TdApi.MessageSchedulingStateSendAtDate)?.sendDate
                            Column(
                                modifier = Modifier.fillMaxWidth().background(ThemePanelAlt, RoundedCornerShape(12.dp)).padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(7.dp)
                            ) {
                                Text(body, color = ThemeText, fontSize = 14.sp)
                                Text(
                                    if (sendDate != null) SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(Date(sendDate.toLong() * 1000L))
                                    else localizedText(appLanguage, "Apabila penerima online", "When recipient is online"),
                                    color = MutedText,
                                    fontSize = 11.sp
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    TextButton(onClick = {
                                        val chatId = activeChatId
                                        if (chatId != null) {
                                            TdLibEngine.sendScheduledMessageNow(chatId, scheduled.id) {
                                                TdLibEngine.loadScheduledMessages(chatId) { scheduledMessages = it }
                                            }
                                        }
                                    }) {
                                        Text(localizedText(appLanguage, "Hantar sekarang", "Send now"), color = AccentColor, fontSize = 12.sp)
                                    }
                                    TextButton(onClick = {
                                        val chatId = activeChatId
                                        if (chatId != null) {
                                            TdLibEngine.deleteScheduledMessage(chatId, scheduled.id) {
                                                TdLibEngine.loadScheduledMessages(chatId) { scheduledMessages = it }
                                            }
                                        }
                                    }) {
                                        Text(localizedText(appLanguage, "Padam", "Delete"), color = Color(0xFFFF6B6B), fontSize = 12.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showScheduledMessages = false }) {
                    Text(localizedText(appLanguage, "Tutup", "Close"), color = AccentColor)
                }
            },
            containerColor = PanelColor,
            titleContentColor = ThemeText,
            textContentColor = ThemeText
        )
    }
    if (voiceCall != null) {
        val active = voiceCall!!
        var cameraEnabled by remember(active.id) { mutableStateOf(true) }
        val remoteVideoAvailable by TdLibEngine.remoteVideoAvailableState
        val remoteRenderer = remember(active.id) { mutableStateOf<TextureViewRenderer?>(null) }
        var speakerEnabled by remember(active.id) { mutableStateOf(false) }
        val audioManager = remember(context) {
            context.getSystemService(android.content.Context.AUDIO_SERVICE) as AudioManager
        }
        LaunchedEffect(active.id, active.connected, speakerEnabled) {
            if (active.connected) {
                audioManager.mode = AudioManager.MODE_IN_COMMUNICATION
                @Suppress("DEPRECATION")
                audioManager.isSpeakerphoneOn = speakerEnabled
            }
        }
        DisposableEffect(active.id) {
            val previousMode = audioManager.mode
            @Suppress("DEPRECATION")
            val previousSpeaker = audioManager.isSpeakerphoneOn
            onDispose {
                @Suppress("DEPRECATION")
                audioManager.isSpeakerphoneOn = previousSpeaker
                audioManager.mode = previousMode
                remoteRenderer.value?.let { renderer ->
                    TdLibEngine.attachRemoteVideoRenderer(null)
                    renderer.release()
                    remoteRenderer.value = null
                }
            }
        }
        var callElapsedSeconds by remember(active.id) { mutableIntStateOf(0) }
        LaunchedEffect(active.id, active.connected) {
            if (active.connected) {
                val connectedAt = SystemClock.elapsedRealtime()
                while (true) {
                    callElapsedSeconds = ((SystemClock.elapsedRealtime() - connectedAt) / 1000L).toInt()
                    delay(1000)
                }
            } else {
                callElapsedSeconds = 0
            }
        }
        val callDuration = String.format(
            Locale.getDefault(),
            "%02d:%02d",
            callElapsedSeconds / 60,
            callElapsedSeconds % 60
        )
        if (active.isVideo && active.connected) {
            Dialog(
                onDismissRequest = { },
                properties = DialogProperties(usePlatformDefaultWidth = false)
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = RoundedCornerShape(0.dp),
                    color = Color.Black
                ) {
                    Box(Modifier.fillMaxSize()) {
                        AndroidView(
                            factory = { viewContext ->
                                TextureViewRenderer(viewContext).apply {
                                    setEnableHardwareScaler(true)
                                    setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FILL)
                                    init(JavaVideoCapturerModule.getSharedEGLContext(), null)
                                    remoteRenderer.value = this
                                    TdLibEngine.attachRemoteVideoRenderer(this)
                                }
                            },
                            modifier = Modifier.fillMaxSize(),
                            update = { renderer ->
                                if (remoteRenderer.value !== renderer) {
                                    remoteRenderer.value = renderer
                                    TdLibEngine.attachRemoteVideoRenderer(renderer)
                                }
                            }
                        )
                        if (!remoteVideoAvailable) {
                            Box(
                                Modifier.fillMaxSize().background(AppBackground),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(localizedText(appLanguage, "Menunggu video penerima...", "Waiting for recipient video..."), color = ThemeText, fontSize = 14.sp)
                            }
                        }
                        Column(
                            modifier = Modifier.fillMaxSize().padding(horizontal = 14.dp, vertical = 22.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                Modifier.fillMaxWidth()
                                    .clip(RoundedCornerShape(18.dp))
                                    .background(Color.Black.copy(alpha = 0.48f))
                                    .padding(horizontal = 16.dp, vertical = 12.dp)
                            ) {
                                Text(title.ifBlank { localizedText(appLanguage, "Pengguna Telegram", "Telegram user") }, color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
                                Text(localizedText(appLanguage, "Panggilan video  •  $callDuration", "Video call  •  $callDuration"), color = ThemeText.copy(alpha = 0.82f), fontSize = 13.sp)
                                if (voiceCallError.isNotBlank()) {
                                    Text(voiceCallError, color = Color(0xFFFF8A80), fontSize = 12.sp)
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth()
                                    .clip(RoundedCornerShape(28.dp))
                                    .background(Color.Black.copy(alpha = 0.58f))
                                    .padding(horizontal = 5.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    AnimatedPressIconButton(
                                        onClick = {
                                            voiceMuted = !voiceMuted
                                            TdLibEngine.setVoiceCallMuted(voiceMuted)
                                        },
                                        modifier = Modifier.size(50.dp).clip(CircleShape)
                                            .background(if (voiceMuted) AccentColor else ThemePanelAlt)
                                    ) {
                                        Icon(if (voiceMuted) Icons.Default.MicOff else Icons.Default.Mic, contentDescription = localizedText(appLanguage, "Mikrofon", "Microphone"), tint = Color.White)
                                    }
                                    Text(if (voiceMuted) localizedText(appLanguage, "Mikrofon ditutup", "Mic off") else localizedText(appLanguage, "Senyapkan", "Mute"), color = ThemeText, fontSize = 10.sp)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    AnimatedPressIconButton(
                                        onClick = { speakerEnabled = !speakerEnabled },
                                        modifier = Modifier.size(50.dp).clip(CircleShape)
                                            .background(if (speakerEnabled) AccentColor else ThemePanelAlt)
                                    ) {
                                        Icon(Icons.Default.VolumeUp, contentDescription = localizedText(appLanguage, "Pembesar suara", "Speaker"), tint = Color.White)
                                    }
                                    Text(localizedText(appLanguage, "Pembesar suara", "Speaker"), color = ThemeText, fontSize = 10.sp)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    AnimatedPressIconButton(
                                        onClick = {
                                            cameraEnabled = !cameraEnabled
                                            TdLibEngine.setVoiceCallCameraEnabled(cameraEnabled)
                                        },
                                        modifier = Modifier.size(50.dp).clip(CircleShape)
                                            .background(if (cameraEnabled) ThemePanelAlt else AccentColor)
                                    ) {
                                        Icon(if (cameraEnabled) Icons.Default.Videocam else Icons.Default.VideocamOff, contentDescription = localizedText(appLanguage, "Kamera", "Camera"), tint = Color.White)
                                    }
                                    Text(if (cameraEnabled) localizedText(appLanguage, "Kamera", "Camera") else localizedText(appLanguage, "Kamera ditutup", "Camera off"), color = ThemeText, fontSize = 10.sp)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    AnimatedPressIconButton(
                                        onClick = { TdLibEngine.switchVoiceCallCamera() },
                                        modifier = Modifier.size(50.dp).clip(CircleShape).background(ThemePanelAlt)
                                    ) {
                                        Icon(Icons.Default.FlipCameraAndroid, contentDescription = localizedText(appLanguage, "Tukar kamera", "Switch camera"), tint = Color.White)
                                    }
                                    Text(localizedText(appLanguage, "Tukar", "Switch"), color = ThemeText, fontSize = 10.sp)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    AnimatedPressIconButton(
                                        onClick = {
                                            TdLibEngine.endVoiceCall()
                                            voiceMuted = false
                                        },
                                        modifier = Modifier.size(50.dp).clip(CircleShape).background(Color(0xFFD94343))
                                    ) {
                                        Icon(Icons.Default.CallEnd, contentDescription = localizedText(appLanguage, "Tamatkan panggilan", "End call"), tint = Color.White)
                                    }
                                    Text(localizedText(appLanguage, "Tamat", "End"), color = ThemeText, fontSize = 10.sp)
                                }
                            }
                        }
                    }
                }
            }
        } else {
        Dialog(onDismissRequest = { }) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                color = PanelColor,
                tonalElevation = 8.dp
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        if (!active.outgoing && !active.connected) {
                            if (active.isVideo) localizedText(appLanguage, "PANGGILAN VIDEO MASUK", "INCOMING VIDEO CALL") else localizedText(appLanguage, "PANGGILAN SUARA MASUK", "INCOMING VOICE CALL")
                        } else if (active.connected) {
                            if (active.isVideo) localizedText(appLanguage, "PANGGILAN VIDEO", "VIDEO CALL") else localizedText(appLanguage, "PANGGILAN SUARA", "VOICE CALL")
                        } else if (active.isVideo) localizedText(appLanguage, "MEMANGGIL VIDEO", "CALLING VIDEO") else localizedText(appLanguage, "MEMANGGIL", "CALLING"),
                        color = AccentColor,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp
                    )
                    Box(
                        modifier = Modifier.size(104.dp).clip(CircleShape).background(ThemeSelected),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            title.trim().take(1).uppercase().ifBlank { "?" },
                            color = ThemeText,
                            fontSize = 42.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        title.ifBlank { localizedText(appLanguage, "Pengguna Telegram", "Telegram user") },
                        color = ThemeText,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1
                    )
                    Text(
                        if (active.connected) localizedText(appLanguage, "Disambungkan", "Connected") else active.status,
                        color = if (active.connected) Color(0xFF69E39A) else MutedText,
                        fontSize = 14.sp
                    )
                    if (active.connected) {
                        if (active.isVideo) {
                            Box(Modifier.fillMaxWidth().height(220.dp).clip(RoundedCornerShape(16.dp)).background(Color.Black), contentAlignment = Alignment.Center) {
                                AndroidView(
                                    factory = { viewContext ->
                                        TextureViewRenderer(viewContext).apply {
                                            setEnableHardwareScaler(true)
                                            setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT)
                                            init(JavaVideoCapturerModule.getSharedEGLContext(), null)
                                            remoteRenderer.value = this
                                            TdLibEngine.attachRemoteVideoRenderer(this)
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth().height(220.dp),
                                    update = { renderer ->
                                        if (remoteRenderer.value !== renderer) {
                                            remoteRenderer.value = renderer
                                            TdLibEngine.attachRemoteVideoRenderer(renderer)
                                        }
                                    }
                                )
                                if (!remoteVideoAvailable) Text(localizedText(appLanguage, "Menunggu video penerima...", "Waiting for recipient video..."), color = ThemeText, fontSize = 13.sp)
                            }
                        }
                        Text(
                            callDuration,
                            color = ThemeText,
                            fontSize = 34.sp,
                            fontWeight = FontWeight.Light,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                AnimatedPressIconButton(
                                    onClick = {
                                        voiceMuted = !voiceMuted
                                        TdLibEngine.setVoiceCallMuted(voiceMuted)
                                    },
                                    modifier = Modifier.size(58.dp).clip(CircleShape)
                                        .background(if (voiceMuted) AccentColor else ThemePanelAlt)
                                ) {
                                    Icon(
                                        if (voiceMuted) Icons.Default.MicOff else Icons.Default.Mic,
                                        contentDescription = if (voiceMuted) localizedText(appLanguage, "Hidupkan mikrofon", "Unmute microphone") else localizedText(appLanguage, "Senyapkan mikrofon", "Mute microphone"),
                                        tint = Color.White
                                    )
                                }
                                Text(if (voiceMuted) localizedText(appLanguage, "Mikrofon ditutup", "Mic off") else localizedText(appLanguage, "Senyapkan", "Mute"), color = MutedText, fontSize = 12.sp)
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                AnimatedPressIconButton(
                                    onClick = { speakerEnabled = !speakerEnabled },
                                    modifier = Modifier.size(58.dp).clip(CircleShape)
                                        .background(if (speakerEnabled) AccentColor else ThemePanelAlt)
                                ) {
                                    Icon(
                                        Icons.Default.VolumeUp,
                                        contentDescription = if (speakerEnabled) localizedText(appLanguage, "Tutup pembesar suara", "Turn speaker off") else localizedText(appLanguage, "Pembesar suara", "Speaker"),
                                        tint = Color.White
                                    )
                                }
                                Text(if (speakerEnabled) localizedText(appLanguage, "Pembesar suara hidup", "Speaker on") else localizedText(appLanguage, "Pembesar suara", "Speaker"), color = MutedText, fontSize = 12.sp)
                            }
                            if (active.isVideo) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    AnimatedPressIconButton(onClick = {
                                        cameraEnabled = !cameraEnabled
                                        TdLibEngine.setVoiceCallCameraEnabled(cameraEnabled)
                                    }, modifier = Modifier.size(58.dp).clip(CircleShape).background(if (cameraEnabled) AccentColor else ThemePanelAlt)) {
                                        Icon(if (cameraEnabled) Icons.Default.Videocam else Icons.Default.VideocamOff, contentDescription = localizedText(appLanguage, "Kamera", "Camera"), tint = Color.White)
                                    }
                                    Text(if (cameraEnabled) localizedText(appLanguage, "Kamera hidup", "Camera on") else localizedText(appLanguage, "Kamera ditutup", "Camera off"), color = MutedText, fontSize = 12.sp)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    AnimatedPressIconButton(onClick = { TdLibEngine.switchVoiceCallCamera() }, modifier = Modifier.size(58.dp).clip(CircleShape).background(ThemePanelAlt)) {
                                        Icon(Icons.Default.FlipCameraAndroid, contentDescription = localizedText(appLanguage, "Tukar kamera", "Switch camera"), tint = Color.White)
                                    }
                                    Text("Tukar", color = MutedText, fontSize = 12.sp)
                                }
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                AnimatedPressIconButton(
                                    onClick = {
                                        TdLibEngine.endVoiceCall()
                                        voiceMuted = false
                                    },
                                    modifier = Modifier.size(58.dp).clip(CircleShape)
                                        .background(Color(0xFFD94343))
                                ) {
                                    Icon(Icons.Default.CallEnd, contentDescription = localizedText(appLanguage, "Tamatkan panggilan", "End call"), tint = Color.White)
                                }
                                Text("Tamat", color = MutedText, fontSize = 12.sp)
                            }
                        }
                    } else if (!active.outgoing) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(top = 18.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                AnimatedPressIconButton(
                                    onClick = { TdLibEngine.declineVoiceCall() },
                                    modifier = Modifier.size(64.dp).clip(CircleShape).background(Color(0xFFD94343))
                                ) {
                                    Icon(Icons.Default.CallEnd, contentDescription = localizedText(appLanguage, "Tolak panggilan", "Decline call"), tint = Color.White)
                                }
                                Text(localizedText(appLanguage, "Tolak", "Decline"), color = MutedText, fontSize = 12.sp)
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                AnimatedPressIconButton(
                                    onClick = {
                                        callPermissionAction = "accept"
                                        if (active.isVideo) {
                                            val audioGranted = context.checkSelfPermission(Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
                                            val cameraGranted = context.checkSelfPermission(Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
                                            if (audioGranted && cameraGranted) TdLibEngine.acceptVoiceCall()
                                            else callVideoPermission.launch(arrayOf(Manifest.permission.RECORD_AUDIO, Manifest.permission.CAMERA))
                                        } else if (context.checkSelfPermission(Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
                                            TdLibEngine.acceptVoiceCall()
                                        } else {
                                            callMicrophonePermission.launch(Manifest.permission.RECORD_AUDIO)
                                        }
                                    },
                                    modifier = Modifier.size(64.dp).clip(CircleShape).background(Color(0xFF20A464))
                                ) {
                                    Icon(Icons.Default.Call, contentDescription = localizedText(appLanguage, "Jawab panggilan", "Answer call"), tint = Color.White)
                                }
                                Text(localizedText(appLanguage, "Jawab", "Answer"), color = MutedText, fontSize = 12.sp)
                            }
                        }
                    } else {
                        AnimatedPressIconButton(
                            onClick = { TdLibEngine.endVoiceCall() },
                            modifier = Modifier.padding(top = 18.dp).size(64.dp).clip(CircleShape).background(Color(0xFFD94343))
                        ) {
                            Icon(Icons.Default.CallEnd, contentDescription = localizedText(appLanguage, "Batalkan panggilan", "Cancel call"), tint = Color.White)
                        }
                        Text(localizedText(appLanguage, "Batal", "Cancel"), color = MutedText, fontSize = 12.sp)
                    }
                    if (voiceCallError.isNotBlank()) {
                        Text(voiceCallError, color = Color(0xFFFF8A80), fontSize = 12.sp)
                    }
                }
            }
        }
    }
    if (voiceCallError.isNotBlank() && voiceCall == null) {
        Text(voiceCallError, Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 4.dp), color = Color(0xFFFF8A80), fontSize = 12.sp)
        }
    }
}


@Composable
private fun NotificationAutoAnswer(
    callId: Int?,
    voiceCall: TelegramVoiceCall?,
    onHandled: () -> Unit
) {
    val context = LocalContext.current
    var handledCallId by remember { mutableStateOf<Int?>(null) }
    var permissionAction by remember { mutableStateOf("accept") }
    val microphonePermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) TdLibEngine.acceptVoiceCall()
        else TdLibEngine.voiceCallErrorState.value = "Kebenaran mikrofon diperlukan untuk panggilan suara."
    }
    val videoPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        if (permissions[Manifest.permission.RECORD_AUDIO] == true &&
            permissions[Manifest.permission.CAMERA] == true
        ) {
            TdLibEngine.acceptVoiceCall()
        } else {
            TdLibEngine.voiceCallErrorState.value = "Kebenaran kamera dan mikrofon diperlukan untuk panggilan video."
        }
    }

    LaunchedEffect(callId, voiceCall?.id) {
        val active = voiceCall
        if (callId != null && handledCallId != callId &&
            active != null && active.id.toInt() == callId &&
            !active.outgoing && !active.connected
        ) {
            handledCallId = callId
            onHandled()
            val audioGranted = context.checkSelfPermission(Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
            if (active.isVideo) {
                val cameraGranted = context.checkSelfPermission(Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
                if (audioGranted && cameraGranted) TdLibEngine.acceptVoiceCall()
                else videoPermission.launch(arrayOf(Manifest.permission.RECORD_AUDIO, Manifest.permission.CAMERA))
            } else if (audioGranted) {
                TdLibEngine.acceptVoiceCall()
            } else {
                microphonePermission.launch(Manifest.permission.RECORD_AUDIO)
            }
        }
    }
}

private val ContactAvatarPalette = listOf(
    Color(0xFF4DA3FF), Color(0xFF26BFA6), Color(0xFFAB7CFF),
    Color(0xFFFF9B54), Color(0xFFEF6FAE), Color(0xFF55B9D8),
    Color(0xFF8BC34A), Color(0xFFE5B84B), Color(0xFF7189F5),
    Color(0xFFEC7063), Color(0xFF26A69A), Color(0xFFBA68C8)
)

private fun contactAvatarColor(userId: Long): Color =
    ContactAvatarPalette[Math.floorMod(userId, ContactAvatarPalette.size.toLong()).toInt()]

@Composable
@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
private fun ColumnScope.ContactsScreen(appLanguage: String, onContactClick: (TelegramContactRow) -> Unit) {
    val contactContext = LocalContext.current
    val contacts by TdLibEngine.contactsState
    val loading by TdLibEngine.contactsLoadingState
    val error by TdLibEngine.contactsErrorState
    var query by remember { mutableStateOf("") }
    var showAddDialog by remember { mutableStateOf(false) }
    var newContactName by remember { mutableStateOf("") }
    var newContactLastName by remember { mutableStateOf("") }
    var newContactPhone by remember { mutableStateOf("") }
    var addContactBusy by remember { mutableStateOf(false) }
    var addContactMessage by remember { mutableStateOf("") }
    var selectedContactIds by remember { mutableStateOf<Set<Long>>(emptySet()) }
    var showDeleteContactsConfirm by remember { mutableStateOf(false) }
    var deletingContacts by remember { mutableStateOf(false) }
    fun toggleContactSelection(contact: TelegramContactRow) {
        selectedContactIds = if (contact.userId in selectedContactIds) selectedContactIds - contact.userId else selectedContactIds + contact.userId
    }
    val filtered = remember(contacts, query) {
        if (query.isBlank()) contacts
        else contacts.filter { it.name.contains(query, true) || it.username.contains(query, true) }
    }
    val displayAddContactMessage = if (appLanguage == "en") when {
        addContactMessage == "Nama dan nombor telefon perlu diisi." -> "Name and phone number are required."
        addContactMessage == "Kenalan berjaya ditambah." -> "Contact added successfully."
        addContactMessage == "TDLib belum bersedia." -> "TDLib is not ready."
        addContactMessage.startsWith("Gagal tambah kenalan") -> addContactMessage.replaceFirst("Gagal tambah kenalan", "Failed to add contact")
        else -> addContactMessage
    } else addContactMessage
    Box(Modifier.fillMaxWidth().weight(1f)) {
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            if (selectedContactIds.isNotEmpty()) {
                AnimatedPressIconButton(onClick = { selectedContactIds = emptySet() }) {
                    Icon(Icons.Default.Close, contentDescription = localizedText(appLanguage, "Batal pilihan", "Cancel selection"), tint = ThemeText)
                }
                Text("${selectedContactIds.size} dipilih", color = ThemeText, fontSize = 17.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(start = 8.dp))
                Spacer(Modifier.weight(1f))
                AnimatedPressIconButton(onClick = { showDeleteContactsConfirm = true }) {
                    Icon(Icons.Default.Delete, contentDescription = localizedText(appLanguage, "Padam kenalan dipilih", "Delete selected contacts"), tint = Color(0xFFFF7777))
                }
            } else {
                Text(localizedText(appLanguage, "Kenalan Telegram", "Telegram Contacts"), color = ThemeText, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.weight(1f))
                AnimatedPressIconButton(onClick = { TdLibEngine.loadContacts() }) {
                    Icon(Icons.Default.Refresh, contentDescription = localizedText(appLanguage, "Muat semula kenalan", "Refresh contacts"), tint = AccentColor)
                }
            }
        }
        OutlinedTextField(
            value = query, onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
            singleLine = true, placeholder = { Text(localizedText(appLanguage, "Cari kenalan...", "Search contacts..."), color = MutedText) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = MutedText) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = AccentColor,
                focusedBorderColor = AccentColor,
                unfocusedBorderColor = ThemeOutline,
                focusedContainerColor = ThemePanelAlt,
                unfocusedContainerColor = ThemePanelAlt
            )
        )
        when {
            loading && contacts.isEmpty() -> Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = AccentColor)
            }
            error.isNotBlank() && contacts.isEmpty() -> Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                Text(error, color = Color(0xFFFF8A80), modifier = Modifier.padding(20.dp))
            }
            contacts.isEmpty() -> Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                Text(localizedText(appLanguage, "Tiada kenalan Telegram ditemui.", "No Telegram contacts found."), color = MutedText)
            }
            filtered.isEmpty() -> Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                Text(localizedText(appLanguage, "Tiada kenalan sepadan.", "No matching contacts."), color = MutedText)
            }
            else -> LazyColumn(Modifier.fillMaxWidth().weight(1f)) {
                items(filtered, key = { it.userId }) { contact ->
                    val contactAnimationDuration = when (AnimationMode) {
                        "off" -> 0
                        "subtle" -> 110
                        "dynamic" -> 240
                        else -> 170
                    }
                    androidx.compose.animation.AnimatedVisibility(
                        visible = true,
                        enter = androidx.compose.animation.fadeIn(tween(contactAnimationDuration)) +
                            androidx.compose.animation.slideInVertically(tween(contactAnimationDuration)) { it / 5 } +
                            androidx.compose.animation.expandVertically(tween(contactAnimationDuration)),
                        exit = androidx.compose.animation.fadeOut(tween(contactAnimationDuration)) +
                            androidx.compose.animation.shrinkVertically(tween(contactAnimationDuration))
                    ) {
                        Column(
                            Modifier.fillMaxWidth()
                                .animateItemPlacement(animationSpec = tween(contactAnimationDuration))
                                .animateContentSize(animationSpec = tween(contactAnimationDuration))
                        ) {
                            Row(
                                Modifier.fillMaxWidth()
                                    .background(if (contact.userId in selectedContactIds) AccentColor.copy(alpha = 0.14f) else Color.Transparent)
                                    .combinedClickable(
                                        onClick = { if (selectedContactIds.isNotEmpty()) toggleContactSelection(contact) else onContactClick(contact) },
                                        onLongClick = { toggleContactSelection(contact) }
                                    )
                                    .padding(horizontal = 18.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                if (contact.userId in selectedContactIds) {
                                    Box(Modifier.size(46.dp).clip(CircleShape).background(AccentColor), contentAlignment = Alignment.Center) {
                                        Icon(Icons.Default.Check, contentDescription = null, tint = Color.White)
                                    }
                                } else Box(Modifier.size(46.dp).clip(CircleShape).background(contactAvatarColor(contact.userId)), contentAlignment = Alignment.Center) {
                                    Text(contact.name.trim().take(1).uppercase().ifBlank { "?" }, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                }
                                Column(Modifier.weight(1f).padding(start = 13.dp)) {
                                    Text(contact.name, color = ThemeText, fontWeight = FontWeight.SemiBold, maxLines = 1)
                                    Text(if (contact.username.isNotBlank()) "@${contact.username}" else localizedText(appLanguage, "Kenalan Telegram", "Telegram contact"), color = MutedText, fontSize = 12.sp)
                                }
                            }
                            HorizontalDivider(color = PanelColor, thickness = 0.7.dp)
                        }
                    }
                }
            }
        }
    }
    Box(Modifier.align(Alignment.BottomEnd).padding(end = 20.dp, bottom = 18.dp)) {
        FloatingActionButton(onClick = { showAddDialog = true; addContactMessage = "" }, containerColor = AccentColor, contentColor = Color.White, shape = CircleShape) {
            Icon(Icons.Default.Add, contentDescription = localizedText(appLanguage, "Tambah kenalan", "Add contact"))
        }
    }
    }
    if (showDeleteContactsConfirm) {
        AlertDialog(
            onDismissRequest = { if (!deletingContacts) showDeleteContactsConfirm = false },
            containerColor = PanelColor,
            title = { Text(localizedText(appLanguage, "Padam kenalan?", "Delete contacts?"), color = ThemeText) },
            text = { Text(localizedText(appLanguage, "Anda pasti mahu memadam ${selectedContactIds.size} kenalan yang dipilih?", "Are you sure you want to delete ${selectedContactIds.size} selected contacts?"), color = MutedText) },
            confirmButton = {
                TextButton(enabled = !deletingContacts && selectedContactIds.isNotEmpty(), onClick = {
                    deletingContacts = true
                    TdLibEngine.removeContacts(selectedContactIds.toLongArray()) { success, message ->
                        deletingContacts = false
                        showDeleteContactsConfirm = false
                        if (success) selectedContactIds = emptySet()
                        android.widget.Toast.makeText(contactContext, message, android.widget.Toast.LENGTH_LONG).show()
                    }
                }) { Text(if (deletingContacts) localizedText(appLanguage, "Memadam...", "Deleting...") else localizedText(appLanguage, "Padam", "Delete"), color = Color(0xFFFF7777)) }
            },
            dismissButton = { TextButton(enabled = !deletingContacts, onClick = { showDeleteContactsConfirm = false }) { Text(localizedText(appLanguage, "Batal", "Cancel"), color = MutedText) } }
        )
    }
    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { if (!addContactBusy) showAddDialog = false },
            title = { Text(localizedText(appLanguage, "Tambah Kenalan", "Add Contact"), color = ThemeText) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(value = newContactName, onValueChange = { newContactName = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, label = { Text(localizedText(appLanguage, "Nama", "First name")) }, placeholder = { Text(localizedText(appLanguage, "Nama kenalan", "Contact name")) })
                    OutlinedTextField(value = newContactLastName, onValueChange = { newContactLastName = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, label = { Text(localizedText(appLanguage, "Nama keluarga (pilihan)", "Last name (optional)")) })
                    OutlinedTextField(value = newContactPhone, onValueChange = { newContactPhone = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, label = { Text(localizedText(appLanguage, "Nombor telefon", "Phone number")) }, placeholder = { Text("+60123456789") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
                    if (displayAddContactMessage.isNotBlank()) Text(displayAddContactMessage, color = if (addContactMessage.startsWith("Kenalan berjaya")) Color(0xFF75D69A) else Color(0xFFFF8A80), fontSize = 12.sp)
                }
            },
            confirmButton = {
                TextButton(enabled = !addContactBusy && newContactName.isNotBlank() && newContactPhone.isNotBlank(), onClick = {
                    addContactBusy = true
                    addContactMessage = ""
                    TdLibEngine.addContact(newContactPhone, newContactName, newContactLastName) { success, message ->
                        addContactBusy = false
                        addContactMessage = message
                        if (success) {
                            newContactName = ""
                            newContactLastName = ""
                            newContactPhone = ""
                            showAddDialog = false
                        }
                    }
                }) { Text(if (addContactBusy) localizedText(appLanguage, "Menyimpan...", "Saving...") else localizedText(appLanguage, "Simpan", "Save"), color = AccentColor) }
            },
            dismissButton = { TextButton(enabled = !addContactBusy, onClick = { showAddDialog = false }) { Text(localizedText(appLanguage, "Batal", "Cancel"), color = MutedText) } },
            containerColor = PanelColor, titleContentColor = Color.White, textContentColor = Color.White
        )
    }
}

@Composable
private fun ColumnScope.GroupsScreen(
    onBack: () -> Unit,
    onContactClick: (TelegramContactRow) -> Unit
) {
    val contacts by TdLibEngine.contactsState
    val contactsLoading by TdLibEngine.contactsLoadingState
    var query by remember { mutableStateOf("") }
    var showCreateDialog by remember { mutableStateOf(false) }
    var groupTitle by remember { mutableStateOf("") }
    val selectedUserIds = remember { mutableStateListOf<Long>() }
    var creating by remember { mutableStateOf(false) }
    var createMessage by remember { mutableStateOf("") }
    var showCreateChannelDialog by remember { mutableStateOf(false) }
    var channelTitle by remember { mutableStateOf("") }
    var channelDescription by remember { mutableStateOf("") }
    var channelUsername by remember { mutableStateOf("") }
    var creatingChannel by remember { mutableStateOf(false) }
    var channelCreateMessage by remember { mutableStateOf("") }
    val filteredContacts = remember(contacts, query) {
        val q = query.trim()
        val matching = if (q.isBlank()) contacts else contacts.filter {
            it.name.contains(q, true) || it.username.contains(q, true)
        }
        matching.sortedWith(compareByDescending<TelegramContactRow> { it.lastSeenTime }.thenBy { it.name.lowercase() })
    }
    Box(Modifier.fillMaxWidth().weight(1f)) {
        Column(Modifier.fillMaxSize()) {
            Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "Kembali", tint = ThemeText) }
                Text("New Message", color = ThemeText, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.weight(1f))
                AnimatedPressIconButton(onClick = { TdLibEngine.loadContacts() }) {
                    Icon(Icons.Default.Refresh, contentDescription = "Muat semula kenalan", tint = AccentColor)
                }
            }
            OutlinedTextField(
                value = query, onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                singleLine = true, placeholder = { Text("Search contacts", color = MutedText) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = MutedText) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                    cursorColor = AccentColor, focusedBorderColor = AccentColor,
                    unfocusedBorderColor = ThemeOutline,
                    focusedContainerColor = ThemePanelAlt,
                    unfocusedContainerColor = ThemePanelAlt
                )
            )
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = {
                        groupTitle = ""
                        selectedUserIds.clear()
                        createMessage = ""
                        showCreateDialog = true
                        if (contacts.isEmpty()) TdLibEngine.loadContacts()
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = AccentColor)
                ) {
                    Icon(Icons.Default.Groups, contentDescription = null, tint = Color(0xFF35C98A))
                    Spacer(Modifier.width(6.dp))
                    Text("New Group")
                }
                OutlinedButton(
                    onClick = {
                        channelTitle = ""
                        channelDescription = ""
                        channelUsername = ""
                        channelCreateMessage = ""
                        showCreateChannelDialog = true
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = AccentColor)
                ) {
                    Icon(Icons.Default.Campaign, contentDescription = null, tint = Color(0xFFB18AFF))
                    Spacer(Modifier.width(6.dp))
                    Text("New Channel")
                }
            }
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Sort by last seen time", color = MutedText, fontSize = 12.sp)
                Spacer(Modifier.weight(1f))
                Text("${filteredContacts.size}", color = MutedText, fontSize = 12.sp)
            }
            when {
                contactsLoading && contacts.isEmpty() -> Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = AccentColor)
                }
                filteredContacts.isEmpty() -> Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                    Text(if (query.isBlank()) "Tiada kenalan Telegram." else "Tiada kenalan ditemui.", color = MutedText)
                }
                else -> LazyColumn(Modifier.fillMaxWidth().weight(1f)) {
                    items(filteredContacts, key = { it.userId }) { contact ->
                        Row(
                            Modifier.fillMaxWidth().clickable { onContactClick(contact) }
                                .padding(horizontal = 18.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(Modifier.size(46.dp).clip(CircleShape).background(contactAvatarColor(contact.userId)), contentAlignment = Alignment.Center) {
                                Text(contact.name.trim().take(1).uppercase().ifBlank { "?" }, color = Color.White, fontWeight = FontWeight.Bold)
                            }
                            Column(Modifier.weight(1f).padding(start = 13.dp)) {
                                Text(contact.name, color = ThemeText, fontWeight = FontWeight.SemiBold, maxLines = 1)
                                Text(
                                    if (contact.lastSeenTime > 0L) "Last seen recently" else "Telegram contact",
                                    color = MutedText, fontSize = 12.sp, maxLines = 1
                                )
                            }
                            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color(0xFF4DA3FF))
                        }
                        HorizontalDivider(color = PanelColor, thickness = 0.7.dp)
                    }
                }
            }
        }
    }
    if (showCreateDialog) {
        AlertDialog(
            onDismissRequest = { if (!creating) showCreateDialog = false },
            title = { Text("Cipta Group Telegram", color = ThemeText) },
            text = {
                Column(Modifier.heightIn(max = 460.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = groupTitle, onValueChange = { groupTitle = it },
                        modifier = Modifier.fillMaxWidth(), singleLine = true,
                        label = { Text("Nama kumpulan", color = MutedText) },
                        placeholder = { Text("Contoh: Keluarga", color = MutedText) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            cursorColor = AccentColor,
                            focusedLabelColor = AccentColor,
                            unfocusedLabelColor = MutedText,
                            focusedBorderColor = AccentColor,
                            unfocusedBorderColor = ThemeOutline,
                            focusedContainerColor = ThemePanelAlt,
                            unfocusedContainerColor = ThemePanelAlt
                        )
                    )
                    Text("Pilih ahli (pilihan)", color = AccentColor, fontWeight = FontWeight.SemiBold)
                    when {
                        contactsLoading && contacts.isEmpty() -> Box(Modifier.fillMaxWidth().height(90.dp), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = AccentColor)
                        }
                        contacts.isEmpty() -> Text("Tiada kenalan tersedia. Tambah kenalan dahulu.", color = MutedText, fontSize = 12.sp)
                        else -> {
                            LazyColumn(Modifier.weight(1f, fill = false)) {
                                items(contacts, key = { it.userId }) { contact ->
                                    val createGroupAnimationDuration = when (AnimationMode) {
                                        "off" -> 0
                                        "subtle" -> 110
                                        "dynamic" -> 240
                                        else -> 170
                                    }
                                    val isCreateMemberSelected = selectedUserIds.contains(contact.userId)
                                    val createMemberScale by androidx.compose.animation.core.animateFloatAsState(
                                        targetValue = if (isCreateMemberSelected) 1.12f else 1f,
                                        animationSpec = tween(createGroupAnimationDuration),
                                        label = "createMemberSelectionScale"
                                    )
                                    Row(
                                        Modifier.fillMaxWidth().animateContentSize(animationSpec = tween(createGroupAnimationDuration))
                                            .clickable {
                                                if (selectedUserIds.contains(contact.userId)) selectedUserIds.remove(contact.userId)
                                                else if (selectedUserIds.size < 20) selectedUserIds.add(contact.userId)
                                            }.padding(vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Checkbox(
                                            checked = isCreateMemberSelected,
                                            onCheckedChange = { checked ->
                                                if (checked && selectedUserIds.size < 20) selectedUserIds.add(contact.userId)
                                                else if (!checked) selectedUserIds.remove(contact.userId)
                                            },
                                            modifier = Modifier.graphicsLayer { scaleX = createMemberScale; scaleY = createMemberScale },
                                            colors = CheckboxDefaults.colors(checkedColor = AccentColor)
                                        )
                                        Text(contact.name, color = ThemeText, modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                            AnimatedContent(
                                targetState = selectedUserIds.size,
                                transitionSpec = {
                                    (fadeIn(tween(140)) + slideInVertically(tween(140)) { it / 2 })
                                        .togetherWith(fadeOut(tween(100)) + slideOutVertically(tween(100)) { -it / 2 })
                                },
                                label = "createGroupSelectedCount"
                            ) { count ->
                                Text("$count/20 ahli dipilih", color = MutedText, fontSize = 11.sp)
                            }
                        }
                    }
                    if (createMessage.isNotBlank()) Text(createMessage, color = if (createMessage.startsWith("Kumpulan berjaya") || createMessage.startsWith("Kumpulan dicipta")) Color(0xFF75D69A) else Color(0xFFFF8A80), fontSize = 12.sp)
                }
            },
            confirmButton = {
                TextButton(enabled = !creating && groupTitle.isNotBlank(), onClick = {
                    creating = true
                    createMessage = ""
                    TdLibEngine.createGroup(groupTitle, selectedUserIds.toLongArray()) { success, message ->
                        creating = false
                        createMessage = message
                        if (success) showCreateDialog = false
                    }
                }) { Text(if (creating) "Mencipta..." else "Cipta", color = AccentColor) }
            },
            dismissButton = {
                TextButton(enabled = !creating, onClick = { showCreateDialog = false }) {
                    Text("Batal", color = MutedText)
                }
            },
            containerColor = PanelColor, titleContentColor = Color.White, textContentColor = Color.White
        )
    }
    if (showCreateChannelDialog) {
        AlertDialog(
            onDismissRequest = { if (!creatingChannel) showCreateChannelDialog = false },
            title = { Text("Cipta Channel", color = ThemeText) },
            text = {
                Column(
                    Modifier.heightIn(max = 420.dp).verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("Channel digunakan untuk menyiarkan mesej kepada pelanggan atau pengikut.", color = MutedText, fontSize = 12.sp)
                    OutlinedTextField(
                        value = channelTitle, onValueChange = { channelTitle = it.take(128) },
                        modifier = Modifier.fillMaxWidth(), singleLine = true,
                        label = { Text("Nama channel") },
                        placeholder = { Text("Contoh: Berita Terkini") }
                    )
                    OutlinedTextField(
                        value = channelDescription, onValueChange = { channelDescription = it.take(255) },
                        modifier = Modifier.fillMaxWidth(), minLines = 2, maxLines = 4,
                        label = { Text("Penerangan (pilihan)") },
                        placeholder = { Text("Terangkan tentang channel ini") }
                    )
                    OutlinedTextField(
                        value = channelUsername, onValueChange = { channelUsername = it.removePrefix("@").filter { ch -> ch.isLetterOrDigit() || ch == '_' }.take(32) },
                        modifier = Modifier.fillMaxWidth(), singleLine = true,
                        label = { Text("Username awam (pilihan)") },
                        placeholder = { Text("contoh_channel") }
                    )
                    Text(
                        if (channelUsername.isBlank()) "Jenis: Channel peribadi. Pautan jemputan boleh dikongsi kemudian."
                        else "Jenis: Channel awam. Pautan: t.me/$channelUsername",
                        color = MutedText, fontSize = 11.sp
                    )
                    if (channelCreateMessage.isNotBlank()) Text(
                        channelCreateMessage,
                        color = if (channelCreateMessage.startsWith("Channel berjaya")) Color(0xFF75D69A) else Color(0xFFFF8A80),
                        fontSize = 12.sp
                    )
                }
            },
            confirmButton = {
                TextButton(enabled = !creatingChannel && channelTitle.isNotBlank(), onClick = {
                    creatingChannel = true
                    channelCreateMessage = ""
                    TdLibEngine.createChannel(channelTitle, channelDescription, channelUsername) { success, message ->
                        creatingChannel = false
                        channelCreateMessage = message
                        if (success) showCreateChannelDialog = false
                    }
                }) { Text(if (creatingChannel) "Mencipta..." else "Cipta Channel", color = AccentColor) }
            },
            dismissButton = {
                TextButton(enabled = !creatingChannel, onClick = { showCreateChannelDialog = false }) {
                    Text("Batal", color = MutedText)
                }
            },
            containerColor = PanelColor, titleContentColor = Color.White, textContentColor = Color.White
        )
    }
}

private fun localizedText(language: String, malay: String, english: String): String = if (language == "en") english else malay


@Composable
private fun LanguageSettingsContent(
    appLanguage: String,
    onLanguageChange: (String) -> Unit,
    context: android.content.Context
) {
    val languagePrefs = remember { context.getSharedPreferences("ntchat_language", android.content.Context.MODE_PRIVATE) }
    fun selectLanguage(language: String) {
        onLanguageChange(language)
        languagePrefs.edit().putString("language", language).apply()
        java.util.Locale.setDefault(java.util.Locale(language))
        android.widget.Toast.makeText(context, localizedText(language, "Pilihan bahasa disimpan.", "Language preference saved."), android.widget.Toast.LENGTH_SHORT).show()
    }
    Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(14.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(localizedText(appLanguage, "Bahasa aplikasi", "App language"), color = ThemeText, fontSize = 17.sp, fontWeight = FontWeight.Bold)
        Text(localizedText(appLanguage, "Pilih bahasa pilihan untuk NT-CHAT.", "Choose your preferred language for NT-CHAT."), color = MutedText, fontSize = 12.sp)
        listOf("ms" to "Bahasa Melayu", "en" to "English").forEach { option ->
            Row(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable { selectLanguage(option.first) }.padding(vertical = 12.dp, horizontal = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(option.second, color = ThemeText, modifier = Modifier.weight(1f), fontWeight = FontWeight.Medium)
                RadioButton(selected = appLanguage == option.first, onClick = { selectLanguage(option.first) })
            }
        }
        Text(localizedText(appLanguage, "Nota: terjemahan akan dilengkapkan secara berperingkat.", "Note: translation coverage will be expanded in stages."), color = MutedText, fontSize = 11.sp)
    }
}

@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
private fun settingsEntryTitle(language: String, key: String): String {
    val malay = when (key) {
        "Number" -> "Nombor telefon"
        "Username" -> "Nama pengguna"
        "Bio" -> "Bio"
        "Wallpaper" -> "Kertas dinding"
        "Chat Appearance" -> "Penampilan chat"
        "Theme" -> "Tema"
        "Appearance" -> "Paparan"
        "Animations" -> "Animasi"
        "Last Seen" -> "Kali terakhir dilihat"
        "Sounds" -> "Bunyi"
        "Calls" -> "Panggilan"
        "Badges" -> "Lencana"
        "Storage Usage" -> "Penggunaan storan"
        "Automatic Media Download" -> "Muat turun media automatik"
        "Manage folders and filters" -> "Urus folder dan penapis"
        "Reduce power usage on low charge" -> "Kurangkan penggunaan kuasa"
        "App language" -> "Bahasa aplikasi"
        else -> key
    }
    val english = when (key) {
        "Number" -> "Phone number"
        "Username" -> "Username"
        "Bio" -> "Bio"
        "Wallpaper" -> "Wallpaper"
        "Chat Appearance" -> "Chat appearance"
        "Theme" -> "Theme"
        "Appearance" -> "Appearance"
        "Animations" -> "Animations"
        "Last Seen" -> "Last seen"
        "Sounds" -> "Sounds"
        "Calls" -> "Calls"
        "Badges" -> "Badges"
        "Storage Usage" -> "Storage usage"
        "Automatic Media Download" -> "Automatic media download"
        "Manage folders and filters" -> "Manage folders and filters"
        "Reduce power usage on low charge" -> "Reduce power usage when the battery is low"
        "App language" -> "App language"
        else -> key
    }
    return localizedText(language, malay, english)
}

private fun settingsEntryDescription(language: String, key: String, malay: String): String {
    val english = when (key) {
        "Number" -> "Telegram account phone number"
        "Username" -> "Your Telegram username"
        "Bio" -> "Short profile information"
        "Wallpaper" -> "Change the chat background"
        "Chat Appearance" -> "Text size, bubble shape and message spacing"
        "Theme" -> "Main colors throughout the app"
        "Appearance" -> "Light or dark background"
        "Animations" -> "Animation effects in the app"
        "Last Seen" -> "Control who can see your last seen status"
        "Sounds" -> "Message and notification sounds"
        "Calls" -> "Call notification settings"
        "Badges" -> "Unread message count badge"
        "Storage Usage" -> "Check storage usage and clear the cache"
        "Automatic Media Download" -> "Automatic media download settings"
        "Manage folders and filters" -> "Arrange chat folders and filters in one list"
        "Reduce power usage on low charge" -> "Reduce power usage when the battery is low"
        "App language" -> "Choose the NT-CHAT display language"
        else -> malay
    }
    return localizedText(language, malay, english)
}

@Composable
private fun DataUsageControlsSection(appLanguage: String) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("ntchat_data_storage", android.content.Context.MODE_PRIVATE) }
    var selected by remember { mutableStateOf(prefs.getString("data_usage_preset", "balanced") ?: "balanced") }
    var pending by remember { mutableStateOf<String?>(null) }
    val options = listOf(
        Triple("save", localizedText(appLanguage, "Jimat data", "Data saver"), localizedText(appLanguage, "Foto melalui Wi-Fi sahaja; video dan fail automatik dimatikan.", "Photos on Wi-Fi only; automatic videos and files disabled.")),
        Triple("balanced", localizedText(appLanguage, "Seimbang", "Balanced"), localizedText(appLanguage, "Tetapan muat turun lalai yang disyorkan.", "Recommended default download settings.")),
        Triple("unrestricted", localizedText(appLanguage, "Lebih bebas", "Unrestricted"), localizedText(appLanguage, "Foto, video dan fail melalui Wi-Fi serta data mudah alih. Perayauan kekal dimatikan.", "Photos, videos and files over Wi-Fi and mobile data. Roaming remains disabled."))
    )
    fun applyProfile(profile: String) {
        val editor = prefs.edit().putString("data_usage_preset", profile)
        val switches = when (profile) {
            "save" -> mapOf("auto_photo_wifi" to true, "auto_video_wifi" to false, "auto_file_wifi" to false, "auto_photo_mobile" to false, "auto_video_mobile" to false, "auto_file_mobile" to false, "auto_photo_roaming" to false, "auto_video_roaming" to false, "auto_file_roaming" to false)
            "unrestricted" -> mapOf("auto_photo_wifi" to true, "auto_video_wifi" to true, "auto_file_wifi" to true, "auto_photo_mobile" to true, "auto_video_mobile" to true, "auto_file_mobile" to true, "auto_photo_roaming" to false, "auto_video_roaming" to false, "auto_file_roaming" to false)
            else -> mapOf("auto_photo_wifi" to true, "auto_video_wifi" to true, "auto_file_wifi" to false, "auto_photo_mobile" to true, "auto_video_mobile" to false, "auto_file_mobile" to false, "auto_photo_roaming" to false, "auto_video_roaming" to false, "auto_file_roaming" to false)
        }
        switches.forEach { (key, value) -> editor.putBoolean(key, value) }
        val limits = when (profile) {
            "save" -> mapOf("limit_photo_wifi_mb" to 10, "limit_video_wifi_mb" to 0, "limit_file_wifi_mb" to 0, "limit_photo_mobile_mb" to 0, "limit_video_mobile_mb" to 0, "limit_file_mobile_mb" to 0, "limit_photo_roaming_mb" to 0, "limit_video_roaming_mb" to 0, "limit_file_roaming_mb" to 0)
            "unrestricted" -> mapOf("limit_photo_wifi_mb" to 2047, "limit_video_wifi_mb" to 2047, "limit_file_wifi_mb" to 2047, "limit_photo_mobile_mb" to 100, "limit_video_mobile_mb" to 100, "limit_file_mobile_mb" to 100, "limit_photo_roaming_mb" to 0, "limit_video_roaming_mb" to 0, "limit_file_roaming_mb" to 0)
            else -> mapOf("limit_photo_wifi_mb" to 20, "limit_video_wifi_mb" to 50, "limit_file_wifi_mb" to 25, "limit_photo_mobile_mb" to 5, "limit_video_mobile_mb" to 15, "limit_file_mobile_mb" to 8, "limit_photo_roaming_mb" to 5, "limit_video_roaming_mb" to 15, "limit_file_roaming_mb" to 8)
        }
        limits.forEach { (key, value) -> editor.putInt(key, value) }
        editor.apply()
        selected = profile
        TdLibEngine.syncAutoDownloadSettings()
    }
    Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(14.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(localizedText(appLanguage, "Kawalan penggunaan data", "Data usage controls"), color = ThemeText, fontSize = 17.sp, fontWeight = FontWeight.Bold)
        Text(localizedText(appLanguage, "Pilih profil untuk mengubah suis muat turun automatik dan had saiz. Tetapan terperinci boleh diubah semula dalam halaman Muat Turun Media Automatik.", "Choose a profile to change automatic download switches and size limits. Individual settings can be edited again under Automatic Media Download."), color = MutedText, fontSize = 12.sp)
        options.forEach { (key, title, description) ->
            Row(Modifier.fillMaxWidth().clickable { pending = key }.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(title, color = ThemeText, fontWeight = FontWeight.SemiBold)
                    Text(description, color = MutedText, fontSize = 11.sp)
                }
                RadioButton(selected = selected == key, onClick = { pending = key })
            }
        }
        Text(localizedText(appLanguage, "Perayauan kekal dimatikan dalam semua profil.", "Roaming downloads remain disabled in every profile."), color = MutedText, fontSize = 11.sp)
    }
    val choice = pending
    if (choice != null) {
        AlertDialog(
            onDismissRequest = { pending = null },
            title = { Text(localizedText(appLanguage, "Tukar profil penggunaan data?", "Change data usage profile?")) },
            text = { Text(localizedText(appLanguage, "Profil ini akan menggantikan suis dan had saiz muat turun automatik semasa.", "This profile will replace your current automatic download switches and size limits.")) },
            confirmButton = { TextButton(onClick = { applyProfile(choice); pending = null }) { Text(localizedText(appLanguage, "Gunakan profil", "Apply profile"), color = AccentColor) } },
            dismissButton = { TextButton(onClick = { pending = null }) { Text(localizedText(appLanguage, "Batal", "Cancel"), color = MutedText) } }
        )
    }
}

@Composable
private fun AutoMediaDownloadSettingsSection(appLanguage: String) {
    val context = LocalContext.current
                    val dataPrefs = remember { context.getSharedPreferences("ntchat_data_storage", android.content.Context.MODE_PRIVATE) }
                    var photoWifiMb by remember { mutableStateOf(dataPrefs.getInt("limit_photo_wifi_mb", 20).toString()) }
                    var videoWifiMb by remember { mutableStateOf(dataPrefs.getInt("limit_video_wifi_mb", 50).toString()) }
                    var fileWifiMb by remember { mutableStateOf(dataPrefs.getInt("limit_file_wifi_mb", 25).toString()) }
                    var photoMobileMb by remember { mutableStateOf(dataPrefs.getInt("limit_photo_mobile_mb", 5).toString()) }
                    var videoMobileMb by remember { mutableStateOf(dataPrefs.getInt("limit_video_mobile_mb", 15).toString()) }
                    var fileMobileMb by remember { mutableStateOf(dataPrefs.getInt("limit_file_mobile_mb", 8).toString()) }
                    var photoRoamingMb by remember { mutableStateOf(dataPrefs.getInt("limit_photo_roaming_mb", 5).toString()) }
                    var videoRoamingMb by remember { mutableStateOf(dataPrefs.getInt("limit_video_roaming_mb", 15).toString()) }
                    var fileRoamingMb by remember { mutableStateOf(dataPrefs.getInt("limit_file_roaming_mb", 8).toString()) }
                    @Composable fun limitField(label: String, value: String, onChange: (String) -> Unit) {
                        OutlinedTextField(value = value, onValueChange = { onChange(it.filter { ch -> ch.isDigit() }.take(4)) },
                            modifier = Modifier.fillMaxWidth(), singleLine = true, label = { Text(label) },
                            suffix = { Text("MB") }, supportingText = { Text("0 = matikan muat turun", color = MutedText, fontSize = 10.sp) })
                    }
                    var autoPhotoWifi by remember { mutableStateOf(dataPrefs.getBoolean("auto_photo_wifi", true)) }
                    var autoVideoWifi by remember { mutableStateOf(dataPrefs.getBoolean("auto_video_wifi", true)) }
                    var autoFileWifi by remember { mutableStateOf(dataPrefs.getBoolean("auto_file_wifi", false)) }
                    var autoPhotoMobile by remember { mutableStateOf(dataPrefs.getBoolean("auto_photo_mobile", true)) }
                    var autoVideoMobile by remember { mutableStateOf(dataPrefs.getBoolean("auto_video_mobile", false)) }
                    var autoFileMobile by remember { mutableStateOf(dataPrefs.getBoolean("auto_file_mobile", false)) }
                    var autoPhotoRoaming by remember { mutableStateOf(dataPrefs.getBoolean("auto_photo_roaming", false)) }
                    var autoVideoRoaming by remember { mutableStateOf(dataPrefs.getBoolean("auto_video_roaming", false)) }
                    var autoFileRoaming by remember { mutableStateOf(dataPrefs.getBoolean("auto_file_roaming", false)) }
                    @Composable fun downloadSwitch(title: String, checked: Boolean, onChange: (Boolean) -> Unit) {
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Text(title, color = ThemeText, modifier = Modifier.weight(1f), fontSize = 13.sp)
                            Switch(checked = checked, onCheckedChange = onChange)
                        }
                    }
                    Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(14.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(localizedText(appLanguage, "Muat Turun Media Automatik", "Automatic Media Download"), color = ThemeText, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        Text(localizedText(appLanguage, "Pilih jenis media yang dimuat turun secara automatik mengikut sambungan rangkaian.", "Choose which media types download automatically for each connection."), color = MutedText, fontSize = 12.sp)
                        Text(localizedText(appLanguage, "Melalui Wi-Fi", "Over Wi-Fi"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                        downloadSwitch("Foto", autoPhotoWifi) { autoPhotoWifi = it; dataPrefs.edit().putBoolean("auto_photo_wifi", it).apply(); TdLibEngine.syncAutoDownloadSettings() }
                        downloadSwitch("Video", autoVideoWifi) { autoVideoWifi = it; dataPrefs.edit().putBoolean("auto_video_wifi", it).apply(); TdLibEngine.syncAutoDownloadSettings() }
                        downloadSwitch("Fail", autoFileWifi) { autoFileWifi = it; dataPrefs.edit().putBoolean("auto_file_wifi", it).apply(); TdLibEngine.syncAutoDownloadSettings() }
                        HorizontalDivider(color = ThemeDivider)
                        Text(localizedText(appLanguage, "Melalui data mudah alih", "Over mobile data"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                        downloadSwitch("Foto", autoPhotoMobile) { autoPhotoMobile = it; dataPrefs.edit().putBoolean("auto_photo_mobile", it).apply(); TdLibEngine.syncAutoDownloadSettings() }
                        downloadSwitch("Video", autoVideoMobile) { autoVideoMobile = it; dataPrefs.edit().putBoolean("auto_video_mobile", it).apply(); TdLibEngine.syncAutoDownloadSettings() }
                        downloadSwitch("Fail", autoFileMobile) { autoFileMobile = it; dataPrefs.edit().putBoolean("auto_file_mobile", it).apply(); TdLibEngine.syncAutoDownloadSettings() }
                        HorizontalDivider(color = ThemeDivider)
                        Text(localizedText(appLanguage, "Semasa perayauan", "While roaming"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                        downloadSwitch("Foto", autoPhotoRoaming) { autoPhotoRoaming = it; dataPrefs.edit().putBoolean("auto_photo_roaming", it).apply(); TdLibEngine.syncAutoDownloadSettings() }
                        downloadSwitch("Video", autoVideoRoaming) { autoVideoRoaming = it; dataPrefs.edit().putBoolean("auto_video_roaming", it).apply(); TdLibEngine.syncAutoDownloadSettings() }
                        downloadSwitch("Fail", autoFileRoaming) { autoFileRoaming = it; dataPrefs.edit().putBoolean("auto_file_roaming", it).apply(); TdLibEngine.syncAutoDownloadSettings() }
                        Text(localizedText(appLanguage, "Had saiz muat turun automatik: Wi-Fi — foto 20 MB, video 50 MB, fail 25 MB. Data mudah alih dan perayauan — foto 5 MB, video 15 MB, fail 8 MB. Muat turun perayauan dimatikan secara lalai.", "Automatic download size limits: Wi-Fi — photos 20 MB, videos 50 MB, files 25 MB. Mobile data and roaming — photos 5 MB, videos 15 MB, files 8 MB. Roaming downloads are off by default."), color = MutedText, fontSize = 11.sp)
                        HorizontalDivider(color = ThemeDivider)
                        Text(localizedText(appLanguage, "Had Saiz Muat Turun", "Download Size Limits"), color = ThemeText, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        Text(localizedText(appLanguage, "Tetapkan saiz maksimum setiap jenis media. Nilai disimpan automatik dan digunakan oleh TDLib.", "Set the maximum size for each media type. Values save automatically and are applied to TDLib."), color = MutedText, fontSize = 12.sp)
                        Text("Wi-Fi", color = ThemeText, fontWeight = FontWeight.SemiBold)
                        limitField("Foto", photoWifiMb) { photoWifiMb = it; it.toIntOrNull()?.coerceIn(0, 2047)?.let { n -> dataPrefs.edit().putInt("limit_photo_wifi_mb", n).apply(); TdLibEngine.syncAutoDownloadSettings() } }
                        limitField("Video", videoWifiMb) { videoWifiMb = it; it.toIntOrNull()?.coerceIn(0, 2047)?.let { n -> dataPrefs.edit().putInt("limit_video_wifi_mb", n).apply(); TdLibEngine.syncAutoDownloadSettings() } }
                        limitField("Fail", fileWifiMb) { fileWifiMb = it; it.toIntOrNull()?.coerceIn(0, 2047)?.let { n -> dataPrefs.edit().putInt("limit_file_wifi_mb", n).apply(); TdLibEngine.syncAutoDownloadSettings() } }
                        HorizontalDivider(color = ThemeDivider)
                        Text(localizedText(appLanguage, "Data mudah alih", "Mobile data"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                        limitField("Foto", photoMobileMb) { photoMobileMb = it; it.toIntOrNull()?.coerceIn(0, 2047)?.let { n -> dataPrefs.edit().putInt("limit_photo_mobile_mb", n).apply(); TdLibEngine.syncAutoDownloadSettings() } }
                        limitField("Video", videoMobileMb) { videoMobileMb = it; it.toIntOrNull()?.coerceIn(0, 2047)?.let { n -> dataPrefs.edit().putInt("limit_video_mobile_mb", n).apply(); TdLibEngine.syncAutoDownloadSettings() } }
                        limitField("Fail", fileMobileMb) { fileMobileMb = it; it.toIntOrNull()?.coerceIn(0, 2047)?.let { n -> dataPrefs.edit().putInt("limit_file_mobile_mb", n).apply(); TdLibEngine.syncAutoDownloadSettings() } }
                        HorizontalDivider(color = ThemeDivider)
                        Text(localizedText(appLanguage, "Perayauan", "Roaming"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                        limitField("Foto", photoRoamingMb) { photoRoamingMb = it; it.toIntOrNull()?.coerceIn(0, 2047)?.let { n -> dataPrefs.edit().putInt("limit_photo_roaming_mb", n).apply(); TdLibEngine.syncAutoDownloadSettings() } }
                        limitField("Video", videoRoamingMb) { videoRoamingMb = it; it.toIntOrNull()?.coerceIn(0, 2047)?.let { n -> dataPrefs.edit().putInt("limit_video_roaming_mb", n).apply(); TdLibEngine.syncAutoDownloadSettings() } }
                        limitField("Fail", fileRoamingMb) { fileRoamingMb = it; it.toIntOrNull()?.coerceIn(0, 2047)?.let { n -> dataPrefs.edit().putInt("limit_file_roaming_mb", n).apply(); TdLibEngine.syncAutoDownloadSettings() } }
                    }
}

private fun cacheFilesRecursively(directory: java.io.File): List<java.io.File> =
    directory.listFiles()?.flatMap { file ->
        if (file.isDirectory) cacheFilesRecursively(file) else listOf(file)
    } ?: emptyList()

private suspend fun applyAutomaticCacheCleanup(cacheDir: java.io.File, retentionDays: Int, maximumMb: Int): Long =
    withContext(Dispatchers.IO) {
        val cutoff = System.currentTimeMillis() - retentionDays.toLong() * 86400000L
        var files = cacheFilesRecursively(cacheDir).filter { it.exists() }
        if (retentionDays > 0) files.filter { it.lastModified() < cutoff }.forEach { it.delete() }
        files = cacheFilesRecursively(cacheDir).filter { it.exists() }.sortedBy { it.lastModified() }
        if (maximumMb > 0) {
            var total = files.sumOf { it.length() }
            val limit = maximumMb.toLong() * 1024L * 1024L
            for (file in files) {
                if (total <= limit) break
                val size = file.length()
                if (file.delete()) total -= size
            }
        }
        cacheFilesRecursively(cacheDir).sumOf { it.length() }
    }

@Composable
private fun StoragePolicySection(
    appLanguage: String,
    cacheBytes: Long,
    formatSize: (Long) -> String,
    onCacheUpdated: (Long) -> Unit
) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("ntchat_storage_policy", android.content.Context.MODE_PRIVATE) }
    var automaticCleanup by remember { mutableStateOf(prefs.getBoolean("automatic_cleanup", false)) }
    var retentionDays by remember { mutableIntStateOf(prefs.getInt("retention_days", 30)) }
    var maximumMb by remember { mutableIntStateOf(prefs.getInt("maximum_cache_mb", 500)) }
    var running by remember { mutableStateOf(false) }
    var lastCleanup by remember { mutableLongStateOf(prefs.getLong("last_cleanup", 0L)) }
    LaunchedEffect(automaticCleanup, retentionDays, maximumMb) {
        if (automaticCleanup && System.currentTimeMillis() - lastCleanup >= 86400000L) {
            running = true
            val size = applyAutomaticCacheCleanup(context.cacheDir, retentionDays, maximumMb)
            onCacheUpdated(size)
            lastCleanup = System.currentTimeMillis()
            prefs.edit().putLong("last_cleanup", lastCleanup).apply()
            running = false
        }
    }
    val retentionOptions = listOf(1 to "1 hari", 7 to "7 hari", 30 to "30 hari", 90 to "90 hari", 0 to "Tanpa had")
    val sizeOptions = listOf(100 to "100 MB", 250 to "250 MB", 500 to "500 MB", 1000 to "1 GB", 2000 to "2 GB", 0 to "Tiada had")
    Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(14.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(localizedText(appLanguage, "Pengurusan cache", "Cache management"), color = ThemeText, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        Text(localizedText(appLanguage, "Hanya fail sementara NT-CHAT diurus. Mesej, media Telegram dan fail yang disimpan tidak dipadam.", "Only temporary NT-CHAT files are managed. Telegram messages, media and saved files are not deleted."), color = MutedText, fontSize = 12.sp)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(localizedText(appLanguage, "Pembersihan automatik", "Automatic cleanup"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                Text(localizedText(appLanguage, "Semak sekali sehari apabila halaman storan dibuka.", "Checks once a day when the storage page is opened."), color = MutedText, fontSize = 11.sp)
            }
            Switch(checked = automaticCleanup, onCheckedChange = {
                automaticCleanup = it
                prefs.edit().putBoolean("automatic_cleanup", it).apply()
                if (it) lastCleanup = 0L
            })
        }
        HorizontalDivider(color = ThemeDivider)
        Text(localizedText(appLanguage, "Tempoh simpanan cache", "Cache retention period"), color = ThemeText, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
        retentionOptions.forEach { (days, label) ->
            Row(Modifier.fillMaxWidth().clickable {
                retentionDays = days
                prefs.edit().putInt("retention_days", days).apply()
                if (automaticCleanup) lastCleanup = 0L
            }, verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = retentionDays == days, onClick = {
                    retentionDays = days
                    prefs.edit().putInt("retention_days", days).apply()
                    if (automaticCleanup) lastCleanup = 0L
                })
                Text(localizedText(appLanguage, label, when (days) { 1 -> "1 day"; 7 -> "7 days"; 30 -> "30 days"; 90 -> "90 days"; else -> "No limit" }), color = ThemeText, fontSize = 13.sp)
            }
        }
        HorizontalDivider(color = ThemeDivider)
        Text(localizedText(appLanguage, "Had penggunaan cache", "Cache size limit"), color = ThemeText, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
        sizeOptions.forEach { (mb, label) ->
            Row(Modifier.fillMaxWidth().clickable {
                maximumMb = mb
                prefs.edit().putInt("maximum_cache_mb", mb).apply()
                if (automaticCleanup) lastCleanup = 0L
            }, verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = maximumMb == mb, onClick = {
                    maximumMb = mb
                    prefs.edit().putInt("maximum_cache_mb", mb).apply()
                    if (automaticCleanup) lastCleanup = 0L
                })
                Text(label, color = ThemeText, fontSize = 13.sp)
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(localizedText(appLanguage, "Cache semasa: ", "Current cache: ") + formatSize(cacheBytes), color = MutedText, fontSize = 12.sp, modifier = Modifier.weight(1f))
            if (running) CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp)
        }
    }
}

@Composable
private fun NetworkUsageSection(appLanguage: String, formatSize: (Long) -> String) {
    val context = LocalContext.current
    var usage by remember { mutableStateOf<TelegramNetworkUsage?>(null) }
    var loading by remember { mutableStateOf(false) }
    var showReset by remember { mutableStateOf(false) }
    fun refresh() {
        loading = true
        TdLibEngine.getNetworkUsage {
            usage = it
            loading = false
        }
    }
    LaunchedEffect(Unit) { refresh() }
    val network = usage
    val sent = (network?.sentBytes ?: 0L) + (network?.callSentBytes ?: 0L)
    val received = (network?.receivedBytes ?: 0L) + (network?.callReceivedBytes ?: 0L)
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(localizedText(appLanguage, "Penggunaan data rangkaian", "Network data usage"), color = ThemeText, fontSize = 17.sp, fontWeight = FontWeight.Bold)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(localizedText(appLanguage, "Jumlah dihantar", "Total sent"), color = MutedText, fontSize = 11.sp)
                Text(formatSize(sent), color = ThemeText, fontSize = 17.sp, fontWeight = FontWeight.Bold)
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(localizedText(appLanguage, "Jumlah diterima", "Total received"), color = MutedText, fontSize = 11.sp)
                Text(formatSize(received), color = ThemeText, fontSize = 17.sp, fontWeight = FontWeight.Bold)
            }
        }
        if (network != null) {
            Text(
                localizedText(appLanguage, "Statistik sejak ", "Statistics since ") +
                    SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(network.sinceDate.toLong() * 1000L)),
                color = MutedText, fontSize = 11.sp
            )
            Text(
                localizedText(appLanguage, "Panggilan · dihantar ", "Calls · sent ") +
                    formatSize(network.callSentBytes) + " · " +
                    localizedText(appLanguage, "diterima ", "received ") + formatSize(network.callReceivedBytes),
                color = MutedText, fontSize = 12.sp
            )
            network.networks.forEach { item ->
                val label = when (item.type) {
                    "NetworkTypeWiFi" -> "Wi-Fi"
                    "NetworkTypeMobile" -> localizedText(appLanguage, "Data mudah alih", "Mobile data")
                    "NetworkTypeMobileRoaming" -> localizedText(appLanguage, "Perayauan", "Roaming")
                    else -> localizedText(appLanguage, "Rangkaian lain", "Other network")
                }
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(label, color = ThemeText, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                    Text(
                        localizedText(appLanguage, "Dihantar ", "Sent ") + formatSize(item.sentBytes) +
                            " · " + localizedText(appLanguage, "Diterima ", "Received ") + formatSize(item.receivedBytes),
                        color = MutedText, fontSize = 11.sp
                    )
                }
            }
            HorizontalDivider(color = ThemeDivider)
            Text(localizedText(appLanguage, "Pecahan penggunaan mengikut media", "Usage breakdown by media"), color = ThemeText, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
            network.mediaTypes.forEach { item ->
                val label = when (item.type) {
                    "FileTypePhoto" -> localizedText(appLanguage, "Foto", "Photos")
                    "FileTypeVideo" -> localizedText(appLanguage, "Video", "Videos")
                    "FileTypeDocument" -> localizedText(appLanguage, "Dokumen dan fail", "Documents and files")
                    "FileTypeAudio" -> localizedText(appLanguage, "Audio dan muzik", "Audio and music")
                    "FileTypeVoiceNote" -> localizedText(appLanguage, "Mesej suara", "Voice messages")
                    "FileTypeVideoNote" -> localizedText(appLanguage, "Mesej video", "Video messages")
                    "FileTypeAnimation" -> localizedText(appLanguage, "Animasi dan GIF", "Animations and GIFs")
                    "FileTypeProfilePhoto" -> localizedText(appLanguage, "Gambar profil", "Profile photos")
                    "FileTypeWallpaper" -> "Wallpaper"
                    else -> localizedText(appLanguage, "Media lain", "Other media")
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(label, color = ThemeText, fontSize = 12.sp, modifier = Modifier.weight(1f))
                    Text(formatSize(item.sentBytes + item.receivedBytes), color = MutedText, fontSize = 12.sp)
                }
            }
            Text(
                localizedText(appLanguage, "Trafik teks mesej tidak dipecahkan secara berasingan oleh TDLib.", "TDLib does not expose a separate traffic total for text messages."),
                color = MutedText, fontSize = 10.sp
            )
        } else {
            Text(
                if (loading) localizedText(appLanguage, "Memuatkan statistik rangkaian…", "Loading network statistics…")
                else localizedText(appLanguage, "Statistik rangkaian belum tersedia.", "Network statistics are not available yet."),
                color = MutedText, fontSize = 11.sp
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { refresh() }, modifier = Modifier.weight(1f)) {
                Text(localizedText(appLanguage, "Kemas kini", "Refresh"), color = AccentColor)
            }
            OutlinedButton(onClick = { showReset = true }, modifier = Modifier.weight(1f)) {
                Text(localizedText(appLanguage, "Set semula", "Reset"), color = Color(0xFFFF8A80))
            }
        }
    }
    if (showReset) {
        AlertDialog(
            onDismissRequest = { showReset = false },
            title = { Text(localizedText(appLanguage, "Set semula statistik data?", "Reset data statistics?")) },
            text = { Text(localizedText(appLanguage, "Jumlah data dihantar dan diterima yang direkodkan oleh TDLib akan dikosongkan. Tindakan ini tidak boleh dipulihkan.", "TDLib's recorded sent and received data totals will be reset. This cannot be undone.")) },
            confirmButton = {
                TextButton(onClick = {
                    showReset = false
                    TdLibEngine.resetNetworkUsage { success ->
                        refresh()
                        android.widget.Toast.makeText(
                            context,
                            if (success) localizedText(appLanguage, "Statistik berjaya diset semula.", "Statistics reset.")
                            else localizedText(appLanguage, "Gagal set semula statistik.", "Could not reset statistics."),
                            android.widget.Toast.LENGTH_SHORT
                        ).show()
                    }
                }) { Text(localizedText(appLanguage, "Set semula", "Reset"), color = Color(0xFFFF8A80)) }
            },
            dismissButton = {
                TextButton(onClick = { showReset = false }) {
                    Text(localizedText(appLanguage, "Batal", "Cancel"), color = MutedText)
                }
            }
        )
    }
}

@Composable
private fun StorageInfographicCard(
    totalStorageBytes: Long,
    calculating: Boolean,
    categories: List<TelegramStorageCategory>,
    formatSize: (Long) -> String,
    categoryName: (String) -> String,
    calculatingLabel: String,
    overviewLabel: String,
    totalLabel: String,
    breakdownEmptyLabel: String
) {
    val colors = listOf(Color(0xFF36C5F0), Color(0xFF8B7CFF), Color(0xFFFFB547), Color(0xFF36C98F), Color(0xFFFF6B8A), Color(0xFF4F8CFF), Color(0xFFE879F9), Color(0xFF94A3B8))
    val visibleCategories = categories.filter { it.sizeBytes > 0L }
    val total = visibleCategories.sumOf { it.sizeBytes }.coerceAtLeast(1L)
    Column(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF172D50), Color(0xFF263B69), Color(0xFF49356D))))
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(overviewLabel, color = Color(0xFFB8D8FF), fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                Text(if (calculating) calculatingLabel else formatSize(totalStorageBytes), color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
                Text(totalLabel, color = Color(0xFFD2DDF5), fontSize = 12.sp)
            }
            Box(Modifier.size(58.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.13f)), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.BarChart, contentDescription = null, tint = Color.White, modifier = Modifier.size(30.dp))
            }
        }
        if (visibleCategories.isNotEmpty()) {
            Row(Modifier.fillMaxWidth().height(12.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.12f))) {
                visibleCategories.forEachIndexed { index, category ->
                    val fraction = (category.sizeBytes.toFloat() / total.toFloat()).coerceAtLeast(0.012f)
                    Box(Modifier.weight(fraction).fillMaxHeight().background(colors[index % colors.size]))
                }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    visibleCategories.take((visibleCategories.size + 1) / 2).forEachIndexed { index, category ->
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Box(Modifier.size(8.dp).clip(CircleShape).background(colors[index % colors.size]))
                            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(1.dp)) {
                                Text(categoryName(category.type), color = Color(0xFFE8EEFF), fontSize = 10.sp, maxLines = 1)
                                Text(formatSize(category.sizeBytes) + " · " + String.format(Locale.getDefault(), "%.0f%%", category.sizeBytes.toDouble() * 100.0 / total.toDouble()), color = Color(0xFFB8C8E8), fontSize = 9.sp, maxLines = 1)
                            }
                        }
                    }
                }
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    visibleCategories.drop((visibleCategories.size + 1) / 2).forEachIndexed { index, category ->
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Box(Modifier.size(8.dp).clip(CircleShape).background(colors[((visibleCategories.size + 1) / 2 + index) % colors.size]))
                            Text(categoryName(category.type), color = Color(0xFFE8EEFF), fontSize = 10.sp, maxLines = 1, modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        } else {
            Text(breakdownEmptyLabel, color = Color(0xFFD2DDF5), fontSize = 11.sp)
        }
    }
}

@Composable
private fun StorageCategoryIcon(type: String, modifier: Modifier = Modifier) {
    val (symbol, tint) = when (type) {
        "FileTypePhoto" -> "▧" to Color(0xFF42B9FF)
        "FileTypeVideo" -> "▶" to Color(0xFFFF6B75)
        "FileTypeDocument" -> "▤" to Color(0xFFFFB547)
        "FileTypeAudio" -> "♫" to Color(0xFFB18AFF)
        "FileTypeVoiceNote" -> "♫" to Color(0xFF35C99A)
        "FileTypeVideoNote" -> "◉" to Color(0xFFFF8A5B)
        "FileTypeAnimation" -> "GIF" to Color(0xFFE879F9)
        "FileTypeProfilePhoto" -> "●" to Color(0xFF5C9EFF)
        "FileTypeWallpaper" -> "▧" to Color(0xFF4DD0C8)
        else -> "◆" to Color(0xFFB0BEC5)
    }
    Box(modifier.size(42.dp).clip(RoundedCornerShape(13.dp)).background(tint.copy(alpha = 0.16f)), contentAlignment = Alignment.Center) {
        Text(symbol, color = tint, fontSize = if (symbol == "GIF") 12.sp else 22.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun StorageCategorySelectionRow(
    category: TelegramStorageCategory, title: String, sizeLabel: String,
    checked: Boolean, enabled: Boolean, onCheckedChange: (Boolean) -> Unit
) {
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(ThemePanelAlt.copy(alpha = 0.62f))
            .clickable(enabled = enabled) { onCheckedChange(!checked) }.padding(horizontal = 10.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        StorageCategoryIcon(category.type)
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(title, color = ThemeText, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            Text("${category.fileCount} · $sizeLabel", color = MutedText, fontSize = 11.sp)
        }
        Checkbox(checked = checked, onCheckedChange = onCheckedChange, enabled = enabled)
    }
}


@Composable
private fun StorageSelectionPanel(
    usage: TelegramStorageUsage?, selectedTypes: Set<String>, clearing: Boolean,
    appLanguage: String, formatSize: (Long) -> String, categoryName: (String) -> String,
    onSelectionChanged: (Set<String>) -> Unit, onClearRequest: () -> Unit
) {
    if (usage == null || usage.categories.isEmpty()) return
    HorizontalDivider(color = ThemeDivider)
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(localizedText(appLanguage, "Pilih cache untuk dibersihkan", "Select cache to clear"), color = ThemeText, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, modifier = Modifier.weight(1f))
        TextButton(enabled = !clearing, onClick = { onSelectionChanged(if (selectedTypes.size == usage.categories.size) emptySet() else usage.categories.map { it.type }.toSet()) }) {
            Text(if (selectedTypes.size == usage.categories.size) localizedText(appLanguage, "Nyahpilih", "Deselect all") else localizedText(appLanguage, "Pilih semua", "Select all"), color = AccentColor, fontSize = 11.sp)
        }
    }
    usage.categories.forEach { category ->
        StorageCategorySelectionRow(category, categoryName(category.type), formatSize(category.sizeBytes), category.type in selectedTypes, !clearing) { checked ->
            onSelectionChanged(if (checked) selectedTypes + category.type else selectedTypes - category.type)
        }
    }
    val selectedBytes = usage.categories.filter { it.type in selectedTypes }.sumOf { it.sizeBytes }
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(Brush.linearGradient(listOf(Color(0xFF183E55), Color(0xFF34416D)))).padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(localizedText(appLanguage, "RUANG DIPILIH", "SELECTED TO CLEAN"), color = Color(0xFFB9DFFF), fontSize = 10.sp, fontWeight = FontWeight.Bold)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(formatSize(selectedBytes), color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                Text("${selectedTypes.size} " + localizedText(appLanguage, "kategori dipilih", "categories selected"), color = Color(0xFFD0DDF5), fontSize = 11.sp)
            }
            Button(onClick = onClearRequest, enabled = selectedTypes.isNotEmpty() && !clearing, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE65D68), contentColor = Color.White)) {
                Text(localizedText(appLanguage, "Kosongkan", "Clear"))
            }
        }
        Box(Modifier.fillMaxWidth().height(7.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.16f))) {
            Box(Modifier.fillMaxWidth((selectedBytes.toFloat() / usage.categories.sumOf { it.sizeBytes }.coerceAtLeast(1L).toFloat()).coerceIn(0f, 1f)).fillMaxHeight().clip(CircleShape).background(Color(0xFFFF9A76)))
        }
    }
}

@Composable
private fun StorageBulkClearDialog(
    visible: Boolean, usage: TelegramStorageUsage?, selectedTypes: Set<String>, clearing: Boolean,
    appLanguage: String, formatSize: (Long) -> String, onDismiss: () -> Unit, onConfirm: () -> Unit
) {
    if (!visible) return
    val selected = usage?.categories.orEmpty().filter { it.type in selectedTypes }
    val selectedBytes = selected.sumOf { it.sizeBytes }
    AlertDialog(
        onDismissRequest = { if (!clearing) onDismiss() },
        title = { Text(localizedText(appLanguage, "Kosongkan cache terpilih?", "Clear selected cache?")) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(localizedText(appLanguage, "Kategori yang dipilih akan dibersihkan daripada storan TDLib. Mesej tidak dipadam dan media boleh dimuat turun semula.", "Selected categories will be cleared from TDLib storage. Messages will not be deleted and media can be downloaded again."))
                Text(formatSize(selectedBytes) + " · ${selected.size} " + localizedText(appLanguage, "kategori", "categories"), color = AccentColor, fontWeight = FontWeight.Bold)
            }
        },
        confirmButton = { TextButton(enabled = !clearing && selected.isNotEmpty(), onClick = onConfirm) { Text(localizedText(appLanguage, "Sahkan & kosongkan", "Confirm & clear"), color = Color(0xFFFF8A80)) } },
        dismissButton = { TextButton(enabled = !clearing, onClick = onDismiss) { Text(localizedText(appLanguage, "Batal", "Cancel"), color = MutedText) } }
    )
}

@Composable
private fun SettingsIconTile(label: String, size: Int = 40) {
    val icon = when (label) {
        "Account", "Number", "Username", "Bio" -> Icons.Default.Person
        "Chat Settings", "Wallpaper", "Chat Appearance", "Theme", "Appearance", "Animations" -> Icons.Default.Chat
        "Privacy & Security", "Last Seen" -> Icons.Default.Lock
        "Notifications", "Sounds", "Calls", "Badges" -> Icons.Default.Campaign
        "Data and Storage", "Storage Usage", "Network Usage", "Automatic Media Download", "Data Usage Controls" -> Icons.Default.BarChart
        "Folders & Filters", "Manage folders and filters" -> Icons.Default.Groups
        "Power Saving", "Reduce power usage on low charge" -> Icons.Default.MicOff
        "Language", "App language" -> Icons.Default.Settings
        else -> Icons.Default.Settings
    }
    val color = when (label) {
        "Account", "Number", "Username", "Bio" -> Color(0xFF2688E8)
        "Chat Settings", "Wallpaper", "Chat Appearance", "Theme", "Appearance", "Animations" -> Color(0xFF26A69A)
        "Privacy & Security", "Last Seen" -> Color(0xFF8E69D8)
        "Notifications", "Sounds", "Calls", "Badges" -> Color(0xFFE59A32)
        "Data and Storage", "Storage Usage", "Network Usage", "Automatic Media Download", "Data Usage Controls" -> Color(0xFF269FBD)
        "Folders & Filters", "Manage folders and filters" -> Color(0xFFDA6B9C)
        "Power Saving", "Reduce power usage on low charge" -> Color(0xFFB18A32)
        "Language", "App language" -> Color(0xFF6679D8)
        else -> Color(0xFF6679D8)
    }
    Box(Modifier.size(size.dp).clip(RoundedCornerShape(11.dp)).background(color), contentAlignment = Alignment.Center) {
        Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size((size * 0.52f).dp))
    }
}

@Composable
private fun LastSeenSettings(appLanguage: String) {
    val showReadDate by TdLibEngine.lastSeenReadDateState
    val readDateLoading by TdLibEngine.lastSeenReadDateLoadingState
    val readDateMessage by TdLibEngine.lastSeenReadDateMessageState
    val privacy by TdLibEngine.lastSeenPrivacyState
    val privacyLoading by TdLibEngine.lastSeenPrivacyLoadingState
    val privacyMessage by TdLibEngine.lastSeenPrivacyMessageState
    var selectedPrivacy by remember(privacy) { mutableStateOf(privacy) }
    val lastSeenContacts by TdLibEngine.contactsState
    val lastSeenContactsLoading by TdLibEngine.contactsLoadingState
    val lastSeenAllow by TdLibEngine.lastSeenAllowExceptionsState
    val lastSeenRestrict by TdLibEngine.lastSeenRestrictExceptionsState
    var selectedLastSeenAllow by remember(lastSeenAllow) { mutableStateOf(lastSeenAllow.toSet()) }
    var selectedLastSeenRestrict by remember(lastSeenRestrict) { mutableStateOf(lastSeenRestrict.toSet()) }
    var showLastSeenAllowPicker by remember { mutableStateOf(false) }
    var showLastSeenRestrictPicker by remember { mutableStateOf(false) }
    var lastSeenContactSearch by remember { mutableStateOf("") }
    val profilePhotoPrivacy by TdLibEngine.profilePhotoPrivacyState
    val profilePhotoLoading by TdLibEngine.profilePhotoPrivacyLoadingState
    val profilePhotoMessage by TdLibEngine.profilePhotoPrivacyMessageState
    val profilePhotoAllow by TdLibEngine.profilePhotoAllowExceptionsState
    val profilePhotoRestrict by TdLibEngine.profilePhotoRestrictExceptionsState
    val publicPhotoLoading by TdLibEngine.publicProfilePhotoLoadingState
    val publicPhotoMessage by TdLibEngine.publicProfilePhotoMessageState
    var selectedPhotoPrivacy by remember(profilePhotoPrivacy) { mutableStateOf(profilePhotoPrivacy) }
    var selectedPhotoAllow by remember(profilePhotoAllow) { mutableStateOf(profilePhotoAllow.toSet()) }
    var selectedPhotoRestrict by remember(profilePhotoRestrict) { mutableStateOf(profilePhotoRestrict.toSet()) }
    var showPhotoAllowPicker by remember { mutableStateOf(false) }
    var showPhotoRestrictPicker by remember { mutableStateOf(false) }
    var photoContactSearch by remember { mutableStateOf("") }
    LaunchedEffect(Unit) { if (lastSeenContacts.isEmpty()) TdLibEngine.loadContacts(); TdLibEngine.loadReadDatePrivacy(); TdLibEngine.loadProfilePhotoPrivacy() }
    Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(16.dp)).padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text(localizedText(appLanguage, "Last Seen & Online", "Last seen & online"), color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(localizedText(appLanguage, "Pilih siapa yang boleh melihat masa terakhir anda aktif dan status dalam talian.", "Choose who can see your last seen time and online status."), color = MutedText, fontSize = 13.sp)
        Row(Modifier.fillMaxWidth().background(ThemePanelAlt, RoundedCornerShape(12.dp)).padding(horizontal = 12.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(localizedText(appLanguage, "Hide Read Time", "Hide Read Time"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                Text(localizedText(appLanguage, "Sembunyikan masa mesej dibaca dalam chat peribadi daripada pengguna yang tidak dapat melihat Last Seen anda. Tidak terpakai untuk group chat.", "Hide message read time in private chats from users who cannot see your Last Seen. This doesn't apply to group chats."), color = MutedText, fontSize = 11.sp)
            }
            Switch(checked = !showReadDate, onCheckedChange = { hide -> TdLibEngine.updateReadDatePrivacy(!hide) }, enabled = !readDateLoading)
        }
        if (readDateMessage.isNotBlank()) Text(readDateMessage, color = if (readDateMessage.startsWith("Gagal")) Color(0xFFFF8A80) else AccentColor, fontSize = 12.sp)
        listOf("Everyone" to localizedText(appLanguage, "Semua orang", "Everyone"), "Contacts" to localizedText(appLanguage, "Kenalan saya", "My contacts"), "Nobody" to localizedText(appLanguage, "Tiada siapa", "Nobody")).forEach { option ->
            Row(
                Modifier.fillMaxWidth()
                    .background(if (selectedPrivacy == option.first) Color(0xFF173B55) else ThemePanelAlt, RoundedCornerShape(12.dp))
                    .clickable { selectedPrivacy = option.first }
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(option.second, color = ThemeText, fontWeight = FontWeight.SemiBold)
                    Text(option.first, color = MutedText, fontSize = 11.sp)
                }
                if (selectedPrivacy == option.first) Icon(Icons.Default.Check, contentDescription = localizedText(appLanguage, "Dipilih", "Selected"), tint = AccentColor)
            }
        }
        Button(onClick = { TdLibEngine.updateLastSeenPrivacy(selectedPrivacy) }, enabled = !privacyLoading, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = AccentColor)) { Text(if (privacyLoading) localizedText(appLanguage, "Memuatkan...", "Loading...") else localizedText(appLanguage, "Simpan tetapan", "Save settings"), color = ThemeText) }
        if (privacyMessage.isNotBlank()) Text(privacyMessage, color = if (privacyMessage.startsWith("Gagal")) Color(0xFFFF8A80) else AccentColor, fontSize = 12.sp)
        Divider(color = MutedText.copy(alpha = 0.25f))
        Text(localizedText(appLanguage, "Add exceptions", "Add exceptions"), color = ThemeText, fontWeight = FontWeight.SemiBold)
        Text(localizedText(appLanguage, "Always Allow · ${selectedLastSeenAllow.size} kenalan", "Always Allow · ${selectedLastSeenAllow.size} contacts"), color = MutedText, fontSize = 12.sp)
        OutlinedButton(onClick = { lastSeenContactSearch = ""; showLastSeenAllowPicker = true }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "Pilih kenalan", "Choose contacts"), color = AccentColor) }
        Text(localizedText(appLanguage, "Never Allow · ${selectedLastSeenRestrict.size} kenalan", "Never Allow · ${selectedLastSeenRestrict.size} contacts"), color = MutedText, fontSize = 12.sp)
        OutlinedButton(onClick = { lastSeenContactSearch = ""; showLastSeenRestrictPicker = true }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "Pilih kenalan", "Choose contacts"), color = AccentColor) }
        Button(onClick = { TdLibEngine.updateLastSeenPrivacy(selectedPrivacy, selectedLastSeenAllow.toList(), selectedLastSeenRestrict.toList()) }, enabled = !privacyLoading, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = AccentColor)) { Text(localizedText(appLanguage, "Simpan tetapan & pengecualian", "Save settings & exceptions"), color = ThemeText) }
        Divider(color = MutedText.copy(alpha = 0.25f))
        Text(localizedText(appLanguage, "Who can see my profile photo", "Who can see my profile photo"), color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(localizedText(appLanguage, "Pilih siapa yang boleh melihat gambar profil anda.", "Choose who can see your profile photo."), color = MutedText, fontSize = 13.sp)
        listOf("Everyone" to localizedText(appLanguage, "Semua orang", "Everyone"), "Contacts" to localizedText(appLanguage, "Kenalan saya", "My contacts"), "Nobody" to localizedText(appLanguage, "Tiada siapa", "Nobody")).forEach { option ->
            Row(Modifier.fillMaxWidth().background(if (selectedPhotoPrivacy == option.first) Color(0xFF173B55) else ThemePanelAlt, RoundedCornerShape(12.dp)).clickable { selectedPhotoPrivacy = option.first }.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(option.second, color = ThemeText, modifier = Modifier.weight(1f))
                if (selectedPhotoPrivacy == option.first) Icon(Icons.Default.Check, contentDescription = localizedText(appLanguage, "Dipilih", "Selected"), tint = AccentColor)
            }
        }
        Text(localizedText(appLanguage, "Add exception", "Add exception"), color = ThemeText, fontWeight = FontWeight.SemiBold)
        Text(localizedText(appLanguage, "Always Allow · ${selectedPhotoAllow.size} kenalan", "Always Allow · ${selectedPhotoAllow.size} contacts"), color = MutedText, fontSize = 12.sp)
        OutlinedButton(onClick = { photoContactSearch = ""; showPhotoAllowPicker = true }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "Pilih kenalan", "Choose contacts"), color = AccentColor) }
        Text(localizedText(appLanguage, "Never Allow · ${selectedPhotoRestrict.size} kenalan", "Never Allow · ${selectedPhotoRestrict.size} contacts"), color = MutedText, fontSize = 12.sp)
        OutlinedButton(onClick = { photoContactSearch = ""; showPhotoRestrictPicker = true }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "Pilih kenalan", "Choose contacts"), color = AccentColor) }
        Button(onClick = { TdLibEngine.updateProfilePhotoPrivacy(selectedPhotoPrivacy, selectedPhotoAllow.toList(), selectedPhotoRestrict.toList()) }, enabled = !profilePhotoLoading, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = AccentColor)) { Text(localizedText(appLanguage, "Simpan tetapan gambar profil", "Save profile photo settings"), color = ThemeText) }
        if (profilePhotoMessage.isNotBlank()) Text(profilePhotoMessage, color = if (profilePhotoMessage.startsWith("Gagal")) Color(0xFFFF8A80) else AccentColor, fontSize = 12.sp)
        Divider(color = MutedText.copy(alpha = 0.25f))
        Text(localizedText(appLanguage, "Set public photo", "Set public photo"), color = ThemeText, fontWeight = FontWeight.SemiBold)
        Text(localizedText(appLanguage, "Jadikan gambar profil semasa sebagai gambar awam yang masih boleh dilihat apabila gambar utama disembunyikan oleh tetapan privasi.", "Use your current profile photo as a public photo that remains visible when your main photo is hidden by privacy settings."), color = MutedText, fontSize = 12.sp)
        Button(onClick = { TdLibEngine.setCurrentProfilePhotoAsPublic() }, enabled = !publicPhotoLoading, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = AccentColor)) { Text(if (publicPhotoLoading) localizedText(appLanguage, "Memproses...", "Working...") else localizedText(appLanguage, "Set public photo", "Set public photo"), color = ThemeText) }
        if (publicPhotoMessage.isNotBlank()) Text(publicPhotoMessage, color = if (publicPhotoMessage.startsWith("Gagal") || publicPhotoMessage.startsWith("Tiada")) Color(0xFFFF8A80) else AccentColor, fontSize = 12.sp)
        ForwardedLinkPrivacySettings(appLanguage)
        CallPrivacySettings(appLanguage)
    }
    if (showPhotoAllowPicker || showPhotoRestrictPicker) {
        val allowPhotoMode = showPhotoAllowPicker
        val chosenPhoto = if (allowPhotoMode) selectedPhotoAllow else selectedPhotoRestrict
        AlertDialog(
            onDismissRequest = { showPhotoAllowPicker = false; showPhotoRestrictPicker = false },
            title = { Text(if (allowPhotoMode) "Always Allow" else "Never Allow", color = ThemeText) },
            text = {
                Column(Modifier.fillMaxWidth().heightIn(max = 420.dp)) {
                    OutlinedTextField(value = photoContactSearch, onValueChange = { photoContactSearch = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, placeholder = { Text(localizedText(appLanguage, "Cari kenalan", "Search contacts")) }, leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) })
                    val filteredPhotoContacts = lastSeenContacts.filter { it.name.contains(photoContactSearch.trim(), ignoreCase = true) }.sortedBy { it.name.lowercase() }
                    when {
                        lastSeenContactsLoading && lastSeenContacts.isEmpty() -> Box(Modifier.fillMaxWidth().height(180.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = AccentColor) }
                        filteredPhotoContacts.isEmpty() -> Box(Modifier.fillMaxWidth().height(100.dp), contentAlignment = Alignment.Center) { Text(localizedText(appLanguage, "Kenalan tidak ditemui.", "No contacts found."), color = MutedText) }
                        else -> LazyColumn(Modifier.fillMaxWidth().heightIn(max = 300.dp)) {
                            items(filteredPhotoContacts, key = { it.userId }) { person ->
                                Row(Modifier.fillMaxWidth().heightIn(min = 52.dp).clickable {
                                    if (allowPhotoMode) selectedPhotoAllow = if (person.userId in selectedPhotoAllow) selectedPhotoAllow - person.userId else selectedPhotoAllow + person.userId
                                    else selectedPhotoRestrict = if (person.userId in selectedPhotoRestrict) selectedPhotoRestrict - person.userId else selectedPhotoRestrict + person.userId
                                }, verticalAlignment = Alignment.CenterVertically) {
                                    Checkbox(checked = person.userId in chosenPhoto, onCheckedChange = { checked ->
                                        if (allowPhotoMode) selectedPhotoAllow = if (checked) selectedPhotoAllow + person.userId else selectedPhotoAllow - person.userId
                                        else selectedPhotoRestrict = if (checked) selectedPhotoRestrict + person.userId else selectedPhotoRestrict - person.userId
                                    })
                                    Text(person.name, color = ThemeText, modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showPhotoAllowPicker = false; showPhotoRestrictPicker = false; photoContactSearch = "" }) { Text(localizedText(appLanguage, "Selesai", "Done"), color = AccentColor) } },
            containerColor = PanelColor
        )
    }
    if (showLastSeenAllowPicker || showLastSeenRestrictPicker) {
        val allowMode = showLastSeenAllowPicker
        val chosen = if (allowMode) selectedLastSeenAllow else selectedLastSeenRestrict
        AlertDialog(
            onDismissRequest = { showLastSeenAllowPicker = false; showLastSeenRestrictPicker = false },
            title = { Text(if (allowMode) "Always Allow" else "Never Allow", color = ThemeText) },
            text = {
                Column(Modifier.fillMaxWidth().heightIn(max = 420.dp)) {
                    OutlinedTextField(value = lastSeenContactSearch, onValueChange = { lastSeenContactSearch = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, placeholder = { Text(localizedText(appLanguage, "Cari kenalan", "Search contacts")) }, leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) })
                    val filtered = lastSeenContacts.filter { it.name.contains(lastSeenContactSearch.trim(), ignoreCase = true) }.sortedBy { it.name.lowercase() }
                    when {
                        lastSeenContactsLoading && lastSeenContacts.isEmpty() -> Box(Modifier.fillMaxWidth().height(180.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = AccentColor) }
                        filtered.isEmpty() -> Box(Modifier.fillMaxWidth().height(100.dp), contentAlignment = Alignment.Center) { Text(localizedText(appLanguage, "Kenalan tidak ditemui.", "No contacts found."), color = MutedText) }
                        else -> LazyColumn(Modifier.fillMaxWidth().heightIn(max = 300.dp)) {
                            items(filtered, key = { it.userId }) { person ->
                                Row(Modifier.fillMaxWidth().heightIn(min = 52.dp).clickable {
                                    if (allowMode) selectedLastSeenAllow = if (person.userId in selectedLastSeenAllow) selectedLastSeenAllow - person.userId else selectedLastSeenAllow + person.userId
                                    else selectedLastSeenRestrict = if (person.userId in selectedLastSeenRestrict) selectedLastSeenRestrict - person.userId else selectedLastSeenRestrict + person.userId
                                }, verticalAlignment = Alignment.CenterVertically) {
                                    Checkbox(checked = person.userId in chosen, onCheckedChange = { checked ->
                                        if (allowMode) selectedLastSeenAllow = if (checked) selectedLastSeenAllow + person.userId else selectedLastSeenAllow - person.userId
                                        else selectedLastSeenRestrict = if (checked) selectedLastSeenRestrict + person.userId else selectedLastSeenRestrict - person.userId
                                    })
                                    Text(person.name, color = ThemeText, modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showLastSeenAllowPicker = false; showLastSeenRestrictPicker = false; lastSeenContactSearch = "" }) { Text(localizedText(appLanguage, "Selesai", "Done"), color = AccentColor) } },
            containerColor = PanelColor
        )
    }

}


@Composable
private fun ForwardedLinkPrivacySettings(appLanguage: String) {
    val privacy by TdLibEngine.forwardedLinkPrivacyState
    val loading by TdLibEngine.forwardedLinkPrivacyLoadingState
    val message by TdLibEngine.forwardedLinkPrivacyMessageState
    val allow by TdLibEngine.forwardedLinkAllowExceptionsState
    val restrict by TdLibEngine.forwardedLinkRestrictExceptionsState
    val contacts by TdLibEngine.contactsState
    val contactsLoading by TdLibEngine.contactsLoadingState
    var selectedPrivacy by remember(privacy) { mutableStateOf(privacy) }
    var selectedAllow by remember(allow) { mutableStateOf(allow.toSet()) }
    var selectedRestrict by remember(restrict) { mutableStateOf(restrict.toSet()) }
    var showAllowPicker by remember { mutableStateOf(false) }
    var showRestrictPicker by remember { mutableStateOf(false) }
    var contactSearch by remember { mutableStateOf("") }
    LaunchedEffect(Unit) {
        if (contacts.isEmpty()) TdLibEngine.loadContacts()
        TdLibEngine.loadForwardedLinkPrivacy()
    }
    Divider(color = MutedText.copy(alpha = 0.25f))
    Text(localizedText(appLanguage, "Who can add a link to my account when forwarding my messages", "Who can add a link to my account when forwarding my messages"), color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    Text(localizedText(appLanguage, "Kawal sama ada pautan ke akaun anda dipaparkan apabila orang lain forward mesej anda.", "Control whether a link to your account is included when other people forward your messages."), color = MutedText, fontSize = 13.sp)
    listOf("Everyone" to localizedText(appLanguage, "Semua orang", "Everyone"), "Contacts" to localizedText(appLanguage, "Kenalan saya", "My contacts"), "Nobody" to localizedText(appLanguage, "Tiada siapa", "Nobody")).forEach { option ->
        Row(Modifier.fillMaxWidth().background(if (selectedPrivacy == option.first) Color(0xFF173B55) else ThemePanelAlt, RoundedCornerShape(12.dp)).clickable { selectedPrivacy = option.first }.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(option.second, color = ThemeText, modifier = Modifier.weight(1f))
            if (selectedPrivacy == option.first) Icon(Icons.Default.Check, contentDescription = localizedText(appLanguage, "Dipilih", "Selected"), tint = AccentColor)
        }
    }
    Text(localizedText(appLanguage, "Add exceptions", "Add exceptions"), color = ThemeText, fontWeight = FontWeight.SemiBold)
    Text(localizedText(appLanguage, "Always Allow · ${selectedAllow.size} kenalan", "Always Allow · ${selectedAllow.size} contacts"), color = MutedText, fontSize = 12.sp)
    OutlinedButton(onClick = { contactSearch = ""; showAllowPicker = true }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "Pilih kenalan", "Choose contacts"), color = AccentColor) }
    Text(localizedText(appLanguage, "Never Allow · ${selectedRestrict.size} kenalan", "Never Allow · ${selectedRestrict.size} contacts"), color = MutedText, fontSize = 12.sp)
    OutlinedButton(onClick = { contactSearch = ""; showRestrictPicker = true }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "Pilih kenalan", "Choose contacts"), color = AccentColor) }
    Button(onClick = { TdLibEngine.updateForwardedLinkPrivacy(selectedPrivacy, selectedAllow.toList(), selectedRestrict.toList()) }, enabled = !loading, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = AccentColor)) {
        Text(if (loading) localizedText(appLanguage, "Menyimpan...", "Saving...") else localizedText(appLanguage, "Simpan tetapan forward", "Save forwarding settings"), color = ThemeText)
    }
    if (message.isNotBlank()) Text(message, color = if (message.startsWith("Gagal")) Color(0xFFFF8A80) else AccentColor, fontSize = 12.sp)
    if (showAllowPicker || showRestrictPicker) {
        val allowMode = showAllowPicker
        val chosen = if (allowMode) selectedAllow else selectedRestrict
        AlertDialog(
            onDismissRequest = { showAllowPicker = false; showRestrictPicker = false },
            title = { Text(if (allowMode) "Always Allow" else "Never Allow", color = ThemeText) },
            text = {
                Column(Modifier.fillMaxWidth().heightIn(max = 420.dp)) {
                    OutlinedTextField(value = contactSearch, onValueChange = { contactSearch = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, placeholder = { Text(localizedText(appLanguage, "Cari kenalan", "Search contacts")) }, leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) })
                    val filtered = contacts.filter { it.name.contains(contactSearch.trim(), ignoreCase = true) }.sortedBy { it.name.lowercase() }
                    when {
                        contactsLoading && contacts.isEmpty() -> Box(Modifier.fillMaxWidth().height(180.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = AccentColor) }
                        filtered.isEmpty() -> Box(Modifier.fillMaxWidth().height(100.dp), contentAlignment = Alignment.Center) { Text(localizedText(appLanguage, "Kenalan tidak ditemui.", "No contacts found."), color = MutedText) }
                        else -> LazyColumn(Modifier.fillMaxWidth().heightIn(max = 300.dp)) {
                            items(filtered, key = { it.userId }) { person ->
                                Row(Modifier.fillMaxWidth().heightIn(min = 52.dp).clickable {
                                    if (allowMode) selectedAllow = if (person.userId in selectedAllow) selectedAllow - person.userId else selectedAllow + person.userId
                                    else selectedRestrict = if (person.userId in selectedRestrict) selectedRestrict - person.userId else selectedRestrict + person.userId
                                }, verticalAlignment = Alignment.CenterVertically) {
                                    Checkbox(checked = person.userId in chosen, onCheckedChange = { checked ->
                                        if (allowMode) selectedAllow = if (checked) selectedAllow + person.userId else selectedAllow - person.userId
                                        else selectedRestrict = if (checked) selectedRestrict + person.userId else selectedRestrict - person.userId
                                    })
                                    Text(person.name, color = ThemeText, modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showAllowPicker = false; showRestrictPicker = false; contactSearch = "" }) { Text(localizedText(appLanguage, "Selesai", "Done"), color = AccentColor) } },
            containerColor = PanelColor
        )
    }
}

@Composable
private fun CallPrivacySettings(appLanguage: String) {
    val callPrivacy by TdLibEngine.callPrivacyState
    val callLoading by TdLibEngine.callPrivacyLoadingState
    val callMessage by TdLibEngine.callPrivacyMessageState
    val allow by TdLibEngine.callAllowExceptionsState
    val restrict by TdLibEngine.callRestrictExceptionsState
    val peerPrivacy by TdLibEngine.peerToPeerPrivacyState
    val peerLoading by TdLibEngine.peerToPeerPrivacyLoadingState
    val peerMessage by TdLibEngine.peerToPeerPrivacyMessageState
    val peerAllow by TdLibEngine.peerToPeerAllowExceptionsState
    val peerRestrict by TdLibEngine.peerToPeerRestrictExceptionsState
    val contacts by TdLibEngine.contactsState
    val contactsLoading by TdLibEngine.contactsLoadingState
    var selectedCall by remember(callPrivacy) { mutableStateOf(callPrivacy) }
    var selectedAllow by remember(allow) { mutableStateOf(allow.toSet()) }
    var selectedRestrict by remember(restrict) { mutableStateOf(restrict.toSet()) }
    var selectedPeer by remember(peerPrivacy) { mutableStateOf(peerPrivacy) }
    var selectedPeerAllow by remember(peerAllow) { mutableStateOf(peerAllow.toSet()) }
    var selectedPeerRestrict by remember(peerRestrict) { mutableStateOf(peerRestrict.toSet()) }
    var showAllowPicker by remember { mutableStateOf(false) }
    var showRestrictPicker by remember { mutableStateOf(false) }
    var showPeerAllowPicker by remember { mutableStateOf(false) }
    var showPeerRestrictPicker by remember { mutableStateOf(false) }
    var contactSearch by remember { mutableStateOf("") }
    val options = listOf(
        "Everyone" to localizedText(appLanguage, "Semua orang", "Everyone"),
        "Contacts" to localizedText(appLanguage, "Kenalan saya", "My contacts"),
        "Nobody" to localizedText(appLanguage, "Tiada siapa", "Nobody")
    )
    LaunchedEffect(Unit) {
        if (contacts.isEmpty()) TdLibEngine.loadContacts()
        TdLibEngine.loadCallPrivacy()
        TdLibEngine.loadPeerToPeerPrivacy()
    }
    Column(Modifier.fillMaxWidth().padding(top = 12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Divider(color = MutedText.copy(alpha = 0.25f))
        Text("Who can call me", color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(localizedText(appLanguage, "Pilih siapa yang dibenarkan membuat panggilan suara atau video kepada anda.", "Choose who can make voice or video calls to you."), color = MutedText, fontSize = 13.sp)
        options.forEach { option ->
            Row(Modifier.fillMaxWidth().background(if (selectedCall == option.first) Color(0xFF173B55) else ThemePanelAlt, RoundedCornerShape(12.dp)).clickable { selectedCall = option.first }.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(option.second, color = ThemeText, modifier = Modifier.weight(1f))
                if (selectedCall == option.first) Icon(Icons.Default.Check, contentDescription = localizedText(appLanguage, "Dipilih", "Selected"), tint = AccentColor)
            }
        }
        Text("Add exceptions", color = ThemeText, fontWeight = FontWeight.SemiBold)
        Text("Always Allow · ${selectedAllow.size} contacts", color = MutedText, fontSize = 12.sp)
        OutlinedButton(onClick = { contactSearch = ""; showAllowPicker = true }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "Pilih kenalan", "Choose contacts"), color = AccentColor) }
        Text("Never Allow · ${selectedRestrict.size} contacts", color = MutedText, fontSize = 12.sp)
        OutlinedButton(onClick = { contactSearch = ""; showRestrictPicker = true }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "Pilih kenalan", "Choose contacts"), color = AccentColor) }
        Button(onClick = { TdLibEngine.updateCallPrivacy(selectedCall, selectedAllow.toList(), selectedRestrict.toList()) }, enabled = !callLoading, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = AccentColor)) {
            Text(if (callLoading) localizedText(appLanguage, "Menyimpan...", "Saving...") else localizedText(appLanguage, "Simpan tetapan panggilan", "Save call settings"), color = ThemeText)
        }
        if (callMessage.isNotBlank()) Text(callMessage, color = if (callMessage.startsWith("Gagal")) Color(0xFFFF8A80) else AccentColor, fontSize = 12.sp)
        Divider(color = MutedText.copy(alpha = 0.25f))
        Text("Use peer-to-peer with", color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(localizedText(appLanguage, "Panggilan peer-to-peer boleh mendedahkan alamat IP anda kepada pihak satu lagi. Pilih siapa yang dibenarkan menggunakan sambungan terus.", "Peer-to-peer calls may reveal your IP address to the other person. Choose who can use a direct connection."), color = MutedText, fontSize = 13.sp)
        options.forEach { option ->
            Row(Modifier.fillMaxWidth().background(if (selectedPeer == option.first) Color(0xFF173B55) else ThemePanelAlt, RoundedCornerShape(12.dp)).clickable { selectedPeer = option.first }.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(option.second, color = ThemeText, modifier = Modifier.weight(1f))
                if (selectedPeer == option.first) Icon(Icons.Default.Check, contentDescription = localizedText(appLanguage, "Dipilih", "Selected"), tint = AccentColor)
            }
        }
        Text("Add exceptions", color = ThemeText, fontWeight = FontWeight.SemiBold)
        Text("Always Allow · ${selectedPeerAllow.size} contacts", color = MutedText, fontSize = 12.sp)
        OutlinedButton(onClick = { contactSearch = ""; showPeerAllowPicker = true }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "Pilih kenalan", "Choose contacts"), color = AccentColor) }
        Text("Never Allow · ${selectedPeerRestrict.size} contacts", color = MutedText, fontSize = 12.sp)
        OutlinedButton(onClick = { contactSearch = ""; showPeerRestrictPicker = true }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "Pilih kenalan", "Choose contacts"), color = AccentColor) }
        Button(onClick = { TdLibEngine.updatePeerToPeerPrivacy(selectedPeer, selectedPeerAllow.toList(), selectedPeerRestrict.toList()) }, enabled = !peerLoading, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = AccentColor)) {
            Text(if (peerLoading) localizedText(appLanguage, "Menyimpan...", "Saving...") else localizedText(appLanguage, "Simpan tetapan peer-to-peer", "Save peer-to-peer settings"), color = ThemeText)
        }
        if (peerMessage.isNotBlank()) Text(peerMessage, color = if (peerMessage.startsWith("Gagal")) Color(0xFFFF8A80) else AccentColor, fontSize = 12.sp)
    }
    if (showAllowPicker || showRestrictPicker || showPeerAllowPicker || showPeerRestrictPicker) {
        val peerMode = showPeerAllowPicker || showPeerRestrictPicker
        val allowMode = showAllowPicker || showPeerAllowPicker
        val chosen = when { peerMode && allowMode -> selectedPeerAllow; peerMode -> selectedPeerRestrict; allowMode -> selectedAllow; else -> selectedRestrict }
        AlertDialog(
            onDismissRequest = { showAllowPicker = false; showRestrictPicker = false; showPeerAllowPicker = false; showPeerRestrictPicker = false },
            title = { Text(if (allowMode) "Always Allow" else "Never Allow", color = ThemeText) },
            text = {
                Column(Modifier.fillMaxWidth().heightIn(max = 420.dp)) {
                    OutlinedTextField(value = contactSearch, onValueChange = { contactSearch = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, placeholder = { Text(localizedText(appLanguage, "Cari kenalan", "Search contacts")) }, leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) })
                    val filtered = contacts.filter { it.name.contains(contactSearch.trim(), ignoreCase = true) }.sortedBy { it.name.lowercase() }
                    when {
                        contactsLoading && contacts.isEmpty() -> Box(Modifier.fillMaxWidth().height(180.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = AccentColor) }
                        filtered.isEmpty() -> Box(Modifier.fillMaxWidth().height(100.dp), contentAlignment = Alignment.Center) { Text(localizedText(appLanguage, "Kenalan tidak ditemui.", "No contacts found."), color = MutedText) }
                        else -> LazyColumn(Modifier.fillMaxWidth().heightIn(max = 300.dp)) {
                            items(filtered, key = { it.userId }) { person ->
                                Row(Modifier.fillMaxWidth().heightIn(min = 52.dp).clickable {
                                    if (peerMode && allowMode) selectedPeerAllow = if (person.userId in selectedPeerAllow) selectedPeerAllow - person.userId else selectedPeerAllow + person.userId
                                    else if (peerMode) selectedPeerRestrict = if (person.userId in selectedPeerRestrict) selectedPeerRestrict - person.userId else selectedPeerRestrict + person.userId
                                    else if (allowMode) selectedAllow = if (person.userId in selectedAllow) selectedAllow - person.userId else selectedAllow + person.userId
                                    else selectedRestrict = if (person.userId in selectedRestrict) selectedRestrict - person.userId else selectedRestrict + person.userId
                                }, verticalAlignment = Alignment.CenterVertically) {
                                    Checkbox(checked = person.userId in chosen, onCheckedChange = { checked ->
                                        if (peerMode && allowMode) selectedPeerAllow = if (checked) selectedPeerAllow + person.userId else selectedPeerAllow - person.userId
                                        else if (peerMode) selectedPeerRestrict = if (checked) selectedPeerRestrict + person.userId else selectedPeerRestrict - person.userId
                                        else if (allowMode) selectedAllow = if (checked) selectedAllow + person.userId else selectedAllow - person.userId
                                        else selectedRestrict = if (checked) selectedRestrict + person.userId else selectedRestrict - person.userId
                                    })
                                    Text(person.name, color = ThemeText, modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showAllowPicker = false; showRestrictPicker = false; showPeerAllowPicker = false; showPeerRestrictPicker = false; contactSearch = "" }) { Text(localizedText(appLanguage, "Selesai", "Done"), color = AccentColor) } },
            containerColor = PanelColor
        )
    }
}

@Composable
private fun PhoneNumberSettings(appLanguage: String, phoneNumber: String) {
    val context = LocalContext.current
    val showPrivacy by TdLibEngine.phoneNumberPrivacyState
    val findPrivacy by TdLibEngine.phoneFindingPrivacyState
    val phoneLoading by TdLibEngine.phonePrivacyLoadingState
    val phoneMessage by TdLibEngine.phonePrivacyMessageState
    val phoneContacts by TdLibEngine.contactsState
    val contactsLoading by TdLibEngine.contactsLoadingState
    val contactsError by TdLibEngine.contactsErrorState
    val savedAllow by TdLibEngine.phoneAllowExceptionsState
    val savedRestrict by TdLibEngine.phoneRestrictExceptionsState
    var selectedAllow by remember(savedAllow) { mutableStateOf(savedAllow.toSet()) }
    var selectedRestrict by remember(savedRestrict) { mutableStateOf(savedRestrict.toSet()) }
    var selectedShow by remember(showPrivacy) { mutableStateOf(showPrivacy) }
    var selectedFind by remember(findPrivacy) { mutableStateOf(findPrivacy) }
    var showAllowPicker by remember { mutableStateOf(false) }
    var showRestrictPicker by remember { mutableStateOf(false) }
    var contactSearch by remember { mutableStateOf("") }
    val options = listOf("Everyone" to localizedText(appLanguage, "Semua orang", "Everybody"), "Contacts" to localizedText(appLanguage, "Kenalan saya", "My contacts"), "Nobody" to localizedText(appLanguage, "Tiada siapa", "Nobody"))
    val normalizedPhone = phoneNumber.filter { it.isDigit() }
    val publicLink = if (normalizedPhone.isNotBlank()) "https://t.me/+$normalizedPhone" else ""

    Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(16.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(localizedText(appLanguage, "Phone Number", "Phone Number"), color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(localizedText(appLanguage, "Who can see my phone number", "Who can see my phone number"), color = ThemeText, fontWeight = FontWeight.SemiBold)
        options.forEach { option ->
            Row(Modifier.fillMaxWidth().clickable { selectedShow = option.first }.padding(vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = selectedShow == option.first, onClick = { selectedShow = option.first })
                Text(option.second, color = ThemeText)
            }
        }
        Divider(color = MutedText.copy(alpha = 0.25f))
        Text(localizedText(appLanguage, "Who can find me by my number", "Who can find me by my number"), color = ThemeText, fontWeight = FontWeight.SemiBold)
        options.forEach { option ->
            Row(Modifier.fillMaxWidth().clickable { selectedFind = option.first }.padding(vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = selectedFind == option.first, onClick = { selectedFind = option.first })
                Text(option.second, color = ThemeText)
            }
        }
        Button(onClick = { TdLibEngine.updatePhonePrivacy(selectedShow, selectedFind) }, enabled = !phoneLoading, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = AccentColor)) {
            Text(localizedText(appLanguage, "Simpan tetapan", "Save settings"), color = ThemeText)
        }
        if (phoneMessage.isNotBlank()) Text(phoneMessage, color = if (phoneMessage.startsWith("Gagal")) Color(0xFFFF8A80) else AccentColor, fontSize = 12.sp)
    }

    Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(16.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(localizedText(appLanguage, "Public link opens a chat with me", "Public link opens a chat with me"), color = ThemeText, fontWeight = FontWeight.SemiBold)
        Text(if (publicLink.isNotBlank()) publicLink else localizedText(appLanguage, "Nombor telefon akaun belum tersedia.", "Account phone number is not available."), color = MutedText, fontSize = 13.sp)
        if (publicLink.isNotBlank()) OutlinedButton(onClick = {
            val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
            clipboard.setPrimaryClip(android.content.ClipData.newPlainText("NT-CHAT phone link", publicLink))
            android.widget.Toast.makeText(context, localizedText(appLanguage, "Pautan disalin", "Link copied"), android.widget.Toast.LENGTH_SHORT).show()
        }) { Text(localizedText(appLanguage, "Salin pautan", "Copy link"), color = AccentColor) }
        Text(localizedText(appLanguage, "Pautan ini menggunakan nombor telefon dan hanya berfungsi jika tetapan carian nombor membenarkannya.", "This link uses your phone number and works only when your phone-number discovery privacy allows it."), color = MutedText, fontSize = 11.sp)
    }

    Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(16.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(localizedText(appLanguage, "Add exceptions", "Add exceptions"), color = ThemeText, fontWeight = FontWeight.SemiBold)
        Text(localizedText(appLanguage, "Always Allow", "Always Allow"), color = AccentColor, fontWeight = FontWeight.SemiBold)
        Text(localizedText(appLanguage, "${selectedAllow.size} kenalan dipilih", "${selectedAllow.size} contacts selected"), color = MutedText, fontSize = 12.sp)
        OutlinedButton(onClick = { contactSearch = ""; showAllowPicker = true }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "Pilih kenalan", "Choose contacts"), color = AccentColor) }
        Divider(color = MutedText.copy(alpha = 0.25f))
        Text(localizedText(appLanguage, "Never Allow", "Never Allow"), color = AccentColor, fontWeight = FontWeight.SemiBold)
        Text(localizedText(appLanguage, "${selectedRestrict.size} kenalan dipilih", "${selectedRestrict.size} contacts selected"), color = MutedText, fontSize = 12.sp)
        OutlinedButton(onClick = { contactSearch = ""; showRestrictPicker = true }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "Pilih kenalan", "Choose contacts"), color = AccentColor) }
        if (contactsLoading) CircularProgressIndicator(color = AccentColor, modifier = Modifier.size(22.dp))
        if (contactsError.isNotBlank()) Text(contactsError, color = Color(0xFFFF8A80), fontSize = 12.sp)
        Button(onClick = { TdLibEngine.updatePhonePrivacy(selectedShow, selectedFind, selectedAllow.toList(), selectedRestrict.toList()) }, enabled = !phoneLoading, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = AccentColor)) {
            Text(localizedText(appLanguage, "Simpan pengecualian", "Save exceptions"), color = ThemeText)
        }
    }

    if (showAllowPicker || showRestrictPicker) {
        val allowMode = showAllowPicker
        val selected = if (allowMode) selectedAllow else selectedRestrict
        AlertDialog(
            onDismissRequest = { showAllowPicker = false; showRestrictPicker = false },
            title = { Text(localizedText(appLanguage, if (allowMode) "Always Allow" else "Never Allow", if (allowMode) "Always Allow" else "Never Allow"), color = ThemeText) },
            text = {
                Column(Modifier.fillMaxWidth().heightIn(max = 420.dp)) {
                    OutlinedTextField(
                        value = contactSearch,
                        onValueChange = { contactSearch = it },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        label = { Text(localizedText(appLanguage, "Cari kenalan", "Search contacts")) },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) }
                    )
                    val filteredPhoneContacts = phoneContacts
                        .asSequence()
                        .filter { it.name.contains(contactSearch.trim(), ignoreCase = true) }
                        .sortedBy { it.name.lowercase() }
                        .toList()
                    when {
                        contactsLoading && phoneContacts.isEmpty() -> Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = AccentColor)
                        }
                        phoneContacts.isEmpty() -> Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                            Text(localizedText(appLanguage, "Tiada kenalan tersedia.", "No contacts available."), color = MutedText)
                        }
                        filteredPhoneContacts.isEmpty() -> Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                            Text(localizedText(appLanguage, "Kenalan tidak ditemui.", "No contacts found."), color = MutedText)
                        }
                        else -> LazyColumn(
                            modifier = Modifier.fillMaxWidth().weight(1f),
                            contentPadding = PaddingValues(vertical = 4.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            items(filteredPhoneContacts, key = { it.userId }) { person ->
                                Row(
                                    Modifier.fillMaxWidth()
                                        .heightIn(min = 52.dp)
                                        .clickable {
                                            if (allowMode) selectedAllow = if (person.userId in selectedAllow) selectedAllow - person.userId else selectedAllow + person.userId
                                            else selectedRestrict = if (person.userId in selectedRestrict) selectedRestrict - person.userId else selectedRestrict + person.userId
                                        }
                                        .padding(horizontal = 4.dp, vertical = 3.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Checkbox(
                                        checked = person.userId in selected,
                                        onCheckedChange = { checked ->
                                            if (allowMode) selectedAllow = if (checked) selectedAllow + person.userId else selectedAllow - person.userId
                                            else selectedRestrict = if (checked) selectedRestrict + person.userId else selectedRestrict - person.userId
                                        }
                                    )
                                    Text(person.name, color = ThemeText, modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showAllowPicker = false; showRestrictPicker = false; contactSearch = "" }) { Text(localizedText(appLanguage, "Selesai", "Done"), color = AccentColor) } },
            containerColor = PanelColor
        )
    }
}

@Composable
private fun DefaultAutoDeleteSettings(appLanguage: String) {
    val currentTime by TdLibEngine.defaultAutoDeleteTimeState
    val loading by TdLibEngine.defaultAutoDeleteLoadingState
    val message by TdLibEngine.defaultAutoDeleteMessageState
    val options = listOf(
        0 to localizedText(appLanguage, "Dimatikan", "Off"),
        86400 to localizedText(appLanguage, "1 hari", "1 day"),
        604800 to localizedText(appLanguage, "1 minggu", "1 week"),
        2592000 to localizedText(appLanguage, "1 bulan", "1 month")
    )
    Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(16.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(localizedText(appLanguage, "Auto-Delete Messages", "Auto-Delete Messages"), color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(localizedText(appLanguage, "Tetapan ini digunakan sebagai tempoh auto-delete lalai untuk chat baharu. Tetapan auto-delete bagi chat sedia ada tidak berubah.", "This sets the default auto-delete timer for new chats. Existing chats keep their current auto-delete settings."), color = MutedText, fontSize = 12.sp)
        options.forEach { (seconds, label) ->
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = currentTime == seconds, onClick = { TdLibEngine.setDefaultAutoDeleteTime(seconds) }, enabled = !loading)
                Text(label, modifier = Modifier.weight(1f).clickable(enabled = !loading) { TdLibEngine.setDefaultAutoDeleteTime(seconds) }, color = ThemeText, fontSize = 14.sp)
            }
        }
        if (loading) CircularProgressIndicator(color = AccentColor, modifier = Modifier.size(22.dp))
        if (message.isNotBlank()) Text(message, color = if (message.startsWith("Gagal")) Color(0xFFFF8A80) else AccentColor, fontSize = 12.sp)
    }
}

@Composable
private fun TwoStepVerificationSettings(appLanguage: String, context: android.content.Context) {
                val passwordState by TdLibEngine.twoStepPasswordState
                val loadingPassword by TdLibEngine.twoStepPasswordLoadingState
                val passwordMessage by TdLibEngine.twoStepPasswordMessageState
                val codePending by TdLibEngine.twoStepPasswordCodePendingState
                var oldPassword by remember { mutableStateOf("") }
                var newPassword by remember { mutableStateOf("") }
                var confirmPassword by remember { mutableStateOf("") }
                var passwordHint by remember { mutableStateOf("") }
                var recoveryEmail by remember { mutableStateOf("") }
                var recoveryCode by remember { mutableStateOf("") }
                var showDisableConfirm by remember { mutableStateOf(false) }
                Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(16.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(localizedText(appLanguage, "Pengesahan 2 langkah", "Two-step verification"), color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Text(if (passwordState?.hasPassword == true) localizedText(appLanguage, "Diaktifkan", "Enabled") else localizedText(appLanguage, "Tidak diaktifkan", "Not enabled"), color = if (passwordState?.hasPassword == true) AccentColor else MutedText, fontSize = 13.sp)
                        }
                        AnimatedPressIconButton(onClick = { TdLibEngine.loadTwoStepPasswordState() }, enabled = !loadingPassword) { Icon(Icons.Default.Refresh, contentDescription = localizedText(appLanguage, "Muat semula", "Refresh"), tint = AccentColor) }
                    }
                    Text(localizedText(appLanguage, "Kata laluan ini akan diminta apabila akaun Telegram anda dilog masuk pada peranti baharu.", "This password will be required when your Telegram account is logged in on a new device."), color = MutedText, fontSize = 12.sp)
                    if (loadingPassword && passwordState == null) { Box(Modifier.fillMaxWidth().padding(18.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = AccentColor) } }
                    if (passwordState != null && !codePending) {
                        if (passwordState?.hasPassword == true) {
                            Text(localizedText(appLanguage, "Kata laluan semasa diperlukan untuk menukar atau mematikan ciri ini.", "Your current password is required to change or disable this feature."), color = MutedText, fontSize = 12.sp)
                            OutlinedTextField(value = oldPassword, onValueChange = { oldPassword = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, label = { Text(localizedText(appLanguage, "Kata laluan semasa", "Current password")) }, visualTransformation = PasswordVisualTransformation())
                        }
                        OutlinedTextField(value = newPassword, onValueChange = { newPassword = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, label = { Text(if (passwordState?.hasPassword == true) localizedText(appLanguage, "Kata laluan baharu", "New password") else localizedText(appLanguage, "Cipta kata laluan", "Create password")) }, visualTransformation = PasswordVisualTransformation())
                        OutlinedTextField(value = confirmPassword, onValueChange = { confirmPassword = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, label = { Text(localizedText(appLanguage, "Sahkan kata laluan", "Confirm password")) }, visualTransformation = PasswordVisualTransformation())
                        OutlinedTextField(value = passwordHint, onValueChange = { passwordHint = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, label = { Text(localizedText(appLanguage, "Petunjuk kata laluan (pilihan)", "Password hint (optional)")) })
                        OutlinedTextField(value = recoveryEmail, onValueChange = { recoveryEmail = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, label = { Text(localizedText(appLanguage, "E-mel pemulihan (pilihan)", "Recovery email (optional)")) }, placeholder = { Text("name@example.com") })
                        Button(onClick = {
                            if (newPassword != confirmPassword) android.widget.Toast.makeText(context, localizedText(appLanguage, "Kata laluan tidak sepadan.", "Passwords do not match."), android.widget.Toast.LENGTH_SHORT).show()
                            else { TdLibEngine.updateTwoStepPassword(oldPassword, newPassword, passwordHint, recoveryEmail); oldPassword = ""; newPassword = ""; confirmPassword = ""; passwordHint = ""; recoveryEmail = "" }
                        }, enabled = !loadingPassword && newPassword.isNotBlank() && confirmPassword.isNotBlank() && (passwordState?.hasPassword != true || oldPassword.isNotBlank()), modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = AccentColor)) { Text(if (passwordState?.hasPassword == true) localizedText(appLanguage, "Tukar kata laluan", "Change password") else localizedText(appLanguage, "Aktifkan pengesahan 2 langkah", "Enable two-step verification"), color = ThemeText) }
                        if (passwordState?.hasPassword == true) TextButton(onClick = { showDisableConfirm = true }, enabled = !loadingPassword, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "Matikan pengesahan 2 langkah", "Turn off two-step verification"), color = Color(0xFFFF8A80)) }
                    }
                    if (codePending) {
                        Text(localizedText(appLanguage, "Masukkan kod yang dihantar ke e-mel pemulihan untuk melengkapkan perubahan.", "Enter the code sent to your recovery email to complete the change."), color = MutedText, fontSize = 12.sp)
                        OutlinedTextField(value = recoveryCode, onValueChange = { recoveryCode = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, label = { Text(localizedText(appLanguage, "Kod e-mel", "Email code")) })
                        Button(onClick = { TdLibEngine.submitTwoStepRecoveryEmailCode(recoveryCode); recoveryCode = "" }, enabled = !loadingPassword && recoveryCode.isNotBlank(), modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = AccentColor)) { Text(localizedText(appLanguage, "Sahkan e-mel", "Verify email"), color = ThemeText) }
                    }
                    if (passwordMessage.isNotBlank()) Text(passwordMessage, color = if (passwordMessage.startsWith("Gagal") || passwordMessage.startsWith("Kod tidak sah")) Color(0xFFFF8A80) else AccentColor, fontSize = 12.sp)
                }
                if (showDisableConfirm) AlertDialog(onDismissRequest = { showDisableConfirm = false }, title = { Text(localizedText(appLanguage, "Matikan pengesahan 2 langkah?", "Turn off two-step verification?"), color = ThemeText) }, text = { Text(localizedText(appLanguage, "Akaun anda tidak lagi dilindungi oleh kata laluan tambahan. Masukkan kata laluan semasa dan kosongkan medan kata laluan baharu untuk mematikannya.", "Your account will no longer be protected by the additional password. Enter your current password and leave the new password fields empty to turn it off."), color = MutedText) }, confirmButton = { TextButton(onClick = { showDisableConfirm = false; TdLibEngine.updateTwoStepPassword(oldPassword, "", "", ""); oldPassword = "" }) { Text(localizedText(appLanguage, "Teruskan", "Continue"), color = Color(0xFFFF8A80)) } }, dismissButton = { TextButton(onClick = { showDisableConfirm = false }) { Text(localizedText(appLanguage, "Batal", "Cancel"), color = MutedText) } }, containerColor = PanelColor)
}

@Composable
private fun ColumnScope.SettingsScreen(appLanguage: String, onLanguageChange: (String) -> Unit, chatListLines: Int, onChatListLinesChange: (Int) -> Unit) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("ntchat_folders", android.content.Context.MODE_PRIVATE) }
    var selectedWallpaperPath by remember {
        mutableStateOf(context.getSharedPreferences("ntchat_chat_settings", android.content.Context.MODE_PRIVATE).getString("wallpaper_path", null))
    }
    var draftWallpaperPath by remember { mutableStateOf<String?>(null) }
    val wallpaperPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            try {
                val file = java.io.File.createTempFile("ntchat_wallpaper_preview_", ".jpg", context.cacheDir)
                context.contentResolver.openInputStream(uri)?.use { input ->
                    file.outputStream().use { output -> input.copyTo(output) }
                } ?: throw IllegalStateException("Fail gambar tidak dapat dibaca.")
                draftWallpaperPath = file.absolutePath
            } catch (error: Exception) {
                android.widget.Toast.makeText(context, "Gagal menetapkan wallpaper: ${error.message ?: "ralat"}", android.widget.Toast.LENGTH_LONG).show()
            }
        }
    }
    val profilePhotoPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            try {
                val file = java.io.File.createTempFile("ntchat_profile_", ".jpg", context.cacheDir)
                context.contentResolver.openInputStream(uri)?.use { input -> file.outputStream().use { output -> input.copyTo(output) } }
                    ?: throw IllegalStateException("Fail gambar tidak dapat dibaca.")
                TdLibEngine.setAccountProfilePhoto(file.absolutePath)
            } catch (error: Exception) {
                TdLibEngine.accountActionState.value = "Gagal membaca gambar: ${error.message}"
            }
        }
    }
    val settingsAccount by TdLibEngine.accountInfoState
    var showLogoutConfirm by remember { mutableStateOf(false) }
    var selectedTopic by remember { mutableStateOf<String?>(null) }
    var selectedSubtopic by remember { mutableStateOf<String?>(null) }
    val activeTopic = selectedSubtopic ?: selectedTopic
    var profileMenuExpanded by remember { mutableStateOf(false) }
    var profileEditMode by remember { mutableStateOf(false) }
    var phoneChangeMode by remember { mutableStateOf(false) }
    BackHandler(enabled = selectedTopic != null) { if (selectedSubtopic != null) selectedSubtopic = null else selectedTopic = null }
    LaunchedEffect(Unit) { TdLibEngine.loadAccountInfo() }
    LaunchedEffect(activeTopic) { if (activeTopic == "Account") TdLibEngine.loadAccountInfo(); if (activeTopic == "Last Seen") TdLibEngine.loadLastSeenPrivacy(); if (activeTopic == "Phone Number") { TdLibEngine.loadPhoneNumberPrivacy(); TdLibEngine.loadContacts() }; if (activeTopic == "Devices") TdLibEngine.loadActiveSessions(); if (activeTopic == "Blocked Users") TdLibEngine.loadBlockedUsers(); if (activeTopic == "Two-Step Verification") TdLibEngine.loadTwoStepPasswordState(); if (activeTopic == "Auto-Delete Messages") TdLibEngine.loadDefaultAutoDeleteTime() }

    val topics = listOf(
        "Account" to emptyList(),
        "Chat Settings" to listOf("Wallpaper" to "Ubah latar belakang perbualan", "Chat Appearance" to "Saiz teks, bentuk gelembung dan jarak mesej", "Chat List View" to "Pilih paparan senarai chat 2 atau 3 baris", "Theme" to "Warna utama seluruh aplikasi", "Appearance" to "Latar cerah atau gelap", "Animations" to "Kesan animasi dalam aplikasi"),
        "Privacy & Security" to listOf("Last Seen" to "Kawal siapa boleh melihat status terakhir", "Phone Number" to "Kawal privasi dan carian nombor telefon", "Two-Step Verification" to "Tambah kata laluan keselamatan akaun Telegram", "Passcode Lock" to "Kunci aplikasi dengan PIN 6 digit", "Auto-Delete Messages" to "Tetapkan tempoh auto-delete untuk chat baharu", "Blocked Users" to "Lihat dan urus pengguna yang disekat"),
        "Notifications" to listOf("Sounds" to "Bunyi mesej dan notifikasi", "Calls" to "Tetapan notifikasi panggilan", "Badges" to "Lencana bilangan mesej belum dibaca"),
        "Data and Storage" to listOf("Storage Usage" to "Semak ruang storan dan kosongkan cache", "Network Usage" to "Lihat statistik data dihantar dan diterima", "Automatic Media Download" to "Tetapan muat turun media automatik", "Data Usage Controls" to "Kawal penggunaan data dan profil muat turun"),
        "Folders & Filters" to listOf("Manage folders and filters" to "Susun penapis dan folder chat dalam satu senarai"),
        "Devices" to emptyList(),
        "Power Saving" to listOf("Reduce power usage on low charge" to "Kurangkan penggunaan kuasa apabila bateri rendah"),
        "Language" to listOf("App language" to "Pilih bahasa paparan NT-CHAT")
    )

    val settingsNavigationDuration = when (AnimationMode) {
        "off" -> 0
        "subtle" -> 120
        "dynamic" -> 280
        else -> 200
    }
    Column(
        Modifier.fillMaxWidth().weight(1f)
            .animateContentSize(tween(settingsNavigationDuration))
            .then(if (activeTopic == "Chat Appearance") Modifier else Modifier.verticalScroll(rememberScrollState()))
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        if (selectedTopic == null) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(localizedText(appLanguage, "Tetapan", "Settings"), color = ThemeText, fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Box {
                    AnimatedPressIconButton(onClick = { profileMenuExpanded = true }) {
                        Icon(Icons.Default.MoreVert, contentDescription = localizedText(appLanguage, "Menu tetapan", "Settings menu"), tint = AccentColor)
                    }
                    DropdownMenu(expanded = profileMenuExpanded, onDismissRequest = { profileMenuExpanded = false }) {
                        DropdownMenuItem(
                            text = { Text(localizedText(appLanguage, "Log keluar", "Log out"), color = Color(0xFFFF7777)) },
                            leadingIcon = { Icon(Icons.Default.LockOpen, contentDescription = null, tint = Color(0xFFFF7777)) },
                            onClick = { profileMenuExpanded = false; showLogoutConfirm = true }
                        )
                    }
                }
            }
            Column(Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                val headerBitmap = remember(settingsAccount?.profilePhotoPath) {
                    settingsAccount?.profilePhotoPath?.takeIf { it.isNotBlank() }?.let { BitmapFactory.decodeFile(it)?.asImageBitmap() }
                }
                Box(Modifier.size(104.dp), contentAlignment = Alignment.Center) {
                    Box(Modifier.fillMaxSize().clip(CircleShape).background(ThemeAvatar), contentAlignment = Alignment.Center) {
                        if (headerBitmap != null) Image(bitmap = headerBitmap, contentDescription = "Gambar profil", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                        else Icon(Icons.Default.Person, contentDescription = null, tint = Color.White, modifier = Modifier.size(54.dp))
                    }
                    Box(Modifier.align(Alignment.BottomEnd).size(34.dp).clip(CircleShape).background(AccentColor)
                        .border(2.dp, ThemePanelAlt, CircleShape).clickable { profilePhotoPicker.launch("image/*") },
                        contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Videocam, contentDescription = localizedText(appLanguage, "Tukar gambar profil", "Change profile photo"), tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                }
                Text(settingsAccount?.name?.ifBlank { "NT-CHAT" } ?: "NT-CHAT", color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
                if (!settingsAccount?.username.isNullOrBlank()) Text("@${settingsAccount?.username}", color = MutedText, fontSize = 13.sp)
            }
            topics.forEach { topic ->
                AnimatedPressSurface(
                    onClick = { selectedTopic = topic.first },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp)
                ) {
                    Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                        SettingsIconTile(topic.first, 42)
                        Text(localizedText(appLanguage, when (topic.first) { "Account" -> "Akaun"; "Chat Settings" -> "Tetapan Chat"; "Privacy & Security" -> "Privasi & Keselamatan"; "Notifications" -> localizedText(appLanguage, "Notifikasi", "Notifications"); "Data and Storage" -> "Data dan Storan"; "Folders & Filters" -> "Folder & Penapis"; "Devices" -> "Peranti"; "Power Saving" -> "Penjimatan Kuasa"; else -> "Bahasa" }, topic.first), color = ThemeText, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f).padding(start = 14.dp))
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MutedText, modifier = Modifier.size(20.dp))
                    }
                }
            }
            if (showLogoutConfirm) AlertDialog(
                onDismissRequest = { showLogoutConfirm = false },
                title = { Text(localizedText(appLanguage, "Log keluar?", "Log out?"), color = ThemeText) },
                text = { Text(localizedText(appLanguage, "Anda perlu log masuk semula ke Telegram untuk menggunakan NT-CHAT.", "You will need to sign in to Telegram again to use NT-CHAT."), color = MutedText) },
                confirmButton = { TextButton(onClick = { showLogoutConfirm = false; TdLibEngine.logOutAccount() }) { Text(localizedText(appLanguage, "Log keluar", "Log out"), color = Color(0xFFFF7777)) } },
                dismissButton = { TextButton(onClick = { showLogoutConfirm = false }) { Text(localizedText(appLanguage, "Batal", "Cancel"), color = AccentColor) } }
            )
        } else {
            Row(
                Modifier.fillMaxWidth().padding(bottom = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AnimatedPressIconButton(onClick = { if (selectedSubtopic != null) selectedSubtopic = null else selectedTopic = null }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = localizedText(appLanguage, localizedText(appLanguage, "Kembali", "Back"), "Back"), tint = AccentColor)
                }
                androidx.compose.animation.AnimatedContent(
                    targetState = activeTopic,
                    transitionSpec = {
                        (androidx.compose.animation.fadeIn(tween(settingsNavigationDuration)) +
                            androidx.compose.animation.slideInHorizontally(tween(settingsNavigationDuration)) { it / 5 })
                            .togetherWith(
                                androidx.compose.animation.fadeOut(tween(settingsNavigationDuration)) +
                                    androidx.compose.animation.slideOutHorizontally(tween(settingsNavigationDuration)) { -it / 5 }
                            )
                    },
                    modifier = Modifier.weight(1f),
                    label = "settingsPageTitle"
                ) { topic ->
                    Text(
                        localizedText(appLanguage, when (topic) { "Account" -> "Akaun"; "Chat Settings" -> "Tetapan Chat"; "Privacy & Security" -> "Privasi & Keselamatan"; "Notifications" -> localizedText(appLanguage, "Notifikasi", "Notifications"); "Data and Storage" -> "Data dan Storan"; "Folders & Filters" -> "Folder & Penapis"; "Devices" -> "Peranti"; "Power Saving" -> "Penjimatan Kuasa"; "Language" -> "Bahasa"; else -> topic.orEmpty() }, topic.orEmpty()),
                        color = ThemeText, fontSize = 20.sp, fontWeight = FontWeight.Bold
                    )
                }
                if (activeTopic == "Account") {
                    Box {
                        AnimatedPressIconButton(onClick = { profileMenuExpanded = true }) {
                            Icon(Icons.Default.MoreVert, contentDescription = localizedText(appLanguage, "Menu profil", "Profile menu"), tint = AccentColor)
                        }
                        DropdownMenu(expanded = profileMenuExpanded, onDismissRequest = { profileMenuExpanded = false }, modifier = Modifier.animateContentSize(animationSpec = tween(durationMillis = when (AnimationMode) { "off" -> 0; "subtle" -> 110; "dynamic" -> 220; else -> 160 }))) {
                            DropdownMenuItem(
                                text = { Text(localizedText(appLanguage, "Edit Profile", "Edit profile")) },
                                onClick = { profileMenuExpanded = false; profileEditMode = true }
                            )
                            DropdownMenuItem(
                                text = { Text(localizedText(appLanguage, "Tukar gambar profil", "Change profile photo")) },
                                onClick = { profileMenuExpanded = false; profilePhotoPicker.launch("image/*") }
                            )
                            val currentProfile = TdLibEngine.accountInfoState.value
                            if (currentProfile?.profilePhotoId != 0L) {
                                DropdownMenuItem(
                                    text = { Text(localizedText(appLanguage, "Padam gambar profil", "Remove profile photo")) },
                                    onClick = { profileMenuExpanded = false; TdLibEngine.deleteAccountProfilePhoto() }
                                )
                            }
                            DropdownMenuItem(
                                text = { Text(localizedText(appLanguage, "Tukar nombor telefon", "Change phone number")) },
                                onClick = { profileMenuExpanded = false; phoneChangeMode = true; TdLibEngine.resetPhoneChange() }
                            )
                            DropdownMenuItem(
                                text = { Text(localizedText(appLanguage, "Muat semula profil", "Refresh profile")) },
                                onClick = { profileMenuExpanded = false; TdLibEngine.loadAccountInfo() }
                            )
                        }
                    }
                }
            }
            val entries = topics.firstOrNull { it.first == selectedTopic }?.second.orEmpty()
            val topicSettingsContent: @Composable () -> Unit = {
            if (activeTopic == "Folders & Filters") {
                val defaults = listOf("Semua", "Peribadi", "Kumpulan", "Saluran")
                fun cKey(s: String) = "C:$s"
                fun fKey(s: String) = "F:$s"
                fun initial(): List<String> {
                    val names = prefs.getStringSet("names", emptySet<String>()).orEmpty()
                    val known = defaults.map(::cKey) + names.map(::fKey)
                    val saved = prefs.getString("display_order", null)?.split("|")?.filter { it in known }?.distinct()
                    if (!saved.isNullOrEmpty()) return saved + known.filterNot(saved::contains)
                    val cats = prefs.getString("category_order", null)?.split("|")?.filter { it in defaults }
                        ?.let { it + defaults.filterNot(it::contains) } ?: defaults
                    val fs = prefs.getString("folder_order", null)?.split("|")?.filter { it.isNotBlank() }
                        ?.let { it + names.filterNot(it::contains) } ?: names.toList()
                    return cats.map(::cKey) + fs.map(::fKey)
                }
                var order by remember { mutableStateOf(initial()) }
                var dragging by remember { mutableStateOf<String?>(null) }
                var newName by remember { mutableStateOf("") }
                var message by remember { mutableStateOf("") }
                val latest by rememberUpdatedState(order)
                val threshold = with(androidx.compose.ui.platform.LocalDensity.current) { 42.dp.toPx() }
                val haptic = androidx.compose.ui.platform.LocalHapticFeedback.current
                val folders = order.filter { it.startsWith("F:") }.map { it.drop(2) }
                fun saveOrder(value: List<String>) {
                    order = value
                    prefs.edit()
                        .putString("display_order", value.joinToString("|"))
                        .putString("category_order", value.filter { it.startsWith("C:") }.map { it.drop(2) }.joinToString("|"))
                        .putString("folder_order", value.filter { it.startsWith("F:") }.map { it.drop(2) }.joinToString("|"))
                        .apply()
                }
                fun move(item: String, direction: Int) {
                    val current = latest
                    val from = current.indexOf(item)
                    val to = (from + direction).coerceIn(0, current.lastIndex)
                    if (from >= 0 && from != to) saveOrder(current.toMutableList().also { val v = it.removeAt(from); it.add(to, v) })
                }
                fun vibrate() {
                    try {
                        val v = context.getSystemService(android.content.Context.VIBRATOR_SERVICE) as? android.os.Vibrator
                        v?.let { if (android.os.Build.VERSION.SDK_INT >= 26) it.vibrate(android.os.VibrationEffect.createOneShot(45, android.os.VibrationEffect.DEFAULT_AMPLITUDE)) else @Suppress("DEPRECATION") it.vibrate(45) }
                    } catch (_: Exception) { }
                    haptic.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.LongPress)
                }
                Column(
                    Modifier.fillMaxWidth()
                        .animateContentSize(animationSpec = tween(when (AnimationMode) { "off" -> 0; "subtle" -> 120; "dynamic" -> 300; else -> 210 }))
                        .background(PanelColor, RoundedCornerShape(14.dp)).padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(localizedText(appLanguage, "Seret penapis dan folder dalam satu senarai untuk menyusun semuanya, termasuk merentas jenis.", "Drag filters and folders in one list to arrange them, including across item types."), color = MutedText, fontSize = 12.sp)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(value = newName, onValueChange = { newName = it }, modifier = Modifier.weight(1f), singleLine = true, label = { Text(localizedText(appLanguage, "Nama folder", "Folder name")) }, placeholder = { Text(localizedText(appLanguage, "Contoh: Keluarga", "Example: Family")) }, colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, cursorColor = AccentColor, focusedBorderColor = AccentColor, unfocusedBorderColor = ThemeOutline))
                        TextButton(onClick = {
                            val name = newName.trim()
                            if (name.isBlank()) message = localizedText(appLanguage, "Masukkan nama folder dahulu.", "Enter a folder name first.")
                            else if (folders.any { it.equals(name, true) }) message = localizedText(appLanguage, "Nama folder sudah digunakan.", "Folder name is already in use.")
                            else {
                                saveOrder(order + fKey(name))
                                prefs.edit().putStringSet("names", folders.toSet() + name).apply()
                                newName = ""; message = localizedText(appLanguage, "Folder berjaya ditambah.", "Folder added successfully.")
                            }
                        }) { Text(localizedText(appLanguage, "+ Tambah", "+ Add"), color = AccentColor) }
                    }
                    if (message.isNotBlank()) Text(message, color = AccentColor, fontSize = 12.sp)
                    Text(localizedText(appLanguage, "Susunan semasa", "Current order"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                    order.forEachIndexed { index, item ->
                        val isFolder = item.startsWith("F:")
                        val label = item.drop(2)
                        val active = dragging == item
                        val reorderDuration = when (AnimationMode) { "off" -> 0; "subtle" -> 120; "dynamic" -> 300; else -> 210 }
                        val scale by androidx.compose.animation.core.animateFloatAsState(if (active) 1.045f else 1f, animationSpec = tween(reorderDuration), label = "reorderScale")
                        val rowColor by androidx.compose.animation.animateColorAsState(if (active) ThemeSelected else ThemePanelAlt, animationSpec = tween(reorderDuration), label = "reorderColor")
                        val rowElevation by androidx.compose.animation.core.animateDpAsState(if (active) 14.dp else 0.dp, animationSpec = tween(reorderDuration), label = "reorderElevation")
                        key(item) {
                            Row(
                                Modifier.fillMaxWidth()
                                    .animateContentSize(animationSpec = tween(reorderDuration))
                                    .graphicsLayer { scaleX = scale; scaleY = scale }
                                    .shadow(rowElevation, RoundedCornerShape(12.dp))
                                    .background(rowColor, RoundedCornerShape(12.dp))
                                    .then(if (active) Modifier.border(2.dp, AccentColor, RoundedCornerShape(12.dp)) else Modifier)
                                    .pointerInput(item) {
                                        var distance = 0f
                                        detectDragGesturesAfterLongPress(
                                            onDragStart = { dragging = item; distance = 0f; vibrate() },
                                            onDragEnd = { dragging = null },
                                            onDragCancel = { dragging = null },
                                            onDrag = { change, delta ->
                                                change.consume(); distance += delta.y
                                                while (distance >= threshold) { move(item, 1); distance -= threshold }
                                                while (distance <= -threshold) { move(item, -1); distance += threshold }
                                            }
                                        )
                                    }.padding(horizontal = 12.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("⠿", color = AccentColor, fontSize = 23.sp)
                                Text(if (item.startsWith("C:")) localizedText(appLanguage, when (label) { "Semua" -> "Semua"; "Peribadi" -> "Peribadi"; "Kumpulan" -> "Kumpulan"; "Saluran" -> "Saluran"; else -> label }, when (label) { "Semua" -> "All"; "Peribadi" -> "Personal"; "Kumpulan" -> "Groups"; "Saluran" -> "Channels"; else -> label }) else label, color = ThemeText, modifier = Modifier.weight(1f).padding(start = 10.dp))
                                Text(if (isFolder) localizedText(appLanguage, "Folder", "Folder") else localizedText(appLanguage, "Penapis", "Filter"), color = MutedText, fontSize = 10.sp)
                                TextButton(enabled = index > 0, onClick = { move(item, -1) }) { Text("↑") }
                                TextButton(enabled = index < order.lastIndex, onClick = { move(item, 1) }) { Text("↓") }
                                if (isFolder) TextButton(onClick = {
                                    saveOrder(order.filterNot { it == item })
                                    prefs.edit().putStringSet("names", folders.filterNot { it == label }.toSet()).apply()
                                    val updated = prefs.getString("assignments", "").orEmpty().split("\n").mapNotNull { line ->
                                        val p = line.split("|", limit = 2)
                                        if (p.size == 2 && p[1] != label) p[0].toLongOrNull()?.let { it to p[1] } else null
                                    }.toMap()
                                    prefs.edit().putString("assignments", updated.entries.joinToString("\n") { "${it.key}|${it.value}" }).apply()
                                    message = localizedText(appLanguage, "Folder '$label' dipadam.", "Folder '$label' deleted.")
                                }) { Text(localizedText(appLanguage, "Padam", "Delete"), color = Color(0xFFFF8A80)) }
                            }
                        }
                    }
                }
            } else if (activeTopic == "Wallpaper") {
                val wallpaperPrefs = remember { context.getSharedPreferences("ntchat_chat_settings", android.content.Context.MODE_PRIVATE) }
                val wallpaperPath = selectedWallpaperPath
                val previewPath = draftWallpaperPath ?: wallpaperPath
                val wallpaperBitmap by produceState<android.graphics.Bitmap?>(initialValue = null, previewPath) {
                    value = if (!previewPath.isNullOrBlank()) withContext(Dispatchers.IO) { BitmapFactory.decodeFile(previewPath) } else null
                }
                Column(
                    Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(16.dp)).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(localizedText(appLanguage, "Wallpaper Chat", "Chat Wallpaper"), color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(localizedText(appLanguage, "Pilih gambar daripada galeri. Wallpaper ini digunakan untuk ruang mesej semua perbualan dalam Nt-Chat sahaja.", "Choose an image from your gallery. This wallpaper will be used in the message area of all NT-CHAT conversations."), color = MutedText, fontSize = 12.sp)
                    Box(
                        Modifier.fillMaxWidth().height(260.dp).clip(RoundedCornerShape(14.dp)).background(AppBackground),
                        contentAlignment = Alignment.Center
                    ) {
                        if (wallpaperBitmap != null) {
                            Image(
                                bitmap = wallpaperBitmap!!.asImageBitmap(),
                                contentDescription = localizedText(appLanguage, "Pratonton wallpaper", "Wallpaper preview"),
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Text(localizedText(appLanguage, "Pratonton wallpaper", "Wallpaper preview"), color = MutedText)
                        }
                    }
                    Button(
                        onClick = { wallpaperPicker.launch("image/*") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = AccentColor)
                    ) { Text(localizedText(appLanguage, "Pilih gambar dari galeri", "Choose image from gallery"), color = ThemeText) }
                    if (draftWallpaperPath != null) {
                        Button(
                            onClick = {
                                try {
                                    val source = java.io.File(draftWallpaperPath!!)
                                    val target = java.io.File(context.filesDir, "ntchat_chat_wallpaper.jpg")
                                    source.inputStream().use { input -> target.outputStream().use { output -> input.copyTo(output) } }
                                    wallpaperPrefs.edit().putString("wallpaper_path", target.absolutePath).apply()
                                    selectedWallpaperPath = target.absolutePath
                                    draftWallpaperPath = null
                                    android.widget.Toast.makeText(context, localizedText(appLanguage, "Wallpaper berjaya ditetapkan.", "Wallpaper applied successfully."), android.widget.Toast.LENGTH_SHORT).show()
                                } catch (error: Exception) {
                                    android.widget.Toast.makeText(context, "Gagal menyimpan wallpaper: ${error.message ?: "ralat"}", android.widget.Toast.LENGTH_LONG).show()
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF168A58))
                        ) { Text(localizedText(appLanguage, "Set Wallpaper", "Set wallpaper"), color = ThemeText) }
                        OutlinedButton(
                            onClick = {
                                draftWallpaperPath?.let { java.io.File(it).delete() }
                                draftWallpaperPath = null
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text(localizedText(appLanguage, "Batal pratonton", "Cancel preview"), color = ThemeText) }
                    }
                    OutlinedButton(
                        onClick = {
                            wallpaperPrefs.edit().remove("wallpaper_path").apply()
                            selectedWallpaperPath = null
                            draftWallpaperPath?.let { java.io.File(it).delete() }
                            draftWallpaperPath = null
                            context.getFileStreamPath("ntchat_chat_wallpaper.jpg").delete()
                        },
                        enabled = wallpaperPath != null || draftWallpaperPath != null,
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(localizedText(appLanguage, "Kembali ke wallpaper asal", "Restore default wallpaper"), color = ThemeText) }
                }
            } else if (activeTopic == "Chat Appearance") {
                ChatAppearanceSettingsContent(appLanguage, context)
            } else if (activeTopic == "Chat List View") {
                Column(
                    Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(16.dp)).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(localizedText(appLanguage, "Paparan senarai chat", "Chat list view"), color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(localizedText(appLanguage, "Pilih jumlah baris untuk pratonton mesej pada setiap chat.", "Choose how many lines to show in each chat preview."), color = MutedText, fontSize = 12.sp)
                    listOf(2, 3).forEach { lines ->
                        Row(
                            Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable { onChatListLinesChange(lines) }.padding(vertical = 10.dp, horizontal = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(localizedText(appLanguage, "$lines baris", "$lines lines"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                                Text(if (lines == 2) localizedText(appLanguage, "Nama chat + satu baris mesej terakhir", "Chat name + one preview line") else localizedText(appLanguage, "Nama chat + dua baris pratonton mesej", "Chat name + two preview lines"), color = MutedText, fontSize = 12.sp)
                            }
                            RadioButton(selected = chatListLines == lines, onClick = { onChatListLinesChange(lines) })
                        }
                    }
                }
            } else if (activeTopic == "Theme") {
                val appearancePrefs = remember { context.getSharedPreferences("ntchat_appearance", android.content.Context.MODE_PRIVATE) }
                var appliedThemeId by remember { mutableStateOf(appearancePrefs.getString("theme_preset", "ocean") ?: "ocean") }
                var draftThemeId by remember(appliedThemeId) { mutableStateOf(appliedThemeId) }
                val draftTheme = NtChatThemePresets.firstOrNull { it.id == draftThemeId } ?: NtChatThemePresets.first()
                val lightPreview = appearancePrefs.getString("appearance_mode", "dark") == "light"
                Column(
                    Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(16.dp)).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(localizedText(appLanguage, "Theme Color", "Theme color"), color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(localizedText(appLanguage, "Pilih warna aksen. Latar dan panel kekal neutral supaya warna pilihan lebih seimbang.", "Choose an accent color. The background and panels remain neutral to balance your selected color."), color = MutedText, fontSize = 12.sp)
                    Column(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp))
                            .background(if (lightPreview) Color(0xFFF3F5F9) else draftTheme.darkBackground).padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(30.dp).clip(RoundedCornerShape(9.dp)).background(draftTheme.accent), contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.Chat, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                            }
                            Column(Modifier.padding(start = 9.dp)) {
                                Text("NT-CHAT", color = if (lightPreview) Color(0xFF182230) else Color.White, fontWeight = FontWeight.Bold)
                                Text(localizedText(appLanguage, "Pratonton tema", "Theme preview"), color = if (lightPreview) Color(0xFF68758A) else Color(0xFF9AA9BC), fontSize = 10.sp)
                            }
                        }
                        Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                            .background(if (lightPreview) Color.White else draftTheme.darkPanel).padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(7.dp)
                        ) {
                            Text(localizedText(appLanguage, "Hai! Apa khabar?", "Hi! How are you?"), color = if (lightPreview) Color(0xFF182230) else Color.White, fontSize = 13.sp)
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                                Text(localizedText(appLanguage, "Saya sihat 😊", "I'm fine 😊"), color = Color(0xFF101820),
                                    modifier = Modifier.clip(RoundedCornerShape(10.dp)).background(draftTheme.accent)
                                        .padding(horizontal = 10.dp, vertical = 7.dp), fontSize = 12.sp)
                            }
                        }
                    }
                    Text(localizedText(appLanguage, "Pilih warna aksen", "Choose accent color"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                    NtChatThemePresets.chunked(2).forEach { pair ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                            pair.forEach { preset ->
                                Row(
                                    Modifier.weight(1f).clip(RoundedCornerShape(11.dp))
                                        .background(if (draftThemeId == preset.id) preset.accent.copy(alpha = 0.16f) else ThemePanelAlt)
                                        .border(if (draftThemeId == preset.id) 2.dp else 1.dp, if (draftThemeId == preset.id) preset.accent else ThemeOutline, RoundedCornerShape(11.dp))
                                        .clickable { draftThemeId = preset.id }.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(Modifier.size(22.dp).clip(CircleShape).background(preset.accent))
                                    Column(Modifier.padding(start = 8.dp).weight(1f)) {
                                        Text(preset.name, color = ThemeText, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                                        Text(if (preset.id == appliedThemeId) localizedText(appLanguage, "Sedang digunakan", "Currently in use") else localizedText(appLanguage, "Pilih", "Select"), color = MutedText, fontSize = 9.sp)
                                    }
                                    if (draftThemeId == preset.id) Icon(Icons.Default.Check, contentDescription = localizedText(appLanguage, "Dipilih", "Selected"), tint = preset.accent, modifier = Modifier.size(16.dp))
                                }
                            }
                            if (pair.size == 1) Spacer(Modifier.weight(1f))
                        }
                    }
                    Button(
                        onClick = {
                            val selected = NtChatThemePresets.firstOrNull { it.id == draftThemeId } ?: NtChatThemePresets.first()
                            applyNtChatTheme(selected, lightPreview)
                            appearancePrefs.edit().putString("theme_preset", selected.id).apply()
                            appliedThemeId = selected.id
                            android.widget.Toast.makeText(context, "Tema ${selected.name} digunakan.", android.widget.Toast.LENGTH_SHORT).show()
                        },
                        enabled = draftThemeId != appliedThemeId,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = AccentColor)
                    ) { Text(localizedText(appLanguage, "Guna Tema", "Apply theme"), color = ThemeText) }
                    OutlinedButton(
                        onClick = { draftThemeId = appliedThemeId },
                        enabled = draftThemeId != appliedThemeId,
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(localizedText(appLanguage, "Batal pratonton", "Cancel preview"), color = ThemeText) }
                }
            } else if (activeTopic == "Appearance") {
                val appearancePrefs = remember { context.getSharedPreferences("ntchat_appearance", android.content.Context.MODE_PRIVATE) }
                var selectedMode by remember { mutableStateOf(appearancePrefs.getString("appearance_mode", "dark") ?: "dark") }
                val currentThemeId = appearancePrefs.getString("theme_preset", "ocean") ?: "ocean"
                Column(
                    Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(16.dp)).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("Appearance", color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(localizedText(appLanguage, "Pilih paparan cerah atau gelap untuk keseluruhan aplikasi.", "Choose a light or dark appearance for the entire app."), color = MutedText, fontSize = 12.sp)
                    listOf("light" to "Light · Cerah", "dark" to "Dark · Gelap").forEach { option ->
                        Row(
                            Modifier.fillMaxWidth()
                                .background(if (selectedMode == option.first) AccentColor.copy(alpha = 0.16f) else ThemePanelAlt, RoundedCornerShape(12.dp))
                                .border(if (selectedMode == option.first) 2.dp else 1.dp, if (selectedMode == option.first) AccentColor else ThemeOutline, RoundedCornerShape(12.dp))
                                .clickable { selectedMode = option.first }.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text(option.second, color = ThemeText, fontWeight = FontWeight.SemiBold)
                                Text(if (option.first == "light") localizedText(appLanguage, "Latar putih dan panel cerah", "Light background and panels") else localizedText(appLanguage, "Latar gelap dan panel redup", "Dark background and dimmed panels"), color = MutedText, fontSize = 11.sp)
                            }
                            if (selectedMode == option.first) Icon(Icons.Default.Check, contentDescription = localizedText(appLanguage, "Dipilih", "Selected"), tint = AccentColor)
                        }
                    }
                    Button(
                        onClick = {
                            val preset = NtChatThemePresets.firstOrNull { it.id == currentThemeId } ?: NtChatThemePresets.first()
                            applyNtChatTheme(preset, selectedMode == "light")
                            appearancePrefs.edit().putString("appearance_mode", selectedMode).apply()
                            android.widget.Toast.makeText(context, "Paparan ${if (selectedMode == "light") "cerah" else "gelap"} digunakan.", android.widget.Toast.LENGTH_SHORT).show()
                        },
                        enabled = selectedMode != (if (IsLightAppearance) "light" else "dark"),
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = AccentColor)
                    ) { Text(localizedText(appLanguage, "Guna Paparan", "Apply appearance"), color = ThemeText) }
                }
            } else if (activeTopic == "Last Seen") {
                LastSeenSettings(appLanguage)
            } else if (activeTopic == "Phone Number") {
                PhoneNumberSettings(appLanguage, settingsAccount?.phoneNumber.orEmpty())
            } else if (activeTopic == "Passcode Lock") {
                PasscodeSettings(appLanguage, context)
            } else if (activeTopic == "Auto-Delete Messages") {
                DefaultAutoDeleteSettings(appLanguage)
            } else if (activeTopic == "Two-Step Verification") {
                TwoStepVerificationSettings(appLanguage, context)
            } else if (activeTopic == "Blocked Users") {
                val blockedUsers by TdLibEngine.blockedUsersState
                val loadingBlockedUsers by TdLibEngine.blockedUsersLoadingState
                val blockedUsersMessage by TdLibEngine.blockedUsersMessageState
                var pendingUnblock by remember { mutableStateOf<TelegramBlockedUserRow?>(null) }
                Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(16.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(localizedText(appLanguage, "Pengguna disekat", "Blocked users"), color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Text(localizedText(appLanguage, "${blockedUsers.size} pengguna disekat", "${blockedUsers.size} blocked users"), color = MutedText, fontSize = 12.sp)
                        }
                        AnimatedPressIconButton(onClick = { TdLibEngine.loadBlockedUsers() }, enabled = !loadingBlockedUsers) {
                            Icon(Icons.Default.Refresh, contentDescription = localizedText(appLanguage, "Muat semula", "Refresh"), tint = AccentColor)
                        }
                    }
                    if (loadingBlockedUsers && blockedUsers.isEmpty()) {
                        Row(Modifier.fillMaxWidth().padding(vertical = 22.dp), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                            CircularProgressIndicator(color = AccentColor, modifier = Modifier.size(22.dp), strokeWidth = 2.dp)
                            Text(localizedText(appLanguage, "Memuatkan senarai...", "Loading list..."), color = MutedText, modifier = Modifier.padding(start = 10.dp))
                        }
                    } else if (blockedUsers.isEmpty()) {
                        Text(blockedUsersMessage.ifBlank { localizedText(appLanguage, "Tiada pengguna disekat.", "No blocked users.") }, color = MutedText, modifier = Modifier.fillMaxWidth().padding(vertical = 20.dp), textAlign = TextAlign.Center)
                    } else {
                        blockedUsers.forEach { user ->
                            Row(Modifier.fillMaxWidth().background(ThemePanelAlt, RoundedCornerShape(12.dp)).padding(horizontal = 12.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                                Box(Modifier.size(42.dp).clip(CircleShape).background(AccentColor.copy(alpha = 0.18f)), contentAlignment = Alignment.Center) {
                                    Text(user.name.firstOrNull()?.uppercase() ?: "?", color = AccentColor, fontWeight = FontWeight.Bold)
                                }
                                Column(Modifier.weight(1f).padding(start = 11.dp)) {
                                    Text(user.name, color = ThemeText, fontWeight = FontWeight.SemiBold, maxLines = 1)
                                    if (user.username.isNotBlank()) Text("@${user.username}", color = MutedText, fontSize = 12.sp, maxLines = 1)
                                }
                                TextButton(onClick = { pendingUnblock = user }) { Text(localizedText(appLanguage, "Unblock", "Unblock"), color = AccentColor) }
                            }
                        }
                    }
                    if (blockedUsersMessage.startsWith("Gagal")) Text(blockedUsersMessage, color = Color(0xFFFF8A80), fontSize = 12.sp)
                }
                pendingUnblock?.let { user ->
                    AlertDialog(
                        onDismissRequest = { pendingUnblock = null },
                        title = { Text(localizedText(appLanguage, "Buka sekatan?", "Unblock user?"), color = ThemeText) },
                        text = { Text(localizedText(appLanguage, "Benarkan ${user.name} menghubungi anda semula di Telegram?", "Allow ${user.name} to contact you on Telegram again?"), color = MutedText) },
                        confirmButton = {
                            TextButton(onClick = {
                                pendingUnblock = null
                                TdLibEngine.unblockUser(user.userId) { _, message ->
                                    android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_SHORT).show()
                                }
                            }) { Text(localizedText(appLanguage, "Unblock", "Unblock"), color = AccentColor) }
                        },
                        dismissButton = { TextButton(onClick = { pendingUnblock = null }) { Text(localizedText(appLanguage, "Batal", "Cancel"), color = MutedText) } },
                        containerColor = PanelColor
                    )
                }
            } else if (activeTopic == "Devices") {
                var scannedQrLink by remember { mutableStateOf<String?>(null) }
                var deviceActionMessage by remember { mutableStateOf("") }
                val deviceActivity = LocalContext.current as? Activity
                val sessions by TdLibEngine.activeSessionsState
                val loadingSessions by TdLibEngine.activeSessionsLoadingState
                val sessionsMessage by TdLibEngine.activeSessionsMessageState
                var sessionToClose by remember { mutableStateOf<TelegramSessionRow?>(null) }
                Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(16.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(localizedText(appLanguage, "Peranti yang disambungkan", "Connected devices"), color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Text(localizedText(appLanguage, "Semak semua sesi Telegram yang sedang log masuk ke akaun anda.", "Review all Telegram sessions currently signed in to your account."), color = MutedText, fontSize = 12.sp)
                        }
                        AnimatedPressIconButton(onClick = { TdLibEngine.loadActiveSessions() }, enabled = !loadingSessions) {
                            Icon(Icons.Default.Refresh, contentDescription = localizedText(appLanguage, "Muat semula", "Refresh"), tint = AccentColor)
                        }
                    }
                    Button(
                        onClick = {
                            val activity = deviceActivity
                            if (activity == null) {
                                deviceActionMessage = "Aktiviti Android tidak tersedia."
                            } else {
                                com.google.mlkit.vision.codescanner.GmsBarcodeScanning.getClient(activity)
                                    .startScan()
                                    .addOnSuccessListener { barcode ->
                                        val value = barcode.rawValue.orEmpty().trim()
                                        if (value.startsWith("tg://login") || value.startsWith("https://t.me/login")) {
                                            scannedQrLink = value
                                        } else {
                                            deviceActionMessage = "Kod QR ini bukan pautan log masuk Telegram."
                                        }
                                    }
                                    .addOnCanceledListener {
                                        deviceActionMessage = "Imbasan QR dibatalkan."
                                    }
                                    .addOnFailureListener { error ->
                                        deviceActionMessage = "Tidak dapat mengimbas QR: ${error.message ?: "ralat tidak diketahui"}"
                                    }
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = AccentColor)
                    ) {
                        Text("＋ Tambah Peranti", color = ThemeText)
                    }
                    if (deviceActionMessage.isNotBlank()) {
                        Text(deviceActionMessage, color = if (deviceActionMessage.startsWith("Tidak") || deviceActionMessage.startsWith("Kod")) Color(0xFFFF8A80) else AccentColor, fontSize = 12.sp)
                    }
                    if (loadingSessions && sessions.isEmpty()) {
                        Box(Modifier.fillMaxWidth().padding(20.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = AccentColor) }
                    }
                    sessions.forEach { session ->
                        Column(Modifier.fillMaxWidth().background(ThemePanelAlt, RoundedCornerShape(12.dp)).padding(14.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(session.deviceModel.ifBlank { session.applicationName.ifBlank { localizedText(appLanguage, "Peranti tidak diketahui", "Unknown device") } }, color = ThemeText, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                                if (session.isCurrent) Text(localizedText(appLanguage, "PERANTI INI", "THIS DEVICE"), color = AccentColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                            Text(listOf(session.applicationName, session.applicationVersion).filter { it.isNotBlank() }.joinToString(" · "), color = MutedText, fontSize = 12.sp)
                            Text(listOf(session.platform, session.systemVersion).filter { it.isNotBlank() }.joinToString(" "), color = MutedText, fontSize = 12.sp)
                            if (session.location.isNotBlank()) Text("Lokasi: ${session.location}", color = MutedText, fontSize = 12.sp)
                            if (session.ipAddress.isNotBlank()) Text("IP: ${session.ipAddress}", color = MutedText, fontSize = 11.sp)
                            if (session.lastActiveDate > 0) Text("Aktif terakhir: ${SimpleDateFormat("dd/MM/yyyy, HH:mm", java.util.Locale.getDefault()).format(Date(session.lastActiveDate.toLong() * 1000L))}", color = MutedText, fontSize = 11.sp)
                            if (!session.isCurrent) {
                                TextButton(onClick = { sessionToClose = session }, enabled = !loadingSessions) { Text(localizedText(appLanguage, "Tamatkan sesi", "Terminate session"), color = Color(0xFFFF8A80)) }
                            }
                        }
                    }
                    if (sessionsMessage.isNotBlank()) Text(sessionsMessage, color = if (sessionsMessage.startsWith("Gagal") || sessionsMessage.startsWith("Tidak dapat")) Color(0xFFFF8A80) else AccentColor, fontSize = 12.sp)
                    if (sessions.isNotEmpty()) Text(localizedText(appLanguage, "Jika anda tidak mengenali sesuatu sesi, tamatkan sesi tersebut untuk log keluar dari peranti berkenaan.", "If you don't recognize a session, terminate it to sign out that device."), color = MutedText, fontSize = 11.sp)
                }
                if (scannedQrLink != null) {
                    AlertDialog(
                        onDismissRequest = { scannedQrLink = null },
                        title = { Text(localizedText(appLanguage, "Tambah peranti baharu?", "Add a new device?")) },
                        text = { Text(localizedText(appLanguage, "Pautan QR Telegram dikesan. Jika anda meneruskan, peranti yang memaparkan kod ini akan dibenarkan log masuk ke akaun Telegram anda.", "A Telegram QR link was detected. If you continue, the device displaying this code will be allowed to sign in to your Telegram account.")) },
                        confirmButton = {
                            TextButton(onClick = {
                                val link = scannedQrLink
                                scannedQrLink = null
                                if (link != null) TdLibEngine.confirmQrCodeAuthentication(link)
                            }) { Text(localizedText(appLanguage, "Benarkan", "Allow"), color = AccentColor) }
                        },
                        dismissButton = { TextButton(onClick = { scannedQrLink = null }) { Text(localizedText(appLanguage, "Batal", "Cancel")) } }
                    )
                }
                if (sessionToClose != null) {
                    AlertDialog(
                        onDismissRequest = { sessionToClose = null },
                        title = { Text(localizedText(appLanguage, "Tamatkan sesi ini?", "Terminate this session?")) },
                        text = { Text(localizedText(appLanguage, "Peranti ini akan dilog keluar daripada akaun Telegram anda.", "This device will be signed out of your Telegram account.")) },
                        confirmButton = {
                            TextButton(onClick = {
                                val id = sessionToClose?.id
                                sessionToClose = null
                                if (id != null) TdLibEngine.terminateActiveSession(id)
                            }) { Text(localizedText(appLanguage, "Tamatkan", "Terminate"), color = Color(0xFFFF8A80)) }
                        },
                        dismissButton = { TextButton(onClick = { sessionToClose = null }) { Text(localizedText(appLanguage, "Batal", "Cancel")) } }
                    )
                }
            } else if (activeTopic == "Account") {
                val account by TdLibEngine.accountInfoState
                val loading by TdLibEngine.accountInfoLoadingState
                val error by TdLibEngine.accountInfoErrorState
                val actionMessage by TdLibEngine.accountActionState
                val editMode = profileEditMode
                var editName by remember(account?.name) { mutableStateOf(account?.name.orEmpty()) }
                var editUsername by remember(account?.username) { mutableStateOf(account?.username.orEmpty()) }
                var editBio by remember(account?.bio) { mutableStateOf(account?.bio.orEmpty()) }
                Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(16.dp)).padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    if (loading && account == null) {
                        Box(Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = AccentColor) }
                    }
                    if (account != null) {
                        if (!editMode) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                                val profileBitmap = remember(account!!.profilePhotoPath) {
                                    if (account!!.profilePhotoPath.isNotBlank()) BitmapFactory.decodeFile(account!!.profilePhotoPath)?.asImageBitmap() else null
                                }
                                Box(Modifier.size(96.dp).clip(CircleShape).background(ThemeAvatar), contentAlignment = Alignment.Center) {
                                    if (profileBitmap != null) Image(bitmap = profileBitmap, contentDescription = localizedText(appLanguage, "Gambar profil", "Profile photo"), modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                                    else Icon(Icons.Default.Person, contentDescription = null, tint = AccentColor, modifier = Modifier.size(48.dp))
                                }
                                Text(account!!.name.ifBlank { localizedText(appLanguage, "Nama belum ditetapkan", "Name not set") }, color = ThemeText, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 10.dp))
                                Text(account!!.username.takeIf { it.isNotBlank() }?.let { "@$it" } ?: localizedText(appLanguage, "Username belum ditetapkan", "Username not set"), color = AccentColor, fontSize = 14.sp)
                            }
                            HorizontalDivider(color = ThemeDivider)
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(localizedText(appLanguage, "NOMBOR TELEFON", "PHONE NUMBER"), color = MutedText, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                Text(account!!.phoneNumber.ifBlank { localizedText(appLanguage, "Tidak dipaparkan", "Not available") }, color = ThemeText, fontSize = 15.sp)
                                Text(localizedText(appLanguage, "Tukar nombor telefon akan menggunakan kod pengesahan Telegram.", "Changing your phone number requires a Telegram verification code."), color = MutedText, fontSize = 11.sp)
                                if (phoneChangeMode) {
                                    val changeStep by TdLibEngine.phoneChangeStepState
                                    val changeLoading by TdLibEngine.phoneChangeLoadingState
                                    val changeMessage by TdLibEngine.phoneChangeMessageState
                                    var newPhone by remember { mutableStateOf("") }
                                    var verificationCode by remember { mutableStateOf("") }
                                    Column(
                                        Modifier.fillMaxWidth().padding(top = 10.dp).background(ThemePanelAlt, RoundedCornerShape(12.dp)).padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Text(localizedText(appLanguage, "Tukar nombor telefon", "Change phone number"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                                        if (changeStep == "idle") {
                                            OutlinedTextField(
                                                value = newPhone,
                                                onValueChange = { newPhone = it },
                                                modifier = Modifier.fillMaxWidth(),
                                                singleLine = true,
                                                label = { Text(localizedText(appLanguage, "Nombor baharu", "New number")) },
                                                placeholder = { Text("+60123456789") },
                                                colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, cursorColor = AccentColor, focusedBorderColor = AccentColor, unfocusedBorderColor = ThemeOutline)
                                            )
                                            Button(
                                                onClick = { TdLibEngine.requestPhoneNumberChange(newPhone) },
                                                enabled = !changeLoading,
                                                modifier = Modifier.fillMaxWidth(),
                                                colors = ButtonDefaults.buttonColors(containerColor = AccentColor)
                                            ) { Text(if (changeLoading) localizedText(appLanguage, "Meminta kod...", "Requesting code...") else localizedText(appLanguage, "Hantar kod pengesahan", "Send verification code"), color = ThemeText) }
                                        } else {
                                            Text(localizedText(appLanguage, "Masukkan kod yang dihantar Telegram ke nombor baharu.", "Enter the code Telegram sent to your new number."), color = MutedText, fontSize = 12.sp)
                                            OutlinedTextField(
                                                value = verificationCode,
                                                onValueChange = { verificationCode = it.filter(Char::isDigit).take(8) },
                                                modifier = Modifier.fillMaxWidth(),
                                                singleLine = true,
                                                label = { Text(localizedText(appLanguage, "Kod pengesahan", "Verification code")) },
                                                colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, cursorColor = AccentColor, focusedBorderColor = AccentColor, unfocusedBorderColor = ThemeOutline)
                                            )
                                            Button(
                                                onClick = { TdLibEngine.confirmPhoneNumberChange(verificationCode) },
                                                enabled = !changeLoading,
                                                modifier = Modifier.fillMaxWidth(),
                                                colors = ButtonDefaults.buttonColors(containerColor = AccentColor)
                                            ) { Text(if (changeLoading) localizedText(appLanguage, "Mengesahkan...", "Verifying...") else localizedText(appLanguage, "Sahkan nombor baharu", "Verify new number"), color = ThemeText) }
                                        }
                                        if (changeMessage.isNotBlank()) Text(changeMessage, color = if (changeMessage.startsWith("Telegram tidak") || changeMessage.startsWith("Kod tidak") || changeMessage.startsWith("Gagal") || changeMessage.startsWith("Masukkan")) Color(0xFFFF8A80) else AccentColor, fontSize = 12.sp)
                                        TextButton(onClick = { phoneChangeMode = false; TdLibEngine.resetPhoneChange() }) { Text(localizedText(appLanguage, "Tutup", "Close"), color = MutedText) }
                                    }
                                }
                            }
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(localizedText(appLanguage, "BIO", "BIO"), color = MutedText, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                Text(account!!.bio.ifBlank { localizedText(appLanguage, "Tiada bio", "No bio") }, color = ThemeText, fontSize = 14.sp)
                            }
                        } else {
                            Text(localizedText(appLanguage, "Edit Profile", "Edit profile"), color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Text(localizedText(appLanguage, "Nama", "Name"), color = AccentColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            OutlinedTextField(value = editName, onValueChange = { editName = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, label = { Text(localizedText(appLanguage, "Nama paparan", "Display name")) }, colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, cursorColor = AccentColor, focusedBorderColor = AccentColor, unfocusedBorderColor = ThemeOutline))
                            Text("Username", color = AccentColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            OutlinedTextField(value = editUsername, onValueChange = { editUsername = it.removePrefix("@") }, modifier = Modifier.fillMaxWidth(), singleLine = true, label = { Text(localizedText(appLanguage, "Username tanpa @", "Username without @")) }, placeholder = { Text(localizedText(appLanguage, "contoh_username", "example_username")) }, colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, cursorColor = AccentColor, focusedBorderColor = AccentColor, unfocusedBorderColor = ThemeOutline))
                            Text(localizedText(appLanguage, "Telegram akan menyemak ketersediaan username semasa disimpan.", "Telegram will check username availability when you save."), color = MutedText, fontSize = 11.sp)
                            Text("Bio", color = AccentColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            OutlinedTextField(value = editBio, onValueChange = { editBio = it.take(70) }, modifier = Modifier.fillMaxWidth(), minLines = 2, maxLines = 3, label = { Text(localizedText(appLanguage, "Bio (maksimum 70 aksara)", "Bio (maximum 70 characters)")) }, colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, cursorColor = AccentColor, focusedBorderColor = AccentColor, unfocusedBorderColor = ThemeOutline))
                            Text("${editBio.length}/70", color = MutedText, fontSize = 10.sp)
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                OutlinedButton(onClick = { profileEditMode = false }, modifier = Modifier.weight(1f)) { Text(localizedText(appLanguage, "Batal", "Cancel"), color = MutedText) }
                                Button(onClick = {
                                    TdLibEngine.updateAccountName(editName)
                                    TdLibEngine.updateAccountUsername(editUsername)
                                    TdLibEngine.updateAccountBio(editBio)
                                    profileEditMode = false
                                }, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = AccentColor)) { Text(localizedText(appLanguage, "Simpan", "Save"), color = ThemeText) }
                            }
                        }
                    }
                    if (error.isNotBlank()) Text(error, color = Color(0xFFFF8A80), fontSize = 12.sp)
                    if (actionMessage.isNotBlank()) Text(actionMessage, color = if (actionMessage.startsWith("Gagal") || actionMessage.startsWith("Username tidak")) Color(0xFFFF8A80) else AccentColor, fontSize = 12.sp)
                    TextButton(onClick = { TdLibEngine.loadAccountInfo() }, enabled = !loading) { Text(if (loading) localizedText(appLanguage, "Memuatkan...", "Loading...") else localizedText(appLanguage, "Muat semula profil", "Refresh profile"), color = AccentColor) }
                }
            }
            if (selectedSubtopic == null) {
                    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        entries.forEach { entry ->
                            Row(
                                Modifier.fillMaxWidth().clickable { selectedSubtopic = entry.first }
                                    .padding(vertical = 9.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                SettingsIconTile(entry.first, 38)
                                Column(Modifier.weight(1f).padding(start = 13.dp)) {
                                    Text(settingsEntryTitle(appLanguage, entry.first), color = ThemeText, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                                    Text(settingsEntryDescription(appLanguage, entry.first, entry.second), color = MutedText, fontSize = 12.sp, modifier = Modifier.padding(top = 3.dp))
                                }
                                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MutedText, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                } else if (selectedTopic == "Notifications" && selectedSubtopic == "Sounds") {
                    val notificationPrefs = remember { context.getSharedPreferences("ntchat_notifications", android.content.Context.MODE_PRIVATE) }
                    var soundPageCategory by remember { mutableStateOf<String?>(null) }
                    var soundRefresh by remember { mutableIntStateOf(0) }
                    var playingRingtone by remember { mutableStateOf<android.media.Ringtone?>(null) }
                    val soundCategories = listOf(
                        Triple("Mesej peribadi", "sound_private", "Bunyi untuk mesej individu"),
                        Triple("Mesej kumpulan", "sound_groups", "Bunyi untuk mesej kumpulan"),
                        Triple("Panggilan suara dan video", "sound_calls", "Nada dering panggilan masuk")
                    )
                    val activeCategory = soundCategories.firstOrNull { it.second == soundPageCategory }
                    val isCallSound = soundPageCategory == "sound_calls"
                    val soundOptions = remember(context, isCallSound) {
                        buildList {
                            add("Bunyi lalai" to "")
                            add("Senyap" to "silent")
                            val type = if (isCallSound) android.media.RingtoneManager.TYPE_RINGTONE else android.media.RingtoneManager.TYPE_NOTIFICATION
                            val manager = android.media.RingtoneManager(context).apply { setType(type) }
                            val cursor = manager.cursor
                            if (cursor != null) cursor.use {
                                while (it.moveToNext()) {
                                    val uri = manager.getRingtoneUri(it.position) ?: continue
                                    val title = manager.getRingtone(it.position)?.getTitle(context) ?: "Bunyi notifikasi"
                                    add(title to uri.toString())
                                }
                            }
                        }.distinctBy { it.second }
                    }
                    fun currentSound(key: String): String = notificationPrefs.getString(key, "") ?: ""
                    fun soundLabel(value: String): String = soundOptions.firstOrNull { it.second == value }?.first ?: if (value.isBlank()) "Bunyi lalai" else if (value == "silent") "Senyap" else "Bunyi daripada telefon"
                    fun saveSound(value: String) {
                        val key = soundPageCategory ?: return
                        notificationPrefs.edit().putString(key, value).apply()
                        soundRefresh++
                    }
                    fun previewSound(value: String) {
                        try {
                            playingRingtone?.stop()
                            val type = if (isCallSound) android.media.RingtoneManager.TYPE_RINGTONE else android.media.RingtoneManager.TYPE_NOTIFICATION
                            val uri = when (value) {
                                "silent" -> null
                                "" -> android.media.RingtoneManager.getDefaultUri(type)
                                else -> Uri.parse(value)
                            }
                            playingRingtone = if (uri != null) android.media.RingtoneManager.getRingtone(context, uri) else null
                            playingRingtone?.play()
                        } catch (_: Exception) {
                            android.widget.Toast.makeText(context, localizedText(appLanguage, "Tidak dapat memainkan bunyi ini.", "Unable to play this sound."), android.widget.Toast.LENGTH_SHORT).show()
                        }
                    }
                    val systemSoundPicker = rememberLauncherForActivityResult(
                        contract = ActivityResultContracts.StartActivityForResult()
                    ) { result ->
                        if (result.resultCode == Activity.RESULT_OK) {
                            val pickedUri = if (Build.VERSION.SDK_INT >= 33) {
                                result.data?.getParcelableExtra(android.media.RingtoneManager.EXTRA_RINGTONE_PICKED_URI, Uri::class.java)
                            } else {
                                @Suppress("DEPRECATION")
                                result.data?.getParcelableExtra<Uri>(android.media.RingtoneManager.EXTRA_RINGTONE_PICKED_URI)
                            }
                            if (pickedUri != null) {
                                val value = pickedUri.toString()
                                saveSound(value)
                                previewSound(value)
                            }
                        }
                    }
                    DisposableEffect(Unit) {
                        onDispose { try { playingRingtone?.stop() } catch (_: Exception) { } }
                    }
                    if (activeCategory == null) {
                        Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(14.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(localizedText(appLanguage, "Bunyi notifikasi", "Notification sounds"), color = ThemeText, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                            Text(localizedText(appLanguage, "Pilih kategori untuk menetapkan bunyi seperti Telegram.", "Choose a category to set its notification sound, just like Telegram."), color = MutedText, fontSize = 12.sp, modifier = Modifier.padding(bottom = 8.dp))
                            soundCategories.forEachIndexed { index, item ->
                                val saved = currentSound(item.second)
                                soundRefresh
                                Row(
                                    Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable {
                                        try { playingRingtone?.stop() } catch (_: Exception) { }
                                        soundPageCategory = item.second
                                    }.padding(vertical = 13.dp, horizontal = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(Modifier.weight(1f)) {
                                        Text(item.first, color = ThemeText, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                                        Text(item.third, color = MutedText, fontSize = 11.sp, modifier = Modifier.padding(top = 3.dp))
                                    }
                                    Text(soundLabel(saved), color = AccentColor, fontSize = 11.sp, modifier = Modifier.padding(end = 8.dp))
                                    Icon(Icons.Default.ArrowBack, contentDescription = localizedText(appLanguage, "Buka", "Open"), tint = MutedText, modifier = Modifier.size(16.dp).graphicsLayer { rotationZ = 180f })
                                }
                                if (index != soundCategories.lastIndex) HorizontalDivider(color = ThemeDivider, thickness = 0.7.dp)
                            }
                        }
                    } else {
                        // Read the refresh state here too so the selected marker updates immediately.
                        soundRefresh
                        Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(14.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                AnimatedPressIconButton(onClick = {
                                    try { playingRingtone?.stop() } catch (_: Exception) { }
                                    soundPageCategory = null
                                }, modifier = Modifier.size(36.dp)) {
                                    Icon(Icons.Default.ArrowBack, contentDescription = localizedText(appLanguage, localizedText(appLanguage, "Kembali", "Back"), "Back"), tint = AccentColor)
                                }
                                Column(Modifier.weight(1f)) {
                                    Text(activeCategory.first, color = ThemeText, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                    Text(localizedText(appLanguage, "Pilih dan dengar bunyi", "Select and preview a sound"), color = MutedText, fontSize = 11.sp)
                                }
                            }
                            HorizontalDivider(color = ThemeDivider)
                            soundOptions.forEachIndexed { index, item ->
                                val saved = currentSound(activeCategory.second)
                                val selected = saved == item.second
                                Row(
                                    Modifier.fillMaxWidth().clip(RoundedCornerShape(9.dp)).clickable {
                                        saveSound(item.second)
                                        try { playingRingtone?.stop() } catch (_: Exception) { }
                                    }.padding(horizontal = 6.dp, vertical = 9.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        if (selected) Icons.Default.CheckCircle else Icons.Default.VolumeUp,
                                        contentDescription = if (selected) localizedText(appLanguage, "Bunyi dipilih", "Sound selected") else localizedText(appLanguage, localizedText(appLanguage, "Pilih bunyi", "Select sound"), "Select sound"),
                                        tint = if (selected) AccentColor else MutedText,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Text(item.first, color = ThemeText, fontSize = 13.sp, modifier = Modifier.weight(1f).padding(start = 12.dp))
                                    if (selected) {
                                        Text(localizedText(appLanguage, "Dipilih", "Selected"), color = AccentColor, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(end = 4.dp))
                                    }
                                    AnimatedPressIconButton(
                                        onClick = { previewSound(item.second) },
                                        modifier = Modifier.size(36.dp)
                                    ) {
                                        Icon(Icons.Default.PlayArrow, contentDescription = "Preview ${item.first}", tint = AccentColor)
                                    }
                                }
                                if (index != soundOptions.lastIndex) HorizontalDivider(color = ThemeDivider, thickness = 0.5.dp)
                            }
                            OutlinedButton(
                                onClick = {
                                    try { playingRingtone?.stop() } catch (_: Exception) { }
                                    val type = if (isCallSound) android.media.RingtoneManager.TYPE_RINGTONE else android.media.RingtoneManager.TYPE_NOTIFICATION
                                    val current = currentSound(activeCategory.second)
                                    val pickerIntent = Intent(android.media.RingtoneManager.ACTION_RINGTONE_PICKER).apply {
                                        putExtra(android.media.RingtoneManager.EXTRA_RINGTONE_TYPE, type)
                                        putExtra(android.media.RingtoneManager.EXTRA_RINGTONE_TITLE, "Pilih bunyi untuk ${activeCategory.first}")
                                        putExtra(android.media.RingtoneManager.EXTRA_RINGTONE_SHOW_SILENT, true)
                                        putExtra(android.media.RingtoneManager.EXTRA_RINGTONE_SHOW_DEFAULT, true)
                                        if (current.isNotBlank() && current != "silent") putExtra(android.media.RingtoneManager.EXTRA_RINGTONE_EXISTING_URI, Uri.parse(current))
                                    }
                                    systemSoundPicker.launch(pickerIntent)
                                },
                                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                            ) {
                                Icon(Icons.Default.Settings, contentDescription = null, tint = AccentColor)
                                Spacer(Modifier.width(8.dp))
                                Text(localizedText(appLanguage, "Pilih dari telefon", "Choose from phone"), color = AccentColor)
                            }
                        }
                    }
                } else if (selectedTopic == "Notifications") {
                    val notificationPrefs = remember { context.getSharedPreferences("ntchat_notifications", android.content.Context.MODE_PRIVATE) }
                    var messagesEnabled by remember { mutableStateOf(notificationPrefs.getBoolean("messages_enabled", true)) }
                    var groupsEnabled by remember { mutableStateOf(notificationPrefs.getBoolean("groups_enabled", true)) }
                    var callsEnabled by remember { mutableStateOf(notificationPrefs.getBoolean("calls_enabled", true)) }
                    var badgesEnabled by remember { mutableStateOf(notificationPrefs.getBoolean("badges_enabled", true)) }
                    var contactJoinedNotificationsDisabled by remember { mutableStateOf(false) }
                    LaunchedEffect(selectedTopic, selectedSubtopic) {
                        if (selectedTopic == "Notifications") {
                            TdLibEngine.getContactJoinedNotificationsDisabled { disabled ->
                                contactJoinedNotificationsDisabled = disabled
                            }
                        }
                    }
                    Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(14.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(localizedText(appLanguage, "Notifikasi", "Notifications"), color = ThemeText, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        Text(localizedText(appLanguage, "Hidupkan atau matikan kategori notifikasi NT-CHAT.", "Enable or disable NT-CHAT notification categories."), color = MutedText, fontSize = 12.sp)
                        @Composable fun notificationSwitch(title: String, description: String, checked: Boolean, onChange: (Boolean) -> Unit) {
                            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text(title, color = ThemeText, fontWeight = FontWeight.SemiBold)
                                    Text(description, color = MutedText, fontSize = 11.sp)
                                }
                                Switch(checked = checked, onCheckedChange = onChange)
                            }
                        }
                        notificationSwitch("Mesej peribadi", "Notifikasi mesej satu-ke-satu", messagesEnabled) { messagesEnabled = it; notificationPrefs.edit().putBoolean("messages_enabled", it).apply() }
                        HorizontalDivider(color = ThemeDivider)
                        notificationSwitch("Kumpulan", "Notifikasi mesej kumpulan", groupsEnabled) { groupsEnabled = it; notificationPrefs.edit().putBoolean("groups_enabled", it).apply() }
                        HorizontalDivider(color = ThemeDivider)
                        notificationSwitch("Panggilan", "Notifikasi panggilan suara dan video", callsEnabled) { callsEnabled = it; notificationPrefs.edit().putBoolean("calls_enabled", it).apply() }
                        HorizontalDivider(color = ThemeDivider)
                        notificationSwitch("Lencana aplikasi", "Lencana mesej belum dibaca jika disokong", badgesEnabled) { badgesEnabled = it; notificationPrefs.edit().putBoolean("badges_enabled", it).apply() }
                        HorizontalDivider(color = ThemeDivider)
                        notificationSwitch(
                            localizedText(appLanguage, "Kenalan menyertai Telegram", "Contacts joined Telegram"),
                            localizedText(appLanguage, "Matikan pemberitahuan apabila kenalan baharu menyertai Telegram.", "Disable notifications when your contacts join Telegram."),
                            contactJoinedNotificationsDisabled
                        ) { enabled ->
                            TdLibEngine.setContactJoinedNotificationsDisabled(enabled) { success ->
                                if (success) {
                                    contactJoinedNotificationsDisabled = enabled
                                } else {
                                    android.widget.Toast.makeText(context, localizedText(appLanguage, "Tetapan tidak dapat disimpan. Cuba lagi.", "Unable to save this setting. Please try again."), android.widget.Toast.LENGTH_SHORT).show()
                                }
                            }
                        }
                        OutlinedButton(onClick = {
                            try {
                                val intent = if (Build.VERSION.SDK_INT >= 26) Intent(android.provider.Settings.ACTION_APP_NOTIFICATION_SETTINGS).putExtra(android.provider.Settings.EXTRA_APP_PACKAGE, context.packageName)
                                else Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:" + context.packageName))
                                context.startActivity(intent)
                            } catch (_: Exception) {
                                android.widget.Toast.makeText(context, localizedText(appLanguage, "Tetapan notifikasi Android tidak dapat dibuka.", "Unable to open Android notification settings."), android.widget.Toast.LENGTH_SHORT).show()
                            }
                        }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, "Tetapan notifikasi Android", "Android notification settings"), color = AccentColor) }
                    }
                } else if (selectedTopic == "Data and Storage" && selectedSubtopic == "Storage Usage") {
                    var cacheBytes by remember { mutableLongStateOf(0L) }
                    var storageUsage by remember { mutableStateOf<TelegramStorageUsage?>(null) }
                    var storageLoading by remember { mutableStateOf(false) }
                    var showClearCache by remember { mutableStateOf(false) }
                    var selectedStorageCategory by remember { mutableStateOf<TelegramStorageCategory?>(null) }
                    var showClearCategory by remember { mutableStateOf(false) }
                    var selectedStorageTypes by remember { mutableStateOf(setOf<String>()) }
                    var showClearSelected by remember { mutableStateOf(false) }
                    var clearingStorageType by remember { mutableStateOf<String?>(null) }
                    fun directoryBytes(file: java.io.File?): Long {
                        if (file == null || !file.exists()) return 0L
                        return if (file.isFile) file.length() else file.listFiles()?.sumOf { directoryBytes(it) } ?: 0L
                    }
                    fun refreshStorage() {
                        storageLoading = true
                        TdLibEngine.getStorageUsage { usage ->
                            storageUsage = usage
                            storageLoading = false
                        }
                    }
                    LaunchedEffect(Unit) {
                        cacheBytes = withContext(Dispatchers.IO) { directoryBytes(context.cacheDir) }
                        refreshStorage()
                    }
                    fun formatStorageSize(bytes: Long): String {
                        if (bytes < 1024L) return "$bytes B"
                        val units = arrayOf("KB", "MB", "GB", "TB")
                        var value = bytes.toDouble()
                        var unit = -1
                        do { value /= 1024.0; unit++ } while (value >= 1024.0 && unit < units.lastIndex)
                        return String.format(Locale.getDefault(), "%.1f %s", value, units[unit])
                    }
                    fun storageCategoryName(type: String): String = when (type) {
                        "FileTypePhoto" -> localizedText(appLanguage, "Foto", "Photos")
                        "FileTypeVideo" -> localizedText(appLanguage, "Video", "Videos")
                        "FileTypeDocument" -> localizedText(appLanguage, "Dokumen dan fail", "Documents and files")
                        "FileTypeAudio" -> localizedText(appLanguage, "Audio dan muzik", "Audio and music")
                        "FileTypeVoiceNote" -> localizedText(appLanguage, "Mesej suara", "Voice messages")
                        "FileTypeVideoNote" -> localizedText(appLanguage, "Mesej video", "Video messages")
                        "FileTypeAnimation" -> localizedText(appLanguage, "Animasi dan GIF", "Animations and GIFs")
                        "FileTypeProfilePhoto" -> localizedText(appLanguage, "Gambar profil", "Profile photos")
                        "FileTypeWallpaper" -> localizedText(appLanguage, "Wallpaper", "Wallpapers")
                        else -> localizedText(appLanguage, "Lain-lain", "Other")
                    }
                    @Composable fun storageSwitch(title: String, checked: Boolean, onChange: (Boolean) -> Unit) {
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Text(title, color = ThemeText, modifier = Modifier.weight(1f), fontSize = 13.sp)
                            Switch(checked = checked, onCheckedChange = onChange)
                        }
                    }
                    Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(14.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(localizedText(appLanguage, "Penggunaan storan", "Storage usage"), color = ThemeText, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        val usage = storageUsage
                        val totalStorageBytes = cacheBytes + (usage?.filesSizeBytes ?: 0L) + (usage?.databaseSizeBytes ?: 0L) + (usage?.languagePackSizeBytes ?: 0L) + (usage?.logSizeBytes ?: 0L)
                        StorageInfographicCard(
                            totalStorageBytes = totalStorageBytes,
                            calculating = storageLoading && usage == null,
                            categories = usage?.categories.orEmpty(),
                            formatSize = ::formatStorageSize,
                            categoryName = ::storageCategoryName,
                            calculatingLabel = localizedText(appLanguage, "Mengira…", "Calculating…"),
                            overviewLabel = localizedText(appLanguage, "RINGKASAN STORAN", "STORAGE OVERVIEW"),
                            totalLabel = localizedText(appLanguage, "Jumlah ruang yang digunakan", "Total space in use"),
                            breakdownEmptyLabel = localizedText(appLanguage, "Pecahan media akan dipaparkan selepas statistik tersedia.", "Media breakdown will appear when statistics are available.")
                        )
                        Text(localizedText(appLanguage, "Jumlah penggunaan yang dikesan", "Total detected usage"), color = MutedText, fontSize = 12.sp)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(if (storageLoading && usage == null) localizedText(appLanguage, "Mengira…", "Calculating…") else formatStorageSize(totalStorageBytes), color = ThemeText, fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                            TextButton(onClick = {
                                refreshStorage()
                                cacheBytes = directoryBytes(context.cacheDir)
                            }) { Text(localizedText(appLanguage, "Kemas kini", "Refresh"), color = AccentColor) }
                        }
                        Text(localizedText(appLanguage, "Fail media: ", "Media files: ") + formatStorageSize(usage?.filesSizeBytes ?: 0L) + " · " + (usage?.fileCount ?: 0).toString() + " " + localizedText(appLanguage, "fail", "files"), color = ThemeText, fontSize = 13.sp)
                        Text(localizedText(appLanguage, "Pangkalan data: ", "Database: ") + formatStorageSize(usage?.databaseSizeBytes ?: 0L), color = MutedText, fontSize = 12.sp)
                        Text(localizedText(appLanguage, "Pek bahasa: ", "Language pack: ") + formatStorageSize(usage?.languagePackSizeBytes ?: 0L) + "  ·  " + localizedText(appLanguage, "Log: ", "Log: ") + formatStorageSize(usage?.logSizeBytes ?: 0L), color = MutedText, fontSize = 12.sp)
                        Text(localizedText(appLanguage, "Cache sementara aplikasi: ", "App temporary cache: ") + formatStorageSize(cacheBytes), color = MutedText, fontSize = 12.sp)
                        StorageSelectionPanel(
                            usage = usage, selectedTypes = selectedStorageTypes,
                            clearing = clearingStorageType != null, appLanguage = appLanguage,
                            formatSize = ::formatStorageSize, categoryName = ::storageCategoryName,
                            onSelectionChanged = { selectedStorageTypes = it },
                            onClearRequest = { showClearSelected = true }
                        )
                        StoragePolicySection(appLanguage, cacheBytes, ::formatStorageSize) { cacheBytes = it }
                        OutlinedButton(onClick = { showClearCache = true }, modifier = Modifier.fillMaxWidth()) { Text(localizedText(appLanguage, localizedText(appLanguage, "Kosongkan cache", "Clear cache"), "Clear cache"), color = Color(0xFFFF8A80)) }
                    }
                    if (showClearCache) {
                        AlertDialog(
                            onDismissRequest = { showClearCache = false },
                            title = { Text(localizedText(appLanguage, "Kosongkan cache?", "Clear cache?")) },
                            text = { Text(localizedText(appLanguage, "Fail sementara dalam cache NT-CHAT akan dipadam. Mesej dan media dalam akaun Telegram tidak akan dipadam.", "Temporary files in the NT-CHAT cache will be deleted. Messages and media in your Telegram account will not be deleted.")) },
                            confirmButton = {
                                TextButton(onClick = {
                                    showClearCache = false
                                    try {
                                        context.cacheDir.listFiles()?.forEach { it.deleteRecursively() }
                                        refreshStorage()
                                        android.widget.Toast.makeText(context, localizedText(appLanguage, "Cache berjaya dikosongkan.", "Cache cleared successfully."), android.widget.Toast.LENGTH_SHORT).show()
                                    } catch (error: Exception) {
                                        android.widget.Toast.makeText(context, "Gagal kosongkan cache: ${error.message ?: "ralat"}", android.widget.Toast.LENGTH_LONG).show()
                                    }
                                }) { Text(localizedText(appLanguage, "Kosongkan", "Clear"), color = Color(0xFFFF8A80)) }
                            },
                            dismissButton = { TextButton(onClick = { showClearCache = false }) { Text(localizedText(appLanguage, "Batal", "Cancel"), color = MutedText) } }
                        )
                    }
                    StorageBulkClearDialog(
                        visible = showClearSelected, usage = storageUsage,
                        selectedTypes = selectedStorageTypes, clearing = clearingStorageType != null,
                        appLanguage = appLanguage, formatSize = ::formatStorageSize,
                        onDismiss = { showClearSelected = false },
                        onConfirm = {
                            showClearSelected = false
                            val types = storageUsage?.categories.orEmpty().filter { it.type in selectedStorageTypes }.map { it.type }
                            clearingStorageType = "BULK"
                            fun clearNext(index: Int, allSucceeded: Boolean) {
                                if (index >= types.size) {
                                    clearingStorageType = null
                                    selectedStorageTypes = emptySet()
                                    refreshStorage()
                                    cacheBytes = directoryBytes(context.cacheDir)
                                    android.widget.Toast.makeText(context,
                                        if (allSucceeded) localizedText(appLanguage, "Cache pilihan berjaya dikosongkan.", "Selected cache cleared.")
                                        else localizedText(appLanguage, "Sebahagian cache gagal dikosongkan.", "Some cache items could not be cleared."),
                                        android.widget.Toast.LENGTH_LONG).show()
                                    return
                                }
                                TdLibEngine.clearStorageCategory(types[index]) { success -> clearNext(index + 1, allSucceeded && success) }
                            }
                            if (types.isNotEmpty()) clearNext(0, true) else clearingStorageType = null
                        }
                    )
                    if (showClearCategory && selectedStorageCategory != null) {
                        val category = selectedStorageCategory!!
                        AlertDialog(
                            onDismissRequest = { if (clearingStorageType == null) showClearCategory = false },
                            title = { Text(localizedText(appLanguage, "Kosongkan cache media?", "Clear media cache?")) },
                            text = {
                                Text(
                                    localizedText(
                                        appLanguage,
                                        "Cache untuk ${storageCategoryName(category.type)} akan dipadam daripada storan TDLib. Mesej tidak dipadam dan media boleh dimuat turun semula apabila diperlukan.",
                                        "The cached ${storageCategoryName(category.type).lowercase()} files will be removed from TDLib storage. Messages will not be deleted, and media can be downloaded again when needed."
                                    )
                                )
                            },
                            confirmButton = {
                                TextButton(
                                    enabled = clearingStorageType == null,
                                    onClick = {
                                        clearingStorageType = category.type
                                        TdLibEngine.clearStorageCategory(category.type) { success ->
                                            clearingStorageType = null
                                            showClearCategory = false
                                            selectedStorageCategory = null
                                            refreshStorage()
                                            cacheBytes = directoryBytes(context.cacheDir)
                                            android.widget.Toast.makeText(
                                                context,
                                                if (success) localizedText(appLanguage, "Cache media berjaya dikosongkan.", "Media cache cleared.")
                                                else localizedText(appLanguage, "Gagal mengosongkan cache media.", "Could not clear media cache."),
                                                android.widget.Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    }
                                ) { Text(localizedText(appLanguage, "Kosongkan", "Clear"), color = Color(0xFFFF8A80)) }
                            },
                            dismissButton = {
                                TextButton(enabled = clearingStorageType == null, onClick = { showClearCategory = false }) {
                                    Text(localizedText(appLanguage, "Batal", "Cancel"), color = MutedText)
                                }
                            }
                        )
                    }
                } else if (selectedTopic == "Power Saving") {
                    val powerPrefs = remember { context.getSharedPreferences("ntchat_power_saving", android.content.Context.MODE_PRIVATE) }
                    var saverEnabled by remember { mutableStateOf(powerPrefs.getBoolean("enabled", false)) }
                    var autoSaver by remember { mutableStateOf(powerPrefs.getBoolean("auto", true)) }
                    var threshold by remember { mutableStateOf(powerPrefs.getInt("threshold", 20).toFloat()) }
                    val batteryIntent = remember { context.registerReceiver(null, android.content.IntentFilter(Intent.ACTION_BATTERY_CHANGED)) }
                    val batteryLevel = batteryIntent?.getIntExtra(android.os.BatteryManager.EXTRA_LEVEL, -1) ?: -1
                    val batteryScale = batteryIntent?.getIntExtra(android.os.BatteryManager.EXTRA_SCALE, 100) ?: 100
                    val batteryPercent = if (batteryLevel >= 0 && batteryScale > 0) batteryLevel * 100 / batteryScale else -1
                    val systemPowerSave = (context.getSystemService(android.content.Context.POWER_SERVICE) as? android.os.PowerManager)?.isPowerSaveMode == true
                    val autoActive = autoSaver && ((batteryPercent >= 0 && batteryPercent <= threshold.toInt()) || systemPowerSave)
                    val powerActive = saverEnabled || autoActive
                    Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(14.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Text(localizedText(appLanguage, "Penjimatan kuasa", "Power saving"), color = ThemeText, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        Text(localizedText(appLanguage, "Kurangkan aktiviti muat turun media automatik untuk menjimatkan bateri. Mesej dan panggilan kekal berfungsi.", "Reduce automatic media downloads to save battery. Messages and calls will continue to work."), color = MutedText, fontSize = 12.sp)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(localizedText(appLanguage, "Aktifkan jimat kuasa", "Enable power saving"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                                Text(localizedText(appLanguage, "Hentikan muat turun media automatik selagi mod ini aktif", "Pause automatic media downloads while this mode is active"), color = MutedText, fontSize = 11.sp)
                            }
                            Switch(checked = saverEnabled, onCheckedChange = {
                                saverEnabled = it
                                powerPrefs.edit().putBoolean("enabled", it).apply()
                                TdLibEngine.syncAutoDownloadSettings()
                            })
                        }
                        HorizontalDivider(color = ThemeDivider)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(localizedText(appLanguage, "Aktif secara automatik", "Enable automatically"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                                Text(localizedText(appLanguage, "Aktif apabila bateri rendah atau mod penjimatan Android hidup", "Enable when the battery is low or Android Battery Saver is on"), color = MutedText, fontSize = 11.sp)
                            }
                            Switch(checked = autoSaver, onCheckedChange = {
                                autoSaver = it
                                powerPrefs.edit().putBoolean("auto", it).apply()
                                TdLibEngine.syncAutoDownloadSettings()
                            })
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(localizedText(appLanguage, "Paras bateri", "Battery level"), color = ThemeText, modifier = Modifier.weight(1f))
                                Text("${threshold.toInt()}%", color = AccentColor, fontWeight = FontWeight.Bold)
                            }
                            Slider(value = threshold, onValueChange = { threshold = it }, onValueChangeFinished = {
                                powerPrefs.edit().putInt("threshold", threshold.toInt()).apply()
                                TdLibEngine.syncAutoDownloadSettings()
                            }, valueRange = 10f..50f, steps = 3)
                        }
                        HorizontalDivider(color = ThemeDivider)
                        Text(
                            when {
                                powerActive -> "Jimat kuasa sedang aktif."
                                batteryPercent >= 0 -> "Bateri sekarang: $batteryPercent%. Jimat kuasa tidak aktif."
                                else -> "Status bateri tidak dapat dibaca."
                            },
                            color = if (powerActive) AccentColor else MutedText,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                } else if (selectedTopic == "Data and Storage" && selectedSubtopic == "Network Usage") {
                    fun formatNetworkSize(bytes: Long): String {
                        if (bytes < 1024L) return "$bytes B"
                        val units = arrayOf("KB", "MB", "GB", "TB")
                        var value = bytes.toDouble()
                        var unit = -1
                        do { value /= 1024.0; unit++ } while (value >= 1024.0 && unit < units.lastIndex)
                        return String.format(Locale.getDefault(), "%.1f %s", value, units[unit])
                    }
                    Column(Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(14.dp)).padding(16.dp)) {
                        NetworkUsageSection(appLanguage) { formatNetworkSize(it) }
                    }
                } else if (selectedTopic == "Data and Storage" && selectedSubtopic == "Automatic Media Download") {
                    AutoMediaDownloadSettingsSection(appLanguage)
                } else if (selectedTopic == "Data and Storage" && selectedSubtopic == "Data Usage Controls") {
                    DataUsageControlsSection(appLanguage)
                } else if (selectedTopic == "Chat Settings" && selectedSubtopic == "Animations") {
                    val animationPrefs = remember { context.getSharedPreferences("ntchat_animation", android.content.Context.MODE_PRIVATE) }
                    val animationOptions = listOf(
                        "off" to localizedText(appLanguage, "Mati", "Off"),
                        "subtle" to localizedText(appLanguage, "Lembut", "Subtle"),
                        "standard" to localizedText(appLanguage, "Standard", "Standard"),
                        "dynamic" to localizedText(appLanguage, "Dinamik", "Dynamic")
                    )
                    Column(
                        Modifier.fillMaxWidth().background(PanelColor, RoundedCornerShape(16.dp)).padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(localizedText(appLanguage, "Animasi aplikasi", "App animations"), color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text(localizedText(appLanguage, "Pilih gaya animasi untuk peralihan halaman dan kesan interaksi. Pilihan digunakan terus pada aplikasi.", "Choose the animation style for page transitions and interaction feedback. Your choice is applied immediately."), color = MutedText, fontSize = 12.sp)
                        animationOptions.forEach { option ->
                            Row(
                                Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                                    .background(if (AnimationMode == option.first) AccentColor.copy(alpha = 0.14f) else ThemePanelAlt)
                                    .clickable {
                                        AnimationMode = option.first
                                        animationPrefs.edit().putString("animation_mode", option.first).apply()
                                    }.padding(horizontal = 12.dp, vertical = 13.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(Modifier.weight(1f)) {
                                    Text(option.second, color = ThemeText, fontWeight = FontWeight.SemiBold)
                                    Text(
                                        when (option.first) {
                                            "off" -> localizedText(appLanguage, "Tiada peralihan animasi.", "Disable transition animations.")
                                            "subtle" -> localizedText(appLanguage, "Pergerakan ringkas dan pantas.", "Short and gentle motion.")
                                            "dynamic" -> localizedText(appLanguage, "Pergerakan lebih ketara dan lancar.", "More expressive and fluid motion.")
                                            else -> localizedText(appLanguage, "Keseimbangan antara pantas dan lancar.", "A balance between speed and smoothness.")
                                        },
                                        color = MutedText, fontSize = 11.sp
                                    )
                                }
                                RadioButton(selected = AnimationMode == option.first, onClick = {
                                    AnimationMode = option.first
                                    animationPrefs.edit().putString("animation_mode", option.first).apply()
                                }, colors = RadioButtonDefaults.colors(selectedColor = AccentColor))
                            }
                        }
                    }
                } else if (selectedTopic == "Language") {
                    LanguageSettingsContent(appLanguage, onLanguageChange, context)
                } else {
                    Text(localizedText(appLanguage, "Tetapan ${settingsEntryTitle("ms", selectedSubtopic.orEmpty())} akan dipaparkan di sini.", "Settings for ${settingsEntryTitle("en", selectedSubtopic.orEmpty())} will appear here."), color = MutedText, fontSize = 13.sp)
                }
            }
            topicSettingsContent()
        }
    }
}
@Composable
private fun ChatAppearanceSettingsContent(appLanguage: String, context: android.content.Context) {

                val chatPrefs = remember { context.getSharedPreferences("ntchat_chat_settings", android.content.Context.MODE_PRIVATE) }
                var appliedTextSize by remember { mutableStateOf(chatPrefs.getString("chat_text_size", "medium") ?: "medium") }
                var appliedBubbleStyle by remember { mutableStateOf(run {
                    val saved = chatPrefs.getString("chat_bubble_style", "classic") ?: "classic"
                    val removed = setOf("glass", "squircle", "chevron", "cloud", "teardrop", "postit", "envelope", "terminal", "underline", "split_tone", "double_border", "neon", "cutout", "floating", "inset", "diamond", "split_pill")
                    if (saved in removed) { chatPrefs.edit().putString("chat_bubble_style", "classic").apply(); "classic" } else saved
                }) }
                var appliedSpacing by remember { mutableStateOf(chatPrefs.getString("chat_spacing", "comfortable") ?: "comfortable") }
                val bubbleColors = listOf(
                    "#17324D", "#1F4563", "#245A82", "#176B87", "#147D86", "#176B55",
                    "#28734A", "#526B24", "#806515", "#8A4F18", "#85401D", "#87352B",
                    "#8A2945", "#762D59", "#663B83", "#51418A", "#3F4F91", "#34495E",
                    "#263342", "#37474F", "#455A64", "#5D4037", "#4E342E", "#3E2723",
                    "#5D3A1A", "#6D4C41", "#4A3B2A", "#3B3B3B", "#202A44", "#30364F"
                )
                var appliedOutgoingColor by remember { mutableStateOf(chatPrefs.getString("bubble_outgoing_color", "#245A82") ?: "#245A82") }
                var appliedIncomingColor by remember { mutableStateOf(chatPrefs.getString("bubble_incoming_color", "#263342") ?: "#263342") }
                var draftOutgoingColor by remember(appliedOutgoingColor) { mutableStateOf(appliedOutgoingColor) }
                var draftIncomingColor by remember(appliedIncomingColor) { mutableStateOf(appliedIncomingColor) }
                var draftTextSize by remember(appliedTextSize) { mutableStateOf(appliedTextSize) }
                var draftBubbleStyle by remember(appliedBubbleStyle) { mutableStateOf(appliedBubbleStyle) }
                var draftSpacing by remember(appliedSpacing) { mutableStateOf(appliedSpacing) }
                val previewTextSize = when (draftTextSize) { "small" -> 12.sp; "large" -> 16.sp; else -> 14.sp }
                val outgoingPreviewColor = Color(android.graphics.Color.parseColor(draftOutgoingColor))
                val incomingPreviewColor = Color(android.graphics.Color.parseColor(draftIncomingColor))
                val previewIncomingShape = messageBubbleShape(draftBubbleStyle, false)
                val previewOutgoingShape = messageBubbleShape(draftBubbleStyle, true)
                Box(Modifier.fillMaxSize()) {
                Column(
                    Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                        .background(PanelColor, RoundedCornerShape(16.dp)).padding(start = 16.dp, end = 16.dp, top = 156.dp, bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(localizedText(appLanguage, "Penampilan chat", "Chat appearance"), color = ThemeText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(localizedText(appLanguage, "Ubah paparan mesej dalam semua perbualan Nt-Chat. Perubahan hanya digunakan selepas tekan Guna.", "Customize message appearance in all NT-CHAT conversations. Changes take effect after you tap Apply."), color = MutedText, fontSize = 12.sp)
                    Text(localizedText(appLanguage, "Warna bubble mesej dihantar", "Sent message bubble color"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                    bubbleColors.chunked(6).forEach { colorRow ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(9.dp), verticalAlignment = Alignment.CenterVertically) {
                            colorRow.forEach { hex ->
                                Box(
                                    Modifier.size(34.dp).clip(CircleShape).background(Color(android.graphics.Color.parseColor(hex)))
                                        .border(if (draftOutgoingColor == hex) 3.dp else 1.dp, if (draftOutgoingColor == hex) AccentColor else ThemeOutline, CircleShape)
                                        .clickable { draftOutgoingColor = hex },
                                    contentAlignment = Alignment.Center
                                ) { if (draftOutgoingColor == hex) Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(17.dp)) }
                            }
                        }
                    }
                    Text(localizedText(appLanguage, "Warna bubble mesej diterima", "Received message bubble color"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                    bubbleColors.chunked(6).forEach { colorRow ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(9.dp), verticalAlignment = Alignment.CenterVertically) {
                            colorRow.forEach { hex ->
                                Box(
                                    Modifier.size(34.dp).clip(CircleShape).background(Color(android.graphics.Color.parseColor(hex)))
                                        .border(if (draftIncomingColor == hex) 3.dp else 1.dp, if (draftIncomingColor == hex) AccentColor else ThemeOutline, CircleShape)
                                        .clickable { draftIncomingColor = hex },
                                    contentAlignment = Alignment.Center
                                ) { if (draftIncomingColor == hex) Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(17.dp)) }
                            }
                        }
                    }
                    Text(localizedText(appLanguage, "Saiz teks", "Text size"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                    listOf("small" to localizedText(appLanguage, "Kecil", "Small"), "medium" to localizedText(appLanguage, "Sederhana", "Medium"), "large" to localizedText(appLanguage, "Besar", "Large")).forEach { option ->
                        Row(
                            Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                                .background(if (draftTextSize == option.first) AccentColor.copy(alpha = 0.15f) else ThemePanelAlt)
                                .clickable { draftTextSize = option.first }.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(localizedText(appLanguage, option.second, option.second), color = ThemeText, modifier = Modifier.weight(1f))
                            if (draftTextSize == option.first) Icon(Icons.Default.Check, null, tint = AccentColor)
                        }
                    }
                    Text(localizedText(appLanguage, "Bentuk gelembung mesej", "Message bubble shape"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                    listOf(
                        "classic" to "Klasik",
                        "grouped" to "Sudut asimetri (grouped)",
                        "pill" to "Pill / kapsul",
                        "speech" to "Komik / speech tail",
                        "chamfer" to "Potongan pepenjuru (chamfer)",
                        "offset" to "Kad bertindih (offset shadow)",
                        "ticket" to "Ticket / berlekuk sisi",
                        "ribbon" to "Ribbon / reben berlipat",
                        "hexagon" to "Hexagon / heksagon",
                        "octagon" to "Octagon / oktagon",
                        "zigzag" to "Zig-zag / bergerigi",
                        "scalloped" to "Scalloped / berombak tepi",
                        "blob" to "Blob / organik cair",
                        "folder" to "Folder tab / tab fail",
                        "stamp" to "Stamp / setem bergerigi",
                        "bracket" to "Bracket / kurungan sisi",
                        "corner_cut" to "Corner-cut / potongan 1 bucu",
                    ).forEach { option ->
                        Row(
                            Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                                .background(if (draftBubbleStyle == option.first) AccentColor.copy(alpha = 0.15f) else ThemePanelAlt)
                                .clickable { draftBubbleStyle = option.first }.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(option.second, color = ThemeText, modifier = Modifier.weight(1f))
                            if (draftBubbleStyle == option.first) Icon(Icons.Default.Check, null, tint = AccentColor)
                        }
                    }
                    Text(localizedText(appLanguage, "Jarak antara mesej", "Message spacing"), color = ThemeText, fontWeight = FontWeight.SemiBold)
                    listOf("compact" to localizedText(appLanguage, "Rapat", "Compact"), "comfortable" to localizedText(appLanguage, "Selesa", "Comfortable")).forEach { option ->
                        Row(
                            Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                                .background(if (draftSpacing == option.first) AccentColor.copy(alpha = 0.15f) else ThemePanelAlt)
                                .clickable { draftSpacing = option.first }.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(option.second, color = ThemeText, modifier = Modifier.weight(1f))
                            if (draftSpacing == option.first) Icon(Icons.Default.Check, null, tint = AccentColor)
                        }
                    }
                    Button(
                        onClick = {
                            chatPrefs.edit()
                                .putString("chat_text_size", draftTextSize)
                                .putString("chat_bubble_style", draftBubbleStyle)
                                .putString("chat_spacing", draftSpacing)
                                .putString("bubble_outgoing_color", draftOutgoingColor)
                                .putString("bubble_incoming_color", draftIncomingColor)
                                .apply()
                            appliedTextSize = draftTextSize
                            appliedBubbleStyle = draftBubbleStyle
                            appliedSpacing = draftSpacing
                            appliedOutgoingColor = draftOutgoingColor
                            appliedIncomingColor = draftIncomingColor
                            android.widget.Toast.makeText(context, localizedText(appLanguage, "Paparan chat berjaya dikemas kini.", "Chat appearance updated successfully."), android.widget.Toast.LENGTH_SHORT).show()
                        },
                        enabled = draftTextSize != appliedTextSize || draftBubbleStyle != appliedBubbleStyle || draftSpacing != appliedSpacing || draftOutgoingColor != appliedOutgoingColor || draftIncomingColor != appliedIncomingColor,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = AccentColor)
                    ) { Text(localizedText(appLanguage, "Guna", "Apply"), color = Color.White) }
                    OutlinedButton(
                        onClick = {
                            draftTextSize = appliedTextSize
                            draftBubbleStyle = appliedBubbleStyle
                            draftSpacing = appliedSpacing
                            draftOutgoingColor = appliedOutgoingColor
                            draftIncomingColor = appliedIncomingColor
                        },
                        enabled = draftTextSize != appliedTextSize || draftBubbleStyle != appliedBubbleStyle || draftSpacing != appliedSpacing,
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(localizedText(appLanguage, "Batal perubahan", "Discard changes"), color = ThemeText) }
                }
                Column(
                    Modifier.align(Alignment.TopCenter).fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 8.dp)
                        .border(1.dp, ThemeOutline.copy(alpha = 0.75f), RoundedCornerShape(16.dp))
                        .background(PanelColor.copy(alpha = 0.97f), RoundedCornerShape(16.dp))
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    Text(localizedText(appLanguage, "Pratonton", "Preview"), color = ThemeText, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                    Column(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(AppBackground).padding(9.dp),
                        verticalArrangement = Arrangement.spacedBy(if (draftSpacing == "compact") 4.dp else 7.dp)
                    ) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
                            Text(localizedText(appLanguage, "Hai! Ini contoh mesej.", "Hi! This is a sample message."), color = ThemeText, fontSize = previewTextSize,
                                modifier = Modifier.clip(previewIncomingShape).background(incomingPreviewColor)
                                    .padding(horizontal = 12.dp, vertical = if (draftSpacing == "compact") 6.dp else 9.dp))
                        }
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                            Text(localizedText(appLanguage, "Nampak lebih kemas 😊", "Looks neater 😊"), color = Color.White, fontSize = previewTextSize,
                                modifier = Modifier.clip(previewOutgoingShape).background(outgoingPreviewColor)
                                    .padding(horizontal = 12.dp, vertical = if (draftSpacing == "compact") 6.dp else 9.dp))
                        }
                    }
                }
                }
}

@Composable
private fun VoiceRecordingPreview(
    path: String,
    duration: Int,
    waveform: List<Float>,
    onSend: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    var playing by remember(path) { mutableStateOf(false) }
    var prepared by remember(path) { mutableStateOf(false) }
    var playbackPosition by remember(path) { mutableIntStateOf(0) }
    var playbackDuration by remember(path) { mutableIntStateOf(duration * 1000) }
    var isSeeking by remember(path) { mutableStateOf(false) }
    val player = remember(path) { MediaPlayer() }

    LaunchedEffect(playing, prepared, path) {
        while (playing && prepared) {
            try {
                if (!isSeeking) playbackPosition = player.currentPosition
                if (player.duration > 0) playbackDuration = player.duration
            } catch (_: Exception) {
                playing = false
            }
            delay(100)
        }
    }

    DisposableEffect(path) {
        onDispose {
            try {
                if (player.isPlaying) player.stop()
                player.release()
            } catch (_: Exception) { }
        }
    }

    Column(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            AnimatedPressIconButton(
                onClick = {
                    try {
                        if (playing) {
                            player.pause()
                            playing = false
                        } else if (prepared) {
                            if (playbackPosition >= playbackDuration) {
                                player.seekTo(0)
                                playbackPosition = 0
                            }
                            player.start()
                            playing = true
                        } else {
                            player.setDataSource(path)
                            player.setOnPreparedListener {
                                prepared = true
                                playbackDuration = it.duration.coerceAtLeast(duration * 1000)
                                it.start()
                                playing = true
                            }
                            player.setOnCompletionListener {
                                playing = false
                                playbackPosition = playbackDuration
                            }
                            player.setOnErrorListener { _, _, _ ->
                                playing = false
                                prepared = false
                                true
                            }
                            player.prepareAsync()
                        }
                    } catch (_: Exception) {
                        playing = false
                    }
                },
                modifier = Modifier.size(38.dp)
            ) {
                Icon(
                    if (playing) Icons.Default.Pause else Icons.Default.PlayArrow,
                    contentDescription = if (playing) "Jeda preview" else "Dengar preview",
                    tint = AccentColor
                )
            }
            Column(Modifier.weight(1f)) {
                Text("Preview rakaman", color = ThemeText, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                Text(
                    "%02d:%02d / %02d:%02d".format(
                        playbackPosition / 60000,
                        (playbackPosition / 1000) % 60,
                        playbackDuration / 60000,
                        (playbackDuration / 1000) % 60
                    ),
                    color = MutedText,
                    fontSize = 10.sp
                )
            }
            AnimatedPressIconButton(onClick = onDelete, modifier = Modifier.size(38.dp)) {
                Icon(Icons.Default.Close, contentDescription = "Padam rakaman", tint = Color(0xFFFF6B6B))
            }
            AnimatedPressIconButton(
                onClick = onSend,
                modifier = Modifier.size(38.dp).background(AccentColor, CircleShape)
            ) {
                Icon(Icons.Default.Send, contentDescription = "Hantar rakaman", tint = Color.White)
            }
        }
        if (waveform.isNotEmpty()) {
            Row(
                modifier = Modifier.fillMaxWidth().height(34.dp).padding(start = 38.dp, end = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                waveform.forEachIndexed { index, level ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height((5f + level.coerceIn(0.08f, 1f) * 27f).dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(if (index.toFloat() / waveform.size <= playbackPosition.toFloat() / playbackDuration.coerceAtLeast(1)) AccentColor else ThemeOutline)
                    )
                }
            }
        }
        Slider(
            value = playbackPosition.toFloat().coerceIn(0f, playbackDuration.coerceAtLeast(1).toFloat()),
            onValueChange = {
                isSeeking = true
                playbackPosition = it.toInt()
            },
            onValueChangeFinished = {
                try {
                    if (prepared) player.seekTo(playbackPosition)
                } catch (_: Exception) { }
                isSeeking = false
            },
            valueRange = 0f..playbackDuration.coerceAtLeast(1).toFloat(),
            enabled = prepared,
            modifier = Modifier.fillMaxWidth().padding(start = 38.dp, end = 0.dp).height(24.dp),
            colors = SliderDefaults.colors(
                thumbColor = AccentColor,
                activeTrackColor = AccentColor,
                inactiveTrackColor = ThemeOutline,
                disabledThumbColor = ThemeOutline,
                disabledActiveTrackColor = ThemeOutline
            )
        )
    }
}

@Composable
private fun VoiceNotePlayer(
    path: String,
    isActive: Boolean,
    isPlaying: Boolean,
    progress: Float,
    onPlay: () -> Unit,
    onSeek: (Float) -> Unit
) {
    Row(
        Modifier.width(230.dp).height(48.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            Modifier.size(36.dp).clip(CircleShape)
                .background(AccentColor.copy(alpha = 0.14f))
                .clickable(onClick = onPlay),
            contentAlignment = Alignment.Center
        ) {
            Text(if (isActive && isPlaying) "Ⅱ" else "▶", color = AccentColor, fontSize = 17.sp)
        }
        Slider(
            value = if (isActive) progress.coerceIn(0f, 1f) else 0f,
            onValueChange = onSeek,
            modifier = Modifier.weight(1f).height(28.dp),
            colors = SliderDefaults.colors(
                thumbColor = Color.White,
                activeTrackColor = Color.White,
                inactiveTrackColor = Color.White.copy(alpha = 0.38f),
                activeTickColor = Color.Transparent,
                inactiveTickColor = Color.Transparent
            )
        )
    }
}

@Composable
private fun ZoomableMediaImage(pagePath: String) {
    val bitmap by produceState<android.graphics.Bitmap?>(initialValue = null, pagePath) {
        value = withContext(Dispatchers.IO) { BitmapFactory.decodeFile(pagePath) }
    }
    var scale by remember(pagePath) { mutableFloatStateOf(1f) }
    var offset by remember(pagePath) { mutableStateOf(Offset.Zero) }
    val transformState = rememberTransformableState { zoomChange, panChange, _ ->
        val nextScale = (scale * zoomChange).coerceIn(1f, 5f)
        scale = nextScale
        offset = if (nextScale <= 1f) Offset.Zero else offset + panChange
    }
    Box(
        Modifier.fillMaxWidth().fillMaxHeight(0.82f)
            .transformable(state = transformState),
        contentAlignment = Alignment.Center
    ) {
        if (bitmap != null) {
            Image(
                bitmap = bitmap!!.asImageBitmap(),
                contentDescription = "Media Telegram",
                modifier = Modifier.fillMaxWidth().graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    translationX = offset.x
                    translationY = offset.y
                },
                contentScale = ContentScale.Fit
            )
        } else {
            CircularProgressIndicator(color = AccentColor)
        }
    }
}

@Composable
private fun VideoMediaPlayer(pagePath: String, onFullscreenChange: (Boolean) -> Unit = {}) {
    val context = LocalContext.current
    val activity = remember(context) {
        var current: android.content.Context = context
        while (current is android.content.ContextWrapper && current !is android.app.Activity) current = current.baseContext
        current as? android.app.Activity
    }
    val composeView = LocalView.current
    val dialogWindow = remember(composeView) {
        var parent: android.view.ViewParent? = composeView.parent
        var found: android.view.Window? = null
        while (parent != null && found == null) {
            if (parent is androidx.compose.ui.window.DialogWindowProvider) {
                found = parent.window
            } else {
                parent = (parent as? android.view.View)?.parent
            }
        }
        found
    }
    val originalOrientation = remember(activity) { activity?.requestedOrientation ?: android.content.pm.ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED }
    val originalSystemUi = remember(activity) { activity?.window?.decorView?.systemUiVisibility ?: 0 }
    val originalDialogSystemUi = remember(dialogWindow) { dialogWindow?.decorView?.systemUiVisibility ?: 0 }
    val player = remember(pagePath) {
        androidx.media3.exoplayer.ExoPlayer.Builder(context).build().apply {
            setMediaItem(
                androidx.media3.common.MediaItem.fromUri(
                    android.net.Uri.fromFile(java.io.File(pagePath))
                )
            )
            prepare()
            playWhenReady = true
        }
    }
    var isPlaying by remember(pagePath) { mutableStateOf(true) }
    var position by remember(pagePath) { mutableLongStateOf(0L) }
    var duration by remember(pagePath) { mutableLongStateOf(0L) }
    var speed by remember(pagePath) { mutableFloatStateOf(1f) }
    var fullscreen by remember(pagePath) { mutableStateOf(false) }

    fun toggleFullscreen() {
        fullscreen = !fullscreen
        onFullscreenChange(fullscreen)
    }

    LaunchedEffect(fullscreen, activity, dialogWindow) {
        val immersiveFlags = android.view.View.SYSTEM_UI_FLAG_FULLSCREEN or
            android.view.View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            android.view.View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or
            android.view.View.SYSTEM_UI_FLAG_LAYOUT_STABLE or
            android.view.View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or
            android.view.View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
        activity?.requestedOrientation = if (fullscreen)
            android.content.pm.ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE else originalOrientation
        val targetWindows = listOfNotNull(activity?.window, dialogWindow).distinct()
        targetWindows.forEach { window ->
            if (fullscreen) {
                window.setLayout(
                    android.view.WindowManager.LayoutParams.MATCH_PARENT,
                    android.view.WindowManager.LayoutParams.MATCH_PARENT
                )
                window.decorView.systemUiVisibility = immersiveFlags
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
                    window.insetsController?.let { controller ->
                        controller.systemBarsBehavior =
                            android.view.WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                        controller.hide(
                            android.view.WindowInsets.Type.statusBars() or
                                android.view.WindowInsets.Type.navigationBars()
                        )
                    }
                }
            } else {
                window.decorView.systemUiVisibility = if (window === dialogWindow)
                    originalDialogSystemUi else originalSystemUi
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
                    window.insetsController?.show(
                        android.view.WindowInsets.Type.statusBars() or
                            android.view.WindowInsets.Type.navigationBars()
                    )
                }
            }
        }
    }

    DisposableEffect(player) {
        onDispose {
            if (fullscreen) {
                activity?.requestedOrientation = originalOrientation
                activity?.window?.decorView?.systemUiVisibility = originalSystemUi
                dialogWindow?.decorView?.systemUiVisibility = originalDialogSystemUi
                onFullscreenChange(false)
            }
            player.release()
        }
    }
    LaunchedEffect(player) {
        while (true) {
            position = player.currentPosition.coerceAtLeast(0L)
            duration = player.duration.takeIf { it > 0L } ?: 0L
            isPlaying = player.isPlaying
            delay(250)
        }
    }
    LaunchedEffect(speed, player) {
        player.setPlaybackSpeed(speed)
    }

    Column(
        Modifier
            .then(if (fullscreen) Modifier.fillMaxSize() else Modifier.fillMaxWidth().padding(horizontal = 8.dp)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = if (fullscreen) Modifier.weight(1f).fillMaxWidth()
                else Modifier.fillMaxWidth().heightIn(min = 220.dp, max = 520.dp),
            contentAlignment = Alignment.BottomEnd
        ) {
            AndroidView(
                modifier = Modifier.fillMaxSize(),
                factory = { viewContext ->
                    androidx.media3.ui.PlayerView(viewContext).apply {
                        this.player = player
                        useController = false
                        resizeMode = androidx.media3.ui.AspectRatioFrameLayout.RESIZE_MODE_FIT
                        setShowBuffering(androidx.media3.ui.PlayerView.SHOW_BUFFERING_WHEN_PLAYING)
                    }
                },
                update = { it.player = player }
            )
            IconButton(
                onClick = { toggleFullscreen() },
                modifier = Modifier.padding(12.dp)
                    .background(Color.Black.copy(alpha = 0.62f), CircleShape)
            ) {
                androidx.compose.foundation.Canvas(modifier = Modifier.size(22.dp)) {
                    val w = size.width
                    val h = size.height
                    val stroke = 2.2.dp.toPx()
                    val a = w * 0.12f
                    val b = w * 0.38f
                    val c = w * 0.62f
                    val d = w * 0.88f
                    val segments = if (!fullscreen) listOf(
                        androidx.compose.ui.geometry.Offset(a, b) to androidx.compose.ui.geometry.Offset(a, a),
                        androidx.compose.ui.geometry.Offset(a, a) to androidx.compose.ui.geometry.Offset(b, a),
                        androidx.compose.ui.geometry.Offset(c, a) to androidx.compose.ui.geometry.Offset(d, a),
                        androidx.compose.ui.geometry.Offset(d, a) to androidx.compose.ui.geometry.Offset(d, b),
                        androidx.compose.ui.geometry.Offset(a, c) to androidx.compose.ui.geometry.Offset(a, d),
                        androidx.compose.ui.geometry.Offset(a, d) to androidx.compose.ui.geometry.Offset(b, d),
                        androidx.compose.ui.geometry.Offset(c, d) to androidx.compose.ui.geometry.Offset(d, d),
                        androidx.compose.ui.geometry.Offset(d, c) to androidx.compose.ui.geometry.Offset(d, d)
                    ) else listOf(
                        androidx.compose.ui.geometry.Offset(a, b) to androidx.compose.ui.geometry.Offset(b, b),
                        androidx.compose.ui.geometry.Offset(b, b) to androidx.compose.ui.geometry.Offset(b, a),
                        androidx.compose.ui.geometry.Offset(c, a) to androidx.compose.ui.geometry.Offset(c, b),
                        androidx.compose.ui.geometry.Offset(c, b) to androidx.compose.ui.geometry.Offset(d, b),
                        androidx.compose.ui.geometry.Offset(a, c) to androidx.compose.ui.geometry.Offset(b, c),
                        androidx.compose.ui.geometry.Offset(b, c) to androidx.compose.ui.geometry.Offset(b, d),
                        androidx.compose.ui.geometry.Offset(c, d) to androidx.compose.ui.geometry.Offset(c, c),
                        androidx.compose.ui.geometry.Offset(c, c) to androidx.compose.ui.geometry.Offset(d, c)
                    )
                    segments.forEach { (start, end) ->
                        drawLine(Color.White, start, end, strokeWidth = stroke)
                    }
                }
            }
        }
        if (!fullscreen) {
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                IconButton(onClick = {
                    if (player.isPlaying) player.pause() else player.play()
                    isPlaying = player.isPlaying
                }) {
                    Icon(
                        if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = if (isPlaying) "Jeda video" else "Main video",
                        tint = Color.White
                    )
                }
                Text(
                    "%d:%02d".format(position / 60000, (position / 1000) % 60),
                    color = Color.White,
                    fontSize = 11.sp
                )
                Slider(
                    value = if (duration > 0L) position.toFloat().coerceIn(0f, duration.toFloat()) else 0f,
                    onValueChange = { position = it.toLong() },
                    onValueChangeFinished = { player.seekTo(position) },
                    valueRange = 0f..duration.coerceAtLeast(1L).toFloat(),
                    enabled = duration > 0L,
                    modifier = Modifier.weight(1f),
                    colors = SliderDefaults.colors(
                        thumbColor = AccentColor,
                        activeTrackColor = AccentColor,
                        inactiveTrackColor = Color.Gray
                    )
                )
                Text(
                    "%d:%02d".format(duration / 60000, (duration / 1000) % 60),
                    color = Color.White,
                    fontSize = 11.sp
                )
            }
            Row(
                Modifier.fillMaxWidth().padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Kelajuan", color = Color.LightGray, fontSize = 12.sp)
                Spacer(Modifier.width(10.dp))
                listOf(1f, 1.5f, 2f).forEach { rate ->
                    val selected = speed == rate
                    Text(
                        when (rate) { 1f -> "1×"; 1.5f -> "1.5×"; else -> "2×" },
                        color = if (selected) Color.White else Color.LightGray,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (selected) AccentColor else Color(0xFF303030))
                            .clickable { speed = rate }
                            .padding(horizontal = 13.dp, vertical = 7.dp)
                    )
                    Spacer(Modifier.width(7.dp))
                }
            }
        }
    }
}


private data class BotMiniAppLaunch(
    val url: String,
    val launchId: Long,
    val botUserId: Long,
    val buttonText: String,
    val chatId: Long
)

private data class MiniAppPreparedMessage(val queryId: Long, val resultId: String, val preview: String, val chatTypes: TdApi.TargetChatTypes)

private data class MiniAppBackButton(val isVisible: Boolean = false)

private data class MiniAppMainButton(
    val text: String = "",
    val color: String = "#25A8E0",
    val textColor: String = "#FFFFFF",
    val isVisible: Boolean = false,
    val isActive: Boolean = true,
    val isProgress: Boolean = false
)

private data class MiniAppSecondaryButton(
    val text: String = "",
    val color: String = "#202B3B",
    val textColor: String = "#FFFFFF",
    val isVisible: Boolean = false,
    val isActive: Boolean = true,
    val isProgress: Boolean = false,
    val position: String = "left"
)

private data class MiniAppPrompt(
    val title: String,
    val message: String,
    val buttons: List<Pair<String, String>>,
    val isAlert: Boolean = false
)

private class MiniAppSensorController(
    context: android.content.Context,
    private val emit: (String, JSONObject) -> Unit
) : SensorEventListener {
    private val manager = context.getSystemService(android.content.Context.SENSOR_SERVICE) as SensorManager
    private val active = mutableMapOf<Int, String>()

    fun start(kind: String, raw: String) {
        val json = runCatching { JSONObject(raw) }.getOrDefault(JSONObject())
        val type = when (kind) {
            "accelerometer" -> Sensor.TYPE_ACCELEROMETER
            "gyroscope" -> Sensor.TYPE_GYROSCOPE
            else -> Sensor.TYPE_ROTATION_VECTOR
        }
        val sensor = manager.getDefaultSensor(type)
        if (sensor == null) {
            emit("${kind}_failed", JSONObject().put("error", "UNSUPPORTED"))
            return
        }
        val rate = json.optInt("refresh_rate", 100).coerceIn(20, 1000)
        active[type] = kind
        if (!manager.registerListener(this, sensor, rate * 1000)) {
            active.remove(type)
            emit("${kind}_failed", JSONObject().put("error", "UNAVAILABLE"))
        } else emit("${kind}_started", JSONObject().put("is_started", true))
    }

    fun stop(kind: String) {
        val type = when (kind) {
            "accelerometer" -> Sensor.TYPE_ACCELEROMETER
            "gyroscope" -> Sensor.TYPE_GYROSCOPE
            else -> Sensor.TYPE_ROTATION_VECTOR
        }
        active.remove(type)
        manager.getDefaultSensor(type)?.let { manager.unregisterListener(this, it) }
        emit("${kind}_stopped", JSONObject().put("is_started", false))
    }

    fun stopAll() {
        manager.unregisterListener(this)
        active.clear()
    }

    override fun onSensorChanged(event: SensorEvent) {
        val kind = active[event.sensor.type] ?: return
        val data = JSONObject()
        when (kind) {
            "accelerometer", "gyroscope" -> {
                data.put("x", event.values.getOrElse(0) { 0f }.toDouble())
                    .put("y", event.values.getOrElse(1) { 0f }.toDouble())
                    .put("z", event.values.getOrElse(2) { 0f }.toDouble())
            }
            else -> {
                val matrix = FloatArray(9)
                val angles = FloatArray(3)
                SensorManager.getRotationMatrixFromVector(matrix, event.values)
                SensorManager.getOrientation(matrix, angles)
                data.put("alpha", angles[0].toDouble())
                    .put("beta", angles[1].toDouble())
                    .put("gamma", angles[2].toDouble())
                    .put("absolute", false)
            }
        }
        emit("${kind}_changed", data)
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
}

private class BotMiniAppJsBridge(
    private val onClose: () -> Unit,
    private val onReady: () -> Unit,
    private val onRequestTheme: () -> Unit,
    private val onRequestViewport: () -> Unit,
    private val onSetupMainButton: (String) -> Unit,
    private val onSetupBackButton: (String) -> Unit,
    private val onSendData: (String) -> Unit,
    private val onClosingBehavior: (Boolean) -> Unit,
    private val onPrompt: (String, String) -> Unit,
    private val onHaptic: (String) -> Unit,
    private val onClipboardWrite: (String) -> Unit,
    private val onClipboardRead: () -> Unit,
    private val onScanQr: () -> Unit,
    private val onCloseQr: () -> Unit,
    private val onOpenLink: (String) -> Unit,
    private val onOpenTelegramLink: (String) -> Unit,
    private val onSwitchInlineQuery: (String) -> Unit,
    private val onRequestWriteAccess: () -> Unit,
    private val onRequestPhone: () -> Unit,
    private val onSetupSettingsButton: (Boolean) -> Unit,
    private val onSetupSecondaryButton: (String) -> Unit,
    private val onSetBottomBarColor: (String) -> Unit,
    private val onSetBackgroundColor: (String) -> Unit,
    private val onSetHeaderColor: (String, String) -> Unit,
    private val onCheckLocation: () -> Unit,
    private val onRequestLocation: () -> Unit,
    private val onOpenLocationSettings: () -> Unit,
    private val onDeviceStorage: (String, String) -> Unit,
    private val onStartSensor: (String, String) -> Unit,
    private val onStopSensor: (String) -> Unit,
    private val onLockOrientation: () -> Unit,
    private val onUnlockOrientation: () -> Unit,
    private val onBiometry: (String, String) -> Unit,
    private val onRequestChat: (String) -> Unit,
    private val onSendPreparedMessage: (String) -> Unit,
    private val onFullscreen: (Boolean, Boolean) -> Unit,
    private val onRequestSafeArea: (Boolean) -> Unit,
    private val onHideKeyboard: () -> Unit,
    private val onSetupSwipeBehavior: (Boolean) -> Unit
) {
    @android.webkit.JavascriptInterface
    fun postEvent(eventType: String, eventData: String?) {
        when (eventType) {
            "web_app_close" -> onClose()
            "web_app_ready" -> onReady()
            "web_app_request_theme" -> onRequestTheme()
            "web_app_request_viewport", "web_app_expand" -> onRequestViewport()
            "web_app_request_fullscreen" -> {
                val blur = runCatching { JSONObject(eventData.orEmpty()).optBoolean("blur", true) }.getOrDefault(true)
                onFullscreen(true, blur)
            }
            "web_app_exit_fullscreen" -> onFullscreen(false, false)
            "web_app_request_safe_area" -> onRequestSafeArea(false)
            "web_app_request_content_safe_area" -> onRequestSafeArea(true)
            "web_app_hide_keyboard" -> onHideKeyboard()
            "web_app_setup_swipe_behavior" -> {
                val allow = runCatching { JSONObject(eventData.orEmpty()).optBoolean("allow_vertical_swipe", true) }.getOrDefault(true)
                onSetupSwipeBehavior(allow)
            }
            "web_app_data_send" -> {
                try {
                    val data = JSONObject(eventData.orEmpty()).optString("data")
                    if (data.isNotEmpty()) onSendData(data)
                } catch (_: Exception) { }
            }
            "web_app_setup_main_button" -> onSetupMainButton(eventData.orEmpty())
            "web_app_setup_back_button" -> onSetupBackButton(eventData.orEmpty())
            "web_app_setup_closing_behavior" -> {
                val required = runCatching { JSONObject(eventData.orEmpty()).optBoolean("need_confirmation", false) }.getOrDefault(false)
                onClosingBehavior(required)
            }
            "web_app_show_popup" -> onPrompt("popup", eventData.orEmpty())
            "web_app_show_alert" -> onPrompt("alert", eventData.orEmpty())
            "web_app_show_confirm" -> onPrompt("confirm", eventData.orEmpty())
            "web_app_trigger_haptic_feedback" -> onHaptic(eventData.orEmpty())
            "web_app_set_clipboard_text" -> onClipboardWrite(runCatching { JSONObject(eventData.orEmpty()).optString("text") }.getOrDefault(""))
            "web_app_read_text_from_clipboard" -> onClipboardRead()
            "web_app_open_scan_qr_popup" -> onScanQr()
            "web_app_close_scan_qr_popup" -> onCloseQr()
            "web_app_open_link" -> {
                val target = runCatching { JSONObject(eventData.orEmpty()).optString("url") }.getOrDefault("")
                if (target.isNotBlank()) onOpenLink(target)
            }
            "web_app_open_tg_link" -> {
                val path = runCatching { JSONObject(eventData.orEmpty()).optString("path_full") }.getOrDefault("")
                if (path.isNotBlank()) onOpenTelegramLink(path)
            }
            "web_app_switch_inline_query" -> {
                val query = runCatching { JSONObject(eventData.orEmpty()).optString("query") }.getOrDefault("")
                onSwitchInlineQuery(query)
            }
            "web_app_request_write_access" -> onRequestWriteAccess()
            "web_app_request_chat" -> onRequestChat(eventData.orEmpty())
            "web_app_send_prepared_message" -> onSendPreparedMessage(eventData.orEmpty())
            "web_app_request_phone" -> onRequestPhone()
            "web_app_setup_settings_button" -> {
                val visible = runCatching { JSONObject(eventData.orEmpty()).optBoolean("is_visible", false) }.getOrDefault(false)
                onSetupSettingsButton(visible)
            }
            "web_app_setup_secondary_button" -> onSetupSecondaryButton(eventData.orEmpty())
            "web_app_set_bottom_bar_color" -> {
                val color = runCatching { JSONObject(eventData.orEmpty()).optString("color") }.getOrDefault("")
                onSetBottomBarColor(color)
            }
            "web_app_set_background_color" -> onSetBackgroundColor(runCatching { JSONObject(eventData.orEmpty()).optString("color") }.getOrDefault(""))
            "web_app_set_header_color" -> {
                val json = runCatching { JSONObject(eventData.orEmpty()) }.getOrNull() ?: JSONObject()
                onSetHeaderColor(json.optString("color"), json.optString("color_key"))
            }
            "web_app_check_location" -> onCheckLocation()
            "web_app_request_location" -> onRequestLocation()
            "web_app_open_location_settings" -> onOpenLocationSettings()
            "web_app_device_storage_save_key",
            "web_app_device_storage_get_key",
            "web_app_device_storage_clear",
            "web_app_secure_storage_save_key",
            "web_app_secure_storage_get_key",
            "web_app_secure_storage_clear",
            "web_app_secure_storage_restore_key" -> onDeviceStorage(eventType, eventData.orEmpty())
            "web_app_start_accelerometer" -> onStartSensor("accelerometer", eventData.orEmpty())
            "web_app_stop_accelerometer" -> onStopSensor("accelerometer")
            "web_app_start_gyroscope" -> onStartSensor("gyroscope", eventData.orEmpty())
            "web_app_stop_gyroscope" -> onStopSensor("gyroscope")
            "web_app_start_device_orientation" -> onStartSensor("device_orientation", eventData.orEmpty())
            "web_app_stop_device_orientation" -> onStopSensor("device_orientation")
            "web_app_lock_orientation" -> onLockOrientation()
            "web_app_unlock_orientation" -> onUnlockOrientation()
            "web_app_biometry_get_info",
            "web_app_biometry_request_access",
            "web_app_biometry_update_token",
            "web_app_biometry_request_auth",
            "web_app_biometry_open_settings" -> onBiometry(eventType, eventData.orEmpty())
        }
    }
}

private fun miniAppColorHex(color: Color): String {
    val red = (color.red * 255).toInt().coerceIn(0, 255)
    val green = (color.green * 255).toInt().coerceIn(0, 255)
    val blue = (color.blue * 255).toInt().coerceIn(0, 255)
    return "#%02X%02X%02X".format(red, green, blue)
}

@Composable
private fun BotMiniAppDialog(launch: BotMiniAppLaunch, onDismiss: () -> Unit) {
    val url = launch.url
    var webView by remember { mutableStateOf<android.webkit.WebView?>(null) }
    var pageTitle by remember(url) { mutableStateOf("Mini App") }
    var loading by remember(url) { mutableStateOf(true) }
    var loadError by remember(url) { mutableStateOf<String?>(null) }
    var mainButton by remember(url) { mutableStateOf(MiniAppMainButton()) }
    var miniAppBackButton by remember(url) { mutableStateOf(MiniAppBackButton()) }
    var requireCloseConfirmation by remember(url) { mutableStateOf(false) }
    var confirmClose by remember(url) { mutableStateOf(false) }
    var nativePrompt by remember(url) { mutableStateOf<MiniAppPrompt?>(null) }
    var writeAccessPrompt by remember(url) { mutableStateOf(false) }
    var phoneRequestPrompt by remember(url) { mutableStateOf(false) }
    var biometryAccessPrompt by remember(url) { mutableStateOf(false) }
    var miniAppChatRequest by remember(url) { mutableStateOf<Triple<String, Int, Boolean>?>(null) }
    var miniAppPreparedMessage by remember(url) { mutableStateOf<MiniAppPreparedMessage?>(null) }
    var telegramShareText by remember(url) { mutableStateOf<String?>(null) }
    var telegramShareSending by remember(url) { mutableStateOf(false) }
    var miniAppFullscreen by remember(url) { mutableStateOf(false) }
    var allowMiniAppSwipe by remember(url) { mutableStateOf(true) }
    var miniAppExpanded by remember(url) { mutableStateOf(true) }
    var viewportDiagnostics by remember(url) { mutableStateOf("Mengukur viewport…") }
    val updateViewportDiagnostics: (android.webkit.WebView) -> Unit = { target ->
        val density = target.resources.displayMetrics.density.coerceAtLeast(1f)
        val nativeWidth = (target.width / density).toInt()
        val nativeHeight = (target.height / density).toInt()
        target.evaluateJavascript(
            "(function(){var v=window.visualViewport,w=window.Telegram&&window.Telegram.WebApp,els=[].slice.call(document.querySelectorAll('button,[role=button],input[type=button],input[type=submit]')),visible=[],all=[];els.forEach(function(e){var r=e.getBoundingClientRect(),s=getComputedStyle(e),t=(e.innerText||e.value||e.getAttribute('aria-label')||'').replace(/\\s+/g,' ').trim().slice(0,22),p=e.parentElement,ps=p?getComputedStyle(p):null;if(r.width>0&&r.height>0&&s.display!=='none'&&s.visibility!=='hidden'&&Number(s.opacity)>0){var x={bottom:r.bottom,top:r.top,left:r.left,right:r.right,width:r.width,height:r.height,pos:s.position,tag:e.tagName,text:t,cls:String(e.className||'').slice(0,24),transform:s.transform,parentTransform:ps?ps.transform:'none',parentPos:ps?ps.position:'none'};all.push(x);if(r.bottom>0&&r.top<window.innerHeight)visible.push(x);}});visible.sort(function(a,b){return b.bottom-a.bottom;});all.sort(function(a,b){return b.bottom-a.bottom;});var b=visible[0]||null,m=all[0]||null,vo=[].slice.call(document.querySelectorAll('body *')).filter(function(e){var t=(e.innerText||e.value||e.getAttribute('aria-label')||'').replace(/\\s+/g,' ').trim().toLowerCase(),r=e.getBoundingClientRect(),s=getComputedStyle(e);return t.indexOf('view order')!==-1&&r.width>0&&r.height>0&&s.display!=='none'&&s.visibility!=='hidden'&&Number(s.opacity)>0;}).map(function(e){var r=e.getBoundingClientRect(),s=getComputedStyle(e),p=e.parentElement,ps=p?getComputedStyle(p):null;return {top:r.top,bottom:r.bottom,width:r.width,height:r.height,pos:s.position,tag:e.tagName,text:(e.innerText||'').replace(/\\s+/g,' ').trim().slice(0,28),transform:s.transform,parentPos:ps?ps.position:'none',parentTransform:ps?ps.transform:'none'};}).sort(function(a,b){return a.width*a.height-b.width*b.height;})[0]||null,at=function(y){var e=document.elementFromPoint(Math.round(innerWidth/2),Math.max(0,Math.min(innerHeight-1,y)));return e?e.tagName+':'+(e.innerText||e.getAttribute('aria-label')||'').replace(/\\s+/g,' ').trim().slice(0,14):'none';};return JSON.stringify({inner:window.innerHeight,visual:v?Math.round(v.height):0,visualScale:v?v.scale:0,visualTop:v?Math.round(v.offsetTop):0,doc:document.documentElement?document.documentElement.scrollHeight:0,dpr:window.devicePixelRatio||1,webAppVH:w?Math.round(w.viewportHeight):0,stableVH:w?Math.round(w.viewportStableHeight):0,btnBottom:b?Math.round(b.bottom):0,btnTop:b?Math.round(b.top):0,btnPos:b?b.pos:'none',btnText:b?b.text:'',maxBottom:m?Math.round(m.bottom):0,maxTop:m?Math.round(m.top):0,maxWidth:m?Math.round(m.width):0,maxHeight:m?Math.round(m.height):0,maxPos:m?m.pos:'none',maxText:m?m.text:'',maxTransform:m?m.transform:'',parentTransform:m?m.parentTransform:'',parentPos:m?m.parentPos:'',voTop:vo?Math.round(vo.top):0,voBottom:vo?Math.round(vo.bottom):0,voWidth:vo?Math.round(vo.width):0,voHeight:vo?Math.round(vo.height):0,voPos:vo?vo.pos:'none',voTag:vo?vo.tag:'none',voText:vo?vo.text:'not found',voTransform:vo?vo.transform:'none',voParentPos:vo?vo.parentPos:'none',voParentTransform:vo?vo.parentTransform:'none',btnCount:els.length,visibleCount:visible.length,edge75:at(innerHeight*.75),edge90:at(innerHeight*.9),edge98:at(innerHeight*.98),scrollY:Math.round(window.scrollY||0),safeBottom:w&&w.safeAreaInset?Math.round(w.safeAreaInset.bottom):0,contentBottom:w&&w.contentSafeAreaInset?Math.round(w.contentSafeAreaInset.bottom):0});})()"
        ) { raw ->
            val decoded = runCatching { org.json.JSONTokener(raw).nextValue() as? String }.getOrNull()
            val metrics = runCatching { JSONObject(decoded ?: raw) }.getOrNull()
            val inner = metrics?.optInt("inner", 0) ?: 0
            val visual = metrics?.optInt("visual", 0) ?: 0
            val document = metrics?.optInt("doc", 0) ?: 0
            val visualScale = metrics?.optDouble("visualScale", 1.0) ?: 1.0
            val visualTop = metrics?.optInt("visualTop", 0) ?: 0
            val webAppHeight = metrics?.optInt("webAppVH", 0) ?: 0
            val stableHeight = metrics?.optInt("stableVH", 0) ?: 0
            val buttonBottom = metrics?.optInt("btnBottom", 0) ?: 0
            val buttonTop = metrics?.optInt("btnTop", 0) ?: 0
            val buttonPosition = metrics?.optString("btnPos", "none") ?: "none"
            val buttonText = metrics?.optString("btnText", "") ?: ""
            val maxBottom = metrics?.optInt("maxBottom", 0) ?: 0
            val maxTop = metrics?.optInt("maxTop", 0) ?: 0
            val maxWidth = metrics?.optInt("maxWidth", 0) ?: 0
            val maxHeight = metrics?.optInt("maxHeight", 0) ?: 0
            val maxPosition = metrics?.optString("maxPos", "none") ?: "none"
            val maxText = metrics?.optString("maxText", "") ?: ""
            val maxTransform = metrics?.optString("maxTransform", "none") ?: "none"
            val parentTransform = metrics?.optString("parentTransform", "none") ?: "none"
            val parentPosition = metrics?.optString("parentPos", "none") ?: "none"
            val viewOrderTop = metrics?.optInt("voTop", 0) ?: 0
            val viewOrderBottom = metrics?.optInt("voBottom", 0) ?: 0
            val viewOrderWidth = metrics?.optInt("voWidth", 0) ?: 0
            val viewOrderHeight = metrics?.optInt("voHeight", 0) ?: 0
            val viewOrderPosition = metrics?.optString("voPos", "none") ?: "none"
            val viewOrderTag = metrics?.optString("voTag", "none") ?: "none"
            val viewOrderText = metrics?.optString("voText", "not found") ?: "not found"
            val viewOrderTransform = metrics?.optString("voTransform", "none") ?: "none"
            val viewOrderParentPosition = metrics?.optString("voParentPos", "none") ?: "none"
            val viewOrderParentTransform = metrics?.optString("voParentTransform", "none") ?: "none"
            val edge75 = metrics?.optString("edge75", "none") ?: "none"
            val edge90 = metrics?.optString("edge90", "none") ?: "none"
            val edge98 = metrics?.optString("edge98", "none") ?: "none"
            val buttonCount = metrics?.optInt("btnCount", 0) ?: 0
            val visibleCount = metrics?.optInt("visibleCount", 0) ?: 0
            val scrollY = metrics?.optInt("scrollY", 0) ?: 0
            val safeBottom = metrics?.optInt("safeBottom", 0) ?: 0
            val contentBottom = metrics?.optInt("contentBottom", 0) ?: 0
            viewportDiagnostics = "WV " + nativeWidth + "×" + nativeHeight + " | in " + inner + " | vis " + visual + "@" + visualTop + " s" + visualScale + " | doc " + document + "\\nVIEW ORDER " + viewOrderTop + "-" + viewOrderBottom + " " + viewOrderWidth + "×" + viewOrderHeight + " " + viewOrderTag + " " + viewOrderPosition + " | " + viewOrderText + "\\nedge " + edge75 + " / " + edge90 + " / " + edge98 + " | parent " + viewOrderParentPosition + " " + viewOrderParentTransform + " | transform " + viewOrderTransform
        }
    }
    val miniAppChats by TdLibEngine.chatsState
    var settingsButtonVisible by remember(url) { mutableStateOf(false) }
    var secondaryButton by remember(url) { mutableStateOf(MiniAppSecondaryButton()) }
    var bottomBarColor by remember(url) { mutableStateOf(ThemePanelAlt) }
    var miniAppBackgroundColor by remember(url) { mutableStateOf(AppBackground) }
    var miniAppHeaderColor by remember(url) { mutableStateOf(PanelColor) }
    val context = LocalContext.current
    val miniAppSystemUiView = LocalView.current.rootView
    val originalMiniAppSystemUi = remember(url) { miniAppSystemUiView.systemUiVisibility }
    val biometryPrefs = remember(url) { context.getSharedPreferences("mini_app_biometry_${launch.botUserId}", android.content.Context.MODE_PRIVATE) }
    val hostActivity = context as? Activity
    val miniAppLifecycleOwner = hostActivity as? androidx.lifecycle.LifecycleOwner
    val originalOrientation = remember(url) { hostActivity?.requestedOrientation ?: android.content.pm.ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED }
    val sensorController = remember(url) {
        MiniAppSensorController(context) { eventName, payload ->
            webView?.post { webView?.evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('$eventName', $payload)", null) }
        }
    }
    DisposableEffect(hostActivity, url) {
        val lifecycle = miniAppLifecycleOwner?.lifecycle
        val observer = androidx.lifecycle.LifecycleEventObserver { _, event ->
            when (event) {
                androidx.lifecycle.Lifecycle.Event.ON_RESUME -> {
                    webView?.post {
                        webView?.evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('visibility_changed', {is_visible:true})", null)
                        webView?.evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('activated', {})", null)
                    }
                }
                androidx.lifecycle.Lifecycle.Event.ON_PAUSE -> {
                    webView?.post {
                        webView?.evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('visibility_changed', {is_visible:false})", null)
                        webView?.evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('deactivated', {})", null)
                    }
                }
                else -> Unit
            }
        }
        lifecycle?.addObserver(observer)
        onDispose { lifecycle?.removeObserver(observer) }
    }
    LaunchedEffect(webView, hostActivity) {
        if (miniAppLifecycleOwner?.lifecycle?.currentState?.isAtLeast(androidx.lifecycle.Lifecycle.State.RESUMED) == true) {
            webView?.evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('visibility_changed', {is_visible:true})", null)
            webView?.evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('activated', {})", null)
        }
    }
    LaunchedEffect(miniAppFullscreen, miniAppSystemUiView) {
        val immersiveFlags = android.view.View.SYSTEM_UI_FLAG_FULLSCREEN or
            android.view.View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            android.view.View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or
            android.view.View.SYSTEM_UI_FLAG_LAYOUT_STABLE or
            android.view.View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or
            android.view.View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
        if (miniAppFullscreen) {
            miniAppSystemUiView.systemUiVisibility = immersiveFlags
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                miniAppSystemUiView.windowInsetsController?.let { controller ->
                    controller.systemBarsBehavior = android.view.WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                    controller.hide(android.view.WindowInsets.Type.statusBars() or android.view.WindowInsets.Type.navigationBars())
                }
            }
        } else {
            miniAppSystemUiView.systemUiVisibility = originalMiniAppSystemUi
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                miniAppSystemUiView.windowInsetsController?.show(android.view.WindowInsets.Type.statusBars() or android.view.WindowInsets.Type.navigationBars())
            }
        }
    }
    DisposableEffect(url) {
        onDispose {
            sensorController.stopAll()
            runCatching { hostActivity?.requestedOrientation = originalOrientation }
            runCatching {
                miniAppSystemUiView.systemUiVisibility = originalMiniAppSystemUi
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                    miniAppSystemUiView.windowInsetsController?.show(android.view.WindowInsets.Type.statusBars() or android.view.WindowInsets.Type.navigationBars())
                }
            }
        }
    }
    val sendLocationResult: (Boolean) -> Unit = { granted ->
        val payload = JSONObject().put("available", false)
        if (granted) {
            try {
                val manager = context.getSystemService(android.content.Context.LOCATION_SERVICE) as android.location.LocationManager
                val providers = listOf(android.location.LocationManager.GPS_PROVIDER, android.location.LocationManager.NETWORK_PROVIDER)
                val location = providers.firstNotNullOfOrNull { provider -> runCatching { manager.getLastKnownLocation(provider) }.getOrNull() }
                if (location != null) {
                    payload.put("available", true).put("latitude", location.latitude).put("longitude", location.longitude)
                        .put("altitude", location.altitude).put("course", location.bearing.toDouble())
                        .put("speed", location.speed.toDouble()).put("horizontal_accuracy", location.accuracy.toDouble())
                        .put("timestamp", location.time)
                }
            } catch (_: SecurityException) { }
        }
        webView?.evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('location_requested', $payload)", null)
    }
    val locationPermissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { grants ->
        sendLocationResult(grants[Manifest.permission.ACCESS_FINE_LOCATION] == true || grants[Manifest.permission.ACCESS_COARSE_LOCATION] == true)
    }
    val requestMiniAppLocation = {
        val fine = androidx.core.content.ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
        val coarse = androidx.core.content.ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
        if (fine || coarse) sendLocationResult(true)
        else locationPermissionLauncher.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION))
    }

    BackHandler(enabled = true) {
        if (nativePrompt != null) {
            nativePrompt = null
        } else if (miniAppBackButton.isVisible) {
            webView?.evaluateJavascript(
                "window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('back_button_pressed', {})",
                null
            )
        } else {
            val current = webView
            if (current?.canGoBack() == true) current.goBack()
            else if (requireCloseConfirmation) confirmClose = true else onDismiss()
        }
    }

    miniAppChatRequest?.let { request ->
        val eligibleChats = miniAppChats.filter { if (request.third) it.isChannel else it.isGroup }
        AlertDialog(
            onDismissRequest = {
                miniAppChatRequest = null
                val payload = JSONObject().put("req_id", request.first).put("error", "USER_CANCELLED")
                webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('requested_chat_failed', $payload)", null)
            },
            title = { Text(if (request.third) "Pilih channel" else "Pilih kumpulan", color = ThemeText) },
            text = {
                if (eligibleChats.isEmpty()) {
                    Text(if (request.third) "Tiada channel tersedia." else "Tiada kumpulan tersedia.", color = MutedText)
                } else {
                    LazyColumn(Modifier.heightIn(max = 380.dp)) {
                        items(eligibleChats, key = { it.id }) { chat ->
                            Row(
                                Modifier.fillMaxWidth().clickable {
                                    TdLibEngine.shareMiniAppRequestedChat(launch.botUserId, request.first, request.second, chat.id) { success, error ->
                                        webView?.post {
                                            val payload = JSONObject().put("req_id", request.first)
                                            val event = if (success) "requested_chat_sent" else "requested_chat_failed"
                                            if (!success) payload.put("error", error ?: "REQUEST_FAILED")
                                            webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('$event', $payload)", null)
                                        }
                                    }
                                    miniAppChatRequest = null
                                }.padding(vertical = 11.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(chat.title, color = ThemeText, fontSize = 14.sp)
                            }
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = { TextButton(onClick = {
                miniAppChatRequest = null
                val payload = JSONObject().put("req_id", request.first).put("error", "USER_CANCELLED")
                webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('requested_chat_failed', $payload)", null)
            }) { Text("Batal", color = AccentColor) } },
            containerColor = PanelColor,
            titleContentColor = ThemeText,
            textContentColor = ThemeText
        )
    }
    miniAppPreparedMessage?.let { prepared ->
        val chatTypes = prepared.chatTypes
        val eligibleChats = miniAppChats.filter { chat ->
            (chat.isPrivate && (chatTypes.allowUserChats || chatTypes.allowBotChats)) ||
                (chat.isGroup && chatTypes.allowGroupChats) ||
                (chat.isChannel && chatTypes.allowChannelChats)
        }
        AlertDialog(
            onDismissRequest = {
                miniAppPreparedMessage = null
                val payload = JSONObject().put("error", "USER_DECLINED")
                webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('prepared_message_failed', $payload)", null)
            },
            title = { Text("Kongsi mesej", color = ThemeText) },
            text = {
                Column {
                    Text(prepared.preview.ifBlank { "Mesej yang disediakan oleh bot ini akan dihantar ke chat pilihan anda." }, color = MutedText, fontSize = 13.sp)
                    Spacer(Modifier.height(10.dp))
                    if (eligibleChats.isEmpty()) {
                        Text("Tiada chat yang sesuai untuk perkongsian ini.", color = MutedText)
                    } else {
                        LazyColumn(Modifier.heightIn(max = 340.dp)) {
                            items(eligibleChats, key = { it.id }) { chat ->
                                Row(
                                    Modifier.fillMaxWidth().clickable {
                                        miniAppPreparedMessage = null
                                        TdLibEngine.sendMiniAppPreparedMessage(chat.id, prepared.queryId, prepared.resultId) { success, error ->
                                            webView?.post {
                                                val payload = JSONObject()
                                                val event = if (success) "prepared_message_sent" else "prepared_message_failed"
                                                if (!success) payload.put("error", error ?: "MESSAGE_SEND_FAILED")
                                                webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('$event', $payload)", null)
                                            }
                                        }
                                    }.padding(vertical = 11.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) { Text(chat.title, color = ThemeText, fontSize = 14.sp) }
                            }
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = {
                    miniAppPreparedMessage = null
                    val payload = JSONObject().put("error", "USER_DECLINED")
                    webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('prepared_message_failed', $payload)", null)
                }) { Text("Batal", color = AccentColor) }
            },
            containerColor = PanelColor,
            titleContentColor = ThemeText,
            textContentColor = ThemeText
        )
    }
    telegramShareText?.let { shareContent ->
        AlertDialog(
            onDismissRequest = {
                if (!telegramShareSending) telegramShareText = null
            },
            title = { Text("Kongsi ke chat", color = ThemeText) },
            text = {
                Column {
                    Text("Pilih chat atau kumpulan untuk menghantar pautan ini.", color = MutedText, fontSize = 13.sp)
                    Spacer(Modifier.height(8.dp))
                    LazyColumn(Modifier.heightIn(max = 380.dp)) {
                        items(miniAppChats, key = { it.id }) { chat ->
                            Row(
                                Modifier.fillMaxWidth().clickable(enabled = !telegramShareSending) {
                                    telegramShareSending = true
                                    TdLibEngine.sendTextToChat(chat.id, shareContent) { success, error ->
                                        webView?.post {
                                            telegramShareSending = false
                                            if (success) {
                                                telegramShareText = null
                                                android.widget.Toast.makeText(context, "Berjaya dikongsi ke ${chat.title}", android.widget.Toast.LENGTH_SHORT).show()
                                            } else {
                                                android.widget.Toast.makeText(context, "Gagal berkongsi: ${error ?: "Ralat"}", android.widget.Toast.LENGTH_LONG).show()
                                            }
                                        }
                                    }
                                }.padding(vertical = 11.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(chat.title, color = ThemeText, fontSize = 14.sp, maxLines = 1)
                            }
                            Divider(color = ThemePanelAlt)
                        }
                    }
                    if (telegramShareSending) {
                        Spacer(Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = AccentColor)
                            Text("Menghantar…", color = MutedText, fontSize = 12.sp)
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = { if (!telegramShareSending) telegramShareText = null }) {
                    Text("Batal", color = AccentColor)
                }
            },
            containerColor = PanelColor,
            titleContentColor = ThemeText,
            textContentColor = ThemeText
        )
    }
    if (confirmClose) {
        AlertDialog(
            onDismissRequest = { confirmClose = false },
            title = { Text("Tutup Mini App?") },
            text = { Text("Aplikasi ini meminta pengesahan sebelum ditutup.") },
            confirmButton = {
                TextButton(onClick = { confirmClose = false; onDismiss() }) { Text("Tutup") }
            },
            dismissButton = {
                TextButton(onClick = { confirmClose = false }) { Text("Batal") }
            }
        )
    }


    if (writeAccessPrompt) {
        AlertDialog(
            onDismissRequest = {
                writeAccessPrompt = false
                webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('write_access_requested', {status:'cancelled'})", null)
            },
            title = { Text("Kebenaran mesej bot") },
            text = { Text("Bot ini meminta kebenaran untuk menghantar mesej kepada anda. Benarkan?") },
            confirmButton = {
                TextButton(onClick = {
                    writeAccessPrompt = false
                    TdLibEngine.allowBotWriteAccess(launch.botUserId) { allowed ->
                        webView?.post {
                            val status = if (allowed) "allowed" else "cancelled"
                            webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('write_access_requested', {status:'$status'})", null)
                        }
                    }
                }) { Text("Benarkan") }
            },
            dismissButton = {
                TextButton(onClick = {
                    writeAccessPrompt = false
                    webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('write_access_requested', {status:'cancelled'})", null)
                }) { Text("Tolak") }
            }
        )
    }

    if (biometryAccessPrompt) {
        AlertDialog(
            onDismissRequest = {
                biometryAccessPrompt = false
                webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('biometry_info_received', {available:true,type:'finger',access_requested:false,access_granted:false,token_saved:false})", null)
            },
            title = { Text("Kebenaran biometrik") },
            text = { Text("Mini App ini meminta kebenaran menggunakan cap jari atau biometrik peranti untuk pengesahan. Benarkan?") },
            confirmButton = {
                TextButton(onClick = {
                    biometryAccessPrompt = false
                    biometryPrefs.edit().putBoolean("access_granted", true).apply()
                    webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('biometry_info_received', {available:true,type:'finger',access_requested:true,access_granted:true,token_saved:false})", null)
                }) { Text("Benarkan") }
            },
            dismissButton = {
                TextButton(onClick = {
                    biometryAccessPrompt = false
                    webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('biometry_info_received', {available:true,type:'finger',access_requested:false,access_granted:false,token_saved:false})", null)
                }) { Text("Tolak") }
            }
        )
    }

    if (phoneRequestPrompt) {
        AlertDialog(
            onDismissRequest = {
                phoneRequestPrompt = false
                webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('phone_requested', {status:'cancelled'})", null)
            },
            title = { Text("Kongsi nombor telefon?") },
            text = { Text("Mini App ini meminta nombor telefon akaun Telegram anda. Nombor hanya akan dihantar kepada bot ini selepas anda benarkan.") },
            confirmButton = {
                TextButton(onClick = {
                    phoneRequestPrompt = false
                    TdLibEngine.sendBotMiniAppPhone(launch.botUserId) { sent ->
                        webView?.post {
                            val status = if (sent) "sent" else "cancelled"
                            webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('phone_requested', {status:'$status'})", null)
                        }
                    }
                }) { Text("Kongsi") }
            },
            dismissButton = {
                TextButton(onClick = {
                    phoneRequestPrompt = false
                    webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('phone_requested', {status:'cancelled'})", null)
                }) { Text("Jangan kongsi") }
            }
        )
    }

    nativePrompt?.let { prompt ->
        AlertDialog(
            onDismissRequest = {
                nativePrompt = null
                webView?.evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('popup_closed', {button_id: null})", null)
            },
            title = { Text(prompt.title) },
            text = { Text(prompt.message) },
            confirmButton = {
                TextButton(onClick = {
                    nativePrompt = null
                    val buttonId = prompt.buttons.firstOrNull()?.first
                    val event = JSONObject().put("button_id", buttonId)
                    webView?.evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('popup_closed', $event)", null)
                }) { Text(prompt.buttons.firstOrNull()?.second ?: "OK") }
            },
            dismissButton = {
                if (prompt.buttons.size > 1) TextButton(onClick = {
                    nativePrompt = null
                    val event = JSONObject().put("button_id", prompt.buttons.getOrNull(1)?.first)
                    webView?.evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('popup_closed', $event)", null)
                }) { Text(prompt.buttons.getOrNull(1)?.second ?: "Batal") }
            }
        )
    }

    Dialog(
        onDismissRequest = {
            if (requireCloseConfirmation) confirmClose = true else onDismiss()
        },
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false,
            dismissOnClickOutside = false,
            dismissOnBackPress = false
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = miniAppBackgroundColor
        ) {
            Column(Modifier.fillMaxSize().navigationBarsPadding()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                         .height(86.dp)
                        .background(miniAppHeaderColor)
                        .pointerInput(allowMiniAppSwipe, miniAppExpanded) {
                            if (allowMiniAppSwipe) {
                                var drag = 0f
                                detectVerticalDragGestures(
                                    onVerticalDrag = { change, amount ->
                                        drag += amount
                                        change.consume()
                                    },
                                    onDragEnd = {
                                        if (drag > 55f) miniAppExpanded = false
                                        else if (drag < -55f) miniAppExpanded = true
                                        if (drag > 55f || drag < -55f) {
                                            webView?.evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('viewport_changed', {height:window.innerHeight,is_state_stable:true,is_expanded:${miniAppExpanded}})", null)
                                        }
                                        drag = 0f
                                    },
                                    onDragCancel = { drag = 0f }
                                )
                            }
                        }
                        .padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (miniAppBackButton.isVisible) {
                        IconButton(onClick = {
                            webView?.evaluateJavascript(
                                "window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('back_button_pressed', {})",
                                null
                            )
                        }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Kembali dalam Mini App", tint = ThemeText)
                        }
                    }
                    IconButton(onClick = { if (requireCloseConfirmation) confirmClose = true else onDismiss() }) {
                        Icon(Icons.Default.Close, contentDescription = "Tutup Mini App", tint = ThemeText)
                    }
                    Column(Modifier.weight(1f)) {
                        Text(
                            pageTitle,
                            color = ThemeText,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                        Text(
                            Uri.parse(url).host.orEmpty(),
                            color = MutedText,
                            fontSize = 10.sp,
                            maxLines = 1
                        )
                        Text(
                            viewportDiagnostics,
                            color = MutedText,
                            fontSize = 7.sp,
                            maxLines = 2,
                            lineHeight = 9.sp
                        )
                    }
                    if (loading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp).padding(end = 3.dp),
                            color = AccentColor,
                            strokeWidth = 2.dp
                        )
                    }
                    IconButton(onClick = {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && launch.chatId != 0L) {
                            runCatching {
                                val shortcutIntent = android.content.Intent(context, MainActivity::class.java).apply {
                                    action = "com.ntuser.ntchat.OPEN_MINI_APP_SHORTCUT"
                                    putExtra("mini_app_url", launch.url)
                                    putExtra("mini_app_chat_id", launch.chatId)
                                    putExtra("mini_app_bot_user_id", launch.botUserId)
                                    putExtra("mini_app_button_text", launch.buttonText)
                                    flags = android.content.Intent.FLAG_ACTIVITY_NEW_TASK or android.content.Intent.FLAG_ACTIVITY_CLEAR_TOP
                                }
                                val shortcut = android.content.pm.ShortcutInfo.Builder(
                                    context,
                                    "mini_app_${launch.botUserId}_${launch.chatId}"
                                )
                                    .setShortLabel(pageTitle.take(25).ifBlank { "Mini App" })
                                    .setLongLabel(pageTitle.take(45).ifBlank { "Mini App Telegram" })
                                    .setIcon(android.graphics.drawable.Icon.createWithResource(context, android.R.drawable.ic_menu_view))
                                    .setIntent(shortcutIntent)
                                    .build()
                                val manager = context.getSystemService(android.content.pm.ShortcutManager::class.java)
                                if (manager?.isRequestPinShortcutSupported == true && manager.requestPinShortcut(shortcut, null)) {
                                    android.widget.Toast.makeText(context, "Permintaan pintasan dihantar ke skrin utama.", android.widget.Toast.LENGTH_LONG).show()
                                } else {
                                    android.widget.Toast.makeText(context, "Pelancar tidak menyokong pintasan skrin utama.", android.widget.Toast.LENGTH_LONG).show()
                                }
                            }.onFailure {
                                android.widget.Toast.makeText(context, "Gagal menyediakan pintasan Mini App.", android.widget.Toast.LENGTH_LONG).show()
                            }
                        } else {
                            android.widget.Toast.makeText(context, "Pintasan skrin utama memerlukan Android 8.0 ke atas.", android.widget.Toast.LENGTH_LONG).show()
                        }
                    }) {
                        Icon(Icons.Default.Add, contentDescription = "Tambah Mini App ke skrin utama", tint = ThemeText)
                    }
                    if (settingsButtonVisible) {
                        IconButton(onClick = {
                            webView?.evaluateJavascript(
                                "window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('settings_button_pressed', {})",
                                null
                            )
                        }) {
                            Icon(Icons.Default.Settings, contentDescription = "Tetapan Mini App", tint = ThemeText)
                        }
                    }
                    IconButton(onClick = { webView?.reload() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Muat semula", tint = ThemeText)
                    }
                }
                if (loadError != null) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(Icons.Default.Close, contentDescription = null, tint = MutedText, modifier = Modifier.size(42.dp))
                        Spacer(Modifier.height(12.dp))
                        Text("Mini App tidak dapat dimuatkan", color = ThemeText, fontWeight = FontWeight.SemiBold)
                        Text(loadError.orEmpty(), color = MutedText, fontSize = 12.sp, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 6.dp))
                        Spacer(Modifier.height(16.dp))
                        Button(onClick = {
                            loadError = null
                            loading = true
                            webView?.reload()
                        }) {
                            Icon(Icons.Default.Refresh, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Cuba lagi")
                        }
                    }
                } else Box(Modifier.fillMaxWidth().weight(if (miniAppExpanded) 1f else 0.55f)) {
                    AndroidView(
                    modifier = Modifier.fillMaxSize().onSizeChanged { size ->
                        val density = context.resources.displayMetrics.density
                        val cssHeight = (size.height / density).toInt().coerceAtLeast(1)
                        webView?.let { updateViewportDiagnostics(it) }
                        webView?.post {
                            val viewport = JSONObject()
                                .put("height", cssHeight)
                                .put("is_state_stable", true)
                                .put("is_expanded", miniAppExpanded)
                            webView?.evaluateJavascript(
                                "window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('viewport_changed', $viewport)",
                                null
                            )
                        }
                    },
                    factory = { context ->
                        android.webkit.WebView(context).apply {
                            isVerticalScrollBarEnabled = true
                            overScrollMode = android.view.View.OVER_SCROLL_IF_CONTENT_SCROLLS
                            settings.setSupportZoom(false)
                            webView = this
                            settings.javaScriptEnabled = true
                            settings.domStorageEnabled = true
                            settings.useWideViewPort = true
                            settings.loadWithOverviewMode = false
                            settings.textZoom = 100
                            settings.loadsImagesAutomatically = true
                            settings.allowFileAccess = false
                            settings.allowContentAccess = false
                            settings.javaScriptCanOpenWindowsAutomatically = false
                            settings.setSupportMultipleWindows(false)
                            settings.mixedContentMode = android.webkit.WebSettings.MIXED_CONTENT_NEVER_ALLOW
                            addJavascriptInterface(
                                BotMiniAppJsBridge(
                                    onClose = { post { if (requireCloseConfirmation) confirmClose = true else onDismiss() } },
                                    onReady = { post { loading = false } },
                                    onRequestTheme = {
                                        post {
                                            val themeParams = JSONObject()
                                                .put("bg_color", miniAppColorHex(AppBackground))
                                                .put("text_color", miniAppColorHex(ThemeText))
                                                .put("hint_color", miniAppColorHex(MutedText))
                                                .put("button_color", miniAppColorHex(AccentColor))
                                                .put("button_text_color", "#FFFFFF")
                                            val eventParams = JSONObject().put("theme_params", themeParams)
                                            evaluateJavascript(
                                                "window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('theme_changed', $eventParams)",
                                                null
                                            )
                                        }
                                    },
                                    onRequestViewport = {
                                        post {
                                            val viewport = JSONObject()
                                                .put("height", (height / resources.displayMetrics.density).toInt().coerceAtLeast(1))
                                                .put("is_state_stable", true)
                                                .put("is_expanded", true)
                                            evaluateJavascript(
                                                "window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('viewport_changed', $viewport)",
                                                null
                                            )
                                        }
                                    },
                                    onSetupMainButton = { raw ->
                                        post {
                                            try {
                                                val json = JSONObject(raw)
                                                mainButton = MiniAppMainButton(
                                                    text = json.optString("text", ""),
                                                    color = json.optString("color", "#25A8E0"),
                                                    textColor = json.optString("text_color", "#FFFFFF"),
                                                    isVisible = json.optBoolean("is_visible", false),
                                                    isActive = json.optBoolean("is_active", true),
                                                    isProgress = json.optBoolean("is_progress_visible", false)
                                                )
                                            } catch (_: Exception) { }
                                        }
                                    },
                                    onSetupBackButton = { raw ->
                                        post {
                                            try {
                                                miniAppBackButton = MiniAppBackButton(
                                                    isVisible = JSONObject(raw).optBoolean("is_visible", false)
                                                )
                                            } catch (_: Exception) { }
                                        }
                                    },
                                    onSendData = { data ->
                                        post {
                                            TdLibEngine.sendBotMiniAppData(launch.botUserId, launch.buttonText, data)
                                        }
                                    },
                                    onClosingBehavior = { required -> post { requireCloseConfirmation = required } },
                                    onPrompt = { type, raw ->
                                        post {
                                            try {
                                                val json = JSONObject(raw)
                                                val buttonsJson = json.optJSONArray("buttons")
                                                val buttons = mutableListOf<Pair<String, String>>()
                                                if (buttonsJson != null) for (index in 0 until buttonsJson.length()) {
                                                    val item = buttonsJson.optJSONObject(index) ?: continue
                                                    buttons += item.optString("id") to item.optString("type", "default").let { item.optString("text", it) }
                                                }
                                                if (buttons.isEmpty()) buttons += "ok" to "OK"
                                                if (type == "confirm" && buttons.size == 1) buttons += "cancel" to "Batal"
                                                nativePrompt = MiniAppPrompt(
                                                    json.optString("title", "NT-CHAT"),
                                                    json.optString("message", ""),
                                                    buttons,
                                                    type == "alert"
                                                )
                                            } catch (_: Exception) { }
                                        }
                                    },
                                    onHaptic = { raw ->
                                        post {
                                            try {
                                                val json = JSONObject(raw)
                                                val vibrator = context.getSystemService(android.content.Context.VIBRATOR_SERVICE) as? android.os.Vibrator
                                                if (Build.VERSION.SDK_INT >= 26) {
                                                    val effect = when (json.optString("type")) {
                                                        "impact" -> android.os.VibrationEffect.createOneShot(35, android.os.VibrationEffect.DEFAULT_AMPLITUDE)
                                                        "notification" -> android.os.VibrationEffect.createOneShot(55, android.os.VibrationEffect.DEFAULT_AMPLITUDE)
                                                        else -> android.os.VibrationEffect.createOneShot(18, 70)
                                                    }
                                                    vibrator?.vibrate(effect)
                                                } else @Suppress("DEPRECATION") vibrator?.vibrate(35)
                                            } catch (_: Exception) { }
                                        }
                                    },
                                    onClipboardWrite = { value ->
                                        post {
                                            val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as? android.content.ClipboardManager
                                            clipboard?.setPrimaryClip(android.content.ClipData.newPlainText("Mini App", value))
                                        }
                                    },
                                    onClipboardRead = {
                                        post {
                                            val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as? android.content.ClipboardManager
                                            val value = clipboard?.primaryClip?.getItemAt(0)?.coerceToText(context)?.toString().orEmpty()
                                            val payload = JSONObject.quote(value)
                                            evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('clipboard_text_received', {data: $payload})", null)
                                        }
                                    },
                                    onScanQr = {
                                        post {
                                            try {
                                                val scanner = com.google.mlkit.vision.codescanner.GmsBarcodeScanning.getClient(context)
                                                scanner.startScan()
                                                    .addOnSuccessListener { barcode ->
                                                        val value = barcode.rawValue
                                                        if (!value.isNullOrBlank()) {
                                                            val payload = JSONObject().put("data", value)
                                                            evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('qr_text_received', $payload)", null)
                                                        } else evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('scan_qr_popup_closed', {})", null)
                                                    }
                                                    .addOnCanceledListener {
                                                        evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('scan_qr_popup_closed', {})", null)
                                                    }
                                                    .addOnFailureListener {
                                                        evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('scan_qr_popup_closed', {})", null)
                                                    }
                                            } catch (_: Exception) {
                                                evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('scan_qr_popup_closed', {})", null)
                                            }
                                        }
                                    },
                                    onCloseQr = { post { } },
                                    onOpenLink = { target ->
                                        post {
                                            try {
                                                val parsed = Uri.parse(target)
                                                if (parsed.scheme == "https" || parsed.scheme == "http") {
                                                    context.startActivity(android.content.Intent(android.content.Intent.ACTION_VIEW, parsed))
                                                }
                                            } catch (_: Exception) { }
                                        }
                                    },
                                    onOpenTelegramLink = { path ->
                                        post {
                                            try {
                                                val raw = path.trim()
                                                val parsed = Uri.parse(
                                                    when {
                                                        raw.startsWith("//") -> "https:$raw"
                                                        raw.startsWith("/") -> "https://t.me$raw"
                                                        raw.matches(Regex("^[A-Za-z][A-Za-z0-9+.-]*:.*")) -> raw
                                                        else -> "https://$raw"
                                                    }
                                                )
                                                val host = parsed.host.orEmpty().lowercase(Locale.ROOT)
                                                if (host == "t.me" || host == "telegram.me" || host == "www.t.me" || host == "www.telegram.me") {
                                                    val shareContent = if (parsed.pathSegments.firstOrNull() == "share" && parsed.pathSegments.getOrNull(1) == "url") {
                                                        listOf(parsed.getQueryParameter("url"), parsed.getQueryParameter("text"))
                                                            .filterNot { it.isNullOrBlank() }
                                                            .joinToString("\n")
                                                    } else {
                                                        parsed.toString()
                                                    }
                                                    if (shareContent.isNotBlank()) telegramShareText = shareContent
                                                }
                                            } catch (_: Exception) { }
                                        }
                                    },
                                    onSwitchInlineQuery = { query ->
                                        post { TdLibEngine.prepareBotInlineQuery(query) }
                                    },
                                    onRequestWriteAccess = {
                                        TdLibEngine.checkBotWriteAccess(launch.botUserId) { allowed ->
                                            webView?.post {
                                                if (allowed) {
                                                    webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('write_access_requested', {status:'allowed'})", null)
                                                } else {
                                                    writeAccessPrompt = true
                                                }
                                            }
                                        }
                                    }
,                                    onRequestPhone = {
                                        webView?.post { phoneRequestPrompt = true }
                                    },
                                    onSetupSettingsButton = { visible ->
                                        webView?.post { settingsButtonVisible = visible }
                                    },
                                    onSetupSecondaryButton = { raw ->
                                        webView?.post {
                                            try {
                                                val json = JSONObject(raw)
                                                secondaryButton = MiniAppSecondaryButton(
                                                    text = json.optString("text", ""),
                                                    color = json.optString("color", "#202B3B"),
                                                    textColor = json.optString("text_color", "#FFFFFF"),
                                                    isVisible = json.optBoolean("is_visible", false),
                                                    isActive = json.optBoolean("is_active", true),
                                                    isProgress = json.optBoolean("is_progress_visible", false),
                                                    position = json.optString("position", "left").lowercase(Locale.ROOT)
                                                )
                                            } catch (_: Exception) { }
                                        }
                                    }
                                    ,
                                    onSetBottomBarColor = { rawColor ->
                                        webView?.post {
                                            bottomBarColor = runCatching { Color(android.graphics.Color.parseColor(rawColor)) }.getOrDefault(ThemePanelAlt)
                                        }
                                    },
                                    onSetBackgroundColor = { rawColor ->
                                        webView?.post { miniAppBackgroundColor = runCatching { Color(android.graphics.Color.parseColor(rawColor)) }.getOrDefault(AppBackground) }
                                    },
                                    onSetHeaderColor = { rawColor, colorKey ->
                                        webView?.post {
                                            miniAppHeaderColor = when (colorKey) {
                                                "bg_color" -> AppBackground
                                                "secondary_bg_color" -> PanelColor
                                                else -> runCatching { Color(android.graphics.Color.parseColor(rawColor)) }.getOrDefault(PanelColor)
                                            }
                                        }
                                    },
                                    onCheckLocation = {
                                        webView?.post {
                                            val fine = androidx.core.content.ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
                                            val coarse = androidx.core.content.ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
                                            val payload = JSONObject().put("available", fine || coarse).put("access_requested", false).put("denied", !fine && !coarse)
                                            evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('location_checked', $payload)", null)
                                        }
                                    },
                                    onRequestLocation = { webView?.post { requestMiniAppLocation() } },
                                    onOpenLocationSettings = {
                                        webView?.post {
                                            runCatching {
                                                context.startActivity(Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                                                    data = Uri.parse("package:${context.packageName}")
                                                })
                                            }
                                        }
                                    },
                                    onStartSensor = { kind, raw -> webView?.post { sensorController.start(kind, raw) } },
                                    onStopSensor = { kind -> webView?.post { sensorController.stop(kind) } },
                                    onLockOrientation = { webView?.post { hostActivity?.requestedOrientation = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_LOCKED } },
                                    onUnlockOrientation = { webView?.post { hostActivity?.requestedOrientation = originalOrientation } },
                                    onBiometry = { eventType, raw ->
                                        webView?.post {
                                            val available = Build.VERSION.SDK_INT >= 28 &&
                                                context.packageManager.hasSystemFeature(PackageManager.FEATURE_FINGERPRINT) &&
                                                hostActivity != null
                                            val granted = biometryPrefs.getBoolean("access_granted", false)
                                            val deviceId = runCatching {
                                                val id = android.provider.Settings.Secure.getString(context.contentResolver, android.provider.Settings.Secure.ANDROID_ID).orEmpty()
                                                java.security.MessageDigest.getInstance("SHA-256").digest(id.toByteArray())
                                                    .joinToString("") { "%02x".format(it) }.take(32)
                                            }.getOrDefault("")
                                            val alias = "ntchat_miniapp_bio_${launch.botUserId}"
                                            val keyStore = java.security.KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
                                            fun makeCipher(mode: Int, iv: ByteArray? = null): javax.crypto.Cipher {
                                                if (!keyStore.containsAlias(alias)) {
                                                    val generator = javax.crypto.KeyGenerator.getInstance("AES", "AndroidKeyStore")
                                                    val spec = android.security.keystore.KeyGenParameterSpec.Builder(
                                                        alias,
                                                        android.security.keystore.KeyProperties.PURPOSE_ENCRYPT or android.security.keystore.KeyProperties.PURPOSE_DECRYPT
                                                    ).setBlockModes(android.security.keystore.KeyProperties.BLOCK_MODE_GCM)
                                                        .setEncryptionPaddings(android.security.keystore.KeyProperties.ENCRYPTION_PADDING_NONE)
                                                        .setUserAuthenticationRequired(true)
                                                        .setUserAuthenticationValidityDurationSeconds(-1)
                                                        .setRandomizedEncryptionRequired(true)
                                                        .build()
                                                    generator.init(spec)
                                                    generator.generateKey()
                                                }
                                                val secret = keyStore.getKey(alias, null) as java.security.Key
                                                return javax.crypto.Cipher.getInstance("AES/GCM/NoPadding").apply {
                                                    if (mode == javax.crypto.Cipher.ENCRYPT_MODE) init(mode, secret)
                                                    else init(mode, secret, javax.crypto.spec.GCMParameterSpec(128, requireNotNull(iv)))
                                                }
                                            }
                                            fun emit(event: String, payload: JSONObject) {
                                                evaluateJavascript("window.Telegram.WebView.receiveEvent('$event', $payload)", null)
                                            }
                                            fun showPrompt(cipher: javax.crypto.Cipher?, onSuccess: (javax.crypto.Cipher?) -> Unit, onError: (String) -> Unit) {
                                                val activity = hostActivity ?: run { onError("BIOMETRY_UNAVAILABLE"); return }
                                                try {
                                                    val prompt = android.hardware.biometrics.BiometricPrompt.Builder(activity)
                                                        .setTitle("Pengesahan NT-CHAT")
                                                        .setSubtitle("Sahkan identiti untuk meneruskan")
                                                        .setNegativeButton("Batal", activity.mainExecutor) { _, _ -> onError("USER_CANCELLED") }
                                                        .build()
                                                    val callback = object : android.hardware.biometrics.BiometricPrompt.AuthenticationCallback() {
                                                        override fun onAuthenticationSucceeded(result: android.hardware.biometrics.BiometricPrompt.AuthenticationResult) {
                                                            onSuccess(result.cryptoObject?.cipher)
                                                        }
                                                        override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                                                            onError(if (errorCode == 5 || errorCode == 10) "USER_CANCELLED" else "AUTH_FAILED")
                                                        }
                                                        override fun onAuthenticationFailed() { }
                                                    }
                                                    if (cipher != null) prompt.authenticate(
                                                        android.hardware.biometrics.BiometricPrompt.CryptoObject(cipher),
                                                        android.os.CancellationSignal(), activity.mainExecutor, callback
                                                    ) else prompt.authenticate(android.os.CancellationSignal(), activity.mainExecutor, callback)
                                                } catch (_: Exception) { onError("BIOMETRY_UNAVAILABLE") }
                                            }
                                            when (eventType) {
                                                "web_app_biometry_get_info" -> {
                                                    val saved = biometryPrefs.contains("token_iv") && biometryPrefs.contains("token_data")
                                                    emit("biometry_info_received", JSONObject().put("available", available)
                                                        .put("type", if (available) "finger" else "")
                                                        .put("access_requested", granted).put("access_granted", granted)
                                                        .put("token_saved", saved).put("device_id", deviceId))
                                                }
                                                "web_app_biometry_request_access" -> {
                                                    if (!available) {
                                                        emit("biometry_info_received", JSONObject().put("available", false).put("type", "")
                                                            .put("access_requested", false).put("access_granted", false).put("token_saved", false))
                                                    } else if (granted) {
                                                        emit("biometry_info_received", JSONObject().put("available", true).put("type", "finger")
                                                            .put("access_requested", true).put("access_granted", true)
                                                            .put("token_saved", biometryPrefs.contains("token_data")).put("device_id", deviceId))
                                                    } else biometryAccessPrompt = true
                                                }
                                                "web_app_biometry_update_token" -> {
                                                    val token = runCatching { JSONObject(raw).optString("token") }.getOrDefault("")
                                                    if (!available || !granted) {
                                                        emit("biometry_token_updated", JSONObject().put("status", "failed").put("error", "BIOMETRY_ACCESS_DENIED"))
                                                    } else if (token.isEmpty()) {
                                                        runCatching { keyStore.deleteEntry(alias) }
                                                        biometryPrefs.edit().remove("token_iv").remove("token_data").apply()
                                                        emit("biometry_token_updated", JSONObject().put("status", "removed"))
                                                    } else {
                                                        try {
                                                            val cipher = makeCipher(javax.crypto.Cipher.ENCRYPT_MODE)
                                                            showPrompt(cipher, { authenticatedCipher ->
                                                                runCatching {
                                                                    val encrypted = requireNotNull(authenticatedCipher).doFinal(token.toByteArray(Charsets.UTF_8))
                                                                    biometryPrefs.edit()
                                                                        .putString("token_iv", android.util.Base64.encodeToString(authenticatedCipher.iv, android.util.Base64.NO_WRAP))
                                                                        .putString("token_data", android.util.Base64.encodeToString(encrypted, android.util.Base64.NO_WRAP))
                                                                        .apply()
                                                                    webView?.post { webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('biometry_token_updated', {status:'updated'})", null) }
                                                                }.onFailure {
                                                                    webView?.post { webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('biometry_token_updated', {status:'failed',error:'TOKEN_ENCRYPTION_FAILED'})", null) }
                                                                }
                                                            }, { error ->
                                                                webView?.post { webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('biometry_token_updated', {status:'failed',error:'$error'})", null) }
                                                            })
                                                        } catch (_: Exception) {
                                                            emit("biometry_token_updated", JSONObject().put("status", "failed").put("error", "SECURE_STORAGE_UNAVAILABLE"))
                                                        }
                                                    }
                                                }
                                                "web_app_biometry_request_auth" -> {
                                                    if (!available || !granted) {
                                                        emit("biometry_auth_requested", JSONObject().put("status", "failed").put("token", ""))
                                                    } else {
                                                        val savedIv = biometryPrefs.getString("token_iv", null)
                                                        val savedData = biometryPrefs.getString("token_data", null)
                                                        if (savedIv != null && savedData != null) {
                                                            try {
                                                                val iv = android.util.Base64.decode(savedIv, android.util.Base64.NO_WRAP)
                                                                val cipher = makeCipher(javax.crypto.Cipher.DECRYPT_MODE, iv)
                                                                showPrompt(cipher, { authenticatedCipher ->
                                                                    runCatching {
                                                                        val token = requireNotNull(authenticatedCipher).doFinal(android.util.Base64.decode(savedData, android.util.Base64.NO_WRAP)).toString(Charsets.UTF_8)
                                                                        val payload = JSONObject().put("status", "authorized").put("token", token)
                                                                        webView?.post { webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('biometry_auth_requested', $payload)", null) }
                                                                    }.onFailure {
                                                                        webView?.post { webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('biometry_auth_requested', {status:'failed',token:''})", null) }
                                                                    }
                                                                }, { error ->
                                                                    val status = if (error == "USER_CANCELLED") "cancelled" else "failed"
                                                                    webView?.post { webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('biometry_auth_requested', {status:'$status',token:''})", null) }
                                                                })
                                                            } catch (_: Exception) {
                                                                emit("biometry_auth_requested", JSONObject().put("status", "failed").put("token", ""))
                                                            }
                                                        } else {
                                                            showPrompt(null, {
                                                                webView?.post { webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('biometry_auth_requested', {status:'authorized',token:''})", null) }
                                                            }, { error ->
                                                                val status = if (error == "USER_CANCELLED") "cancelled" else "failed"
                                                                webView?.post { webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('biometry_auth_requested', {status:'$status',token:''})", null) }
                                                            })
                                                        }
                                                    }
                                                }
                                                "web_app_biometry_open_settings" -> runCatching {
                                                    context.startActivity(Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                                                        data = Uri.parse("package:${context.packageName}")
                                                    })
                                                }
                                            }
                                        }
                                    },
                                    onDeviceStorage = { eventType, raw ->
                                    webView?.post {
                                        runCatching {
                                            val json = JSONObject(raw)
                                            val reqId = json.optString("req_id")
                                            val key = json.optString("key")
                                            val response = JSONObject().put("req_id", reqId)
                                            val secure = eventType.startsWith("web_app_secure_storage_")
                                            val prefs = context.getSharedPreferences(
                                                if (secure) "mini_app_secure_storage_${launch.botUserId}" else "mini_app_device_storage_${launch.botUserId}",
                                                android.content.Context.MODE_PRIVATE
                                            )
                                            if (!secure) {
                                                val eventName = when (eventType) {
                                                    "web_app_device_storage_save_key" -> {
                                                        val value = json.opt("value")
                                                        if (value == null || value == JSONObject.NULL) prefs.edit().remove(key).apply()
                                                        else {
                                                            val valueString = value.toString()
                                                            val used = prefs.all.entries.filter { it.key != key }.sumOf { it.key.toByteArray().size + (it.value?.toString()?.toByteArray()?.size ?: 0) }
                                                            if (used + key.toByteArray().size + valueString.toByteArray().size > 5 * 1024 * 1024) response.put("error", "QUOTA_EXCEEDED")
                                                            else prefs.edit().putString(key, valueString).apply()
                                                        }
                                                        if (response.has("error")) "device_storage_failed" else "device_storage_key_saved"
                                                    }
                                                    "web_app_device_storage_get_key" -> {
                                                        response.put("value", prefs.getString(key, null) ?: JSONObject.NULL)
                                                        "device_storage_key_received"
                                                    }
                                                    else -> {
                                                        prefs.edit().clear().apply()
                                                        "device_storage_cleared"
                                                    }
                                                }
                                                evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('$eventName', $response)", null)
                                            } else {
                                                val hash = java.security.MessageDigest.getInstance("SHA-256").digest(key.toByteArray())
                                                    .joinToString("") { "%02x".format(it) }
                                                val ivName = "iv:$hash"
                                                val dataName = "data:$hash"
                                                val store = java.security.KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
                                                val alias = "ntchat_secure_storage_${launch.botUserId}"
                                                fun secureCipher(mode: Int, iv: ByteArray? = null): javax.crypto.Cipher {
                                                    if (!store.containsAlias(alias)) {
                                                        val generator = javax.crypto.KeyGenerator.getInstance("AES", "AndroidKeyStore")
                                                        generator.init(android.security.keystore.KeyGenParameterSpec.Builder(
                                                            alias,
                                                            android.security.keystore.KeyProperties.PURPOSE_ENCRYPT or android.security.keystore.KeyProperties.PURPOSE_DECRYPT
                                                        ).setBlockModes(android.security.keystore.KeyProperties.BLOCK_MODE_GCM)
                                                            .setEncryptionPaddings(android.security.keystore.KeyProperties.ENCRYPTION_PADDING_NONE)
                                                            .setRandomizedEncryptionRequired(true).build())
                                                        generator.generateKey()
                                                    }
                                                    val secret = store.getKey(alias, null) as java.security.Key
                                                    return javax.crypto.Cipher.getInstance("AES/GCM/NoPadding").apply {
                                                        if (mode == javax.crypto.Cipher.ENCRYPT_MODE) init(mode, secret)
                                                        else init(mode, secret, javax.crypto.spec.GCMParameterSpec(128, requireNotNull(iv)))
                                                    }
                                                }
                                                val eventName = when (eventType) {
                                                    "web_app_secure_storage_save_key" -> {
                                                        if (key.isBlank() || key.length > 128) response.put("error", "INVALID_KEY")
                                                        else {
                                                            val value = json.opt("value")
                                                            if (value == null || value == JSONObject.NULL) prefs.edit().remove(ivName).remove(dataName).apply()
                                                            else {
                                                                val valueString = value.toString()
                                                                val count = prefs.all.keys.count { it.startsWith("data:") && it != dataName }
                                                                if (valueString.length > 4096) response.put("error", "VALUE_TOO_LARGE")
                                                                else if (!prefs.contains(dataName) && count >= 10) response.put("error", "QUOTA_EXCEEDED")
                                                                else {
                                                                    val cipher = secureCipher(javax.crypto.Cipher.ENCRYPT_MODE)
                                                                    val encrypted = cipher.doFinal(valueString.toByteArray(Charsets.UTF_8))
                                                                    prefs.edit()
                                                                        .putString(ivName, android.util.Base64.encodeToString(cipher.iv, android.util.Base64.NO_WRAP))
                                                                        .putString(dataName, android.util.Base64.encodeToString(encrypted, android.util.Base64.NO_WRAP))
                                                                        .apply()
                                                                }
                                                            }
                                                        }
                                                        if (response.has("error")) "secure_storage_failed" else "secure_storage_key_saved"
                                                    }
                                                    "web_app_secure_storage_get_key" -> {
                                                        val iv = prefs.getString(ivName, null)
                                                        val data = prefs.getString(dataName, null)
                                                        if (iv != null && data != null) {
                                                            val cipher = secureCipher(javax.crypto.Cipher.DECRYPT_MODE, android.util.Base64.decode(iv, android.util.Base64.NO_WRAP))
                                                            response.put("value", cipher.doFinal(android.util.Base64.decode(data, android.util.Base64.NO_WRAP)).toString(Charsets.UTF_8))
                                                        } else response.put("value", JSONObject.NULL).put("can_restore", false)
                                                        "secure_storage_key_received"
                                                    }
                                                    "web_app_secure_storage_clear" -> {
                                                        prefs.edit().clear().apply()
                                                        runCatching { store.deleteEntry(alias) }
                                                        "secure_storage_cleared"
                                                    }
                                                    "web_app_secure_storage_restore_key" -> {
                                                        // Android Keystore keys are device-bound and cannot be restored
                                                        // from an iCloud-style backup. Report the platform limitation.
                                                        response.put("error", "UNSUPPORTED")
                                                        "secure_storage_failed"
                                                    }
                                                    else -> {
                                                        response.put("error", "UNSUPPORTED")
                                                        "secure_storage_failed"
                                                    }
                                                }
                                                evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('$eventName', $response)", null)
                                            }
                                        }.onFailure {
                                            val failed = JSONObject().put("req_id", runCatching { JSONObject(raw).optString("req_id") }.getOrDefault("")).put("error", "STORAGE_OPERATION_FAILED")
                                            val eventName = if (eventType.startsWith("web_app_secure_storage_")) "secure_storage_failed" else "device_storage_failed"
                                            evaluateJavascript("window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('$eventName', $failed)", null)
                                        }
                                    }
                                },
                                    onRequestChat = { raw ->
                                        post {
                                            val preparedId = runCatching { JSONObject(raw).optString("req_id") }.getOrDefault("")
                                            if (preparedId.isBlank()) {
                                                val payload = JSONObject().put("req_id", preparedId).put("error", "INVALID_REQUEST_ID")
                                                evaluateJavascript("window.Telegram.WebView.receiveEvent('requested_chat_failed', $payload)", null)
                                            } else {
                                                TdLibEngine.getPreparedMiniAppChatButton(launch.botUserId, preparedId) { buttonId, requiresChannel, error ->
                                                    post {
                                                        if (buttonId != null && requiresChannel != null) {
                                                            miniAppChatRequest = Triple(preparedId, buttonId, requiresChannel)
                                                        } else {
                                                            val payload = JSONObject().put("req_id", preparedId).put("error", error ?: "REQUEST_FAILED")
                                                            evaluateJavascript("window.Telegram.WebView.receiveEvent('requested_chat_failed', $payload)", null)
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    },
                                    onHideKeyboard = {
                                        val inputMethodManager = context.getSystemService(android.content.Context.INPUT_METHOD_SERVICE) as? android.view.inputmethod.InputMethodManager
                                        webView?.let { view ->
                                            inputMethodManager?.hideSoftInputFromWindow(view.windowToken, 0)
                                            view.clearFocus()
                                        }
                                    },
                                    onSetupSwipeBehavior = { allow -> post { allowMiniAppSwipe = allow } },
                                    onRequestSafeArea = { contentArea ->
                                        val view = miniAppSystemUiView
                                        val density = context.resources.displayMetrics.density.coerceAtLeast(1f)
                                        val insets = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                                            view.rootWindowInsets?.getInsets(
                                                android.view.WindowInsets.Type.systemBars() or
                                                    android.view.WindowInsets.Type.displayCutout()
                                            )
                                        } else null
                                        val legacy = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) view.rootWindowInsets else null
                                        val left = (insets?.left ?: legacy?.systemWindowInsetLeft ?: 0) / density
                                        val top = (insets?.top ?: legacy?.systemWindowInsetTop ?: 0) / density
                                        val right = (insets?.right ?: legacy?.systemWindowInsetRight ?: 0) / density
                                        val bottom = (insets?.bottom ?: legacy?.systemWindowInsetBottom ?: 0) / density
                                        val payload = JSONObject()
                                            .put("left", left.toInt())
                                            .put("top", top.toInt())
                                            .put("right", right.toInt())
                                            .put("bottom", bottom.toInt())
                                        val event = if (contentArea) "content_safe_area_changed" else "safe_area_changed"
                                        webView?.post { webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('$event', $payload)", null) }
                                    },
                                    onFullscreen = { enabled, blur ->
                                        if (enabled && miniAppFullscreen) {
                                            val payload = JSONObject().put("error", "ALREADY_FULLSCREEN")
                                            webView?.post { webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('fullscreen_failed', $payload)", null) }
                                        } else {
                                            miniAppFullscreen = enabled
                                            val payload = JSONObject()
                                                .put("is_fullscreen", enabled)
                                                .put("blur_enabled", false)
                                            webView?.post { webView?.evaluateJavascript("window.Telegram.WebView.receiveEvent('fullscreen_changed', $payload)", null) }
                                        }
                                    },
                                    onSendPreparedMessage = { raw ->
                                        post {
                                            val preparedId = runCatching { JSONObject(raw).optString("id") }.getOrDefault("")
                                            if (preparedId.isBlank()) {
                                                val payload = JSONObject().put("error", "INVALID_MESSAGE_ID")
                                                evaluateJavascript("window.Telegram.WebView.receiveEvent('prepared_message_failed', $payload)", null)
                                            } else {
                                                TdLibEngine.getPreparedMiniAppMessage(launch.botUserId, preparedId) { queryId, resultId, preview, chatTypes, error ->
                                                    post {
                                                        if (queryId != null && resultId != null && chatTypes != null) {
                                                            miniAppPreparedMessage = MiniAppPreparedMessage(queryId, resultId, preview.orEmpty(), chatTypes)
                                                        } else {
                                                            val payload = JSONObject().put("error", error ?: "MESSAGE_RETRIEVAL_FAILED")
                                                            evaluateJavascript("window.Telegram.WebView.receiveEvent('prepared_message_failed', $payload)", null)
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                ),
                                "TelegramWebviewProxy"
                            )
                            webViewClient = object : android.webkit.WebViewClient() {
                                override fun shouldOverrideUrlLoading(
                                    view: android.webkit.WebView,
                                    request: android.webkit.WebResourceRequest
                                ): Boolean {
                                    val target = request.url
                                    val originalHost = Uri.parse(url).host
                                    return target.scheme != "https" || !target.host.equals(originalHost, ignoreCase = true)
                                }

                                override fun onPageStarted(
                                    view: android.webkit.WebView,
                                    pageUrl: String?,
                                    favicon: android.graphics.Bitmap?
                                ) {
                                    loading = true
                                    loadError = null
                                }

                                override fun onPageFinished(view: android.webkit.WebView, pageUrl: String?) {
                                    loading = false
                                    pageTitle = view.title?.takeIf { it.isNotBlank() } ?: "Mini App"
                                    updateViewportDiagnostics(view)
                                    view.evaluateJavascript("(function(){var m=document.querySelector('meta[name=\\\"viewport\\\"]');if(!m){m=document.createElement('meta');m.name='viewport';document.head.appendChild(m);}m.content='width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no';var send=function(){var h=window.visualViewport?window.visualViewport.height:window.innerHeight;window.Telegram&&window.Telegram.WebView&&window.Telegram.WebView.receiveEvent('viewport_changed',{height:Math.round(h),is_state_stable:true,is_expanded:${miniAppExpanded}});};window.addEventListener('resize',send);if(window.visualViewport)window.visualViewport.addEventListener('resize',send);window.dispatchEvent(new Event('resize'));requestAnimationFrame(send);setTimeout(send,250);})();", null)
                                    val viewportHeight = (view.height / view.resources.displayMetrics.density).toInt().coerceAtLeast(1)
                                    val viewport = JSONObject()
                                        .put("height", viewportHeight)
                                        .put("is_state_stable", true)
                                        .put("is_expanded", miniAppExpanded)
                                    view.evaluateJavascript(
                                        "window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('viewport_changed', $viewport)",
                                        null
                                    )
                                }

                                override fun onReceivedError(
                                    view: android.webkit.WebView,
                                    request: android.webkit.WebResourceRequest,
                                    error: android.webkit.WebResourceError
                                ) {
                                    if (request.isForMainFrame) {
                                        loading = false
                                        loadError = error.description?.toString()?.takeIf { it.isNotBlank() }
                                            ?: "Semak sambungan internet dan cuba lagi."
                                    }
                                }
                            }
                            webChromeClient = object : android.webkit.WebChromeClient() {
                                override fun onReceivedTitle(view: android.webkit.WebView, title: String?) {
                                    pageTitle = title?.takeIf { it.isNotBlank() } ?: "Mini App"
                                }
                            }
                            setDownloadListener { downloadUrl, userAgent, contentDisposition, mimeType, _ ->
                                runCatching {
                                    val downloadUri = Uri.parse(downloadUrl)
                                    val miniAppHost = Uri.parse(url).host
                                    require(downloadUri.scheme == "https" && !downloadUri.host.isNullOrBlank()) {
                                        "Muat turun hanya dibenarkan melalui HTTPS."
                                    }
                                    require(downloadUri.host.equals(miniAppHost, ignoreCase = true)) {
                                        "Muat turun daripada domain luar Mini App tidak dibenarkan."
                                    }
                                    val guessedName = android.webkit.URLUtil.guessFileName(downloadUrl, contentDisposition, mimeType)
                                    val fileName = guessedName
                                        .replace(Regex("[\\\\/\\\\\\\\\\\\p{Cc}]"), "_")
                                        .trim()
                                        .take(180)
                                        .ifBlank { "mini_app_download" }
                                    val request = android.app.DownloadManager.Request(downloadUri)
                                        .setTitle(fileName)
                                        .setDescription("Muat turun daripada Mini App")
                                        .setMimeType(mimeType)
                                        .setNotificationVisibility(android.app.DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                                        .setAllowedOverMetered(true)
                                        .setAllowedOverRoaming(false)
                                    if (userAgent.isNotBlank()) request.addRequestHeader("User-Agent", userAgent)
                                    android.webkit.CookieManager.getInstance().getCookie(downloadUrl)?.takeIf { it.isNotBlank() }?.let {
                                        request.addRequestHeader("Cookie", it)
                                    }
                                    request.setDestinationInExternalPublicDir(android.os.Environment.DIRECTORY_DOWNLOADS, fileName)
                                    context.getSystemService(android.app.DownloadManager::class.java).enqueue(request)
                                    android.widget.Toast.makeText(context, "Muat turun bermula: $fileName", android.widget.Toast.LENGTH_SHORT).show()
                                }.onFailure { error ->
                                    android.widget.Toast.makeText(context, error.message ?: "Muat turun gagal", android.widget.Toast.LENGTH_LONG).show()
                                }
                            }
                            loadUrl(url)
                        }
                    },
                    update = { view ->
                        webView = view
                        if (view.url != url && view.originalUrl == null) view.loadUrl(url)
                    }
                    )
                    val showMainButton = mainButton.isVisible && mainButton.text.isNotBlank()
                    val showSecondaryButton = secondaryButton.isVisible && secondaryButton.text.isNotBlank()
                    if (showMainButton || showSecondaryButton) {
                        val mainColor = runCatching { Color(android.graphics.Color.parseColor(mainButton.color)) }.getOrDefault(AccentColor)
                        val mainTextColor = runCatching { Color(android.graphics.Color.parseColor(mainButton.textColor)) }.getOrDefault(Color.White)
                        val secondaryColor = runCatching { Color(android.graphics.Color.parseColor(secondaryButton.color)) }.getOrDefault(ThemePanelAlt)
                        val secondaryTextColor = runCatching { Color(android.graphics.Color.parseColor(secondaryButton.textColor)) }.getOrDefault(Color.White)
                        @Composable
                        fun MiniAppActionButton(
                            text: String,
                            color: Color,
                            textColor: Color,
                            active: Boolean,
                            progress: Boolean,
                            eventName: String,
                            modifier: Modifier = Modifier
                        ) {
                            Button(
                                onClick = {
                                    webView?.evaluateJavascript(
                                        "window.Telegram && window.Telegram.WebView && window.Telegram.WebView.receiveEvent('$eventName', {})",
                                        null
                                    )
                                },
                                enabled = active && !progress,
                                modifier = modifier,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = color,
                                    contentColor = textColor,
                                    disabledContainerColor = color.copy(alpha = 0.55f),
                                    disabledContentColor = textColor.copy(alpha = 0.7f)
                                ),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                if (progress) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(18.dp),
                                        color = textColor,
                                        strokeWidth = 2.dp
                                    )
                                    Spacer(Modifier.width(8.dp))
                                }
                                Text(text, fontWeight = FontWeight.SemiBold, maxLines = 1)
                            }
                        }
                        val secondaryFirst = secondaryButton.position == "left" || !showMainButton
                        Column(
                            modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth()
                                .background(bottomBarColor).padding(start = 12.dp, top = 12.dp, end = 12.dp, bottom = 44.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            if (showSecondaryButton && showMainButton && secondaryButton.position == "top") {
                                MiniAppActionButton(secondaryButton.text, secondaryColor, secondaryTextColor, secondaryButton.isActive, secondaryButton.isProgress, "secondary_button_pressed", Modifier.fillMaxWidth())
                            }
                            if (showMainButton && showSecondaryButton && (secondaryButton.position == "left" || secondaryButton.position == "right")) {
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                                    if (secondaryFirst) {
                                        MiniAppActionButton(secondaryButton.text, secondaryColor, secondaryTextColor, secondaryButton.isActive, secondaryButton.isProgress, "secondary_button_pressed", Modifier.weight(1f))
                                        MiniAppActionButton(mainButton.text, mainColor, mainTextColor, mainButton.isActive, mainButton.isProgress, "main_button_pressed", Modifier.weight(1f))
                                    } else {
                                        MiniAppActionButton(mainButton.text, mainColor, mainTextColor, mainButton.isActive, mainButton.isProgress, "main_button_pressed", Modifier.weight(1f))
                                        MiniAppActionButton(secondaryButton.text, secondaryColor, secondaryTextColor, secondaryButton.isActive, secondaryButton.isProgress, "secondary_button_pressed", Modifier.weight(1f))
                                    }
                                }
                            } else if (showMainButton) {
                                MiniAppActionButton(mainButton.text, mainColor, mainTextColor, mainButton.isActive, mainButton.isProgress, "main_button_pressed", Modifier.fillMaxWidth())
                            } else if (showSecondaryButton && secondaryButton.position != "top" && secondaryButton.position != "bottom") {
                                MiniAppActionButton(secondaryButton.text, secondaryColor, secondaryTextColor, secondaryButton.isActive, secondaryButton.isProgress, "secondary_button_pressed", Modifier.fillMaxWidth())
                            }
                            if (showSecondaryButton && showMainButton && secondaryButton.position == "bottom") {
                                MiniAppActionButton(secondaryButton.text, secondaryColor, secondaryTextColor, secondaryButton.isActive, secondaryButton.isProgress, "secondary_button_pressed", Modifier.fillMaxWidth())
                            }
                        }
                    }
                }
            }
        }
    }

    DisposableEffect(url) {
        onDispose {
            webView?.apply {
                removeJavascriptInterface("TelegramWebviewProxy")
                stopLoading()
                loadUrl("about:blank")
                removeAllViews()
                destroy()
            }
            webView = null
        }
    }
}
// Trigger build for latest bot profile changes.
