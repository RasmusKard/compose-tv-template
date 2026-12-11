---
name: tv-design
description: Where to find Google's Android TV design guidance and the few rules every TV screen must meet (safe area, focus states, text size, contrast, colour). Load before designing, theming, styling or reviewing a screen or component.
---

# TV design

How code applies these rules is in the `compose-tv` skill. Read the guide for the area you are working on before you design it:

| The work | Read first |
|---|---|
| Any new screen or flow | [Design for TV](https://developer.android.com/design/ui/tv) and the [TV app quality checklist](https://developer.android.com/docs/quality-guidelines/tv-app-quality) |
| Layout, grids, rows, spacing | [Layouts](https://developer.android.com/design/ui/tv/guides/styles/layouts) |
| Focus looks and states | [Focus system](https://developer.android.com/design/ui/tv/guides/styles/focus-system) |
| Text | [Typography](https://developer.android.com/design/ui/tv/guides/styles/typography) |
| Colour and theme | [Colour system](https://developer.android.com/design/ui/tv/guides/styles/color-system) and [Colour on TV](https://developer.android.com/design/ui/tv/guides/foundations/color-on-tv) |
| Navigation and the Back key | [TV navigation](https://developer.android.com/training/tv/get-started/navigation) |
| Screen readers and text scale | [TV accessibility](https://developer.android.com/training/tv/accessibility) |

## Rules

From the [layouts](https://developer.android.com/design/ui/tv/guides/styles/layouts) guide:

- Design at 960 by 540 dp. Keep text and controls 48 dp from the left and right edges and 27 dp from the top and bottom (96 and 54 px on a 1080p screenshot). Let backgrounds fill the whole screen.
- Leave room between items for their focused size, so a focused item does not overlap its neighbours.

From the [focus system](https://developer.android.com/design/ui/tv/guides/styles/focus-system) guide:

- Show focus with scale, border, glow and colour. Google's default scales are 1.025, 1.05 and 1.1.
- Design the default, focused and pressed states, and disabled and selected where they apply. A disabled element shows lower prominence through its background colour and opacity.

From the [colour system](https://developer.android.com/design/ui/tv/guides/styles/color-system) and [colour on TV](https://developer.android.com/design/ui/tv/guides/foundations/color-on-tv) guides:

- Build from a dark theme and avoid white backgrounds.
- Never rely on colour alone to carry information.
- Gradients band on TV panels. Use solid colours or subtle gradients.

From [TV accessibility](https://developer.android.com/training/tv/accessibility):

- Layouts still fit when the viewer raises the text scale, which Android 12 and later allow.

From [WCAG 2.2](https://www.w3.org/TR/WCAG22/), which Google's TV guides ask for without a number:

- Text contrasts at least 4.5 to 1 with its background, large text at least 3 to 1 (1.4.3).
- The parts that show a control and its focused or selected state contrast at least 3 to 1 with what is next to them ([1.4.11](https://www.w3.org/WAI/WCAG22/Understanding/non-text-contrast.html)).

This template's own choice, which no Google guide states:

- No text smaller than 12 sp. tv-material's default `labelSmall` is 11 sp, so do not use it unchanged.

## Review on a device

```bash
./gradlew installDebug
adb shell am start -n <applicationId>/.MainActivity
adb shell input keyevent KEYCODE_DPAD_RIGHT    # move like a remote: DPAD_*, DPAD_CENTER, BACK
adb exec-out screencap -p > screen.png
adb shell settings put system font_scale 1.3   # check larger text, then set back to 1.0
```

Check each screenshot against the rules above, and the focused element in each state.
