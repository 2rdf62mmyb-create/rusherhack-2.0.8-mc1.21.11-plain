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
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class Mode22_2
extends Enum<Mode22_2> {
    public static final /* enum */ Mode22_2 CUSTOM;
    public static final /* enum */ Mode22_2 LONG;
    public static final /* enum */ Mode22_2 LOGO;
    private static final /* synthetic */ Mode22_2[] CONST_2300;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private static /* synthetic */ Mode22_2[] getMode22_2Array() {
        long l = longValue ^ 0x6EB574BBC1FEL;
        Mode22_2[] mode22_2Array = new Mode22_2[3];
        mode22_2Array[3 >> 2] = LOGO;
        mode22_2Array[5 >> 2] = LONG;
        mode22_2Array[2] = CUSTOM;
        return mode22_2Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-1690030638978592806L, -7020432017297206652L, MethodHandles.lookup().lookupClass()).calcLong_10(111864146956510L);
        long l = longValue ^ 0x6E67F63BA9DCL;
        listOfObject = new Object[17];
        listOfString = new String[17];
        Mode22_2.doVoid_633();
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u00f0\u00bb\u00f3\u00d7\u0087\u0012\u0097\u0016\bc'\u00e6FJ\u00b8\u00e3\u0094\b\u00d1\u00daD*\u00d3\u001a7\u0000";
        int n2 = "\u00f0\u00bb\u00f3\u00d7\u0087\u0012\u0097\u0016\bc'\u00e6FJ\u00b8\u00e3\u0094\b\u00d1\u00daD*\u00d3\u001a7\u0000".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Mode22_2.calcString_541(byArray3).intern();
            if ((n4 += n3) >= n2) {
                LOGO = new Mode22_2();
                LONG = new Mode22_2();
                CUSTOM = new Mode22_2();
                CONST_2300 = Mode22_2.getMode22_2Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Mode22_2[] values() {
        long l = longValue ^ 0x1E43A67AC908L;
        return (Mode22_2[])CONST_2300.clone();
    }

    public static Mode22_2 valueOf(String string) {
        long l = longValue ^ 0x60696F49E01CL;
        return Enum.valueOf(Mode22_2.class, string);
    }

    private Mode22_2() {
        int n2 = n;
        Mode22_2 mode22_2 = this;
    }

    private static String calcString_541(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static int calcInt_750(long l, long l2) {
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
            case 1 -> 27;
            case 2 -> 43;
            case 3 -> 26;
            case 4 -> 34;
            case 5 -> 61;
            case 6 -> 60;
            case 7 -> 30;
            case 8 -> 56;
            case 9 -> 52;
            case 10 -> 24;
            case 11 -> 50;
            case 12 -> 16;
            case 13 -> 49;
            case 14 -> 25;
            case 15 -> 11;
            case 16 -> 14;
            case 17 -> 7;
            case 18 -> 20;
            case 19 -> 47;
            case 20 -> 19;
            case 21 -> 9;
            case 22 -> 35;
            case 23 -> 2;
            case 24 -> 32;
            case 25 -> 10;
            case 26 -> 33;
            case 27 -> 42;
            case 28 -> 29;
            case 29 -> 0;
            case 30 -> 57;
            case 31 -> 63;
            case 32 -> 48;
            case 33 -> 36;
            case 34 -> 44;
            case 35 -> 46;
            case 36 -> 62;
            case 37 -> 39;
            case 38 -> 31;
            case 39 -> 21;
            case 40 -> 37;
            case 41 -> 4;
            case 42 -> 41;
            case 43 -> 38;
            case 44 -> 6;
            case 45 -> 18;
            case 46 -> 1;
            case 47 -> 58;
            case 48 -> 28;
            case 49 -> 40;
            case 50 -> 55;
            case 51 -> 5;
            case 52 -> 15;
            case 53 -> 45;
            case 54 -> 13;
            case 55 -> 12;
            case 56 -> 59;
            case 57 -> 3;
            case 58 -> 53;
            case 59 -> 22;
            case 60 -> 23;
            case 61 -> 51;
            case 62 -> 54;
            default -> 8;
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
        Mode22_2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_633() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "~x6VW\u0011bb4\nM\u0005ra\u007f\u001bI\rtd%VL\taf\u007f\u024c";
        objectArray[1] = "\u0002`\u0005N\u007f1+Y\u0019T}m1M\tW6|5E\u000fRl10A\u001aP6\u022bb";
        objectArray[2] = "i7|7bQu-~kxEe.5z|Mc+o7yIv)5\u03b0";
        objectArray[3] = "m\u0015&J#hf\u001a7\u0005^pu\u001d>L";
        objectArray[4] = "s\u0011\u001dG{so\u000b\u001f\u001bag\u007f\bT\nftyM\u0019\u0006dk}\r\u001eGht{\u0016\u0017\fgr20\u000e\u001b`h{ \u001b\u0019}sn\u0006";
        objectArray[5] = ";8bZ,P07s\u0015GR$4";
        objectArray[6] = "\nl|M`,\u0001cm\u0002\r,\u0001~y";
        objectArray[7] = "UP?3U/|i#)Wsf}3*\u001cbbu5/F/gq -\u001c\u02355";
        objectArray[8] = "y\u0002$ut\u0016r\r5:\u0015\u0018y\u00061`";
        objectArray[9] = "H\u001aYHk#\u0010JO,\u00b0\u001aH\u0019[M2t\u000fNVUW";
        objectArray[10] = "F\u007f\u001ad9S\u001e/\f\u0000A-4\u0007q=:\u0001\u001f|Hej\u0017";
        objectArray[11] = "\u0015SHr\u001ayGW\r*`o.\u0003O3\u0000$Q@\u001f2\u0012C\u0014\u0007\t+\u0007<WW\b9`";
        objectArray[12] = "=1S\u0003|?;k\u0002\u0012\u0003yhiG\u0015Di\u00011V\u001adzz1\u0000\u0001}\u0007;3B\u0018dxxcC\n\u0003;=dA\u0007;=g5Px";
        objectArray[13] = "LB-C>m\u0014\u0012;'I\t*!\u0001b\u0002iN\u0016\"\u001b;1\u001e\u0000";
        objectArray[14] = "\\Ms\u0003\u001bs\u0004\u001deg\u01fdJ\\Nq\u0006B$\u001b\u0019|\u001e";
        objectArray[15] = "\br+\u0001XcP\"=e \u001ds\u0002@X[1Qqy\u0000\u000b'";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "<A@ht\u007fb\u0006Cx\u0019\u0018\u0006ADyy\"y\u0002\u0014xkE<E\u0002a~:\u007f\u0015\u0003s\u0019";
    }

    private static Class calcClass_559(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode22_2.calcInt_750(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode22_2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1677(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1678(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1679(long l, long l2) {
        int n = Mode22_2.calcInt_750(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode22_2.calcClass_559(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode22_2.calcClass_559(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode22_2.calcField_1677(clazz3, string2, clazz2)) != null) {
                    Mode22_2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode22_2.calcField_1678(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode22_2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode22_2.calcClass_559(616960178599178L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1677(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1678(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1679(long l, long l2) {
        int n = Mode22_2.calcInt_750(l, l2);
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
                clazz3 = Mode22_2.calcClass_559(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode22_2.calcClass_559(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode22_2.calcMethod_1677(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode22_2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode22_2.calcClass_559(616960178599178L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode22_2.calcMethod_1678(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode22_2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode22_2.calcClass_559(616960178599178L, 0L);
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

    private static MethodHandle calcMethodHandle_559(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fa' || c == 'H' || c == '\u00fc' || c == 'e') {
                field = Mode22_2.calcField_1679(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode22_2.calcMethod_1679(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ee' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_748(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode22_2.calcMethodHandle_559(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_841(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode22_2.class, "calcObject_748", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

