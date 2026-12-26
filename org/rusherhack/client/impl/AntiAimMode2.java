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

public final class AntiAimMode2
extends Enum<AntiAimMode2> {
    public static final /* enum */ AntiAimMode2 JITTER;
    public static final /* enum */ AntiAimMode2 SIDEWAYS;
    public static final /* enum */ AntiAimMode2 CUSTOM;
    public static final /* enum */ AntiAimMode2 SPIN;
    public static final /* enum */ AntiAimMode2 OFF;
    private static final /* synthetic */ AntiAimMode2[] CONST_2664;
    public static final /* enum */ AntiAimMode2 REVERSE;
    private static final long longValue;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static AntiAimMode2 valueOf(String string) {
        long l = longValue ^ 0x557102CB2E46L;
        return Enum.valueOf(AntiAimMode2.class, string);
    }

    private static /* synthetic */ AntiAimMode2[] getAntiAimMode2Array() {
        long l = longValue ^ 0x27C025DF11AL;
        AntiAimMode2[] antiAimMode2Array = new AntiAimMode2[(int)longValue_1];
        antiAimMode2Array[3 >> 2] = REVERSE;
        antiAimMode2Array[5 >> 2] = CUSTOM;
        antiAimMode2Array[2] = SPIN;
        antiAimMode2Array[3] = JITTER;
        antiAimMode2Array[4] = SIDEWAYS;
        antiAimMode2Array[5] = OFF;
        return antiAimMode2Array;
    }

    public static AntiAimMode2[] values() {
        long l = longValue ^ 0x41A112C7106CL;
        return (AntiAimMode2[])CONST_2664.clone();
    }

    private AntiAimMode2() {
        int n2 = n;
        AntiAimMode2 antiAimMode2 = this;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    AntiAimMode2.longValue = VectorUtil.calcUtil3_2(5249205728827262570L, -7336600710012395212L, MethodHandles.lookup().lookupClass()).calcLong_10(164891842494547L);
                    var14 = AntiAimMode2.longValue ^ 88153146769460L;
                    AntiAimMode2.listOfObject = new Object[20];
                    AntiAimMode2.listOfString = new String[20];
                    AntiAimMode2.doVoid_734();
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
                    var10_5 = "\u00b2\u00e8O;\u0085\u00de\u00ee\u0086\u00e0\u00f5\u00db\u00c6\u00ab\u0014\b\u00b8\bm\u00f2\u00ed\u00df-\u0094\u00d3\t\b\u00ec~%P\t>\u00d7T\b-\u00c0\u00ebO\u00ea\u00da\t\u00f7";
                    var12_6 = "\u00b2\u00e8O;\u0085\u00de\u00ee\u0086\u00e0\u00f5\u00db\u00c6\u00ab\u0014\b\u00b8\bm\u00f2\u00ed\u00df-\u0094\u00d3\t\b\u00ec~%P\t>\u00d7T\b-\u00c0\u00ebO\u00ea\u00da\t\u00f7".length();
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
                        var5_3[var11_4++] = AntiAimMode2.calcString_675(var13_9).intern();
                        if ((var8_8 += var9_7) < var12_6) {
                            var9_7 = var10_5.charAt(var8_8);
                            ** continue;
                        }
                        var10_5 = "\u00d3\u00916sm\u0002\u00ce\u00cd\b@\u00b9WNdx'|";
                        var12_6 = "\u00d3\u00916sm\u0002\u00ce\u00cd\b@\u00b9WNdx'|".length();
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
                        var5_3[var11_4++] = AntiAimMode2.calcString_675(var13_9).intern();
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
        var2_12 = -4701931580342764436L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        AntiAimMode2.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        AntiAimMode2.REVERSE = new AntiAimMode2();
        AntiAimMode2.CUSTOM = new AntiAimMode2();
        AntiAimMode2.SPIN = new AntiAimMode2();
        AntiAimMode2.JITTER = new AntiAimMode2();
        AntiAimMode2.SIDEWAYS = new AntiAimMode2();
        AntiAimMode2.OFF = new AntiAimMode2();
        AntiAimMode2.CONST_2664 = AntiAimMode2.getAntiAimMode2Array();
    }

    private static String calcString_675(byte[] byArray) {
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

    private static int calcInt_886(long l, long l2) {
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
            case 0 -> 59;
            case 1 -> 15;
            case 2 -> 11;
            case 3 -> 26;
            case 4 -> 42;
            case 5 -> 29;
            case 6 -> 10;
            case 7 -> 32;
            case 8 -> 40;
            case 9 -> 55;
            case 10 -> 31;
            case 11 -> 52;
            case 12 -> 19;
            case 13 -> 36;
            case 14 -> 21;
            case 15 -> 18;
            case 16 -> 43;
            case 17 -> 30;
            case 18 -> 0;
            case 19 -> 61;
            case 20 -> 14;
            case 21 -> 34;
            case 22 -> 33;
            case 23 -> 38;
            case 24 -> 41;
            case 25 -> 12;
            case 26 -> 53;
            case 27 -> 60;
            case 28 -> 56;
            case 29 -> 45;
            case 30 -> 2;
            case 31 -> 7;
            case 32 -> 6;
            case 33 -> 49;
            case 34 -> 54;
            case 35 -> 63;
            case 36 -> 24;
            case 37 -> 44;
            case 38 -> 4;
            case 39 -> 51;
            case 40 -> 50;
            case 41 -> 1;
            case 42 -> 9;
            case 43 -> 62;
            case 44 -> 39;
            case 45 -> 47;
            case 46 -> 3;
            case 47 -> 25;
            case 48 -> 37;
            case 49 -> 5;
            case 50 -> 17;
            case 51 -> 20;
            case 52 -> 16;
            case 53 -> 28;
            case 54 -> 58;
            case 55 -> 27;
            case 56 -> 35;
            case 57 -> 13;
            case 58 -> 57;
            case 59 -> 46;
            case 60 -> 23;
            case 61 -> 22;
            case 62 -> 8;
            default -> 48;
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
        AntiAimMode2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_734() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "#iS|f,?sQ |8/p\u001a1x0)u@|}4<w\u001a\u02e2";
        objectArray[1] = "Q~\u00173'=xG\u000b)%abS\u001b*npf[\u001d/4=c_\b-n\u02a31";
        objectArray[2] = "'.SW}3;4Q\u000bg'+7\u001a\u001ac/-2@Wf+80\u001a\u000bj(,9FW\u0116";
        objectArray[3] = "4n\u0006\u0001ha?a\u0017N\u0015y,f\u001e\u0007";
        objectArray[4] = "\t&o]B\u0001\u0015<m\u0001X\u0015\u0005?&\u0010_\u0006\u0003zk\u001c]\u0019\u0007:l]s\u001b\u000b9i\u001dT!\u0012=d\u0000";
        objectArray[5] = "M6fe%fd\u000fz\u007f':~\u001bj|l+z\u0013ly6f\u007f\u0017y{l\u02f8-";
        objectArray[6] = "=.\u000e\u0011j*6!\u001f^\u0001(\"\"";
        objectArray[7] = "\u0000CSWh,\u000bLB\u0018\u0005,\u000bQV";
        objectArray[8] = "M1\u0007)-nF>\u0016fL`M5\u0012<";
        objectArray[9] = "\u001eq\u0001beaL,A\u0002DZ(\u0017>G\u000fjI3\u0019hi8\u0014s";
        objectArray[10] = "\u0004t_|\u000e{V)\u001f\u001c&\\5\u0012jFdpS6Gv\u0002\"\u000ev";
        objectArray[11] = "WvY\u0007.a\u0005+\u0019g\u01f5\u0007\u0006v\\\u00066}\u00033E\u0002";
        objectArray[12] = "m\u00103B\u0005Y-TvJu\u04c7TP%\u0011K\u0018*\u0000'O\t\"n\u0001r\u0013O\\>\u0003,Qu";
        objectArray[13] = "j1?\u0015|\u001a8l\u007fuQ2I\u000b*On\u001cmmx\u0012.";
        objectArray[14] = " z^\u0011q\u0015r'\u001eqA>\u0013\r|*Vs z^\u0011q\u0015r'\u001e";
        objectArray[15] = "s3aP\u0011,.11O*<&8 Gm,OaaGO0r<;\u0017OBu7a\u0014\u0010<%5?V*~ `'\u0011D#\"08*";
        objectArray[16] = "!O *\u0018Es\u0012`J)b\u00008\u0007\u0003#xL\u0018b2\u0012I*J?r";
        objectArray[17] = "W=wY\u0014r\u0005`79%L{A\u000fTDlZmi\u0006\u0019,";
        objectArray[18] = "\u001cd&5t\u001eN9fU\u02b8xMd#4l\u0002H!:0\u001e";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "~:F\u001fY\u00125|\n\u0004&_E>\u0010Z\u0018I;n\u0012\u0004Zs\u007foGX\u001c\r/m\u0019\u001a&";
    }

    private static Class calcClass_651(long l, long l2) {
        Class<?> clazz = null;
        int n = AntiAimMode2.calcInt_886(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AntiAimMode2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1953(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1954(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1955(long l, long l2) {
        int n = AntiAimMode2.calcInt_886(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = AntiAimMode2.calcClass_651(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AntiAimMode2.calcClass_651(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AntiAimMode2.calcField_1953(clazz3, string2, clazz2)) != null) {
                    AntiAimMode2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AntiAimMode2.calcField_1954(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AntiAimMode2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AntiAimMode2.calcClass_651(566320252903229L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1953(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1954(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1955(long l, long l2) {
        int n = AntiAimMode2.calcInt_886(l, l2);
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
                clazz3 = AntiAimMode2.calcClass_651(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AntiAimMode2.calcClass_651(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AntiAimMode2.calcMethod_1953(clazz, string, clazz2, n2, classArray2)) != null) {
                        AntiAimMode2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AntiAimMode2.calcClass_651(566320252903229L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AntiAimMode2.calcMethod_1954(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AntiAimMode2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AntiAimMode2.calcClass_651(566320252903229L, 0L);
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

    private static MethodHandle calcMethodHandle_651(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00db' || c == '\u00ce' || c == 'W' || c == 'p') {
                field = AntiAimMode2.calcField_1955(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00db' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ce' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'W' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AntiAimMode2.calcMethod_1955(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_887(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AntiAimMode2.calcMethodHandle_651(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1003(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AntiAimMode2.class, "calcObject_887", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

