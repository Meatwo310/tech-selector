package io.github.meatwo310.techselector.client.gui;

import com.mojang.logging.LogUtils;
import io.github.meatwo310.techselector.TechSelector;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class PerkSelectionScreen extends Screen {
public PerkSelectionScreen() {
        super(Component.translatable("gui.%s.perk_selection.title".formatted(TechSelector.MODID)));
    }

    @Override
    protected void init() {
        super.init();

        int screenWidth = this.width;
        int screenHeight = this.height;

        int widgetWidth = 100;
        int widgetHeight = 150;
        int spacing = 20;
        int totalWidth = (widgetWidth * 3) + (spacing * 2);

        int startX = (screenWidth - totalWidth) / 2;
        int posY = (screenHeight - widgetHeight) / 2;

        String id1 = "perk_sprint";
        ResourceLocation icon1 = ResourceLocation.fromNamespaceAndPath(TechSelector.MODID, "textures/gui/icons/sprint.png");
        Component title1 = Component.literal("コソコソ");
        Component desc1 = Component.literal("しゃがみ中の移動が速くなる");
        ItemStack item1 = new ItemStack(Items.NETHERITE_BOOTS);

        String id2 = "perk_ammo";
        ResourceLocation icon2 = ResourceLocation.fromNamespaceAndPath(TechSelector.MODID, "textures/gui/icons/ammo.png");
        Component title2 = Component.literal("過剰対策");
        Component desc2 = Component.literal("開始時の弾薬が増加する");
        ItemStack item2 = new ItemStack(Items.ARROW);

        String id3 = "perk_suppressor";
        ResourceLocation icon3 = ResourceLocation.fromNamespaceAndPath(TechSelector.MODID, "textures/gui/icons/suppressor.png");
        Component title3 = Component.literal("サプレッサー");
        Component desc3 = Component.literal("ピストルにサプレッサー");
        ItemStack item3 = new ItemStack(Items.IRON_INGOT);


        this.addRenderableWidget(new PerkWidget(
                startX, posY, widgetWidth, widgetHeight,
                id1, icon1, title1, desc1, item1,
                this::onPerkSelected
        ));

        this.addRenderableWidget(new PerkWidget(
                startX + widgetWidth + spacing, posY, widgetWidth, widgetHeight,
                id2, icon2, title2, desc2, item2,
                this::onPerkSelected
        ));

        this.addRenderableWidget(new PerkWidget(
                startX + (widgetWidth + spacing) * 2, posY, widgetWidth, widgetHeight,
                id3, icon3, title3, desc3, item3,
                this::onPerkSelected
        ));
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, partialTicks);
        guiGraphics.drawCenteredString(this.font, this.title, this.width / 2, 20, 0xFFFFFF); // 白色
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private void onPerkSelected(String selectedPerkId) {
        LogUtils.getLogger().debug("Selected Perk ID: {}", selectedPerkId);
        this.minecraft.setScreen(null);
    }
}
