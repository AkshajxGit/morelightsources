package dev.akshaj.morelightsources.mixin;

import dev.akshaj.morelightsources.block.ModBlocks;
import dev.akshaj.morelightsources.block.custom.CopperFireBlock;
import dev.akshaj.morelightsources.block.custom.EnderFireBlock;
import dev.akshaj.morelightsources.block.custom.MagnesiumFireBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BaseFireBlock.class)
public abstract class BaseFireBlockMixin {

    @Inject(method = "getState", at = @At("HEAD"), cancellable = true)
    private static void morelightsources$injectCopperFireState(BlockGetter level, BlockPos pos, CallbackInfoReturnable<BlockState> cir) {
        BlockPos belowPos = pos.below();
        BlockState belowState = level.getBlockState(belowPos);
        if (CopperFireBlock.canSurviveOnBlock(belowState)) {
            cir.setReturnValue(ModBlocks.COPPER_FIRE.defaultBlockState());
        } else if (EnderFireBlock.canSurviveOnBlock(belowState)) {
            cir.setReturnValue(ModBlocks.ENDER_FIRE.defaultBlockState());
        } else if (MagnesiumFireBlock.canSurviveOnBlock(belowState)){
            cir.setReturnValue(ModBlocks.MAGNESIUM_FIRE.defaultBlockState());
        } else if (level instanceof Level actualLevel) {
            if (actualLevel.dimension() == Level.END) {
                if (belowState.is(Blocks.OBSIDIAN) || belowState.is(Blocks.BEDROCK)) {
                    cir.setReturnValue(ModBlocks.ENDER_FIRE.defaultBlockState());
                }
            }
        }
    }
}