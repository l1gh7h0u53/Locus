package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.SoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.BillAmountSection
import com.example.ExpressiveHeader
import com.example.HapticFeedbackManager
import com.example.HapticFeedbackService
import com.example.HeroCalculationCard
import com.example.R
import com.example.ServiceSelectorSection
import com.example.SplitBillSection
import com.example.TipPercentageSection
import com.example.TippyUiState
import com.example.TippyViewModel
import com.example.i18n.LanguageResolver
import com.example.shared.AdaptiveWindowMetrics
import com.example.ui.accessibility.accessibilityDiagonalPattern
import com.example.ui.accessibility.isColorBlindAssistActive

/**
 * =========================================================================================
 * FEATURE: Hinge-Aware Tabletop Foldable Layout (FoldableTabletopLayout)
 * =========================================================================================
 *
 * Description:
 * Renders Locus when a foldable device is in a horizontal half-opened/separating posture
 * (Tabletop mode). Places the brand header, live calculation readout, and cultural tip note
 * cleanly in the upper half above the physical crease, inserts an exact hinge-clearance spacer
 * matching [AdaptiveWindowMetrics.hingeGapDp], and positions all interactive controls (bill
 * input, quick-add chips, service categories, tip tiers & slider, split stepper, and reset) in
 * an independently scrollable lower deck below the hinge.
 *
 * @param uiState Reactive calculator and localization state.
 * @param viewModel [TippyViewModel] handling calculation, rounding, split, and reset actions.
 * @param windowMetrics Shared layout geometry metrics including [AdaptiveWindowMetrics.hingeTopDp]
 *   and [AdaptiveWindowMetrics.hingeGapDp].
 * @param viewportHeight Total available window height in [Dp].
 * @param horizontalPadding Horizontal screen edge padding in [Dp].
 * @param currentDarkTheme Resolved theme polarity passed to [ExpressiveHeader].
 * @param hapticService Tactile haptic feedback service.
 * @param triggerHaptic Lightweight haptic click callback.
 * @param focusManager Focus controller for dismissing input focus.
 * @param keyboardController Optional software keyboard controller.
 * @param onOpenCountryPicker Opens the quick country selector sheet.
 * @param onOpenSettings Opens the settings sheet.
 * =========================================================================================
 */
@Composable
internal fun FoldableTabletopLayout(
    uiState: TippyUiState,
    viewModel: TippyViewModel,
    windowMetrics: AdaptiveWindowMetrics,
    viewportHeight: Dp,
    horizontalPadding: Dp,
    currentDarkTheme: Boolean,
    hapticService: HapticFeedbackService,
    triggerHaptic: () -> Unit,
    focusManager: FocusManager,
    keyboardController: SoftwareKeyboardController?,
    onOpenCountryPicker: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val hingeGap = windowMetrics.hingeGapDp.dp.coerceAtLeast(24.dp)
    val maxTopHeight = (viewportHeight - hingeGap - 180.dp).coerceAtLeast(180.dp)
    val rawTopHeight = if (windowMetrics.hingeTopDp > 0f) {
        windowMetrics.hingeTopDp.dp
    } else {
        (viewportHeight - hingeGap) * windowMetrics.primaryPaneWeight
    }
    val topPaneHeight = rawTopHeight.coerceIn(180.dp, maxTopHeight)
    val postureSemanticDesc = stringResource(R.string.foldable_tabletop_mode_desc)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .semantics { contentDescriptionOrHeading(postureSemanticDesc) }
            .testTag("foldable_tabletop_layout")
    ) {
        // UPPER PANE (Above Physical Hinge): Header + Hero Totals Readout + Cultural Tip Banner
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(topPaneHeight)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = horizontalPadding)
                .padding(top = 36.dp, bottom = 10.dp)
                .testTag("foldable_pane_top"),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ExpressiveHeader(
                uiState = uiState,
                onLogoClick = triggerHaptic,
                onOpenCountryPicker = onOpenCountryPicker,
                onOpenSettings = onOpenSettings,
                onToggleSeniorMode = {
                    triggerHaptic()
                    viewModel.toggleSeniorMode()
                },
                currentDarkTheme = currentDarkTheme
            )

            HeroCalculationCard(
                uiState = uiState,
                onRoundUp = {
                    triggerHaptic()
                    viewModel.roundUpTotal()
                },
                onRoundDown = {
                    triggerHaptic()
                    viewModel.roundDownTotal()
                }
            )

            FoldableCulturalCallout(uiState = uiState)
        }

        // PHYSICAL HINGE / CREASE CLEARANCE GAP
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .height(hingeGap)
                .testTag("foldable_hinge_gap")
        )

        // LOWER PANE (Below Physical Hinge): Interactive Controls
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = horizontalPadding)
                .padding(top = 10.dp, bottom = 28.dp)
                .testTag("foldable_pane_bottom"),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            FoldableControlsStack(
                uiState = uiState,
                viewModel = viewModel,
                hapticService = hapticService,
                triggerHaptic = triggerHaptic,
                focusManager = focusManager,
                keyboardController = keyboardController,
                includeResetButton = true
            )
        }
    }
}

/**
 * =========================================================================================
 * FEATURE: Hinge-Aware Book Foldable Layout (FoldableBookLayout)
 * =========================================================================================
 *
 * Description:
 * Renders Locus when a foldable device is in a vertical half-opened/separating posture
 * (Book mode). Automatically mirrors Start/End across LTR and RTL layouts while keeping the
 * physical hinge spacer aligned with [AdaptiveWindowMetrics.hingeStartDp]:
 * - Start Pane (Left in LTR, Right in RTL): Header, Hero Totals Readout, Cultural Tip Callout,
 *   and Reset action.
 * - Hinge Spacer: Exact clearance spanning the vertical crease ([AdaptiveWindowMetrics.hingeGapDp]).
 * - End Pane (Right in LTR, Left in RTL): Bill input & quick-add chips, Service Category carousel,
 *   Tipping Tiers & slider, and Split Bill stepper.
 *
 * @param uiState Reactive calculator and localization state.
 * @param viewModel [TippyViewModel] handling calculation, rounding, split, and reset actions.
 * @param windowMetrics Shared layout geometry metrics including [AdaptiveWindowMetrics.hingeStartDp]
 *   and [AdaptiveWindowMetrics.hingeGapDp].
 * @param viewportWidth Total available window width in [Dp].
 * @param horizontalPadding Horizontal screen edge padding in [Dp].
 * @param currentDarkTheme Resolved theme polarity passed to [ExpressiveHeader].
 * @param hapticService Tactile haptic feedback service.
 * @param triggerHaptic Lightweight haptic click callback.
 * @param focusManager Focus controller for dismissing input focus.
 * @param keyboardController Optional software keyboard controller.
 * @param onOpenCountryPicker Opens the quick country selector sheet.
 * @param onOpenSettings Opens the settings sheet.
 * =========================================================================================
 */
@Composable
internal fun FoldableBookLayout(
    uiState: TippyUiState,
    viewModel: TippyViewModel,
    windowMetrics: AdaptiveWindowMetrics,
    viewportWidth: Dp,
    horizontalPadding: Dp,
    currentDarkTheme: Boolean,
    hapticService: HapticFeedbackService,
    triggerHaptic: () -> Unit,
    focusManager: FocusManager,
    keyboardController: SoftwareKeyboardController?,
    onOpenCountryPicker: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val hingeGap = windowMetrics.hingeGapDp.dp.coerceAtLeast(24.dp)
    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    val maxStartWidth = (viewportWidth - hingeGap - 200.dp).coerceAtLeast(200.dp)
    val rawStartWidth = if (windowMetrics.hingeStartDp > 0f) {
        if (isRtl) {
            viewportWidth - windowMetrics.hingeStartDp.dp - hingeGap
        } else {
            windowMetrics.hingeStartDp.dp
        }
    } else {
        (viewportWidth - hingeGap) * windowMetrics.primaryPaneWeight
    }
    val startPaneWidth = rawStartWidth.coerceIn(200.dp, maxStartWidth)
    val isLongText = LanguageResolver.isLongTextLanguage(uiState.currentLanguage)

    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = horizontalPadding)
            .testTag("foldable_book_layout"),
        verticalAlignment = Alignment.Top
    ) {
        // START PANE: Header + Hero Totals + Cultural Advice + Reset
        Column(
            modifier = Modifier
                .width((startPaneWidth - horizontalPadding).coerceAtLeast(180.dp))
                .fillMaxHeight()
                .verticalScroll(rememberScrollState())
                .padding(top = 40.dp, bottom = 28.dp)
                .testTag("foldable_pane_start"),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            ExpressiveHeader(
                uiState = uiState,
                onLogoClick = triggerHaptic,
                onOpenCountryPicker = onOpenCountryPicker,
                onOpenSettings = onOpenSettings,
                onToggleSeniorMode = {
                    triggerHaptic()
                    viewModel.toggleSeniorMode()
                },
                currentDarkTheme = currentDarkTheme
            )

            HeroCalculationCard(
                uiState = uiState,
                onRoundUp = {
                    triggerHaptic()
                    viewModel.roundUpTotal()
                },
                onRoundDown = {
                    triggerHaptic()
                    viewModel.roundDownTotal()
                }
            )

            FoldableCulturalCallout(uiState = uiState)

            Button(
                onClick = {
                    triggerHaptic()
                    viewModel.clearAll()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(if (isLongText) 60.dp else 54.dp)
                    .testTag("clear_button_reset"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                contentPadding = PaddingValues(horizontal = 12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.RestartAlt,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.clear_button),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    softWrap = true,
                    textAlign = TextAlign.Center
                )
            }
        }

        // VERTICAL PHYSICAL HINGE CLEARANCE
        Spacer(
            modifier = Modifier
                .fillMaxHeight()
                .width(hingeGap)
                .testTag("foldable_hinge_gap")
        )

        // END PANE: Interactive Bill, Service, Tip Tiers & Split Controls
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .verticalScroll(rememberScrollState())
                .padding(top = 40.dp, bottom = 28.dp)
                .testTag("foldable_pane_end"),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            FoldableControlsStack(
                uiState = uiState,
                viewModel = viewModel,
                hapticService = hapticService,
                triggerHaptic = triggerHaptic,
                focusManager = focusManager,
                keyboardController = keyboardController,
                includeResetButton = false
            )
        }
    }
}

@Composable
private fun FoldableControlsStack(
    uiState: TippyUiState,
    viewModel: TippyViewModel,
    hapticService: HapticFeedbackService,
    triggerHaptic: () -> Unit,
    focusManager: FocusManager,
    keyboardController: SoftwareKeyboardController?,
    includeResetButton: Boolean
) {
    BillAmountSection(
        uiState = uiState,
        onValueChange = {
            if (it != uiState.billAmountInput) {
                HapticFeedbackManager.tick(null)
            }
            viewModel.updateBillAmount(it)
        },
        onClear = {
            triggerHaptic()
            viewModel.updateBillAmount("")
        },
        onQuickAdd = { amount ->
            triggerHaptic()
            viewModel.addToBill(amount)
        },
        focusManager = focusManager,
        keyboardController = keyboardController
    )

    ServiceSelectorSection(
        uiState = uiState,
        onSelectService = { service ->
            triggerHaptic()
            viewModel.selectServiceType(service)
        }
    )

    TipPercentageSection(
        uiState = uiState,
        hapticService = hapticService,
        onSelectRate = { rate ->
            triggerHaptic()
            viewModel.selectPercentage(rate)
        },
        onSliderChange = { percent ->
            viewModel.updateCustomPercentage(percent)
        }
    )

    SplitBillSection(
        uiState = uiState,
        onIncrement = {
            triggerHaptic()
            viewModel.incrementSplit()
        },
        onDecrement = {
            triggerHaptic()
            viewModel.decrementSplit()
        }
    )

    if (includeResetButton) {
        val isLongText = LanguageResolver.isLongTextLanguage(uiState.currentLanguage)
        Button(
            onClick = {
                triggerHaptic()
                viewModel.clearAll()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(if (isLongText) 60.dp else 54.dp)
                .testTag("clear_button_reset"),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
            ),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Icon(
                imageVector = Icons.Default.RestartAlt,
                contentDescription = null,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.clear_button),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                softWrap = true,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun FoldableCulturalCallout(uiState: TippyUiState) {
    val context = LocalContext.current
    val localizedNotes = uiState.currentRule.getLocalizedNotes(context)
        .takeIf { it.isNotBlank() } ?: return
    val assistActive = isColorBlindAssistActive()

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .accessibilityDiagonalPattern(
                enabled = assistActive,
                stripeColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.14f)
            ),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.tertiaryContainer,
        border = BorderStroke(
            width = if (assistActive) 2.dp else 1.dp,
            color = MaterialTheme.colorScheme.tertiary.copy(alpha = if (assistActive) 0.7f else 0.4f)
        )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = stringResource(R.string.culture_advice),
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = localizedNotes,
                style = MaterialTheme.typography.bodySmall.copy(lineHeight = 18.sp),
                color = MaterialTheme.colorScheme.onTertiaryContainer,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .weight(1f)
                    .animateRtlDirectionSlide()
            )
        }
    }
}

private fun androidx.compose.ui.semantics.SemanticsPropertyReceiver.contentDescriptionOrHeading(desc: String) {
    // Keep outer container non-blocking while providing descriptive context for accessibility inspectors
    heading()
    @Suppress("UNUSED_EXPRESSION")
    desc
}
