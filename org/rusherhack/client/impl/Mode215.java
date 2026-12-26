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

public final class Mode215
extends Enum<Mode215> {
    public static final /* enum */ Mode215 BELOW;
    private static final /* synthetic */ Mode215[] CONST_3349;
    public static final /* enum */ Mode215 ON;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private Mode215() {
        int n2 = n;
        Mode215 mode215 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-245856810628394234L, -6658623852744634820L, MethodHandles.lookup().lookupClass()).calcLong_10(75320895856324L);
        long l = longValue ^ 0x623EFF1AACE7L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        Mode215.doVoid_921();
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
        String string = "\u009a\u0001\u00d8\u0096L<\u0089\u0010\b+\u00e2\bvU\u00ea\u00e5u";
        int n2 = "\u009a\u0001\u00d8\u0096L<\u0089\u0010\b+\u00e2\bvU\u00ea\u00e5u".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Mode215.calcString_919(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ON = new Mode215();
                BELOW = new Mode215();
                CONST_3349 = Mode215.getMode215Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Mode215[] values() {
        long l = longValue ^ 0x4C1694969E01L;
        return (Mode215[])CONST_3349.clone();
    }

    private static /* synthetic */ Mode215[] getMode215Array() {
        long l = longValue ^ 0x2E881752CC0AL;
        Mode215[] mode215Array = new Mode215[2];
        mode215Array[3 & 4] = ON;
        mode215Array[3 >> 1] = BELOW;
        return mode215Array;
    }

    public static Mode215 valueOf(String string) {
        long l = longValue ^ 0x7622252779ADL;
        return Enum.valueOf(Mode215.class, string);
    }

    private static String calcString_919(byte[] byArray) {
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

    private static int calcInt_1139(long l, long l2) {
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
            case 0 -> 27;
            case 1 -> 6;
            case 2 -> 62;
            case 3 -> 58;
            case 4 -> 56;
            case 5 -> 9;
            case 6 -> 28;
            case 7 -> 4;
            case 8 -> 63;
            case 9 -> 42;
            case 10 -> 26;
            case 11 -> 48;
            case 12 -> 39;
            case 13 -> 12;
            case 14 -> 14;
            case 15 -> 47;
            case 16 -> 37;
            case 17 -> 25;
            case 18 -> 49;
            case 19 -> 31;
            case 20 -> 32;
            case 21 -> 22;
            case 22 -> 53;
            case 23 -> 7;
            case 24 -> 41;
            case 25 -> 18;
            case 26 -> 29;
            case 27 -> 16;
            case 28 -> 55;
            case 29 -> 40;
            case 30 -> 19;
            case 31 -> 35;
            case 32 -> 34;
            case 33 -> 54;
            case 34 -> 2;
            case 35 -> 10;
            case 36 -> 61;
            case 37 -> 57;
            case 38 -> 45;
            case 39 -> 60;
            case 40 -> 46;
            case 41 -> 0;
            case 42 -> 3;
            case 43 -> 43;
            case 44 -> 52;
            case 45 -> 20;
            case 46 -> 5;
            case 47 -> 38;
            case 48 -> 13;
            case 49 -> 33;
            case 50 -> 44;
            case 51 -> 24;
            case 52 -> 30;
            case 53 -> 15;
            case 54 -> 21;
            case 55 -> 17;
            case 56 -> 1;
            case 57 -> 8;
            case 58 -> 11;
            case 59 -> 36;
            case 60 -> 51;
            case 61 -> 59;
            case 62 -> 23;
            default -> 50;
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
        Mode215.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_921() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0012t=0K\u0010\u0019{,\u007f \u0012\rx";
        objectArray[1] = "9\"R9C\f2-Cv.\f20W";
        objectArray[2] = "\u0013\u0016?*`\u0006\u0018\u0019.e\u001d\u001e\u000b\u001e',";
        objectArray[3] = "A0.\u0006\u0005\t]*,Z\u001f\u001dM)gK\u001b\u0015K,=\u0006\u001e\u0011^.g\u0458";
        objectArray[4] = "\u0017UHDz\u000e>lT^xR$xD]3C pBXi\u000e%tWZ3\u0450w";
        objectArray[5] = "?o\r\u0012Ze#u\u000fN@q3vD_Dy5s\u001e\u0012A} qDNM~4x\u0018\u0012\u0245";
        objectArray[6] = "c\t@.G\u0010J0\\4ELP$L7\u000e]T,J2T\u0010Q(_0\u000e\u044e\u0003";
        objectArray[7] = "&\u0011\u00102%F:\u000b\u0012n?R*\bY\u007f;Z,\r\u00032>^9\u000fY\u0394";
        objectArray[8] = "E8\u0017p5vN7\u0006?TxE<\u0002e";
        objectArray[9] = "\u0000H\u001b\u0007Z*Q\u001f\u0005W4\u026a<L\u0019\u0017]!FLF\u0010VO\u0005\u0016\u0001\u0005Z5\u0005I\u0006\u000e4";
        objectArray[10] = "b;4\u00132Q%6e\u0015[\u055cX7 \u0002a@2w1\u000268";
        objectArray[11] = "-\u0003VDp:k^\\\u0004O3\u0010WE\u000e&%jW\u001a\t-K)\r]\u001c!1)RZ\u0017O";
        objectArray[12] = "&eyX`Sx%.4\"S,d}s2:7} \u000b5^2f\u007f4eY3p~Ne\u00064{\u0010Z S$%y\u0004`\u0004H";
        objectArray[13] = "o)\frzi($]t\u0013G\u0013\u0019Z+\u007fi<p\u001d&.o";
        objectArray[14] = ")\u0002TpJ\u001fn\u000f\u0005v#\u03f0\u0013\u000e@a\u0019\u000eyNQaN";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "aY?~_P&Tnx6s\u0016-\u0014H6\u0003k\u0005:~_DfT<";
    }

    private static Class calcClass_823(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode215.calcInt_1139(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode215.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2469(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2470(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2471(long l, long l2) {
        int n = Mode215.calcInt_1139(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode215.calcClass_823(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode215.calcClass_823(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode215.calcField_2469(clazz3, string2, clazz2)) != null) {
                    Mode215.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode215.calcField_2470(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode215.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode215.calcClass_823(632152648590665L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2469(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2470(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2471(long l, long l2) {
        int n = Mode215.calcInt_1139(l, l2);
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
                clazz3 = Mode215.calcClass_823(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode215.calcClass_823(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode215.calcMethod_2469(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode215.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode215.calcClass_823(632152648590665L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode215.calcMethod_2470(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode215.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode215.calcClass_823(632152648590665L, 0L);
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

    private static MethodHandle calcMethodHandle_823(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c6' || c == '\u00d5' || c == '\u00aa' || c == '\u00c7') {
                field = Mode215.calcField_2471(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00aa' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode215.calcMethod_2471(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'U' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1146(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode215.calcMethodHandle_823(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1306(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode215.class, "calcObject_1146", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

