/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.world.item;

import java.util.List;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ItemStack.class})
public class MixinItemStack {
    @Inject(method={"getTooltipLines"}, at={@At(value="RETURN")}, cancellable=true)
    private void getItemTooltipLines(Item.class_9635 class_96352, @Nullable Player class_16572, TooltipFlag class_18362, CallbackInfoReturnable<List<Component>> callbackInfoReturnable) {
        MixinHelper.getItemTooltip((ItemStack)ItemStack.class.cast(this), callbackInfoReturnable);
    }
}

