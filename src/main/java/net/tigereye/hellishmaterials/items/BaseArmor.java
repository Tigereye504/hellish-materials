package net.tigereye.hellishmaterials.items;

import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Item;
import net.minecraft.registry.entry.RegistryEntry;

public class BaseArmor extends ArmorItem {

    public BaseArmor(RegistryEntry<ArmorMaterial> material, ArmorItem.Type armorType, int durabilityMultiplier){
        super(material, armorType, new Item.Settings().maxDamage(armorType.getMaxDamage(durabilityMultiplier)));
    }
}
