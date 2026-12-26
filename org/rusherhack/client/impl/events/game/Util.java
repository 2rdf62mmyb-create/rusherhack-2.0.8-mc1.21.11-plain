/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import org.rusherhack.client.impl.events.game.EventDirectionBlockPos;
import org.rusherhack.core.event.stage.Stage;

public final class Util
extends EventDirectionBlockPos {
    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public Util(BlockPos class_23382, Direction object) {
        Util util = util2;
        Util util2 = object;
        object = util;
        super(class_23382, (Direction)util2);
    }
}

