/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api;

import org.rusherhack.client.api.NameFix;

public final class RenameBridge {
    public static Class<?> forName(String string) throws ClassNotFoundException {
        String string2 = NameFix.fix(string);
        try {
            return Class.forName(string2);
        }
        catch (ClassNotFoundException classNotFoundException) {
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < string.length(); ++i) {
                stringBuilder.append(String.format("%04x ", string.charAt(i)));
            }
            System.err.println("[forName-miss] in=" + string + " out=" + string2 + " cp=" + String.valueOf(stringBuilder));
            throw classNotFoundException;
        }
    }

    public static Class<?> forName(String string, boolean bl, ClassLoader classLoader) throws ClassNotFoundException {
        return Class.forName(NameFix.fix(string), bl, classLoader);
    }

    public static Class<?> forName(String string, ClassLoader classLoader) throws ClassNotFoundException {
        return Class.forName(NameFix.fix(string), true, classLoader);
    }
}

