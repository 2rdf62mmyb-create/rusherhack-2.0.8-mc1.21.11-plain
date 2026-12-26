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

public final class AUTOMACROMode
extends Enum<AUTOMACROMode> {
    public static final /* enum */ AUTOMACROMode AUTO;
    public static final /* enum */ AUTOMACROMode MACRO;
    private static final /* synthetic */ AUTOMACROMode[] CONST_2100;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private AUTOMACROMode() {
        int n2 = n;
        AUTOMACROMode aUTOMACROMode = this;
    }

    private static /* synthetic */ AUTOMACROMode[] getAUTOMACROModeArray() {
        long l = longValue ^ 0x4D9CCB1BB7BBL;
        AUTOMACROMode[] aUTOMACROModeArray = new AUTOMACROMode[2];
        aUTOMACROModeArray[3 >> 2] = MACRO;
        aUTOMACROModeArray[2 ^ 3] = AUTO;
        return aUTOMACROModeArray;
    }

    public static AUTOMACROMode[] values() {
        long l = longValue ^ 0x3368390F81ABL;
        return (AUTOMACROMode[])CONST_2100.clone();
    }

    public static AUTOMACROMode valueOf(String string) {
        long l = longValue ^ 0x12132FFC4885L;
        return Enum.valueOf(AUTOMACROMode.class, string);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-7486853328052751707L, 8691899025766665698L, MethodHandles.lookup().lookupClass()).calcLong_10(106369242604598L);
        long l = longValue ^ 0x4F67C2A19290L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        AUTOMACROMode.doVoid_583();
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
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00e6F\u0097\u00b8\u00fd\u00fa\b\u0091\b\u00f5E9\u00b4\u00cb \u00c8\u009d";
        int n2 = "\u00e6F\u0097\u00b8\u00fd\u00fa\b\u0091\b\u00f5E9\u00b4\u00cb \u00c8\u009d".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = AUTOMACROMode.calcString_476(byArray3).intern();
            if ((n4 += n3) >= n2) {
                MACRO = new AUTOMACROMode();
                AUTO = new AUTOMACROMode();
                CONST_2100 = AUTOMACROMode.getAUTOMACROModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_476(byte[] byArray) {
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

    private static int calcInt_682(long l, long l2) {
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
            case 0 -> 19;
            case 1 -> 14;
            case 2 -> 7;
            case 3 -> 42;
            case 4 -> 29;
            case 5 -> 46;
            case 6 -> 50;
            case 7 -> 37;
            case 8 -> 28;
            case 9 -> 31;
            case 10 -> 62;
            case 11 -> 39;
            case 12 -> 15;
            case 13 -> 51;
            case 14 -> 27;
            case 15 -> 53;
            case 16 -> 56;
            case 17 -> 40;
            case 18 -> 32;
            case 19 -> 43;
            case 20 -> 57;
            case 21 -> 59;
            case 22 -> 54;
            case 23 -> 0;
            case 24 -> 11;
            case 25 -> 49;
            case 26 -> 21;
            case 27 -> 2;
            case 28 -> 58;
            case 29 -> 17;
            case 30 -> 9;
            case 31 -> 36;
            case 32 -> 52;
            case 33 -> 1;
            case 34 -> 61;
            case 35 -> 48;
            case 36 -> 5;
            case 37 -> 4;
            case 38 -> 38;
            case 39 -> 22;
            case 40 -> 6;
            case 41 -> 18;
            case 42 -> 13;
            case 43 -> 35;
            case 44 -> 60;
            case 45 -> 30;
            case 46 -> 41;
            case 47 -> 20;
            case 48 -> 45;
            case 49 -> 44;
            case 50 -> 55;
            case 51 -> 47;
            case 52 -> 12;
            case 53 -> 3;
            case 54 -> 26;
            case 55 -> 16;
            case 56 -> 8;
            case 57 -> 25;
            case 58 -> 24;
            case 59 -> 23;
            case 60 -> 10;
            case 61 -> 33;
            case 62 -> 63;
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
        AUTOMACROMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_583() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0011y\u000bUR6\rc\t\tH\"\u001d`B\u0018L*\u001be\u0018UI.\u000egB\u0191";
        objectArray[1] = "VAPa c\u007fxL{\"?el\\xi.adZ}3cd`O\u007fi\u01a76";
        objectArray[2] = "\tGW76C\u0015]Uk,W\u0005^\u001ez(_\u0003[D7-[\u0016Y\u001ek!X\u0002PB7\u015d";
        objectArray[3] = "\u0001\u0005T4@f\n\nE{=~\u0019\rL2";
        objectArray[4] = "m\u007f\u001eLHQDF\u0002VJ\r^R\u0012U\u0001\u001cZZ\u0014P[Q_^\u0001R\u0001\u0195\r";
        objectArray[5] = "\u0014@R@\"\u001f\bZP\u001c8\u000b\u0018Y\u001b\r?\u0018\u001e\u001cP\u00185\u0004\u000f\u001cF\u001b2\u0019\u0018@\\\f5D(GW\u001d3\u0018\u0012PP\u001c\u0012\u000b\bW";
        objectArray[6] = "d\u001a\tw;\\o\u0015\u00188P^{\u0016";
        objectArray[7] = "\u0005u\u0017gg\u0015\u000ez\u0006(\n\u0015\u000eg\u0012";
        objectArray[8] = "\u0002#\t\u0010?\u0004\t,\u0018_^\n\u0002'\u001c\u0005";
        objectArray[9] = ".v4*1|zr%GKY\u0000\u0010\u000fGk,7'w+?(&";
        objectArray[10] = "|f\u0010\fo|4}\tE\u0004\u04a0E9]@}7#m\u001c\u0003hE\u007f<\u001eEv#+}]P\u0004";
        objectArray[11] = "o(c<K#;,rQ\u040dO0i!h\r?t/`-";
        objectArray[12] = "jO)V~z0\t7H\u0005a?W;^BqV\u000e'\fl :K$\n:\u001fl\f:Jwy8My_\u0005#*\\#H`ylB=3";
        objectArray[13] = "F\u0014/J2w\u0012\u0010>'DF\u007foSB1gN\u0017?\u00165v";
        objectArray[14] = "e\u0012;+|c1\u0016*F\u0166\u000f:Sy\u007f:\u007f~\u00158:C";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "i\u0011xMyghL1E\u0004:RJ?T}d4\u001e~\u0017h\u0016hO|Qvp<\u000e?D\u0004";
    }

    private static Class calcClass_514(long l, long l2) {
        Class<?> clazz = null;
        int n = AUTOMACROMode.calcInt_682(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AUTOMACROMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1542(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1543(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1544(long l, long l2) {
        int n = AUTOMACROMode.calcInt_682(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = AUTOMACROMode.calcClass_514(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AUTOMACROMode.calcClass_514(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AUTOMACROMode.calcField_1542(clazz3, string2, clazz2)) != null) {
                    AUTOMACROMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AUTOMACROMode.calcField_1543(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AUTOMACROMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AUTOMACROMode.calcClass_514(629949137003293L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1542(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1543(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1544(long l, long l2) {
        int n = AUTOMACROMode.calcInt_682(l, l2);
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
                clazz3 = AUTOMACROMode.calcClass_514(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AUTOMACROMode.calcClass_514(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AUTOMACROMode.calcMethod_1542(clazz, string, clazz2, n2, classArray2)) != null) {
                        AUTOMACROMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AUTOMACROMode.calcClass_514(629949137003293L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AUTOMACROMode.calcMethod_1543(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AUTOMACROMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AUTOMACROMode.calcClass_514(629949137003293L, 0L);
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

    private static MethodHandle calcMethodHandle_514(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'L' || c == '\u00ec' || c == '\u00c3' || c == 'N') {
                field = AUTOMACROMode.calcField_1544(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'L' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ec' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AUTOMACROMode.calcMethod_1544(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'n' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_682(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AUTOMACROMode.calcMethodHandle_514(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_765(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AUTOMACROMode.class, "calcObject_682", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

