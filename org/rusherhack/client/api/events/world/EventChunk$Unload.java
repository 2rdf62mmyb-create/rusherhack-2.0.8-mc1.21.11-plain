/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.world;

import net.minecraft.world.level.ChunkPos;
import org.rusherhack.client.api.events.world.EventChunk;

public final class EventChunk$Unload
extends EventChunk {
    public EventChunk$Unload(ChunkPos object) {
        EventChunk$Unload eventChunk$Unload = eventChunk$Unload2;
        EventChunk$Unload eventChunk$Unload2 = object;
        object = eventChunk$Unload;
        super((ChunkPos)eventChunk$Unload2);
    }
}

