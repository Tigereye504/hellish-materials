package net.tigereye.hellishmaterials.items.batet;

import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.item.*;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import net.tigereye.hellishmaterials.HellishMaterials;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class BatetAxe extends AxeItem {

    public BatetAxe(ToolMaterial material, float attackDamage, float attackSpeed, Settings settings) {
        super(material, settings.attributeModifiers(MiningToolItem.createAttributeModifiers(material, attackDamage, attackSpeed)));
    }

    public BatetAxe(ToolMaterial material, float attackDamage, float attackSpeed) {
        this(material, attackDamage, attackSpeed, new Item.Settings());
    }

    public BatetAxe(ToolMaterial material) {
        this(material, 3f, -3f, new Item.Settings());
    }


    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        super.appendTooltip(stack,context,tooltip,type);
        tooltip.add(Text.translatable("item." + HellishMaterials.MODID + ".batet_weapon.tooltip"));
    }
}
