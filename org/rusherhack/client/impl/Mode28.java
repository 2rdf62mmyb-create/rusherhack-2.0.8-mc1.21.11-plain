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

public final class Mode28
extends Enum<Mode28> {
    public static final /* enum */ Mode28 FILL;
    private static final /* synthetic */ Mode28[] CONST_2263;
    public static final /* enum */ Mode28 STEAL;
    public static final /* enum */ Mode28 OFF;
    public static final /* enum */ Mode28 DROP;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static Mode28[] values() {
        long l = longValue ^ 0x4FEF325E612EL;
        return (Mode28[])CONST_2263.clone();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                Mode28.longValue = VectorUtil.calcUtil3_2(-7353657520573740947L, -4458415923676609917L, MethodHandles.lookup().lookupClass()).calcLong_10(61837352619424L);
                var9 = Mode28.longValue ^ 43797988429641L;
                Mode28.listOfObject = new Object[18];
                Mode28.listOfString = new String[18];
                Mode28.doVoid_626();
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
                var5_5 = "\u0080\u009b\u00e2\u008aW\u009a\u00ba\u00c4\bH\u00a4 \u00bc\u0096\u00f7\u000b5";
                var7_6 = "\u0080\u009b\u00e2\u008aW\u009a\u00ba\u00c4\bH\u00a4 \u00bc\u0096\u00f7\u000b5".length();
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
                    var0_3[var6_4++] = Mode28.calcString_533(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u0085\u00ef\u008d6\u0003\u0015\u0007\u00b1\b\u00cc\u008e6c\u00c6\u008b1<";
                    var7_6 = "\u0085\u00ef\u008d6\u0003\u0015\u0007\u00b1\b\u00cc\u008e6c\u00c6\u008b1<".length();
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
                    var0_3[var6_4++] = Mode28.calcString_533(var8_9).intern();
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
        Mode28.STEAL = new Mode28();
        Mode28.FILL = new Mode28();
        Mode28.DROP = new Mode28();
        Mode28.OFF = new Mode28();
        Mode28.CONST_2263 = Mode28.getMode28Array();
    }

    private Mode28() {
        int n2 = n;
        Mode28 mode28 = this;
    }

    private static /* synthetic */ Mode28[] getMode28Array() {
        long l = longValue ^ 0x12982B6FD449L;
        Mode28[] mode28Array = new Mode28[4];
        mode28Array[2 & 5] = STEAL;
        mode28Array[3 & 5] = FILL;
        mode28Array[2] = DROP;
        mode28Array[3] = OFF;
        return mode28Array;
    }

    public static Mode28 valueOf(String string) {
        long l = longValue ^ 0x73E79D103063L;
        return Enum.valueOf(Mode28.class, string);
    }

    private static String calcString_533(byte[] byArray) {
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

    private static int calcInt_742(long l, long l2) {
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
            case 0 -> 39;
            case 1 -> 52;
            case 2 -> 10;
            case 3 -> 50;
            case 4 -> 37;
            case 5 -> 22;
            case 6 -> 34;
            case 7 -> 55;
            case 8 -> 47;
            case 9 -> 5;
            case 10 -> 7;
            case 11 -> 28;
            case 12 -> 44;
            case 13 -> 58;
            case 14 -> 46;
            case 15 -> 36;
            case 16 -> 9;
            case 17 -> 11;
            case 18 -> 6;
            case 19 -> 23;
            case 20 -> 4;
            case 21 -> 24;
            case 22 -> 48;
            case 23 -> 27;
            case 24 -> 30;
            case 25 -> 1;
            case 26 -> 40;
            case 27 -> 59;
            case 28 -> 0;
            case 29 -> 14;
            case 30 -> 19;
            case 31 -> 62;
            case 32 -> 45;
            case 33 -> 63;
            case 34 -> 17;
            case 35 -> 2;
            case 36 -> 33;
            case 37 -> 41;
            case 38 -> 38;
            case 39 -> 49;
            case 40 -> 31;
            case 41 -> 29;
            case 42 -> 32;
            case 43 -> 43;
            case 44 -> 20;
            case 45 -> 56;
            case 46 -> 3;
            case 47 -> 57;
            case 48 -> 42;
            case 49 -> 25;
            case 50 -> 18;
            case 51 -> 61;
            case 52 -> 21;
            case 53 -> 35;
            case 54 -> 53;
            case 55 -> 51;
            case 56 -> 54;
            case 57 -> 26;
            case 58 -> 15;
            case 59 -> 12;
            case 60 -> 16;
            case 61 -> 13;
            case 62 -> 60;
            default -> 8;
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
        Mode28.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_626() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "ax\u0005](X}b\u0007\u00012LmaL\u00106Dkd\u0016]3@~fL\u025f";
        objectArray[1] = "O\u0004]\u000e_\u0015S\u001e_RE\u0001C\u001d\u0014CB\u0012EXOTD\fSXlE_\u0013I\u0019T";
        objectArray[2] = "\"\u0003F-\u0002\u0017)\fWb\u007f\u000f:\u000b^+";
        objectArray[3] = "%\u000fU`\u0006p\f6Iz\u0004,\u0016\"YyO=\u0012*_|\u0015p\u0017.J~O\u0272E";
        objectArray[4] = "A;}+1&]!\u007fw+2M\"4f/:K'n+\"#Ggoq*?]gug)6M=i+\u00100\\&vi!2\\";
        objectArray[5] = "TEfhD]_Jw'/_KI";
        objectArray[6] = "9Br\"nJ2Mcm\u0003J2Pw";
        objectArray[7] = "\u0011\u0015F#E\u00138,Z9GO\"8J:\f^&0L?V\u0013#4Y=\f\u0211q";
        objectArray[8] = "(nE?:b#aTp[l(jP*";
        objectArray[9] = "$$\u0019\u00053r|1\u0013h\u0003B\u000b\u0003fh:p}'I\u0004bew";
        objectArray[10] = "a\u001f?\u001aq(9\n5w\u04e7D>\u0010v\u0007x5m\u001ce\u000b\u001a";
        objectArray[11] = "+::\u0015fYs/0xAo\u000e\f\u0001\u001ac\u000e$?mBv\u0004";
        objectArray[12] = "/\u0011\u000er]-w\u0004\u0004\u001fq\u000f\u0003\u007fWq\r,&\u0013\u000fd\u0007";
        objectArray[13] = "H\u001d%P5!I] \u0016V/\u001a\t;\u0007\u0011?sQ?P58\u0013\f)\u0006?QJ\u0014w\u001a< NS\"\rVj\u0003\u000e|\t&kC\u000b:j";
        objectArray[14] = "v\u0014R[t\u0003$\u0012Y^\u0010\u001eO\u0010F\u0014`X>\u0014\u0001Aw2vP\u000eUzCr\u0017[B\u0010";
        objectArray[15] = "^}q=\u0003!\u0006h{P&\fxWJ2\u0006vQx&j\u0013|";
        objectArray[16] = "}40\u001bv{v41\f\u000bkF`0A{-7dw\u0014lG\u007f x\u0000a6{g-\u0017\u000b";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "zxg'p)\"mmJ\u01d4E%w.:y4v{=6";
    }

    private static Class calcClass_553(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode28.calcInt_742(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode28.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1659(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1660(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1661(long l, long l2) {
        int n = Mode28.calcInt_742(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode28.calcClass_553(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode28.calcClass_553(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode28.calcField_1659(clazz3, string2, clazz2)) != null) {
                    Mode28.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode28.calcField_1660(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode28.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode28.calcClass_553(609444708306325L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1659(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1660(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1661(long l, long l2) {
        int n = Mode28.calcInt_742(l, l2);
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
                clazz3 = Mode28.calcClass_553(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode28.calcClass_553(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode28.calcMethod_1659(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode28.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode28.calcClass_553(609444708306325L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode28.calcMethod_1660(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode28.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode28.calcClass_553(609444708306325L, 0L);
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

    private static MethodHandle calcMethodHandle_553(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'o' || c == '\u00ec' || c == '\u00ff' || c == '\u00f3') {
                field = Mode28.calcField_1661(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'o' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ec' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ff' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode28.calcMethod_1661(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_740(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode28.calcMethodHandle_553(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_832(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode28.class, "calcObject_740", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

