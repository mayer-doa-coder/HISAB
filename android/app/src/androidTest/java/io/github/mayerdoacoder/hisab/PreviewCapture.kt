package io.github.mayerdoacoder.hisab

import android.graphics.Bitmap
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.compose.ui.test.onRoot
import androidx.test.platform.app.InstrumentationRegistry
import java.io.File

/** Optional evidence from the synthetic Compose UI only. Never capture the phone screen. */
internal fun AndroidComposeTestRule<*, MainActivity>.captureSample(
    scenario: String,
    name: String,
) {
    if (InstrumentationRegistry.getArguments().getString("capture$scenario") != "true") return
    check(activity.packageName == "io.github.mayerdoacoder.hisab.preview")
    val bitmap = onRoot().captureToImage().asAndroidBitmap()
    File(activity.cacheDir, "$name.png").outputStream().use {
        check(bitmap.compress(Bitmap.CompressFormat.PNG, 100, it))
    }
}
