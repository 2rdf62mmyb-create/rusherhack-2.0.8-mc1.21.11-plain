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

public final class ObjectsData2
extends Record {
    private final ObjectsData objectsData;
    private final int intValue;
    private final double doubleValue;
    private final double doubleValue_1;
    private static final long longValue = VectorUtil.calcUtil3_2(3360683224694966233L, 3241826180811441491L, MethodHandles.lookup().lookupClass()).calcLong_10(243220945726249L);
    private static final Object[] listOfObject = new Object[9];
    private static final String[] listOfString = new String[9];

    private ObjectsData2(ObjectsData objectsData, double d, double d2, int n) {
        ObjectsData2 objectsData2;
        int n2 = n;
        ObjectsData2 objectsData22 = objectsData2 = this;
        ObjectsData2 objectsData23 = objectsData2;
        objectsData23.objectsData = objectsData;
        objectsData23.doubleValue = d;
        objectsData22.doubleValue_1 = d2;
        objectsData22.intValue = n2;
    }

    public double getDouble_16() {
        long l = longValue ^ 0x386C17F99597L;
        return this.doubleValue;
    }

    public ObjectsData getObjectsData() {
        long l = longValue ^ 0x3B24EB7B7530L;
        return this.objectsData;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ObjectsData2.class, "Z;\u044e;\u0460;\u028f", "objectsData", "doubleValue", "doubleValue_1", "intValue"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        ObjectsData2 objectsData2 = object2;
        Object object2 = object;
        object = objectsData2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ObjectsData2.class, "Z;\u044e;\u0460;\u028f", "objectsData", "doubleValue", "doubleValue_1", "intValue"}, object, object2);
    }

    public double getDouble_17() {
        long l = longValue ^ 0x26A459F71955L;
        return this.doubleValue_1;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ObjectsData2.class, "Z;\u044e;\u0460;\u028f", "objectsData", "doubleValue", "doubleValue_1", "intValue"}, this);
    }

    public int getInt_48() {
        long l = longValue ^ 0x6BF5F53AB1B3L;
        return this.intValue;
    }

    static {
        ObjectsData2.doVoid_327();
    }

    private static int calcInt_341(long l, long l2) {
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
            case 0 -> 9;
            case 1 -> 8;
            case 2 -> 0;
            case 3 -> 54;
            case 4 -> 27;
            case 5 -> 30;
            case 6 -> 34;
            case 7 -> 39;
            case 8 -> 19;
            case 9 -> 49;
            case 10 -> 62;
            case 11 -> 22;
            case 12 -> 58;
            case 13 -> 53;
            case 14 -> 2;
            case 15 -> 61;
            case 16 -> 1;
            case 17 -> 6;
            case 18 -> 32;
            case 19 -> 28;
            case 20 -> 20;
            case 21 -> 57;
            case 22 -> 48;
            case 23 -> 12;
            case 24 -> 3;
            case 25 -> 4;
            case 26 -> 15;
            case 27 -> 56;
            case 28 -> 17;
            case 29 -> 50;
            case 30 -> 24;
            case 31 -> 37;
            case 32 -> 18;
            case 33 -> 59;
            case 34 -> 5;
            case 35 -> 43;
            case 36 -> 42;
            case 37 -> 51;
            case 38 -> 44;
            case 39 -> 29;
            case 40 -> 36;
            case 41 -> 40;
            case 42 -> 60;
            case 43 -> 55;
            case 44 -> 10;
            case 45 -> 33;
            case 46 -> 35;
            case 47 -> 38;
            case 48 -> 46;
            case 49 -> 45;
            case 50 -> 52;
            case 51 -> 41;
            case 52 -> 14;
            case 53 -> 11;
            case 54 -> 25;
            case 55 -> 26;
            case 56 -> 13;
            case 57 -> 47;
            case 58 -> 63;
            case 59 -> 31;
            case 60 -> 16;
            case 61 -> 23;
            case 62 -> 7;
            default -> 21;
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
        ObjectsData2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_327() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ".f\u00199X\u007f2|\u001beBk\"\u007fPtFc$z\n9Cg1xPeOd%q\f9\u0422";
        objectArray[1] = Integer.TYPE;
        ObjectsData2.listOfString[1] = "java/lang/Integer";
        objectArray[2] = Double.TYPE;
        ObjectsData2.listOfString[2] = "java/lang/Double";
        objectArray[3] = "r[\u001f\u001c;4nA\u001d@! ~BVQ%(xG\f\u001c ,mEV@,/yL\n\u001c\u0276";
        objectArray[4] = " dwP\\K+kf\u001f=E `bE";
        objectArray[5] = "B3vr.LL\"5\u000b\u02d7,Diel>P\u0016!}j";
        objectArray[6] = "el\u00038y)k}@A\u0441Icy\u0001(au%<O-";
        objectArray[7] = "G|'Kz\u007fImd2\u046c\u001fAi%[b#\u0007,k^";
        Object[] objectArray2 = objectArray;
        objectArray[8] = "\u0000\u0005rN5F\u000e\u001417\u0019&\u0005\u0000|W:BOPjF";
    }

    private static Class calcClass_295(long l, long l2) {
        Class<?> clazz = null;
        int n = ObjectsData2.calcInt_341(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ObjectsData2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_885(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_886(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_887(long l, long l2) {
        int n = ObjectsData2.calcInt_341(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ObjectsData2.calcClass_295(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ObjectsData2.calcClass_295(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ObjectsData2.calcField_885(clazz3, string2, clazz2)) != null) {
                    ObjectsData2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ObjectsData2.calcField_886(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ObjectsData2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ObjectsData2.calcClass_295(345660854172201L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_885(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_886(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_887(long l, long l2) {
        int n = ObjectsData2.calcInt_341(l, l2);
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
                clazz3 = ObjectsData2.calcClass_295(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ObjectsData2.calcClass_295(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ObjectsData2.calcMethod_885(clazz, string, clazz2, n2, classArray2)) != null) {
                        ObjectsData2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ObjectsData2.calcClass_295(345660854172201L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ObjectsData2.calcMethod_886(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ObjectsData2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ObjectsData2.calcClass_295(345660854172201L, 0L);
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

    private static MethodHandle calcMethodHandle_295(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fd' || c == '\u00c1' || c == 'P' || c == '\u00a5') {
                field = ObjectsData2.calcField_887(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'P' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ObjectsData2.calcMethod_887(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'A' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cf' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_364(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ObjectsData2.calcMethodHandle_295(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_386(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ObjectsData2.class, "calcObject_364", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

