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

public final class StringBufferUtil20 {
    public static final /* synthetic */ int[] CONST_2975;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(-6310629419369606803L, -569147287885643712L, MethodHandles.lookup().lookupClass()).calcLong_10(254185450979322L) ^ 0x133F20287E15L;
        listOfObject = new Object[11];
        listOfString = new String[11];
        StringBufferUtil20.doVoid_826();
        CONST_2975 = new int[Stage.values().length];
        try {
            StringBufferUtil20.CONST_2975[Stage.PRE.ordinal()] = 2 ^ 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil20.CONST_2975[Stage.POST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_1010(long l, long l2) {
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
            case 0 -> 3;
            case 1 -> 4;
            case 2 -> 14;
            case 3 -> 40;
            case 4 -> 43;
            case 5 -> 0;
            case 6 -> 8;
            case 7 -> 49;
            case 8 -> 46;
            case 9 -> 12;
            case 10 -> 58;
            case 11 -> 15;
            case 12 -> 23;
            case 13 -> 10;
            case 14 -> 5;
            case 15 -> 33;
            case 16 -> 29;
            case 17 -> 51;
            case 18 -> 39;
            case 19 -> 30;
            case 20 -> 55;
            case 21 -> 60;
            case 22 -> 32;
            case 23 -> 18;
            case 24 -> 61;
            case 25 -> 11;
            case 26 -> 6;
            case 27 -> 63;
            case 28 -> 22;
            case 29 -> 50;
            case 30 -> 1;
            case 31 -> 31;
            case 32 -> 36;
            case 33 -> 35;
            case 34 -> 34;
            case 35 -> 28;
            case 36 -> 38;
            case 37 -> 2;
            case 38 -> 27;
            case 39 -> 37;
            case 40 -> 47;
            case 41 -> 52;
            case 42 -> 26;
            case 43 -> 62;
            case 44 -> 59;
            case 45 -> 13;
            case 46 -> 16;
            case 47 -> 24;
            case 48 -> 45;
            case 49 -> 53;
            case 50 -> 41;
            case 51 -> 21;
            case 52 -> 20;
            case 53 -> 7;
            case 54 -> 56;
            case 55 -> 44;
            case 56 -> 19;
            case 57 -> 17;
            case 58 -> 25;
            case 59 -> 9;
            case 60 -> 54;
            case 61 -> 48;
            case 62 -> 42;
            default -> 57;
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
        StringBufferUtil20.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_826() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u00128-\u0018l]\u000e\"/DvI\u001e!dUqZ\u0018d/@{F\td9B\u007fO\u0018d\u0019B\u007fO\u0018";
        objectArray[1] = Integer.TYPE;
        StringBufferUtil20.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "\u001aRh(J\u00113kt2HM)\u007fd1\u0003\\.lbtHI$pst^K ybt~K yba";
        objectArray[3] = "?PB\n\u001ev#J@V\u0004b3I\u000bG\u0000j5LQ\n\u0005n N\u000b\u03cb";
        objectArray[4] = "p8";
        objectArray[5] = "(X\u0013]uw#W\u0002\u0012\u0014y(\\\u0006H";
        objectArray[6] = "C\u0015A<WS\u001b\u0001\nX\u0011\u0000D\u0003]#oPZ\u0007Y$\u0004R\u001a\u0014\nX";
        objectArray[7] = "\u001c\u0004,zl1D\u0010g\u001e\fQ2o>u%oGUfan";
        objectArray[8] = "4\u0011mHW!4\u0013iU2\u01c9\u000eE1C\n b\u0010=\u0011_";
        objectArray[9] = "*'3\u000fr<r3xk-|%-$\u0002.\u0006p|&\u000e5\u007f)4<\tJ";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "e\u0002GC?$=\u0016\f'_Y]56DlobQ\f\u001cx$";
    }

    private static Class calcClass_734(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil20.calcInt_1010(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil20.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2202(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2203(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2204(long l, long l2) {
        int n = StringBufferUtil20.calcInt_1010(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil20.calcClass_734(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil20.calcClass_734(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil20.calcField_2202(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil20.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil20.calcField_2203(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil20.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil20.calcClass_734(421170945391930L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2202(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2203(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2204(long l, long l2) {
        int n = StringBufferUtil20.calcInt_1010(l, l2);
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
                clazz3 = StringBufferUtil20.calcClass_734(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil20.calcClass_734(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil20.calcMethod_2202(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil20.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil20.calcClass_734(421170945391930L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil20.calcMethod_2203(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil20.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil20.calcClass_734(421170945391930L, 0L);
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

    private static MethodHandle calcMethodHandle_734(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f8' || c == '\u00a5' || c == 'y' || c == '\u00cb') {
                field = StringBufferUtil20.calcField_2204(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'y' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil20.calcMethod_2204(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1014(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil20.calcMethodHandle_734(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1152(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil20.class, "calcObject_1014", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

