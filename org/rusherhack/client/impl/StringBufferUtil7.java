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

public final class StringBufferUtil7 {
    public static final /* synthetic */ int[] CONST_1420;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(-6022682620749586140L, -2030488134508198141L, MethodHandles.lookup().lookupClass()).calcLong_10(82344304164889L) ^ 0x230160F20767L;
        listOfObject = new Object[11];
        listOfString = new String[11];
        StringBufferUtil7.doVoid_464();
        CONST_1420 = new int[Stage.values().length];
        try {
            StringBufferUtil7.CONST_1420[Stage.PRE.ordinal()] = 3 & 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil7.CONST_1420[Stage.POST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_514(long l, long l2) {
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
            case 0 -> 19;
            case 1 -> 20;
            case 2 -> 8;
            case 3 -> 50;
            case 4 -> 58;
            case 5 -> 48;
            case 6 -> 30;
            case 7 -> 60;
            case 8 -> 10;
            case 9 -> 22;
            case 10 -> 62;
            case 11 -> 29;
            case 12 -> 3;
            case 13 -> 15;
            case 14 -> 61;
            case 15 -> 28;
            case 16 -> 39;
            case 17 -> 53;
            case 18 -> 25;
            case 19 -> 42;
            case 20 -> 1;
            case 21 -> 4;
            case 22 -> 45;
            case 23 -> 41;
            case 24 -> 40;
            case 25 -> 37;
            case 26 -> 27;
            case 27 -> 5;
            case 28 -> 49;
            case 29 -> 59;
            case 30 -> 31;
            case 31 -> 2;
            case 32 -> 54;
            case 33 -> 9;
            case 34 -> 33;
            case 35 -> 55;
            case 36 -> 13;
            case 37 -> 36;
            case 38 -> 47;
            case 39 -> 23;
            case 40 -> 24;
            case 41 -> 26;
            case 42 -> 34;
            case 43 -> 32;
            case 44 -> 57;
            case 45 -> 7;
            case 46 -> 12;
            case 47 -> 52;
            case 48 -> 14;
            case 49 -> 56;
            case 50 -> 46;
            case 51 -> 38;
            case 52 -> 18;
            case 53 -> 0;
            case 54 -> 44;
            case 55 -> 11;
            case 56 -> 17;
            case 57 -> 63;
            case 58 -> 16;
            case 59 -> 35;
            case 60 -> 21;
            case 61 -> 43;
            case 62 -> 6;
            default -> 51;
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
        StringBufferUtil7.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_464() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "`\u0006pKf=|\u001cr\u0017|)l\u001f9\u0006{:jZr\u0013q&{Zd\u0011u/jZD\u0011u/j";
        objectArray[1] = Integer.TYPE;
        StringBufferUtil7.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "\u0012S^\u000bU{;jB\u0011W'!~R\u0012\u001c6&mTWW#,qEWA!(xTWa!(xTB";
        objectArray[3] = "C&X\u0011O\u001c_<ZMU\bO?\u0011\\Q\u0000I:K\u0011T\u0004\\8\u0011\u0171";
        objectArray[4] = "cn";
        objectArray[5] = "\u000f`V_iL\u0004oG\u0010\bB\u000fdCJ";
        objectArray[6] = "e\u0007\u0019h,\u0005n\u001d\fQ=\u0005`\n\u000f*CV>\f\u001c,/Ph\u0012\u0012Q";
        objectArray[7] = "R`\u0002:\n6\u0011`Qfh\u00f2h`\nb\u0004jW5\u001bb\u0006";
        objectArray[8] = ";\u00069$X\u001d0\u001c,\u001do.\u0017v#mLM5\u001f(wY";
        objectArray[9] = "\f\u001f|Pbv\u0007\u0005iije\u0001\u000ea\u0000i\u001fTVvY\u007f&UTv\u0004\r";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "\u0004\u001c3J\u000f`\u000f\u0006&s8N>0H\u0012\u0010r\\\u0003!\u0019\ng";
    }

    private static Class calcClass_411(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil7.calcInt_514(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil7.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1233(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1234(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1235(long l, long l2) {
        int n = StringBufferUtil7.calcInt_514(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil7.calcClass_411(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil7.calcClass_411(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil7.calcField_1233(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil7.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil7.calcField_1234(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil7.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil7.calcClass_411(357149796269653L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1233(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1234(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1235(long l, long l2) {
        int n = StringBufferUtil7.calcInt_514(l, l2);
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
                clazz3 = StringBufferUtil7.calcClass_411(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil7.calcClass_411(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil7.calcMethod_1233(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil7.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil7.calcClass_411(357149796269653L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil7.calcMethod_1234(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil7.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil7.calcClass_411(357149796269653L, 0L);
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

    private static MethodHandle calcMethodHandle_411(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'h' || c == 'I' || c == '\u00ce' || c == '\u00d1') {
                field = StringBufferUtil7.calcField_1235(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'h' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'I' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ce' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil7.calcMethod_1235(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_527(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil7.calcMethodHandle_411(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_578(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil7.class, "calcObject_527", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

