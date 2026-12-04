package io.github.magishanpixel.void_cradle.client.renderer;

import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderSystem;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public class BubbleShieldOverlay {
    private static final float TOTAL_DUR = 40f;
    private static float currElapse = -1f;

    private static final ResourceLocation TEX = MGNConstants.newId("textures/gui/bubble_shield.png");

    public static void trig() {
        currElapse = 0f;
    }

    public static void resetBro() {
        currElapse = -1f;
    }

    public static void onTick(GuiGraphics graphics, DeltaTracker delta) {
        if (currElapse == -1f) return;

        Minecraft inst = Minecraft.getInstance();

        Window window = inst.getWindow();

        float totalAlpha = Math.max(1f - (currElapse/TOTAL_DUR), 0f);

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, totalAlpha);

        graphics.blit(TEX, 0, 0, window.getGuiScaledWidth(), window.getGuiScaledWidth(), 0, 0, 256, 256, 256, 256 );

        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        RenderSystem.disableBlend();

        if (!inst.isPaused()) {
            currElapse += delta.getGameTimeDeltaTicks();
        }

        if (currElapse >= TOTAL_DUR) {
            currElapse = -1f;
        }
    }



}
