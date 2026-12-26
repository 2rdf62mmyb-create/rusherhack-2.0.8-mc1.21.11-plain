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

public final class BossStackMode
extends Enum<BossStackMode> {
    public static final /* enum */ BossStackMode HIDE;
    public static final /* enum */ BossStackMode STACK;
    private static final /* synthetic */ BossStackMode[] CONST_2574;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static BossStackMode valueOf(String string) {
        long l = longValue ^ 0xFD8EA4577B6L;
        return Enum.valueOf(BossStackMode.class, string);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-1641611378690868150L, -5836306461101907906L, MethodHandles.lookup().lookupClass()).calcLong_10(245378667912543L);
        long l = longValue ^ 0x66B2929E2E26L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        BossStackMode.doVoid_702();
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
        String string = "n\u00ca\u008f\u0089\u00f3\u00ca\f?\bo\u00d2*\u00daM%\u00c07";
        int n2 = "n\u00ca\u008f\u0089\u00f3\u00ca\f?\bo\u00d2*\u00daM%\u00c07".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = BossStackMode.calcString_634(byArray3).intern();
            if ((n4 += n3) >= n2) {
                STACK = new BossStackMode();
                HIDE = new BossStackMode();
                CONST_2574 = BossStackMode.getBossStackModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private BossStackMode() {
        int n2 = n;
        BossStackMode bossStackMode = this;
    }

    public static BossStackMode[] values() {
        long l = longValue ^ 0x1FB45DEA56DAL;
        return (BossStackMode[])CONST_2574.clone();
    }

    private static /* synthetic */ BossStackMode[] getBossStackModeArray() {
        long l = longValue ^ 0x66D98DD36040L;
        BossStackMode[] bossStackModeArray = new BossStackMode[2];
        bossStackModeArray[3 >> 2] = STACK;
        bossStackModeArray[3 >> 1] = HIDE;
        return bossStackModeArray;
    }

    private static String calcString_634(byte[] byArray) {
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

    private static int calcInt_842(long l, long l2) {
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
            case 1 -> 60;
            case 2 -> 21;
            case 3 -> 6;
            case 4 -> 28;
            case 5 -> 37;
            case 6 -> 20;
            case 7 -> 47;
            case 8 -> 29;
            case 9 -> 30;
            case 10 -> 33;
            case 11 -> 52;
            case 12 -> 61;
            case 13 -> 0;
            case 14 -> 7;
            case 15 -> 46;
            case 16 -> 43;
            case 17 -> 50;
            case 18 -> 36;
            case 19 -> 8;
            case 20 -> 40;
            case 21 -> 32;
            case 22 -> 51;
            case 23 -> 42;
            case 24 -> 22;
            case 25 -> 12;
            case 26 -> 16;
            case 27 -> 63;
            case 28 -> 45;
            case 29 -> 48;
            case 30 -> 17;
            case 31 -> 62;
            case 32 -> 15;
            case 33 -> 3;
            case 34 -> 9;
            case 35 -> 2;
            case 36 -> 11;
            case 37 -> 13;
            case 38 -> 27;
            case 39 -> 53;
            case 40 -> 59;
            case 41 -> 10;
            case 42 -> 26;
            case 43 -> 39;
            case 44 -> 1;
            case 45 -> 24;
            case 46 -> 55;
            case 47 -> 5;
            case 48 -> 44;
            case 49 -> 4;
            case 50 -> 35;
            case 51 -> 57;
            case 52 -> 54;
            case 53 -> 23;
            case 54 -> 19;
            case 55 -> 18;
            case 56 -> 25;
            case 57 -> 49;
            case 58 -> 31;
            case 59 -> 14;
            case 60 -> 58;
            case 61 -> 41;
            case 62 -> 56;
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
        BossStackMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_702() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "p\u0017\u001fRFrl\r\u001d\u000e\\f|\u000eV\u001fXnz\u000b\fR]jo\tV\u02f5";
        objectArray[1] = "=\u001eaWF4\u0014'}MDh\u000e3mN\u000fy\n;kKU4\u000f?~I\u000f\u0293]";
        objectArray[2] = "\u000f4\u001c~jj\u0004;\r1\u0001h\u00108";
        objectArray[3] = ")!\u001c]Pp\".\r\u0012=p\"3\u0019";
        objectArray[4] = "h<_NHVc3N\u00015Np4GH";
        objectArray[5] = "_\u001f8W?ov&$M=3l24Nv\"h:2K,om>'Iv\u02c8?";
        objectArray[6] = "wvkAqdkli\u001dkp{o\"\fox}jxAj|hh\"\u03c6";
        objectArray[7] = "F_I*F`ZEKv\\tJF\u0000g[gL\u0003[p]yZ\u0003ce@}|YGhG";
        objectArray[8] = "f\u000b!\u000227m\u00040MS9f\u000f4\u0017";
        objectArray[9] = "^6\\<0NL'#\u0518\n\u0014Y6G~g^\u001b7A\u0006";
        objectArray[10] = "|S:TB\u0007nBE5$/LqE\u0015\u0019\u0019=\b$\u0007\b";
        objectArray[11] = "\nz?f]I\u0018k@\u02c1g\u0013\rz$$\nYO{\"";
        objectArray[12] = "](\u0012\u0011CP\n?\u000f\u0010<M\r#\u0017\r{]d}\u0005\u000e^R\r+\u0007\n\r3_)\u0013\u001cRB\u0006!Z\u0007<\n\u000b?\u001b\u001f_]\u001c\"\u001a`";
        objectArray[13] = "W\u000e1\u001eO\u007fE\u001fNd4Rao5E\n$\u0016\u000e'T";
        objectArray[14] = "WF\nw FW\u0000\u0005hB k\u0004\u0005m>\u0013\u001a]\r$%}PQ\u0012h,\f\tY[sB";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "Cg\u001b\u0017=\u0012\u000f=CZLO~6O\u00130\r\u000foGZ+cEcX\u0016\"\u0012\u001ck\u0011\rL";
    }

    private static Class calcClass_620(long l, long l2) {
        Class<?> clazz = null;
        int n = BossStackMode.calcInt_842(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BossStackMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1860(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1861(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1862(long l, long l2) {
        int n = BossStackMode.calcInt_842(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BossStackMode.calcClass_620(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BossStackMode.calcClass_620(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BossStackMode.calcField_1860(clazz3, string2, clazz2)) != null) {
                    BossStackMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BossStackMode.calcField_1861(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BossStackMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BossStackMode.calcClass_620(620565513162331L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1860(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1861(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1862(long l, long l2) {
        int n = BossStackMode.calcInt_842(l, l2);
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
                clazz3 = BossStackMode.calcClass_620(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BossStackMode.calcClass_620(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BossStackMode.calcMethod_1860(clazz, string, clazz2, n2, classArray2)) != null) {
                        BossStackMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BossStackMode.calcClass_620(620565513162331L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BossStackMode.calcMethod_1861(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BossStackMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BossStackMode.calcClass_620(620565513162331L, 0L);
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

    private static MethodHandle calcMethodHandle_620(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f4' || c == 'X' || c == '\u00de' || c == 'F') {
                field = BossStackMode.calcField_1862(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'X' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00de' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BossStackMode.calcMethod_1862(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Q' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_841(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BossStackMode.calcMethodHandle_620(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_950(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BossStackMode.class, "calcObject_841", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

