/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.world;

import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeProbe;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={EnvironmentAttributeProbe.class})
public class MixinEnvironmentAttributeProbe {
    @Inject(method={"getValue"}, at={@At(value="RETURN")}, cancellable=true)
    private <Value> void getValue(EnvironmentAttribute<Value> class_121972, float f, CallbackInfoReturnable<Value> callbackInfoReturnable) {
        MixinHelper.getEnvironmentAttribute(class_121972, callbackInfoReturnable);
    }
}

