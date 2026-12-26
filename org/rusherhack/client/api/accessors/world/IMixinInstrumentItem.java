/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.world;

import java.util.Optional;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.InstrumentItem;
import net.minecraft.world.item.Instrument;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={InstrumentItem.class})
public interface IMixinInstrumentItem {
    @Invoker(value="getInstrument")
    public Optional<? extends Holder<Instrument>> invokeGetInstrument(ItemStack var1, HolderLookup.class_7874 var2);
}

