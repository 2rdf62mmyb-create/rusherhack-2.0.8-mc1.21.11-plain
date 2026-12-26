/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.world;

import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.ClipContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ClipContext.class})
public interface IMixinClipContext {
    @Accessor(value="block")
    public ClipContext.class_3960 getBlock();

    @Accessor(value="fluid")
    public ClipContext.class_242 getFluid();

    @Accessor(value="collisionContext")
    public CollisionContext getCollisionContext();
}

