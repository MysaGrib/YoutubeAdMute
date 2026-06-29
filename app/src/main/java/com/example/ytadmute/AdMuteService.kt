package com.example.ytadmute

import android.accessibilityservice.AccessibilityService
import android.content.Context
import android.media.AudioManager
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class AdMuteService : AccessibilityService() {

    private lateinit var audioManager: AudioManager
    private var isCurrentlyMuted = false

    override fun onServiceConnected() {
        super.onServiceConnected()
        audioManager = getSystemService(Context.AUDIO_SERVICE) as AudioManager
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        val rootNode = rootInActiveWindow ?: return

        var foundAd = false
        val textTriggers = listOf("Reklama", "Ad", "Sponzorováno", "Navštívit stránky inzerenta")

        for (trigger in textTriggers) {
            val nodes = rootNode.findAccessibilityNodeInfosByText(trigger)
            for (node in nodes) {
                val nodeText = node.text?.toString()?.trim() ?: ""

                if (nodeText == "Reklama" || nodeText == "Ad" || nodeText == "Sponzorováno" || nodeText.contains("Navštívit stránky inzerenta")) {
                    if (trigger == "Ad" && nodeText.length > 3) {
                    } else {
                        foundAd = true
                    }
                }
                node.recycle()
            }
            if (foundAd) break
        }

        if (foundAd && !isCurrentlyMuted) {
            audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, 0, 0)
            isCurrentlyMuted = true
        } else if (!foundAd && isCurrentlyMuted) {
            audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, 7, 0)
            isCurrentlyMuted = false
        }

        rootNode.recycle()
    }

    override fun onInterrupt() {
        if (isCurrentlyMuted) {
            audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, 7, 0)
            isCurrentlyMuted = false
        }
    }
}