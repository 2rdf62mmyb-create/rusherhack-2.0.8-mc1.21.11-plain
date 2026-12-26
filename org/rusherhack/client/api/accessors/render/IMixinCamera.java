/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.render;

import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={Camera.class})
public interface IMixinCamera {
    @Invoker(value="setPosition")
    public void invokeSetPosition(double var1, double var3, double var5);

    @Invoker(value="setRotation")
    public void invokeSetRotation(float var1, float var2);
}

