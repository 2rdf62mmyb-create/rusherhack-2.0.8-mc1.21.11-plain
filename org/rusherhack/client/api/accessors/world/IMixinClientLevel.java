/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.world;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={ClientLevel.class})
public interface IMixinClientLevel {
    @Invoker(value="getBlockStatePredictionHandler")
    public BlockStatePredictionHandler invokeGetBlockStatePredictionHandler();
}

