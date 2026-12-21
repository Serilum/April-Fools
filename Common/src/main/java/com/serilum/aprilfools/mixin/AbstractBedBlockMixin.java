package com.serilum.aprilfools.mixin;

import com.serilum.aprilfools.config.ConfigHandler;
import com.serilum.aprilfools.util.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.AbstractBedBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = AbstractBedBlock.class, priority = 1001)
public abstract class AbstractBedBlockMixin {
	@Inject(method = "getBedOrientation(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/core/Direction;", at = @At(value = "HEAD"), cancellable = true)
	private static void getBedOrientation(BlockGetter blockGetter, BlockPos blockPos, CallbackInfoReturnable<Direction> cir) {
		if (!Util.areAprilFoolsFeaturesEnabled() || !ConfigHandler.makePlayersSleepWithFeetOnPillow) {
			return;
		}

		BlockState blockState = blockGetter.getBlockState(blockPos);
		if (!(blockState.getBlock() instanceof AbstractBedBlock)) {
			cir.setReturnValue(null);
			return;
		}

		cir.setReturnValue(blockState.getValue(AbstractBedBlock.FACING).getClockWise().getClockWise());
	}
}
