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

public final class Mode2
extends Enum<Mode2> {
    public static final /* enum */ Mode2 OFF;
    private static final /* synthetic */ Mode2[] CONST_564;
    public static final /* enum */ Mode2 JUMP;
    public static final /* enum */ Mode2 AIM;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private Mode2() {
        int n2 = n;
        Mode2 mode2 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(1451593610202670731L, 3306823364874437522L, MethodHandles.lookup().lookupClass()).calcLong_10(79799423818338L);
        long l = longValue ^ 0x54FCD226A38DL;
        listOfObject = new Object[17];
        listOfString = new String[17];
        Mode2.doVoid_217();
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
        String string = "\f-6\u00fc\u00fc\u001b\u00ed\u0018\b\u009e\r\u00db\u00ea\u0098g\u0099\u00d9\bZ\u0019\u0007\u0098{\u00d5e\u00d2";
        int n2 = "\f-6\u00fc\u00fc\u001b\u00ed\u0018\b\u009e\r\u00db\u00ea\u0098g\u0099\u00d9\bZ\u0019\u0007\u0098{\u00d5e\u00d2".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Mode2.calcString_145(byArray3).intern();
            if ((n4 += n3) >= n2) {
                AIM = new Mode2();
                JUMP = new Mode2();
                OFF = new Mode2();
                CONST_564 = Mode2.getMode2Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Mode2 valueOf(String string) {
        long l = longValue ^ 0x193090471DC6L;
        return Enum.valueOf(Mode2.class, string);
    }

    public static Mode2[] values() {
        long l = longValue ^ 0x7311E5AFEBC6L;
        return (Mode2[])CONST_564.clone();
    }

    private static /* synthetic */ Mode2[] getMode2Array() {
        long l = longValue ^ 0xFF176BDE64DL;
        Mode2[] mode2Array = new Mode2[3];
        mode2Array[5 >> 3] = AIM;
        mode2Array[3 >> 1] = JUMP;
        mode2Array[2] = OFF;
        return mode2Array;
    }

    private static String calcString_145(byte[] byArray) {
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

    private static int calcInt_236(long l, long l2) {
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
            case 0 -> 2;
            case 1 -> 6;
            case 2 -> 1;
            case 3 -> 8;
            case 4 -> 32;
            case 5 -> 43;
            case 6 -> 19;
            case 7 -> 16;
            case 8 -> 49;
            case 9 -> 54;
            case 10 -> 37;
            case 11 -> 63;
            case 12 -> 21;
            case 13 -> 36;
            case 14 -> 34;
            case 15 -> 17;
            case 16 -> 47;
            case 17 -> 35;
            case 18 -> 58;
            case 19 -> 12;
            case 20 -> 40;
            case 21 -> 27;
            case 22 -> 48;
            case 23 -> 28;
            case 24 -> 38;
            case 25 -> 57;
            case 26 -> 50;
            case 27 -> 62;
            case 28 -> 4;
            case 29 -> 13;
            case 30 -> 52;
            case 31 -> 20;
            case 32 -> 14;
            case 33 -> 9;
            case 34 -> 0;
            case 35 -> 7;
            case 36 -> 15;
            case 37 -> 24;
            case 38 -> 3;
            case 39 -> 59;
            case 40 -> 56;
            case 41 -> 45;
            case 42 -> 11;
            case 43 -> 39;
            case 44 -> 60;
            case 45 -> 41;
            case 46 -> 10;
            case 47 -> 44;
            case 48 -> 22;
            case 49 -> 25;
            case 50 -> 18;
            case 51 -> 33;
            case 52 -> 51;
            case 53 -> 23;
            case 54 -> 42;
            case 55 -> 46;
            case 56 -> 31;
            case 57 -> 53;
            case 58 -> 26;
            case 59 -> 5;
            case 60 -> 55;
            case 61 -> 61;
            case 62 -> 30;
            default -> 29;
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
        Mode2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_217() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "C[,c@e_A.?ZqOBe.^yIG?c[}\\Ee\u001a";
        objectArray[1] = "b8,=@rK\u00010'B.Q\u0015 $\t?U\u001d&!SrP\u00193#\t\u000b\u0002";
        objectArray[2] = ";AX\u001b&H'[ZG<\\7X\u0011V8T1]K\u001b5M=\u001dJ\\zJ=][Z#\u0013\u0003ZQQ;J\u0002ZZB\u001c\\:WSP&\u007f5@Z";
        objectArray[3] = "\u001b\u0013z'%0\u0010\u001ckhX(\u0003\u001bb!";
        objectArray[4] = "|6; HL`,9|RXp/rmVPv*( STc(r\u0172";
        objectArray[5] = ":\u0012;dB\u001e1\u001d*+)\u001c%\u001e";
        objectArray[6] = "Z;W\u0017g\nQ4FX\n\nQ)R";
        objectArray[7] = ":T0=dv\u0013m,'f*\ty<$-;\rq:!wv\bu/#-\u000fZ";
        objectArray[8] = "\u0010uVN\u0016\u0013\u001bzG\u0001w\u001d\u0010qC[";
        objectArray[9] = "\"x\\S\"[j&Y1\u000bg]FY\u000f}Dx;\u0011Qx";
        objectArray[10] = "4gg=}c|9b_\u0380\u001e3`c5qg?ec!\u001d";
        objectArray[11] = "e7c[\u0014X-if93k\u0011\tf\u0007KG?t.YN";
        objectArray[12] = "\u001b@3h\u0019f\u001fZ#/%\"IC ?b2 \u001b l\u001cm\u0018Y2(\u001b\\\u001aC3?U6[\u00171>%gGIgn\u001fc]Y R";
        objectArray[13] = "GpFr]D\u001fv\u001e#&\u0106|q\u001epK_\u00160JrJ/F/\u0014sVE\u0007{\u0016r&";
        objectArray[14] = "NT&*xc\u0006\n#HZC12\u0019r&!\u0016\nd:x$";
        objectArray[15] = ":H.[E\b9@9\u001e.J\u0000J4\u000eC\u0016j\u000b`\fBf:\u0014>\r^\f{@<\f.";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "UaRZ\u000eF\u001d?W8\u04bb;RfVR\u0002B^cVF";
    }

    private static Class calcClass_209(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode2.calcInt_236(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_627(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_628(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_629(long l, long l2) {
        int n = Mode2.calcInt_236(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode2.calcClass_209(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode2.calcClass_209(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode2.calcField_627(clazz3, string2, clazz2)) != null) {
                    Mode2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode2.calcField_628(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode2.calcClass_209(586228566503850L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_627(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_628(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_629(long l, long l2) {
        int n = Mode2.calcInt_236(l, l2);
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
                clazz3 = Mode2.calcClass_209(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode2.calcClass_209(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode2.calcMethod_627(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode2.calcClass_209(586228566503850L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode2.calcMethod_628(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode2.calcClass_209(586228566503850L, 0L);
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

    private static MethodHandle calcMethodHandle_209(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'i' || c == 'x' || c == 'L' || c == 't') {
                field = Mode2.calcField_629(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'i' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'x' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'L' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode2.calcMethod_629(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00de' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'f' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_258(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode2.calcMethodHandle_209(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_271(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode2.class, "calcObject_258", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

