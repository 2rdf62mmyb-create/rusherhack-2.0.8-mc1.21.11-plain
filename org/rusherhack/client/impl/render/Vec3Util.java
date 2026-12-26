/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.Vec3Util2;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Vec3Util {
    private final Vec3 Vec3;
    private final Direction Direction;
    private final Vec3 class_243_1;
    private final Vec3 class_243_2;
    private final Vec3 class_243_3;
    private static final DecimalFormat CONST_905;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public Vec3[] getclass_243Array() {
        long l = longValue ^ 0x5F00DB2FC6FL;
        Vec3[] class_243Array = new Vec3[4];
        class_243Array[3 >> 2] = this.class_243_1;
        class_243Array[2 ^ 3] = this.class_243_2;
        class_243Array[2] = this.Vec3;
        class_243Array[3] = this.class_243_3;
        return class_243Array;
    }

    public Vec3 getclass_243() {
        long l = longValue ^ 0x5FA2057CB44EL;
        return this.class_243_2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean calcBool_22(Vec3 VanillaChestLoot, Vec3 PlayerWallHeadBlock, Vec3 VanillaEntityLoot, Vec3 PlayerHeadBlock, Vec3 PoweredBlock, Vec3 VanillaFishingLoot, Vec3 LootTableProvider, Vec3 object) {
        long l = longValue ^ 0x153E7DCCE67FL;
        String[] stringArray = Vec3Util2.getStringArray_8();
        Vec3Util vec3Util = vec3Util2;
        Vec3Util vec3Util2 = object;
        Vec3Util vec3Util3 = vec3Util;
        boolean bl = VanillaChestLoot.equals((Object)PlayerWallHeadBlock);
        if (stringArray != null) return bl;
        if (!bl) return false;
        bl = VanillaEntityLoot.equals((Object)PlayerHeadBlock);
        if (stringArray != null) return bl;
        if (!bl) return false;
        bl = PoweredBlock.equals((Object)VanillaFishingLoot);
        if (stringArray != null) return bl;
        if (!bl) return false;
        bl = LootTableProvider.equals((Object)vec3Util2);
        if (stringArray != null) return bl;
        if (!bl) return false;
        return (4 ^ 5) != 0;
    }

    public String toString() {
        long l = longValue ^ 0x6F9B84BAF1B4L;
        String string = this.Vec3.toString();
        String string2 = this.class_243_3.toString();
        String string3 = this.class_243_2.toString();
        String string4 = this.class_243_1.toString();
        long cfr_ignored_0 = 0x56ED9A175788A518L ^ l;
        long cfr_ignored_1 = 0x358B5A9D23A0C930L ^ l;
        long cfr_ignored_2 = 0x115B8638D07B09FAL ^ l;
        long cfr_ignored_3 = 0x2AB9F78A6C1B42C7L ^ l;
        return super.toString() + "{topLeft=" + string4 + ", topRight=" + string3 + ", bottomLeft=" + string2 + ", bottomRight=" + string + "}";
    }

    public Vec3 getclass_243_4() {
        long l = longValue ^ 0x4BAEBF2A7CD9L;
        return this.Vec3;
    }

    public Vec3Util(Vec3 VanillaChestLoot, Vec3 PlayerWallHeadBlock, Vec3 VanillaEntityLoot, Vec3 PlayerHeadBlock, Direction object) {
        Vec3Util vec3Util = vec3Util2;
        Vec3Util vec3Util2 = object;
        Object object2 = object = vec3Util;
        Object object3 = object;
        object.class_243_1 = VanillaChestLoot;
        object3.class_243_2 = PlayerWallHeadBlock;
        object3.class_243_3 = VanillaEntityLoot;
        object2.Vec3 = PlayerHeadBlock;
        object2.Direction = vec3Util2;
    }

    public Direction getclass_2350() {
        long l = longValue ^ 0x5D4D5B312320L;
        return this.Direction;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                Vec3Util.longValue = VectorUtil.calcUtil3_2(-382563817621288020L, 5770661505991682895L, MethodHandles.lookup().lookupClass()).calcLong_10(119447977380802L);
                Vec3Util.listOfObject = new Object[29];
                Vec3Util.listOfString_2 = new String[29];
                Vec3Util.doVoid_322();
                Vec3Util.map = new HashMap<K, V>(13);
                var0 = Vec3Util.longValue ^ 129005904009404L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[4];
                var7_4 = 0;
                var6_5 = "\u00c9'\u00bf\u0015\u0097\u0097\u00ed{g\u00e9\u000b_\u00064)\u008d\u00fcV\u00f8P\u00dd\u00f8f\u0097\u009eX\u000e\u00c2\u009c\u00f0f\u00eb H\u00ad\u00b4:\u0095^\u00ddR\u008al\u0094\u00d0\u00ee\u00e5\u00a3\u00e5\u008e\u00ed\u00f4d\u000e \u00e1j=\u0001\u00c6TG\u0093\u0080\u0000";
                var8_6 = "\u00c9'\u00bf\u0015\u0097\u0097\u00ed{g\u00e9\u000b_\u00064)\u008d\u00fcV\u00f8P\u00dd\u00f8f\u0097\u009eX\u000e\u00c2\u009c\u00f0f\u00eb H\u00ad\u00b4:\u0095^\u00ddR\u008al\u0094\u00d0\u00ee\u00e5\u00a3\u00e5\u008e\u00ed\u00f4d\u000e \u00e1j=\u0001\u00c6TG\u0093\u0080\u0000".length();
                var5_7 = 32;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = Vec3Util.calcString_202(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0003\u00ceyyrW8\u0095\u00acG\u0004\u00b9\u0091\u00e3c\u00a2\u00c5\u009a\u00a3\u00f7\u00d0F&[c\u00ed\f\u00d5)\r\u0097\u0011\u0018D9\u0018\u00d1\u00a3\u00fd\u00cb\u00ca\u00ec\u0004\u00ba\u0092\u00b1Y\u00a0\u0001C\u00b2\u0090\u00b2\u00b1g\u0090\u0098";
                    var8_6 = "\u0003\u00ceyyrW8\u0095\u00acG\u0004\u00b9\u0091\u00e3c\u00a2\u00c5\u009a\u00a3\u00f7\u00d0F&[c\u00ed\f\u00d5)\r\u0097\u0011\u0018D9\u0018\u00d1\u00a3\u00fd\u00cb\u00ca\u00ec\u0004\u00ba\u0092\u00b1Y\u00a0\u0001C\u00b2\u0090\u00b2\u00b1g\u0090\u0098".length();
                    var5_7 = 32;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = Vec3Util.calcString_202(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        Vec3Util.listOfString = var9_3;
        Vec3Util.listOfString_1 = new String[4];
        Vec3Util.CONST_905 = new DecimalFormat();
        Vec3Util.listOfString[0] = "\\<0\u00f0\u00c4\\\n\u007f\u00b3\u00e3e\u008e\u00a3\u0090\u00bf\t";
        Vec3Util.listOfString[2] = "f8\u00ff\u00bc&6\u00e5*\u00e1\u0093\u00a6v,\u00a8\u00b8I";
        Vec3Util.listOfString_2[4] = "java/lang/Boolean";
        Vec3Util.listOfString_2[10] = "java/lang/Void";
        Vec3Util.listOfString_2[13] = "java/lang/Integer";
    }

    public int hashCode() {
        int n;
        block0: {
            long l = longValue ^ 0x51125C9C0364L;
            String[] stringArray = Vec3Util2.getStringArray_8();
            Object[] objectArray = new Object[4];
            objectArray[2 & 5] = this.class_243_1;
            objectArray[5 >> 2] = this.class_243_2;
            objectArray[2] = this.Vec3;
            objectArray[3] = this.class_243_3;
            n = Objects.hash(objectArray);
            if (!Setting.isEnabled_2549()) break block0;
            Vec3Util2.setStringArray_8(new String[2]);
        }
        return n;
    }

    public Vec3 getclass_243_2() {
        long l = longValue ^ 0x761B82547A5BL;
        return this.class_243_3;
    }

    private boolean calcBool_23(Vec3Util vec3Util) {
        boolean bl;
        block4: {
            block5: {
                boolean bl2;
                block2: {
                    block3: {
                        long l = longValue ^ 0x7A3FBF6D60A4L;
                        String[] stringArray = Vec3Util2.getStringArray_8();
                        Vec3Util vec3Util2 = vec3Util3;
                        Vec3Util vec3Util3 = vec3Util;
                        Vec3Util vec3Util4 = vec3Util = vec3Util2;
                        bl2 = vec3Util4.calcBool_22(vec3Util.class_243_1, vec3Util3.class_243_1, vec3Util4.class_243_2, vec3Util3.class_243_2, vec3Util.class_243_3, vec3Util3.class_243_3, vec3Util.Vec3, vec3Util3.Vec3);
                        if (stringArray != null) break block2;
                        if (bl2) break block3;
                        Vec3Util vec3Util5 = vec3Util;
                        bl2 = vec3Util5.calcBool_22(vec3Util.class_243_1, vec3Util3.class_243_2, vec3Util5.class_243_2, vec3Util3.Vec3, vec3Util.class_243_3, vec3Util3.class_243_3, vec3Util.Vec3, vec3Util3.class_243_1);
                        if (stringArray != null) break block2;
                        if (bl2) break block3;
                        Vec3Util vec3Util6 = vec3Util;
                        bl2 = vec3Util6.calcBool_22(vec3Util.class_243_1, vec3Util3.class_243_3, vec3Util6.class_243_2, vec3Util3.Vec3, vec3Util.class_243_3, vec3Util3.class_243_1, vec3Util.Vec3, vec3Util3.class_243_2);
                        if (stringArray != null) break block2;
                        if (bl2) break block3;
                        Vec3Util vec3Util7 = vec3Util;
                        bl = vec3Util7.calcBool_22(vec3Util.class_243_1, vec3Util3.Vec3, vec3Util7.class_243_2, vec3Util3.class_243_1, vec3Util.class_243_3, vec3Util3.class_243_2, vec3Util.Vec3, vec3Util3.class_243_3);
                        if (stringArray != null) break block4;
                        if (!bl) break block5;
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    public Vec3 getclass_243_3() {
        long l = longValue ^ 0xEA5767743EFL;
        return this.class_243_1;
    }

    public boolean equals(Object object) {
        Object object2;
        Object object3;
        block6: {
            block7: {
                block5: {
                    long l = longValue ^ 0x74917BEEEC10L;
                    String[] stringArray = Vec3Util2.getStringArray_8();
                    Vec3Util vec3Util = object3;
                    object3 = object;
                    Object object4 = object = vec3Util;
                    if (stringArray == null) {
                        if (object4 == object3) {
                            return 3 >> 1;
                        }
                        object4 = object3;
                    }
                    if (object4 == null) break block5;
                    object2 = object.getClass();
                    if (stringArray != null) break block6;
                    if (object2 == object3.getClass()) break block7;
                }
                return false;
            }
            object2 = object3;
        }
        object3 = (Vec3Util)object2;
        return super.calcBool_23((Vec3Util)object3);
    }

    private static IdentifierException calcclass_151_150(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_202(byte[] byArray) {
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

    private static String calcString_203(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x46CE;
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
            Vec3Util.listOfString_1[n2] = Vec3Util.calcString_202(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_357(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Vec3Util.calcString_203(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_379(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_336(long l, long l2) {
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
            case 0 -> 39;
            case 1 -> 8;
            case 2 -> 22;
            case 3 -> 41;
            case 4 -> 40;
            case 5 -> 51;
            case 6 -> 54;
            case 7 -> 33;
            case 8 -> 14;
            case 9 -> 52;
            case 10 -> 9;
            case 11 -> 49;
            case 12 -> 63;
            case 13 -> 53;
            case 14 -> 15;
            case 15 -> 6;
            case 16 -> 25;
            case 17 -> 61;
            case 18 -> 47;
            case 19 -> 16;
            case 20 -> 26;
            case 21 -> 0;
            case 22 -> 28;
            case 23 -> 31;
            case 24 -> 38;
            case 25 -> 11;
            case 26 -> 4;
            case 27 -> 32;
            case 28 -> 7;
            case 29 -> 45;
            case 30 -> 18;
            case 31 -> 1;
            case 32 -> 27;
            case 33 -> 24;
            case 34 -> 3;
            case 35 -> 55;
            case 36 -> 43;
            case 37 -> 37;
            case 38 -> 62;
            case 39 -> 42;
            case 40 -> 20;
            case 41 -> 23;
            case 42 -> 10;
            case 43 -> 5;
            case 44 -> 50;
            case 45 -> 2;
            case 46 -> 60;
            case 47 -> 17;
            case 48 -> 57;
            case 49 -> 35;
            case 50 -> 30;
            case 51 -> 59;
            case 52 -> 56;
            case 53 -> 44;
            case 54 -> 36;
            case 55 -> 46;
            case 56 -> 34;
            case 57 -> 19;
            case 58 -> 48;
            case 59 -> 58;
            case 60 -> 12;
            case 61 -> 13;
            case 62 -> 29;
            default -> 21;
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
        Vec3Util.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_322() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "g3]\u0017I\u0014{)_KS\u0000k*\u0014ZW\bm/N\u0017R\fx-\u0014K^\u000fl$H\u0017\u0247";
        objectArray[1] = "\u001f\u001c\u000f2{&\u001f\u001c\u0018nw)\u0005W\u0018pw<\u0002&I/#\u007f";
        objectArray[2] = "\r\u000eCI\\\\\r\u000eT\u0015PS\u0017ET\u000bPF\u00104\u0005S\u0002";
        objectArray[3] = "x|9nl\u0013ss(!\r\u001dxx,{";
        objectArray[4] = Boolean.TYPE;
        Vec3Util.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "q\u0001)C.bm\u001b+\u001f4v}\u0018`\u000e0~{\u001d:C5zn\u001f`\u001f9yz\u0016<C\u057d";
        objectArray[6] = "-\u0015IF~}X5BIo2%-QNf{M";
        objectArray[7] = "\\\u000fc\u0013X8\\\u000ftOT7FDtQT\"A5&\b\u0004";
        objectArray[8] = "\u000f\u0006I\u001d<:\u0013\u001cKA&.\u0003\u001f\u0000P!=\u0005Z]V:;\t\u001aI\u001d\u001d*\u0014\u0000G])";
        objectArray[9] = "\u0011\u0003vKI\u0003d#}DXL\u0019;nCQ\u0005q";
        objectArray[10] = Void.TYPE;
        Vec3Util.listOfString_2[10] = "java/lang/Void";
        objectArray[11] = "o\f*-\\\u0004q\u00040b=\u0013o\b?8\u0001";
        objectArray[12] = ".3fW\u0015b[\u0013mX\u0004-:\u001dfS\u0000wN";
        objectArray[13] = Integer.TYPE;
        Vec3Util.listOfString_2[13] = "java/lang/Integer";
        objectArray[14] = " MI}C\f+BX2>\u00148EQ{";
        objectArray[15] = "\ffV3ZHJ9K28\u052b1?\u000f>\u0000OV?\u000e%B*";
        objectArray[16] = "O4w%8G\f? tR\u0013\u000f;s~)~Lwh'o\u001b\u001a8h`REJ;\"\u007f5EK `\u001a";
        objectArray[17] = "\u0001X9~wp^X7u\u0012\u00d0:\u00027hkvAX.c|\u000b\u0005X1tsg\u0004E3t\u0012";
        objectArray[18] = "<ZjZ\b\u001f#@$0\u0135rcK7\u000f\u0007K @`^";
        objectArray[19] = "P7\u0006)\u000b\u0001O-HC\u0222lP7\u0006)\u000b\u0001O-HCUPKlS$UQP.6";
        objectArray[20] = "ial_qyv{\"5\u019c\u00146p1\n~-u{f[";
        objectArray[21] = "G;b\u0016\\IX!,|\u0200$\u0018*?CS\u001d[!h\u00129\u001dS5m\u0016\u0000^Xb<|\u0000VLg8EC]\u001b6REKI\u001e2k\u0006@\u001eOXk\u000eT\u001bKa(\u0005\u0003J!a \u0011\u0006N\u0018\"+FW$\u0018*?CS\u001d[!h\u00129\u001dS5m\u0016\u0000^Xb<|\u0002\u0018\\`7\u001b\u0002\u0019G\"R";
        objectArray[22] = "*4|Q+\u00145.2;\u0423yu%!\u0004$@6.vU";
        objectArray[23] = "`\"9$\u0018Z?\"7/}\u00c5[x72\u0004\\ \".9\u0013!";
        objectArray[24] = "\u0001KRH\u0016\u0000\u001eQ\u001c\"\u0388m^\u0011\u001a\u001f\u0018T\\U\u0001\u001f";
        objectArray[25] = "{s\u0016V|e,-\u0018\u0017D{\"2\u0013gtktw\u001d\u0001{v,(sV \"%w\u0001\u0000%bsI";
        objectArray[26] = "58=`xq*\"s\nt\u001cn:s5x,(8=4\u001d!2%2o-g0k3\n";
        objectArray[27] = "Zqw\u0004DHEk9n\u045f%\u0005`*QK\u001cFk}\u0000";
        Object[] objectArray2 = objectArray;
        objectArray[28] = ",s\u0012D[\u0006oxE\u00151CrZ\u0003\u0001PYz\u0001\u0016\u0011\rU.{\u0019FNT\u0015";
    }

    private static Class calcClass_290(long l, long l2) {
        Class<?> clazz = null;
        int n = Vec3Util.calcInt_336(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Vec3Util.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_870(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_871(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_872(long l, long l2) {
        int n = Vec3Util.calcInt_336(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Vec3Util.calcClass_290(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Vec3Util.calcClass_290(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Vec3Util.calcField_870(clazz3, string2, clazz2)) != null) {
                    Vec3Util.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Vec3Util.calcField_871(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Vec3Util.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Vec3Util.calcClass_290(231263872089399L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_870(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_871(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_872(long l, long l2) {
        int n = Vec3Util.calcInt_336(l, l2);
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
                clazz3 = Vec3Util.calcClass_290(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Vec3Util.calcClass_290(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Vec3Util.calcMethod_870(clazz, string, clazz2, n2, classArray2)) != null) {
                        Vec3Util.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Vec3Util.calcClass_290(231263872089399L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Vec3Util.calcMethod_871(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Vec3Util.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Vec3Util.calcClass_290(231263872089399L, 0L);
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

    private static MethodHandle calcMethodHandle_290(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cc' || c == 'I' || c == '\u00a2' || c == 'G') {
                field = Vec3Util.calcField_872(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'I' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Vec3Util.calcMethod_872(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_358(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Vec3Util.calcMethodHandle_290(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_380(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Vec3Util.class, "calcObject_357", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Vec3Util.class, "calcObject_358", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

