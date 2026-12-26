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

public final class AntiLevitationMode
extends Enum<AntiLevitationMode> {
    public static final /* enum */ AntiLevitationMode REMOVE;
    private static final /* synthetic */ AntiLevitationMode[] CONST_1940;
    public static final /* enum */ AntiLevitationMode FLY;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-7566219160615269715L, 4070902567178303L, MethodHandles.lookup().lookupClass()).calcLong_10(156931352229514L);
        long l = longValue ^ 0x591D5EE9A406L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        AntiLevitationMode.doVoid_541();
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
        String string = "\u0019\u00cei\u00b3\u00ec\u00fdxH\b\u0002\u00bd\u00eclI\u00df\u0091\u0001";
        int n2 = "\u0019\u00cei\u00b3\u00ec\u00fdxH\b\u0002\u00bd\u00eclI\u00df\u0091\u0001".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = AntiLevitationMode.calcString_427(byArray3).intern();
            if ((n4 += n3) >= n2) {
                REMOVE = new AntiLevitationMode();
                FLY = new AntiLevitationMode();
                CONST_1940 = AntiLevitationMode.getAntiLevitationModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static AntiLevitationMode[] values() {
        long l = longValue ^ 0x1D152D4A8309L;
        return (AntiLevitationMode[])CONST_1940.clone();
    }

    public static AntiLevitationMode valueOf(String string) {
        long l = longValue ^ 0x613716625686L;
        return Enum.valueOf(AntiLevitationMode.class, string);
    }

    private static /* synthetic */ AntiLevitationMode[] getAntiLevitationModeArray() {
        long l = longValue ^ 0x1E064C522C5DL;
        AntiLevitationMode[] antiLevitationModeArray = new AntiLevitationMode[2];
        antiLevitationModeArray[3 & 4] = REMOVE;
        antiLevitationModeArray[3 & 5] = FLY;
        return antiLevitationModeArray;
    }

    private AntiLevitationMode() {
        int n2 = n;
        AntiLevitationMode antiLevitationMode = this;
    }

    private static String calcString_427(byte[] byArray) {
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

    private static int calcInt_632(long l, long l2) {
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
            case 0 -> 2;
            case 1 -> 7;
            case 2 -> 60;
            case 3 -> 24;
            case 4 -> 12;
            case 5 -> 23;
            case 6 -> 13;
            case 7 -> 22;
            case 8 -> 28;
            case 9 -> 59;
            case 10 -> 45;
            case 11 -> 21;
            case 12 -> 29;
            case 13 -> 57;
            case 14 -> 36;
            case 15 -> 50;
            case 16 -> 9;
            case 17 -> 54;
            case 18 -> 26;
            case 19 -> 56;
            case 20 -> 35;
            case 21 -> 17;
            case 22 -> 46;
            case 23 -> 32;
            case 24 -> 58;
            case 25 -> 41;
            case 26 -> 31;
            case 27 -> 27;
            case 28 -> 34;
            case 29 -> 47;
            case 30 -> 15;
            case 31 -> 38;
            case 32 -> 44;
            case 33 -> 43;
            case 34 -> 51;
            case 35 -> 55;
            case 36 -> 11;
            case 37 -> 10;
            case 38 -> 8;
            case 39 -> 18;
            case 40 -> 49;
            case 41 -> 5;
            case 42 -> 39;
            case 43 -> 37;
            case 44 -> 42;
            case 45 -> 6;
            case 46 -> 14;
            case 47 -> 48;
            case 48 -> 61;
            case 49 -> 53;
            case 50 -> 1;
            case 51 -> 40;
            case 52 -> 30;
            case 53 -> 25;
            case 54 -> 52;
            case 55 -> 0;
            case 56 -> 62;
            case 57 -> 20;
            case 58 -> 4;
            case 59 -> 16;
            case 60 -> 19;
            case 61 -> 63;
            case 62 -> 3;
            default -> 33;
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
        AntiLevitationMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_541() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "~kD\u0003%\u001fbqF_?\u000brr\rN;\u0003twW\u0003>\u0007au\r\u0182";
        objectArray[1] = "V2Q\u0006$y\u007f\u000bM\u001c&%e\u001f]\u001fm4a\u0017[\u001a7yd\u0013N\u0018m\u01f86";
        objectArray[2] = ".>\u0012g\u001dF2$\u0010;\u0007R\"'[*\u0003Z$\"\u0001g\u000eC(b\u0013,\u000eG4>\u0010g\f\\,!\u0014'\u000b\u001d >\u0012g-_./\u001e\u001b\nU$>\u0010'\fV";
        objectArray[3] = "o\u001aXoj~d\u0015I \u0017fw\u0012@i";
        objectArray[4] = "v\u0006)4Jgj\u001c+hPsz\u001f`yW`|Z+l]|mZ=oZaz\u0006'x]<J\u0001,i[`p\u0016+hzsj\u0011";
        objectArray[5] = "t8 0U\u0002]\u0001<*W^G\u0015,)\u001cOC\u001d*,F\u0002F\u0019?.\u001c\u0183\u0014";
        objectArray[6] = "\u0015ZeM\u001d\u001a\u001eUt\u0002v\u0018\nV";
        objectArray[7] = "e\n\ngb%n\u0005\u001b(\u000f%n\u0018\u000f";
        objectArray[8] = "\"&K_\u0014:))Z\u0010u4\"\"^J";
        objectArray[9] = "d`&:_\u0013b5qD=2\u001d\u001d\u0011\tgCb31|\u000bE7d";
        objectArray[10] = "=j\nyn2e8\u0013\u007f\u000fuhb\u0014qHe\u0001;Ug7rm9\u0018dw\u000b;b\u0015mw;~o\u001bd\u000f7me\f}6o?|\n\u001c";
        objectArray[11] = "|{1#:S8d(*\\\u000fE1*&-[ut'($#\u007fo2+$\u0013:b<\"\\";
        objectArray[12] = "\u0015rQBD\u007fC\"WH(c.$\fZY7\u001ea\u0001TPO\u0014z\u0014WP\u007fQw\u001a^(";
        objectArray[13] = "[Tg;\n\u0005]\u00010E|-6n2\u007f[\u0017_\u00024*\f";
        objectArray[14] = "KEX]..M\u0010\u000f#\u00e7BL\u0007XAh\"H\u000f][";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u0014E(N\rS\u0012\u0010\u007f0\u0299?\u0013\u0007(RK_\u0017\u000f-H5";
    }

    private static Class calcClass_476(long l, long l2) {
        Class<?> clazz = null;
        int n = AntiLevitationMode.calcInt_632(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AntiLevitationMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1428(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1429(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1430(long l, long l2) {
        int n = AntiLevitationMode.calcInt_632(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = AntiLevitationMode.calcClass_476(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AntiLevitationMode.calcClass_476(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AntiLevitationMode.calcField_1428(clazz3, string2, clazz2)) != null) {
                    AntiLevitationMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AntiLevitationMode.calcField_1429(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AntiLevitationMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AntiLevitationMode.calcClass_476(579468308883822L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1428(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1429(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1430(long l, long l2) {
        int n = AntiLevitationMode.calcInt_632(l, l2);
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
                clazz3 = AntiLevitationMode.calcClass_476(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AntiLevitationMode.calcClass_476(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AntiLevitationMode.calcMethod_1428(clazz, string, clazz2, n2, classArray2)) != null) {
                        AntiLevitationMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AntiLevitationMode.calcClass_476(579468308883822L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AntiLevitationMode.calcMethod_1429(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AntiLevitationMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AntiLevitationMode.calcClass_476(579468308883822L, 0L);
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

    private static MethodHandle calcMethodHandle_476(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'T' || c == 'i' || c == '\u00c4' || c == 'V') {
                field = AntiLevitationMode.calcField_1430(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'T' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'i' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AntiLevitationMode.calcMethod_1430(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'F' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_626(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AntiLevitationMode.calcMethodHandle_476(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_702(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AntiLevitationMode.class, "calcObject_626", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

