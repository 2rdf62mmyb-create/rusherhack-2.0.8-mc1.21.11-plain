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

public final class Mode43
extends Enum<Mode43> {
    private static final /* synthetic */ Mode43[] CONST_3522;
    public static final /* enum */ Mode43 GRIM3_OLD;
    public static final /* enum */ Mode43 GRIM3;
    public static final /* enum */ Mode43 MULTIPLIER;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static Mode43[] values() {
        long l = longValue ^ 0x6FBB3AF31C15L;
        return (Mode43[])CONST_3522.clone();
    }

    private Mode43() {
        int n2 = n;
        Mode43 mode43 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(7774990242884784424L, 1581704233493807607L, MethodHandles.lookup().lookupClass()).calcLong_10(123770196663178L);
        long l = longValue ^ 0xF73BF675EC9L;
        listOfObject = new Object[17];
        listOfString = new String[17];
        Mode43.doVoid_951();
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
        String string = "q\u0093\u008cI\u009f#h\u000e\u001011\u00a3\u00da\u000b\u00ee\u0012\u0088>\u00a5\u00f3~\u0086\u0086\u00bb\u00f4\u0010\u009f\u00b6\u007f2\u0087\u0093\u0017\u00b2\u009dX\u00e0\u00eec\u0082\u00b0\u0094";
        int n2 = "q\u0093\u008cI\u009f#h\u000e\u001011\u00a3\u00da\u000b\u00ee\u0012\u0088>\u00a5\u00f3~\u0086\u0086\u00bb\u00f4\u0010\u009f\u00b6\u007f2\u0087\u0093\u0017\u00b2\u009dX\u00e0\u00eec\u0082\u00b0\u0094".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Mode43.calcString_958(byArray3).intern();
            if ((n4 += n3) >= n2) {
                MULTIPLIER = new Mode43();
                GRIM3 = new Mode43();
                GRIM3_OLD = new Mode43();
                CONST_3522 = Mode43.getMode43Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Mode43 valueOf(String string) {
        long l = longValue ^ 0x26E4F1681FDL;
        return Enum.valueOf(Mode43.class, string);
    }

    private static /* synthetic */ Mode43[] getMode43Array() {
        long l = longValue ^ 0x1836A403C030L;
        Mode43[] mode43Array = new Mode43[3];
        mode43Array[3 >> 2] = MULTIPLIER;
        mode43Array[4 ^ 5] = GRIM3;
        mode43Array[2] = GRIM3_OLD;
        return mode43Array;
    }

    private static String calcString_958(byte[] byArray) {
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

    private static int calcInt_1179(long l, long l2) {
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
            case 0 -> 1;
            case 1 -> 10;
            case 2 -> 13;
            case 3 -> 50;
            case 4 -> 62;
            case 5 -> 16;
            case 6 -> 15;
            case 7 -> 33;
            case 8 -> 45;
            case 9 -> 43;
            case 10 -> 39;
            case 11 -> 42;
            case 12 -> 56;
            case 13 -> 61;
            case 14 -> 36;
            case 15 -> 23;
            case 16 -> 59;
            case 17 -> 27;
            case 18 -> 21;
            case 19 -> 44;
            case 20 -> 48;
            case 21 -> 46;
            case 22 -> 47;
            case 23 -> 49;
            case 24 -> 53;
            case 25 -> 3;
            case 26 -> 9;
            case 27 -> 51;
            case 28 -> 25;
            case 29 -> 2;
            case 30 -> 24;
            case 31 -> 22;
            case 32 -> 0;
            case 33 -> 12;
            case 34 -> 19;
            case 35 -> 29;
            case 36 -> 14;
            case 37 -> 63;
            case 38 -> 40;
            case 39 -> 17;
            case 40 -> 28;
            case 41 -> 20;
            case 42 -> 58;
            case 43 -> 6;
            case 44 -> 37;
            case 45 -> 54;
            case 46 -> 31;
            case 47 -> 4;
            case 48 -> 38;
            case 49 -> 35;
            case 50 -> 26;
            case 51 -> 8;
            case 52 -> 57;
            case 53 -> 34;
            case 54 -> 7;
            case 55 -> 55;
            case 56 -> 32;
            case 57 -> 11;
            case 58 -> 18;
            case 59 -> 5;
            case 60 -> 30;
            case 61 -> 52;
            case 62 -> 60;
            default -> 41;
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
        Mode43.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_951() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "*:\u0013\nHt6 \u0011VR`&#ZGVh &\u0000\nSl5$Z\u0483";
        objectArray[1] = "DAz!\u0004;mxf;\u0006gwlv8Mvsdp=\u0017;v`e?M\u04b2$";
        objectArray[2] = "\u0004\u0001tAMO\u000f\u000ee\u000e&M\u001b\r";
        objectArray[3] = "c,y\u0005Yuh#hJ4uh>|";
        objectArray[4] = "Y<t\u0002?IR3eMBQA4l\u0004";
        objectArray[5] = "\u0019hm\u0019H\u00110Qq\u0003JM*Ea\u0000\u0001\\.Mg\u0005[\u0011+Ir\u0007\u0001\u0498y";
        objectArray[6] = "\u001dw\u000fK\u0012$\u0001m\r\u0017\b0\u0011nF\u0006\f8\u0017k\u001cK\u0001!\u001b+\u001a\u0000\u000e5\u0017wF!\u00120\u0005H\u0007\u0001\u0005";
        objectArray[7] = "\u0003:9DdD\u001f ;\u0018~P\u000f#p\tyC\tf;\u001cs_\u0018f-\u001ftB\u000f:7\bs\u001f?=<\u0019uC\u0005*;\u0018TP\u001f-";
        objectArray[8] = "<\u0015\"w!=7\u001a38@3<\u00117b";
        objectArray[9] = "N-SB.{McV)QClX\u0001)})Dv\nK~gA";
        objectArray[10] = "o{\bL%ul5\r'\u044b\u00177;Q\u001bw-w3\\\u001b\u0015";
        objectArray[11] = "'o#`W\u001f$!&\u000b\" \u0000\u0003\u000bS#<\t\u0005JhW\u0014/o(k\u0019\u0011";
        objectArray[12] = "'a\"m\b|$/'\u0006wD\u0005\u0014pQ\u007fZ\bQ(6Qut3+xT";
        objectArray[13] = "t0}Eu\tt.tH\u001c\u0010$+oI[\u0000Mu-]%V\"wlF!nv#\u007fCy^|1|A\u001cW2 sM{W,)~$";
        objectArray[14] = "Y\u000e;LE\u0002Z@>'\u040a`\u0001Nb\u001b\u0017ZAFo\u001b";
        objectArray[15] = "\"%Zx<|nxJqQ?\u001ezMv6v.p_u4\u0013%-L|4#/?O~Q";
        Object[] objectArray2 = objectArray;
        objectArray[16] = ":\u0019&\u0003}>e\u0012&G\u0007(\u0007L{\u0013`a7Fi\u0010b\u0004<\u001bz\u0019b46\ty\u001b\u0007";
    }

    private static Class calcClass_851(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode43.calcInt_1179(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode43.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2553(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2554(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2555(long l, long l2) {
        int n = Mode43.calcInt_1179(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode43.calcClass_851(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode43.calcClass_851(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode43.calcField_2553(clazz3, string2, clazz2)) != null) {
                    Mode43.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode43.calcField_2554(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode43.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode43.calcClass_851(632669040497512L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2553(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2554(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2555(long l, long l2) {
        int n = Mode43.calcInt_1179(l, l2);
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
                clazz3 = Mode43.calcClass_851(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode43.calcClass_851(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode43.calcMethod_2553(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode43.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode43.calcClass_851(632669040497512L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode43.calcMethod_2554(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode43.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode43.calcClass_851(632669040497512L, 0L);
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

    private static MethodHandle calcMethodHandle_851(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'W' || c == '\u00ec' || c == 'U' || c == '\u00c9') {
                field = Mode43.calcField_2555(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'W' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ec' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'U' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode43.calcMethod_2555(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ce' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1188(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode43.calcMethodHandle_851(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1354(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode43.class, "calcObject_1188", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

