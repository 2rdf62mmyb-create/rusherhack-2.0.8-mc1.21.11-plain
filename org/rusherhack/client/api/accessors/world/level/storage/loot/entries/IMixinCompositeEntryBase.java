/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.world.level.storage.loot.entries;

import java.util.List;
import net.minecraft.world.level.storage.loot.entries.CompositeEntryBase;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={CompositeEntryBase.class})
public interface IMixinCompositeEntryBase {
    @Accessor(value="children")
    public List<LootPoolEntryContainer> getChildren();
}

