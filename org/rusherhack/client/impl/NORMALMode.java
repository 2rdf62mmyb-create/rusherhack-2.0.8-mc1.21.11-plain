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

public final class NORMALMode
extends Enum<NORMALMode> {
    private static final /* synthetic */ NORMALMode[] CONST_2145;
    public static final /* enum */ NORMALMode UPPER_CASE;
    public static final /* enum */ NORMALMode NORMAL;
    public static final /* enum */ NORMALMode LOWER_CASE;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private NORMALMode() {
        int n2 = n;
        NORMALMode nORMALMode = this;
    }

    public static NORMALMode valueOf(String string) {
        long l = longValue ^ 0x362081CE2F5CL;
        return Enum.valueOf(NORMALMode.class, string);
    }

    public static NORMALMode[] values() {
        long l = longValue ^ 0x1F776DE9F7E0L;
        return (NORMALMode[])CONST_2145.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(6482837655902301451L, 771869696232634613L, MethodHandles.lookup().lookupClass()).calcLong_10(180432408568495L);
        long l = longValue ^ 0x35EB9F2D696CL;
        listOfObject = new Object[17];
        listOfString = new String[17];
        NORMALMode.doVoid_593();
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u00ce2\u00d6,3\u00036\u00cc\u008d~\u00c5V\u00fa=\u00e8\n\b$c\u00ca\u0085\u009d\"\u00c5\u008b\u0010\u00ed\u00b4\u0005\u00cf\u009c\u00fb{\u00e9\u00b7\u0013\u00b0\u00ce\u00a2\u0096\u0099\u00dd";
        int n2 = "\u00ce2\u00d6,3\u00036\u00cc\u008d~\u00c5V\u00fa=\u00e8\n\b$c\u00ca\u0085\u009d\"\u00c5\u008b\u0010\u00ed\u00b4\u0005\u00cf\u009c\u00fb{\u00e9\u00b7\u0013\u00b0\u00ce\u00a2\u0096\u0099\u00dd".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = NORMALMode.calcString_487(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new NORMALMode();
                LOWER_CASE = new NORMALMode();
                UPPER_CASE = new NORMALMode();
                CONST_2145 = NORMALMode.getNORMALModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ NORMALMode[] getNORMALModeArray() {
        long l = longValue ^ 0x565887BFF850L;
        NORMALMode[] nORMALModeArray = new NORMALMode[3];
        nORMALModeArray[3 & 4] = NORMAL;
        nORMALModeArray[3 >> 1] = LOWER_CASE;
        nORMALModeArray[2] = UPPER_CASE;
        return nORMALModeArray;
    }

    private static String calcString_487(byte[] byArray) {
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

    private static int calcInt_700(long l, long l2) {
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
            case 0 -> 38;
            case 1 -> 27;
            case 2 -> 63;
            case 3 -> 49;
            case 4 -> 14;
            case 5 -> 40;
            case 6 -> 20;
            case 7 -> 18;
            case 8 -> 28;
            case 9 -> 16;
            case 10 -> 57;
            case 11 -> 5;
            case 12 -> 35;
            case 13 -> 58;
            case 14 -> 3;
            case 15 -> 45;
            case 16 -> 41;
            case 17 -> 9;
            case 18 -> 46;
            case 19 -> 34;
            case 20 -> 37;
            case 21 -> 62;
            case 22 -> 36;
            case 23 -> 12;
            case 24 -> 43;
            case 25 -> 29;
            case 26 -> 32;
            case 27 -> 50;
            case 28 -> 55;
            case 29 -> 53;
            case 30 -> 25;
            case 31 -> 26;
            case 32 -> 15;
            case 33 -> 24;
            case 34 -> 6;
            case 35 -> 22;
            case 36 -> 7;
            case 37 -> 30;
            case 38 -> 17;
            case 39 -> 8;
            case 40 -> 31;
            case 41 -> 13;
            case 42 -> 11;
            case 43 -> 48;
            case 44 -> 2;
            case 45 -> 33;
            case 46 -> 44;
            case 47 -> 42;
            case 48 -> 52;
            case 49 -> 10;
            case 50 -> 21;
            case 51 -> 51;
            case 52 -> 0;
            case 53 -> 61;
            case 54 -> 39;
            case 55 -> 1;
            case 56 -> 4;
            case 57 -> 54;
            case 58 -> 47;
            case 59 -> 60;
            case 60 -> 59;
            case 61 -> 23;
            case 62 -> 19;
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
        NORMALMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_593() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "{8_ C>p7No(<d4";
        objectArray[1] = "\r\u0016!r\u007fW\u0006\u00190=\u0012W\u0006\u0004$";
        objectArray[2] = "]HK\u000b9\u0000VGZDD\u0018E@S\r";
        objectArray[3] = "\u0001\u001b\u0001\f:j\u001d\u0001\u0003P ~\r\u0002HA$v\u000b\u0007\u0012\f!r\u001e\u0005H\u01da";
        objectArray[4] = "_\u0018!\u001aM\u0019v!=\u0000OEl5-\u0003\u0004Th=+\u0006^\u0019m9>\u0004\u0004\u01cf?";
        objectArray[5] = ")$<0\u0000a5>>l\u001au%=u}\u001e}#8/0\u0013d/x.j\u001bx5x4|\u0018q%\"(0\"x'/>l?q5%:y\u0017";
        objectArray[6] = "|\b3]OZ`\u00121\u0001UNp\u0011z\u0010R]vT7\u001cPBr\u00140]\\]t\u000f9\u0016S[=) \u0001TAt95\u0003IZa\u001f";
        objectArray[7] = ">?r\u0019f/\u0017\u0006n\u0003ds\r\u0012~\u0000/b\t\u001ax\u0005u/\f\u001em\u0007/\u01f9^";
        objectArray[8] = "#\u0014P\u00134j(\u001bA\\Ud#\u0010E\u0006";
        objectArray[9] = "-y'-N0xsb<?LPB\u0018\u0014{\n-y'-N0xsb<";
        objectArray[10] = "\u001c\u0006(`T~\u001f@4]Xm\u001dA9\u001aH\u0004@\fl'Km\u0014A0 &=\u0004U=<Vo\u0018S2]C>\u0005\u0001&'@x\u0019<";
        objectArray[11] = "BS:>\u0006<\u001f@1~h+~\u0007}o\u0001f\u000eUai\u000e\u0007GCio\tw\u0015_o`h";
        objectArray[12] = "g\u001c\u0003dT^2\u0016Fu% \u001a\"4Nr/\u0014&4\u0014\u001f\u0005'\r\b.J\u000fb\u001c";
        objectArray[13] = "-T\u0016?J|x^S.;\u027d\u0017\b\f0\u0006>pKV!\\";
        objectArray[14] = "E:3Yh\u0000\u00100vH\u0019\u0488\u007ff)V$B\u0018%sG~:";
        objectArray[15] = "|\u0002sMFO&O\u007fI>\u0005GIdYWH7\u001bx_X)~\rpY_Y,\u0011vV>";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "4_tWnIaU1F\u001f.VfC}H8GeC'%\u0012tN\u007f\u001dp\u00181_";
    }

    private static Class calcClass_522(long l, long l2) {
        Class<?> clazz = null;
        int n = NORMALMode.calcInt_700(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            NORMALMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1566(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1567(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1568(long l, long l2) {
        int n = NORMALMode.calcInt_700(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = NORMALMode.calcClass_522(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NORMALMode.calcClass_522(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NORMALMode.calcField_1566(clazz3, string2, clazz2)) != null) {
                    NORMALMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NORMALMode.calcField_1567(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NORMALMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NORMALMode.calcClass_522(583532351067156L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1566(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1567(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1568(long l, long l2) {
        int n = NORMALMode.calcInt_700(l, l2);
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
                clazz3 = NORMALMode.calcClass_522(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NORMALMode.calcClass_522(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NORMALMode.calcMethod_1566(clazz, string, clazz2, n2, classArray2)) != null) {
                        NORMALMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NORMALMode.calcClass_522(583532351067156L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NORMALMode.calcMethod_1567(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NORMALMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NORMALMode.calcClass_522(583532351067156L, 0L);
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

    private static MethodHandle calcMethodHandle_522(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e5' || c == 'G' || c == '\u00cc' || c == 'S') {
                field = NORMALMode.calcField_1568(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'G' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = NORMALMode.calcMethod_1568(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'f' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_694(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = NORMALMode.calcMethodHandle_522(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_781(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NORMALMode.class, "calcObject_694", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

