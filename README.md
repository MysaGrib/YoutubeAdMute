# 🔇 YTAdMute

A very simple Android application that automatically mutes your media volume when a YouTube advertisement starts playing and restores it once the ad ends.

---

# ❗ Disclaimer
This app is pre-configured specifically for the **Czech language**. To adapt the application to your preferred language, simply edit the list of trigger words in `AdMuteService.kt` and replace them with the text that appears on your screen when a YouTube ad shows up.

**What to edit:**
```kotlin
override fun onAccessibilityEvent(event: AccessibilityEvent?) {
    val rootNode = rootInActiveWindow ?: return

    var foundAd = false
    // Replace these with your language's equivalents (e.g., "Ad", "Sponsored", etc.)
    val textTriggers = listOf("Reklama", "Sponzorováno", "Navštívit stránky inzerenta")
    ...
```

