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

public final class NORMALSTRICTMode
extends Enum<NORMALSTRICTMode> {
    public static final /* enum */ NORMALSTRICTMode NORMAL;
    public static final /* enum */ NORMALSTRICTMode STRICT;
    public static final /* enum */ NORMALSTRICTMode OFF;
    private static final /* synthetic */ NORMALSTRICTMode[] CONST_2849;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private NORMALSTRICTMode() {
        int n2 = n;
        NORMALSTRICTMode nORMALSTRICTMode = this;
    }

    public static NORMALSTRICTMode[] values() {
        long l = longValue ^ 0x17E25307F234L;
        return (NORMALSTRICTMode[])CONST_2849.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(4345156652646096560L, 26924660548005099L, MethodHandles.lookup().lookupClass()).calcLong_10(101300286597536L);
        long l = longValue ^ 0x19DF6B77785BL;
        listOfObject = new Object[17];
        listOfString = new String[17];
        NORMALSTRICTMode.doVoid_787();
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
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u00b7\u00beg\u00d4\u00de\u00eaN\u00af\b\u00b2\u00ef\u00c7\u00b7\u00a5\u0007bG\bC\u00fa24\u00f2'\u00eb\u00bf";
        int n2 = "\u00b7\u00beg\u00d4\u00de\u00eaN\u00af\b\u00b2\u00ef\u00c7\u00b7\u00a5\u0007bG\bC\u00fa24\u00f2'\u00eb\u00bf".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = NORMALSTRICTMode.calcString_741(byArray3).intern();
            if ((n4 += n3) >= n2) {
                OFF = new NORMALSTRICTMode();
                NORMAL = new NORMALSTRICTMode();
                STRICT = new NORMALSTRICTMode();
                CONST_2849 = NORMALSTRICTMode.getNORMALSTRICTModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static NORMALSTRICTMode valueOf(String string) {
        long l = longValue ^ 0x3A02C55354FDL;
        return Enum.valueOf(NORMALSTRICTMode.class, string);
    }

    private static /* synthetic */ NORMALSTRICTMode[] getNORMALSTRICTModeArray() {
        long l = longValue ^ 0x524C9C2BE2B2L;
        NORMALSTRICTMode[] nORMALSTRICTModeArray = new NORMALSTRICTMode[3];
        nORMALSTRICTModeArray[2 & 5] = OFF;
        nORMALSTRICTModeArray[4 ^ 5] = NORMAL;
        nORMALSTRICTModeArray[2] = STRICT;
        return nORMALSTRICTModeArray;
    }

    private static String calcString_741(byte[] byArray) {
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

    private static int calcInt_956(long l, long l2) {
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
            case 0 -> 17;
            case 1 -> 50;
            case 2 -> 37;
            case 3 -> 41;
            case 4 -> 28;
            case 5 -> 10;
            case 6 -> 2;
            case 7 -> 35;
            case 8 -> 29;
            case 9 -> 30;
            case 10 -> 26;
            case 11 -> 48;
            case 12 -> 16;
            case 13 -> 13;
            case 14 -> 61;
            case 15 -> 58;
            case 16 -> 20;
            case 17 -> 44;
            case 18 -> 60;
            case 19 -> 39;
            case 20 -> 43;
            case 21 -> 51;
            case 22 -> 57;
            case 23 -> 6;
            case 24 -> 9;
            case 25 -> 4;
            case 26 -> 47;
            case 27 -> 24;
            case 28 -> 23;
            case 29 -> 40;
            case 30 -> 3;
            case 31 -> 32;
            case 32 -> 15;
            case 33 -> 8;
            case 34 -> 12;
            case 35 -> 49;
            case 36 -> 59;
            case 37 -> 46;
            case 38 -> 7;
            case 39 -> 11;
            case 40 -> 45;
            case 41 -> 31;
            case 42 -> 54;
            case 43 -> 42;
            case 44 -> 36;
            case 45 -> 63;
            case 46 -> 14;
            case 47 -> 25;
            case 48 -> 19;
            case 49 -> 21;
            case 50 -> 38;
            case 51 -> 52;
            case 52 -> 56;
            case 53 -> 53;
            case 54 -> 55;
            case 55 -> 34;
            case 56 -> 0;
            case 57 -> 22;
            case 58 -> 27;
            case 59 -> 18;
            case 60 -> 5;
            case 61 -> 1;
            case 62 -> 33;
            default -> 62;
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
        NORMALSTRICTMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_787() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "zOAG\rXfUC\u001b\u0017LvV\b\n\u0013DpSRG\u0016@eQ\b\u03d1";
        objectArray[1] = "\u0000R@z{()k\\`yt3\u007fLc2e7wJfh(2s_d2\u03be`";
        objectArray[2] = "X5\b^h8D/\n\u0002r,T,A\u0013v$R)\u001b^s G+A\u03f8";
        objectArray[3] = "a2jnipj={!\u0014hy:rh";
        objectArray[4] = "\u0005*Fo\u0007U,\u0013Zu\u0005\t6\u0007JvN\u00182\u000fLs\u0014U7\u000bYqN\u03c3e";
        objectArray[5] = "u(\u0018u*%i2\u001a)01y1Q849\u007f4\u000bu9 st\u0019>9$o(\u001au;?w7\u001e5<~{(\u0018u\b<{#\u001a)\n5|?\r>63\u007f";
        objectArray[6] = "lxc#^Ugwrl5Wst";
        objectArray[7] = "b\n\u0003j5Ni\u0005\u0012%XNi\u0018\u0006";
        objectArray[8] = "A~LJ( Jq]\u0005I.AzY_";
        objectArray[9] = ">#n\u000efdh0m~\u04cc\n?#d\u0012`m=?`\u001a";
        objectArray[10] = "\u0019Dif9\u0011\u001e\\v}_X \u001czcg\u0010@\u001e/k4 \u001aH{4o@\u0018\u001dsg_";
        objectArray[11] = "idlQ*@-zwTA[<zhS\u0006KU#tC!\u0015:$~F:%opz\u0006qEm%rUA\u0019/gzU$]1|\u007f>";
        objectArray[12] = "15/NSZg&,>,sQ\u001e\u0003zj\u000ee>:\u0007\u0004Xv=";
        objectArray[13] = "O\u0018\u00066\u0007!\u0019\u000b\u0005F\u015dON\u0018\f*\u0001(L\u0004\b\">";
        objectArray[14] = "\u0015o-t\u0019KC|.\u0004gka\u0001rjEU\u0016o$yF";
        objectArray[15] = ")n\u000e\u001e\u0000v\u007f}\rnbDIA 29\"}e\u001bWWtnf";
        Object[] objectArray2 = objectArray;
        objectArray[16] = " Y\b5\tU|\u001a\u000fddF\u001c[_e\\Z|Y\nm\u000fj&\u000f^2T\n$ZVad";
    }

    private static Class calcClass_698(long l, long l2) {
        Class<?> clazz = null;
        int n = NORMALSTRICTMode.calcInt_956(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            NORMALSTRICTMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2094(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2095(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2096(long l, long l2) {
        int n = NORMALSTRICTMode.calcInt_956(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = NORMALSTRICTMode.calcClass_698(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NORMALSTRICTMode.calcClass_698(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NORMALSTRICTMode.calcField_2094(clazz3, string2, clazz2)) != null) {
                    NORMALSTRICTMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NORMALSTRICTMode.calcField_2095(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NORMALSTRICTMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NORMALSTRICTMode.calcClass_698(617766508743516L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2094(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2095(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2096(long l, long l2) {
        int n = NORMALSTRICTMode.calcInt_956(l, l2);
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
                clazz3 = NORMALSTRICTMode.calcClass_698(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NORMALSTRICTMode.calcClass_698(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NORMALSTRICTMode.calcMethod_2094(clazz, string, clazz2, n2, classArray2)) != null) {
                        NORMALSTRICTMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NORMALSTRICTMode.calcClass_698(617766508743516L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NORMALSTRICTMode.calcMethod_2095(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NORMALSTRICTMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NORMALSTRICTMode.calcClass_698(617766508743516L, 0L);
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

    private static MethodHandle calcMethodHandle_698(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'b' || c == 'I' || c == '\u00c7' || c == 'H') {
                field = NORMALSTRICTMode.calcField_2096(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'b' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'I' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c7' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = NORMALSTRICTMode.calcMethod_2096(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00eb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_958(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = NORMALSTRICTMode.calcMethodHandle_698(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1086(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NORMALSTRICTMode.class, "calcObject_958", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

