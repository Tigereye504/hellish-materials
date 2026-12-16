package net.tigereye.hellishmaterials.blocks;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.sound.BlockSoundGroup;

public class LussBlock extends Block {
    
    public LussBlock(){
        super(AbstractBlock.Settings.copy(Blocks.GOLD_BLOCK)
            .strength(3f,6f)
            .requiresTool()
            .luminance(state -> 10)
            .sounds(BlockSoundGroup.METAL));
    }
}