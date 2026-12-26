/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.world;

import com.llamalad7.mixinextras.sugar.Local;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.protocol.game.ClientboundLevelChunkPacketData;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ClientChunkCache.class})
public class MixinClientChunkCache {
    @Shadow
    @Final
    ClientLevel level;

    @Inject(method={"replaceWithPacketData"}, at={@At(value="HEAD")})
    private void preLoadChunk(int n, int n2, FriendlyByteBuf class_25402, Map<Heightmap.class_2903, long[]> map, Consumer<ClientboundLevelChunkPacketData.class_6605> consumer, CallbackInfoReturnable<LevelChunk> callbackInfoReturnable) {
        MixinHelper.onLoadChunk(n, n2, this.level.method_8497(n, n2), callbackInfoReturnable, -1);
    }

    @Inject(method={"replaceWithPacketData"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/ClientLevel;onChunkLoaded(Lnet/minecraft/world/level/ChunkPos;)V", shift=At.Shift.BEFORE)})
    private void onLoadChunk(int n, int n2, FriendlyByteBuf class_25402, Map<Heightmap.class_2903, long[]> map, Consumer<ClientboundLevelChunkPacketData.class_6605> consumer, CallbackInfoReturnable<LevelChunk> callbackInfoReturnable, @Local LevelChunk class_28182) {
        MixinHelper.onLoadChunk(n, n2, class_28182, callbackInfoReturnable, 0);
    }

    @Inject(method={"replaceWithPacketData"}, at={@At(value="RETURN")})
    private void postLoadChunk(int n, int n2, FriendlyByteBuf class_25402, Map<Heightmap.class_2903, long[]> map, Consumer<ClientboundLevelChunkPacketData.class_6605> consumer, CallbackInfoReturnable<LevelChunk> callbackInfoReturnable) {
        MixinHelper.onLoadChunk(n, n2, this.level.method_8497(n, n2), callbackInfoReturnable, 1);
    }

    @Inject(method={"drop"}, at={@At(value="RETURN")})
    private void postUnloadChunk(ChunkPos class_19232, CallbackInfo callbackInfo) {
        MixinHelper.onUnloadChunk(class_19232.x, class_19232.z, callbackInfo);
    }
}

