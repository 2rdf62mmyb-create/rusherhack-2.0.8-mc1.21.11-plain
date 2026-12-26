/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.CustomFont;
import org.rusherhack.core.feature.IFeature;

public final class ModuleCommandUtil5
extends ModuleCommand {
    public ModuleCommandUtil5(CustomFont customFont, IModule iFeature) {
        ModuleCommandUtil5 moduleCommandUtil5 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = moduleCommandUtil5;
        super((IModule)iFeature2);
    }

    @Override
    public boolean isHidden() {
        return (2 & 5) != 0;
    }
}

