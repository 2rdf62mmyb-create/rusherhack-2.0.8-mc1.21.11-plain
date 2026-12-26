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
import java.lang.runtime.ObjectMethods;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.resources.ResourceKey;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.serialize.TextSerializable;
import org.rusherhack.local.LocalAccess;

public final class Vec3ResourceKeyData
extends Record
implements TextSerializable {
    private final Vec3 Vec3;
    private final ResourceKey<Level> ResourceKey;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Vec3ResourceKeyData.class, "B;\u0477", "ResourceKey", "Vec3"}, this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Vec3ResourceKeyData.class, "B;\u0477", "ResourceKey", "Vec3"}, this);
    }

    private Vec3ResourceKeyData(ResourceKey<Level> class_53212, Vec3 object) {
        Vec3ResourceKeyData vec3ResourceKeyData = vec3ResourceKeyData2;
        Vec3ResourceKeyData vec3ResourceKeyData2 = object;
        Object object2 = object = vec3ResourceKeyData;
        object2.ResourceKey = class_53212;
        object2.Vec3 = vec3ResourceKeyData2;
    }

    public ResourceKey<Level> getclass_5321() {
        long l = longValue ^ 0x263567A1B3D1L;
        return this.ResourceKey;
    }

    /*
     * Unable to fully structure code
     */
    public String getString() {
        var1_1 = Vec3ResourceKeyData.longValue ^ 82985529202388L;
        var3_2 = Search.getString();
        var4_3 = this;
        v0 = var4_3.ResourceKey.equals((Object)Level.END);
        if (var3_2 == null) ** GOTO lbl13
        if (v0) {
            3391019132166868270L ^ var1_1;
            this = "end";
        } else {
            v0 = var4_3.ResourceKey.equals((Object)Level.NETHER);
lbl13:
            // 2 sources

            if (v0) {
                7547238386908726009L ^ var1_1;
                this = "nether";
            } else {
                7404871719053432608L ^ var1_1;
                this = "overworld";
            }
        }
        6412955550315183856L ^ var1_1;
        v1 = new Object[4];
        v1[3 & 4] = this;
        v1[3 & 5] = var4_3.Vec3.method_10216();
        v1[2] = var4_3.Vec3.method_10214();
        v1[3] = var4_3.Vec3.method_10215();
        return String.format("%s:%s:%s:%s", v1);
    }

    public boolean calcBool_155(String object) {
        Vec3ResourceKeyData vec3ResourceKeyData = object2;
        Object object2 = object;
        object = vec3ResourceKeyData;
        return (2 & 5) != 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean equals(Object object) {
        long l = longValue ^ 0x1217A841402DL;
        String string = Search.getString();
        Vec3ResourceKeyData vec3ResourceKeyData = object2;
        Object object2 = object;
        Object object3 = object = vec3ResourceKeyData;
        if (string != null) {
            if (object3 == object2) {
                return (3 & 5) != 0;
            }
            object3 = object2;
        }
        boolean bl = object3 instanceof Vec3ResourceKeyData;
        if (string == null) return bl;
        if (!bl) return false;
        object2 = (Vec3ResourceKeyData)object2;
        boolean bl2 = ((Vec3ResourceKeyData)object2).ResourceKey.equals(((Vec3ResourceKeyData)object).ResourceKey);
        if (string == null) return bl2;
        if (!bl2) return false;
        bl2 = ((Vec3ResourceKeyData)object2).Vec3.equals((Object)((Vec3ResourceKeyData)object).Vec3);
        if (string == null) return bl2;
        if (!bl2) return false;
        return (2 ^ 3) != 0;
    }

    public Vec3 getclass_243() {
        long l = longValue ^ 0x16601A164604L;
        return this.Vec3;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                Vec3ResourceKeyData.longValue = VectorUtil.calcUtil3_2(2298719129302175253L, -7677844279922240636L, MethodHandles.lookup().lookupClass()).calcLong_10(262877299691955L);
                Vec3ResourceKeyData.listOfObject = new Object[30];
                Vec3ResourceKeyData.listOfString_2 = new String[30];
                Vec3ResourceKeyData.doVoid_1092();
                Vec3ResourceKeyData.map = new HashMap<K, V>(13);
                var0 = Vec3ResourceKeyData.longValue ^ 74166354697446L;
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
                var6_5 = "\u0081\u00e3\u00f6#\u0085\u00f4h\u008e\u0080\u0082\u000f\u00b5\u00a7\u0005\u00d4Q\u00df@\u0005\u00fbM\u0091?\u00fa\u00f7#\u00a4\u008cvB\u00e6\u0016\u0010\u0091K\u00f6\u00f4\u00a3\u00c7\u0098\u00ff\u00e4fa|\u00bd\u001e\u00ae\u00c9";
                var8_6 = "\u0081\u00e3\u00f6#\u0085\u00f4h\u008e\u0080\u0082\u000f\u00b5\u00a7\u0005\u00d4Q\u00df@\u0005\u00fbM\u0091?\u00fa\u00f7#\u00a4\u008cvB\u00e6\u0016\u0010\u0091K\u00f6\u00f4\u00a3\u00c7\u0098\u00ff\u00e4fa|\u00bd\u001e\u00ae\u00c9".length();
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
                    var9_3[var7_4++] = Vec3ResourceKeyData.calcString_1136(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0093\u00b8w&\u00bd\u0091\u00ba#A\u00d7Z}Y\u0019D\u00ed \u00b2\u00cb\u00dd\u0081f65\u0084-\u008d\u00d8\u00e02\u009fO\u0080O\u0089\u00f2\u00acHluc\u0081\u0091\u00f3\u0082\u00f1n\u008e\u00f8";
                    var8_6 = "\u0093\u00b8w&\u00bd\u0091\u00ba#A\u00d7Z}Y\u0019D\u00ed \u00b2\u00cb\u00dd\u0081f65\u0084-\u008d\u00d8\u00e02\u009fO\u0080O\u0089\u00f2\u00acHluc\u0081\u0091\u00f3\u0082\u00f1n\u008e\u00f8".length();
                    var5_7 = 16;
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
                    var9_3[var7_4++] = Vec3ResourceKeyData.calcString_1136(var10_9).intern();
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
        Vec3ResourceKeyData.listOfString = var9_3;
        Vec3ResourceKeyData.listOfString_1 = new String[4];
        Vec3ResourceKeyData.listOfString_2[3] = "java/lang/Double";
        Vec3ResourceKeyData.listOfString_2[13] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_522(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1136(byte[] byArray) {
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

    private static String calcString_1137(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6C48;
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
            Vec3ResourceKeyData.listOfString_1[n2] = Vec3ResourceKeyData.calcString_1136(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1380(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Vec3ResourceKeyData.calcString_1137(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1576(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1365(long l, long l2) {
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
            case 0 -> 19;
            case 1 -> 41;
            case 2 -> 17;
            case 3 -> 14;
            case 4 -> 20;
            case 5 -> 21;
            case 6 -> 29;
            case 7 -> 12;
            case 8 -> 55;
            case 9 -> 13;
            case 10 -> 54;
            case 11 -> 28;
            case 12 -> 36;
            case 13 -> 44;
            case 14 -> 15;
            case 15 -> 62;
            case 16 -> 43;
            case 17 -> 45;
            case 18 -> 49;
            case 19 -> 22;
            case 20 -> 18;
            case 21 -> 25;
            case 22 -> 34;
            case 23 -> 2;
            case 24 -> 23;
            case 25 -> 40;
            case 26 -> 1;
            case 27 -> 10;
            case 28 -> 3;
            case 29 -> 52;
            case 30 -> 11;
            case 31 -> 50;
            case 32 -> 57;
            case 33 -> 58;
            case 34 -> 0;
            case 35 -> 63;
            case 36 -> 53;
            case 37 -> 32;
            case 38 -> 39;
            case 39 -> 48;
            case 40 -> 35;
            case 41 -> 38;
            case 42 -> 4;
            case 43 -> 24;
            case 44 -> 26;
            case 45 -> 47;
            case 46 -> 27;
            case 47 -> 33;
            case 48 -> 42;
            case 49 -> 31;
            case 50 -> 60;
            case 51 -> 37;
            case 52 -> 16;
            case 53 -> 61;
            case 54 -> 9;
            case 55 -> 5;
            case 56 -> 46;
            case 57 -> 59;
            case 58 -> 7;
            case 59 -> 56;
            case 60 -> 51;
            case 61 -> 8;
            case 62 -> 6;
            default -> 30;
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
        Vec3ResourceKeyData.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1092() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001c\u001ewvXB\u0000\u0004u*BV\u0010\u0007>;F^\u0016\u0002dvCZ\u0003\u0000>\u05da";
        objectArray[1] = ">FaW'Z>Fv\u000b+U$\rv\u0015+@#| Jx\u0002";
        objectArray[2] = "O\u001eB@^\"D\u0011S\u000f4!P\u001dXD";
        objectArray[3] = Double.TYPE;
        Vec3ResourceKeyData.listOfString_2[3] = "java/lang/Double";
        objectArray[4] = "%f~D\u0010\u00189||\u0018\n\f)\u007f7\t\u000e\u0004/zmD\u000b\u0000:x7\u03e2";
        objectArray[5] = "\\7T_iFW8E\u0010\u0014^D?LY";
        objectArray[6] = "**&\u0002'\u000e60$^=\u001a&3oO9\u0012 65\u00024\u000b,v4X<\u00176v.N?\u001e&,2\u0002\u0005\u0017$!$^\u001c\u00155-5";
        objectArray[7] = "Yar\u00195\u0019YaeE9\u0016C*e[9\u0003D[4\u0003k";
        objectArray[8] = "g^S`@\f{DQ<Z\u0018kG\u001a-^\u0010mB@`[\u0014x@\u001a\u033e";
        objectArray[9] = "\u0002}~}g1\u0002}i!k>\u00186i?k+\u001fG;j9o";
        objectArray[10] = "\u001f\u001c'J\u001c3j<,E\r|\u000b2'N\t&\u007f";
        objectArray[11] = "<&5\u0015\u0011l<&\"I\u001dc&m\"W\u001dv!\u001cp\u000eM";
        objectArray[12] = "v \u0012\u001cE`}/\u0003S$nv$\u0007\t";
        objectArray[13] = Boolean.TYPE;
        Vec3ResourceKeyData.listOfString_2[13] = "java/lang/Boolean";
        objectArray[14] = "\rDk~6D\b\u0004d%NF]Pz/\tV4\u000ej\u007fvZ\u0005Uh p8\rDk~6D\b\u0004d%N";
        objectArray[15] = "\u0012\u000f\u0010[GvBAJ\\?7(KP\u0006_(H\u001f\u0018\u0004YO\u0013\bH\u0006X/G@J\u0000?";
        objectArray[16] = "\f=\u0014d\u001b/Or\u000e>z\"I>\u0006`\u0001O\u0000$\u0013j\u00041\n~T;z~\u000ex\u0006~\u0000wB)\u0013\u0004";
        objectArray[17] = "Ef\u0004P=\u0011\u00049E\u001aZ\u0000y<D\b:K\u0019h\f\n<,B\u007f\\\b=L\u00167^\u000eZ";
        objectArray[18] = "\u001cNb7\u001bp_\u0001xmzuMLy0\u0016G\u0019\b#nD\u0010\u001a]$o\u0018!A_{iz";
        objectArray[19] = "\\D*G-K\u001f\u000b0\u001dLN\rF1@ |Y\u0002k\u001eq+ZWl\u001f.\u001a\u0001U3\u0019L";
        objectArray[20] = "N@ \u001b\tvC\u0002\"\\c\u0504s\u0002d\u0001\u0003,\u0013V,\u0003\u0005K";
        objectArray[21] = "v_T\u0012\t;*J\u0014\u0012e')LJ\u00042su\u0018\u001eQeprFD\u0007\\**@O";
        objectArray[22] = "47\u001aP\t\u001a/7M\";knkLH\u001eR43JC";
        objectArray[23] = "`@\u007fD\u0012S{@(6\u0094\"8^.V\rBl\u0016,Pj\u0013=\u001d'L\u0010\u001aqL26";
        objectArray[24] = "_iU\tk\f\u0003|\u0015\t\u0007\u0010\u0000zK\u001fPD\\.\u001fK\u0007G[pE\u001c>\u001d\u0003vN";
        objectArray[25] = "\u0007I=\u0000~t\u001cIjr\u0479\u0005XQw\u0012ge\u001b\u001emH";
        objectArray[26] = "~A\u001aY2N*\t\u0018_U@\"C\u001fP).~A\u001aY2N*\t\u0018_U\u0011\u007f\u0004\u0015\u0003:\u0011}\u0004\u00069nV%Y\u001dY:\u001e'_z";
        objectArray[27] = "Y&\f{\u0007\rB&[\t\u0556|\u00018]i\u0018\u001cUp_o\u007f";
        objectArray[28] = "q_]j>q2\u0010G0_t ]Fm3Ft\u0019\u001c3c\u0011wL\u001b2= ,ND4_";
        Object[] objectArray2 = objectArray;
        objectArray[29] = "\u001ewq=m.\u0005w&O|_M,}5\u007fg\u0007s\"4\u0015o@,:%-%\u001fs;O";
    }

    private static Class calcClass_979(long l, long l2) {
        Class<?> clazz = null;
        int n = Vec3ResourceKeyData.calcInt_1365(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Vec3ResourceKeyData.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2937(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2938(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2939(long l, long l2) {
        int n = Vec3ResourceKeyData.calcInt_1365(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Vec3ResourceKeyData.calcClass_979(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Vec3ResourceKeyData.calcClass_979(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Vec3ResourceKeyData.calcField_2937(clazz3, string2, clazz2)) != null) {
                    Vec3ResourceKeyData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Vec3ResourceKeyData.calcField_2938(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Vec3ResourceKeyData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Vec3ResourceKeyData.calcClass_979(882493430239555L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2937(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2938(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2939(long l, long l2) {
        int n = Vec3ResourceKeyData.calcInt_1365(l, l2);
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
                clazz3 = Vec3ResourceKeyData.calcClass_979(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Vec3ResourceKeyData.calcClass_979(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Vec3ResourceKeyData.calcMethod_2937(clazz, string, clazz2, n2, classArray2)) != null) {
                        Vec3ResourceKeyData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Vec3ResourceKeyData.calcClass_979(882493430239555L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Vec3ResourceKeyData.calcMethod_2938(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Vec3ResourceKeyData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Vec3ResourceKeyData.calcClass_979(882493430239555L, 0L);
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

    private static MethodHandle calcMethodHandle_979(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d8' || c == 'z' || c == '\u00e4' || c == '\u00cd') {
                field = Vec3ResourceKeyData.calcField_2939(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'z' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Vec3ResourceKeyData.calcMethod_2939(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'T' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1381(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Vec3ResourceKeyData.calcMethodHandle_979(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1577(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Vec3ResourceKeyData.class, "calcObject_1380", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Vec3ResourceKeyData.class, "calcObject_1381", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

