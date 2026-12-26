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
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.Direction;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil {
    public static final /* synthetic */ int[] CONST_765;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        long l = VectorUtil.calcUtil3_2(5961973391123055145L, -6070566971551332390L, MethodHandles.lookup().lookupClass()).calcLong_10(201272885929898L) ^ 0x4FAE7D318817L;
        listOfObject = new Object[15];
        listOfString = new String[15];
        CipherUtil.doVoid_295();
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long l2 = 6113926999676557413L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        long l3 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        CONST_765 = new int[Direction.values().length];
        try {
            CipherUtil.CONST_765[Direction.UP.ordinal()] = 3 & 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            CipherUtil.CONST_765[Direction.DOWN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            CipherUtil.CONST_765[Direction.NORTH.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            CipherUtil.CONST_765[Direction.SOUTH.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            CipherUtil.CONST_765[Direction.WEST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            CipherUtil.CONST_765[Direction.EAST.ordinal()] = (int)l3;
            return;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            CipherUtil.listOfString[2] = "java/lang/Integer";
            return;
        }
    }

    private static int calcInt_309(long l, long l2) {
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
            case 0 -> 13;
            case 1 -> 55;
            case 2 -> 4;
            case 3 -> 3;
            case 4 -> 15;
            case 5 -> 9;
            case 6 -> 37;
            case 7 -> 50;
            case 8 -> 31;
            case 9 -> 51;
            case 10 -> 34;
            case 11 -> 24;
            case 12 -> 33;
            case 13 -> 42;
            case 14 -> 46;
            case 15 -> 22;
            case 16 -> 25;
            case 17 -> 23;
            case 18 -> 49;
            case 19 -> 17;
            case 20 -> 20;
            case 21 -> 53;
            case 22 -> 28;
            case 23 -> 10;
            case 24 -> 62;
            case 25 -> 18;
            case 26 -> 45;
            case 27 -> 44;
            case 28 -> 8;
            case 29 -> 19;
            case 30 -> 26;
            case 31 -> 47;
            case 32 -> 39;
            case 33 -> 41;
            case 34 -> 38;
            case 35 -> 35;
            case 36 -> 61;
            case 37 -> 2;
            case 38 -> 21;
            case 39 -> 12;
            case 40 -> 56;
            case 41 -> 11;
            case 42 -> 40;
            case 43 -> 27;
            case 44 -> 59;
            case 45 -> 48;
            case 46 -> 57;
            case 47 -> 58;
            case 48 -> 43;
            case 49 -> 7;
            case 50 -> 1;
            case 51 -> 6;
            case 52 -> 60;
            case 53 -> 63;
            case 54 -> 14;
            case 55 -> 16;
            case 56 -> 32;
            case 57 -> 0;
            case 58 -> 30;
            case 59 -> 52;
            case 60 -> 29;
            case 61 -> 5;
            case 62 -> 54;
            default -> 36;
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
        CipherUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_295() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Z0}k/]Z0j7#R@{j)#GG\n;vw\u0004";
        objectArray[1] = "@Gg5!\u0015vbg56Izm}~6Wzxz\u000fg\b.;2";
        objectArray[2] = Integer.TYPE;
        CipherUtil.listOfString[2] = "java/lang/Integer";
        objectArray[3] = "\u000e&\u007f\u0010I\u001b\u0012<}LS\u000f\u0002?6]W\u0007\u0004:l\u0010R\u0003\u001186L^\u0000\u00051j\u0010\u00e9";
        objectArray[4] = "D\u0004";
        objectArray[5] = "D:3\u0011\u000eqO5\"^o\u007fD>&\u0004";
        objectArray[6] = "Q\u001bcz*\u0015Z\u0016c\u000bo\u001cY\u0006tp\u0011L\u0003\n\u007fb*\u0016GB{\u000b";
        objectArray[7] = "\u0005Y'P;\u000e\u000eT'!g\u0014\u0005X;HdnP[2Gq\u0000T[7Y\u0000";
        objectArray[8] = "\"[L'\"\u000b)VLVw\n#_Z\u0001 Rv\u0000\bVu\u000b4J\r6~\u00064";
        objectArray[9] = "n TOV\u000be-T>\u0003\no$BiTR:|\u0015>\u0001\u000bx1\u0015^\n\u0006x";
        objectArray[10] = "SQ~Qn*X\\~ ;+RUhwls\u0007\n? 9*E@?@2'E";
        objectArray[11] = "u\u0018jJbp~\u0015j;7qt\u001c|l`)!C!;5pc\t+[>}c";
        objectArray[12] = "|5\u0019\u001ar_w8\u0019k'^}1\u000f<p\u0006(n^k%_j$X\u000b.Rj";
        objectArray[13] = "/0=1O\u0006$==@\u001a\u0007.4+\u0017M_{k{@\u0018\u00069!| \u0013\u000b9";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "|iQ r\u0010:>Rz\u0015\u023fF?B%h\u001f6fA'm";
    }

    private static Class calcClass_273(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil.calcInt_309(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_819(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_820(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_821(long l, long l2) {
        int n = CipherUtil.calcInt_309(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil.calcClass_273(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil.calcClass_273(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil.calcField_819(clazz3, string2, clazz2)) != null) {
                    CipherUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil.calcField_820(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil.calcClass_273(371733632719409L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_819(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_820(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_821(long l, long l2) {
        int n = CipherUtil.calcInt_309(l, l2);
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
                clazz3 = CipherUtil.calcClass_273(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil.calcClass_273(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil.calcMethod_819(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil.calcClass_273(371733632719409L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil.calcMethod_820(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil.calcClass_273(371733632719409L, 0L);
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

    private static MethodHandle calcMethodHandle_273(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ea' || c == 'r' || c == 'U' || c == '\u00ec') {
                field = CipherUtil.calcField_821(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ea' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'r' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'U' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil.calcMethod_821(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'i' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ed' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_334(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil.calcMethodHandle_273(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_353(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil.class, "calcObject_334", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

