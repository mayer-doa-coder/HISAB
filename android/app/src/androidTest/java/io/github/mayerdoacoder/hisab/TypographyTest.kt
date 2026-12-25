package io.github.mayerdoacoder.hisab

import androidx.activity.compose.setContent
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.font.FontFamily
import io.github.mayerdoacoder.hisab.ui.TypographySample
import io.github.mayerdoacoder.hisab.ui.theme.Merriweather
import io.github.mayerdoacoder.hisab.ui.theme.NotoSansBengali
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Rule
import org.junit.Test

class TypographyTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun mixedProductAndAmountsKeepTheirDigitsAndFonts() {
        compose.runOnUiThread { compose.activity.setContent { TypographySample() } }
        checkLayout("চা Premium 100g", latinStart = 3)
        checkLayout("৳১০০", latinStart = null)
        checkLayout("৳100", latinStart = 1)
        compose.captureSample("PV02", "pv02")
    }

    private fun checkLayout(
        text: String,
        latinStart: Int?,
    ) {
        val layouts = mutableListOf<TextLayoutResult>()
        compose
            .onNodeWithText(text)
            .assertIsDisplayed()
            .performSemanticsAction(SemanticsActions.GetTextLayoutResult) { it(layouts) }
        val layout = layouts.single()
        assertFalse("Overflow in $text", layout.hasVisualOverflow)
        val input = layout.layoutInput
        assertEquals(text, input.text.text)
        assertEquals(NotoSansBengali, input.style.fontFamily)
        for (offset in text.indices) {
            val span = input.text.spanStyles.lastOrNull { offset in it.start until it.end }
            val expected: FontFamily = if (latinStart != null && offset >= latinStart) Merriweather else NotoSansBengali
            assertEquals("Wrong font at $offset in $text", expected, span?.item?.fontFamily ?: input.style.fontFamily)
        }
    }
}
