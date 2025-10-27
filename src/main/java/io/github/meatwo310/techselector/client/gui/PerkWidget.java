package io.github.meatwo310.techselector.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import java.util.function.Consumer;

public class PerkWidget extends AbstractWidget {
    private final ResourceLocation icon;
    private final Component perkTitle;
    private final Component perkDescription;
    private final ItemStack itemToRender;

    private final Consumer<String> onClickAction;
    private final String perkId;

    public PerkWidget(int x, int y, int width, int height,
                      String perkId, ResourceLocation icon, Component perkTitle,
                      Component perkDescription, ItemStack itemToRender,
                      Consumer<String> onClickAction) {

        super(x, y, width, height, perkTitle);

        this.perkId = perkId;
        this.icon = icon;
        this.perkTitle = perkTitle;
        this.perkDescription = perkDescription;
        this.itemToRender = itemToRender;
        this.onClickAction = onClickAction;
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        boolean isHovered = this.isHoveredOrFocused();

        int bgColor = isHovered ? 0xFF_FFFFFF : 0xFF_AAAAAA;
        guiGraphics.fill(this.getX(), this.getY(), this.getX() + this.width, this.getY() + this.height, bgColor);

        int currentY = this.getY() + 10; // 描画開始Y座標 (上から10px)

        // guiGraphics.blit(icon, this.getX() + 10, currentY, 0, 0, 32, 32);

        guiGraphics.drawCenteredString(Minecraft.getInstance().font, this.perkTitle, this.getX() + this.width / 2, currentY, 0xFFFFFF);
        currentY += 20;

        guiGraphics.drawCenteredString(Minecraft.getInstance().font, this.perkDescription, this.getX() + this.width / 2, currentY, 0xCCCCCC);
        currentY += 30; // 適当に間隔をあける

        guiGraphics.renderItem(this.itemToRender, this.getX() + (this.width / 2) - 8, currentY);
    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        this.onClickAction.accept(this.perkId);
    }

    // ----------------------------------------------------
    // 以下の2つは AbstractWidget のために最低限必要な実装
    // ----------------------------------------------------

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
        this.defaultButtonNarrationText(narrationElementOutput);
    }

    @Override
    public boolean mouseClicked(double pMouseX, double pMouseY, int pButton) {
        if (!this.active || !this.visible) {
            return false;
        }
        if (this.isValidClickButton(pButton) && this.clicked(pMouseX, pMouseY)) {
            this.playDownSound(Minecraft.getInstance().getSoundManager());
            this.onClick(pMouseX, pMouseY);
            return true;
        }
        return false;
    }
}
