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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class WindowViewHandlerBaseUtil
extends ToggleableModule {
    public static WindowViewHandlerBaseUtil windowViewHandlerBaseUtil;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public WindowViewHandlerBaseUtil() {
        long l = longValue ^ 0x13573B4F84B0L;
        WindowViewHandlerBaseUtil windowViewHandlerBaseUtil = this;
        long cfr_ignored_0 = 0x505E79B6A9624AB2L ^ l;
        long cfr_ignored_1 = 0x67EECEFB4FD3D8D9L ^ l;
        super("LiquidInteract", "Place blocks on top of water", ModuleCategory.WORLD);
        WindowViewHandlerBaseUtil.windowViewHandlerBaseUtil = windowViewHandlerBaseUtil;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(1926785872182276450L, 7222256150935520197L, MethodHandles.lookup().lookupClass()).calcLong_10(141932543137002L);
        listOfObject = new Object[5];
        listOfString_2 = new String[5];
        WindowViewHandlerBaseUtil.doVoid_508();
        map = new HashMap(13);
        long l = longValue ^ 0xA61C88EE282L;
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
        String string = "\u0099\u00d4\u0087*4\u00c9fe_\u007f;\u00fc\u000e\u00be\u00ccL\t\u0096\u0016\u0093\u00dd\u00a4\u00c8u\u0006\u00a0\u009a\u00d2s\u00ee\u007fe\u0018\f\u009ft\u0083\u00b8\u00bf\u0006\\h\u0011\b\u00e7\u00b4~2 \u00c2#j\u0014\u00f9\u00bc\u00afXt\u00a61\u0080&_\u0017r\u00c1\u00a5\u00d77Hn\u008a\u00af\u00b0\u00df\u001eU\u00fbH\u0082\u00c5";
        int n2 = "\u0099\u00d4\u0087*4\u00c9fe_\u007f;\u00fc\u000e\u00be\u00ccL\t\u0096\u0016\u0093\u00dd\u00a4\u00c8u\u0006\u00a0\u009a\u00d2s\u00ee\u007fe\u0018\f\u009ft\u0083\u00b8\u00bf\u0006\\h\u0011\b\u00e7\u00b4~2 \u00c2#j\u0014\u00f9\u00bc\u00afXt\u00a61\u0080&_\u0017r\u00c1\u00a5\u00d77Hn\u008a\u00af\u00b0\u00df\u001eU\u00fbH\u0082\u00c5".length();
        int n3 = 48;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = WindowViewHandlerBaseUtil.calcString_380(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_380(byte[] byArray) {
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

    private static String calcString_381(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7FA8;
        if (listOfString_1[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l2, objectArray);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = listOfString[n2].getBytes("ISO-8859-1");
            WindowViewHandlerBaseUtil.listOfString_1[n2] = WindowViewHandlerBaseUtil.calcString_380(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_577(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = WindowViewHandlerBaseUtil.calcString_381(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_642(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_576(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_2[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 3;
            case 1 -> 54;
            case 2 -> 21;
            case 3 -> 29;
            case 4 -> 25;
            case 5 -> 38;
            case 6 -> 35;
            case 7 -> 48;
            case 8 -> 40;
            case 9 -> 15;
            case 10 -> 22;
            case 11 -> 57;
            case 12 -> 16;
            case 13 -> 28;
            case 14 -> 63;
            case 15 -> 33;
            case 16 -> 43;
            case 17 -> 27;
            case 18 -> 45;
            case 19 -> 24;
            case 20 -> 12;
            case 21 -> 0;
            case 22 -> 11;
            case 23 -> 4;
            case 24 -> 34;
            case 25 -> 31;
            case 26 -> 18;
            case 27 -> 46;
            case 28 -> 8;
            case 29 -> 47;
            case 30 -> 5;
            case 31 -> 26;
            case 32 -> 1;
            case 33 -> 62;
            case 34 -> 56;
            case 35 -> 50;
            case 36 -> 61;
            case 37 -> 51;
            case 38 -> 41;
            case 39 -> 55;
            case 40 -> 60;
            case 41 -> 59;
            case 42 -> 19;
            case 43 -> 44;
            case 44 -> 17;
            case 45 -> 42;
            case 46 -> 53;
            case 47 -> 23;
            case 48 -> 49;
            case 49 -> 9;
            case 50 -> 2;
            case 51 -> 7;
            case 52 -> 14;
            case 53 -> 20;
            case 54 -> 58;
            case 55 -> 13;
            case 56 -> 52;
            case 57 -> 39;
            case 58 -> 36;
            case 59 -> 30;
            case 60 -> 10;
            case 61 -> 32;
            case 62 -> 37;
            default -> 6;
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
        WindowViewHandlerBaseUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_508() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "6 r\u007f\u00179*:p#\r-:9;2\t%<<a\u007f\f!)>;\u012c";
        objectArray[1] = "m\u000f^b\u007fzq\u0015\\>ena\u0016\u0017/afg\u0013Mbl\u007fkS_)l{w\u000f\\b``f\bU)#Bm\u0019L hLc\t\\+b}{";
        objectArray[2] = "e=3\u0010Ifn2\"_(he9&\u0005";
        objectArray[3] = "X;\r~t0Z7\u001f \u0017\u0010&P5\r\u0017vPvN\"ht\\d\u0010";
        Object[] objectArray2 = objectArray;
        objectArray[4] = "d*w\u0000g\u00051,ge\u0428yd*w\u0000g\u00051,g";
    }

    private static Class calcClass_445(long l, long l2) {
        Class<?> clazz = null;
        int n = WindowViewHandlerBaseUtil.calcInt_576(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            WindowViewHandlerBaseUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1335(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1336(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1337(long l, long l2) {
        int n = WindowViewHandlerBaseUtil.calcInt_576(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = WindowViewHandlerBaseUtil.calcClass_445(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WindowViewHandlerBaseUtil.calcClass_445(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WindowViewHandlerBaseUtil.calcField_1335(clazz3, string2, clazz2)) != null) {
                    WindowViewHandlerBaseUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WindowViewHandlerBaseUtil.calcField_1336(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WindowViewHandlerBaseUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WindowViewHandlerBaseUtil.calcClass_445(164999742426429L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1335(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1336(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1337(long l, long l2) {
        int n = WindowViewHandlerBaseUtil.calcInt_576(l, l2);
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
                String string2 = listOfString_2[n];
                int n3 = string2.indexOf(8);
                clazz3 = WindowViewHandlerBaseUtil.calcClass_445(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WindowViewHandlerBaseUtil.calcClass_445(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WindowViewHandlerBaseUtil.calcMethod_1335(clazz, string, clazz2, n2, classArray2)) != null) {
                        WindowViewHandlerBaseUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WindowViewHandlerBaseUtil.calcClass_445(164999742426429L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WindowViewHandlerBaseUtil.calcMethod_1336(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WindowViewHandlerBaseUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WindowViewHandlerBaseUtil.calcClass_445(164999742426429L, 0L);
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

    private static MethodHandle calcMethodHandle_445(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'O' || c == '\u00f5' || c == 'J' || c == '\u00eb') {
                field = WindowViewHandlerBaseUtil.calcField_1337(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'J' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = WindowViewHandlerBaseUtil.calcMethod_1337(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'q' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_578(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = WindowViewHandlerBaseUtil.calcMethodHandle_445(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_643(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WindowViewHandlerBaseUtil.class, "calcObject_577", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(WindowViewHandlerBaseUtil.class, "calcObject_578", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

