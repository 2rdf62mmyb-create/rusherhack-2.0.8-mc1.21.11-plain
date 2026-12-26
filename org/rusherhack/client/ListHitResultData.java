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
import java.util.List;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class ListHitResultData
extends Record {
    private final List<Vec3> list;
    private final HitResult HitResult;
    private static final long longValue = VectorUtil.calcUtil3_2(8763166248423137007L, -626943803349571775L, MethodHandles.lookup().lookupClass()).calcLong_10(104987237957332L);
    private static final Object[] listOfObject = new Object[6];
    private static final String[] listOfString = new String[6];

    @Override
    public final boolean equals(Object object) {
        ListHitResultData listHitResultData = object2;
        Object object2 = object;
        object = listHitResultData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ListHitResultData.class, "\u03ec;\u0183", "list", "HitResult"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ListHitResultData.class, "\u03ec;\u0183", "list", "HitResult"}, this);
    }

    public ListHitResultData(List<Vec3> list, HitResult object) {
        ListHitResultData listHitResultData = listHitResultData2;
        ListHitResultData listHitResultData2 = object;
        Object object2 = object = listHitResultData;
        object2.list = list;
        object2.HitResult = listHitResultData2;
    }

    public List<Vec3> getList() {
        long l = longValue ^ 0x67CF12EE47ECL;
        return this.list;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ListHitResultData.class, "\u03ec;\u0183", "list", "HitResult"}, this);
    }

    public HitResult getclass_239() {
        long l = longValue ^ 0x32CEE66A219L;
        return this.HitResult;
    }

    static {
        ListHitResultData.doVoid_1136();
    }

    private static int calcInt_1423(long l, long l2) {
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
            case 0 -> 55;
            case 1 -> 8;
            case 2 -> 42;
            case 3 -> 10;
            case 4 -> 40;
            case 5 -> 41;
            case 6 -> 18;
            case 7 -> 43;
            case 8 -> 36;
            case 9 -> 33;
            case 10 -> 47;
            case 11 -> 59;
            case 12 -> 17;
            case 13 -> 22;
            case 14 -> 26;
            case 15 -> 12;
            case 16 -> 15;
            case 17 -> 13;
            case 18 -> 38;
            case 19 -> 7;
            case 20 -> 32;
            case 21 -> 29;
            case 22 -> 54;
            case 23 -> 5;
            case 24 -> 56;
            case 25 -> 14;
            case 26 -> 16;
            case 27 -> 61;
            case 28 -> 9;
            case 29 -> 34;
            case 30 -> 19;
            case 31 -> 63;
            case 32 -> 60;
            case 33 -> 37;
            case 34 -> 35;
            case 35 -> 51;
            case 36 -> 31;
            case 37 -> 44;
            case 38 -> 23;
            case 39 -> 53;
            case 40 -> 21;
            case 41 -> 3;
            case 42 -> 30;
            case 43 -> 52;
            case 44 -> 39;
            case 45 -> 11;
            case 46 -> 58;
            case 47 -> 50;
            case 48 -> 2;
            case 49 -> 25;
            case 50 -> 24;
            case 51 -> 45;
            case 52 -> 46;
            case 53 -> 48;
            case 54 -> 0;
            case 55 -> 1;
            case 56 -> 4;
            case 57 -> 49;
            case 58 -> 28;
            case 59 -> 6;
            case 60 -> 57;
            case 61 -> 27;
            case 62 -> 20;
            default -> 62;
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
        ListHitResultData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1136() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "|\tt&2q`\u0013vz(ep\u0010=k,mv\u0015g&\u0437";
        objectArray[1] = "1\u0000\fkN0/\b\u0016$,,(\u0015";
        objectArray[2] = "Rl\r\n<ZRl\u001aV0UH'\u001aH0@OVK\u0017h";
        objectArray[3] = "b9\u0005cwFi6\u0014,\u0016Hb=\u0010v";
        objectArray[4] = "Y\"-X)dA~2a\u03f5\\\u0005r~\u0001`l\r?,\u0013";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "\\$g0;]Dxx\t\u0188e\u0003q8l|UT+5e";
    }

    private static Class calcClass_1017(long l, long l2) {
        Class<?> clazz = null;
        int n = ListHitResultData.calcInt_1423(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListHitResultData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3051(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3052(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3053(long l, long l2) {
        int n = ListHitResultData.calcInt_1423(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHitResultData.calcClass_1017(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHitResultData.calcClass_1017(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHitResultData.calcField_3051(clazz3, string2, clazz2)) != null) {
                    ListHitResultData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHitResultData.calcField_3052(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHitResultData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHitResultData.calcClass_1017(246727867215534L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3051(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3052(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3053(long l, long l2) {
        int n = ListHitResultData.calcInt_1423(l, l2);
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
                clazz3 = ListHitResultData.calcClass_1017(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHitResultData.calcClass_1017(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHitResultData.calcMethod_3051(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHitResultData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHitResultData.calcClass_1017(246727867215534L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHitResultData.calcMethod_3052(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHitResultData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHitResultData.calcClass_1017(246727867215534L, 0L);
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

    private static MethodHandle calcMethodHandle_1017(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'G' || c == '\u00e3' || c == '\u00c7' || c == 'w') {
                field = ListHitResultData.calcField_3053(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'G' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c7' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListHitResultData.calcMethod_3053(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'n' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1430(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListHitResultData.calcMethodHandle_1017(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1633(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListHitResultData.class, "calcObject_1430", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

