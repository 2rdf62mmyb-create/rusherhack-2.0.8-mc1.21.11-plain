/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client.input;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Options;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.client.player.ClientInput;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={KeyboardInput.class})
public class MixinKeyboardInput {
    @Shadow
    @Final
    private Options options;

    @WrapMethod(method={"tick"})
    private void tick(Operation<Void> operation) {
        KeyMapping class_3042 = this.options.keyUp;
        KeyMapping EffectCommands = this.options.keyDown;
        KeyMapping FossilFeature = this.options.keyLeft;
        KeyMapping EmoteCommands = this.options.keyRight;
        KeyMapping class_3046 = this.options.keyJump;
        KeyMapping GlowstoneFeature = this.options.keyShift;
        boolean bl = class_3042.method_1434();
        boolean bl2 = EffectCommands.method_1434();
        boolean bl3 = FossilFeature.method_1434();
        boolean bl4 = EmoteCommands.method_1434();
        boolean bl5 = class_3046.method_1434();
        boolean bl6 = GlowstoneFeature.method_1434();
        MixinHelper.onInputTick((ClientInput)KeyboardInput.class.cast(this), 0);
        operation.call(new Object[0]);
        if (class_3042.method_1434() != bl) {
            class_3042.method_23481(bl);
        }
        if (EffectCommands.method_1434() != bl2) {
            EffectCommands.method_23481(bl2);
        }
        if (FossilFeature.method_1434() != bl3) {
            FossilFeature.method_23481(bl3);
        }
        if (EmoteCommands.method_1434() != bl4) {
            EmoteCommands.method_23481(bl4);
        }
        if (class_3046.method_1434() != bl5) {
            class_3046.method_23481(bl5);
        }
        if (GlowstoneFeature.method_1434() != bl6) {
            GlowstoneFeature.method_23481(bl6);
        }
    }
}

