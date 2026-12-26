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

public final class Mode23
extends Enum<Mode23> {
    public static final /* enum */ Mode23 OUT_OF_RANGE;
    private static final /* synthetic */ Mode23[] CONST_1943;
    public static final /* enum */ Mode23 EMPTY_WHITELIST;
    public static final /* enum */ Mode23 NO_PROFESSION;
    public static final /* enum */ Mode23 EMPTY_TRADE_LIST;
    public static final /* enum */ Mode23 ALREADY_CHECKED;
    public static final /* enum */ Mode23 EMPTY_TRADE_MAP;
    private static final long longValue;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static Mode23 valueOf(String string) {
        long l = longValue ^ 0xC3C205F460EL;
        return Enum.valueOf(Mode23.class, string);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    Mode23.longValue = VectorUtil.calcUtil3_2(4587623121153229868L, -4476627746382380317L, MethodHandles.lookup().lookupClass()).calcLong_10(154835005543605L);
                    var14 = Mode23.longValue ^ 139495084684244L;
                    Mode23.listOfObject = new Object[20];
                    Mode23.listOfString = new String[20];
                    Mode23.doVoid_544();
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
                    var10_5 = "\u00b8\u0096\u00ba\u009b\u0096\u00a1\u00ecyx7\u00eb\u000b\u00c4\n\u000b\u0082\u0010b\u00e1\u00a2\u00de\u0004\u00f536\u0086h\u00b3\u008ddQ'\u00e0\u0018\u00b3\u00a8\u00b2\u00cea\u00be\u0083f\u0088\u00c0\u0085p#?\u00f8\u00e5\u00f6\u00dfD\u00e8s\u00ce\u00c4\u00b2\u0010\u000f\u009b\u00ba7\u00cd\u0081!\u00878\u0017\u0014\u0004\u00e9.m\u0018";
                    var12_6 = "\u00b8\u0096\u00ba\u009b\u0096\u00a1\u00ecyx7\u00eb\u000b\u00c4\n\u000b\u0082\u0010b\u00e1\u00a2\u00de\u0004\u00f536\u0086h\u00b3\u008ddQ'\u00e0\u0018\u00b3\u00a8\u00b2\u00cea\u00be\u0083f\u0088\u00c0\u0085p#?\u00f8\u00e5\u00f6\u00dfD\u00e8s\u00ce\u00c4\u00b2\u0010\u000f\u009b\u00ba7\u00cd\u0081!\u00878\u0017\u0014\u0004\u00e9.m\u0018".length();
                    var9_7 = 16;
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
                        var5_3[var11_4++] = Mode23.calcString_430(var13_9).intern();
                        if ((var8_8 += var9_7) < var12_6) {
                            var9_7 = var10_5.charAt(var8_8);
                            ** continue;
                        }
                        var10_5 = "o\u00da\u00de\u00dd\u00c8\u00a1o\u0094\u008f\u0015\u0098\u008a\u00eb-\u00ff\u00e4\u0010\u0082H/aW\u00b7\u00a7\u00f8\u009a,\u009e*\u00c9\u00f7\u00e4\u0080";
                        var12_6 = "o\u00da\u00de\u00dd\u00c8\u00a1o\u0094\u008f\u0015\u0098\u008a\u00eb-\u00ff\u00e4\u0010\u0082H/aW\u00b7\u00a7\u00f8\u009a,\u009e*\u00c9\u00f7\u00e4\u0080".length();
                        var9_7 = 16;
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
                        var5_3[var11_4++] = Mode23.calcString_430(var13_9).intern();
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
        var2_12 = -4405164404273943378L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        Mode23.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        Mode23.ALREADY_CHECKED = new Mode23();
        Mode23.NO_PROFESSION = new Mode23();
        Mode23.OUT_OF_RANGE = new Mode23();
        Mode23.EMPTY_TRADE_MAP = new Mode23();
        Mode23.EMPTY_TRADE_LIST = new Mode23();
        Mode23.EMPTY_WHITELIST = new Mode23();
        Mode23.CONST_1943 = Mode23.getMode23Array();
    }

    private static /* synthetic */ Mode23[] getMode23Array() {
        long l = longValue ^ 0x230A32A760D3L;
        Mode23[] mode23Array = new Mode23[(int)longValue_1];
        mode23Array[3 >> 2] = ALREADY_CHECKED;
        mode23Array[3 & 5] = NO_PROFESSION;
        mode23Array[2] = OUT_OF_RANGE;
        mode23Array[3] = EMPTY_TRADE_MAP;
        mode23Array[4] = EMPTY_TRADE_LIST;
        mode23Array[5] = EMPTY_WHITELIST;
        return mode23Array;
    }

    public static Mode23[] values() {
        long l = longValue ^ 0x3D3F8CEB3ECEL;
        return (Mode23[])CONST_1943.clone();
    }

    private Mode23() {
        int n2 = n;
        Mode23 mode23 = this;
    }

    private static String calcString_430(byte[] byArray) {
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

    private static int calcInt_635(long l, long l2) {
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
            case 0 -> 53;
            case 1 -> 36;
            case 2 -> 23;
            case 3 -> 42;
            case 4 -> 51;
            case 5 -> 27;
            case 6 -> 40;
            case 7 -> 26;
            case 8 -> 59;
            case 9 -> 29;
            case 10 -> 13;
            case 11 -> 21;
            case 12 -> 60;
            case 13 -> 24;
            case 14 -> 46;
            case 15 -> 62;
            case 16 -> 39;
            case 17 -> 57;
            case 18 -> 37;
            case 19 -> 25;
            case 20 -> 32;
            case 21 -> 33;
            case 22 -> 52;
            case 23 -> 44;
            case 24 -> 6;
            case 25 -> 0;
            case 26 -> 14;
            case 27 -> 9;
            case 28 -> 41;
            case 29 -> 58;
            case 30 -> 16;
            case 31 -> 17;
            case 32 -> 20;
            case 33 -> 47;
            case 34 -> 54;
            case 35 -> 49;
            case 36 -> 11;
            case 37 -> 63;
            case 38 -> 31;
            case 39 -> 2;
            case 40 -> 56;
            case 41 -> 18;
            case 42 -> 4;
            case 43 -> 50;
            case 44 -> 28;
            case 45 -> 61;
            case 46 -> 3;
            case 47 -> 19;
            case 48 -> 15;
            case 49 -> 35;
            case 50 -> 22;
            case 51 -> 43;
            case 52 -> 12;
            case 53 -> 45;
            case 54 -> 30;
            case 55 -> 8;
            case 56 -> 48;
            case 57 -> 38;
            case 58 -> 5;
            case 59 -> 1;
            case 60 -> 10;
            case 61 -> 55;
            case 62 -> 7;
            default -> 34;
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
        Mode23.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_544() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "V\u0001N\u001dSXJ\u001bLAILZ\u0018\u0007PMD\\\u001d]\u001dH@I\u001f\u0007\u0181";
        objectArray[1] = "l2C@mcp(A\u001cww`+\n\rs\u007ff.P@~fjnQ\u00071So%I\u000bqbA!W\u000b";
        objectArray[2] = "\u001f%MI\u0013\u0016\u0014*\\\u0006n\u000e\u0007-UO";
        objectArray[3] = "d\b&z\frM1:`\u000e.W%*cE?S-,f\u001frV)9dE\u01ee\u0004";
        objectArray[4] = "\u0013jB\u0004\u0017\u000f\u000fp@X\r\u001b\u001fs\u000bI\t\u0013\u0019vQ\u0004\u0004\n\u00156CO\u0004\u000e\tj@\u0004\u0006\u0015\u0011uDD\u0001T\u001djB\u0004 \u0014\u001fpDD\u0011(\u0019~@X\u0000\u0014\u001f}";
        objectArray[5] = "m\u0013\u000b]B\u001df\u001c\u001a\u0012)\u001fr\u001f";
        objectArray[6] = "7\u0001L\u0004?\f<\u000e]KR\f<\u0013I";
        objectArray[7] = "L/sP4\u0003e\u0016oJ6_\u007f\u0002\u007fI}N{\nyL'\u0003~\u000elN}\u019f,";
        objectArray[8] = "~\u001c3.qVu\u0013\"a\u0010X~\u0018&;";
        objectArray[9] = "!\f\u000fPZ\u000f-\nJ6))F?8z1:W2<}# PrLH\u001e\u000b&\u0010@N[";
        objectArray[10] = "xlg/\u0019\u001btj\"In<\u001dNH\u001e|9\u0004NT\rb\"\u0019\u0012$7]\u001f\u007fp(1\u0018";
        objectArray[11] = "\u0007_N&\r\u001e\u0005][90\u0012R\u0001O,w\u0002;Y^:L\u0010\u000bT]\"^l\u0002\u0018C!\f\u001eP\u0000J80P\u0001\u0019U|BR\u0003\fJA";
        objectArray[12] = ">uD\\5\u000f2s\u0001:\u023fm>eF]s\u000bnsGA";
        objectArray[13] = "\nti7V\"\u0006r,Q*\u0007`RM\u0016\"\rlQV\u0016*@\nti7V\"\u0006r,";
        objectArray[14] = "\u000b(J\u0007 i\u0007.\u000faWNn\ne6FQ\u007f\u001ay6_BnV\t\u001fdm\f4\u0005\u0019!";
        objectArray[15] = "Gzz\u0002\u0018yK|?do^\"XU3~A3HI3fZ!X\u0004Y\\e\u001c>fUZ ";
        objectArray[16] = "\u007f%\u0015\u0010Dss#Pv9L\u001e\f,8)K\u000b\u001d$;~,<%\rL\u001c :`";
        objectArray[17] = "\u000e\u0004u`&\u0015U\tg!BC7\fyh\"SE^aa;o\u000eHuy~\u001d\\P|`B";
        objectArray[18] = "al\u0003_ExmjF9\u0213\u001aa|\u0001^\u0003|1j\u0000B\u007f";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "N\u001b\u0012|>P\u001b\f\r7SFtP\u0012w3V\u0006\u0002\n~*jM\u0014\u001efo\u0018\u001f\f\u0017\u007fS";
    }

    private static Class calcClass_479(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode23.calcInt_635(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode23.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1437(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1438(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1439(long l, long l2) {
        int n = Mode23.calcInt_635(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode23.calcClass_479(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode23.calcClass_479(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode23.calcField_1437(clazz3, string2, clazz2)) != null) {
                    Mode23.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode23.calcField_1438(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode23.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode23.calcClass_479(612742236551759L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1437(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1438(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1439(long l, long l2) {
        int n = Mode23.calcInt_635(l, l2);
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
                clazz3 = Mode23.calcClass_479(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode23.calcClass_479(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode23.calcMethod_1437(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode23.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode23.calcClass_479(612742236551759L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode23.calcMethod_1438(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode23.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode23.calcClass_479(612742236551759L, 0L);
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

    private static MethodHandle calcMethodHandle_479(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cb' || c == '\u00db' || c == 'v' || c == 'Z') {
                field = Mode23.calcField_1439(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cb' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00db' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'v' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode23.calcMethod_1439(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'n' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'e' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_630(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode23.calcMethodHandle_479(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_706(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode23.class, "calcObject_630", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

