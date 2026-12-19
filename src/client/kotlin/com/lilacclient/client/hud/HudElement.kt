package com.lilacclient.client.hud

data class HudElement(
    val id: String,
    var x: Float = 0.5f,
    var y: Float = 0.5f,
    var scale: Float = 1.0f,
    var enabled: Boolean = true
)