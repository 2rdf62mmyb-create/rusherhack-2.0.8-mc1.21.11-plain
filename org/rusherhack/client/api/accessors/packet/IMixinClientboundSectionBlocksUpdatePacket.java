/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.packet;

import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.core.SectionPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ClientboundSectionBlocksUpdatePacket.class})
public interface IMixinClientboundSectionBlocksUpdatePacket {
    @Accessor(value="sectionPos")
    public SectionPos getSectionPos();
}

