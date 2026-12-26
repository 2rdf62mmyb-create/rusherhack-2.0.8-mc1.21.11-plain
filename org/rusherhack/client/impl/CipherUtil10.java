/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import baritone.api.IBaritone;
import baritone.api.IBaritoneProvider;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalXZ;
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
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.AutoSorter;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil10
implements Globals {
    private static int intValue;
    private static boolean boolValue;
    private static final long longValue;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;
    private static /* synthetic */ CallSite siteCS_811;
    private static /* synthetic */ CallSite siteCS_812;

    public static void doVoid_479() {
        long l = longValue ^ 0x392AB811EEB7L;
        intValue = -1;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                CipherUtil10.longValue = VectorUtil.calcUtil3_2(7342790337207213313L, -7395288920274895053L, MethodHandles.lookup().lookupClass()).calcLong_10(59986627881627L);
                var11 = CipherUtil10.longValue ^ 139433343096948L;
                CipherUtil10.listOfObject = new Object[40];
                CipherUtil10.listOfString = new String[40];
                CipherUtil10.doVoid_482();
                CipherUtil10.map = new HashMap<K, V>(13);
                var0_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var11 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var11 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var6_3 = new long[4];
                var3_4 = 0;
                var4_5 = "\u008e\u0006\u0007\u00b8\u00c1\u009f+\u00e0w\u0016\u0096l7}\r\u009e";
                var5_6 = "\u008e\u0006\u0007\u00b8\u00c1\u009f+\u00e0w\u0016\u0096l7}\r\u009e".length();
                var2_7 = 0;
                while (true) {
                    var7_8 = var4_5.substring(var2_7, var2_7 += 8).getBytes("ISO-8859-1");
                    v3 = var6_3;
                    v4 = var3_4++;
                    v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_7 < var5_6) ** continue;
                    var4_5 = "\u00fc/\u0000\u0004M[0\u007f\u000ee\u00c7Eh)\u000b\u00d7";
                    var5_6 = "\u00fc/\u0000\u0004M[0\u007f\u000ee\u00c7Eh)\u000b\u00d7".length();
                    var2_7 = 0;
                    while (true) {
                        var7_8 = var4_5.substring(var2_7, var2_7 += 8).getBytes("ISO-8859-1");
                        v3 = var6_3;
                        v4 = var3_4++;
                        v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_7 < var5_6) ** continue;
                    break block9;
                    break;
                }
            }
            var8_9 = v5;
            var10_10 = var0_1.doFinal(new byte[]{(byte)(var8_9 >>> 56), (byte)(var8_9 >>> 48), (byte)(var8_9 >>> 40), (byte)(var8_9 >>> 32), (byte)(var8_9 >>> 24), (byte)(var8_9 >>> 16), (byte)(var8_9 >>> 8), (byte)var8_9});
            v7 = ((long)var10_10[0] & 255L) << 56 | ((long)var10_10[1] & 255L) << 48 | ((long)var10_10[2] & 255L) << 40 | ((long)var10_10[3] & 255L) << 32 | ((long)var10_10[4] & 255L) << 24 | ((long)var10_10[5] & 255L) << 16 | ((long)var10_10[6] & 255L) << 8 | (long)var10_10[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl55:
                // 1 sources

                ** continue;
            }
        }
        CipherUtil10.listOfLong = var6_3;
        CipherUtil10.listOfInteger = new Integer[4];
        CipherUtil10.intValue = -1;
        CipherUtil10.boolValue = 5 >> 3;
    }

    public static void doVoid_480() {
        block23: {
            int n;
            block22: {
                int n2;
                int n3;
                IBaritone iBaritone;
                String string;
                block21: {
                    int n4;
                    long l;
                    block20: {
                        block19: {
                            boolean bl;
                            block12: {
                                block13: {
                                    block17: {
                                        int n5;
                                        block18: {
                                            block15: {
                                                block16: {
                                                    block14: {
                                                        l = longValue ^ 0x11590F1B0295L;
                                                        string = AutoSorter.getString();
                                                        iBaritone = CipherUtil10.plainSite_811(8482008435181947244L, l).getPrimaryBaritone();
                                                        Optional optional = iBaritone.getPathingBehavior().ticksRemainingInSegment();
                                                        bl = iBaritone.getCustomGoalProcess().isActive();
                                                        if (string != null) break block12;
                                                        if (!bl) break block13;
                                                        n5 = optional.isEmpty();
                                                        if (string != null) break block14;
                                                        if (n5 != 0) break block15;
                                                        double d = (Double)optional.get() - 100.0;
                                                        n5 = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                                                    }
                                                    if (string != null) break block16;
                                                    if (n5 < 0) break block15;
                                                    n5 = boolValue ? 1 : 0;
                                                }
                                                if (string != null) break block17;
                                                if (n5 == 0) break block18;
                                            }
                                            return;
                                        }
                                        n5 = intValue = intValue + (4 ^ 5);
                                    }
                                    if (string == null) break block19;
                                }
                                bl = false;
                            }
                            boolValue = bl;
                        }
                        n4 = intValue;
                        if (string != null) break block20;
                        switch (n4) {
                            case 0: {
                                Minecraft class_3102 = Globals.Minecraft;
                                LocalPlayer class_7462 = class_3102.player;
                                ChunkPos class_19232 = ((Entity)class_7462).method_31476();
                                long cfr_ignored_1 = 0x3646ED177EC8ADDBL ^ l;
                                long cfr_ignored_2 = 0x252763795FBD1180L ^ l;
                                n3 = class_19232.x * 16 + 8;
                                Minecraft MonsterRoomFeature = Globals.Minecraft;
                                LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                                ChunkPos class_19233 = ((Entity)ChatTypeDecoration).method_31476();
                                long cfr_ignored_3 = 0x331F873C65820F3FL ^ l;
                                long cfr_ignored_4 = 0x77639C1448C40365L ^ l;
                                n2 = (class_19233.z - (3 & 5)) * 16 + 8;
                                break block21;
                            }
                            case 1: {
                                Minecraft SaveAllCommand = Globals.Minecraft;
                                LocalPlayer class_7464 = SaveAllCommand.player;
                                ChunkPos class_19234 = ((Entity)class_7464).method_31476();
                                long cfr_ignored_5 = 0x331F873C65820F3FL ^ l;
                                long cfr_ignored_6 = 0x77639C1448C40365L ^ l;
                                n3 = (class_19234.x + (5 >> 2)) * 16 + 8;
                                Minecraft class_3105 = Globals.Minecraft;
                                LocalPlayer class_7465 = class_3105.player;
                                ChunkPos class_19235 = ((Entity)class_7465).method_31476();
                                long cfr_ignored_7 = 0x331F873C65820F3FL ^ l;
                                long cfr_ignored_8 = 0x77639C1448C40365L ^ l;
                                n2 = class_19235.z * 16 + 8;
                                break block21;
                            }
                            case 2: {
                                Minecraft SaveOffCommand = Globals.Minecraft;
                                LocalPlayer class_7466 = SaveOffCommand.player;
                                ChunkPos class_19236 = ((Entity)class_7466).method_31476();
                                long cfr_ignored_9 = 0x331F873C65820F3FL ^ l;
                                long cfr_ignored_10 = 0x77639C1448C40365L ^ l;
                                n3 = class_19236.x * 16 + 8;
                                Minecraft SaveOnCommand = Globals.Minecraft;
                                LocalPlayer class_7467 = SaveOnCommand.player;
                                ChunkPos class_19237 = ((Entity)class_7467).method_31476();
                                long cfr_ignored_11 = 0x331F873C65820F3FL ^ l;
                                long cfr_ignored_12 = 0x77639C1448C40365L ^ l;
                                n2 = (class_19237.z + (3 >> 1)) * 16 + 8;
                                break block21;
                            }
                            case 3: {
                                Minecraft NetherFortressStructure = Globals.Minecraft;
                                LocalPlayer class_7468 = NetherFortressStructure.player;
                                ChunkPos class_19238 = ((Entity)class_7468).method_31476();
                                long cfr_ignored_13 = 0x331F873C65820F3FL ^ l;
                                long cfr_ignored_14 = 0x77639C1448C40365L ^ l;
                                n3 = (class_19238.x - (5 >> 2)) * 16 + 8;
                                Minecraft class_3109 = Globals.Minecraft;
                                LocalPlayer MessageSignature = class_3109.player;
                                ChunkPos class_19239 = ((Entity)MessageSignature).method_31476();
                                long cfr_ignored_15 = 0x331F873C65820F3FL ^ l;
                                long cfr_ignored_16 = 0x77639C1448C40365L ^ l;
                                n2 = class_19239.z * 16 + 8;
                                break block21;
                            }
                            default: {
                                Minecraft class_31010 = Globals.Minecraft;
                                LocalPlayer class_74610 = class_31010.player;
                                ChunkPos class_192310 = ((Entity)class_74610).method_31476();
                                long cfr_ignored_17 = 0x331F873C65820F3FL ^ l;
                                long cfr_ignored_18 = 0x77639C1448C40365L ^ l;
                                n4 = class_192310.x * 16 + 8;
                            }
                        }
                    }
                    n3 = n4;
                    Minecraft class_31011 = Globals.Minecraft;
                    LocalPlayer class_74611 = class_31011.player;
                    ChunkPos class_192311 = ((Entity)class_74611).method_31476();
                    long cfr_ignored_19 = 0x331F873C65820F3FL ^ l;
                    long cfr_ignored_20 = 0x77639C1448C40365L ^ l;
                    n2 = class_192311.z * 16 + 8;
                }
                GoalXZ goalXZ = new GoalXZ(n3, n2);
                iBaritone.getCustomGoalProcess().setGoalAndPath((Goal)goalXZ);
                n = intValue += 3 >> 1;
                int n6 = 3;
                if (string != null) break block22;
                if (n <= n6) break block23;
                n = 3 & 4;
                n6 = 1;
            }
            intValue = n;
        }
    }

    public static void doVoid_481() {
        long l = longValue ^ 0x61B0DCDCB903L;
        intValue = -1;
        boolValue = CipherUtil10.plainSite_812(-3593778689228885254L, l).getPrimaryBaritone().getCustomGoalProcess().isActive();
    }

    private static IdentifierException calcclass_151_227(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_540(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x59B6;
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
            CipherUtil10.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_541(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = CipherUtil10.calcInt_540(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_605(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_542(long l, long l2) {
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
            case 0 -> 3;
            case 1 -> 12;
            case 2 -> 44;
            case 3 -> 23;
            case 4 -> 39;
            case 5 -> 55;
            case 6 -> 2;
            case 7 -> 42;
            case 8 -> 54;
            case 9 -> 10;
            case 10 -> 7;
            case 11 -> 53;
            case 12 -> 5;
            case 13 -> 34;
            case 14 -> 13;
            case 15 -> 52;
            case 16 -> 15;
            case 17 -> 63;
            case 18 -> 6;
            case 19 -> 48;
            case 20 -> 27;
            case 21 -> 35;
            case 22 -> 59;
            case 23 -> 36;
            case 24 -> 31;
            case 25 -> 45;
            case 26 -> 60;
            case 27 -> 49;
            case 28 -> 56;
            case 29 -> 19;
            case 30 -> 14;
            case 31 -> 28;
            case 32 -> 37;
            case 33 -> 20;
            case 34 -> 32;
            case 35 -> 43;
            case 36 -> 62;
            case 37 -> 16;
            case 38 -> 1;
            case 39 -> 25;
            case 40 -> 26;
            case 41 -> 61;
            case 42 -> 47;
            case 43 -> 30;
            case 44 -> 50;
            case 45 -> 18;
            case 46 -> 9;
            case 47 -> 41;
            case 48 -> 40;
            case 49 -> 17;
            case 50 -> 24;
            case 51 -> 38;
            case 52 -> 21;
            case 53 -> 46;
            case 54 -> 51;
            case 55 -> 11;
            case 56 -> 8;
            case 57 -> 22;
            case 58 -> 0;
            case 59 -> 4;
            case 60 -> 57;
            case 61 -> 29;
            case 62 -> 33;
            default -> 58;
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
        CipherUtil10.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_482() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001e\t|\bs9\u0002\u0013~Ti-\u0012\u00105Em%\u0014\u0015o\bh!\u0001\u00175\u0144";
        objectArray[1] = Integer.TYPE;
        CipherUtil10.listOfString[1] = "java/lang/Integer";
        objectArray[2] = ":,ad`n6(=ldhv\u000fr\u007f}u7#vLDH";
        objectArray[3] = "1B\u001fg,'=FCo(!}j/o*!'L\u0003k\b:<U\u0004j=:";
        objectArray[4] = "\u0015\u001d90\u001aN\u0019\u0019e8\u001eHY5\t8\u001cH\u0003\u0013%<";
        objectArray[5] = "_Ea*6&SA=\"2 \u0013Fv+#?TKam\u000b\u0019\\P{*,.\u007fA{\"4 RV";
        objectArray[6] = "H<&\u001aI\u0015V4<U(\u0010V4?\u0015\u0006\f";
        objectArray[7] = "QN\u00108\u0014.QN\u0007d\u0018!K\u0005\u0007z\u00184LtW'I";
        objectArray[8] = "7a\u000f\u0006\u0017\u00137a\u0018Z\u001b\u001c-*\u0018D\u001b\t*[L\u001cL";
        objectArray[9] = "\bhCZ\u0012J\u0004l\u001fR\u0016LDyC\\\u0005@\u0019z\u001fz%P\u0019}^^!J\u000beaA\tF\u000fzB";
        objectArray[10] = "^\u0004j\u0013n\u001fR\u00006\u001bj\u0019\u0012\u0015y\u000er\u0019R\u00026\u001du\u0011P\u00166=u\u0011P";
        objectArray[11] = Void.TYPE;
        CipherUtil10.listOfString[11] = "java/lang/Void";
        objectArray[12] = "CtGlt\u001dCtP0x\u0012Y?P.x\u0007^N\u0002{+G";
        objectArray[13] = Boolean.TYPE;
        CipherUtil10.listOfString[13] = "java/lang/Boolean";
        objectArray[14] = "[\u0017PyUm[\u0017G%YbA\\G;YwF-\u0015b\t";
        objectArray[15] = "W/\b;9L\\ \u0019tXBW+\u001d.";
        objectArray[16] = "z>@\u000eMCq1QA'@e=Z\n";
        objectArray[17] = Double.TYPE;
        CipherUtil10.listOfString[17] = "java/lang/Double";
        objectArray[18] = "3z;=)\u001e/`9a3\n?crp7\u00029f(=:\u001b5&\u001b\u007f4\t=d/";
        objectArray[19] = ".vI&u\n2lKzo\u001e\"o\u0000kk\u0016$jZ&n\u00121h\u0000\u0408";
        objectArray[20] = "&\u000fl&\u0006&-\u0000}i{>>\u0007t ";
        objectArray[21] = "\u001aY/\"b+SOw'R'N\\I 56BL| RrH\u0011r&?2\u0013B\u007fZ";
        objectArray[22] = ">n\u007fYu=~5,T\t?iy\u0016@h5m\u007f?p`*ey)\\dP?4!B7inw-_\t";
        objectArray[23] = "d(J\tm='>HS\u0001 >$\u0010O[1:&\u0012R`:0\u000e\u0015ol3:\"\u0015H\u0001`a.\u0002Ox=2?J4";
        objectArray[24] = "a\u001d:q\bHlD1hh\u001e=\u0010:c?IcGb\u000fU\u000fc\u001fe4V\fbM";
        objectArray[25] = "H#^,mmM#@>\u0001z\u001b8s5he?\"P\nh}\u0016D\u00031=;\u001a/S6x8v{L6={\t|\f3y\u0001";
        objectArray[26] = "\u0015[j^pFHZt\u0011\u000e\u0018DJi\rYG\u001c\u00174a7INJm[0\fT]";
        objectArray[27] = "AhTj\u007f*\u001ciJ%\u0001t\u0010yW9V+H$\u000bU8%\u001aySo?`\u0000n";
        objectArray[28] = "\tmS\u0011^\u0013X._\f`E_ d\u0000\u001cJS:S#\rJ[\"]\u000e\u001a*\t;\u0005T\fKJ-\u0007\u000e`";
        objectArray[29] = "u~_FIe{l\u000fy8\\/1V\u001a\u000f1\u007fp\r@";
        objectArray[30] = "\"cCU\nR,q\u0013j\\kx`B\u0007V\u00025u\u000b\u00165Z;\"\u001f\t\\\u0017.k\u000ej";
        objectArray[31] = "z%\u007f~J\u0010'vn61\u0006+g\u001ee\u000b\u001b#*!?\u0001\u000f;\u001b";
        objectArray[32] = ":v}<#74d-\u0003\u01cd\u000eh8'n|4o}=y";
        objectArray[33] = "3\u000b\u0014aZUnX\u0005)!Mtx\u0010h]]\u000f\u0004K(BUbT\ns\u0018,";
        objectArray[34] = "jqVmU-9,\u001d32*g2M5_\u0018i+Z<2-n7\u001d;\u0003v?/@Q";
        objectArray[35] = "m#\u0019G\u007f\u0005h#\u0007U\u0013\b(\r\u0010Er\u0017>DJ\u0007+\n*)\u001aFpPS";
        objectArray[36] = "WQ\u001e\r\u0000e\u0006\u0012\u0012\u0010>3\u0001\u001c:\bE \u000b\u0005>\u0012W84\u001a\u0016\u001eS'\u0017`O\u0012\\\"\u0000\fJ\u0012B0l";
        objectArray[37] = "\r#GVg\u0007Xo_X\u0004^\r^\u0005\\`E\u0006f\b\u0005k\\";
        objectArray[38] = "\u0015\f\u000b%\n\u0001I\u000eBxl\u01e7y\u000e\u001cu\u0006\u0005F\u001c\u0013kT>";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "|YJ\u000ejK\u007fZK\\Q\u0015,Z\u0015\u000b='z\u001fISopqZ\u0012S/@,[\f\u001cQ";
    }

    private static Class calcClass_424(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil10.calcInt_542(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil10.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1272(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1273(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1274(long l, long l2) {
        int n = CipherUtil10.calcInt_542(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil10.calcClass_424(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil10.calcClass_424(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil10.calcField_1272(clazz3, string2, clazz2)) != null) {
                    CipherUtil10.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil10.calcField_1273(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil10.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil10.calcClass_424(1125592934459610L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1272(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1273(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1274(long l, long l2) {
        int n = CipherUtil10.calcInt_542(l, l2);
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
                clazz3 = CipherUtil10.calcClass_424(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil10.calcClass_424(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil10.calcMethod_1272(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil10.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil10.calcClass_424(1125592934459610L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil10.calcMethod_1273(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil10.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil10.calcClass_424(1125592934459610L, 0L);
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

    private static MethodHandle calcMethodHandle_424(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'R' || c == 'S' || c == 'k' || c == '\u00ce') {
                field = CipherUtil10.calcField_1274(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'R' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'S' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'k' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil10.calcMethod_1274(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ba' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_547(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil10.calcMethodHandle_424(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_606(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ IBaritoneProvider plainSite_811(long l, long l2) {
        CallSite callSite = siteCS_811;
        if (callSite == null) {
            callSite = siteCS_811 = CipherUtil10.calcCallSite_606(MethodHandles.lookup(), "d", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_812(long l, long l2) {
        CallSite callSite = siteCS_812;
        if (callSite == null) {
            callSite = siteCS_812 = CipherUtil10.calcCallSite_606(MethodHandles.lookup(), "d", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil10.class, "calcInt_541", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil10.class, "calcObject_547", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

