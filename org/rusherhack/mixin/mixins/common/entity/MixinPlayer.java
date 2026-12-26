/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Player.class})
public abstract class MixinPlayer {
    @Inject(method={"blockInteractionRange"}, at={@At(value="RETURN")}, cancellable=true)
    private void getBlockInteractionRange(CallbackInfoReturnable<Double> callbackInfoReturnable) {
        callbackInfoReturnable.setReturnValue((Object)MixinHelper.getBlockReach((Double)callbackInfoReturnable.getReturnValue()));
    }

    @Inject(method={"entityInteractionRange"}, at={@At(value="RETURN")}, cancellable=true)
    private void getEntityInteractionRange(CallbackInfoReturnable<Double> callbackInfoReturnable) {
        callbackInfoReturnable.setReturnValue((Object)MixinHelper.getEntityReach((Double)callbackInfoReturnable.getReturnValue()));
    }

    @WrapMethod(method={"travel"})
    private void travel(Vec3 VanillaChestLoot, Operation<Void> operation) {
        Player class_16572 = (Player)Player.class.cast(this);
        if (!class_16572.equals((Object)Minecraft.method_1551().player)) {
            operation.call(new Object[]{VanillaChestLoot});
            return;
        }
        Vec2 VanillaAdventureAdvancements = class_16572.method_5802();
        Vec2 MagmaBlock = MixinHelper.onPlayerTravel(VanillaAdventureAdvancements, false, -1);
        class_16572.method_36457(MagmaBlock.x);
        class_16572.method_36456(MagmaBlock.y);
        operation.call(new Object[]{VanillaChestLoot});
        MixinHelper.onPlayerTravel(MagmaBlock, false, 1);
        class_16572.method_36457(VanillaAdventureAdvancements.x);
        class_16572.method_36456(VanillaAdventureAdvancements.y);
    }

    @Inject(method={"isSecondaryUseActive"}, at={@At(value="RETURN")}, cancellable=true)
    private void isSecondaryUseActive(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.forcePlaceHook((Player)Player.class.cast(this), callbackInfoReturnable);
    }

    @Inject(method={"isPushedByFluid"}, at={@At(value="HEAD")}, cancellable=true)
    private void isPlayerPushedByFluid(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.isPlayerPushedByFluid((Player)Player.class.cast(this), callbackInfoReturnable);
    }
}

