/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.fabric;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Minecraft.class})
public class MixinMinecraft {
    @Inject(method={"<init>"}, at={@At(value="RETURN")})
    private void preStart(CallbackInfo callbackInfo) {
        System.out.println("FABRIC LOADED");
    }
}

