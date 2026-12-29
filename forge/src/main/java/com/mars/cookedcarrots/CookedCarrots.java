package com.mars.cookedcarrots;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import static com.mars.cookedcarrots.CommonClass.COOKED_CARROT;
import static com.mars.cookedcarrots.Constants.MOD_ID;

@Mod(MOD_ID)
public class CookedCarrots {
    public CookedCarrots() {
        CommonClass.init();

        BuildCreativeModeTabContentsEvent.BUS.addListener(CookedCarrots::buildContents);
    }

    @SubscribeEvent
    public static void buildContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(COOKED_CARROT.get());
        }
    }
}
