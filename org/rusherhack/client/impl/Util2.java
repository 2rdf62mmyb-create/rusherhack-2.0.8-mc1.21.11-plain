/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.IToggleableUtil;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IClickable;

public final class Util2
extends IToggleableUtil {
    public Util2(PanelBase<?> panelBase, HudElement iClickable) {
        Util2 util2 = iClickable2;
        IClickable iClickable2 = iClickable;
        iClickable = util2;
        super(panelBase, (IFeature)((Object)iClickable2));
    }
}

