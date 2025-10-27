package io.github.meatwo310.techselector.client;

import com.mojang.logging.LogUtils;
import io.github.meatwo310.techselector.client.gui.PerkSelectionScreen;
import io.github.meatwo310.techselector.client.key.ModKeys;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(Dist.CLIENT)
public class TechSelectorClient {
    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        if (ModKeys.OPEN_SELECTOR_KEY.consumeClick()) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null) {
                mc.setScreen(new PerkSelectionScreen());
                LogUtils.getLogger().debug("GUI Open Key Pressed!");
            }
        }
    }
}
