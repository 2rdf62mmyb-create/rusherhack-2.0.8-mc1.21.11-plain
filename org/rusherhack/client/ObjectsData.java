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
import org.rusherhack.client.OTHERMode;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class ObjectsData
extends Record {
    private final double doubleValue;
    private final float floatValue;
    private final double doubleValue_1;
    private final OTHERMode oTHERMode;
    private static final long longValue = VectorUtil.calcUtil3_2(-8256107562418916196L, 8106172121506501834L, MethodHandles.lookup().lookupClass()).calcLong_10(165657013692867L);
    private static final Object[] listOfObject = new Object[9];
    private static final String[] listOfString = new String[9];

    public double getDouble_37() {
        long l = longValue ^ 0x561686FC385EL;
        return this.doubleValue_1;
    }

    private ObjectsData(double d, double d2, float f, OTHERMode object) {
        ObjectsData objectsData = object2;
        Object object2 = object;
        Object object3 = object = objectsData;
        Object object4 = object;
        ((ObjectsData)object4).doubleValue = d;
        ((ObjectsData)object4).doubleValue_1 = d2;
        ((ObjectsData)object3).floatValue = f;
        ((ObjectsData)object3).oTHERMode = object2;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ObjectsData.class, "\u04ce;\u048d;\u01c4;\u03c6", "doubleValue", "doubleValue_1", "floatValue", "oTHERMode"}, this);
    }

    public float getFloat_39() {
        long l = longValue ^ 0x6853026595C4L;
        return this.floatValue;
    }

    @Override
    public final boolean equals(Object object) {
        ObjectsData objectsData = object2;
        Object object2 = object;
        object = objectsData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ObjectsData.class, "\u04ce;\u048d;\u01c4;\u03c6", "doubleValue", "doubleValue_1", "floatValue", "oTHERMode"}, object, object2);
    }

    public double getDouble_38() {
        long l = longValue ^ 0x504C93959B5FL;
        return this.doubleValue;
    }

    public OTHERMode getOTHERMode() {
        long l = longValue ^ 0x4853ED9F1A4BL;
        return this.oTHERMode;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ObjectsData.class, "\u04ce;\u048d;\u01c4;\u03c6", "doubleValue", "doubleValue_1", "floatValue", "oTHERMode"}, this);
    }

    static {
        ObjectsData.doVoid_1109();
    }

    private static int calcInt_1389(long l, long l2) {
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
            case 1 -> 37;
            case 2 -> 28;
            case 3 -> 12;
            case 4 -> 45;
            case 5 -> 56;
            case 6 -> 15;
            case 7 -> 22;
            case 8 -> 8;
            case 9 -> 41;
            case 10 -> 6;
            case 11 -> 9;
            case 12 -> 51;
            case 13 -> 54;
            case 14 -> 32;
            case 15 -> 13;
            case 16 -> 40;
            case 17 -> 20;
            case 18 -> 50;
            case 19 -> 46;
            case 20 -> 44;
            case 21 -> 61;
            case 22 -> 39;
            case 23 -> 23;
            case 24 -> 7;
            case 25 -> 26;
            case 26 -> 3;
            case 27 -> 24;
            case 28 -> 59;
            case 29 -> 5;
            case 30 -> 10;
            case 31 -> 0;
            case 32 -> 21;
            case 33 -> 57;
            case 34 -> 14;
            case 35 -> 16;
            case 36 -> 31;
            case 37 -> 58;
            case 38 -> 52;
            case 39 -> 35;
            case 40 -> 62;
            case 41 -> 25;
            case 42 -> 11;
            case 43 -> 38;
            case 44 -> 53;
            case 45 -> 36;
            case 46 -> 60;
            case 47 -> 48;
            case 48 -> 34;
            case 49 -> 29;
            case 50 -> 30;
            case 51 -> 19;
            case 52 -> 18;
            case 53 -> 43;
            case 54 -> 47;
            case 55 -> 2;
            case 56 -> 63;
            case 57 -> 17;
            case 58 -> 1;
            case 59 -> 33;
            case 60 -> 42;
            case 61 -> 27;
            case 62 -> 4;
            default -> 49;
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
        ObjectsData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1109() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0001ak\u0012od\u001d{iNup\rx\"_qx\u000b}x\u0012\u0163";
        objectArray[1] = "~? zuCb%\"&oWr&i7k_t#3z\u0250";
        objectArray[2] = Float.TYPE;
        ObjectsData.listOfString[2] = "java/lang/Float";
        objectArray[3] = Double.TYPE;
        ObjectsData.listOfString[3] = "java/lang/Double";
        objectArray[4] = "2*\t0o\u00029%\u0018\u007f\u000e\f2.\u001c%";
        objectArray[5] = "Z-(E(!Qq\u0018\u03b3R'E(|B2 \ns";
        objectArray[6] = "\u0000\u0003^/\u001b\b\u000b_n\u01dbaI\u0013\u0013\u001ez\u0018\u0014P\u000e\u0011";
        objectArray[7] = "kf$\u001d\u0007S`:\u0014\u04a0}\u0011f|q\u001d\u0013P;gi";
        Object[] objectArray2 = objectArray;
        objectArray[8] = "*S~[\b:!\u000fN\u04a5rx'I+[\u001c9zR3";
    }

    private static Class calcClass_993(long l, long l2) {
        Class<?> clazz = null;
        int n = ObjectsData.calcInt_1389(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ObjectsData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2979(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2980(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2981(long l, long l2) {
        int n = ObjectsData.calcInt_1389(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ObjectsData.calcClass_993(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ObjectsData.calcClass_993(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ObjectsData.calcField_2979(clazz3, string2, clazz2)) != null) {
                    ObjectsData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ObjectsData.calcField_2980(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ObjectsData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ObjectsData.calcClass_993(281991023049765L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2979(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2980(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2981(long l, long l2) {
        int n = ObjectsData.calcInt_1389(l, l2);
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
                clazz3 = ObjectsData.calcClass_993(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ObjectsData.calcClass_993(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ObjectsData.calcMethod_2979(clazz, string, clazz2, n2, classArray2)) != null) {
                        ObjectsData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ObjectsData.calcClass_993(281991023049765L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ObjectsData.calcMethod_2980(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ObjectsData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ObjectsData.calcClass_993(281991023049765L, 0L);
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

    private static MethodHandle calcMethodHandle_993(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00df' || c == '\u00e1' || c == '\u00e4' || c == 'M') {
                field = ObjectsData.calcField_2981(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00df' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ObjectsData.calcMethod_2981(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'k' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00db' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1400(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ObjectsData.calcMethodHandle_993(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1599(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ObjectsData.class, "calcObject_1400", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

