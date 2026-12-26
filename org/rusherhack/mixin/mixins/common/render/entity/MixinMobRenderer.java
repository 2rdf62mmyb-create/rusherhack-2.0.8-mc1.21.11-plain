/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.client.renderer.entity.MobRenderer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={MobRenderer.class})
public class MixinMobRenderer {
    @Inject(method={"shouldShowName(Lnet/minecraft/world/entity/Mob;D)Z"}, at={@At(value="RETURN")}, cancellable=true)
    private void shouldShowName(Mob class_13082, double d, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.shouldShowEntityNametag((Entity)class_13082, callbackInfoReturnable);
    }
}

