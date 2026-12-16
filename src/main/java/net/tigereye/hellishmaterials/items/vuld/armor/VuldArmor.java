package net.tigereye.hellishmaterials.items.vuld.armor;

import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.registry.entry.RegistryEntry;
import net.tigereye.hellishmaterials.items.BaseArmor;
import net.tigereye.hellishmaterials.registration.HMArmorMaterials;

public abstract class VuldArmor extends BaseArmor {

    private AttributeModifiersComponent attributeModifiersWithHealthLoss;

    public VuldArmor(RegistryEntry<ArmorMaterial> material, ArmorItem.Type slot) {
        super(material, slot, HMArmorMaterials.VULD_DURABILITY_MULTIPLIER);
    }
    /*
    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        super.inventoryTick(stack, world, entity, slot, selected);
        if(stack.hasEnchantments()){
            stack.removeSubNbt("Enchantments");
            stack.removeSubNbt("StoredEnchantments");
        }
    }
    */

    @Override
    public AttributeModifiersComponent getAttributeModifiers() {
        if (attributeModifiersWithHealthLoss == null) {
            attributeModifiersWithHealthLoss = super.getAttributeModifiers().with(
                    EntityAttributes.GENERIC_MAX_HEALTH, getHealthLoss(), AttributeModifierSlot.forEquipmentSlot(getSlotType()));
        }
        return attributeModifiersWithHealthLoss;
    }

    abstract protected EntityAttributeModifier getHealthLoss();
}
