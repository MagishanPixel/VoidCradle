package io.github.magishanpixel.void_cradle.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.magishanpixel.void_cradle.init.ModItems;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.navigation.CommonInputs;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class EncrustedKeyScreen extends Screen {
    private static final ResourceLocation TEX_BUTTON = MGNConstants.newId("void_cradle/void_cradle_button");
    private static final ResourceLocation TEX_BACKGROUND = MGNConstants.newId("void_cradle/void_cradle_background");

    public EncrustedKeyScreen() {
        super(Component.literal("Void Cradle"));
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(guiGraphics, mouseX, mouseY, partialTick);

        guiGraphics.blitSprite(TEX_BACKGROUND, 94, 94, 0, 0, (width/2) - (94/2) - 2, (height/2) - (94/2), 94, 94);

        for(Renderable renderable : this.renderables) {
            renderable.render(guiGraphics, mouseX, mouseY, partialTick);
        }

       guiGraphics.drawCenteredString(Minecraft.getInstance().font,
               Component.literal("Choose 1 void item").withStyle(ChatFormatting.GRAY).withStyle(ChatFormatting.ITALIC),
               width/2, (height/2) - (94/2) - 20, 0xfffff
       );
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    protected void init() {
        super.init();

        int stX = width/2;
        int stY = height/2;

        int siz = 28;

        this.addRenderableWidget(new ItemButton((stX - (siz/2)) - 28, (stY - (siz/2)), ModItems.SAFER_SPACES.toStack()));
        this.addRenderableWidget(new ItemButton((stX - (siz/2)), (stY - (siz/2)), ModItems.ENCRUSTED_KEY.toStack()));
        this.addRenderableWidget(new ItemButton((stX - (siz/2) + 28), (stY - (siz/2)), ModItems.PLASMA_SHRIMP.toStack()));
    }

    private class ItemButton extends AbstractWidget {
        private final ItemStack renderStack;

        public ItemButton(int x, int y, ItemStack rendStack) {
            super(x, y, 26, 26, Component.empty());
            this.renderStack = rendStack;
        }

        @Override
        protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {

            Minecraft inst = Minecraft.getInstance();

            guiGraphics.blitSprite(TEX_BUTTON, 56, 28, isHovered() ? 28 : 0,0, getX() - 2, getY() - 2, 28, 28 );
            guiGraphics.renderItem(renderStack, getX() + 4, getY() + 4, 0);

            if (isHovered()) {
                List<Component> comp = getTooltipFromItem(inst, renderStack);

                guiGraphics.renderTooltip(inst.font, comp, renderStack.getTooltipImage(), renderStack, mouseX, mouseY);
            }


        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {

        }


        @Override
        public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
            if (this.active && this.visible) {
                if (CommonInputs.selected(keyCode)) {
                    this.playDownSound(Minecraft.getInstance().getSoundManager());
                    return true;
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
    }
}
