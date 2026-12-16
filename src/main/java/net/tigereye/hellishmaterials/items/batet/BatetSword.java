package net.tigereye.hellishmaterials.items.batet;

import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.item.*;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import net.tigereye.hellishmaterials.HellishMaterials;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class BatetSword extends SwordItem {

    public BatetSword(ToolMaterial material, int attackDamage, float attackSpeed, Settings settings) {
        super(material, settings.attributeModifiers(SwordItem.createAttributeModifiers(material, attackDamage, attackSpeed)));
    }

    public BatetSword(ToolMaterial material, int attackDamage, float attackSpeed) {
        this(material, attackDamage, attackSpeed, new Item.Settings());
    }

    public BatetSword(ToolMaterial material) {
        this(material, 0, -3f, new Item.Settings());
    }


    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        super.appendTooltip(stack,context,tooltip,type);
        tooltip.add(Text.translatable("item." + HellishMaterials.MODID + ".batet_weapon.tooltip"));
    }
}
