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
import java.time.Duration;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class DrawModeUtil2
extends ToggleableModule {
    private final NumberSetting<Integer> numberSetting;
    public static DrawModeUtil2 drawModeUtil2;
    private final BooleanSetting booleanSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final long[] listOfLong_1;
    private static final Long[] listOfLong_2;
    private static final Map map_2;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public DrawModeUtil2() {
        long l = longValue ^ 0x72A28178F24EL;
        long cfr_ignored_0 = 0x5B16AD7959FDD554L ^ l;
        long cfr_ignored_1 = 0x4FA7DDB5844E47AL ^ l;
        super("ClientSideTime", "Set the time client-side", ModuleCategory.WORLD);
        DrawModeUtil2 drawModeUtil2 = this;
        long cfr_ignored_2 = 0x45071970AA9CDDB2L ^ l;
        this.booleanSetting = new BooleanSetting("RealLife", (2 & 5) != 0);
        DrawModeUtil2 drawModeUtil22 = this;
        long cfr_ignored_3 = 0x687B419C4F163DDEL ^ l;
        long cfr_ignored_4 = 0x1CFA25A6E0C8DCE9L ^ l;
        long cfr_ignored_5 = 0x4B0FA2FBBA2F054AL ^ l;
        drawModeUtil2.numberSetting = new NumberSetting<Integer>("Time", 6000, 5 >> 3, 24000).setVisibility(() -> {
            long l = longValue ^ 0x15722ABB91A1L;
            String[] stringArray = FastBreak.getStringArray_12();
            boolean bl = (Boolean)this.booleanSetting.getValue();
            if (stringArray != null) {
                if (!bl) {
                    return (2 ^ 3) != 0;
                }
                bl = false;
            }
            return bl;
        });
        DrawModeUtil2.drawModeUtil2 = this;
        Setting[] settingArray = new Setting[2];
        settingArray[3 >> 2] = this.booleanSetting;
        settingArray[4 ^ 5] = this.numberSetting;
        DrawModeUtil2.drawModeUtil2.registerSettings(settingArray);
    }

    public long getLong_1() {
        long l = longValue ^ 0x18401B3BF753L;
        String[] stringArray = FastBreak.getStringArray_12();
        int n = ((Boolean)this.booleanSetting.getValue()).booleanValue();
        if (stringArray != null) {
            if (n != 0) {
                long l2;
                long l3 = 0x53784CB999213B41L ^ l;
                l3 = 0x4F6C3CCED56CD4CEL ^ l;
                l3 = 0x6B96E17EB1DA0387L ^ l;
                l3 = 0x17A9A20B0E9F3747L ^ l;
                l3 = 0x14C9C20DB9D97B31L ^ l;
                l3 = l2 = (Duration.between(LocalTime.MIDNIGHT, LocalTime.now()).getSeconds() * 1000L / 60L / 60L - 6000L) % 24000L;
                if (stringArray != null) {
                    if (l3 < 0L) {
                        long cfr_ignored_5 = 0x665BF0598DD71DCAL ^ l;
                        l2 = 24000L + l2;
                    }
                    l3 = l2;
                }
                return l3;
            }
            n = (Integer)this.numberSetting.getValue();
        }
        return n;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block26: {
            block25: {
                block24: {
                    block23: {
                        block22: {
                            block21: {
                                DrawModeUtil2.longValue = VectorUtil.calcUtil3_2(-7074662752110302719L, 4481772149873084740L, MethodHandles.lookup().lookupClass()).calcLong_10(154444800254564L);
                                DrawModeUtil2.listOfObject = new Object[43];
                                DrawModeUtil2.listOfString_2 = new String[43];
                                DrawModeUtil2.doVoid_692();
                                DrawModeUtil2.map = new HashMap<K, V>(13);
                                var22 = DrawModeUtil2.longValue ^ 62323045399570L;
                                var24_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                v0 = SecretKeyFactory.getInstance("DES");
                                v1 = new byte[8];
                                v2 = v1;
                                v1[0] = (byte)(var22 >>> 56);
                                for (var25_2 = 1; var25_2 < 8; ++var25_2) {
                                    v2 = v2;
                                    v2[var25_2] = (byte)(var22 << var25_2 * 8 >>> 56);
                                }
                                var24_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                                var31_3 = new String[4];
                                var29_4 = 0;
                                var28_5 = "b9hZE\u00f04\u00e6\u00fa/\u00dea(\u00ec\u001eF\u00f0\u00e9\u00d0`w\u00dc \u0082\u0098\u000f\u00e1\u00b3s\u00d4\u00d7\u008bN\u00e1\u00d8$\u008c\u00b2J\u009eR&\u00e5jD;\u00ccJ \t\u0004\u000e\u00b5\u0016{\u00c9l\u00d8\u00e3\u00ba\b\t\u00bf\r\u00dc\u00855\u00c5\f\u00fb\u00ccKa\u0096O\u00dd\u00b1\u00e1\r\\'";
                                var30_6 = "b9hZE\u00f04\u00e6\u00fa/\u00dea(\u00ec\u001eF\u00f0\u00e9\u00d0`w\u00dc \u0082\u0098\u000f\u00e1\u00b3s\u00d4\u00d7\u008bN\u00e1\u00d8$\u008c\u00b2J\u009eR&\u00e5jD;\u00ccJ \t\u0004\u000e\u00b5\u0016{\u00c9l\u00d8\u00e3\u00ba\b\t\u00bf\r\u00dc\u00855\u00c5\f\u00fb\u00ccKa\u0096O\u00dd\u00b1\u00e1\r\\'".length();
                                var27_7 = 48;
                                var26_8 = -1;
lbl23:
                                // 2 sources

                                while (true) {
                                    v3 = ++var26_8;
                                    v4 = var28_5.substring(v3, v3 + var27_7);
                                    v5 = -1;
                                    break block21;
                                    break;
                                }
lbl28:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = DrawModeUtil2.calcString_623(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    var28_5 = "\u00baj\u0085\u001c\u00feN\u00b1\u0003\u000b\u00ec\t\u008f\u00c5\u00de\u00b6\u0015\u0018\u00ec\u00fc|\n\u00a2\u000f\u0010\u009b\u00d1K\u00f5$\u00d5'2\u00f9O\u00fb\u00bd\u00fd\u00a6\u00e7\u00e7\u0081";
                                    var30_6 = "\u00baj\u0085\u001c\u00feN\u00b1\u0003\u000b\u00ec\t\u008f\u00c5\u00de\u00b6\u0015\u0018\u00ec\u00fc|\n\u00a2\u000f\u0010\u009b\u00d1K\u00f5$\u00d5'2\u00f9O\u00fb\u00bd\u00fd\u00a6\u00e7\u00e7\u0081".length();
                                    var27_7 = 16;
                                    var26_8 = -1;
lbl37:
                                    // 2 sources

                                    while (true) {
                                        v6 = ++var26_8;
                                        v4 = var28_5.substring(v6, v6 + var27_7);
                                        v5 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl42:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = DrawModeUtil2.calcString_623(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var32_9 = var24_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                        DrawModeUtil2.listOfString = var31_3;
                        DrawModeUtil2.listOfString_1 = new String[4];
                        DrawModeUtil2.map_1 = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                        v7 = SecretKeyFactory.getInstance("DES");
                        v8 = new byte[8];
                        v9 = v8;
                        v8[0] = (byte)(var22 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            v9 = v9;
                            v9[var12_11] = (byte)(var22 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                        var17_12 = new long[2];
                        var14_13 = 0;
                        var15_14 = "\u00b1\u00cd\r\u007f\u00d1\u00a4A<<\u0010\"\u0084\u009ao\u00d1m";
                        var16_15 = "\u00b1\u00cd\r\u007f\u00d1\u00a4A<<\u0010\"\u0084\u009ao\u00d1m".length();
                        var13_16 = 0;
                        while (true) {
                            break block23;
                            break;
                        }
lbl76:
                        // 1 sources

                        while (true) {
                            var17_12[v10] = ((long)var21_19[0] & 255L) << 56 | ((long)var21_19[1] & 255L) << 48 | ((long)var21_19[2] & 255L) << 40 | ((long)var21_19[3] & 255L) << 32 | ((long)var21_19[4] & 255L) << 24 | ((long)var21_19[5] & 255L) << 16 | ((long)var21_19[6] & 255L) << 8 | (long)var21_19[7] & 255L;
                            if (var13_16 < var16_15) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                    v10 = var14_13++;
                    var19_18 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[2] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                    var21_19 = var11_10.doFinal(new byte[]{(byte)(var19_18 >>> 56), (byte)(var19_18 >>> 48), (byte)(var19_18 >>> 40), (byte)(var19_18 >>> 32), (byte)(var19_18 >>> 24), (byte)(var19_18 >>> 16), (byte)(var19_18 >>> 8), (byte)var19_18});
                    ** while (true)
                }
                DrawModeUtil2.listOfLong = var17_12;
                DrawModeUtil2.listOfInteger = new Integer[2];
                DrawModeUtil2.map_2 = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v11 = SecretKeyFactory.getInstance("DES");
                v12 = new byte[8];
                v13 = v12;
                v12[0] = (byte)(var22 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v13 = v13;
                    v13[var1_21] = (byte)(var22 << var1_21 * 8 >>> 56);
                }
                var0_20.init(2, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[6];
                var3_23 = 0;
                var4_24 = "\u00e6\u008aa\u008cioi\u00da\"@\u001c,\u0082\u00b8\u007f_\u00ed\u0003\u00fd*|M\u00cd<iLr2\u00bd\u00c0\u00c1\u0004";
                var5_25 = "\u00e6\u008aa\u008cioi\u00da\"@\u001c,\u0082\u00b8\u007f_\u00ed\u0003\u00fd*|M\u00cd<iLr2\u00bd\u00c0\u00c1\u0004".length();
                var2_26 = 0;
                while (true) {
                    var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                    v14 = var6_22;
                    v15 = var3_23++;
                    v16 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[2] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                    v17 = -1;
                    break block25;
                    break;
                }
lbl115:
                // 1 sources

                while (true) {
                    v14[v15] = v18;
                    if (var2_26 < var5_25) ** continue;
                    var4_24 = "j\u00fc\u0084\u00d9*\u0015\u0090C{Q\u00b2\u00fc2\u0082\\\u00b9";
                    var5_25 = "j\u00fc\u0084\u00d9*\u0015\u0090C{Q\u00b2\u00fc2\u0082\\\u00b9".length();
                    var2_26 = 0;
                    while (true) {
                        var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                        v14 = var6_22;
                        v15 = var3_23++;
                        v16 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[2] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                        v17 = 0;
                        break block25;
                        break;
                    }
                    break;
                }
lbl128:
                // 1 sources

                while (true) {
                    v14[v15] = v18;
                    if (var2_26 < var5_25) ** continue;
                    break block26;
                    break;
                }
            }
            var8_28 = v16;
            var10_29 = var0_20.doFinal(new byte[]{(byte)(var8_28 >>> 56), (byte)(var8_28 >>> 48), (byte)(var8_28 >>> 40), (byte)(var8_28 >>> 32), (byte)(var8_28 >>> 24), (byte)(var8_28 >>> 16), (byte)(var8_28 >>> 8), (byte)var8_28});
            v18 = ((long)var10_29[0] & 255L) << 56 | ((long)var10_29[1] & 255L) << 48 | ((long)var10_29[2] & 255L) << 40 | ((long)var10_29[3] & 255L) << 32 | ((long)var10_29[4] & 255L) << 24 | ((long)var10_29[5] & 255L) << 16 | ((long)var10_29[6] & 255L) << 8 | (long)var10_29[7] & 255L;
            switch (v17) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl141:
                // 1 sources

                ** continue;
            }
        }
        DrawModeUtil2.listOfLong_1 = var6_22;
        DrawModeUtil2.listOfLong_2 = new Long[6];
        DrawModeUtil2.listOfString[2] = "\u00a2]\u0091\u00b2~\u00ba!H";
        DrawModeUtil2.listOfString_2[11] = "java/lang/Integer";
        DrawModeUtil2.listOfString_2[13] = "java/lang/Boolean";
        DrawModeUtil2.listOfString_2[14] = "java/lang/Long";
        DrawModeUtil2.listOfString_2[21] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_320(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_623(byte[] byArray) {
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

    private static String calcString_624(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x626E;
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
            DrawModeUtil2.listOfString_1[n2] = DrawModeUtil2.calcString_623(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_828(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = DrawModeUtil2.calcString_624(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_935(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_831(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x35CB;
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
            DrawModeUtil2.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_832(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = DrawModeUtil2.calcInt_831(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_936(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static long calcLong_30(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x550B;
        if (listOfLong_2[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong_1[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_2.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_2.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            long l4 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            DrawModeUtil2.listOfLong_2[n2] = l4;
        }
        return listOfLong_2[n2];
    }

    private static long calcLong_31(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = DrawModeUtil2.calcLong_30(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite calcCallSite_937(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_833(long l, long l2) {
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
            case 0 -> 55;
            case 1 -> 38;
            case 2 -> 47;
            case 3 -> 19;
            case 4 -> 31;
            case 5 -> 41;
            case 6 -> 20;
            case 7 -> 28;
            case 8 -> 63;
            case 9 -> 51;
            case 10 -> 61;
            case 11 -> 6;
            case 12 -> 16;
            case 13 -> 53;
            case 14 -> 21;
            case 15 -> 34;
            case 16 -> 10;
            case 17 -> 44;
            case 18 -> 35;
            case 19 -> 36;
            case 20 -> 1;
            case 21 -> 58;
            case 22 -> 49;
            case 23 -> 24;
            case 24 -> 27;
            case 25 -> 52;
            case 26 -> 15;
            case 27 -> 48;
            case 28 -> 4;
            case 29 -> 12;
            case 30 -> 2;
            case 31 -> 32;
            case 32 -> 60;
            case 33 -> 40;
            case 34 -> 42;
            case 35 -> 30;
            case 36 -> 22;
            case 37 -> 26;
            case 38 -> 7;
            case 39 -> 56;
            case 40 -> 18;
            case 41 -> 37;
            case 42 -> 9;
            case 43 -> 11;
            case 44 -> 0;
            case 45 -> 59;
            case 46 -> 8;
            case 47 -> 33;
            case 48 -> 43;
            case 49 -> 23;
            case 50 -> 57;
            case 51 -> 5;
            case 52 -> 13;
            case 53 -> 50;
            case 54 -> 25;
            case 55 -> 3;
            case 56 -> 14;
            case 57 -> 17;
            case 58 -> 46;
            case 59 -> 62;
            case 60 -> 54;
            case 61 -> 39;
            case 62 -> 29;
            default -> 45;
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
        DrawModeUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_692() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "7b[%\b++xYy\u0012?;{\u0012h\u00167=~H%\u00133(|\u0012\u019b";
        objectArray[1] = "]#S`3J(\u0003Xo\"\u0005U\u001bKh+L=";
        objectArray[2] = "D~y\u001c<\u001fGrjS^\u0004M~c){\u0006K";
        objectArray[3] = "M2#\u00038jQ(!_\"~A+jN%mGn7H>kK.#\u0003\u0019zV4-C-";
        objectArray[4] = "\u001e\u007fN(?\u001c\u0015p_g^\u0012\u001e{[=";
        objectArray[5] = "\t\u0018E>\\D\u0015\u0002GbFP\u0005\u0001\fsBX\u0003\u0004V>G\\\u0016\u0006\f\u026e";
        objectArray[6] = "h\u0019\u007f/obh\u0019hscmrRhmcxu#:43";
        objectArray[7] = "h~tj\u0016;tdv6\f/dg='\u000b<b\"`!\u0010:nbtj*;jnv67+sxz*\u0003";
        objectArray[8] = "\u001dL\u0014m*M\u001e@\u0007\"@L\u0005L\u0016ekW";
        objectArray[9] = "{zO\u0015\u001c\u0002xv\\ZF\u0013|kV\u0006S\u001a?O\\\u0019B\u0019czU";
        objectArray[10] = "\u0010L+MG\u000e\u001bC:\u0002 \f\u000eH:I\u001b";
        objectArray[11] = Integer.TYPE;
        DrawModeUtil2.listOfString_2[11] = "java/lang/Integer";
        objectArray[12] = "\u0014s5o7V\u001f|$ [U\u0011~&ow";
        objectArray[13] = Boolean.TYPE;
        DrawModeUtil2.listOfString_2[13] = "java/lang/Boolean";
        objectArray[14] = Long.TYPE;
        DrawModeUtil2.listOfString_2[14] = "java/lang/Long";
        objectArray[15] = "4&A\u000bf\u0014(<CW|\u00008?\bF{\u0013>zU@`\u00152:A\u000bV\u000e48CDz2> RLz\u0006";
        objectArray[16] = "%\u0014\u001c:/99\u000e\u001ef5-)\rUw1%/\b\u000f:<<#H\u000e`4 9H\u0014v7))\u0012\b:\r +\u001f\u001ef\u0010)9\u0015\u001as8";
        objectArray[17] = "O\u00156U\u00132D\u001a'\u001an*W\u001d.S";
        objectArray[18] = "-\u0018 9\u001eJ1\u0002\"e\u0004^!\u0001it\u0000V'\u000439\rO+D!r\rK7\u0018\"9\u0001P&\u001f+rBr-\u000e2{\t|#\u001e\"p\u0003M;";
        objectArray[19] = "96\u001f\u0007sD%,\u001d[iP5/VJmX3*\f\u0007`A?j\u001eL`E#6\u001d\u0007l^21\u0014L/|9 \rEd";
        objectArray[20] = "JfU;pGc_I!r\u001byKY\"9\n~X_gd\fe^S'pGBON=~\u0007v\u0011";
        objectArray[21] = Void.TYPE;
        DrawModeUtil2.listOfString_2[21] = "java/lang/Void";
        objectArray[22] = "!8h\u0003\u0013k?0rL[k%:j\u000bRpe\u001bq\rQ{*7M\u0017Mn'0{\u0010";
        objectArray[23] = "~_w\u000fY-bEuSC9rF>BG1tCd\u000fJ(x\u0003bDE<t_>eY9f`\u007fEN";
        objectArray[24] = "yP8RI\u0003;Y} \u028c?6V?A[]8K4 ";
        objectArray[25] = "1<\fL#kqy^UHUJJzk\u0007PW\u0006\u0006\u0010xv`}FU*o";
        objectArray[26] = "\fo\u0004U\n:P:\u000eT39Z1\u0014Ft)3eX\u0016WwV0\u0002D\u000eG\fo\u0004U\n:P:\u000eT3";
        objectArray[27] = "|[jd\u0007W,O0~;S+MRw_A+16o\u000bL|Tvl\u0003BF";
        objectArray[28] = "9\u0011k\u0005\u0003\u00060Wl\u0006q\u0007`\n)\u00156\u0017\t_eD\u0000\u0006d\u001cn\u0018\u001by9\u0011k\u0005\u0003\u00060Wl\u0006q";
        objectArray[29] = "1}s\u0004)Lb,u^SD\ryd\u0004b]dt7H6-1+4\u000b#D<xx_S";
        objectArray[30] = "DEZ{`<_FWg\ry.NA}<dSJ\u0000\"pUDYX(<(@\u0018\u0007d\r";
        objectArray[31] = "Z9<\u001a\u000e\u000f\th:@t\u0275f=}]J\u0014\u0007n,[\u0010";
        objectArray[32] = "]\u001287\u0006c\u000eC>m|\u0295a\u0017}b\u0004:^[.iG";
        objectArray[33] = "?\u000f>\ndak\u00165\u001f^ho\u0017.\u00183d\u0002U+\u001a<<9\u000bm\u0018d\u0002<\u0011>\u0017`9bW<O^?f\u0004.O=k\u007f\u000f;u";
        objectArray[34] = "YH\u0016\u0003\f\u001f\f\\\u001a\ns.uw.>s\u001aWQ\u001b\r\u001dOC]\u0012";
        objectArray[35] = "a\u007f\u0005R A!:WKK\\<:5\u000eq\n=.NN4X$E";
        objectArray[36] = "\u0001d\u000fc~\u0012]1\u0005bG\u000eX\"<t#\u0012S^R,z\u000b\u000e;\u0007v(R>";
        objectArray[37] = "^\u0016zPGVWP}S5C\t\u000e!@\\O0\u0000!PX)_Xy\\JD\u001cS%G5";
        objectArray[38] = "ax\u0016\u007fp\u001f1c_(K\u0007`m\u000e47\u0010wY\u000237\u001ckm\u0014O&Ltd\u001f4uL`ao!rC0o\t\u007fuEk\u0002";
        objectArray[39] = "4~x}M\u001d`gshw\u0011dfLo\u001c\u0019ovl\u0002\u001e\u0014n+u`\u000eA{s\u0017";
        objectArray[40] = ".;\u0001(\u0018x}j\u0007rb\u0199\u0012j\u0004k\u0018#.9\u001ej\b";
        objectArray[41] = ";\u000f2{l5w\\98TqkO\u0007b/klR=b({\u0006]>=lgh\u000fhz>\n;\u000f2{l5w\\98T";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "{p\u001dW#Of%\u0011V[\u0005\u0014 \u0006Rj\u0018i$G\r&)~7\u001f\u0007jTzv@K[";
    }

    private static Class calcClass_611(long l, long l2) {
        Class<?> clazz = null;
        int n = DrawModeUtil2.calcInt_833(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            DrawModeUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1833(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1834(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1835(long l, long l2) {
        int n = DrawModeUtil2.calcInt_833(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = DrawModeUtil2.calcClass_611(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = DrawModeUtil2.calcClass_611(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = DrawModeUtil2.calcField_1833(clazz3, string2, clazz2)) != null) {
                    DrawModeUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = DrawModeUtil2.calcField_1834(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        DrawModeUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = DrawModeUtil2.calcClass_611(299736556509199L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1833(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1834(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1835(long l, long l2) {
        int n = DrawModeUtil2.calcInt_833(l, l2);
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
                clazz3 = DrawModeUtil2.calcClass_611(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = DrawModeUtil2.calcClass_611(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = DrawModeUtil2.calcMethod_1833(clazz, string, clazz2, n2, classArray2)) != null) {
                        DrawModeUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = DrawModeUtil2.calcClass_611(299736556509199L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = DrawModeUtil2.calcMethod_1834(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        DrawModeUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = DrawModeUtil2.calcClass_611(299736556509199L, 0L);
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

    private static MethodHandle calcMethodHandle_611(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f8' || c == 'M' || c == '\u00f2' || c == '$') {
                field = DrawModeUtil2.calcField_1835(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'M' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = DrawModeUtil2.calcMethod_1835(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'G' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_829(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = DrawModeUtil2.calcMethodHandle_611(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_938(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(DrawModeUtil2.class, "calcObject_828", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(DrawModeUtil2.class, "calcInt_832", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(DrawModeUtil2.class, "calcLong_31", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_3() {
        try {
            return MethodHandles.lookup().findStatic(DrawModeUtil2.class, "calcObject_829", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

