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

public final class HoleFillerMode2
extends Enum<HoleFillerMode2> {
    public static final /* enum */ HoleFillerMode2 SEQUENTIAL;
    public static final /* enum */ HoleFillerMode2 VANILLA;
    private static final /* synthetic */ HoleFillerMode2[] CONST_2846;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static HoleFillerMode2[] values() {
        long l = longValue ^ 0x1F25B547149EL;
        return (HoleFillerMode2[])CONST_2846.clone();
    }

    public static HoleFillerMode2 valueOf(String string) {
        long l = longValue ^ 0x19707CF6D15AL;
        return Enum.valueOf(HoleFillerMode2.class, string);
    }

    private static /* synthetic */ HoleFillerMode2[] getHoleFillerMode2Array() {
        long l = longValue ^ 0x5D03B992A10CL;
        HoleFillerMode2[] holeFillerMode2Array = new HoleFillerMode2[2];
        holeFillerMode2Array[5 >> 3] = VANILLA;
        holeFillerMode2Array[4 ^ 5] = SEQUENTIAL;
        return holeFillerMode2Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(5683366353049970020L, -398577300925011788L, MethodHandles.lookup().lookupClass()).calcLong_10(176959821399437L);
        long l = longValue ^ 0x735A1659E0E4L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        HoleFillerMode2.doVoid_785();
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
        String string = "\u00fc\u00b5\u00bb<\u00e1`\u00a6K\u0010.'\u00e7\u00ca\u0003L\u00864\u00bc\u00fc\u008b\u00ba\u00ccz\u0019\u00b3";
        int n2 = "\u00fc\u00b5\u00bb<\u00e1`\u00a6K\u0010.'\u00e7\u00ca\u0003L\u00864\u00bc\u00fc\u008b\u00ba\u00ccz\u0019\u00b3".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = HoleFillerMode2.calcString_739(byArray3).intern();
            if ((n4 += n3) >= n2) {
                VANILLA = new HoleFillerMode2();
                SEQUENTIAL = new HoleFillerMode2();
                CONST_2846 = HoleFillerMode2.getHoleFillerMode2Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private HoleFillerMode2() {
        int n2 = n;
        HoleFillerMode2 holeFillerMode2 = this;
    }

    private static String calcString_739(byte[] byArray) {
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

    private static int calcInt_954(long l, long l2) {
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
            case 0 -> 38;
            case 1 -> 3;
            case 2 -> 27;
            case 3 -> 11;
            case 4 -> 14;
            case 5 -> 47;
            case 6 -> 54;
            case 7 -> 15;
            case 8 -> 19;
            case 9 -> 32;
            case 10 -> 61;
            case 11 -> 52;
            case 12 -> 55;
            case 13 -> 63;
            case 14 -> 49;
            case 15 -> 10;
            case 16 -> 53;
            case 17 -> 17;
            case 18 -> 46;
            case 19 -> 48;
            case 20 -> 25;
            case 21 -> 34;
            case 22 -> 58;
            case 23 -> 26;
            case 24 -> 51;
            case 25 -> 37;
            case 26 -> 44;
            case 27 -> 21;
            case 28 -> 39;
            case 29 -> 20;
            case 30 -> 57;
            case 31 -> 6;
            case 32 -> 36;
            case 33 -> 0;
            case 34 -> 31;
            case 35 -> 29;
            case 36 -> 23;
            case 37 -> 43;
            case 38 -> 13;
            case 39 -> 2;
            case 40 -> 9;
            case 41 -> 5;
            case 42 -> 28;
            case 43 -> 50;
            case 44 -> 8;
            case 45 -> 1;
            case 46 -> 30;
            case 47 -> 56;
            case 48 -> 12;
            case 49 -> 59;
            case 50 -> 62;
            case 51 -> 24;
            case 52 -> 35;
            case 53 -> 7;
            case 54 -> 22;
            case 55 -> 4;
            case 56 -> 41;
            case 57 -> 42;
            case 58 -> 16;
            case 59 -> 18;
            case 60 -> 40;
            case 61 -> 45;
            case 62 -> 60;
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
        HoleFillerMode2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_785() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "]x\u001exS(Ab\u001c$I<QaW5M4Wd\rx@-[$\f\"H1A$\u00164K8Q~\nxq1Ss\u001c$h3B\u007f\r";
        objectArray[1] = "W)-A8\u0005\\&<\u000eE\u001dO!5G";
        objectArray[2] = "W-G\u001d0'K7EA*3[4\u000eP- ]qUG+>KqmR6:m+I_1";
        objectArray[3] = "/*M1H 30OmR4#3\u0004|V<%6^1S804\u0004\u03aa";
        objectArray[4] = "u/\u007fj\u0018T\\\u0016cp\u001a\bF\u0002ssQ\u0019B\nuv\u000bTG\u000e`tQ\u03cf\u0015";
        objectArray[5] = "p\u00015K<fY8)Q>:C,9Ru+G$?W/fB *Uu\u03fd\u0010";
        objectArray[6] = "V\u000bH**\u001b]\u0004YeA\u0019I\u0007";
        objectArray[7] = "IOu\u001e?XB@dQRXB]p";
        objectArray[8] = "\u000b0\u0017OV'\u0000?\u0006\u00007)\u000b4\u0002Z";
        objectArray[9] = "bC2\u0010o\u00111\u000b(\u0018T!\u0015*\u000bl\u0012&\u0019:\u0012!nJ<BmJ=\u0002&J";
        objectArray[10] = "\n]`\u000ef8Y\u0015z\u0006]\u02dc0VdA,?\tUvP1";
        objectArray[11] = "m'e\u0019nv! -\u001e\u0002g8|i\u0011EwQ%}\u0000fa5hnA}\u0019.(uL}$2|y|>& }x\u0013r!hz\u0014";
        objectArray[12] = "^JIH]\n\u0007\fI6\u001be\u001d@\u0014\u0006HX\u0001\u0014\u00186HU\u0003@\n\u000bT\u0001\u000fp";
        objectArray[13] = "oJLbEN<\u0002Vj~{\u001c<i\u0017:lU@\u00187O\u001e>\u0013P-G";
        objectArray[14] = "\u0004\u0000`(K\u0010WHz p\u03d6>\u000bdg\u0001\u0017\u0007\bvv\u001c{";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "bJ*X\u0007\u0015:\u0003?T<\u0001[EvD\fRfY\"H<Rk[vZ\u0001N?WF";
    }

    private static Class calcClass_696(long l, long l2) {
        Class<?> clazz = null;
        int n = HoleFillerMode2.calcInt_954(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            HoleFillerMode2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2088(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2089(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2090(long l, long l2) {
        int n = HoleFillerMode2.calcInt_954(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = HoleFillerMode2.calcClass_696(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HoleFillerMode2.calcClass_696(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HoleFillerMode2.calcField_2088(clazz3, string2, clazz2)) != null) {
                    HoleFillerMode2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HoleFillerMode2.calcField_2089(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HoleFillerMode2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HoleFillerMode2.calcClass_696(563222431469425L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2088(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2089(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2090(long l, long l2) {
        int n = HoleFillerMode2.calcInt_954(l, l2);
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
                clazz3 = HoleFillerMode2.calcClass_696(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HoleFillerMode2.calcClass_696(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HoleFillerMode2.calcMethod_2088(clazz, string, clazz2, n2, classArray2)) != null) {
                        HoleFillerMode2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HoleFillerMode2.calcClass_696(563222431469425L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HoleFillerMode2.calcMethod_2089(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HoleFillerMode2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HoleFillerMode2.calcClass_696(563222431469425L, 0L);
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

    private static MethodHandle calcMethodHandle_696(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'c' || c == '\u00d4' || c == 'L' || c == 'o') {
                field = HoleFillerMode2.calcField_2090(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'c' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'L' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = HoleFillerMode2.calcMethod_2090(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'i' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_956(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = HoleFillerMode2.calcMethodHandle_696(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1084(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HoleFillerMode2.class, "calcObject_956", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

