/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.gui;

import net.minecraft.world.inventory.MerchantMenu;
import net.minecraft.world.item.trading.Merchant;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={MerchantMenu.class})
public interface IMixinMerchantMenu {
    @Accessor(value="trader")
    public Merchant getTrader();
}

