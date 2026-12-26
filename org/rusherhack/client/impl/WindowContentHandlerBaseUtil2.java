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

public final class WindowContentHandlerBaseUtil2
extends ToggleableModule {
    private static final long longValue = VectorUtil.calcUtil3_2(-4517598599301332903L, 6928953773100273415L, MethodHandles.lookup().lookupClass()).calcLong_10(82370852089962L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public WindowContentHandlerBaseUtil2() {
        long l = longValue ^ 0x3B848754D4C2L;
        WindowContentHandlerBaseUtil2 windowContentHandlerBaseUtil2 = this;
        long cfr_ignored_0 = 0x4891DE8CC13B78C3L ^ l;
        long cfr_ignored_1 = 0x1801AB3C0CF0FA5EL ^ l;
        super("Capes", "Show rusherhack capes on other rusherhack players", ModuleCategory.CLIENT);
        windowContentHandlerBaseUtil2.setToggled(3 >> 1);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[7];
        listOfString_2 = new String[7];
        WindowContentHandlerBaseUtil2.doVoid_795();
        map = new HashMap(13);
        long l = longValue ^ 0x461166545AA2L;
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
        String string = "\u00bdg\u00f1Q$\u00b6\u0086\u00e5?m\u00aaz\u00f6::\u00c7X\u00cc\u0083~}d\u00ed\u0019ip\u00cc\u001a\u00bf@\u00ab\u00d7\u009d\u00a4l!\u00df\u0086\u00ddR\u001d&CM\u00f4J\u0084\u00f2Rj\u00dc\u00cc\u00e3\u00e60tfw5\u00adf\u008d\u00b5LT\u00f6~\u00b8\"(\u000f\u00f1\f\u0084OV\u008a\u000b1\u00a7\u00bb\u00c4\u00eb\u0089\u00eee\u00a8y\u009c\u00f3\u00fe\u00f7`\u008d\u00c2f\u00d1\u00ee:\u00b0\u00ean\u00e8\u00b2\u00e7";
        int n2 = "\u00bdg\u00f1Q$\u00b6\u0086\u00e5?m\u00aaz\u00f6::\u00c7X\u00cc\u0083~}d\u00ed\u0019ip\u00cc\u001a\u00bf@\u00ab\u00d7\u009d\u00a4l!\u00df\u0086\u00ddR\u001d&CM\u00f4J\u0084\u00f2Rj\u00dc\u00cc\u00e3\u00e60tfw5\u00adf\u008d\u00b5LT\u00f6~\u00b8\"(\u000f\u00f1\f\u0084OV\u008a\u000b1\u00a7\u00bb\u00c4\u00eb\u0089\u00eee\u00a8y\u009c\u00f3\u00fe\u00f7`\u008d\u00c2f\u00d1\u00ee:\u00b0\u00ean\u00e8\u00b2\u00e7".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = WindowContentHandlerBaseUtil2.calcString_752(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                WindowContentHandlerBaseUtil2.listOfString[0] = "\u00e6\u0089 \u009d4\u008e\u00ba\u00cd";
                WindowContentHandlerBaseUtil2.listOfString_2[1] = "java/lang/Boolean";
                WindowContentHandlerBaseUtil2.listOfString_2[2] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_752(byte[] byArray) {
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

    private static String calcString_753(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5929;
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
            WindowContentHandlerBaseUtil2.listOfString_1[n2] = WindowContentHandlerBaseUtil2.calcString_752(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_969(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = WindowContentHandlerBaseUtil2.calcString_753(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1099(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_967(long l, long l2) {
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
            case 0 -> 51;
            case 1 -> 4;
            case 2 -> 52;
            case 3 -> 62;
            case 4 -> 45;
            case 5 -> 7;
            case 6 -> 29;
            case 7 -> 14;
            case 8 -> 57;
            case 9 -> 10;
            case 10 -> 3;
            case 11 -> 16;
            case 12 -> 39;
            case 13 -> 31;
            case 14 -> 38;
            case 15 -> 34;
            case 16 -> 18;
            case 17 -> 59;
            case 18 -> 54;
            case 19 -> 50;
            case 20 -> 12;
            case 21 -> 19;
            case 22 -> 37;
            case 23 -> 23;
            case 24 -> 13;
            case 25 -> 26;
            case 26 -> 32;
            case 27 -> 63;
            case 28 -> 42;
            case 29 -> 40;
            case 30 -> 27;
            case 31 -> 61;
            case 32 -> 58;
            case 33 -> 28;
            case 34 -> 15;
            case 35 -> 17;
            case 36 -> 2;
            case 37 -> 53;
            case 38 -> 24;
            case 39 -> 9;
            case 40 -> 43;
            case 41 -> 11;
            case 42 -> 30;
            case 43 -> 46;
            case 44 -> 36;
            case 45 -> 49;
            case 46 -> 8;
            case 47 -> 33;
            case 48 -> 47;
            case 49 -> 0;
            case 50 -> 60;
            case 51 -> 41;
            case 52 -> 48;
            case 53 -> 44;
            case 54 -> 6;
            case 55 -> 20;
            case 56 -> 56;
            case 57 -> 1;
            case 58 -> 55;
            case 59 -> 21;
            case 60 -> 25;
            case 61 -> 22;
            case 62 -> 35;
            default -> 5;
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
        WindowContentHandlerBaseUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_795() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ";5\u0007E-['/\u0005\u00197O7,N\b3G1)\u0014E>^=i\u0006\u000e>Z!5\u0005E2A02\f\u000eqz; \u0007\u0007:O6+\u0005&0J!+\u0005";
        objectArray[1] = Boolean.TYPE;
        WindowContentHandlerBaseUtil2.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        WindowContentHandlerBaseUtil2.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "xp=\u0011e%dj?M\u007f1tit\\{9rl.\u0011v ~,<Zv$bp?\u0011z?sw6Z9\u001dxf/Sr\u0013vv?Xx\"n";
        objectArray[4] = "5W(#\u0010M>X9lqC5S=6";
        objectArray[5] = "UQfOKwB\u001dhu\f Nqp\u001a\u0018)_A\u0017L\u001e1K\u0012'\u0011\u000b3J-.\r\u000e1SF'\u0007L32";
        Object[] objectArray2 = objectArray;
        objectArray[6] = "\u0012_o\u0017\u0014TM[5\u0004.sl~\u001f2r8\u0012_o\u0017\u0014TM[5\u0004";
    }

    private static Class calcClass_705(long l, long l2) {
        Class<?> clazz = null;
        int n = WindowContentHandlerBaseUtil2.calcInt_967(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            WindowContentHandlerBaseUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2115(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2116(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2117(long l, long l2) {
        int n = WindowContentHandlerBaseUtil2.calcInt_967(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = WindowContentHandlerBaseUtil2.calcClass_705(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WindowContentHandlerBaseUtil2.calcClass_705(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WindowContentHandlerBaseUtil2.calcField_2115(clazz3, string2, clazz2)) != null) {
                    WindowContentHandlerBaseUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WindowContentHandlerBaseUtil2.calcField_2116(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WindowContentHandlerBaseUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WindowContentHandlerBaseUtil2.calcClass_705(312146402995646L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2115(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2116(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2117(long l, long l2) {
        int n = WindowContentHandlerBaseUtil2.calcInt_967(l, l2);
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
                clazz3 = WindowContentHandlerBaseUtil2.calcClass_705(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WindowContentHandlerBaseUtil2.calcClass_705(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WindowContentHandlerBaseUtil2.calcMethod_2115(clazz, string, clazz2, n2, classArray2)) != null) {
                        WindowContentHandlerBaseUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WindowContentHandlerBaseUtil2.calcClass_705(312146402995646L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WindowContentHandlerBaseUtil2.calcMethod_2116(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WindowContentHandlerBaseUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WindowContentHandlerBaseUtil2.calcClass_705(312146402995646L, 0L);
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

    private static MethodHandle calcMethodHandle_705(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a3' || c == '\u00f6' || c == '\u00d0' || c == '\u00d5') {
                field = WindowContentHandlerBaseUtil2.calcField_2117(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = WindowContentHandlerBaseUtil2.calcMethod_2117(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'F' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_970(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = WindowContentHandlerBaseUtil2.calcMethodHandle_705(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1100(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WindowContentHandlerBaseUtil2.class, "calcObject_969", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WindowContentHandlerBaseUtil2.class, "calcObject_970", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

