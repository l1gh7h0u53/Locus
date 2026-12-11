package com.example.adaptive

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import androidx.window.layout.FoldingFeature
import androidx.window.layout.WindowInfoTracker
import androidx.window.layout.WindowLayoutInfo
import com.example.shared.FoldOrientation
import com.example.shared.FoldingFeatureInfo
import kotlinx.coroutines.flow.map

/**
 * =========================================================================================
 * FEATURE: Jetpack WindowManager Hinge & Posture Observer (FoldStateAdapter)
 * =========================================================================================
 *
 * Description:
 * Bridges Android Jetpack WindowManager [WindowInfoTracker] display features into platform-neutral
 * [FoldingFeatureInfo] snapshots consumed by [com.example.shared.AdaptiveLayoutPolicy].
 * Automatically observes [WindowLayoutInfo] across configuration changes and foldable hinge angle
 * transitions while remaining lifecycle-safe and unit-testable.
 * =========================================================================================
 */
object FoldStateAdapter {

    /**
     * Converts a Jetpack WindowManager [WindowLayoutInfo] snapshot into the first relevant
     * [FoldingFeatureInfo] using the supplied pixel-to-dp [density] scale.
     *
     * @param layoutInfo Active [WindowLayoutInfo] emitted by [WindowInfoTracker].
     * @param density Screen density multiplier (`LocalDensity.current.density`).
     * @return Mapped [FoldingFeatureInfo], or `null` if no [FoldingFeature] is present.
     */
    fun extractPrimaryFoldingFeature(
        layoutInfo: WindowLayoutInfo,
        density: Float
    ): FoldingFeatureInfo? {
        val feature = layoutInfo.displayFeatures
            .filterIsInstance<FoldingFeature>()
            .firstOrNull() ?: return null

        val orientation = when (feature.orientation) {
            FoldingFeature.Orientation.HORIZONTAL -> FoldOrientation.HORIZONTAL
            else -> FoldOrientation.VERTICAL
        }

        return toFoldingFeatureInfo(
            orientation = orientation,
            isSeparating = feature.isSeparating,
            isHalfOpened = feature.state == FoldingFeature.State.HALF_OPENED,
            boundsLeftPx = feature.bounds.left,
            boundsTopPx = feature.bounds.top,
            boundsWidthPx = feature.bounds.width(),
            boundsHeightPx = feature.bounds.height(),
            density = density
        )
    }

    /**
     * Pure pixel-to-dp mapper translating raw fold bounds and posture flags into [FoldingFeatureInfo].
     *
     * @param orientation Detected fold axis ([FoldOrientation.HORIZONTAL] or [FoldOrientation.VERTICAL]).
     * @param isSeparating True when the hinge/fold physically or logically splits the display.
     * @param isHalfOpened True when the fold angle corresponds to `HALF_OPENED`.
     * @param boundsLeftPx Left coordinate in pixels relative to the host window.
     * @param boundsTopPx Top coordinate in pixels relative to the host window.
     * @param boundsWidthPx Width of the hinge or crease in pixels.
     * @param boundsHeightPx Height of the hinge or crease in pixels.
     * @param density Current screen density scale (`dp = px / density`).
     * @return Normalized [FoldingFeatureInfo] in density-independent pixels.
     */
    fun toFoldingFeatureInfo(
        orientation: FoldOrientation,
        isSeparating: Boolean,
        isHalfOpened: Boolean,
        boundsLeftPx: Int,
        boundsTopPx: Int,
        boundsWidthPx: Int,
        boundsHeightPx: Int,
        density: Float
    ): FoldingFeatureInfo {
        val safeDensity = if (density.isFinite() && density > 0f) density else 1f
        return FoldingFeatureInfo(
            orientation = orientation,
            isSeparating = isSeparating,
            isHalfOpened = isHalfOpened,
            boundsLeftDp = boundsLeftPx / safeDensity,
            boundsTopDp = boundsTopPx / safeDensity,
            boundsWidthDp = boundsWidthPx.coerceAtLeast(0) / safeDensity,
            boundsHeightDp = boundsHeightPx.coerceAtLeast(0) / safeDensity
        )
    }

    /**
     * Unwraps a Compose [Context] chain to locate its hosting [Activity], or `null` in non-Activity hosts.
     */
    tailrec fun Context.findActivityOrNull(): Activity? = when (this) {
        is Activity -> this
        is ContextWrapper -> baseContext.findActivityOrNull()
        else -> null
    }
}

/**
 * Lifecycle-aware Compose helper observing [WindowInfoTracker.windowLayoutInfo] for the active
 * host [Activity] and returning the current [FoldingFeatureInfo] (or `null` on flat devices).
 *
 * @param override Optional explicit [FoldingFeatureInfo] used in previews or Robolectric tests;
 *   when non-null, skips live [WindowInfoTracker] collection and returns [override] directly.
 * @return Active [FoldingFeatureInfo] snapshot, or `null` when unfolded/flat.
 */
@Composable
fun rememberFoldingFeatureInfo(
    override: FoldingFeatureInfo? = null
): FoldingFeatureInfo? {
    if (override != null) return override

    val context = LocalContext.current
    val density = LocalDensity.current.density
    val activity = with(FoldStateAdapter) { context.findActivityOrNull() }

    val liveFeature by produceState<FoldingFeatureInfo?>(
        initialValue = null,
        key1 = activity,
        key2 = density
    ) {
        if (activity == null) {
            value = null
            return@produceState
        }
        val tracker = WindowInfoTracker.getOrCreate(activity)
        val layoutFlow = tracker.windowLayoutInfo(activity)
            .map { info -> FoldStateAdapter.extractPrimaryFoldingFeature(info, density) }

        val lifecycleOwner = activity as? LifecycleOwner
        if (lifecycleOwner != null) {
            lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                layoutFlow.collect { mapped -> value = mapped }
            }
        } else {
            layoutFlow.collect { mapped -> value = mapped }
        }
    }

    return liveFeature
}
