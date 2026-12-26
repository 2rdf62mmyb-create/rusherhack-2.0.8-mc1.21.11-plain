/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.system;

import java.util.HashMap;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.rusherhack.client.api.system.IChunkProcessor$Processee;

public interface IChunkProcessor {
    public void reloadChunks();

    public void registerProcessee(IChunkProcessor$Processee var1);

    public void scanChunk(ChunkPos var1, Predicate<BlockState> var2, Consumer<HashMap<BlockPos, BlockState>> var3);
}

