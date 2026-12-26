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
import org.rusherhack.client.impl.events.game.WATERENTITYMode;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil27 {
    public static final /* synthetic */ int[] CONST_3541;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(-2184501977901361637L, -8206070282161670520L, MethodHandles.lookup().lookupClass()).calcLong_10(94020756877110L) ^ 0x5DFF6ABD4410L;
        listOfObject = new Object[12];
        listOfString = new String[12];
        StringBufferUtil27.doVoid_960();
        CONST_3541 = new int[WATERENTITYMode.values().length];
        try {
            StringBufferUtil27.CONST_3541[WATERENTITYMode.ENTITY.ordinal()] = 2 ^ 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil27.CONST_3541[WATERENTITYMode.BLOCK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil27.CONST_3541[WATERENTITYMode.WATER.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_1190(long l, long l2) {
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
            case 0 -> 25;
            case 1 -> 43;
            case 2 -> 15;
            case 3 -> 36;
            case 4 -> 63;
            case 5 -> 54;
            case 6 -> 61;
            case 7 -> 48;
            case 8 -> 41;
            case 9 -> 1;
            case 10 -> 23;
            case 11 -> 60;
            case 12 -> 35;
            case 13 -> 20;
            case 14 -> 31;
            case 15 -> 30;
            case 16 -> 37;
            case 17 -> 34;
            case 18 -> 38;
            case 19 -> 55;
            case 20 -> 4;
            case 21 -> 46;
            case 22 -> 53;
            case 23 -> 7;
            case 24 -> 47;
            case 25 -> 6;
            case 26 -> 18;
            case 27 -> 13;
            case 28 -> 28;
            case 29 -> 42;
            case 30 -> 3;
            case 31 -> 8;
            case 32 -> 17;
            case 33 -> 12;
            case 34 -> 52;
            case 35 -> 0;
            case 36 -> 19;
            case 37 -> 45;
            case 38 -> 51;
            case 39 -> 16;
            case 40 -> 59;
            case 41 -> 21;
            case 42 -> 58;
            case 43 -> 33;
            case 44 -> 10;
            case 45 -> 50;
            case 46 -> 49;
            case 47 -> 62;
            case 48 -> 44;
            case 49 -> 2;
            case 50 -> 29;
            case 51 -> 32;
            case 52 -> 56;
            case 53 -> 9;
            case 54 -> 26;
            case 55 -> 40;
            case 56 -> 57;
            case 57 -> 27;
            case 58 -> 11;
            case 59 -> 14;
            case 60 -> 39;
            case 61 -> 24;
            case 62 -> 5;
            default -> 22;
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
        StringBufferUtil27.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_960() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0015d>\u0011f\u0006\t~<M|\u0012\u0019}w\\x\u001a\u001fx-\u0011}\u001e\nzwZb\u0016\u0014b*\u0011s\u0012\u0017sw\u028c";
        objectArray[1] = "?\u001cm0o\u007f\u0016%q*m#\f1a)&2\b9g,|\u007f\r=r.&4\u00125l6{\u007f\u00031o'&\u02e2_";
        objectArray[2] = "Te\u0010{KLH\u007f\u0012'QXX|Y6UP^y\u0003{PTK{Y\u04ec";
        objectArray[3] = "f\u001b";
        objectArray[4] = Integer.TYPE;
        StringBufferUtil27.listOfString[4] = "java/lang/Integer";
        objectArray[5] = "Q;OO\u001f\rZ4^\u0000~\u0003Q?ZZ";
        objectArray[6] = "YD\u000fM\u001e,TU\u001c+l\u0017ta-+L=RLVTA,A";
        objectArray[7] = "j\u001d\u0006z#?g\f\u0015\u001cD\t\\>=\u001cq.a\u0015_c|?r";
        objectArray[8] = "$S\u0016\u007fU\u0015)B\u0005\u0019\u0013\u0003*@\u001abm\u0016?\u0002\u001b#\u0010\r1\rw";
        objectArray[9] = "2\u001b\u0010\u0005U4?\n\u0003c\n14\u0014\u0017\n\tKcN\u0003\u001d\u001dr)\u0010\u0017\u001em";
        objectArray[10] = ">\\S?\u001eQk\u001bM/%\u014f\u0007\u001bT*[_dX\u0014\"\u0014";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "tw>Xz7yf->\u000f\u000eBX\u0003oB\"px9\u0006=/ak";
    }

    private static Class calcClass_860(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil27.calcInt_1190(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil27.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2580(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2581(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2582(long l, long l2) {
        int n = StringBufferUtil27.calcInt_1190(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil27.calcClass_860(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil27.calcClass_860(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil27.calcField_2580(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil27.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil27.calcField_2581(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil27.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil27.calcClass_860(377444090982287L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2580(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2581(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2582(long l, long l2) {
        int n = StringBufferUtil27.calcInt_1190(l, l2);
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
                clazz3 = StringBufferUtil27.calcClass_860(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil27.calcClass_860(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil27.calcMethod_2580(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil27.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil27.calcClass_860(377444090982287L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil27.calcMethod_2581(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil27.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil27.calcClass_860(377444090982287L, 0L);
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

    private static MethodHandle calcMethodHandle_860(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'Z' || c == 'N' || c == '\u00a4' || c == '\u00a5') {
                field = StringBufferUtil27.calcField_2582(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Z' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'N' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil27.calcMethod_2582(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ef' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1199(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil27.calcMethodHandle_860(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1366(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil27.class, "calcObject_1199", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

