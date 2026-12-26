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
import org.rusherhack.client.impl.VectorUtil;

public final class CipherUtil18 {
    @SerializedName(value="identityToken")
    private final String string;
    private static final long longValue = VectorUtil.calcUtil3_2(2483561902343757465L, -6447983899488455008L, MethodHandles.lookup().lookupClass()).calcLong_10(153314908015977L);
    private static final String string_1;

    public CipherUtil18(String string, String object) {
        long l = longValue ^ 0x12AD7F3934C5L;
        CipherUtil18 cipherUtil18 = object2;
        Object object2 = object;
        object = cipherUtil18;
        object();
        ((CipherUtil18)object).string = string_1 + string + ";" + (String)object2;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = longValue ^ 0x3BE2B442785AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00afA\u00f9\u001f)\u000fs2\u009d\u00e3fu\u0080:\u008e\u00b9".getBytes("ISO-8859-1"));
                string_1 = CipherUtil18.calcString_500(byArray3).intern();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String calcString_500(byte[] byArray) {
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

