package io.github.magishanpixel.void_cradle.misc;

import com.google.common.collect.ImmutableList;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class VoidTooltip {

    private final int minStack;
    private final int addStack;
    private final boolean isPercentage;
    private final String strTr;
    private final boolean isStackLine;

    public VoidTooltip(String strTr, int minStack, int addStack, boolean isPercentage, boolean isStackLine) {
        this.strTr = strTr;
        this.minStack = minStack;
        this.addStack = addStack;
        this.isPercentage = isPercentage;
        this.isStackLine = isStackLine;
    }

    public static class Builder {
        private String str = "";
        private int minStack = -1;
        private int addStack = -1;
        private boolean isPercentage = false;
        private boolean isStackLine = false;

        public Builder setPercentage() {
            this.isPercentage = true;
            return this;
        }

        public Builder setMin(int v) {
            this.minStack = v;
            return this;
        }

        public Builder setAdds(int v) {
            this.addStack = v;
            return this;
        }

        public Builder setTranslate(String v) {
            this.str = v;
            return this;
        }

        public Builder setLineAsStack() {
            this.isStackLine = true;
            return this;
        }

        public VoidTooltip build() {
            return new VoidTooltip(str,minStack, addStack, isPercentage, isStackLine);
        }
    }

    public static VoidTooltip basicTooltip(String str) {

        return new VoidTooltip(str,-1, -1, false, false);
    }

    public Component createTooltip(int currStack) {
        /*
        MutableComponent comp = Component.empty();
        for (int i = 0; i <= compList.size() - 1; i++) {
            if (targStackIndex != -1 && targStackIndex == i) {
                String strPercent = isPercentage ? "%" : "";

                if (!Screen.hasShiftDown()) {
                    comp.append();

                } else {
                    comp.append(Component.literal((minStack + (addStack * currStack)) + strPercent).withStyle(v -> v.withColor(0xe5cb3b)));
                }

            } else {
                comp.append(compList.get(i));
            }

            if (i < compList.size() - 1) {
                comp.append(" ");
            }
        }*/

        if (!isStackLine) {
            return Component.translatable(strTr);
        }

        String strPercent = isPercentage ? "%" : "";

        MutableComponent stackComp;

        if (!Screen.hasShiftDown()) {
            stackComp = Component.literal(minStack + strPercent).withStyle(v -> v.withColor(0xe5cb3b));
            stackComp.append(Component.literal(" (+" + addStack + strPercent + " ").withStyle(ChatFormatting.DARK_GRAY));
            stackComp.append(Component.translatable("item.void_cradle.voiditems.perstack").withStyle(ChatFormatting.DARK_GRAY));
            stackComp.append(Component.literal(")").withStyle(ChatFormatting.DARK_GRAY));
        } else {
            stackComp = Component.literal((minStack + (addStack * currStack)) + strPercent).withStyle(v -> v.withColor(0xe5cb3b));
        }

        Component resComp = Component.translatable(strTr, stackComp).withStyle(ChatFormatting.GRAY);

        return resComp;
    }

    public static Builder builder() {
        return new Builder();
    }
}
