/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.render;

import java.util.List;
import com.mojang.blaze3d.vertex.PoseStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={PoseStack.class})
public interface IMixinPoseStack {
    @Accessor(value="poses")
    public List<PoseStack.class_4665> getPoseStack();

    @Accessor(value="poses")
    @Mutable
    public void setPoseStack(List<PoseStack.class_4665> var1);
}

