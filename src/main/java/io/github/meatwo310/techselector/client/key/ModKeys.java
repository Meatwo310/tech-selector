package io.github.meatwo310.techselector.client.key;

import com.mojang.blaze3d.platform.InputConstants;
import io.github.meatwo310.techselector.TechSelector;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModKeys {
    public static final KeyMapping OPEN_SELECTOR_KEY = new KeyMapping(
            "key.%s.open_selector".formatted(TechSelector.MODID),
            InputConstants.KEY_TAB,
            "key.categories.%s".formatted(TechSelector.MODID)
    );

    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(OPEN_SELECTOR_KEY);
    }
}
