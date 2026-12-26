/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.gui;

import net.minecraft.client.gui.screens.inventory.MerchantScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={MerchantScreen.class})
public interface IMixinMerchantScreen {
    @Accessor(value="shopItem")
    public int getShopItem();

    @Accessor(value="shopItem")
    public void setShopItem(int var1);

    @Accessor(value="tradeOfferButtons")
    public MerchantScreen.class_493[] getTradeOfferButtons();

    @Accessor(value="scrollOff")
    public int getScrollOff();
}

