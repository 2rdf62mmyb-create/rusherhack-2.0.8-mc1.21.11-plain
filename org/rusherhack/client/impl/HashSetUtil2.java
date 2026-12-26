/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.HashSet;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.util.Tuple;

public final class HashSetUtil2 {
    public final HashMap<BlockPos, Tuple<VoxelShape, Integer>> hashMap;
    public final HashSet<Block> hashSet;

    private HashSetUtil2() {
        HashSetUtil2 hashSetUtil2 = this;
        this.hashMap = new HashMap();
        HashSetUtil2 hashSetUtil22 = this;
        hashSetUtil2.hashSet = new HashSet();
    }
}

