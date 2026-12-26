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

public final class VANILLASEQUENTIALMode
extends Enum<VANILLASEQUENTIALMode> {
    public static final /* enum */ VANILLASEQUENTIALMode VANILLA;
    private static final /* synthetic */ VANILLASEQUENTIALMode[] CONST_3684;
    public static final /* enum */ VANILLASEQUENTIALMode SEQUENTIAL;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static VANILLASEQUENTIALMode valueOf(String string) {
        long l = longValue ^ 0x4E519C48AEEAL;
        return Enum.valueOf(VANILLASEQUENTIALMode.class, string);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-3546403093928456232L, 8369333459536990856L, MethodHandles.lookup().lookupClass()).calcLong_10(75673378687617L);
        long l = longValue ^ 0x371C01FACFF3L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        VANILLASEQUENTIALMode.doVoid_995();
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
        String string = "\u009a\u00c1LQ\u00d2\u00d9T\u00cd\u00109\u000e\u00c1\u00ea\u00d9\u00c1c\u00b3\u0080\u0089'\u00deW\u001f\u00e5\u00cb";
        int n2 = "\u009a\u00c1LQ\u00d2\u00d9T\u00cd\u00109\u000e\u00c1\u00ea\u00d9\u00c1c\u00b3\u0080\u0089'\u00deW\u001f\u00e5\u00cb".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = VANILLASEQUENTIALMode.calcString_1010(byArray3).intern();
            if ((n4 += n3) >= n2) {
                VANILLA = new VANILLASEQUENTIALMode();
                SEQUENTIAL = new VANILLASEQUENTIALMode();
                CONST_3684 = VANILLASEQUENTIALMode.getVANILLASEQUENTIALModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ VANILLASEQUENTIALMode[] getVANILLASEQUENTIALModeArray() {
        long l = longValue ^ 0x1169FDA4B7D1L;
        VANILLASEQUENTIALMode[] vANILLASEQUENTIALModeArray = new VANILLASEQUENTIALMode[2];
        vANILLASEQUENTIALModeArray[5 >> 3] = VANILLA;
        vANILLASEQUENTIALModeArray[5 >> 2] = SEQUENTIAL;
        return vANILLASEQUENTIALModeArray;
    }

    public static VANILLASEQUENTIALMode[] values() {
        long l = longValue ^ 0x669DF063D133L;
        return (VANILLASEQUENTIALMode[])CONST_3684.clone();
    }

    private VANILLASEQUENTIALMode() {
        int n2 = n;
        VANILLASEQUENTIALMode vANILLASEQUENTIALMode = this;
    }

    private static String calcString_1010(byte[] byArray) {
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

    private static int calcInt_1239(long l, long l2) {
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
            case 0 -> 42;
            case 1 -> 39;
            case 2 -> 51;
            case 3 -> 14;
            case 4 -> 21;
            case 5 -> 0;
            case 6 -> 55;
            case 7 -> 16;
            case 8 -> 17;
            case 9 -> 10;
            case 10 -> 58;
            case 11 -> 25;
            case 12 -> 61;
            case 13 -> 60;
            case 14 -> 28;
            case 15 -> 20;
            case 16 -> 5;
            case 17 -> 34;
            case 18 -> 4;
            case 19 -> 31;
            case 20 -> 22;
            case 21 -> 18;
            case 22 -> 33;
            case 23 -> 50;
            case 24 -> 3;
            case 25 -> 13;
            case 26 -> 32;
            case 27 -> 8;
            case 28 -> 40;
            case 29 -> 1;
            case 30 -> 7;
            case 31 -> 56;
            case 32 -> 46;
            case 33 -> 59;
            case 34 -> 23;
            case 35 -> 30;
            case 36 -> 19;
            case 37 -> 29;
            case 38 -> 45;
            case 39 -> 2;
            case 40 -> 38;
            case 41 -> 49;
            case 42 -> 44;
            case 43 -> 52;
            case 44 -> 11;
            case 45 -> 53;
            case 46 -> 57;
            case 47 -> 15;
            case 48 -> 41;
            case 49 -> 54;
            case 50 -> 24;
            case 51 -> 63;
            case 52 -> 6;
            case 53 -> 47;
            case 54 -> 35;
            case 55 -> 12;
            case 56 -> 36;
            case 57 -> 48;
            case 58 -> 27;
            case 59 -> 9;
            case 60 -> 37;
            case 61 -> 26;
            case 62 -> 43;
            default -> 62;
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
        VANILLASEQUENTIALMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_995() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\r\u001a2k\u0018&\u0006\u0015#$s$\u0012\u0016";
        objectArray[1] = "D%\u0014(XHO*\u0005g5HO7\u0011";
        objectArray[2] = "\u00136`-O5\u00189qb2-\u000b>x+";
        objectArray[3] = "C=7h}d_'54gpO$~%cxI!$hf|\\#~\u04a9";
        objectArray[4] = "6']R5\u0001\u001f\u001eAH7]\u0005\nQK|L\u0001\u0002WN&\u0001\u0004\u0006BL|\u04c0V";
        objectArray[5] = "p+Y'd\u0016l1[{~\u0002|2\u0010jy\u0011zw_g\u007f\u000e~-WfxM^7Wdw\u0017v6P";
        objectArray[6] = "g<X\u0013\u0006\u001a{&ZO\u001c\u000ek%\u0011^\u0018\u0006m K\u0013\u0015\u001fa`MX\u001a\u000bm<\u0011o\u0011\u0001l+M~\u001b\u0001|+GI";
        objectArray[7] = "\u007fJ8\bpaVs$\u0012r=Lg4\u00119,Ho2\u0014caMk'\u00169\u04a0\u001f";
        objectArray[8] = "/mm\u0007--$b|HL#/ix\u0012";
        objectArray[9] = "\u00125<s\rc\u001178/aXa\u000b\u0004\b%O(w=5^jMt?1\u0002";
        objectArray[10] = "W\u000e[\u001d)=\u0010\b\u0014\u0004L*lR\u001f\u000bui\n\u0013\u0007\u00066\u0006U\u0012\fX#`\u0014\n\u0001\u001bL";
        objectArray[11] = "\u0015%{n\u001e;\u0019s9}|p)szoE3O2bb\u0006\\\u00103i<\u0013:Q+d\u007f|";
        objectArray[12] = "EL\u000e(gb\u0006\u000e\f\u0013un\u001eH\u0013Te\u0007C\u000fFtrj\u0010P\u001ea\u000b>\u0003_G|m\u007f\u001bR\u0004\u00134~\n\u000e\u0012vw<\b5";
        objectArray[13] = "\u001e-%@k\b\u001d/!\u001c\u0007\u0230$h7\u0016w\u0015_9=\u00047m";
        objectArray[14] = "\u0003~\u0018\u000b:7\u0000|\u001cWV\tt_<y\u0010\u000exO%4l*@9\rQo(De";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "RM\u0012 2vQO\u0016|^\u0158h\b\u0000v.k\u0013Y\ndn";
    }

    private static Class calcClass_892(long l, long l2) {
        Class<?> clazz = null;
        int n = VANILLASEQUENTIALMode.calcInt_1239(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            VANILLASEQUENTIALMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2676(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2677(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2678(long l, long l2) {
        int n = VANILLASEQUENTIALMode.calcInt_1239(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = VANILLASEQUENTIALMode.calcClass_892(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = VANILLASEQUENTIALMode.calcClass_892(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = VANILLASEQUENTIALMode.calcField_2676(clazz3, string2, clazz2)) != null) {
                    VANILLASEQUENTIALMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = VANILLASEQUENTIALMode.calcField_2677(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        VANILLASEQUENTIALMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = VANILLASEQUENTIALMode.calcClass_892(614568323698266L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2676(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2677(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2678(long l, long l2) {
        int n = VANILLASEQUENTIALMode.calcInt_1239(l, l2);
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
                clazz3 = VANILLASEQUENTIALMode.calcClass_892(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = VANILLASEQUENTIALMode.calcClass_892(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = VANILLASEQUENTIALMode.calcMethod_2676(clazz, string, clazz2, n2, classArray2)) != null) {
                        VANILLASEQUENTIALMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = VANILLASEQUENTIALMode.calcClass_892(614568323698266L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = VANILLASEQUENTIALMode.calcMethod_2677(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        VANILLASEQUENTIALMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = VANILLASEQUENTIALMode.calcClass_892(614568323698266L, 0L);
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

    private static MethodHandle calcMethodHandle_892(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 't' || c == '\u00fa' || c == 'K' || c == '\u00c8') {
                field = VANILLASEQUENTIALMode.calcField_2678(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fa' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'K' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = VANILLASEQUENTIALMode.calcMethod_2678(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'D' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'M' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1248(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = VANILLASEQUENTIALMode.calcMethodHandle_892(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1424(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VANILLASEQUENTIALMode.class, "calcObject_1248", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

