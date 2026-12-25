package com.javimetallab.deadmanshot

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.javimetallab.deadmanshot.core.Store
import com.javimetallab.deadmanshot.core.Timing
import com.javimetallab.deadmanshot.ui.DeadManShotTheme
import com.javimetallab.deadmanshot.ui.MainScreen
import com.javimetallab.deadmanshot.ui.OpeningScreen
import com.javimetallab.shop.shop

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Debug builds only: `am start … --ez demo true --ei tab N` fills in invented data
        // for screenshots. While it is in place, nothing is ever sent or run.
        var startTab = 0
        if (BuildConfig.DEBUG && savedInstanceState == null) {
            if (intent.getBooleanExtra("demo", false)) Store.seedDemo(System.currentTimeMillis())
            startTab = intent.getIntExtra("tab", 0)
        }
        // Only when the user opens the app from its icon, not from a notification or when
        // Android brings it back, and never when they may be here to check in.
        val showAd = savedInstanceState == null && intent.hasCategory(Intent.CATEGORY_LAUNCHER) &&
            !Store.isDemo && !Timing.checkInUrgent(Store.snapshot().timer, System.currentTimeMillis())
        val shop = shop(application, BuildConfig.AD_UNIT)
        shop.open(this, showAd)
        // The app is always dark, whatever the system theme: light icons on the bars.
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
        )
        setContent {
            DeadManShotTheme {
                val opening by shop.opening.collectAsStateWithLifecycle()
                if (showAd && opening) OpeningScreen() else MainScreen(startTab)
            }
        }
    }

    /**
     * A notification was tapped, or the icon again, with the ad still on its way. The new
     * activity goes straight to the app, and the ad is not shown over one that is gone.
     */
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        if (shop(application, BuildConfig.AD_UNIT).opening.value) recreate()
    }
}
