package net.tigereye.hellishmaterials.items;

import net.minecraft.item.Item;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.MiningToolItem;
import net.minecraft.item.ToolMaterial;

public class BaseShovel extends ShovelItem {

    public BaseShovel(ToolMaterial material, float attackDamage, float attackSpeed, Settings settings) {
        super(material, settings.attributeModifiers(MiningToolItem.createAttributeModifiers(material, attackDamage, attackSpeed)));
    }

    public BaseShovel(ToolMaterial material, float attackDamage, float attackSpeed) {
        this(material, attackDamage, attackSpeed, new Item.Settings());
    }

    public BaseShovel(ToolMaterial material) {
        this(material, -1.5f, -3f, new Item.Settings());
    }
    
}