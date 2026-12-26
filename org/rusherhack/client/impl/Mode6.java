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

public final class Mode6
extends Enum<Mode6> {
    public static final /* enum */ Mode6 SHORT;
    private static final /* synthetic */ Mode6[] listOfMode6;
    public static final /* enum */ Mode6 LONG;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private Mode6() {
        int n2 = n;
        Mode6 mode6 = this;
    }

    public static Mode6 valueOf(String string) {
        long l = longValue ^ 0x53917BB1CED3L;
        return Enum.valueOf(Mode6.class, string);
    }

    public static Mode6[] values() {
        long l = longValue ^ 0x4F19CB1A63E8L;
        return (Mode6[])listOfMode6.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(613242887377256732L, 1639547237414663526L, MethodHandles.lookup().lookupClass()).calcLong_10(268570128516789L);
        long l = longValue ^ 0x566196B3958FL;
        listOfObject = new Object[16];
        listOfString = new String[16];
        Mode6.doVoid_377();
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
        String string = "0\u00b8\u00e3\u0001\u00ca\u00ee\u00e6x\b\u0097\u0003\u008a|\u00c7W\u008d\u00fe";
        int n2 = "0\u00b8\u00e3\u0001\u00ca\u00ee\u00e6x\b\u0097\u0003\u008a|\u00c7W\u008d\u00fe".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Mode6.calcString_238(byArray3).intern();
            if ((n4 += n3) >= n2) {
                LONG = new Mode6();
                SHORT = new Mode6();
                listOfMode6 = Mode6.getMode6Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Mode6[] getMode6Array() {
        long l = longValue ^ 0x32F11E78F81L;
        Mode6[] mode6Array = new Mode6[2];
        mode6Array[3 >> 2] = LONG;
        mode6Array[5 >> 2] = SHORT;
        return mode6Array;
    }

    private static String calcString_238(byte[] byArray) {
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

    private static int calcInt_396(long l, long l2) {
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
            case 0 -> 19;
            case 1 -> 5;
            case 2 -> 36;
            case 3 -> 25;
            case 4 -> 1;
            case 5 -> 27;
            case 6 -> 2;
            case 7 -> 39;
            case 8 -> 38;
            case 9 -> 11;
            case 10 -> 4;
            case 11 -> 35;
            case 12 -> 43;
            case 13 -> 13;
            case 14 -> 0;
            case 15 -> 58;
            case 16 -> 30;
            case 17 -> 15;
            case 18 -> 29;
            case 19 -> 62;
            case 20 -> 26;
            case 21 -> 32;
            case 22 -> 47;
            case 23 -> 14;
            case 24 -> 16;
            case 25 -> 50;
            case 26 -> 40;
            case 27 -> 48;
            case 28 -> 63;
            case 29 -> 20;
            case 30 -> 44;
            case 31 -> 17;
            case 32 -> 49;
            case 33 -> 21;
            case 34 -> 57;
            case 35 -> 33;
            case 36 -> 60;
            case 37 -> 18;
            case 38 -> 7;
            case 39 -> 55;
            case 40 -> 41;
            case 41 -> 45;
            case 42 -> 8;
            case 43 -> 23;
            case 44 -> 37;
            case 45 -> 6;
            case 46 -> 12;
            case 47 -> 28;
            case 48 -> 34;
            case 49 -> 22;
            case 50 -> 9;
            case 51 -> 52;
            case 52 -> 24;
            case 53 -> 59;
            case 54 -> 46;
            case 55 -> 61;
            case 56 -> 10;
            case 57 -> 31;
            case 58 -> 54;
            case 59 -> 53;
            case 60 -> 56;
            case 61 -> 42;
            case 62 -> 3;
            default -> 51;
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
        Mode6.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_377() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0019.(\t/g\u00054*U5s\u00157aD1{\u00132;\t4\u007f\u00060a\u00fc";
        objectArray[1] = "S\u0000\u0002<\u0002%z9\u001e&\u0000y`-\u000e%Khd%\b \u0011%a!\u001d\"K\u00d03";
        objectArray[2] = "\u0006yU\u0015-p\u001acWI7d\n`\u001cX3l\feF\u0015>u\u0000%GO6i\u001a%]Y5`\n\u007fA\u0015\u000fi\brWI\u0016k\u0019~F";
        objectArray[3] = "XT\u0011<z$S[\u0000s\u0007<@\\\t:";
        objectArray[4] = "L9\t$\":P#\u000bx8.@ @i?=Fe\u001b~9#Pe=~\"&M,;~9#P";
        objectArray[5] = "TV3\u0010\u001e\\}o/\n\u001c\u0000g{?\tW\u0011cs9\f\r\\fw,\u000eW\u00a94";
        objectArray[6] = "+_\u0017ExK P\u0006\n\u0013I4S";
        objectArray[7] = "&wbs!\u0000-xs<L\u0000-eg";
        objectArray[8] = "J\u0001P\u0004fYA\u000eAK\u0007WJ\u0005E\u0011";
        objectArray[9] = "9.%\u0017\u001f3&zye\"M\u001fZ\u001c\u0005]3+l%\u001a\to";
        objectArray[10] = "C\u0017=\u000ftz\\Ca}\u03bbC\u001f\u0014h\u000031NOz\u0019\r";
        objectArray[11] = "wzB&lSs%Do\u000eDL}\u0011,sS#v\u0006+jhv)Dj5\u0007}>Cs\u000e";
        objectArray[12] = "oa@\u0003\u0007\r7m\u0002@:\u0015:cBT}\u0005S:\u000f\u0005^\u000em=Z]Kkii\u0004D\u0001\u0004b~\u0003]:W5x\u0005\u0004\\\u000f9:F9";
        objectArray[13] = "gt\u0015,491(\u0003<Wx^/\u001cj*o1$\u000bm3Td{I,l;olN5W";
        objectArray[14] = "MJN}h]R\u001e\u0012\u000f}d\u0011I\u001br/\u0016@\u0012\tk";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "=X\u0016\"#)\"\fJP\u0001P\u001a9sP:+d\u0011Vi%\u007f8";
    }

    private static Class calcClass_334(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode6.calcInt_396(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode6.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1002(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1003(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1004(long l, long l2) {
        int n = Mode6.calcInt_396(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode6.calcClass_334(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode6.calcClass_334(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode6.calcField_1002(clazz3, string2, clazz2)) != null) {
                    Mode6.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode6.calcField_1003(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode6.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode6.calcClass_334(632020208697711L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1002(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1003(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1004(long l, long l2) {
        int n = Mode6.calcInt_396(l, l2);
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
                clazz3 = Mode6.calcClass_334(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode6.calcClass_334(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode6.calcMethod_1002(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode6.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode6.calcClass_334(632020208697711L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode6.calcMethod_1003(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode6.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode6.calcClass_334(632020208697711L, 0L);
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

    private static MethodHandle calcMethodHandle_334(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'm' || c == 'e' || c == 'Y' || c == '\u00ea') {
                field = Mode6.calcField_1004(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'm' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'Y' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode6.calcMethod_1004(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'M' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_415(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode6.calcMethodHandle_334(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_444(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode6.class, "calcObject_415", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

