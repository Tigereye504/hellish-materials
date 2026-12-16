package net.tigereye.hellishmaterials.items;

import net.minecraft.item.Item;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;

public class BaseSword extends SwordItem {

    public BaseSword(ToolMaterial material, int attackDamage, float attackSpeed, Settings settings) {
        super(material, settings.attributeModifiers(SwordItem.createAttributeModifiers(material, attackDamage, attackSpeed)));
    }

    public BaseSword(ToolMaterial material, int attackDamage, float attackSpeed) {
        this(material, attackDamage, attackSpeed, new Item.Settings());
    }

    public BaseSword(ToolMaterial material) {
        this(material, 0, -2.4f, new Item.Settings());
    }
    
}