/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.client.gui.font.glyphs.BakedGlyph;
import net.minecraft.client.gui.font.FontSet;
import org.rusherhack.mixin.util.ControlCharacterGlyph;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={FontSet.class_11641.class})
public class MixinFontSet$Source {
    @Inject(method={"getGlyph"}, at={@At(value="HEAD")}, cancellable=true)
    private void getCharacterGlyph(int n, CallbackInfoReturnable<BakedGlyph> callbackInfoReturnable) {
        if (n == 9 || n == 13) {
            callbackInfoReturnable.setReturnValue((Object)ControlCharacterGlyph.INSTANCE);
        }
    }
}

