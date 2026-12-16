package net.tigereye.hellishmaterials.items;

import net.minecraft.item.Item;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.MiningToolItem;
import net.minecraft.item.ToolMaterial;

public class BasePickaxe extends PickaxeItem {

    public BasePickaxe(ToolMaterial material, float attackDamage, float attackSpeed, Settings settings) {
        super(material, settings.attributeModifiers(MiningToolItem.createAttributeModifiers(material, attackDamage, attackSpeed)));
    }

    public BasePickaxe(ToolMaterial material, float attackDamage, float attackSpeed) {
        this(material, attackDamage, attackSpeed, new Item.Settings());
    }

    public BasePickaxe(ToolMaterial material) {
        this(material, -2, -2.8f, new Item.Settings());
    }
    
}