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
import net.minecraft.world.entity.npc.villager.VillagerData;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class VillagerDataObjectsData
extends Record {
    private final long longValue;
    private final VillagerData VillagerData;
    private static final long longValue_1 = VectorUtil.calcUtil3_2(3077573616548009888L, -1072759174289686598L, MethodHandles.lookup().lookupClass()).calcLong_10(183982266292885L);
    private static final Object[] listOfObject = new Object[6];
    private static final String[] listOfString = new String[6];

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{VillagerDataObjectsData.class, "\u0526;\u01b5", "longValue", "VillagerData"}, this);
    }

    private VillagerDataObjectsData(long l, VillagerData object) {
        VillagerDataObjectsData villagerDataObjectsData = villagerDataObjectsData2;
        VillagerDataObjectsData villagerDataObjectsData2 = object;
        Object object2 = object = villagerDataObjectsData;
        object2.longValue = l;
        object2.VillagerData = villagerDataObjectsData2;
    }

    public VillagerData getclass_3850() {
        long l = longValue_1 ^ 0x75F347B9350L;
        VillagerDataObjectsData villagerDataObjectsData = this;
        return villagerDataObjectsData.VillagerData;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{VillagerDataObjectsData.class, "\u0526;\u01b5", "longValue", "VillagerData"}, this);
    }

    public long getLong() {
        long l = longValue_1 ^ 0x59933C39F272L;
        return this.longValue;
    }

    @Override
    public final boolean equals(Object object) {
        VillagerDataObjectsData villagerDataObjectsData = object2;
        Object object2 = object;
        object = villagerDataObjectsData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{VillagerDataObjectsData.class, "\u0526;\u01b5", "longValue", "VillagerData"}, object, object2);
    }

    static {
        VillagerDataObjectsData.doVoid_451();
    }

    private static int calcInt_496(long l, long l2) {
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
            case 0 -> 7;
            case 1 -> 18;
            case 2 -> 10;
            case 3 -> 23;
            case 4 -> 59;
            case 5 -> 46;
            case 6 -> 52;
            case 7 -> 55;
            case 8 -> 15;
            case 9 -> 45;
            case 10 -> 54;
            case 11 -> 47;
            case 12 -> 1;
            case 13 -> 43;
            case 14 -> 36;
            case 15 -> 51;
            case 16 -> 6;
            case 17 -> 56;
            case 18 -> 28;
            case 19 -> 63;
            case 20 -> 26;
            case 21 -> 22;
            case 22 -> 61;
            case 23 -> 2;
            case 24 -> 62;
            case 25 -> 0;
            case 26 -> 9;
            case 27 -> 44;
            case 28 -> 3;
            case 29 -> 38;
            case 30 -> 5;
            case 31 -> 42;
            case 32 -> 29;
            case 33 -> 35;
            case 34 -> 21;
            case 35 -> 19;
            case 36 -> 57;
            case 37 -> 37;
            case 38 -> 4;
            case 39 -> 17;
            case 40 -> 33;
            case 41 -> 13;
            case 42 -> 8;
            case 43 -> 34;
            case 44 -> 49;
            case 45 -> 27;
            case 46 -> 58;
            case 47 -> 25;
            case 48 -> 30;
            case 49 -> 39;
            case 50 -> 60;
            case 51 -> 12;
            case 52 -> 32;
            case 53 -> 41;
            case 54 -> 31;
            case 55 -> 11;
            case 56 -> 50;
            case 57 -> 14;
            case 58 -> 24;
            case 59 -> 16;
            case 60 -> 20;
            case 61 -> 40;
            case 62 -> 53;
            default -> 48;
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
        VillagerDataObjectsData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_451() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\n\u0000\nh*M\u0016\u001a\b40Y\u0006\u0019C%4Q\u0000\u001c\u0019h1U\u0015\u001eC\u017a";
        objectArray[1] = Long.TYPE;
        VillagerDataObjectsData.listOfString[1] = "java/lang/Long";
        objectArray[2] = "\bh\u0012\u0005?(\bh\u0005Y3'\u0012#\u0005G32\u0015RU\u0013gq";
        objectArray[3] = ">\b\nkqv5\u0007\u001b$\u0010x>\f\u001f~";
        objectArray[4] = "c\u0017r1EqfHq_\u055a\u0018a\u0017\"?J#8Jwn";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "ym^\u0004A\u000b|2]j\u01cdb{9D\u0007\u001fX/+]T";
    }

    private static Class calcClass_398(long l, long l2) {
        Class<?> clazz = null;
        int n = VillagerDataObjectsData.calcInt_496(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            VillagerDataObjectsData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1194(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1195(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1196(long l, long l2) {
        int n = VillagerDataObjectsData.calcInt_496(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = VillagerDataObjectsData.calcClass_398(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = VillagerDataObjectsData.calcClass_398(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = VillagerDataObjectsData.calcField_1194(clazz3, string2, clazz2)) != null) {
                    VillagerDataObjectsData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = VillagerDataObjectsData.calcField_1195(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        VillagerDataObjectsData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = VillagerDataObjectsData.calcClass_398(258797860338610L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1194(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1195(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1196(long l, long l2) {
        int n = VillagerDataObjectsData.calcInt_496(l, l2);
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
                clazz3 = VillagerDataObjectsData.calcClass_398(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = VillagerDataObjectsData.calcClass_398(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = VillagerDataObjectsData.calcMethod_1194(clazz, string, clazz2, n2, classArray2)) != null) {
                        VillagerDataObjectsData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = VillagerDataObjectsData.calcClass_398(258797860338610L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = VillagerDataObjectsData.calcMethod_1195(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        VillagerDataObjectsData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = VillagerDataObjectsData.calcClass_398(258797860338610L, 0L);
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

    private static MethodHandle calcMethodHandle_398(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ea' || c == '\u00f2' || c == 'h' || c == '\u00ee') {
                field = VillagerDataObjectsData.calcField_1196(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ea' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'h' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = VillagerDataObjectsData.calcMethod_1196(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'W' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_509(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = VillagerDataObjectsData.calcMethodHandle_398(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_558(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VillagerDataObjectsData.class, "calcObject_509", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

