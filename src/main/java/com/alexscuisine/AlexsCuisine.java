package com.alexscuisine;

import com.alexscuisine.item.ModItems;
import com.alexscuisine.loot.ModLootTableModifiers;
import com.cuisinecore.CuisineCore;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;

@Mod(AlexsCuisine.MOD_ID)
public class AlexsCuisine {

    public static final String MOD_ID = "alexscuisine";

    public AlexsCuisine() {
        CuisineCore.register(ModItems.ITEMS);

        MinecraftForge.EVENT_BUS.register(ModLootTableModifiers.class);
    }
}
