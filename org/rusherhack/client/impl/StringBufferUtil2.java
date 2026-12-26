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
import net.minecraft.world.inventory.ClickType;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil2 {
    public static final /* synthetic */ int[] CONST_1093;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(9005832461699012312L, 8011089918552656796L, MethodHandles.lookup().lookupClass()).calcLong_10(221257547941412L) ^ 0x3D8F222287D3L;
        listOfObject = new Object[12];
        listOfString = new String[12];
        StringBufferUtil2.doVoid_373();
        CONST_1093 = new int[ClickType.values().length];
        try {
            StringBufferUtil2.CONST_1093[ClickType.QUICK_MOVE.ordinal()] = 2 ^ 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil2.CONST_1093[ClickType.PICKUP.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil2.CONST_1093[ClickType.SWAP.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_388(long l, long l2) {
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
            case 0 -> 4;
            case 1 -> 23;
            case 2 -> 25;
            case 3 -> 58;
            case 4 -> 42;
            case 5 -> 19;
            case 6 -> 16;
            case 7 -> 34;
            case 8 -> 3;
            case 9 -> 1;
            case 10 -> 37;
            case 11 -> 13;
            case 12 -> 11;
            case 13 -> 51;
            case 14 -> 14;
            case 15 -> 24;
            case 16 -> 52;
            case 17 -> 27;
            case 18 -> 10;
            case 19 -> 41;
            case 20 -> 59;
            case 21 -> 18;
            case 22 -> 32;
            case 23 -> 55;
            case 24 -> 21;
            case 25 -> 61;
            case 26 -> 49;
            case 27 -> 28;
            case 28 -> 31;
            case 29 -> 40;
            case 30 -> 43;
            case 31 -> 22;
            case 32 -> 7;
            case 33 -> 48;
            case 34 -> 2;
            case 35 -> 36;
            case 36 -> 62;
            case 37 -> 9;
            case 38 -> 12;
            case 39 -> 63;
            case 40 -> 30;
            case 41 -> 17;
            case 42 -> 35;
            case 43 -> 8;
            case 44 -> 46;
            case 45 -> 33;
            case 46 -> 15;
            case 47 -> 45;
            case 48 -> 44;
            case 49 -> 53;
            case 50 -> 47;
            case 51 -> 20;
            case 52 -> 56;
            case 53 -> 6;
            case 54 -> 38;
            case 55 -> 60;
            case 56 -> 54;
            case 57 -> 0;
            case 58 -> 5;
            case 59 -> 39;
            case 60 -> 50;
            case 61 -> 26;
            case 62 -> 57;
            default -> 29;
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
        StringBufferUtil2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_373() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "R\u0007DJ*2R\u0007S\u0016&=HLS\b&(O=\u0001Svh";
        objectArray[1] = "\u0015v`5_\u0017#S`5HK/\\z~HU/I}\u000f\u001a\u000e\u007f\t5";
        objectArray[2] = Integer.TYPE;
        StringBufferUtil2.listOfString[2] = "java/lang/Integer";
        objectArray[3] = "\u001eC#h\u001f<\u0002Y!4\u0005(\u0012Zj%\u0001 \u0014_0h\u0004$\u0001]j\u0095";
        objectArray[4] = "bQ";
        objectArray[5] = "}\u0006Z\u0018]fv\tKW<h}\u0002O\r";
        objectArray[6] = "\u0003T]R\u0014,\u0001QV<\u0010q\fSCkA/P\u000e/^\u001db\u000f]\u0013\\\u0018i";
        objectArray[7] = ",C\u0011\u001c\f\u001f.F\u001ar\u0001Y\"A\u0005\u001b\u0002#wXR\u0019[F~\u001a_\bf";
        objectArray[8] = "eI\u0018FR\rgH\u001cQi\u0211_\u000bVU\u0018\u000bf\u0000@H\r";
        objectArray[9] = "_{8V\u000b\u0016]~38\u000fKP|&o^\u0015\f JZ\u0002XSrvX\u0007S";
        objectArray[10] = "\u0001/j\u001eIT\u0003*ap]\u0001\u00071u\u000b#QXpr@_\u000f\fwqp";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "g7PE)=e2[+-`h0N||>4h\"I sk>\u001eK%x";
    }

    private static Class calcClass_330(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil2.calcInt_388(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_990(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_991(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_992(long l, long l2) {
        int n = StringBufferUtil2.calcInt_388(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil2.calcClass_330(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil2.calcClass_330(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil2.calcField_990(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil2.calcField_991(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil2.calcClass_330(380123824409002L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_990(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_991(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_992(long l, long l2) {
        int n = StringBufferUtil2.calcInt_388(l, l2);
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
                clazz3 = StringBufferUtil2.calcClass_330(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil2.calcClass_330(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil2.calcMethod_990(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil2.calcClass_330(380123824409002L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil2.calcMethod_991(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil2.calcClass_330(380123824409002L, 0L);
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

    private static MethodHandle calcMethodHandle_330(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fd' || c == '\u00d6' || c == '\u00cd' || c == 'V') {
                field = StringBufferUtil2.calcField_992(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil2.calcMethod_992(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'U' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_411(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil2.calcMethodHandle_330(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_439(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil2.class, "calcObject_411", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

