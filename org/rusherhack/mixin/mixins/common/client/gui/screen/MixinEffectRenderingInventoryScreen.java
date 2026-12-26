/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client.gui.screen;

import java.util.Collection;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.EffectsInInventory;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={EffectsInInventory.class})
public class MixinEffectRenderingInventoryScreen {
    @Inject(method={"renderEffects"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderInventoryEffects(GuiGraphics class_3322, Collection<MobEffectInstance> collection, int n, int n2, int n3, int n4, int n5, CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 8);
    }
}

