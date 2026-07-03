# 🔇 YTAdMute

A very simple Android application that automatically mutes your media volume when a YouTube advertisement starts playing and restores it once the ad ends.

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
# ⚠️ Known Issues

Since YouTube actively tries to prevent ad-blocking and layout analysis, there are a few bugs caused by the way the YouTube app dynamically handles its user interface. They don't happen every time, it's occasionall and a restart of the Youtube app should resolve these problems:

1. **The Subtitle Bug:** YouTube occasionally tries to "sabotage" the detection by automatically enabling subtitles after certain ads. Because captions stream text continuously, they can occasionally trigger a false positive and mute the audio out of nowhere.
   
2. **Overlay Banner Ads:** When a smaller banner ad pops up covering only a quarter of the screen, the app doesn't mute the audio immediately (which is fine). However, **clicking the 'X' button to close the banner or wainting for it to close automatically**, causes the app to suddenly mute the audio. You have to then manually turn the volume back up.
