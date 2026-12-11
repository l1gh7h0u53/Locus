package com.example.shared

import kotlin.math.max

/**
 * Top-level pane arrangement resolved from current window dimensions.
 */
enum class WindowPaneMode {
    /** Compact vertical single-column layout (`<= 840dp` or Senior Accessibility Mode). */
    SINGLE_PANE,

    /** Side-by-side two-pane tablet/desktop dashboard (`> 840dp`). */
    TWO_PANE
}

/**
 * Granular responsive posture inside [AdaptiveLayoutPolicy] for single-pane and two-pane Tablet Mode.
 */
enum class TabletTwoPanePosture {
    /** Phone or Senior-mode single-column layout. */
    SINGLE_PANE,

    /** Narrower two-pane split tuned for portrait tablets (`840dp < width <= height`). */
    PORTRAIT_TWO_PANE,

    /** Wide two-pane split with 3-column service grid tuned for landscape tablets and desktop windows. */
    LANDSCAPE_TWO_PANE
}

/**
 * Physical orientation of a hardware fold or hinge detected by Jetpack WindowManager.
 */
enum class FoldOrientation {
    /** Horizontal fold dividing the window into top and bottom panes (Tabletop mode). */
    HORIZONTAL,

    /** Vertical fold dividing the window into start and end panes (Book mode). */
    VERTICAL
}

/**
 * Multiplatform snapshot of a physical hinge or fold feature expressed in dp coordinates relative
 * to the host application window.
 *
 * @property orientation Physical hinge axis ([FoldOrientation.HORIZONTAL] or [FoldOrientation.VERTICAL]).
 * @property isSeparating True when the hinge or fold physically or visually separates the display area.
 * @property isHalfOpened True when the device hinge angle is in the half-opened posture.
 * @property boundsLeftDp Left coordinate of the hinge/fold bounding rectangle in dp.
 * @property boundsTopDp Top coordinate of the hinge/fold bounding rectangle in dp.
 * @property boundsWidthDp Physical width of the hinge/fold bounding rectangle in dp.
 * @property boundsHeightDp Physical height of the hinge/fold bounding rectangle in dp.
 */
data class FoldingFeatureInfo(
    val orientation: FoldOrientation,
    val isSeparating: Boolean,
    val isHalfOpened: Boolean,
    val boundsLeftDp: Float,
    val boundsTopDp: Float,
    val boundsWidthDp: Float,
    val boundsHeightDp: Float
)

/**
 * Hinge-aware foldable posture resolved for the current window.
 */
enum class FoldablePosture {
    /** Flat, unfolded, or non-foldable device geometry. */
    NONE,

    /** Horizontal half-opened/separating fold: readout on top, interactive controls below hinge. */
    TABLETOP,

    /** Vertical half-opened/separating fold: readout on start pane, interactive controls on end pane. */
    BOOK
}

/**
 * Pure multiplatform layout metrics computed from container width, height, and optional hardware
 * [FoldingFeatureInfo] in density-independent pixels (dp). Consumed by the Android Compose UI layer
 * to drive two-pane tablet and hinge-aware foldable transitions cleanly.
 *
 * @property paneMode Single-pane vs two-pane layout classification.
 * @property posture Portrait or landscape tablet arrangement inside [AdaptiveLayoutPolicy].
 * @property isTwoPaneTablet True when the two-pane calculator dashboard should be active.
 * @property leftPaneWeight Fractional width assigned to the summary/advice pane in two-pane mode.
 * @property paneGapDp Horizontal spacing in dp between left and right panes.
 * @property cardPaddingDp Inner card padding in dp tuned for the active window size.
 * @property serviceColumns Column count for the tablet service category grid (2 portrait, 3 landscape).
 * @property keypadButtonHeightDp Target key height in dp for the tablet tactile numeric keypad.
 * @property maxDashboardWidthDp Optional maximum dashboard width cap in dp (null on compact screens).
 * @property foldablePosture Active hinge posture ([FoldablePosture.TABLETOP], [FoldablePosture.BOOK], or [FoldablePosture.NONE]).
 * @property hingeTopDp Top hinge offset in dp for [FoldablePosture.TABLETOP] placement.
 * @property hingeStartDp Left hinge offset in dp for [FoldablePosture.BOOK] placement.
 * @property hingeGapDp Safe clearance gap in dp (at least [MIN_HINGE_CLEARANCE_DP]) spanning the physical crease/hinge.
 * @property primaryPaneWeight Fractional size of the readout pane before the hinge (top in tabletop, physical left in book).
 */
data class AdaptiveWindowMetrics(
    val paneMode: WindowPaneMode,
    val posture: TabletTwoPanePosture,
    val isTwoPaneTablet: Boolean,
    val leftPaneWeight: Float,
    val paneGapDp: Float,
    val cardPaddingDp: Float,
    val serviceColumns: Int,
    val keypadButtonHeightDp: Float,
    val maxDashboardWidthDp: Float?,
    val foldablePosture: FoldablePosture = FoldablePosture.NONE,
    val hingeTopDp: Float = 0f,
    val hingeStartDp: Float = 0f,
    val hingeGapDp: Float = 0f,
    val primaryPaneWeight: Float = 0.5f
)

/**
 * Shared screen-width detection, hinge-aware foldable posture resolution, and adaptive two-pane geometry policy.
 *
 * Triggers the two-pane Tablet Mode transition strictly when the available window width exceeds
 * [TABLET_TWO_PANE_WIDTH_THRESHOLD_DP] (840dp), keeping Senior Mode focused in a single-column layout.
 * When a separating or half-opened [FoldingFeatureInfo] is present, resolves either [FoldablePosture.TABLETOP]
 * or [FoldablePosture.BOOK] with safe hinge clearance so interactive controls never straddle the crease.
 */
object AdaptiveLayoutPolicy {

    /** Width breakpoint in dp above which the two-pane Tablet Mode layout activates (`840dp`). */
    const val TABLET_TWO_PANE_WIDTH_THRESHOLD_DP: Float = 840f

    /** Minimum clearance spacer in dp inserted over a physical hinge or crease to keep controls unobstructed. */
    const val MIN_HINGE_CLEARANCE_DP: Float = 24f

    /**
     * Checks whether the current container width qualifies for two-pane Tablet Mode.
     *
     * @param windowWidthDp Available window or container width in density-independent pixels (dp).
     * @return `true` when [windowWidthDp] is finite and strictly greater than `840dp`; `false` otherwise.
     */
    fun isTwoPaneWidth(windowWidthDp: Float): Boolean {
        return windowWidthDp.isFinite() && windowWidthDp > TABLET_TWO_PANE_WIDTH_THRESHOLD_DP
    }

    /**
     * Computes the full adaptive layout configuration for the supplied window bounds and optional
     * physical fold feature.
     *
     * @param windowWidthDp Available window/container width in dp.
     * @param windowHeightDp Available window/container height in dp.
     * @param isSeniorMode Whether Senior accessibility mode is currently active (keeps single-pane tablet fallback).
     * @param foldingFeature Optional physical hinge/fold telemetry from Jetpack WindowManager.
     * @return [AdaptiveWindowMetrics] specifying pane mode, foldable posture, hinge clearance, spacing, and grid columns.
     */
    fun resolveWindowMetrics(
        windowWidthDp: Float,
        windowHeightDp: Float,
        isSeniorMode: Boolean = false,
        foldingFeature: FoldingFeatureInfo? = null
    ): AdaptiveWindowMetrics {
        val baseMetrics = resolveBaseTabletMetrics(
            windowWidthDp = windowWidthDp,
            windowHeightDp = windowHeightDp,
            isSeniorMode = isSeniorMode
        )

        if (foldingFeature == null || (!foldingFeature.isHalfOpened && !foldingFeature.isSeparating)) {
            return baseMetrics
        }

        return when (foldingFeature.orientation) {
            FoldOrientation.HORIZONTAL -> {
                val safeHeight = if (windowHeightDp.isFinite() && windowHeightDp > 0f) windowHeightDp else 800f
                val safeHingeTop = foldingFeature.boundsTopDp.coerceIn(0f, safeHeight)
                val safeHingeGap = max(foldingFeature.boundsHeightDp, MIN_HINGE_CLEARANCE_DP)
                val topRatio = (safeHingeTop / safeHeight).coerceIn(0.32f, 0.68f)
                baseMetrics.copy(
                    foldablePosture = FoldablePosture.TABLETOP,
                    hingeTopDp = safeHingeTop,
                    hingeStartDp = 0f,
                    hingeGapDp = safeHingeGap,
                    primaryPaneWeight = topRatio,
                    serviceColumns = if (windowWidthDp >= 600f) 2 else 1
                )
            }
            FoldOrientation.VERTICAL -> {
                val safeWidth = if (windowWidthDp.isFinite() && windowWidthDp > 0f) windowWidthDp else 800f
                val safeHingeStart = foldingFeature.boundsLeftDp.coerceIn(0f, safeWidth)
                val safeHingeGap = max(foldingFeature.boundsWidthDp, MIN_HINGE_CLEARANCE_DP)
                val startRatio = (safeHingeStart / safeWidth).coerceIn(0.34f, 0.66f)
                baseMetrics.copy(
                    paneMode = WindowPaneMode.TWO_PANE,
                    foldablePosture = FoldablePosture.BOOK,
                    hingeTopDp = 0f,
                    hingeStartDp = safeHingeStart,
                    hingeGapDp = safeHingeGap,
                    primaryPaneWeight = startRatio,
                    serviceColumns = if (safeWidth >= 720f) 2 else 1
                )
            }
        }
    }

    private fun resolveBaseTabletMetrics(
        windowWidthDp: Float,
        windowHeightDp: Float,
        isSeniorMode: Boolean
    ): AdaptiveWindowMetrics {
        if (isSeniorMode || !isTwoPaneWidth(windowWidthDp)) {
            return AdaptiveWindowMetrics(
                paneMode = WindowPaneMode.SINGLE_PANE,
                posture = TabletTwoPanePosture.SINGLE_PANE,
                isTwoPaneTablet = false,
                leftPaneWeight = 1f,
                paneGapDp = 16f,
                cardPaddingDp = 20f,
                serviceColumns = 1,
                keypadButtonHeightDp = 48f,
                maxDashboardWidthDp = null
            )
        }

        val isLandscape = !windowHeightDp.isFinite() || windowWidthDp > windowHeightDp
        return if (isLandscape) {
            AdaptiveWindowMetrics(
                paneMode = WindowPaneMode.TWO_PANE,
                posture = TabletTwoPanePosture.LANDSCAPE_TWO_PANE,
                isTwoPaneTablet = true,
                leftPaneWeight = 0.45f,
                paneGapDp = 24f,
                cardPaddingDp = 20f,
                serviceColumns = 3,
                keypadButtonHeightDp = 54f,
                maxDashboardWidthDp = 1280f
            )
        } else {
            AdaptiveWindowMetrics(
                paneMode = WindowPaneMode.TWO_PANE,
                posture = TabletTwoPanePosture.PORTRAIT_TWO_PANE,
                isTwoPaneTablet = true,
                leftPaneWeight = 0.42f,
                paneGapDp = 16f,
                cardPaddingDp = 16f,
                serviceColumns = 2,
                keypadButtonHeightDp = 52f,
                maxDashboardWidthDp = 960f
            )
        }
    }
}

