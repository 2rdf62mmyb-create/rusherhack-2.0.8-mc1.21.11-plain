/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.render;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.server.level.BlockDestructionProgress;
import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={LevelRenderer.class})
public interface IMixinLevelRenderer {
    @Accessor(value="destroyingBlocks")
    public Int2ObjectMap<BlockDestructionProgress> getDestroyingBlocks();
}

