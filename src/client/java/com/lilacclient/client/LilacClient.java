package com.lilacclient.client;

import com.lilacclient.client.gui.LilacGuiManager;
import com.lilacclient.client.hud.KeystrokesHud;

import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;

import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

import org.lwjgl.glfw.GLFW;

public class LilacClient implements ClientModInitializer {

    public static final KeyMapping.Category CATEGORY =
        KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("lilacclient", "main")
        );

    public static final KeyMapping OPEN_GUI =
        KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                "key.lilacclient.open_gui",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                CATEGORY
            )
        );

    @Override
    public void onInitializeClient() {

        KeystrokesHud.INSTANCE.register();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (OPEN_GUI.consumeClick()) {
                LilacGuiManager.openGui();
            }
        });
    }
}
