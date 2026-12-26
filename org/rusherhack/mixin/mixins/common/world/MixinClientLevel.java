/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.world;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.renderer.EndFlashState;
import net.minecraft.world.entity.Entity;
import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={ClientLevel.class})
public class MixinClientLevel {
    @Inject(method={"disconnect"}, at={@At(value="HEAD")})
    private void onDisconnect(CallbackInfo callbackInfo) {
        MixinHelper.onDisconnect(1, callbackInfo);
    }

    @Inject(method={"addEntity"}, at={@At(value="HEAD")}, cancellable=true)
    private void preAddEntity(Entity class_12972, CallbackInfo callbackInfo) {
        MixinHelper.onEntityAdd(class_12972.method_5628(), class_12972, callbackInfo, -1);
    }

    @Inject(method={"addEntity"}, at={@At(value="RETURN")}, cancellable=true)
    private void postAddEntity(Entity class_12972, CallbackInfo callbackInfo) {
        MixinHelper.onEntityAdd(class_12972.method_5628(), class_12972, callbackInfo, 1);
    }

    @Inject(method={"removeEntity"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/Entity;setRemoved(Lnet/minecraft/world/entity/Entity$RemovalReason;)V", shift=At.Shift.BEFORE)}, cancellable=true, locals=LocalCapture.CAPTURE_FAILSOFT)
    private void preRemoveEntity(int n, Entity.class_5529 class_55292, CallbackInfo callbackInfo, Entity class_12972) {
        MixinHelper.onEntityRemove(class_12972, class_55292, callbackInfo, -1);
    }

    @Inject(method={"removeEntity"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/Entity;onClientRemoval()V", shift=At.Shift.AFTER)}, cancellable=true, locals=LocalCapture.CAPTURE_FAILSOFT)
    private void postRemoveEntity(int n, Entity.class_5529 class_55292, CallbackInfo callbackInfo, Entity class_12972) {
        MixinHelper.onEntityRemove(class_12972, class_55292, callbackInfo, 1);
    }

    @ModifyReturnValue(method={"endFlashState"}, at={@At(value="RETURN")})
    private EndFlashState getEndFlash(EndFlashState class_117432) {
        return MixinHelper.getEndFlashState(class_117432);
    }

    @ModifyExpressionValue(method={"tick"}, at={@At(value="FIELD", target="Lnet/minecraft/client/multiplayer/ClientLevel;endFlashState:Lnet/minecraft/client/renderer/EndFlashState;", opcode=180)})
    private EndFlashState tickEndFlash(EndFlashState class_117432) {
        return MixinHelper.getEndFlashState(class_117432);
    }
}

