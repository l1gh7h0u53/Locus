package com.example.preferences

import android.content.Context
import android.content.SharedPreferences
import com.example.ui.theme.ColorVisionMode

/**
 * =========================================================================================
 * FEATURE: Persistent Theme Mode & Color Vision Override Storage (ThemePreferences)
 * =========================================================================================
 *
 * Description:
 * Manages [SharedPreferences] persistence for:
 * 1. The user's explicit appearance choice:
 *    - `null`: Follow Android device system theme (default).
 *    - `false`: Always render Light Mode, even when the system is in Dark Mode.
 *    - `true`: Always render Dark Mode, even when the system is in Light Mode.
 * 2. The active [ColorVisionMode] accessibility palette (Standard, Red-Green Safe,
 *    Blue-Yellow Safe, Monochrome High-Contrast).
 *
 * Dependencies:
 * - [android.content.SharedPreferences]: Private key-value storage.
 * - Used by [com.example.TippyViewModel] during initialization and theme switching.
 * =========================================================================================
 */
class ThemePreferences(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    /**
     * Retrieves the persisted theme override, or `null` if following system appearance.
     *
     * @return `true` for forced dark mode, `false` for forced light mode, or `null` for system.
     */
    fun getThemeModeOverride(): Boolean? {
        return when (prefs.getString(KEY_THEME_MODE, MODE_SYSTEM)) {
            MODE_LIGHT -> false
            MODE_DARK -> true
            else -> null
        }
    }

    /**
     * Persists the selected theme override (`true` = Dark, `false` = Light, `null` = System).
     *
     * @param darkMode Explicit theme override, or `null` to restore following system settings.
     */
    fun setThemeModeOverride(darkMode: Boolean?) {
        val value = when (darkMode) {
            false -> MODE_LIGHT
            true -> MODE_DARK
            null -> MODE_SYSTEM
        }
        prefs.edit().putString(KEY_THEME_MODE, value).apply()
    }

    /**
     * Retrieves the persisted [ColorVisionMode], defaulting to [ColorVisionMode.STANDARD].
     *
     * @return Persisted [ColorVisionMode] accessibility palette.
     */
    fun getColorVisionMode(): ColorVisionMode {
        val raw = prefs.getString(KEY_COLOR_VISION_MODE, ColorVisionMode.STANDARD.storageKey)
        return ColorVisionMode.fromStorageKey(raw)
    }

    /**
     * Persists the selected [ColorVisionMode] accessibility palette.
     *
     * @param mode Target [ColorVisionMode].
     */
    fun setColorVisionMode(mode: ColorVisionMode) {
        prefs.edit().putString(KEY_COLOR_VISION_MODE, mode.storageKey).apply()
    }

    companion object {
        private const val PREFS_NAME = "locus_theme_prefs"
        private const val KEY_THEME_MODE = "pref_theme_mode"
        private const val KEY_COLOR_VISION_MODE = "pref_color_vision_mode"
        private const val MODE_SYSTEM = "system"
        private const val MODE_LIGHT = "light"
        private const val MODE_DARK = "dark"
    }
}
