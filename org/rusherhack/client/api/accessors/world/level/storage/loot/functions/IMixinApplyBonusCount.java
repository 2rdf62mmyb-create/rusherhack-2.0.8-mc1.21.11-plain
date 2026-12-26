/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.world.level.storage.loot.functions;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.core.Holder;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ApplyBonusCount.class})
public interface IMixinApplyBonusCount {
    @Accessor(value="enchantment")
    public Holder<Enchantment> getEnchantment();
}

