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

public final class StringBufferUtil26 {
    public static final /* synthetic */ int[] CONST_3528;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(-5543658442194545763L, -1051793440330326650L, MethodHandles.lookup().lookupClass()).calcLong_10(171169827369993L) ^ 0x1842D8807F83L;
        listOfObject = new Object[12];
        listOfString = new String[12];
        StringBufferUtil26.doVoid_954();
        CONST_3528 = new int[Stage.values().length];
        try {
            StringBufferUtil26.CONST_3528[Stage.PRE.ordinal()] = 2 ^ 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil26.CONST_3528[Stage.ON.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil26.CONST_3528[Stage.POST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_1182(long l, long l2) {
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
            case 0 -> 61;
            case 1 -> 19;
            case 2 -> 10;
            case 3 -> 38;
            case 4 -> 24;
            case 5 -> 37;
            case 6 -> 47;
            case 7 -> 55;
            case 8 -> 23;
            case 9 -> 45;
            case 10 -> 9;
            case 11 -> 52;
            case 12 -> 21;
            case 13 -> 29;
            case 14 -> 20;
            case 15 -> 28;
            case 16 -> 35;
            case 17 -> 13;
            case 18 -> 22;
            case 19 -> 41;
            case 20 -> 49;
            case 21 -> 7;
            case 22 -> 32;
            case 23 -> 17;
            case 24 -> 58;
            case 25 -> 30;
            case 26 -> 3;
            case 27 -> 33;
            case 28 -> 2;
            case 29 -> 26;
            case 30 -> 53;
            case 31 -> 14;
            case 32 -> 11;
            case 33 -> 51;
            case 34 -> 15;
            case 35 -> 56;
            case 36 -> 34;
            case 37 -> 54;
            case 38 -> 31;
            case 39 -> 57;
            case 40 -> 60;
            case 41 -> 16;
            case 42 -> 59;
            case 43 -> 40;
            case 44 -> 8;
            case 45 -> 0;
            case 46 -> 46;
            case 47 -> 63;
            case 48 -> 50;
            case 49 -> 48;
            case 50 -> 4;
            case 51 -> 39;
            case 52 -> 36;
            case 53 -> 44;
            case 54 -> 1;
            case 55 -> 18;
            case 56 -> 12;
            case 57 -> 25;
            case 58 -> 6;
            case 59 -> 42;
            case 60 -> 27;
            case 61 -> 43;
            case 62 -> 62;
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
        StringBufferUtil26.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_954() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "vBK\u001a3\u0011jXIF)\u0005z[\u0002W.\u0016|\u001eIB$\nm\u001e_@ \u0003|\u001e\u007f@ \u0003|";
        objectArray[1] = Integer.TYPE;
        StringBufferUtil26.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "\"O<\tsQ\u000bv \u0013q\r\u0011b0\u0010:\u001c\u0016q6Uq\t\u001cm'Ug\u000b\u0018d6UG\u000b\u0018d6@";
        objectArray[3] = "Efrt:\u0002Y|p( \u0016I\u007f;9$\u001eOzat!\u001aZx;\u04ea";
        objectArray[4] = "\u0018\\";
        objectArray[5] = "z:\\J{Aq5M\u0005\u001aOz>I_";
        objectArray[6] = "\u00026o\u0011a\u000b\u0007>.su\u0019])y\b\u000bIA9d\u0017e\u0000P7$s";
        objectArray[7] = "H\tWQ _M\u0001\u00163\u0012~>k\u0017Q1F\u0019\u0010\u0012Yp";
        objectArray[8] = ">y\u001e\u0010\u0017`;q_r\u001aaiz\u0003\u001b\u0019\u001b~d\n\u0010\u000f\"i|Zr";
        objectArray[9] = "`d=Wztel|5WI[=$Nre 8,\u000f";
        objectArray[10] = "TX#\u001e\"\u0000\f\u00049[\u0018\u00f9nS-L{\u0003\u0010\u00180I$";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "\u0018SEKl\b\u001d[\u0004)^4xm>\u0012d\bA[E\u0017lI";
    }

    private static Class calcClass_854(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil26.calcInt_1182(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil26.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2562(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2563(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2564(long l, long l2) {
        int n = StringBufferUtil26.calcInt_1182(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil26.calcClass_854(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil26.calcClass_854(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil26.calcField_2562(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil26.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil26.calcField_2563(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil26.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil26.calcClass_854(418873514815931L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2562(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2563(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2564(long l, long l2) {
        int n = StringBufferUtil26.calcInt_1182(l, l2);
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
                clazz3 = StringBufferUtil26.calcClass_854(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil26.calcClass_854(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil26.calcMethod_2562(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil26.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil26.calcClass_854(418873514815931L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil26.calcMethod_2563(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil26.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil26.calcClass_854(418873514815931L, 0L);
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

    private static MethodHandle calcMethodHandle_854(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dc' || c == '\u00f6' || c == '\u00e4' || c == '\u00fe') {
                field = StringBufferUtil26.calcField_2564(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil26.calcMethod_2564(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'i' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1191(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil26.calcMethodHandle_854(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1357(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil26.class, "calcObject_1191", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

