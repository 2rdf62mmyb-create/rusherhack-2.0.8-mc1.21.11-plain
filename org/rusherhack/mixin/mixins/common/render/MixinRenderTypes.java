/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={RenderTypes.class})
public class MixinRenderTypes {
    @Inject(method={"armorEntityGlint"}, at={@At(value="HEAD")}, cancellable=true)
    private static void armorEntityGlint(CallbackInfoReturnable<RenderType> callbackInfoReturnable) {
        if (MixinHelper.shouldUseStrongGlint()) {
            callbackInfoReturnable.setReturnValue((Object)RenderTypes.method_75997());
        }
    }
}

