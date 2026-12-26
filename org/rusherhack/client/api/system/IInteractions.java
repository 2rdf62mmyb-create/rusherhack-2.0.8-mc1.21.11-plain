/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.system;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public interface IInteractions {
    public boolean useBlock(BlockPos var1, InteractionHand var2, boolean var3, boolean var4);

    @Nullable
    public BlockHitResult getBlockHitResult(BlockPos var1, boolean var2, boolean var3, double var4);

    public boolean useBlock(BlockHitResult var1, InteractionHand var2, boolean var3);

    public boolean placeBlock(BlockPos var1, InteractionHand var2, boolean var3);

    public boolean useEntity(Entity var1, InteractionHand var2);

    @Nullable
    public BlockHitResult getBlockPlaceHitResult(BlockPos var1, boolean var2, boolean var3, double var4);
}

