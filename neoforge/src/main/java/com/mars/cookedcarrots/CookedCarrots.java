package com.mars.cookedcarrots;


import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

import static com.mars.cookedcarrots.CommonClass.COOKED_CARROT;

@Mod(Constants.MOD_ID)
public class CookedCarrots {
    public CookedCarrots(IEventBus eventBus) {
        CommonClass.init();

        eventBus.addListener(CookedCarrots::buildContents);
    }

    @SubscribeEvent
    public static void buildContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(COOKED_CARROT.get());
        }
    }
}
