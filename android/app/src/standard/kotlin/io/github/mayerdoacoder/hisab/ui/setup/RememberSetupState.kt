package io.github.mayerdoacoder.hisab.ui.setup

import androidx.compose.runtime.Composable

/** No shop can open until real enrollment exists (P03, D-C1). */
@Composable
internal fun rememberSetupState(): SetupState = SetupState(SetupStatus.UNAVAILABLE)
