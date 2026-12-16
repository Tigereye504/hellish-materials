package net.tigereye.hellishmaterials.registration;

import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.tigereye.hellishmaterials.HellishMaterials;

import java.util.EnumMap;
import java.util.List;

public class HMArmorMaterials {
    //Durability multipliers, applied to ArmorItem.Type base durability (helmet 11, chest 16, legs 15, boots 13)
    public static final int BATET_DURABILITY_MULTIPLIER = 33;
    public static final int VULD_DURABILITY_MULTIPLIER = 100;

    public static final RegistryEntry<ArmorMaterial> BATET = register("batet",
            defense(2, 6, 5, 2),
            12,
            SoundEvents.ITEM_ARMOR_EQUIP_IRON,
            0, 0);

    public static final RegistryEntry<ArmorMaterial> VULD = register("vuld",
            defense(6, 16, 12, 6),
            -10,
            Registries.SOUND_EVENT.getEntry(SoundEvents.ENTITY_SLIME_SQUISH),
            4, .3f);

    private static EnumMap<ArmorItem.Type, Integer> defense(int helmet, int chestplate, int leggings, int boots){
        EnumMap<ArmorItem.Type, Integer> map = new EnumMap<>(ArmorItem.Type.class);
        map.put(ArmorItem.Type.HELMET, helmet);
        map.put(ArmorItem.Type.CHESTPLATE, chestplate);
        map.put(ArmorItem.Type.LEGGINGS, leggings);
        map.put(ArmorItem.Type.BOOTS, boots);
        map.put(ArmorItem.Type.BODY, chestplate);
        return map;
    }

    private static RegistryEntry<ArmorMaterial> register(String name, EnumMap<ArmorItem.Type, Integer> defense, int enchantability,
                                                         RegistryEntry<net.minecraft.sound.SoundEvent> equipSound, float toughness, float knockbackResistance){
        Identifier id = Identifier.of(HellishMaterials.MODID, name);
        return Registry.registerReference(Registries.ARMOR_MATERIAL, id,
                new ArmorMaterial(defense, enchantability, equipSound, () -> repairIngredient(name),
                        List.of(new ArmorMaterial.Layer(id)), toughness, knockbackResistance));
    }

    private static Ingredient repairIngredient(String name){
        return switch (name) {
            case "batet" -> Ingredient.ofItems(HMItems.BATET_GEM);
            default -> Ingredient.ofItems(Items.DIAMOND);
        };
    }

    public static void register(){
        //materials are registered during static initialization
    }
}
