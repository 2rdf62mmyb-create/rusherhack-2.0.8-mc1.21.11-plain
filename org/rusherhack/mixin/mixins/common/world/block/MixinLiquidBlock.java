/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.world.block;

import net.minecraft.world.level.BlockGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={LiquidBlock.class})
public class MixinLiquidBlock {
    @Inject(method={"getShape"}, at={@At(value="HEAD")}, cancellable=true)
    private void getShape(BlockState class_26802, BlockGetter class_19222, BlockPos class_23382, CollisionContext class_37262, CallbackInfoReturnable<VoxelShape> callbackInfoReturnable) {
        MixinHelper.getLiquidBlockShape(class_26802, class_19222, class_23382, class_37262, callbackInfoReturnable);
    }
}

