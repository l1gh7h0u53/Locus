package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAbsoluteAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import kotlin.math.abs

/**
 * Material 3 Expressive spring physics tokens tuned specifically for smooth LTR <-> RTL
 * layout mirroring transitions (directional icons, text alignment glides, and slide offsets).
 */
object RtlMotionSpecs {
    /** Smooth no-bounce spatial spring for text alignment glides and directional container settles. */
    val SpatialSpringFloat = spring<Float>(
        dampingRatio = Spring.DampingRatioNoBouncy,
        stiffness = Spring.StiffnessMediumLow
    )

    /** Subtle low-bouncy expressive spring for directional icon mirroring (back arrows, chevrons). */
    val IconMirrorSpring = spring<Float>(
        dampingRatio = Spring.DampingRatioLowBouncy,
        stiffness = Spring.StiffnessMediumLow
    )

    /** Smooth effects spring for opacity cross-settles during layout direction flips. */
    val EffectsSpringFloat = spring<Float>(
        dampingRatio = Spring.DampingRatioNoBouncy,
        stiffness = Spring.StiffnessMedium
    )

    /** Spatial spring for RTL-aware horizontal screen and step slide transitions. */
    val SpatialSpringIntOffset = spring<IntOffset>(
        dampingRatio = Spring.DampingRatioNoBouncy,
        stiffness = Spring.StiffnessMediumLow
    )
}

/**
 * Computes the horizontal `scaleX` multiplier for a directional icon given an animated LTR-to-RTL
 * [progress] in `[0f, 1f]` (allowing slight spring overshoot).
 *
 * When [isAutoMirroredVector] is `true` (e.g., `Icons.AutoMirrored.Filled.ArrowBack`), Compose
 * automatically negates the vector's native X scale as soon as [isRtl] becomes `true`. Multiplying
 * by the target orientation sign cancels the instantaneous snap so the visual direction transitions
 * smoothly from `+1f` (LTR) through `0f` to `-1f` (RTL) without popping.
 *
 * @param progress Animated mirror progress (`0f` = LTR, `1f` = RTL).
 * @param isRtl Whether the current layout direction is Right-to-Left.
 * @param isAutoMirroredVector Whether the underlying vector asset already uses `autoMirrored = true`.
 * @return Effective `graphicsLayer.scaleX` multiplier to apply.
 */
fun computeRtlMirrorScaleX(
    progress: Float,
    isRtl: Boolean,
    isAutoMirroredVector: Boolean = true
): Float {
    val clamped = progress.coerceIn(-0.25f, 1.25f)
    val desiredVisualScale = 1f - 2f * clamped
    return if (isAutoMirroredVector) {
        desiredVisualScale * (if (isRtl) -1f else 1f)
    } else {
        desiredVisualScale
    }
}

/**
 * Maps an animated LTR-to-RTL [progress] (`0f..1f`) to a physical horizontal alignment bias
 * (`-1f` = physical Left in LTR, `+1f` = physical Right in RTL).
 *
 * @param progress Animated mirror progress (`0f` = LTR, `1f` = RTL).
 * @return Clamped physical horizontal bias in `[-1f, 1f]`.
 */
fun computeRtlAlignmentBias(progress: Float): Float {
    return (-1f + 2f * progress).coerceIn(-1f, 1f)
}

/**
 * Computes the RTL-aware horizontal entry offset for `slideInHorizontally` transitions.
 *
 * @param fullWidth Width of the animated container in pixels.
 * @param isRtl Whether the active layout direction is RTL.
 * @param forward `true` when navigating forward (start-to-end push), `false` for backward navigation.
 * @return Signed pixel X offset from which the entering content slides in.
 */
fun rtlDirectionalEnterOffset(
    fullWidth: Int,
    isRtl: Boolean,
    forward: Boolean = true
): Int {
    val directionSign = if (forward) 1 else -1
    val rtlSign = if (isRtl) -1 else 1
    return fullWidth * directionSign * rtlSign
}

/**
 * Computes the RTL-aware horizontal exit offset for `slideOutHorizontally` transitions.
 *
 * @param fullWidth Width of the animated container in pixels.
 * @param isRtl Whether the active layout direction is RTL.
 * @param forward `true` when navigating forward, `false` when navigating backward.
 * @return Signed pixel X offset toward which the exiting content slides out.
 */
fun rtlDirectionalExitOffset(
    fullWidth: Int,
    isRtl: Boolean,
    forward: Boolean = true
): Int {
    val directionSign = if (forward) -1 else 1
    val rtlSign = if (isRtl) -1 else 1
    return fullWidth * directionSign * rtlSign
}

/**
 * Remembers an animated progress float (`0f` in LTR, `1f` in RTL) driven by [RtlMotionSpecs.IconMirrorSpring].
 *
 * @param isRtl Active RTL layout flag; defaults to [LocalLayoutDirection].
 * @return Animated progress [State] interpolating between `0f` and `1f`.
 */
@Composable
fun rememberAnimatedRtlProgress(
    isRtl: Boolean = LocalLayoutDirection.current == LayoutDirection.Rtl
): State<Float> {
    return animateFloatAsState(
        targetValue = if (isRtl) 1f else 0f,
        animationSpec = RtlMotionSpecs.IconMirrorSpring,
        label = "RtlMirrorProgress"
    )
}

/**
 * Smoothly animates horizontal mirroring of directional icons (such as back arrows, chevrons,
 * backspace keys, and text-direction glyphs) whenever layout direction flips between LTR and RTL.
 *
 * Prevents Compose `AutoMirrored` icons from snapping in a single frame by compensating for the
 * instantaneous internal flip and spring-animating `scaleX`, subtle `scaleY` squash, and opacity
 * through the flip midpoint.
 *
 * @param isRtl Optional explicit RTL override; defaults to [LocalLayoutDirection].
 * @param isAutoMirroredVector Set `true` for `Icons.AutoMirrored.*` vectors, `false` otherwise.
 */
fun Modifier.animateRtlMirror(
    isRtl: Boolean? = null,
    isAutoMirroredVector: Boolean = true
): Modifier = composed {
    val effectiveRtl = isRtl ?: (LocalLayoutDirection.current == LayoutDirection.Rtl)
    val progress by animateFloatAsState(
        targetValue = if (effectiveRtl) 1f else 0f,
        animationSpec = RtlMotionSpecs.IconMirrorSpring,
        label = "RtlIconMirrorProgress"
    )
    val scaleXValue = computeRtlMirrorScaleX(
        progress = progress,
        isRtl = effectiveRtl,
        isAutoMirroredVector = isAutoMirroredVector
    )
    val visualMagnitude = abs(1f - 2f * progress).coerceIn(0f, 1f)
    val subtleScaleY = 1f - 0.10f * (1f - visualMagnitude)
    val subtleAlpha = 0.55f + 0.45f * visualMagnitude

    this.graphicsLayer {
        scaleX = scaleXValue
        scaleY = subtleScaleY
        alpha = subtleAlpha
    }
}

/**
 * Returns an [Alignment.Horizontal] that smoothly interpolates physical alignment between
 * Left (`-1f` in LTR) and Right (`+1f` in RTL) using [RtlMotionSpecs.SpatialSpringFloat].
 *
 * Ideal for `Column` headers, titles, and labels that should glide seamlessly across their
 * container when switching between LTR and RTL locales.
 *
 * @param isRtl Active RTL layout flag; defaults to [LocalLayoutDirection].
 * @return Animated physical [Alignment.Horizontal].
 */
@Composable
fun rememberAnimatedRtlHorizontalAlignment(
    isRtl: Boolean = LocalLayoutDirection.current == LayoutDirection.Rtl
): Alignment.Horizontal {
    val bias by animateFloatAsState(
        targetValue = if (isRtl) 1f else -1f,
        animationSpec = RtlMotionSpecs.SpatialSpringFloat,
        label = "RtlTextAlignmentBias"
    )
    return remember(bias) {
        BiasAbsoluteAlignment.Horizontal(bias.coerceIn(-1f, 1f))
    }
}

/**
 * Full-width container whose child content smoothly glides horizontally between physical Left
 * (LTR) and physical Right (RTL) when [isRtl] changes, animating text alignment transitions
 * without tearing or resetting inner state.
 *
 * @param modifier Optional [Modifier] applied to the outer full-width [Box].
 * @param isRtl Active RTL layout flag; defaults to [LocalLayoutDirection].
 * @param content Composable content aligned along the animated horizontal bias.
 */
@Composable
fun RtlAlignedTextBox(
    modifier: Modifier = Modifier,
    isRtl: Boolean = LocalLayoutDirection.current == LayoutDirection.Rtl,
    content: @Composable BoxScope.() -> Unit
) {
    val bias by animateFloatAsState(
        targetValue = if (isRtl) 1f else -1f,
        animationSpec = RtlMotionSpecs.SpatialSpringFloat,
        label = "RtlAlignedBoxBias"
    )
    val animatedAlignment = remember(bias) {
        BiasAbsoluteAlignment(horizontalBias = bias.coerceIn(-1f, 1f), verticalBias = 0f)
    }
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = animatedAlignment,
        content = content
    )
}

/**
 * Applies a subtle spring-based horizontal settle and opacity glide whenever [LocalLayoutDirection]
 * (or [isRtl]) flips at runtime, softening abrupt LTR <-> RTL re-alignments for multi-line text,
 * rows, and list items without triggering on initial composition.
 *
 * @param isRtl Optional explicit RTL override; defaults to [LocalLayoutDirection].
 * @param shiftDistance Initial directional offset distance applied on direction change.
 */
fun Modifier.animateRtlDirectionSlide(
    isRtl: Boolean? = null,
    shiftDistance: Dp = 18.dp
): Modifier = composed {
    val effectiveRtl = isRtl ?: (LocalLayoutDirection.current == LayoutDirection.Rtl)
    val density = LocalDensity.current
    val shiftPx = remember(shiftDistance, density) { with(density) { shiftDistance.toPx() } }

    var previousRtl by remember { mutableStateOf(effectiveRtl) }
    val offsetX = remember { Animatable(0f) }
    val alphaAnim = remember { Animatable(1f) }

    LaunchedEffect(effectiveRtl, shiftPx) {
        if (previousRtl != effectiveRtl) {
            // Start slightly toward the previous layout side and spring smoothly to the new alignment
            offsetX.snapTo(if (effectiveRtl) -shiftPx else shiftPx)
            alphaAnim.snapTo(0.68f)
            previousRtl = effectiveRtl
            launch {
                offsetX.animateTo(
                    targetValue = 0f,
                    animationSpec = RtlMotionSpecs.SpatialSpringFloat
                )
            }
            launch {
                alphaAnim.animateTo(
                    targetValue = 1f,
                    animationSpec = RtlMotionSpecs.EffectsSpringFloat
                )
            }
        }
    }

    this.graphicsLayer {
        translationX = offsetX.value
        alpha = alphaAnim.value
    }
}
