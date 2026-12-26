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

public final class PhaseMode
extends Enum<PhaseMode> {
    public static final /* enum */ PhaseMode VANILLA;
    public static final /* enum */ PhaseMode PEARL;
    public static final /* enum */ PhaseMode DOOR;
    private static final /* synthetic */ PhaseMode[] CONST_1020;
    public static final /* enum */ PhaseMode SAND;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private static /* synthetic */ PhaseMode[] getPhaseModeArray() {
        long l = longValue ^ 0xD950CEB1CEBL;
        PhaseMode[] phaseModeArray = new PhaseMode[4];
        phaseModeArray[5 >> 3] = SAND;
        phaseModeArray[5 >> 2] = DOOR;
        phaseModeArray[2] = VANILLA;
        phaseModeArray[3] = PEARL;
        return phaseModeArray;
    }

    public static PhaseMode[] values() {
        long l = longValue ^ 0x7A223ECDD5C6L;
        return (PhaseMode[])CONST_1020.clone();
    }

    public static PhaseMode valueOf(String string) {
        long l = longValue ^ 0x7A5472C9130CL;
        return Enum.valueOf(PhaseMode.class, string);
    }

    private PhaseMode() {
        int n2 = n;
        PhaseMode phaseMode = this;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                PhaseMode.longValue = VectorUtil.calcUtil3_2(742902979460348641L, 6887240010008437419L, MethodHandles.lookup().lookupClass()).calcLong_10(216783045818267L);
                var9 = PhaseMode.longValue ^ 12030273367119L;
                PhaseMode.listOfObject = new Object[18];
                PhaseMode.listOfString = new String[18];
                PhaseMode.doVoid_352();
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
                var5_5 = "\u00a8G\u00ea\u0017V\u008b(\u00fc\b, \u0098:\u0019\u00c2#\u0098";
                var7_6 = "\u00a8G\u00ea\u0017V\u008b(\u00fc\b, \u0098:\u0019\u00c2#\u0098".length();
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
                    var0_3[var6_4++] = PhaseMode.calcString_218(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "_\u00b7\u00dd\u001bLv M\b\u00a9\u00f0\u0084\u0094H6\u00c7z";
                    var7_6 = "_\u00b7\u00dd\u001bLv M\b\u00a9\u00f0\u0084\u0094H6\u00c7z".length();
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
                    var0_3[var6_4++] = PhaseMode.calcString_218(var8_9).intern();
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
        PhaseMode.SAND = new PhaseMode();
        PhaseMode.DOOR = new PhaseMode();
        PhaseMode.VANILLA = new PhaseMode();
        PhaseMode.PEARL = new PhaseMode();
        PhaseMode.CONST_1020 = PhaseMode.getPhaseModeArray();
    }

    private static String calcString_218(byte[] byArray) {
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

    private static int calcInt_363(long l, long l2) {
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
            case 0 -> 51;
            case 1 -> 3;
            case 2 -> 10;
            case 3 -> 33;
            case 4 -> 41;
            case 5 -> 31;
            case 6 -> 63;
            case 7 -> 55;
            case 8 -> 13;
            case 9 -> 59;
            case 10 -> 21;
            case 11 -> 60;
            case 12 -> 2;
            case 13 -> 11;
            case 14 -> 32;
            case 15 -> 54;
            case 16 -> 56;
            case 17 -> 1;
            case 18 -> 34;
            case 19 -> 6;
            case 20 -> 47;
            case 21 -> 30;
            case 22 -> 50;
            case 23 -> 44;
            case 24 -> 39;
            case 25 -> 26;
            case 26 -> 17;
            case 27 -> 27;
            case 28 -> 5;
            case 29 -> 61;
            case 30 -> 53;
            case 31 -> 62;
            case 32 -> 46;
            case 33 -> 37;
            case 34 -> 38;
            case 35 -> 4;
            case 36 -> 20;
            case 37 -> 42;
            case 38 -> 9;
            case 39 -> 0;
            case 40 -> 28;
            case 41 -> 40;
            case 42 -> 36;
            case 43 -> 48;
            case 44 -> 16;
            case 45 -> 29;
            case 46 -> 18;
            case 47 -> 7;
            case 48 -> 23;
            case 49 -> 45;
            case 50 -> 58;
            case 51 -> 35;
            case 52 -> 43;
            case 53 -> 57;
            case 54 -> 19;
            case 55 -> 8;
            case 56 -> 25;
            case 57 -> 15;
            case 58 -> 24;
            case 59 -> 22;
            case 60 -> 14;
            case 61 -> 49;
            case 62 -> 12;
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
        PhaseMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_352() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "x\fyb\u0017\u0016s\u0003h-|\u0014g\u0000";
        objectArray[1] = "\n^g\u0018\u0002R\u0001QvWoR\u0001Lb";
        objectArray[2] = "5Et\u0011\u001dm>Je^`u-Ml\u0017";
        objectArray[3] = "q$v\u0018\u001cNm>tD\u0006Z}=?U\u0001I{xrY\u0003V\u007f8u\u0018\u000bC}3aB\u0007Tp%?r\u0007Hn7eU\u0006~f5tF\u001aRq8";
        objectArray[4] = "\f7:\fFN\u0010-8P\\Z\u0000.sAXR\u0006+)\f\u03f0";
        objectArray[5] = "|6\u001d^@\u0007`,\u001f\u0002Z\u0013p/T\u0013^\u001bv*\u000e^[\u001fc(T\u00da";
        objectArray[6] = "fk\u001dt\u0004yOR\u0001n\u0006%UF\u0011mM4QN\u0017h\u0017yTJ\u0002jM\u00fd\u0006";
        objectArray[7] = "-f\u0015H/#\u0004_\tR-\u007f\u001eK\u0019Qfn\u001aC\u001fT<#\u001fG\nVf\u00a7M";
        objectArray[8] = "TYDS\u0007{_VU\u001cfuT]QF";
        objectArray[9] = "\u0004xA>[\u001fG2\u0014'11\u007f\u0004u]\rFV E?N\f\u00039";
        objectArray[10] = "`y*-t\b#3\u007f4\u001e4\u0015\u0004\u0005\nZ#\\~\u007f }\u0000>=5ud";
        objectArray[11] = "Qtr\u0011E|\u0005'p`@uPgx'P\u001c\rp,\tA&\f d\n>%Y#eQXn^|.`[rSkn\u0000\u000f!Q\u001a";
        objectArray[12] = "Axn\u0013$B\u00022;\nNx0\nZ4N\u001cF-c\u001a,_\fxz";
        objectArray[13] = "dh\f\u0011X\u0007'\"Y\b2\u0177XnX\u0000Y\u0017\",Y\u0013_";
        objectArray[14] = "q!\u0015\u001bTi+i\u0018\u00001\u02e7J!\u001a@A:,j\u001d\u001f\n\u000bsuN\t\u0000m8r\u0011B1";
        objectArray[15] = "@w%m'P\u0001\"/+\u001a@z~\"kj]\u001c5%4!lC*v\"+\n\b-)i\u001a";
        objectArray[16] = "A?jO\u0002i\u0002u?Vh\u0498}9>^\u0003y\u0007{?M\u0005\u000b";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "v`Ju\u0001>5*\u001flk\u0007\u0003\u001dh\u0016Wg$8Nt\u0014-q!";
    }

    private static Class calcClass_315(long l, long l2) {
        Class<?> clazz = null;
        int n = PhaseMode.calcInt_363(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PhaseMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_945(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_946(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_947(long l, long l2) {
        int n = PhaseMode.calcInt_363(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = PhaseMode.calcClass_315(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PhaseMode.calcClass_315(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PhaseMode.calcField_945(clazz3, string2, clazz2)) != null) {
                    PhaseMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PhaseMode.calcField_946(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PhaseMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PhaseMode.calcClass_315(566861539929674L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_945(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_946(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_947(long l, long l2) {
        int n = PhaseMode.calcInt_363(l, l2);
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
                clazz3 = PhaseMode.calcClass_315(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PhaseMode.calcClass_315(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PhaseMode.calcMethod_945(clazz, string, clazz2, n2, classArray2)) != null) {
                        PhaseMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PhaseMode.calcClass_315(566861539929674L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PhaseMode.calcMethod_946(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PhaseMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PhaseMode.calcClass_315(566861539929674L, 0L);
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

    private static MethodHandle calcMethodHandle_315(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e6' || c == '\u00d1' || c == 'e' || c == 'Z') {
                field = PhaseMode.calcField_947(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PhaseMode.calcMethod_947(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ca' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_389(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PhaseMode.calcMethodHandle_315(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_412(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PhaseMode.class, "calcObject_389", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

