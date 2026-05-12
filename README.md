# TG Android — Shadow Tokens

> **Source:** [Figma Foundations · Shadow/Elevation](https://www.figma.com/design/jg7tG0X7wEkfXPeZYUPsT3/Foundations?node-id=148-1276)
> **Platform:** Android (Compose + View system)

---

## Token Reference

| Token | Offset X | Offset Y | Blur | Spread | Color | Alpha | Material Elevation |
|---|---|---|---|---|---|---|---|
| `ElevationXS` | 0 | 1dp | 4dp | 0 | `#03032F` | 10% | 2dp |
| `ElevationS` | 0 | 0 | 16dp | 0 | `#081A63` | 16% | 4dp |
| `ElevationM` | 0 | 4dp | 16dp | 0 | `#081A63` | 16% | 8dp |
| `ElevationL` | 0 | 8dp | 14dp | −10dp | `#03032F` | 60% | 16dp |
| `Functional` | 0 | 2dp | 20dp | 0 | `#111111` | 6% | 4dp |

---

## Files

| File | Purpose |
|---|---|
| `ShadowTokens.kt` | Kotlin object for Jetpack Compose — use with `Modifier.shadow()` |
| `shadow_dimensions.xml` | Dimension resources for the View system |
| `shadow_colors.xml` | Color resources in Android ARGB format |

---

## Usage

### Jetpack Compose

```kotlin
import com.transfergo.designsystem.tokens.ShadowTokens

// Card with medium elevation shadow
Card(
    modifier = Modifier.shadow(
        elevation    = ShadowTokens.ElevationM.elevation,
        shape        = RoundedCornerShape(12.dp),
        ambientColor = ShadowTokens.ElevationM.color,
        spotColor    = ShadowTokens.ElevationM.color,
    )
) { ... }
```

### View system (XML)

```xml
<!-- CardView — uses Material elevation -->
<androidx.cardview.widget.CardView
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    app:cardElevation="@dimen/shadow_elevation_m"
    app:cardBackgroundColor="@color/white" />
```

---

## Android Shadow Notes

Android does not support CSS `box-shadow` spread natively. The mapping strategy used here:

- **offsetX / offsetY / blur** → used directly in Compose `RenderEffect` (API 31+) or a custom `DrawModifier`
- **spread** → approximated via layer scaling in custom drawables; negative spread (ElevationL) clips the shadow inward
- **elevation** → Material Design approximation for `CardView`, `MaterialCardView`, and Compose `Modifier.shadow()`
- **color** → passed as `ambientColor` + `spotColor` in Compose; referenced via `@color/shadow_*` in XML

For pixel-perfect Figma shadows on Android (API 31+), use:

```kotlin
Modifier.graphicsLayer {
    renderEffect = BlurMaskFilter(blurRadius, BlurMaskFilter.Blur.NORMAL)
        .toRenderEffect()
}
```
