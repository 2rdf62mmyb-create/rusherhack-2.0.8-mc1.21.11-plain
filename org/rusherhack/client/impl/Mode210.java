/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.CipherUtil10;
import org.rusherhack.client.impl.CipherUtil13;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.local.LocalAccess;

public final class Mode210
extends Enum<Mode210> {
    public static final /* enum */ Mode210 JUMP;
    public final Runnable action;
    public static final /* enum */ Mode210 SWING;
    public static final /* enum */ Mode210 BARITONE;
    public static final /* enum */ Mode210 ROTATE;
    public static final /* enum */ Mode210 STATS;
    private static final /* synthetic */ Mode210[] CONST_2679;
    public static final /* enum */ Mode210 SNEAK;
    public static final /* enum */ Mode210 MOVE;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private static /* synthetic */ Mode210[] getMode210Array() {
        long l = longValue ^ 0x7B9F0D8E5440L;
        long cfr_ignored_0 = 0x61689C4178D917B9L ^ l;
        Mode210[] mode210Array = new Mode210[7];
        mode210Array[3 & 4] = JUMP;
        mode210Array[4 ^ 5] = SWING;
        mode210Array[2] = ROTATE;
        mode210Array[3] = SNEAK;
        mode210Array[4] = MOVE;
        mode210Array[5] = STATS;
        long cfr_ignored_1 = 0x50A66DBE3E26CA5EL ^ l;
        mode210Array[6] = BARITONE;
        return mode210Array;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Mode210.longValue = VectorUtil.calcUtil3_2(-1991785111400465521L, -6774834629490306599L, MethodHandles.lookup().lookupClass()).calcLong_10(250173527926129L);
                        var20 = Mode210.longValue ^ 126487025298866L;
                        Mode210.listOfObject = new Object[65];
                        Mode210.listOfString_2 = new String[65];
                        Mode210.doVoid_742();
                        Mode210.map = new HashMap<K, V>(13);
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
                        var18_3 = new String[8];
                        var16_4 = 0;
                        var15_5 = "\u00f8p=\u001b\u00af\nv_F(t$DUby\u0010\u00d4\u00fa6g\u00c2\u0002\u00fb`\u0087\u0086\u00d2\u00bc\u00f2m\u00a9h\u0010\u00a3\"\u00a4\u0085=nd\u00d72}\u00f4Pv\u0015q\u00c8\u0010Xd\u0090,\u00af\n*\u00f6\u00baa\u00e7y\u00ca\u008a#\u007f \tc\u0004y\u0081\u001bPI\n9~\u0082\u00a3\u00d2e[V)T\u00e8>\u00ffC\u0098\u00aa\u00ce\u00150\u00e5O\u00bd\u00ff\u0010L\u00e6\u00f2'\n\u00da$O&[X\u00a8cM`7";
                        var17_6 = "\u00f8p=\u001b\u00af\nv_F(t$DUby\u0010\u00d4\u00fa6g\u00c2\u0002\u00fb`\u0087\u0086\u00d2\u00bc\u00f2m\u00a9h\u0010\u00a3\"\u00a4\u0085=nd\u00d72}\u00f4Pv\u0015q\u00c8\u0010Xd\u0090,\u00af\n*\u00f6\u00baa\u00e7y\u00ca\u008a#\u007f \tc\u0004y\u0081\u001bPI\n9~\u0082\u00a3\u00d2e[V)T\u00e8>\u00ffC\u0098\u00aa\u00ce\u00150\u00e5O\u00bd\u00ff\u0010L\u00e6\u00f2'\n\u00da$O&[X\u00a8cM`7".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = Mode210.calcString_682(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00ae}\u00eb\u00d3\u0089S\u00ea\u00c8=m\u00bc\u00fe=\u0016\u007f\u00ec\u0010)\u00ca\u00c7\u0092^-u{\u000eR\u00e0\u00d0\u00d3\n\u00ef\u007f";
                            var17_6 = "\u00ae}\u00eb\u00d3\u0089S\u00ea\u00c8=m\u00bc\u00fe=\u0016\u007f\u00ec\u0010)\u00ca\u00c7\u0092^-u{\u000eR\u00e0\u00d0\u00d3\n\u00ef\u007f".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = Mode210.calcString_682(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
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
                Mode210.listOfString = var18_3;
                Mode210.listOfString_1 = new String[8];
                Mode210.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "y\u00913`u\u00ae\u0001\u0080\u00b2\u00f7\u0018\u0013q\u00c3\u009e\u00ae\u00f0i^!*e\u00e8\u00dc";
                var5_15 = "y\u00913`u\u00ae\u0001\u0080\u00b2\u00f7\u0018\u0013q\u00c3\u009e\u00ae\u00f0i^!*e\u00e8\u00dc".length();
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
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u0013\u00aa\u0080\u0099\u00fc\u00cf\u00a7{\u00bd\u0083\u0000k\u001b[\u00b4/";
                    var5_15 = "\u0013\u00aa\u0080\u0099\u00fc\u00cf\u00a7{\u00bd\u0083\u0000k\u001b[\u00b4/".length();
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
lbl94:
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
lbl107:
                // 1 sources

                ** continue;
            }
        }
        Mode210.listOfLong = var6_12;
        Mode210.listOfInteger = new Integer[5];
        2876472609309801928L ^ var20;
        Mode210.JUMP = new Mode210((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$static$0(), ()V)());
        7819192617359576153L ^ var20;
        Mode210.SWING = new Mode210((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$static$1(), ()V)());
        2027096443178384086L ^ var20;
        Mode210.ROTATE = new Mode210((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$static$2(), ()V)());
        8057419478863994460L ^ var20;
        Mode210.SNEAK = new Mode210((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$static$3(), ()V)());
        6086238386796915789L ^ var20;
        Mode210.MOVE = new Mode210((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$static$4(), ()V)());
        6470047436052319224L ^ var20;
        Mode210.STATS = new Mode210((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$static$5(), ()V)());
        6819304128869358688L ^ var20;
        7916691481674239484L ^ var20;
        Mode210.BARITONE = new Mode210((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$static$6(), ()V)());
        Mode210.CONST_2679 = Mode210.getMode210Array();
        Mode210.listOfString[0] = "\u00a7\u00b5\u0091\u00eb\u0097N\u0085@";
        Mode210.listOfString[1] = "\u009d\\\u00b2u\u00c3x\u0089$";
        Mode210.listOfString[4] = "\u00ef\u009b\u00c3G5 ~\u00d6\u0091Y\u0099\u00d40@\"\u0087";
        Mode210.listOfString[5] = "\u00cb1\u0083\u00cf\u00fb\u0095m6";
        Mode210.listOfString[6] = ";+D'\u00e2`\u008cA";
        Mode210.listOfString_2[6] = "java/lang/Integer";
        Mode210.listOfString_2[10] = "java/lang/Boolean";
        Mode210.listOfString_2[11] = "java/lang/Void";
        Mode210.listOfString_2[26] = "java/lang/Float";
    }

    private static /* synthetic */ void lambda$static$5() {
        long l = longValue ^ 0x95B2175712L;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        long cfr_ignored_0 = 0x1E4C9C4519E4577CL ^ l;
        String string = "stats";
        ClientPacketListener TrapezoidHeight = class_7462.connection;
        TrapezoidHeight.method_45730(string);
    }

    public static Mode210[] values() {
        long l = longValue ^ 0x1921D0949041L;
        return (Mode210[])CONST_2679.clone();
    }

    public static Mode210 valueOf(String string) {
        long l = longValue ^ 0x5B01EC146DFBL;
        return Enum.valueOf(Mode210.class, string);
    }

    private static /* synthetic */ void lambda$static$1() {
        long l = longValue ^ 0x4D82EE228A15L;
        Minecraft class_3102 = Globals.Minecraft;
        InteractionHand class_12682 = InteractionHand.MAIN_HAND;
        LocalPlayer class_7462 = class_3102.player;
        class_7462.method_6104(class_12682);
    }

    private static /* synthetic */ void lambda$static$6() {
        block0: {
            long l = longValue ^ 0x121856D576CBL;
            if (!JsonConfigurationUtil.CONST_4222) break block0;
            CipherUtil10.doVoid_480();
        }
    }

    private static /* synthetic */ void lambda$static$4() {
        long l = longValue ^ 0x3036F7473AF6L;
        CipherUtil13.CONST_1740.get(new Random().nextInt(CipherUtil13.CONST_1740.size())).method_23481((4 ^ 5) != 0);
        CipherUtil13.CONST_1749.reset();
    }

    private static /* synthetic */ void lambda$static$0() {
        block3: {
            LocalPlayer class_7462;
            block2: {
                long l = longValue ^ 0x651D3BC16D4AL;
                int n = VoidUtil8.getInt_79();
                Minecraft class_3102 = Globals.Minecraft;
                class_7462 = class_3102.player;
                if (n == 0) break block2;
                LocalPlayer ChatTypeDecoration = class_7462;
                if (!((Entity)ChatTypeDecoration).method_24828()) break block3;
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                class_7462 = MonsterRoomFeature.player;
            }
            LocalPlayer class_7464 = class_7462;
            ((LivingEntity)class_7464).method_6043();
        }
    }

    private static /* synthetic */ void lambda$static$2() {
        long l = longValue ^ 0x467B12D497E4L;
        Minecraft class_3102 = Globals.Minecraft;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer class_7462 = MonsterRoomFeature.player;
        long cfr_ignored_0 = 0x674DD5CBEA4D687EL ^ l;
        long cfr_ignored_1 = 0x4DB9413FC3F334AEL ^ l;
        float f = ((Entity)class_7462).method_36454() + (float)(-180 + new Random().nextInt(360));
        LocalPlayer ChatTypeDecoration = class_3102.player;
        ((Entity)ChatTypeDecoration).method_36456(f);
    }

    private static /* synthetic */ void lambda$static$3() {
        long l = longValue ^ 0x789EA01CD863L;
        int n = VoidUtil8.getInt_78();
        KeyMapping class_3042 = Globals.Minecraft.options.keyShift;
        int n2 = Globals.Minecraft.options.keyShift.method_1434();
        if (n == 0) {
            n2 = n2 == 0 ? 4 ^ 5 : 0;
        }
        class_3042.method_23481(n2 != 0);
    }

    private Mode210(Runnable object) {
        Mode210 mode210 = object2;
        Object object2 = object;
        object = mode210;
        ((Mode210)((Object)object)).action = object2;
    }

    private static IdentifierException calcclass_151_347(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_682(byte[] byArray) {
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

    private static String calcString_683(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xD4;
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
            Mode210.listOfString_1[n2] = Mode210.calcString_682(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_896(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Mode210.calcString_683(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1012(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_893(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x588C;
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
            Mode210.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_894(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Mode210.calcInt_893(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1013(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_895(long l, long l2) {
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
            case 0 -> 25;
            case 1 -> 16;
            case 2 -> 14;
            case 3 -> 49;
            case 4 -> 38;
            case 5 -> 4;
            case 6 -> 22;
            case 7 -> 23;
            case 8 -> 60;
            case 9 -> 3;
            case 10 -> 27;
            case 11 -> 32;
            case 12 -> 19;
            case 13 -> 55;
            case 14 -> 30;
            case 15 -> 6;
            case 16 -> 20;
            case 17 -> 2;
            case 18 -> 48;
            case 19 -> 43;
            case 20 -> 44;
            case 21 -> 1;
            case 22 -> 18;
            case 23 -> 61;
            case 24 -> 28;
            case 25 -> 46;
            case 26 -> 59;
            case 27 -> 53;
            case 28 -> 29;
            case 29 -> 36;
            case 30 -> 31;
            case 31 -> 63;
            case 32 -> 51;
            case 33 -> 13;
            case 34 -> 40;
            case 35 -> 37;
            case 36 -> 41;
            case 37 -> 5;
            case 38 -> 24;
            case 39 -> 52;
            case 40 -> 54;
            case 41 -> 42;
            case 42 -> 50;
            case 43 -> 7;
            case 44 -> 45;
            case 45 -> 39;
            case 46 -> 9;
            case 47 -> 47;
            case 48 -> 26;
            case 49 -> 62;
            case 50 -> 56;
            case 51 -> 34;
            case 52 -> 17;
            case 53 -> 8;
            case 54 -> 0;
            case 55 -> 10;
            case 56 -> 58;
            case 57 -> 11;
            case 58 -> 57;
            case 59 -> 21;
            case 60 -> 15;
            case 61 -> 12;
            case 62 -> 35;
            default -> 33;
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
        Mode210.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_742() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "s:xK9$o z\u0017#0\u007f#1\u0006'8y&kK*!ufm\u0000%5y:17.?x-m&$?h-g\u0011";
        objectArray[1] = "p_Xdb>{PI+\u001f&hW@b";
        objectArray[2] = "5p/\u001ed{)j-B~o9ifSzg?l<\u001e\u007fc*nf\u02f1";
        objectArray[3] = "oq4\u0001\u0003VFH(\u001b\u0001\n\\\\8\u0018J\u001bXT>\u001d\u0010V]P+\u001fJ\u02b9\u000f";
        objectArray[4] = "#\nj'?/?\u0010h{%;/\u0013#j!3)\u0016y'$7<\u0014#\u0175";
        objectArray[5] = "!^!#)s=D#\u007f3g-Ghn7o+B2#2k>@h\u0371";
        objectArray[6] = Integer.TYPE;
        Mode210.listOfString_2[6] = "java/lang/Integer";
        objectArray[7] = "6G?Y:I6G(\u00056F,\f(\u001b6S+}xFg";
        objectArray[8] = "U\u0010Z\u0019\nQU\u0010ME\u0006^O[M[\u0006KH*\u0019\u0003Q";
        objectArray[9] = "\u0018\bF=\u001b\u0006\u0018\bQa\u0017\t\u0002CQ\u007f\u0017\u001c\u00052\u0003&G";
        objectArray[10] = Boolean.TYPE;
        Mode210.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = Void.TYPE;
        Mode210.listOfString_2[11] = "java/lang/Void";
        objectArray[12] = "~xlpsLbbn,iXra%=mPtd\u007fp`Ix$L2n[pfx";
        objectArray[13] = "\u001d?&V\u000bU\u001d?1\n\u0007Z\u0007t1\u0014\u0007O\u0000\u0005cJP\u0004";
        objectArray[14] = "x\u0013\u001fJ?%x\u0013\b\u00163*bX\b\b3?e)]Wf";
        objectArray[15] = "O\u001fB\u001b4\u000eS\u0005@G.\u001aC\u0006\u000bV*\u0012E\u0003Q\u001b/\u0016P\u0001\u000b\u0157";
        objectArray[16] = "\u001a7\u0012r]\t\u0006-\u0010.G\u001d\u0016.[?C\u0015\u0010+\u0001r\u0470";
        objectArray[17] = "$N\\<\u0003E8T^`\u0019Q(W\u0015q\u001dY.RO<\u0018];P\u0015\u019e";
        objectArray[18] = "Ai\u00118\u0013`_a\u000bwq|X|";
        objectArray[19] = "\u0010=J\u0013\u001cR\u001b2[\\}\\\u00109_\u0006";
        objectArray[20] = "-\u0016\u007f5,Y-\u0016hi V7]hw C0,8+u";
        objectArray[21] = "5T\u0011\u0002<y)N\u0013^&m9MXO!~?\b\u0003X'`)\b\"E#i(";
        objectArray[22] = "e\u0007\u007fB0({\u000fe\rL<a\u0002fN";
        objectArray[23] = "\u0019F]\u0014@I0\u007fA\u000eB\u0015*kQ\r\t\u0004.cW\bSI+gB\n\t\u02a6y";
        objectArray[24] = "k/%Ol:` 4\u0000\u00078t#";
        objectArray[25] = "o\u0016O\u001b4*d\u0019^TY*d\u0004J";
        objectArray[26] = Float.TYPE;
        Mode210.listOfString_2[26] = "java/lang/Float";
        objectArray[27] = "e\u001dQO\u0004Ze\u001dF\u0013\bU\u007fVF\r\b@x'\u0016P\\";
        objectArray[28] = "\n#N7?\fI;B)_\u027136_+2\fU4N72";
        objectArray[29] = "\u0017]<k?CBQ-\nj3\u000bU<:|JNU?\n>R\u001d\u0004hs{R\u001e4";
        objectArray[30] = "x\u0000KxrS\u007f\u0017_w\u0017Z%\u0013]f@\r{D\u0005\n*M5\u0000Ff/\u0004u\u0007";
        objectArray[31] = "\u007f\b8\u00152H<\u00104\u000bR_FL#\u0005/Fw\u0018.T26x\u0018(\u0019\"\u0007,\u0015y\u0004R";
        objectArray[32] = "\u0015a\u0011bPPVy\u001d|0ujV)P0\u0017Vj\u0011sNTNf\u000f";
        objectArray[33] = "|,B\u0000Dv,rD[:\u0217\u0017.\u001cRH7r+YXA";
        objectArray[34] = "Qirk\u007frT,xbCl\\&p\u0019\u007fqY3#)>tX$\u001d";
        objectArray[35] = "2cm\u001ar;la0Y\u0010\u0195\t'kOw{9fnN`E";
        objectArray[36] = "eU_9&;`\u001c\u001f>Y25PN 5\u0000b\u0010\u001e}iWgM\\53'>\u0016H5Y";
        objectArray[37] = "q\u0015c\\$\u0005~\u0011i\nO\u0253\u0018@3\u001c1\u0018\u007f\rf\u001cv}";
        objectArray[38] = "m$\u0014\u0010\u001aN.<\u0018\u000ezk\u000b\u001f#.z\t./\u0014\u0001\u0004J6#\n";
        objectArray[39] = "\u000e%\u001a{^l\u0010c\u001fpgy\u0007y\u001ey in}\u0004{\u001ca\u001fg\u001a+Y\u0007\u0016|\r$]~S|\u000e\u0014\u0007?\u0017rZ\u007f\u0019y\u0012yc";
        objectArray[40] = "\u001b?qSC>\u001ev1T<7K:`JP\u0005\u0018\u007f8\u0011<cDxa\\Em_}l-\fmZ8eJA8Z\u007f\u0000";
        objectArray[41] = "bt\u001c95)g{G`R!a0\u0010'Rk37\u0003>5&f7D[";
        objectArray[42] = "M%<\"]_\u0013'aa?\u04ecva:wX\u001fF ?vO!";
        objectArray[43] = "So0\u0010\u0012\u001eFa7\u0013qES~5\u0012\u001dw\u0007>nIq\u001f_p'\u001f\u0001F\u0004d'u";
        objectArray[44] = "\u001cj6-S<_r:33\u0000xU\u001f\\\n8Ta'\"I X\u007f";
        objectArray[45] = "U8\u007fMn\u001b\u0016 sS\u000e/%\u0018O`I#!B7F\u007f\u0014\f<t^s\n";
        objectArray[46] = "pW~sJ43Orm*\u0010\u000eqF^gJpW~sJ43Orm";
        objectArray[47] = "}i0]5\u000fx,:T\t\u0005|(_\u0013o\u000evjoRj\u000faT3So\tz2eO3U\u0011";
        objectArray[48] = "\u0002>2tQ\b\u0007wrs.\n^*'fy_\u000e{\u007f\nGYX%}1G\u0002@*";
        objectArray[49] = "'\rgr#7)\u0016b\u007fR w\u0002=\u007f\u0005s&Wi\u0013c,(\u000e(jm7-\u0003";
        objectArray[50] = "&@5D\u0014/!W!Kq&{S#Z&q$\u000f\u007f6\u00107 \u0006!X\b3wU";
        objectArray[51] = "gP,(b\b$H 6\u0002\u049c^E=4o\b8G,(ov";
        objectArray[52] = "\u001c@\u0005'q4\u0019\tE \u000e=LE\u0014>b\u000f\u001a\u0007Hd2X@XJ9e(]\u0003N8\u000e";
        objectArray[53] = "ny\b\u0016\u001c^n\"\u0010\u0019\"\u0000j8\u000f\u0013N2;yPO\u001ae\u007f%\u0001D\u0018\u001c:%\u0002t\u0012Z{:\n\u0013_\u000f{}o";
        objectArray[54] = "{\u001b\u000b\u0005\u0001VlJH\u0014x\u0189\u0011\u001a[\u001b\nXaC\u0000\u000f\n";
        objectArray[55] = "cUu\u00153P My\u000bSk\u001dqIdjT+^d\u001a)L'@";
        objectArray[56] = "[nz? \u000b^':8_\u0002\u000bkk&30])7|ag\u0007v5!4\u0017\u001a-1 _WYku$8\u001a\fk2A";
        objectArray[57] = "St\u0005E\u0014\u0016V=EBk\u001f\u0003q\u0014\\\u0007-P5H\u0000kJQq\n^\f\u0007\u0004qM;";
        objectArray[58] = "9>>\u001c2j:\";JN\u0132\u0002+ O~!{n LNcc=q\u001b7&c>A";
        objectArray[59] = "a\u0011[t[1y\u0015\f'=1a\u0003\u0005 jf0U[LP2e\u000b\u0002rE<b\b";
        objectArray[60] = "hzh\u001as\n}to\u0019\u0010Qhkm\u0018|c?,1O)4:v\u007f\rzDc-k\r\u0010\u0004:ks\u001awIok4\u007f";
        objectArray[61] = "G\u001aBo\u0013I\u0005QIicB\u001c`\u0011x\u0011U\u0012\u0007\u0016o\u0005Z";
        objectArray[62] = "q,d\u0001,3!rbZR\u0522\u001a,8]0)h)7\u0006i";
        objectArray[63] = "\u0012PE\u0013j\u001f@\fF\u0014\f\b\u0011FY3j\u0012|\nC\u0016kPLKF\u0017|n@PA\u00152^\u0001U@\u0002\f";
        Object[] objectArray2 = objectArray;
        objectArray[64] = "P\u001abEgF\u0013\u0002n[\u0007c5)Oo\u0007\u0001\u0013\u0011bTyB\u000b\u001d|";
    }

    private static Class calcClass_658(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode210.calcInt_895(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode210.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1974(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1975(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1976(long l, long l2) {
        int n = Mode210.calcInt_895(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode210.calcClass_658(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode210.calcClass_658(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode210.calcField_1974(clazz3, string2, clazz2)) != null) {
                    Mode210.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode210.calcField_1975(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode210.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode210.calcClass_658(1403938299767263L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1974(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1975(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1976(long l, long l2) {
        int n = Mode210.calcInt_895(l, l2);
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
                clazz3 = Mode210.calcClass_658(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode210.calcClass_658(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode210.calcMethod_1974(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode210.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode210.calcClass_658(1403938299767263L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode210.calcMethod_1975(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode210.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode210.calcClass_658(1403938299767263L, 0L);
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

    private static MethodHandle calcMethodHandle_658(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'P' || c == 'T' || c == 'g' || c == 'J') {
                field = Mode210.calcField_1976(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'P' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'g' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode210.calcMethod_1976(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'L' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_897(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode210.calcMethodHandle_658(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1014(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode210.class, "calcObject_896", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Mode210.class, "calcInt_894", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Mode210.class, "calcObject_897", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

