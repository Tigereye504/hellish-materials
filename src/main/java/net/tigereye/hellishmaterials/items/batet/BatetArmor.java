package net.tigereye.hellishmaterials.items.batet;

import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.tigereye.hellishmaterials.registration.HMArmorMaterials;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import net.tigereye.hellishmaterials.HellishMaterials;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class BatetArmor extends ArmorItem {

    public BatetArmor(RegistryEntry<ArmorMaterial> material, ArmorItem.Type armorType){
        super(material, armorType, new Settings().maxDamage(armorType.getMaxDamage(HMArmorMaterials.BATET_DURABILITY_MULTIPLIER)));
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        super.appendTooltip(stack,context,tooltip,type);
        tooltip.add(Text.translatable("item." + HellishMaterials.MODID + ".batet_armor.tooltip"));
    }
}