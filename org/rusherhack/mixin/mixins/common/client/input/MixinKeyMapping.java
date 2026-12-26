/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client.input;

import net.minecraft.client.KeyMapping;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={KeyMapping.class})
public class MixinKeyMapping {
    @Redirect(method={"releaseAll"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/KeyMapping;release()V"))
    private static void releaseKey(KeyMapping class_3042) {
        MixinHelper.onReleaseKey(class_3042);
    }

    @Inject(method={"isDown"}, at={@At(value="RETURN")}, cancellable=true)
    private void isKeyMappingDown(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.isKeyMappingDown(callbackInfoReturnable, (KeyMapping)KeyMapping.class.cast(this));
    }
}

