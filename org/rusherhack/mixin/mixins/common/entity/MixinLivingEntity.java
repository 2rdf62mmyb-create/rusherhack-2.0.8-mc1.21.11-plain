/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec2;
import net.minecraft.client.Minecraft;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value={LivingEntity.class}, priority=999)
public class MixinLivingEntity {
    @Unique
    private ItemStack rh_useItem;

    @Inject(method={"getCurrentSwingDuration"}, at={@At(value="RETURN")}, cancellable=true)
    private void getSwingSpeed(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
        MixinHelper.getSwingSpeed((LivingEntity)LivingEntity.class.cast(this), callbackInfoReturnable);
    }

    @Inject(method={"completeUsingItem"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/item/ItemStack;finishUsingItem(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;", shift=At.Shift.BEFORE)})
    private void onCompleteUsingItemPre(CallbackInfo callbackInfo) {
        LivingEntity class_13092 = (LivingEntity)LivingEntity.class.cast(this);
        this.rh_useItem = class_13092.method_6030();
        MixinHelper.onCompleteUsingItem(class_13092, this.rh_useItem, -1);
    }

    @Inject(method={"completeUsingItem"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/item/ItemStack;finishUsingItem(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;", shift=At.Shift.AFTER)})
    private void onCompleteUsingItemOn(CallbackInfo callbackInfo) {
        MixinHelper.onCompleteUsingItem((LivingEntity)LivingEntity.class.cast(this), this.rh_useItem, 0);
    }

    @Inject(method={"completeUsingItem"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;stopUsingItem()V", shift=At.Shift.AFTER)})
    private void onCompleteUsingItemPost(CallbackInfo callbackInfo) {
        MixinHelper.onCompleteUsingItem((LivingEntity)LivingEntity.class.cast(this), this.rh_useItem, 1);
    }

    @Inject(method={"isFallFlying"}, at={@At(value="RETURN")}, cancellable=true)
    private void isFallFlying(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.isElytraFlying((LivingEntity)LivingEntity.class.cast(this), callbackInfoReturnable, 0);
    }

    @WrapMethod(method={"jumpFromGround"})
    private void onJumpFromGround(Operation<Void> operation) {
        LivingEntity class_13092 = (LivingEntity)LivingEntity.class.cast(this);
        if (!class_13092.equals((Object)Minecraft.method_1551().player)) {
            operation.call(new Object[0]);
            return;
        }
        Vec2 VanillaAdventureAdvancements = class_13092.method_5802();
        Vec2 MagmaBlock = MixinHelper.onPlayerTravel(VanillaAdventureAdvancements, true, -1);
        class_13092.method_36457(MagmaBlock.x);
        class_13092.method_36456(MagmaBlock.y);
        operation.call(new Object[0]);
        MixinHelper.onPlayerTravel(MagmaBlock, true, 1);
        class_13092.method_36457(VanillaAdventureAdvancements.x);
        class_13092.method_36456(VanillaAdventureAdvancements.y);
    }

    @Inject(method={"spawnItemParticles"}, at={@At(value="HEAD")}, cancellable=true)
    private void spawnItemParticles(ItemStack class_17992, int n, CallbackInfo callbackInfo) {
        MixinHelper.spawnItemParticles(class_17992, callbackInfo);
    }

    @ModifyArgs(method={"checkAutoSpinAttack"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/phys/Vec3;scale(D)Lnet/minecraft/world/phys/Vec3;"), require=0)
    private void modifyTridentCollision(Args args) {
        MixinHelper.modifyTridentCollision(args, (LivingEntity)LivingEntity.class.cast(this));
    }

    @Inject(method={"maxUpStep"}, at={@At(value="RETURN")}, cancellable=true)
    private void onMaxUpStep(CallbackInfoReturnable<Float> callbackInfoReturnable) {
        MixinHelper.getEntityStepHeight((Entity)LivingEntity.class.cast(this), callbackInfoReturnable);
    }
}

