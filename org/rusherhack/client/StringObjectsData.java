/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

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

public final class StringObjectsData
extends Record {
    private final int intValue;
    private final String string;
    private static final long longValue = VectorUtil.calcUtil3_2(-3413034028455556200L, -3645631383714502651L, MethodHandles.lookup().lookupClass()).calcLong_10(271288919599749L);
    private static final Object[] listOfObject = new Object[6];
    private static final String[] listOfString = new String[6];

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{StringObjectsData.class, "\u0183;\u0406", "string", "intValue"}, this);
    }

    public String getString() {
        long l = longValue ^ 0x42792CAE295AL;
        return this.string;
    }

    public int getInt_100() {
        long l = longValue ^ 0xF3446069660L;
        return this.intValue;
    }

    @Override
    public final boolean equals(Object object) {
        StringObjectsData stringObjectsData = object2;
        Object object2 = object;
        object = stringObjectsData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{StringObjectsData.class, "\u0183;\u0406", "string", "intValue"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{StringObjectsData.class, "\u0183;\u0406", "string", "intValue"}, this);
    }

    public StringObjectsData(String string, int n) {
        StringObjectsData stringObjectsData;
        int n2 = n;
        StringObjectsData stringObjectsData2 = stringObjectsData = this;
        stringObjectsData2.string = string;
        stringObjectsData2.intValue = n2;
    }

    static {
        StringObjectsData.doVoid_1129();
    }

    private static int calcInt_1417(long l, long l2) {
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
            case 0 -> 56;
            case 1 -> 33;
            case 2 -> 41;
            case 3 -> 50;
            case 4 -> 17;
            case 5 -> 22;
            case 6 -> 19;
            case 7 -> 52;
            case 8 -> 18;
            case 9 -> 3;
            case 10 -> 28;
            case 11 -> 40;
            case 12 -> 61;
            case 13 -> 13;
            case 14 -> 63;
            case 15 -> 21;
            case 16 -> 55;
            case 17 -> 4;
            case 18 -> 35;
            case 19 -> 53;
            case 20 -> 31;
            case 21 -> 42;
            case 22 -> 6;
            case 23 -> 15;
            case 24 -> 46;
            case 25 -> 8;
            case 26 -> 29;
            case 27 -> 11;
            case 28 -> 16;
            case 29 -> 36;
            case 30 -> 20;
            case 31 -> 1;
            case 32 -> 60;
            case 33 -> 26;
            case 34 -> 5;
            case 35 -> 47;
            case 36 -> 38;
            case 37 -> 58;
            case 38 -> 49;
            case 39 -> 57;
            case 40 -> 14;
            case 41 -> 24;
            case 42 -> 37;
            case 43 -> 43;
            case 44 -> 0;
            case 45 -> 54;
            case 46 -> 48;
            case 47 -> 39;
            case 48 -> 51;
            case 49 -> 62;
            case 50 -> 32;
            case 51 -> 59;
            case 52 -> 44;
            case 53 -> 30;
            case 54 -> 34;
            case 55 -> 12;
            case 56 -> 9;
            case 57 -> 27;
            case 58 -> 25;
            case 59 -> 2;
            case 60 -> 45;
            case 61 -> 7;
            case 62 -> 10;
            default -> 23;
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
        StringObjectsData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1129() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Cy>ai\u000e_c<=s\u001aO`w,w\u0012Ie-a\u045c";
        objectArray[1] = Integer.TYPE;
        StringObjectsData.listOfString[1] = "java/lang/Integer";
        objectArray[2] = ")u\tNa\u0011\"z\u0018\u0001\u001c\t1}\u0011H";
        objectArray[3] = "wUx\u001a\u0013\u001a|ZiUr\u0014wQm\u000f";
        objectArray[4] = "f\u0016-\u0010\u000e\b{\u0016<q\u01b89=\n9\u000eSUf\u0000.H";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "\u0013>\u0006[v\u0006\u000e>\u0017:\u04457Hu\u0016V,E@>\u0006\n";
    }

    private static Class calcClass_1013(long l, long l2) {
        Class<?> clazz = null;
        int n = StringObjectsData.calcInt_1417(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringObjectsData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3039(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3040(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3041(long l, long l2) {
        int n = StringObjectsData.calcInt_1417(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringObjectsData.calcClass_1013(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringObjectsData.calcClass_1013(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringObjectsData.calcField_3039(clazz3, string2, clazz2)) != null) {
                    StringObjectsData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringObjectsData.calcField_3040(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringObjectsData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringObjectsData.calcClass_1013(218661777210804L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3039(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3040(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3041(long l, long l2) {
        int n = StringObjectsData.calcInt_1417(l, l2);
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
                clazz3 = StringObjectsData.calcClass_1013(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringObjectsData.calcClass_1013(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringObjectsData.calcMethod_3039(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringObjectsData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringObjectsData.calcClass_1013(218661777210804L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringObjectsData.calcMethod_3040(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringObjectsData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringObjectsData.calcClass_1013(218661777210804L, 0L);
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

    private static MethodHandle calcMethodHandle_1013(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'A' || c == '\u00c2' || c == 'L' || c == '\u00f5') {
                field = StringObjectsData.calcField_3041(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'A' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'L' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringObjectsData.calcMethod_3041(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1425(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringObjectsData.calcMethodHandle_1013(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1627(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringObjectsData.class, "calcObject_1425", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

