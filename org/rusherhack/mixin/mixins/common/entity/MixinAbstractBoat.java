/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.entity;

import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={AbstractBoat.class})
public class MixinAbstractBoat {
    @Inject(method={"setInput"}, at={@At(value="HEAD")}, cancellable=true)
    private void setInput(boolean bl, boolean bl2, boolean bl3, boolean bl4, CallbackInfo callbackInfo) {
        MixinHelper.setBoatInput((AbstractBoat)AbstractBoat.class.cast(this), bl3, bl4, callbackInfo);
    }
}

