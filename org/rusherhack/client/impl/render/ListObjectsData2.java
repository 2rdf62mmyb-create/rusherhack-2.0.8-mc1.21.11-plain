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
import java.lang.runtime.ObjectMethods;
import java.util.List;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.ObjectsData2;
import org.rusherhack.local.LocalAccess;

public final class ListObjectsData2
extends Record {
    private final List<ObjectsData2> list;
    private final double doubleValue;
    private static final long longValue = VectorUtil.calcUtil3_2(2598033587976488033L, -7407925058935850493L, MethodHandles.lookup().lookupClass()).calcLong_10(96607849496618L);
    private static final Object[] listOfObject = new Object[6];
    private static final String[] listOfString = new String[6];

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ListObjectsData2.class, "\u011a;\u0150", "list", "doubleValue"}, this);
    }

    private ListObjectsData2(List<ObjectsData2> object, double d) {
        ListObjectsData2 listObjectsData2 = object2;
        Object object2 = object;
        Object object3 = object = listObjectsData2;
        ((Record)object)();
        ((ListObjectsData2)object3).list = object2;
        ((ListObjectsData2)object3).doubleValue = d;
    }

    public List<ObjectsData2> getList() {
        long l = longValue ^ 0x206EE1247C63L;
        return this.list;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ListObjectsData2.class, "\u011a;\u0150", "list", "doubleValue"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        ListObjectsData2 listObjectsData2 = object2;
        Object object2 = object;
        object = listObjectsData2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ListObjectsData2.class, "\u011a;\u0150", "list", "doubleValue"}, object, object2);
    }

    public double getDouble_22() {
        long l = longValue ^ 0x40EEAFC2073L;
        return this.doubleValue;
    }

    static {
        ListObjectsData2.doVoid_336();
    }

    private static int calcInt_349(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 56;
            case 2 -> 41;
            case 3 -> 49;
            case 4 -> 30;
            case 5 -> 16;
            case 6 -> 61;
            case 7 -> 53;
            case 8 -> 40;
            case 9 -> 26;
            case 10 -> 27;
            case 11 -> 62;
            case 12 -> 44;
            case 13 -> 42;
            case 14 -> 8;
            case 15 -> 12;
            case 16 -> 18;
            case 17 -> 14;
            case 18 -> 59;
            case 19 -> 63;
            case 20 -> 34;
            case 21 -> 50;
            case 22 -> 46;
            case 23 -> 19;
            case 24 -> 25;
            case 25 -> 45;
            case 26 -> 9;
            case 27 -> 23;
            case 28 -> 10;
            case 29 -> 47;
            case 30 -> 17;
            case 31 -> 36;
            case 32 -> 13;
            case 33 -> 37;
            case 34 -> 7;
            case 35 -> 55;
            case 36 -> 2;
            case 37 -> 0;
            case 38 -> 32;
            case 39 -> 54;
            case 40 -> 24;
            case 41 -> 6;
            case 42 -> 20;
            case 43 -> 15;
            case 44 -> 29;
            case 45 -> 5;
            case 46 -> 51;
            case 47 -> 28;
            case 48 -> 3;
            case 49 -> 43;
            case 50 -> 22;
            case 51 -> 38;
            case 52 -> 33;
            case 53 -> 57;
            case 54 -> 35;
            case 55 -> 60;
            case 56 -> 52;
            case 57 -> 1;
            case 58 -> 21;
            case 59 -> 58;
            case 60 -> 48;
            case 61 -> 39;
            case 62 -> 11;
            default -> 4;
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
        ListObjectsData2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_336() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ")m/65=5w-j/)%tf{+!#q<6.%6sfj\"&\"z:6\u04d5";
        objectArray[1] = Double.TYPE;
        ListObjectsData2.listOfString[1] = "java/lang/Double";
        objectArray[2] = "2\u0018,< b,\u00106sB~+\r";
        objectArray[3] = "iIf) \u0015bFwfA\u001biMs<";
        objectArray[4] = "$Fcq\u0013),\u001duI\u013aS7\u001b\"qXj9\u0010w";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "#65*x\u000f+m#\u0012\u011buz7+k4\u0014}s(|";
    }

    private static Class calcClass_303(long l, long l2) {
        Class<?> clazz = null;
        int n = ListObjectsData2.calcInt_349(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListObjectsData2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_909(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_910(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_911(long l, long l2) {
        int n = ListObjectsData2.calcInt_349(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ListObjectsData2.calcClass_303(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListObjectsData2.calcClass_303(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListObjectsData2.calcField_909(clazz3, string2, clazz2)) != null) {
                    ListObjectsData2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListObjectsData2.calcField_910(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListObjectsData2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListObjectsData2.calcClass_303(261607150101555L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_909(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_910(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_911(long l, long l2) {
        int n = ListObjectsData2.calcInt_349(l, l2);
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
                clazz3 = ListObjectsData2.calcClass_303(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListObjectsData2.calcClass_303(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListObjectsData2.calcMethod_909(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListObjectsData2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListObjectsData2.calcClass_303(261607150101555L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListObjectsData2.calcMethod_910(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListObjectsData2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListObjectsData2.calcClass_303(261607150101555L, 0L);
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

    private static MethodHandle calcMethodHandle_303(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a3' || c == '$' || c == '\u00fd' || c == 'M') {
                field = ListObjectsData2.calcField_911(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '$' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListObjectsData2.calcMethod_911(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'p' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_373(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListObjectsData2.calcMethodHandle_303(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_395(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListObjectsData2.class, "calcObject_373", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

