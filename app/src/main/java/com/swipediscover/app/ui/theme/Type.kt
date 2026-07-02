package com.swipediscover.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import com.swipediscover.app.R

// Inter (variable font) — matches the web Figma design which uses Inter throughout.
private fun inter(weight: Int) = Font(
    resId = R.font.inter_variable,
    weight = FontWeight(weight),
    variationSettings = FontVariation.Settings(FontVariation.weight(weight))
)

val Inter = FontFamily(
    inter(400),
    inter(500),
    inter(600),
    inter(700),
)

private val default = Typography()

val AppTypography = Typography(
    displayLarge = default.displayLarge.copy(fontFamily = Inter),
    displayMedium = default.displayMedium.copy(fontFamily = Inter),
    displaySmall = default.displaySmall.copy(fontFamily = Inter),
    headlineLarge = default.headlineLarge.copy(fontFamily = Inter),
    headlineMedium = default.headlineMedium.copy(fontFamily = Inter),
    headlineSmall = default.headlineSmall.copy(fontFamily = Inter),
    titleLarge = default.titleLarge.copy(fontFamily = Inter),
    titleMedium = default.titleMedium.copy(fontFamily = Inter),
    titleSmall = default.titleSmall.copy(fontFamily = Inter),
    bodyLarge = default.bodyLarge.copy(fontFamily = Inter),
    bodyMedium = default.bodyMedium.copy(fontFamily = Inter),
    bodySmall = default.bodySmall.copy(fontFamily = Inter),
    labelLarge = default.labelLarge.copy(fontFamily = Inter),
    labelMedium = default.labelMedium.copy(fontFamily = Inter),
    labelSmall = default.labelSmall.copy(fontFamily = Inter),
)
