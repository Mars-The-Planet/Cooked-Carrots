package com.mars.cookedcarrots;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import static com.mars.cookedcarrots.CommonClass.COOKED_CARROT;
import static com.mars.cookedcarrots.Constants.MOD_ID;

@Mod(MOD_ID)
public class CookedCarrots {
    public CookedCarrots(FMLJavaModLoadingContext context) {
        CommonClass.init();

        IEventBus eventBus = context.getModEventBus();
        eventBus.addListener(CookedCarrots::buildContents);
    }

    @SubscribeEvent
    public static void buildContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(COOKED_CARROT.get());
        }
    }
}
