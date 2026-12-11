package com.example

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.i18n.LanguagePreferences
import com.example.i18n.LanguageResolver
import com.example.preferences.ThemePreferences
import com.example.shared.CurrencyConverter
import com.example.shared.TipCalculator
import com.example.ui.theme.ColorVisionMode
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.math.BigDecimal
import java.math.RoundingMode
import java.util.Locale

/**
 * =========================================================================================
 * FEATURE: Complete Tippy UI State Model (TippyUiState)
 * =========================================================================================
 *
 * Description:
 * Immutable state container holding all UI values, calculator inputs, active country
 * guidelines, tipping percentage selections, split party count, accessibility states,
 * currency choices, and active localization.
 *
 * Properties:
 * @property billAmountInput Raw text input string of the bill amount.
 * @property activeCountry Currently selected [CountryTippingData] rule set.
 * @property detectedIso 2-letter ISO code detected via SIM telephony or fallback.
 * @property allCountries Complete list of available world countries for selection.
 * @property selectedServiceType Active service category (Restaurant, Delivery, Takeout, Foodtruck, Groceries, Bar).
 * @property selectedPercent Active decimal tip percentage (e.g. 0.15 = 15%).
 * @property isCustomPercentActive True if user dragged slider or typed custom percentage.
 * @property customPercentValue Whole percentage value for custom slider display (e.g. 18.5%).
 * @property splitCount Number of individuals splitting the bill (1..99).
 * @property isSeniorMode Accessibility high-contrast & enlarged layout flag.
 * @property isDarkMode Explicit theme override (null = follow system).
 * @property tipAmount Calculated tip amount rounded to 2 decimal places.
 * @property totalBill Calculated total bill (bill + tip) rounded to 2 decimal places.
 * @property sharePerPerson Calculated share per diner (total / splitCount).
 * @property selectedCurrency Active ISO currency option and graphical symbol.
 * @property homeCurrency Remembered traveler home currency used for one-tap currency swapping.
 * @property currentLanguage Active 2-letter language code ("en", "de", "es", "fr", etc.).
 * @property isManualLanguageOverride True if user explicitly selected language in UI.
 * @property isForceRtl Debug flag forcing Right-to-Left (RTL) layout direction across all screens.
 *
 * Dependencies:
 * - [CountryTippingData], [CountryDataRegistry], [ServiceRule], [ServiceType], [CurrencyOption].
 * =========================================================================================
 */
data class TippyUiState(
    val billAmountInput: String = "",
    val activeCountry: CountryTippingData = CountryDataRegistry.getDefaultCountry(),
    val detectedIso: String = "US",
    val allCountries: List<CountryTippingData> = CountryDataRegistry.getAllCountries(),
    val selectedServiceType: ServiceType = ServiceType.RESTAURANT,
    val selectedPercent: Double = 0.15,
    val isCustomPercentActive: Boolean = false,
    val customPercentValue: Double = 15.0,
    val splitCount: Int = 1,
    val isSeniorMode: Boolean = false,
    val isDarkMode: Boolean? = null, // null means follow system theme
    val colorVisionMode: ColorVisionMode = ColorVisionMode.STANDARD,
    val tipAmount: Double = 0.00,
    val totalBill: Double = 0.00,
    val sharePerPerson: Double = 0.00,
    val selectedCurrency: CurrencyOption = CurrencyOption.USD,
    val homeCurrency: CurrencyOption = CurrencyOption.USD,
    val currentLanguage: String = "en",
    val isManualLanguageOverride: Boolean = false,
    val isForceRtl: Boolean = false
) {
    /** Official local currency for the currently selected destination country */
    val destinationCurrency: CurrencyOption
        get() = CurrencyOption.fromCode(activeCountry.localCurrency)
            ?: CurrencyOption.getNearestCurrencyFor(activeCountry.iso, activeCountry.baseMatrix)

    /** Active service category tipping rule from the selected country */
    val currentRule: ServiceRule
        get() = activeCountry.getRuleFor(selectedServiceType.datasetKey)

    /** Standard baseline percentage for the active service */
    val standardPercentage: Double
        get() = currentRule.parseStandardRate()

    /** List of generous/legendary percentage tiers for chip selectors */
    val generousPercentages: List<Double>
        get() = currentRule.parseGenerousRates()

    /** True when Round Down can lower the total bill without going below the bill subtotal */
    val isRoundDownEnabled: Boolean
        get() = TipCalculator.isRoundDownEnabled(billAmountInput.toDoubleOrNull() ?: 0.0, totalBill)

    /** True when the UI should render Right-to-Left (either natively for Arabic/Farsi or via debug Force RTL). */
    val isRtlActive: Boolean
        get() = isForceRtl || LanguageResolver.isRtl(currentLanguage)
}

/**
 * =========================================================================================
 * FEATURE: Main Tip Calculator ViewModel (TippyViewModel)
 * =========================================================================================
 *
 * Description:
 * Primary business logic and reactive state management controller for the Tippy app.
 * Handles bill math, rounding logic, multi-person bill splitting, country switching,
 * currency management, and offline language initialization.
 *
 * Dependencies:
 * - [BrainRepository]: Telephony-based country ISO detection without location permission.
 * - [CountryDataRegistry]: Local tipping database.
 * - [LanguagePreferences], [LanguageResolver]: SharedPreferences language management.
 * - [CurrencyOption]: Currency formatting and regional fallbacks.
 * =========================================================================================
 */
class TippyViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(TippyUiState())

    /** Cold/hot reactive [StateFlow] emitting immutable [TippyUiState] snapshots to the Compose UI. */
    val uiState: StateFlow<TippyUiState> = _uiState.asStateFlow()

    private var appContext: Context? = null
    private var hasExplicitThemeInMemory = false
    private var hasExplicitColorVisionInMemory = false

    init {
        // Initialize with default country rates and home locale currency
        val defaultCountry = CountryDataRegistry.getDefaultCountry()
        val defaultRule = defaultCountry.getRuleFor(ServiceType.RESTAURANT.datasetKey)
        val defaultCurrency = CurrencyOption.fromCode(defaultCountry.localCurrency)
            ?: CurrencyOption.getNearestCurrencyFor(defaultCountry.iso, defaultCountry.baseMatrix)
        val localeCountryIso = Locale.getDefault().country
        val resolvedHomeCurrency = if (localeCountryIso.isNotBlank()) {
            val homeCountry = CountryDataRegistry.getCountryByIso(localeCountryIso)
            CurrencyOption.fromCode(homeCountry.localCurrency)
                ?: CurrencyOption.getNearestCurrencyFor(homeCountry.iso, homeCountry.baseMatrix)
        } else {
            defaultCurrency
        }
        _uiState.value = _uiState.value.copy(
            activeCountry = defaultCountry,
            selectedPercent = defaultRule.parseStandardRate(),
            selectedCurrency = defaultCurrency,
            homeCurrency = resolvedHomeCurrency
        )
    }

    /**
     * Initializes country detection and offline language resolution asynchronously on background thread.
     *
     * Feature:
     * - Uses [BrainRepository.getNetworkCountryIso] to query SIM / Network telephony metadata.
     * - Checks [LanguagePreferences] for persisted manual overrides.
     * - Dispatches state update back to Main dispatcher.
     *
     * Dependencies:
     * - [BrainRepository], [LanguagePreferences], [LanguageResolver], [CountryDataRegistry].
     *
     * @param context Application or Activity context.
     */
    fun initTelephonyCountry(context: Context) {
        val resolvedAppContext = context.applicationContext
        initTheme(resolvedAppContext)
        viewModelScope.launch(Dispatchers.IO) {
            val brainRepo = BrainRepository(resolvedAppContext)
            val simIso = brainRepo.getSimCountryIso().ifEmpty {
                Locale.getDefault().country
            }
            if (simIso.isNotEmpty()) {
                val homeCountry = CountryDataRegistry.getCountryByIso(simIso)
                val simHomeCurrency = CurrencyOption.fromCode(homeCountry.localCurrency)
                    ?: CurrencyOption.getNearestCurrencyFor(homeCountry.iso, homeCountry.baseMatrix)
                withContext(Dispatchers.Main) {
                    _uiState.value = _uiState.value.copy(homeCurrency = simHomeCurrency)
                }
            }
            val iso = brainRepo.getNetworkCountryIso().ifEmpty {
                Locale.getDefault().country
            }
            if (iso.isNotEmpty()) {
                val country = CountryDataRegistry.getCountryByIso(iso)
                withContext(Dispatchers.Main) {
                    selectCountry(country, detectedIsoCode = iso)
                }
            }

            // Initialize language & debug RTL override
            val prefs = LanguagePreferences(resolvedAppContext)
            val forceRtl = prefs.isForceRtlEnabled()
            val override = prefs.getLanguageOverride()
            val (resolvedLang, isOverride) = if (override != null && LanguageResolver.SUPPORTED_LANGUAGES.contains(LanguageResolver.normalizeLanguageCode(override))) {
                Pair(LanguageResolver.normalizeLanguageCode(override), true)
            } else {
                val systemLang = Locale.getDefault().toLanguageTag()
                Pair(LanguageResolver.resolveLanguage(systemLang, iso), false)
            }
            withContext(Dispatchers.Main) {
                _uiState.value = _uiState.value.copy(
                    currentLanguage = resolvedLang,
                    isManualLanguageOverride = isOverride,
                    isForceRtl = forceRtl
                )
            }
        }
    }

    /**
     * Synchronously loads the persisted [ThemePreferences] override (`System`, `Light`, or `Dark`)
     * so the initial Compose frame renders immediately in the user's chosen appearance without
     * dark-to-light flicker, while respecting any theme override already applied in memory.
     *
     * @param context Android context used to access [ThemePreferences].
     */
    fun initTheme(context: Context) {
        val resolvedAppContext = context.applicationContext
        appContext = resolvedAppContext
        val themePrefs = ThemePreferences(resolvedAppContext)
        val persistedTheme = if (hasExplicitThemeInMemory) _uiState.value.isDarkMode else themePrefs.getThemeModeOverride()
        val persistedVision = if (hasExplicitColorVisionInMemory) _uiState.value.colorVisionMode else themePrefs.getColorVisionMode()
        if (_uiState.value.isDarkMode != persistedTheme || _uiState.value.colorVisionMode != persistedVision) {
            _uiState.value = _uiState.value.copy(
                isDarkMode = persistedTheme,
                colorVisionMode = persistedVision
            )
        }
    }

    /**
     * Resolves language offline checking:
     * 1. In-app manual override in SharedPreferences
     * 2. System Locale (if matching any of the 28 supported languages)
     * 3. Country ISO mapping lookup (Telephony SIM / Locale country)
     * 4. Hard fallback to "en"
     *
     * Dependencies:
     * - [LanguagePreferences], [LanguageResolver].
     *
     * @param context Application context.
     * @param countryIso Optional 2-letter ISO country code.
     */
    fun initLanguage(context: Context, countryIso: String?) {
        initTheme(context)
        val prefs = LanguagePreferences(context.applicationContext)
        val forceRtl = prefs.isForceRtlEnabled()
        val override = prefs.getLanguageOverride()
        val normalizedOverride = override?.let { LanguageResolver.normalizeLanguageCode(it) }
        if (normalizedOverride != null && LanguageResolver.SUPPORTED_LANGUAGES.contains(normalizedOverride)) {
            _uiState.value = _uiState.value.copy(
                currentLanguage = normalizedOverride,
                isManualLanguageOverride = true,
                isForceRtl = forceRtl
            )
        } else {
            val systemLang = Locale.getDefault().toLanguageTag()
            val resolved = LanguageResolver.resolveLanguage(systemLang, countryIso)
            _uiState.value = _uiState.value.copy(
                currentLanguage = resolved,
                isManualLanguageOverride = false,
                isForceRtl = forceRtl
            )
        }
    }

    /**
     * Allows the user to manually switch language and persist the choice in SharedPreferences.
     *
     * Dependencies:
     * - [LanguagePreferences.setLanguageOverride].
     * - [LanguageResolver.resolveLanguage].
     *
     * @param context Application context.
     * @param languageCode Canonical language tag (e.g. "en", "es", "de", "zh-TW", "fa") or null to reset.
     */
    fun setLanguage(context: Context, languageCode: String?) {
        val appContext = context.applicationContext
        val prefs = LanguagePreferences(appContext)
        val normalizedCode = languageCode?.let { LanguageResolver.normalizeLanguageCode(it) }
        prefs.setLanguageOverride(normalizedCode)
        if (normalizedCode != null && LanguageResolver.SUPPORTED_LANGUAGES.contains(normalizedCode)) {
            _uiState.value = _uiState.value.copy(
                currentLanguage = normalizedCode,
                isManualLanguageOverride = true
            )
        } else {
            val brainRepo = BrainRepository(appContext)
            val iso = brainRepo.getNetworkCountryIso().ifEmpty {
                Locale.getDefault().country
            }
            val systemLang = Locale.getDefault().toLanguageTag()
            val resolved = LanguageResolver.resolveLanguage(systemLang, iso)
            _uiState.value = _uiState.value.copy(
                currentLanguage = resolved,
                isManualLanguageOverride = false
            )
        }
    }

    /**
     * Enables or disables the debug Force-RTL layout direction override and persists the setting
     * in [LanguagePreferences] so localization testers can inspect RTL mirroring on any screen.
     *
     * @param context Android context used to persist the preference.
     * @param enabled `true` to force RTL layout direction across the UI, `false` to restore
     *   the active language's natural direction.
     */
    fun setForceRtl(context: Context, enabled: Boolean) {
        val prefs = LanguagePreferences(context.applicationContext)
        prefs.setForceRtlEnabled(enabled)
        _uiState.value = _uiState.value.copy(isForceRtl = enabled)
    }

    /**
     * Toggles the debug Force-RTL layout direction override between enabled and disabled.
     *
     * @param context Android context used to persist the updated preference.
     */
    fun toggleForceRtl(context: Context) {
        setForceRtl(context, !_uiState.value.isForceRtl)
    }

    /**
     * Selects a country (either auto-detected or picked via 6-tap menu).
     *
     * Feature:
     * - Updates active country tipping guidelines and cultural notes.
     * - Adapts standard tip percentage to match selected service type.
     * - Auto-switches currency to country's official currency or nearest regional fallback.
     *
     * Dependencies:
     * - [CurrencyOption.fromCode], [CurrencyOption.getNearestCurrencyFor].
     * - [recalculate].
     *
     * @param country Target [CountryTippingData].
     * @param detectedIsoCode Country ISO code.
     */
    fun selectCountry(country: CountryTippingData, detectedIsoCode: String = country.iso) {
        val rule = country.getRuleFor(_uiState.value.selectedServiceType.datasetKey)
        val nearestCurrency = CurrencyOption.fromCode(country.localCurrency)
            ?: CurrencyOption.getNearestCurrencyFor(country.iso, country.baseMatrix)

        _uiState.value = _uiState.value.copy(
            activeCountry = country,
            detectedIso = detectedIsoCode,
            selectedPercent = rule.parseStandardRate(),
            isCustomPercentActive = false,
            selectedCurrency = nearestCurrency
        )
        recalculate()
    }

    /**
     * Updates the bill amount text input and recalculates tips.
     *
     * Feature:
     * - Sanitizes numeric digits and single decimal dot.
     * - Enforces 12-character maximum input length.
     *
     * @param amount Raw input string.
     */
    fun updateBillAmount(amount: String) {
        val sanitized = amount.filter { it.isDigit() || it == '.' }
        if (sanitized.length > 12) return

        val finalAmount = if (sanitized.count { it == '.' } > 1) {
            _uiState.value.billAmountInput
        } else {
            sanitized
        }

        _uiState.value = _uiState.value.copy(billAmountInput = finalAmount)
        recalculate()
    }

    /**
     * Selects a different service type (e.g. Restaurants, Delivery, Takeout, Bar),
     * adapting to the active country's specific guidelines.
     *
     * @param serviceType Target [ServiceType].
     */
    fun selectServiceType(serviceType: ServiceType) {
        val rule = _uiState.value.activeCountry.getRuleFor(serviceType.datasetKey)
        val standardRate = rule.parseStandardRate()

        _uiState.value = _uiState.value.copy(
            selectedServiceType = serviceType,
            selectedPercent = standardRate,
            isCustomPercentActive = false
        )
        recalculate()
    }

    /**
     * Selects a specific tip percentage from preset buttons.
     *
     * @param percent Decimal percentage value (e.g. 0.18 for 18%).
     */
    fun selectPercentage(percent: Double) {
        _uiState.value = _uiState.value.copy(
            selectedPercent = percent,
            isCustomPercentActive = false
        )
        recalculate()
    }

    /**
     * Toggles custom percentage mode and sets custom slider percentage.
     *
     * @param percent Whole percentage value (e.g. 18.5 for 18.5%).
     */
    fun updateCustomPercentage(percent: Double) {
        _uiState.value = _uiState.value.copy(
            selectedPercent = percent / 100.0,
            customPercentValue = percent,
            isCustomPercentActive = true
        )
        recalculate()
    }

    /**
     * Increments split count (number of people sharing bill) up to max 99.
     */
    fun incrementSplit() {
        if (_uiState.value.splitCount < 99) {
            _uiState.value = _uiState.value.copy(splitCount = _uiState.value.splitCount + 1)
            recalculate()
        }
    }

    /**
     * Decrements split count down to minimum 1 person.
     */
    fun decrementSplit() {
        if (_uiState.value.splitCount > 1) {
            _uiState.value = _uiState.value.copy(splitCount = _uiState.value.splitCount - 1)
            recalculate()
        }
    }

    /**
     * Increments bill amount by convenient quick-add chip values (e.g. +$1, +$5, +$10).
     *
     * @param dollars Amount to add to current bill.
     */
    fun addToBill(dollars: Double) {
        val current = _uiState.value.billAmountInput.toDoubleOrNull() ?: 0.0
        val next = current + dollars
        if (next > 1_000_000_000.0) return

        val formatted = if (next.isNaN() || next.isInfinite()) {
            "0.00"
        } else {
            BigDecimal.valueOf(next).setScale(2, RoundingMode.HALF_UP).toString()
        }
        _uiState.value = _uiState.value.copy(billAmountInput = formatted)
        recalculate()
    }

    /**
     * Toggles the Senior Mode accessibility view mode.
     */
    fun toggleSeniorMode() {
        _uiState.value = _uiState.value.copy(isSeniorMode = !_uiState.value.isSeniorMode)
    }

    /**
     * Sets explicit dark mode theme override (or null for system theme), persisting the selection
     * if an application context has been initialized.
     *
     * @param dark True for dark, False for light, null for system.
     */
    fun setDarkMode(dark: Boolean?) {
        hasExplicitThemeInMemory = true
        _uiState.value = _uiState.value.copy(isDarkMode = dark)
        appContext?.let { ThemePreferences(it).setThemeModeOverride(dark) }
    }

    /**
     * Sets explicit dark mode theme override (or null for system theme) and persists the choice
     * in [ThemePreferences] using [context].
     *
     * @param context Android context used to persist the theme selection.
     * @param dark True for dark, False for light, null for system.
     */
    fun setDarkMode(context: Context, dark: Boolean?) {
        appContext = context.applicationContext
        hasExplicitThemeInMemory = true
        ThemePreferences(context.applicationContext).setThemeModeOverride(dark)
        _uiState.value = _uiState.value.copy(isDarkMode = dark)
    }

    /**
     * Updates the active [ColorVisionMode] accessibility palette in memory and persists it
     * if an application context has been initialized.
     *
     * @param mode Target [ColorVisionMode].
     */
    fun setColorVisionMode(mode: ColorVisionMode) {
        hasExplicitColorVisionInMemory = true
        _uiState.value = _uiState.value.copy(colorVisionMode = mode)
        appContext?.let { ThemePreferences(it).setColorVisionMode(mode) }
    }

    /**
     * Updates and persists the selected [ColorVisionMode] accessibility palette in [ThemePreferences].
     *
     * @param context Android context used to persist the selection.
     * @param mode Target [ColorVisionMode].
     */
    fun setColorVisionMode(context: Context, mode: ColorVisionMode) {
        appContext = context.applicationContext
        hasExplicitColorVisionInMemory = true
        ThemePreferences(context.applicationContext).setColorVisionMode(mode)
        _uiState.value = _uiState.value.copy(colorVisionMode = mode)
    }

    /**
     * Selects active currency option for monetary formatting and calculations.
     * When the user picks a currency different from the destination country's local currency,
     * remembers it as their preferred [TippyUiState.homeCurrency] for quick swapping.
     *
     * @param currency Selected [CurrencyOption].
     */
    fun selectCurrency(currency: CurrencyOption) {
        val state = _uiState.value
        val updatedHome = if (currency.code != state.destinationCurrency.code) {
            currency
        } else {
            state.homeCurrency
        }
        _uiState.value = state.copy(
            selectedCurrency = currency,
            homeCurrency = updatedHome
        )
    }

    /**
     * One-tap swap between the user's [TippyUiState.homeCurrency] and the destination country's
     * [TippyUiState.destinationCurrency] (or fallback secondary currency when both match).
     *
     * @param secondaryCurrencyFallback Optional fallback [CurrencyOption] displayed in the
     *   converter card when [TippyUiState.homeCurrency] equals [TippyUiState.destinationCurrency].
     */
    fun swapHomeAndDestinationCurrency(secondaryCurrencyFallback: CurrencyOption? = null) {
        val state = _uiState.value
        val destination = state.destinationCurrency
        val home = state.homeCurrency
        // Prefer the user's explicit/SIM home currency when it differs from destination;
        // otherwise fall back to the region's paired currency (e.g., USD <-> EUR).
        val partnerCurrency = when {
            home.code != destination.code -> home
            secondaryCurrencyFallback != null && secondaryCurrencyFallback.code != destination.code -> secondaryCurrencyFallback
            else -> {
                val resolvedCode = CurrencyConverter.resolveSecondaryCurrencyCode(
                    selectedCurrencyCode = destination.code,
                    countryLocalCurrencyCode = state.activeCountry.localCurrency,
                    countryMatrixCode = state.activeCountry.baseMatrix
                )
                CurrencyOption.fromCode(resolvedCode)
                    ?: if (destination == CurrencyOption.EUR) CurrencyOption.USD else CurrencyOption.EUR
            }
        }
        // Toggle cleanly between the active country's currency and its paired swap partner
        val nextCurrency = if (state.selectedCurrency.code == destination.code) {
            partnerCurrency
        } else {
            destination
        }
        _uiState.value = state.copy(selectedCurrency = nextCurrency)
    }

    /**
     * Rounds up the total bill to the next whole integer by adjusting the tip percentage.
     * If the current total is already a whole integer, advances to the next integer (+1).
     */
    fun roundUpTotal() {
        val bill = _uiState.value.billAmountInput.toDoubleOrNull() ?: 0.0
        val adjustment = TipCalculator.calculateRoundUp(bill, _uiState.value.totalBill) ?: return
        updateCustomPercentage(adjustment.customPercentValue)
    }

    /**
     * Rounds down the total bill to the nearest lower whole integer (ensuring tip >= 0).
     * If the current total is already a whole integer (such as immediately after rounding up),
     * steps down to the previous integer (-1), clamped to at least the bill subtotal.
     */
    fun roundDownTotal() {
        val bill = _uiState.value.billAmountInput.toDoubleOrNull() ?: 0.0
        val adjustment = TipCalculator.calculateRoundDown(bill, _uiState.value.totalBill) ?: return
        updateCustomPercentage(adjustment.customPercentValue)
    }

    /**
     * Resets the entire calculator inputs to default state.
     */
    fun clearAll() {
        val rule = _uiState.value.activeCountry.getRuleFor(_uiState.value.selectedServiceType.datasetKey)
        _uiState.value = _uiState.value.copy(
            billAmountInput = "",
            selectedPercent = rule.parseStandardRate(),
            isCustomPercentActive = false,
            splitCount = 1,
            tipAmount = 0.0,
            totalBill = 0.0,
            sharePerPerson = 0.0
        )
    }

    /**
     * Core mathematical calculation engine computing tip, total bill, and split shares
     * using shared KMP [TipCalculator] 2-decimal HALF_UP precision.
     */
    private fun recalculate() {
        val bill = _uiState.value.billAmountInput.toDoubleOrNull() ?: 0.0
        val result = TipCalculator.calculate(
            bill = bill,
            rate = _uiState.value.selectedPercent,
            split = _uiState.value.splitCount
        )

        _uiState.value = _uiState.value.copy(
            tipAmount = result.tipAmount,
            totalBill = result.totalBill,
            sharePerPerson = result.sharePerPerson
        )
    }

    /**
     * Safely rounds floating point values to 2 decimal places with HALF_UP strategy.
     */
    private fun roundToTwoDecimals(value: Double): Double = TipCalculator.roundToTwoDecimals(value)

    companion object {
        /**
         * Calculates the rounded tip amount (`bill * rate`) with 2-decimal `HALF_UP` precision.
         *
         * @param bill Pre-tip bill subtotal.
         * @param rate Decimal tip fraction (e.g., `0.15`).
         * @return Monetary tip amount rounded to 2 decimal places.
         */
        fun calculateTipAmount(bill: Double, rate: Double): Double =
            TipCalculator.calculateTipAmount(bill, rate)

        /**
         * Calculates the total bill (`bill + tip`) with 2-decimal `HALF_UP` precision.
         *
         * @param bill Pre-tip bill subtotal.
         * @param tip Calculated monetary tip amount.
         * @return Combined total amount rounded to 2 decimal places.
         */
        fun calculateTotalAmount(bill: Double, tip: Double): Double =
            TipCalculator.calculateTotalAmount(bill, tip)

        /**
         * Calculates the per-person split share (`total / split`) with 2-decimal `HALF_UP` precision.
         *
         * @param total Total combined bill amount.
         * @param split Number of people sharing the bill.
         * @return Per-person share rounded to 2 decimal places.
         */
        fun calculateSharePerPerson(total: Double, split: Int): Double =
            TipCalculator.calculateSharePerPerson(total, split)
    }
}
