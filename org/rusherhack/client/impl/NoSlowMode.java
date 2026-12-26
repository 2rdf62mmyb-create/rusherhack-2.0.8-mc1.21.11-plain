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

public final class NoSlowMode
extends Enum<NoSlowMode> {
    public static final /* enum */ NoSlowMode VANILLA;
    private static final /* synthetic */ NoSlowMode[] CONST_2581;
    public static final /* enum */ NoSlowMode NCP;
    public static final /* enum */ NoSlowMode NEW_GRIM;
    public static final /* enum */ NoSlowMode GRIM;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static NoSlowMode valueOf(String string) {
        long l = longValue ^ 0x1A3BF9890077L;
        return Enum.valueOf(NoSlowMode.class, string);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                NoSlowMode.longValue = VectorUtil.calcUtil3_2(-4055714311878945439L, 364972950291445943L, MethodHandles.lookup().lookupClass()).calcLong_10(33041969584558L);
                var9 = NoSlowMode.longValue ^ 30025167663298L;
                NoSlowMode.listOfObject = new Object[18];
                NoSlowMode.listOfString = new String[18];
                NoSlowMode.doVoid_709();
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
                var5_5 = "\u00ee\u00cfy\u0095\u00df~`A\bPL\u000f\u0000\u00b8\u00e5\u0085>";
                var7_6 = "\u00ee\u00cfy\u0095\u00df~`A\bPL\u000f\u0000\u00b8\u00e5\u0085>".length();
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
                    var0_3[var6_4++] = NoSlowMode.calcString_638(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "A\u008b\u00e2\u00c5R`\u00e5*\u0010\u00eeA\u00b46\u00ee>\u00ba\u00b7\u0099\u001a\u00ad\u0084\u009224\u00f1";
                    var7_6 = "A\u008b\u00e2\u00c5R`\u00e5*\u0010\u00eeA\u00b46\u00ee>\u00ba\u00b7\u0099\u001a\u00ad\u0084\u009224\u00f1".length();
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
                    var0_3[var6_4++] = NoSlowMode.calcString_638(var8_9).intern();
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
        NoSlowMode.NEW_GRIM = new NoSlowMode();
        NoSlowMode.GRIM = new NoSlowMode();
        NoSlowMode.NCP = new NoSlowMode();
        NoSlowMode.VANILLA = new NoSlowMode();
        NoSlowMode.CONST_2581 = NoSlowMode.getNoSlowModeArray();
    }

    public static NoSlowMode[] values() {
        long l = longValue ^ 0x4408E2CEC95BL;
        return (NoSlowMode[])CONST_2581.clone();
    }

    private static /* synthetic */ NoSlowMode[] getNoSlowModeArray() {
        long l = longValue ^ 0x5945E6773C3DL;
        NoSlowMode[] noSlowModeArray = new NoSlowMode[4];
        noSlowModeArray[5 >> 3] = NEW_GRIM;
        noSlowModeArray[4 ^ 5] = GRIM;
        noSlowModeArray[2] = NCP;
        noSlowModeArray[3] = VANILLA;
        return noSlowModeArray;
    }

    private NoSlowMode() {
        int n2 = n;
        NoSlowMode noSlowMode = this;
    }

    private static String calcString_638(byte[] byArray) {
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

    private static int calcInt_848(long l, long l2) {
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
            case 0 -> 46;
            case 1 -> 24;
            case 2 -> 40;
            case 3 -> 35;
            case 4 -> 12;
            case 5 -> 37;
            case 6 -> 41;
            case 7 -> 27;
            case 8 -> 4;
            case 9 -> 25;
            case 10 -> 58;
            case 11 -> 15;
            case 12 -> 50;
            case 13 -> 2;
            case 14 -> 51;
            case 15 -> 62;
            case 16 -> 61;
            case 17 -> 33;
            case 18 -> 28;
            case 19 -> 5;
            case 20 -> 30;
            case 21 -> 56;
            case 22 -> 14;
            case 23 -> 20;
            case 24 -> 7;
            case 25 -> 42;
            case 26 -> 23;
            case 27 -> 55;
            case 28 -> 63;
            case 29 -> 48;
            case 30 -> 1;
            case 31 -> 44;
            case 32 -> 36;
            case 33 -> 10;
            case 34 -> 47;
            case 35 -> 59;
            case 36 -> 31;
            case 37 -> 6;
            case 38 -> 34;
            case 39 -> 54;
            case 40 -> 53;
            case 41 -> 18;
            case 42 -> 9;
            case 43 -> 43;
            case 44 -> 0;
            case 45 -> 26;
            case 46 -> 19;
            case 47 -> 21;
            case 48 -> 39;
            case 49 -> 3;
            case 50 -> 16;
            case 51 -> 29;
            case 52 -> 60;
            case 53 -> 13;
            case 54 -> 38;
            case 55 -> 45;
            case 56 -> 22;
            case 57 -> 57;
            case 58 -> 49;
            case 59 -> 32;
            case 60 -> 8;
            case 61 -> 52;
            case 62 -> 11;
            default -> 17;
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
        NoSlowMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_709() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "4izO_[(sx\u0013EO8p3\u0002AG>uiODC+w3\u02f3";
        objectArray[1] = "[mH8\u0004<PbYwo>Da";
        objectArray[2] = "(\u0005:\u0014V3#\n+[;3#\u0017?";
        objectArray[3] = "Iy;k\u000b:Bv*$v\"Qq#m";
        objectArray[4] = "E\b#B{3l1?Xyov%/[2~r-)^h3w)<\\2\u028f%";
        objectArray[5] = "u\u0006u*?\u0002i\u001cwv%\u0016y\u001f<g\"\u0005\u007fZqk \u001a{\u001av*,\u0005}\u0001\u007fa#\u00034'fv$\u0019}7st9\u0002h\u0011";
        objectArray[6] = "}R\u0017\u0019EsaH\u0015E_gqK^TXtw\u000e\u0013XZksN\u0014\u0019Gt}C\u0015DDo|G^tXk\u007fA\u001eSgt}C\u0015DDo|G#^Ym";
        objectArray[7] = "\u0002x1\u0002o\u0010+A-\u0018mL1U=\u001b&]5];\u001e|\u00100Y.\u001c&\u02acb";
        objectArray[8] = "F/~\r/sM oBN}F+k\u0018";
        objectArray[9] = "\u000f+\u0011,5Q^bV\u0014\u05d5m\b3\u0002n2\r\t(\u0003z";
        objectArray[10] = "$\b|v\b(uA;N:]X8A\n-\u0014$\b|v\b(uA;";
        objectArray[11] = "\u0018qG\b<\bI8\u00000\u042f4\u001fiTJ;T\u001erU^P";
        objectArray[12] = "#\rZs]*rD\u001dK~LX9#q@o!\u0010\u001f \t(";
        objectArray[13] = "\tg\u000e\u0007q\u0005X.I?[rk\u0016MNd\u0001_*\u001c\u0007#";
        objectArray[14] = "_Y4,+hN\u0006-\u00147pJ\u001c'S'\u0019\u0017\u0013#~%eQ\n3tI#\u0010\u0002,n4 C\u00187\u00148!PY(e)~Ia";
        objectArray[15] = "pm#0\n`;7~%r2K1x\"\u0014d62+8\u000f\u001eq5%'\bcrf?<r";
        objectArray[16] = "] lz`%\fi+BJT8\u0006Z\u0018M\\gkd;4u[:-|";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "f V\u0014\fQe(\u000e\u0015tCZq\tO\u0012\u0015'rZU\to`uTJ\u000e\u0012c&NQt";
    }

    private static Class calcClass_626(long l, long l2) {
        Class<?> clazz = null;
        int n = NoSlowMode.calcInt_848(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            NoSlowMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1878(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1879(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1880(long l, long l2) {
        int n = NoSlowMode.calcInt_848(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = NoSlowMode.calcClass_626(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NoSlowMode.calcClass_626(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NoSlowMode.calcField_1878(clazz3, string2, clazz2)) != null) {
                    NoSlowMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NoSlowMode.calcField_1879(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NoSlowMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NoSlowMode.calcClass_626(596204079664698L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1878(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1879(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1880(long l, long l2) {
        int n = NoSlowMode.calcInt_848(l, l2);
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
                clazz3 = NoSlowMode.calcClass_626(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NoSlowMode.calcClass_626(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NoSlowMode.calcMethod_1878(clazz, string, clazz2, n2, classArray2)) != null) {
                        NoSlowMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NoSlowMode.calcClass_626(596204079664698L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NoSlowMode.calcMethod_1879(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NoSlowMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NoSlowMode.calcClass_626(596204079664698L, 0L);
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

    private static MethodHandle calcMethodHandle_626(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'G' || c == 'L' || c == '\u00d4' || c == 'H') {
                field = NoSlowMode.calcField_1880(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'G' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'L' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = NoSlowMode.calcMethod_1880(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Q' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'g' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_848(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = NoSlowMode.calcMethodHandle_626(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_957(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NoSlowMode.class, "calcObject_848", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

