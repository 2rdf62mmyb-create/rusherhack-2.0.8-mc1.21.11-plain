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
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraft.sounds.SoundEvents;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.GameProfileUtil;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventPlayer;
import org.rusherhack.local.LocalAccess;

public final class MobEffectInstanceUtil
extends GameProfileUtil {
    private int intValue;
    private Vec3 Vec3;
    private static String string;
    private static final long longValue;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void method_6033(float var1_2) {
        block12: {
            block11: {
                var2_4 = MobEffectInstanceUtil.longValue ^ 65356802504802L;
                var4_5 = MobEffectInstanceUtil.getString();
                var0_1 = var1_2;
                var5_6 = var1_3 = this;
                v0 = var5_6.intValue;
                if (var4_5 != null) {
                    if (v0 > 0) {
                        var11_7 = var1_3;
                        cfr_temp_0 = var0_1 - ((LivingEntity)var11_7).method_6032();
                        v0 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                        if (var4_5 != null) {
                            if (v0 < 0) {
                                return;
                            } else {
                                ** GOTO lbl-1000
                            }
                        }
                    } else lbl-1000:
                    // 3 sources

                    {
                        var20_8 = var1_3;
                        cfr_temp_1 = var0_1 - ((LivingEntity)var20_8).method_6032();
                        v0 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
                    }
                }
                if (var4_5 != null) {
                    if (v0 < 0) {
                        635835964636741199L ^ var2_4;
                        var27_9 = 10;
                        var26_10 = var1_3;
                        var26_10.intValue = var27_9;
                    }
                    v0 = (cfr_temp_2 = var0_1 - 0.0f) == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                }
                if (var4_5 == null) break block11;
                if (v0 > 0) break block12;
                var37_11 = new EventPlayer((Player)var1_3);
                var36_12 = JsonConfigurationUtil.CONST_4221;
                var36_12.post(var37_11);
                var40_13 = Globals.Minecraft;
                6172289302782078512L ^ var2_4;
                var46_14 = 30;
                var45_15 = ParticleTypes.TOTEM_OF_UNDYING;
                var44_16 = var1_3;
                var43_17 = var40_13.particleEngine;
                var43_17.method_3051((Entity)var44_16, (ParticleOptions)var45_15, var46_14);
                var77_18 = Globals.Minecraft;
                var49_19 = var1_3;
                var52_20 = var1_3;
                var55_21 = var1_3;
                var58_22 = var1_3;
                var91_23 = 3 >> 2;
                var90_24 = 1.0f;
                var89_25 = 1.0f;
                var88_26 = ((Player)var58_22).method_5634();
                var87_27 = SoundEvents.TOTEM_USE;
                var85_28 = ((Entity)var55_21).method_23321();
                var83_29 = ((Entity)var52_20).method_23318();
                var81_30 = ((Entity)var49_19).method_23317();
                var80_31 = var77_18.level;
                var80_31.method_8486(var81_30, var83_29, var85_28, var87_27, var88_26, var89_25, var90_24, var91_23);
                v1 = var1_3;
                super.method_6033(1.0f);
                var62_32 = 8.0f;
                var61_33 = v1;
                ((LivingEntity)var61_33).method_6073(var62_32);
                var65_34 = v1;
                v0 = (int)((LivingEntity)var65_34).method_6012();
            }
            6371233307584804819L ^ var2_4;
            var72_35 = new MobEffectInstance(MobEffects.REGENERATION, 900, 4 ^ 5);
            var71_36 = var1_3;
            ((LivingEntity)var71_36).method_6092(var72_35);
            4617605736250804340L ^ var2_4;
            var76_37 = new MobEffectInstance(MobEffects.ABSORPTION, 900, 3 >> 1);
            var75_38 = var1_3;
            ((LivingEntity)var75_38).method_6092(var76_37);
            return;
        }
        super.method_6033(var0_1);
    }

    public MobEffectInstanceUtil(@Nullable Player class_16572, String object) {
        Object object2;
        long l = longValue ^ 0x56C951411A88L;
        MobEffectInstanceUtil mobEffectInstanceUtil = object2;
        object2 = object;
        Object object3 = object = mobEffectInstanceUtil;
        ((GameProfileUtil)object3)(class_16572, (String)object2);
        boolean bl = 3 >> 1;
        Object object4 = object;
        ((GameProfileUtil)object4).setBool_44(bl);
        Object object5 = object3;
        Vec3 VanillaChestLoot = ((Entity)object5).method_73189();
        Object object6 = object4;
        ((MobEffectInstanceUtil)object6).Vec3 = VanillaChestLoot;
    }

    public static void setString(String string) {
        MobEffectInstanceUtil.string = string;
    }

    public static String getString() {
        return string;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                MobEffectInstanceUtil.longValue = VectorUtil.calcUtil3_2(-4023105994320289468L, -3142802836533162978L, MethodHandles.lookup().lookupClass()).calcLong_10(150534029326637L);
                var11 = MobEffectInstanceUtil.longValue ^ 136752396158359L;
                MobEffectInstanceUtil.listOfObject = new Object[54];
                MobEffectInstanceUtil.listOfString = new String[54];
                MobEffectInstanceUtil.doVoid_356();
                MobEffectInstanceUtil.map = new HashMap<K, V>(13);
                var13_1 = "ExeKq";
                MobEffectInstanceUtil.setString(var13_1);
                var0_2 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var11 >>> 56);
                for (var1_3 = 1; var1_3 < 8; ++var1_3) {
                    v2 = v2;
                    v2[var1_3] = (byte)(var11 << var1_3 * 8 >>> 56);
                }
                var0_2.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var6_4 = new long[4];
                var3_5 = 0;
                var4_6 = "\u00fd#*\u00ba\u00d1D\u000bC\u00ad8\u008b\u009f\u0092\u008aO\u00c6";
                var5_7 = "\u00fd#*\u00ba\u00d1D\u000bC\u00ad8\u008b\u009f\u0092\u008aO\u00c6".length();
                var2_8 = 0;
                while (true) {
                    var7_9 = var4_6.substring(var2_8, var2_8 += 8).getBytes("ISO-8859-1");
                    v3 = var6_4;
                    v4 = var3_5++;
                    v5 = ((long)var7_9[0] & 255L) << 56 | ((long)var7_9[1] & 255L) << 48 | ((long)var7_9[2] & 255L) << 40 | ((long)var7_9[3] & 255L) << 32 | ((long)var7_9[4] & 255L) << 24 | ((long)var7_9[5] & 255L) << 16 | ((long)var7_9[6] & 255L) << 8 | (long)var7_9[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl31:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_8 < var5_7) ** continue;
                    var4_6 = "d\u00f1\u00fa\u00d2\u00f0\rJ3\u00dbW\u00d9\u00d8\u00f4\u00c5\u001a\u0095";
                    var5_7 = "d\u00f1\u00fa\u00d2\u00f0\rJ3\u00dbW\u00d9\u00d8\u00f4\u00c5\u001a\u0095".length();
                    var2_8 = 0;
                    while (true) {
                        var7_9 = var4_6.substring(var2_8, var2_8 += 8).getBytes("ISO-8859-1");
                        v3 = var6_4;
                        v4 = var3_5++;
                        v5 = ((long)var7_9[0] & 255L) << 56 | ((long)var7_9[1] & 255L) << 48 | ((long)var7_9[2] & 255L) << 40 | ((long)var7_9[3] & 255L) << 32 | ((long)var7_9[4] & 255L) << 24 | ((long)var7_9[5] & 255L) << 16 | ((long)var7_9[6] & 255L) << 8 | (long)var7_9[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl44:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_8 < var5_7) ** continue;
                    break block9;
                    break;
                }
            }
            var8_10 = v5;
            var10_11 = var0_2.doFinal(new byte[]{(byte)(var8_10 >>> 56), (byte)(var8_10 >>> 48), (byte)(var8_10 >>> 40), (byte)(var8_10 >>> 32), (byte)(var8_10 >>> 24), (byte)(var8_10 >>> 16), (byte)(var8_10 >>> 8), (byte)var8_10});
            v7 = ((long)var10_11[0] & 255L) << 56 | ((long)var10_11[1] & 255L) << 48 | ((long)var10_11[2] & 255L) << 40 | ((long)var10_11[3] & 255L) << 32 | ((long)var10_11[4] & 255L) << 24 | ((long)var10_11[5] & 255L) << 16 | ((long)var10_11[6] & 255L) << 8 | (long)var10_11[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl57:
                // 1 sources

                ** continue;
            }
        }
        MobEffectInstanceUtil.listOfLong = var6_4;
        MobEffectInstanceUtil.listOfInteger = new Integer[4];
        MobEffectInstanceUtil.listOfString[3] = "java/lang/Boolean";
        MobEffectInstanceUtil.listOfString[4] = "java/lang/Void";
        MobEffectInstanceUtil.listOfString[6] = "java/lang/Double";
        MobEffectInstanceUtil.listOfString[9] = "java/lang/Float";
        MobEffectInstanceUtil.listOfString[17] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_165(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_367(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2710;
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
            MobEffectInstanceUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_368(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = MobEffectInstanceUtil.calcInt_367(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_416(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_369(long l, long l2) {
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
            case 0 -> 25;
            case 1 -> 20;
            case 2 -> 5;
            case 3 -> 46;
            case 4 -> 59;
            case 5 -> 18;
            case 6 -> 10;
            case 7 -> 43;
            case 8 -> 60;
            case 9 -> 58;
            case 10 -> 52;
            case 11 -> 34;
            case 12 -> 32;
            case 13 -> 57;
            case 14 -> 16;
            case 15 -> 51;
            case 16 -> 41;
            case 17 -> 38;
            case 18 -> 49;
            case 19 -> 23;
            case 20 -> 9;
            case 21 -> 48;
            case 22 -> 36;
            case 23 -> 33;
            case 24 -> 3;
            case 25 -> 44;
            case 26 -> 42;
            case 27 -> 54;
            case 28 -> 14;
            case 29 -> 37;
            case 30 -> 61;
            case 31 -> 12;
            case 32 -> 22;
            case 33 -> 53;
            case 34 -> 4;
            case 35 -> 40;
            case 36 -> 13;
            case 37 -> 17;
            case 38 -> 62;
            case 39 -> 39;
            case 40 -> 7;
            case 41 -> 63;
            case 42 -> 26;
            case 43 -> 11;
            case 44 -> 1;
            case 45 -> 28;
            case 46 -> 0;
            case 47 -> 29;
            case 48 -> 8;
            case 49 -> 45;
            case 50 -> 56;
            case 51 -> 47;
            case 52 -> 30;
            case 53 -> 21;
            case 54 -> 35;
            case 55 -> 2;
            case 56 -> 31;
            case 57 -> 24;
            case 58 -> 19;
            case 59 -> 55;
            case 60 -> 27;
            case 61 -> 50;
            case 62 -> 15;
            default -> 6;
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
        MobEffectInstanceUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_356() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "x04Z2\\d*6\u0006(Ht)}\u0017,@r,'Z)Dg.}\u00ce";
        objectArray[1] = "uH\u0003?J\u0006uH\u0014cF\to\u0003\u0014}F\u001chrE%\u0014";
        objectArray[2] = "Y*7y\r#E05%\u00177U3~4\u0013?S6$y\u02d9";
        objectArray[3] = Boolean.TYPE;
        MobEffectInstanceUtil.listOfString[3] = "java/lang/Boolean";
        objectArray[4] = Void.TYPE;
        MobEffectInstanceUtil.listOfString[4] = "java/lang/Void";
        objectArray[5] = "\big\u0007Yo\bip[U`\u0012\"pEUu\u0015S%\u001a\f";
        objectArray[6] = Double.TYPE;
        MobEffectInstanceUtil.listOfString[6] = "java/lang/Double";
        objectArray[7] = "\f0#p5\u0014\f04,9\u001b\u0016{429\u000e\u0011\ndjiI";
        objectArray[8] = "Pc\u001e\u001b=\rPc\tG1\u0002J(\tY1\u0017MYY\u0001a]";
        objectArray[9] = Float.TYPE;
        MobEffectInstanceUtil.listOfString[9] = "java/lang/Float";
        objectArray[10] = "\na*v^\u0017\na=*R\u0018\u0010*=4R\r\u0017[om\u0002";
        objectArray[11] = "~<{\u001eI2b&yBS&r%2ST5t`yF^)e`YF^)e\fiC";
        objectArray[12] = ":1/)Pj&+-uJ~6(fdMm0m-qGq!m<~Rz{\u0006>bLk";
        objectArray[13] = ":\u0015m/L\u00001\u001a|`1\u0018\"\u001du)";
        objectArray[14] = "p_\u000bY\u001azp_\u001c\u0005\u0016uj\u0014\u001c\u001b\u0016`meHGE";
        objectArray[15] = "1d\u0017\u0000441d\u0000\\8;+/\u0000B8.,^R\u001c`j";
        objectArray[16] = "\truxd_\trb$hP\u00139b:hE\u0014H3e0\u0002";
        objectArray[17] = Integer.TYPE;
        MobEffectInstanceUtil.listOfString[17] = "java/lang/Integer";
        objectArray[18] = "y`{\b-\u000ey`lT!\u0001c+lJ!\u0014dZ=\u0015y_";
        objectArray[19] = "8\bgAVM8\bp\u001dZB\"Cp\u0003ZW%2![\u000b\u0014";
        objectArray[20] = "\u0003|r\u0019%5\u0003|eE):\u00197e[)/\u001eF7\u0005qo";
        objectArray[21] = "OiSm4\u0007OiD18\bU\"D/8\u001dRS\u0016q`Z";
        objectArray[22] = "]fQ\r\u00120]fFQ\u001e?G-FO\u001e*@\\\u0013\u001bGi";
        objectArray[23] = "|p\u007f{\u001ao|ph'\u0016`f;h9\u0016uaJ8dG";
        objectArray[24] = "Q\u0016*{\u0002MQ\u0016='\u000eBK]=9\u000eWL,ma^\u0013";
        objectArray[25] = "V\u007fa(*BJect0VZf(e4^\\cr(9GP#Aj7UXau";
        objectArray[26] = "rdXjx-n~Z6b9~}\u0011'f1xxKj\u0455";
        objectArray[27] = "\u0000\u0005Ie\u001cz\u000b\nX*}t\u0000\u0001\\p";
        objectArray[28] = "\bWqhK-\b\u0007*\u0017\u001fTR\u0003,oElQ\u0001;(ukS[2'MhQLu\u0017";
        objectArray[29] = "\u0013\u0011T?SzEZIg2lK\u0010U]\u0002jC\u0011R4OiV\t)f\u0003v\\\u0016\u0010?Ky\u0012k";
        objectArray[30] = "A?\u0017d3VAoL\u001b\u0253/\u0015k\u0013%}RC9N$\r";
        objectArray[31] = "\u00027k}k<\u0002g0\u00020(\u001b=7n\u0002\u007f\\fi=Uy\u0004:lbj#\u0001:n\u0002";
        objectArray[32] = "\u0013\u001b\u001d<5nOW\u001e:RoO\u0017\u0019a>]\u0019SD?R`\u001b\u0001\u001a},7D\u0000\u0012\u00068lX\u0005\bfk2L\tymng\u001b\u0019Cco3\u001dkB70z_R\u001b\u007f?4\"";
        objectArray[33] = "G\u0000\u001f\u0010\u0013\"GPDo\u04c4[\u0013T\u001bQ]&E\u0006FP-`\u0013\bT\u0012\u00149[\u0007\u001ao";
        objectArray[34] = "=7W~<4=g\f\u0001\u01ceM3a\u00018pw=`U>";
        objectArray[35] = "OA98gBG\u001d+r\u001c\u0010AM&&KG\u001e\u0010}J F]Ir5d\fX_";
        objectArray[36] = "q8D\u0016nUqh\u001fi\u000b,ib\u001f\u0016j\u0017$9\u001a";
        objectArray[37] = "gnE\b\u0004\u0017g>\u001ew_\u0003~d\u0019\u001bmT9?GG:RacB\u0017\u0005\bdc@w";
        objectArray[38] = "MR\u0010hygM\u0002K\u0017\"sTXL{\u0010$\u0013\u0003\u0011.G\"K_\u0017wxxN_\u0015\u0017";
        objectArray[39] = "\u0012\u001b,\"xoJ\u00074;\u0016\u0555sA.%tr\u001d\u0017e8,";
        objectArray[40] = " *x+No z#T\u0015{9 $8'(}{yTN|\u007f!\u007f+\u0013+#/C";
        objectArray[41] = "\bIy\u0018|GL\u0003|\u000eL]Y\rd\u0016 o\u0004M4OL\u0004W\u00168\u0011s^R\u0016:qp[SMdN*^SO\u0004M/_\b\u0011;\u0017*_\nq9O5D\fN~\u001as\u00034L\u007f\u001b.^J\u0018tO!8\n\u001b>\u0010pGWLb\u001eL\u0006^KeM3[\t\u0017kqv^\r\u0012|IsATK\u0004J}ZD\f=\u00135U\nq";
        objectArray[42] = "Z\u0007r<\u0010aZW)CKuC\r./y&\u0007RrC\u0010r\u0005\fu<M%Y\u0002Ix\u001fzO\u0010p!Wu\u0001m";
        objectArray[43] = "%RHu,k%\u0002\u0013\nw\u007f<X\u0014fE-{\u0001C;\u0012opX\f0)\"+]s";
        objectArray[44] = "<6\u001c\u001f\u0014\u000f1=\u0001\u001ftY69\u0018O#\u000ennF\u001bt[7$MS\u000bI=d\u0019";
        objectArray[45] = "y\u0018~h\t-yH%\u0017R9`\u0012\"{`j$K\u007f\u0017\r2%\u0011=/\b-|HE";
        objectArray[46] = "Y\u001f;`|ZYO`\u001f'N@\u0015gs\u0015\u001d\u0004D:\u001f/H\u0003\u0017qz;AMK\u0000%$\u001a_\r8 ;C\u0006u";
        objectArray[47] = "\u00151\u000b3!b\u0005f\u0012.Sk\u001ab\u0014<\u00048J5LP=}\u0012`\u001d6\"5Eu";
        objectArray[48] = "]W#H(`\u000b\u0015cYBaSE8D\u00156\u000e\u0019g\u0011B2\fQ \u0010}uY\u0017g";
        objectArray[49] = "%!{T\u001c8c<+]%\u008a\u001ca!UF;$d>\f\u001fC'j%\u001cXz~\"*R%";
        objectArray[50] = "Y\u0001)k@yX\u0016zj~qRl,:\u0005fBP$f\u0017,";
        objectArray[51] = "\u000bM&<\ft\u000b\u001d}CW`\u0012Gz/e0P\u001c!C\u000fv\u0004E{=[}PJ\u001d";
        objectArray[52] = "\bwt\u001c\u0010\u001c\u0018 m\u0001b\u0015\u0007$k\u00135FVx?\u007f\f\u0003\u000f&b\u0019\u0013KX3";
        Object[] objectArray2 = objectArray;
        objectArray[53] = "[X_k\u0007\u001dS\u0004M!|OUT@u+\u0018\u000b\u0000\u001f\u0019MQP\u0003C}\u0011\u001dS\u0005";
    }

    private static Class calcClass_317(long l, long l2) {
        Class<?> clazz = null;
        int n = MobEffectInstanceUtil.calcInt_369(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            MobEffectInstanceUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_951(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_952(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_953(long l, long l2) {
        int n = MobEffectInstanceUtil.calcInt_369(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = MobEffectInstanceUtil.calcClass_317(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MobEffectInstanceUtil.calcClass_317(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MobEffectInstanceUtil.calcField_951(clazz3, string2, clazz2)) != null) {
                    MobEffectInstanceUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MobEffectInstanceUtil.calcField_952(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MobEffectInstanceUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MobEffectInstanceUtil.calcClass_317(1903902243101982L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_951(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_952(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_953(long l, long l2) {
        int n = MobEffectInstanceUtil.calcInt_369(l, l2);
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
                clazz3 = MobEffectInstanceUtil.calcClass_317(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MobEffectInstanceUtil.calcClass_317(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MobEffectInstanceUtil.calcMethod_951(clazz, string, clazz2, n2, classArray2)) != null) {
                        MobEffectInstanceUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MobEffectInstanceUtil.calcClass_317(1903902243101982L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MobEffectInstanceUtil.calcMethod_952(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MobEffectInstanceUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MobEffectInstanceUtil.calcClass_317(1903902243101982L, 0L);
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

    private static MethodHandle calcMethodHandle_317(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'h' || c == '\u00f9' || c == 'u' || c == '\u00ca') {
                field = MobEffectInstanceUtil.calcField_953(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'h' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'u' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = MobEffectInstanceUtil.calcMethod_953(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'K' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_392(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = MobEffectInstanceUtil.calcMethodHandle_317(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_417(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MobEffectInstanceUtil.class, "calcInt_368", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(MobEffectInstanceUtil.class, "calcObject_392", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

