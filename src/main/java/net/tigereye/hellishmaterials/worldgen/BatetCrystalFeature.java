package net.tigereye.hellishmaterials.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;
import net.tigereye.hellishmaterials.registration.HMItems;

public class BatetCrystalFeature extends Feature<DefaultFeatureConfig> {

    public BatetCrystalFeature(Codec<DefaultFeatureConfig> codec) {
        super(codec);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        Random random = context.getRandom();
        int bottomY = world.getBottomY();
        BlockPos.Mutable seedPos = context.getOrigin().mutableCopy();

        //descend until lava is found, passing through anything else on the way
        while (!world.getBlockState(seedPos).isOf(Blocks.LAVA)) {
            seedPos.move(Direction.DOWN);
            //if the bottom of the world is reached first, abort
            if (seedPos.getY() < bottomY) {
                return false;
            }
        }
        //sink to the bottom of the lava pool
        while (seedPos.getY() > bottomY && world.getBlockState(seedPos.down()).isOf(Blocks.LAVA)) {
            seedPos.move(Direction.DOWN);
        }

        growCrystal(world, random, seedPos.toImmutable());
        return true;
    }

    private static void growCrystal(StructureWorldAccess world, Random random, BlockPos seedPos) {
        BlockState batet = HMItems.BATET_ORE.getDefaultState();
        int spikelength = 2 + random.nextInt(3) + random.nextInt(3);
        for (int i = 0; i < spikelength; i++){
            world.setBlockState(seedPos.up(i), batet, 2);
        }
        growHorizontalSpike(world, random, seedPos, Direction.NORTH);
        growHorizontalSpike(world, random, seedPos, Direction.SOUTH);
        growHorizontalSpike(world, random, seedPos, Direction.EAST);
        growHorizontalSpike(world, random, seedPos, Direction.WEST);
        growDiagonalSpike(world, random, seedPos, Direction.NORTH, Direction.EAST);
        growDiagonalSpike(world, random, seedPos, Direction.NORTH, Direction.WEST);
        growDiagonalSpike(world, random, seedPos, Direction.SOUTH, Direction.EAST);
        growDiagonalSpike(world, random, seedPos, Direction.SOUTH, Direction.WEST);
    }

    private static boolean isObstructed(StructureWorldAccess world, BlockPos pos) {
        BlockState state = world.getBlockState(pos);
        return !state.isOf(Blocks.AIR) && !state.isOf(Blocks.LAVA);
    }

    private static void growHorizontalSpike(StructureWorldAccess world, Random random, BlockPos blockPos, Direction direction){
        growSpike(world, random, blockPos.offset(direction), direction, null);
    }

    private static void growDiagonalSpike(StructureWorldAccess world, Random random, BlockPos blockPos, Direction direction, Direction direction2){
        growSpike(world, random, blockPos.offset(direction).offset(direction2), direction, direction2);
    }

    private static void growSpike(StructureWorldAccess world, Random random, BlockPos start, Direction direction, Direction direction2){
        BlockState batet = HMItems.BATET_ORE.getDefaultState();
        BlockPos pos = start;
        //check if growth point is obstructed
        if(isObstructed(world, pos)) {
            return;
        }
        int spikelength = 2 + random.nextInt(3) + random.nextInt(3);
        //check if area below growth point is solid, if so move down & get bonus length
        if(isObstructed(world, pos.down())) {
            pos = pos.down();
            spikelength += 2;
        }
        //grow the spike
        while(spikelength > 0){
            if(spikelength > 1){
                world.setBlockState(pos, batet, 2);
                world.setBlockState(pos.up(), batet, 2);
                pos = pos.offset(direction);
                if(direction2 != null) {
                    pos = pos.offset(direction2);
                }
                pos = pos.up();
                spikelength -= 2;
            }
            else{
                world.setBlockState(pos, batet, 2);
                spikelength = 0;
            }
        }
    }
}
