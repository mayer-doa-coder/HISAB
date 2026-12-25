package io.github.mayerdoacoder.hisab

import android.view.KeyEvent
import androidx.annotation.StringRes
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isSelectable
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.lifecycle.Lifecycle
import androidx.test.platform.app.InstrumentationRegistry
import io.github.mayerdoacoder.hisab.domain.formatCount
import io.github.mayerdoacoder.hisab.preview.SAMPLE_PRODUCT
import io.github.mayerdoacoder.hisab.ui.setup.CONNECTING_MS
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

/** The instrumentation target is the isolated preview. No enrollment or network is required. */
abstract class ShopTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    protected fun node(
        @StringRes id: Int,
    ) = compose.onNodeWithText(compose.activity.getString(id))

    protected fun tab(
        @StringRes id: Int,
    ) = compose.onNode(hasText(compose.activity.getString(id)) and isSelectable())

    protected fun waitFor(
        @StringRes id: Int,
    ) {
        val label = hasText(compose.activity.getString(id))
        compose.waitUntil(TIMEOUT_MS) { compose.onAllNodes(label).fetchSemanticsNodes().isNotEmpty() }
    }

    protected fun pressBack() {
        compose.waitForIdle()
        InstrumentationRegistry.getInstrumentation().sendKeyDownUpSync(KeyEvent.KEYCODE_BACK)
    }

    protected fun interruptSetup() {
        node(R.string.sample_notice).assertIsDisplayed()
        node(R.string.setup_start).performClick()
        node(R.string.sample_notice).assertIsDisplayed()
        // Advance the simulated connection delay without relying on emulator wall time.
        compose.mainClock.advanceTimeBy(CONNECTING_MS)
        waitFor(R.string.setup_retry)
        node(R.string.sample_notice).assertIsDisplayed()
    }

    protected fun retrySetup() {
        node(R.string.setup_retry).performClick()
        compose.mainClock.advanceTimeBy(CONNECTING_MS)
        waitFor(R.string.home_sales_today)
    }

    protected fun openShop() {
        interruptSetup()
        retrySetup()
    }

    protected fun currentLanguage(): String {
        val locales = compose.activity.resources.configuration.locales
        return locales[0].language
    }

    protected fun waitForLanguage(
        language: String,
        visibleText: String,
    ) {
        compose.waitUntil(TIMEOUT_MS) {
            compose.onAllNodes(hasText(visibleText)).fetchSemanticsNodes().isNotEmpty()
        }
        assertEquals(language, currentLanguage())
    }

    protected fun checkStartingShop(language: String) {
        node(R.string.sample_shop_name).assertIsDisplayed()
        node(R.string.sample_notice).assertIsDisplayed()
        tab(R.string.tab_home).assertIsSelected()
        val zero = if (language == "bn") "০" else "0"
        compose.onAllNodes(hasText("৳$zero")).assertCountEquals(2)
        compose.onNodeWithText(zero).performScrollTo().assertIsDisplayed()
    }

    companion object {
        const val TIMEOUT_MS = 15_000L
    }
}

class SetupNavigationTest : ShopTest() {
    @Test
    fun switchingLanguagesPreservesRetryShopTabAndTotals() {
        val original = currentLanguage()
        val other = if (original == "bn") "en" else "bn"
        val originalShop = compose.activity.getString(R.string.sample_shop_name)
        compose.captureSample("PV13", "setup-$original")
        interruptSetup()
        node(R.string.switch_language).performScrollTo().performClick()
        waitForLanguage(other, if (other == "en") "Try again" else "আবার চেষ্টা করুন")
        compose.captureSample("PV13", "retry-$other")
        node(R.string.setup_offline_after).performScrollTo().assertIsDisplayed()
        node(R.string.setup_retry).assertIsDisplayed()
        retrySetup()
        checkStartingShop(other)
        compose.captureSample("PV05", "home-$other")

        tab(R.string.tab_more).performClick()
        val target = compose.activity.getString(R.string.switch_language)
        val action = compose.activity.getString(R.string.change_language, target)
        compose.onNodeWithText(action).performScrollTo().performClick()
        waitForLanguage(original, originalShop)
        tab(R.string.tab_more).assertIsSelected()
        node(R.string.more_settings).assertExists()
        pressBack()
        checkStartingShop(original)
    }

    private fun checkPackets(count: Int) {
        val number = formatCount(count, currentLanguage() == "bn")
        compose.onNodeWithText(compose.activity.getString(R.string.sample_packets, number)).performScrollTo().assertIsDisplayed()
    }

    @Test
    fun resetTwiceRestoresTheSampleShopWithoutChangingLanguage() {
        assertEquals("io.github.mayerdoacoder.hisab.preview", compose.activity.packageName)
        val language = currentLanguage()
        openShop()
        checkStartingShop(language)
        tab(R.string.tab_baki).performClick()
        compose.onNodeWithText("Rahim · North").assertIsDisplayed()
        compose.onNodeWithText("Rahim · South").assertIsDisplayed()
        compose.captureSample("PV05", "baki-$language")
        tab(R.string.tab_stock).performClick()
        compose.onNodeWithText(SAMPLE_PRODUCT).assertIsDisplayed()
        checkPackets(6)
        compose.captureSample("PV05", "stock-$language")
        node(R.string.sample_try_low).performScrollTo().performClick()
        checkPackets(5)
        compose.activityRule.scenario.recreate()
        waitFor(R.string.sample_restore_stock)
        checkPackets(5)
        tab(R.string.tab_home).performClick()
        compose.onNodeWithText(formatCount(1, language == "bn")).performScrollTo().assertIsDisplayed()

        repeat(2) {
            tab(R.string.tab_more).performClick()
            node(R.string.sample_reset).performScrollTo().assertIsDisplayed()
            if (it == 0) compose.captureSample("PV05", "reset-$language")
            node(R.string.sample_reset).performScrollTo().performClick()
            waitFor(R.string.home_sales_today)
            assertEquals(language, currentLanguage())
            checkStartingShop(language)
            tab(R.string.tab_stock).performClick()
            checkPackets(6)
        }
        assertTrue("Preview created a database", compose.activity.databaseList().isEmpty())
    }

    @Test
    fun interruptedSetupKeepsTheShopClosedAfterRecreation() {
        interruptSetup()
        node(R.string.setup_interrupted).assertIsDisplayed()
        node(R.string.home_sales_today).assertDoesNotExist()

        compose.activityRule.scenario.recreate()
        waitFor(R.string.setup_interrupted)
        node(R.string.home_sales_today).assertDoesNotExist()
    }

    @Test
    fun everyTabOpensAndBackReturnsHome() {
        openShop()
        mapOf(
            R.string.tab_sales to R.string.sales_empty,
            R.string.tab_baki to R.string.sample_customers,
            R.string.tab_stock to R.string.sample_try_low,
            R.string.tab_more to R.string.more_reports,
        ).forEach { (tab, message) ->
            tab(tab).performClick()
            tab(tab).assertIsSelected()
            node(message).performScrollTo().assertIsDisplayed()
            node(R.string.sample_notice).assertIsDisplayed()
        }
        pressBack()
        tab(R.string.tab_home).assertIsSelected()
    }

    @Test
    fun taskSurvivesRecreationAndReturnsToItsTab() {
        openShop()
        tab(R.string.tab_baki).performClick()
        node(R.string.action_receive_payment).performScrollTo().performClick()
        waitFor(R.string.not_ready_message)
        node(R.string.sample_notice).assertIsDisplayed()

        compose.activityRule.scenario.recreate()
        waitFor(R.string.not_ready_message)
        pressBack()
        tab(R.string.tab_baki).assertIsSelected()
    }

    @Test
    fun leavingClosesTheShop() {
        openShop()
        tab(R.string.tab_more).performClick()
        node(R.string.leave_shop).performScrollTo().performClick()
        waitFor(R.string.setup_start)
        node(R.string.tab_home).assertDoesNotExist()
    }

    @Test
    fun backOnHomeLeavesTheApp() {
        openShop()
        pressBack()
        compose.waitUntil(TIMEOUT_MS) {
            compose.activityRule.scenario.state < Lifecycle.State.RESUMED
        }
    }
}
