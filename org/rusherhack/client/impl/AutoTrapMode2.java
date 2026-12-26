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

public final class AutoTrapMode2
extends Enum<AutoTrapMode2> {
    public static final /* enum */ AutoTrapMode2 INSTANT;
    public static final /* enum */ AutoTrapMode2 VANILLA;
    private static final /* synthetic */ AutoTrapMode2[] CONST_3212;
    public static final /* enum */ AutoTrapMode2 SEQUENTIAL;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private static /* synthetic */ AutoTrapMode2[] getAutoTrapMode2Array() {
        long l = longValue ^ 0x1A6017719638L;
        AutoTrapMode2[] autoTrapMode2Array = new AutoTrapMode2[3];
        autoTrapMode2Array[3 & 4] = VANILLA;
        autoTrapMode2Array[3 >> 1] = SEQUENTIAL;
        autoTrapMode2Array[2] = INSTANT;
        return autoTrapMode2Array;
    }

    public static AutoTrapMode2[] values() {
        long l = longValue ^ 0x7FBCC6D84431L;
        return (AutoTrapMode2[])CONST_3212.clone();
    }

    public static AutoTrapMode2 valueOf(String string) {
        long l = longValue ^ 0x4D8A3BD12FBAL;
        return Enum.valueOf(AutoTrapMode2.class, string);
    }

    private AutoTrapMode2() {
        int n2 = n;
        AutoTrapMode2 autoTrapMode2 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-2836614165638550320L, -8782151966808221384L, MethodHandles.lookup().lookupClass()).calcLong_10(101746172506889L);
        long l = longValue ^ 0x2E30A5F4BD35L;
        listOfObject = new Object[17];
        listOfString = new String[17];
        AutoTrapMode2.doVoid_873();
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
        String string = "< \u000e)\u00b2k\\s\b;2\u0018\u007f#\u009e\u00b6+\u0010\u0097\u0088\u00ef\u009f\u00ebG\u001e\u001e\u0003\u00eb\u0005\u00b9\u0014k\u00d7`";
        int n2 = "< \u000e)\u00b2k\\s\b;2\u0018\u007f#\u009e\u00b6+\u0010\u0097\u0088\u00ef\u009f\u00ebG\u001e\u001e\u0003\u00eb\u0005\u00b9\u0014k\u00d7`".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = AutoTrapMode2.calcString_859(byArray3).intern();
            if ((n4 += n3) >= n2) {
                VANILLA = new AutoTrapMode2();
                SEQUENTIAL = new AutoTrapMode2();
                INSTANT = new AutoTrapMode2();
                CONST_3212 = AutoTrapMode2.getAutoTrapMode2Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_859(byte[] byArray) {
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

    private static int calcInt_1074(long l, long l2) {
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
            case 0 -> 29;
            case 1 -> 45;
            case 2 -> 3;
            case 3 -> 27;
            case 4 -> 62;
            case 5 -> 5;
            case 6 -> 12;
            case 7 -> 21;
            case 8 -> 18;
            case 9 -> 37;
            case 10 -> 2;
            case 11 -> 60;
            case 12 -> 30;
            case 13 -> 20;
            case 14 -> 59;
            case 15 -> 33;
            case 16 -> 55;
            case 17 -> 53;
            case 18 -> 15;
            case 19 -> 19;
            case 20 -> 7;
            case 21 -> 49;
            case 22 -> 61;
            case 23 -> 23;
            case 24 -> 22;
            case 25 -> 17;
            case 26 -> 56;
            case 27 -> 51;
            case 28 -> 57;
            case 29 -> 9;
            case 30 -> 39;
            case 31 -> 13;
            case 32 -> 26;
            case 33 -> 28;
            case 34 -> 43;
            case 35 -> 38;
            case 36 -> 32;
            case 37 -> 35;
            case 38 -> 11;
            case 39 -> 63;
            case 40 -> 6;
            case 41 -> 24;
            case 42 -> 4;
            case 43 -> 8;
            case 44 -> 50;
            case 45 -> 54;
            case 46 -> 47;
            case 47 -> 52;
            case 48 -> 1;
            case 49 -> 44;
            case 50 -> 25;
            case 51 -> 58;
            case 52 -> 14;
            case 53 -> 40;
            case 54 -> 46;
            case 55 -> 34;
            case 56 -> 0;
            case 57 -> 10;
            case 58 -> 36;
            case 59 -> 41;
            case 60 -> 48;
            case 61 -> 31;
            case 62 -> 42;
            default -> 16;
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
        AutoTrapMode2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_873() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "B\b\r\u0005\u000f\rI\u0007\u001cJd\u000f]\u0004";
        objectArray[1] = "\u0007=he(`\f2y*E`\f/m";
        objectArray[2] = "s\u0006\"oxrx\t3 \u0005jk\u000e:i";
        objectArray[3] = "52PmC,)(R1Y89+\u0019 ]0?.CmX4*,\u0019\u0470";
        objectArray[4] = ":8v0d:\u0013\u0001j*ff\t\u0015z)-w\r\u001d|,w:\b\u0019i.-\u0427Z";
        objectArray[5] = "#\u0013?q,@?\t=-6T/\nv<1G)O917X-\u0015100\u001b\r\u000f12?A%\u000e6";
        objectArray[6] = "\u00070\u0002=[q\u001b*\u0000aAe\u000b)KpEm\r,\u0011=@i\u0018.K\u03ba";
        objectArray[7] = "j\u001e#aV5C'?{TiY3/x\u001fx];)}E5X?<\u007f\u001f\u0428\n";
        objectArray[8] = "gY)\u000b\u000eBlV8DoLg]<\u001e";
        objectArray[9] = "\u001f'\u001f\u0014?\u0006_t\u0004\u001d_&l\u0003/)\u001b1%\u007f\f\u001c&\u0018[?_\u0007/";
        objectArray[10] = "r\n\n&\u0013u*H\u0015ko6IM\u0016f\u0000q+\u0017\b|\u001e\u001ap\u0017\tu\u0004x*\t\u0013ko";
        objectArray[11] = "9<2p+\u000787z\u001f6\u00147&fX&}j13\u007fvAl?tmHD0'dt*\u001e.=z\u001f\"\u001aj4he#\u0011\"[";
        objectArray[12] = "_O6\u0010}~\u001f\u001c-\u0019\u001d[(t\u001a$[\\$d\u0003i'b\u0014T'\u0017g1\u000f]";
        objectArray[13] = "\u0015#v\u001fs\u0007Upm\u0016\u0013\u0504/|l\u0018*\u0015\u0013~}[l";
        objectArray[14] = "\u0004.^\u0017\u0013:D}E\u001es\u0555>qD\u0010J(\u0002sUS\fD";
        objectArray[15] = "\u001bsF?W\u0000[ ]67?gJk\u000fq\"!+U7N\u001e_k\u0006,G";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "#\u0017>v\u0018J\"\u001ff{}{\u001fIch\u0012M}\u0013}r\f&&\u0013|{\u0016D|\rfe}";
    }

    private static Class calcClass_776(long l, long l2) {
        Class<?> clazz = null;
        int n = AutoTrapMode2.calcInt_1074(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AutoTrapMode2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2328(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2329(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2330(long l, long l2) {
        int n = AutoTrapMode2.calcInt_1074(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoTrapMode2.calcClass_776(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoTrapMode2.calcClass_776(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoTrapMode2.calcField_2328(clazz3, string2, clazz2)) != null) {
                    AutoTrapMode2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoTrapMode2.calcField_2329(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoTrapMode2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoTrapMode2.calcClass_776(572311847260593L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2328(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2329(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2330(long l, long l2) {
        int n = AutoTrapMode2.calcInt_1074(l, l2);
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
                clazz3 = AutoTrapMode2.calcClass_776(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoTrapMode2.calcClass_776(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoTrapMode2.calcMethod_2328(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoTrapMode2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoTrapMode2.calcClass_776(572311847260593L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoTrapMode2.calcMethod_2329(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoTrapMode2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoTrapMode2.calcClass_776(572311847260593L, 0L);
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

    private static MethodHandle calcMethodHandle_776(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e9' || c == '\u00c6' || c == '$' || c == '\u00a3') {
                field = AutoTrapMode2.calcField_2330(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '$' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AutoTrapMode2.calcMethod_2330(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'X' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00df' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1080(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoTrapMode2.calcMethodHandle_776(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1230(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoTrapMode2.class, "calcObject_1080", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

