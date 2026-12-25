package io.github.mayerdoacoder.hisab

import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.assertHeightIsAtLeast
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import io.github.mayerdoacoder.hisab.preview.Customer
import io.github.mayerdoacoder.hisab.preview.SaleSummary
import io.github.mayerdoacoder.hisab.preview.SampleSale
import io.github.mayerdoacoder.hisab.ui.components.PrimaryButton
import io.github.mayerdoacoder.hisab.ui.shop.ScreenColumn
import io.github.mayerdoacoder.hisab.ui.theme.HisabTheme
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class CompactReviewTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun longProductWrapsAndConfirmationRemainsReachable() {
        val name = "চা Premium Special Edition 100g"
        var tapped = false
        compose.runOnUiThread {
            compose.activity.setContent {
                CompositionLocalProvider(LocalDensity provides Density(LocalDensity.current.density, 2f)) {
                    HisabTheme {
                        Box(Modifier.size(320.dp, 480.dp)) {
                            ScreenColumn {
                                SaleSummary(SampleSale(1, 6000, 4000, Customer.NORTH), name)
                                PrimaryButton(stringResource(R.string.sample_confirm), { tapped = true }, icon = R.drawable.ic_check)
                            }
                        }
                    }
                }
            }
        }
        val layouts = mutableListOf<TextLayoutResult>()
        compose.onNodeWithText(name).assertIsDisplayed().performSemanticsAction(SemanticsActions.GetTextLayoutResult) { it(layouts) }
        assertTrue(layouts.single().lineCount > 1)
        assertFalse(layouts.single().hasVisualOverflow)
        compose
            .onNodeWithText(compose.activity.getString(R.string.sample_confirm))
            .performScrollTo()
            .assertIsDisplayed()
            .assertHeightIsAtLeast(48.dp)
            .performClick()
        compose.runOnIdle { assertTrue(tapped) }
    }
}
