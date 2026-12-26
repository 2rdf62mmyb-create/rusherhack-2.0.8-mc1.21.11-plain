/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.Pose;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={Entity.class})
public abstract class MixinEntity {
    @Inject(method={"isNoGravity"}, at={@At(value="HEAD")}, cancellable=true)
    private void isNoGravity(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.isNoGravity((Entity)Entity.class.cast(this), callbackInfoReturnable);
    }

    @Shadow
    public abstract int method_5628();

    @Inject(method={"turn"}, at={@At(value="HEAD")}, cancellable=true)
    private void onTurn(double d, double d2, CallbackInfo callbackInfo) {
        Entity class_12972 = (Entity)Entity.class.cast(this);
        MixinHelper.onTurn(class_12972, d, d2, callbackInfo);
    }

    @Inject(method={"push(DDD)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void onPushed(double d, double d2, double d3, CallbackInfo callbackInfo) {
        MixinHelper.onEntityPushed((Entity)Entity.class.cast(this), d, d2, d3, callbackInfo);
    }

    @ModifyVariable(method={"move"}, at=@At(value="HEAD"), argsOnly=true)
    private Vec3 onEntityMove(Vec3 VanillaChestLoot) {
        return MixinHelper.onEntityMove((Entity)Entity.class.cast(this), VanillaChestLoot);
    }

    @Inject(method={"move"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/Entity;collide(Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;")}, locals=LocalCapture.CAPTURE_FAILHARD)
    private void preStep(MoverType class_13132, Vec3 VanillaChestLoot, CallbackInfo callbackInfo) {
        MixinHelper.onEntityStep((Entity)Entity.class.cast(this), 0.0, -1);
    }

    @Inject(method={"move"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/Entity;setPos(Lnet/minecraft/world/phys/Vec3;)V")})
    private void onStep(MoverType class_13132, Vec3 VanillaChestLoot, CallbackInfo callbackInfo, @Local(ordinal=1) Vec3 PlayerWallHeadBlock) {
        MixinHelper.onEntityStep((Entity)Entity.class.cast(this), PlayerWallHeadBlock.y, 0);
    }

    @Inject(method={"move"}, at={@At(value="INVOKE", target="Lnet/minecraft/util/profiling/ProfilerFiller;pop()V", ordinal=0)}, locals=LocalCapture.CAPTURE_FAILHARD)
    private void postStep(MoverType class_13132, Vec3 VanillaChestLoot, CallbackInfo callbackInfo) {
        MixinHelper.onEntityStep((Entity)Entity.class.cast(this), 0.0, 1);
    }

    @Inject(method={"move"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/level/block/Block;updateEntityMovementAfterFallOn(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/world/entity/Entity;)V")})
    private void updateEntityAfterFallOn(MoverType class_13132, Vec3 VanillaChestLoot, CallbackInfo callbackInfo, @Local Block class_22482) {
        MixinHelper.onEntityFallOnBlock((Entity)Entity.class.cast(this), class_22482);
    }

    @Inject(method={"getSharedFlag"}, at={@At(value="HEAD")}, cancellable=true)
    private void isFallFlying(int n, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (n == 7) {
            MixinHelper.isElytraFlying((LivingEntity)LivingEntity.class.cast(this), callbackInfoReturnable, -1);
        }
    }

    @Inject(method={"getPose"}, at={@At(value="RETURN")}, cancellable=true)
    private void getEntityPose(CallbackInfoReturnable<Pose> callbackInfoReturnable) {
        if (((Pose)callbackInfoReturnable.getReturnValue()).equals((Object)Pose.FALL_FLYING)) {
            CallbackInfoReturnable callbackInfoReturnable2 = new CallbackInfoReturnable("dummy", true);
            MixinHelper.isElytraFlying((LivingEntity)LivingEntity.class.cast(this), (CallbackInfoReturnable<Boolean>)callbackInfoReturnable2, -1);
            if (callbackInfoReturnable2.getReturnValue() != null && !((Boolean)callbackInfoReturnable2.getReturnValue()).booleanValue()) {
                callbackInfoReturnable.setReturnValue((Object)Pose.STANDING);
            }
        }
    }

    @Inject(method={"hasPose"}, at={@At(value="RETURN")}, cancellable=true)
    private void hasElytraFlyPose(Pose class_40502, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (class_40502 == Pose.FALL_FLYING) {
            MixinHelper.isElytraFlying((LivingEntity)LivingEntity.class.cast(this), callbackInfoReturnable, -1);
        }
    }
}

