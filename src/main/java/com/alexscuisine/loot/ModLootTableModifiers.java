package com.alexscuisine.loot;

import com.alexscuisine.item.ModItems;
import com.cuisinecore.loot.CuisineLootTables;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/**
 * Swaps the generic meat drop of a few Alex's Mobs animals for this mod's cuts.
 *
 * <p>These handlers replace the whole table, so every pool the original table had must be restated
 * here or it is silently lost. The counts below mirror Alex's Mobs' own tables; only the meat pool
 * is intentionally different.
 */
public class ModLootTableModifiers {

    private static final String ALEX_S_MOBS = "alexsmobs";

    private static final ResourceLocation BISON_LOOT_TABLE_ID = CuisineLootTables.location(ALEX_S_MOBS, "entities/bison");
    private static final ResourceLocation BUNFUNGUS_LOOT_TABLE_ID = CuisineLootTables.location(ALEX_S_MOBS, "entities/bunfungus");
    private static final ResourceLocation GRIZZLY_BEAR_LOOT_TABLE_ID = CuisineLootTables.location(ALEX_S_MOBS, "entities/grizzly_bear");
    private static final ResourceLocation CROCODILE_LOOT_TABLE_ID = CuisineLootTables.location(ALEX_S_MOBS, "entities/crocodile");
    private static final ResourceLocation CAIMAN_LOOT_TABLE_ID = CuisineLootTables.location(ALEX_S_MOBS, "entities/caiman");

    @SubscribeEvent
    public static void onLootTableLoad(LootTableLoadEvent event) {
        ResourceLocation id = event.getName();

        if (BISON_LOOT_TABLE_ID.equals(id)) {
            event.setTable(bisonLootTable());
        } else if (BUNFUNGUS_LOOT_TABLE_ID.equals(id)) {
            event.setTable(bunfungusLootTable());
        } else if (GRIZZLY_BEAR_LOOT_TABLE_ID.equals(id)) {
            event.setTable(grizzlyBearLootTable());
        } else if (CROCODILE_LOOT_TABLE_ID.equals(id)) {
            event.setTable(crocodileLootTable());
        } else if (CAIMAN_LOOT_TABLE_ID.equals(id)) {
            event.setTable(caimanLootTable());
        }
    }

    private static LootTable bisonLootTable() {
        return CuisineLootTables.table(
                CuisineLootTables.drop(ModItems.RAW_BISON.get(), 2.0F, 5.0F, 0.0F, 2.0F),
                CuisineLootTables.drop(CuisineLootTables.item(ALEX_S_MOBS, "bison_fur"), 0.0F, 2.0F, 0.0F, 1.0F));
    }

    private static LootTable bunfungusLootTable() {
        return CuisineLootTables.table(
                CuisineLootTables.drop(ModItems.RAW_BUNFUNGUS.get(), 0.0F, 2.0F, 0.0F, 2.0F),
                CuisineLootTables.drop(CuisineLootTables.item("minecraft", "red_mushroom"), 0.0F, 2.0F));
    }

    private static LootTable grizzlyBearLootTable() {
        return CuisineLootTables.table(
                CuisineLootTables.drop(ModItems.RAW_BEAR_SHANK.get(), 2.0F, 5.0F, 0.0F, 2.0F),
                CuisineLootTables.drop(CuisineLootTables.item(ALEX_S_MOBS, "bear_fur"), -1.0F, 2.0F, 0.0F, 1.0F),
                CuisineLootTables.rareDrop(CuisineLootTables.item(ALEX_S_MOBS, "bear_dust"), 0.01F, 0.01F));
    }

    private static LootTable crocodileLootTable() {
        return CuisineLootTables.table(
                CuisineLootTables.drop(ModItems.RAW_CROCODILE_TAIL.get(), 1.0F, 3.0F, 0.0F, 1.0F),
                CuisineLootTables.drop(CuisineLootTables.item(ALEX_S_MOBS, "crocodile_scute"), -1.0F, 2.0F, 0.0F, 1.0F),
                CuisineLootTables.drop(CuisineLootTables.item(ALEX_S_MOBS, "crocodile_egg"), -2.0F, 1.0F, 0.0F, 1.0F));
    }

    /** Alex's Mobs ships an empty caiman table, so these are additions rather than replacements. */
    private static LootTable caimanLootTable() {
        return CuisineLootTables.table(
                CuisineLootTables.drop(ModItems.RAW_CAIMAN_RIBS.get(), 1.0F, 3.0F, 0.0F, 1.0F),
                CuisineLootTables.drop(CuisineLootTables.item(ALEX_S_MOBS, "crocodile_scute"), 0.0F, 1.0F, 0.0F, 1.0F));
    }
}
