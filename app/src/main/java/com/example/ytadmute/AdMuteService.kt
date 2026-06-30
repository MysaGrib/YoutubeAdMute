package com.example.ytadmute

import android.accessibilityservice.AccessibilityService
import android.content.Context
import android.media.AudioManager
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class AdMuteService : AccessibilityService() {

    private lateinit var audioManager: AudioManager
    private var isCurrentlyMuted = false
    private var previousVolume = 0

    override fun onServiceConnected() {
        super.onServiceConnected()
        audioManager = getSystemService(Context.AUDIO_SERVICE) as AudioManager
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        val rootNode = rootInActiveWindow ?: return

        var foundAd = false
        val textTriggers = listOf("Reklama", "Sponzorováno", "Navštívit stránky inzerenta")

        for (trigger in textTriggers) {
            val nodes = rootNode.findAccessibilityNodeInfosByText(trigger)
            for (node in nodes) {
                val nodeText = node.text?.toString()?.trim() ?: ""

                if (nodeText == trigger || nodeText.contains(trigger)) {
                    foundAd = true
                }
                node.recycle()
            }
            if (foundAd) break
        }

        if (foundAd && !isCurrentlyMuted) {
            previousVolume = audioManager.getStreamVolume(AudioManager.STREAM_MUSIC)
            audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, 0, 0)
            isCurrentlyMuted = true
        } else if (!foundAd && isCurrentlyMuted) {
            disableCaptions()
            audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, previousVolume, 0)
            isCurrentlyMuted = false
        }

        rootNode.recycle()
    }

    private fun disableCaptions() {
        val rootNode = rootInActiveWindow ?: return
        val ccLabels = listOf("Popisky", "Captions", "CC", "Subtitles", "Titulky")
        for (label in ccLabels) {
            val nodes = rootNode.findAccessibilityNodeInfosByText(label)
            for (node in nodes) {
                val text = node.text?.toString()?.trim() ?: ""
                if (text.equals(label, ignoreCase = true) || text.contains(label, ignoreCase = true)) {
                    if (node.isChecked || node.isSelected) {
                        node.performAction(AccessibilityNodeInfo.ACTION_CLICK)
                    }
                }
                node.recycle()
            }
        }
        rootNode.recycle()
    }

    override fun onInterrupt() {
        if (isCurrentlyMuted) {
            audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, previousVolume, 0)
            isCurrentlyMuted = false
        }
    }
}