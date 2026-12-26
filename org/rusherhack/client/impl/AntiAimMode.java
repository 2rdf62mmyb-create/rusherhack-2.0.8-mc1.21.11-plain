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

public final class AntiAimMode
extends Enum<AntiAimMode> {
    public static final /* enum */ AntiAimMode DOWN;
    public static final /* enum */ AntiAimMode STUTTER;
    public static final /* enum */ AntiAimMode UP;
    public static final /* enum */ AntiAimMode REVERSE;
    private static final /* synthetic */ AntiAimMode[] CONST_2302;
    public static final /* enum */ AntiAimMode CUSTOM;
    public static final /* enum */ AntiAimMode OFF;
    private static final long longValue;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    AntiAimMode.longValue = VectorUtil.calcUtil3_2(-5874020833710344195L, -9004870161326034832L, MethodHandles.lookup().lookupClass()).calcLong_10(214064662773668L);
                    var14 = AntiAimMode.longValue ^ 90646780642003L;
                    AntiAimMode.listOfObject = new Object[20];
                    AntiAimMode.listOfString = new String[20];
                    AntiAimMode.doVoid_635();
                    var6_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var14 >>> 56);
                    for (var7_2 = 1; var7_2 < 8; ++var7_2) {
                        v2 = v2;
                        v2[var7_2] = (byte)(var14 << var7_2 * 8 >>> 56);
                    }
                    var6_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var5_3 = new String[6];
                    var11_4 = 0;
                    var10_5 = "\u009f\u00a4-\"Dp\u00b6\u00c3\b\u0097;\u0088\u0010\u00f5\u00ad\u0000a\b\u00b2\u00ec\u00d8\u00ec\u00b5\u00d1\u00c1\u00a8\bR\u0090\u0005\u0088\u0095|\u00bd\u00c2";
                    var12_6 = "\u009f\u00a4-\"Dp\u00b6\u00c3\b\u0097;\u0088\u0010\u00f5\u00ad\u0000a\b\u00b2\u00ec\u00d8\u00ec\u00b5\u00d1\u00c1\u00a8\bR\u0090\u0005\u0088\u0095|\u00bd\u00c2".length();
                    var9_7 = 8;
                    var8_8 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v3 = ++var8_8;
                        v4 = var10_5.substring(v3, v3 + var9_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl27:
                    // 1 sources

                    while (true) {
                        var5_3[var11_4++] = AntiAimMode.calcString_542(var13_9).intern();
                        if ((var8_8 += var9_7) < var12_6) {
                            var9_7 = var10_5.charAt(var8_8);
                            ** continue;
                        }
                        var10_5 = "Jx\u00ab\u00a2\u001c\u00d1s\u00bc\b\u0088\u00ab\u00ea\u00a9\u0017A\u00c8\u00b0";
                        var12_6 = "Jx\u00ab\u00a2\u001c\u00d1s\u00bc\b\u0088\u00ab\u00ea\u00a9\u0017A\u00c8\u00b0".length();
                        var9_7 = 8;
                        var8_8 = -1;
lbl36:
                        // 2 sources

                        while (true) {
                            v6 = ++var8_8;
                            v4 = var10_5.substring(v6, v6 + var9_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl41:
                    // 1 sources

                    while (true) {
                        var5_3[var11_4++] = AntiAimMode.calcString_542(var13_9).intern();
                        if ((var8_8 += var9_7) < var12_6) {
                            var9_7 = var10_5.charAt(var8_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_9 = var6_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var14 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var14 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl65:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = -6480830797239959788L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        AntiAimMode.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        AntiAimMode.CUSTOM = new AntiAimMode();
        AntiAimMode.REVERSE = new AntiAimMode();
        AntiAimMode.DOWN = new AntiAimMode();
        AntiAimMode.UP = new AntiAimMode();
        AntiAimMode.STUTTER = new AntiAimMode();
        AntiAimMode.OFF = new AntiAimMode();
        AntiAimMode.CONST_2302 = AntiAimMode.getAntiAimModeArray();
    }

    private AntiAimMode() {
        int n2 = n;
        AntiAimMode antiAimMode = this;
    }

    public static AntiAimMode[] values() {
        long l = longValue ^ 0x3ADE74AFE594L;
        return (AntiAimMode[])CONST_2302.clone();
    }

    public static AntiAimMode valueOf(String string) {
        long l = longValue ^ 0x2FC5FFA8C2B9L;
        return Enum.valueOf(AntiAimMode.class, string);
    }

    private static /* synthetic */ AntiAimMode[] getAntiAimModeArray() {
        long l = longValue ^ 0x7EC7329B09FDL;
        AntiAimMode[] antiAimModeArray = new AntiAimMode[(int)longValue_1];
        antiAimModeArray[3 >> 2] = CUSTOM;
        antiAimModeArray[2 ^ 3] = REVERSE;
        antiAimModeArray[2] = DOWN;
        antiAimModeArray[3] = UP;
        antiAimModeArray[4] = STUTTER;
        antiAimModeArray[5] = OFF;
        return antiAimModeArray;
    }

    private static String calcString_542(byte[] byArray) {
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

    private static int calcInt_752(long l, long l2) {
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
            case 0 -> 8;
            case 1 -> 43;
            case 2 -> 38;
            case 3 -> 36;
            case 4 -> 46;
            case 5 -> 22;
            case 6 -> 44;
            case 7 -> 19;
            case 8 -> 42;
            case 9 -> 16;
            case 10 -> 32;
            case 11 -> 56;
            case 12 -> 39;
            case 13 -> 47;
            case 14 -> 29;
            case 15 -> 33;
            case 16 -> 10;
            case 17 -> 51;
            case 18 -> 7;
            case 19 -> 18;
            case 20 -> 60;
            case 21 -> 6;
            case 22 -> 23;
            case 23 -> 31;
            case 24 -> 57;
            case 25 -> 59;
            case 26 -> 34;
            case 27 -> 63;
            case 28 -> 58;
            case 29 -> 0;
            case 30 -> 11;
            case 31 -> 5;
            case 32 -> 61;
            case 33 -> 55;
            case 34 -> 2;
            case 35 -> 12;
            case 36 -> 40;
            case 37 -> 17;
            case 38 -> 24;
            case 39 -> 9;
            case 40 -> 25;
            case 41 -> 45;
            case 42 -> 41;
            case 43 -> 30;
            case 44 -> 53;
            case 45 -> 26;
            case 46 -> 28;
            case 47 -> 50;
            case 48 -> 35;
            case 49 -> 14;
            case 50 -> 48;
            case 51 -> 21;
            case 52 -> 20;
            case 53 -> 15;
            case 54 -> 62;
            case 55 -> 27;
            case 56 -> 1;
            case 57 -> 13;
            case 58 -> 37;
            case 59 -> 54;
            case 60 -> 49;
            case 61 -> 4;
            case 62 -> 3;
            default -> 52;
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
        AntiAimMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_635() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\r@7qL`\u0011Z5-Vt\u0001Y~<R|\u0007\\$qWx\u0012^~\u0269";
        objectArray[1] = "mkDl\u000fdDRXv\r8^FHuF)ZNNp\u001cd_J[rF\u027c\r";
        objectArray[2] = "#\u000euO]\u0015?\u0014w\u0013G\u0001/\u0017<\u0002@\u0012)Rs\u000fF\r-\b{\u000eAN\r\u0012{\fN\u0014%\u0013|";
        objectArray[3] = "\\8jNu\u0012W7{\u0001\b\nD0rH";
        objectArray[4] = "b&y\u0005p~~<{Yjjn?0Hmyhzk_kg~zJBon\u007f";
        objectArray[5] = "\r\u000f\\l\t\u0017\u0006\u0000M#b\u0015\u0012\u0003";
        objectArray[6] = "|?Je[Dw0[*6Dw-O";
        objectArray[7] = "q\u0004Ht\u00121X=Tn\u0010mB)Dm[|F!Bh\u00011C%Wj[\u0229\u0011";
        objectArray[8] = "\u007f'r<\u0001vt(cs`x\u007f#g)";
        objectArray[9] = "]hG\u000f(\u0005UhJ0\u03a6tY \u0010Z3K\rs\u001dKZ";
        objectArray[10] = "`~L<9^h~A\u0003\u0010s\u0004[-N\u0011/`~L<9^h~A";
        objectArray[11] = "sPj\b^W{Pg7g{\u0011u\u0010r,\u001f3\u0014hE]\u00173\u0019";
        objectArray[12] = "\u0003\u0005&^!3H\u00068EAz:X)]8'A[.\u0000zV\u0000\u0002.C0-\u0003\u0005s\u0001A";
        objectArray[13] = "\u0005$[\u0015\f?U%K\f6=W%X\u0011q->}\u0014FF)E0K\u0019GC\u0004!B\u0005G8\u0007&\u001fG6x[?LFJ(Z/U|";
        objectArray[14] = "P\b7\u000e~cX\b:1\u0484\u0012T@`[e-\u0000\u0013mJ";
        objectArray[15] = "S;J\"\u0014)[;G\u001d*\u001f5\u0004w$\u001feU0\u0006,\u001fh";
        objectArray[16] = "<\u001cJ9mh4\u001cG\u0006BA\u0005\\\u000e; ktT\u000e6";
        objectArray[17] = "?jL\u0011#\b7jA.\u00167H\u0013HWlFtb@Wa";
        objectArray[18] = "\"xnZln*xceDREL\t>S\u001f\"xnZln*xc";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "5P\f,[cw\u001f\fq2>\u000e[\u0016)KcuX\u0011t\t\u00124\u0001\u00117Ci7\u0006Lu2";
    }

    private static Class calcClass_561(long l, long l2) {
        Class<?> clazz = null;
        int n = AntiAimMode.calcInt_752(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AntiAimMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1683(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1684(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1685(long l, long l2) {
        int n = AntiAimMode.calcInt_752(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = AntiAimMode.calcClass_561(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AntiAimMode.calcClass_561(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AntiAimMode.calcField_1683(clazz3, string2, clazz2)) != null) {
                    AntiAimMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AntiAimMode.calcField_1684(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AntiAimMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AntiAimMode.calcClass_561(617817445575489L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1683(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1684(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1685(long l, long l2) {
        int n = AntiAimMode.calcInt_752(l, l2);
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
                clazz3 = AntiAimMode.calcClass_561(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AntiAimMode.calcClass_561(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AntiAimMode.calcMethod_1683(clazz, string, clazz2, n2, classArray2)) != null) {
                        AntiAimMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AntiAimMode.calcClass_561(617817445575489L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AntiAimMode.calcMethod_1684(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AntiAimMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AntiAimMode.calcClass_561(617817445575489L, 0L);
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

    private static MethodHandle calcMethodHandle_561(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d1' || c == 'M' || c == 'V' || c == 'p') {
                field = AntiAimMode.calcField_1685(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'M' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'V' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AntiAimMode.calcMethod_1685(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'J' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_750(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AntiAimMode.calcMethodHandle_561(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_843(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AntiAimMode.class, "calcObject_750", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

