package com.alexscuisine.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoods {

    private static final int SHORT_DURATION = 600;
    private static final int LONG_DURATION = 6000;

    private static FoodProperties nourishmentMeal(int hunger, float saturation) {
        return new FoodProperties.Builder().nutrition(hunger).saturationMod(saturation)
                .effect(() -> new MobEffectInstance(MobEffects.SATURATION, LONG_DURATION, 0), 1.0F)
                .build();
    }

    private static FoodProperties meat(int hunger, float saturation) {
        return new FoodProperties.Builder().nutrition(hunger).saturationMod(saturation).meat().build();
    }

    public static final FoodProperties RAW_BISON = meat(4, 0.5F);
    public static final FoodProperties COOKED_BISON = meat(10, 1.0F);
    public static final FoodProperties RAW_BUNFUNGUS = meat(4, 0.4F);
    public static final FoodProperties COOKED_BUNFUNGUS = meat(7, 0.7F);
    public static final FoodProperties COOKED_CENTIPEDE_LEG = meat(6, 0.7F);

    public static final FoodProperties KANGAROO_SHANK = meat(2, 0.2F);
    public static final FoodProperties COOKED_KANGAROO_SHANK = meat(4, 0.4F);
    public static final FoodProperties LOOSE_MOOSE_RIB = meat(2, 0.2F);
    public static final FoodProperties COOKED_LOOSE_MOOSE_RIB = meat(4, 0.4F);
    public static final FoodProperties BISON_MINCE = meat(2, 0.2F);
    public static final FoodProperties BISON_PATTY = meat(5, 0.7F);
    public static final FoodProperties RAW_BUNFUNGUS_DRUMSTICK = meat(2, 0.2F);
    public static final FoodProperties COOKED_BUNFUNGUS_DRUMSTICK = meat(3, 0.4F);
    public static final FoodProperties RAW_CATFISH_SLICE = meat(1, 0.2F);
    public static final FoodProperties COOKED_CATFISH_SLICE = meat(3, 0.3F);
    public static final FoodProperties RAW_BEAR_SHANK = meat(3, 0.3F);
    public static final FoodProperties COOKED_BEAR_SHANK = meat(6, 0.6F);
    public static final FoodProperties RAW_CROCODILE_TAIL = meat(3, 0.3F);
    public static final FoodProperties COOKED_CROCODILE_TAIL = meat(6, 0.6F);
    public static final FoodProperties RAW_CAIMAN_RIBS = meat(2, 0.2F);
    public static final FoodProperties COOKED_CAIMAN_RIBS = meat(5, 0.5F);

    public static final FoodProperties GONGYLIDIA_BRUSCHETTA = new FoodProperties.Builder().nutrition(10).saturationMod(1.0F).build();
    public static final FoodProperties MAGGOT_SALAD = new FoodProperties.Builder().nutrition(6).saturationMod(0.6F)
            .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, SHORT_DURATION, 0), 1.0F).build();
    public static final FoodProperties KANGAROO_STEW = nourishmentMeal(10, 0.8F);
    public static final FoodProperties ACACIA_BLOSSOM_SOUP = nourishmentMeal(12, 0.8F);
    public static final FoodProperties LOBSTER_PASTA = nourishmentMeal(10, 0.8F);
    public static final FoodProperties BISON_BURGER = new FoodProperties.Builder().nutrition(12).saturationMod(1.1F).build();
    public static final FoodProperties BUNFUNGUS_SANDWICH = new FoodProperties.Builder().nutrition(10).saturationMod(1.0F).build();
    public static final FoodProperties KANGAROO_PASTA = nourishmentMeal(10, 0.8F);
    public static final FoodProperties BEAR_STEW = nourishmentMeal(10, 0.8F);
    public static final FoodProperties SWAMP_GUMBO = nourishmentMeal(10, 0.8F);
    public static final FoodProperties CAIMAN_RIBS_PLATTER = new FoodProperties.Builder().nutrition(10).saturationMod(1.0F).build();
}