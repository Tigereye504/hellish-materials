package net.tigereye.hellishmaterials.items.vuld;

import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ProjectileItem;
import net.minecraft.util.math.Direction;
import net.minecraft.item.ItemStack;
import net.minecraft.stat.Stats;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Position;
import net.minecraft.world.World;
import net.tigereye.hellishmaterials.HellishMaterials;
import net.tigereye.hellishmaterials.entity.FlaskOfVaporousVuldEntity;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class FlaskOfVaporousVuld extends Item implements ProjectileItem {
    public FlaskOfVaporousVuld(Item.Settings settings){
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);
        if (!world.isClient) {
            FlaskOfVaporousVuldEntity flaskEntity = new FlaskOfVaporousVuldEntity(world, user);
            flaskEntity.setItem(itemStack);
            flaskEntity.setVelocity(user, user.getPitch(), user.getYaw(), -20.0F, 0.5F, 1.0F);
            world.spawnEntity(flaskEntity);
        }

        user.incrementStat(Stats.USED.getOrCreateStat(this));
        if (!user.getAbilities().creativeMode) {
            itemStack.decrement(1);
        }

        return TypedActionResult.success(itemStack, world.isClient());
    }

    @Override
    public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) {
        FlaskOfVaporousVuldEntity flaskEntity = new FlaskOfVaporousVuldEntity(world, pos.getX(), pos.getY(), pos.getZ());
        flaskEntity.setItem(stack);
        return flaskEntity;
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        super.appendTooltip(stack,context,tooltip,type);
        tooltip.add(Text.translatable("item." + HellishMaterials.MODID + ".flask_of_vaporous_vuld.tooltip"));
    }
}
