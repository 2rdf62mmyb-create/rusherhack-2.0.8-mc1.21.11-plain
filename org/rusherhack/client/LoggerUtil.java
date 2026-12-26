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
import java.nio.file.Path;
import org.rusherhack.client.CopyOnWriteArrayListUtil;
import org.rusherhack.client.VoidUtil2;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.local.LocalAccess;

public final class LoggerUtil
extends Logger {
    private static final long longValue = VectorUtil.calcUtil3_2(3147506587964703634L, 934572034408185257L, MethodHandles.lookup().lookupClass()).calcLong_10(4531978046934L);
    private static final Object[] listOfObject = new Object[6];
    private static final String[] listOfString = new String[6];

    public LoggerUtil(String string, ILogger iLogger, Path object) {
        long l = longValue ^ 0x45A2A0ED5E49L;
        LoggerUtil loggerUtil = object2;
        Object object2 = object;
        object = loggerUtil;
        ILogger iLogger2 = iLogger;
        ((Logger)object)(string, iLogger2, (Path)object2);
        if (iLogger2 == null) {
            ((Logger)object).outputs.add(new VoidUtil2((Logger)object));
            ((Logger)object).outputs.add(new CopyOnWriteArrayListUtil());
        }
    }

    static {
        LoggerUtil.doVoid_1096();
    }

    private static int calcInt_1369(long l, long l2) {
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
            case 0 -> 11;
            case 1 -> 55;
            case 2 -> 3;
            case 3 -> 42;
            case 4 -> 33;
            case 5 -> 27;
            case 6 -> 38;
            case 7 -> 49;
            case 8 -> 9;
            case 9 -> 29;
            case 10 -> 46;
            case 11 -> 28;
            case 12 -> 48;
            case 13 -> 54;
            case 14 -> 37;
            case 15 -> 2;
            case 16 -> 36;
            case 17 -> 10;
            case 18 -> 43;
            case 19 -> 20;
            case 20 -> 14;
            case 21 -> 41;
            case 22 -> 25;
            case 23 -> 6;
            case 24 -> 18;
            case 25 -> 53;
            case 26 -> 60;
            case 27 -> 39;
            case 28 -> 45;
            case 29 -> 1;
            case 30 -> 44;
            case 31 -> 35;
            case 32 -> 5;
            case 33 -> 24;
            case 34 -> 4;
            case 35 -> 50;
            case 36 -> 57;
            case 37 -> 16;
            case 38 -> 15;
            case 39 -> 26;
            case 40 -> 59;
            case 41 -> 51;
            case 42 -> 58;
            case 43 -> 8;
            case 44 -> 63;
            case 45 -> 7;
            case 46 -> 34;
            case 47 -> 62;
            case 48 -> 13;
            case 49 -> 32;
            case 50 -> 40;
            case 51 -> 19;
            case 52 -> 31;
            case 53 -> 61;
            case 54 -> 23;
            case 55 -> 0;
            case 56 -> 17;
            case 57 -> 12;
            case 58 -> 22;
            case 59 -> 21;
            case 60 -> 52;
            case 61 -> 30;
            case 62 -> 56;
            default -> 47;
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
        LoggerUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1096() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "32\u0006YOQ-:\u001c\u0016-M*'";
        objectArray[1] = "\fh-1v\r\u0007g<~\u0017\u0003\fl8$";
        objectArray[2] = Boolean.TYPE;
        LoggerUtil.listOfString[2] = "java/lang/Boolean";
        objectArray[3] = "\b\u0006T%:_\u0014\u001cVy K\u0004\u001f\u001dh'X\u0002Z_d/M\u000e\u001aT%\u0004E\u0000\u0013Vy";
        objectArray[4] = "v\n\b2[nv\u0012\u000b05q1\u001cJ/ImL\u000eRb_n|\r\u0003.";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "\u0014p\u0012\fuM\u0017!^fd\u0011\u0016\u0010\u001b\rc\rA*\u001eYi\u0002z)M\u001bvD\u0014kX\ri}";
    }

    private static Class calcClass_983(long l, long l2) {
        Class<?> clazz = null;
        int n = LoggerUtil.calcInt_1369(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            LoggerUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2949(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2950(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2951(long l, long l2) {
        int n = LoggerUtil.calcInt_1369(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = LoggerUtil.calcClass_983(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = LoggerUtil.calcClass_983(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = LoggerUtil.calcField_2949(clazz3, string2, clazz2)) != null) {
                    LoggerUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = LoggerUtil.calcField_2950(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        LoggerUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = LoggerUtil.calcClass_983(136660756790660L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2949(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2950(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2951(long l, long l2) {
        int n = LoggerUtil.calcInt_1369(l, l2);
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
                clazz3 = LoggerUtil.calcClass_983(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = LoggerUtil.calcClass_983(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = LoggerUtil.calcMethod_2949(clazz, string, clazz2, n2, classArray2)) != null) {
                        LoggerUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = LoggerUtil.calcClass_983(136660756790660L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = LoggerUtil.calcMethod_2950(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        LoggerUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = LoggerUtil.calcClass_983(136660756790660L, 0L);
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

    private static MethodHandle calcMethodHandle_983(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'j' || c == '\u00c1' || c == '\u00d3' || c == '\u00f0') {
                field = LoggerUtil.calcField_2951(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'j' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = LoggerUtil.calcMethod_2951(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'b' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1387(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = LoggerUtil.calcMethodHandle_983(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1583(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LoggerUtil.class, "calcObject_1387", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

