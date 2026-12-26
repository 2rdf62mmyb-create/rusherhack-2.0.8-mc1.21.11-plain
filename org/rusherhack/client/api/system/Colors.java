/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.system;

import java.awt.Color;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Colors$ColorMode;

public interface Colors {
    public ColorSetting primaryColor();

    public int getRainbowColor(ColorSetting var1, int var2);

    public Color getBlockEntityColor(BlockEntity var1, Colors$ColorMode var2);

    public Color getEntityColor(Entity var1, Colors$ColorMode var2);
}

