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

public final class CriticalsMode
extends Enum<CriticalsMode> {
    private static final /* synthetic */ CriticalsMode[] CONST_3216;
    public static final /* enum */ CriticalsMode PACKET;
    public static final /* enum */ CriticalsMode MOTION;
    public static final /* enum */ CriticalsMode JUMP;
    public static final /* enum */ CriticalsMode DELAY;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private CriticalsMode() {
        int n2 = n;
        CriticalsMode criticalsMode = this;
    }

    private static /* synthetic */ CriticalsMode[] getCriticalsModeArray() {
        long l = longValue ^ 0x13EEF62209BAL;
        CriticalsMode[] criticalsModeArray = new CriticalsMode[4];
        criticalsModeArray[5 >> 3] = PACKET;
        criticalsModeArray[2 ^ 3] = JUMP;
        criticalsModeArray[2] = MOTION;
        criticalsModeArray[3] = DELAY;
        return criticalsModeArray;
    }

    public static CriticalsMode valueOf(String string) {
        long l = longValue ^ 0x287507089150L;
        return Enum.valueOf(CriticalsMode.class, string);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                CriticalsMode.longValue = VectorUtil.calcUtil3_2(3609141748881422006L, 706756437615625103L, MethodHandles.lookup().lookupClass()).calcLong_10(207658843192522L);
                var9 = CriticalsMode.longValue ^ 76953067747122L;
                CriticalsMode.listOfObject = new Object[18];
                CriticalsMode.listOfString = new String[18];
                CriticalsMode.doVoid_877();
                var1_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var2_2 = 1; var2_2 < 8; ++var2_2) {
                    v2 = v2;
                    v2[var2_2] = (byte)(var9 << var2_2 * 8 >>> 56);
                }
                var1_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var0_3 = new String[4];
                var6_4 = 0;
                var5_5 = "U\u0007\u007f\u00c8!\u00de\u00f3\u0086\b\u0091\u0087|\u0011\u00f9\u0016\u0014z";
                var7_6 = "U\u0007\u007f\u00c8!\u00de\u00f3\u0086\b\u0091\u0087|\u0011\u00f9\u0016\u0014z".length();
                var4_7 = 8;
                var3_8 = -1;
lbl22:
                // 2 sources

                while (true) {
                    v3 = ++var3_8;
                    v4 = var5_5.substring(v3, v3 + var4_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl27:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = CriticalsMode.calcString_863(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u008c\u00f0\u00a8C^\u00c8\u00cf\u009a\b}9\u00fc\u00e77\u00a9\u0010\u00c5";
                    var7_6 = "\u008c\u00f0\u00a8C^\u00c8\u00cf\u009a\b}9\u00fc\u00e77\u00a9\u0010\u00c5".length();
                    var4_7 = 8;
                    var3_8 = -1;
lbl36:
                    // 2 sources

                    while (true) {
                        v6 = ++var3_8;
                        v4 = var5_5.substring(v6, v6 + var4_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl41:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = CriticalsMode.calcString_863(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var1_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        CriticalsMode.PACKET = new CriticalsMode();
        CriticalsMode.JUMP = new CriticalsMode();
        CriticalsMode.MOTION = new CriticalsMode();
        CriticalsMode.DELAY = new CriticalsMode();
        CriticalsMode.CONST_3216 = CriticalsMode.getCriticalsModeArray();
    }

    public static CriticalsMode[] values() {
        long l = longValue ^ 0x289B64245DEFL;
        return (CriticalsMode[])CONST_3216.clone();
    }

    private static String calcString_863(byte[] byArray) {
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

    private static int calcInt_1078(long l, long l2) {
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
            case 0 -> 6;
            case 1 -> 32;
            case 2 -> 51;
            case 3 -> 53;
            case 4 -> 30;
            case 5 -> 21;
            case 6 -> 29;
            case 7 -> 18;
            case 8 -> 26;
            case 9 -> 7;
            case 10 -> 15;
            case 11 -> 46;
            case 12 -> 56;
            case 13 -> 5;
            case 14 -> 25;
            case 15 -> 61;
            case 16 -> 4;
            case 17 -> 23;
            case 18 -> 0;
            case 19 -> 2;
            case 20 -> 54;
            case 21 -> 22;
            case 22 -> 27;
            case 23 -> 43;
            case 24 -> 37;
            case 25 -> 9;
            case 26 -> 38;
            case 27 -> 17;
            case 28 -> 34;
            case 29 -> 41;
            case 30 -> 12;
            case 31 -> 36;
            case 32 -> 63;
            case 33 -> 59;
            case 34 -> 3;
            case 35 -> 1;
            case 36 -> 44;
            case 37 -> 33;
            case 38 -> 31;
            case 39 -> 42;
            case 40 -> 19;
            case 41 -> 14;
            case 42 -> 48;
            case 43 -> 11;
            case 44 -> 58;
            case 45 -> 10;
            case 46 -> 8;
            case 47 -> 55;
            case 48 -> 49;
            case 49 -> 50;
            case 50 -> 62;
            case 51 -> 57;
            case 52 -> 52;
            case 53 -> 40;
            case 54 -> 60;
            case 55 -> 24;
            case 56 -> 35;
            case 57 -> 13;
            case 58 -> 16;
            case 59 -> 20;
            case 60 -> 39;
            case 61 -> 28;
            case 62 -> 45;
            default -> 47;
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
        CriticalsMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_877() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "u~~\u000bgCid|W}Wyg7Fy_\u007fbm\u000b|[j`7\u0419";
        objectArray[1] = "b}d\u00014\u0017iruN_\u0015}q";
        objectArray[2] = "\u001f[yT\u0002p\u0014Th\u001bop\u0014I|";
        objectArray[3] = "+\u00169\u0003T\u0007 \u0019(L)\u001f3\u001e!\u0005";
        objectArray[4] = "v\u0019\u0015\bRC_ \t\u0012P\u001fE4\u0019\u0011\u001b\u000eA<\u001f\u0014ACD8\n\u0016\u001b\u0451\u0016";
        objectArray[5] = "s\u0002 i0zo\u0018\"5*n\u007f\u001bi$-}y^&)+b}\u0004.(,!]\u001e.*#{u\u001f)";
        objectArray[6] = "JQ?d\u001ajch#~\u00186y|3}S'}t5x\tjxp zS\u0478*";
        objectArray[7] = "yE\u001dn\rNe_\u001f2\u0017Zu\\T#\u0010Is\u0019\u000f4\u0016We\u0019)4\rRxP/4\u0016We";
        objectArray[8] = "5j\u0014\u0001X;>e\u0005N955n\u0001\u0014";
        objectArray[9] = "\u000e\u0011\u0001\u001eV~\u0007\u0016L`\u0260O[JI\u0007P0\tP\r\u0005";
        objectArray[10] = "&w<8\u001a\\/pqF\u03cbms,t!\u001c\u0012!60#w";
        objectArray[11] = "VB\u001e\n4\u0007_ESt\u001cqc;+2Y_\u0007\b\u0012\u0019hV\u0000E";
        objectArray[12] = "z\u000e\txa.y\u0019M?\u0013gAML1*{?\u0007\u00000#K{K@8#51\u0007A1\u0013";
        objectArray[13] = "[?yIF&\u001d~8Gw6f>x\tN*\u0018t4\bG\u001a\\8t\u0000Gd\u0016tu\tw";
        objectArray[14] = "_\u001efx*nV\u0019+\u0006\u000b\u0012roE\u0006.gDXy7'`\t";
        objectArray[15] = "\u0019\u0005!L}\"\u0012F22mt\rC3u}\u001dS\u0007\"]br\f[`H\u0013'U\u000eg\u0002mm\u0019\u000fn2c&\u0016@0\rhe\u0005>";
        objectArray[16] = "\u0012yCUue\u001b~\u000e+@\u001d0\u0002|w\u0018=C3OF)4D~";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "fL\u0004pHGoKI\u000eg+J,vg\u001d\u0004q\u0019Gn\u001aI";
    }

    private static Class calcClass_780(long l, long l2) {
        Class<?> clazz = null;
        int n = CriticalsMode.calcInt_1078(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CriticalsMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2340(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2341(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2342(long l, long l2) {
        int n = CriticalsMode.calcInt_1078(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CriticalsMode.calcClass_780(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CriticalsMode.calcClass_780(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CriticalsMode.calcField_2340(clazz3, string2, clazz2)) != null) {
                    CriticalsMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CriticalsMode.calcField_2341(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CriticalsMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CriticalsMode.calcClass_780(593609845852660L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2340(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2341(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2342(long l, long l2) {
        int n = CriticalsMode.calcInt_1078(l, l2);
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
                clazz3 = CriticalsMode.calcClass_780(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CriticalsMode.calcClass_780(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CriticalsMode.calcMethod_2340(clazz, string, clazz2, n2, classArray2)) != null) {
                        CriticalsMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CriticalsMode.calcClass_780(593609845852660L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CriticalsMode.calcMethod_2341(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CriticalsMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CriticalsMode.calcClass_780(593609845852660L, 0L);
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

    private static MethodHandle calcMethodHandle_780(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e6' || c == 'a' || c == '\u00dd' || c == '\u00aa') {
                field = CriticalsMode.calcField_2342(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'a' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00dd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CriticalsMode.calcMethod_2342(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'N' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1084(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CriticalsMode.calcMethodHandle_780(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1234(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CriticalsMode.class, "calcObject_1084", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

