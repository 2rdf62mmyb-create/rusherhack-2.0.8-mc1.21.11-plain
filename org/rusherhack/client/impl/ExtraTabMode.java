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

public final class ExtraTabMode
extends Enum<ExtraTabMode> {
    private static final /* synthetic */ ExtraTabMode[] CONST_2595;
    public static final /* enum */ ExtraTabMode NORMAL;
    public static final /* enum */ ExtraTabMode LENGTH;
    public static final /* enum */ ExtraTabMode PING;
    public static final /* enum */ ExtraTabMode FRIENDS;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static ExtraTabMode valueOf(String string) {
        long l = longValue ^ 0x1744CF073C29L;
        return Enum.valueOf(ExtraTabMode.class, string);
    }

    private ExtraTabMode() {
        int n2 = n;
        ExtraTabMode extraTabMode = this;
    }

    public static ExtraTabMode[] values() {
        long l = longValue ^ 0x35ECB54EA4CFL;
        return (ExtraTabMode[])CONST_2595.clone();
    }

    private static /* synthetic */ ExtraTabMode[] getExtraTabModeArray() {
        long l = longValue ^ 0x46877F1E6812L;
        ExtraTabMode[] extraTabModeArray = new ExtraTabMode[4];
        extraTabModeArray[3 ^ 3] = NORMAL;
        extraTabModeArray[2 ^ 3] = FRIENDS;
        extraTabModeArray[2] = PING;
        extraTabModeArray[3] = LENGTH;
        return extraTabModeArray;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ExtraTabMode.longValue = VectorUtil.calcUtil3_2(3340781754160740367L, 1445521961581245463L, MethodHandles.lookup().lookupClass()).calcLong_10(243206922380876L);
                var9 = ExtraTabMode.longValue ^ 104547850842990L;
                ExtraTabMode.listOfObject = new Object[18];
                ExtraTabMode.listOfString = new String[18];
                ExtraTabMode.doVoid_715();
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
                var5_5 = "\u00fe*\u0080\u00c1lSX\u0094\b\u001d\u0003'\u00ad\u0099\b\u0011\"";
                var7_6 = "\u00fe*\u0080\u00c1lSX\u0094\b\u001d\u0003'\u00ad\u0099\b\u0011\"".length();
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
                    var0_3[var6_4++] = ExtraTabMode.calcString_644(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "!0'xpm\u00a5p\bG\u00de\u0094\u0015\u00ef\u00f0\u00a2\u00af";
                    var7_6 = "!0'xpm\u00a5p\bG\u00de\u0094\u0015\u00ef\u00f0\u00a2\u00af".length();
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
                    var0_3[var6_4++] = ExtraTabMode.calcString_644(var8_9).intern();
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
        ExtraTabMode.NORMAL = new ExtraTabMode();
        ExtraTabMode.FRIENDS = new ExtraTabMode();
        ExtraTabMode.PING = new ExtraTabMode();
        ExtraTabMode.LENGTH = new ExtraTabMode();
        ExtraTabMode.CONST_2595 = ExtraTabMode.getExtraTabModeArray();
    }

    private static String calcString_644(byte[] byArray) {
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

    private static int calcInt_858(long l, long l2) {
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
            case 0 -> 34;
            case 1 -> 22;
            case 2 -> 55;
            case 3 -> 63;
            case 4 -> 28;
            case 5 -> 26;
            case 6 -> 7;
            case 7 -> 3;
            case 8 -> 42;
            case 9 -> 10;
            case 10 -> 52;
            case 11 -> 56;
            case 12 -> 54;
            case 13 -> 0;
            case 14 -> 8;
            case 15 -> 32;
            case 16 -> 15;
            case 17 -> 6;
            case 18 -> 19;
            case 19 -> 46;
            case 20 -> 59;
            case 21 -> 57;
            case 22 -> 4;
            case 23 -> 23;
            case 24 -> 33;
            case 25 -> 29;
            case 26 -> 5;
            case 27 -> 43;
            case 28 -> 39;
            case 29 -> 13;
            case 30 -> 11;
            case 31 -> 16;
            case 32 -> 61;
            case 33 -> 50;
            case 34 -> 2;
            case 35 -> 17;
            case 36 -> 40;
            case 37 -> 18;
            case 38 -> 27;
            case 39 -> 31;
            case 40 -> 62;
            case 41 -> 60;
            case 42 -> 48;
            case 43 -> 24;
            case 44 -> 47;
            case 45 -> 53;
            case 46 -> 12;
            case 47 -> 44;
            case 48 -> 14;
            case 49 -> 25;
            case 50 -> 51;
            case 51 -> 20;
            case 52 -> 30;
            case 53 -> 37;
            case 54 -> 41;
            case 55 -> 21;
            case 56 -> 9;
            case 57 -> 45;
            case 58 -> 1;
            case 59 -> 36;
            case 60 -> 49;
            case 61 -> 58;
            case 62 -> 35;
            default -> 38;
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
        ExtraTabMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_715() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "u\b<%+Wi\u0012>y1Cy\u0011uh5K\u007f\u0014/%0Oj\u0016u\u0292";
        objectArray[1] = "xa\u0012V\u0010MQX\u000eL\u0012\u0011KL\u001eOY\u0000OD\u0018J\u0003MJ@\rHY\u02fa\u0018";
        objectArray[2] = "/\u0015${>|3\u000f&'$h#\fm6#{%I\";%d!\u0013*:\"'\u0001\t*8-})\b-";
        objectArray[3] = "ECg\tE%NLvF8=]K\u007f\u000f";
        objectArray[4] = "E*}\u001cL\u001fY0\u007f@V\u000bI34QQ\u0018OvoFW\u0006YvLWL\u0019C7t";
        objectArray[5] = "F\u007fzeH;Mpk*#9Ys";
        objectArray[6] = "\u0018ufv-q\u0013zw9@q\u0013gc";
        objectArray[7] = "K-b\u001a7=b\u0014~\u00005ax\u0000n\u0003~p|\bh\u0006$=y\f}\u0004~\u028a+";
        objectArray[8] = "4WH\t;D?XYFZJ4S]\u001c";
        objectArray[9] = "z)x%y,}j`\u001b\u03c7\u0010{\"~{op&!xj\t";
        objectArray[10] = "U\\~WK\u0002R\u001ffiud)k\\%`>U\\~WK\u0002R\u001ff";
        objectArray[11] = "3bX8\u000fl4!@\u0006;\u001dHW`F\u007fmt|\u0002vCj7d";
        objectArray[12] = "V\u0002\\\u000b.A\rAA\u001a^\u000eoJX\u0017 H\r\u0016\u0007\u0002$\"U\u0017S\u00054@\tHF\u0001^";
        objectArray[13] = ",\u001dG\u0002?!~\u0005X\u001a\u000ec~\u0000\\\u0015Is\u0017XJG~wt\u0016F\u0011r\u001d-\u0003M\u0006d\u007fq\\X\u0002\u000e&n\u0002[I2tv\u001dCx";
        objectArray[14] = "{_Gyq\"|\u001c_G\u0589\u001ezTA'g~'WG6";
        objectArray[15] = "MvYpyRJ5ANQ/6C=ss\nN|\u0001t0\u0012";
        objectArray[16] = "i{!@T\t q#E=[R*%\u0013C\u001d0vz\u0006Gwhw.\u0001W\u00154(;\u0005=";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "YZB2fB^\u0019Z\fP9>eoH\u0016C\u001eD\u0018|*D]\\";
    }

    private static Class calcClass_632(long l, long l2) {
        Class<?> clazz = null;
        int n = ExtraTabMode.calcInt_858(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ExtraTabMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1896(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1897(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1898(long l, long l2) {
        int n = ExtraTabMode.calcInt_858(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ExtraTabMode.calcClass_632(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ExtraTabMode.calcClass_632(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ExtraTabMode.calcField_1896(clazz3, string2, clazz2)) != null) {
                    ExtraTabMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ExtraTabMode.calcField_1897(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ExtraTabMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ExtraTabMode.calcClass_632(589085014005698L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1896(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1897(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1898(long l, long l2) {
        int n = ExtraTabMode.calcInt_858(l, l2);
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
                clazz3 = ExtraTabMode.calcClass_632(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ExtraTabMode.calcClass_632(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ExtraTabMode.calcMethod_1896(clazz, string, clazz2, n2, classArray2)) != null) {
                        ExtraTabMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ExtraTabMode.calcClass_632(589085014005698L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ExtraTabMode.calcMethod_1897(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ExtraTabMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ExtraTabMode.calcClass_632(589085014005698L, 0L);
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

    private static MethodHandle calcMethodHandle_632(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dc' || c == 'm' || c == 'q' || c == '\u00c4') {
                field = ExtraTabMode.calcField_1898(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'm' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'q' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ExtraTabMode.calcMethod_1898(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'F' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '$' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_855(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ExtraTabMode.calcMethodHandle_632(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_966(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ExtraTabMode.class, "calcObject_855", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

