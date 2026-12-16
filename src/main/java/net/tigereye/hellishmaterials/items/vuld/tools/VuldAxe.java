package net.tigereye.hellishmaterials.items.vuld.tools;

import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.item.*;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import net.tigereye.hellishmaterials.HellishMaterials;
import net.tigereye.hellishmaterials.items.BaseAxe;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class VuldAxe extends BaseAxe {


    public VuldAxe(ToolMaterial material) {
        super(material);
    }

    public VuldAxe(ToolMaterial material, float attackDamage, float attackSpeed) {
        super(material, attackDamage, attackSpeed, new Item.Settings());
    }

    @Override
    public boolean isEnchantable(ItemStack stack) {
        return false;
    }
    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        super.appendTooltip(stack,context,tooltip,type);
        tooltip.add(Text.translatable("item." + HellishMaterials.MODID + ".vuld.tooltip"));
    }
}
