package io.github.mayerdoacoder.hisab.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.mayerdoacoder.hisab.R
import io.github.mayerdoacoder.hisab.ui.theme.HisabText
import io.github.mayerdoacoder.hisab.ui.theme.KhataRed
import io.github.mayerdoacoder.hisab.ui.theme.KhataSpine
import io.github.mayerdoacoder.hisab.ui.theme.KhataThread

// The smallest comfortable touch target (§10.1). Do not go below it.
private val ButtonHeight = 48.dp
private val ButtonPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)

/** The main action on a screen. It sinks when pressed, in addition to the Material ripple. */
@Composable
internal fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    @DrawableRes icon: Int? = null,
) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().heightIn(min = ButtonHeight),
        enabled = enabled,
        shape = MaterialTheme.shapes.medium,
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 3.dp, pressedElevation = 0.dp),
        contentPadding = ButtonPadding,
    ) {
        ButtonContent(text, icon)
    }
}

@Composable
internal fun SecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    @DrawableRes icon: Int? = null,
) {
    FilledTonalButton(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().heightIn(min = ButtonHeight),
        shape = MaterialTheme.shapes.medium,
        elevation = ButtonDefaults.filledTonalButtonElevation(defaultElevation = 1.dp, pressedElevation = 0.dp),
        contentPadding = ButtonPadding,
    ) {
        ButtonContent(text, icon)
    }
}

@Composable
private fun ButtonContent(
    text: String,
    @DrawableRes icon: Int?,
) {
    if (icon != null) {
        Icon(painterResource(icon), contentDescription = null, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(8.dp))
    }
    HisabText(text, style = MaterialTheme.typography.labelLarge)
}

/** The red, thread-bound ledger cover. Use it once per screen for what matters most. */
@Composable
internal fun KhataCover(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val body: @Composable () -> Unit = {
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .drawBehind {
                        val spine = 14.dp.toPx()
                        val thread = spine + 8.dp.toPx()
                        drawRect(KhataSpine, size = Size(spine, size.height))
                        // Stitch by stitch, because Android 8 draws a dashed line as a solid one.
                        var top = 14.dp.toPx()
                        while (top + 9.dp.toPx() < size.height - 8.dp.toPx()) {
                            drawLine(
                                color = KhataThread,
                                start = Offset(thread, top),
                                end = Offset(thread, top + 9.dp.toPx()),
                                strokeWidth = 2.dp.toPx(),
                                cap = StrokeCap.Round,
                            )
                            top += 17.dp.toPx()
                        }
                    }.padding(start = 36.dp, top = 14.dp, end = 16.dp, bottom = 14.dp),
            content = content,
        )
    }
    val shape = MaterialTheme.shapes.large
    if (onClick == null) {
        Surface(
            modifier = modifier.fillMaxWidth(),
            shape = shape,
            color = KhataRed,
            contentColor = Color.White,
            shadowElevation = 3.dp,
            content = body,
        )
    } else {
        Surface(
            onClick = onClick,
            modifier = modifier.fillMaxWidth(),
            shape = shape,
            color = KhataRed,
            contentColor = Color.White,
            shadowElevation = 3.dp,
            content = body,
        )
    }
}

/** Keep the illustrative print clear of text and leave the full line for large type. */
@Composable
internal fun ShopCoverRow(content: @Composable ColumnScope.() -> Unit) {
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val showShop = maxWidth >= 238.dp && LocalDensity.current.fontScale <= 1.15f
        val printWidth = minOf(maxWidth * 0.41f, 128.dp)
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f), content = content)
            if (showShop) {
                Spacer(Modifier.width(8.dp))
                Image(
                    painter = painterResource(R.drawable.khata_shop),
                    contentDescription = null,
                    modifier = Modifier.width(printWidth),
                )
            }
        }
    }
}

/** An amount or count. It shrinks to stay on one line, because a number split in two is easy to misread. */
@Composable
internal fun Figure(
    text: String,
    style: TextStyle,
) {
    // Keep the full line height so cards side by side match when only one figure shrinks.
    val lineHeight = with(LocalDensity.current) { style.lineHeight.toDp() }
    HisabText(
        text,
        modifier = Modifier.height(lineHeight).wrapContentHeight(),
        style = style,
        maxLines = 1,
        softWrap = false,
        autoSize = TextAutoSize.StepBased(minFontSize = 12.sp, maxFontSize = style.fontSize),
    )
}

/** A tappable figure with its label above, so neighboring figures line up. */
@Composable
internal fun SummaryCard(
    label: String,
    value: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = MaterialTheme.shapes.large,
        colors =
            CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                contentColor = MaterialTheme.colorScheme.onSurface,
            ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp, pressedElevation = 0.dp),
    ) {
        Column(Modifier.padding(horizontal = 16.dp, vertical = 10.dp)) {
            HisabText(
                label,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Figure(value, MaterialTheme.typography.headlineMedium)
        }
    }
}

/** A short fact the operator must keep in mind, such as working with sample data. */
@Composable
internal fun NoticeBand(
    text: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.tertiaryContainer,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(painterResource(R.drawable.ic_info), contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            HisabText(text, style = MaterialTheme.typography.labelMedium)
        }
    }
}
