/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.world.phys.AABB;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.Particle;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ParticleEngine.class})
public class MixinParticleEngine {
    @Shadow
    protected ClientLevel level;

    @Inject(method={"createParticle"}, at={@At(value="HEAD")}, cancellable=true)
    public void createParticle(ParticleOptions class_23942, double d, double d2, double d3, double d4, double d5, double d6, CallbackInfoReturnable<Particle> callbackInfoReturnable) {
        MixinHelper.addParticle(class_23942, d, d2, d3, callbackInfoReturnable);
    }

    @Inject(method={"add"}, at={@At(value="HEAD")}, cancellable=true)
    public void add(Particle class_7032, CallbackInfo callbackInfo) {
        AABB InfestedBlock = class_7032.method_3064();
        double d = InfestedBlock.maxX - (InfestedBlock.maxX - InfestedBlock.minX) / 2.0;
        double d2 = InfestedBlock.maxZ - (InfestedBlock.maxZ - InfestedBlock.minZ) / 2.0;
        MixinHelper.addParticle(class_7032, d, InfestedBlock.minY, d2, callbackInfo);
    }
}

