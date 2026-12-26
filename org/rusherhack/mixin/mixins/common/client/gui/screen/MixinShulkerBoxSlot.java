/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client.gui.screen;

import net.minecraft.world.inventory.ShulkerBoxSlot;
import net.minecraft.world.item.ItemStack;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ShulkerBoxSlot.class})
public class MixinShulkerBoxSlot {
    @Inject(method={"mayPlace"}, at={@At(value="HEAD")}, cancellable=true)
    public void mayPlace(ItemStack class_17992, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.mayPlaceInShulkerSlot(callbackInfoReturnable);
    }
}

