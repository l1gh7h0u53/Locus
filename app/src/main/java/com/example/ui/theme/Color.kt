package com.example.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * Material 3 Expressive color tokens for Locus across three visual tiers:
 * 1. Light Palette (Royal Violet, Teal, Warm Amber accents).
 * 2. Dark Palette (Calmed Midnight Slate, Soft Lilac, Muted Sage).
 * 3. Senior AAA High-Contrast Palettes (Pure black/white surfaces with bold accents).
 */
// Light Theme Palette (Locus Expressive Violet / Lavender / Mint)
val PrimaryLight = Color(0xFF6B2FA8) // Expressive Royal Violet
val OnPrimaryLight = Color(0xFFFFFFFF)
val PrimaryContainerLight = Color(0xFFF2E6FF) // Soft Lavender Pill
val OnPrimaryContainerLight = Color(0xFF280053)

val SecondaryLight = Color(0xFF00796B) // Vibrant Teal Accent
val OnSecondaryLight = Color(0xFFFFFFFF)
val SecondaryContainerLight = Color(0xFFC7F3EA)
val OnSecondaryContainerLight = Color(0xFF00201B)

val TertiaryLight = Color(0xFF8A5100) // Expressive Warm Amber
val OnTertiaryLight = Color(0xFFFFFFFF)
val TertiaryContainerLight = Color(0xFFFFDDB3)
val OnTertiaryContainerLight = Color(0xFF2C1600)

val BackgroundLight = Color(0xFFFBF8FD) // Crisp Clean Off-White with faint violet warmth
val SurfaceLight = Color(0xFFF4EEF8)
val SurfaceContainerLight = Color(0xFFECE4F2)
val SurfaceContainerHighLight = Color(0xFFE6DDEE)
val OnBackgroundLight = Color(0xFF1D1723)
val OnSurfaceLight = Color(0xFF1D1723)
val OnSurfaceVariantLight = Color(0xFF4C4454)
val OutlineLight = Color(0xFF7E7387)
val OutlineVariantLight = Color(0xFFD0C3D9)

// Dark Theme Palette (Locus Balanced & Calmed Midnight Slate / Soft Lavender / Muted Sage / Soft Amber)
// Refined to eliminate excessive vibrancy/glare and maximize readability & comfortable viewing
val PrimaryDark = Color(0xFFC7B6E4) // Calmed, elegant soft lilac with comfortable luminance
val OnPrimaryDark = Color(0xFF321D49)
val PrimaryContainerDark = Color(0xFF45345C) // Deep gentle slate-violet container
val OnPrimaryContainerDark = Color(0xFFEFE8FC) // Crisp readable container text

val SecondaryDark = Color(0xFF82C8BD) // Balanced calm sage-teal accent
val OnSecondaryDark = Color(0xFF003730)
val SecondaryContainerDark = Color(0xFF224842)
val OnSecondaryContainerDark = Color(0xFFAEF0E5)

val TertiaryDark = Color(0xFFFFD28E) // Warm luminous amber gold for advice icon
val OnTertiaryDark = Color(0xFF452B00)
val TertiaryContainerDark = Color(0xFF3A2914) // Deep warm slate amber container
val OnTertiaryContainerDark = Color(0xFFFFF0DC) // High-contrast, crystal clear legible cream text

val BackgroundDark = Color(0xFF141217) // Soothing, deep neutral slate-dark
val SurfaceDark = Color(0xFF1D1A21) // Balanced dark surface without chromatic glare
val SurfaceContainerDark = Color(0xFF25222A) // Grounded, comfortable card container
val SurfaceContainerHighDark = Color(0xFF2E2A34) // Elevated surface container
val OnBackgroundDark = Color(0xFFE8E3EB) // High-readability crisp off-white
val OnSurfaceDark = Color(0xFFE8E3EB)
val OnSurfaceVariantDark = Color(0xFFCFC8D3) // Calmed, highly legible secondary text
val OutlineDark = Color(0xFF918B96)
val OutlineVariantDark = Color(0xFF47424C)

// Senior High-Contrast Expressive Palette (AAA Accessible)
val SeniorBackgroundLight = Color(0xFFFFFFFF)
val SeniorSurfaceLight = Color(0xFFFFFFFF)
val SeniorSurfaceContainerLight = Color(0xFFF4F0F8)
val SeniorOnBackgroundLight = Color(0xFF000000)
val SeniorOnSurfaceLight = Color(0xFF000000)
val SeniorPrimaryLight = Color(0xFF4A0072) // High-contrast Deep Indigo Violet
val SeniorSecondaryLight = Color(0xFF004D40) // High-contrast Deep Pine
val SeniorOutlineLight = Color(0xFF000000)

val SeniorBackgroundDark = Color(0xFF000000)
val SeniorSurfaceDark = Color(0xFF121016)
val SeniorSurfaceContainerDark = Color(0xFF1E1A24)
val SeniorOnBackgroundDark = Color(0xFFFFFFFF)
val SeniorOnSurfaceDark = Color(0xFFFFFFFF)
val SeniorPrimaryDark = Color(0xFFDFC4EB) // Crisp High-contrast Pastel Lilac
val SeniorSecondaryDark = Color(0xFF76E8C2) // Balanced Accessible Mint
val SeniorOutlineDark = Color(0xFFFFFFFF)

// =========================================================================================
// Color-Blindness Accessibility Palettes (Okabe-Ito & WCAG AA/AAA Luminance Separation)
// =========================================================================================

// 1. Red-Green Safe (Protanopia / Deuteranopia): Deep Cobalt Blue + Amber Gold + Sky Cyan
val RedGreenPrimaryLight = Color(0xFF0052A5)
val RedGreenOnPrimaryLight = Color(0xFFFFFFFF)
val RedGreenPrimaryContainerLight = Color(0xFFD6E6FF)
val RedGreenOnPrimaryContainerLight = Color(0xFF001B3D)
val RedGreenSecondaryLight = Color(0xFF9C5400) // Warm Ochre Amber (maximally distinct from Cobalt Blue)
val RedGreenOnSecondaryLight = Color(0xFFFFFFFF)
val RedGreenSecondaryContainerLight = Color(0xFFFFE0B8)
val RedGreenOnSecondaryContainerLight = Color(0xFF331800)
val RedGreenTertiaryLight = Color(0xFF006783) // Deep Sky Teal
val RedGreenOnTertiaryLight = Color(0xFFFFFFFF)
val RedGreenTertiaryContainerLight = Color(0xFFC2EBFF)
val RedGreenOnTertiaryContainerLight = Color(0xFF001F29)
val RedGreenErrorLight = Color(0xFF8C3B00)
val RedGreenErrorContainerLight = Color(0xFFFFDBCC)

val RedGreenPrimaryDark = Color(0xFF8FC2FF)
val RedGreenOnPrimaryDark = Color(0xFF002F65)
val RedGreenPrimaryContainerDark = Color(0xFF0A437E)
val RedGreenOnPrimaryContainerDark = Color(0xFFDCEBFF)
val RedGreenSecondaryDark = Color(0xFFFFC145)
val RedGreenOnSecondaryDark = Color(0xFF422100)
val RedGreenSecondaryContainerDark = Color(0xFF5D3400)
val RedGreenOnSecondaryContainerDark = Color(0xFFFFE4BE)
val RedGreenTertiaryDark = Color(0xFF6FD0FF)
val RedGreenOnTertiaryDark = Color(0xFF003546)
val RedGreenTertiaryContainerDark = Color(0xFF0C4A5F)
val RedGreenOnTertiaryContainerDark = Color(0xFFD6F3FF)
val RedGreenBackgroundDark = Color(0xFF10141A)
val RedGreenSurfaceDark = Color(0xFF171C24)
val RedGreenSurfaceContainerDark = Color(0xFF202631)
val RedGreenSurfaceContainerHighDark = Color(0xFF29313F)

// 2. Blue-Yellow Safe (Tritanopia): Crimson Rose + Vivid Cyan-Teal + Slate Plum
val BlueYellowPrimaryLight = Color(0xFFA80046)
val BlueYellowOnPrimaryLight = Color(0xFFFFFFFF)
val BlueYellowPrimaryContainerLight = Color(0xFFFFD9E2)
val BlueYellowOnPrimaryContainerLight = Color(0xFF3E0017)
val BlueYellowSecondaryLight = Color(0xFF006B74)
val BlueYellowOnSecondaryLight = Color(0xFFFFFFFF)
val BlueYellowSecondaryContainerLight = Color(0xFFBDF2F7)
val BlueYellowOnSecondaryContainerLight = Color(0xFF002023)
val BlueYellowTertiaryLight = Color(0xFF5E3B5A)
val BlueYellowOnTertiaryLight = Color(0xFFFFFFFF)
val BlueYellowTertiaryContainerLight = Color(0xFFF2DAF0)
val BlueYellowOnTertiaryContainerLight = Color(0xFF261224)

val BlueYellowPrimaryDark = Color(0xFFFF85B3)
val BlueYellowOnPrimaryDark = Color(0xFF5C0025)
val BlueYellowPrimaryContainerDark = Color(0xFF7B163C)
val BlueYellowOnPrimaryContainerDark = Color(0xFFFFDFE8)
val BlueYellowSecondaryDark = Color(0xFF7AE4EC)
val BlueYellowOnSecondaryDark = Color(0xFF00363B)
val BlueYellowSecondaryContainerDark = Color(0xFF0B4E54)
val BlueYellowOnSecondaryContainerDark = Color(0xFFC4F6FA)
val BlueYellowTertiaryDark = Color(0xFFDDB7D8)
val BlueYellowOnTertiaryDark = Color(0xFF3B1F38)
val BlueYellowTertiaryContainerDark = Color(0xFF4F2F4C)
val BlueYellowOnTertiaryContainerDark = Color(0xFFF7E2F4)
val BlueYellowBackgroundDark = Color(0xFF161216)
val BlueYellowSurfaceDark = Color(0xFF1F191F)
val BlueYellowSurfaceContainerDark = Color(0xFF292229)
val BlueYellowSurfaceContainerHighDark = Color(0xFF342B34)

// 3. Monochrome High Contrast (Achromatopsia): Pure luminance tiers & crisp borders
val MonoPrimaryLight = Color(0xFF141414)
val MonoOnPrimaryLight = Color(0xFFFFFFFF)
val MonoPrimaryContainerLight = Color(0xFFDADADA)
val MonoOnPrimaryContainerLight = Color(0xFF000000)
val MonoSecondaryLight = Color(0xFF3D3D3D)
val MonoOnSecondaryLight = Color(0xFFFFFFFF)
val MonoSecondaryContainerLight = Color(0xFFE6E6E6)
val MonoOnSecondaryContainerLight = Color(0xFF121212)
val MonoBackgroundLight = Color(0xFFFAFAFA)
val MonoSurfaceLight = Color(0xFFFFFFFF)
val MonoSurfaceContainerLight = Color(0xFFEEEEEE)
val MonoSurfaceContainerHighLight = Color(0xFFE2E2E2)
val MonoOutlineLight = Color(0xFF222222)

val MonoPrimaryDark = Color(0xFFF5F5F5)
val MonoOnPrimaryDark = Color(0xFF0A0A0A)
val MonoPrimaryContainerDark = Color(0xFF3A3A3A)
val MonoOnPrimaryContainerDark = Color(0xFFFFFFFF)
val MonoSecondaryDark = Color(0xFFD0D0D0)
val MonoOnSecondaryDark = Color(0xFF121212)
val MonoSecondaryContainerDark = Color(0xFF2C2C2C)
val MonoOnSecondaryContainerDark = Color(0xFFF2F2F2)
val MonoBackgroundDark = Color(0xFF0A0A0A)
val MonoSurfaceDark = Color(0xFF141414)
val MonoSurfaceContainerDark = Color(0xFF1F1F1F)
val MonoSurfaceContainerHighDark = Color(0xFF2B2B2B)
val MonoOutlineDark = Color(0xFFE8E8E8)

