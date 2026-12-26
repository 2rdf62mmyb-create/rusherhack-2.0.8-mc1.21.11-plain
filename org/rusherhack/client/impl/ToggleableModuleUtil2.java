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

public final class ToggleableModuleUtil2
extends ToggleableModule {
    public static ToggleableModuleUtil2 toggleableModuleUtil2;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public ToggleableModuleUtil2() {
        long l = longValue ^ 0x138EC33EBB7CL;
        ToggleableModuleUtil2 toggleableModuleUtil2 = this;
        long cfr_ignored_0 = 0x69E32B0CF966C4ACL ^ l;
        long cfr_ignored_1 = 0x5AEABD6144D29DC0L ^ l;
        super("ShulkerCeption", "Allows you to place shulkers inside of other shulkers in singleplayer", ModuleCategory.PLAYER);
        ToggleableModuleUtil2.toggleableModuleUtil2 = toggleableModuleUtil2;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(5585412562810608389L, 3438076800520836944L, MethodHandles.lookup().lookupClass()).calcLong_10(5985684329925L);
        listOfObject = new Object[5];
        listOfString_2 = new String[5];
        ToggleableModuleUtil2.doVoid_537();
        map = new HashMap(13);
        long l = longValue ^ 0x74BD27C431A3L;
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
        String string = "R#\u00a7\u00a9st m= \u00b9\u00f8\u009dQ\u00fca\u00f8\u00eb:2\u00ef>\u0088\u00fc\u00c9\u0010\u0010\u00b1I\u00c8'!>\u00b4\u008b\u008d\u00f4\u00f5\u0097\u00dd\u0094u\u00b3\u00d1o\u00ff\u0089\u008a\u0099P\u00e3!\u0092w\u0085\u00a5\u009b\u00c1W),\u0019[\u00a7\u000f\u00a7|\u00b5\u00fb\r~\u00ab\u0090V/E\u00df\u00fal\u000b\u000f\\\u00ee\u00d6B\u008e \u0085\u00a84i\u001b\u00d6^o\u009e\u00b2J\u0006\u00ea1\u0006b- \u00fd\u0099\u0095R\u00ccHA\u00f1\b\u00ba\u00fec/{{7\u00ea,\u00bd\u0019&eN\u00b8\u000b\u00c2\u00f9\u00a2\u00ba\u00eb\u00e9\u00cd";
        int n2 = "R#\u00a7\u00a9st m= \u00b9\u00f8\u009dQ\u00fca\u00f8\u00eb:2\u00ef>\u0088\u00fc\u00c9\u0010\u0010\u00b1I\u00c8'!>\u00b4\u008b\u008d\u00f4\u00f5\u0097\u00dd\u0094u\u00b3\u00d1o\u00ff\u0089\u008a\u0099P\u00e3!\u0092w\u0085\u00a5\u009b\u00c1W),\u0019[\u00a7\u000f\u00a7|\u00b5\u00fb\r~\u00ab\u0090V/E\u00df\u00fal\u000b\u000f\\\u00ee\u00d6B\u008e \u0085\u00a84i\u001b\u00d6^o\u009e\u00b2J\u0006\u00ea1\u0006b- \u00fd\u0099\u0095R\u00ccHA\u00f1\b\u00ba\u00fec/{{7\u00ea,\u00bd\u0019&eN\u00b8\u000b\u00c2\u00f9\u00a2\u00ba\u00eb\u00e9\u00cd".length();
        int n3 = 104;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ToggleableModuleUtil2.calcString_421(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_421(byte[] byArray) {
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

    private static String calcString_422(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1C20;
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
            ToggleableModuleUtil2.listOfString_1[n2] = ToggleableModuleUtil2.calcString_421(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_620(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ToggleableModuleUtil2.calcString_422(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_695(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_626(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 45;
            case 2 -> 25;
            case 3 -> 38;
            case 4 -> 61;
            case 5 -> 51;
            case 6 -> 56;
            case 7 -> 40;
            case 8 -> 46;
            case 9 -> 33;
            case 10 -> 62;
            case 11 -> 63;
            case 12 -> 14;
            case 13 -> 60;
            case 14 -> 49;
            case 15 -> 55;
            case 16 -> 59;
            case 17 -> 7;
            case 18 -> 18;
            case 19 -> 28;
            case 20 -> 13;
            case 21 -> 8;
            case 22 -> 58;
            case 23 -> 39;
            case 24 -> 44;
            case 25 -> 1;
            case 26 -> 9;
            case 27 -> 36;
            case 28 -> 54;
            case 29 -> 6;
            case 30 -> 16;
            case 31 -> 23;
            case 32 -> 48;
            case 33 -> 57;
            case 34 -> 15;
            case 35 -> 17;
            case 36 -> 11;
            case 37 -> 12;
            case 38 -> 42;
            case 39 -> 43;
            case 40 -> 35;
            case 41 -> 21;
            case 42 -> 10;
            case 43 -> 41;
            case 44 -> 4;
            case 45 -> 52;
            case 46 -> 24;
            case 47 -> 19;
            case 48 -> 53;
            case 49 -> 37;
            case 50 -> 26;
            case 51 -> 32;
            case 52 -> 50;
            case 53 -> 3;
            case 54 -> 29;
            case 55 -> 5;
            case 56 -> 22;
            case 57 -> 20;
            case 58 -> 47;
            case 59 -> 27;
            case 60 -> 30;
            case 61 -> 2;
            case 62 -> 34;
            default -> 0;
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
        ToggleableModuleUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_537() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u000e\u0013BU.\t\u0012\t@\t4\u001d\u0002\n\u000b\u00180\u0015\u0004\u000fQU5\u0011\u0011\r\u000b\u01d2";
        objectArray[1] = "u\f,7\u001dbi\u0016.k\u0007vy\u0015ez\u0003~\u007f\u0010?7\u000egsP-|\u000eco\f.7\u0002x~\u000b'|AZu\u001a>u\nT{\n.~\u0000ec";
        objectArray[2] = "|Jw0\u0019-wEf\u007fx#|Nb%";
        objectArray[3] = "VG*+mV\u0006Qq\u001b\u0558iVG*+mV\u0006Qq";
        Object[] objectArray2 = objectArray;
        objectArray[4] = "RL~\u0017H=HUle \u0010bbP?x-TPoU\u00117MB";
    }

    private static Class calcClass_472(long l, long l2) {
        Class<?> clazz = null;
        int n = ToggleableModuleUtil2.calcInt_626(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ToggleableModuleUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1416(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1417(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1418(long l, long l2) {
        int n = ToggleableModuleUtil2.calcInt_626(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ToggleableModuleUtil2.calcClass_472(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ToggleableModuleUtil2.calcClass_472(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ToggleableModuleUtil2.calcField_1416(clazz3, string2, clazz2)) != null) {
                    ToggleableModuleUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ToggleableModuleUtil2.calcField_1417(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ToggleableModuleUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ToggleableModuleUtil2.calcClass_472(181814603392598L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1416(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1417(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1418(long l, long l2) {
        int n = ToggleableModuleUtil2.calcInt_626(l, l2);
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
                clazz3 = ToggleableModuleUtil2.calcClass_472(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ToggleableModuleUtil2.calcClass_472(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ToggleableModuleUtil2.calcMethod_1416(clazz, string, clazz2, n2, classArray2)) != null) {
                        ToggleableModuleUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ToggleableModuleUtil2.calcClass_472(181814603392598L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ToggleableModuleUtil2.calcMethod_1417(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ToggleableModuleUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ToggleableModuleUtil2.calcClass_472(181814603392598L, 0L);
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

    private static MethodHandle calcMethodHandle_472(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d6' || c == 'q' || c == 'X' || c == '\u00d8') {
                field = ToggleableModuleUtil2.calcField_1418(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'q' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'X' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ToggleableModuleUtil2.calcMethod_1418(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_621(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ToggleableModuleUtil2.calcMethodHandle_472(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_696(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ToggleableModuleUtil2.class, "calcObject_620", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ToggleableModuleUtil2.class, "calcObject_621", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

