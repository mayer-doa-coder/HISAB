package io.github.mayerdoacoder.hisab.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.github.mayerdoacoder.hisab.R
import io.github.mayerdoacoder.hisab.domain.formatTaka
import io.github.mayerdoacoder.hisab.preview.SAMPLE_PRODUCT
import io.github.mayerdoacoder.hisab.preview.rememberSampleShop
import io.github.mayerdoacoder.hisab.ui.components.Figure
import io.github.mayerdoacoder.hisab.ui.setup.SetupScreen
import io.github.mayerdoacoder.hisab.ui.setup.SetupState
import io.github.mayerdoacoder.hisab.ui.setup.SetupStatus
import io.github.mayerdoacoder.hisab.ui.shop.ShopNavigation
import io.github.mayerdoacoder.hisab.ui.theme.HisabText
import io.github.mayerdoacoder.hisab.ui.theme.HisabTheme

@Preview(name = "Bangla", locale = "bn", widthDp = 360, heightDp = 640)
@Preview(name = "English", locale = "en", widthDp = 360, heightDp = 640)
@Preview(name = "Bangla large text", locale = "bn", widthDp = 360, heightDp = 640, fontScale = 2f)
private annotation class SmallPhone

/** PV02 uses the same text and figure components as the shop. No example enters release. */
@SmallPhone
@Composable
internal fun TypographySample() {
    HisabTheme {
        Surface {
            Column(Modifier.padding(16.dp)) {
                HisabText(SAMPLE_PRODUCT, style = MaterialTheme.typography.titleLarge)
                Figure(formatTaka(10_000, banglaDigits = true), MaterialTheme.typography.displaySmall)
                Figure(formatTaka(10_000, banglaDigits = false), MaterialTheme.typography.displaySmall)
            }
        }
    }
}

@SmallPhone
@Composable
private fun SetupPreview() {
    HisabTheme {
        SetupScreen(SetupState(SetupStatus.INTERRUPTED, notice = stringResource(R.string.sample_notice)))
    }
}

@SmallPhone
@Composable
private fun HomePreview() {
    HisabTheme {
        ShopNavigation(rememberSampleShop(onLeave = {}), stringResource(R.string.sample_notice))
    }
}
