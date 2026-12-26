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
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.InputBuilderUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.logging.output.FileOutput;
import org.rusherhack.local.LocalAccess;

public final class FileOutputUtil
extends FileOutput {
    private static final long longValue = VectorUtil.calcUtil3_2(-8286865850815145506L, 5560366497674266518L, MethodHandles.lookup().lookupClass()).calcLong_10(211299580865345L);
    private static final Object[] listOfObject = new Object[4];
    private static final String[] listOfString = new String[4];

    public FileOutputUtil(InputBuilderUtil inputBuilderUtil, Path object) {
        FileOutputUtil fileOutputUtil = object2;
        Object object2 = object;
        object = fileOutputUtil;
        ((FileOutput)object)((Path)object2);
    }

    @Override
    public SimpleDateFormat getTimestampFormat() {
        long l = longValue ^ 0x5E1DFA682642L;
        return InputBuilderUtil.CONST_1714;
    }

    static {
        FileOutputUtil.doVoid_426();
    }

    private static int calcInt_464(long l, long l2) {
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
            case 0 -> 40;
            case 1 -> 36;
            case 2 -> 43;
            case 3 -> 48;
            case 4 -> 11;
            case 5 -> 57;
            case 6 -> 42;
            case 7 -> 27;
            case 8 -> 59;
            case 9 -> 61;
            case 10 -> 53;
            case 11 -> 38;
            case 12 -> 18;
            case 13 -> 37;
            case 14 -> 9;
            case 15 -> 41;
            case 16 -> 1;
            case 17 -> 2;
            case 18 -> 50;
            case 19 -> 14;
            case 20 -> 44;
            case 21 -> 55;
            case 22 -> 0;
            case 23 -> 34;
            case 24 -> 16;
            case 25 -> 7;
            case 26 -> 39;
            case 27 -> 4;
            case 28 -> 25;
            case 29 -> 63;
            case 30 -> 24;
            case 31 -> 58;
            case 32 -> 26;
            case 33 -> 33;
            case 34 -> 35;
            case 35 -> 56;
            case 36 -> 32;
            case 37 -> 62;
            case 38 -> 22;
            case 39 -> 52;
            case 40 -> 20;
            case 41 -> 47;
            case 42 -> 3;
            case 43 -> 30;
            case 44 -> 49;
            case 45 -> 10;
            case 46 -> 8;
            case 47 -> 15;
            case 48 -> 21;
            case 49 -> 6;
            case 50 -> 45;
            case 51 -> 23;
            case 52 -> 31;
            case 53 -> 28;
            case 54 -> 19;
            case 55 -> 12;
            case 56 -> 60;
            case 57 -> 13;
            case 58 -> 54;
            case 59 -> 17;
            case 60 -> 46;
            case 61 -> 29;
            case 62 -> 51;
            default -> 5;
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
        FileOutputUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_426() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001b8z\u000fc\u000b\u0007\"xSy\u001f\u0017!3B}\u0017\u0011$i\u000fx\u0013\u0004&3\u0157";
        objectArray[1] = "Xb>\u0018_.W{<W\"3_s$\u001c5;Ff\u000e\u0016\u00037Sw";
        objectArray[2] = "\u00009\u0005^<\u0006\u000b6\u0014\u0011]\b\u0000=\u0010K";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "C\u000f\u0013gDXB\u0003M\r\u04a3h_\u0015\u0010=\u001aQV\u000e\u0013";
    }

    private static Class calcClass_377(long l, long l2) {
        Class<?> clazz = null;
        int n = FileOutputUtil.calcInt_464(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            FileOutputUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1131(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1132(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1133(long l, long l2) {
        int n = FileOutputUtil.calcInt_464(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = FileOutputUtil.calcClass_377(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FileOutputUtil.calcClass_377(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FileOutputUtil.calcField_1131(clazz3, string2, clazz2)) != null) {
                    FileOutputUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FileOutputUtil.calcField_1132(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FileOutputUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FileOutputUtil.calcClass_377(155104246097186L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1131(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1132(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1133(long l, long l2) {
        int n = FileOutputUtil.calcInt_464(l, l2);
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
                clazz3 = FileOutputUtil.calcClass_377(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FileOutputUtil.calcClass_377(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FileOutputUtil.calcMethod_1131(clazz, string, clazz2, n2, classArray2)) != null) {
                        FileOutputUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FileOutputUtil.calcClass_377(155104246097186L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FileOutputUtil.calcMethod_1132(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FileOutputUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FileOutputUtil.calcClass_377(155104246097186L, 0L);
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

    private static MethodHandle calcMethodHandle_377(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'y' || c == '\u00e6' || c == 'W' || c == '\u00d1') {
                field = FileOutputUtil.calcField_1133(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'y' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'W' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = FileOutputUtil.calcMethod_1133(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'k' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_477(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = FileOutputUtil.calcMethodHandle_377(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_520(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FileOutputUtil.class, "calcObject_477", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

