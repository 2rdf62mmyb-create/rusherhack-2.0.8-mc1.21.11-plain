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
import net.minecraft.world.InteractionHand;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil15 {
    public static final /* synthetic */ int[] CONST_2481;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(-6145944157113832187L, -329453024656914661L, MethodHandles.lookup().lookupClass()).calcLong_10(19686303811014L) ^ 0x50C59EC45996L;
        listOfObject = new Object[11];
        listOfString = new String[11];
        StringBufferUtil15.doVoid_679();
        CONST_2481 = new int[InteractionHand.values().length];
        try {
            StringBufferUtil15.CONST_2481[InteractionHand.MAIN_HAND.ordinal()] = 3 >> 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil15.CONST_2481[InteractionHand.OFF_HAND.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_813(long l, long l2) {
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
            case 0 -> 15;
            case 1 -> 2;
            case 2 -> 22;
            case 3 -> 49;
            case 4 -> 17;
            case 5 -> 12;
            case 6 -> 46;
            case 7 -> 55;
            case 8 -> 60;
            case 9 -> 0;
            case 10 -> 28;
            case 11 -> 58;
            case 12 -> 11;
            case 13 -> 48;
            case 14 -> 51;
            case 15 -> 5;
            case 16 -> 16;
            case 17 -> 32;
            case 18 -> 23;
            case 19 -> 9;
            case 20 -> 18;
            case 21 -> 21;
            case 22 -> 52;
            case 23 -> 31;
            case 24 -> 57;
            case 25 -> 44;
            case 26 -> 61;
            case 27 -> 4;
            case 28 -> 35;
            case 29 -> 62;
            case 30 -> 59;
            case 31 -> 33;
            case 32 -> 47;
            case 33 -> 45;
            case 34 -> 27;
            case 35 -> 14;
            case 36 -> 10;
            case 37 -> 53;
            case 38 -> 8;
            case 39 -> 40;
            case 40 -> 37;
            case 41 -> 41;
            case 42 -> 42;
            case 43 -> 63;
            case 44 -> 34;
            case 45 -> 1;
            case 46 -> 7;
            case 47 -> 36;
            case 48 -> 43;
            case 49 -> 3;
            case 50 -> 38;
            case 51 -> 24;
            case 52 -> 56;
            case 53 -> 39;
            case 54 -> 54;
            case 55 -> 20;
            case 56 -> 30;
            case 57 -> 29;
            case 58 -> 6;
            case 59 -> 50;
            case 60 -> 25;
            case 61 -> 19;
            case 62 -> 26;
            default -> 13;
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
        StringBufferUtil15.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_679() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "jI*\u000e2IjI=R>Fp\u0002=L>Swso\u0012i\u0018";
        objectArray[1] = Integer.TYPE;
        StringBufferUtil15.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "\u0018%\t\u001ajT.\u0000\t\u001a}\b\"\u000f\u0013Q}\u0016\"\u001a\u0014 /HuQ\\";
        objectArray[3] = "}tBCZ\u0003an@\u001f@\u0017qm\u000b\u000eD\u001fwhQCA\u001bbj\u000b\u021d";
        objectArray[4] = "Yg";
        objectArray[5] = "\u001b\u001cW\u001aqg\u0010\u0013FU\u0010i\u001b\u0018B\u000f";
        objectArray[6] = "g\u0005'y-ze\u0015~\u0016#=e\u0016 \u007f Gu\u00194r.|lK\"\u0016";
        objectArray[7] = "e7~\u0015t>g''zsbf!s- 33u\u001f\u0014obd,\"\u0016\u007f;";
        objectArray[8] = "\tCS{hO\u000bS\n\u0014o\u0013\nU^C<B^\t2zs\u0013\bX\u000fxcJ";
        objectArray[9] = "N,&@\u001bVL<\u007f/\f\u0002D#*TrRDd#D\u000e\u0019Qg\u007f/";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "iU\u0005L$ ,MC\bG\u00bdS\u000fLR8+3\u000eE\u000f.";
    }

    private static Class calcClass_601(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil15.calcInt_813(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil15.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1803(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1804(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1805(long l, long l2) {
        int n = StringBufferUtil15.calcInt_813(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil15.calcClass_601(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil15.calcClass_601(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil15.calcField_1803(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil15.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil15.calcField_1804(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil15.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil15.calcClass_601(379516642642367L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1803(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1804(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1805(long l, long l2) {
        int n = StringBufferUtil15.calcInt_813(l, l2);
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
                clazz3 = StringBufferUtil15.calcClass_601(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil15.calcClass_601(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil15.calcMethod_1803(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil15.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil15.calcClass_601(379516642642367L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil15.calcMethod_1804(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil15.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil15.calcClass_601(379516642642367L, 0L);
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

    private static MethodHandle calcMethodHandle_601(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dc' || c == 'T' || c == 'H' || c == 'p') {
                field = StringBufferUtil15.calcField_1805(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil15.calcMethod_1805(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_812(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil15.calcMethodHandle_601(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_915(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil15.class, "calcObject_812", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

