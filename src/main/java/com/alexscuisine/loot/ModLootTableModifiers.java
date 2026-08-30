package com.alexscuisine.loot;

import com.alexscuisine.item.ModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.LootingEnchantFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;

public class ModLootTableModifiers {

    private static final ResourceLocation BISON_LOOT_TABLE_ID = new ResourceLocation("alexsmobs", "entities/bison");
    private static final ResourceLocation BUNFUNGUS_LOOT_TABLE_ID = new ResourceLocation("alexsmobs", "entities/bunfungus");
    private static final ResourceLocation GRIZZLY_BEAR_LOOT_TABLE_ID = new ResourceLocation("alexsmobs", "entities/grizzly_bear");
    private static final ResourceLocation CROCODILE_LOOT_TABLE_ID = new ResourceLocation("alexsmobs", "entities/crocodile");
    private static final ResourceLocation CAIMAN_LOOT_TABLE_ID = new ResourceLocation("alexsmobs", "entities/caiman");
    private static final ResourceLocation RACCOON_LOOT_TABLE_ID = new ResourceLocation("alexsmobs", "entities/raccoon");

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
        } else if (RACCOON_LOOT_TABLE_ID.equals(id)) {
            event.setTable(raccoonLootTable());
        }
    }

    private static LootTable bisonLootTable() {
        Item bisonFur = ForgeRegistries.ITEMS.getValue(new ResourceLocation("alexsmobs", "bison_fur"));
        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.RAW_BISON.get())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 5.0F)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 2.0F)))))
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(bisonFur)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(0.0F, 2.0F)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 1.0F)))))
                .build();
    }

    private static LootTable bunfungusLootTable() {
        Item redMushroom = ForgeRegistries.ITEMS.getValue(new ResourceLocation("minecraft", "red_mushroom"));
        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.RAW_BUNFUNGUS.get())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(0.0F, 2.0F)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 2.0F)))))
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(redMushroom)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(0.0F, 2.0F)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 2.0F)))))
                .build();
    }

    private static LootTable grizzlyBearLootTable() {
        Item hairOfBear = ForgeRegistries.ITEMS.getValue(new ResourceLocation("alexsmobs", "hair_of_bear"));
        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.RAW_BEAR_SHANK.get())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 5.0F)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 2.0F)))))
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(hairOfBear)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(0.0F, 2.0F)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 1.0F)))))
                .build();
    }

    private static LootTable crocodileLootTable() {
        Item crocScute = ForgeRegistries.ITEMS.getValue(new ResourceLocation("alexsmobs", "crocodile_scute"));
        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.RAW_CROCODILE_TAIL.get())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 1.0F)))))
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(crocScute)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(0.0F, 2.0F)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 1.0F)))))
                .build();
    }

    private static LootTable caimanLootTable() {
        Item crocScute = ForgeRegistries.ITEMS.getValue(new ResourceLocation("alexsmobs", "crocodile_scute"));
        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.RAW_CAIMAN_RIBS.get())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 1.0F)))))
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(crocScute)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(0.0F, 1.0F)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 1.0F)))))
                .build();
    }

    private static LootTable raccoonLootTable() {
        Item raccoonTail = ForgeRegistries.ITEMS.getValue(new ResourceLocation("alexsmobs", "raccoon_tail"));
        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(raccoonTail)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(0.0F, 1.0F)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 1.0F)))))
                .build();
    }
}
