package ru.polyakhovav.consistencypluspatcher.mixin;

import io.github.consistencyplus.consistency_plus.core.growables.SpreadableGrassBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Random;

@Mixin(SpreadableGrassBlock.class)
public interface SpreadableGrassBlockMixin {
    @Inject(method = "grow", at = @At("HEAD"), cancellable = true, remap = false)
    default void grow(BlockState state, ServerLevel world, BlockPos pos, Random random, CallbackInfo ci) {
        ci.cancel();
    }
}
