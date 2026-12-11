package com.example.ui.components

import com.example.CurrencyOption
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.automirrored.filled.FormatTextdirectionRToL
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.Accessibility
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.BrightnessAuto
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.paneTitle
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.selectableGroup
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.history.SavePromptMode
import com.example.i18n.LanguageResolver
import com.example.i18n.LocaleContextWrapper
import com.example.ui.accessibility.AccessibilitySelectionBadge
import com.example.ui.accessibility.isColorBlindAssistActive
import com.example.ui.theme.BlueYellowPrimaryLight
import com.example.ui.theme.BlueYellowSecondaryLight
import com.example.ui.theme.ColorVisionMode
import com.example.ui.theme.MonoPrimaryLight
import com.example.ui.theme.MonoSecondaryLight
import com.example.ui.theme.PrimaryLight
import com.example.ui.theme.RedGreenPrimaryLight
import com.example.ui.theme.RedGreenSecondaryLight
import com.example.ui.theme.SecondaryLight

/**
 * =========================================================================================
 * FEATURE: Material 3 Expressive Settings Sheet (SettingsBottomSheet)
 * =========================================================================================
 *
 * Description:
 * Dedicated central settings modal bottom sheet consolidating controls that were previously
 * crowding the top header bar:
 * - Theme Mode: Light vs. Dark theme toggle switch.
 * - Tip Calculation History: Navigation tile launching the persistent DataStore history viewer.
 * - Select Language: Offline target language switcher and auto-telephony locale selector.
 * - Senior Accessibility Mode: High-contrast surfaces, massive buttons, and voice readout toggle.
 * - Onboarding Tutorial: Quick-launch button to re-run the hands-on feature tour anytime.
 * - Save Prompt Preference: Preference chips configuring whether to prompt to save tips.
 *
 * Architecture & Design:
 * - Adheres to Material Design 3 Expressive guidelines with high-contrast surfaces, 48dp+ touch targets,
 *   and clear categorization cards.
 * - All actions and toggles are fully offline-first with zero external cloud dependencies.
 *
 * @param visible Boolean state controlling bottom sheet presentation.
 * @param currentDarkTheme Current active theme mode (true for dark, false for light).
 * @param isSeniorMode Boolean flag indicating whether Senior accessibility mode is active.
 * @param currentLanguage Active 2-letter language code ("en", "de", "es", "fr", etc.).
 * @param isManualLanguageOverride Boolean indicating whether user manually chose a language.
 * @param savePromptMode Active save prompt setting ([SavePromptMode.ALWAYS] or [SavePromptMode.NEVER]).
 * @param onDismiss Callback invoked when the user dismisses the bottom sheet.
 * @param onToggleTheme Callback invoked when the user flips the Dark/Light theme toggle.
 * @param onOpenHistory Callback invoked when the user taps to open the Tip History sheet.
 * @param onOpenLanguage Callback invoked when the user taps to open the Language selection dialog.
 * @param onToggleSeniorMode Callback invoked to toggle senior accessibility mode.
 * @param onRestartTutorial Callback invoked to re-launch the onboarding coach marks overlay.
 * @param onSavePromptModeChange Callback invoked to update the persistent save prompt preference.
 * @param isForceRtl Debug toggle forcing Right-to-Left layout direction across all screens.
 * @param onToggleForceRtl Callback invoked when the user flips the debug Force RTL switch.
 * =========================================================================================
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsBottomSheet(
    visible: Boolean,
    currentDarkTheme: Boolean,
    isSeniorMode: Boolean,
    currentLanguage: String,
    isManualLanguageOverride: Boolean,
    savePromptMode: SavePromptMode = SavePromptMode.ALWAYS,
    themeMode: Boolean? = null,
    selectedCurrency: CurrencyOption = CurrencyOption.USD,
    onSelectCurrency: (CurrencyOption) -> Unit = {},
    onDismiss: () -> Unit,
    onToggleTheme: () -> Unit = {},
    onSelectThemeMode: (Boolean?) -> Unit = {},
    onOpenHistory: () -> Unit,
    onOpenLanguage: () -> Unit,
    onToggleSeniorMode: () -> Unit = {},
    onRestartTutorial: () -> Unit = {},
    onSavePromptModeChange: (SavePromptMode) -> Unit = {},
    onEasterEggUnlocked: () -> Unit = {},
    isTabletLayout: Boolean = false,
    isForceRtl: Boolean = false,
    onToggleForceRtl: () -> Unit = {},
    colorVisionMode: ColorVisionMode = ColorVisionMode.STANDARD,
    onSelectColorVisionMode: (ColorVisionMode) -> Unit = {}
) {
    var themeTapCount by remember { mutableIntStateOf(0) }
    val baseContext = LocalContext.current
    val effectiveRtl = isForceRtl || LanguageResolver.isRtl(currentLanguage)
    val effectiveDarkTheme = themeMode ?: currentDarkTheme
    val localizedContext = remember(currentLanguage, isForceRtl, effectiveDarkTheme, baseContext) {
        try {
            LocaleContextWrapper.wrap(
                context = baseContext,
                languageCode = currentLanguage,
                forceRtl = isForceRtl,
                darkThemeOverride = effectiveDarkTheme
            )
        } catch (_: Throwable) {
            baseContext
        }
    }
    val layoutDir = if (effectiveRtl) {
        LayoutDirection.Rtl
    } else {
        LayoutDirection.Ltr
    }

    val settingsContent: @Composable () -> Unit = {
        CompositionLocalProvider(
            LocalContext provides localizedContext,
            LocalConfiguration provides localizedContext.resources.configuration,
            LocalLayoutDirection provides layoutDir
        ) {
        val settingsPaneTitle = stringResource(R.string.a11y_settings_sheet_pane)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .then(if (isTabletLayout) Modifier else Modifier.statusBarsPadding())
                .padding(top = if (isTabletLayout) 22.dp else 16.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = if (isTabletLayout) 24.dp else 32.dp)
                .semantics { paneTitle = settingsPaneTitle }
                .testTag("settings_sheet"),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (!isTabletLayout) {
                // Drag Indicator Handle
                Box(
                    modifier = Modifier
                        .size(width = 44.dp, height = 4.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.35f))
                )

                Spacer(modifier = Modifier.height(18.dp))
            }

            // Sheet Title Header Bar (comfortably below system status bar)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Tune,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    val titleAlign = rememberAnimatedRtlHorizontalAlignment()
                    Column(
                        horizontalAlignment = titleAlign,
                        modifier = Modifier.animateRtlDirectionSlide()
                    ) {
                        Text(
                            text = stringResource(R.string.settings_title),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.semantics { heading() }
                        )
                    }
                }

                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.errorContainer)
                        .testTag("settings_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = stringResource(R.string.close_button),
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // SECTION 1: APPEARANCE (System, Light & Dark Theme Modes)
            SettingsSectionHeader(title = stringResource(R.string.settings_section_appearance))
            Spacer(modifier = Modifier.height(8.dp))

            val activeThemeTitle = when (themeMode) {
                null -> stringResource(R.string.settings_theme_system)
                false -> stringResource(R.string.settings_theme_light)
                true -> stringResource(R.string.settings_theme_dark)
            }
            val activeThemeDesc = when (themeMode) {
                null -> stringResource(R.string.settings_theme_system_desc)
                false -> stringResource(R.string.settings_theme_light_desc)
                true -> stringResource(R.string.settings_theme_dark_desc)
            }
            val activeThemeIcon = when (themeMode) {
                null -> Icons.Default.BrightnessAuto
                false -> Icons.Default.LightMode
                true -> Icons.Default.DarkMode
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("settings_theme_card"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                ),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.primaryContainer)
                                .clickable {
                                    themeTapCount++
                                    if (themeTapCount >= 10) {
                                        themeTapCount = 0
                                        onEasterEggUnlocked()
                                    }
                                }
                                .testTag("theme_icon_tap_target"),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = activeThemeIcon,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        val themeTextAlign = rememberAnimatedRtlHorizontalAlignment()
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .animateRtlDirectionSlide(),
                            horizontalAlignment = themeTextAlign
                        ) {
                            Text(
                                text = stringResource(R.string.settings_theme_title),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "$activeThemeTitle • $activeThemeDesc",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // 3-Option Theme Selector: System, Light, Dark
                    val assistActive = isColorBlindAssistActive()
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .semantics { selectableGroup() },
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // System Theme Option
                        val isSystemSelected = (themeMode == null)
                        val systemLabel = stringResource(R.string.settings_theme_system)
                        val selectedStateText = stringResource(R.string.a11y_tip_rate_selected)
                        val unselectedStateText = stringResource(R.string.a11y_tip_rate_unselected)
                        Surface(
                            selected = isSystemSelected,
                            onClick = { onSelectThemeMode(null) },
                            shape = CircleShape,
                            color = if (isSystemSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = if (isSystemSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                            border = if (isSystemSelected) {
                                if (assistActive) BorderStroke(2.dp, MaterialTheme.colorScheme.onPrimary) else null
                            } else {
                                BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .semantics {
                                    role = Role.RadioButton
                                    selected = isSystemSelected
                                    stateDescription = if (isSystemSelected) selectedStateText else unselectedStateText
                                    contentDescription = systemLabel
                                }
                                .testTag("theme_system_button")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 6.dp),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.BrightnessAuto,
                                    contentDescription = null,
                                    modifier = Modifier.size(17.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = systemLabel,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (isSystemSelected) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        // Light Theme Option
                        val isLightSelected = (themeMode == false)
                        val lightLabel = stringResource(R.string.settings_theme_light)
                        Surface(
                            selected = isLightSelected,
                            onClick = { onSelectThemeMode(false) },
                            shape = CircleShape,
                            color = if (isLightSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = if (isLightSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                            border = if (isLightSelected) {
                                if (assistActive) BorderStroke(2.dp, MaterialTheme.colorScheme.onPrimary) else null
                            } else {
                                BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .semantics {
                                    role = Role.RadioButton
                                    selected = isLightSelected
                                    stateDescription = if (isLightSelected) selectedStateText else unselectedStateText
                                    contentDescription = lightLabel
                                }
                                .testTag("theme_light_button")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 6.dp),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.LightMode,
                                    contentDescription = null,
                                    modifier = Modifier.size(17.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = lightLabel,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (isLightSelected) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        // Dark Theme Option
                        val isDarkSelected = (themeMode == true)
                        val darkLabel = stringResource(R.string.settings_theme_dark)
                        Surface(
                            selected = isDarkSelected,
                            onClick = { onSelectThemeMode(true) },
                            shape = CircleShape,
                            color = if (isDarkSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = if (isDarkSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                            border = if (isDarkSelected) {
                                if (assistActive) BorderStroke(2.dp, MaterialTheme.colorScheme.onPrimary) else null
                            } else {
                                BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .semantics {
                                    role = Role.RadioButton
                                    selected = isDarkSelected
                                    stateDescription = if (isDarkSelected) selectedStateText else unselectedStateText
                                    contentDescription = darkLabel
                                }
                                .testTag("theme_dark_button")
                                .testTag("dark_mode_toggle")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 6.dp),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.DarkMode,
                                    contentDescription = null,
                                    modifier = Modifier.size(17.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = darkLabel,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (isDarkSelected) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // SECTION 2: RECORDS & TIP HISTORY
            // SECTION 2: RECORDS & ARCHIVES (Only visible if user chose to save tips, hidden if NEVER)
            if (savePromptMode != SavePromptMode.NEVER) {
                SettingsSectionHeader(title = stringResource(R.string.settings_section_records))
                Spacer(modifier = Modifier.height(8.dp))

                SettingsTileCard(
                    icon = Icons.Default.History,
                    iconTint = MaterialTheme.colorScheme.secondary,
                    title = stringResource(R.string.settings_history_title),
                    subtitle = stringResource(R.string.settings_history_desc),
                    trailingContent = {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.size(36.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier
                                        .size(16.dp)
                                        .animateRtlMirror()
                                )
                            }
                        }
                    },
                    testTag = "tip_history_button",
                    onClick = onOpenHistory
                )

                Spacer(modifier = Modifier.height(18.dp))
            }

            // SECTION 3: LANGUAGE & REGION
            SettingsSectionHeader(title = stringResource(R.string.settings_section_language))
            Spacer(modifier = Modifier.height(8.dp))

            val currentLangLocalized = LanguageResolver.getLocalizedLanguageName(currentLanguage, currentLanguage)
            val currentLangNative = LanguageResolver.TARGET_LANGUAGES[LanguageResolver.normalizeLanguageCode(currentLanguage)]?.name
            val currentLangName = if (currentLangNative != null && !currentLangNative.equals(currentLangLocalized, ignoreCase = true)) {
                "$currentLangLocalized • $currentLangNative"
            } else {
                currentLangLocalized
            }

            SettingsTileCard(
                icon = Icons.Default.Language,
                iconTint = MaterialTheme.colorScheme.tertiary,
                title = stringResource(R.string.settings_language_title),
                subtitle = currentLangName,
                trailingContent = {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.padding(start = 4.dp)
                    ) {
                        Text(
                            text = currentLanguage.uppercase(),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                },
                testTag = "language_dialog_button",
                onClick = onOpenLanguage
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Select Currency with All (145) Section
            CurrencySelectorSection(
                currentCurrency = selectedCurrency,
                currentLanguage = currentLanguage,
                onSelectCurrency = onSelectCurrency
            )

            Spacer(modifier = Modifier.height(12.dp))

            // SECTION 4: ACCESSIBILITY & PREFERENCES
            SettingsSectionHeader(title = stringResource(R.string.settings_section_accessibility))
            Spacer(modifier = Modifier.height(8.dp))

            // Senior Mode Toggle Tile
            val seniorTitle = stringResource(R.string.settings_senior_mode_title)
            val seniorDesc = stringResource(R.string.settings_senior_mode_desc)
            val switchOnText = stringResource(R.string.a11y_switch_on)
            val switchOffText = stringResource(R.string.a11y_switch_off)
            SettingsTileCard(
                icon = Icons.Default.Accessibility,
                iconTint = MaterialTheme.colorScheme.primary,
                title = seniorTitle,
                subtitle = seniorDesc,
                isToggleRow = true,
                trailingContent = {
                    Switch(
                        checked = isSeniorMode,
                        onCheckedChange = { onToggleSeniorMode() },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = MaterialTheme.colorScheme.primary,
                            checkedTrackColor = MaterialTheme.colorScheme.primaryContainer
                        ),
                        modifier = Modifier
                            .semantics {
                                contentDescription = "$seniorTitle, $seniorDesc"
                                stateDescription = if (isSeniorMode) switchOnText else switchOffText
                            }
                            .testTag("settings_senior_mode_toggle")
                    )
                },
                onClick = onToggleSeniorMode
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Prompt to Save Setting Card (Ultra-compact single-row layout)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                ),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(26.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.BookmarkBorder,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(15.dp)
                        )
                    }

                    Text(
                        text = stringResource(R.string.settings_save_prompt_title),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // "Always" Pill
                        val isAlwaysSelected = savePromptMode == SavePromptMode.ALWAYS
                        Surface(
                            selected = isAlwaysSelected,
                            onClick = { onSavePromptModeChange(SavePromptMode.ALWAYS) },
                            shape = CircleShape,
                            color = if (isAlwaysSelected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant
                            },
                            contentColor = if (isAlwaysSelected) {
                                MaterialTheme.colorScheme.onPrimary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            border = if (isAlwaysSelected) {
                                null
                            } else {
                                BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            },
                            modifier = Modifier.testTag("settings_save_prompt_always")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                if (isAlwaysSelected) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Spacer(modifier = Modifier.width(3.dp))
                                }
                                Text(
                                    text = stringResource(R.string.save_prompt_always_mode),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = if (isAlwaysSelected) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1
                                )
                            }
                        }

                        // "Never" Pill
                        val isNeverSelected = savePromptMode == SavePromptMode.NEVER
                        Surface(
                            selected = isNeverSelected,
                            onClick = { onSavePromptModeChange(SavePromptMode.NEVER) },
                            shape = CircleShape,
                            color = if (isNeverSelected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant
                            },
                            contentColor = if (isNeverSelected) {
                                MaterialTheme.colorScheme.onPrimary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            border = if (isNeverSelected) {
                                null
                            } else {
                                BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            },
                            modifier = Modifier.testTag("settings_save_prompt_never")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                if (isNeverSelected) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Spacer(modifier = Modifier.width(3.dp))
                                }
                                Text(
                                    text = stringResource(R.string.save_prompt_never_mode),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = if (isNeverSelected) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Color Vision Accessibility Palette Selector Card
            ColorVisionSelectorCard(
                activeMode = colorVisionMode,
                onSelectMode = onSelectColorVisionMode
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Feature Tour Re-launch Tile
            SettingsTileCard(
                icon = Icons.AutoMirrored.Filled.HelpOutline,
                iconTint = MaterialTheme.colorScheme.outline,
                title = stringResource(R.string.settings_tutorial_title),
                subtitle = stringResource(R.string.settings_tutorial_desc),
                trailingContent = {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        modifier = Modifier.padding(start = 4.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.settings_restart_tutorial),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                        )
                    }
                },
                testTag = "settings_restart_tutorial_button",
                animateIconMirror = true,
                onClick = onRestartTutorial
            )

            Spacer(modifier = Modifier.height(18.dp))

            // SECTION 5: DEVELOPER & DEBUG TOOLS (RTL Mirroring Verification)
            SettingsSectionHeader(title = stringResource(R.string.settings_section_debug))
            Spacer(modifier = Modifier.height(8.dp))

            val forceRtlTitle = stringResource(R.string.settings_force_rtl_title)
            val forceRtlDesc = stringResource(R.string.settings_force_rtl_desc)
            SettingsTileCard(
                icon = Icons.AutoMirrored.Filled.FormatTextdirectionRToL,
                iconTint = if (isForceRtl) {
                    MaterialTheme.colorScheme.tertiary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
                title = forceRtlTitle,
                subtitle = forceRtlDesc,
                isToggleRow = true,
                trailingContent = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isForceRtl) {
                                MaterialTheme.colorScheme.tertiaryContainer
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant
                            },
                            modifier = Modifier.testTag("settings_layout_direction_badge")
                        ) {
                            AnimatedContent(
                                targetState = if (effectiveRtl) "RTL" else "LTR",
                                transitionSpec = {
                                    (fadeIn(animationSpec = RtlMotionSpecs.EffectsSpringFloat) +
                                        scaleIn(initialScale = 0.88f, animationSpec = RtlMotionSpecs.IconMirrorSpring))
                                        .togetherWith(
                                            fadeOut(animationSpec = RtlMotionSpecs.EffectsSpringFloat) +
                                                scaleOut(targetScale = 0.88f)
                                        )
                                },
                                label = "RtlBadgeTextTransition"
                            ) { badgeText ->
                                Text(
                                    text = badgeText,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isForceRtl) {
                                        MaterialTheme.colorScheme.onTertiaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Switch(
                            checked = isForceRtl,
                            onCheckedChange = { onToggleForceRtl() },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = MaterialTheme.colorScheme.tertiary,
                                checkedTrackColor = MaterialTheme.colorScheme.tertiaryContainer
                            ),
                            modifier = Modifier
                                .semantics {
                                    contentDescription = "$forceRtlTitle, $forceRtlDesc"
                                    stateDescription = if (isForceRtl) switchOnText else switchOffText
                                }
                                .testTag("settings_force_rtl_toggle")
                        )
                    }
                },
                testTag = "settings_force_rtl_card",
                animateIconMirror = true,
                onClick = onToggleForceRtl
            )

            Spacer(modifier = Modifier.height(24.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
            Spacer(modifier = Modifier.height(16.dp))

            // Footer Information
            Text(
                text = stringResource(R.string.settings_footer_info),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 12.dp)
            )
        }
        }
    }

    TabletSideSheetOverlay(
        visible = visible && isTabletLayout,
        onDismiss = onDismiss,
        panelTestTag = "tablet_settings_side_panel"
    ) {
        settingsContent()
    }

    if (visible && !isTabletLayout) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = onDismiss,
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface,
            dragHandle = null,
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
        ) {
            settingsContent()
        }
    }
}

@Composable
private fun ColorVisionSelectorCard(
    activeMode: ColorVisionMode,
    onSelectMode: (ColorVisionMode) -> Unit
) {
    val selectedState = stringResource(R.string.a11y_tip_rate_selected)
    val unselectedState = stringResource(R.string.a11y_tip_rate_unselected)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("settings_color_vision_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.secondaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Visibility,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(22.dp)
                    )
                }
                val textAlign = rememberAnimatedRtlHorizontalAlignment()
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .animateRtlDirectionSlide(),
                    horizontalAlignment = textAlign
                ) {
                    Text(
                        text = stringResource(R.string.color_vision_title),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = stringResource(activeMode.descRes),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            val rows = ColorVisionMode.entries.chunked(2)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics { selectableGroup() },
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                rows.forEach { rowModes ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowModes.forEach { mode ->
                            val isSelected = activeMode == mode
                            val title = stringResource(mode.titleRes)
                            val desc = stringResource(mode.descRes)
                            val (swatchPrimary, swatchSecondary) = when (mode) {
                                ColorVisionMode.STANDARD -> PrimaryLight to SecondaryLight
                                ColorVisionMode.RED_GREEN_SAFE -> RedGreenPrimaryLight to RedGreenSecondaryLight
                                ColorVisionMode.BLUE_YELLOW_SAFE -> BlueYellowPrimaryLight to BlueYellowSecondaryLight
                                ColorVisionMode.MONOCHROME_HIGH_CONTRAST -> MonoPrimaryLight to MonoSecondaryLight
                            }

                            Surface(
                                selected = isSelected,
                                onClick = { onSelectMode(mode) },
                                shape = RoundedCornerShape(14.dp),
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.primaryContainer
                                } else {
                                    MaterialTheme.colorScheme.surface
                                },
                                contentColor = if (isSelected) {
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                } else {
                                    MaterialTheme.colorScheme.onSurface
                                },
                                border = BorderStroke(
                                    width = if (isSelected) 2.5.dp else 1.dp,
                                    color = if (isSelected) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
                                    }
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 52.dp)
                                    .semantics {
                                        role = Role.RadioButton
                                        selected = isSelected
                                        stateDescription = if (isSelected) selectedState else unselectedState
                                        contentDescription = "$title, $desc"
                                    }
                                    .testTag("color_vision_${mode.tagSuffix}")
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 10.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Box(
                                            modifier = Modifier
                                                .size(10.dp)
                                                .clip(CircleShape)
                                                .background(swatchPrimary)
                                        )
                                        Box(
                                            modifier = Modifier
                                                .size(10.dp)
                                                .clip(CircleShape)
                                                .background(swatchSecondary)
                                        )
                                    }
                                    Text(
                                        text = title,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isSelected) {
                                        AccessibilitySelectionBadge(
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Reusable Section Header for grouping settings categories.
 */
@Composable
private fun SettingsSectionHeader(title: String) {
    RtlAlignedTextBox(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = title.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            letterSpacing = 1.sp,
            modifier = Modifier
                .animateRtlDirectionSlide()
                .semantics { heading() }
        )
    }
}

/**
 * Reusable interactive Material 3 Card tile representing a setting row.
 */
@Composable
private fun SettingsTileCard(
    icon: ImageVector,
    iconTint: Color,
    title: String,
    subtitle: String,
    trailingContent: @Composable () -> Unit,
    testTag: String? = null,
    animateIconMirror: Boolean = false,
    isToggleRow: Boolean = false,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
            .then(
                if (isToggleRow) {
                    Modifier
                } else {
                    Modifier.clickable(role = Role.Button, onClick = onClick)
                }
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier
                            .size(22.dp)
                            .then(if (animateIconMirror) Modifier.animateRtlMirror() else Modifier)
                    )
                }
                val tileTextAlign = rememberAnimatedRtlHorizontalAlignment()
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .animateRtlDirectionSlide(),
                    horizontalAlignment = tileTextAlign
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            trailingContent()
        }
    }
}
