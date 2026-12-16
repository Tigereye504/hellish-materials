package net.tigereye.hellishmaterials.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.tigereye.hellishmaterials.registration.HMEntities;
import net.tigereye.hellishmaterials.registration.HMItems;

public class FlaskOfVaporousVuldEntity extends ThrownItemEntity {

    public FlaskOfVaporousVuldEntity(EntityType<? extends ThrownItemEntity> entityType, World world) {
        super(entityType, world);
    }

    public FlaskOfVaporousVuldEntity(World world, LivingEntity owner) {
        super(HMEntities.FLASK_OF_VAPOROUS_VULD_ENTITY, owner, world);
    }

    public FlaskOfVaporousVuldEntity(World world, double x, double y, double z) {
        super(HMEntities.FLASK_OF_VAPOROUS_VULD_ENTITY, x, y, z, world);
    }

    @Override
    protected Item getDefaultItem() {
        return HMItems.FLASK_OF_VAPOROUS_VULD;
    }

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        // called on entity hit. Create Vaporous Vuld on the hit location!
        super.onEntityHit(entityHitResult);

        getEntityWorld().setBlockState(new BlockPos(getBlockPos()), HMItems.VAPOROUS_VULD.getDefaultState());
        this.discard();
    }

    @Override
    protected void onBlockHit(BlockHitResult blockHitResult) {
        super.onBlockHit(blockHitResult);
        if(blockHitResult.isInsideBlock()){
            getEntityWorld().setBlockState(blockHitResult.getBlockPos(), HMItems.VAPOROUS_VULD.getDefaultState());
        }
        else{
            getEntityWorld().setBlockState(blockHitResult.getBlockPos().offset(blockHitResult.getSide()), HMItems.VAPOROUS_VULD.getDefaultState());
        }
        this.discard();
    }
}
