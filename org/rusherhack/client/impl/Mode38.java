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

public final class Mode38
extends Enum<Mode38> {
    private static final /* synthetic */ Mode38[] CONST_4100;
    public static final /* enum */ Mode38 BRACKETS;
    private final String string;
    private final String string_1;
    public static final /* enum */ Mode38 ARROW;
    public static final /* enum */ Mode38 PARENTHESES;
    public static final /* enum */ Mode38 CURLY_BRACKETS;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private static /* synthetic */ Mode38[] getMode38Array() {
        long l = longValue ^ 0x5278F65E428CL;
        Mode38[] mode38Array = new Mode38[4];
        mode38Array[3 & 4] = BRACKETS;
        mode38Array[3 >> 1] = PARENTHESES;
        mode38Array[2] = CURLY_BRACKETS;
        mode38Array[3] = ARROW;
        return mode38Array;
    }

    private Mode38(String string2, String object) {
        Mode38 mode38 = object2;
        Object object2 = object;
        Object object3 = object = mode38;
        ((Mode38)((Object)object3)).string_1 = string2;
        ((Mode38)((Object)object3)).string = object2;
    }

    public static Mode38[] values() {
        long l = longValue ^ 0x2769A2CE1E97L;
        return (Mode38[])CONST_4100.clone();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                Mode38.longValue = VectorUtil.calcUtil3_2(222776847004696734L, 4552165013893439475L, MethodHandles.lookup().lookupClass()).calcLong_10(18940662173588L);
                var9 = Mode38.longValue ^ 30629539952430L;
                Mode38.listOfObject = new Object[20];
                Mode38.listOfString = new String[20];
                Mode38.doVoid_1086();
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
                var5_5 = "!\u00b6<\u0081;\u0010\u00a1\u00ee\u00dfP&*T\u00cd\u00b8\u00a2\u0010q~\u0011=\t\u00e7\u00c6\u00a8\u0017S\u00e0\u00bb\u00da\u000bG\u008f";
                var7_6 = "!\u00b6<\u0081;\u0010\u00a1\u00ee\u00dfP&*T\u00cd\u00b8\u00a2\u0010q~\u0011=\t\u00e7\u00c6\u00a8\u0017S\u00e0\u00bb\u00da\u000bG\u008f".length();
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
                    var0_3[var6_4++] = Mode38.calcString_1126(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00b0\u0003v\u00cfE}\u00ffH\u00b4s}\u00e6\u0089\u00ed\u00bfo\b\u0099K\u0011\u00d7\u00e5hY9";
                    var7_6 = "\u00b0\u0003v\u00cfE}\u00ffH\u00b4s}\u00e6\u0089\u00ed\u00bfo\b\u0099K\u0011\u00d7\u00e5hY9".length();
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
                    var0_3[var6_4++] = Mode38.calcString_1126(var8_9).intern();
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
        Mode38.BRACKETS = new Mode38("[", "]");
        Mode38.PARENTHESES = new Mode38("(", ")");
        Mode38.CURLY_BRACKETS = new Mode38("{", "}");
        Mode38.ARROW = new Mode38("<", ">");
        Mode38.CONST_4100 = Mode38.getMode38Array();
    }

    public String getString() {
        long l = longValue ^ 0x5A8D50E68F0BL;
        return this.string_1;
    }

    public static Mode38 valueOf(String string) {
        long l = longValue ^ 0x3CC50C7F1F96L;
        return Enum.valueOf(Mode38.class, string);
    }

    public String getString_2() {
        long l = longValue ^ 0x3B1CD97C70AL;
        return this.string;
    }

    private static String calcString_1126(byte[] byArray) {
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

    private static int calcInt_1359(long l, long l2) {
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
            case 0 -> 5;
            case 1 -> 57;
            case 2 -> 50;
            case 3 -> 24;
            case 4 -> 2;
            case 5 -> 45;
            case 6 -> 20;
            case 7 -> 0;
            case 8 -> 34;
            case 9 -> 42;
            case 10 -> 47;
            case 11 -> 13;
            case 12 -> 39;
            case 13 -> 54;
            case 14 -> 51;
            case 15 -> 3;
            case 16 -> 8;
            case 17 -> 37;
            case 18 -> 43;
            case 19 -> 22;
            case 20 -> 28;
            case 21 -> 29;
            case 22 -> 30;
            case 23 -> 58;
            case 24 -> 6;
            case 25 -> 38;
            case 26 -> 4;
            case 27 -> 44;
            case 28 -> 63;
            case 29 -> 49;
            case 30 -> 48;
            case 31 -> 32;
            case 32 -> 56;
            case 33 -> 15;
            case 34 -> 61;
            case 35 -> 7;
            case 36 -> 18;
            case 37 -> 25;
            case 38 -> 55;
            case 39 -> 36;
            case 40 -> 11;
            case 41 -> 53;
            case 42 -> 19;
            case 43 -> 16;
            case 44 -> 10;
            case 45 -> 40;
            case 46 -> 26;
            case 47 -> 14;
            case 48 -> 27;
            case 49 -> 41;
            case 50 -> 17;
            case 51 -> 46;
            case 52 -> 21;
            case 53 -> 60;
            case 54 -> 35;
            case 55 -> 33;
            case 56 -> 62;
            case 57 -> 31;
            case 58 -> 9;
            case 59 -> 59;
            case 60 -> 1;
            case 61 -> 52;
            case 62 -> 23;
            default -> 12;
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
        Mode38.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1086() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "D\u0007d6 )O\buyK+[\u000b";
        objectArray[1] = "H3rbscC<c-\u001ecC!w";
        objectArray[2] = "\u0017]8\u0015j%\u001cR)Z\u0017=\u000fU \u0013";
        objectArray[3] = "^9yr\u0006[B#{.\u001cOR 0?\u0018GT%jr\u001dCA'0\u0527";
        objectArray[4] = "@tK\u0019Nv\\nIETbLm\u0002TPjJhX\u0019Un_j\u0002\u039e";
        objectArray[5] = "\u0004E:NGm-|&TE17h6W\u000e 3`0RTm6d%P\u000e\u0538d";
        objectArray[6] = "7\u0011.W\u001b'+\u000b,\u000b\u00013;\bg\u001a\u0005;=\r=W\b\"1M<\r\u0000>+M&\u001b\u00037;\u0017:W:1*\f%\u0015\u000b3*";
        objectArray[7] = "]jV\u00107\u001atSJ\n5FnGZ\t~WjO\\\f$\u001aoKI\u000e~\u054f=";
        objectArray[8] = "\u0014?\u0013\u000bT%\u001f0\u0002D5+\u0014;\u0006\u001e";
        objectArray[9] = "C\t\u000b\\R^EF\u0018\t<\u03f0y\u0001\u0018XUZ\u001f[B]V";
        objectArray[10] = "U/\r\r4tS`\u001eXZ\u0014&D0%\u0006\f\"E08Zv^n\u0013\rbp\u0011}F";
        objectArray[11] = "h\u000e\fgbc2S\u001c\u001b't1\u0011\u0001\\7\u001d(\u0006]\"#`d\u0006]\u001b`~?\u0005P}:$:\u0006l&;})W\u0012|fmU";
        objectArray[12] = "\u001cf3*.t\u001a) \u007f@\u0006|\u001e\b\u0007\r\u0010}Wyu0\"Ho\u007f:#w";
        objectArray[13] = ".@\fY\u0007*(\u000f\u001f\fiYI+8f>XN87t$NOqF\u0006\u0019|zI@I\n)";
        objectArray[14] = "V8=+H?Pw.~&N6S\n\u001a&=]y#+\u001e;\u0012jv";
        objectArray[15] = "r1@}W$*sAz4\u0017I6\\)]v/l\u0006,^JplU*\b,*6P)4";
        objectArray[16] = "O\u0010DIUpI_W\u001c;\u0010u\u001cZC\u0006q\rG]CXH";
        objectArray[17] = "\u001fXz`S\u0012\u0019\u0017i5=\u016f%PidT\u0016C\n3aW";
        objectArray[18] = ",v4Iylkr;\u000e\u0010=\u00102>Xy-vhd]z\u0011)h7[,ws22X\u0010";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "&\u0005S\r\nM J@Xd\u0254\u001c\tM\u0007YLdRJ\u0007\u0007";
    }

    private static Class calcClass_973(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode38.calcInt_1359(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode38.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2919(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2920(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2921(long l, long l2) {
        int n = Mode38.calcInt_1359(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode38.calcClass_973(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode38.calcClass_973(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode38.calcField_2919(clazz3, string2, clazz2)) != null) {
                    Mode38.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode38.calcField_2920(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode38.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode38.calcClass_973(611735385785302L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2919(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2920(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2921(long l, long l2) {
        int n = Mode38.calcInt_1359(l, l2);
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
                clazz3 = Mode38.calcClass_973(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode38.calcClass_973(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode38.calcMethod_2919(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode38.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode38.calcClass_973(611735385785302L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode38.calcMethod_2920(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode38.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode38.calcClass_973(611735385785302L, 0L);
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

    private static MethodHandle calcMethodHandle_973(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c0' || c == 'M' || c == 'c' || c == '\u00dc') {
                field = Mode38.calcField_2921(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c0' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'M' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'c' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode38.calcMethod_2921(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'g' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1370(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode38.calcMethodHandle_973(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1566(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode38.class, "calcObject_1370", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

