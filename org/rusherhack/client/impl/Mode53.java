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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class Mode53
extends Enum<Mode53> {
    private static final /* synthetic */ Mode53[] CONST_3843;
    public static final /* enum */ Mode53 CRYSTAL_DISTANCE;
    public static final /* enum */ Mode53 DAMAGE;
    public static final /* enum */ Mode53 HEALTH;
    public static final /* enum */ Mode53 DAMAGE_RATIO;
    public static final /* enum */ Mode53 ANGLE;
    public static final /* enum */ Mode53 DISTANCE;
    private static final long longValue;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    Mode53.longValue = VectorUtil.calcUtil3_2(-1960308704332662978L, 1905245726271629117L, MethodHandles.lookup().lookupClass()).calcLong_10(32179995467972L);
                    var14 = Mode53.longValue ^ 3978475861295L;
                    Mode53.listOfObject = new Object[20];
                    Mode53.listOfString = new String[20];
                    Mode53.doVoid_1032();
                    var6_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var14 >>> 56);
                    for (var7_2 = 1; var7_2 < 8; ++var7_2) {
                        v2 = v2;
                        v2[var7_2] = (byte)(var14 << var7_2 * 8 >>> 56);
                    }
                    var6_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var5_3 = new String[6];
                    var11_4 = 0;
                    var10_5 = "m_\u00d3p\u0082\u00c3\u0015)W\u0010\u00c6\u0081\u00c5y^\u00f2\u00ca\u001c\u008d\u00b1\u00a0&\u0001\u00f1\u0010j%\u0081\u00b6#3!\u00cd\u00c3(u\u00b1\u00a3\u0094\\\u009a\u001083N3\u00d9\u00db\u0005\u00020\u00e3o\u00036\u00a2d}\b\u009b\u001f'\u0006\u0015|<\u00b3";
                    var12_6 = "m_\u00d3p\u0082\u00c3\u0015)W\u0010\u00c6\u0081\u00c5y^\u00f2\u00ca\u001c\u008d\u00b1\u00a0&\u0001\u00f1\u0010j%\u0081\u00b6#3!\u00cd\u00c3(u\u00b1\u00a3\u0094\\\u009a\u001083N3\u00d9\u00db\u0005\u00020\u00e3o\u00036\u00a2d}\b\u009b\u001f'\u0006\u0015|<\u00b3".length();
                    var9_7 = 24;
                    var8_8 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v3 = ++var8_8;
                        v4 = var10_5.substring(v3, v3 + var9_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl27:
                    // 1 sources

                    while (true) {
                        var5_3[var11_4++] = Mode53.calcString_1041(var13_9).intern();
                        if ((var8_8 += var9_7) < var12_6) {
                            var9_7 = var10_5.charAt(var8_8);
                            ** continue;
                        }
                        var10_5 = "C\u00ec@\u0004\u00b4\u0098\u00ef\u0010\bE\u0083\u00f364*\u00f26";
                        var12_6 = "C\u00ec@\u0004\u00b4\u0098\u00ef\u0010\bE\u0083\u00f364*\u00f26".length();
                        var9_7 = 8;
                        var8_8 = -1;
lbl36:
                        // 2 sources

                        while (true) {
                            v6 = ++var8_8;
                            v4 = var10_5.substring(v6, v6 + var9_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl41:
                    // 1 sources

                    while (true) {
                        var5_3[var11_4++] = Mode53.calcString_1041(var13_9).intern();
                        if ((var8_8 += var9_7) < var12_6) {
                            var9_7 = var10_5.charAt(var8_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_9 = var6_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var14 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var14 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl65:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = -8265881184925464445L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        Mode53.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        Mode53.ANGLE = new Mode53();
        Mode53.DAMAGE = new Mode53();
        Mode53.DAMAGE_RATIO = new Mode53();
        Mode53.CRYSTAL_DISTANCE = new Mode53();
        Mode53.DISTANCE = new Mode53();
        Mode53.HEALTH = new Mode53();
        Mode53.CONST_3843 = Mode53.getMode53Array();
    }

    public static Mode53[] values() {
        long l = longValue ^ 0x2012E0152749L;
        return (Mode53[])CONST_3843.clone();
    }

    private static /* synthetic */ Mode53[] getMode53Array() {
        long l = longValue ^ 0x16E17D3107FCL;
        Mode53[] mode53Array = new Mode53[(int)longValue_1];
        mode53Array[3 >> 2] = ANGLE;
        mode53Array[2 ^ 3] = DAMAGE;
        mode53Array[2] = DAMAGE_RATIO;
        mode53Array[3] = CRYSTAL_DISTANCE;
        mode53Array[4] = DISTANCE;
        mode53Array[5] = HEALTH;
        return mode53Array;
    }

    public static Mode53 valueOf(String string) {
        long l = longValue ^ 0x1AF0895FB29FL;
        return Enum.valueOf(Mode53.class, string);
    }

    private Mode53() {
        int n2 = n;
        Mode53 mode53 = this;
    }

    private static String calcString_1041(byte[] byArray) {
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

    private static int calcInt_1288(long l, long l2) {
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
            case 0 -> 48;
            case 1 -> 54;
            case 2 -> 5;
            case 3 -> 50;
            case 4 -> 59;
            case 5 -> 3;
            case 6 -> 12;
            case 7 -> 37;
            case 8 -> 47;
            case 9 -> 22;
            case 10 -> 39;
            case 11 -> 18;
            case 12 -> 34;
            case 13 -> 30;
            case 14 -> 51;
            case 15 -> 26;
            case 16 -> 21;
            case 17 -> 60;
            case 18 -> 53;
            case 19 -> 7;
            case 20 -> 27;
            case 21 -> 63;
            case 22 -> 36;
            case 23 -> 10;
            case 24 -> 16;
            case 25 -> 23;
            case 26 -> 57;
            case 27 -> 1;
            case 28 -> 31;
            case 29 -> 6;
            case 30 -> 38;
            case 31 -> 29;
            case 32 -> 46;
            case 33 -> 41;
            case 34 -> 42;
            case 35 -> 17;
            case 36 -> 58;
            case 37 -> 0;
            case 38 -> 52;
            case 39 -> 9;
            case 40 -> 43;
            case 41 -> 45;
            case 42 -> 14;
            case 43 -> 49;
            case 44 -> 40;
            case 45 -> 4;
            case 46 -> 33;
            case 47 -> 44;
            case 48 -> 56;
            case 49 -> 15;
            case 50 -> 28;
            case 51 -> 8;
            case 52 -> 11;
            case 53 -> 61;
            case 54 -> 62;
            case 55 -> 19;
            case 56 -> 2;
            case 57 -> 20;
            case 58 -> 35;
            case 59 -> 13;
            case 60 -> 32;
            case 61 -> 55;
            case 62 -> 25;
            default -> 24;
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
        Mode53.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1032() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "7v f\u0013^+l\":\tJ;oi+\rB=j3f\bF(hi\u0554";
        objectArray[1] = ":R}=*\u0017\u0013ka'(K\t\u007fq$cZ\rww!9\u0017\bsb#c\u0525Z";
        objectArray[2] = "i/9-z\u0016u5;q`\u0002e6p`g\u0011cs=le\u000eg3:-i\u0011a(3ff\u0017(\u000e*qa\ra\u001e?s|\u0016t8";
        objectArray[3] = "YVal:vRYp#GnA^yj";
        objectArray[4] = "bs'\\sQ~i%\u0000iEnjn\u0011mMho4\\`Td/2\u0017o@hsn6sEzL/\u0016d";
        objectArray[5] = "b\u001c38NVi\u0013\"w%T}\u0010";
        objectArray[6] = "n5s\u0015MXe:bZ Xe'v";
        objectArray[7] = "l-\u0018$\u0014xE\u0014\u0004>\u0016$_\u0000\u0014=]5[\b\u00128\u0007x^\f\u0007:]\u054a\f";
        objectArray[8] = "]\u0000fQ>LV\u000fw\u001e_B]\u0004sD";
        objectArray[9] = "\t\u000b{'l+\u0006\f\u007f\u001bB\u001a%!RV\u000e:\u0003\u000e!yv5\u0004\n";
        objectArray[10] = "J\u0011NDt\u0017E\u0016Jx\u0573o\u001e\u0012F@r\tXBR\n";
        objectArray[11] = "hs,?H^gt(\u0003fgZL\u0003Eak\u0001y)e\u0016Dyv.a";
        objectArray[12] = "TTu\u0011K&S\u0003j\u000eqtm\u0003)UN\"S\u0004\u007f\u0013HXW\u0004+U\u000bfPRmSq";
        objectArray[13] = "W-1R8V\\=jRBO\u00055,R\u0005_lm(\u0006rP\n7m\u0002~1Vln\u00008\u000fQ:(\u0006B\n\u00101<E%\u0001\u0000j<?";
        objectArray[14] = "[JbD\u001e<TMfx7\u001ecrX18\u0013~h_$5\u0002yd\u0004\u0011\u001f\"\u000eK|\u001e\u0018&";
        objectArray[15] = "xVke3BwQoY\u0018|^q@Y8Yw\to!7^s";
        objectArray[16] = "\u0012\u001acTh@\u0011\u001b1N\u0010\u001d)\u00190\u000e/K\u0017\u001efH)1\u0013\u001e2\u000ej\u000f\u0014Ht\b\u0010";
        objectArray[17] = "\u001f&\u0016W\u0001w\u0010!\u0012k#B?\u0001,+cf\u0015#L\t\u001bi\u0012'";
        objectArray[18] = "0\u0005upqv?\u0002qL\u04b9\u000ed\u0006}twh\"Vi>\u0013";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "tE_\t)\u0002{B[5\u00073Xovx\u001c TzxrK\u0013~@\u0005W3\u001cyD";
    }

    private static Class calcClass_924(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode53.calcInt_1288(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode53.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2772(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2773(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2774(long l, long l2) {
        int n = Mode53.calcInt_1288(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode53.calcClass_924(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode53.calcClass_924(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode53.calcField_2772(clazz3, string2, clazz2)) != null) {
                    Mode53.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode53.calcField_2773(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode53.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode53.calcClass_924(584466824881627L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2772(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2773(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2774(long l, long l2) {
        int n = Mode53.calcInt_1288(l, l2);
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
                clazz3 = Mode53.calcClass_924(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode53.calcClass_924(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode53.calcMethod_2772(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode53.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode53.calcClass_924(584466824881627L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode53.calcMethod_2773(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode53.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode53.calcClass_924(584466824881627L, 0L);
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

    private static MethodHandle calcMethodHandle_924(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d4' || c == 'U' || c == '\u00df' || c == 'n') {
                field = Mode53.calcField_2774(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'U' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00df' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode53.calcMethod_2774(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00db' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1290(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode53.calcMethodHandle_924(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1474(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode53.class, "calcObject_1290", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

