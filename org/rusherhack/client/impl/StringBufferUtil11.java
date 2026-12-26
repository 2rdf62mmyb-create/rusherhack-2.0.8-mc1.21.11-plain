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

public final class StringBufferUtil11 {
    public static final /* synthetic */ int[] CONST_2137;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(7288166994859798914L, -1523241149802734676L, MethodHandles.lookup().lookupClass()).calcLong_10(157806133607054L) ^ 0x2B80308B02B1L;
        listOfObject = new Object[11];
        listOfString = new String[11];
        StringBufferUtil11.doVoid_588();
        CONST_2137 = new int[Stage.values().length];
        try {
            StringBufferUtil11.CONST_2137[Stage.PRE.ordinal()] = 3 >> 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil11.CONST_2137[Stage.POST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_690(long l, long l2) {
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
            case 1 -> 58;
            case 2 -> 8;
            case 3 -> 60;
            case 4 -> 32;
            case 5 -> 6;
            case 6 -> 22;
            case 7 -> 43;
            case 8 -> 62;
            case 9 -> 25;
            case 10 -> 35;
            case 11 -> 51;
            case 12 -> 50;
            case 13 -> 1;
            case 14 -> 47;
            case 15 -> 17;
            case 16 -> 41;
            case 17 -> 46;
            case 18 -> 31;
            case 19 -> 16;
            case 20 -> 36;
            case 21 -> 15;
            case 22 -> 38;
            case 23 -> 61;
            case 24 -> 55;
            case 25 -> 44;
            case 26 -> 54;
            case 27 -> 57;
            case 28 -> 11;
            case 29 -> 0;
            case 30 -> 14;
            case 31 -> 21;
            case 32 -> 56;
            case 33 -> 30;
            case 34 -> 3;
            case 35 -> 13;
            case 36 -> 19;
            case 37 -> 45;
            case 38 -> 42;
            case 39 -> 39;
            case 40 -> 52;
            case 41 -> 12;
            case 42 -> 23;
            case 43 -> 2;
            case 44 -> 29;
            case 45 -> 49;
            case 46 -> 40;
            case 47 -> 18;
            case 48 -> 5;
            case 49 -> 33;
            case 50 -> 53;
            case 51 -> 28;
            case 52 -> 27;
            case 53 -> 10;
            case 54 -> 59;
            case 55 -> 20;
            case 56 -> 34;
            case 57 -> 4;
            case 58 -> 48;
            case 59 -> 37;
            case 60 -> 63;
            case 61 -> 24;
            case 62 -> 26;
            default -> 9;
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
        StringBufferUtil11.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_588() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "$\\4RQ|8F6\u000eKh(E}\u001fL{.\u00006\nFg?\u0000 \bBn.\u0000\u0000\bBn.";
        objectArray[1] = Integer.TYPE;
        StringBufferUtil11.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "T4\u007f\u000f+m}\rc\u0015)1g\u0019s\u0016b `\nuS)5j\u0016dS?7n\u001fuS\u001f7n\u001fuF";
        objectArray[3] = " qK\u00053`<kIY)t,h\u0002H-|*mX\u0005(x?o\u0002\u01df";
        objectArray[4] = "w%";
        objectArray[5] = "#NK\u000f!\u001d(AZ@@\u0013#J^\u001a";
        objectArray[6] = "F\u0001EcW%\u0015\u001dV\\D#K\u001eI':sB\u0019\u00148E)\u001e\u0019Z\\";
        objectArray[7] = "d,[R\u000b.1jMJy\u04e6^nPE\u001f\u007f.9\u0017Y\u0013";
        objectArray[8] = "\u0017\u0003\u007f\u007fH\u0000D\u001fl@}53aw\"DP\u0013\u000e$>W";
        objectArray[9] = "qV4%_h\"J'\u001aU}tU3sV\u0007!_>aJy\u007fJ)s2";
        Object[] objectArray2 = objectArray;
        objectArray[10] = ")!\u0019pp\u007fz=\nOEW\u001b\u001fx&\u007fq\u007f.\u0017ucb";
    }

    private static Class calcClass_518(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil11.calcInt_690(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil11.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1554(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1555(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1556(long l, long l2) {
        int n = StringBufferUtil11.calcInt_690(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil11.calcClass_518(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil11.calcClass_518(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil11.calcField_1554(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil11.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil11.calcField_1555(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil11.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil11.calcClass_518(421062659592710L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1554(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1555(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1556(long l, long l2) {
        int n = StringBufferUtil11.calcInt_690(l, l2);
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
                clazz3 = StringBufferUtil11.calcClass_518(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil11.calcClass_518(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil11.calcMethod_1554(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil11.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil11.calcClass_518(421062659592710L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil11.calcMethod_1555(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil11.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil11.calcClass_518(421062659592710L, 0L);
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

    private static MethodHandle calcMethodHandle_518(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f9' || c == '\u00ca' || c == 'S' || c == 'B') {
                field = StringBufferUtil11.calcField_1556(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ca' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'S' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil11.calcMethod_1556(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'D' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_688(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil11.calcMethodHandle_518(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_773(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil11.class, "calcObject_688", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

