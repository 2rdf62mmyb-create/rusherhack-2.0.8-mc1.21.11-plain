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

public final class ExtraTabMode2
extends Enum<ExtraTabMode2> {
    private static final /* synthetic */ ExtraTabMode2[] CONST_3875;
    public static final /* enum */ ExtraTabMode2 NORMAL;
    public static final /* enum */ ExtraTabMode2 NUMBER;
    public static final /* enum */ ExtraTabMode2 OFF;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-2765480828280181081L, -4802271858429501370L, MethodHandles.lookup().lookupClass()).calcLong_10(193888725343270L);
        long l = longValue ^ 0x481390AEA5C9L;
        listOfObject = new Object[17];
        listOfString = new String[17];
        ExtraTabMode2.doVoid_1045();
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
        String string = "\u0004\u00fa\u00bd\u000f\u00f7\u00b3\u00b5\u00b2\b\u00ec3\u00e9\u00c5g\u00dbt\u00de\b\u00bc|\u00c5>|\u0003\u00c4\u0010";
        int n2 = "\u0004\u00fa\u00bd\u000f\u00f7\u00b3\u00b5\u00b2\b\u00ec3\u00e9\u00c5g\u00dbt\u00de\b\u00bc|\u00c5>|\u0003\u00c4\u0010".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ExtraTabMode2.calcString_1062(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new ExtraTabMode2();
                NUMBER = new ExtraTabMode2();
                OFF = new ExtraTabMode2();
                CONST_3875 = ExtraTabMode2.getExtraTabMode2Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private ExtraTabMode2() {
        int n2 = n;
        ExtraTabMode2 extraTabMode2 = this;
    }

    public static ExtraTabMode2[] values() {
        long l = longValue ^ 0x2948EEB772F1L;
        return (ExtraTabMode2[])CONST_3875.clone();
    }

    public static ExtraTabMode2 valueOf(String string) {
        long l = longValue ^ 0xFAEC97FA0B2L;
        return Enum.valueOf(ExtraTabMode2.class, string);
    }

    private static /* synthetic */ ExtraTabMode2[] getExtraTabMode2Array() {
        long l = longValue ^ 0x6DE83B226BE3L;
        ExtraTabMode2[] extraTabMode2Array = new ExtraTabMode2[3];
        extraTabMode2Array[2 & 5] = NORMAL;
        extraTabMode2Array[2 ^ 3] = NUMBER;
        extraTabMode2Array[2] = OFF;
        return extraTabMode2Array;
    }

    private static String calcString_1062(byte[] byArray) {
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

    private static int calcInt_1302(long l, long l2) {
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
            case 0 -> 42;
            case 1 -> 4;
            case 2 -> 25;
            case 3 -> 34;
            case 4 -> 19;
            case 5 -> 17;
            case 6 -> 57;
            case 7 -> 46;
            case 8 -> 61;
            case 9 -> 9;
            case 10 -> 31;
            case 11 -> 59;
            case 12 -> 54;
            case 13 -> 5;
            case 14 -> 7;
            case 15 -> 52;
            case 16 -> 53;
            case 17 -> 11;
            case 18 -> 62;
            case 19 -> 32;
            case 20 -> 43;
            case 21 -> 56;
            case 22 -> 20;
            case 23 -> 30;
            case 24 -> 50;
            case 25 -> 15;
            case 26 -> 45;
            case 27 -> 23;
            case 28 -> 12;
            case 29 -> 63;
            case 30 -> 47;
            case 31 -> 41;
            case 32 -> 36;
            case 33 -> 1;
            case 34 -> 22;
            case 35 -> 48;
            case 36 -> 49;
            case 37 -> 44;
            case 38 -> 16;
            case 39 -> 58;
            case 40 -> 33;
            case 41 -> 21;
            case 42 -> 24;
            case 43 -> 40;
            case 44 -> 55;
            case 45 -> 39;
            case 46 -> 26;
            case 47 -> 3;
            case 48 -> 27;
            case 49 -> 37;
            case 50 -> 28;
            case 51 -> 6;
            case 52 -> 60;
            case 53 -> 0;
            case 54 -> 8;
            case 55 -> 13;
            case 56 -> 14;
            case 57 -> 2;
            case 58 -> 29;
            case 59 -> 38;
            case 60 -> 51;
            case 61 -> 10;
            case 62 -> 18;
            default -> 35;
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
        ExtraTabMode2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1045() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "uk\u0001\u001cTJ~d\u0010S?Hjg";
        objectArray[1] = "\u0000o0\u0002:%\u000b`!MW%\u000b}5";
        objectArray[2] = "T\u0000|Xjm_\u000fm\u0017\u0017uL\bd^";
        objectArray[3] = "K\u001dOR&JW\u0007M\u000e<^G\u0004\u0006\u001f8VA\u0001\\R=RT\u0003\u0006\u054e";
        objectArray[4] = "\u0004D})[$-}a3Yx7iq0\u0012i3aw5H$6eb7\u0012\u0538d";
        objectArray[5] = "'B25Sk\u000e{./Q7\u0014o>,\u001a&\u0010g8)@k\u0015c-+\u001a\u0577G";
        objectArray[6] = "!>\u0004CJ3=$\u0006\u001fP'-'M\u000eT/+\"\u0017CY6'b\u0005\bY2;>\u0006C[)#!\u0002\u0003\\h/>\u0004Cq2+!1\b^#<)\r\u000e]";
        objectArray[7] = "w\u0000\u0006<Qfk\u001a\u0004`Kr{\u0019OqLa}\\\u0002}N~y\u001c\u0005<Saw\u0011\u0004aPzv\u0015OQL~u\u0013\u000fvsaw\u0011\u0004aPzv\u00152{Mx";
        objectArray[8] = "q\u0006W\u001clpz\tFS\r~q\u0002B\t";
        objectArray[9] = "$GUkbWdIPe\u000e~P7,`0@/\u0015B >E!";
        objectArray[10] = "f\u001b\u0011[Ch&\u0015\u0014U/|\\\u001e\u0011[V68I\f\u0013_\u0006";
        objectArray[11] = "qacqUU1of\u007f9}\f\u0005_\t};qacqUU1of\u007f";
        objectArray[12] = "\u007f\u0016+\np\u001c(\u0011)\u0013APCH'\u0014%\u001b.\u001a \u00001|z\u0013:\u000f&\u0011(\u0014.\u001bA";
        objectArray[13] = "uNcoQ\u001evB6\u0005]\nv^aBMc`^6}B\u000fl\u001a=\u0005\u001a\u0001mGkhH\u0006yS\fbN\fxQqaBY\u0012";
        objectArray[14] = "'|<cfngr9m\nF@\u0007\u000f\u001fP\u0000'|<cfngr9m";
        objectArray[15] = "4nrJkwt`wD\u0007\u03d0\u000ekrJ~)j<o\u0002w";
        Object[] objectArray2 = objectArray;
        objectArray[16] = ";Y\r6Y\u001e<@M$%U\u0007\u001f\u00100A\u001ejM\u0017$Uy>D\r+B\u0014lC\u0019?%";
    }

    private static Class calcClass_934(long l, long l2) {
        Class<?> clazz = null;
        int n = ExtraTabMode2.calcInt_1302(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ExtraTabMode2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2802(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2803(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2804(long l, long l2) {
        int n = ExtraTabMode2.calcInt_1302(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ExtraTabMode2.calcClass_934(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ExtraTabMode2.calcClass_934(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ExtraTabMode2.calcField_2802(clazz3, string2, clazz2)) != null) {
                    ExtraTabMode2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ExtraTabMode2.calcField_2803(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ExtraTabMode2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ExtraTabMode2.calcClass_934(596250343438410L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2802(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2803(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2804(long l, long l2) {
        int n = ExtraTabMode2.calcInt_1302(l, l2);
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
                clazz3 = ExtraTabMode2.calcClass_934(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ExtraTabMode2.calcClass_934(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ExtraTabMode2.calcMethod_2802(clazz, string, clazz2, n2, classArray2)) != null) {
                        ExtraTabMode2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ExtraTabMode2.calcClass_934(596250343438410L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ExtraTabMode2.calcMethod_2803(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ExtraTabMode2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ExtraTabMode2.calcClass_934(596250343438410L, 0L);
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

    private static MethodHandle calcMethodHandle_934(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'i' || c == '\u00e9' || c == 'f' || c == '\u00e4') {
                field = ExtraTabMode2.calcField_2804(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'i' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'f' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ExtraTabMode2.calcMethod_2804(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'o' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1308(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ExtraTabMode2.calcMethodHandle_934(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1494(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ExtraTabMode2.class, "calcObject_1308", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

