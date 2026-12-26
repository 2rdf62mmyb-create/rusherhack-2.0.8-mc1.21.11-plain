/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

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

public final class HudElement$Alignment
extends Enum<HudElement$Alignment> {
    public static final /* enum */ HudElement$Alignment TOP_RIGHT;
    public static final /* enum */ HudElement$Alignment BOTTOM_LEFT;
    public static final /* enum */ HudElement$Alignment BOTTOM_RIGHT;
    public static final /* enum */ HudElement$Alignment TOP_LEFT;
    public static final /* enum */ HudElement$Alignment TOP_CENTER;
    private static final /* synthetic */ HudElement$Alignment[] CONST_138;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static HudElement$Alignment valueOf(String string) {
        long l = longValue ^ 0x7E0D724CA2B0L;
        return Enum.valueOf(HudElement$Alignment.class, string);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                HudElement$Alignment.longValue = VectorUtil.calcUtil3_2(-7359612647493249672L, -8992419111698833694L, MethodHandles.lookup().lookupClass()).calcLong_10(207954033740579L);
                var9 = HudElement$Alignment.longValue ^ 33092537890015L;
                HudElement$Alignment.listOfObject = new Object[19];
                HudElement$Alignment.listOfString = new String[19];
                HudElement$Alignment.doVoid_71();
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
                var0_3 = new String[5];
                var6_4 = 0;
                var5_5 = "\u009c\u00b0\u00f5\u00d2N\u00b8u\u009ah\u00e3\u00e7\u00d5\u00d3z\u00b4\u0015\u0010\u0097\u007f\u00cdq\u00b7\u00ff7%\u0019i\u00a2~e\u00c30\u00f1\u0010(\u00f2\u00c9gei\u00c2D\u00d9\u00bd\u00e7\u009a\u00f3\u00c4+\u00c2";
                var7_6 = "\u009c\u00b0\u00f5\u00d2N\u00b8u\u009ah\u00e3\u00e7\u00d5\u00d3z\u00b4\u0015\u0010\u0097\u007f\u00cdq\u00b7\u00ff7%\u0019i\u00a2~e\u00c30\u00f1\u0010(\u00f2\u00c9gei\u00c2D\u00d9\u00bd\u00e7\u009a\u00f3\u00c4+\u00c2".length();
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
                    var0_3[var6_4++] = HudElement$Alignment.calcString_26(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "/\u001e\u00d2>\u00f6\"g\u00c3\u00af\u0001\u00fej\u001a`\u00f1\u0007\u0010\u00b6\u0011\u00b9s\u00c9\u00ab\u00b5W}9\u0005g\u009c_n\u00ec";
                    var7_6 = "/\u001e\u00d2>\u00f6\"g\u00c3\u00af\u0001\u00fej\u001a`\u00f1\u0007\u0010\u00b6\u0011\u00b9s\u00c9\u00ab\u00b5W}9\u0005g\u009c_n\u00ec".length();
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
                    var0_3[var6_4++] = HudElement$Alignment.calcString_26(var8_9).intern();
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
        HudElement$Alignment.TOP_LEFT = new HudElement$Alignment();
        HudElement$Alignment.TOP_CENTER = new HudElement$Alignment();
        HudElement$Alignment.TOP_RIGHT = new HudElement$Alignment();
        HudElement$Alignment.BOTTOM_LEFT = new HudElement$Alignment();
        HudElement$Alignment.BOTTOM_RIGHT = new HudElement$Alignment();
        HudElement$Alignment.CONST_138 = HudElement$Alignment.getHudElementAlignmentArray();
    }

    public static HudElement$Alignment[] values() {
        long l = longValue ^ 0x3C2653A3334EL;
        return (HudElement$Alignment[])CONST_138.clone();
    }

    private HudElement$Alignment() {
        int n2 = n;
        HudElement$Alignment hudElement$Alignment = this;
    }

    private static /* synthetic */ HudElement$Alignment[] getHudElementAlignmentArray() {
        long l = longValue ^ 0x3BE821F01D43L;
        HudElement$Alignment[] hudElement$AlignmentArray = new HudElement$Alignment[5];
        hudElement$AlignmentArray[2 & 5] = TOP_LEFT;
        hudElement$AlignmentArray[3 >> 1] = TOP_CENTER;
        hudElement$AlignmentArray[2] = TOP_RIGHT;
        hudElement$AlignmentArray[3] = BOTTOM_LEFT;
        hudElement$AlignmentArray[4] = BOTTOM_RIGHT;
        return hudElement$AlignmentArray;
    }

    private static String calcString_26(byte[] byArray) {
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

    private static int calcInt_71(long l, long l2) {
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
            case 0 -> 36;
            case 1 -> 28;
            case 2 -> 54;
            case 3 -> 45;
            case 4 -> 22;
            case 5 -> 13;
            case 6 -> 19;
            case 7 -> 2;
            case 8 -> 53;
            case 9 -> 14;
            case 10 -> 38;
            case 11 -> 49;
            case 12 -> 21;
            case 13 -> 43;
            case 14 -> 55;
            case 15 -> 6;
            case 16 -> 5;
            case 17 -> 27;
            case 18 -> 58;
            case 19 -> 34;
            case 20 -> 23;
            case 21 -> 29;
            case 22 -> 9;
            case 23 -> 18;
            case 24 -> 42;
            case 25 -> 1;
            case 26 -> 12;
            case 27 -> 24;
            case 28 -> 17;
            case 29 -> 25;
            case 30 -> 41;
            case 31 -> 46;
            case 32 -> 32;
            case 33 -> 3;
            case 34 -> 7;
            case 35 -> 33;
            case 36 -> 56;
            case 37 -> 0;
            case 38 -> 61;
            case 39 -> 50;
            case 40 -> 4;
            case 41 -> 44;
            case 42 -> 40;
            case 43 -> 20;
            case 44 -> 11;
            case 45 -> 48;
            case 46 -> 37;
            case 47 -> 15;
            case 48 -> 59;
            case 49 -> 26;
            case 50 -> 35;
            case 51 -> 30;
            case 52 -> 52;
            case 53 -> 60;
            case 54 -> 62;
            case 55 -> 16;
            case 56 -> 57;
            case 57 -> 10;
            case 58 -> 31;
            case 59 -> 47;
            case 60 -> 63;
            case 61 -> 8;
            case 62 -> 39;
            default -> 51;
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
        HudElement$Alignment.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_71() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "|@\u0001M\u0005\u0015`Z\u0003\u0011\u001f\u0001pYH\u0000\u001b\tv\\\u0012M\u0016\u0010z\u001c\u0000\u0006\u0016\u0014f@\u0003M\u001f\u0015w\u001c.\u0016\u0013%\u007fW\u000b\u0006\u0019\u00147s\n\n\u0010\u000e~W\b\u0017";
        objectArray[1] = "/\u0019\n&P\u00133\u0003\bzJ\u0007#\u0000CkM\u0014%E\u0018|K\n3E=iK\u0014";
        objectArray[2] = "bp8_A:i\u007f)\u0010<\"zx Y";
        objectArray[3] = "\u000b-]/#5\u00177_s9!\u00074\u0014b=)\u00011N/00\rqOu8,\u0017qUc;%\u0007+I/\u0001,\u0005&_s\u0018.\u0014*N";
        objectArray[4] = "TW\u001dPwm}n\u0001Ju1gz\u0011I> cr\u0017Ldmnk\u001b\fv&no\u0007Pumgn\u0016\fX6k^\u001eG}&aoVc|*hu\u001fG~74";
        objectArray[5] = "x*v\u0003\u0015\u001eQ\u0013j\u0019\u0017BK\u0007z\u001a\\SO\u000f|\u001f\u0006\u001eB\u0016p_\u0014UB\u0012l\u0003\u0017\u001eK\u0013}_:EG#u\u0014\u001fUM\u0012=0\u001eYD\bt\u0014\u001cD\u0018";
        objectArray[6] = "}H\u00025<TvG\u0013zWVbD";
        objectArray[7] = "\u000bc\u0000\u001f\"\u0017\u0000l\u0011PO\u0017\u0000q\u0005";
        objectArray[8] = "Z,-\u001b\u0004*Q#<Te$Z(8\u000e";
        objectArray[9] = "X?R+oe\n<I/\u0010yajNt*d\u0000h\\y.UX(V-!4Z:[)\u0010";
        objectArray[10] = "\u0003\u0005E]\u0004#\u0010\fE-\u0224SPU]\u0012]4Q\tAM";
        objectArray[11] = "f_.X\u0013euV.()RQa\u0004e3IDlOG\u001ctyP?T\u0015t";
        objectArray[12] = "\u0018\n\f\u000fV@\u000b\u0003\f\u007fzw+?*:gt:-1\u007f_Y\u0016\u0013\u000b\u000fLP\u0016";
        objectArray[13] = "yP@$\u0007\u0001jY@T+6Jef\u00116+Wva\ba\u001e\u007fXQ2\u0011\rvX";
        objectArray[14] = "e\u0017\u001d*\"_v\u001e\u001dZ\u0018hR)&\u001b\u000boV~\u00133%_l\u000e\u0000:%";
        objectArray[15] = "2\u000bJlEn|S]1:ugQ\\?}e\u000e\b\u001b(Qa6WZ+T\u000b7NBh\u000bj5\\Ol:70^\u001f-_yhIBR";
        objectArray[16] = "]//2\r%\u001f)5?=kg)65\u0007v\u0006+$8\u0003G^k.l\f&\\y#h=";
        objectArray[17] = "\u0017X6\b\u0000#\u0004Q6x\u0383SD\b.GY4ET2\u0018f";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "\u0019:78Lj\n37Hv].\u0004\u0012\u0005dFv<?)Z|\u0006/6)";
    }

    private static Class calcClass_71(long l, long l2) {
        Class<?> clazz = null;
        int n = HudElement$Alignment.calcInt_71(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            HudElement$Alignment.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_213(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_214(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_215(long l, long l2) {
        int n = HudElement$Alignment.calcInt_71(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = HudElement$Alignment.calcClass_71(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HudElement$Alignment.calcClass_71(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HudElement$Alignment.calcField_213(clazz3, string2, clazz2)) != null) {
                    HudElement$Alignment.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HudElement$Alignment.calcField_214(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HudElement$Alignment.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HudElement$Alignment.calcClass_71(614695208414711L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_213(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_214(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_215(long l, long l2) {
        int n = HudElement$Alignment.calcInt_71(l, l2);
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
                clazz3 = HudElement$Alignment.calcClass_71(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HudElement$Alignment.calcClass_71(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HudElement$Alignment.calcMethod_213(clazz, string, clazz2, n2, classArray2)) != null) {
                        HudElement$Alignment.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HudElement$Alignment.calcClass_71(614695208414711L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HudElement$Alignment.calcMethod_214(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HudElement$Alignment.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HudElement$Alignment.calcClass_71(614695208414711L, 0L);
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

    private static MethodHandle calcMethodHandle_71(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c6' || c == '\u00d9' || c == 'J' || c == '\u00c7') {
                field = HudElement$Alignment.calcField_215(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'J' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = HudElement$Alignment.calcMethod_215(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00de' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_79(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = HudElement$Alignment.calcMethodHandle_71(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_79(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HudElement$Alignment.class, "calcObject_79", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

