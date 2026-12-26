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

public final class JesusMode
extends Enum<JesusMode> {
    public static final /* enum */ JesusMode SOLID;
    public static final /* enum */ JesusMode BOUNCY;
    public static final /* enum */ JesusMode DOLPHIN;
    private static final /* synthetic */ JesusMode[] CONST_1995;
    public static final /* enum */ JesusMode STRICT;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static JesusMode valueOf(String string) {
        long l = longValue ^ 0x1615BC0D4D8DL;
        return Enum.valueOf(JesusMode.class, string);
    }

    private JesusMode() {
        int n2 = n;
        JesusMode jesusMode = this;
    }

    public static JesusMode[] values() {
        long l = longValue ^ 0x32AD583BA22DL;
        return (JesusMode[])CONST_1995.clone();
    }

    private static /* synthetic */ JesusMode[] getJesusModeArray() {
        long l = longValue ^ 0x5A52F0355423L;
        JesusMode[] jesusModeArray = new JesusMode[4];
        jesusModeArray[5 >> 3] = SOLID;
        jesusModeArray[4 ^ 5] = STRICT;
        jesusModeArray[2] = DOLPHIN;
        jesusModeArray[3] = BOUNCY;
        return jesusModeArray;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                JesusMode.longValue = VectorUtil.calcUtil3_2(-7104645864243102562L, -8031401461137297404L, MethodHandles.lookup().lookupClass()).calcLong_10(113993050062012L);
                var9 = JesusMode.longValue ^ 15704549367285L;
                JesusMode.listOfObject = new Object[18];
                JesusMode.listOfString = new String[18];
                JesusMode.doVoid_556();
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
                var5_5 = "\u009a\u0096{Y\u00dc\u009b\u001aj\b\u0096e\u00c2(\u00ed\u0085Op";
                var7_6 = "\u009a\u0096{Y\u00dc\u009b\u001aj\b\u0096e\u00c2(\u00ed\u0085Op".length();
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
                    var0_3[var6_4++] = JesusMode.calcString_441(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00d8s\u00c8Kb\u00c3\u00c1/\bp\u00a8\u00ab\u00fd3\u00ba\u009bT";
                    var7_6 = "\u00d8s\u00c8Kb\u00c3\u00c1/\bp\u00a8\u00ab\u00fd3\u00ba\u009bT".length();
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
                    var0_3[var6_4++] = JesusMode.calcString_441(var8_9).intern();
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
        JesusMode.SOLID = new JesusMode();
        JesusMode.STRICT = new JesusMode();
        JesusMode.DOLPHIN = new JesusMode();
        JesusMode.BOUNCY = new JesusMode();
        JesusMode.CONST_1995 = JesusMode.getJesusModeArray();
    }

    private static String calcString_441(byte[] byArray) {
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

    private static int calcInt_651(long l, long l2) {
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
            case 0 -> 43;
            case 1 -> 17;
            case 2 -> 41;
            case 3 -> 49;
            case 4 -> 39;
            case 5 -> 38;
            case 6 -> 44;
            case 7 -> 31;
            case 8 -> 48;
            case 9 -> 34;
            case 10 -> 55;
            case 11 -> 6;
            case 12 -> 27;
            case 13 -> 28;
            case 14 -> 42;
            case 15 -> 11;
            case 16 -> 15;
            case 17 -> 5;
            case 18 -> 20;
            case 19 -> 3;
            case 20 -> 0;
            case 21 -> 16;
            case 22 -> 23;
            case 23 -> 1;
            case 24 -> 62;
            case 25 -> 57;
            case 26 -> 14;
            case 27 -> 63;
            case 28 -> 58;
            case 29 -> 7;
            case 30 -> 24;
            case 31 -> 45;
            case 32 -> 32;
            case 33 -> 50;
            case 34 -> 21;
            case 35 -> 2;
            case 36 -> 46;
            case 37 -> 4;
            case 38 -> 37;
            case 39 -> 12;
            case 40 -> 26;
            case 41 -> 22;
            case 42 -> 25;
            case 43 -> 35;
            case 44 -> 10;
            case 45 -> 59;
            case 46 -> 33;
            case 47 -> 60;
            case 48 -> 52;
            case 49 -> 36;
            case 50 -> 9;
            case 51 -> 56;
            case 52 -> 53;
            case 53 -> 30;
            case 54 -> 51;
            case 55 -> 47;
            case 56 -> 54;
            case 57 -> 40;
            case 58 -> 8;
            case 59 -> 19;
            case 60 -> 18;
            case 61 -> 29;
            case 62 -> 61;
            default -> 13;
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
        JesusMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_556() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "@8I\u000e1*\\\"KR+>L!\u0000C/6J$Z\u000e*2_&\u0000\u019f";
        objectArray[1] = "\bXt\u001d_d!ah\u0007]8;ux\u0004\u0016)?}~\u0001Ld:yk\u0003\u0016\u01f5h";
        objectArray[2] = "v1\bLj]}>\u0019\u0003\u0001_i=";
        objectArray[3] = ");C\u0012\bm\"4R]em\")F";
        objectArray[4] = "\u000b\u0004\u0000\u0015-K\u0000\u000b\u0011ZPS\u0013\f\u0018\u0013";
        objectArray[5] = "Bj.V#K^p,\n9_Nsg\u001b=WHv=V0ND6;\u001d?ZHjg*4PI};;>PY}1\f";
        objectArray[6] = "\u0018cew\u001c\u00171Zym\u001eK+NinUZ/Fok\u000f\u0017*BziU\u0186x";
        objectArray[7] = ":\\\rGzm&F\u000f\u001b`y6ED\ngj0\u0000\t\u0006eu4@\u000eGm`6K\u001a\u001daw;]D*gu8O\u0004\rM`6K\u001a\u001daw;";
        objectArray[8] = "\u0001\u0016':!c\n\u00196u@m\u0001\u00122/";
        objectArray[9] = "n$%<\u000bti'?_\u038f\u00105/ <\u0014r6x'-f";
        objectArray[10] = "\u001f7\"XWrI ?O/:$s-PB'Jyi\u0010\u0013\u0016\u001e4)D\u001ex\u0014pi\u0015/";
        objectArray[11] = "2v#2W_5u9Q\u04f9;i}&2HYj*!#";
        objectArray[12] = "r\rL\u001fKj%\u0015\t_7}\"\u0014\r\bpmKJ\u0012\u000e[< \u000f\u0019\u001b[\u0003q\r\t\b\u0006m{IIY7:6L\n\u0019^m.\tJe";
        objectArray[13] = "jh\u0002W2%mk\u00184\u0004\u0006I\u0012-48zn0\fP?yt";
        objectArray[14] = "#\n!|?\u007f$\t;\u001f\tG\u001ep\tCR|\u007fR!r6{|H";
        objectArray[15] = "Q\\n\b 5\u0013T9\u0000\u001ful\n+\u0003rh\u0002\u0000oC#YVM/\u0017.7\\\toF\u001f";
        objectArray[16] = "\r&1%\u0017~\n%+F0]7[\u0019\u0017z}Q~1+\u001ezRd";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "F\u0003VhaEA\u0000L\u000b@fe`uJJ!F\u0003VhaEA\u0000L";
    }

    private static Class calcClass_491(long l, long l2) {
        Class<?> clazz = null;
        int n = JesusMode.calcInt_651(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            JesusMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1473(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1474(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1475(long l, long l2) {
        int n = JesusMode.calcInt_651(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = JesusMode.calcClass_491(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = JesusMode.calcClass_491(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = JesusMode.calcField_1473(clazz3, string2, clazz2)) != null) {
                    JesusMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = JesusMode.calcField_1474(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        JesusMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = JesusMode.calcClass_491(594086018848558L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1473(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1474(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1475(long l, long l2) {
        int n = JesusMode.calcInt_651(l, l2);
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
                clazz3 = JesusMode.calcClass_491(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = JesusMode.calcClass_491(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = JesusMode.calcMethod_1473(clazz, string, clazz2, n2, classArray2)) != null) {
                        JesusMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = JesusMode.calcClass_491(594086018848558L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = JesusMode.calcMethod_1474(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        JesusMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = JesusMode.calcClass_491(594086018848558L, 0L);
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

    private static MethodHandle calcMethodHandle_491(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'D' || c == 'B' || c == 'Q' || c == '\u00e9') {
                field = JesusMode.calcField_1475(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'D' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'B' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'Q' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = JesusMode.calcMethod_1475(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_646(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = JesusMode.calcMethodHandle_491(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_725(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JesusMode.class, "calcObject_646", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

