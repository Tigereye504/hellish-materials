package net.tigereye.hellishmaterials.blocks;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.sound.BlockSoundGroup;

public class BatetBlock extends Block {
    
    public BatetBlock(){
        super(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK)
            .strength(3f,9f)
            .requiresTool()
            .sounds(BlockSoundGroup.METAL));
    }
}