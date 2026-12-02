package com.lagradost.cloudstream.desktop.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.platform.Font

private val GothicFont = FontFamily(
    Font("fonts/GrenzeGotisch-Regular.ttf", FontWeight.Normal),
    Font("fonts/GrenzeGotisch-Medium.ttf", FontWeight.Medium),
    Font("fonts/GrenzeGotisch-SemiBold.ttf", FontWeight.SemiBold),
    Font("fonts/GrenzeGotisch-Bold.ttf", FontWeight.Bold),
    Font("fonts/GrenzeGotisch-ExtraBold.ttf", FontWeight.ExtraBold)
)

private val GothicTypography = with(Typography()) {
    copy(
        displayLarge = displayLarge.copy(fontFamily = GothicFont),
        displayMedium = displayMedium.copy(fontFamily = GothicFont),
        displaySmall = displaySmall.copy(fontFamily = GothicFont),
        headlineLarge = headlineLarge.copy(fontFamily = GothicFont),
        headlineMedium = headlineMedium.copy(fontFamily = GothicFont),
        headlineSmall = headlineSmall.copy(fontFamily = GothicFont),
        titleLarge = titleLarge.copy(fontFamily = GothicFont),
        titleMedium = titleMedium.copy(fontFamily = GothicFont),
        titleSmall = titleSmall.copy(fontFamily = GothicFont),
        bodyLarge = bodyLarge.copy(fontFamily = GothicFont),
        bodyMedium = bodyMedium.copy(fontFamily = GothicFont),
        bodySmall = bodySmall.copy(fontFamily = GothicFont),
        labelLarge = labelLarge.copy(fontFamily = GothicFont),
        labelMedium = labelMedium.copy(fontFamily = GothicFont),
        labelSmall = labelSmall.copy(fontFamily = GothicFont)
    )
}

private val Moonlight = Color(0xFFDDDDDD)
private val DarkForeground = Color(0xFFEEEEEE)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFC8C8C8),       // Silver accent
    onPrimary = Color(0xFF151515),
    primaryContainer = Color(0xFF292929),
    onPrimaryContainer = Moonlight,
    secondary = Color(0xFF292929),
    onSecondary = Moonlight,
    secondaryContainer = Color(0xFF303030),
    onSecondaryContainer = Moonlight,
    tertiary = Color(0xFFD3D3D3),
    onTertiary = Color(0xFF151515),
    background = Color(0xFF111111),    // Charcoal backdrop
    onBackground = DarkForeground,
    surface = Color(0xFF191919),       // Surface cards
    onSurface = DarkForeground,
    surfaceVariant = Color(0xFF242424),
    onSurfaceVariant = Color(0xFFBBBBBB),
    surfaceTint = Moonlight,
    outline = Color(0xFF888888),
    outlineVariant = Color(0xFF353535),
    error = Color(0xFFF2A2A8),
    onError = Color(0xFF151515)
)

// Burgundy Wine: https://21st.dev/@serafimcloud/themes/burgundy-wine
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF800020),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF4E7EA),
    onPrimaryContainer = Color(0xFF800020),
    secondary = Color(0xFFF4E7EA),
    onSecondary = Color(0xFF800020),
    secondaryContainer = Color(0xFFEEDFE2),
    onSecondaryContainer = Color(0xFF3D0A0D),
    tertiary = Color(0xFF9A1B32),
    onTertiary = Color.White,
    background = Color(0xFFFDF8F9),
    onBackground = Color(0xFF3D0A0D),
    surface = Color.White,
    onSurface = Color(0xFF3D0A0D),
    surfaceVariant = Color(0xFFF4E7EA),
    onSurfaceVariant = Color(0xFF7C5C5F),
    outline = Color(0xFF9F737D),
    outlineVariant = Color(0xFFE5D1D4),
    error = Color(0xFFBE123C),
    onError = Color.White
)

private val LocalDarkTheme = staticCompositionLocalOf { true }

val SurfaceBase: Color
    @Composable get() = MaterialTheme.colorScheme.background
val SurfaceLayer: Color
    @Composable get() = MaterialTheme.colorScheme.surface
val SurfaceCard: Color
    @Composable get() = MaterialTheme.colorScheme.surfaceVariant
val SurfaceHover: Color
    @Composable get() = MaterialTheme.colorScheme.secondaryContainer
val BorderSubtle: Color
    @Composable get() = MaterialTheme.colorScheme.outlineVariant
val BorderDefault: Color
    @Composable get() = MaterialTheme.colorScheme.outline
val TextPrimary: Color
    @Composable get() = MaterialTheme.colorScheme.onSurface
val TextSecondary: Color
    @Composable get() = MaterialTheme.colorScheme.onSurfaceVariant
val TextTertiary: Color
    @Composable get() = MaterialTheme.colorScheme.onSurfaceVariant
val Accent: Color
    @Composable get() = MaterialTheme.colorScheme.primary
val AccentText: Color
    @Composable get() = if (LocalDarkTheme.current) Moonlight else MaterialTheme.colorScheme.primary
val AccentHover: Color
    @Composable get() = if (LocalDarkTheme.current) Moonlight else MaterialTheme.colorScheme.tertiary
val OnAccent: Color
    @Composable get() = MaterialTheme.colorScheme.onPrimary
val ErrorColor: Color
    @Composable get() = MaterialTheme.colorScheme.error
val WarningColor: Color
    @Composable get() = if (LocalDarkTheme.current) Color(0xFFE4C187) else Color(0xFF8A4B00)
// Media overlays stay dark in both themes, so their accent needs its own contrast.
val MediaAccent: Color
    @Composable get() = if (LocalDarkTheme.current) Moonlight else Color(0xFFFF8FA3)
val SidebarBackground: Color
    @Composable get() = if (LocalDarkTheme.current) Color(0xFF0B0B0B) else Color(0xFF3D0A0D)
val SidebarForeground: Color
    @Composable get() = if (LocalDarkTheme.current) TextPrimary else Color(0xFFFDF8F9)
val SidebarHover: Color
    @Composable get() = if (LocalDarkTheme.current) SurfaceLayer else Color(0xFF591116)
val SidebarBorder: Color
    @Composable get() = SidebarHover
val SidebarAccent: Color
    @Composable get() = if (LocalDarkTheme.current) Accent else Color(0xFFEA869A)

@Composable
fun CloudStreamDesktopTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    CompositionLocalProvider(LocalDarkTheme provides darkTheme) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = GothicTypography,
            content = content
        )
    }
}
