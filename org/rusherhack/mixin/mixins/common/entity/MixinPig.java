/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.entity;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Pig.class})
public class MixinPig {
    @Inject(method={"getControllingPassenger"}, at={@At(value="HEAD")}, cancellable=true)
    public void getControllingPassenger(CallbackInfoReturnable<LivingEntity> callbackInfoReturnable) {
        MixinHelper.getPigPassenger((Pig)Pig.class.cast(this), callbackInfoReturnable);
    }

    @Inject(method={"getRiddenInput"}, at={@At(value="HEAD")}, cancellable=true)
    protected void getRiddenInput(Player class_16572, Vec3 VanillaChestLoot, CallbackInfoReturnable<Vec3> callbackInfoReturnable) {
        MixinHelper.getPigInput((Pig)Pig.class.cast(this), callbackInfoReturnable);
    }
}

