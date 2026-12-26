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

public final class HoleFillerMode
extends Enum<HoleFillerMode> {
    public static final /* enum */ HoleFillerMode ACTIVE;
    public static final /* enum */ HoleFillerMode MACRO;
    private static final /* synthetic */ HoleFillerMode[] CONST_2594;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private static /* synthetic */ HoleFillerMode[] getHoleFillerModeArray() {
        long l = longValue ^ 0x6C816B38E04CL;
        HoleFillerMode[] holeFillerModeArray = new HoleFillerMode[2];
        holeFillerModeArray[3 & 4] = ACTIVE;
        holeFillerModeArray[4 ^ 5] = MACRO;
        return holeFillerModeArray;
    }

    public static HoleFillerMode[] values() {
        long l = longValue ^ 0x6364E76A2CC5L;
        return (HoleFillerMode[])CONST_2594.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(3255313582357020918L, 8038705126270998413L, MethodHandles.lookup().lookupClass()).calcLong_10(270156721822550L);
        long l = longValue ^ 0x3ADDC99026D9L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        HoleFillerMode.doVoid_714();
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
        String string = "\u008b\u00f0\u00c40\u00c7-\u001d\u0099\b\u001f\u00eeV1<$\u00bb\u00db";
        int n2 = "\u008b\u00f0\u00c40\u00c7-\u001d\u0099\b\u001f\u00eeV1<$\u00bb\u00db".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = HoleFillerMode.calcString_643(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ACTIVE = new HoleFillerMode();
                MACRO = new HoleFillerMode();
                CONST_2594 = HoleFillerMode.getHoleFillerModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private HoleFillerMode() {
        int n2 = n;
        HoleFillerMode holeFillerMode = this;
    }

    public static HoleFillerMode valueOf(String string) {
        long l = longValue ^ 0x4B907528E991L;
        return Enum.valueOf(HoleFillerMode.class, string);
    }

    private static String calcString_643(byte[] byArray) {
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

    private static int calcInt_857(long l, long l2) {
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
            case 0 -> 40;
            case 1 -> 60;
            case 2 -> 18;
            case 3 -> 27;
            case 4 -> 43;
            case 5 -> 19;
            case 6 -> 57;
            case 7 -> 24;
            case 8 -> 22;
            case 9 -> 26;
            case 10 -> 3;
            case 11 -> 56;
            case 12 -> 52;
            case 13 -> 0;
            case 14 -> 25;
            case 15 -> 29;
            case 16 -> 33;
            case 17 -> 48;
            case 18 -> 30;
            case 19 -> 20;
            case 20 -> 58;
            case 21 -> 61;
            case 22 -> 42;
            case 23 -> 50;
            case 24 -> 11;
            case 25 -> 59;
            case 26 -> 44;
            case 27 -> 53;
            case 28 -> 23;
            case 29 -> 55;
            case 30 -> 41;
            case 31 -> 37;
            case 32 -> 17;
            case 33 -> 51;
            case 34 -> 16;
            case 35 -> 35;
            case 36 -> 8;
            case 37 -> 34;
            case 38 -> 6;
            case 39 -> 62;
            case 40 -> 1;
            case 41 -> 12;
            case 42 -> 13;
            case 43 -> 28;
            case 44 -> 14;
            case 45 -> 21;
            case 46 -> 38;
            case 47 -> 45;
            case 48 -> 2;
            case 49 -> 36;
            case 50 -> 47;
            case 51 -> 31;
            case 52 -> 5;
            case 53 -> 9;
            case 54 -> 39;
            case 55 -> 32;
            case 56 -> 49;
            case 57 -> 46;
            case 58 -> 15;
            case 59 -> 54;
            case 60 -> 10;
            case 61 -> 63;
            case 62 -> 4;
            default -> 7;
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
        HoleFillerMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_714() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "X7\u001d\u001e\u0007}S8\fQl\u007fG;";
        objectArray[1] = "8\\h$\u007fj3Syk\u0012j3Nm";
        objectArray[2] = "x~W_J{sqF\u00107c`vOY";
        objectArray[3] = "#`~etz?z|9nn/y7(jf)|meob<~7\u02d3";
        objectArray[4] = "7bY%\fx\u001e[E?\u000e$\u0004OU<E5\u0000GS9\u001fx\u0005CF;E\u02ceW";
        objectArray[5] = "j\u000fB{8iv\u0015@'\"}f\u0016\u000b6%n`SD;#qd\tL:$2D\u0013L8+hl\u0012K";
        objectArray[6] = "0]\u0003Pq{,G\u0001\fko<DJ\u001dog:A\u0010Pb~6\u0001\u0002\u001bbz*]\u0001P`a2B\u0005\u0010g >]\u0003PSb>V\u0001\fQk9J\u0016\u001bmm:";
        objectArray[7] = ";\u000b?MN&\u00122#WLz\b&3T\u0007k\f.5Q]&\t* S\u0007\u0290[";
        objectArray[8] = "Z|\u001a*\u001bEQs\u000bezKZx\u000f?";
        objectArray[9] = "#B\u000f\f%\u0011u\b\u001f\u000bFeR%5l\u000b,#B\u000f\f%\u0011u\b\u001f\u000b";
        objectArray[10] = "%\tt\\~\u0016sCd[\u001d\u0140\u001f\u000f3[oDg@`\u0005s+";
        objectArray[11] = "\u0007Kj\u001dQs\f^9\n,8<\t{\u0014\u0013}\r[:V\\\u0014\u0005HxPE%W\t:\u001f,";
        objectArray[12] = "\u0007{_JiJQ1OM\n2t\u000b~3\nM\u0006;\u001a\u00177\u001bL+\u001d";
        objectArray[13] = "\u00058,wo\u007f^</\u0010x(\u000b9&WhAV/zb9\u007f\u0005-1+\u0006x\u0017?ty7*V};\u0010l=\b#\".79\u000bD";
        objectArray[14] = "UMWBi~\u0003\u0007GE\n\u017aoK\u0010Ex,\u0017\u0004C\u001bd";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\\\u001fjW\u0001e\u001a\bl\u000500`Ax@\u000fuQ\u00139\u0002@\u001cY\u0000{\u0004Y-\u000bA9K0";
    }

    private static Class calcClass_631(long l, long l2) {
        Class<?> clazz = null;
        int n = HoleFillerMode.calcInt_857(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            HoleFillerMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1893(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1894(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1895(long l, long l2) {
        int n = HoleFillerMode.calcInt_857(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = HoleFillerMode.calcClass_631(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HoleFillerMode.calcClass_631(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HoleFillerMode.calcField_1893(clazz3, string2, clazz2)) != null) {
                    HoleFillerMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HoleFillerMode.calcField_1894(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HoleFillerMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HoleFillerMode.calcClass_631(608691589192748L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1893(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1894(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1895(long l, long l2) {
        int n = HoleFillerMode.calcInt_857(l, l2);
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
                clazz3 = HoleFillerMode.calcClass_631(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HoleFillerMode.calcClass_631(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HoleFillerMode.calcMethod_1893(clazz, string, clazz2, n2, classArray2)) != null) {
                        HoleFillerMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HoleFillerMode.calcClass_631(608691589192748L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HoleFillerMode.calcMethod_1894(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HoleFillerMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HoleFillerMode.calcClass_631(608691589192748L, 0L);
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

    private static MethodHandle calcMethodHandle_631(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d8' || c == 'e' || c == 'J' || c == 'n') {
                field = HoleFillerMode.calcField_1895(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'J' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = HoleFillerMode.calcMethod_1895(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_854(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = HoleFillerMode.calcMethodHandle_631(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_965(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HoleFillerMode.class, "calcObject_854", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

