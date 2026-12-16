package net.tigereye.hellishmaterials.blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.tigereye.hellishmaterials.blocks.entity.VaporousVuldBlockEntity;
import net.tigereye.hellishmaterials.registration.HMItems;

public class VaporousVuld extends BlockWithEntity implements BlockEntityProvider {

    public VaporousVuld(){
        super(AbstractBlock.Settings.copy(Blocks.AIR)
                //.air()
                .strength(1000f,4f)
                .noCollision()
                .nonOpaque());
    }

    public static final MapCodec<VaporousVuld> CODEC = createCodec(settings -> new VaporousVuld());

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return CODEC;
    }

    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new VaporousVuldBlockEntity(pos, state);
    }

    @Override
    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        return validateTicker(type, HMItems.VAPOROUS_VULD_BLOCK_ENTITY, VaporousVuldBlockEntity::tick);
    }

    @Override
    protected BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        BlockEntity be = world.getBlockEntity(pos);
        if(be instanceof VaporousVuldBlockEntity){
            ((VaporousVuldBlockEntity)be).clearDecayResistance(direction);
        }
        return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }

}
