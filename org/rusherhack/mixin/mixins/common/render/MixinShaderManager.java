/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import com.google.common.collect.ImmutableMap;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.Map;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import org.rusherhack.client.impl.render.PipelineManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ShaderManager.class})
public abstract class MixinShaderManager {
    @Inject(method={"prepare(Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)Lnet/minecraft/client/renderer/ShaderManager$Configs;"}, at={@At(value="INVOKE", target="Lcom/google/common/collect/ImmutableMap;builder()Lcom/google/common/collect/ImmutableMap$Builder;", ordinal=1)})
    private void onPrepareShaders(ResourceManager class_33002, ProfilerFiller class_36952, CallbackInfoReturnable<ShaderManager.class_10153> callbackInfoReturnable, @Local ImmutableMap.Builder<ShaderManager.class_10155, String> builder, @Local Map<Identifier, Resource> map) {
    }

    @Inject(method={"apply(Lnet/minecraft/client/renderer/ShaderManager$Configs;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V"}, at={@At(value="RETURN")})
    private void onApplyShaders(ShaderManager.class_10153 class_101532, ResourceManager class_33002, ProfilerFiller class_36952, CallbackInfo callbackInfo) {
        PipelineManager.INSTANCE.compilePipelines();
    }
}

