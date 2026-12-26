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

public final class FreeLookMode2
extends Enum<FreeLookMode2> {
    public static final /* enum */ FreeLookMode2 HOLD;
    private static final /* synthetic */ FreeLookMode2[] CONST_3523;
    public static final /* enum */ FreeLookMode2 TOGGLE;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static FreeLookMode2 valueOf(String string) {
        long l = longValue ^ 0xD058C36BF11L;
        return Enum.valueOf(FreeLookMode2.class, string);
    }

    private static /* synthetic */ FreeLookMode2[] getFreeLookMode2Array() {
        long l = longValue ^ 0x45385D49F55BL;
        FreeLookMode2[] freeLookMode2Array = new FreeLookMode2[2];
        freeLookMode2Array[3 >> 2] = HOLD;
        freeLookMode2Array[3 & 5] = TOGGLE;
        return freeLookMode2Array;
    }

    public static FreeLookMode2[] values() {
        long l = longValue ^ 0x2C2DEF52E1BEL;
        return (FreeLookMode2[])CONST_3523.clone();
    }

    private FreeLookMode2() {
        int n2 = n;
        FreeLookMode2 freeLookMode2 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-7569249571750674337L, -6531294085165064997L, MethodHandles.lookup().lookupClass()).calcLong_10(46064566990588L);
        long l = longValue ^ 0x7CEA15657F5L;
        listOfObject = new Object[14];
        listOfString = new String[14];
        FreeLookMode2.doVoid_952();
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
        String string = "P\u00f5\u00f9\u00df'\u00df\u001c\u00a7\bZ5\u00feD\u00f8`u\u00f4";
        int n2 = "P\u00f5\u00f9\u00df'\u00df\u001c\u00a7\bZ5\u00feD\u00f8`u\u00f4".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = FreeLookMode2.calcString_959(byArray3).intern();
            if ((n4 += n3) >= n2) {
                HOLD = new FreeLookMode2();
                TOGGLE = new FreeLookMode2();
                CONST_3523 = FreeLookMode2.getFreeLookMode2Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_959(byte[] byArray) {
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

    private static int calcInt_1180(long l, long l2) {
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
            case 1 -> 21;
            case 2 -> 35;
            case 3 -> 42;
            case 4 -> 7;
            case 5 -> 26;
            case 6 -> 10;
            case 7 -> 14;
            case 8 -> 50;
            case 9 -> 33;
            case 10 -> 4;
            case 11 -> 51;
            case 12 -> 6;
            case 13 -> 20;
            case 14 -> 56;
            case 15 -> 3;
            case 16 -> 36;
            case 17 -> 62;
            case 18 -> 52;
            case 19 -> 37;
            case 20 -> 63;
            case 21 -> 15;
            case 22 -> 48;
            case 23 -> 28;
            case 24 -> 44;
            case 25 -> 1;
            case 26 -> 46;
            case 27 -> 61;
            case 28 -> 32;
            case 29 -> 9;
            case 30 -> 58;
            case 31 -> 25;
            case 32 -> 19;
            case 33 -> 60;
            case 34 -> 57;
            case 35 -> 8;
            case 36 -> 0;
            case 37 -> 2;
            case 38 -> 49;
            case 39 -> 30;
            case 40 -> 12;
            case 41 -> 54;
            case 42 -> 29;
            case 43 -> 34;
            case 44 -> 39;
            case 45 -> 23;
            case 46 -> 22;
            case 47 -> 16;
            case 48 -> 43;
            case 49 -> 13;
            case 50 -> 18;
            case 51 -> 31;
            case 52 -> 55;
            case 53 -> 27;
            case 54 -> 24;
            case 55 -> 59;
            case 56 -> 17;
            case 57 -> 47;
            case 58 -> 41;
            case 59 -> 53;
            case 60 -> 45;
            case 61 -> 40;
            case 62 -> 11;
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
        FreeLookMode2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_952() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "2\u0011j+IE.\u000bhwSQ>\b#fWY8\ry+R]-\u000f#\u04ad";
        objectArray[1] = "hOW\u0003\n9AvK\u0019\be[b[\u001aCt_j]\u001f\u00199ZnH\u001dC\u04bf\b";
        objectArray[2] = "!zU#Q1\bCI9Sm\u0012WY:\u0018|\u0016__?B1\u0013[J=\u0018\u04b7A";
        objectArray[3] = "\u0012\u001bE$\u0012\u0006\u000e\u0001Gx\b\u0012\u001e\u0002\fi\f\u001a\u0018\u0007V$\u0001\u0003\u0014GDo\u0001\u0007\b\u001bG$\u0003\u001c\u0010\u0004Cd\u0004]\u001c\u001bE$0\u001f\u001c\u0010Gx2\u0016\u001b\fPo\u000e\u0010\u0018";
        objectArray[4] = "A}l#\u0002KJr}l\u007fSYut%";
        objectArray[5] = "\u0003ROJZM\b]^\u00051O\u001c^";
        objectArray[6] = "\u000f`0\u0002\")\u0004o!MO)\u0004r5";
        objectArray[7] = "8U?\u0012\u0006\u000f3Z.]g\u00018Q*\u0007";
        objectArray[8] = "\u0018ks<:)Md{\u0004\u0193\u0016Elti&o\u0005u(b";
        objectArray[9] = "fp\u000fdk\u00043\u007f\u0007\\W|FZl8qX:jSm~P";
        objectArray[10] = "hW\u000enKy=X\u0006Vk\u0001C~)\u001b7\"jRU*\bweZ";
        objectArray[11] = "#uE\u0016P\u000bc/\u000f\u0017-\u0004qpB\u0014j\u0014\u0018(\\A\\\u0003(,D\u0000Oz\"jB\u001bU\u0005uiA\u0014-AynP\u0004\\\u0001#$Qy";
        objectArray[12] = "]\u0007X\u001eDi\b\bP&\u0570V\u0000\u0000_KX/@\u0019\u0003@8";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "V]O\u0006'_\u0010\u0003\u0013F_\nl\u0001S\u0000=^\u0013VP\u00032&VEP\u001f'Y\u0001FS\u0010_";
    }

    private static Class calcClass_852(long l, long l2) {
        Class<?> clazz = null;
        int n = FreeLookMode2.calcInt_1180(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            FreeLookMode2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2556(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2557(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2558(long l, long l2) {
        int n = FreeLookMode2.calcInt_1180(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = FreeLookMode2.calcClass_852(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FreeLookMode2.calcClass_852(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FreeLookMode2.calcField_2556(clazz3, string2, clazz2)) != null) {
                    FreeLookMode2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FreeLookMode2.calcField_2557(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FreeLookMode2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FreeLookMode2.calcClass_852(510511356227482L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2556(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2557(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2558(long l, long l2) {
        int n = FreeLookMode2.calcInt_1180(l, l2);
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
                clazz3 = FreeLookMode2.calcClass_852(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FreeLookMode2.calcClass_852(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FreeLookMode2.calcMethod_2556(clazz, string, clazz2, n2, classArray2)) != null) {
                        FreeLookMode2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FreeLookMode2.calcClass_852(510511356227482L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FreeLookMode2.calcMethod_2557(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FreeLookMode2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FreeLookMode2.calcClass_852(510511356227482L, 0L);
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

    private static MethodHandle calcMethodHandle_852(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c4' || c == 'S' || c == '\u00ed' || c == 'h') {
                field = FreeLookMode2.calcField_2558(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'S' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ed' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = FreeLookMode2.calcMethod_2558(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'P' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1189(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = FreeLookMode2.calcMethodHandle_852(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1355(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FreeLookMode2.class, "calcObject_1189", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

