/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render.blaze3d;

import com.mojang.blaze3d.platform.FramerateLimitTracker;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={FramerateLimitTracker.class})
public class MixinFramerateLimitTracker {
    @Inject(method={"getFramerateLimit"}, at={@At(value="HEAD")}, cancellable=true)
    private void getFramerateLimit(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
        MixinHelper.getFramerateLimit(callbackInfoReturnable);
    }
}

