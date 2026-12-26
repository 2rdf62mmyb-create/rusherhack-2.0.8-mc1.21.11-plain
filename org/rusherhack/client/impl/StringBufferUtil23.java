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
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil23 {
    public static final /* synthetic */ int[] CONST_3318;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(1646978794281664743L, 143091116173263780L, MethodHandles.lookup().lookupClass()).calcLong_10(269671300896332L) ^ 0x17EFF762EDDBL;
        listOfObject = new Object[14];
        listOfString = new String[14];
        StringBufferUtil23.doVoid_902();
        CONST_3318 = new int[NotificationType.values().length];
        try {
            StringBufferUtil23.CONST_3318[NotificationType.INFO.ordinal()] = 5 >> 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil23.CONST_3318[NotificationType.HINT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil23.CONST_3318[NotificationType.WARNING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil23.CONST_3318[NotificationType.ERROR.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil23.CONST_3318[NotificationType.DEBUG.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_1112(long l, long l2) {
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
            case 0 -> 8;
            case 1 -> 16;
            case 2 -> 0;
            case 3 -> 40;
            case 4 -> 17;
            case 5 -> 28;
            case 6 -> 36;
            case 7 -> 47;
            case 8 -> 44;
            case 9 -> 58;
            case 10 -> 2;
            case 11 -> 22;
            case 12 -> 1;
            case 13 -> 48;
            case 14 -> 10;
            case 15 -> 41;
            case 16 -> 24;
            case 17 -> 14;
            case 18 -> 62;
            case 19 -> 25;
            case 20 -> 11;
            case 21 -> 46;
            case 22 -> 63;
            case 23 -> 27;
            case 24 -> 15;
            case 25 -> 37;
            case 26 -> 9;
            case 27 -> 55;
            case 28 -> 4;
            case 29 -> 33;
            case 30 -> 52;
            case 31 -> 34;
            case 32 -> 20;
            case 33 -> 6;
            case 34 -> 7;
            case 35 -> 45;
            case 36 -> 60;
            case 37 -> 56;
            case 38 -> 39;
            case 39 -> 23;
            case 40 -> 42;
            case 41 -> 3;
            case 42 -> 61;
            case 43 -> 50;
            case 44 -> 21;
            case 45 -> 26;
            case 46 -> 53;
            case 47 -> 5;
            case 48 -> 35;
            case 49 -> 59;
            case 50 -> 57;
            case 51 -> 30;
            case 52 -> 12;
            case 53 -> 32;
            case 54 -> 51;
            case 55 -> 54;
            case 56 -> 31;
            case 57 -> 38;
            case 58 -> 43;
            case 59 -> 29;
            case 60 -> 18;
            case 61 -> 13;
            case 62 -> 19;
            default -> 49;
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
        StringBufferUtil23.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_902() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "s\u0010&a\u001c9o\n$=\u0006-\u007f\to,\u0001>yL/ \u001a%z\u000b\".\u001a%s\fo\u0001\u00018u\u0004(,\u000f8u\r/\u001b\u0017<y";
        objectArray[1] = Integer.TYPE;
        StringBufferUtil23.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "M{X+G\u0000QaZw]\u0014Ab\u0011fY\u001cGgK+\\\u0018Re\u0011\u045c";
        objectArray[3] = "%!";
        objectArray[4] = "h\u0005\u0013KEzA<\u000fQG&[(\u001fR\f7\\;\u0019\u0017L;G \u001aPA5G \u0013W\f\u001a\\=\u0015_K7R=\u0015VL\u0000J9\u0019\u0002";
        objectArray[5] = "BU5#lqIZ$l\r\u007fBQ 6";
        objectArray[6] = "\\t\u000fR\u0013jTzNn4Ka\u0003hn\u001e!\u0006xX\u0015\u0016/G";
        objectArray[7] = "8\u007fR2~\u00190q\u0013\u000es\u00183.\tgpbf%\rl,\\`0\u0001l\u0014";
        objectArray[8] = "\u0004DK-\u0017>\fJ\n\u00111\b))9\u0011\u001au^H\u001cj\u0012{\u001f";
        objectArray[9] = "n\r1\u0001%$f\u0003p=\u0010\u0016S{M{\u0000_n\r1\u0001%$f\u0003p";
        objectArray[10] = "\u0014\nTkQ3\u001c\u0004\u0015WE!\u0017G\u0004,;r\u000e\u0007\u000e+\np\u0012\u000bQW";
        objectArray[11] = "$*\u000fQ\u0003\u0004,$Nm(9\r]2\nYB\u007fpI\u0002W\u0003";
        objectArray[12] = "\u000b([7o+\u0003&\u001a\u000bE\u0011*Dfl5mPr\u001dd;,";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "e\u001b\u0018j\u0004\u0001&\u000e\bjb\u00d6\\OY3\\Ll\u0018\u0004k\u001a";
    }

    private static Class calcClass_804(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil23.calcInt_1112(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil23.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2412(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2413(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2414(long l, long l2) {
        int n = StringBufferUtil23.calcInt_1112(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil23.calcClass_804(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil23.calcClass_804(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil23.calcField_2412(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil23.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil23.calcField_2413(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil23.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil23.calcClass_804(371205329872552L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2412(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2413(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2414(long l, long l2) {
        int n = StringBufferUtil23.calcInt_1112(l, l2);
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
                clazz3 = StringBufferUtil23.calcClass_804(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil23.calcClass_804(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil23.calcMethod_2412(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil23.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil23.calcClass_804(371205329872552L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil23.calcMethod_2413(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil23.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil23.calcClass_804(371205329872552L, 0L);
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

    private static MethodHandle calcMethodHandle_804(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'v' || c == '\u00de' || c == '\u00fa' || c == '\u00a4') {
                field = StringBufferUtil23.calcField_2414(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'v' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00de' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fa' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil23.calcMethod_2414(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1119(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil23.calcMethodHandle_804(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1275(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil23.class, "calcObject_1119", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

