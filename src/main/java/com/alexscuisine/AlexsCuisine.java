package com.alexscuisine;

import com.alexscuisine.item.ModItems;
import com.alexscuisine.loot.ModLootTableModifiers;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

@Mod(AlexsCuisine.MOD_ID)
public class AlexsCuisine {

    public static final String MOD_ID = "alexscuisine";
    public static final Logger LOGGER = LogUtils.getLogger();

    public AlexsCuisine() {
        var modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.ITEMS.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(ModLootTableModifiers.class);
    }
}
