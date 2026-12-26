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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil21 {
    public static final /* synthetic */ int[] CONST_2989;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(-2063308207294387802L, 8055229058103984906L, MethodHandles.lookup().lookupClass()).calcLong_10(255012356068397L) ^ 0x63020C33D58AL;
        listOfObject = new Object[11];
        listOfString = new String[11];
        StringBufferUtil21.doVoid_837();
        CONST_2989 = new int[Stage.values().length];
        try {
            StringBufferUtil21.CONST_2989[Stage.PRE.ordinal()] = 5 >> 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil21.CONST_2989[Stage.POST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_1019(long l, long l2) {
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
            case 1 -> 36;
            case 2 -> 8;
            case 3 -> 53;
            case 4 -> 16;
            case 5 -> 34;
            case 6 -> 47;
            case 7 -> 51;
            case 8 -> 42;
            case 9 -> 28;
            case 10 -> 10;
            case 11 -> 2;
            case 12 -> 31;
            case 13 -> 21;
            case 14 -> 13;
            case 15 -> 40;
            case 16 -> 48;
            case 17 -> 46;
            case 18 -> 19;
            case 19 -> 44;
            case 20 -> 18;
            case 21 -> 25;
            case 22 -> 23;
            case 23 -> 12;
            case 24 -> 41;
            case 25 -> 55;
            case 26 -> 60;
            case 27 -> 58;
            case 28 -> 50;
            case 29 -> 57;
            case 30 -> 17;
            case 31 -> 5;
            case 32 -> 62;
            case 33 -> 27;
            case 34 -> 52;
            case 35 -> 1;
            case 36 -> 43;
            case 37 -> 49;
            case 38 -> 33;
            case 39 -> 63;
            case 40 -> 56;
            case 41 -> 59;
            case 42 -> 14;
            case 43 -> 4;
            case 44 -> 30;
            case 45 -> 20;
            case 46 -> 3;
            case 47 -> 45;
            case 48 -> 32;
            case 49 -> 24;
            case 50 -> 54;
            case 51 -> 35;
            case 52 -> 15;
            case 53 -> 61;
            case 54 -> 7;
            case 55 -> 39;
            case 56 -> 11;
            case 57 -> 38;
            case 58 -> 37;
            case 59 -> 22;
            case 60 -> 29;
            case 61 -> 0;
            case 62 -> 9;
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
        StringBufferUtil21.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_837() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "[h\u0016T 0Gr\u0014\b:$Wq_\u0019>,Qt\u0005T;(Dv_\u0385";
        objectArray[1] = "(H";
        objectArray[2] = "s%\u000f\\\u0011bo?\r\u0000\u000bv\u007f<F\u0011\feyy\r\u0004\u0006yhy\u001b\u0006\u0002pyy;\u0006\u0002py";
        objectArray[3] = Integer.TYPE;
        StringBufferUtil21.listOfString[3] = "java/lang/Integer";
        objectArray[4] = "\u0016I\u0000S8t?p\u001cI:(%d\fJq9\"w\n\u000f:,(k\u001b\u000f,.,b\n\u000f\f.,b\n\u001a";
        objectArray[5] = "z\u0016Te Nq\u0019E*A@z\u0012Ap";
        objectArray[6] = "3\f4*nj`\u0012~/\u001e+c\t9-eU1W#0e(5\\/,\u001e";
        objectArray[7] = "(q\u0011\u0012\"Lzi\u001fx\u057b\"x{\u0000\u0019!\u001b?o\u001e\u0013";
        objectArray[8] = "JP- \u001br\u0019Ng%k\u0015)|]s\n=\u0019Ab \u0014w\u001c";
        objectArray[9] = "(\u001f|\u0006vZ{\u00016\u0003\u0006\u0002k\u0012m\no\u0001\u0011Du\u0002o\u001eq\u0002}\u0006we";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "t=oB\t''#%Gy@\n\u0007C(@y=6o\u0017\u0013gw3";
    }

    private static Class calcClass_743(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil21.calcInt_1019(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil21.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2229(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2230(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2231(long l, long l2) {
        int n = StringBufferUtil21.calcInt_1019(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil21.calcClass_743(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil21.calcClass_743(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil21.calcField_2229(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil21.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil21.calcField_2230(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil21.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil21.calcClass_743(379575907832505L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2229(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2230(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2231(long l, long l2) {
        int n = StringBufferUtil21.calcInt_1019(l, l2);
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
                clazz3 = StringBufferUtil21.calcClass_743(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil21.calcClass_743(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil21.calcMethod_2229(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil21.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil21.calcClass_743(379575907832505L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil21.calcMethod_2230(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil21.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil21.calcClass_743(379575907832505L, 0L);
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

    private static MethodHandle calcMethodHandle_743(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'f' || c == '\u00db' || c == '\u00eb' || c == 'i') {
                field = StringBufferUtil21.calcField_2231(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'f' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00db' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00eb' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil21.calcMethod_2231(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'a' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1028(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil21.calcMethodHandle_743(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1166(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil21.class, "calcObject_1028", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

