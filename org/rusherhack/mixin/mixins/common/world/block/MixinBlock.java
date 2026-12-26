/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.world.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Block.class})
public class MixinBlock {
    @Inject(method={"shouldRenderFace"}, at={@At(value="HEAD")}, cancellable=true)
    private static void shouldRenderFace(BlockState class_26802, BlockState class_26803, Direction class_23502, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.shouldRenderBlockFace(class_26802, callbackInfoReturnable);
    }

    @Inject(method={"getFriction"}, at={@At(value="RETURN")}, cancellable=true)
    private void getBlockFriction(CallbackInfoReturnable<Float> callbackInfoReturnable) {
        MixinHelper.getBlockFriction((Block)Block.class.cast(this), callbackInfoReturnable);
    }

    @Inject(method={"getSpeedFactor"}, at={@At(value="RETURN")}, cancellable=true)
    private void getBlockSpeedFactor(CallbackInfoReturnable<Float> callbackInfoReturnable) {
        MixinHelper.getBlockSpeedFactor((Block)Block.class.cast(this), callbackInfoReturnable);
    }
}

