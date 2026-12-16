package net.tigereye.hellishmaterials.registration;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTables;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.*;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.EnchantRandomlyLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.BinomialLootNumberProvider;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.predicate.TagPredicate;
import net.minecraft.predicate.entity.DamageSourcePredicate;
import net.minecraft.predicate.item.ItemPredicate;
import net.tigereye.hellishmaterials.loot.condition.MatchKillerWeaponLootCondition;

public class HMLootTables {
    
    private static final RegistryKey<LootTable> WITHER_SKELETON_LOOT_TABLE_ID = net.minecraft.entity.EntityType.WITHER_SKELETON.getLootTableId();
    private static final RegistryKey<LootTable> WITHER_LOOT_TABLE_ID = net.minecraft.entity.EntityType.WITHER.getLootTableId();
    private static final RegistryKey<LootTable> NETHER_FORTRESS_LOOT_TABLE_ID = LootTables.NETHER_BRIDGE_CHEST;
    private static final RegistryKey<LootTable> BASTION_TREASURE_TABLE_ID = LootTables.BASTION_TREASURE_CHEST;
    private static final RegistryKey<LootTable> BASTION_OTHER_TABLE_ID = LootTables.BASTION_OTHER_CHEST;



    public static void register(){



        LootTableEvents.MODIFY.register((id, supplier, source, registries) -> {
            //Anything broken by Vuld drops *nothing*
            supplier.apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(0)).conditionally(
                MatchToolLootCondition.builder(ItemPredicate.Builder.create().tag(HMItems.TAG_VULD)))
            );
            //Anything killed by Vuld drops *nothing*
            supplier.apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(0)).conditionally(
                MatchKillerWeaponLootCondition.builder(ItemPredicate.Builder.create().tag(HMItems.TAG_VULD)))
            );
            //Anything that dies from the wither damage type drops a drop of vuld
            supplier.pool(
                LootPool.builder().conditionally(DamageSourcePropertiesLootCondition.builder(
                    DamageSourcePredicate.Builder.create().tag(TagPredicate.expected(HMDamageTypes.TAG_PRODUCES_VULD_DROP))))
                    .with(ItemEntry.builder(HMItems.VULD_DROP))
                    .build()
            );
            //The Wither shall drop a unit of Vuld
            if (WITHER_LOOT_TABLE_ID.equals(id)) {
                LootPool.Builder poolBuilder = LootPool.builder()
                    .rolls(ConstantLootNumberProvider.create(1))
                    .with(ItemEntry.builder(HMItems.VULD))
                    .conditionally(KilledByPlayerLootCondition.builder());
                supplier.pool(poolBuilder);
            }
            //Wither Skeletons rarely drop a drop of Vuld
            if (WITHER_SKELETON_LOOT_TABLE_ID.equals(id)) {
                LootPool.Builder poolBuilder = LootPool.builder()
                    .rolls(ConstantLootNumberProvider.create(1))
                    .with(ItemEntry.builder(HMItems.VULD_DROP))
                    .conditionally(KilledByPlayerLootCondition.builder())
                    .conditionally(RandomChanceWithEnchantedBonusLootCondition.builder(registries, .05f, .02f));
                supplier.pool(poolBuilder);
            }
            //Nether Fortresses have loot related to Hellish Materials
            if (NETHER_FORTRESS_LOOT_TABLE_ID.equals(id)) {
                LootPool.Builder poolBuilder = LootPool.builder()
                        .rolls(BinomialLootNumberProvider.create(20,.15f))
                        .with(ItemEntry.builder(HMItems.LUSS_INGOT).weight(10))
                        .with(ItemEntry.builder(HMItems.BATET_GEM).weight(10))
                        .with(ItemEntry.builder(HMItems.VULD_DROP).weight(2))
                        .with(ItemEntry.builder(HMItems.LUCKSTONE).weight(1))
                        .with(ItemEntry.builder(HMItems.MORATORIUM).weight(1));
                supplier.pool(poolBuilder);
                supplier.pool(poolBuilder);
            }
            //Bastions have loot related to Hellish Materials
            if (BASTION_TREASURE_TABLE_ID.equals(id)) {
                LootPool.Builder poolBuilder;
                poolBuilder = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .with(ItemEntry.builder(HMItems.EXPLODING_DICE))
                        .with(ItemEntry.builder(HMItems.LUCKSTONE))
                        .with(ItemEntry.builder(HMItems.MORATORIUM));
                supplier.pool(poolBuilder);
                poolBuilder = LootPool.builder()
                    .rolls(BinomialLootNumberProvider.create(20,.1f))
                        .with(ItemEntry.builder(HMItems.BATET_HELM).weight(1).apply(EnchantRandomlyLootFunction.builder(registries)))
                        .with(ItemEntry.builder(HMItems.BATET_CHESTPLATE).weight(1).apply(EnchantRandomlyLootFunction.builder(registries)))
                        .with(ItemEntry.builder(HMItems.BATET_LEGGINGS).weight(1).apply(EnchantRandomlyLootFunction.builder(registries)))
                        .with(ItemEntry.builder(HMItems.BATET_BOOTS).weight(1).apply(EnchantRandomlyLootFunction.builder(registries)))
                        .with(ItemEntry.builder(HMItems.BATET_SWORD).weight(1).apply(EnchantRandomlyLootFunction.builder(registries)))
                        .with(ItemEntry.builder(HMItems.BATET_PICKAXE).weight(1).apply(EnchantRandomlyLootFunction.builder(registries)))
                        .with(ItemEntry.builder(HMItems.BATET_AXE).weight(1).apply(EnchantRandomlyLootFunction.builder(registries)));
                supplier.pool(poolBuilder);
            }
            //Bastions have loot related to Hellish Materials
            if (BASTION_OTHER_TABLE_ID.equals(id)) {
                LootPool.Builder poolBuilder = LootPool.builder()
                        .rolls(BinomialLootNumberProvider.create(10,.3f))
                        .with(ItemEntry.builder(HMItems.LUSS_INGOT).weight(10))
                        .with(ItemEntry.builder(HMItems.BATET_GEM).weight(1))
                        .with(ItemEntry.builder(HMItems.LUSS_DICE).weight(6))
                        .with(ItemEntry.builder(HMItems.LUSS_AXE).weight(2).apply(EnchantRandomlyLootFunction.builder(registries)))
                        .with(ItemEntry.builder(HMItems.LUSS_HOE).weight(2).apply(EnchantRandomlyLootFunction.builder(registries)))
                        .with(ItemEntry.builder(HMItems.LUSS_PICKAXE).weight(2).apply(EnchantRandomlyLootFunction.builder(registries)))
                        .with(ItemEntry.builder(HMItems.LUSS_SHOVEL).weight(2).apply(EnchantRandomlyLootFunction.builder(registries)))
                        .with(ItemEntry.builder(HMItems.LUSS_SWORD).weight(2).apply(EnchantRandomlyLootFunction.builder(registries)));
                supplier.pool(poolBuilder);
            }
        });
    }
}