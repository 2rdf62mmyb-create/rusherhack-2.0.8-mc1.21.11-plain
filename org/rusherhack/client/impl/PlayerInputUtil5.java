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

public final class PlayerInputUtil5
extends ToggleableModule {
    public static PlayerInputUtil5 playerInputUtil5;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public PlayerInputUtil5() {
        long l = longValue ^ 0x24B0619CC2EAL;
        PlayerInputUtil5 playerInputUtil5 = this;
        long cfr_ignored_0 = 0x43AF843037539151L ^ l;
        long cfr_ignored_1 = 0x4597C8A467D485C2L ^ l;
        super("PortalGui", "Allows you to open guis like chat while in a portal", ModuleCategory.MISC);
        playerInputUtil5.setDrawn(5 >> 3);
        PlayerInputUtil5.playerInputUtil5 = playerInputUtil5;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-3904532237724594044L, 4973261984430111284L, MethodHandles.lookup().lookupClass()).calcLong_10(142930833653318L);
        listOfObject = new Object[9];
        listOfString_2 = new String[9];
        PlayerInputUtil5.doVoid_908();
        map = new HashMap(13);
        long l = longValue ^ 0x27B4FAEB4AD9L;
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
        String string = "\u00a7\u00dd\u00adT\u0003\u00e6\u001byQt&c\u00f0!-\u009dt\u00a0W\u00d8\u00faX\u0010\u00f1\u00a5\u0000\u009e\u0097K\u00da3\u0016(1z\u00c6\u00caM\u00eaZ\u00e2S\u00e0\u0014IT\u00a6\u001b\u00bb}\u00be\u00f072\tE\u00cey\u0097\u00c1\u00ee\u00a4;N\u00b0\u00ae\u00f8\u00d9\u0006\u00a9\u00b8\u00e6[\u009cO\u0086\u00ef\u0088\u00e1\u00ad\u0089\u00d8\u00a9\u0082U\u00ef\u000f\u00d7\u0018\u00ba*\u00d9m\u00eakc\u00c1\u000b\u0018\u0003\u00a6Q\u00fc\u00cf\u00b0\tnW\u00c3C\u0086\u0015\\";
        int n2 = "\u00a7\u00dd\u00adT\u0003\u00e6\u001byQt&c\u00f0!-\u009dt\u00a0W\u00d8\u00faX\u0010\u00f1\u00a5\u0000\u009e\u0097K\u00da3\u0016(1z\u00c6\u00caM\u00eaZ\u00e2S\u00e0\u0014IT\u00a6\u001b\u00bb}\u00be\u00f072\tE\u00cey\u0097\u00c1\u00ee\u00a4;N\u00b0\u00ae\u00f8\u00d9\u0006\u00a9\u00b8\u00e6[\u009cO\u0086\u00ef\u0088\u00e1\u00ad\u0089\u00d8\u00a9\u0082U\u00ef\u000f\u00d7\u0018\u00ba*\u00d9m\u00eakc\u00c1\u000b\u0018\u0003\u00a6Q\u00fc\u00cf\u00b0\tnW\u00c3C\u0086\u0015\\".length();
        int n3 = 88;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = PlayerInputUtil5.calcString_899(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                PlayerInputUtil5.listOfString_2[3] = "java/lang/Boolean";
                PlayerInputUtil5.listOfString_2[4] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_899(byte[] byArray) {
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

    private static String calcString_900(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6CB6;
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
            PlayerInputUtil5.listOfString_1[n2] = PlayerInputUtil5.calcString_899(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1125(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PlayerInputUtil5.calcString_900(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1282(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1120(long l, long l2) {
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
            case 0 -> 27;
            case 1 -> 11;
            case 2 -> 37;
            case 3 -> 62;
            case 4 -> 55;
            case 5 -> 58;
            case 6 -> 24;
            case 7 -> 20;
            case 8 -> 40;
            case 9 -> 12;
            case 10 -> 14;
            case 11 -> 9;
            case 12 -> 23;
            case 13 -> 54;
            case 14 -> 13;
            case 15 -> 2;
            case 16 -> 47;
            case 17 -> 19;
            case 18 -> 0;
            case 19 -> 25;
            case 20 -> 42;
            case 21 -> 56;
            case 22 -> 21;
            case 23 -> 63;
            case 24 -> 5;
            case 25 -> 33;
            case 26 -> 46;
            case 27 -> 29;
            case 28 -> 18;
            case 29 -> 26;
            case 30 -> 59;
            case 31 -> 45;
            case 32 -> 16;
            case 33 -> 30;
            case 34 -> 38;
            case 35 -> 41;
            case 36 -> 51;
            case 37 -> 52;
            case 38 -> 36;
            case 39 -> 49;
            case 40 -> 22;
            case 41 -> 4;
            case 42 -> 28;
            case 43 -> 53;
            case 44 -> 60;
            case 45 -> 43;
            case 46 -> 7;
            case 47 -> 31;
            case 48 -> 3;
            case 49 -> 50;
            case 50 -> 44;
            case 51 -> 32;
            case 52 -> 6;
            case 53 -> 61;
            case 54 -> 17;
            case 55 -> 57;
            case 56 -> 35;
            case 57 -> 1;
            case 58 -> 10;
            case 59 -> 8;
            case 60 -> 48;
            case 61 -> 39;
            case 62 -> 15;
            default -> 34;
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
        PlayerInputUtil5.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_908() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001fO\u001c\u000f\u001fs\u0003U\u001eS\u0005g\u0013VUB\u0001o\u0015S\u000f\u000f\u0004k\u0000QU\u0440";
        objectArray[1] = "\u0007:_\t8\u000b\u001b ]U\"\u001f\u000b#\u0016D&\u0017\r&L\t+\u000e\u0001f^B+\n\u001d:]\t'\u0011\f=TBd3\u0007,MK/=\t<]@%\f\u0011";
        objectArray[2] = "mT`P\u0016@qNb\f\fTaM)\u001d\b\\gHsP\u0005Ek\ba\u001b\u0005AwTbP\tZfSk\u001bJxmBr\u0012\u0001";
        objectArray[3] = Boolean.TYPE;
        PlayerInputUtil5.listOfString_2[3] = "java/lang/Boolean";
        objectArray[4] = Void.TYPE;
        PlayerInputUtil5.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = "GFnP5uLI\u007f\u001fT{GB{E";
        objectArray[6] = "Xa{QLhC#!,\u0439\u0015Xa{QLhC#!";
        objectArray[7] = "_\u000fw _%]\u001cz9:4\u000b\u0001G S0\u0000}1\"\u00064\u001fC` S0fF`'B3Z\u0019s0XO";
        Object[] objectArray2 = objectArray;
        objectArray[8] = "V,k|a:Tpq\rT\u0018s\n\u0012s| Y1qq :";
    }

    private static Class calcClass_810(long l, long l2) {
        Class<?> clazz = null;
        int n = PlayerInputUtil5.calcInt_1120(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PlayerInputUtil5.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2430(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2431(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2432(long l, long l2) {
        int n = PlayerInputUtil5.calcInt_1120(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerInputUtil5.calcClass_810(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerInputUtil5.calcClass_810(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerInputUtil5.calcField_2430(clazz3, string2, clazz2)) != null) {
                    PlayerInputUtil5.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerInputUtil5.calcField_2431(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerInputUtil5.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerInputUtil5.calcClass_810(417016267352916L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2430(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2431(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2432(long l, long l2) {
        int n = PlayerInputUtil5.calcInt_1120(l, l2);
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
                clazz3 = PlayerInputUtil5.calcClass_810(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerInputUtil5.calcClass_810(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerInputUtil5.calcMethod_2430(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerInputUtil5.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerInputUtil5.calcClass_810(417016267352916L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerInputUtil5.calcMethod_2431(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerInputUtil5.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerInputUtil5.calcClass_810(417016267352916L, 0L);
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

    private static MethodHandle calcMethodHandle_810(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'L' || c == '\u00c8' || c == 'k' || c == 'T') {
                field = PlayerInputUtil5.calcField_2432(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'L' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'k' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PlayerInputUtil5.calcMethod_2432(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'x' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'O' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1126(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PlayerInputUtil5.calcMethodHandle_810(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1283(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerInputUtil5.class, "calcObject_1125", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PlayerInputUtil5.class, "calcObject_1126", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

