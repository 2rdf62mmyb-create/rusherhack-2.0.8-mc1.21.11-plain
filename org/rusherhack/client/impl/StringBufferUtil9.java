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

public final class StringBufferUtil9 {
    public static final /* synthetic */ int[] CONST_1818;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(-5022392246062206474L, 5979660496062776313L, MethodHandles.lookup().lookupClass()).calcLong_10(92140779498592L) ^ 0x2E1E0105DDA6L;
        listOfObject = new Object[12];
        listOfString = new String[12];
        StringBufferUtil9.doVoid_527();
        CONST_1818 = new int[Stage.values().length];
        try {
            StringBufferUtil9.CONST_1818[Stage.PRE.ordinal()] = 3 >> 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil9.CONST_1818[Stage.ON.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil9.CONST_1818[Stage.POST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_607(long l, long l2) {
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
            case 0 -> 53;
            case 1 -> 30;
            case 2 -> 40;
            case 3 -> 14;
            case 4 -> 21;
            case 5 -> 0;
            case 6 -> 56;
            case 7 -> 47;
            case 8 -> 36;
            case 9 -> 29;
            case 10 -> 46;
            case 11 -> 5;
            case 12 -> 4;
            case 13 -> 18;
            case 14 -> 41;
            case 15 -> 12;
            case 16 -> 35;
            case 17 -> 58;
            case 18 -> 28;
            case 19 -> 17;
            case 20 -> 1;
            case 21 -> 45;
            case 22 -> 13;
            case 23 -> 54;
            case 24 -> 60;
            case 25 -> 33;
            case 26 -> 10;
            case 27 -> 61;
            case 28 -> 3;
            case 29 -> 38;
            case 30 -> 26;
            case 31 -> 7;
            case 32 -> 25;
            case 33 -> 23;
            case 34 -> 62;
            case 35 -> 31;
            case 36 -> 48;
            case 37 -> 24;
            case 38 -> 2;
            case 39 -> 15;
            case 40 -> 11;
            case 41 -> 55;
            case 42 -> 52;
            case 43 -> 43;
            case 44 -> 39;
            case 45 -> 50;
            case 46 -> 20;
            case 47 -> 37;
            case 48 -> 22;
            case 49 -> 16;
            case 50 -> 6;
            case 51 -> 49;
            case 52 -> 19;
            case 53 -> 34;
            case 54 -> 32;
            case 55 -> 57;
            case 56 -> 8;
            case 57 -> 59;
            case 58 -> 51;
            case 59 -> 44;
            case 60 -> 9;
            case 61 -> 63;
            case 62 -> 42;
            default -> 27;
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
        StringBufferUtil9.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_527() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Wd77pcK~5kjw[}~zmd]85ogxL8#mcq]8\u0003mcq]";
        objectArray[1] = Integer.TYPE;
        StringBufferUtil9.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "\u0005zf2[z,Cz(Y&6Wj+\u001271DlnY\";X}nO ?Qlno ?Ql{";
        objectArray[3] = "7uN\u001f\u007fE+oLCeQ;l\u0007RaY=i]\u001fd](k\u0007\u01a2";
        objectArray[4] = "1=";
        objectArray[5] = "1\u0006{\u0011\u001fV:\tj^~X1\u0002n\u0004";
        objectArray[6] = "z\u000eC0.n%\u001cLA?h\"\u001aL:A87\f^3>fzZ@A";
        objectArray[7] = "aTcV\u000f+5\u0005`O\u007f\u059e[\u000e*VD}c\t5_\u0001";
        objectArray[8] = "\u0002\u0016\t'\u0017=]\u0004\u0006V \bs\u007fW?\u001a#Q\u0010\b-\u0015";
        objectArray[9] = ".D@G\u0004>qVO6\f+~LD_\u000fQiR[NW4|RP6";
        objectArray[10] = "E).\\V?\u001a;!-~\u0016y|%OH?\u0016#7@";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "L\u0016e[[\u0014\u0013\u0004j*l<+#\u0007\u0016]\u0019\u0001\u0010hIO\u0016";
    }

    private static Class calcClass_462(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil9.calcInt_607(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil9.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1386(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1387(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1388(long l, long l2) {
        int n = StringBufferUtil9.calcInt_607(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil9.calcClass_462(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil9.calcClass_462(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil9.calcField_1386(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil9.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil9.calcField_1387(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil9.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil9.calcClass_462(417436811830740L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1386(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1387(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1388(long l, long l2) {
        int n = StringBufferUtil9.calcInt_607(l, l2);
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
                clazz3 = StringBufferUtil9.calcClass_462(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil9.calcClass_462(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil9.calcMethod_1386(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil9.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil9.calcClass_462(417436811830740L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil9.calcMethod_1387(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil9.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil9.calcClass_462(417436811830740L, 0L);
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

    private static MethodHandle calcMethodHandle_462(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00de' || c == '\u00ff' || c == '\u00c5' || c == 'o') {
                field = StringBufferUtil9.calcField_1388(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00de' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ff' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil9.calcMethod_1388(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_606(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil9.calcMethodHandle_462(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_677(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil9.class, "calcObject_606", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

