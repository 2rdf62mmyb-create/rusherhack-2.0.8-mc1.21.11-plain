/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.util.Util;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil {
    public static final /* synthetic */ int[] CONST_825;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(-8260380082950267791L, 5429628552831946375L, MethodHandles.lookup().lookupClass()).calcLong_10(152727800195977L) ^ 0x6637EEC0EC17L;
        listOfObject = new Object[12];
        listOfString = new String[12];
        StringBufferUtil.doVoid_307();
        CONST_825 = new int[Util.class_158.values().length];
        try {
            StringBufferUtil.CONST_825[Util.class_158.WINDOWS.ordinal()] = 2 ^ 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil.CONST_825[Util.class_158.LINUX.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil.CONST_825[Util.class_158.OSX.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_320(long l, long l2) {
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
            case 0 -> 9;
            case 1 -> 13;
            case 2 -> 44;
            case 3 -> 38;
            case 4 -> 46;
            case 5 -> 30;
            case 6 -> 52;
            case 7 -> 4;
            case 8 -> 56;
            case 9 -> 26;
            case 10 -> 47;
            case 11 -> 11;
            case 12 -> 16;
            case 13 -> 43;
            case 14 -> 23;
            case 15 -> 2;
            case 16 -> 36;
            case 17 -> 27;
            case 18 -> 61;
            case 19 -> 5;
            case 20 -> 49;
            case 21 -> 42;
            case 22 -> 8;
            case 23 -> 60;
            case 24 -> 45;
            case 25 -> 50;
            case 26 -> 54;
            case 27 -> 14;
            case 28 -> 32;
            case 29 -> 15;
            case 30 -> 40;
            case 31 -> 29;
            case 32 -> 21;
            case 33 -> 18;
            case 34 -> 58;
            case 35 -> 20;
            case 36 -> 12;
            case 37 -> 34;
            case 38 -> 25;
            case 39 -> 51;
            case 40 -> 62;
            case 41 -> 19;
            case 42 -> 22;
            case 43 -> 37;
            case 44 -> 48;
            case 45 -> 39;
            case 46 -> 10;
            case 47 -> 1;
            case 48 -> 59;
            case 49 -> 31;
            case 50 -> 24;
            case 51 -> 57;
            case 52 -> 41;
            case 53 -> 33;
            case 54 -> 28;
            case 55 -> 0;
            case 56 -> 53;
            case 57 -> 7;
            case 58 -> 63;
            case 59 -> 3;
            case 60 -> 55;
            case 61 -> 35;
            case 62 -> 6;
            default -> 17;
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
        StringBufferUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_307() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "RzPLQ+RzG\u0010]$H1G\u000e]1O@\u0015W\nf_sE\u0011O\u001d\r*\u001c";
        objectArray[1] = "1\u0018\u0013\u0003T~\u0007=\u0013\u0003C\"\u000b2\tHC<\u000b'\u000e9\u0011e\\p\u001e\nA#\u0019\u000bLS\u0018k";
        objectArray[2] = "'H&Wn\u0002;R$\u000bt\u0016+Qo\u001ap\u001e-T5Wu\u001a8Vo\u000by\u0019,_3W\u01eb";
        objectArray[3] = "T\u001d";
        objectArray[4] = Integer.TYPE;
        StringBufferUtil.listOfString[4] = "java/lang/Integer";
        objectArray[5] = "y30r[fr<!=:hy7%g";
        objectArray[6] = "\"^+=qb<Y(Wfm*\\{,\u0018\u007f,Mu,ha<\u0018\u0016";
        objectArray[7] = "\u00127yu/\u0013Y%:'T\u0502+q':i\nT*}.e";
        objectArray[8] = "G\"\u0017TXXY%\u0014>__F9Fi\b\u0007\u0010f*RN\u0003A4LLI\u0000";
        objectArray[9] = "s\u0005L\u0014@\u0018m\u0002O~G\u001fr\u001e\u001d)\u0010G$Gq\u0012VCu\u0013\u0017\fQ@";
        objectArray[10] = "RI:w\u0001wLN9\u001d\u0006pSRkJQ(\u0005\t\u0007q\u0017,T_ao\u0010/";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "Qj,02gOm/Z<{Qtw3?\u0001\u0007ep;*}Oo|?[";
    }

    private static Class calcClass_282(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil.calcInt_320(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_846(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_847(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_848(long l, long l2) {
        int n = StringBufferUtil.calcInt_320(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil.calcClass_282(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil.calcClass_282(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil.calcField_846(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil.calcField_847(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil.calcClass_282(357851779008549L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_846(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_847(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_848(long l, long l2) {
        int n = StringBufferUtil.calcInt_320(l, l2);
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
                clazz3 = StringBufferUtil.calcClass_282(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil.calcClass_282(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil.calcMethod_846(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil.calcClass_282(357851779008549L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil.calcMethod_847(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil.calcClass_282(357851779008549L, 0L);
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

    private static MethodHandle calcMethodHandle_282(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'L' || c == 'A' || c == '\u00f5' || c == '\u00f3') {
                field = StringBufferUtil.calcField_848(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'L' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'A' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil.calcMethod_848(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'X' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_346(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil.calcMethodHandle_282(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_366(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil.class, "calcObject_346", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

