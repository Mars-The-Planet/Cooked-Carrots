package com.mars.cookedcarrots;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;

import static com.mars.cookedcarrots.CommonClass.COOKED_CARROT;

public class CookedCarrots implements ModInitializer {
    @Override
    public void onInitialize() {
        CommonClass.init();

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register((itemGroup) ->  itemGroup.accept(COOKED_CARROT.get()));
    }
}
