package io.github.mayerdoacoder.hisab.ui.theme

import androidx.annotation.FontRes
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import io.github.mayerdoacoder.hisab.R

@OptIn(ExperimentalTextApi::class)
private fun variableFamily(
    @FontRes resource: Int,
): FontFamily =
    FontFamily(
        listOf(FontWeight.Normal, FontWeight.Medium, FontWeight.SemiBold, FontWeight.Bold).map { weight ->
            Font(
                resId = resource,
                weight = weight,
                variationSettings = FontVariation.Settings(FontVariation.weight(weight.weight)),
            )
        },
    )

internal val NotoSansBengali = variableFamily(R.font.noto_sans_bengali)
internal val Merriweather = variableFamily(R.font.merriweather)

// Preserve source text and digit scripts. Keep Bengali clusters, joiners and ৳ in Noto.
private val latinRun = Regex("""[\p{sc=Latin}0-9]+(?:[ .,'’:/-][\p{sc=Latin}0-9]+)*""")

internal fun styledText(text: String): AnnotatedString {
    val builder = AnnotatedString.Builder(text)
    for (run in latinRun.findAll(text)) {
        builder.addStyle(SpanStyle(fontFamily = Merriweather), run.range.first, run.range.last + 1)
    }
    return builder.toAnnotatedString()
}

@Composable
internal fun HisabText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    softWrap: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip,
    autoSize: TextAutoSize? = null,
    style: TextStyle = LocalTextStyle.current,
) {
    Text(
        text = remember(text) { styledText(text) },
        modifier = modifier,
        color = color,
        fontFamily = NotoSansBengali,
        softWrap = softWrap,
        maxLines = maxLines,
        overflow = overflow,
        autoSize = autoSize,
        style = style,
    )
}
