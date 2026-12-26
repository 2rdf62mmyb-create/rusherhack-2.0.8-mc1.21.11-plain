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

public final class StringBufferUtil33 {
    public static final /* synthetic */ int[] CONST_4014;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(7993443875295011833L, -3769137816925348615L, MethodHandles.lookup().lookupClass()).calcLong_10(275452632541474L) ^ 0x1EE4C520C36AL;
        listOfObject = new Object[11];
        listOfString = new String[11];
        StringBufferUtil33.doVoid_1072();
        CONST_4014 = new int[Stage.values().length];
        try {
            StringBufferUtil33.CONST_4014[Stage.PRE.ordinal()] = 5 >> 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil33.CONST_4014[Stage.POST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_1339(long l, long l2) {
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
            case 0 -> 23;
            case 1 -> 17;
            case 2 -> 49;
            case 3 -> 15;
            case 4 -> 62;
            case 5 -> 30;
            case 6 -> 53;
            case 7 -> 25;
            case 8 -> 29;
            case 9 -> 39;
            case 10 -> 61;
            case 11 -> 63;
            case 12 -> 58;
            case 13 -> 37;
            case 14 -> 55;
            case 15 -> 8;
            case 16 -> 57;
            case 17 -> 26;
            case 18 -> 46;
            case 19 -> 59;
            case 20 -> 7;
            case 21 -> 32;
            case 22 -> 1;
            case 23 -> 40;
            case 24 -> 27;
            case 25 -> 45;
            case 26 -> 43;
            case 27 -> 18;
            case 28 -> 10;
            case 29 -> 33;
            case 30 -> 60;
            case 31 -> 5;
            case 32 -> 47;
            case 33 -> 51;
            case 34 -> 36;
            case 35 -> 19;
            case 36 -> 31;
            case 37 -> 22;
            case 38 -> 28;
            case 39 -> 6;
            case 40 -> 41;
            case 41 -> 4;
            case 42 -> 12;
            case 43 -> 38;
            case 44 -> 14;
            case 45 -> 48;
            case 46 -> 20;
            case 47 -> 56;
            case 48 -> 35;
            case 49 -> 16;
            case 50 -> 42;
            case 51 -> 3;
            case 52 -> 0;
            case 53 -> 9;
            case 54 -> 54;
            case 55 -> 21;
            case 56 -> 24;
            case 57 -> 11;
            case 58 -> 44;
            case 59 -> 34;
            case 60 -> 50;
            case 61 -> 13;
            case 62 -> 2;
            default -> 52;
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
        StringBufferUtil33.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1072() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ")\u001a\u0003N\u001aB5\u0000\u0001\u0012\u0000V%\u0003J\u0003\u0007E#F\u0001\u0016\rY2F\u0017\u0014\tP#F7\u0014\tP#";
        objectArray[1] = Integer.TYPE;
        StringBufferUtil33.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "T\nQ\u0005E-}3M\u001fGqg']\u001c\f``4[YGuj(JYQwn![Yqwn![L";
        objectArray[3] = "I/T9G\u0017U5Ve]\u0003E6\u001dtY\u000bC3G9\\\u000fV1\u001d\u0575";
        objectArray[4] = ">\u001d";
        objectArray[5] = "u\u00135\u0011O?~\u001c$^.1u\u0017 \u0004";
        objectArray[6] = "(\u000eGZ\u0017st\u001eW>\u0006gr\u001aFEx7yVE\u0003\u0004d\u007f\bN>";
        objectArray[7] = ">[\u0001\u0012\u0007\u000ebK\u0011v0)M2S\u001f\u0004\u0017oO\u000f\u000f\u0014";
        objectArray[8] = "$\r\u0005\n\u0013wx\u001d\u0015n\u001bpv\u0005\u000f\u0007\u0018\nh\u0003USCwq]\u0019n";
        objectArray[9] = "\u0010'\u0017Hu\u0013L7\u0007,B)u\u0012{\u0012s\u0002J!\u0006Nc\u0012";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "u8|eXr%~1{c\u03a3Oz?9\u0018v(y{z\u0007";
    }

    private static Class calcClass_959(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil33.calcInt_1339(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil33.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2877(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2878(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2879(long l, long l2) {
        int n = StringBufferUtil33.calcInt_1339(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil33.calcClass_959(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil33.calcClass_959(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil33.calcField_2877(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil33.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil33.calcField_2878(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil33.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil33.calcClass_959(363294341171073L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2877(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2878(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2879(long l, long l2) {
        int n = StringBufferUtil33.calcInt_1339(l, l2);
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
                clazz3 = StringBufferUtil33.calcClass_959(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil33.calcClass_959(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil33.calcMethod_2877(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil33.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil33.calcClass_959(363294341171073L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil33.calcMethod_2878(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil33.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil33.calcClass_959(363294341171073L, 0L);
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

    private static MethodHandle calcMethodHandle_959(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'T' || c == 'o' || c == '\u00c4' || c == 'N') {
                field = StringBufferUtil33.calcField_2879(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'T' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'o' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil33.calcMethod_2879(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1347(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil33.calcMethodHandle_959(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1539(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil33.class, "calcObject_1347", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

