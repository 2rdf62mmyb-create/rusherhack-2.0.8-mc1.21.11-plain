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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class TextHudElementUtil
extends TextHudElement {
    private static final long longValue = VectorUtil.calcUtil3_2(-7076288007605280628L, -3879913541995870274L, MethodHandles.lookup().lookupClass()).calcLong_10(238365933437741L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Long[] listOfLong_1;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public TextHudElementUtil() {
        long l = longValue ^ 0x54399A8DB9A3L;
        long cfr_ignored_0 = 0x45AA29875D6B470EL ^ l;
        TextHudElementUtil textHudElementUtil = this;
        long cfr_ignored_1 = 0x869F1DDDC592C22L ^ l;
        super("Memory");
        textHudElementUtil.setDescription(EnchantReference.calcString_21("r7C0T,Eb\\'\\-C;\u00117B#V'\u0011-WbE*TbV#\\'"));
    }

    private long calcLong_21(long l) {
        long l2 = longValue ^ 0x9D45BBB72BL;
        long cfr_ignored_0 = 0xBBDFB469AFEC089L ^ l2;
        long cfr_ignored_1 = 0x4757084F4822033AL ^ l2;
        return l / 1024L / 1024L;
    }

    @Override
    public String getText() {
        long l = longValue ^ 0x2B6E99F43A12L;
        long l2 = Runtime.getRuntime().maxMemory();
        long l3 = Runtime.getRuntime().totalMemory();
        long l4 = Runtime.getRuntime().freeMemory();
        l3 -= l4;
        long cfr_ignored_0 = 0x4D50322048179AA1L ^ l;
        Object[] objectArray = new Object[3];
        long cfr_ignored_1 = 0x32E8AEBE327DC5CFL ^ l;
        objectArray[3 & 4] = l3 * 100L / l2;
        objectArray[3 >> 1] = this.calcLong_21(l3);
        objectArray[2] = this.calcLong_21(l2);
        return String.format("%2d%% %03d/%03dMB", objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[21];
        listOfString_2 = new String[21];
        TextHudElementUtil.doVoid_435();
        map = new HashMap(13);
        long l = longValue ^ 0x79230898FB36L;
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
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u00f2\u0007\u0017\u00f1\u00a7\u00dbT\u00bbG{Q\u0085\u00fd\u008dvH\u009e\u009e\u001c\u00dc\u00b0\t\u001a\u00f7X\u0083I\u0011{\u009d\u00cbU$\u0001g]\u00bd\u00ef\u00f7T\u0094\u0000\u0011\u0098?\u00a5\u00b5H@$\u00a5\u0095'\u00f2\u0017\u00846@T\u00bev\u00c1\u00fb\u0018\u0096MG\u00d1oX\u00bfM.\u00b6\u00cf\u00fd;\u000b\u0087\u00d8\u00a8\u008d>\u0017\t;S\u0092\u00e9\u00dd\u00d7'\u00c1A\u0002\u00f2\u0019>\u00e2\u00f0\u001dh`\u00c8P3k0\u0005\u0090\u00b0(n\u0010\\.\u008f\u00c7\u00af~`\u0081\u00c7G\u00fc_\u0015\u00cbvS";
        int n2 = "\u00f2\u0007\u0017\u00f1\u00a7\u00dbT\u00bbG{Q\u0085\u00fd\u008dvH\u009e\u009e\u001c\u00dc\u00b0\t\u001a\u00f7X\u0083I\u0011{\u009d\u00cbU$\u0001g]\u00bd\u00ef\u00f7T\u0094\u0000\u0011\u0098?\u00a5\u00b5H@$\u00a5\u0095'\u00f2\u0017\u00846@T\u00bev\u00c1\u00fb\u0018\u0096MG\u00d1oX\u00bfM.\u00b6\u00cf\u00fd;\u000b\u0087\u00d8\u00a8\u008d>\u0017\t;S\u0092\u00e9\u00dd\u00d7'\u00c1A\u0002\u00f2\u0019>\u00e2\u00f0\u001dh`\u00c8P3k0\u0005\u0090\u00b0(n\u0010\\.\u008f\u00c7\u00af~`\u0081\u00c7G\u00fc_\u0015\u00cbvS".length();
        int n3 = 48;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = TextHudElementUtil.calcString_300(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        listOfString = stringArray;
        listOfString_1 = new String[3];
        map_1 = new HashMap(13);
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
        long[] lArray = new long[3];
        int n6 = 0;
        String string2 = "\u00d1\u0095%\u0094\u00d1e\u00a3\u00b4\u00b0\u00ce\u001f\u00fe\u00ca\u00f8&\u0002\u00a0\u00eeD\u00cd\u00cc\u00b9\u00d8\u0017";
        int n7 = "\u00d1\u0095%\u0094\u00d1e\u00a3\u00b4\u00b0\u00ce\u001f\u00fe\u00ca\u00f8&\u0002\u00a0\u00eeD\u00cd\u00cc\u00b9\u00d8\u0017".length();
        int n8 = 0;
        do {
            byte[] byArray6 = string2.substring(n8, n8 += 8).getBytes("ISO-8859-1");
            int n9 = n6++;
            long l2 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n9] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n8 < n7);
        listOfLong = lArray;
        listOfLong_1 = new Long[3];
        TextHudElementUtil.listOfString_2[2] = "java/lang/Void";
        TextHudElementUtil.listOfString_2[5] = "java/lang/Long";
    }

    private static String calcString_300(byte[] byArray) {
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

    private static String calcString_301(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5F78;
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
            TextHudElementUtil.listOfString_1[n2] = TextHudElementUtil.calcString_300(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_487(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextHudElementUtil.calcString_301(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_531(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static long calcLong_22(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x495E;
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
            TextHudElementUtil.listOfLong_1[n2] = l4;
        }
        return listOfLong_1[n2];
    }

    private static long calcLong_23(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = TextHudElementUtil.calcLong_22(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite calcCallSite_532(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_473(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 56;
            case 2 -> 27;
            case 3 -> 42;
            case 4 -> 43;
            case 5 -> 63;
            case 6 -> 38;
            case 7 -> 49;
            case 8 -> 29;
            case 9 -> 50;
            case 10 -> 36;
            case 11 -> 32;
            case 12 -> 2;
            case 13 -> 10;
            case 14 -> 14;
            case 15 -> 8;
            case 16 -> 47;
            case 17 -> 23;
            case 18 -> 15;
            case 19 -> 11;
            case 20 -> 62;
            case 21 -> 33;
            case 22 -> 25;
            case 23 -> 34;
            case 24 -> 48;
            case 25 -> 12;
            case 26 -> 16;
            case 27 -> 7;
            case 28 -> 28;
            case 29 -> 35;
            case 30 -> 22;
            case 31 -> 61;
            case 32 -> 4;
            case 33 -> 26;
            case 34 -> 20;
            case 35 -> 40;
            case 36 -> 6;
            case 37 -> 41;
            case 38 -> 57;
            case 39 -> 44;
            case 40 -> 54;
            case 41 -> 3;
            case 42 -> 58;
            case 43 -> 52;
            case 44 -> 1;
            case 45 -> 24;
            case 46 -> 51;
            case 47 -> 55;
            case 48 -> 60;
            case 49 -> 39;
            case 50 -> 5;
            case 51 -> 46;
            case 52 -> 9;
            case 53 -> 21;
            case 54 -> 59;
            case 55 -> 13;
            case 56 -> 30;
            case 57 -> 19;
            case 58 -> 37;
            case 59 -> 45;
            case 60 -> 53;
            case 61 -> 17;
            case 62 -> 0;
            default -> 18;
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
        TextHudElementUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_435() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\t\u0001\u001aX\u001b+\u0015\u001b\u0018\u0004\u0001?\u0005\u0018S\u0015\u00057\u0003\u001d\tX\b.\u000f]\u001b\u0013\b*\u0013\u0001\u0018X\u0001+\u0002]5\u0003\r\u001b\n\u0016\u0010\u0013\u0007*";
        objectArray[1] = "s\u000e~l<\u0010x\u0001o#A\bk\u0006fj";
        objectArray[2] = Void.TYPE;
        TextHudElementUtil.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "jQYn\u0018;vK[2\u0002/fH\u0010#\u0006'`MJn\u000b>l\rX%\u000b:pQ[n\t!hN_.\u000e`dQYn/ fK_.\u001e\u001c`E[2\u000f fF";
        objectArray[4] = "b\"mlr\u0011i-|#\u000e\bf7r`9";
        objectArray[5] = Long.TYPE;
        TextHudElementUtil.listOfString_2[5] = "java/lang/Long";
        objectArray[6] = "C\u0000\u0004\u0016\u0005^_\u001a\u0006J\u001fJO\u0019M[\u001bBI\u001c\u0017\u0016\u001eF\\\u001eM\u00f9";
        objectArray[7] = "]Q>uq,AK<)k8QHw8o0WM-uj4BOw\u017f";
        objectArray[8] = "zl\u001a72 \u000fL\u00118#onB\u001a3'5\u001a";
        objectArray[9] = "f'.VO#m(?\u0019- b!";
        objectArray[10] = "h=\u0006POsc2\u0017\u001f.}h9\u0013E";
        objectArray[11] = "\u0012o\u00076/zX1Ws^mS9\u0007O3fN.\u001b\neeW/\u000ec1n\u0019dj";
        objectArray[12] = "}z^986.wT'Z\u04f1A#T9=hzjT%g\u0007xvT25<1vHhZ";
        objectArray[13] = "[8tJJ:\u0011f$\u000f;?\u0007\u007fp\u0012~.\u0005dc\u0007;x\u0006}b\u0012R,\r3)v";
        objectArray[14] = "[si[1(\n.rW\u000e\u0459f)sCur\u000f}x\r>\u0016]tkFj\u007f\t\u007f%\r\u000e";
        objectArray[15] = "jeE\\\u0017k#eY\u0006x>4sLR\u0004PjeE\\\u0017k#eY\u0006xm5dHE\u0017a4g\u0011;A<?nF\u0000\b<#4)";
        objectArray[16] = "21UD0Ixo\u0005\u0001A_dvb\u0005'LhoUxz\u000bd6I\u00010U4s8";
        objectArray[17] = "47LZ:\u0003g9\u001fR_Cc4_U\u0018S\nkDF$Yc?O\bo=47LZ:\u0003g9\u001fR_";
        objectArray[18] = "\u000eow\u000b!i\u0006\"~e5kB\u0012\"\u001e%|_&3\u0004)`>g#\t)i\u0005.#\u0015s\u0006\u0007'+\u001c\u007ff]nv\u0006N";
        objectArray[19] = "\u000eC}\u000bLbD\u001d-N=~\\\bUZX|O\t\u0010\f[eN\u001cyXP+\u0005x";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "\u0015Lo759\u001eA#7Xy/\u001eqb?:\u0014Wq~eU\u0016Kqi7n_Km3X";
    }

    private static Class calcClass_384(long l, long l2) {
        Class<?> clazz = null;
        int n = TextHudElementUtil.calcInt_473(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            TextHudElementUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1152(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1153(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1154(long l, long l2) {
        int n = TextHudElementUtil.calcInt_473(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElementUtil.calcClass_384(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElementUtil.calcClass_384(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElementUtil.calcField_1152(clazz3, string2, clazz2)) != null) {
                    TextHudElementUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElementUtil.calcField_1153(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElementUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElementUtil.calcClass_384(740800872434645L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1152(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1153(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1154(long l, long l2) {
        int n = TextHudElementUtil.calcInt_473(l, l2);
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
                clazz3 = TextHudElementUtil.calcClass_384(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElementUtil.calcClass_384(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElementUtil.calcMethod_1152(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElementUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElementUtil.calcClass_384(740800872434645L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElementUtil.calcMethod_1153(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElementUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElementUtil.calcClass_384(740800872434645L, 0L);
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

    private static MethodHandle calcMethodHandle_384(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cc' || c == '\u00fe' || c == 'j' || c == '\u00d0') {
                field = TextHudElementUtil.calcField_1154(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fe' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'j' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = TextHudElementUtil.calcMethod_1154(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_488(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TextHudElementUtil.calcMethodHandle_384(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_533(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElementUtil.class, "calcObject_487", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextHudElementUtil.class, "calcLong_23", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(TextHudElementUtil.class, "calcObject_488", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

