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
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicReference;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class StringAtomicReferenceData
extends Record {
    private final String string;
    private final AtomicReference<Path> atomicReference;
    private final String string_1;
    private static final long longValue = VectorUtil.calcUtil3_2(-2483218509895635428L, 473880501248807069L, MethodHandles.lookup().lookupClass()).calcLong_10(202523357364301L);
    private static final Object[] listOfObject = new Object[7];
    private static final String[] listOfString = new String[7];

    @Override
    public final boolean equals(Object object) {
        StringAtomicReferenceData stringAtomicReferenceData = object2;
        Object object2 = object;
        object = stringAtomicReferenceData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{StringAtomicReferenceData.class, "\u0254;\u0215;\u025d", "atomicReference", "string", "string_1"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{StringAtomicReferenceData.class, "\u0254;\u0215;\u025d", "atomicReference", "string", "string_1"}, this);
    }

    public String getString() {
        long l = longValue ^ 0x372C6C891F2FL;
        return this.string;
    }

    public String getString_2() {
        long l = longValue ^ 0x2E3CAC8E11CEL;
        return this.string_1;
    }

    public StringAtomicReferenceData(AtomicReference<Path> atomicReference, String string, String object) {
        StringAtomicReferenceData stringAtomicReferenceData = object2;
        Object object2 = object;
        Object object3 = object = stringAtomicReferenceData;
        ((Record)object)();
        ((StringAtomicReferenceData)object).atomicReference = atomicReference;
        ((StringAtomicReferenceData)object3).string = string;
        ((StringAtomicReferenceData)object3).string_1 = object2;
    }

    public AtomicReference<Path> getAtomicReference() {
        long l = longValue ^ 0xA9973B6CE16L;
        return this.atomicReference;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{StringAtomicReferenceData.class, "\u0254;\u0215;\u025d", "atomicReference", "string", "string_1"}, this);
    }

    static {
        StringAtomicReferenceData.doVoid_1018();
    }

    private static int calcInt_1272(long l, long l2) {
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
            case 0 -> 53;
            case 1 -> 59;
            case 2 -> 35;
            case 3 -> 34;
            case 4 -> 56;
            case 5 -> 46;
            case 6 -> 42;
            case 7 -> 54;
            case 8 -> 23;
            case 9 -> 63;
            case 10 -> 12;
            case 11 -> 27;
            case 12 -> 0;
            case 13 -> 9;
            case 14 -> 2;
            case 15 -> 49;
            case 16 -> 4;
            case 17 -> 39;
            case 18 -> 47;
            case 19 -> 32;
            case 20 -> 22;
            case 21 -> 13;
            case 22 -> 45;
            case 23 -> 44;
            case 24 -> 28;
            case 25 -> 25;
            case 26 -> 1;
            case 27 -> 20;
            case 28 -> 57;
            case 29 -> 41;
            case 30 -> 36;
            case 31 -> 3;
            case 32 -> 17;
            case 33 -> 11;
            case 34 -> 40;
            case 35 -> 6;
            case 36 -> 7;
            case 37 -> 21;
            case 38 -> 31;
            case 39 -> 8;
            case 40 -> 19;
            case 41 -> 24;
            case 42 -> 30;
            case 43 -> 58;
            case 44 -> 55;
            case 45 -> 15;
            case 46 -> 38;
            case 47 -> 50;
            case 48 -> 26;
            case 49 -> 60;
            case 50 -> 62;
            case 51 -> 52;
            case 52 -> 14;
            case 53 -> 43;
            case 54 -> 51;
            case 55 -> 18;
            case 56 -> 29;
            case 57 -> 48;
            case 58 -> 33;
            case 59 -> 61;
            case 60 -> 5;
            case 61 -> 16;
            case 62 -> 10;
            default -> 37;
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
        StringAtomicReferenceData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1018() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "7\u0017\u0004\u001c{I+\r\u0006@a];\u000eMQeU=\u000b\u0017\u001c`Q(\tM\u053e";
        objectArray[1] = "<@6[qS7O'\u0014\fK$H.]";
        objectArray[2] = "\u0016FI\u0011/h\bNS^br\u0012DJ\u0002sx\u0012S\u0011\u0011ur\u0011N\\^@i\u0013JV\u0013Sx\u001aBM\u0015o~\u0019";
        objectArray[3] = "\u001e97'\u001c3\u00156&h}=\u001e=\"2";
        objectArray[4] = "\r=W\\G=]-V`\u0263S\u001d4E\u0006\rm\u0000gW";
        objectArray[5] = "\u0010\u0011\u0011F\u0010\u0018@\u0001\u0010z\u027cv\u0000\u0018\u0003\u001cZH\u001dK\u0011";
        Object[] objectArray2 = objectArray;
        objectArray[6] = "_ @\u001cZD\u000f0A \u0277*\u00079\u0005\u0019G\u001a\u000e&E\u0011";
    }

    private static Class calcClass_913(long l, long l2) {
        Class<?> clazz = null;
        int n = StringAtomicReferenceData.calcInt_1272(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringAtomicReferenceData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2739(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2740(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2741(long l, long l2) {
        int n = StringAtomicReferenceData.calcInt_1272(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringAtomicReferenceData.calcClass_913(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringAtomicReferenceData.calcClass_913(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringAtomicReferenceData.calcField_2739(clazz3, string2, clazz2)) != null) {
                    StringAtomicReferenceData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringAtomicReferenceData.calcField_2740(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringAtomicReferenceData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringAtomicReferenceData.calcClass_913(268446364705135L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2739(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2740(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2741(long l, long l2) {
        int n = StringAtomicReferenceData.calcInt_1272(l, l2);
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
                clazz3 = StringAtomicReferenceData.calcClass_913(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringAtomicReferenceData.calcClass_913(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringAtomicReferenceData.calcMethod_2739(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringAtomicReferenceData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringAtomicReferenceData.calcClass_913(268446364705135L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringAtomicReferenceData.calcMethod_2740(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringAtomicReferenceData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringAtomicReferenceData.calcClass_913(268446364705135L, 0L);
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

    private static MethodHandle calcMethodHandle_913(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'N' || c == '\u00a4' || c == 'H' || c == 's') {
                field = StringAtomicReferenceData.calcField_2741(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'N' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringAtomicReferenceData.calcMethod_2741(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1276(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringAtomicReferenceData.calcMethodHandle_913(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1458(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringAtomicReferenceData.class, "calcObject_1276", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

