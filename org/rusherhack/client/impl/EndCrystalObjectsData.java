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
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class EndCrystalObjectsData
extends Record {
    private final float floatValue;
    private final EndCrystal EndCrystal;
    private static final long longValue = VectorUtil.calcUtil3_2(770153658493683747L, 4730917825638170703L, MethodHandles.lookup().lookupClass()).calcLong_10(127383924204029L);
    private static final Object[] listOfObject = new Object[6];
    private static final String[] listOfString = new String[6];

    public EndCrystal getclass_1511() {
        long l = longValue ^ 0x23939E19AD7DL;
        EndCrystalObjectsData endCrystalObjectsData = this;
        return endCrystalObjectsData.EndCrystal;
    }

    public float getFloat_38() {
        long l = longValue ^ 0x65DB5EFEEA40L;
        return this.floatValue;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{EndCrystalObjectsData.class, "\u0212;\u0119", "EndCrystal", "floatValue"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{EndCrystalObjectsData.class, "\u0212;\u0119", "EndCrystal", "floatValue"}, this);
    }

    private EndCrystalObjectsData(EndCrystal class_15112, float f) {
        EndCrystalObjectsData endCrystalObjectsData;
        float f2 = f;
        EndCrystalObjectsData endCrystalObjectsData2 = endCrystalObjectsData = this;
        endCrystalObjectsData2.EndCrystal = class_15112;
        endCrystalObjectsData2.floatValue = f2;
    }

    @Override
    public final boolean equals(Object object) {
        EndCrystalObjectsData endCrystalObjectsData = object2;
        Object object2 = object;
        object = endCrystalObjectsData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{EndCrystalObjectsData.class, "\u0212;\u0119", "EndCrystal", "floatValue"}, object, object2);
    }

    static {
        EndCrystalObjectsData.doVoid_852();
    }

    private static int calcInt_1039(long l, long l2) {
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
            case 0 -> 41;
            case 1 -> 20;
            case 2 -> 7;
            case 3 -> 48;
            case 4 -> 5;
            case 5 -> 12;
            case 6 -> 16;
            case 7 -> 10;
            case 8 -> 57;
            case 9 -> 18;
            case 10 -> 15;
            case 11 -> 47;
            case 12 -> 26;
            case 13 -> 31;
            case 14 -> 22;
            case 15 -> 13;
            case 16 -> 44;
            case 17 -> 17;
            case 18 -> 3;
            case 19 -> 21;
            case 20 -> 56;
            case 21 -> 37;
            case 22 -> 43;
            case 23 -> 52;
            case 24 -> 38;
            case 25 -> 25;
            case 26 -> 8;
            case 27 -> 14;
            case 28 -> 6;
            case 29 -> 50;
            case 30 -> 55;
            case 31 -> 60;
            case 32 -> 54;
            case 33 -> 42;
            case 34 -> 36;
            case 35 -> 4;
            case 36 -> 19;
            case 37 -> 9;
            case 38 -> 29;
            case 39 -> 63;
            case 40 -> 53;
            case 41 -> 40;
            case 42 -> 34;
            case 43 -> 1;
            case 44 -> 35;
            case 45 -> 28;
            case 46 -> 61;
            case 47 -> 0;
            case 48 -> 49;
            case 49 -> 51;
            case 50 -> 59;
            case 51 -> 30;
            case 52 -> 2;
            case 53 -> 24;
            case 54 -> 45;
            case 55 -> 33;
            case 56 -> 32;
            case 57 -> 39;
            case 58 -> 58;
            case 59 -> 62;
            case 60 -> 11;
            case 61 -> 23;
            case 62 -> 46;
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
        EndCrystalObjectsData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_852() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0012\u001e'P#W\u000e\u0004%\f9C\u001e\u0007n\u001d=K\u0018\u00024P8O\r\u0000n\u0468";
        objectArray[1] = Float.TYPE;
        EndCrystalObjectsData.listOfString[1] = "java/lang/Float";
        objectArray[2] = "\u0019LXRK1\u0019LO\u000eG>\u0003\u0007O\u0010G+\u0004v\u001dI\u0017i";
        objectArray[3] = "IJyli\u001fBEh#\b\u0011INly";
        objectArray[4] = "H\u001aSpnrKC\u0014\u0019\u0105\u001e\u001c\u0013\u0001tnf\u001bKQb";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "Z\u0012\"'c{YKeN\u0203\u0017\u000eSsr o\u000eLqr";
    }

    private static Class calcClass_757(long l, long l2) {
        Class<?> clazz = null;
        int n = EndCrystalObjectsData.calcInt_1039(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EndCrystalObjectsData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2271(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2272(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2273(long l, long l2) {
        int n = EndCrystalObjectsData.calcInt_1039(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EndCrystalObjectsData.calcClass_757(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EndCrystalObjectsData.calcClass_757(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EndCrystalObjectsData.calcField_2271(clazz3, string2, clazz2)) != null) {
                    EndCrystalObjectsData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EndCrystalObjectsData.calcField_2272(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EndCrystalObjectsData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EndCrystalObjectsData.calcClass_757(226553445937809L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2271(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2272(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2273(long l, long l2) {
        int n = EndCrystalObjectsData.calcInt_1039(l, l2);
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
                clazz3 = EndCrystalObjectsData.calcClass_757(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EndCrystalObjectsData.calcClass_757(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EndCrystalObjectsData.calcMethod_2271(clazz, string, clazz2, n2, classArray2)) != null) {
                        EndCrystalObjectsData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EndCrystalObjectsData.calcClass_757(226553445937809L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EndCrystalObjectsData.calcMethod_2272(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EndCrystalObjectsData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EndCrystalObjectsData.calcClass_757(226553445937809L, 0L);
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

    private static MethodHandle calcMethodHandle_757(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c0' || c == '\u00e2' || c == 'v' || c == '\u00d5') {
                field = EndCrystalObjectsData.calcField_2273(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c0' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'v' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EndCrystalObjectsData.calcMethod_2273(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'X' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ca' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1050(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EndCrystalObjectsData.calcMethodHandle_757(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1192(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EndCrystalObjectsData.class, "calcObject_1050", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

