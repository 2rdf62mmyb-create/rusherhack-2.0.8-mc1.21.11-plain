/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.client;

import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={KeyMapping.class})
public interface IMixinKeyMapping {
    @Accessor(value="key")
    public InputConstants.class_306 getKey();

    @Invoker(value="release")
    public void invokeReleaseKey();
}

