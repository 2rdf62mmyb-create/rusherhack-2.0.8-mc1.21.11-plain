/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.world.block;

import net.minecraft.world.level.BlockGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={BlockBehaviour.class_4971.class})
public abstract class MixinBlockBehaviorState$BlockStateBase {
    @Inject(method={"getShadeBrightness"}, at={@At(value="HEAD")}, cancellable=true)
    private void getShadeBrightness(BlockGetter class_19222, BlockPos class_23382, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        MixinHelper.getBlockShadeBrightness(callbackInfoReturnable);
    }

    @Inject(method={"canOcclude"}, at={@At(value="HEAD")}, cancellable=true)
    private void canOcclude(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.canOccludeBlock(callbackInfoReturnable);
    }

    @Shadow
    protected abstract BlockState method_26233();

    @Inject(method={"getCollisionShape(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/shapes/CollisionContext;)Lnet/minecraft/world/phys/shapes/VoxelShape;"}, at={@At(value="RETURN")}, cancellable=true)
    private void getBlockCollisionShape(BlockGetter class_19222, BlockPos class_23382, CollisionContext class_37262, CallbackInfoReturnable<VoxelShape> callbackInfoReturnable) {
        MixinHelper.getBlockCollisionShape(class_23382, this.method_26233(), class_37262, callbackInfoReturnable);
    }
}

