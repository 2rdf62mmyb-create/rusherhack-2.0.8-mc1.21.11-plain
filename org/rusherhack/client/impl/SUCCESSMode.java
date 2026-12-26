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
import org.rusherhack.local.LocalAccess;

public final class SUCCESSMode
extends Enum<SUCCESSMode> {
    public static final /* enum */ SUCCESSMode CROSSHAIR_PRIORITY;
    private static final /* synthetic */ SUCCESSMode[] CONST_3556;
    public static final /* enum */ SUCCESSMode ENTITIES_BLOCKING;
    public static final /* enum */ SUCCESSMode DAMAGE_PRIORITY;
    public static final /* enum */ SUCCESSMode OUT_OF_RANGE;
    public static final /* enum */ SUCCESSMode INVALID_BLOCK;
    public static final /* enum */ SUCCESSMode SUCCESS;
    public static final /* enum */ SUCCESSMode SELF_DAMAGE;
    public static final /* enum */ SUCCESSMode DAMAGE_RATIO;
    public static final /* enum */ SUCCESSMode ABOVE_NOT_EMPTY;
    public static final /* enum */ SUCCESSMode INVALID_FACES;
    public static final /* enum */ SUCCESSMode OUT_OF_WALL_RANGE;
    private static final long longValue;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        SUCCESSMode.longValue = VectorUtil.calcUtil3_2(-6029311715855850000L, -8052627515053424407L, MethodHandles.lookup().lookupClass()).calcLong_10(203747034948073L);
                        var20 = SUCCESSMode.longValue ^ 47024545718103L;
                        SUCCESSMode.listOfObject = new Object[25];
                        SUCCESSMode.listOfString = new String[25];
                        SUCCESSMode.doVoid_970();
                        var12_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var13_2 = 1; var13_2 < 8; ++var13_2) {
                            v2 = v2;
                            v2[var13_2] = (byte)(var20 << var13_2 * 8 >>> 56);
                        }
                        var12_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var11_3 = new String[11];
                        var17_4 = 0;
                        var16_5 = "\u00d8\u00fe\u00b8\u007f\u00c9bp\u00c6#\u00ba5X\u0004D\u00d9a\u0010\u00f6\u00f1\u008b\u00d3\u001fz\u00b1\u00c5+\u0098\u0086=\u00f9\u00ddn\u008c\u0018b.|\u00ffY\u001e\u0004\u00ddy\u00d2\u00f2S\u00f5\u00e9XM\u00fe\u00b1\u0005\u0080B\u00e1\u0006,\b:\u008e\u00e4\u0000o\u008cW\u00be\u0010\u00af{\u00de\u00e2?\u00d2\u00d0t\u00d64\u00b4\u00a4\u00f7V\u0085Q\u0010\u009d\u009a\u0080\u0099\u0089C\u00d3\u001b\b?\u00aaN\u00f4\u00f4R\u009e\u0010\u00cf/\u00cd*\u00fb\u00f2\u00b3\u008d\u00fc6s0\u00c0Nt\u00ed\u0018d!\u00c6Da\u00c2\u00ba\u00c5\u00aco\u00d4q\u00c9\u00e1\u001e\u008e\u008b6\u00e9\u00c3\\L\u00a9\u0005\u0010\u0005\u00001n\u00be\u00c8\u00e9EJ\u00d5\u0089X\u00dc\u00acU(";
                        var18_6 = "\u00d8\u00fe\u00b8\u007f\u00c9bp\u00c6#\u00ba5X\u0004D\u00d9a\u0010\u00f6\u00f1\u008b\u00d3\u001fz\u00b1\u00c5+\u0098\u0086=\u00f9\u00ddn\u008c\u0018b.|\u00ffY\u001e\u0004\u00ddy\u00d2\u00f2S\u00f5\u00e9XM\u00fe\u00b1\u0005\u0080B\u00e1\u0006,\b:\u008e\u00e4\u0000o\u008cW\u00be\u0010\u00af{\u00de\u00e2?\u00d2\u00d0t\u00d64\u00b4\u00a4\u00f7V\u0085Q\u0010\u009d\u009a\u0080\u0099\u0089C\u00d3\u001b\b?\u00aaN\u00f4\u00f4R\u009e\u0010\u00cf/\u00cd*\u00fb\u00f2\u00b3\u008d\u00fc6s0\u00c0Nt\u00ed\u0018d!\u00c6Da\u00c2\u00ba\u00c5\u00aco\u00d4q\u00c9\u00e1\u001e\u008e\u008b6\u00e9\u00c3\\L\u00a9\u0005\u0010\u0005\u00001n\u00be\u00c8\u00e9EJ\u00d5\u0089X\u00dc\u00acU(".length();
                        var15_7 = 16;
                        var14_8 = -1;
lbl22:
                        // 2 sources

                        while (true) {
                            v3 = ++var14_8;
                            v4 = var16_5.substring(v3, v3 + var15_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl27:
                        // 1 sources

                        while (true) {
                            var11_3[var17_4++] = SUCCESSMode.calcString_978(var19_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            var16_5 = "\u00da\u00d0#(\u00c8Da\u00eb\u0088P\u00a2l\u00926\u00b5\u00c2d0|^\u001e\u0005\u00da\u00c4\u0010\u00cf/\u00cd*\u00fb\u00f2\u00b3\u008d\u0017y\u0099\u00e0D\u00f9;\u00f5";
                            var18_6 = "\u00da\u00d0#(\u00c8Da\u00eb\u0088P\u00a2l\u00926\u00b5\u00c2d0|^\u001e\u0005\u00da\u00c4\u0010\u00cf/\u00cd*\u00fb\u00f2\u00b3\u008d\u0017y\u0099\u00e0D\u00f9;\u00f5".length();
                            var15_7 = 24;
                            var14_8 = -1;
lbl36:
                            // 2 sources

                            while (true) {
                                v6 = ++var14_8;
                                v4 = var16_5.substring(v6, v6 + var15_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl41:
                        // 1 sources

                        while (true) {
                            var11_3[var17_4++] = SUCCESSMode.calcString_978(var19_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var12_1.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl53:
                        // 1 sources

                        ** continue;
                    }
                }
                SUCCESSMode.map = new HashMap<K, V>(13);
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
                var6_12 = new long[11];
                var3_13 = 0;
                var4_14 = "&:[\u0001\u00fe\u00a5v\u0091|\u00b2\u0002.\u00bc\u00d8\u00b0\u00bd\u00f4\u00a5\u00d6\u00df\u0010\u00cd\u00b6wq\u00fdD$\u0087\u00c5\u0099\u0080z\u0000\u009f\u00f5#0\u00bd\u00b7\u00cc\u00e3\u00a59\u00b73W\u00a0\u00838\u0016\u00d0\u00a3\u00a2\u00e0=\u00f4\r\u0085\u00c6],\f\u00f9cn\u00f9\u00adQ\u00f0#\u00be";
                var5_15 = "&:[\u0001\u00fe\u00a5v\u0091|\u00b2\u0002.\u00bc\u00d8\u00b0\u00bd\u00f4\u00a5\u00d6\u00df\u0010\u00cd\u00b6wq\u00fdD$\u0087\u00c5\u0099\u0080z\u0000\u009f\u00f5#0\u00bd\u00b7\u00cc\u00e3\u00a59\u00b73W\u00a0\u00838\u0016\u00d0\u00a3\u00a2\u00e0=\u00f4\r\u0085\u00c6],\f\u00f9cn\u00f9\u00adQ\u00f0#\u00be".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00bd\u00ab\n\f\u008d\u001e]x\u00de\u00e2\u00ca\u00e0\u00bc4\u00b3\u0006";
                    var5_15 = "\u00bd\u00ab\n\f\u008d\u001e]x\u00de\u00e2\u00ca\u00e0\u00bc4\u00b3\u0006".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl91:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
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
lbl104:
                // 1 sources

                ** continue;
            }
        }
        SUCCESSMode.listOfLong = var6_12;
        SUCCESSMode.listOfInteger = new Integer[11];
        SUCCESSMode.INVALID_BLOCK = new SUCCESSMode();
        SUCCESSMode.ABOVE_NOT_EMPTY = new SUCCESSMode();
        SUCCESSMode.OUT_OF_RANGE = new SUCCESSMode();
        SUCCESSMode.OUT_OF_WALL_RANGE = new SUCCESSMode();
        SUCCESSMode.INVALID_FACES = new SUCCESSMode();
        SUCCESSMode.ENTITIES_BLOCKING = new SUCCESSMode();
        3312031908942159131L ^ var20;
        SUCCESSMode.SELF_DAMAGE = new SUCCESSMode();
        6317604579293301882L ^ var20;
        SUCCESSMode.DAMAGE_RATIO = new SUCCESSMode();
        8615423711085068690L ^ var20;
        SUCCESSMode.CROSSHAIR_PRIORITY = new SUCCESSMode();
        5439907117408605808L ^ var20;
        SUCCESSMode.DAMAGE_PRIORITY = new SUCCESSMode();
        6199464799030480324L ^ var20;
        SUCCESSMode.SUCCESS = new SUCCESSMode();
        SUCCESSMode.CONST_3556 = SUCCESSMode.getSUCCESSModeArray();
    }

    public static SUCCESSMode valueOf(String string) {
        long l = longValue ^ 0x67C59AE3E963L;
        return Enum.valueOf(SUCCESSMode.class, string);
    }

    private static /* synthetic */ SUCCESSMode[] getSUCCESSModeArray() {
        long l = longValue ^ 0x38BB842F9C4DL;
        long cfr_ignored_0 = 0x534F8784E82F35B6L ^ l;
        SUCCESSMode[] sUCCESSModeArray = new SUCCESSMode[11];
        sUCCESSModeArray[3 & 4] = INVALID_BLOCK;
        sUCCESSModeArray[5 >> 2] = ABOVE_NOT_EMPTY;
        sUCCESSModeArray[2] = OUT_OF_RANGE;
        sUCCESSModeArray[3] = OUT_OF_WALL_RANGE;
        sUCCESSModeArray[4] = INVALID_FACES;
        sUCCESSModeArray[5] = ENTITIES_BLOCKING;
        long cfr_ignored_1 = 0xCADA41A3790AC01L ^ l;
        sUCCESSModeArray[6] = SELF_DAMAGE;
        long cfr_ignored_2 = 0x5F9F290A57BE612CL ^ l;
        sUCCESSModeArray[7] = DAMAGE_RATIO;
        long cfr_ignored_3 = 0x6087C8A52B684398L ^ l;
        sUCCESSModeArray[8] = CROSSHAIR_PRIORITY;
        long cfr_ignored_4 = 0x38E265D2AB4675F7L ^ l;
        sUCCESSModeArray[9] = DAMAGE_PRIORITY;
        long cfr_ignored_5 = 0x42997C23DFE0DCABL ^ l;
        sUCCESSModeArray[10] = SUCCESS;
        return sUCCESSModeArray;
    }

    public static SUCCESSMode[] values() {
        long l = longValue ^ 0xD3F57DC194CL;
        return (SUCCESSMode[])CONST_3556.clone();
    }

    private SUCCESSMode() {
        int n2 = n;
        SUCCESSMode sUCCESSMode = this;
    }

    private static String calcString_978(byte[] byArray) {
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

    private static int calcInt_1205(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x361B;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            SUCCESSMode.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1206(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = SUCCESSMode.calcInt_1205(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1382(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1207(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 12;
            case 1 -> 20;
            case 2 -> 63;
            case 3 -> 18;
            case 4 -> 62;
            case 5 -> 61;
            case 6 -> 39;
            case 7 -> 15;
            case 8 -> 32;
            case 9 -> 21;
            case 10 -> 10;
            case 11 -> 14;
            case 12 -> 24;
            case 13 -> 7;
            case 14 -> 48;
            case 15 -> 42;
            case 16 -> 46;
            case 17 -> 1;
            case 18 -> 2;
            case 19 -> 59;
            case 20 -> 54;
            case 21 -> 3;
            case 22 -> 4;
            case 23 -> 47;
            case 24 -> 51;
            case 25 -> 28;
            case 26 -> 19;
            case 27 -> 52;
            case 28 -> 40;
            case 29 -> 55;
            case 30 -> 30;
            case 31 -> 5;
            case 32 -> 35;
            case 33 -> 25;
            case 34 -> 8;
            case 35 -> 37;
            case 36 -> 58;
            case 37 -> 53;
            case 38 -> 11;
            case 39 -> 22;
            case 40 -> 60;
            case 41 -> 49;
            case 42 -> 41;
            case 43 -> 44;
            case 44 -> 26;
            case 45 -> 33;
            case 46 -> 27;
            case 47 -> 45;
            case 48 -> 57;
            case 49 -> 13;
            case 50 -> 0;
            case 51 -> 43;
            case 52 -> 38;
            case 53 -> 17;
            case 54 -> 29;
            case 55 -> 36;
            case 56 -> 56;
            case 57 -> 31;
            case 58 -> 34;
            case 59 -> 23;
            case 60 -> 6;
            case 61 -> 16;
            case 62 -> 9;
            default -> 50;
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
        SUCCESSMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_970() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "zK|MA\nfQ~\u0011[\u001evR5\u0000_\u0016pWoMZ\u0012eU5\u04af";
        objectArray[1] = "$e@}F?\r\\\\gDc\u0017HLd\u000fr\u0013@JaU?\u0016D_c\u000f\u04ddD";
        objectArray[2] = "\u0019j{\f\u001e\r\u0005pyP\u0004\u0019\u0015s2A\u0003\n\u00136iV\u0005\u0014\u00056OV\u001e\u0011\u0018\u007fIV\u0005\u0014\u0005";
        objectArray[3] = "<D\u0003 8g7K\u0012oE\u007f$L\u001b&";
        objectArray[4] = "?\u001dZ\u001d\u0012}#\u0007XA\bi3\u0004\u0013P\u000fz5A^\\\re1\u0001Y\u001d\u0005p3\nMG\tg>\u001c\u0013p\u000fe=\u000eSW%p3\nMG\tg>";
        objectArray[5] = "d[t#\u0003\bMbh9\u0001TWvx:JES~~?\u0010\bVzk=J\u04ea\u0004";
        objectArray[6] = "\u001365LT^\u00189$\u0003?\\\f:";
        objectArray[7] = "o6U,S#d9Dc>#d$P";
        objectArray[8] = "mXGC\u001aqfWV\f{\u007fm\\RV";
        objectArray[9] = "iNu\u000f#f?LxkGBD;N'UJI:Tku4l\u0011&\u0002#6a";
        objectArray[10] = ",\rJaP3z\u000fG\u00054\u0007\u000e}k^4Z,\rJaP3z\u000fG";
        objectArray[11] = "&,Y r\u0007p.TD\u01bfns-[+5\np+D M";
        objectArray[12] = "mG\u001e\u0000\u0011r;E\u0013dgQC\"?3h\\X+?!vGU|\u001b_B\u007f;\u0015M]O";
        objectArray[13] = "=W!\u0018!\u0006kU,|U5\u00137\u0016<W.\u000e;\u0015&_(\u000e-\u0011-\u001e\u0006o\u0000)CwPm\r";
        objectArray[14] = "\u0007\u000eM\u0003{dQ\f@g\u0003P2bf)\u0013R'qe0\u001eD(zlg-6\u0002Q\u001e\u000e{4\u000f";
        objectArray[15] = "b#V\u0001Mg4![e>GNQu(%VQY}?3RZ\u0018S^\u001ej4q\u0005\\\u0013";
        objectArray[16] = "'|3]P\u001dq~>9\u0413tr}1V\u0017\u0010q{.]";
        objectArray[17] = "Af2iiD\u0012 rw\u000f\u0016x 7g`S\u0011qt|3:Bb3tfS\u0013!('\u000f";
        objectArray[18] = "](ao <\u000b*l\u000b^\u0013jZIJS\u0002~WJ@\\U](ao <\u000b*l";
        objectArray[19] = "hk\u001dEQa8xMC4`=aZNspT8FEO|*l\\\u001aH\u001en}[L]w?>@\u001f4\":?AFKr)oG#";
        objectArray[20] = "I:U\u0005M\u0002\u001f8Xa?-|@e ?0wK}&9(aGva\u001bPLe\u0006\bMRA";
        objectArray[21] = "tQN]ml.\u000fLTQ\u007fOVS\u0018>:&\u0007\u0010\u0003mSu\u0014W\u000b8:$WLXQ";
        objectArray[22] = "X!1vu2\u000e#<\u0012\r\u0006mM\u001a\\\u001d\u0001x\\\u0012_J2\nv9-#d\b{";
        objectArray[23] = "8--\u007f\u0014:n/ \u001bg\u001a\u0014_\u000eV|\t\u0018J\u0000\\+:jz%$Blhw";
        Object[] objectArray2 = objectArray;
        objectArray[24] = "@R\u0000YA\u0003\u0016P\r=?,w (|2=g 'p%j@R\u0000YA\u0003\u0016P\r";
    }

    private static Class calcClass_870(long l, long l2) {
        Class<?> clazz = null;
        int n = SUCCESSMode.calcInt_1207(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            SUCCESSMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2610(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2611(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2612(long l, long l2) {
        int n = SUCCESSMode.calcInt_1207(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = SUCCESSMode.calcClass_870(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SUCCESSMode.calcClass_870(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SUCCESSMode.calcField_2610(clazz3, string2, clazz2)) != null) {
                    SUCCESSMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SUCCESSMode.calcField_2611(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SUCCESSMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SUCCESSMode.calcClass_870(599498417023549L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2610(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2611(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2612(long l, long l2) {
        int n = SUCCESSMode.calcInt_1207(l, l2);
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
                String string2 = listOfString[n];
                int n3 = string2.indexOf(8);
                clazz3 = SUCCESSMode.calcClass_870(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SUCCESSMode.calcClass_870(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SUCCESSMode.calcMethod_2610(clazz, string, clazz2, n2, classArray2)) != null) {
                        SUCCESSMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SUCCESSMode.calcClass_870(599498417023549L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SUCCESSMode.calcMethod_2611(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SUCCESSMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SUCCESSMode.calcClass_870(599498417023549L, 0L);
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

    private static MethodHandle calcMethodHandle_870(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f5' || c == 'T' || c == 'I' || c == 'M') {
                field = SUCCESSMode.calcField_2612(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'I' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = SUCCESSMode.calcMethod_2612(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'c' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1213(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = SUCCESSMode.calcMethodHandle_870(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1383(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SUCCESSMode.class, "calcInt_1206", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(SUCCESSMode.class, "calcObject_1213", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

