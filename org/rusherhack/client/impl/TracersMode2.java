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

public final class TracersMode2
extends Enum<TracersMode2> {
    public static final /* enum */ TracersMode2 BODY;
    private static final /* synthetic */ TracersMode2[] CONST_3316;
    public static final /* enum */ TracersMode2 HEAD;
    public static final /* enum */ TracersMode2 FEET;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-5859030246524548585L, 4781875766078664305L, MethodHandles.lookup().lookupClass()).calcLong_10(31799063076478L);
        long l = longValue ^ 0x31F8B4A58FF5L;
        listOfObject = new Object[17];
        listOfString = new String[17];
        TracersMode2.doVoid_900();
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u0080\u00bf\u0091\u008c\u0085w\u00a4\u00e0\b\u001b\u00e8\u0086:\u009b\u00a7{\u00be\bS\u0017\u001e9\u00a0\u0003\u0003\u00be";
        int n2 = "\u0080\u00bf\u0091\u008c\u0085w\u00a4\u00e0\b\u001b\u00e8\u0086:\u009b\u00a7{\u00be\bS\u0017\u001e9\u00a0\u0003\u0003\u00be".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = TracersMode2.calcString_892(byArray3).intern();
            if ((n4 += n3) >= n2) {
                FEET = new TracersMode2();
                BODY = new TracersMode2();
                HEAD = new TracersMode2();
                CONST_3316 = TracersMode2.getTracersMode2Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ TracersMode2[] getTracersMode2Array() {
        long l = longValue ^ 0x694C62B47D6L;
        TracersMode2[] tracersMode2Array = new TracersMode2[3];
        tracersMode2Array[3 >> 2] = FEET;
        tracersMode2Array[3 >> 1] = BODY;
        tracersMode2Array[2] = HEAD;
        return tracersMode2Array;
    }

    public static TracersMode2[] values() {
        long l = longValue ^ 0x5092B9F9333DL;
        return (TracersMode2[])CONST_3316.clone();
    }

    private TracersMode2() {
        int n2 = n;
        TracersMode2 tracersMode2 = this;
    }

    public static TracersMode2 valueOf(String string) {
        long l = longValue ^ 0x2398C3E5A136L;
        return Enum.valueOf(TracersMode2.class, string);
    }

    private static String calcString_892(byte[] byArray) {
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

    private static int calcInt_1110(long l, long l2) {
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
            case 0 -> 36;
            case 1 -> 49;
            case 2 -> 24;
            case 3 -> 19;
            case 4 -> 6;
            case 5 -> 28;
            case 6 -> 10;
            case 7 -> 21;
            case 8 -> 39;
            case 9 -> 4;
            case 10 -> 3;
            case 11 -> 43;
            case 12 -> 60;
            case 13 -> 2;
            case 14 -> 41;
            case 15 -> 22;
            case 16 -> 56;
            case 17 -> 12;
            case 18 -> 55;
            case 19 -> 17;
            case 20 -> 30;
            case 21 -> 52;
            case 22 -> 47;
            case 23 -> 31;
            case 24 -> 58;
            case 25 -> 54;
            case 26 -> 63;
            case 27 -> 20;
            case 28 -> 15;
            case 29 -> 51;
            case 30 -> 7;
            case 31 -> 33;
            case 32 -> 26;
            case 33 -> 23;
            case 34 -> 40;
            case 35 -> 1;
            case 36 -> 25;
            case 37 -> 46;
            case 38 -> 50;
            case 39 -> 57;
            case 40 -> 48;
            case 41 -> 38;
            case 42 -> 34;
            case 43 -> 44;
            case 44 -> 18;
            case 45 -> 42;
            case 46 -> 29;
            case 47 -> 16;
            case 48 -> 53;
            case 49 -> 35;
            case 50 -> 11;
            case 51 -> 14;
            case 52 -> 37;
            case 53 -> 8;
            case 54 -> 59;
            case 55 -> 62;
            case 56 -> 45;
            case 57 -> 32;
            case 58 -> 0;
            case 59 -> 13;
            case 60 -> 5;
            case 61 -> 61;
            case 62 -> 9;
            default -> 27;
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
        TracersMode2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_900() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "hsv{\u0007\u0010tit'\u001d\u0004dj?6\u0019\fboe{\u001c\bwm?\u0400";
        objectArray[1] = "\rCWH,)$zKR.u>n[Qed:f]T?)?bHVe\u0452m";
        objectArray[2] = "\u001c\u001ee\u001d-\n5'y\u0007/V/3i\u0004dG+;o\u0001>\n.?z\u0003d\u0471|";
        objectArray[3] = "A\u0017{\u000b\fs]\ryW\u0016gM\u000e2F\u0011tKK\u007fJ\u0013kO\u000bx\u000b\u001b~M\u0000lQ\u0017i@\u00162f\u0011kC\u0004rA;~M\u0000lQ\u0017i@";
        objectArray[4] = ":3s\t\u0001Y1<bF|A\";k\u000f";
        objectArray[5] = "W\u0015$dh0K\u000f&8r$[\fm)u7]I %w(Y\t'dj7W\u0004&9i,V\u0000m\tu(U\u0006-.J7W\u0004&9i,V\u0000\u0010#t.";
        objectArray[6] = "\u0012@z+\u0001\t\u0019Okdj\u000b\rL";
        objectArray[7] = "DX\u000b^\u0016dOW\u001a\u0011{dOJ\u000e";
        objectArray[8] = "\u0011b>\u0018w\u001b\u001am/W\u0016\u0015\u0011f+\r";
        objectArray[9] = "(PN\u0007\nP \u000f\u001fd\u03d3j}\u0007\u001d\u0019Z\u0004?\u000b\u001f\t6";
        objectArray[10] = "x.\u000f[J\u001650[J&\u0014-*LVa\u0004Ds\n\u0001LZ5.\nDYj~1\u000f\u0000KQywOK&V$pQWZ\u001b:$@;";
        objectArray[11] = "<E*E\u0007Of\u0007&\u001bx\u0002\u0006B9\u0018CC=E\u007fX\b.<\u0007x\u001d\u0015\u0015;A8Vx";
        objectArray[12] = "\u0001YrNm]\t\u0006#-\u0011*$,\u001bAh\u000e\u000e\\!I7_";
        objectArray[13] = "Kw\u001eCD[C(O 2&k\u001fwLA\bDrMD\u001eY";
        objectArray[14] = "u\u00168&\u0013h}IiEa\u001fTsQ)\u0016;z\u0013k!Ij";
        objectArray[15] = "\u0006=z(i\u007f\u000eb+K\u0445ESj)69+\u0011f+&";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\u0013~\u0015}zSU&D\"\u0002\u0016/~\u0003,9W\u0014yElr:\u0015;B)o\u0001\u0012}\u0002b\u0002";
    }

    private static Class calcClass_802(long l, long l2) {
        Class<?> clazz = null;
        int n = TracersMode2.calcInt_1110(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            TracersMode2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2406(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2407(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2408(long l, long l2) {
        int n = TracersMode2.calcInt_1110(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = TracersMode2.calcClass_802(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TracersMode2.calcClass_802(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TracersMode2.calcField_2406(clazz3, string2, clazz2)) != null) {
                    TracersMode2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TracersMode2.calcField_2407(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TracersMode2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TracersMode2.calcClass_802(624421024755193L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2406(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2407(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2408(long l, long l2) {
        int n = TracersMode2.calcInt_1110(l, l2);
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
                clazz3 = TracersMode2.calcClass_802(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TracersMode2.calcClass_802(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TracersMode2.calcMethod_2406(clazz, string, clazz2, n2, classArray2)) != null) {
                        TracersMode2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TracersMode2.calcClass_802(624421024755193L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TracersMode2.calcMethod_2407(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TracersMode2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TracersMode2.calcClass_802(624421024755193L, 0L);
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

    private static MethodHandle calcMethodHandle_802(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d3' || c == '\u00d9' || c == '\u00fb' || c == '\u00c2') {
                field = TracersMode2.calcField_2408(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fb' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = TracersMode2.calcMethod_2408(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'U' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1116(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TracersMode2.calcMethodHandle_802(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1272(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TracersMode2.class, "calcObject_1116", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

