/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.MessageDigest;
import java.security.spec.KeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.apache.commons.codec.binary.Base64;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil7 {
    private static Cipher cipher;
    private static KeySpec keySpec;
    public static final String CONST_4167;
    private static final String CONST_4168;
    private static final String CONST_4169;
    private static byte[] listOfByte;
    private static final String CONST_4171;
    private static SecretKey secretKey;
    private static SecretKeyFactory secretKeyFactory;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public static String calcString_1156(String string) {
        long l = longValue ^ 0x5180170AC124L;
        long cfr_ignored_0 = 0x3DB583B77E3EB169L ^ l;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        messageDigest.update(string.getBytes(StandardCharsets.ISO_8859_1), 3 ^ 3, string.length());
        return CipherUtil7.calcString_1157(messageDigest.digest());
    }

    /*
     * Unable to fully structure code
     */
    static {
        block23: {
            block22: {
                block21: {
                    block20: {
                        CipherUtil7.longValue = VectorUtil.calcUtil3_2(-4381567173428577888L, 9129954583212871967L, MethodHandles.lookup().lookupClass()).calcLong_10(165394199703307L);
                        var20 = CipherUtil7.longValue ^ 53283786510371L;
                        CipherUtil7.listOfObject = new Object[53];
                        CipherUtil7.listOfString_2 = new String[53];
                        CipherUtil7.doVoid_1115();
                        CipherUtil7.map = new HashMap<K, V>(13);
                        var11_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            v2 = v2;
                            v2[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[9];
                        var16_4 = 0;
                        var15_5 = "#\u00fa\u00f1\"o\n\u00fc\u00a7\u0083w\u00c2Q\u0083\u0095\u00e4\u009a\u00a0\u00e8\u00dc\u00be\u009e\u0017\u00d3\u00f3\u00fe\u00b8\u00e9\u00ee\u00c9 \u0083\u00e0\u00a8\u0004\u00a9R\u00e8>\u00e4f\u00e3\u00c3}\u00a8$\u00fc\u00de\u0094\u0010\u00f8\u009f\u00b9\u0095KO\u00efO#\u00db\u0013%\u0098\u00cd}\u00ad\u0010\u000f\u00c3\u0090`\u00dd^\u00f9\u00b3\u0084\u00b8s\u0097\u00b3\u00e5\u00f2\u00b20\u000f0\u0086<\u00851+r\u00a5S\bm\u001f\u0092H@\u008ejq\u00b9\u0004\u00b1\u00ddb9\u008fl\u0002\u00bdk=\u00f9/=u\u00b1S\f\u00f4n\u0014W\u00ee\u0011\u00b8\u0087*\u00ea\u0010hp\u00e3\u00c4\"-\u00ccU.n\u0082Z\u00c9w8b\u0010C:\u00903\u00c7\u00e5\u0085,v\u009e\u0003\u0084Epz5\u0010(\u0010&\u00bes\u00ad\u00e5\u0016\u0087\u00b6\f5\u000e\u00d9gM";
                        var17_6 = "#\u00fa\u00f1\"o\n\u00fc\u00a7\u0083w\u00c2Q\u0083\u0095\u00e4\u009a\u00a0\u00e8\u00dc\u00be\u009e\u0017\u00d3\u00f3\u00fe\u00b8\u00e9\u00ee\u00c9 \u0083\u00e0\u00a8\u0004\u00a9R\u00e8>\u00e4f\u00e3\u00c3}\u00a8$\u00fc\u00de\u0094\u0010\u00f8\u009f\u00b9\u0095KO\u00efO#\u00db\u0013%\u0098\u00cd}\u00ad\u0010\u000f\u00c3\u0090`\u00dd^\u00f9\u00b3\u0084\u00b8s\u0097\u00b3\u00e5\u00f2\u00b20\u000f0\u0086<\u00851+r\u00a5S\bm\u001f\u0092H@\u008ejq\u00b9\u0004\u00b1\u00ddb9\u008fl\u0002\u00bdk=\u00f9/=u\u00b1S\f\u00f4n\u0014W\u00ee\u0011\u00b8\u0087*\u00ea\u0010hp\u00e3\u00c4\"-\u00ccU.n\u0082Z\u00c9w8b\u0010C:\u00903\u00c7\u00e5\u0085,v\u009e\u0003\u0084Epz5\u0010(\u0010&\u00bes\u00ad\u00e5\u0016\u0087\u00b6\f5\u000e\u00d9gM".length();
                        var14_7 = 48;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block20;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = CipherUtil7.calcString_1160(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0096\u00bff6\u0094\u00ddvv\u001f\u00fe{F\u009b\u00bf\u00bb\u00fa\u0010\u00c0}\u0095\u00fe\u00fap\u00f8$u\u0095\u00a6\u00f0\u00efXk\u001f";
                            var17_6 = "\u0096\u00bff6\u0094\u00ddvv\u001f\u00fe{F\u009b\u00bf\u00bb\u00fa\u0010\u00c0}\u0095\u00fe\u00fap\u00f8$u\u0095\u00a6\u00f0\u00efXk\u001f".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block20;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = CipherUtil7.calcString_1160(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block21;
                            break;
                        }
                    }
                    var19_9 = var11_1.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                CipherUtil7.listOfString = var18_3;
                CipherUtil7.listOfString_1 = new String[9];
                591760080478585432L ^ var20;
                CipherUtil7.CONST_4169 = "DESede";
                591760080478585432L ^ var20;
                CipherUtil7.CONST_4167 = "DESede";
                3136110274035892735L ^ var20;
                CipherUtil7.CONST_4168 = "ThisIstesttaThisIstestta";
                436592092891840755L ^ var20;
                CipherUtil7.CONST_4171 = "UTF8";
                CipherUtil7.map_1 = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[6];
                var3_13 = 0;
                var4_14 = "- \u008d\u00d0co\u0004O\u00df\u00d4\u001a\u0085OA4\u00bb\u00cf\u0006=\u0088\u00ea\u00dd \u0085w\u00cd\u00c0\u00b9\u009e\u0089\u00e6s";
                var5_15 = "- \u008d\u00d0co\u0004O\u00df\u00d4\u001a\u0085OA4\u00bb\u00cf\u0006=\u0088\u00ea\u00dd \u0085w\u00cd\u00c0\u00b9\u009e\u0089\u00e6s".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block22;
                    break;
                }
lbl97:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\f\u00bfJv\u00bc\u00b4\u00f5dM\u0081v\u00bf\u00ed\u0006V\u00ef";
                    var5_15 = "\f\u00bfJv\u00bc\u00b4\u00f5dM\u0081v\u00bf\u00ed\u0006V\u00ef".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block22;
                        break;
                    }
                    break;
                }
lbl110:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block23;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl123:
                // 1 sources

                ** continue;
            }
        }
        CipherUtil7.listOfLong = var6_12;
        CipherUtil7.listOfInteger = new Integer[6];
        try {
            2642931768793534448L ^ var20;
            5409029487244523652L ^ var20;
            CipherUtil7.listOfByte = "ThisIstesttaThisIstestta".getBytes("UTF8");
            CipherUtil7.keySpec = new DESedeKeySpec(CipherUtil7.listOfByte);
            8434786129156861484L ^ var20;
            CipherUtil7.secretKeyFactory = SecretKeyFactory.getInstance("DESede");
            1418413906877898281L ^ var20;
            CipherUtil7.cipher = Cipher.getInstance("DESede");
            CipherUtil7.secretKey = CipherUtil7.secretKeyFactory.generateSecret(CipherUtil7.keySpec);
        }
        catch (Throwable var22_20) {
            CipherUtil7.listOfString[2] = "\u009b\u00e8\u00f2Ja)s\u00a0";
            CipherUtil7.listOfString[3] = "\u00be\"^no9\u00acNT\u00d2\u00b0\u00d4($L'q\u00e4\r22T\u00e3:L0}J\u00ad*\u00ea+";
            CipherUtil7.listOfString[5] = "\u0086\u00f9\u00f0\u0094~\u0098w\u00a6";
            CipherUtil7.listOfString_2[5] = "java/lang/Integer";
            CipherUtil7.listOfString_2[7] = "java/lang/Void";
            CipherUtil7.listOfString_2[27] = "java/lang/Character";
        }
    }

    public static String calcString_1157(byte[] byArray) {
        int n;
        long l = longValue ^ 0x1494966C95BBL;
        byte[] byArray2 = byArray;
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = BlockHitResultUtil.getInt_99();
        byte[] byArray3 = byArray2;
        int n3 = byArray2.length;
        int n4 = n = 2 & 5;
        while (n4 < n3) {
            int n5 = byArray3[n];
            long cfr_ignored_0 = 0x6C4245F931341607L ^ l;
            int n6 = n5 >>> 2 & 0xF;
            int n7 = 3 >> 2;
            block1: while (true) {
                int n8;
                long cfr_ignored_1 = 0x4EC16895E486D931L ^ l;
                if (n6 <= 9) {
                    n8 = n5;
                    long cfr_ignored_2 = 0x695313084ADF498CL ^ l;
                    stringBuilder.append((char)(48 + n6));
                } else {
                    long cfr_ignored_3 = 0x4FE459A75BE5F904L ^ l;
                    long cfr_ignored_4 = 0x5575185B7DABC326L ^ l;
                    stringBuilder.append((char)(97 + (n6 - 10)));
                    n8 = n5;
                }
                do {
                    long cfr_ignored_5 = 0x1813E4B48D713787L ^ l;
                    n6 = n8 & 0xF;
                    int n9 = n7++;
                    if (n9 < 5 >> 2) continue block1;
                    n8 = ++n;
                } while (n2 != 0);
                break;
            }
        }
        return stringBuilder.toString();
    }

    public static String calcString_1158(String string) {
        long l = longValue ^ 0x25CE2D71B4CFL;
        String string2 = string;
        string = null;
        try {
            cipher.init(2, secretKey);
            byte[] byArray = Base64.decodeBase64((String)string2);
            byte[] byArray2 = cipher.doFinal(byArray);
            string = new String(byArray2);
            return string;
        }
        catch (Exception exception) {
            return string;
        }
    }

    public static String calcString_1159(String string) {
        long l = longValue ^ 0x5B287C01E936L;
        String string2 = string;
        string = null;
        try {
            cipher.init(3 >> 1, secretKey);
            long cfr_ignored_0 = 0x5F95F0C8C1C5D87AL ^ l;
            byte[] byArray = string2.getBytes("UTF8");
            byte[] byArray2 = cipher.doFinal(byArray);
            string = new String(Base64.encodeBase64((byte[])byArray2));
            return string;
        }
        catch (Exception exception) {
            return string;
        }
    }

    private static String calcString_1160(byte[] byArray) {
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

    private static String calcString_1161(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7000;
        if (listOfString_1[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l2, objectArray);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = listOfString[n2].getBytes("ISO-8859-1");
            CipherUtil7.listOfString_1[n2] = CipherUtil7.calcString_1160(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1408(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil7.calcString_1161(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1607(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1396(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3897;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_1.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_1.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            CipherUtil7.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1397(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = CipherUtil7.calcInt_1396(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1608(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1398(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_2[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 57;
            case 1 -> 35;
            case 2 -> 62;
            case 3 -> 38;
            case 4 -> 8;
            case 5 -> 46;
            case 6 -> 12;
            case 7 -> 34;
            case 8 -> 40;
            case 9 -> 27;
            case 10 -> 21;
            case 11 -> 11;
            case 12 -> 10;
            case 13 -> 47;
            case 14 -> 59;
            case 15 -> 24;
            case 16 -> 16;
            case 17 -> 28;
            case 18 -> 19;
            case 19 -> 13;
            case 20 -> 26;
            case 21 -> 15;
            case 22 -> 1;
            case 23 -> 4;
            case 24 -> 58;
            case 25 -> 54;
            case 26 -> 0;
            case 27 -> 17;
            case 28 -> 56;
            case 29 -> 14;
            case 30 -> 30;
            case 31 -> 61;
            case 32 -> 3;
            case 33 -> 9;
            case 34 -> 63;
            case 35 -> 39;
            case 36 -> 6;
            case 37 -> 44;
            case 38 -> 29;
            case 39 -> 55;
            case 40 -> 20;
            case 41 -> 32;
            case 42 -> 53;
            case 43 -> 41;
            case 44 -> 25;
            case 45 -> 60;
            case 46 -> 22;
            case 47 -> 51;
            case 48 -> 7;
            case 49 -> 31;
            case 50 -> 18;
            case 51 -> 43;
            case 52 -> 48;
            case 53 -> 49;
            case 54 -> 33;
            case 55 -> 5;
            case 56 -> 2;
            case 57 -> 45;
            case 58 -> 37;
            case 59 -> 23;
            case 60 -> 42;
            case 61 -> 52;
            case 62 -> 50;
            default -> 36;
        };
        int[] nArray = new int[6];
        int n5 = 0;
        while (n5 < 6) {
            n2 = 7 * (5 - n5);
            n = (int)(l >>> n2 & 0x7FL);
            if ((n -= n4) < 0) {
                n += 128;
            }
            nArray[n5] = n;
            ++n5;
        }
        char[] cArray = ((String)object).toCharArray();
        n2 = 0;
        while (n2 < cArray.length) {
            n = nArray[n2 % nArray.length];
            if (n == 0) break;
            cArray[n2] = (char)(cArray[n2] ^ n);
            ++n2;
        }
        CipherUtil7.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1115() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001bHI`\u0019/\u0015YF+V<\u001bWC!\u0016,ZYA*\u001d<ZXG \u0019-\r\u0014l/\u000b:B\u000e";
        objectArray[1] = "\u001d\u0004^h^H\u0016\u000bO'#P\u0005\fFn";
        objectArray[2] = ",z";
        objectArray[3] = "^9;Kw?B#9\u0017m+R r\u0006i#T%(K\u024f";
        objectArray[4] = "\\\u0006eSVFU\u0015jBZ\u0007\u0018$zBF\rD";
        objectArray[5] = Integer.TYPE;
        CipherUtil7.listOfString_2[5] = "java/lang/Integer";
        objectArray[6] = "9\u0000@\n`C6\u0002C\u0019'D*O}\u000e7";
        objectArray[7] = Void.TYPE;
        CipherUtil7.listOfString_2[7] = "java/lang/Void";
        objectArray[8] = "R:}y\bn[)rh\u0004/\u0016\bn{\u0002%L\u0010na";
        objectArray[9] = "\u001c\u0013";
        objectArray[10] = "R.";
        objectArray[11] = "\fJ";
        objectArray[12] = "_a";
        objectArray[13] = ",\u0017";
        objectArray[14] = "@k-*\u0003\u001eIx\";\u000f_\u0004Y>(\tU^A>2=QI~49\u0002";
        objectArray[15] = "),@kp`&.Cx7g:cEz;pm\u0006Ss\rc&.";
        objectArray[16] = " \\";
        objectArray[17] = "\u001fgNdie\u0010eMw.b\f(u`4e\u0014a]A.q\u0010uL";
        objectArray[18] = "!z";
        objectArray[19] = "a\u0015";
        objectArray[20] = "INp\n\nxJ@(\bLwQ\\c\u001f\nEWNh\u000fEdGln\nVeF[u";
        objectArray[21] = "2gUy%-1i\r{c\"*uFl%\u00000gQkn7";
        objectArray[22] = "=\u0000";
        objectArray[23] = "_\u000e\u0006Jv\rC\u0014\u0004\u0016l\u0019S\u0017O\u0007h\u0011U\u0012\u0015Jm\u0015@\u0010O\u0118";
        objectArray[24] = "6T";
        objectArray[25] = "jN\u0013\u0007S\\vT\u0011[IHfWZJM@`R\u0000\u0007\u0467";
        objectArray[26] = "40\u0010\u0000\u0010H??\u0001OmP,8\b\u0006|Q7=\u0002\u0004L";
        objectArray[27] = Character.TYPE;
        CipherUtil7.listOfString_2[27] = "java/lang/Character";
        objectArray[28] = "5ZC?\u000en>URpo`5^V*";
        objectArray[29] = "(\u0017\"\n;]qV\u007f\u0010\u0003\u04c3\u0012Es\t`Q`V(\u001b{";
        objectArray[30] = "\u0018U}\u0011\u000b\u001a\u0012\u0005yHi\u0522x\u000f<K\u0013[A\n#\u0017\u0018d";
        objectArray[31] = "EM/u\u000b;M\u0019#\u001c\u0000.\u001fA1q&*\u000fKc lzEO`f\u0003sJEg\u001c\u0003>\u000eT$|P!\u0014\u001a]";
        objectArray[32] = "(a\u000f\u00153d;:\u001d\u000ePy,7\u001b\f9j,\n\u001b\u001d*{=Q\u001f\u000e!\u007fxi\u0017\u0017=.Al\u0011M-&3-G\u001c!\u0016";
        objectArray[33] = "\u001ec\u0011tg*\n,\u0014/\u001d$\u0015}\u0013haH\u001bo\u0004ad(Hp\u001e/\u001d";
        objectArray[34] = "I\nATNw\u0010K\u001cNv\u04a3sXX_\u001f!KPACN";
        objectArray[35] = "5/0]uI8/=\u0019\u001c\u00053O'Z}\u001f;\u0014b\u0011uD.{k\u001e\u007fCT";
        objectArray[36] = "Y\u00066UD2MI3\u000e>-K\u001b0NSP\\\n#@G0\u000f\u00159\u000e>kMK#\r\u0007nR\u0017(2\u0005.\u000f\rf\u000b\u00001S\u0006Y\u000f\u0004)]L7\u000fDjCw";
        objectArray[37] = "\u007fq%+qY&0x1I\u04c5E%9+;O%v&1u";
        objectArray[38] = "\u0004e\b~tD]$UdL\u04fd>d\u0019g)ZAo\u000e>r";
        objectArray[39] = "K\u0015U\u000bf\u000fCAYbl\u0011\u0011\u0019K\u000fK\u001e\u0001\u0013\u0019^\u0001\u0018\u0007\u0004U\u001baK\u0018\u001e\u001bbn\n\u0000\f^\u0002=\u0015\u001aB'";
        objectArray[40] = " #\u0010Z\u0016_ 5\u001b^+$\u0016\u000f#W\u001bX|\u001fMgF\u0018|v\u0019^T\t*+";
        objectArray[41] = "MT\t4\u0019\u001aD[\u00033c\u001a\u0019\u0019*x\u001f\u0018\u000fe\rtRK\u0019\\\u001fe\u0004\u0016t\n\u001ds\u0011\f\u0014Y\u0002i_u";
        objectArray[42] = "F-\u0002K\u0005\u0011Rb\u0007\u0010\u007f\u001cA ,J\u0004\u000fE:\u0006A\u007fJ\u001d5PV\u0010C\u0012?W,\u0015\u0002C;\u0017N\u0001MF`m";
        objectArray[43] = "\u0012QUd}\u001b\u0019F\f?\f\u0005N@J\u00017\u001a\u0014[\t82\u0005HP6=c\u001c\u0015FUs7\u0016B!\u000b;u\n\u0013O\u000b{6\u0014(";
        objectArray[44] = "ZvD\u001dNrSyN\u001a4y\u000e!B\\T\u001dX9\u0011Z\u000b$]&MQ4";
        objectArray[45] = "\\N\u001bD(\u0019WYB\u001fY\t\u000bB9G\"\u001a\u000fX\u0013LY_WWE[6VX]B!c\u0016\u0005[\t^h\u0001\\\u0000x";
        objectArray[46] = "\u0007\t+<Y\u0010\n\t&x0I\u001eJ-'\\ \u0004\u000f#/MGZQ)!0A]Y=(\u0000L]TyA";
        objectArray[47] = "W\u007fzoZe\u000e>'ub\u0243my|.\u001f:\u001f8*\u007f\u0013";
        objectArray[48] = "y6r\u001c!\u0012h2(]\u0019\u0159\u0016m}\u0004$\nydr\u000e#p/e%Pc\u001f&j/W\u0019";
        objectArray[49] = "8K\"Snva\n\u007fIV\u0449\u0002\u001f>S$`bL!Ij\u0019;A*\u0014,v2N \u0013V";
        objectArray[50] = "n\r\u0000\r\u0000_}V\u0012\u0016cBjA8\b\u0018Qn[\u0012\u0003c\u00146TD\u0014\f\u001d9^Cn\n\u001d~^\u001a\u001c\u0019FlEy";
        objectArray[51] = "^xB%15WwH\"K5\n5ai77\u001cI\u0012)\"g\u001d&\u001b&(`g&Vb9#\u0007uIxwZ";
        Object[] objectArray2 = objectArray;
        objectArray[52] = "vYf/\u001fj}N?tny+gd,\u0007qLFx0\u001cl,\u0015g*R\u0015#T\u007f8\u0017upKevn";
    }

    private static Class calcClass_999(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil7.calcInt_1398(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil7.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2997(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2998(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2999(long l, long l2) {
        int n = CipherUtil7.calcInt_1398(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil7.calcClass_999(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil7.calcClass_999(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil7.calcField_2997(clazz3, string2, clazz2)) != null) {
                    CipherUtil7.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil7.calcField_2998(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil7.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil7.calcClass_999(2022364407289229L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2997(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2998(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2999(long l, long l2) {
        int n = CipherUtil7.calcInt_1398(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = listOfString_2[n];
                int n3 = string2.indexOf(8);
                clazz3 = CipherUtil7.calcClass_999(Long.parseLong(string2.substring(0, n3), 36), 0L);
                int n4 = string2.indexOf(8, ++n3);
                string = string2.substring(n3, n4);
                int n5 = -1;
                int n6 = n4;
                do {
                    ++n5;
                    ++n6;
                } while ((n6 = string2.indexOf(8, n6)) > -1);
                n2 = n5 - 1;
                classArray2 = new Class[n2];
                clazz2 = null;
                n6 = n4 + 1;
                for (int i = 0; i < n5; ++i) {
                    int n7 = string2.indexOf(8, n6);
                    clazz2 = CipherUtil7.calcClass_999(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil7.calcMethod_2997(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil7.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil7.calcClass_999(2022364407289229L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil7.calcMethod_2998(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil7.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil7.calcClass_999(2022364407289229L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchMethodException in ").append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append(", ");
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle calcMethodHandle_999(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 't' || c == '\u00df' || c == 'c' || c == '\u00ca') {
                field = CipherUtil7.calcField_2999(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00df' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'c' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil7.calcMethod_2999(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'v' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1409(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil7.calcMethodHandle_999(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1609(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil7.class, "calcObject_1408", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil7.class, "calcInt_1397", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil7.class, "calcObject_1409", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

