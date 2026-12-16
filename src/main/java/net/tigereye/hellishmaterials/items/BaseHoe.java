package net.tigereye.hellishmaterials.items;

import net.minecraft.item.Item;
import net.minecraft.item.HoeItem;
import net.minecraft.item.MiningToolItem;
import net.minecraft.item.ToolMaterial;

public class BaseHoe extends HoeItem {

    public BaseHoe(ToolMaterial material, float attackDamage, float attackSpeed, Settings settings) {
        super(material, settings.attributeModifiers(MiningToolItem.createAttributeModifiers(material, attackDamage, attackSpeed)));
    }

    public BaseHoe(ToolMaterial material, float attackDamage, float attackSpeed) {
        this(material, attackDamage, attackSpeed, new Item.Settings());
    }

    public BaseHoe(ToolMaterial material) {
        this(material, -3, -3f, new Item.Settings());
    }
    
}