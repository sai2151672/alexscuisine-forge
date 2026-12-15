package com.alexscuisine.item;

import com.alexscuisine.AlexsCuisine;
import com.cuisinecore.item.CuisineCreativeTabs;
import com.cuisinecore.item.CuisineItems;
import net.minecraft.world.item.Item;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS = CuisineItems.items(AlexsCuisine.MOD_ID);

    public static final RegistryObject<Item> KANGAROO_SHANK = ITEMS.register("kangaroo_shank",
            () -> CuisineItems.food(ModFoods.KANGAROO_SHANK));
    public static final RegistryObject<Item> COOKED_KANGAROO_SHANK = ITEMS.register("cooked_kangaroo_shank",
            () -> CuisineItems.food(ModFoods.COOKED_KANGAROO_SHANK));
    public static final RegistryObject<Item> LOOSE_MOOSE_RIB = ITEMS.register("loose_moose_rib",
            () -> CuisineItems.food(ModFoods.LOOSE_MOOSE_RIB));
    public static final RegistryObject<Item> COOKED_LOOSE_MOOSE_RIB = ITEMS.register("cooked_loose_moose_rib",
            () -> CuisineItems.food(ModFoods.COOKED_LOOSE_MOOSE_RIB));
    public static final RegistryObject<Item> BISON_MINCE = ITEMS.register("bison_mince",
            () -> CuisineItems.food(ModFoods.BISON_MINCE));
    public static final RegistryObject<Item> BISON_PATTY = ITEMS.register("bison_patty",
            () -> CuisineItems.food(ModFoods.BISON_PATTY));
    public static final RegistryObject<Item> RAW_BUNFUNGUS_DRUMSTICK = ITEMS.register("raw_bunfungus_drumstick",
            () -> CuisineItems.food(ModFoods.RAW_BUNFUNGUS_DRUMSTICK));
    public static final RegistryObject<Item> COOKED_BUNFUNGUS_DRUMSTICK = ITEMS.register("cooked_bunfungus_drumstick",
            () -> CuisineItems.food(ModFoods.COOKED_BUNFUNGUS_DRUMSTICK));
    public static final RegistryObject<Item> RAW_CATFISH_SLICE = ITEMS.register("raw_catfish_slice",
            () -> CuisineItems.food(ModFoods.RAW_CATFISH_SLICE));
    public static final RegistryObject<Item> COOKED_CATFISH_SLICE = ITEMS.register("cooked_catfish_slice",
            () -> CuisineItems.food(ModFoods.COOKED_CATFISH_SLICE));
    public static final RegistryObject<Item> RAW_BEAR_SHANK = ITEMS.register("raw_bear_shank",
            () -> CuisineItems.food(ModFoods.RAW_BEAR_SHANK));
    public static final RegistryObject<Item> COOKED_BEAR_SHANK = ITEMS.register("cooked_bear_shank",
            () -> CuisineItems.food(ModFoods.COOKED_BEAR_SHANK));
    public static final RegistryObject<Item> RAW_CROCODILE_TAIL = ITEMS.register("raw_crocodile_tail",
            () -> CuisineItems.food(ModFoods.RAW_CROCODILE_TAIL));
    public static final RegistryObject<Item> COOKED_CROCODILE_TAIL = ITEMS.register("cooked_crocodile_tail",
            () -> CuisineItems.food(ModFoods.COOKED_CROCODILE_TAIL));
    public static final RegistryObject<Item> RAW_CAIMAN_RIBS = ITEMS.register("raw_caiman_ribs",
            () -> CuisineItems.food(ModFoods.RAW_CAIMAN_RIBS));
    public static final RegistryObject<Item> COOKED_CAIMAN_RIBS = ITEMS.register("cooked_caiman_ribs",
            () -> CuisineItems.food(ModFoods.COOKED_CAIMAN_RIBS));

    public static final RegistryObject<Item> RAW_BISON = ITEMS.register("raw_bison",
            () -> CuisineItems.food(ModFoods.RAW_BISON));
    public static final RegistryObject<Item> COOKED_BISON = ITEMS.register("cooked_bison",
            () -> CuisineItems.food(ModFoods.COOKED_BISON));
    public static final RegistryObject<Item> RAW_BUNFUNGUS = ITEMS.register("raw_bunfungus",
            () -> CuisineItems.food(ModFoods.RAW_BUNFUNGUS));
    public static final RegistryObject<Item> COOKED_BUNFUNGUS = ITEMS.register("cooked_bunfungus",
            () -> CuisineItems.food(ModFoods.COOKED_BUNFUNGUS));
    public static final RegistryObject<Item> COOKED_CENTIPEDE_LEG = ITEMS.register("cooked_centipede_leg",
            () -> CuisineItems.food(ModFoods.COOKED_CENTIPEDE_LEG));

    public static final RegistryObject<Item> GONGYLIDIA_BRUSCHETTA = ITEMS.register("gongylidia_bruschetta",
            () -> CuisineItems.food(ModFoods.GONGYLIDIA_BRUSCHETTA));
    public static final RegistryObject<Item> MAGGOT_SALAD = ITEMS.register("maggot_salad",
            () -> CuisineItems.bowl(ModFoods.MAGGOT_SALAD));
    public static final RegistryObject<Item> KANGAROO_STEW = ITEMS.register("kangaroo_stew",
            () -> CuisineItems.bowl(ModFoods.KANGAROO_STEW));
    public static final RegistryObject<Item> ACACIA_BLOSSOM_SOUP = ITEMS.register("acacia_blossom_soup",
            () -> CuisineItems.bowl(ModFoods.ACACIA_BLOSSOM_SOUP));
    public static final RegistryObject<Item> LOBSTER_PASTA = ITEMS.register("lobster_pasta",
            () -> CuisineItems.bowl(ModFoods.LOBSTER_PASTA));
    public static final RegistryObject<Item> BISON_BURGER = ITEMS.register("bison_burger",
            () -> CuisineItems.food(ModFoods.BISON_BURGER));
    public static final RegistryObject<Item> BUNFUNGUS_SANDWICH = ITEMS.register("bunfungus_sandwich",
            () -> CuisineItems.food(ModFoods.BUNFUNGUS_SANDWICH));
    public static final RegistryObject<Item> KANGAROO_PASTA = ITEMS.register("kangaroo_pasta",
            () -> CuisineItems.bowl(ModFoods.KANGAROO_PASTA));
    public static final RegistryObject<Item> BEAR_STEW = ITEMS.register("bear_stew",
            () -> CuisineItems.bowl(ModFoods.BEAR_STEW));
    public static final RegistryObject<Item> SWAMP_GUMBO = ITEMS.register("swamp_gumbo",
            () -> CuisineItems.bowl(ModFoods.SWAMP_GUMBO));
    public static final RegistryObject<Item> CAIMAN_RIBS_PLATTER = ITEMS.register("caiman_ribs_platter",
            () -> CuisineItems.food(ModFoods.CAIMAN_RIBS_PLATTER));

    private static final List<RegistryObject<Item>> FOOD_TAB_ITEMS = List.of(
            KANGAROO_SHANK,
            COOKED_KANGAROO_SHANK,
            LOOSE_MOOSE_RIB,
            COOKED_LOOSE_MOOSE_RIB,
            BISON_MINCE,
            BISON_PATTY,
            RAW_BUNFUNGUS_DRUMSTICK,
            COOKED_BUNFUNGUS_DRUMSTICK,
            RAW_CATFISH_SLICE,
            COOKED_CATFISH_SLICE,
            RAW_BEAR_SHANK,
            COOKED_BEAR_SHANK,
            RAW_CROCODILE_TAIL,
            COOKED_CROCODILE_TAIL,
            RAW_CAIMAN_RIBS,
            COOKED_CAIMAN_RIBS,
            RAW_BISON,
            COOKED_BISON,
            RAW_BUNFUNGUS,
            COOKED_BUNFUNGUS,
            COOKED_CENTIPEDE_LEG,
            GONGYLIDIA_BRUSCHETTA,
            MAGGOT_SALAD,
            KANGAROO_STEW,
            ACACIA_BLOSSOM_SOUP,
            LOBSTER_PASTA,
            BISON_BURGER,
            BUNFUNGUS_SANDWICH,
            KANGAROO_PASTA,
            BEAR_STEW,
            SWAMP_GUMBO,
            CAIMAN_RIBS_PLATTER
    );

    @Mod.EventBusSubscriber(modid = AlexsCuisine.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class CreativeTabHandler {

        @SubscribeEvent
        public static void onBuildCreativeModeTabContents(BuildCreativeModeTabContentsEvent event) {
            CuisineCreativeTabs.accept(event, FOOD_TAB_ITEMS);
        }
    }
}
