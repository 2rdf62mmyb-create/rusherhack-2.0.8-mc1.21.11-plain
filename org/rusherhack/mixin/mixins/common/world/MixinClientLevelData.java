/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.world;

import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ClientLevel.class_5271.class})
public class MixinClientLevelData {
    @Inject(method={"getDayTime"}, at={@At(value="RETURN")}, cancellable=true)
    private void getDayTime(CallbackInfoReturnable<Long> callbackInfoReturnable) {
        MixinHelper.getDayTime(callbackInfoReturnable);
    }
}

