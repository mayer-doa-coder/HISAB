package io.github.mayerdoacoder.hisab.preview

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.booleanResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import io.github.mayerdoacoder.hisab.R
import io.github.mayerdoacoder.hisab.domain.LowStockAssessment
import io.github.mayerdoacoder.hisab.domain.assessLowStock
import io.github.mayerdoacoder.hisab.domain.formatCount
import io.github.mayerdoacoder.hisab.domain.formatTaka
import io.github.mayerdoacoder.hisab.ui.components.SecondaryButton
import io.github.mayerdoacoder.hisab.ui.shop.ShopUi
import io.github.mayerdoacoder.hisab.ui.theme.HisabText

/** Reset replaces the entire fictional session, including tab history, without touching language. */
@Composable
internal fun rememberSampleShop(onLeave: () -> Unit): ShopUi {
    var session by rememberSaveable { mutableIntStateOf(0) }
    return key(session) {
        var day by rememberSaveable { mutableStateOf(SampleDay()) }
        val packets = if (day.lowExample) MINIMUM_PACKETS else day.remaining
        val stock = assessLowStock(packets * 1_000L, MINIMUM_PACKETS * 1_000L, demandBeforeDelivery = null)
        val low = stock == LowStockAssessment.MANUAL
        ShopUi(
            name = stringResource(R.string.sample_shop_name),
            salesTodayPoisha = day.total,
            totalBakiPoisha = day.baki,
            lowStockProducts = if (low) 1 else 0,
            onLeave = onLeave,
            sessionKey = session,
            homeStatus = {
                SyncStatus(day)
                UnavailableActions()
            },
            stockContent = {
                SampleStock(packets, low)
                if (day.sales.isEmpty()) {
                    val label = if (day.lowExample) R.string.sample_restore_stock else R.string.sample_try_low
                    SecondaryButton(stringResource(label), { day = day.copy(lowExample = !day.lowExample) })
                    if (day.lowExample) HisabText(stringResource(R.string.sample_low_only))
                }
                UnavailableActions()
            },
            bakiContent = {
                SampleCard {
                    HisabText(stringResource(R.string.sample_customers), style = MaterialTheme.typography.titleMedium)
                    Customer.entries.forEach {
                        HorizontalDivider()
                        AmountRow(it.label, day.balance(it))
                    }
                }
                UnavailableActions()
            },
            salesContent = {
                if (day.sales.isEmpty()) {
                    HisabText(stringResource(R.string.sales_empty), style = MaterialTheme.typography.titleMedium)
                } else {
                    SyncStatus(day)
                    val action = if (day.syncError) R.string.sample_retry else R.string.sample_sync_failure
                    SecondaryButton(stringResource(action), { day = day.copy(syncError = !day.syncError) })
                    day.sales.asReversed().forEach { SaleSummary(it) }
                }
            },
            moreContent = { SampleInsights(day) },
            settingsAction = {
                SecondaryButton(stringResource(R.string.sample_reset), { session++ })
            },
            onSaleBack = {
                val stay = day.step != Step.EDIT && day.step != Step.RECEIPT
                day = day.back()
                stay
            },
            saleContent = { exit ->
                SampleCheckout(
                    day = day,
                    onDraft = { day = day.copy(draft = it, step = Step.EDIT) },
                    onStep = { day = day.copy(step = it) },
                    onConfirm = { day = day.confirm(it) },
                    onExit = {
                        day = day.closeSale()
                        exit()
                    },
                )
            },
        )
    }
}

@Composable
private fun UnavailableActions() {
    HisabText(stringResource(R.string.sample_other_actions), style = MaterialTheme.typography.bodyMedium)
}

@Composable
private fun SampleStock(
    packets: Int,
    low: Boolean,
) {
    val bn = booleanResource(R.bool.bangla_digits)
    SampleCard {
        HisabText(SAMPLE_PRODUCT, style = MaterialTheme.typography.titleLarge)
        HisabText(stringResource(R.string.sample_packet_price, formatTaka(PRICE_POISHA, bn)))
        HorizontalDivider()
        HisabText(
            stringResource(R.string.sample_packets, formatCount(packets, bn)),
            style = MaterialTheme.typography.titleMedium,
        )
        HisabText(stringResource(R.string.sample_minimum, formatCount(MINIMUM_PACKETS, bn)))
        if (low) StatusLine(R.drawable.ic_warning, stringResource(R.string.sample_low))
    }
}

@Composable
private fun SampleInsights(day: SampleDay) {
    var report by rememberSaveable { mutableStateOf(false) }
    var ask by rememberSaveable { mutableStateOf(false) }
    val bn = booleanResource(R.bool.bangla_digits)
    SecondaryButton(stringResource(R.string.more_reports), { report = !report }, icon = R.drawable.ic_sales)
    if (report) {
        SampleCard {
            AmountRow(stringResource(R.string.home_sales_today), day.total)
            HorizontalDivider()
            AmountRow(stringResource(R.string.sample_cash), day.cash)
            AmountRow(stringResource(R.string.tab_baki), day.baki)
            HisabText(stringResource(R.string.sample_report_limit), style = MaterialTheme.typography.bodyMedium)
        }
    }
    SecondaryButton(stringResource(R.string.more_ask), { ask = !ask }, icon = R.drawable.ic_info)
    if (ask) {
        SampleCard {
            HisabText(stringResource(R.string.sample_script), style = MaterialTheme.typography.bodyMedium)
            HisabText("ajke koto sell hoise", style = MaterialTheme.typography.titleMedium)
            HisabText(stringResource(R.string.sample_answer, formatTaka(day.total, bn)))
        }
    }
}

@Composable
internal fun SyncStatus(day: SampleDay) {
    val count = formatCount(day.sales.size, booleanResource(R.bool.bangla_digits))
    when {
        day.syncError -> StatusLine(R.drawable.ic_warning, stringResource(R.string.sample_sync_error, count), true)
        day.sales.isEmpty() -> StatusLine(R.drawable.ic_info, stringResource(R.string.sample_offline))
        else -> StatusLine(R.drawable.ic_internet, stringResource(R.string.sample_pending, count))
    }
}

@Composable
internal fun StatusLine(
    icon: Int,
    text: String,
    error: Boolean = false,
) {
    val color = if (error) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
    Row(
        Modifier.fillMaxWidth().semantics(mergeDescendants = true) { liveRegion = LiveRegionMode.Polite },
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(painterResource(icon), contentDescription = null, modifier = Modifier.size(20.dp), tint = color)
        HisabText(text, color = color, style = MaterialTheme.typography.titleMedium)
    }
}

@Composable
internal fun AmountRow(
    label: String,
    poisha: Long,
) {
    Row(
        Modifier.fillMaxWidth().semantics(mergeDescendants = true) {},
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        HisabText(label, Modifier.weight(1f))
        HisabText(formatTaka(poisha, booleanResource(R.bool.bangla_digits)), style = MaterialTheme.typography.titleMedium)
    }
}

@Composable
internal fun SampleCard(content: @Composable () -> Unit) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shadowElevation = 2.dp,
    ) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            content()
        }
    }
}
