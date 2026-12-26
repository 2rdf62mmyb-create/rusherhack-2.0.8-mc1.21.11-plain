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

public final class STATICDYNAMICMode
extends Enum<STATICDYNAMICMode> {
    public static final /* enum */ STATICDYNAMICMode STATIC;
    public static final /* enum */ STATICDYNAMICMode DYNAMIC;
    private static final /* synthetic */ STATICDYNAMICMode[] CONST_1417;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static STATICDYNAMICMode valueOf(String string) {
        long l = longValue ^ 0x76D46E67AFF0L;
        return Enum.valueOf(STATICDYNAMICMode.class, string);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-9030596440382982582L, 8833618135146201278L, MethodHandles.lookup().lookupClass()).calcLong_10(240447902724633L);
        long l = longValue ^ 0x5CC2A1AF615DL;
        listOfObject = new Object[16];
        listOfString = new String[16];
        STATICDYNAMICMode.doVoid_461();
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
        String string = "\u0095\u0096LE\u00b3/\u00ff\u00ac\bv\u008dKx\u0007\u0017\u0017)";
        int n2 = "\u0095\u0096LE\u00b3/\u00ff\u00ac\bv\u008dKx\u0007\u0017\u0017)".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = STATICDYNAMICMode.calcString_332(byArray3).intern();
            if ((n4 += n3) >= n2) {
                DYNAMIC = new STATICDYNAMICMode();
                STATIC = new STATICDYNAMICMode();
                CONST_1417 = STATICDYNAMICMode.getSTATICDYNAMICModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ STATICDYNAMICMode[] getSTATICDYNAMICModeArray() {
        long l = longValue ^ 0x463F8CAB212DL;
        STATICDYNAMICMode[] sTATICDYNAMICModeArray = new STATICDYNAMICMode[2];
        sTATICDYNAMICModeArray[5 >> 3] = DYNAMIC;
        sTATICDYNAMICModeArray[2 ^ 3] = STATIC;
        return sTATICDYNAMICModeArray;
    }

    public static STATICDYNAMICMode[] values() {
        long l = longValue ^ 0x6BA483E9D0A4L;
        return (STATICDYNAMICMode[])CONST_1417.clone();
    }

    private STATICDYNAMICMode() {
        int n2 = n;
        STATICDYNAMICMode sTATICDYNAMICMode = this;
    }

    private static String calcString_332(byte[] byArray) {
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

    private static int calcInt_511(long l, long l2) {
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
            case 0 -> 8;
            case 1 -> 15;
            case 2 -> 11;
            case 3 -> 47;
            case 4 -> 5;
            case 5 -> 58;
            case 6 -> 21;
            case 7 -> 60;
            case 8 -> 17;
            case 9 -> 36;
            case 10 -> 38;
            case 11 -> 20;
            case 12 -> 52;
            case 13 -> 14;
            case 14 -> 33;
            case 15 -> 53;
            case 16 -> 63;
            case 17 -> 23;
            case 18 -> 3;
            case 19 -> 4;
            case 20 -> 25;
            case 21 -> 62;
            case 22 -> 2;
            case 23 -> 7;
            case 24 -> 40;
            case 25 -> 34;
            case 26 -> 35;
            case 27 -> 54;
            case 28 -> 32;
            case 29 -> 26;
            case 30 -> 44;
            case 31 -> 27;
            case 32 -> 48;
            case 33 -> 55;
            case 34 -> 61;
            case 35 -> 45;
            case 36 -> 37;
            case 37 -> 49;
            case 38 -> 30;
            case 39 -> 57;
            case 40 -> 6;
            case 41 -> 12;
            case 42 -> 28;
            case 43 -> 42;
            case 44 -> 29;
            case 45 -> 13;
            case 46 -> 19;
            case 47 -> 43;
            case 48 -> 9;
            case 49 -> 41;
            case 50 -> 31;
            case 51 -> 10;
            case 52 -> 0;
            case 53 -> 59;
            case 54 -> 51;
            case 55 -> 16;
            case 56 -> 56;
            case 57 -> 18;
            case 58 -> 22;
            case 59 -> 50;
            case 60 -> 46;
            case 61 -> 1;
            case 62 -> 24;
            default -> 39;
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
        STATICDYNAMICMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_461() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0000-\fm1U\u001c7\u000e1+A\f4E /I\n1\u001fm*M\u001f3E\u0109";
        objectArray[1] = "v>\u0015\u001a\fL}1\u0004UgNi2";
        objectArray[2] = "\\\u001fd9;;W\u0010uvV;W\ra";
        objectArray[3] = "gPc`Bcl_r/?{\u007fX{f";
        objectArray[4] = "A\u0016#3\f9h/?)\u000eer;/*Etv3)/\u001f9s7<-E\u015d!";
        objectArray[5] = "\fg*\u007fu\u0015\u0010}(#o\u0001\u0000~c2k\t\u0006{9\u007fn\r\u0013yc#b\u000e\u0007p?\u007f\u026a";
        objectArray[6] = "yg\u007fZv>e}}\u0006l*u~6\u0017k9s;{\u001bi&w{|Za3uph\u0000m$xf60m8ftl\u0017l\u000env}\u0004p\"y{";
        objectArray[7] = "-\u0000XsY[\u00049Di[\u0007\u001e-Tj\u0010\u0016\u001a%RoJ[\u001f!Gm\u0010\u013fM";
        objectArray[8] = "\u000b\u000fX@co\u0000\u0000I\u000f\u0002a\u000b\u000bMU";
        objectArray[9] = "(%d}X\u0015}caa:\u0254\u0013em<G\u001c}f5`Vq)?=qW\u001f*ga`:";
        objectArray[10] = "A^\u0010*7O\u0002\u0000\f\u0015\u039c#BH\u001apa\u0018\u0001X\u0001n";
        objectArray[11] = "L\"\u0018\u001bP\u0017\u000f|\u0004$7':\u0018!olD\u0015<_\u0018\u0000\u0007K ";
        objectArray[12] = ";h\u0001\u00174OayUCOVk`D\u0011\bF\u0002=D\u001cpU`vV\u0012)(8d\t\u0001\"F;<U\u0010O\u0011n<R\u0007(K\u007fh\u0006|";
        objectArray[13] = "w[83hL4\u0005$\f\u0523 tM2i>\u001b7])wT";
        objectArray[14] = "\tSI\u0003\u000b'J\rU<{\u001ap|t}|K\tSI\u0003\u000b'J\rU";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "l:i$D\u0014`g4;'\u0006Pfm{ZG>e5'K*j<=6JDida''";
    }

    private static Class calcClass_408(long l, long l2) {
        Class<?> clazz = null;
        int n = STATICDYNAMICMode.calcInt_511(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            STATICDYNAMICMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1224(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1225(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1226(long l, long l2) {
        int n = STATICDYNAMICMode.calcInt_511(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = STATICDYNAMICMode.calcClass_408(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = STATICDYNAMICMode.calcClass_408(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = STATICDYNAMICMode.calcField_1224(clazz3, string2, clazz2)) != null) {
                    STATICDYNAMICMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = STATICDYNAMICMode.calcField_1225(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        STATICDYNAMICMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = STATICDYNAMICMode.calcClass_408(624595517355812L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1224(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1225(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1226(long l, long l2) {
        int n = STATICDYNAMICMode.calcInt_511(l, l2);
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
                clazz3 = STATICDYNAMICMode.calcClass_408(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = STATICDYNAMICMode.calcClass_408(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = STATICDYNAMICMode.calcMethod_1224(clazz, string, clazz2, n2, classArray2)) != null) {
                        STATICDYNAMICMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = STATICDYNAMICMode.calcClass_408(624595517355812L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = STATICDYNAMICMode.calcMethod_1225(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        STATICDYNAMICMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = STATICDYNAMICMode.calcClass_408(624595517355812L, 0L);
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

    private static MethodHandle calcMethodHandle_408(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e3' || c == 'V' || c == '\u00c1' || c == 'g') {
                field = STATICDYNAMICMode.calcField_1226(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'V' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = STATICDYNAMICMode.calcMethod_1226(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ee' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_524(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = STATICDYNAMICMode.calcMethodHandle_408(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_575(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(STATICDYNAMICMode.class, "calcObject_524", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

