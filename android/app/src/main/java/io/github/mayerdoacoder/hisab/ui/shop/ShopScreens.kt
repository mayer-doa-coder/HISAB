package io.github.mayerdoacoder.hisab.ui.shop

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.booleanResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import io.github.mayerdoacoder.hisab.R
import io.github.mayerdoacoder.hisab.domain.formatCount
import io.github.mayerdoacoder.hisab.domain.formatTaka
import io.github.mayerdoacoder.hisab.ui.components.Figure
import io.github.mayerdoacoder.hisab.ui.components.KhataCover
import io.github.mayerdoacoder.hisab.ui.components.PrimaryButton
import io.github.mayerdoacoder.hisab.ui.components.SecondaryButton
import io.github.mayerdoacoder.hisab.ui.components.ShopCoverRow
import io.github.mayerdoacoder.hisab.ui.components.SummaryCard
import io.github.mayerdoacoder.hisab.ui.components.switchLanguageAction
import io.github.mayerdoacoder.hisab.ui.theme.HisabText

@Composable
internal fun HomeScreen(
    shop: ShopUi,
    onOpenTab: (ShopTab) -> Unit,
    onOpenTask: (ShopTask) -> Unit,
) {
    val bangla = booleanResource(R.bool.bangla_digits)
    ScreenColumn {
        KhataCover(onClick = { onOpenTab(ShopTab.SALES) }) {
            ShopCoverRow {
                HisabText(stringResource(R.string.home_sales_today), style = MaterialTheme.typography.bodyLarge)
                Figure(formatTaka(shop.salesTodayPoisha, bangla), MaterialTheme.typography.displaySmall)
            }
        }
        val baki: @Composable (Modifier) -> Unit = { modifier ->
            SummaryCard(
                label = stringResource(R.string.home_total_baki),
                value = formatTaka(shop.totalBakiPoisha, bangla),
                onClick = { onOpenTab(ShopTab.BAKI) },
                modifier = modifier,
            )
        }
        val lowStock: @Composable (Modifier) -> Unit = { modifier ->
            SummaryCard(
                label = stringResource(R.string.home_low_stock),
                value = formatCount(shop.lowStockProducts, bangla),
                onClick = { onOpenTab(ShopTab.STOCK) },
                modifier = modifier,
            )
        }
        if (LocalDensity.current.fontScale > STACK_CARDS_ABOVE) {
            baki(Modifier.fillMaxWidth())
            lowStock(Modifier.fillMaxWidth())
        } else {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                baki(Modifier.weight(1f))
                lowStock(Modifier.weight(1f))
            }
        }
        TaskButtons(listOf(ShopTask.NEW_SALE), onOpenTask)
        shop.homeStatus?.invoke()
        TaskButtons(ShopTask.entries.drop(1), onOpenTask, primary = false)
    }
}

/** Keep the same actions available when a shop has no records yet. */
@Composable
internal fun OverviewScreen(
    @StringRes message: Int,
    tasks: List<ShopTask>,
    onOpenTask: (ShopTask) -> Unit,
    content: (@Composable () -> Unit)? = null,
) {
    ScreenColumn {
        if (content != null) {
            content()
        } else {
            HisabText(
                stringResource(message),
                modifier = Modifier.padding(vertical = 12.dp),
                style = MaterialTheme.typography.titleMedium,
            )
        }
        TaskButtons(tasks, onOpenTask)
    }
}

@Composable
internal fun NotReadyScreen(onBack: () -> Unit) {
    ScreenColumn {
        HisabText(
            stringResource(R.string.not_ready_message),
            modifier = Modifier.padding(vertical = 12.dp),
            style = MaterialTheme.typography.bodyLarge,
        )
        SecondaryButton(stringResource(R.string.go_back), onBack)
    }
}

@Composable
internal fun MoreScreen(
    onLeave: () -> Unit,
    settingsAction: (@Composable () -> Unit)?,
    moreContent: (@Composable () -> Unit)?,
) {
    ScreenColumn {
        moreContent?.invoke()
        Column {
            val unavailable =
                if (moreContent != null) {
                    listOf(R.string.more_cashbook)
                } else {
                    listOf(R.string.more_reports, R.string.more_cashbook, R.string.more_ask)
                }
            unavailable.forEach {
                Column(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .heightIn(min = 56.dp)
                            .padding(vertical = 8.dp)
                            .semantics(mergeDescendants = true) {},
                    verticalArrangement = Arrangement.Center,
                ) {
                    HisabText(stringResource(it), style = MaterialTheme.typography.titleMedium)
                    HisabText(
                        stringResource(R.string.not_ready),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                HorizontalDivider()
            }
        }
        HisabText(stringResource(R.string.more_settings), style = MaterialTheme.typography.titleMedium)
        SecondaryButton(
            text = stringResource(R.string.change_language, stringResource(R.string.switch_language)),
            onClick = switchLanguageAction(),
        )
        settingsAction?.invoke()
        SecondaryButton(stringResource(R.string.leave_shop), onLeave)
    }
}

@Composable
private fun TaskButtons(
    tasks: List<ShopTask>,
    onOpenTask: (ShopTask) -> Unit,
    primary: Boolean = true,
) {
    tasks.forEachIndexed { index, task ->
        val label = stringResource(task.label)
        if (primary && index == 0) {
            PrimaryButton(label, { onOpenTask(task) }, icon = task.icon)
        } else {
            SecondaryButton(label, { onOpenTask(task) }, icon = task.icon)
        }
    }
}

@Composable
internal fun ScreenColumn(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier.widthIn(max = 600.dp).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            content = content,
        )
    }
}

private const val STACK_CARDS_ABOVE = 1.15f
