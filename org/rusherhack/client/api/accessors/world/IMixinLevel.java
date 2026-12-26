/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.world;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.entity.LevelEntityGetter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={Level.class})
public interface IMixinLevel {
    @Accessor(value="rainLevel")
    public float getRainLevel();

    @Accessor(value="thunderLevel")
    public float getThunderLevel();

    @Invoker(value="getEntities")
    public LevelEntityGetter<Entity> getEntities();
}

