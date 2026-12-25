package io.github.mayerdoacoder.hisab.ui.components

import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.core.os.LocaleListCompat

/** Capture the displayed target so a second tap before recreation selects the same language. */
@Composable
internal fun switchLanguageAction(): () -> Unit {
    val target = if (LocalConfiguration.current.locales[0].language == "bn") "en" else "bn"
    return { AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(target)) }
}
