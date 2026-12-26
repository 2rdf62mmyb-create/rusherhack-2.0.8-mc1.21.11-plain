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

public final class GREENBLUEMode
extends Enum<GREENBLUEMode> {
    public static final /* enum */ GREENBLUEMode GREEN;
    public static final /* enum */ GREENBLUEMode BLUE;
    private static final /* synthetic */ GREENBLUEMode[] CONST_2930;
    public static final /* enum */ GREENBLUEMode ALPHA;
    public static final /* enum */ GREENBLUEMode RED;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                GREENBLUEMode.longValue = VectorUtil.calcUtil3_2(7878462207622246710L, 1115560215330445949L, MethodHandles.lookup().lookupClass()).calcLong_10(212068623322508L);
                var9 = GREENBLUEMode.longValue ^ 93188207025953L;
                GREENBLUEMode.listOfObject = new Object[18];
                GREENBLUEMode.listOfString = new String[18];
                GREENBLUEMode.doVoid_812();
                var1_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var2_2 = 1; var2_2 < 8; ++var2_2) {
                    v2 = v2;
                    v2[var2_2] = (byte)(var9 << var2_2 * 8 >>> 56);
                }
                var1_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var0_3 = new String[4];
                var6_4 = 0;
                var5_5 = "aH(ez\u00a5\u0000U\b0%\u008c!\u009e\u000f\u00ce\u00c1";
                var7_6 = "aH(ez\u00a5\u0000U\b0%\u008c!\u009e\u000f\u00ce\u00c1".length();
                var4_7 = 8;
                var3_8 = -1;
lbl22:
                // 2 sources

                while (true) {
                    v3 = ++var3_8;
                    v4 = var5_5.substring(v3, v3 + var4_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl27:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = GREENBLUEMode.calcString_779(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00fe\u00e4\u00fbL\u00ab\\\u00ac\u00cc\b\u00eex\u00d52\u00eeB$\u00b7";
                    var7_6 = "\u00fe\u00e4\u00fbL\u00ab\\\u00ac\u00cc\b\u00eex\u00d52\u00eeB$\u00b7".length();
                    var4_7 = 8;
                    var3_8 = -1;
lbl36:
                    // 2 sources

                    while (true) {
                        v6 = ++var3_8;
                        v4 = var5_5.substring(v6, v6 + var4_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl41:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = GREENBLUEMode.calcString_779(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var1_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl53:
                // 1 sources

                ** continue;
            }
        }
        GREENBLUEMode.RED = new GREENBLUEMode();
        GREENBLUEMode.GREEN = new GREENBLUEMode();
        GREENBLUEMode.BLUE = new GREENBLUEMode();
        GREENBLUEMode.ALPHA = new GREENBLUEMode();
        GREENBLUEMode.CONST_2930 = GREENBLUEMode.getGREENBLUEModeArray();
    }

    private GREENBLUEMode() {
        int n2 = n;
        GREENBLUEMode gREENBLUEMode = this;
    }

    public static GREENBLUEMode[] values() {
        long l = longValue ^ 0xCB769076C2AL;
        return (GREENBLUEMode[])CONST_2930.clone();
    }

    private static /* synthetic */ GREENBLUEMode[] getGREENBLUEModeArray() {
        long l = longValue ^ 0x170C513E817AL;
        GREENBLUEMode[] gREENBLUEModeArray = new GREENBLUEMode[4];
        gREENBLUEModeArray[3 >> 2] = RED;
        gREENBLUEModeArray[3 & 5] = GREEN;
        gREENBLUEModeArray[2] = BLUE;
        gREENBLUEModeArray[3] = ALPHA;
        return gREENBLUEModeArray;
    }

    public static GREENBLUEMode valueOf(String string) {
        long l = longValue ^ 0x7750359E7247L;
        return Enum.valueOf(GREENBLUEMode.class, string);
    }

    private static String calcString_779(byte[] byArray) {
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

    private static int calcInt_991(long l, long l2) {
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
            case 0 -> 35;
            case 1 -> 0;
            case 2 -> 57;
            case 3 -> 6;
            case 4 -> 13;
            case 5 -> 19;
            case 6 -> 23;
            case 7 -> 26;
            case 8 -> 33;
            case 9 -> 22;
            case 10 -> 54;
            case 11 -> 40;
            case 12 -> 20;
            case 13 -> 53;
            case 14 -> 36;
            case 15 -> 47;
            case 16 -> 30;
            case 17 -> 28;
            case 18 -> 41;
            case 19 -> 9;
            case 20 -> 49;
            case 21 -> 17;
            case 22 -> 16;
            case 23 -> 31;
            case 24 -> 8;
            case 25 -> 1;
            case 26 -> 2;
            case 27 -> 58;
            case 28 -> 27;
            case 29 -> 43;
            case 30 -> 32;
            case 31 -> 62;
            case 32 -> 42;
            case 33 -> 29;
            case 34 -> 59;
            case 35 -> 63;
            case 36 -> 15;
            case 37 -> 48;
            case 38 -> 5;
            case 39 -> 60;
            case 40 -> 37;
            case 41 -> 21;
            case 42 -> 45;
            case 43 -> 38;
            case 44 -> 11;
            case 45 -> 3;
            case 46 -> 12;
            case 47 -> 51;
            case 48 -> 44;
            case 49 -> 39;
            case 50 -> 25;
            case 51 -> 34;
            case 52 -> 7;
            case 53 -> 4;
            case 54 -> 55;
            case 55 -> 52;
            case 56 -> 61;
            case 57 -> 10;
            case 58 -> 18;
            case 59 -> 46;
            case 60 -> 50;
            case 61 -> 24;
            case 62 -> 14;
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
        GREENBLUEMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_812() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "UB&~ArIX$\"[fY[o3_n_^5~ZjJ\\o\u038e";
        objectArray[1] = " )\u0014\u000f \u001c\t\u0010\b\u0015\"@\u0013\u0004\u0018\u0016iQ\u0017\f\u001e\u00133\u001c\u0012\b\u000b\u0011i\u03ec@";
        objectArray[2] = "9bn_\u000f\u00162m\u007f\u0010d\u0014&n";
        objectArray[3] = "mPD+8Qf_UdUQfBA";
        objectArray[4] = "f_:h+LmP+'VT~W\"n";
        objectArray[5] = "}T-5\u0017$aN/i\r0qMdx\t8wH>5\u0004!{\b?o\f=a\b%y\u000f4qR955=s_/i(4aU+|\u0000";
        objectArray[6] = "\u0003\u001d\u0018\r\nV*$\u0004\u0017\b\n00\u0014\u0014C\u001b48\u0012\u0011\u0019V1<\u0007\u0013C\u03a6c";
        objectArray[7] = " j/u):<p-)3.,sf87&*v<u:?&6=2u8&v,4,a\u0018q&?48\fw&/>!;P)5?#*j\n:(*";
        objectArray[8] = "g\u0000N8p7l\u000f_w\u00119g\u0004[-";
        objectArray[9] = "9\u0001m,@]4\u001ed\\|mEx9%BPo\u00054:K";
        objectArray[10] = "\f>KN 2\u0001!B>\u000f\u000bd\u0007f>v6X7IC{)Q";
        objectArray[11] = "\u0001I\u0013!v~\u0000\u0016\u0003y\rgQI\u0017uJw8\u0017\rh7(RG[&\u007f\u0019\u0002Q\nxak\\][s\r \\TScj!\u0003D\u000b\u0018";
        objectArray[12] = "(|ys\u0015U%cp\u0003\u00ad($j eJ\u0017\u007ff{:s";
        objectArray[13] = "G\u0010,N\u0004\u0004J\u000f%>\u02c0yK\u0006uX[F\u0010\n.\u0007";
        objectArray[14] = "h\u001deO[%e\u0002l?w\u001c\u0005)\u0001\u000fD<(\u0002|\u0002[5";
        objectArray[15] = ";9A-qI<:M}\u0011X\u0000~O#q\u0018r Crzt:8S#}\u0006d4\u0002(\u0011";
        objectArray[16] = "`@y[B;>\u00181\u0000x~]E5P\u0018>/\u001b9\u0001\u0013Rg\u0003)P\u0014 9\u000fx[x";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "?P<IlQ2O59EvBd\u001e9:UkY>D7Jb";
    }

    private static Class calcClass_721(long l, long l2) {
        Class<?> clazz = null;
        int n = GREENBLUEMode.calcInt_991(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            GREENBLUEMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2163(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2164(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2165(long l, long l2) {
        int n = GREENBLUEMode.calcInt_991(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = GREENBLUEMode.calcClass_721(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GREENBLUEMode.calcClass_721(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GREENBLUEMode.calcField_2163(clazz3, string2, clazz2)) != null) {
                    GREENBLUEMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GREENBLUEMode.calcField_2164(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GREENBLUEMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GREENBLUEMode.calcClass_721(599715599007740L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2163(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2164(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2165(long l, long l2) {
        int n = GREENBLUEMode.calcInt_991(l, l2);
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
                clazz3 = GREENBLUEMode.calcClass_721(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GREENBLUEMode.calcClass_721(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GREENBLUEMode.calcMethod_2163(clazz, string, clazz2, n2, classArray2)) != null) {
                        GREENBLUEMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GREENBLUEMode.calcClass_721(599715599007740L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GREENBLUEMode.calcMethod_2164(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GREENBLUEMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GREENBLUEMode.calcClass_721(599715599007740L, 0L);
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

    private static MethodHandle calcMethodHandle_721(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'D' || c == '\u00f4' || c == '\u00ea' || c == 't') {
                field = GREENBLUEMode.calcField_2165(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'D' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ea' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = GREENBLUEMode.calcMethod_2165(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'I' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_996(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = GREENBLUEMode.calcMethodHandle_721(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1131(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GREENBLUEMode.class, "calcObject_996", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

