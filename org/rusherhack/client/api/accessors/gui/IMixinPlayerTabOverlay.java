/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.gui;

import java.util.Comparator;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={PlayerTabOverlay.class})
public interface IMixinPlayerTabOverlay {
    @Accessor(value="PLAYER_COMPARATOR")
    public static Comparator<net.minecraft.client.multiplayer.PlayerInfo> getPlayerComparator() {
        return null;
    }
}

