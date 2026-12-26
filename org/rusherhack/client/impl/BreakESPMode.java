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

public final class BreakESPMode
extends Enum<BreakESPMode> {
    public static final /* enum */ BreakESPMode OUT;
    public static final /* enum */ BreakESPMode IN;
    public static final /* enum */ BreakESPMode STATIC;
    private static final /* synthetic */ BreakESPMode[] CONST_3431;
    public static final /* enum */ BreakESPMode IN_OUT;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static BreakESPMode[] values() {
        long l = longValue ^ 0x723177A1F1F4L;
        return (BreakESPMode[])CONST_3431.clone();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                BreakESPMode.longValue = VectorUtil.calcUtil3_2(1820923291839205076L, 2709785209446440644L, MethodHandles.lookup().lookupClass()).calcLong_10(156766464290645L);
                var9 = BreakESPMode.longValue ^ 83238441776117L;
                BreakESPMode.listOfObject = new Object[18];
                BreakESPMode.listOfString = new String[18];
                BreakESPMode.doVoid_935();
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
                var5_5 = "\u00fc\u00f0\u00ef\u00a3?\u0007S\u0092\b\u000f\u00c8\u00dd\u0098\u00c0\u00bf4O";
                var7_6 = "\u00fc\u00f0\u00ef\u00a3?\u0007S\u0092\b\u000f\u00c8\u00dd\u0098\u00c0\u00bf4O".length();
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
                    var0_3[var6_4++] = BreakESPMode.calcString_939(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00ff\u00be\u00f1\u00d7\u0016Q[~\b!\u00a8\u00d5`o\bx\u00f7";
                    var7_6 = "\u00ff\u00be\u00f1\u00d7\u0016Q[~\b!\u00a8\u00d5`o\bx\u00f7".length();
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
                    var0_3[var6_4++] = BreakESPMode.calcString_939(var8_9).intern();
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
        BreakESPMode.STATIC = new BreakESPMode();
        BreakESPMode.IN = new BreakESPMode();
        BreakESPMode.OUT = new BreakESPMode();
        BreakESPMode.IN_OUT = new BreakESPMode();
        BreakESPMode.CONST_3431 = BreakESPMode.getBreakESPModeArray();
    }

    private static /* synthetic */ BreakESPMode[] getBreakESPModeArray() {
        long l = longValue ^ 0x4F1A64F15347L;
        BreakESPMode[] breakESPModeArray = new BreakESPMode[4];
        breakESPModeArray[3 & 4] = STATIC;
        breakESPModeArray[3 & 5] = IN;
        breakESPModeArray[2] = OUT;
        breakESPModeArray[3] = IN_OUT;
        return breakESPModeArray;
    }

    public static BreakESPMode valueOf(String string) {
        long l = longValue ^ 0x6B68D8B9BDE7L;
        return Enum.valueOf(BreakESPMode.class, string);
    }

    private BreakESPMode() {
        int n2 = n;
        BreakESPMode breakESPMode = this;
    }

    private static String calcString_939(byte[] byArray) {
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

    private static int calcInt_1157(long l, long l2) {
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
            case 0 -> 40;
            case 1 -> 48;
            case 2 -> 57;
            case 3 -> 9;
            case 4 -> 8;
            case 5 -> 36;
            case 6 -> 42;
            case 7 -> 17;
            case 8 -> 62;
            case 9 -> 23;
            case 10 -> 2;
            case 11 -> 12;
            case 12 -> 33;
            case 13 -> 30;
            case 14 -> 1;
            case 15 -> 59;
            case 16 -> 38;
            case 17 -> 55;
            case 18 -> 43;
            case 19 -> 60;
            case 20 -> 10;
            case 21 -> 6;
            case 22 -> 34;
            case 23 -> 37;
            case 24 -> 39;
            case 25 -> 29;
            case 26 -> 32;
            case 27 -> 4;
            case 28 -> 3;
            case 29 -> 51;
            case 30 -> 52;
            case 31 -> 47;
            case 32 -> 13;
            case 33 -> 41;
            case 34 -> 46;
            case 35 -> 58;
            case 36 -> 50;
            case 37 -> 24;
            case 38 -> 27;
            case 39 -> 28;
            case 40 -> 16;
            case 41 -> 25;
            case 42 -> 5;
            case 43 -> 45;
            case 44 -> 49;
            case 45 -> 21;
            case 46 -> 35;
            case 47 -> 0;
            case 48 -> 31;
            case 49 -> 14;
            case 50 -> 18;
            case 51 -> 54;
            case 52 -> 53;
            case 53 -> 19;
            case 54 -> 61;
            case 55 -> 11;
            case 56 -> 26;
            case 57 -> 20;
            case 58 -> 7;
            case 59 -> 63;
            case 60 -> 22;
            case 61 -> 44;
            case 62 -> 15;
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
        BreakESPMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_935() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = " hY\u0006|n<r[Zfz,q\u0010Kbr*tJ\u0006gv?v\u0010\u04ba";
        objectArray[1] = "L\u0006O`!ee?Sz#9\u007f+Cyh({#E|2e~'P~h\u04d9,";
        objectArray[2] = "\u0017FZzh\r\u000b\\X&r\u0019\u001b_\u00137u\n\u001d\u001a^;w\u0015\u0019ZYzY\u0017\u0015Y\\:~-\f]Q'";
        objectArray[3] = "n>\u001e75Ie1\u000fxHQv6\u00061";
        objectArray[4] = "O\u001e1+Z\u001cS\u00043w@\bC\u0007xfG\u001bEB#qA\u0005SB\u001bd\\\u0001u\u0018?i[";
        objectArray[5] = "G\u0012&,[ln+:6Y0t?*5\u0012!p7,0Hlu392\u0012\u04d0'";
        objectArray[6] = "X2VzsdS=G5\u0018fG>";
        objectArray[7] = ">0D/f\u00175?U`\u000b\u00175\"A";
        objectArray[8] = "#x\u007f\tw\u0015(wnF\u0016\u001b#|j\u001c";
        objectArray[9] = "K!zwYg\u001cv+Mz_r\u000f\u001f\u0011;wLpx/E \u001b!";
        objectArray[10] = "\u000f\u001f0K5\u000b\u0002I<\nE\u001bZK&\u0017\u0002\u000b3\u0013)\u0017&\u001eKL&K)e\tC+\u00028\u0014QM4BEY\u0003Dj\n+TUH+z";
        objectArray[11] = "P\u001e\u0011;X5\u0007I@\u0001}\u0016bwGh\u0002q\\\t\u0010?S";
        objectArray[12] = "T~\u0015\u0019}T\u0003)D#^l:yD\u001b%HD.\u0013J";
        objectArray[13] = "K(R:SU\u001c\u007f\u0003\u0000\u057b+\u001e:\u00040XO[y\u0004j1";
        objectArray[14] = "{2h\u0016R\u0004,e9,k&\\\u0007\u0011g0\u0014|cjNNC+2";
        objectArray[15] = "\r-\u001e104ZzO\u000b\u0246JX?H;;.\u001d|Ha";
        objectArray[16] = "pAJr:lz\u0013\u001fh\u0002{JC\u001f~z*;\u001b\u0011a:Wp\u0015\u0003v\u007f&(\u001b\u001c6\u0002";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "@7\u001cmNr\u0011c\u0004*!9{f\u000beYh\n>\u0005z\u0019\u0015A0\u0017m\\d\u0019>\b-!";
    }

    private static Class calcClass_837(long l, long l2) {
        Class<?> clazz = null;
        int n = BreakESPMode.calcInt_1157(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BreakESPMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2511(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2512(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2513(long l, long l2) {
        int n = BreakESPMode.calcInt_1157(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BreakESPMode.calcClass_837(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BreakESPMode.calcClass_837(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BreakESPMode.calcField_2511(clazz3, string2, clazz2)) != null) {
                    BreakESPMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BreakESPMode.calcField_2512(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BreakESPMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BreakESPMode.calcClass_837(566850155184289L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2511(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2512(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2513(long l, long l2) {
        int n = BreakESPMode.calcInt_1157(l, l2);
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
                clazz3 = BreakESPMode.calcClass_837(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BreakESPMode.calcClass_837(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BreakESPMode.calcMethod_2511(clazz, string, clazz2, n2, classArray2)) != null) {
                        BreakESPMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BreakESPMode.calcClass_837(566850155184289L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BreakESPMode.calcMethod_2512(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BreakESPMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BreakESPMode.calcClass_837(566850155184289L, 0L);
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

    private static MethodHandle calcMethodHandle_837(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'C' || c == '\u00e1' || c == '\u00f0' || c == 'v') {
                field = BreakESPMode.calcField_2513(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'C' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BreakESPMode.calcMethod_2513(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'D' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ef' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1168(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BreakESPMode.calcMethodHandle_837(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1330(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BreakESPMode.class, "calcObject_1168", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

