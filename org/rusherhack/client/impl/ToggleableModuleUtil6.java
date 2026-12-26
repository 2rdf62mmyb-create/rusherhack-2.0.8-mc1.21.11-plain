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

public final class ToggleableModuleUtil6
extends ToggleableModule {
    public static ToggleableModuleUtil6 toggleableModuleUtil6;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public ToggleableModuleUtil6() {
        long l = longValue ^ 0xE58CA55B0FCL;
        ToggleableModuleUtil6 toggleableModuleUtil6 = this;
        long cfr_ignored_0 = 0x767CAD7AD335282CL ^ l;
        long cfr_ignored_1 = 0x6A54E4C99E026A4FL ^ l;
        super("MultiTask", "Allows you to interact while eating", ModuleCategory.PLAYER);
        ToggleableModuleUtil6.toggleableModuleUtil6 = toggleableModuleUtil6;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-628012732378514565L, -4497421014504177727L, MethodHandles.lookup().lookupClass()).calcLong_10(266302118851303L);
        listOfObject = new Object[5];
        listOfString_2 = new String[5];
        ToggleableModuleUtil6.doVoid_888();
        map = new HashMap(13);
        long l = longValue ^ 0x64C88F0ADDFBL;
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
        String string = "\u0093X\u0096U\u0015\u00ac\u0013\u0003,\u00b7\u0097Y\u00e7\u00b2\u0085R\u001a\t`\u00c4<\u009eO\u00ec@T\u009fq\u0011\u00bd\u00ca\u0086\u008e\u0082\u00d2\u0003\u00b4\u00e6\u00ca\u00e5\u00de\u0092\u00ce\u00bf\u0010\u00f2\u00cd\u0080k\u00c2\u0002g\u001bk\u00e0\u00a8\u00fe\u00d7\u00d2h\u00de\u009bS\u00cd2\u00057H\u000e\u00992x\u00af\u00d1\u00db\u00bf\u0081\u0094#\u00e4\u00dex\u00f4\u0003\u00cb\u00f3a%7";
        int n2 = "\u0093X\u0096U\u0015\u00ac\u0013\u0003,\u00b7\u0097Y\u00e7\u00b2\u0085R\u001a\t`\u00c4<\u009eO\u00ec@T\u009fq\u0011\u00bd\u00ca\u0086\u008e\u0082\u00d2\u0003\u00b4\u00e6\u00ca\u00e5\u00de\u0092\u00ce\u00bf\u0010\u00f2\u00cd\u0080k\u00c2\u0002g\u001bk\u00e0\u00a8\u00fe\u00d7\u00d2h\u00de\u009bS\u00cd2\u00057H\u000e\u00992x\u00af\u00d1\u00db\u00bf\u0081\u0094#\u00e4\u00dex\u00f4\u0003\u00cb\u00f3a%7".length();
        int n3 = 24;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ToggleableModuleUtil6.calcString_875(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_875(byte[] byArray) {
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

    private static String calcString_876(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3F7B;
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
            ToggleableModuleUtil6.listOfString_1[n2] = ToggleableModuleUtil6.calcString_875(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1098(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ToggleableModuleUtil6.calcString_876(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1251(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1092(long l, long l2) {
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
            case 0 -> 26;
            case 1 -> 15;
            case 2 -> 40;
            case 3 -> 35;
            case 4 -> 25;
            case 5 -> 5;
            case 6 -> 6;
            case 7 -> 24;
            case 8 -> 51;
            case 9 -> 62;
            case 10 -> 53;
            case 11 -> 30;
            case 12 -> 22;
            case 13 -> 44;
            case 14 -> 42;
            case 15 -> 1;
            case 16 -> 9;
            case 17 -> 49;
            case 18 -> 8;
            case 19 -> 48;
            case 20 -> 10;
            case 21 -> 55;
            case 22 -> 0;
            case 23 -> 27;
            case 24 -> 28;
            case 25 -> 23;
            case 26 -> 34;
            case 27 -> 43;
            case 28 -> 2;
            case 29 -> 63;
            case 30 -> 18;
            case 31 -> 4;
            case 32 -> 37;
            case 33 -> 3;
            case 34 -> 19;
            case 35 -> 13;
            case 36 -> 60;
            case 37 -> 31;
            case 38 -> 7;
            case 39 -> 12;
            case 40 -> 59;
            case 41 -> 52;
            case 42 -> 61;
            case 43 -> 33;
            case 44 -> 17;
            case 45 -> 46;
            case 46 -> 58;
            case 47 -> 29;
            case 48 -> 47;
            case 49 -> 45;
            case 50 -> 16;
            case 51 -> 57;
            case 52 -> 20;
            case 53 -> 21;
            case 54 -> 39;
            case 55 -> 32;
            case 56 -> 41;
            case 57 -> 14;
            case 58 -> 38;
            case 59 -> 36;
            case 60 -> 54;
            case 61 -> 50;
            case 62 -> 11;
            default -> 56;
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
        ToggleableModuleUtil6.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_888() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ">\ru\u000f\u0004x\"\u0017wS\u001el2\u0014<B\u001ad4\u0011f\u000f\u001f`!\u0013<\u0467";
        objectArray[1] = "Cgl\t[\u0018_}nUA\fO~%DE\u0004I{\u007f\tH\u001dE;mBH\u0019Ygn\tD\u0002H`gB\u0007 Cq~KL.Man@F\u001fU";
        objectArray[2] = "Z%\u000b\u0004\u0003%Q*\u001aKb+Z!\u001e\u0011";
        objectArray[3] = "\u0014\u0002\u0001\u0003K6\u001dYN~N\u0007\u0014\u0002\u0001\u0003K6\u001dYN";
        Object[] objectArray2 = objectArray;
        objectArray[4] = "$_5\u000f`\u0007'\toT\n Y+\u0004&Px$_5\u000f`\u0007'\toT";
    }

    private static Class calcClass_790(long l, long l2) {
        Class<?> clazz = null;
        int n = ToggleableModuleUtil6.calcInt_1092(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ToggleableModuleUtil6.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2370(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2371(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2372(long l, long l2) {
        int n = ToggleableModuleUtil6.calcInt_1092(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ToggleableModuleUtil6.calcClass_790(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ToggleableModuleUtil6.calcClass_790(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ToggleableModuleUtil6.calcField_2370(clazz3, string2, clazz2)) != null) {
                    ToggleableModuleUtil6.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ToggleableModuleUtil6.calcField_2371(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ToggleableModuleUtil6.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ToggleableModuleUtil6.calcClass_790(205986210509699L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2370(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2371(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2372(long l, long l2) {
        int n = ToggleableModuleUtil6.calcInt_1092(l, l2);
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
                clazz3 = ToggleableModuleUtil6.calcClass_790(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ToggleableModuleUtil6.calcClass_790(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ToggleableModuleUtil6.calcMethod_2370(clazz, string, clazz2, n2, classArray2)) != null) {
                        ToggleableModuleUtil6.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ToggleableModuleUtil6.calcClass_790(205986210509699L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ToggleableModuleUtil6.calcMethod_2371(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ToggleableModuleUtil6.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ToggleableModuleUtil6.calcClass_790(205986210509699L, 0L);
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

    private static MethodHandle calcMethodHandle_790(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ca' || c == 'E' || c == '\u00f0' || c == '\u00c1') {
                field = ToggleableModuleUtil6.calcField_2372(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ca' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'E' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ToggleableModuleUtil6.calcMethod_2372(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1099(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ToggleableModuleUtil6.calcMethodHandle_790(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1252(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ToggleableModuleUtil6.class, "calcObject_1098", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ToggleableModuleUtil6.class, "calcObject_1099", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

