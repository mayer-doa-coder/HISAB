package io.github.mayerdoacoder.hisab.ui.shop

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ShortNavigationBar
import androidx.compose.material3.ShortNavigationBarItem
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberDecoratedNavEntries
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import io.github.mayerdoacoder.hisab.R
import io.github.mayerdoacoder.hisab.ui.components.NoticeBand
import io.github.mayerdoacoder.hisab.ui.theme.HisabText
import kotlinx.serialization.Serializable

/** What the shop screens show for the open shop. Money is in integer poisha. */
internal data class ShopUi(
    val name: String,
    val salesTodayPoisha: Long,
    val totalBakiPoisha: Long,
    val lowStockProducts: Int,
    val onLeave: () -> Unit,
    val sessionKey: Int = 0,
    val homeStatus: (@Composable () -> Unit)? = null,
    val stockContent: (@Composable () -> Unit)? = null,
    val bakiContent: (@Composable () -> Unit)? = null,
    val settingsAction: (@Composable () -> Unit)? = null,
    val salesContent: (@Composable () -> Unit)? = null,
    val moreContent: (@Composable () -> Unit)? = null,
    val saleContent: (@Composable (exit: () -> Unit) -> Unit)? = null,
    val onSaleBack: (() -> Boolean)? = null,
)

/** The five primary destinations (§10.1). */
@Serializable
internal enum class ShopTab(
    @param:StringRes val label: Int,
    @param:DrawableRes val icon: Int,
) : NavKey {
    HOME(R.string.tab_home, R.drawable.ic_home),
    SALES(R.string.tab_sales, R.drawable.ic_sales),
    BAKI(R.string.tab_baki, R.drawable.ic_baki),
    STOCK(R.string.tab_stock, R.drawable.ic_stock),
    MORE(R.string.tab_more, R.drawable.ic_more),
}

/** The quick actions (§10.1). Each opens above the tab it was started from. */
@Serializable
internal enum class ShopTask(
    @param:StringRes val label: Int,
    @param:DrawableRes val icon: Int,
) : NavKey {
    NEW_SALE(R.string.action_new_sale, R.drawable.ic_add),
    ADD_BAKI(R.string.action_add_baki, R.drawable.ic_baki),
    RECEIVE_PAYMENT(R.string.action_receive_payment, R.drawable.ic_payment),
    ADD_STOCK(R.string.action_add_stock, R.drawable.ic_stock),
}

/**
 * Keeps one back stack per tab. Back leaves a task, then returns to Home, then closes the app.
 * The stacks survive rotation and process recreation.
 */
@Composable
internal fun ShopNavigation(
    shop: ShopUi,
    notice: String?,
) {
    var tab by rememberSaveable { mutableStateOf(ShopTab.HOME) }
    val stacks = ShopTab.entries.associateWith { rememberNavBackStack(it) }
    val stack = stacks.getValue(tab)
    val task = stack.last() as? ShopTask

    val openTab: (ShopTab) -> Unit = { tab = it }
    // Ignore further taps that land before the first one has opened its task.
    val openTask: (ShopTask) -> Unit = { if (stack.last() !is ShopTask) stack.add(it) }
    val closeTask: () -> Unit = { if (stack.size > 1) stack.removeAt(stack.lastIndex) }
    val goBack: () -> Unit = {
        if (task == null) {
            tab = ShopTab.HOME
        } else if (task != ShopTask.NEW_SALE || shop.onSaleBack?.invoke() != true) {
            closeTask()
        }
    }

    val entries =
        entryProvider<NavKey> {
            entry<ShopTab> { key ->
                when (key) {
                    ShopTab.HOME -> HomeScreen(shop, openTab, openTask)
                    ShopTab.SALES -> OverviewScreen(R.string.sales_empty, listOf(ShopTask.NEW_SALE), openTask, shop.salesContent)
                    ShopTab.BAKI ->
                        OverviewScreen(
                            R.string.baki_empty,
                            listOf(ShopTask.ADD_BAKI, ShopTask.RECEIVE_PAYMENT),
                            openTask,
                            shop.bakiContent,
                        )
                    ShopTab.STOCK ->
                        OverviewScreen(R.string.stock_empty, listOf(ShopTask.ADD_STOCK), openTask, shop.stockContent)
                    ShopTab.MORE -> MoreScreen(shop.onLeave, shop.settingsAction, shop.moreContent)
                }
            }
            entry<ShopTask> {
                if (it == ShopTask.NEW_SALE && shop.saleContent != null) {
                    shop.saleContent.invoke(closeTask)
                } else {
                    NotReadyScreen(goBack)
                }
            }
        }
    val entriesByTab =
        stacks.mapValues { (_, keys) ->
            rememberDecoratedNavEntries(
                backStack = keys,
                entryDecorators = listOf(rememberSaveableStateHolderNavEntryDecorator()),
                entryProvider = entries,
            )
        }
    val shownTabs = listOf(ShopTab.HOME, tab).distinct()

    Scaffold(
        topBar = {
            Column {
                ShopTopBar(
                    title = task?.let { stringResource(it.label) } ?: shop.name,
                    onBack = goBack.takeIf { task != null },
                )
                notice?.let { NoticeBand(it) }
            }
        },
        bottomBar = { if (task == null) ShopTabs(tab, openTab) },
    ) { padding ->
        val fade = fadeIn(tween(FADE_MS)) togetherWith fadeOut(tween(FADE_MS))
        NavDisplay(
            entries = shownTabs.flatMap(entriesByTab::getValue),
            modifier = Modifier.padding(padding).consumeWindowInsets(padding),
            transitionSpec = { fade },
            popTransitionSpec = { fade },
            predictivePopTransitionSpec = { fade },
            onBack = goBack,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ShopTopBar(
    title: String,
    onBack: (() -> Unit)?,
) {
    TopAppBar(
        title = {
            HisabText(
                title,
                modifier = Modifier.semantics { heading() },
                style = MaterialTheme.typography.titleLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        },
        expandedHeight = 56.dp,
        navigationIcon = {
            if (onBack == null) {
                Image(
                    painterResource(R.drawable.khata_mark),
                    contentDescription = null,
                    modifier = Modifier.padding(start = 12.dp),
                )
            } else {
                IconButton(onClick = onBack) {
                    Icon(painterResource(R.drawable.ic_back), contentDescription = stringResource(R.string.go_back))
                }
            }
        },
    )
}

@Composable
private fun ShopTabs(
    selected: ShopTab,
    onSelect: (ShopTab) -> Unit,
) {
    // Five labels share one row, so their growth stops where they would start to collide.
    val density = LocalDensity.current
    val labelDensity = Density(density.density, density.fontScale.coerceAtMost(MAX_TAB_FONT_SCALE))
    ShortNavigationBar(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest) {
        ShopTab.entries.forEach { tab ->
            ShortNavigationBarItem(
                selected = tab == selected,
                onClick = { onSelect(tab) },
                icon = { Icon(painterResource(tab.icon), contentDescription = null) },
                label = {
                    CompositionLocalProvider(LocalDensity provides labelDensity) {
                        HisabText(stringResource(tab.label), maxLines = 1)
                    }
                },
            )
        }
    }
}

private const val FADE_MS = 150
private const val MAX_TAB_FONT_SCALE = 1.5f
