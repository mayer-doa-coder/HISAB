package io.github.mayerdoacoder.hisab.ui.setup

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import io.github.mayerdoacoder.hisab.R
import io.github.mayerdoacoder.hisab.preview.rememberSampleShop
import kotlinx.coroutines.delay

/**
 * Simulated setup for a fictional shop, with no network, account or stored records.
 * The first attempt is always interrupted so the retry can be seen (PV01). The second opens the shop.
 */
@Composable
internal fun rememberSetupState(): SetupState {
    var status by rememberSaveable { mutableStateOf(SetupStatus.READY) }
    var attempt by rememberSaveable { mutableIntStateOf(0) }
    var open by rememberSaveable { mutableStateOf(false) }

    if (status == SetupStatus.CONNECTING) {
        LaunchedEffect(attempt) {
            delay(CONNECTING_MS)
            open = attempt > 1
            status = if (open) SetupStatus.READY else SetupStatus.INTERRUPTED
        }
    }

    val shop =
        if (open) {
            rememberSampleShop {
                attempt = 0
                open = false
            }
        } else {
            null
        }
    return SetupState(
        status = status,
        onStart = {
            attempt++
            status = SetupStatus.CONNECTING
        },
        shop = shop,
        notice = stringResource(R.string.sample_notice),
    )
}

internal const val CONNECTING_MS = 1_200L
