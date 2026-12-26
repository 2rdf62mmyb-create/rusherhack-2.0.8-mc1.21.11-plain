/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.BlockPos;
import org.rusherhack.mixin.duck.ExtBlockEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value={BlockEntityRenderState.class})
public class MixinBlockEntityRenderState
implements ExtBlockEntityRenderState {
    @Unique
    private BlockPos rusherhack$blockEntityPos = BlockPos.ZERO;
    @Unique
    private float rusherhack$partialTick = 0.0f;

    @Override
    public BlockPos rusherhack$getBlockEntityPos() {
        return this.rusherhack$blockEntityPos;
    }

    @Override
    public void rusherhack$setBlockEntityPos(BlockPos class_23382) {
        this.rusherhack$blockEntityPos = class_23382;
    }

    @Override
    public float rusherhack$getPartialTick() {
        return this.rusherhack$partialTick;
    }

    @Override
    public void rusherhack$setPartialTick(float f) {
        this.rusherhack$partialTick = f;
    }
}

