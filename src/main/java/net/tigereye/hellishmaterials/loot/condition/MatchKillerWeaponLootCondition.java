package net.tigereye.hellishmaterials.loot.condition;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.condition.LootConditionType;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.predicate.item.ItemPredicate;
import net.tigereye.hellishmaterials.registration.HMLootConditionTypes;

public class MatchKillerWeaponLootCondition implements LootCondition {
    public static final MapCodec<MatchKillerWeaponLootCondition> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            ItemPredicate.CODEC.fieldOf("predicate").forGetter(condition -> condition.predicate)
    ).apply(instance, MatchKillerWeaponLootCondition::new));

    final ItemPredicate predicate;

    public MatchKillerWeaponLootCondition(ItemPredicate predicate) {
        this.predicate = predicate;
    }

    @Override
    public LootConditionType getType() {
        return HMLootConditionTypes.MATCH_KILLER_WEAPON;
    }

    @Override
    public boolean test(LootContext lootContext) {
        Entity entity = lootContext.get(LootContextParameters.DIRECT_ATTACKING_ENTITY);
        ItemStack tool = null;
        if(entity instanceof LivingEntity lEntity){
            try {
                tool = lEntity.getStackInHand(lEntity.getActiveHand());
            }
            catch(Exception e){
                tool = null;
            }
        }
        return tool != null && this.predicate.test(tool);
    }

    public static LootCondition.Builder builder(ItemPredicate.Builder predicate) {
        return () -> new MatchKillerWeaponLootCondition(predicate.build());
    }
}
