package com.transfergo.designsystem.tokens

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * TG Android Shadow Design Tokens
 *
 * Source: Figma Foundations — Shadow/Elevation
 * https://www.figma.com/design/jg7tG0X7wEkfXPeZYUPsT3/Foundations?node-id=148-1276
 *
 * Usage (Compose):
 * ```kotlin
 * Box(
 *     modifier = Modifier
 *         .shadow(
 *             elevation = ShadowTokens.ElevationM.elevation,
 *             shape = RoundedCornerShape(12.dp),
 *             ambientColor = ShadowTokens.ElevationM.color,
 *             spotColor = ShadowTokens.ElevationM.color
 *         )
 * )
 * ```
 *
 * For precise CSS-like drop shadows in Compose use the
 * `graphicsLayer` + `RenderEffect` API (API 31+) or
 * a custom `DrawModifier` for older targets.
 */
object ShadowTokens {

    /**
     * Represents a single shadow token definition.
     *
     * @param offsetX   Horizontal shadow offset in dp (positive = right)
     * @param offsetY   Vertical shadow offset in dp (positive = down)
     * @param blur      Blur radius in dp
     * @param spread    Spread radius in dp (negative = inset/shrink)
     * @param color     Shadow color with embedded alpha
     * @param elevation Material elevation approximation for View system
     */
    data class ShadowToken(
        val offsetX: Dp,
        val offsetY: Dp,
        val blur: Dp,
        val spread: Dp,
        val color: Color,
        val elevation: Dp,
    )

    // ─────────────────────────────────────────────────────────────
    // Elevation Shadows
    // ─────────────────────────────────────────────────────────────

    /**
     * Shadow/Elevation/XS
     * Figma: Effects/Shadow/Drop/XS/Elevation
     * Subtle lift — use for chips, tags, small interactive elements.
     *
     * offsetX=0, offsetY=1dp, blur=4dp, spread=0
     * Color: #03032F at 10% opacity
     */
    val ElevationXS = ShadowToken(
        offsetX  = 0.dp,
        offsetY  = 1.dp,
        blur     = 4.dp,
        spread   = 0.dp,
        color    = Color(0x1A03032F),
        elevation = 2.dp,
    )

    /**
     * Shadow/Elevation/S
     * Figma: Effects/Shadow/Drop/S/Elevation
     * Light ambient glow — use for cards, bottom sheets.
     *
     * offsetX=0, offsetY=0dp, blur=16dp, spread=0
     * Color: #081A63 at 16% opacity
     */
    val ElevationS = ShadowToken(
        offsetX  = 0.dp,
        offsetY  = 0.dp,
        blur     = 16.dp,
        spread   = 0.dp,
        color    = Color(0x29081A63),
        elevation = 4.dp,
    )

    /**
     * Shadow/Elevation/M
     * Figma: Effects/Shadow/Drop/M/Elevation
     * Medium elevation — use for modals, drawers, floating panels.
     *
     * offsetX=0, offsetY=4dp, blur=16dp, spread=0
     * Color: #081A63 at 16% opacity
     */
    val ElevationM = ShadowToken(
        offsetX  = 0.dp,
        offsetY  = 4.dp,
        blur     = 16.dp,
        spread   = 0.dp,
        color    = Color(0x29081A63),
        elevation = 8.dp,
    )

    /**
     * Shadow/Elevation/L
     * Figma: Effects/Shadow/Drop/L/Elevation
     * High elevation — use for dialogs, popovers, dropdown menus.
     *
     * offsetX=0, offsetY=8dp, blur=14dp, spread=-10dp
     * Color: #03032F at 60% opacity
     */
    val ElevationL = ShadowToken(
        offsetX  = 0.dp,
        offsetY  = 8.dp,
        blur     = 14.dp,
        spread   = (-10).dp,
        color    = Color(0x9903032F),
        elevation = 16.dp,
    )

    // ─────────────────────────────────────────────────────────────
    // Functional Shadow
    // ─────────────────────────────────────────────────────────────

    /**
     * Shadow/Functional
     * Figma: Effects/Shadow/Drop/S/Functional
     * Neutral utility shadow — use for input fields, button focus rings,
     * interactive surfaces that need separation without strong elevation.
     *
     * offsetX=0, offsetY=2dp, blur=20dp, spread=0
     * Color: #111111 at 6% opacity
     */
    val Functional = ShadowToken(
        offsetX  = 0.dp,
        offsetY  = 2.dp,
        blur     = 20.dp,
        spread   = 0.dp,
        color    = Color(0x0F111111),
        elevation = 4.dp,
    )

    // ─────────────────────────────────────────────────────────────
    // Convenience — ordered scale
    // ─────────────────────────────────────────────────────────────

    /** All elevation shadows ordered from lowest to highest. */
    val elevationScale: List<ShadowToken> = listOf(
        ElevationXS,
        ElevationS,
        ElevationM,
        ElevationL,
    )
}
