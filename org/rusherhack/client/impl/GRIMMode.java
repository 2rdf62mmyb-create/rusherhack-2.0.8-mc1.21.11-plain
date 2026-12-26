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

public final class GRIMMode
extends Enum<GRIMMode> {
    public static final /* enum */ GRIMMode OFF;
    public static final /* enum */ GRIMMode GRIM;
    private static final /* synthetic */ GRIMMode[] CONST_2181;
    public static final /* enum */ GRIMMode NCP;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-6948568419618558154L, 8828678709565435920L, MethodHandles.lookup().lookupClass()).calcLong_10(19591787846236L);
        long l = longValue ^ 0x754B599B01CAL;
        listOfObject = new Object[17];
        listOfString = new String[17];
        GRIMMode.doVoid_608();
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
        String string = "\u00eem9\u00b6\u00b5\u001e[6\b\u00ed'\u00f1\\8\u00ba\u00a7\u00c1\bw\u0090_\u00bdQ\u00beVr";
        int n2 = "\u00eem9\u00b6\u00b5\u001e[6\b\u00ed'\u00f1\\8\u00ba\u00a7\u00c1\bw\u0090_\u00bdQ\u00beVr".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = GRIMMode.calcString_510(byArray3).intern();
            if ((n4 += n3) >= n2) {
                GRIM = new GRIMMode();
                NCP = new GRIMMode();
                OFF = new GRIMMode();
                CONST_2181 = GRIMMode.getGRIMModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static GRIMMode[] values() {
        long l = longValue ^ 0x212053ADB75L;
        return (GRIMMode[])CONST_2181.clone();
    }

    public static GRIMMode valueOf(String string) {
        long l = longValue ^ 0x3C276678CBBAL;
        return Enum.valueOf(GRIMMode.class, string);
    }

    private GRIMMode() {
        int n2 = n;
        GRIMMode gRIMMode = this;
    }

    private static /* synthetic */ GRIMMode[] getGRIMModeArray() {
        long l = longValue ^ 0x49F3267C35BFL;
        GRIMMode[] gRIMModeArray = new GRIMMode[3];
        gRIMModeArray[5 >> 3] = GRIM;
        gRIMModeArray[3 >> 1] = NCP;
        gRIMModeArray[2] = OFF;
        return gRIMModeArray;
    }

    private static String calcString_510(byte[] byArray) {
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

    private static int calcInt_721(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 15;
            case 2 -> 61;
            case 3 -> 56;
            case 4 -> 55;
            case 5 -> 29;
            case 6 -> 52;
            case 7 -> 24;
            case 8 -> 8;
            case 9 -> 18;
            case 10 -> 6;
            case 11 -> 28;
            case 12 -> 22;
            case 13 -> 36;
            case 14 -> 30;
            case 15 -> 39;
            case 16 -> 5;
            case 17 -> 47;
            case 18 -> 59;
            case 19 -> 26;
            case 20 -> 63;
            case 21 -> 10;
            case 22 -> 44;
            case 23 -> 58;
            case 24 -> 54;
            case 25 -> 43;
            case 26 -> 33;
            case 27 -> 11;
            case 28 -> 13;
            case 29 -> 53;
            case 30 -> 0;
            case 31 -> 48;
            case 32 -> 40;
            case 33 -> 21;
            case 34 -> 42;
            case 35 -> 62;
            case 36 -> 16;
            case 37 -> 37;
            case 38 -> 46;
            case 39 -> 14;
            case 40 -> 35;
            case 41 -> 17;
            case 42 -> 50;
            case 43 -> 60;
            case 44 -> 23;
            case 45 -> 38;
            case 46 -> 49;
            case 47 -> 3;
            case 48 -> 57;
            case 49 -> 27;
            case 50 -> 51;
            case 51 -> 20;
            case 52 -> 1;
            case 53 -> 45;
            case 54 -> 4;
            case 55 -> 25;
            case 56 -> 34;
            case 57 -> 9;
            case 58 -> 12;
            case 59 -> 19;
            case 60 -> 7;
            case 61 -> 32;
            case 62 -> 2;
            default -> 41;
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
        GRIMMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_608() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "/o\u0003j~<3u\u00016d(#vJ'` %s\u0010je$0qJ\u0251";
        objectArray[1] = "\u001fK1\u0007?66r-\u001d=j,f=\u001ev{(n;\u001b,6-j.\u0019v\u020d\u007f";
        objectArray[2] = "t~H\u0019+hhdJE1|xg\u0001T6o~\"LX4pzbK\u0019\u001arvaNY=HoeCD";
        objectArray[3] = "`\r#T\u0010qk\u00022\u001bmix\u0005;R";
        objectArray[4] = "^%/\u0013<^w\u001c3\t>\u0002m\b#\nu\u0013i\u0000%\u000f/^l\u00040\ru\u0265>";
        objectArray[5] = "V\u0016-V =J\f/\n:)Z\u000fd\u001b=:\\J)\u0017?%X\n.V3:^\u0011'\u001d<<\u00177>\n;&^'+\b&=K\u0001";
        objectArray[6] = "Km\u001ay2_@b\u000b6Y]Ta";
        objectArray[7] = "\u0004\bm\u001e'7\u000f\u0007|QJ7\u000f\u001ah";
        objectArray[8] = "\u0012\f-FJt\u0019\u0003<\t+z\u0012\b8S";
        objectArray[9] = "sw\b|)n}bE\u001c\u0019_\rUy#1t,o\u0012-$9";
        objectArray[10] = "A6\u0006\u0015k$O#KuR\u0004&QH\u0012e/\u0001:F\u0007(";
        objectArray[11] = "S]Xv}9]H\u0015\u0016E\u001c\":\u0016qs2\u0013Q\u0018d>";
        objectArray[12] = "C(7_\u001e\u0014M=z?\u0201\u007fG\"~M\u000b\u001b\u0015+$^a";
        objectArray[13] = ":(~;Kh<kvf1z\u0001n-bH?8;w1\u000bV;>.rXond}11";
        objectArray[14] = "\u0012\u0018K9\u0002%\u0012O\r`>?GMNiy/.\u0014Y\u007f\u0006%\u0014SMf_A\u0014CZ}WxA\u0019\t>>}\u001fQ\u000e8Z}H\u0017W\u0004";
        objectArray[15] = "M\u00018g:sC\u0014u\u0007\u03ec\u0018I\u000bqu/|\u001b\u0002+f";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "ftgE\u0011v6w4I}(_6dR\u0004mfc>\u0001G\u0004efgB\u0014=0<4\u0001}";
    }

    private static Class calcClass_537(long l, long l2) {
        Class<?> clazz = null;
        int n = GRIMMode.calcInt_721(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            GRIMMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1611(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1612(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1613(long l, long l2) {
        int n = GRIMMode.calcInt_721(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = GRIMMode.calcClass_537(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GRIMMode.calcClass_537(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GRIMMode.calcField_1611(clazz3, string2, clazz2)) != null) {
                    GRIMMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GRIMMode.calcField_1612(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GRIMMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GRIMMode.calcClass_537(612018326388788L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1611(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1612(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1613(long l, long l2) {
        int n = GRIMMode.calcInt_721(l, l2);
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
                clazz3 = GRIMMode.calcClass_537(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GRIMMode.calcClass_537(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GRIMMode.calcMethod_1611(clazz, string, clazz2, n2, classArray2)) != null) {
                        GRIMMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GRIMMode.calcClass_537(612018326388788L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GRIMMode.calcMethod_1612(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GRIMMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GRIMMode.calcClass_537(612018326388788L, 0L);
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

    private static MethodHandle calcMethodHandle_537(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fe' || c == 'w' || c == 'F' || c == 'T') {
                field = GRIMMode.calcField_1613(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fe' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'w' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'F' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = GRIMMode.calcMethod_1613(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_716(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = GRIMMode.calcMethodHandle_537(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_806(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GRIMMode.class, "calcObject_716", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

