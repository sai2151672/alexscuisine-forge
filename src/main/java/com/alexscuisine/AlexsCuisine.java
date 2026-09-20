package com.alexscuisine;

import com.alexscuisine.item.ModItems;
import com.alexscuisine.loot.ModLootTableModifiers;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(AlexsCuisine.MOD_ID)
public class AlexsCuisine {

    public static final String MOD_ID = "alexscuisine";

    public AlexsCuisine() {
        var modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.ITEMS.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(ModLootTableModifiers.class);
    }
}
