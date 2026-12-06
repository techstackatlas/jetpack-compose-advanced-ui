package com.techstackatlas.composeui

import android.graphics.Bitmap
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.isDialog
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.techstackatlas.composeui.catalog.generatedSamples
import com.techstackatlas.composeui.theme.SampleTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File

/**
 * Renders every sample on the device, light and dark, into the app's files/shots folder (tool/catalog.py shots
 * pulls them into components/<category>/screenshots/). The pictures are what the code really draws.
 */
@RunWith(AndroidJUnit4::class)
class RenderSamplesTest {
    @get:Rule
    val compose = createComposeRule()

    @Test
    fun renderEverySample() {
        var index by mutableStateOf(0)
        var dark by mutableStateOf(false)
        compose.setContent {
            SampleTheme(darkTheme = dark) {
                val sample = generatedSamples[index]
                val size = if (sample.screen) Modifier.size(360.dp, 720.dp) else Modifier.width(360.dp)
                Box(
                    Modifier
                        .testTag("frame")
                        .then(size)
                        .background(MaterialTheme.colorScheme.surface)
                        .padding(if (sample.screen) PaddingValues(0.dp) else PaddingValues(horizontal = 20.dp, vertical = 24.dp)),
                    contentAlignment = Alignment.Center,
                ) {
                    // Like a real screen's Surface: text and icons get the theme's onSurface colour in light and dark.
                    CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onSurface) {
                        sample.content()
                    }
                }
            }
        }
        // A fixed clock: endless animations (spinners, pulses) can't keep the test busy, and every run draws the same
        // frame, 1.5 s into each sample, when entry animations have finished.
        compose.mainClock.autoAdvance = false
        val dir = File(InstrumentationRegistry.getInstrumentation().targetContext.getExternalFilesDir(null), "shots")
        dir.mkdirs()
        generatedSamples.forEachIndexed { i, sample ->
            for (isDark in listOf(false, true)) {
                compose.runOnIdle {
                    index = i
                    dark = isDark
                }
                // A window (dialog, sheet) opens on the real clock: its enter animation runs in its own window.
                compose.mainClock.autoAdvance = sample.window
                compose.mainClock.advanceTimeBy(1_500)
                compose.waitForIdle()
                compose.mainClock.autoAdvance = false
                val node = if (sample.window) compose.onAllNodes(isDialog()).onFirst() else compose.onNodeWithTag("frame")
                val bitmap = node.captureToImage().asAndroidBitmap()
                val name = sample.id.replace("/", "__") + (if (isDark) "-dark" else "") + ".png"
                File(dir, name).outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
            }
        }
    }
}
