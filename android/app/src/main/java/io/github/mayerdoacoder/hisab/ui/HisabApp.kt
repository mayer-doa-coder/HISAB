package io.github.mayerdoacoder.hisab.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import io.github.mayerdoacoder.hisab.ui.setup.SetupScreen
import io.github.mayerdoacoder.hisab.ui.setup.rememberSetupState
import io.github.mayerdoacoder.hisab.ui.shop.ShopNavigation
import io.github.mayerdoacoder.hisab.ui.theme.HisabTheme

@Composable
internal fun HisabApp() {
    HisabTheme {
        val setup = rememberSetupState()
        val shop = setup.shop
        if (shop == null) {
            SetupScreen(setup)
        } else {
            // Changing sessions must discard the old tab history and screen-local state.
            key(shop.sessionKey) { ShopNavigation(shop, setup.notice) }
        }
    }
}
