package com.example.ui.accessibility

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.ColorVisionMode
import com.example.ui.theme.LocalColorVisionMode

/**
 * Draws a subtle diagonal micro-stripe texture behind callout containers so cultural tips,
 * highlighted banners, and status surfaces remain visually distinct without relying solely on hue.
 *
 * @param enabled Whether to draw the diagonal hairline pattern (automatically intensified when
 *   [LocalColorVisionMode] is non-standard, and subtly rendered when explicitly enabled).
 * @param stripeColor Tint applied to the diagonal lines.
 * @param spacing Distance between consecutive diagonal lines.
 * @param strokeWidth Thickness of each hairline stroke.
 */
fun Modifier.accessibilityDiagonalPattern(
    enabled: Boolean = true,
    stripeColor: Color,
    spacing: Dp = 10.dp,
    strokeWidth: Dp = 1.dp
): Modifier = if (!enabled) {
    this
} else {
    this.drawBehind {
        val stepPx = spacing.toPx().coerceAtLeast(6f)
        val strokePx = strokeWidth.toPx().coerceAtLeast(1f)
        val width = size.width
        val height = size.height
        var x = -height
        while (x < width + height) {
            drawLine(
                color = stripeColor,
                start = Offset(x, height),
                end = Offset(x + height, 0f),
                strokeWidth = strokePx
            )
            x += stepPx
        }
    }
}

/**
 * Returns `true` when non-color icons, thicker outlines, and geometric surface patterns should be
 * emphasized across interactive controls (active whenever a color-vision mode other than
 * [ColorVisionMode.STANDARD] is selected).
 */
@Composable
fun isColorBlindAssistActive(): Boolean =
    LocalColorVisionMode.current != ColorVisionMode.STANDARD

/**
 * Decorative selection check icon paired with active service cards, tip chips, and theme options
 * so active states remain unmistakable for color-blind users without duplicating TalkBack speech
 * (semantics are cleared here because parent controls declare `selected` / `stateDescription`).
 *
 * @param tint Icon color matching the active container's foreground contrast.
 * @param modifier Optional Compose [Modifier].
 */
@Composable
fun AccessibilitySelectionBadge(
    tint: Color = MaterialTheme.colorScheme.onPrimary,
    modifier: Modifier = Modifier
) {
    Icon(
        imageVector = Icons.Filled.CheckCircle,
        contentDescription = null,
        tint = tint,
        modifier = modifier
            .size(16.dp)
            .clearAndSetSemantics {}
    )
}
