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
import org.rusherhack.client.impl.render.ObjectsData3;
import org.rusherhack.local.LocalAccess;

public final class ListObjectsData
extends Record {
    private final double doubleValue;
    private final double doubleValue_1;
    private final double doubleValue_2;
    private final double doubleValue_3;
    private final List<ObjectsData3> list;
    private final double doubleValue_4;
    private static final long longValue = VectorUtil.calcUtil3_2(-2530086043326776011L, -4557687186347353251L, MethodHandles.lookup().lookupClass()).calcLong_10(217551777230485L);
    private static final Object[] listOfObject = new Object[10];
    private static final String[] listOfString = new String[10];

    public double getDouble_6() {
        long l = longValue ^ 0x37C0DD7D3DB3L;
        return this.doubleValue;
    }

    public double getDouble_7() {
        long l = longValue ^ 0x728B4010AD46L;
        return this.doubleValue_4;
    }

    public List<ObjectsData3> getList() {
        long l = longValue ^ 0x53F0A1E3C83EL;
        return this.list;
    }

    public double getDouble_8() {
        long l = longValue ^ 0x172B58DA1A82L;
        return this.doubleValue_1;
    }

    @Override
    public final boolean equals(Object object) {
        ListObjectsData listObjectsData = object2;
        Object object2 = object;
        object = listObjectsData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ListObjectsData.class, "\u025d;\u043d;\u0502;\u0545;\u01b7;\u03ae", "list", "doubleValue_1", "doubleValue", "doubleValue_2", "doubleValue_3", "doubleValue_4"}, object, object2);
    }

    private ListObjectsData(List<ObjectsData3> object, double d, double d2, double d3, double d4, double d5) {
        ListObjectsData listObjectsData = object2;
        Object object2 = object;
        Object object3 = object = listObjectsData;
        Object object4 = object;
        Object object5 = object;
        ((Record)object)();
        ((ListObjectsData)object5).list = object2;
        ((ListObjectsData)object5).doubleValue_1 = d;
        ((ListObjectsData)object4).doubleValue = d2;
        ((ListObjectsData)object4).doubleValue_2 = d3;
        ((ListObjectsData)object3).doubleValue_3 = d4;
        ((ListObjectsData)object3).doubleValue_4 = d5;
    }

    public double getDouble_9() {
        long l = longValue ^ 0x65CCFB82F41BL;
        return this.doubleValue_3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ListObjectsData.class, "\u025d;\u043d;\u0502;\u0545;\u01b7;\u03ae", "list", "doubleValue_1", "doubleValue", "doubleValue_2", "doubleValue_3", "doubleValue_4"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ListObjectsData.class, "\u025d;\u043d;\u0502;\u0545;\u01b7;\u03ae", "list", "doubleValue_1", "doubleValue", "doubleValue_2", "doubleValue_3", "doubleValue_4"}, this);
    }

    public double getDouble_10() {
        long l = longValue ^ 0x750465AA401BL;
        return this.doubleValue_2;
    }

    static {
        ListObjectsData.doVoid_309();
    }

    private static int calcInt_322(long l, long l2) {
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
            case 0 -> 4;
            case 1 -> 36;
            case 2 -> 60;
            case 3 -> 35;
            case 4 -> 56;
            case 5 -> 26;
            case 6 -> 41;
            case 7 -> 44;
            case 8 -> 31;
            case 9 -> 33;
            case 10 -> 32;
            case 11 -> 34;
            case 12 -> 38;
            case 13 -> 28;
            case 14 -> 8;
            case 15 -> 13;
            case 16 -> 14;
            case 17 -> 42;
            case 18 -> 63;
            case 19 -> 7;
            case 20 -> 30;
            case 21 -> 20;
            case 22 -> 55;
            case 23 -> 3;
            case 24 -> 59;
            case 25 -> 22;
            case 26 -> 15;
            case 27 -> 61;
            case 28 -> 62;
            case 29 -> 19;
            case 30 -> 49;
            case 31 -> 37;
            case 32 -> 40;
            case 33 -> 11;
            case 34 -> 27;
            case 35 -> 58;
            case 36 -> 2;
            case 37 -> 52;
            case 38 -> 23;
            case 39 -> 29;
            case 40 -> 6;
            case 41 -> 47;
            case 42 -> 12;
            case 43 -> 43;
            case 44 -> 21;
            case 45 -> 1;
            case 46 -> 24;
            case 47 -> 5;
            case 48 -> 39;
            case 49 -> 17;
            case 50 -> 25;
            case 51 -> 54;
            case 52 -> 16;
            case 53 -> 45;
            case 54 -> 18;
            case 55 -> 48;
            case 56 -> 50;
            case 57 -> 46;
            case 58 -> 57;
            case 59 -> 10;
            case 60 -> 9;
            case 61 -> 51;
            case 62 -> 53;
            default -> 0;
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
        ListObjectsData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_309() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "vj}\u0003\u0016Zjp\u007f_\fNzs4N\bF|vn\u0003\rBit4_\u0001A}}h\u0003\u019b";
        objectArray[1] = Double.TYPE;
        ListObjectsData.listOfString[1] = "java/lang/Double";
        objectArray[2] = "]A\u0017ta CI\r;\u0003<DT";
        objectArray[3] = "Tk~HL(_do\u0007-&Tok]";
        objectArray[4] = "\u0007\u000f\u0010F.\u0007\u000b\u0011 \u0411\u0016E\\\u001f\u001cBwE\u000e\r\u001d";
        objectArray[5] = "8\"@R8E4<p\u0265\u0000\u0007=g\r[?Wl:\b";
        objectArray[6] = "Y23Y\u0006WU,\u0003\u039d>\u0015\u0002\"?]_\u0015P0>";
        objectArray[7] = "\u0012\u00181'oX\u001e\u0006\u0001\u01faW\u001aI\b=#6\u001a\u001b\u001a<";
        objectArray[8] = "&(\u000eTk}*6>\u053cS?}8\u0002P2?/*\u0003";
        Object[] objectArray2 = objectArray;
        objectArray[9] = "A*\u0017]\u0002\u0006M4'\u0572:D\u001a:\u001bY[DH(\u001a";
    }

    private static Class calcClass_284(long l, long l2) {
        Class<?> clazz = null;
        int n = ListObjectsData.calcInt_322(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListObjectsData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_852(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_853(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_854(long l, long l2) {
        int n = ListObjectsData.calcInt_322(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ListObjectsData.calcClass_284(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListObjectsData.calcClass_284(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListObjectsData.calcField_852(clazz3, string2, clazz2)) != null) {
                    ListObjectsData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListObjectsData.calcField_853(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListObjectsData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListObjectsData.calcClass_284(279209935794500L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_852(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_853(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_854(long l, long l2) {
        int n = ListObjectsData.calcInt_322(l, l2);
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
                clazz3 = ListObjectsData.calcClass_284(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListObjectsData.calcClass_284(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListObjectsData.calcMethod_852(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListObjectsData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListObjectsData.calcClass_284(279209935794500L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListObjectsData.calcMethod_853(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListObjectsData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListObjectsData.calcClass_284(279209935794500L, 0L);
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

    private static MethodHandle calcMethodHandle_284(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ba' || c == '\u00cb' || c == '\u00db' || c == 'y') {
                field = ListObjectsData.calcField_854(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00cb' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00db' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListObjectsData.calcMethod_854(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'u' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ff' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_349(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListObjectsData.calcMethodHandle_284(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_369(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListObjectsData.class, "calcObject_349", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

