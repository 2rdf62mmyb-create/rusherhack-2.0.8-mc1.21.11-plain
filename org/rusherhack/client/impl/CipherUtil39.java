/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.phys.Vec2;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil39 {
    public double doubleValue;
    public double doubleValue_1;
    private static final long longValue = VectorUtil.calcUtil3_2(-8623195977027374203L, 2273793168362943557L, MethodHandles.lookup().lookupClass()).calcLong_10(235116051047451L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final long[] listOfLong;
    private static final Long[] listOfLong_1;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public void setCipherUtil39(CipherUtil39 cipherUtil39) {
        long l = longValue ^ 0x1138F2CFA9F9L;
        CipherUtil39 cipherUtil392 = cipherUtil393;
        CipherUtil39 cipherUtil393 = cipherUtil39;
        CipherUtil39 cipherUtil394 = cipherUtil39 = cipherUtil392;
        cipherUtil394.doubleValue_1 = cipherUtil393.doubleValue_1;
        cipherUtil394.doubleValue = cipherUtil393.doubleValue;
    }

    public String toString() {
        long l = longValue ^ 0x11712A289BDBL;
        double d = this.doubleValue;
        double d2 = this.doubleValue_1;
        long cfr_ignored_0 = 0x291EF09B5DBBDC1CL ^ l;
        long cfr_ignored_1 = 0x66675BEBF1B2BA39L ^ l;
        return "Vec2d[" + d2 + ", " + d + "]";
    }

    public CipherUtil39(CipherUtil39 cipherUtil39) {
        long l = longValue ^ 0x6A5E0179C29EL;
        CipherUtil39 cipherUtil392 = cipherUtil393;
        CipherUtil39 cipherUtil393 = cipherUtil39;
        CipherUtil39 cipherUtil394 = cipherUtil39 = cipherUtil392;
        cipherUtil394.setCipherUtil39(cipherUtil393);
    }

    public CipherUtil39() {
    }

    public CipherUtil39 calcCipherUtil39_1(CipherUtil39 cipherUtil39) {
        long l = longValue ^ 0x54D5B6DD9AEDL;
        CipherUtil39 cipherUtil392 = cipherUtil393;
        CipherUtil39 cipherUtil393 = cipherUtil39;
        cipherUtil39 = cipherUtil392;
        return new CipherUtil39(cipherUtil39.doubleValue_1 * cipherUtil393.doubleValue_1, cipherUtil39.doubleValue * cipherUtil393.doubleValue);
    }

    public void setclass_241(Vec2 object) {
        long l = longValue ^ 0x10091D0F8C42L;
        CipherUtil39 cipherUtil39 = cipherUtil392;
        CipherUtil39 cipherUtil392 = object;
        Object object2 = object = cipherUtil39;
        object2.doubleValue_1 = ((Vec2)cipherUtil392).x;
        object2.doubleValue = ((Vec2)cipherUtil392).y;
    }

    public CipherUtil39 calcCipherUtil39_2(CipherUtil39 cipherUtil39) {
        long l = longValue ^ 0x44F00F4DA17AL;
        CipherUtil39 cipherUtil392 = cipherUtil393;
        CipherUtil39 cipherUtil393 = cipherUtil39;
        cipherUtil39 = cipherUtil392;
        return new CipherUtil39(cipherUtil39.doubleValue_1 + cipherUtil393.doubleValue_1, cipherUtil39.doubleValue + cipherUtil393.doubleValue);
    }

    public double calcDouble_15(CipherUtil39 cipherUtil39) {
        long l = longValue ^ 0x4D2842A7965DL;
        CipherUtil39 cipherUtil392 = cipherUtil393;
        CipherUtil39 cipherUtil393 = cipherUtil39;
        cipherUtil39 = cipherUtil392;
        CipherUtil39 cipherUtil394 = cipherUtil393;
        double d = cipherUtil394.doubleValue_1 - cipherUtil39.doubleValue_1;
        double d2 = cipherUtil394.doubleValue - cipherUtil39.doubleValue;
        double d3 = d;
        double d4 = d2;
        return Math.sqrt(d3 * d3 + d4 * d4);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object object) {
        long l = longValue ^ 0x4A924BE215F1L;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        CipherUtil39 cipherUtil39 = object2;
        Object object2 = object;
        object = cipherUtil39;
        Object object3 = object2;
        if (settingArray != null) {
            if (object3 == object) {
                return (3 & 5) != 0;
            }
            object3 = object2;
        }
        boolean bl = object3 instanceof CipherUtil39;
        if (settingArray == null) return bl;
        if (!bl) return false;
        object2 = (CipherUtil39)object2;
        double d = ((CipherUtil39)object).doubleValue_1 - ((CipherUtil39)object2).doubleValue_1;
        double d2 = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        if (settingArray == null) return (boolean)d2;
        if (d2 == false) {
            double d3 = ((CipherUtil39)object).doubleValue - ((CipherUtil39)object2).doubleValue;
            d2 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
            if (settingArray == null) return (boolean)d2;
            if (d2 == false) {
                return 3 >> 1;
            }
        }
        d2 = 0.0;
        return (boolean)d2;
    }

    public CipherUtil39 calcCipherUtil39_3(double d) {
        long l = longValue ^ 0x3A7E439AD8AL;
        double d2 = d;
        return this.calcCipherUtil39_5(new CipherUtil39(d2, d2));
    }

    public double calcDouble_16(CipherUtil39 cipherUtil39) {
        long l = longValue ^ 0x5AF42E395E92L;
        CipherUtil39 cipherUtil392 = cipherUtil393;
        CipherUtil39 cipherUtil393 = cipherUtil39;
        cipherUtil39 = cipherUtil392;
        CipherUtil39 cipherUtil394 = cipherUtil393;
        double d = cipherUtil394.doubleValue_1 - cipherUtil39.doubleValue_1;
        double d2 = cipherUtil394.doubleValue - cipherUtil39.doubleValue;
        double d3 = d;
        double d4 = d2;
        return d3 * d3 + d4 * d4;
    }

    public double calcDouble_17(double d, double d2) {
        long l = longValue ^ 0x116A5B5C2C42L;
        double d3 = d -= this.doubleValue_1;
        double d4 = d2 -= this.doubleValue;
        return Math.sqrt(d3 * d3 + d4 * d4);
    }

    public static double calcDouble_18(double d, double d2, double d3, double d4) {
        double d5 = d -= d3;
        double d6 = d2 -= d4;
        return d5 * d5 + d6 * d6;
    }

    public int hashCode() {
        long l = longValue ^ 0x647350DE2BD2L;
        long cfr_ignored_0 = 0x21D9487F3614F8A6L ^ l;
        long l2 = 7L;
        long cfr_ignored_1 = 0x257363ED8E1C48E2L ^ l;
        l2 = 31L * l2 + Double.doubleToLongBits(this.doubleValue_1);
        long cfr_ignored_2 = 0xE9EF2E6EC096002L ^ l;
        l2 = 31L * l2 + Double.doubleToLongBits(this.doubleValue);
        return (int)(l2 ^ l2 >> (int)longValue_1);
    }

    public CipherUtil39 calcCipherUtil39_4(double d, double d2) {
        long l = longValue ^ 0x2A58CAE65B00L;
        return this.calcCipherUtil39_2(new CipherUtil39(d, d2));
    }

    public static double calcDouble_19(double d, double d2, double d3, double d4) {
        long l = longValue ^ 0x7B2DBE93230FL;
        double d5 = d -= d3;
        double d6 = d2 -= d4;
        return Math.sqrt(d5 * d5 + d6 * d6);
    }

    public CipherUtil39(double d, double d2) {
        long l = longValue ^ 0x42963E23CEDEL;
        CipherUtil39 cipherUtil39 = this;
        cipherUtil39.doubleValue_1 = d;
        cipherUtil39.doubleValue = d2;
    }

    public CipherUtil39 calcCipherUtil39_5(CipherUtil39 cipherUtil39) {
        long l = longValue ^ 0x4BDFB31515B2L;
        CipherUtil39 cipherUtil392 = cipherUtil393;
        CipherUtil39 cipherUtil393 = cipherUtil39;
        cipherUtil39 = cipherUtil392;
        return new CipherUtil39(cipherUtil39.doubleValue_1 / cipherUtil393.doubleValue_1, cipherUtil39.doubleValue / cipherUtil393.doubleValue);
    }

    public CipherUtil39 calcCipherUtil39_6(double d) {
        long l = longValue ^ 0x112D3817493AL;
        double d2 = d;
        return this.calcCipherUtil39_1(new CipherUtil39(d2, d2));
    }

    public double calcDouble_20(double d, double d2) {
        long l = longValue ^ 0x58D4AE4013AEL;
        double d3 = d -= this.doubleValue_1;
        double d4 = d2 -= this.doubleValue;
        return d3 * d3 + d4 * d4;
    }

    public void doDouble_8(double d, double d2) {
        long l = longValue ^ 0xDDB41E7E8BEL;
        CipherUtil39 cipherUtil39 = this;
        cipherUtil39.doubleValue_1 = d;
        cipherUtil39.doubleValue = d2;
    }

    public CipherUtil39(Vec2 object) {
        long l = longValue ^ 0xF01A6B41FB6L;
        CipherUtil39 cipherUtil39 = cipherUtil392;
        CipherUtil39 cipherUtil392 = object;
        Object object2 = object = cipherUtil39;
        ((CipherUtil39)object2).setclass_241((Vec2)cipherUtil392);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[25];
        listOfString_2 = new String[25];
        CipherUtil39.doVoid_1074();
        map = new HashMap(13);
        long l = longValue ^ 0x777EBB8E73AEL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00b7\u0097\u00f2Y\u00fb\u00af0\u00c1O\u008fD\u00ef\u0019\u00beF\u00ad\u0010\u00ed\u0014\u00a0\u0086Q\u00f5qv\u008cs\u0019?\u00cc \u0093`";
        int n2 = "\u00b7\u0097\u00f2Y\u00fb\u00af0\u00c1O\u008fD\u00ef\u0019\u00beF\u00ad\u0010\u00ed\u0014\u00a0\u0086Q\u00f5qv\u008cs\u0019?\u00cc \u0093`".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = CipherUtil39.calcString_1107(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        listOfString = stringArray;
        listOfString_1 = new String[2];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray5 = byArray5;
            byArray5[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long l2 = -2270136219334017889L;
        byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        longValue_1 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
        map_1 = new HashMap(13);
        Cipher cipher3 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory3 = SecretKeyFactory.getInstance("DES");
        byte[] byArray7 = new byte[8];
        byte[] byArray8 = byArray7;
        byArray7[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray8 = byArray8;
            byArray8[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher3.init(2, (Key)secretKeyFactory3.generateSecret(new DESKeySpec(byArray8)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n6 = 0;
        String string2 = "\u009b\u00b3\u009b\u0001\u00ae\u0083\u00ca\u00a1\u009d\u00e8Q}\u0093\u0092\u00ae\u00e5\u00d1\u00e8h\u001e\u009cb\u00ef\u009f";
        int n7 = "\u009b\u00b3\u009b\u0001\u00ae\u0083\u00ca\u00a1\u009d\u00e8Q}\u0093\u0092\u00ae\u00e5\u00d1\u00e8h\u001e\u009cb\u00ef\u009f".length();
        int n8 = 0;
        do {
            byte[] byArray9 = string2.substring(n8, n8 += 8).getBytes("ISO-8859-1");
            int n9 = n6++;
            long l3 = ((long)byArray9[0] & 0xFFL) << 56 | ((long)byArray9[1] & 0xFFL) << 48 | ((long)byArray9[2] & 0xFFL) << 40 | ((long)byArray9[3] & 0xFFL) << 32 | ((long)byArray9[4] & 0xFFL) << 24 | ((long)byArray9[5] & 0xFFL) << 16 | ((long)byArray9[6] & 0xFFL) << 8 | (long)byArray9[7] & 0xFFL;
            byte[] byArray10 = cipher3.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
            lArray[n9] = ((long)byArray10[0] & 0xFFL) << 56 | ((long)byArray10[1] & 0xFFL) << 48 | ((long)byArray10[2] & 0xFFL) << 40 | ((long)byArray10[3] & 0xFFL) << 32 | ((long)byArray10[4] & 0xFFL) << 24 | ((long)byArray10[5] & 0xFFL) << 16 | ((long)byArray10[6] & 0xFFL) << 8 | (long)byArray10[7] & 0xFFL;
        } while (n8 < n7);
        listOfLong = lArray;
        listOfLong_1 = new Long[3];
        CipherUtil39.listOfString[0] = "\u00da>\u00b6\u009e\u00d0H?\u00c7";
        CipherUtil39.listOfString_2[1] = "java/lang/Void";
        CipherUtil39.listOfString_2[2] = "java/lang/Double";
        CipherUtil39.listOfString_2[4] = "java/lang/Long";
        CipherUtil39.listOfString_2[9] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_511(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1107(byte[] byArray) {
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

    private static String calcString_1108(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x79F5;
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
            CipherUtil39.listOfString_1[n2] = CipherUtil39.calcString_1107(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1350(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil39.calcString_1108(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1542(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static long calcLong_46(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x45FE;
        if (listOfLong_1[n2] == null) {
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
            long l4 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            CipherUtil39.listOfLong_1[n2] = l4;
        }
        return listOfLong_1[n2];
    }

    private static long calcLong_47(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = CipherUtil39.calcLong_46(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite calcCallSite_1543(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1341(long l, long l2) {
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
            case 0 -> 14;
            case 1 -> 31;
            case 2 -> 58;
            case 3 -> 57;
            case 4 -> 48;
            case 5 -> 55;
            case 6 -> 63;
            case 7 -> 12;
            case 8 -> 44;
            case 9 -> 53;
            case 10 -> 38;
            case 11 -> 35;
            case 12 -> 19;
            case 13 -> 43;
            case 14 -> 39;
            case 15 -> 25;
            case 16 -> 50;
            case 17 -> 34;
            case 18 -> 7;
            case 19 -> 11;
            case 20 -> 3;
            case 21 -> 40;
            case 22 -> 28;
            case 23 -> 45;
            case 24 -> 32;
            case 25 -> 20;
            case 26 -> 2;
            case 27 -> 61;
            case 28 -> 1;
            case 29 -> 42;
            case 30 -> 54;
            case 31 -> 26;
            case 32 -> 5;
            case 33 -> 51;
            case 34 -> 60;
            case 35 -> 4;
            case 36 -> 56;
            case 37 -> 62;
            case 38 -> 37;
            case 39 -> 59;
            case 40 -> 33;
            case 41 -> 29;
            case 42 -> 10;
            case 43 -> 46;
            case 44 -> 47;
            case 45 -> 17;
            case 46 -> 6;
            case 47 -> 16;
            case 48 -> 22;
            case 49 -> 9;
            case 50 -> 15;
            case 51 -> 36;
            case 52 -> 8;
            case 53 -> 52;
            case 54 -> 21;
            case 55 -> 23;
            case 56 -> 27;
            case 57 -> 0;
            case 58 -> 30;
            case 59 -> 41;
            case 60 -> 18;
            case 61 -> 49;
            case 62 -> 13;
            default -> 24;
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
        CipherUtil39.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1074() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u00128IDm}\u000e\"K\u0018wi\u001e!\u0000\tsa\u0018$ZDve\r&\u0000\u050e";
        objectArray[1] = Void.TYPE;
        CipherUtil39.listOfString_2[1] = "java/lang/Void";
        objectArray[2] = Double.TYPE;
        CipherUtil39.listOfString_2[2] = "java/lang/Double";
        objectArray[3] = ",\u0005/^i\u0011'\n>\u0011\u0003\u00123\u00065Z";
        objectArray[4] = Long.TYPE;
        CipherUtil39.listOfString_2[4] = "java/lang/Long";
        objectArray[5] = "'lU/v\f'lBsz\u0003='Bmz\u0016:V\u00104*";
        objectArray[6] = "\r\u001em\"\u0016\u0005\u0011\u0004o~\f\u0011\u0001\u0007$o\b\u0019\u0007\u0002~\"\r\u001d\u0012\u0000$\u0255";
        objectArray[7] = "?#=FNO\u0016\u001a!\\L\u0013\f\u000e1_\u0007\u0002\u000b\u001d7\u001aZ\u0004\u0010\u001b;ZNO7\n&@@\u000f\u0003T";
        objectArray[8] = ".7\u001b\u0007*|.7\f[&s4|\fE&f3\r]\u001dv";
        objectArray[9] = Float.TYPE;
        CipherUtil39.listOfString_2[9] = "java/lang/Float";
        objectArray[10] = "=0=%K\u001a6?,j(\u0017#9";
        objectArray[11] = " @\u000bZ[q+O\u001a\u0015:\u007f D\u001eO";
        objectArray[12] = "\u001d\b\u0002\r\r|\u0019\u0015\u0002`\u0209AD\u0018\n]\u0018*\u001c\nB\u0005";
        objectArray[13] = "\u0014[\u0007l$S\u0010F\u0007\u0001\u0534n\u0014[\u0007l$S\u0010F\u0007\u0001>\f\u000eT\u0007<:\u0011\u000e9";
        objectArray[14] = ":CPo,n>^P\u0002\u04c0ScSX?98;A\u0010g";
        objectArray[15] = "g\u0002g\u0002jhc\u001fgo\u0127Ug\u0002g\u0002jhc\u001fgoa0a\u000er\u000fb(<`";
        objectArray[16] = ":'\u0011w\f\u0019>:\u0011\u001a\u001f$a&\u0017*\u0018O(.\u0007}v\u001f99[t\u001dV1)\f\u001a";
        objectArray[17] = "p!\u0015e\u001b\u0007+?Af$\u02e8L|T`NW(!V:Jk";
        objectArray[18] = "]EQ>(&YXQS\u02dc\u001b\u0003\u0019Mi2{TX@8RjXAE<2i@\u001c+";
        objectArray[19] = "AgHo\u0011:\u0019i\u000b',~\u0007vKU\u0015w\f1X>MeDi7l^wCc\\4L?\u001b\f";
        objectArray[20] = "7\u001a\t\fkS`[\u0004]\u000b]hI\u000bZ\\\n2\u0018T65R4H^\fq^wJ";
        objectArray[21] = "\"\"[\u001eo\u0010&?[s\u0402-\"\"[\u001eo\u0010&?[suO8-[NqR8@";
        objectArray[22] = "|Mt\rB\u0016xPt`~+|Mt\rB\u0016xPt`XIfBt]\\Tf/";
        objectArray[23] = "9M\u0005h/&`FKi\u0010!d\u000b\u001ek}\u0011d2\u0013i\u007f\u0007b\n\u000f\u000f)?qK\u001bdq-9\u0013t4{29\u0018E0v4;v";
        Object[] objectArray2 = objectArray;
        objectArray[24] = "[O\u0005v\u00124\f\u000e\b'r:\u0004\u001c\u0007 %m^MYLL5X\u001dRv\b9\u001b\u001f";
    }

    private static Class calcClass_961(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil39.calcInt_1341(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil39.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2883(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2884(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2885(long l, long l2) {
        int n = CipherUtil39.calcInt_1341(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil39.calcClass_961(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil39.calcClass_961(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil39.calcField_2883(clazz3, string2, clazz2)) != null) {
                    CipherUtil39.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil39.calcField_2884(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil39.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil39.calcClass_961(821627033373115L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2883(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2884(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2885(long l, long l2) {
        int n = CipherUtil39.calcInt_1341(l, l2);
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
                clazz3 = CipherUtil39.calcClass_961(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil39.calcClass_961(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil39.calcMethod_2883(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil39.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil39.calcClass_961(821627033373115L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil39.calcMethod_2884(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil39.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil39.calcClass_961(821627033373115L, 0L);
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

    private static MethodHandle calcMethodHandle_961(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a4' || c == '$' || c == '\u00cb' || c == 'i') {
                field = CipherUtil39.calcField_2885(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '$' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cb' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil39.calcMethod_2885(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fa' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ff' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1351(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil39.calcMethodHandle_961(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1544(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil39.class, "calcObject_1350", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil39.class, "calcLong_47", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil39.class, "calcObject_1351", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

