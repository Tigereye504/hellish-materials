package net.tigereye.hellishmaterials.registration;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.tigereye.hellishmaterials.HellishMaterials;
import net.tigereye.hellishmaterials.mob_effect.HM_StatusEffect;

public class HMStatusEffects {
    public static final RegistryEntry<StatusEffect> BLEEDING = register("bleeding", new HM_StatusEffect(StatusEffectCategory.HARMFUL, 0xa1151e));
    public static final RegistryEntry<StatusEffect> GUTS = register("guts", new HM_StatusEffect(StatusEffectCategory.BENEFICIAL, 0xc18e66));

    private static RegistryEntry<StatusEffect> register(String name, StatusEffect effect){
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of(HellishMaterials.MODID, name), effect);
    }

    public static void register(){
        //effects are registered during static initialization
    }
}
