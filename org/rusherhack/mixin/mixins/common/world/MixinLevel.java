/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.world;

import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Level.class})
public class MixinLevel {
    @Inject(method={"getRainLevel"}, at={@At(value="HEAD")}, cancellable=true)
    private void getRainLevel(float f, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        MixinHelper.getWeatherLevel(callbackInfoReturnable, 0);
    }

    @Inject(method={"getThunderLevel"}, at={@At(value="HEAD")}, cancellable=true)
    private void getThunderLevel(float f, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        MixinHelper.getWeatherLevel(callbackInfoReturnable, 1);
    }

    @Inject(method={"setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z"}, at={@At(value="HEAD")}, cancellable=true)
    private void preBlockChange(BlockPos class_23382, BlockState class_26802, int n, int n2, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onBlockChange(class_23382, class_26802, n, callbackInfoReturnable, -1);
    }

    @Inject(method={"setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z"}, at={@At(value="RETURN")}, cancellable=true)
    private void postBlockChange(BlockPos class_23382, BlockState class_26802, int n, int n2, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onBlockChange(class_23382, class_26802, n, callbackInfoReturnable, 1);
    }
}

