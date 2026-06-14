package dev.akshaj.morelightsources.block.custom;

import com.mojang.serialization.MapCodec;
import dev.akshaj.morelightsources.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

public class BuddingMagnesiteBlock extends MagnesiteBlock {
    public static final MapCodec<BuddingMagnesiteBlock> CODEC = simpleCodec(BuddingMagnesiteBlock::new);
    public static final int GROWTH_CHANCE = 5;
    private static final Direction[] DIRECTIONS = Direction.values();

    public MapCodec<BuddingMagnesiteBlock> codec() {
        return CODEC;
    }

    public BuddingMagnesiteBlock(final BlockBehaviour.Properties properties) {
        super(properties);
    }

    protected void randomTick(final BlockState state, final ServerLevel level, final BlockPos pos, final RandomSource random) {
        if (random.nextInt(5) == 0) {
            Direction growDirection = DIRECTIONS[random.nextInt(DIRECTIONS.length)];
            BlockPos growPos = pos.relative(growDirection);
            BlockState relativeState = level.getBlockState(growPos);
            Block nextStage = null;
            if (canClusterGrowAtState(relativeState)) {
                nextStage = ModBlocks.SMALL_MAGNESITE_BUD;
            } else if (relativeState.is(ModBlocks.SMALL_MAGNESITE_BUD) && relativeState.getValue(MagnesiteClusterBlock.FACING) == growDirection) {
                nextStage = ModBlocks.MEDIUM_MAGNESITE_BUD;
            } else if (relativeState.is(ModBlocks.MEDIUM_MAGNESITE_BUD) && relativeState.getValue(MagnesiteClusterBlock.FACING) == growDirection) {
                nextStage = ModBlocks.LARGE_MAGNESITE_BUD;
            } else if (relativeState.is(ModBlocks.LARGE_MAGNESITE_BUD) && relativeState.getValue(MagnesiteClusterBlock.FACING) == growDirection) {
                nextStage = ModBlocks.MAGNESITE_CLUSTER;
            }

            if (nextStage != null) {
                BlockState targetState = (BlockState)((BlockState)nextStage.defaultBlockState().setValue(MagnesiteClusterBlock.FACING, growDirection)).setValue(MagnesiteClusterBlock.WATERLOGGED, relativeState.getFluidState().is(Fluids.WATER));
                level.setBlockAndUpdate(growPos, targetState);
            }

        }
    }

    public static boolean canClusterGrowAtState(final BlockState state) {
        return state.isAir() || state.is(Blocks.WATER) && state.getFluidState().isFull();
    }
}
