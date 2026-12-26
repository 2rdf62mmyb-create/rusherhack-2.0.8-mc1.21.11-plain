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
import net.minecraft.world.item.ItemUseAnimation;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil32 {
    public static final /* synthetic */ int[] CONST_3912;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(-1787760144656519066L, -2965116346168614579L, MethodHandles.lookup().lookupClass()).calcLong_10(221766376177492L) ^ 0x3B1D3C337AEBL;
        listOfObject = new Object[11];
        listOfString = new String[11];
        StringBufferUtil32.doVoid_1054();
        CONST_3912 = new int[ItemUseAnimation.values().length];
        try {
            StringBufferUtil32.CONST_3912[ItemUseAnimation.EAT.ordinal()] = 3 & 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil32.CONST_3912[ItemUseAnimation.DRINK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_1316(long l, long l2) {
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
            case 1 -> 36;
            case 2 -> 23;
            case 3 -> 57;
            case 4 -> 18;
            case 5 -> 4;
            case 6 -> 3;
            case 7 -> 17;
            case 8 -> 31;
            case 9 -> 59;
            case 10 -> 58;
            case 11 -> 6;
            case 12 -> 46;
            case 13 -> 38;
            case 14 -> 44;
            case 15 -> 11;
            case 16 -> 54;
            case 17 -> 28;
            case 18 -> 0;
            case 19 -> 53;
            case 20 -> 37;
            case 21 -> 7;
            case 22 -> 13;
            case 23 -> 49;
            case 24 -> 48;
            case 25 -> 10;
            case 26 -> 62;
            case 27 -> 35;
            case 28 -> 26;
            case 29 -> 52;
            case 30 -> 15;
            case 31 -> 5;
            case 32 -> 12;
            case 33 -> 50;
            case 34 -> 34;
            case 35 -> 29;
            case 36 -> 55;
            case 37 -> 20;
            case 38 -> 16;
            case 39 -> 47;
            case 40 -> 43;
            case 41 -> 40;
            case 42 -> 51;
            case 43 -> 45;
            case 44 -> 33;
            case 45 -> 19;
            case 46 -> 30;
            case 47 -> 41;
            case 48 -> 27;
            case 49 -> 21;
            case 50 -> 14;
            case 51 -> 8;
            case 52 -> 1;
            case 53 -> 9;
            case 54 -> 42;
            case 55 -> 24;
            case 56 -> 56;
            case 57 -> 63;
            case 58 -> 22;
            case 59 -> 2;
            case 60 -> 39;
            case 61 -> 60;
            case 62 -> 25;
            default -> 32;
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
        StringBufferUtil32.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1054() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "X{PZ$IX{G\u0006(FB0G\u0018(SEA\u0015Lz\u0019";
        objectArray[1] = Integer.TYPE;
        StringBufferUtil32.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "\u0015\u0018+Th\b#=+T\u007fT/21\u001f\u007fJ/'6n-\u001e}m~";
        objectArray[3] = "\u0000&#dgl\u001c<!8}x\f?j)yp\n:0d|t\u001f8j\u0577";
        objectArray[4] = "#M";
        objectArray[5] = "%0\u000bPzc.?\u001a\u001f\u001bm%4\u001eE";
        objectArray[6] = "Q$u\u0004V?Tdu`\\eV;$7\u00025\u0006gH\nI9_;s\u000f\t9";
        objectArray[7] = ".\u0018b\u001920+Xb}8j)\u00073*f:x]_\u0017-6 \u0007d\u0012m6";
        objectArray[8] = ".QEv\to+\u0011E\u0012\n.(K\u001e{\tT;I\u0016n\u001d4 @\u001e\u0012";
        objectArray[9] = "u,L7.wplLS4%{*\u001c(Jur%\b<r'/k\u0000S";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "C\u007f\\4?E\u0013x\u0007.V\u0551y%\u0006)5ZB!\u0000*.";
    }

    private static Class calcClass_942(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil32.calcInt_1316(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil32.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2826(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2827(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2828(long l, long l2) {
        int n = StringBufferUtil32.calcInt_1316(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil32.calcClass_942(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil32.calcClass_942(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil32.calcField_2826(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil32.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil32.calcField_2827(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil32.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil32.calcClass_942(359947572574251L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2826(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2827(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2828(long l, long l2) {
        int n = StringBufferUtil32.calcInt_1316(l, l2);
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
                clazz3 = StringBufferUtil32.calcClass_942(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil32.calcClass_942(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil32.calcMethod_2826(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil32.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil32.calcClass_942(359947572574251L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil32.calcMethod_2827(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil32.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil32.calcClass_942(359947572574251L, 0L);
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

    private static MethodHandle calcMethodHandle_942(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00df' || c == '\u00e5' || c == '\u00fb' || c == '\u00e7') {
                field = StringBufferUtil32.calcField_2828(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00df' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fb' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil32.calcMethod_2828(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'r' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1322(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil32.calcMethodHandle_942(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1511(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil32.class, "calcObject_1322", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

