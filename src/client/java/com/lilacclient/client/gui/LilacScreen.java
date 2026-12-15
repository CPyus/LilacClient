
package com.lilacclient.client.gui;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class LilacScreen extends Screen {

    // Panel dimensions
    private static final int PANEL_WIDTH = 500;
    private static final int PANEL_HEIGHT = 320;
    private static final int PANEL_CORNER_RADIUS = 12;

    // lilac color
    private static final int PANEL_COLOR = 0xFF17111D;

    public LilacScreen() {
        super(Component.literal("Lilac Client"));
    }

    @Override
    public void extractRenderState(
            net.minecraft.client.gui.GuiGraphicsExtractor graphics,
            int mouseX,
            int mouseY,
            float delta
    ) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);

        // Center panel
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        for (int y = 0; y < PANEL_HEIGHT; y++) {
            int distanceFromCornerCenter = y < PANEL_CORNER_RADIUS
                    ? PANEL_CORNER_RADIUS - y - 1
                    : y >= PANEL_HEIGHT - PANEL_CORNER_RADIUS
                            ? y - (PANEL_HEIGHT - PANEL_CORNER_RADIUS)
                            : -1;
            int inset = distanceFromCornerCenter < 0
                    ? 0
                    : (int) Math.ceil(PANEL_CORNER_RADIUS - Math.sqrt(
                            PANEL_CORNER_RADIUS * PANEL_CORNER_RADIUS
                                    - distanceFromCornerCenter * distanceFromCornerCenter
                    ));

            graphics.fill(
                    left + inset,
                    top + y,
                    left + PANEL_WIDTH - inset,
                    top + y + 1,
                    PANEL_COLOR
            );


        // Sidebar Panel
        int sidebarWidth = 120;
        graphics.fill( 
                left,
                top,
                left + sidebarWidth,
                top + PANEL_HEIGHT,
                PANEL_COLOR
        );

        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
