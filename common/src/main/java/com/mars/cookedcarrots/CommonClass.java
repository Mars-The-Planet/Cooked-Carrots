package com.mars.cookedcarrots;

import com.google.common.base.Supplier;
import com.mars.deimos.datagen.DeimosRecipeGenerator;
import com.mars.deimos.registering.DeimosRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;

import static com.mars.cookedcarrots.Constants.MOD_ID;

public class CommonClass {
    public static final Supplier<Item> COOKED_CARROT = DeimosRegistry.registerItem(new ResourceLocation(MOD_ID, "cooked_carrot"),
            () -> new Item(new Item.Properties().tab(CreativeModeTab.TAB_FOOD).food(new FoodProperties.Builder().fast().alwaysEat().nutrition(3).saturationMod(0.6F).build())));

    public static void init() {
        DeimosRecipeGenerator.createSmeltingJson("minecraft:carrot", "cookedcarrots:cooked_carrot", 200, 0.35f);
        DeimosRecipeGenerator.createSmokingJson("minecraft:carrot", "cookedcarrots:cooked_carrot", 100, 0.35f);
        DeimosRecipeGenerator.createCampfireCookingJson("minecraft:carrot", "cookedcarrots:cooked_carrot", 600, 0);
    }
}
