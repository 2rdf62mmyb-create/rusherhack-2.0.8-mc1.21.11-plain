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

public final class Mode35_2
extends Enum<Mode35_2> {
    public static final /* enum */ Mode35_2 VERTICAL;
    public static final /* enum */ Mode35_2 HORIZONTAL;
    private static final /* synthetic */ Mode35_2[] CONST_3565;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private static /* synthetic */ Mode35_2[] getMode35_2Array() {
        long l = longValue ^ 0x33BC7DCD4E26L;
        Mode35_2[] mode35_2Array = new Mode35_2[2];
        mode35_2Array[3 ^ 3] = VERTICAL;
        mode35_2Array[3 & 5] = HORIZONTAL;
        return mode35_2Array;
    }

    private Mode35_2() {
        int n2 = n;
        Mode35_2 mode35_2 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-736612479282316984L, 3273103430705792313L, MethodHandles.lookup().lookupClass()).calcLong_10(243163689061897L);
        long l = longValue ^ 0x7CF0331DE036L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        Mode35_2.doVoid_976();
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
        String string = "U\u0088<\u00a9R\u00ef\u0003G\u00fb\u00a2\u00b5\u0012\u0081\u001d\u0018c\u0010go\u00136m@\u008a\r\u00a4\u00e4\u0086=\u00e6\u008f\u00d2+";
        int n2 = "U\u0088<\u00a9R\u00ef\u0003G\u00fb\u00a2\u00b5\u0012\u0081\u001d\u0018c\u0010go\u00136m@\u008a\r\u00a4\u00e4\u0086=\u00e6\u008f\u00d2+".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Mode35_2.calcString_986(byArray3).intern();
            if ((n4 += n3) >= n2) {
                VERTICAL = new Mode35_2();
                HORIZONTAL = new Mode35_2();
                CONST_3565 = Mode35_2.getMode35_2Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Mode35_2[] values() {
        long l = longValue ^ 0xEFBE828D132L;
        return (Mode35_2[])CONST_3565.clone();
    }

    public static Mode35_2 valueOf(String string) {
        long l = longValue ^ 0xC44E88BABFEL;
        return Enum.valueOf(Mode35_2.class, string);
    }

    private static String calcString_986(byte[] byArray) {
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

    private static int calcInt_1215(long l, long l2) {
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
            case 0 -> 10;
            case 1 -> 50;
            case 2 -> 60;
            case 3 -> 59;
            case 4 -> 3;
            case 5 -> 30;
            case 6 -> 1;
            case 7 -> 5;
            case 8 -> 4;
            case 9 -> 13;
            case 10 -> 12;
            case 11 -> 2;
            case 12 -> 45;
            case 13 -> 17;
            case 14 -> 37;
            case 15 -> 58;
            case 16 -> 51;
            case 17 -> 9;
            case 18 -> 62;
            case 19 -> 7;
            case 20 -> 19;
            case 21 -> 56;
            case 22 -> 25;
            case 23 -> 27;
            case 24 -> 24;
            case 25 -> 28;
            case 26 -> 49;
            case 27 -> 33;
            case 28 -> 44;
            case 29 -> 38;
            case 30 -> 54;
            case 31 -> 36;
            case 32 -> 41;
            case 33 -> 29;
            case 34 -> 22;
            case 35 -> 52;
            case 36 -> 47;
            case 37 -> 6;
            case 38 -> 63;
            case 39 -> 26;
            case 40 -> 11;
            case 41 -> 32;
            case 42 -> 34;
            case 43 -> 8;
            case 44 -> 46;
            case 45 -> 16;
            case 46 -> 53;
            case 47 -> 61;
            case 48 -> 21;
            case 49 -> 57;
            case 50 -> 23;
            case 51 -> 39;
            case 52 -> 42;
            case 53 -> 20;
            case 54 -> 43;
            case 55 -> 14;
            case 56 -> 31;
            case 57 -> 48;
            case 58 -> 0;
            case 59 -> 40;
            case 60 -> 15;
            case 61 -> 35;
            case 62 -> 18;
            default -> 55;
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
        Mode35_2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_976() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0004Y\u001f:l>\u0018C\u001dfv*\b@Vwr\"\u000eE\f:w&\u001bGV\u04c3";
        objectArray[1] = "j/e\u0019\u0011yC\u0016y\u0003\u0013%Y\u0002i\u0000X4]\no\u0005\u0002yX\u000ez\u0007X\u0480\n";
        objectArray[2] = "K7MujYW-O)pMG.\u00048tEA+^uy\\MkX>vHA7\u0004\t}B@ X\u0018wBP R/";
        objectArray[3] = ".b@\u0007sF%mQH\u000e^6jX\u0001";
        objectArray[4] = "+H\u0015n=\u000f7R\u00172'\u001b'Q\\##\u0013!T\u0006n&\u00174V\\\u03e9";
        objectArray[5] = "Y\u0015Z78\u0006p,F-:Zj8V.qKn0P++\u0006k4E)q\u04ff9";
        objectArray[6] = "\u0006Wi\n\u0007z\rXxElx\u0019[";
        objectArray[7] = "h&oy_\u001cc)~62\u001cc4j";
        objectArray[8] = "t_\u0007<Z-\u007fP\u0016s;#t[\u0012)";
        objectArray[9] = "xpjzCM9sc?8\u0000A-81\u0001R>~g}J,{*uxFS(u938";
        objectArray[10] = "rX[53.o\u0013\u001e^\u0539Q-B\u000bb;>j_].I";
        objectArray[11] = "o\u00129V#lrY|=\u0007^Q5Fv\u0010W\u000b\r|\u00032it\u00107F";
        objectArray[12] = ">\u0010\u0005;%U|\u001b\u001asNRk\u000e\u0017o\tB\u0002V\u0017}q\u0010h\u0015\u0011ms,8W\u001a;0Sk\bVpN\u0010x\u0005Si7Rs\u001a\u001b\u0002";
        objectArray[13] = ">Ym\u000f?\u0017:\u001dw\u001b\u00028\u0005]+\u0005;\u001bz\u000etIpe?ZfL|\u001al\u0005*\u0007\u0002";
        objectArray[14] = "z)-Z\u0003Ggbh1\u04698%3}\r\u000bWb.+A";
        Object[] objectArray2 = objectArray;
        objectArray[15] = " uKDpD=>\u000e/J|\u001eO'hLg\rJuKq\u0005/t\nV:@";
    }

    private static Class calcClass_876(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode35_2.calcInt_1215(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode35_2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2628(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2629(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2630(long l, long l2) {
        int n = Mode35_2.calcInt_1215(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode35_2.calcClass_876(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode35_2.calcClass_876(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode35_2.calcField_2628(clazz3, string2, clazz2)) != null) {
                    Mode35_2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode35_2.calcField_2629(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode35_2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode35_2.calcClass_876(612445399284547L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2628(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2629(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2630(long l, long l2) {
        int n = Mode35_2.calcInt_1215(l, l2);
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
                clazz3 = Mode35_2.calcClass_876(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode35_2.calcClass_876(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode35_2.calcMethod_2628(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode35_2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode35_2.calcClass_876(612445399284547L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode35_2.calcMethod_2629(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode35_2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode35_2.calcClass_876(612445399284547L, 0L);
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

    private static MethodHandle calcMethodHandle_876(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 't' || c == 'B' || c == 'b' || c == '\u00d1') {
                field = Mode35_2.calcField_2630(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'B' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'b' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode35_2.calcMethod_2630(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1222(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode35_2.calcMethodHandle_876(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1393(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode35_2.class, "calcObject_1222", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

