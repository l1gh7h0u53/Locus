package com.example.ui.theme

import androidx.annotation.StringRes
import com.example.R

/**
 * =========================================================================================
 * FEATURE: Color-Blindness Accessibility Palettes (ColorVisionMode)
 * =========================================================================================
 *
 * Description:
 * Defines color-vision-deficiency-safe Material 3 palettes that bypass dynamic wallpaper
 * extraction and pair safe, high-contrast chromatic separation with non-color icons and
 * diagonal surface patterns:
 * - [STANDARD]: Default Material 3 Expressive / Dynamic Monet palette.
 * - [RED_GREEN_SAFE]: Okabe-Ito inspired Deep Blue / Amber / Teal palette for Protanopia & Deuteranopia.
 * - [BLUE_YELLOW_SAFE]: Rose / Cyan / Plum palette for Tritanopia.
 * - [MONOCHROME_HIGH_CONTRAST]: Pure luminance-separated grayscale palette for Achromatopsia.
 * =========================================================================================
 */
enum class ColorVisionMode(
    val storageKey: String,
    @StringRes val titleRes: Int,
    @StringRes val descRes: Int,
    val tagSuffix: String
) {
    STANDARD(
        storageKey = "standard",
        titleRes = R.string.color_vision_standard,
        descRes = R.string.color_vision_standard_desc,
        tagSuffix = "standard"
    ),
    RED_GREEN_SAFE(
        storageKey = "red_green_safe",
        titleRes = R.string.color_vision_red_green,
        descRes = R.string.color_vision_red_green_desc,
        tagSuffix = "red_green"
    ),
    BLUE_YELLOW_SAFE(
        storageKey = "blue_yellow_safe",
        titleRes = R.string.color_vision_blue_yellow,
        descRes = R.string.color_vision_blue_yellow_desc,
        tagSuffix = "blue_yellow"
    ),
    MONOCHROME_HIGH_CONTRAST(
        storageKey = "monochrome_high_contrast",
        titleRes = R.string.color_vision_monochrome,
        descRes = R.string.color_vision_monochrome_desc,
        tagSuffix = "monochrome"
    );

    companion object {
        /**
         * Resolves a persisted [storageKey] back into a [ColorVisionMode], defaulting to [STANDARD].
         *
         * @param key Raw string stored in preferences.
         * @return Matching [ColorVisionMode], or [STANDARD] if unrecognized or null.
         */
        fun fromStorageKey(key: String?): ColorVisionMode {
            return entries.firstOrNull { it.storageKey == key } ?: STANDARD
        }
    }
}
