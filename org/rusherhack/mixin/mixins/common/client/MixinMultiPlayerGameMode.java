/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={MultiPlayerGameMode.class})
public class MixinMultiPlayerGameMode {
    @Inject(method={"performUseItemOn"}, at={@At(value="HEAD")})
    private void preInteract(LocalPlayer class_7462, InteractionHand class_12682, BlockHitResult class_39652, CallbackInfoReturnable<InteractionResult> callbackInfoReturnable) {
        MixinHelper.forcePlaceItemHook(class_7462, class_12682);
    }

    @WrapOperation(method={"performUseItemOn"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/item/ItemStack;useOn(Lnet/minecraft/world/item/context/UseOnContext;)Lnet/minecraft/world/InteractionResult;", ordinal=1)})
    private InteractionResult onBlockPlacePrediction(ItemStack class_17992, UseOnContext class_18382, Operation<InteractionResult> operation, @Local(argsOnly=true) BlockHitResult class_39652) {
        InteractionResult class_12692 = (InteractionResult)operation.call(new Object[]{class_17992, class_18382});
        MixinHelper.onBlockPlacePacket(class_18382.method_20287(), class_39652, class_12692);
        return class_12692;
    }

    @Inject(method={"destroyBlock"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/level/block/Block;playerWillDestroy(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/entity/player/Player;)Lnet/minecraft/world/level/block/state/BlockState;", shift=At.Shift.AFTER)})
    private void onDestroyBlock(BlockPos class_23382, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onDestroyBlock(class_23382, callbackInfoReturnable);
    }

    @Inject(method={"attack"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V", shift=At.Shift.BEFORE)}, cancellable=true)
    private void preAttack(Player class_16572, Entity class_12972, CallbackInfo callbackInfo) {
        MixinHelper.onAttack(class_16572, class_12972, callbackInfo, -1);
    }

    @Inject(method={"attack"}, at={@At(value="RETURN")}, cancellable=true)
    private void postAttack(Player class_16572, Entity class_12972, CallbackInfo callbackInfo) {
        MixinHelper.onAttack(class_16572, class_12972, callbackInfo, 1);
    }

    @Inject(method={"interact"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V", shift=At.Shift.BEFORE)}, cancellable=true)
    private void preInteract(Player class_16572, Entity class_12972, InteractionHand class_12682, CallbackInfoReturnable<InteractionResult> callbackInfoReturnable) {
        MixinHelper.onInteract(class_16572, class_12972, null, class_12682, callbackInfoReturnable, -1);
    }

    @Inject(method={"interact"}, at={@At(value="RETURN")}, cancellable=true)
    private void postInteract(Player class_16572, Entity class_12972, InteractionHand class_12682, CallbackInfoReturnable<InteractionResult> callbackInfoReturnable) {
        MixinHelper.onInteract(class_16572, class_12972, null, class_12682, callbackInfoReturnable, 1);
    }

    @Inject(method={"interactAt"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V", shift=At.Shift.BEFORE)}, cancellable=true)
    private void preInteractAt(Player class_16572, Entity class_12972, EntityHitResult class_39662, InteractionHand class_12682, CallbackInfoReturnable<InteractionResult> callbackInfoReturnable) {
        MixinHelper.onInteract(class_16572, class_12972, class_39662, class_12682, callbackInfoReturnable, -1);
    }

    @Inject(method={"interactAt"}, at={@At(value="RETURN")}, cancellable=true)
    private void postInteractAt(Player class_16572, Entity class_12972, EntityHitResult class_39662, InteractionHand class_12682, CallbackInfoReturnable<InteractionResult> callbackInfoReturnable) {
        MixinHelper.onInteract(class_16572, class_12972, class_39662, class_12682, callbackInfoReturnable, 1);
    }

    @Inject(method={"startDestroyBlock"}, at={@At(value="HEAD")}, cancellable=true)
    public void preStartDestroyBlock(BlockPos class_23382, Direction class_23502, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onHitBlock(class_23382, class_23502, callbackInfoReturnable, -1);
    }

    @Inject(method={"startDestroyBlock"}, at={@At(value="RETURN")})
    public void postStartDestroyBlock(BlockPos class_23382, Direction class_23502, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onHitBlock(class_23382, class_23502, callbackInfoReturnable, 1);
    }

    @Inject(method={"continueDestroyBlock"}, at={@At(value="HEAD")}, cancellable=true)
    private void preContinueDestroyBlock(BlockPos class_23382, Direction class_23502, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onDamageBlock(class_23382, class_23502, callbackInfoReturnable, -1);
    }

    @Inject(method={"continueDestroyBlock"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/tutorial/Tutorial;onDestroyBlock(Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;F)V", shift=At.Shift.BEFORE, ordinal=1)}, locals=LocalCapture.CAPTURE_FAILHARD)
    private void onContinueDestroyBlock(BlockPos class_23382, Direction class_23502, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onDamageBlock(class_23382, class_23502, callbackInfoReturnable, 0);
    }

    @Inject(method={"continueDestroyBlock"}, at={@At(value="RETURN")})
    private void postContinueDestroyBlock(BlockPos class_23382, Direction class_23502, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onDamageBlock(class_23382, class_23502, callbackInfoReturnable, 1);
    }

    @Inject(method={"stopDestroyBlock"}, at={@At(value="HEAD")}, cancellable=true)
    private void onStopDestroyBlock(CallbackInfo callbackInfo) {
        MixinHelper.onStopDestroyBlock(callbackInfo);
    }

    @Inject(method={"releaseUsingItem"}, at={@At(value="HEAD")}, cancellable=true)
    public void releaseUsingItem(Player class_16572, CallbackInfo callbackInfo) {
        MixinHelper.onReleaseUseItem(callbackInfo);
    }
}

