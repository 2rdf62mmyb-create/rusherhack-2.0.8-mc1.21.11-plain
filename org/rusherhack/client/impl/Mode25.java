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
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Mode25
extends Enum<Mode25> {
    public final NumberSetting<Double> accelerationSpeed;
    public static final /* enum */ Mode25 FIREWORK;
    public final NumberSetting<Double> accelerationMaxSpeed;
    private static final /* synthetic */ Mode25[] CONST_2076;
    public static final /* enum */ Mode25 BOOST;
    public static final /* enum */ Mode25 PACKET;
    public static final /* enum */ Mode25 CONTROL;
    public static final /* enum */ Mode25 PITCH_PILOT;
    public static final /* enum */ Mode25 OFF;
    public static final /* enum */ Mode25 BOUNCE;
    public final BooleanSetting acceleration;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private Mode25(double d, double d2) {
        Mode25 mode25;
        long l = longValue ^ 0x2188AE99EB66L;
        int n2 = n;
        Mode25 mode252 = mode25 = this;
        Mode25 mode253 = mode25;
        long cfr_ignored_0 = 0x137D674CEEDDA6EFL ^ l;
        long cfr_ignored_1 = 0x5769BFB39186B725L ^ l;
        mode252.acceleration = new BooleanSetting("Acceleration", "Get to a higher speed faster", (2 & 5) != 0);
        Mode25 mode254 = mode25;
        long cfr_ignored_2 = 0x76D13B1CC065E429L ^ l;
        long cfr_ignored_3 = 0x548FD6E571DEFC5FL ^ l;
        mode253.accelerationSpeed = new NumberSetting<Double>("Speed", "Acceleration factor", d, 0.01, 1.0).incremental(0.1);
        Mode25 mode255 = mode25;
        long cfr_ignored_4 = 0x272400B66DAF7078L ^ l;
        mode252.accelerationMaxSpeed = new NumberSetting<Double>("MaxSpeed", d2, 1.0, 10.0).incremental(0.1);
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = mode25.accelerationSpeed;
        settingArray[3 & 5] = mode25.accelerationMaxSpeed;
        mode252.acceleration.addSubSettings(settingArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        Mode25.longValue = VectorUtil.calcUtil3_2(2678862785094850689L, 340260334467808746L, MethodHandles.lookup().lookupClass()).calcLong_10(94076980574191L);
                        var20 = Mode25.longValue ^ 125164970511178L;
                        Mode25.listOfObject = new Object[37];
                        Mode25.listOfString_2 = new String[37];
                        Mode25.doVoid_568();
                        Mode25.map = new HashMap<K, V>(13);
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
                        var18_3 = new String[12];
                        var16_4 = 0;
                        var15_5 = "\u00b9\u00ac\u00ce\u0015a\u00b9\u00e1\u00a2\u00da\u0014\u00a9\u0000\u00e7M*\u0089\u0018\u00dc\u009d\u00c3\f\u00fe\u0093\u00f6n\u0018Z\u00a1\u00a9&\u0086@~\u00f2\u0097\u00b1x\u00de.|\u00bc\u0010d\u000f8\u007f\u00de\u00c5Z\u00c2+7\u008ex\u00c8\f\u00fc\u00c6\u0010C\u00de\u00de\u00df\u00bd\u009c$'\\E\u0088\u00ab\u0006\u008e\u00bb\u009e8\u00aaG\u00bb\u00b9\u00e9\u00fb\u001fs\u00c1\u00ae\u00d9\u0094\u0015\u0010\u00ac\u001a\u0080P\u00a8\u0098:\u0092\u008dd\u00eb\u00f1\u00ca\u00b4\r\b\u00be2\u00ce\u00d7\u00be\u0015j\u00aa\u0002\u00a3-\u00a4\u00dc\u00ce\"B \u00d1*\u009aj\u00ee?t\u0082\u0093\u0010\u00dd\u0007\u001a\rL \u0001\u0082\u0013(\u00c1\u00b6a\u00f9\u00bc3\u0010\u00deI\u00e6\u00ef!<\"\u00e4\u0001\u00d4v\u000b\u00cc\u00c0&\u00b2(\u009f\u0014&G\u00b4-\u00a3}\u00f0\u00f2\u00ae\u00dcQ\u0098\u00e7\u00f4}\u009b\u0002\u00ac\u0014@\u00a5x\u0084\u00cc\u00fa\u00a6\u00a8V\n\u00da\u00f4\u008ea\u00d2g\u00f0H\u008c\u0018\u00cd\u00f7\u00c9\u00f8\u00d8$J$\u001a\u00f1\u00f3\u0082J\u0099_v\u0088\u00fd\u00db\u00f4\u00fc\u0016MB \u0087\u00dcT\u0016\u00e7\u00e9T\u00a7\u00ea\u00a0\u00f6\u00af\u000b\u00c7\u00a9\u00d4\u00e2\u0086!7\u001d\u00a2\u0093F$\n{\u00c2\u00b7\"YB";
                        var17_6 = "\u00b9\u00ac\u00ce\u0015a\u00b9\u00e1\u00a2\u00da\u0014\u00a9\u0000\u00e7M*\u0089\u0018\u00dc\u009d\u00c3\f\u00fe\u0093\u00f6n\u0018Z\u00a1\u00a9&\u0086@~\u00f2\u0097\u00b1x\u00de.|\u00bc\u0010d\u000f8\u007f\u00de\u00c5Z\u00c2+7\u008ex\u00c8\f\u00fc\u00c6\u0010C\u00de\u00de\u00df\u00bd\u009c$'\\E\u0088\u00ab\u0006\u008e\u00bb\u009e8\u00aaG\u00bb\u00b9\u00e9\u00fb\u001fs\u00c1\u00ae\u00d9\u0094\u0015\u0010\u00ac\u001a\u0080P\u00a8\u0098:\u0092\u008dd\u00eb\u00f1\u00ca\u00b4\r\b\u00be2\u00ce\u00d7\u00be\u0015j\u00aa\u0002\u00a3-\u00a4\u00dc\u00ce\"B \u00d1*\u009aj\u00ee?t\u0082\u0093\u0010\u00dd\u0007\u001a\rL \u0001\u0082\u0013(\u00c1\u00b6a\u00f9\u00bc3\u0010\u00deI\u00e6\u00ef!<\"\u00e4\u0001\u00d4v\u000b\u00cc\u00c0&\u00b2(\u009f\u0014&G\u00b4-\u00a3}\u00f0\u00f2\u00ae\u00dcQ\u0098\u00e7\u00f4}\u009b\u0002\u00ac\u0014@\u00a5x\u0084\u00cc\u00fa\u00a6\u00a8V\n\u00da\u00f4\u008ea\u00d2g\u00f0H\u008c\u0018\u00cd\u00f7\u00c9\u00f8\u00d8$J$\u001a\u00f1\u00f3\u0082J\u0099_v\u0088\u00fd\u00db\u00f4\u00fc\u0016MB \u0087\u00dcT\u0016\u00e7\u00e9T\u00a7\u00ea\u00a0\u00f6\u00af\u000b\u00c7\u00a9\u00d4\u00e2\u0086!7\u001d\u00a2\u0093F$\n{\u00c2\u00b7\"YB".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = Mode25.calcString_458(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00d9U~n\u00c7\u0005H9\u0015\u00c3\u00db,1\u00f732 \u0003\u00bd\u00af\u00891^\u00cc\b>\u00b5~\u008e\u00c2\u0090\u00a8\t\u0011=\u0005\u00a1\u0087u~:0\u0099\u00bbg=a+\u000e";
                            var17_6 = "\u00d9U~n\u00c7\u0005H9\u0015\u00c3\u00db,1\u00f732 \u0003\u00bd\u00af\u00891^\u00cc\b>\u00b5~\u008e\u00c2\u0090\u00a8\t\u0011=\u0005\u00a1\u0087u~:0\u0099\u00bbg=a+\u000e".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = Mode25.calcString_458(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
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
                Mode25.listOfString = var18_3;
                Mode25.listOfString_1 = new String[12];
                Mode25.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "e\u00cf\u000f+o\u00cf)\u0000\u00b7l\u00ec\u00be)|\u0098%9\u00f2\u001cN\u00c5\u0017\u0090\u00c7";
                var5_15 = "e\u00cf\u000f+o\u00cf)\u0000\u00b7l\u00ec\u00be)|\u0098%9\u00f2\u001cN\u00c5\u0017\u0090\u00c7".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        Mode25.listOfLong = var6_12;
        Mode25.listOfInteger = new Integer[3];
        5064927755487634982L ^ var20;
        Mode25.CONTROL = new Mode25(0.5, 2.3);
        9175649722049091566L ^ var20;
        Mode25.FIREWORK = new Mode25(0.1, 2.0);
        1632856848762069590L ^ var20;
        Mode25.BOOST = new Mode25(0.1, 2.0);
        5074406735999503792L ^ var20;
        Mode25.PACKET = new Mode25(1.0, 5.5);
        5853562074479163540L ^ var20;
        Mode25.BOUNCE = new Mode25(0.1, 2.0);
        145383119361273108L ^ var20;
        Mode25.PITCH_PILOT = new Mode25(0.1, 2.0);
        4156295748324172163L ^ var20;
        1412972061181660999L ^ var20;
        Mode25.OFF = new Mode25(0.0, 0.0);
        Mode25.CONST_2076 = Mode25.getMode25Array();
        Mode25.listOfString[0] = "*-*Pw\u00a4\u00efc";
        Mode25.listOfString[2] = "\u0091\u00e72|\u00e9i\u00d2\u00df";
        Mode25.listOfString[3] = "\u0096\u00c1cN\u00cd\u0094\u00ef\r";
        Mode25.listOfString[11] = "\u00bc\u00d8\u00afe{p-\u00aa`\u008b\u0092c6\u00c5\u008c\u00b3";
        Mode25.listOfString_2[11] = "java/lang/Void";
        Mode25.listOfString_2[13] = "java/lang/Double";
        Mode25.listOfString_2[16] = "java/lang/Boolean";
    }

    public static Mode25 valueOf(String string) {
        long l = longValue ^ 0x227D3976ABFL;
        return Enum.valueOf(Mode25.class, string);
    }

    public static Mode25[] values() {
        long l = longValue ^ 0x2BC8A0E5EAEL;
        return (Mode25[])CONST_2076.clone();
    }

    private static /* synthetic */ Mode25[] getMode25Array() {
        long l = longValue ^ 0x567A40F77442L;
        long cfr_ignored_0 = 0x6A3E3EF8656AFEBEL ^ l;
        Mode25[] mode25Array = new Mode25[7];
        mode25Array[3 >> 2] = CONTROL;
        mode25Array[3 >> 1] = FIREWORK;
        mode25Array[2] = BOOST;
        mode25Array[3] = PACKET;
        mode25Array[4] = BOUNCE;
        mode25Array[5] = PITCH_PILOT;
        long cfr_ignored_1 = 0x633701078C7022B0L ^ l;
        mode25Array[6] = OFF;
        return mode25Array;
    }

    private static String calcString_458(byte[] byArray) {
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

    private static String calcString_459(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xFA1;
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
            Mode25.listOfString_1[n2] = Mode25.calcString_458(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_663(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Mode25.calcString_459(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_743(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_664(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5665;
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
            Mode25.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_665(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Mode25.calcInt_664(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_744(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_666(long l, long l2) {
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
            case 0 -> 58;
            case 1 -> 47;
            case 2 -> 55;
            case 3 -> 44;
            case 4 -> 7;
            case 5 -> 24;
            case 6 -> 50;
            case 7 -> 21;
            case 8 -> 41;
            case 9 -> 1;
            case 10 -> 35;
            case 11 -> 9;
            case 12 -> 39;
            case 13 -> 42;
            case 14 -> 13;
            case 15 -> 49;
            case 16 -> 29;
            case 17 -> 43;
            case 18 -> 14;
            case 19 -> 46;
            case 20 -> 33;
            case 21 -> 16;
            case 22 -> 36;
            case 23 -> 48;
            case 24 -> 15;
            case 25 -> 6;
            case 26 -> 12;
            case 27 -> 23;
            case 28 -> 30;
            case 29 -> 18;
            case 30 -> 60;
            case 31 -> 40;
            case 32 -> 2;
            case 33 -> 8;
            case 34 -> 0;
            case 35 -> 62;
            case 36 -> 31;
            case 37 -> 32;
            case 38 -> 34;
            case 39 -> 10;
            case 40 -> 3;
            case 41 -> 53;
            case 42 -> 28;
            case 43 -> 56;
            case 44 -> 63;
            case 45 -> 38;
            case 46 -> 37;
            case 47 -> 61;
            case 48 -> 19;
            case 49 -> 4;
            case 50 -> 54;
            case 51 -> 25;
            case 52 -> 52;
            case 53 -> 57;
            case 54 -> 11;
            case 55 -> 51;
            case 56 -> 59;
            case 57 -> 27;
            case 58 -> 22;
            case 59 -> 20;
            case 60 -> 17;
            case 61 -> 5;
            case 62 -> 45;
            default -> 26;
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
        Mode25.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_568() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "F\u0002d^<ZZ\u0018f\u0002&NJ\u001b-\u0013\"FL\u001ew^'BY\u001c-\u01a6";
        objectArray[1] = "j\u000fs\b\u0019\u0018C6o\u0012\u001bDY\"\u007f\u0011PU]*y\u0014\n\u0018X.l\u0016P\u01e0\n";
        objectArray[2] = "?\u001aQM?&#\u0000S\u0011%23\u0003\u0018\u0000\"!5FX\f9:6\u0001U\u00029:?\u0006\u0018\u00174#5Fx\f9:6\u0001U\u00029:?\u0006";
        objectArray[3] = "B\fnz\u0011uI\u0003\u007f5lmZ\u0004v|";
        objectArray[4] = "\u001c/~0\u0000v\u00005|l\u001ab\u001067}\u001dq\u0016slj\u001bo\u0000sMw\u001ff\u0001";
        objectArray[5] = "+\"g\t\u0017` -vF|b4.";
        objectArray[6] = "\"x<6l\u0012)w-y\u0001\u0012)j9";
        objectArray[7] = "\u001e&-Nuz7\u001f1Tw&-\u000b!W<7)\u0003'Rfz,\u00072P<\u0182~";
        objectArray[8] = "\u0013\u000fo]\u0014n\u000f\u0015m\u0001\u000ez\u001f\u0016&\u0010\ti\u0019S{\u0016\u0012o\u0015\u0013o]$t\u0013\u0011m\u0012\bH\u0019\t|\u001a\b|";
        objectArray[9] = "rZ\t5\u0019Pn@\u000bi\u0003D~C@x\u0004Wx\u0006\u001d~\u001fQtF\t58@i\\\u0007u\f";
        objectArray[10] = "\u000f\u0006X\u001e\u0017j&?D\u0004\u00156<+T\u0007^';8RB\u0003! >^\u0002\u0017j\u0007/C\u0018\u0019*3q";
        objectArray[11] = Void.TYPE;
        Mode25.listOfString_2[11] = "java/lang/Void";
        objectArray[12] = "]2\u0000 _yV=\u0011o5zB1\u001a$";
        objectArray[13] = Double.TYPE;
        Mode25.listOfString_2[13] = "java/lang/Double";
        objectArray[14] = "ld'qA}p~%-[i`}n<\\zf83:G|jx'q}}nt%-`mwb)1T";
        objectArray[15] = "~\u00049\u0019\f\u0011u\u000b(V`\u0012{\t*\u0019L";
        objectArray[16] = Boolean.TYPE;
        Mode25.listOfString_2[16] = "java/lang/Boolean";
        objectArray[17] = "_i^\u000bsMTfOD\u0012C_mK\u001e";
        objectArray[18] = "!\u0007Y\b\u0004%y\u001bL9&\u0002\u0000;m~)E!\u0007Y\b\u0004%y\u001bL";
        objectArray[19] = "\u0002\u0016j[l\u0004Z\n\u007fjl\u000f\u000e\u001b`\u0007\u007f\r\u0019\u0017c\f\u0005Y\u0003\u001ff\u0018u\u0002\nIa";
        objectArray[20] = "!Top?\u0012yHzA\u0011<\b4f!8C/T>=-";
        objectArray[21] = "'\\\"\u000f\fBy\u0011*T=TuL\u0012OWft\\5S[Rb v\f[_f\u0010;MEB\u0019\u001f1]@D(^.@\u0001=";
        objectArray[22] = "^i\u00104D,U(E!4;\u0007q\\5s+n$\u0018;O8\u0004zJ<NE^i\u00104D,U(E!4";
        objectArray[23] = "t#,QuW,?9`\u04557/=%\u001c,\u0006q1.\u0012\u001c";
        objectArray[24] = "m.\u0016]?c52\u0003l\u0183\u000360\u001f\u0010f2h<\u0014\u001e";
        objectArray[25] = "\u007fOz\u001c8$'So-8/sBp@+-dNsK\n<uBx-8y&K}NnzqT";
        objectArray[26] = "q:\u000eA^&)&\u001bp^-}7\u0004\u001dM/j;\u0007\u0016r/f\u0001\u0018\u001dZ*\u00163]NS/ue^\u0019L";
        objectArray[27] = "T\u0003X7\u00152\\\u000e\u0016ijtT\u001a\u0014?-d=\u0014Yn\u001b0^\u0017\u000b\"\u0011\nT\u0003X7\u00152\\\u000e\u0016ij";
        objectArray[28] = "gkx\u00029V1h/\u001dPTh=<\u000b5Xh*/\u0002P\u000475=\u001b:Ze2<f9\b02/\u0005o\u000bg-F";
        objectArray[29] = "\u0014\u0012O\r\u0000<L\u000eZ<1\u001d/9ak1\u001d75}<\u000e<\u001dCH\\V \b";
        objectArray[30] = "p3?'\u0007\f(/*\u00166%\\\u0010\u001cJn\u000bw=`\u007f\u000eSk(";
        objectArray[31] = "`C:[&U8\u0010{\u0016J\u001aY\u0014~\b1\tfM|\u0016z6c\u0015'\u0011u\t:\u00179ZJ";
        objectArray[32] = "\u0019=+\f6c^gvTF\u007fLd;Z\u0001o%<+NvdT<8\u0007+\u0001\u001f;$Ly>F9:\u0007F=\u0018m}G$zB0%7";
        objectArray[33] = "*Z+\u001d-CrF>,\u000ed\u0010|\u000eaDD-TtE$\u001c1A";
        objectArray[34] = "\u00021yv\u0014\u001cZ-lG7;\"\nKG\u001a\u001c\u000b`~'B\u0000\u001e";
        objectArray[35] = "B\u0000&Ezs\u001a\u001c3t]R\u007f-\u00173IP%\u0007(\u001a\"zE_4\u000f";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "Z\u001fE\u001a@Y\u000fI]\r \u0014a\u001a\u001b\u0002[\u0007^C\u0019\u001c\u00108[\u001bB\u001b\u001f\u0007\u0002\u0019\\P ";
    }

    private static Class calcClass_502(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode25.calcInt_666(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode25.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1506(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1507(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1508(long l, long l2) {
        int n = Mode25.calcInt_666(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode25.calcClass_502(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode25.calcClass_502(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode25.calcField_1506(clazz3, string2, clazz2)) != null) {
                    Mode25.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode25.calcField_1507(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode25.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode25.calcClass_502(1247266956409400L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1506(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1507(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1508(long l, long l2) {
        int n = Mode25.calcInt_666(l, l2);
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
                clazz3 = Mode25.calcClass_502(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode25.calcClass_502(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode25.calcMethod_1506(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode25.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode25.calcClass_502(1247266956409400L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode25.calcMethod_1507(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode25.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode25.calcClass_502(1247266956409400L, 0L);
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

    private static MethodHandle calcMethodHandle_502(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ce' || c == 'y' || c == '\u00c2' || c == '\u00d5') {
                field = Mode25.calcField_1508(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ce' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'y' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode25.calcMethod_1508(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_664(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode25.calcMethodHandle_502(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_745(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode25.class, "calcObject_663", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Mode25.class, "calcInt_665", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Mode25.class, "calcObject_664", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

