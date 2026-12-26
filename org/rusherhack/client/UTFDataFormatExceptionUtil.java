/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.io.DataOutput;
import java.io.UTFDataFormatException;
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
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.CipherUtil6;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class UTFDataFormatExceptionUtil
implements DataOutput {
    private int intValue;
    public static final UTFDataFormatExceptionUtil CONST_4129;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public void writeBoolean(boolean bl) {
        long l = longValue ^ 0x4500EC381E8FL;
        boolean bl2 = bl;
        UTFDataFormatExceptionUtil uTFDataFormatExceptionUtil = this;
        uTFDataFormatExceptionUtil.setInt_35(5 >> 2);
    }

    @Override
    public void write(byte[] object) {
        long l = longValue ^ 0x98A291DD3B1L;
        UTFDataFormatExceptionUtil uTFDataFormatExceptionUtil = object2;
        Object object2 = object;
        object = uTFDataFormatExceptionUtil;
        Object object3 = object2;
        Objects.requireNonNull(object3, "b");
        super.setInt_35(((Object)object3).length);
    }

    public void doVoid_1102() {
        long l = longValue ^ 0x3F844C716666L;
        this.intValue = 3 >> 2;
    }

    @Override
    public void writeByte(int n) {
        long l = longValue ^ 0x29AA2137D3F4L;
        int n2 = n;
        UTFDataFormatExceptionUtil uTFDataFormatExceptionUtil = this;
        uTFDataFormatExceptionUtil.setInt_35(3 >> 1);
    }

    @Override
    public void writeDouble(double d) {
        long l = longValue ^ 0x2EA7EEC4149CL;
        long cfr_ignored_0 = 0x5716C67B852E7FF6L ^ l;
        this.setInt_35(8);
    }

    @Override
    public void writeFloat(float f) {
        long l = longValue ^ 0x4D752F865D91L;
        float f2 = f;
        UTFDataFormatExceptionUtil uTFDataFormatExceptionUtil = this;
        uTFDataFormatExceptionUtil.setInt_35(4);
    }

    @Override
    public void writeShort(int n) {
        long l = longValue ^ 0xFAC7555D56FL;
        int n2 = n;
        UTFDataFormatExceptionUtil uTFDataFormatExceptionUtil = this;
        uTFDataFormatExceptionUtil.setInt_35(2);
    }

    @Override
    public void writeBytes(String object) {
        long l = longValue ^ 0x3B521C46DFFCL;
        UTFDataFormatExceptionUtil uTFDataFormatExceptionUtil = object2;
        Object object2 = object;
        object = uTFDataFormatExceptionUtil;
        Objects.requireNonNull(object2, "s");
        super.setInt_35(((String)object2).length());
    }

    @Override
    public void writeInt(int n) {
        long l = longValue ^ 0x1B3CFBC6FD4EL;
        int n2 = n;
        UTFDataFormatExceptionUtil uTFDataFormatExceptionUtil = this;
        uTFDataFormatExceptionUtil.setInt_35(4);
    }

    public int getInt_95() {
        long l = longValue ^ 0x9C4ECC22075L;
        return this.intValue;
    }

    @Override
    public void writeChars(String object) {
        long l = longValue ^ 0x64605AC03A41L;
        UTFDataFormatExceptionUtil uTFDataFormatExceptionUtil = object2;
        Object object2 = object;
        object = uTFDataFormatExceptionUtil;
        Objects.requireNonNull(object2, "s");
        super.setInt_35(Math.multiplyExact(((String)object2).length(), 2));
    }

    @Override
    public void writeChar(int n) {
        long l = longValue ^ 0x28F7C6D6CD1BL;
        int n2 = n;
        UTFDataFormatExceptionUtil uTFDataFormatExceptionUtil = this;
        uTFDataFormatExceptionUtil.setInt_35(2);
    }

    @Override
    public void writeUTF(String string) {
        int n;
        int n2;
        int n3;
        UTFDataFormatExceptionUtil uTFDataFormatExceptionUtil;
        long l;
        block5: {
            l = longValue ^ 0x3DE057986D88L;
            uTFDataFormatExceptionUtil = this;
            int[] nArray = CipherUtil6.getIntArray_27();
            Objects.requireNonNull(string, "s");
            n3 = 2 & 5;
            int n4 = 3 & 4;
            int[] nArray2 = nArray;
            int n5 = n4;
            while (n5 < string.length()) {
                block8: {
                    block9: {
                        block6: {
                            char c;
                            block7: {
                                n2 = string.charAt(n4);
                                n = 4 ^ 5;
                                if (nArray2 == null) break block5;
                                if (nArray2 == null) break block6;
                                if (n2 < n) break block7;
                                n2 = c;
                                long cfr_ignored_0 = 0x15FEEE4AFFD2966DL ^ l;
                                n = 127;
                                if (nArray2 == null) break block6;
                                if (n2 > n) break block7;
                                ++n3;
                                if (nArray2 != null) break block8;
                                Setting.setBool_49(!Setting.isEnabled_2550());
                            }
                            n2 = c;
                            long cfr_ignored_1 = 0x6BF557EC2A9888E8L ^ l;
                            n = 2047;
                        }
                        if (n2 <= n) break block9;
                        n3 += 3;
                        if (nArray2 != null) break block8;
                    }
                    n3 += 2;
                }
                n5 = ++n4;
            }
            n2 = n3;
            long cfr_ignored_2 = 0x5BE343B97638B5AL ^ l;
            n = 65535;
        }
        if (n2 > n) {
            long cfr_ignored_3 = 0x50A1BC3AF8A9BADEL ^ l;
            long cfr_ignored_4 = 0x5A5FB88FE7665C7DL ^ l;
            throw new UTFDataFormatException("encoded string too long: " + n3 + " bytes");
        }
        uTFDataFormatExceptionUtil.setInt_35(2 + n3);
    }

    @Override
    public void write(int n) {
        long l = longValue ^ 0x2FD89EA1F95FL;
        int n2 = n;
        UTFDataFormatExceptionUtil uTFDataFormatExceptionUtil = this;
        uTFDataFormatExceptionUtil.setInt_35(2 ^ 3);
    }

    private void setInt_35(int n) {
        long l = longValue ^ 0x480AA372E7AEL;
        int n2 = n;
        UTFDataFormatExceptionUtil uTFDataFormatExceptionUtil = this;
        uTFDataFormatExceptionUtil.intValue = Math.addExact(uTFDataFormatExceptionUtil.intValue, n2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    UTFDataFormatExceptionUtil.longValue = VectorUtil.calcUtil3_2(-8414375106530772375L, -4605649532629112658L, MethodHandles.lookup().lookupClass()).calcLong_10(205984621224735L);
                    UTFDataFormatExceptionUtil.listOfObject = new Object[29];
                    UTFDataFormatExceptionUtil.listOfString_2 = new String[29];
                    UTFDataFormatExceptionUtil.doVoid_1103();
                    UTFDataFormatExceptionUtil.map = new HashMap<K, V>(13);
                    var11 = UTFDataFormatExceptionUtil.longValue ^ 52512942968676L;
                    var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var11 >>> 56);
                    for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                        v2 = v2;
                        v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                    }
                    var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var20_3 = new String[2];
                    var18_4 = 0;
                    var17_5 = "\u0092\u00b0\u00e0\u00b3>\u00fe_\u0011=\u00bc\ni\u00b3\u001a_\u00df8k~\u0016K\u008e|\u0005&q\u00d5\u00a1\u0080\u0087\u00c6y\u00bdY\n\u0018\u00db\b\u0084{E\u009e1\u00f8#V\u009c\u00b5\u008e\u00cee\u00b3\u00db\u00e9;5/yD\u0010\u0004\u0080\u00cdX\u00d1\u00d7\u00a62~'6@,";
                    var19_6 = "\u0092\u00b0\u00e0\u00b3>\u00fe_\u0011=\u00bc\ni\u00b3\u001a_\u00df8k~\u0016K\u008e|\u0005&q\u00d5\u00a1\u0080\u0087\u00c6y\u00bdY\n\u0018\u00db\b\u0084{E\u009e1\u00f8#V\u009c\u00b5\u008e\u00cee\u00b3\u00db\u00e9;5/yD\u0010\u0004\u0080\u00cdX\u00d1\u00d7\u00a62~'6@,".length();
                    var16_7 = 16;
                    var15_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        continue;
                        break;
                    }
lbl25:
                    // 1 sources

                    while (true) {
                        var20_3[var18_4++] = UTFDataFormatExceptionUtil.calcString_1147(var21_9).intern();
                        if ((var15_8 += var16_7) < var19_6) {
                            var16_7 = var17_5.charAt(var15_8);
                            ** continue;
                        }
                        break block12;
                        break;
                    }
                    v3 = ++var15_8;
                    var21_9 = var13_1.doFinal(var17_5.substring(v3, v3 + var16_7).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                UTFDataFormatExceptionUtil.listOfString = var20_3;
                UTFDataFormatExceptionUtil.listOfString_1 = new String[2];
                UTFDataFormatExceptionUtil.map_1 = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v4 = SecretKeyFactory.getInstance("DES");
                v5 = new byte[8];
                v6 = v5;
                v5[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v6 = v6;
                    v6[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v4.generateSecret(new DESKeySpec(v6)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "\u00ed\u0090^\u00b1\n\u000bk\u00df\u007f\u00ba\u00e9\u000eG\u00e0\u00c66\u00aa\u008f>\u008bu\u0082-(";
                var5_15 = "\u00ed\u0090^\u00b1\n\u000bk\u00df\u007f\u00ba\u00e9\u000eG\u00e0\u00c66\u00aa\u008f>\u008bu\u0082-(".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v7 = var6_12;
                    v8 = var3_13++;
                    v9 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v10 = -1;
                    break block13;
                    break;
                }
lbl61:
                // 1 sources

                while (true) {
                    v7[v8] = v11;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00b7m\u00b6\u00d1\u00c0\u00f3\u00d2a}\u009d\u0004:\u000f\u00fe\u00f9\"";
                    var5_15 = "\u00b7m\u00b6\u00d1\u00c0\u00f3\u00d2a}\u009d\u0004:\u000f\u00fe\u00f9\"".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v7 = var6_12;
                        v8 = var3_13++;
                        v9 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v10 = 0;
                        break block13;
                        break;
                    }
                    break;
                }
lbl74:
                // 1 sources

                while (true) {
                    v7[v8] = v11;
                    if (var2_16 < var5_15) ** continue;
                    break block14;
                    break;
                }
            }
            var8_18 = v9;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v11 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v10) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl87:
                // 1 sources

                ** continue;
            }
        }
        UTFDataFormatExceptionUtil.listOfLong = var6_12;
        UTFDataFormatExceptionUtil.listOfInteger = new Integer[5];
        UTFDataFormatExceptionUtil.CONST_4129 = new UTFDataFormatExceptionUtil();
        UTFDataFormatExceptionUtil.listOfString_2[1] = "java/lang/Integer";
        UTFDataFormatExceptionUtil.listOfString_2[2] = "java/lang/Void";
        UTFDataFormatExceptionUtil.listOfString_2[5] = "java/lang/Character";
        UTFDataFormatExceptionUtil.listOfString_2[7] = "java/lang/Boolean";
    }

    @Override
    public void writeLong(long l) {
        long l2 = longValue ^ 0x7B37499783DDL;
        long cfr_ignored_0 = 0x60D6710CB6B7928CL ^ l2;
        this.setInt_35(8);
    }

    @Override
    public void write(byte[] byArray, int n, int n2) {
        long l = longValue ^ 0x2834F6E1527DL;
        int n3 = n2;
        UTFDataFormatExceptionUtil uTFDataFormatExceptionUtil = this;
        Objects.requireNonNull(byArray, "b");
        Objects.checkFromIndexSize(n, n3, byArray.length);
        uTFDataFormatExceptionUtil.setInt_35(n3);
    }

    private static IdentifierException calcclass_151_526(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1147(byte[] byArray) {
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

    private static String calcString_1148(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5BAC;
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
            UTFDataFormatExceptionUtil.listOfString_1[n2] = UTFDataFormatExceptionUtil.calcString_1147(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1393(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = UTFDataFormatExceptionUtil.calcString_1148(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1590(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1376(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x732;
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
            UTFDataFormatExceptionUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1377(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = UTFDataFormatExceptionUtil.calcInt_1376(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1591(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1378(long l, long l2) {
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
            case 1 -> 38;
            case 2 -> 51;
            case 3 -> 61;
            case 4 -> 27;
            case 5 -> 60;
            case 6 -> 4;
            case 7 -> 63;
            case 8 -> 31;
            case 9 -> 58;
            case 10 -> 46;
            case 11 -> 21;
            case 12 -> 29;
            case 13 -> 55;
            case 14 -> 48;
            case 15 -> 56;
            case 16 -> 6;
            case 17 -> 39;
            case 18 -> 16;
            case 19 -> 34;
            case 20 -> 3;
            case 21 -> 30;
            case 22 -> 19;
            case 23 -> 18;
            case 24 -> 47;
            case 25 -> 15;
            case 26 -> 8;
            case 27 -> 36;
            case 28 -> 7;
            case 29 -> 37;
            case 30 -> 49;
            case 31 -> 50;
            case 32 -> 40;
            case 33 -> 24;
            case 34 -> 1;
            case 35 -> 32;
            case 36 -> 13;
            case 37 -> 11;
            case 38 -> 52;
            case 39 -> 62;
            case 40 -> 9;
            case 41 -> 12;
            case 42 -> 57;
            case 43 -> 26;
            case 44 -> 41;
            case 45 -> 44;
            case 46 -> 33;
            case 47 -> 28;
            case 48 -> 45;
            case 49 -> 20;
            case 50 -> 0;
            case 51 -> 35;
            case 52 -> 43;
            case 53 -> 25;
            case 54 -> 5;
            case 55 -> 23;
            case 56 -> 53;
            case 57 -> 22;
            case 58 -> 54;
            case 59 -> 42;
            case 60 -> 59;
            case 61 -> 2;
            case 62 -> 10;
            default -> 17;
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
        UTFDataFormatExceptionUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1103() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "O\u001e\u0000\u001eM0S\u0004\u0002BW$C\u0007ISS,E\u0002\u0013\u001e\u0123";
        objectArray[1] = Integer.TYPE;
        UTFDataFormatExceptionUtil.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = Void.TYPE;
        UTFDataFormatExceptionUtil.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "DOL\u001cJYO@]S)TZF";
        objectArray[4] = "A}\u0012g8\u0004Jr\u0003(E\u001cYu\na";
        objectArray[5] = Character.TYPE;
        UTFDataFormatExceptionUtil.listOfString_2[5] = "java/lang/Character";
        objectArray[6] = "~Ce|K\bbYg Q\u001crZ,1V\u000ft\u001fq7M\tx_e|j\u0018eEk<^";
        objectArray[7] = Boolean.TYPE;
        UTFDataFormatExceptionUtil.listOfString_2[7] = "java/lang/Boolean";
        objectArray[8] = "B&cPRd\\.y\u001f3sB\"vE\u000f";
        objectArray[9] = "\u001fM\nm\r\u0002\u0014B\u001b\"l\f\u001fI\u001fx";
        objectArray[10] = "E MT\r6Y:O\b\u0017\"I9\u0004\u0019\u0013*O<^T\u0264";
        objectArray[11] = "/\f";
        objectArray[12] = "\nmHIbF\nm_\u0015nI\u0010&_\u000bn\\\u0017W\rR>";
        objectArray[13] = "\u001bo([fG\u0007u*\u0007|S\u0017va\u0016x[\u0011s;[uB\u001d3:\u001c:E\u001ds+\u001ac\u001c#t!\u0011{E7r!\u0001q\\\u0000U.\u001bp^\u0011o\r\u0014gW";
        objectArray[14] = "DgB4\u000f\u0017X}@h\u0015\u0003H~\u000by\u0011\u000bN{Q4\u001c\u0012B;PsS\u0015B{Au\nLHzKn\u0018\u001a_;fu\u0013\u0016NmQ[\u001e\u0016BzK";
        objectArray[15] = "\u0014AT[KX\u0014S]DtPNW\u0017w\b;R[\r\u0000\u0019D\\\u000e\u0002>OAI\u0006\u0003N\u0004\n\\Xm";
        objectArray[16] = "\u0010[w\u0001f>\u0017D;?\u04c4\u0003\u000eQ&\u0001y|\u0000\u0004)";
        objectArray[17] = "\u0018\u0018\u0012;&@\u001b\u0006_$\u0017\u03fd$@O{g\u0019NGL(s&";
        objectArray[18] = "k\u0014\\~[\u0004{EVb#A\u0002BL>FRaB^7Ym8\u0007\nb\u001c\u000e8\u0015\u0003}#";
        objectArray[19] = "\u0003\fT\u0003|O\t\u0007\u0002B\u001dAD\u0001\u0015\u001be@H(\u0019\u0013vX9\u0019\f\u001a#IF\u0017Y\u0015\u001dX\\\u0005W\u0017bV\t\ni\u0006xD\u0007\b\u0016\b-K9";
        objectArray[20] = "Ei$,\b\u0018\u001ae/<f\u0012\u0016,+\"\u001c\u0005=20\u0005\u001b\f\u001fUh!\u0006\u0016\u00009n-\fT{o)z\u0003W\u0018o;s\u001chE76=\u001d\u0004C;<\u007ff";
        objectArray[21] = "\n>SLgE\n,ZSXB]'\u0005U8&L$\n\u00175YBq\u0005)";
        objectArray[22] = ",'1\b\b\u0001/9|\u00179\u0183\u0010\u007flHIXzxo\u001b]g)?i\u0012P\u000e|/5\b9";
        objectArray[23] = ":W\u000eAHYe[\u0005Q&Bd\u0006\u0017MhSc\u000e=HJDt0\u001d\\K)x\u000e\u001c\u0010KVv[\u0013.ZLdU\u0011QT\u0019kk\u0000KF\u0017i\u0014\u000e\u001eI)x\u000e\u001c\u0010KVv[\u0013.";
        objectArray[24] = "`\u001be<I`e\u0019&9 \u021a_J'1@yc\u0019a\"_\u001b";
        objectArray[25] = "\u0018\u0019ZGg}\u001f\u0006\u0016y|@J\u0012\u001a@*$\u0018N\u0007\u0007\u0015p\u001e\u0007RFq\"B\u001a\u0015y";
        objectArray[26] = "L`T`t}Fk\u0002!\u0015\u007f\u001ae$i|}\n\t\u0015|u(\u001bv\u001b)z\u0016\nl\t'xi\u00049\u0006\u0019is\u00167\u0004fg&\u0019\t";
        objectArray[27] = "\nvG05y\ri\u000b\u000e\u050dD\u0014|\u00160*;\u001a)\u0019\u000e~9\r}\u001fg+)Qgv";
        Object[] objectArray2 = objectArray;
        objectArray[28] = "n\u001c.{\u0011K$\u0016/d,\f_C3?I\u001f<C!6V e\u0006uc\u0013Ce\u0014||,";
    }

    private static Class calcClass_988(long l, long l2) {
        Class<?> clazz = null;
        int n = UTFDataFormatExceptionUtil.calcInt_1378(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            UTFDataFormatExceptionUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2964(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2965(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2966(long l, long l2) {
        int n = UTFDataFormatExceptionUtil.calcInt_1378(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = UTFDataFormatExceptionUtil.calcClass_988(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = UTFDataFormatExceptionUtil.calcClass_988(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = UTFDataFormatExceptionUtil.calcField_2964(clazz3, string2, clazz2)) != null) {
                    UTFDataFormatExceptionUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = UTFDataFormatExceptionUtil.calcField_2965(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        UTFDataFormatExceptionUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = UTFDataFormatExceptionUtil.calcClass_988(664362214201984L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2964(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2965(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2966(long l, long l2) {
        int n = UTFDataFormatExceptionUtil.calcInt_1378(l, l2);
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
                clazz3 = UTFDataFormatExceptionUtil.calcClass_988(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = UTFDataFormatExceptionUtil.calcClass_988(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = UTFDataFormatExceptionUtil.calcMethod_2964(clazz, string, clazz2, n2, classArray2)) != null) {
                        UTFDataFormatExceptionUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = UTFDataFormatExceptionUtil.calcClass_988(664362214201984L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = UTFDataFormatExceptionUtil.calcMethod_2965(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        UTFDataFormatExceptionUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = UTFDataFormatExceptionUtil.calcClass_988(664362214201984L, 0L);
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

    private static MethodHandle calcMethodHandle_988(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'W' || c == 'R' || c == 'D' || c == '\u00da') {
                field = UTFDataFormatExceptionUtil.calcField_2966(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'W' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'R' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'D' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = UTFDataFormatExceptionUtil.calcMethod_2966(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ed' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1394(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = UTFDataFormatExceptionUtil.calcMethodHandle_988(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1592(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(UTFDataFormatExceptionUtil.class, "calcObject_1393", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(UTFDataFormatExceptionUtil.class, "calcInt_1377", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(UTFDataFormatExceptionUtil.class, "calcObject_1394", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

