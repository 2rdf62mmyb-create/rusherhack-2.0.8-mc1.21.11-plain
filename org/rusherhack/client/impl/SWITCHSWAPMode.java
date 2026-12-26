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

public final class SWITCHSWAPMode
extends Enum<SWITCHSWAPMode> {
    public static final /* enum */ SWITCHSWAPMode SWITCH;
    private static final /* synthetic */ SWITCHSWAPMode[] CONST_4007;
    public static final /* enum */ SWITCHSWAPMode SWAP;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static SWITCHSWAPMode valueOf(String string) {
        long l = longValue ^ 0x76C5BCF1E9B3L;
        return Enum.valueOf(SWITCHSWAPMode.class, string);
    }

    public static SWITCHSWAPMode[] values() {
        long l = longValue ^ 0x68C57349B02FL;
        return (SWITCHSWAPMode[])CONST_4007.clone();
    }

    private SWITCHSWAPMode() {
        int n2 = n;
        SWITCHSWAPMode sWITCHSWAPMode = this;
    }

    private static /* synthetic */ SWITCHSWAPMode[] getSWITCHSWAPModeArray() {
        long l = longValue ^ 0x41A4D8BA011L;
        SWITCHSWAPMode[] sWITCHSWAPModeArray = new SWITCHSWAPMode[2];
        sWITCHSWAPModeArray[5 >> 3] = SWITCH;
        sWITCHSWAPModeArray[3 >> 1] = SWAP;
        return sWITCHSWAPModeArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(8476516327761865940L, -776738546304578257L, MethodHandles.lookup().lookupClass()).calcLong_10(55408868875143L);
        long l = longValue ^ 0x6B9CF25B2D07L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        SWITCHSWAPMode.doVoid_1068();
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
        String string = "\u001fqP-1'O7\b\u00e2\u0098\u00c93C0\u00e7\u009f";
        int n2 = "\u001fqP-1'O7\b\u00e2\u0098\u00c93C0\u00e7\u009f".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = SWITCHSWAPMode.calcString_1100(byArray3).intern();
            if ((n4 += n3) >= n2) {
                SWITCH = new SWITCHSWAPMode();
                SWAP = new SWITCHSWAPMode();
                CONST_4007 = SWITCHSWAPMode.getSWITCHSWAPModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_1100(byte[] byArray) {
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

    private static int calcInt_1335(long l, long l2) {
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
            case 0 -> 5;
            case 1 -> 43;
            case 2 -> 33;
            case 3 -> 11;
            case 4 -> 38;
            case 5 -> 45;
            case 6 -> 2;
            case 7 -> 50;
            case 8 -> 12;
            case 9 -> 47;
            case 10 -> 0;
            case 11 -> 29;
            case 12 -> 31;
            case 13 -> 42;
            case 14 -> 60;
            case 15 -> 55;
            case 16 -> 57;
            case 17 -> 40;
            case 18 -> 62;
            case 19 -> 22;
            case 20 -> 58;
            case 21 -> 54;
            case 22 -> 19;
            case 23 -> 56;
            case 24 -> 17;
            case 25 -> 41;
            case 26 -> 8;
            case 27 -> 27;
            case 28 -> 36;
            case 29 -> 37;
            case 30 -> 28;
            case 31 -> 39;
            case 32 -> 59;
            case 33 -> 52;
            case 34 -> 61;
            case 35 -> 16;
            case 36 -> 20;
            case 37 -> 7;
            case 38 -> 3;
            case 39 -> 44;
            case 40 -> 6;
            case 41 -> 21;
            case 42 -> 48;
            case 43 -> 18;
            case 44 -> 46;
            case 45 -> 1;
            case 46 -> 53;
            case 47 -> 24;
            case 48 -> 34;
            case 49 -> 35;
            case 50 -> 25;
            case 51 -> 51;
            case 52 -> 23;
            case 53 -> 63;
            case 54 -> 26;
            case 55 -> 15;
            case 56 -> 32;
            case 57 -> 10;
            case 58 -> 14;
            case 59 -> 9;
            case 60 -> 30;
            case 61 -> 4;
            case 62 -> 13;
            default -> 49;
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
        SWITCHSWAPMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1068() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "8,Xi(s3#I&Cq' ";
        objectArray[1] = "\u00184\u001bZ\u001a4\u0013;\n\u0015w4\u0013&\u001e";
        objectArray[2] = "b7~A\u00050i8o\u000ex(z?fG";
        objectArray[3] = "/}{!\u000f`3gy}\u0015t#d2l\u0011|%ah!\u0014x0c2\u0541";
        objectArray[4] = "U\u0005\r\b`\u0014|<\u0011\u0012bHf(\u0001\u0011)Yb \u0007\u0014s\u0014g$\u0012\u0016)\u05745";
        objectArray[5] = "\f%fVX/%\u001czLZs?\bjO\u0011b;\u0000lJK/>\u0004yH\u0011\u054fl";
        objectArray[6] = "X-<7\u0018\\D7>k\u0002HT4uz\u0005[Rq.m\u0003EDq\r|\u0018Z^05";
        objectArray[7] = "\u000bY8DP(\u0017C:\u0018J<\u0007@q\tM/\u0001\u0005<\u0005O0\u0005E;DG%\u0007N/\u001eK2\nXq)M0\tJ1\u000eg%\u0007N/\u001eK2\n";
        objectArray[8] = "\u0006\u0018\u001ci\u0013p\r\u0017\r&r~\u0006\u001c\t|";
        objectArray[9] = "we\u0003,nG|4\u0006'\u000b-\u0012\u0014 \u0017Kvwe\u0003,nG|4\u0006'";
        objectArray[10] = ",}x\u001d;{9\u007fat{k,rj3k\u00020`y\u001bd2pn6t<|$6w\u0004;=w5\u0007\u0010w}!1~\u0005udH";
        objectArray[11] = "'N\u001f\u000bkf,\u001f\u001a\u0000\u000e\u022d\u001dE\u001d\u0014s't\u0011\u0012\nwW";
        objectArray[12] = "\u0019`\r\u0004dBK3\rQ\u0005P$5HT<\fT2\t\u0007?|\u001drZ\u0001u\f\u001a3\t\u0002\u0005";
        objectArray[13] = "\u0010)j\u0002\u0005U\u001bxo\t`?uPMrZTUipCQ\u0005Pb";
        objectArray[14] = "|7\u0011 \u001fOwf\u0014+z\u0139F<\u0013?\u0007\u000e/h\u001c!\u0003";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u0006i\u00170+^@9\u0016k\u0013\t:>\u00107*UJ9Qd)%\u0003y\u0002bcU\u00048Qa\u0013";
    }

    private static Class calcClass_955(long l, long l2) {
        Class<?> clazz = null;
        int n = SWITCHSWAPMode.calcInt_1335(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            SWITCHSWAPMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2865(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2866(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2867(long l, long l2) {
        int n = SWITCHSWAPMode.calcInt_1335(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = SWITCHSWAPMode.calcClass_955(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SWITCHSWAPMode.calcClass_955(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SWITCHSWAPMode.calcField_2865(clazz3, string2, clazz2)) != null) {
                    SWITCHSWAPMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SWITCHSWAPMode.calcField_2866(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SWITCHSWAPMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SWITCHSWAPMode.calcClass_955(594778673559502L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2865(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2866(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2867(long l, long l2) {
        int n = SWITCHSWAPMode.calcInt_1335(l, l2);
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
                clazz3 = SWITCHSWAPMode.calcClass_955(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SWITCHSWAPMode.calcClass_955(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SWITCHSWAPMode.calcMethod_2865(clazz, string, clazz2, n2, classArray2)) != null) {
                        SWITCHSWAPMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SWITCHSWAPMode.calcClass_955(594778673559502L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SWITCHSWAPMode.calcMethod_2866(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SWITCHSWAPMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SWITCHSWAPMode.calcClass_955(594778673559502L, 0L);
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

    private static MethodHandle calcMethodHandle_955(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c3' || c == '\u00e6' || c == 'w' || c == '\u00f0') {
                field = SWITCHSWAPMode.calcField_2867(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'w' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = SWITCHSWAPMode.calcMethod_2867(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'e' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1341(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = SWITCHSWAPMode.calcMethodHandle_955(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1533(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SWITCHSWAPMode.class, "calcObject_1341", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

