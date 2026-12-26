/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.entity;

import net.minecraft.world.entity.Mob;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Mob.class})
public class MixinMob {
    @Inject(method={"isSaddled"}, at={@At(value="HEAD")}, cancellable=true)
    public void isSaddled(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.isMobSaddled(callbackInfoReturnable);
    }
}

