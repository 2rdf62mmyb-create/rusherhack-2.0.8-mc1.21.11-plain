/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client;

import net.minecraft.client.Options;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Options.class})
public class MixinOptions {
    @Inject(method={"<init>"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/Options;load()V", shift=At.Shift.BEFORE)})
    private void init(CallbackInfo callbackInfo) {
        MixinHelper.initOptions((Options)Options.class.cast(this));
    }
}

