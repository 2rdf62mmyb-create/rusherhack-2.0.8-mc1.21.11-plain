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
import org.rusherhack.client.impl.RIGHTBOTTOMMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil5 {
    public static final /* synthetic */ int[] CONST_1368;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(4619122783137208300L, 8980818098927390683L, MethodHandles.lookup().lookupClass()).calcLong_10(184524043745919L) ^ 0x279E6BDC4CDDL;
        listOfObject = new Object[11];
        listOfString = new String[11];
        StringBufferUtil5.doVoid_442();
        CONST_1368 = new int[RIGHTBOTTOMMode.values().length];
        try {
            StringBufferUtil5.CONST_1368[RIGHTBOTTOMMode.LEFT.ordinal()] = 5 >> 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil5.CONST_1368[RIGHTBOTTOMMode.RIGHT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_484(long l, long l2) {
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
            case 0 -> 7;
            case 1 -> 10;
            case 2 -> 35;
            case 3 -> 63;
            case 4 -> 17;
            case 5 -> 43;
            case 6 -> 14;
            case 7 -> 13;
            case 8 -> 15;
            case 9 -> 33;
            case 10 -> 29;
            case 11 -> 37;
            case 12 -> 49;
            case 13 -> 27;
            case 14 -> 42;
            case 15 -> 30;
            case 16 -> 8;
            case 17 -> 57;
            case 18 -> 11;
            case 19 -> 52;
            case 20 -> 60;
            case 21 -> 32;
            case 22 -> 38;
            case 23 -> 41;
            case 24 -> 21;
            case 25 -> 0;
            case 26 -> 53;
            case 27 -> 50;
            case 28 -> 34;
            case 29 -> 46;
            case 30 -> 12;
            case 31 -> 5;
            case 32 -> 58;
            case 33 -> 18;
            case 34 -> 9;
            case 35 -> 44;
            case 36 -> 16;
            case 37 -> 55;
            case 38 -> 24;
            case 39 -> 45;
            case 40 -> 36;
            case 41 -> 1;
            case 42 -> 56;
            case 43 -> 3;
            case 44 -> 22;
            case 45 -> 39;
            case 46 -> 40;
            case 47 -> 19;
            case 48 -> 20;
            case 49 -> 31;
            case 50 -> 59;
            case 51 -> 6;
            case 52 -> 4;
            case 53 -> 51;
            case 54 -> 47;
            case 55 -> 2;
            case 56 -> 48;
            case 57 -> 62;
            case 58 -> 26;
            case 59 -> 61;
            case 60 -> 23;
            case 61 -> 25;
            case 62 -> 54;
            default -> 28;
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
        StringBufferUtil5.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_442() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "0kG\u00100i,qEL*}<r\u000e].u:wT\u0010+q/u\u000e\u0110";
        objectArray[1] = "H,";
        objectArray[2] = "<H&+\u001er R$w\u0004f0Qof\u0000n6T5+\u0005j#Vo\u0224";
        objectArray[3] = Integer.TYPE;
        StringBufferUtil5.listOfString[3] = "java/lang/Integer";
        objectArray[4] = "Z`\u0006x)4sY\u001ab+hiM\na`ymE\fd:4hA\u0019f`\u023b:";
        objectArray[5] = "QKE\u0012,\u0012ZDT]M\u001cQOP\u0007";
        objectArray[6] = "\u0017-v<\u0001[Az~C\u021bj]be$\u0004[O/,";
        objectArray[7] = "\n\u0002}?UoOUy77\u0014~!\u001b\u0006\u000e=\tV%9Kj\r^";
        objectArray[8] = "\u001eo\u000fWpE[8\u000b_\u0012\u0004NfH\u0003iz\u001ciXV-DZb\u0005S\u0012";
        objectArray[9] = "L\u000f=G\u0005\u0012\tX9OgJ\u000f\u000ef\u0018\u000eIuX`F\u000eKM\u000ei\u0013^-";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "\u001fxD\u000b\u0013\u001eZ/@\u0003q{gZ>nq\u0018K/GPN]\u001c+O";
    }

    private static Class calcClass_390(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil5.calcInt_484(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil5.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1170(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1171(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1172(long l, long l2) {
        int n = StringBufferUtil5.calcInt_484(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil5.calcClass_390(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil5.calcClass_390(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil5.calcField_1170(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil5.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil5.calcField_1171(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil5.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil5.calcClass_390(403992352479792L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1170(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1171(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1172(long l, long l2) {
        int n = StringBufferUtil5.calcInt_484(l, l2);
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
                clazz3 = StringBufferUtil5.calcClass_390(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil5.calcClass_390(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil5.calcMethod_1170(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil5.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil5.calcClass_390(403992352479792L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil5.calcMethod_1171(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil5.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil5.calcClass_390(403992352479792L, 0L);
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

    private static MethodHandle calcMethodHandle_390(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'g' || c == 'm' || c == '\u00e0' || c == '\u00c4') {
                field = StringBufferUtil5.calcField_1172(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'g' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'm' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil5.calcMethod_1172(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'q' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'W' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_497(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil5.calcMethodHandle_390(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_544(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil5.class, "calcObject_497", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

