package net.fifthbit.franciummod.block;

import net.fifthbit.franciummod.item.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class FranciumOreBlock extends Block {
    public FranciumOreBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
        super.onBreak(world, pos, state, player);

        // Drop raw francium when ore is broken
        if (!world.isClient && !player.isCreative()) {
            dropStack(world, pos, new ItemStack(ModItems.RAW_FRANCIUM));
        }
    }
}