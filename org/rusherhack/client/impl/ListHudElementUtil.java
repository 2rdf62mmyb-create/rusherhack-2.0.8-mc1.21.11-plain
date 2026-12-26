/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.impl.EntitylistHudElement;

public abstract class ListHudElementUtil
extends ListHudElement$ListItem {
    public abstract double getDouble_29();

    public ListHudElementUtil(EntitylistHudElement object) {
        ListHudElementUtil listHudElementUtil = object2;
        Object object2 = object;
        object = listHudElementUtil;
        Object object3 = object2;
        ((ListHudElement$ListItem)object)((ListHudElement)object3, (ListHudElement)object3);
    }
}

