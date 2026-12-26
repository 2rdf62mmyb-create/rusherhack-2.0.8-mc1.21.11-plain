/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.annotations.SerializedName;
import org.rusherhack.client.impl.Util13;

public abstract class Util7 {
    @SerializedName(value="Properties")
    private final Util13 util13;
    @SerializedName(value="TokenType")
    private final String string;
    @SerializedName(value="RelyingParty")
    private final String string_1;

    private Util7(String string, String string2, Util13 object) {
        Util7 util7 = object2;
        Object object2 = object;
        Object object3 = object = util7;
        object();
        ((Util7)object).string_1 = string;
        ((Util7)object3).string = string2;
        ((Util7)object3).util13 = object2;
    }
}

