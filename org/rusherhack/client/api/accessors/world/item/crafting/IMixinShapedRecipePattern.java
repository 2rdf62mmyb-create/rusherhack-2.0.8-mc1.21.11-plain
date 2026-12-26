/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.world.item.crafting;

import java.util.Optional;
import net.minecraft.world.item.crafting.ShapedRecipePattern;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ShapedRecipePattern.class})
public interface IMixinShapedRecipePattern {
    @Accessor(value="data")
    public Optional<ShapedRecipePattern.class_8958> getData();
}

