package com.alexscuisine.item;

import com.alexscuisine.AlexsCuisine;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, AlexsCuisine.MOD_ID);

    public static final RegistryObject<Item> KANGAROO_SHANK = ITEMS.register("kangaroo_shank",
            () -> new Item(new Item.Properties().food(ModFoods.KANGAROO_SHANK)));
    public static final RegistryObject<Item> COOKED_KANGAROO_SHANK = ITEMS.register("cooked_kangaroo_shank",
            () -> new Item(new Item.Properties().food(ModFoods.COOKED_KANGAROO_SHANK)));
    public static final RegistryObject<Item> LOOSE_MOOSE_RIB = ITEMS.register("loose_moose_rib",
            () -> new Item(new Item.Properties().food(ModFoods.LOOSE_MOOSE_RIB)));
    public static final RegistryObject<Item> COOKED_LOOSE_MOOSE_RIB = ITEMS.register("cooked_loose_moose_rib",
            () -> new Item(new Item.Properties().food(ModFoods.COOKED_LOOSE_MOOSE_RIB)));
    public static final RegistryObject<Item> BISON_MINCE = ITEMS.register("bison_mince",
            () -> new Item(new Item.Properties().food(ModFoods.BISON_MINCE)));
    public static final RegistryObject<Item> BISON_PATTY = ITEMS.register("bison_patty",
            () -> new Item(new Item.Properties().food(ModFoods.BISON_PATTY)));
    public static final RegistryObject<Item> RAW_BUNFUNGUS_DRUMSTICK = ITEMS.register("raw_bunfungus_drumstick",
            () -> new Item(new Item.Properties().food(ModFoods.RAW_BUNFUNGUS_DRUMSTICK)));
    public static final RegistryObject<Item> COOKED_BUNFUNGUS_DRUMSTICK = ITEMS.register("cooked_bunfungus_drumstick",
            () -> new Item(new Item.Properties().food(ModFoods.COOKED_BUNFUNGUS_DRUMSTICK)));
    public static final RegistryObject<Item> RAW_CATFISH_SLICE = ITEMS.register("raw_catfish_slice",
            () -> new Item(new Item.Properties().food(ModFoods.RAW_CATFISH_SLICE)));
    public static final RegistryObject<Item> COOKED_CATFISH_SLICE = ITEMS.register("cooked_catfish_slice",
            () -> new Item(new Item.Properties().food(ModFoods.COOKED_CATFISH_SLICE)));
    public static final RegistryObject<Item> RAW_BEAR_SHANK = ITEMS.register("raw_bear_shank",
            () -> new Item(new Item.Properties().food(ModFoods.RAW_BEAR_SHANK)));
    public static final RegistryObject<Item> COOKED_BEAR_SHANK = ITEMS.register("cooked_bear_shank",
            () -> new Item(new Item.Properties().food(ModFoods.COOKED_BEAR_SHANK)));
    public static final RegistryObject<Item> RAW_CROCODILE_TAIL = ITEMS.register("raw_crocodile_tail",
            () -> new Item(new Item.Properties().food(ModFoods.RAW_CROCODILE_TAIL)));
    public static final RegistryObject<Item> COOKED_CROCODILE_TAIL = ITEMS.register("cooked_crocodile_tail",
            () -> new Item(new Item.Properties().food(ModFoods.COOKED_CROCODILE_TAIL)));
    public static final RegistryObject<Item> RAW_CAIMAN_RIBS = ITEMS.register("raw_caiman_ribs",
            () -> new Item(new Item.Properties().food(ModFoods.RAW_CAIMAN_RIBS)));
    public static final RegistryObject<Item> COOKED_CAIMAN_RIBS = ITEMS.register("cooked_caiman_ribs",
            () -> new Item(new Item.Properties().food(ModFoods.COOKED_CAIMAN_RIBS)));

    public static final RegistryObject<Item> RAW_BISON = ITEMS.register("raw_bison",
            () -> new Item(new Item.Properties().food(ModFoods.RAW_BISON)));
    public static final RegistryObject<Item> COOKED_BISON = ITEMS.register("cooked_bison",
            () -> new Item(new Item.Properties().food(ModFoods.COOKED_BISON)));
    public static final RegistryObject<Item> RAW_BUNFUNGUS = ITEMS.register("raw_bunfungus",
            () -> new Item(new Item.Properties().food(ModFoods.RAW_BUNFUNGUS)));
    public static final RegistryObject<Item> COOKED_BUNFUNGUS = ITEMS.register("cooked_bunfungus",
            () -> new Item(new Item.Properties().food(ModFoods.COOKED_BUNFUNGUS)));
    public static final RegistryObject<Item> COOKED_CENTIPEDE_LEG = ITEMS.register("cooked_centipede_leg",
            () -> new Item(new Item.Properties().food(ModFoods.COOKED_CENTIPEDE_LEG)));

    public static final RegistryObject<Item> GONGYLIDIA_BRUSCHETTA = ITEMS.register("gongylidia_bruschetta",
            () -> new Item(new Item.Properties().food(ModFoods.GONGYLIDIA_BRUSCHETTA)));
    public static final RegistryObject<Item> MAGGOT_SALAD = ITEMS.register("maggot_salad",
            () -> new Item(new Item.Properties().stacksTo(16).food(ModFoods.MAGGOT_SALAD)));
    public static final RegistryObject<Item> KANGAROO_STEW = ITEMS.register("kangaroo_stew",
            () -> new Item(new Item.Properties().stacksTo(16).food(ModFoods.KANGAROO_STEW)));
    public static final RegistryObject<Item> ACACIA_BLOSSOM_SOUP = ITEMS.register("acacia_blossom_soup",
            () -> new Item(new Item.Properties().stacksTo(16).food(ModFoods.ACACIA_BLOSSOM_SOUP)));
    public static final RegistryObject<Item> LOBSTER_PASTA = ITEMS.register("lobster_pasta",
            () -> new Item(new Item.Properties().stacksTo(16).food(ModFoods.LOBSTER_PASTA)));
    public static final RegistryObject<Item> BISON_BURGER = ITEMS.register("bison_burger",
            () -> new Item(new Item.Properties().food(ModFoods.BISON_BURGER)));
    public static final RegistryObject<Item> BUNFUNGUS_SANDWICH = ITEMS.register("bunfungus_sandwich",
            () -> new Item(new Item.Properties().food(ModFoods.BUNFUNGUS_SANDWICH)));
    public static final RegistryObject<Item> KANGAROO_PASTA = ITEMS.register("kangaroo_pasta",
            () -> new Item(new Item.Properties().stacksTo(16).food(ModFoods.KANGAROO_PASTA)));
    public static final RegistryObject<Item> BEAR_STEW = ITEMS.register("bear_stew",
            () -> new Item(new Item.Properties().stacksTo(16).food(ModFoods.BEAR_STEW)));
    public static final RegistryObject<Item> SWAMP_GUMBO = ITEMS.register("swamp_gumbo",
            () -> new Item(new Item.Properties().stacksTo(16).food(ModFoods.SWAMP_GUMBO)));
    public static final RegistryObject<Item> CAIMAN_RIBS_PLATTER = ITEMS.register("caiman_ribs_platter",
            () -> new Item(new Item.Properties().food(ModFoods.CAIMAN_RIBS_PLATTER)));

    @Mod.EventBusSubscriber(modid = AlexsCuisine.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class CreativeTabHandler {

        @SubscribeEvent
        public static void onBuildCreativeModeTabContents(BuildCreativeModeTabContentsEvent event) {
            if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
                event.accept(KANGAROO_SHANK);
                event.accept(COOKED_KANGAROO_SHANK);
                event.accept(LOOSE_MOOSE_RIB);
                event.accept(COOKED_LOOSE_MOOSE_RIB);
                event.accept(BISON_MINCE);
                event.accept(BISON_PATTY);
                event.accept(RAW_BUNFUNGUS_DRUMSTICK);
                event.accept(COOKED_BUNFUNGUS_DRUMSTICK);
                event.accept(RAW_CATFISH_SLICE);
                event.accept(COOKED_CATFISH_SLICE);
                event.accept(RAW_BEAR_SHANK);
                event.accept(COOKED_BEAR_SHANK);
                event.accept(RAW_CROCODILE_TAIL);
                event.accept(COOKED_CROCODILE_TAIL);
                event.accept(RAW_CAIMAN_RIBS);
                event.accept(COOKED_CAIMAN_RIBS);
                event.accept(RAW_BISON);
                event.accept(COOKED_BISON);
                event.accept(RAW_BUNFUNGUS);
                event.accept(COOKED_BUNFUNGUS);
                event.accept(COOKED_CENTIPEDE_LEG);
                event.accept(GONGYLIDIA_BRUSCHETTA);
                event.accept(MAGGOT_SALAD);
                event.accept(KANGAROO_STEW);
                event.accept(ACACIA_BLOSSOM_SOUP);
                event.accept(LOBSTER_PASTA);
                event.accept(BISON_BURGER);
                event.accept(BUNFUNGUS_SANDWICH);
                event.accept(KANGAROO_PASTA);
                event.accept(BEAR_STEW);
                event.accept(SWAMP_GUMBO);
                event.accept(CAIMAN_RIBS_PLATTER);
            }
        }
    }

    public static void registerModItems() {
        // Registration handled by DeferredRegister in mod event bus
    }
}
