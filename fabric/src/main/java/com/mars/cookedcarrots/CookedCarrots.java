package com.mars.cookedcarrots;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.world.item.CreativeModeTabs;

import static com.mars.cookedcarrots.CommonClass.COOKED_CARROT;

public class CookedCarrots implements ModInitializer {
    @Override
    public void onInitialize() {
        CommonClass.init();

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FOOD_AND_DRINKS).register((itemGroup) -> COOKED_CARROT.get());
    }
}
