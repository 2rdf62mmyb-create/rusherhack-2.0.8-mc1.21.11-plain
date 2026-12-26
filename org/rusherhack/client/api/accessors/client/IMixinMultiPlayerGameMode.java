/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.client;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.prediction.PredictiveAction;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={MultiPlayerGameMode.class})
public interface IMixinMultiPlayerGameMode {
    @Accessor(value="connection")
    public ClientPacketListener getConnection();

    @Accessor(value="destroyBlockPos")
    public BlockPos getDestroyBlockPos();

    @Accessor(value="destroyProgress")
    public float getDestroyProgress();

    @Accessor(value="destroyProgress")
    public void setDestroyProgress(float var1);

    @Accessor(value="destroyDelay")
    public int getDestroyDelay();

    @Accessor(value="destroyDelay")
    public void setDestroyDelay(int var1);

    @Accessor(value="isDestroying")
    public void setIsDestroying(boolean var1);

    @Invoker(value="startPrediction")
    public void invokeStartPrediction(ClientLevel var1, PredictiveAction var2);

    @Invoker(value="ensureHasSentCarriedItem")
    public void invokeEnsureHasSentCarriedItem();

    @Invoker(value="performUseItemOn")
    public InteractionResult invokePerformUseItemOn(LocalPlayer var1, InteractionHand var2, BlockHitResult var3);
}

