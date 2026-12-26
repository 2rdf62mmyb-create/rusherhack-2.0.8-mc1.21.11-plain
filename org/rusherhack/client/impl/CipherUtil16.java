/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.annotations.SerializedName;
import java.lang.invoke.MethodHandles;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.Util13;
import org.rusherhack.client.impl.VectorUtil;

public final class CipherUtil16
extends Util13 {
    @SerializedName(value="SandboxId")
    private final String string;
    @SerializedName(value="UserTokens")
    private final String[] listOfString;
    private static final long longValue = VectorUtil.calcUtil3_2(-6672774216228958667L, -9195799770089464279L, MethodHandles.lookup().lookupClass()).calcLong_10(180223270774566L);
    private static final String string_1;

    public CipherUtil16(String object) {
        long l = longValue ^ 0x5DA5C022836FL;
        CipherUtil16 cipherUtil16 = object2;
        Object object2 = object;
        object = cipherUtil16;
        ((Util13)object)();
        String[] stringArray = new String[5 >> 2];
        stringArray[5 >> 3] = object2;
        ((CipherUtil16)object).listOfString = stringArray;
        ((CipherUtil16)object).string = string_1;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = longValue ^ 0x40E67609D28AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00b4\u00ea\u0092\u00ce\u00a8\u0093\u00f1\u0014".getBytes("ISO-8859-1"));
                string_1 = CipherUtil16.calcString_478(byArray3).intern();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String calcString_478(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

