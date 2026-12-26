/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.gui;

import net.minecraft.world.inventory.ResultContainer;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.AbstractCraftingMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={AbstractCraftingMenu.class})
public interface IMixinAbstractCraftingMenu {
    @Accessor(value="craftSlots")
    public CraftingContainer getCraftSlots();

    @Accessor(value="resultSlots")
    public ResultContainer getResultSlots();
}

