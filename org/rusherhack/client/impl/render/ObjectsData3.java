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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.ObjectsData;
import org.rusherhack.local.LocalAccess;

public final class ObjectsData3
extends Record {
    private final ObjectsData objectsData;
    private final double doubleValue;
    private static final long longValue = VectorUtil.calcUtil3_2(5993149076237079714L, 5522463522454044274L, MethodHandles.lookup().lookupClass()).calcLong_10(100506844413962L);
    private static final Object[] listOfObject = new Object[6];
    private static final String[] listOfString = new String[6];

    @Override
    public final boolean equals(Object object) {
        ObjectsData3 objectsData3 = object2;
        Object object2 = object;
        object = objectsData3;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ObjectsData3.class, "\u017b;\u04a8", "objectsData", "doubleValue"}, object, object2);
    }

    private ObjectsData3(ObjectsData record, double d) {
        ObjectsData3 objectsData3 = record2;
        Record record2 = record;
        Record record3 = record = objectsData3;
        ((ObjectsData3)record3).objectsData = record2;
        ((ObjectsData3)record3).doubleValue = d;
    }

    public double getDouble_21() {
        long l = longValue ^ 0x3A151B51FDAFL;
        return this.doubleValue;
    }

    public ObjectsData getObjectsData() {
        long l = longValue ^ 0x714579C8293DL;
        return this.objectsData;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ObjectsData3.class, "\u017b;\u04a8", "objectsData", "doubleValue"}, this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ObjectsData3.class, "\u017b;\u04a8", "objectsData", "doubleValue"}, this);
    }

    static {
        ObjectsData3.doVoid_333();
    }

    private static int calcInt_346(long l, long l2) {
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
            case 0 -> 50;
            case 1 -> 54;
            case 2 -> 42;
            case 3 -> 61;
            case 4 -> 36;
            case 5 -> 55;
            case 6 -> 32;
            case 7 -> 6;
            case 8 -> 41;
            case 9 -> 24;
            case 10 -> 12;
            case 11 -> 52;
            case 12 -> 27;
            case 13 -> 19;
            case 14 -> 9;
            case 15 -> 3;
            case 16 -> 15;
            case 17 -> 48;
            case 18 -> 23;
            case 19 -> 35;
            case 20 -> 38;
            case 21 -> 10;
            case 22 -> 11;
            case 23 -> 4;
            case 24 -> 30;
            case 25 -> 28;
            case 26 -> 56;
            case 27 -> 5;
            case 28 -> 57;
            case 29 -> 33;
            case 30 -> 2;
            case 31 -> 17;
            case 32 -> 63;
            case 33 -> 21;
            case 34 -> 22;
            case 35 -> 1;
            case 36 -> 47;
            case 37 -> 60;
            case 38 -> 45;
            case 39 -> 14;
            case 40 -> 7;
            case 41 -> 58;
            case 42 -> 37;
            case 43 -> 13;
            case 44 -> 20;
            case 45 -> 8;
            case 46 -> 25;
            case 47 -> 59;
            case 48 -> 62;
            case 49 -> 0;
            case 50 -> 29;
            case 51 -> 53;
            case 52 -> 39;
            case 53 -> 16;
            case 54 -> 43;
            case 55 -> 18;
            case 56 -> 51;
            case 57 -> 40;
            case 58 -> 34;
            case 59 -> 46;
            case 60 -> 26;
            case 61 -> 31;
            case 62 -> 49;
            default -> 44;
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
        ObjectsData3.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_333() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "1k\"Q<h-q \r&|=rk\u001c\"t;w1Q'p.uk\r+s:|7Q\u04ce";
        objectArray[1] = Double.TYPE;
        ObjectsData3.listOfString[1] = "java/lang/Double";
        objectArray[2] = "Kc2\u0016\u007f\u0013Wy0Je\u0007Gz{[a\u000fA\u007f!\u0016d\u000bT}{Jh\b@t'\u0016\u0232";
        objectArray[3] = "/FBZ\u000e\r$IS\u0015o\u0003/BWO";
        objectArray[4] = "+\u0011uf%HnF}]\u04e57i\u0015.-yOs\u0011q";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "eiHOZu >@t\u0149\nbiF\u0017\u00075c>Y\u000e";
    }

    private static Class calcClass_300(long l, long l2) {
        Class<?> clazz = null;
        int n = ObjectsData3.calcInt_346(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ObjectsData3.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_900(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_901(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_902(long l, long l2) {
        int n = ObjectsData3.calcInt_346(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ObjectsData3.calcClass_300(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ObjectsData3.calcClass_300(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ObjectsData3.calcField_900(clazz3, string2, clazz2)) != null) {
                    ObjectsData3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ObjectsData3.calcField_901(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ObjectsData3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ObjectsData3.calcClass_300(228517178256022L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_900(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_901(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_902(long l, long l2) {
        int n = ObjectsData3.calcInt_346(l, l2);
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
                clazz3 = ObjectsData3.calcClass_300(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ObjectsData3.calcClass_300(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ObjectsData3.calcMethod_900(clazz, string, clazz2, n2, classArray2)) != null) {
                        ObjectsData3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ObjectsData3.calcClass_300(228517178256022L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ObjectsData3.calcMethod_901(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ObjectsData3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ObjectsData3.calcClass_300(228517178256022L, 0L);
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

    private static MethodHandle calcMethodHandle_300(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'N' || c == 'A' || c == '\u00c7' || c == 'L') {
                field = ObjectsData3.calcField_902(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'N' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'A' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c7' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ObjectsData3.calcMethod_902(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'X' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_370(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ObjectsData3.calcMethodHandle_300(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_392(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ObjectsData3.class, "calcObject_370", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

