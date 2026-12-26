/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.render;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.client.resources.MapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={MapTextureManager.class})
public interface IMixinMapTextureManager {
    @Accessor(value="maps")
    public Int2ObjectMap<MapTextureManager.class_331> getMaps();
}

