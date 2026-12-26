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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class StringData
extends Record {
    private final String string;
    private final String string_1;
    private static final long longValue = VectorUtil.calcUtil3_2(-7625318016356950038L, 2259567161895330183L, MethodHandles.lookup().lookupClass()).calcLong_10(42419447483395L);
    private static final Object[] listOfObject = new Object[5];
    private static final String[] listOfString = new String[5];

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{StringData.class, "\u04f0;\u04e8", "string_1", "string"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        StringData stringData = object2;
        Object object2 = object;
        object = stringData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{StringData.class, "\u04f0;\u04e8", "string_1", "string"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{StringData.class, "\u04f0;\u04e8", "string_1", "string"}, this);
    }

    private StringData(String string, String object) {
        StringData stringData = object2;
        Object object2 = object;
        Object object3 = object = stringData;
        ((Record)object)();
        ((StringData)object3).string_1 = string;
        ((StringData)object3).string = object2;
    }

    public String getString() {
        long l = longValue ^ 0x2109EEE7FD71L;
        return this.string;
    }

    public String getString_2() {
        long l = longValue ^ 0x49952169C6EEL;
        return this.string_1;
    }

    static {
        StringData.doVoid_412();
    }

    private static int calcInt_448(long l, long l2) {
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
            case 0 -> 24;
            case 1 -> 45;
            case 2 -> 21;
            case 3 -> 23;
            case 4 -> 56;
            case 5 -> 38;
            case 6 -> 17;
            case 7 -> 28;
            case 8 -> 47;
            case 9 -> 2;
            case 10 -> 30;
            case 11 -> 18;
            case 12 -> 36;
            case 13 -> 20;
            case 14 -> 40;
            case 15 -> 10;
            case 16 -> 3;
            case 17 -> 53;
            case 18 -> 6;
            case 19 -> 8;
            case 20 -> 31;
            case 21 -> 63;
            case 22 -> 1;
            case 23 -> 9;
            case 24 -> 43;
            case 25 -> 27;
            case 26 -> 54;
            case 27 -> 13;
            case 28 -> 44;
            case 29 -> 14;
            case 30 -> 41;
            case 31 -> 35;
            case 32 -> 46;
            case 33 -> 52;
            case 34 -> 55;
            case 35 -> 48;
            case 36 -> 49;
            case 37 -> 33;
            case 38 -> 60;
            case 39 -> 15;
            case 40 -> 58;
            case 41 -> 39;
            case 42 -> 61;
            case 43 -> 57;
            case 44 -> 32;
            case 45 -> 12;
            case 46 -> 19;
            case 47 -> 7;
            case 48 -> 29;
            case 49 -> 11;
            case 50 -> 0;
            case 51 -> 22;
            case 52 -> 4;
            case 53 -> 16;
            case 54 -> 25;
            case 55 -> 51;
            case 56 -> 5;
            case 57 -> 50;
            case 58 -> 62;
            case 59 -> 37;
            case 60 -> 42;
            case 61 -> 59;
            case 62 -> 26;
            default -> 34;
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
        StringData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_412() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0019\u001ad\u00117m\u0005\u0000fM-y\u0015\u0003-\\)q\u0013\u0006w\u0011,u\u0006\u0004-\u0134";
        objectArray[1] = "=;RepG64C*\r_%3Jc";
        objectArray[2] = "+\u0014$=\u0004c \u001b5rem+\u00101(";
        objectArray[3] = "\u0001N`\u0018\u0016]\u000bYn|\u049f2^\u001f<\u0013\u0003\n^F5\u0011";
        Object[] objectArray2 = objectArray;
        objectArray[4] = "\\\u001dQS7IV\n_7\u04a6&\u0003L\rX\"\u001e\u0003\u0015\u0004Z";
    }

    private static Class calcClass_367(long l, long l2) {
        Class<?> clazz = null;
        int n = StringData.calcInt_448(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1101(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1102(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1103(long l, long l2) {
        int n = StringData.calcInt_448(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringData.calcClass_367(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringData.calcClass_367(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringData.calcField_1101(clazz3, string2, clazz2)) != null) {
                    StringData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringData.calcField_1102(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringData.calcClass_367(205198718656162L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1101(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1102(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1103(long l, long l2) {
        int n = StringData.calcInt_448(l, l2);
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
                clazz3 = StringData.calcClass_367(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringData.calcClass_367(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringData.calcMethod_1101(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringData.calcClass_367(205198718656162L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringData.calcMethod_1102(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringData.calcClass_367(205198718656162L, 0L);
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

    private static MethodHandle calcMethodHandle_367(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f8' || c == 'k' || c == '\u00a2' || c == 'C') {
                field = StringData.calcField_1103(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'k' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringData.calcMethod_1103(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ef' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_462(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringData.calcMethodHandle_367(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_502(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringData.class, "calcObject_462", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

