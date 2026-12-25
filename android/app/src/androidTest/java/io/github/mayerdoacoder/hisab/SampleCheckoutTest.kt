package io.github.mayerdoacoder.hisab

import android.accessibilityservice.AccessibilityServiceInfo
import android.view.accessibility.AccessibilityNodeInfo
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertHeightIsAtLeast
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performImeAction
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.test.performTextReplacement
import androidx.compose.ui.unit.dp
import androidx.test.platform.app.InstrumentationRegistry
import io.github.mayerdoacoder.hisab.domain.formatCount
import io.github.mayerdoacoder.hisab.domain.formatTaka
import io.github.mayerdoacoder.hisab.preview.Customer
import io.github.mayerdoacoder.hisab.preview.Draft
import io.github.mayerdoacoder.hisab.preview.SAMPLE_PRODUCT
import io.github.mayerdoacoder.hisab.preview.SampleDay
import io.github.mayerdoacoder.hisab.preview.Step
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SampleCheckoutTest : ShopTest() {
    private val bn get() = currentLanguage() == "bn"

    private fun tap(id: Int) = node(id).performScrollTo().assertIsDisplayed().performClick()

    private fun text(
        id: Int,
        value: String,
    ) = compose.onNodeWithText(compose.activity.getString(id, value))

    private fun enter(
        tag: String,
        value: String,
    ) {
        compose
            .onNodeWithTag(tag)
            .performScrollTo()
            .performTextReplacement(value)
        compose.onNodeWithTag(tag).performImeAction()
    }

    private fun startSale() {
        tap(R.string.action_new_sale)
        waitFor(R.string.sample_pick_product)
        node(R.string.sample_notice).assertIsDisplayed()
        compose.onNodeWithText(SAMPLE_PRODUCT).performScrollTo().performClick()
    }

    private fun assignNorth() {
        enter("cash", "৬০")
        val bakiButton = text(R.string.sample_use_baki, formatTaka(4000, bn)).performScrollTo().assertIsDisplayed()
        compose.captureSample("PV13", "payment-${currentLanguage()}")
        bakiButton.performClick()
        tap(R.string.sample_pick_customer)
        compose.onNodeWithTag("rahim-north").performScrollTo().performClick()
    }

    private fun debtExplanation() =
        compose.onNodeWithText(compose.activity.getString(R.string.sample_owes, Customer.NORTH.label, formatTaka(4000, bn)))

    private fun assertSummary() {
        compose.onNodeWithText(SAMPLE_PRODUCT).assertExists()
        text(R.string.sample_packet_count, formatCount(1, bn)).assertExists()
        compose.onNodeWithText(Customer.NORTH.label).assertExists()
        for (amount in listOf(10_000L, 6_000L, 4_000L)) {
            compose.onAllNodes(hasText(formatTaka(amount, bn))).assertCountEquals(1)
        }
    }

    private fun switchSaleLanguage() {
        val other = if (bn) "en" else "bn"
        text(R.string.change_language, compose.activity.getString(R.string.switch_language))
            .performScrollTo()
            .performClick()
        waitForLanguage(other, if (other == "en") "Cancel sale" else "বিক্রি বাতিল করুন")
    }

    private fun verifyAccessibilityFocus() {
        val automation = InstrumentationRegistry.getInstrumentation().uiAutomation
        val label = compose.activity.getString(R.string.sample_confirm)

        // Compose may expose the label as a child of the clickable accessibility node.
        fun findButton(
            node: AccessibilityNodeInfo?,
            button: AccessibilityNodeInfo? = null,
        ): AccessibilityNodeInfo? {
            if (node == null || node.packageName != compose.activity.packageName) return null
            val current = if (node.isClickable && node.isEnabled && node.isVisibleToUser) node else button
            if (node.text?.toString() == label || node.contentDescription?.toString() == label) return current
            for (index in 0 until node.childCount) {
                findButton(node.getChild(index), current)?.let { return it }
            }
            return null
        }

        val previous = automation.serviceInfo
        try {
            // Opt-in on the disposable emulator. Only change this test service during the check.
            automation.serviceInfo =
                automation.serviceInfo.apply {
                    flags = flags or AccessibilityServiceInfo.FLAG_REQUEST_TOUCH_EXPLORATION_MODE
                }
            compose.waitUntil(TIMEOUT_MS) { findButton(automation.rootInActiveWindow) != null }
            compose.waitUntil(TIMEOUT_MS) {
                val button = findButton(automation.rootInActiveWindow)
                button != null && (button.isAccessibilityFocused || button.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS))
            }
        } finally {
            automation.serviceInfo = previous
        }
    }

    @Test
    fun quickActionsAreLabeledAndReturnWithoutChangingTheShop() {
        openShop()
        for (action in listOf(R.string.action_add_baki, R.string.action_receive_payment, R.string.action_add_stock)) {
            node(action).performScrollTo().assertHeightIsAtLeast(48.dp).performClick()
            waitFor(R.string.not_ready_message)
            pressBack()
            tab(R.string.tab_home).assertIsSelected()
        }
        unchanged()
    }

    @Test
    fun allocationIsExactAndCustomersAreSeparate() {
        val draft = Draft("১", "৬০.০১", "39.99", Customer.SOUTH)
        listOf("0", "-1", "1.1", "7", "1e3", "9999999999999").forEach {
            assertNull(draft.copy(quantity = it).validated(6))
        }
        listOf("-0.01", "60.001", "60.", "1,0", "1x", "9999999999999").forEach {
            assertNull(draft.copy(cashText = it).cash)
        }
        assertNull(draft.copy(customer = null).validated(6))
        assertNull(draft.copy(bakiText = "40").validated(6))
        assertEquals(10_000L, Draft("1", "100").validated(1)?.cash)
        val day = SampleDay(draft = draft, step = Step.REVIEW, lowExample = true)
        val saved = day.confirm(false).confirm(false)
        assertEquals(1, saved.sales.size)
        assertEquals(5, saved.remaining)
        assertEquals(0L, saved.balance(Customer.NORTH))
        assertEquals(3999L, saved.balance(Customer.SOUTH))
        assertEquals(saved.total, saved.cash + saved.baki)
        assertNull(saved.draft)
    }

    @Test
    fun invalidInputsPickerBackCancelAndFailureLeaveNoEffects() {
        openShop()
        tab(R.string.tab_sales).performClick()
        startSale()
        for (q in listOf("0", "০.৫")) {
            enter("packets", q)
            text(R.string.sample_quantity_error, formatCount(6, bn)).assertExists()
            node(R.string.sample_review).assertIsNotEnabled()
        }
        enter("packets", "১")
        for (amount in listOf("-1", "6x")) {
            enter("cash", amount)
            node(R.string.sample_cash_error).assertExists()
            node(R.string.sample_review).assertIsNotEnabled()
        }
        for (amount in listOf("৬০", "60")) {
            enter("cash", amount)
            text(R.string.sample_left, formatTaka(4000, bn)).performScrollTo().assertIsDisplayed()
            node(R.string.sample_review).assertIsNotEnabled()
        }
        text(R.string.sample_use_baki, formatTaka(4000, bn)).performScrollTo().assertIsDisplayed().performClick()
        node(R.string.sample_review).assertIsNotEnabled()
        tap(R.string.sample_pick_customer)
        Customer.entries.forEach { compose.onNodeWithText(it.label).assertExists() }
        pressBack()
        node(R.string.sample_review).assertIsNotEnabled()
        tap(R.string.sample_pick_customer)
        compose.onNodeWithTag("rahim-north").performScrollTo().performClick()
        for ((amount, error) in listOf("39.99" to R.string.sample_short, "৪০.০১" to R.string.sample_excess)) {
            enter("baki", amount)
            text(error, formatTaka(1, bn)).performScrollTo().assertIsDisplayed()
            node(R.string.sample_review).assertIsNotEnabled()
        }
        enter("baki", "40")
        tap(R.string.sample_review)
        assertSummary()
        tap(R.string.sample_cancel)
        tab(R.string.tab_sales).assertIsSelected()
        unchanged()
        startSale()
        assignNorth()
        tap(R.string.sample_review)
        tap(R.string.sample_fail)
        node(R.string.sample_failure).assertIsDisplayed()
        node(R.string.sample_saved).assertDoesNotExist()
        pressBack()
        node(R.string.sample_confirm).assertExists()
        tap(R.string.sample_cancel)
        unchanged()
    }

    private fun unchanged() {
        tab(R.string.tab_sales).performClick()
        node(R.string.sales_empty).assertExists()
        tab(R.string.tab_baki).performClick()
        compose.onAllNodes(hasText(formatTaka(0, bn))).assertCountEquals(2)
        tab(R.string.tab_stock).performClick()
        text(R.string.sample_packets, formatCount(6, bn)).assertExists()
        tab(R.string.tab_home).performClick()
        checkStartingShop(currentLanguage())
        node(R.string.sample_offline).assertExists()
    }

    private fun readInsights(
        total: Long,
        cash: Long,
        baki: Long,
    ) {
        tab(R.string.tab_more).performClick()
        tap(R.string.more_reports)

        fun amount(
            id: Int,
            value: Long,
        ) {
            compose.onNode(hasText(compose.activity.getString(id)) and hasText(formatTaka(value, bn))).assertExists()
        }
        amount(R.string.home_sales_today, total)
        amount(R.string.sample_cash, cash)
        amount(R.string.tab_baki, baki)
        tap(R.string.more_ask)
        compose.onNodeWithText("ajke koto sell hoise").assertExists()
        text(R.string.sample_answer, formatTaka(total, bn)).performScrollTo().assertIsDisplayed()
        if (total > 0) compose.captureSample("PV10", "insights-${currentLanguage()}")
        tap(R.string.more_ask)
        tap(R.string.more_reports)
    }

    @Test
    fun switchDuringSaleConfirmTwiceCheckAllTabsAndResetTwice() {
        openShop()
        readInsights(0, 0, 0)
        tab(R.string.tab_home).performClick()
        startSale()
        assignNorth()
        val original = currentLanguage()
        val packets = formatCount(1, bn)
        val rest = formatCount(40, bn)
        switchSaleLanguage()
        compose.onNodeWithTag("packets").assertTextContains(packets)
        compose.onNodeWithTag("cash").assertTextContains("৬০")
        compose.onNodeWithTag("baki").assertTextContains(rest)
        compose.onNodeWithText(Customer.NORTH.label).assertExists()
        tap(R.string.sample_review)
        assertSummary()
        debtExplanation().performScrollTo().assertIsDisplayed()
        compose.captureSample("PV10", "review-${currentLanguage()}")
        switchSaleLanguage()
        assertSummary()
        debtExplanation().performScrollTo().assertIsDisplayed()
        node(R.string.sample_confirm).performScrollTo()
        compose.captureSample("PV10", "confirm-$original")
        if (InstrumentationRegistry.getArguments().getString("focusPV11") == "true") {
            verifyAccessibilityFocus()
        }
        node(R.string.sample_confirm)
            .performScrollTo()
            .assertIsDisplayed()
            .assertIsEnabled()
            .assertHeightIsAtLeast(48.dp)
            .performSemanticsAction(SemanticsActions.OnClick) { click ->
                click()
                click()
            }
        node(R.string.sample_saved).assertExists()
        debtExplanation().assertDoesNotExist()
        assertSummary()
        text(R.string.sample_pending, formatCount(1, bn)).assertExists()
        compose.captureSample("PV10", "receipt-$original")
        tap(R.string.sample_done)
        tab(R.string.tab_home).assertIsSelected()
        compose.onNodeWithText(formatTaka(10_000, bn)).assertExists()
        compose.onNodeWithText(formatTaka(4000, bn)).assertExists()
        compose.onNodeWithText(formatCount(1, bn)).assertExists()
        node(R.string.home_sales_today).performScrollTo().assertIsDisplayed()
        compose.captureSample("PV10", "home-sold-$original")
        tab(R.string.tab_stock).performClick()
        text(R.string.sample_packets, formatCount(5, bn)).assertExists()
        node(R.string.sample_low).assertExists()
        node(R.string.sample_restore_stock).assertDoesNotExist()
        tab(R.string.tab_baki).performClick()
        compose.onNode(hasText(Customer.NORTH.label) and hasText(formatTaka(4000, bn))).assertExists()
        compose.onNode(hasText(Customer.SOUTH.label) and hasText(formatTaka(0, bn))).assertExists()
        readInsights(10_000, 6000, 4000)
        tab(R.string.tab_sales).performClick()
        assertSummary()
        tap(R.string.sample_sync_failure)
        text(R.string.sample_sync_error, formatCount(1, bn)).assertExists()
        tap(R.string.sample_retry)
        text(R.string.sample_pending, formatCount(1, bn)).assertExists()
        assertSummary()
        repeat(2) {
            tab(R.string.tab_more).performClick()
            tap(R.string.sample_reset)
            waitFor(R.string.home_sales_today)
            assertEquals(original, currentLanguage())
            unchanged()
            readInsights(0, 0, 0)
            tab(R.string.tab_home).performClick()
            tap(R.string.action_new_sale)
            node(R.string.sample_pick_product).assertExists()
            compose.onNodeWithText(Customer.NORTH.label).assertDoesNotExist()
            compose.onNodeWithTag("cash").assertDoesNotExist()
            pressBack()
        }
        assertTrue(compose.activity.databaseList().isEmpty())
    }
}
