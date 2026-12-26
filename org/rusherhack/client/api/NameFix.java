/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NameFix {
    private static final Map<String, String> MAP = new HashMap<String, String>();
    private static final List<String> KEYS = new ArrayList<String>();

    private static boolean ident(char c) {
        return Character.isLetterOrDigit(c) || c == '_' || c == '$';
    }

    public static String fix(String string) {
        if (string == null || string.length() == 0) {
            return string;
        }
        String string2 = MAP.get(string);
        if (string2 != null) {
            return string2;
        }
        if (string.charAt(0) == '[') {
            int n;
            for (n = 0; n < string.length() && string.charAt(n) == '['; ++n) {
            }
            String string3 = string.substring(n);
            if (string3.length() > 2 && string3.charAt(0) == 'L' && string3.endsWith(";")) {
                String string4 = NameFix.fix(string3.substring(1, string3.length() - 1));
                StringBuilder stringBuilder = new StringBuilder();
                for (int i = 0; i < n; ++i) {
                    stringBuilder.append('[');
                }
                return stringBuilder.append('L').append(string4).append(';').toString();
            }
            return string;
        }
        if (string.indexOf("rusherhack") < 0) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder(string.length() + 16);
        int n = 0;
        while (n < string.length()) {
            boolean bl = n == 0 || !NameFix.ident(string.charAt(n - 1));
            boolean bl2 = false;
            if (bl) {
                for (int i = 0; i < KEYS.size(); ++i) {
                    int n2;
                    String string5 = KEYS.get(i);
                    if (!string.startsWith(string5, n) || (n2 = n + string5.length()) < string.length() && NameFix.ident(string.charAt(n2))) continue;
                    stringBuilder.append(MAP.get(string5));
                    n = n2;
                    bl2 = true;
                    break;
                }
            }
            if (bl2) continue;
            stringBuilder.append(string.charAt(n));
            ++n;
        }
        return stringBuilder.toString();
    }

    static {
        try {
            InputStream inputStream = NameFix.class.getResourceAsStream("/rusherhack-rename.map");
            if (inputStream != null) {
                String string;
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                while ((string = bufferedReader.readLine()) != null) {
                    int n;
                    if ((string = string.trim()).isEmpty() || string.startsWith("#") || (n = string.indexOf(61)) <= 0) continue;
                    String string2 = string.substring(0, n).trim();
                    String string3 = string.substring(n + 1).trim();
                    if (string2.isEmpty() || string3.isEmpty()) continue;
                    MAP.put(string2, string3);
                    String string4 = string2.replace('.', '/');
                    if (string4.equals(string2)) continue;
                    MAP.put(string4, string3.replace('.', '/'));
                }
                bufferedReader.close();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        KEYS.addAll(MAP.keySet());
        Collections.sort(KEYS, new Comparator<String>(){

            @Override
            public int compare(String string, String string2) {
                return string2.length() - string.length();
            }
        });
    }
}

