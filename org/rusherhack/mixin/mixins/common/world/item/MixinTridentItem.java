/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.world.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.level.Level;
import net.minecraft.client.Minecraft;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={TridentItem.class})
public class MixinTridentItem {
    @Unique
    private boolean rusherhack$oldInWater;

    @Inject(method={"use"}, at={@At(value="HEAD")})
    private void preUseTrident(Level class_19372, Player class_16572, InteractionHand class_12682, CallbackInfoReturnable<InteractionResult> callbackInfoReturnable) {
        if (class_16572 != Minecraft.method_1551().player) {
            return;
        }
        this.rusherhack$oldInWater = class_16572.method_5799();
        if (MixinHelper.shouldTridentBoost()) {
            IMixinEntity iMixinEntity = (IMixinEntity)class_16572;
            iMixinEntity.setTouchingWater(true);
        }
    }

    @Inject(method={"use"}, at={@At(value="RETURN")})
    private void postUseTrident(Level class_19372, Player class_16572, InteractionHand class_12682, CallbackInfoReturnable<InteractionResult> callbackInfoReturnable) {
        if (class_16572 != Minecraft.method_1551().player) {
            return;
        }
        IMixinEntity iMixinEntity = (IMixinEntity)class_16572;
        iMixinEntity.setTouchingWater(this.rusherhack$oldInWater);
    }

    @Inject(method={"releaseUsing"}, at={@At(value="HEAD")})
    private void preReleaseUsingTrident(ItemStack class_17992, Level class_19372, LivingEntity class_13092, int n, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (class_13092 != Minecraft.method_1551().player) {
            return;
        }
        this.rusherhack$oldInWater = class_13092.method_5799();
        if (MixinHelper.shouldTridentBoost()) {
            IMixinEntity iMixinEntity = (IMixinEntity)class_13092;
            iMixinEntity.setTouchingWater(true);
        }
    }

    @Inject(method={"releaseUsing"}, at={@At(value="RETURN")})
    private void postReleaseUsingTrident(ItemStack class_17992, Level class_19372, LivingEntity class_13092, int n, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (class_13092 != Minecraft.method_1551().player) {
            return;
        }
        IMixinEntity iMixinEntity = (IMixinEntity)class_13092;
        iMixinEntity.setTouchingWater(this.rusherhack$oldInWater);
    }

    @ModifyVariable(method={"releaseUsing"}, at=@At(value="HEAD"), ordinal=0, argsOnly=true)
    private int modifyTimeCharged(int n) {
        if (MixinHelper.shouldInstantTrident()) {
            return 0;
        }
        return n;
    }
}

