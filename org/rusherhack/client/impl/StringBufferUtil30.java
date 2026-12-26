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
import net.minecraft.core.Direction;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil30 {
    public static final /* synthetic */ int[] CONST_3689;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(8833938676563746613L, -7417392617155483377L, MethodHandles.lookup().lookupClass()).calcLong_10(6474317188916L) ^ 0x41EB5211E021L;
        listOfObject = new Object[12];
        listOfString = new String[12];
        StringBufferUtil30.doVoid_997();
        CONST_3689 = new int[Direction.values().length];
        try {
            StringBufferUtil30.CONST_3689[Direction.SOUTH.ordinal()] = 5 >> 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil30.CONST_3689[Direction.WEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil30.CONST_3689[Direction.EAST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_1241(long l, long l2) {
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
            case 0 -> 37;
            case 1 -> 34;
            case 2 -> 48;
            case 3 -> 5;
            case 4 -> 54;
            case 5 -> 59;
            case 6 -> 47;
            case 7 -> 15;
            case 8 -> 32;
            case 9 -> 7;
            case 10 -> 8;
            case 11 -> 49;
            case 12 -> 22;
            case 13 -> 50;
            case 14 -> 43;
            case 15 -> 45;
            case 16 -> 40;
            case 17 -> 44;
            case 18 -> 63;
            case 19 -> 62;
            case 20 -> 19;
            case 21 -> 52;
            case 22 -> 33;
            case 23 -> 6;
            case 24 -> 38;
            case 25 -> 61;
            case 26 -> 9;
            case 27 -> 3;
            case 28 -> 55;
            case 29 -> 35;
            case 30 -> 2;
            case 31 -> 57;
            case 32 -> 24;
            case 33 -> 11;
            case 34 -> 13;
            case 35 -> 42;
            case 36 -> 36;
            case 37 -> 17;
            case 38 -> 60;
            case 39 -> 1;
            case 40 -> 0;
            case 41 -> 4;
            case 42 -> 29;
            case 43 -> 30;
            case 44 -> 27;
            case 45 -> 41;
            case 46 -> 21;
            case 47 -> 14;
            case 48 -> 39;
            case 49 -> 46;
            case 50 -> 51;
            case 51 -> 20;
            case 52 -> 18;
            case 53 -> 58;
            case 54 -> 25;
            case 55 -> 26;
            case 56 -> 12;
            case 57 -> 53;
            case 58 -> 23;
            case 59 -> 16;
            case 60 -> 31;
            case 61 -> 56;
            case 62 -> 28;
            default -> 10;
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
        StringBufferUtil30.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_997() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "&\n\n\t*j&\n\u001dU&e<A\u001dK&p;0L\u0014r3";
        objectArray[1] = "Ao&\"<XwJ&\"+\u0004{E<i+\u001a{P;\u0018zE/\u0013s";
        objectArray[2] = "D\u0003x5\u0001\u0019X\u0019zi\u001b\rH\u001a1x\u001f\u0005N\u001fk5\u001a\u0001[\u001d1\u04ea";
        objectArray[3] = "\u0010\u000e";
        objectArray[4] = Integer.TYPE;
        StringBufferUtil30.listOfString[4] = "java/lang/Integer";
        objectArray[5] = "!J\u0011,\"V*E\u0000cCX!N\u00049";
        objectArray[6] = "D\"mFE_].&:TGG#0A*\u0017\u001boe\nIB\u0012.m:";
        objectArray[7] = "7|\"2C\\.piNKW<at'H-kmq3JD+yiq,";
        objectArray[8] = "\u00079+!z\u0015_q.#B\u0266=;/`-S\u00009{e3";
        objectArray[9] = "cG5\u000f\u007f\nzK~s~\u001ai_i$)B<\u00004sw\u00074Gj\u0002n\u000b\u007f";
        objectArray[10] = ",\u0018-.\u0001-5\u0014fR\u0000=&\u0000q\u0005Wes_ R\t {\u0018r#\u0010,0";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "\u0019\u001a.pX5\u0000\u0016e\fY%\u0013\u0002r[\u000e}F]\"\fP8N\u001aq}I4\u0005";
    }

    private static Class calcClass_894(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil30.calcInt_1241(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil30.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2682(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2683(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2684(long l, long l2) {
        int n = StringBufferUtil30.calcInt_1241(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil30.calcClass_894(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil30.calcClass_894(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil30.calcField_2682(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil30.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil30.calcField_2683(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil30.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil30.calcClass_894(378223198232686L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2682(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2683(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2684(long l, long l2) {
        int n = StringBufferUtil30.calcInt_1241(l, l2);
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
                clazz3 = StringBufferUtil30.calcClass_894(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil30.calcClass_894(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil30.calcMethod_2682(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil30.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil30.calcClass_894(378223198232686L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil30.calcMethod_2683(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil30.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil30.calcClass_894(378223198232686L, 0L);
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

    private static MethodHandle calcMethodHandle_894(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d1' || c == '\u00ed' || c == '\u00e1' || c == '\u00ba') {
                field = StringBufferUtil30.calcField_2684(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ed' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil30.calcMethod_2684(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'G' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1251(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil30.calcMethodHandle_894(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1427(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil30.class, "calcObject_1251", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

