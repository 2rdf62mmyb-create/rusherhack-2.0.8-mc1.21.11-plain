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

public final class Mode36_2
extends Enum<Mode36_2> {
    private static final /* synthetic */ Mode36_2[] CONST_3775;
    public static final /* enum */ Mode36_2 COMBINED;
    public static final /* enum */ Mode36_2 DIFFERENTIATE;
    public static final /* enum */ Mode36_2 SEPARATED;
    public static final /* enum */ Mode36_2 OFF;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private Mode36_2() {
        int n2 = n;
        Mode36_2 mode36_2 = this;
    }

    private static /* synthetic */ Mode36_2[] getMode36_2Array() {
        long l = longValue ^ 0x39B5F74839DFL;
        Mode36_2[] mode36_2Array = new Mode36_2[4];
        mode36_2Array[5 >> 3] = OFF;
        mode36_2Array[5 >> 2] = SEPARATED;
        mode36_2Array[2] = COMBINED;
        mode36_2Array[3] = DIFFERENTIATE;
        return mode36_2Array;
    }

    public static Mode36_2[] values() {
        long l = longValue ^ 0x561F1F1CA626L;
        return (Mode36_2[])CONST_3775.clone();
    }

    public static Mode36_2 valueOf(String string) {
        long l = longValue ^ 0x7DD7A3C13F3L;
        return Enum.valueOf(Mode36_2.class, string);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                Mode36_2.longValue = VectorUtil.calcUtil3_2(1784300022552330045L, 4912590638770350140L, MethodHandles.lookup().lookupClass()).calcLong_10(143330990015530L);
                var9 = Mode36_2.longValue ^ 78936864767251L;
                Mode36_2.listOfObject = new Object[18];
                Mode36_2.listOfString = new String[18];
                Mode36_2.doVoid_1012();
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
                var5_5 = "\u0091v\u0085\u008co\u00d5\u0085\u0080\u0096\u00e6\u00f3\u00f0\u001d\u00be\u00c8;\u0010s\n\u0007\u00cd\u00e8\u008a\u0016\u00daHqFU\u00be\u0001\u0005\u00e9";
                var7_6 = "\u0091v\u0085\u008co\u00d5\u0085\u0080\u0096\u00e6\u00f3\u00f0\u001d\u00be\u00c8;\u0010s\n\u0007\u00cd\u00e8\u008a\u0016\u00daHqFU\u00be\u0001\u0005\u00e9".length();
                var4_7 = 16;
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
                    var0_3[var6_4++] = Mode36_2.calcString_1029(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u0016Y1\u00050\u00df\u00e6\u00a9\u00be1D=x\u00d1\u0001W\b\u0081\u00a2\u001c\u00b5\u0018\u00ab\u008d\u00f6";
                    var7_6 = "\u0016Y1\u00050\u00df\u00e6\u00a9\u00be1D=x\u00d1\u0001W\b\u0081\u00a2\u001c\u00b5\u0018\u00ab\u008d\u00f6".length();
                    var4_7 = 16;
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
                    var0_3[var6_4++] = Mode36_2.calcString_1029(var8_9).intern();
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
        Mode36_2.OFF = new Mode36_2();
        Mode36_2.SEPARATED = new Mode36_2();
        Mode36_2.COMBINED = new Mode36_2();
        Mode36_2.DIFFERENTIATE = new Mode36_2();
        Mode36_2.CONST_3775 = Mode36_2.getMode36_2Array();
    }

    private static String calcString_1029(byte[] byArray) {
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

    private static int calcInt_1262(long l, long l2) {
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
            case 0 -> 51;
            case 1 -> 27;
            case 2 -> 36;
            case 3 -> 21;
            case 4 -> 55;
            case 5 -> 49;
            case 6 -> 39;
            case 7 -> 22;
            case 8 -> 24;
            case 9 -> 4;
            case 10 -> 42;
            case 11 -> 58;
            case 12 -> 13;
            case 13 -> 61;
            case 14 -> 16;
            case 15 -> 62;
            case 16 -> 0;
            case 17 -> 46;
            case 18 -> 8;
            case 19 -> 15;
            case 20 -> 38;
            case 21 -> 29;
            case 22 -> 11;
            case 23 -> 47;
            case 24 -> 53;
            case 25 -> 3;
            case 26 -> 10;
            case 27 -> 5;
            case 28 -> 59;
            case 29 -> 31;
            case 30 -> 28;
            case 31 -> 1;
            case 32 -> 23;
            case 33 -> 34;
            case 34 -> 14;
            case 35 -> 56;
            case 36 -> 48;
            case 37 -> 7;
            case 38 -> 35;
            case 39 -> 33;
            case 40 -> 41;
            case 41 -> 52;
            case 42 -> 17;
            case 43 -> 18;
            case 44 -> 32;
            case 45 -> 30;
            case 46 -> 20;
            case 47 -> 37;
            case 48 -> 44;
            case 49 -> 54;
            case 50 -> 63;
            case 51 -> 9;
            case 52 -> 40;
            case 53 -> 6;
            case 54 -> 25;
            case 55 -> 57;
            case 56 -> 50;
            case 57 -> 26;
            case 58 -> 45;
            case 59 -> 60;
            case 60 -> 19;
            case 61 -> 12;
            case 62 -> 43;
            default -> 2;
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
        Mode36_2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1012() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0001*XM\u0015a\u001d0Z\u0011\u000fu\r3\u0011\u0000\u000b}\u000b6KM\u000ey\u001e4\u0011\u0560";
        objectArray[1] = "\u0007\nZ\u0010Pi.3F\nR54'V\t\u0019$0/P\fCi5+E\u000e\u0019\u0544g";
        objectArray[2] = "xV!dmLsY0+\u0006NgZ";
        objectArray[3] = "%q\u001fe'{.~\u000e*J{.c\u001a";
        objectArray[4] = "3s\u0019wYH8|\b8$P+{\u0001q";
        objectArray[5] = "\u000b\u000f\u0017\u001fFW\u0017\u0015\u0015C\\C\u0007\u0016^R[P\u0001S\u0005E]N\u0017S P]P";
        objectArray[6] = "Br+bj\u0010kK7xhLq_'{#]uW!~y\u0010pS4|#\u053d\"";
        objectArray[7] = "_&h:Q\tC<jfK\u001dS?!wO\u0015U:{:B\fYzz}\r9\\1bqM\br5|q";
        objectArray[8] = "\u0006nx4^\"\rai{?,\u0006jm!";
        objectArray[9] = "PTL\tb^\f\u0017NB\u000b\rk\u001c\u000eV7NPG\fX7!QY\u001f\u0004d\u001a\n[\u0011\u0004\u000b";
        objectArray[10] = "m+\u0014xD@u8\u001b\u0004\u0173.8kWj_@mf^o";
        objectArray[11] = "3kN\u007f|i+xA\u0003FI\u0014\u001aUrs{'tMa|";
        objectArray[12] = "\u0005pF/M#\u001dcIS|\f\"Oy\t}\u000b0@}\u000f}M\u0005pF/M#\u001dcI";
        objectArray[13] = "w\u00146\u000fo+?VtK\u001e<'\u000b0YY,NU7\u000bus.\u0016wO/Bt\u0010#\bqy/\u0012-\b\u001e{5\u0014vEw3wV24";
        objectArray[14] = "iI;*<\u0018qZ4V\u001a;Xq\u0013\u001f\u001d;L8 '3\n}V84<";
        objectArray[15] = "k+JS\u007f\u0017s8E/\u0181y>k\tAd\u0017kf\u0000D\u0002";
        objectArray[16] = "QOF`a6I\\I\u001cW\u001f}tuZQ\u00148WEn`%VOVa";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "\u000e9`3b^S$57SI3o%>o\n\b4'0oe\t*4l<^R(:lS";
    }

    private static Class calcClass_907(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode36_2.calcInt_1262(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode36_2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2721(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2722(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2723(long l, long l2) {
        int n = Mode36_2.calcInt_1262(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode36_2.calcClass_907(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode36_2.calcClass_907(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode36_2.calcField_2721(clazz3, string2, clazz2)) != null) {
                    Mode36_2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode36_2.calcField_2722(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode36_2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode36_2.calcClass_907(621553866020491L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2721(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2722(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2723(long l, long l2) {
        int n = Mode36_2.calcInt_1262(l, l2);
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
                clazz3 = Mode36_2.calcClass_907(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode36_2.calcClass_907(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode36_2.calcMethod_2721(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode36_2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode36_2.calcClass_907(621553866020491L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode36_2.calcMethod_2722(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode36_2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode36_2.calcClass_907(621553866020491L, 0L);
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

    private static MethodHandle calcMethodHandle_907(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'j' || c == '\u00a4' || c == '\u00cd' || c == 'H') {
                field = Mode36_2.calcField_2723(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'j' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode36_2.calcMethod_2723(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'c' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'r' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1270(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode36_2.calcMethodHandle_907(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1450(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode36_2.class, "calcObject_1270", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

