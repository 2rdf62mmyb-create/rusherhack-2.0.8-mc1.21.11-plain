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

public final class StringBufferUtil25 {
    public static final /* synthetic */ int[] CONST_3371;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(-5245823419446823657L, -2104253666580517886L, MethodHandles.lookup().lookupClass()).calcLong_10(25499162727094L) ^ 0x6F1486191BCEL;
        listOfObject = new Object[11];
        listOfString = new String[11];
        StringBufferUtil25.doVoid_925();
        CONST_3371 = new int[Stage.values().length];
        try {
            StringBufferUtil25.CONST_3371[Stage.PRE.ordinal()] = 3 & 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil25.CONST_3371[Stage.POST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_1145(long l, long l2) {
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
            case 0 -> 17;
            case 1 -> 5;
            case 2 -> 35;
            case 3 -> 2;
            case 4 -> 10;
            case 5 -> 42;
            case 6 -> 37;
            case 7 -> 46;
            case 8 -> 63;
            case 9 -> 62;
            case 10 -> 36;
            case 11 -> 16;
            case 12 -> 34;
            case 13 -> 52;
            case 14 -> 58;
            case 15 -> 12;
            case 16 -> 60;
            case 17 -> 20;
            case 18 -> 59;
            case 19 -> 32;
            case 20 -> 39;
            case 21 -> 8;
            case 22 -> 24;
            case 23 -> 47;
            case 24 -> 45;
            case 25 -> 21;
            case 26 -> 6;
            case 27 -> 4;
            case 28 -> 22;
            case 29 -> 25;
            case 30 -> 26;
            case 31 -> 18;
            case 32 -> 54;
            case 33 -> 57;
            case 34 -> 19;
            case 35 -> 33;
            case 36 -> 49;
            case 37 -> 29;
            case 38 -> 41;
            case 39 -> 53;
            case 40 -> 30;
            case 41 -> 1;
            case 42 -> 9;
            case 43 -> 7;
            case 44 -> 27;
            case 45 -> 50;
            case 46 -> 40;
            case 47 -> 14;
            case 48 -> 43;
            case 49 -> 3;
            case 50 -> 0;
            case 51 -> 11;
            case 52 -> 61;
            case 53 -> 51;
            case 54 -> 56;
            case 55 -> 48;
            case 56 -> 31;
            case 57 -> 44;
            case 58 -> 55;
            case 59 -> 13;
            case 60 -> 28;
            case 61 -> 15;
            case 62 -> 38;
            default -> 23;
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
        StringBufferUtil25.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_925() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0001\u007fzV6C\u001dex\n,W\rf3\u001b+D\u000b#x\u000e!X\u001a#n\f%Q\u000b#N\f%Q\u000b";
        objectArray[1] = "\u001bI}{~\u0019\u0007S\u007f'd\r\u0017P46`\u0005\u0011Un{e\u0001\u0004W4\u0422";
        objectArray[2] = "\rq";
        objectArray[3] = Integer.TYPE;
        StringBufferUtil25.listOfString[3] = "java/lang/Integer";
        objectArray[4] = "\u0016f{-\u0010/?_g7\u0012s%Kw4Yb\"Xqq\u0012w(D`q\u0004u,Mqq$u,Mqd";
        objectArray[5] = "\u000fyJhX\u000b\u0004v['9\u0005\u000f}_}";
        objectArray[6] = "l4]0ZGv(]^\u001bPk.I%e\u0003\u007f=\u001d=^Rk/Z^";
        objectArray[7] = "Jf,D4BPz,*Sfd\u00016MrR\u0016\u007f,Qr";
        objectArray[8] = "Pni\u0011!B\u00141:\u0010\u001b\u0418ii7Z*GV0(\u001eg";
        objectArray[9] = "\u000eD&3\u007fs\u0014X&]'w\u0001B94$\rW[g?'5S[:<@";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "?M e*O%Q \u000bMv\u0007vYhrH2\u0015'rnH";
    }

    private static Class calcClass_827(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil25.calcInt_1145(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil25.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2481(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2482(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2483(long l, long l2) {
        int n = StringBufferUtil25.calcInt_1145(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil25.calcClass_827(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil25.calcClass_827(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil25.calcField_2481(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil25.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil25.calcField_2482(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil25.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil25.calcClass_827(399508869742189L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2481(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2482(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2483(long l, long l2) {
        int n = StringBufferUtil25.calcInt_1145(l, l2);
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
                clazz3 = StringBufferUtil25.calcClass_827(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil25.calcClass_827(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil25.calcMethod_2481(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil25.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil25.calcClass_827(399508869742189L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil25.calcMethod_2482(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil25.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil25.calcClass_827(399508869742189L, 0L);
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

    private static MethodHandle calcMethodHandle_827(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00de' || c == '\u00f6' || c == '\u00e7' || c == 'p') {
                field = StringBufferUtil25.calcField_2483(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00de' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e7' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil25.calcMethod_2483(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1151(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil25.calcMethodHandle_827(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1312(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil25.class, "calcObject_1151", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

