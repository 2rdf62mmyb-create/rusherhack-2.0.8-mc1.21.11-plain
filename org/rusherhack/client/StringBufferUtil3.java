/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.world.Difficulty;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil3 {
    public static final /* synthetic */ int[] CONST_4233;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(5780538935037959098L, 5438009465315406717L, MethodHandles.lookup().lookupClass()).calcLong_10(204838305871596L) ^ 0x2725459DA0EFL;
        listOfObject = new Object[13];
        listOfString = new String[13];
        StringBufferUtil3.doVoid_1135();
        CONST_4233 = new int[Difficulty.values().length];
        try {
            StringBufferUtil3.CONST_4233[Difficulty.EASY.ordinal()] = 3 & 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil3.CONST_4233[Difficulty.NORMAL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil3.CONST_4233[Difficulty.PEACEFUL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil3.CONST_4233[Difficulty.HARD.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_1422(long l, long l2) {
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
            case 1 -> 39;
            case 2 -> 59;
            case 3 -> 57;
            case 4 -> 29;
            case 5 -> 35;
            case 6 -> 4;
            case 7 -> 43;
            case 8 -> 0;
            case 9 -> 25;
            case 10 -> 45;
            case 11 -> 52;
            case 12 -> 23;
            case 13 -> 63;
            case 14 -> 8;
            case 15 -> 58;
            case 16 -> 14;
            case 17 -> 55;
            case 18 -> 34;
            case 19 -> 61;
            case 20 -> 12;
            case 21 -> 13;
            case 22 -> 37;
            case 23 -> 19;
            case 24 -> 3;
            case 25 -> 21;
            case 26 -> 38;
            case 27 -> 51;
            case 28 -> 31;
            case 29 -> 24;
            case 30 -> 5;
            case 31 -> 7;
            case 32 -> 16;
            case 33 -> 2;
            case 34 -> 50;
            case 35 -> 20;
            case 36 -> 49;
            case 37 -> 53;
            case 38 -> 26;
            case 39 -> 36;
            case 40 -> 6;
            case 41 -> 18;
            case 42 -> 17;
            case 43 -> 40;
            case 44 -> 27;
            case 45 -> 48;
            case 46 -> 42;
            case 47 -> 30;
            case 48 -> 32;
            case 49 -> 44;
            case 50 -> 1;
            case 51 -> 62;
            case 52 -> 56;
            case 53 -> 11;
            case 54 -> 22;
            case 55 -> 33;
            case 56 -> 9;
            case 57 -> 60;
            case 58 -> 46;
            case 59 -> 28;
            case 60 -> 41;
            case 61 -> 54;
            case 62 -> 47;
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
        StringBufferUtil3.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1135() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Ar\u0004P\u001fNAr\u0013\f\u0013A[9\u0013\u0012\u0013T\\HALD\u0010";
        objectArray[1] = Integer.TYPE;
        StringBufferUtil3.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "\u000ea%%6|\u0012{'y,h\u0002xlh(`\u0004}6%\u0423";
        objectArray[3] = "3\\";
        objectArray[4] = "D.H^Qur\u000bH^F)~\u0004R\u0015F7~\u0011Ud\u0014i)U\u001d";
        objectArray[5] = "\u000b|z3u\u000f\u0000sk|\u0014\u0001\u000bxo&";
        objectArray[6] = "G>\u0005^Kf\u001d6T;\u001fnN?UlL?\u001bb9_\u00143FaP\u0005\u001cb";
        objectArray[7] = "~'T3\u007f\u001f$/\u0005V+\u0017w&\u0004\u0001xF\"xh2 J\u007fx\u0001h(\u001b";
        objectArray[8] = "\r\u0012qDIRW\u001a !\u001dZ\u0004\u0013!vN\u000bQJME\u0016\u0007\fM$\u001f\u001eV";
        objectArray[9] = "EOtL\tL\u001fG%)]DLN$~\u000e\u0015\u0019\u0015HMV\u0019D\u0010!\u0017^H";
        objectArray[10] = "\\9[17C\u0006>M#\\\u02e5egIgb\u0001Y#C28";
        objectArray[11] = "}\nF\u0010,Z'\u0002\u0017uhZ}\u0012\u0017\u000e\u0016\tb\u0004\u0014\nzVv\f\u0003u";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "C\u0000h9QZ\u0019\b9\\\fIK\u000425\u000f3\u001eY/`\u001aHA\u00011?k";
    }

    private static Class calcClass_1016(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil3.calcInt_1422(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3048(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3049(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3050(long l, long l2) {
        int n = StringBufferUtil3.calcInt_1422(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil3.calcClass_1016(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil3.calcClass_1016(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil3.calcField_3048(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil3.calcField_3049(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil3.calcClass_1016(386628727699318L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3048(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3049(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3050(long l, long l2) {
        int n = StringBufferUtil3.calcInt_1422(l, l2);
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
                clazz3 = StringBufferUtil3.calcClass_1016(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil3.calcClass_1016(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil3.calcMethod_3048(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil3.calcClass_1016(386628727699318L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil3.calcMethod_3049(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil3.calcClass_1016(386628727699318L, 0L);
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

    private static MethodHandle calcMethodHandle_1016(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'd' || c == 'k' || c == 'e' || c == '\u00ee') {
                field = StringBufferUtil3.calcField_3050(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'k' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil3.calcMethod_3050(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ca' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1429(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil3.calcMethodHandle_1016(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1632(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil3.class, "calcObject_1429", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

