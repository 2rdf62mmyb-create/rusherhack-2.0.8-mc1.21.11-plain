/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.duck;

import net.minecraft.core.BlockPos;

public interface ExtBlockEntityRenderState {
    public void rusherhack$setBlockEntityPos(BlockPos var1);

    public float rusherhack$getPartialTick();

    public BlockPos rusherhack$getBlockEntityPos();

    public void rusherhack$setPartialTick(float var1);
}

