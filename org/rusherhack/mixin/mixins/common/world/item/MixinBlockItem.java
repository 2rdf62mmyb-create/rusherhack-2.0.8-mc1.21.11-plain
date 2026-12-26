/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.world.item;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.state.BlockState;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={BlockItem.class})
public class MixinBlockItem {
    @Inject(method={"placeBlock"}, at={@At(value="HEAD")}, cancellable=true)
    private void onPlaceBlock(BlockPlaceContext class_17502, BlockState class_26802, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onPlaceBlock(class_17502, class_26802, callbackInfoReturnable);
    }
}

