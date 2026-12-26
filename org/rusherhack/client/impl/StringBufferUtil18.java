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

public final class StringBufferUtil18 {
    public static final /* synthetic */ int[] CONST_2644;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(7406764613373452932L, -970879544161771622L, MethodHandles.lookup().lookupClass()).calcLong_10(139586574964454L) ^ 0x720190E6B0C2L;
        listOfObject = new Object[11];
        listOfString = new String[11];
        StringBufferUtil18.doVoid_725();
        CONST_2644 = new int[Stage.values().length];
        try {
            StringBufferUtil18.CONST_2644[Stage.PRE.ordinal()] = 5 >> 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil18.CONST_2644[Stage.POST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_872(long l, long l2) {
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
            case 0 -> 30;
            case 1 -> 50;
            case 2 -> 23;
            case 3 -> 57;
            case 4 -> 38;
            case 5 -> 45;
            case 6 -> 34;
            case 7 -> 48;
            case 8 -> 1;
            case 9 -> 10;
            case 10 -> 3;
            case 11 -> 62;
            case 12 -> 43;
            case 13 -> 61;
            case 14 -> 46;
            case 15 -> 16;
            case 16 -> 11;
            case 17 -> 31;
            case 18 -> 25;
            case 19 -> 28;
            case 20 -> 41;
            case 21 -> 51;
            case 22 -> 40;
            case 23 -> 6;
            case 24 -> 52;
            case 25 -> 32;
            case 26 -> 13;
            case 27 -> 36;
            case 28 -> 26;
            case 29 -> 44;
            case 30 -> 15;
            case 31 -> 63;
            case 32 -> 39;
            case 33 -> 9;
            case 34 -> 17;
            case 35 -> 22;
            case 36 -> 18;
            case 37 -> 19;
            case 38 -> 5;
            case 39 -> 29;
            case 40 -> 12;
            case 41 -> 0;
            case 42 -> 59;
            case 43 -> 53;
            case 44 -> 4;
            case 45 -> 49;
            case 46 -> 60;
            case 47 -> 54;
            case 48 -> 33;
            case 49 -> 8;
            case 50 -> 42;
            case 51 -> 58;
            case 52 -> 35;
            case 53 -> 7;
            case 54 -> 56;
            case 55 -> 20;
            case 56 -> 2;
            case 57 -> 55;
            case 58 -> 27;
            case 59 -> 37;
            case 60 -> 24;
            case 61 -> 47;
            case 62 -> 14;
            default -> 21;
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
        StringBufferUtil18.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_725() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "TXlB\u0011KHBn\u001e\u000b_XA%\u000f\fL^\u0004n\u001a\u0006PO\u0004x\u0018\u0002Y^\u0004X\u0018\u0002Y^";
        objectArray[1] = Integer.TYPE;
        StringBufferUtil18.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "l\u007f\t\u0010QREF\u0015\nS\u000e_R\u0005\t\u0018\u001fXA\u0003LS\nR]\u0012LE\bVT\u0003Le\bVT\u0003Y";
        objectArray[3] = ".\u00111tF\r2\u000b3(\\\u0019\"\bx9X\u0011$\r\"t]\u00151\u000fx\u02ff";
        objectArray[4] = "-B";
        objectArray[5] = "#'6\u001e\\d(('Q=j###\u000b";
        objectArray[6] = "cVE:\u001eL%TG\u000b\nO;\u0017Fpt\u001f'\u0016Tr\u001fId\n\u0016\u000b";
        objectArray[7] = "mC\u0002i\u001bf;\u0003\u001ace\u03d4WD\u001b=^:=\u001b\u00165^";
        objectArray[8] = "On\u000eNV\u0016\tl\f\u007fd&>R\\CRM\u00198\u001aAP";
        objectArray[9] = "d9g\u0014k=\";e%f-4doLeW)jt\u0015|+#ne%";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "O3)k\u0019i\t1+Z+D(SGfOmBe- Mo";
    }

    private static Class calcClass_642(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil18.calcInt_872(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil18.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1926(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1927(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1928(long l, long l2) {
        int n = StringBufferUtil18.calcInt_872(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil18.calcClass_642(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil18.calcClass_642(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil18.calcField_1926(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil18.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil18.calcField_1927(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil18.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil18.calcClass_642(378127283688123L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1926(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1927(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1928(long l, long l2) {
        int n = StringBufferUtil18.calcInt_872(l, l2);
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
                clazz3 = StringBufferUtil18.calcClass_642(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil18.calcClass_642(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil18.calcMethod_1926(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil18.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil18.calcClass_642(378127283688123L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil18.calcMethod_1927(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil18.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil18.calcClass_642(378127283688123L, 0L);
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

    private static MethodHandle calcMethodHandle_642(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00df' || c == 'k' || c == '\u00ea' || c == 't') {
                field = StringBufferUtil18.calcField_1928(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00df' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'k' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ea' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil18.calcMethod_1928(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'X' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ef' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_872(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil18.calcMethodHandle_642(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_986(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil18.class, "calcObject_872", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

