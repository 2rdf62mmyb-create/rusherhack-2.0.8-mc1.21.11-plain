/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client;

import net.minecraft.client.main.Main;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Main.class})
public class MixinMain {
    @Inject(method={"main"}, at={@At(value="HEAD")}, remap=false)
    private static void preMain(CallbackInfo callbackInfo) {
        if (!"Linux".toLowerCase().contains("mac")) {
        }
    }
}

