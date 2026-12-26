/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.client;

import net.minecraft.world.phys.Vec2;
import net.minecraft.client.player.ClientInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ClientInput.class})
public interface IMixinClientInput {
    @Accessor(value="moveVector")
    public void setMoveVector(Vec2 var1);
}

