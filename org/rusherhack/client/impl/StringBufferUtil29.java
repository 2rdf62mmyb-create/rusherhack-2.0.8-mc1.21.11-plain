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
import org.rusherhack.client.api.feature.hud.HudElement$Alignment;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil29 {
    public static final /* synthetic */ int[] CONST_3622;
    public static final /* synthetic */ int[] CONST_3623;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(-514374377466245989L, -2017157365607383609L, MethodHandles.lookup().lookupClass()).calcLong_10(96767530003817L) ^ 0xF93CE438592L;
        listOfObject = new Object[24];
        listOfString = new String[24];
        StringBufferUtil29.doVoid_987();
        CONST_3622 = new int[HudElement$SnapPoint.values().length];
        try {
            StringBufferUtil29.CONST_3622[HudElement$SnapPoint.TOP_CENTER.ordinal()] = 2 ^ 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil29.CONST_3622[HudElement$SnapPoint.TOP_RIGHT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil29.CONST_3622[HudElement$SnapPoint.BOTTOM_LEFT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil29.CONST_3622[HudElement$SnapPoint.BOTTOM_RIGHT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        CONST_3623 = new int[HudElement$Alignment.values().length];
        try {
            StringBufferUtil29.CONST_3623[HudElement$Alignment.TOP_LEFT.ordinal()] = 3 & 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil29.CONST_3623[HudElement$Alignment.BOTTOM_LEFT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil29.CONST_3623[HudElement$Alignment.TOP_RIGHT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil29.CONST_3623[HudElement$Alignment.BOTTOM_RIGHT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil29.CONST_3623[HudElement$Alignment.TOP_CENTER.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_1228(long l, long l2) {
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
            case 0 -> 62;
            case 1 -> 41;
            case 2 -> 4;
            case 3 -> 38;
            case 4 -> 33;
            case 5 -> 24;
            case 6 -> 54;
            case 7 -> 3;
            case 8 -> 7;
            case 9 -> 0;
            case 10 -> 40;
            case 11 -> 18;
            case 12 -> 32;
            case 13 -> 6;
            case 14 -> 30;
            case 15 -> 15;
            case 16 -> 56;
            case 17 -> 23;
            case 18 -> 45;
            case 19 -> 35;
            case 20 -> 14;
            case 21 -> 28;
            case 22 -> 17;
            case 23 -> 21;
            case 24 -> 16;
            case 25 -> 49;
            case 26 -> 39;
            case 27 -> 42;
            case 28 -> 22;
            case 29 -> 37;
            case 30 -> 26;
            case 31 -> 55;
            case 32 -> 13;
            case 33 -> 9;
            case 34 -> 52;
            case 35 -> 11;
            case 36 -> 57;
            case 37 -> 44;
            case 38 -> 29;
            case 39 -> 51;
            case 40 -> 31;
            case 41 -> 43;
            case 42 -> 12;
            case 43 -> 48;
            case 44 -> 60;
            case 45 -> 63;
            case 46 -> 58;
            case 47 -> 25;
            case 48 -> 61;
            case 49 -> 5;
            case 50 -> 36;
            case 51 -> 1;
            case 52 -> 27;
            case 53 -> 47;
            case 54 -> 34;
            case 55 -> 59;
            case 56 -> 50;
            case 57 -> 19;
            case 58 -> 10;
            case 59 -> 8;
            case 60 -> 46;
            case 61 -> 20;
            case 62 -> 2;
            default -> 53;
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
        StringBufferUtil29.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_987() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "2\u000em\u0000b^.\u0014o\\xJ>\u0017$M|B8\u0012~\u0000q[4RlKq_(\u000eo\u0000x^9RB[tn1\u0019gK~_y=fGwE0\u0019dZ";
        objectArray[1] = "k5=\u0015v*w/?Il>g,tXh6a).\u0015e/mi<^e+q5?\u0015l*`i\u0012N`\u001ah\"7^j+ \u00144Zt\u000fk.4O";
        objectArray[2] = Integer.TYPE;
        StringBufferUtil29.listOfString[2] = "java/lang/Integer";
        objectArray[3] = "5r4h/\u0014\u001cK(r-H\u0006_8qfY\u0002W>t<\u0014\u000fN24._\u000fJ.h-\u0014\u0006K?4\u0000O\n{7\u007f%_\u0000J\u007fI&[\u001en4s&NU";
        objectArray[4] = "Q\u001a\u0001]2Xx#\u001dG0\u0004b7\rD{\u0015f?\u000bA!Xk&\u0007\u00013\u0013k\"\u001b]0Xb#\n\u0001\u001d\u0003n\u0013\u0002J8\u0013d\"Jn9\u001fm8\u0003J;\u00021";
        objectArray[5] = "t\u0013\u000f 7Vh\t\r|-Bx\nFm)J~\u000f\u001c ,Nk\rF\u04eb";
        objectArray[6] = "x?";
        objectArray[7] = "\u001bA";
        objectArray[8] = "\u0013]\u0019r4\u0012\u0018R\b=U\u001c\u0013Y\fg";
        objectArray[9] = " \u0007\u0000\u0013|29W\u0000*B\u0013\u0013k&gX\b\u0006fmA%9r^\u000bXu9";
        objectArray[10] = "|.q\u001f\u007f,e~q&W\rKI[cJ\u000eZ[@&vqz,~@o!z";
        objectArray[11] = "2\f@?07+\\@\u0006\u0018\u0016\u0005kjC\u0005\u000b\u0018xmZR:bZ\u0014d4#2Z";
        objectArray[12] = "\u0014029\u000ep\u000bb=ZT;\bm%3WA]c=gI}[v/c3";
        objectArray[13] = "(yAN\u0007b7+N-D:<8]V:ie>WSH:;>^-";
        objectArray[14] = "F|\u001cvE$_,\u001cOY+I:\u001c4'x]~\btF.\u00105\u000eO";
        objectArray[15] = "U:u\u0003J2Jhz`=DyZC% GhHX`\u0007?Te9Q\u0018m[";
        objectArray[16] = "Uo%R\u0010qL?%k.Pf\u0003\f&<K>?s\u0006KuX&#\u0006";
        objectArray[17] = "e3\u001dL)\u0016za\u0012/H`MX'bR{XUl_(Vv2]@zY";
        objectArray[18] = "h\u0016&\u0001\u001b,wD)bzZ@}\r#i]D*'^W~%\u001b8\fX";
        objectArray[19] = "Ga\u0014\u000ee\u0011^1\u00147[0t\r#vH7pZ\u0012\fjNN<\u000b\\j";
        objectArray[20] = "\u000f\u0005\u0019\n,l\u0010W\u0016i[\u001a#e/,F\u0007>v(5\u0011-CH\u000bT 2\u0011G";
        objectArray[21] = "\u0002)<U&kE-aS\u001b\u04919on\u0005&`G0c\u0016p";
        objectArray[22] = "\u0016y[\u0000\u0019\u0005\u000f)[9\u001c\u0019\u0011#PP\u001fcD-H\u0004\u0001_B8Z\u0000{";
        Object[] objectArray2 = objectArray;
        objectArray[23] = "W7$@r_\u00103yFO\u046flqv\u0010rT\u0012.{\u0003$";
    }

    private static Class calcClass_885(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil29.calcInt_1228(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil29.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2655(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2656(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2657(long l, long l2) {
        int n = StringBufferUtil29.calcInt_1228(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil29.calcClass_885(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil29.calcClass_885(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil29.calcField_2655(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil29.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil29.calcField_2656(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil29.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil29.calcClass_885(624506207358980L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2655(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2656(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2657(long l, long l2) {
        int n = StringBufferUtil29.calcInt_1228(l, l2);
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
                clazz3 = StringBufferUtil29.calcClass_885(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil29.calcClass_885(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil29.calcMethod_2655(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil29.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil29.calcClass_885(624506207358980L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil29.calcMethod_2656(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil29.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil29.calcClass_885(624506207358980L, 0L);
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

    private static MethodHandle calcMethodHandle_885(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'a' || c == '\u00f3' || c == 'q' || c == '\u00a2') {
                field = StringBufferUtil29.calcField_2657(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'a' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'q' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil29.calcMethod_2657(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1238(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil29.calcMethodHandle_885(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1411(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil29.class, "calcObject_1238", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

