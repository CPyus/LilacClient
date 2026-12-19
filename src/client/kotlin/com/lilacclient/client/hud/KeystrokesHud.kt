
package com.lilacclient.client.hud

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.resources.Identifier
import com.lilacclient.client.features.FeatureSettings
import org.lwjgl.glfw.GLFW

object KeystrokesHud {

    private const val NORMAL_COLOR = 0xCC292033.toInt()
    private const val PRESSED_COLOR = 0xFF784A91.toInt()
    private const val TEXT_COLOR = 0xFFFFFFFF.toInt()

    fun register() {
        HudElementRegistry.addLast(
            Identifier.fromNamespaceAndPath(
                "lilacclient",
                "keystrokes_display"
            )
        ) { graphics, deltaTracker ->

            val client = Minecraft.getInstance()

            if (!FeatureSettings.keystrokesDisplay) return@addLast
            if (client.player == null || client.level == null) return@addLast

            render(graphics, client)
        }
    }

    private fun isKeyPressed(
        client: Minecraft,
        key: Int
    ): Boolean {
        if (client.screen != null) return false
        if (!client.window.isFocused) return false

        val window = client.window.handle()

        return GLFW.glfwGetKey(window, key) == GLFW.GLFW_PRESS
    }

    private fun isMouseButtonPressed(
        client: Minecraft,
        button: Int
    ): Boolean {
        if (client.screen != null) return false
        if (!client.window.isFocused) return false

        val window = client.window.handle()

        return GLFW.glfwGetMouseButton(window, button) == GLFW.GLFW_PRESS
    }

    private fun drawKey(
        graphics: GuiGraphicsExtractor,
        client: Minecraft,
        label: String,
        x: Int,
        y: Int,
        width: Int,
        height: Int,
        pressed: Boolean
    ) {
        val color = if (pressed) PRESSED_COLOR else NORMAL_COLOR

        graphics.fill(
            x, y, x + width, y + height,
            color
        )

        val textX = x + (width - client.font.width(label)) / 2
        val textY = y + (height - 9) / 2

        graphics.text(
            client.font,
            label,
            textX,
            textY,
            TEXT_COLOR
        )
    }

    private fun render(
        graphics: GuiGraphicsExtractor,
        client: Minecraft
    ) {
        val x = 20
        val y = 20

        // Background
        graphics.fill(
            x, y, x + 100, y + 110,
            0xCC17121F.toInt()
        )

        // Movement keys
        drawKey(
            graphics, client, "W",
            x + 35, y + 5, 30, 25,
            isKeyPressed(client, GLFW.GLFW_KEY_W)
        )

        drawKey(
            graphics, client, "A",
            x + 5, y + 35, 25, 25,
            isKeyPressed(client, GLFW.GLFW_KEY_A)
        )

        drawKey(
            graphics, client, "S",
            x + 37, y + 35, 25, 25,
            isKeyPressed(client, GLFW.GLFW_KEY_S)
        )

        drawKey(
            graphics, client, "D",
            x + 70, y + 35, 25, 25,
            isKeyPressed(client, GLFW.GLFW_KEY_D)
        )

        // Space
        drawKey(
            graphics, client, "SPACE",
            x + 5, y + 65, 90, 18,
            isKeyPressed(client, GLFW.GLFW_KEY_SPACE)
        )

        // Mouse buttons
        drawKey(
            graphics, client, "LMB",
            x + 5, y + 87, 43, 18,
            isMouseButtonPressed(client, GLFW.GLFW_MOUSE_BUTTON_LEFT)
        )

        drawKey(
            graphics, client, "RMB",
            x + 52, y + 87, 43, 18,
            isMouseButtonPressed(client, GLFW.GLFW_MOUSE_BUTTON_RIGHT)
        )
    }
}
