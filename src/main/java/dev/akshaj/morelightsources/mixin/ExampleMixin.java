package dev.akshaj.morelightsources.mixin;

import dev.akshaj.morelightsources.block.ModBlocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockEntityType.class)
public class ExampleMixin {
	@Inject(method = "isValid", at = @At("HEAD"), cancellable = true)
	private void morelightsources$addCustomCampfires(BlockState state, CallbackInfoReturnable<Boolean> cir) {
		if ((BlockEntityType<?>)(Object)this == BlockEntityType.CAMPFIRE) {
			if (state.getBlock() == ModBlocks.COPPER_CAMPFIRE) {
				cir.setReturnValue(true);
			} else if (state.getBlock() == ModBlocks.ENDER_CAMPFIRE) {
				cir.setReturnValue(true);
			} else if (state.getBlock() == ModBlocks.MAGNESIUM_CAMPFIRE)
				cir.setReturnValue(true);
		}
	}
}