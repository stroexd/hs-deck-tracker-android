package com.stroexd.hsdecktracker.overlay

import android.accessibilityservice.AccessibilityService
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.view.WindowManager
import android.view.accessibility.AccessibilityEvent
import android.view.inputmethod.InputMethodManager
import com.stroexd.hsdecktracker.BuildConfig
import com.stroexd.hsdecktracker.appContainer
import com.stroexd.hsdecktracker.vision.AccessibilityScreenshotSource
import com.stroexd.hsdecktracker.vision.ScreenRecognizer
import com.stroexd.hsdecktracker.vision.startScreenRecognition
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Tracks in the background: as soon as Hearthstone is in front, the overlay appears and the screen is read through
 * accessibility screenshots, with no screen-sharing prompt. It only looks at which app is in front and never reads
 * the content of other apps.
 */
class BackgroundTracker : AccessibilityService() {
    private val handler = Handler(Looper.getMainLooper())
    private var overlay: OverlayWindow? = null
    private var recognizer: ScreenRecognizer? = null
    private var passingPackages: Set<String> = emptySet()

    @Volatile
    private var hearthstoneInFront = false

    private val endSession = Runnable { stopSession() }
    private var startRetries = 0
    private val retryStart = Runnable { if (hearthstoneInFront && recognizer == null) startSession() }

    override fun onServiceConnected() {
        _connected.value = true
        // System UI, keyboards and permission dialogs appear over Hearthstone without leaving it
        passingPackages = setOf(packageName, "android", "com.android.systemui", "com.android.permissioncontroller", "com.google.android.permissioncontroller") +
            getSystemService(InputMethodManager::class.java).enabledInputMethodList.map { it.packageName }
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent) {
        if (event.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return
        val app = event.packageName?.toString() ?: return
        when (app) {
            OverlayLauncher.HEARTHSTONE_PACKAGE -> setHearthstoneInFront(true)
            in passingPackages -> Unit
            else -> setHearthstoneInFront(false)
        }
    }

    private fun setHearthstoneInFront(inFront: Boolean) {
        if (inFront == hearthstoneInFront) {
            if (inFront && recognizer == null) startSession()
            return
        }
        hearthstoneInFront = inFront
        startRetries = 0
        handler.removeCallbacks(retryStart)
        if (inFront) {
            handler.removeCallbacks(endSession)
            startSession()
        } else {
            overlay?.hide()
            // A game survives a quick look at another app
            handler.postDelayed(endSession, SESSION_TIMEOUT_MS)
        }
    }

    private fun startSession() {
        val container = appContainer
        if (!isSupported || !container.settings.value.backgroundTracking) return
        // Screen sharing started by hand keeps the job; the last session may also still be shutting down
        if (recognizer == null && container.recognition.value.active) {
            handler.removeCallbacks(retryStart)
            if (startRetries++ < MAX_START_RETRIES) handler.postDelayed(retryStart, START_RETRY_MS)
            return
        }
        val window = overlay ?: OverlayWindow(this, WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY, onClose = { overlay?.hide() })
            .also { overlay = it }
        if (container.settings.value.showOverlay) window.show()
        if (recognizer == null && Build.VERSION.SDK_INT >= 30) {
            var started: ScreenRecognizer? = null
            started = startScreenRecognition(
                AccessibilityScreenshotSource(this),
                maskProvider = { window.bounds },
                isActive = { hearthstoneInFront },
                onStopped = { handler.post { if (recognizer === started) recognizer = null } },
            )
            recognizer = started
        }
    }

    private fun stopSession() {
        recognizer?.stop()
        recognizer = null
        overlay?.destroy()
        overlay = null
    }

    override fun onInterrupt() = Unit

    override fun onUnbind(intent: Intent?): Boolean {
        _connected.value = false
        return super.onUnbind(intent)
    }

    override fun onDestroy() {
        hearthstoneInFront = false
        handler.removeCallbacks(retryStart)
        handler.removeCallbacks(endSession)
        stopSession()
        super.onDestroy()
    }

    companion object {
        private const val SESSION_TIMEOUT_MS = 10 * 60_000L
        private const val START_RETRY_MS = 1_000L
        private const val MAX_START_RETRIES = 5

        val isSupported: Boolean get() = BuildConfig.BACKGROUND_TRACKING && Build.VERSION.SDK_INT >= 30

        private val _connected = MutableStateFlow(false)

        /**
         * Whether the service is running. It can be switched on and still be dead: after killing the app, some
         * devices (seen on HyperOS) only start it again once it was switched off and on.
         */
        val connected: StateFlow<Boolean> = _connected.asStateFlow()

        fun isEnabled(context: Context): Boolean {
            val enabled = Settings.Secure.getString(context.contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES).orEmpty()
            val component = ComponentName(context, BackgroundTracker::class.java)
            return enabled.split(':').any { ComponentName.unflattenFromString(it) == component }
        }

        fun openAccessibilitySettings(context: Context) {
            context.startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        }

        /** Sideloaded apps need "Allow restricted settings" here before Android lets them use accessibility. */
        fun openAppInfo(context: Context) {
            context.startActivity(
                Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:${context.packageName}"))
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
            )
        }
    }
}
