/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.client.renderer.state.SkyRenderState;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SkyRenderer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={SkyRenderer.class})
public class MixinSkyRenderer {
    @Inject(method={"extractRenderState"}, at={@At(value="FIELD", target="Lnet/minecraft/client/renderer/state/SkyRenderState;skybox:Lnet/minecraft/world/level/dimension/DimensionType$Skybox;", opcode=181, shift=At.Shift.AFTER)})
    private void extractRenderState(ClientLevel NarrationElementOutput, float f, Camera class_41842, SkyRenderState class_120762, CallbackInfo callbackInfo) {
        if (MixinHelper.shouldUseCustomSky()) {
            class_120762.skybox = DimensionType.class_12326.OVERWORLD;
        }
    }
}

