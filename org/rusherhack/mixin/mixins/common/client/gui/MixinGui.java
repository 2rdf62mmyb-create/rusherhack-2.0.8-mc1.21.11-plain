/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client.gui;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.Identifier;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import net.minecraft.client.DeltaTracker;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Gui.class})
public class MixinGui {
    @Shadow
    @Final
    private DebugScreenOverlay debugOverlay;

    @Inject(method={"render"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/Gui;renderBossOverlay(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V", shift=At.Shift.BEFORE)})
    private void onRenderHud(GuiGraphics class_3322, DeltaTracker class_97792, CallbackInfo callbackInfo) {
        MixinHelper.onRender2D(class_3322, class_97792.method_60637(false), 0);
    }

    @Inject(method={"renderTextureOverlay"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderTextureOverlay(GuiGraphics class_3322, Identifier class_29602, float f, CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 0);
    }

    @Inject(method={"renderPortalOverlay"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderPortalOverlay(GuiGraphics class_3322, float f, CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 1);
    }

    @Inject(method={"renderEffects"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderPotionEffects(GuiGraphics class_3322, DeltaTracker class_97792, CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 3);
    }

    @Inject(method={"displayScoreboardSidebar"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderScoreboardSidebar(CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 4);
    }

    @Inject(method={"renderCrosshair"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderCrosshair(CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 5);
    }

    @Inject(method={"renderSlot"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/item/ItemStack;getPopTime()I", shift=At.Shift.BEFORE)}, cancellable=true)
    private void onRenderHotbarSlotItemPre(GuiGraphics class_3322, int n, int n2, DeltaTracker class_97792, Player class_16572, ItemStack class_17992, int n3, CallbackInfo callbackInfo) {
        MixinHelper.onRenderHotbarItem(class_3322, n, n2, class_97792.method_60636(), class_17992, callbackInfo, -1);
    }

    @Inject(method={"renderSlot"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/GuiGraphics;renderItemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;II)V", shift=At.Shift.AFTER)}, cancellable=true)
    private void onRenderHotbarSlotItemPost(GuiGraphics class_3322, int n, int n2, DeltaTracker class_97792, Player class_16572, ItemStack class_17992, int n3, CallbackInfo callbackInfo) {
        MixinHelper.onRenderHotbarItem(class_3322, n, n2, class_97792.method_60636(), class_17992, callbackInfo, 1);
    }

    @WrapOperation(method={"renderChat"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/components/ChatComponent;render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Font;IIIZZ)V")})
    private void onRenderChat(ChatComponent class_3382, GuiGraphics class_3322, Font PackMetadataSection, int n, int n2, int n3, boolean bl, boolean bl2, Operation<Void> operation) {
        operation.call(new Object[]{class_3382, class_3322, MixinHelper.getChatFont(PackMetadataSection), n, n2, n3, bl, bl2});
    }
}

