package com.alexscuisine.item;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoods {

    private static final int SHORT_DURATION = 600;
    private static final int LONG_DURATION = 6000;

    private static FoodProperties nourishmentMeal(int hunger, float saturation) {
        FoodProperties.Builder builder = new FoodProperties.Builder().nutrition(hunger).saturationMod(saturation);
        MobEffect effect = MobEffects.SATURATION;
        if (effect != null) {
            builder.effect(() -> new MobEffectInstance(effect, LONG_DURATION, 0), 1.0F);
        }
        return builder.build();
    }

    public static final FoodProperties RAW_BISON = new FoodProperties.Builder().nutrition(4).saturationMod(0.5F).meat().build();
    public static final FoodProperties COOKED_BISON = new FoodProperties.Builder().nutrition(10).saturationMod(1.0F).meat().build();
    public static final FoodProperties RAW_BUNFUNGUS = new FoodProperties.Builder().nutrition(4).saturationMod(0.4F).meat().build();
    public static final FoodProperties COOKED_BUNFUNGUS = new FoodProperties.Builder().nutrition(7).saturationMod(0.7F).meat().build();
    public static final FoodProperties COOKED_CENTIPEDE_LEG = new FoodProperties.Builder().nutrition(6).saturationMod(0.7F).meat().build();

    public static final FoodProperties KANGAROO_SHANK = new FoodProperties.Builder().nutrition(2).saturationMod(0.2F).meat().build();
    public static final FoodProperties COOKED_KANGAROO_SHANK = new FoodProperties.Builder().nutrition(4).saturationMod(0.4F).meat().build();
    public static final FoodProperties LOOSE_MOOSE_RIB = new FoodProperties.Builder().nutrition(2).saturationMod(0.2F).meat().build();
    public static final FoodProperties COOKED_LOOSE_MOOSE_RIB = new FoodProperties.Builder().nutrition(4).saturationMod(0.4F).meat().build();
    public static final FoodProperties BISON_MINCE = new FoodProperties.Builder().nutrition(2).saturationMod(0.2F).meat().build();
    public static final FoodProperties BISON_PATTY = new FoodProperties.Builder().nutrition(5).saturationMod(0.7F).meat().build();
    public static final FoodProperties RAW_BUNFUNGUS_DRUMSTICK = new FoodProperties.Builder().nutrition(2).saturationMod(0.2F).meat().build();
    public static final FoodProperties COOKED_BUNFUNGUS_DRUMSTICK = new FoodProperties.Builder().nutrition(3).saturationMod(0.4F).meat().build();
    public static final FoodProperties RAW_CATFISH_SLICE = new FoodProperties.Builder().nutrition(1).saturationMod(0.2F).meat().build();
    public static final FoodProperties COOKED_CATFISH_SLICE = new FoodProperties.Builder().nutrition(3).saturationMod(0.3F).meat().build();
    public static final FoodProperties RAW_BEAR_SHANK = new FoodProperties.Builder().nutrition(3).saturationMod(0.3F).meat().build();
    public static final FoodProperties COOKED_BEAR_SHANK = new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).meat().build();
    public static final FoodProperties RAW_CROCODILE_TAIL = new FoodProperties.Builder().nutrition(3).saturationMod(0.3F).meat().build();
    public static final FoodProperties COOKED_CROCODILE_TAIL = new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).meat().build();
    public static final FoodProperties RAW_CAIMAN_RIBS = new FoodProperties.Builder().nutrition(2).saturationMod(0.2F).meat().build();
    public static final FoodProperties COOKED_CAIMAN_RIBS = new FoodProperties.Builder().nutrition(5).saturationMod(0.5F).meat().build();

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
