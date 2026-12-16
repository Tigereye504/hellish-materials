package net.tigereye.hellishmaterials.registration;

import com.mojang.serialization.MapCodec;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.condition.LootConditionType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.tigereye.hellishmaterials.HellishMaterials;
import net.tigereye.hellishmaterials.loot.condition.MatchKillerWeaponLootCondition;

public class HMLootConditionTypes {
    public static final LootConditionType MATCH_KILLER_WEAPON = register("match_killer_weapon", MatchKillerWeaponLootCondition.CODEC);

    private static LootConditionType register(String id, MapCodec<? extends LootCondition> codec) {
        return Registry.register(Registries.LOOT_CONDITION_TYPE, Identifier.of(HellishMaterials.MODID,id), new LootConditionType(codec));
    }

    public static void register(){
        //condition types are registered during static initialization
    }
}
