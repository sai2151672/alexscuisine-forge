package com.alexscuisine.item;

import com.cuisinecore.item.CuisineFoods;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoods {

    private static final int SHORT_DURATION = 600;

    /**
     * Saturation is an instantaneous effect: it re-applies every tick for its whole duration,
     * each tick restoring a food point and two saturation points. A long duration therefore pins
     * hunger at full rather than granting a one-off top-up - vanilla's suspicious stew uses 7
     * ticks for comparison. Keep this small.
     */
    private static final int SATURATION_TICKS = 10;

    public static final FoodProperties RAW_BISON = CuisineFoods.meat(4, 0.5F);
    public static final FoodProperties COOKED_BISON = CuisineFoods.meat(10, 1.0F);
    public static final FoodProperties RAW_BUNFUNGUS = CuisineFoods.meat(4, 0.4F);
    public static final FoodProperties COOKED_BUNFUNGUS = CuisineFoods.meat(7, 0.7F);
    public static final FoodProperties COOKED_CENTIPEDE_LEG = CuisineFoods.meat(6, 0.7F);

    public static final FoodProperties KANGAROO_SHANK = CuisineFoods.meat(2, 0.2F);
    public static final FoodProperties COOKED_KANGAROO_SHANK = CuisineFoods.meat(4, 0.4F);
    public static final FoodProperties LOOSE_MOOSE_RIB = CuisineFoods.meat(2, 0.2F);
    public static final FoodProperties COOKED_LOOSE_MOOSE_RIB = CuisineFoods.meat(4, 0.4F);
    public static final FoodProperties BISON_MINCE = CuisineFoods.meat(2, 0.2F);
    public static final FoodProperties BISON_PATTY = CuisineFoods.meat(5, 0.7F);
    public static final FoodProperties RAW_BUNFUNGUS_DRUMSTICK = CuisineFoods.meat(2, 0.2F);
    public static final FoodProperties COOKED_BUNFUNGUS_DRUMSTICK = CuisineFoods.meat(3, 0.4F);
    public static final FoodProperties RAW_CATFISH_SLICE = CuisineFoods.meat(1, 0.2F);
    public static final FoodProperties COOKED_CATFISH_SLICE = CuisineFoods.meat(3, 0.3F);
    public static final FoodProperties RAW_BEAR_SHANK = CuisineFoods.meat(3, 0.3F);
    public static final FoodProperties COOKED_BEAR_SHANK = CuisineFoods.meat(6, 0.6F);
    public static final FoodProperties RAW_CROCODILE_TAIL = CuisineFoods.meat(3, 0.3F);
    public static final FoodProperties COOKED_CROCODILE_TAIL = CuisineFoods.meat(6, 0.6F);
    public static final FoodProperties RAW_CAIMAN_RIBS = CuisineFoods.meat(2, 0.2F);
    public static final FoodProperties COOKED_CAIMAN_RIBS = CuisineFoods.meat(5, 0.5F);

    public static final FoodProperties GONGYLIDIA_BRUSCHETTA = CuisineFoods.dish(10, 1.0F);
    public static final FoodProperties MAGGOT_SALAD = CuisineFoods.dish(6, 0.6F, MobEffects.CONFUSION, SHORT_DURATION);
    public static final FoodProperties KANGAROO_STEW = CuisineFoods.nourishingMeal(10, 0.8F, SATURATION_TICKS);
    public static final FoodProperties ACACIA_BLOSSOM_SOUP = CuisineFoods.nourishingMeal(12, 0.8F, SATURATION_TICKS);
    public static final FoodProperties LOBSTER_PASTA = CuisineFoods.nourishingMeal(10, 0.8F, SATURATION_TICKS);
    public static final FoodProperties BISON_BURGER = CuisineFoods.dish(12, 1.1F);
    public static final FoodProperties BUNFUNGUS_SANDWICH = CuisineFoods.dish(10, 1.0F);
    public static final FoodProperties KANGAROO_PASTA = CuisineFoods.nourishingMeal(10, 0.8F, SATURATION_TICKS);
    public static final FoodProperties BEAR_STEW = CuisineFoods.nourishingMeal(10, 0.8F, SATURATION_TICKS);
    public static final FoodProperties SWAMP_GUMBO = CuisineFoods.nourishingMeal(10, 0.8F, SATURATION_TICKS);
    public static final FoodProperties CAIMAN_RIBS_PLATTER = CuisineFoods.dish(10, 1.0F);
}
