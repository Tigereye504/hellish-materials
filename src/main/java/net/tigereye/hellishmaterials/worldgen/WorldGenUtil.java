package net.tigereye.hellishmaterials.worldgen;

import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.util.FeatureContext;
import net.tigereye.hellishmaterials.registration.HMItems;

public class WorldGenUtil {

    public static void GenerateLuss(FeatureContext<DefaultFeatureConfig> context){
        BlockPos lussBlockPos;
        StructureWorldAccess structureWorldAccess = context.getWorld();
        BlockPos origin = context.getOrigin();
        //for each block in the spawning area of a glowstone blob
        for(int y = -12; y <= 0; y++){
            for(int z = -8; z <= 8; z++){
                for(int x = -8; x <= 8; x++){
                    lussBlockPos = origin.add(x, y, z);
                    //if that block is glowstone and the block above is neither glowstone nor air
                    if(structureWorldAccess.getBlockState(lussBlockPos).isOf(Blocks.GLOWSTONE)
                            && !structureWorldAccess.getBlockState(lussBlockPos.up()).isOf(Blocks.GLOWSTONE)
                            && !structureWorldAccess.getBlockState(lussBlockPos.up()).isOf(Blocks.AIR))
                    {
                        //transform the block above the glowstone into luss
                        structureWorldAccess.setBlockState(lussBlockPos.up(), HMItems.LUSS_ORE.getDefaultState(), 2);
                    }
                }
            }
        }
    }
}
