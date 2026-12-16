package net.tigereye.hellishmaterials.items.vuld.armor;

import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import net.tigereye.hellishmaterials.HellishMaterials;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class VuldChestplate extends VuldArmor {

    protected static EntityAttributeModifier mod = new EntityAttributeModifier(Identifier.of(HellishMaterials.MODID, "vuld_chestplate_health_penalty"),
            -.32, EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);

    public VuldChestplate(RegistryEntry<ArmorMaterial> material, ArmorItem.Type slot) {
        super(material, slot);
    }

    @Override
    protected EntityAttributeModifier getHealthLoss() {
        return mod;
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        super.appendTooltip(stack,context,tooltip,type);
        tooltip.add(Text.translatable("item." + HellishMaterials.MODID + ".vuld.tooltip"));
    }
}
