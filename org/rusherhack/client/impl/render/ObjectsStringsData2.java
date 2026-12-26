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
import org.rusherhack.local.LocalAccess;

public final class ObjectsStringsData2
extends Record {
    private final int intValue;
    private final int intValue_1;
    private static final long longValue = VectorUtil.calcUtil3_2(3570775166633628099L, 1399129544168552082L, MethodHandles.lookup().lookupClass()).calcLong_10(131442478075217L);
    private static final Object[] listOfObject = new Object[5];
    private static final String[] listOfString = new String[5];

    @Override
    public final boolean equals(Object object) {
        ObjectsStringsData2 objectsStringsData2 = object2;
        Object object2 = object;
        object = objectsStringsData2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ObjectsStringsData2.class, "\u0411;\u022d", "intValue_1", "intValue"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ObjectsStringsData2.class, "\u0411;\u022d", "intValue_1", "intValue"}, this);
    }

    private ObjectsStringsData2(int n, int n2) {
        ObjectsStringsData2 objectsStringsData2;
        int n3 = n2;
        ObjectsStringsData2 objectsStringsData22 = objectsStringsData2 = this;
        objectsStringsData22.intValue_1 = n;
        objectsStringsData22.intValue = n3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ObjectsStringsData2.class, "\u0411;\u022d", "intValue_1", "intValue"}, this);
    }

    public int getInt_36() {
        long l = longValue ^ 0x35140B981796L;
        return this.intValue;
    }

    public int getInt_37() {
        long l = longValue ^ 0x5F68456BA4F6L;
        return this.intValue_1;
    }

    static {
        ObjectsStringsData2.doVoid_304();
    }

    private static int calcInt_318(long l, long l2) {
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
            case 0 -> 26;
            case 1 -> 24;
            case 2 -> 8;
            case 3 -> 25;
            case 4 -> 34;
            case 5 -> 63;
            case 6 -> 29;
            case 7 -> 39;
            case 8 -> 22;
            case 9 -> 55;
            case 10 -> 49;
            case 11 -> 20;
            case 12 -> 14;
            case 13 -> 7;
            case 14 -> 47;
            case 15 -> 19;
            case 16 -> 40;
            case 17 -> 17;
            case 18 -> 57;
            case 19 -> 60;
            case 20 -> 27;
            case 21 -> 5;
            case 22 -> 52;
            case 23 -> 10;
            case 24 -> 1;
            case 25 -> 15;
            case 26 -> 38;
            case 27 -> 37;
            case 28 -> 28;
            case 29 -> 2;
            case 30 -> 42;
            case 31 -> 35;
            case 32 -> 32;
            case 33 -> 18;
            case 34 -> 59;
            case 35 -> 51;
            case 36 -> 0;
            case 37 -> 23;
            case 38 -> 61;
            case 39 -> 9;
            case 40 -> 12;
            case 41 -> 45;
            case 42 -> 44;
            case 43 -> 50;
            case 44 -> 36;
            case 45 -> 4;
            case 46 -> 33;
            case 47 -> 41;
            case 48 -> 31;
            case 49 -> 30;
            case 50 -> 48;
            case 51 -> 53;
            case 52 -> 46;
            case 53 -> 16;
            case 54 -> 54;
            case 55 -> 62;
            case 56 -> 21;
            case 57 -> 13;
            case 58 -> 58;
            case 59 -> 56;
            case 60 -> 11;
            case 61 -> 3;
            case 62 -> 43;
            default -> 6;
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
        ObjectsStringsData2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_304() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "h\u0007u4\t\u001dt\u001dwh\u0013\td\u001e<y\u0017\u0001b\u001bf4\u0012\u0005w\u0019<h\u001e\u0006c\u0010`4\u01e2";
        objectArray[1] = Integer.TYPE;
        ObjectsStringsData2.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "YIy_6-RFh\u0010W#YMlJ";
        objectArray[3] = "\b\u001f'\u0005\u0017>Q\flu\u047fF\u001f\u000bi\u000f\u0004,\u0011\u0007+";
        Object[] objectArray2 = objectArray;
        objectArray[4] = "\u0017v<jM\u0016New\u001a\u0219n\u0000br`^\u0004\u000en0";
    }

    private static Class calcClass_280(long l, long l2) {
        Class<?> clazz = null;
        int n = ObjectsStringsData2.calcInt_318(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ObjectsStringsData2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_840(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_841(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_842(long l, long l2) {
        int n = ObjectsStringsData2.calcInt_318(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ObjectsStringsData2.calcClass_280(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ObjectsStringsData2.calcClass_280(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ObjectsStringsData2.calcField_840(clazz3, string2, clazz2)) != null) {
                    ObjectsStringsData2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ObjectsStringsData2.calcField_841(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ObjectsStringsData2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ObjectsStringsData2.calcClass_280(188004802667117L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_840(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_841(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_842(long l, long l2) {
        int n = ObjectsStringsData2.calcInt_318(l, l2);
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
                clazz3 = ObjectsStringsData2.calcClass_280(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ObjectsStringsData2.calcClass_280(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ObjectsStringsData2.calcMethod_840(clazz, string, clazz2, n2, classArray2)) != null) {
                        ObjectsStringsData2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ObjectsStringsData2.calcClass_280(188004802667117L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ObjectsStringsData2.calcMethod_841(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ObjectsStringsData2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ObjectsStringsData2.calcClass_280(188004802667117L, 0L);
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

    private static MethodHandle calcMethodHandle_280(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'X' || c == '\u00d2' || c == '\u00ba' || c == '\u00ea') {
                field = ObjectsStringsData2.calcField_842(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'X' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ba' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ObjectsStringsData2.calcMethod_842(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'g' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ce' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_343(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ObjectsStringsData2.calcMethodHandle_280(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_363(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ObjectsStringsData2.class, "calcObject_343", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

