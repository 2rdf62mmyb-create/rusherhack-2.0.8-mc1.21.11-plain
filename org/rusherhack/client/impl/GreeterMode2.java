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

public final class GreeterMode2
extends Enum<GreeterMode2> {
    private static final /* synthetic */ GreeterMode2[] CONST_3914;
    public static final /* enum */ GreeterMode2 FRIENDS;
    public static final /* enum */ GreeterMode2 ALL;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(3952129523532533420L, 7143491467491063131L, MethodHandles.lookup().lookupClass()).calcLong_10(118433237894023L);
        long l = longValue ^ 0x2EC93870F0CL;
        listOfObject = new Object[16];
        listOfString = new String[16];
        GreeterMode2.doVoid_1056();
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
        String[] stringArray = new String[2];
        int n = 0;
        String string = "5to\u00a3\u00d1\u00c2\u00cd'\bgI\u00cf\u00d7\u00ec\u00f3iQ";
        int n2 = "5to\u00a3\u00d1\u00c2\u00cd'\bgI\u00cf\u00d7\u00ec\u00f3iQ".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = GreeterMode2.calcString_1083(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ALL = new GreeterMode2();
                FRIENDS = new GreeterMode2();
                CONST_3914 = GreeterMode2.getGreeterMode2Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static GreeterMode2[] values() {
        long l = longValue ^ 0x409FF9C4E9BCL;
        return (GreeterMode2[])CONST_3914.clone();
    }

    public static GreeterMode2 valueOf(String string) {
        long l = longValue ^ 0x3F7C938D778L;
        return Enum.valueOf(GreeterMode2.class, string);
    }

    private static /* synthetic */ GreeterMode2[] getGreeterMode2Array() {
        long l = longValue ^ 0x7F2849541404L;
        GreeterMode2[] greeterMode2Array = new GreeterMode2[2];
        greeterMode2Array[5 >> 3] = ALL;
        greeterMode2Array[4 ^ 5] = FRIENDS;
        return greeterMode2Array;
    }

    private GreeterMode2() {
        int n2 = n;
        GreeterMode2 greeterMode2 = this;
    }

    private static String calcString_1083(byte[] byArray) {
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

    private static int calcInt_1318(long l, long l2) {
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
            case 0 -> 3;
            case 1 -> 41;
            case 2 -> 37;
            case 3 -> 25;
            case 4 -> 30;
            case 5 -> 10;
            case 6 -> 55;
            case 7 -> 20;
            case 8 -> 14;
            case 9 -> 45;
            case 10 -> 39;
            case 11 -> 28;
            case 12 -> 56;
            case 13 -> 42;
            case 14 -> 58;
            case 15 -> 50;
            case 16 -> 51;
            case 17 -> 9;
            case 18 -> 33;
            case 19 -> 46;
            case 20 -> 54;
            case 21 -> 61;
            case 22 -> 8;
            case 23 -> 62;
            case 24 -> 40;
            case 25 -> 5;
            case 26 -> 34;
            case 27 -> 4;
            case 28 -> 63;
            case 29 -> 35;
            case 30 -> 29;
            case 31 -> 23;
            case 32 -> 17;
            case 33 -> 31;
            case 34 -> 2;
            case 35 -> 13;
            case 36 -> 36;
            case 37 -> 57;
            case 38 -> 24;
            case 39 -> 26;
            case 40 -> 12;
            case 41 -> 22;
            case 42 -> 11;
            case 43 -> 43;
            case 44 -> 48;
            case 45 -> 1;
            case 46 -> 44;
            case 47 -> 19;
            case 48 -> 6;
            case 49 -> 0;
            case 50 -> 49;
            case 51 -> 16;
            case 52 -> 47;
            case 53 -> 59;
            case 54 -> 18;
            case 55 -> 7;
            case 56 -> 38;
            case 57 -> 60;
            case 58 -> 15;
            case 59 -> 21;
            case 60 -> 53;
            case 61 -> 32;
            case 62 -> 52;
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
        GreeterMode2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1056() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "!\u000eU/2\u000f=\u0014Ws(\u001b-\u0017\u001cb,\u0013+\u0012F/)\u0017>\u0010\u001c\u053e";
        objectArray[1] = "\u0013[u3U>:bi)Wb vy*\u001cs$~\u007f/F>!zj-\u001c\u052fs";
        objectArray[2] = "r\u00016\\Hi[8*FJ5A,:E\u0001$E$<@[i@ )B\u0001\u0578\u0012";
        objectArray[3] = "^5y]WWB/{\u0001MCR,0\u0010IKT)j]LOA+0\u010f";
        objectArray[4] = "/#^/x\t$,O`\u0005\u00117+F)";
        objectArray[5] = ".8h\u001b\u0019/2\"jG\u0003;\"!!V\u0004($dlZ\u00067 $k\u001b\u000e\"\"/\u007fA\u00025/9!v\u00047,+aQ.\"\"/\u007fA\u00025/";
        objectArray[6] = ">gA\u0003nm5hPL\u0005o!k";
        objectArray[7] = "|\u0004\u001e USw\u000b\u000fo8Sw\u0016\u001b";
        objectArray[8] = "x\u0007#\u0016!is\b2Y@gx\u00036\u0003";
        objectArray[9] = "\u0000%\\\u001a|x\\pZhVF \u0006e$C\u001c\u0000%\\\u001a|x\\pZ";
        objectArray[10] = "t?{8R-(j}J\u049cI,6=(\rqg0iu6";
        objectArray[11] = "g,B:,M;yDH\u0001mBB\\&7[b&\u0000s1";
        objectArray[12] = "SD)\u0010mfQ\u001b|IT{\u0006\u00101\u001c\u0013koIu\u00161<\u0011\u0012%I9\u0005TN*\u001c-d^\u0018-MT9_\u0011-H7;\u0000Dtq";
        objectArray[13] = "S)4JxE\u000f/1O\u0004\u011eiu5@iN\b\u007fcG87RtiK}VX\"n\u001a\u0004";
        objectArray[14] = "zn\bO{`,g\u0004H\u0000*A,CWm\u007f &\u0015P<\u0006z-\u001f\\ygp{\u0018\r\u0000";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u001c5S\u0018ju@`Uj\u044a\u0011D<\u0015\b5)\u000f:AU";
    }

    private static Class calcClass_944(long l, long l2) {
        Class<?> clazz = null;
        int n = GreeterMode2.calcInt_1318(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            GreeterMode2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2832(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2833(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2834(long l, long l2) {
        int n = GreeterMode2.calcInt_1318(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = GreeterMode2.calcClass_944(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GreeterMode2.calcClass_944(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GreeterMode2.calcField_2832(clazz3, string2, clazz2)) != null) {
                    GreeterMode2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GreeterMode2.calcField_2833(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GreeterMode2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GreeterMode2.calcClass_944(577655883961374L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2832(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2833(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2834(long l, long l2) {
        int n = GreeterMode2.calcInt_1318(l, l2);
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
                clazz3 = GreeterMode2.calcClass_944(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GreeterMode2.calcClass_944(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GreeterMode2.calcMethod_2832(clazz, string, clazz2, n2, classArray2)) != null) {
                        GreeterMode2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GreeterMode2.calcClass_944(577655883961374L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GreeterMode2.calcMethod_2833(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GreeterMode2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GreeterMode2.calcClass_944(577655883961374L, 0L);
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

    private static MethodHandle calcMethodHandle_944(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cf' || c == '\u00df' || c == 'E' || c == 'G') {
                field = GreeterMode2.calcField_2834(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cf' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00df' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'E' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = GreeterMode2.calcMethod_2834(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'A' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'P' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1324(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = GreeterMode2.calcMethodHandle_944(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1513(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GreeterMode2.class, "calcObject_1324", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

