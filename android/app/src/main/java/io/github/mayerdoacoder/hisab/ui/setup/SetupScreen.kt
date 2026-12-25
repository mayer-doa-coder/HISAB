package io.github.mayerdoacoder.hisab.ui.setup

import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import io.github.mayerdoacoder.hisab.R
import io.github.mayerdoacoder.hisab.ui.components.KhataCover
import io.github.mayerdoacoder.hisab.ui.components.NoticeBand
import io.github.mayerdoacoder.hisab.ui.components.PrimaryButton
import io.github.mayerdoacoder.hisab.ui.components.ShopCoverRow
import io.github.mayerdoacoder.hisab.ui.components.switchLanguageAction
import io.github.mayerdoacoder.hisab.ui.theme.HisabText
import io.github.mayerdoacoder.hisab.ui.theme.KhataRed

private val MaxContentWidth = 600.dp

@Composable
internal fun SetupScreen(state: SetupState) {
    Scaffold(
        topBar = { state.notice?.let { NoticeBand(it, Modifier.statusBarsPadding()) } },
        bottomBar = { SetupAction(state) },
    ) { padding ->
        Column(
            modifier =
                Modifier
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .fillMaxWidth()
                    .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Column(Modifier.widthIn(max = MaxContentWidth)) {
                KhataCover {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        itemVerticalAlignment = Alignment.CenterVertically,
                    ) {
                        HisabText(
                            stringResource(R.string.app_name),
                            modifier = Modifier.semantics { heading() },
                            style = MaterialTheme.typography.displaySmall,
                        )
                        LanguageButton()
                    }
                    ShopCoverRow {
                        HisabText(stringResource(R.string.setup_tagline), style = MaterialTheme.typography.bodyLarge)
                    }
                }
                Spacer(Modifier.height(20.dp))
                HisabText(
                    stringResource(R.string.setup_title),
                    modifier = Modifier.semantics { heading() },
                    style = MaterialTheme.typography.headlineSmall,
                )
                Spacer(Modifier.height(12.dp))
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    shadowElevation = 2.dp,
                ) {
                    Column(
                        Modifier.drawBehind {
                            // The khata margin separates the step numbers from the instructions.
                            val x = 40.dp.toPx()
                            drawLine(KhataRed.copy(alpha = 0.35f), Offset(x, 0f), Offset(x, size.height), 1.dp.toPx())
                        },
                    ) {
                        SetupStep(R.string.setup_step_1_number, R.string.setup_step_1, needsInternet = true)
                        HorizontalDivider()
                        SetupStep(R.string.setup_step_2_number, R.string.setup_step_2, needsInternet = true)
                        HorizontalDivider()
                        SetupStep(R.string.setup_step_3_number, R.string.setup_step_3, needsInternet = false)
                    }
                }
            }
        }
    }
}

@Composable
private fun LanguageButton() {
    OutlinedButton(
        onClick = switchLanguageAction(),
        modifier = Modifier.heightIn(min = 48.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.65f)),
    ) {
        HisabText(
            stringResource(R.string.switch_language),
            color = Color.White,
            style = MaterialTheme.typography.labelLarge,
        )
    }
}

@Composable
private fun SetupStep(
    @StringRes number: Int,
    @StringRes text: Int,
    needsInternet: Boolean,
) {
    Row(Modifier.fillMaxWidth().semantics(mergeDescendants = true) {}.padding(vertical = 12.dp)) {
        Box(Modifier.width(40.dp), contentAlignment = Alignment.Center) {
            HisabText(stringResource(number), color = KhataRed, style = MaterialTheme.typography.titleMedium)
        }
        Column(Modifier.padding(horizontal = 12.dp)) {
            HisabText(stringResource(text), style = MaterialTheme.typography.titleMedium)
            Row {
                Icon(
                    painterResource(if (needsInternet) R.drawable.ic_internet else R.drawable.ic_check),
                    contentDescription = null,
                    modifier = Modifier.padding(top = 2.dp).size(16.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.width(6.dp))
                HisabText(
                    stringResource(if (needsInternet) R.string.setup_needs_internet else R.string.setup_offline_after),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun SetupAction(state: SetupState) {
    val interrupted = state.status == SetupStatus.INTERRUPTED
    Surface(shadowElevation = 8.dp, color = MaterialTheme.colorScheme.surfaceContainerLowest) {
        Column(
            modifier =
                Modifier
                    .windowInsetsPadding(
                        WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom),
                    ).fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Column(
                Modifier.widthIn(max = MaxContentWidth),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                SetupMessage(state.status)
                PrimaryButton(
                    text = stringResource(if (interrupted) R.string.setup_retry else R.string.setup_start),
                    onClick = state.onStart,
                    enabled = interrupted || state.status == SetupStatus.READY,
                    icon = R.drawable.ic_retry.takeIf { interrupted },
                )
            }
        }
    }
}

@Composable
private fun SetupMessage(status: SetupStatus) {
    val message =
        when (status) {
            SetupStatus.READY -> return
            SetupStatus.UNAVAILABLE -> R.string.setup_unavailable
            SetupStatus.CONNECTING -> R.string.setup_connecting
            SetupStatus.INTERRUPTED -> R.string.setup_interrupted
        }
    Row(
        modifier = Modifier.fillMaxWidth().semantics(mergeDescendants = true) { liveRegion = LiveRegionMode.Polite },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (status == SetupStatus.CONNECTING) {
            CircularProgressIndicator(Modifier.size(24.dp), strokeWidth = 3.dp)
        } else {
            val failed = status == SetupStatus.INTERRUPTED
            Icon(
                painterResource(if (failed) R.drawable.ic_warning else R.drawable.ic_info),
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = if (failed) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Spacer(Modifier.width(12.dp))
        HisabText(stringResource(message), style = MaterialTheme.typography.bodyMedium)
    }
}
