/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.client;

import net.minecraft.client.Options;
import net.minecraft.client.OptionInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={Options.class})
public interface IMixinOptions {
    @Accessor(value="fov")
    @Mutable
    public void setFov(OptionInstance<Integer> var1);
}

