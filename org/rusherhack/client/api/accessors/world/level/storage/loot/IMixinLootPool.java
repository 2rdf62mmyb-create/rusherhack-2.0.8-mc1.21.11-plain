/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.world.level.storage.loot;

import java.util.List;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={LootPool.class})
public interface IMixinLootPool {
    @Accessor(value="entries")
    public List<LootPoolEntryContainer> getEntries();

    @Accessor(value="conditions")
    public List<LootItemCondition> getConditions();
}

