/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client.gui.screen;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets={"net.minecraft.world.inventory.ArmorSlot"})
public class MixinArmorSlot {
    @Inject(method={"getMaxStackSize"}, at={@At(value="HEAD")}, cancellable=true)
    public void getMaxStackSize(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
        MixinHelper.getMaxInventoryArmorSlotStackSize(callbackInfoReturnable);
    }

    @Inject(method={"mayPlace"}, at={@At(value="HEAD")}, cancellable=true)
    public void mayPlace(ItemStack class_17992, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.mayInteractWithInventoryArmorSlot(callbackInfoReturnable);
    }

    @Inject(method={"mayPickup"}, at={@At(value="HEAD")}, cancellable=true)
    public void mayPickup(Player class_16572, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.mayInteractWithInventoryArmorSlot(callbackInfoReturnable);
    }
}

