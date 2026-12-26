/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.world;

import net.minecraft.world.level.chunk.PalettedContainer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={PalettedContainer.class})
public interface IMixinPalettedContainer {
    @Accessor(value="data")
    public PalettedContainer.class_6561<?> getData();
}

