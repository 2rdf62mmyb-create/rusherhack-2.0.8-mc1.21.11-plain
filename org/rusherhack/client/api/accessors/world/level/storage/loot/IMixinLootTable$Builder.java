/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.world.level.storage.loot;

import com.google.common.collect.ImmutableList;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.LootPool;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={LootTable.class_53.class})
public interface IMixinLootTable$Builder {
    @Accessor(value="pools")
    public ImmutableList.Builder<LootPool> getPools();

    @Accessor(value="functions")
    public ImmutableList.Builder<LootItemFunction> getFunctions();
}

