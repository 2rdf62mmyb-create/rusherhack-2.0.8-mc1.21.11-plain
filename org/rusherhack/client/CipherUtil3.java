/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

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
import net.minecraft.core.Direction;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil3 {
    public static final /* synthetic */ int[] CONST_4151;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        long l = VectorUtil.calcUtil3_2(-6387438791278213285L, 7690076343951341399L, MethodHandles.lookup().lookupClass()).calcLong_10(49953034827128L) ^ 0x2757596E3149L;
        listOfObject = new Object[15];
        listOfString = new String[15];
        CipherUtil3.doVoid_1111();
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long l2 = -4479150925947367456L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        long l3 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        CONST_4151 = new int[Direction.values().length];
        try {
            CipherUtil3.CONST_4151[Direction.DOWN.ordinal()] = 2 ^ 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            CipherUtil3.CONST_4151[Direction.UP.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            CipherUtil3.CONST_4151[Direction.NORTH.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            CipherUtil3.CONST_4151[Direction.SOUTH.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            CipherUtil3.CONST_4151[Direction.WEST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            CipherUtil3.CONST_4151[Direction.EAST.ordinal()] = (int)l3;
            return;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            CipherUtil3.listOfString[2] = "java/lang/Integer";
            return;
        }
    }

    private static int calcInt_1391(long l, long l2) {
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
            case 0 -> 58;
            case 1 -> 7;
            case 2 -> 62;
            case 3 -> 44;
            case 4 -> 47;
            case 5 -> 16;
            case 6 -> 43;
            case 7 -> 41;
            case 8 -> 15;
            case 9 -> 34;
            case 10 -> 13;
            case 11 -> 28;
            case 12 -> 3;
            case 13 -> 10;
            case 14 -> 4;
            case 15 -> 21;
            case 16 -> 20;
            case 17 -> 30;
            case 18 -> 24;
            case 19 -> 39;
            case 20 -> 19;
            case 21 -> 57;
            case 22 -> 5;
            case 23 -> 38;
            case 24 -> 59;
            case 25 -> 53;
            case 26 -> 52;
            case 27 -> 54;
            case 28 -> 2;
            case 29 -> 56;
            case 30 -> 6;
            case 31 -> 23;
            case 32 -> 50;
            case 33 -> 29;
            case 34 -> 31;
            case 35 -> 37;
            case 36 -> 48;
            case 37 -> 36;
            case 38 -> 55;
            case 39 -> 8;
            case 40 -> 12;
            case 41 -> 27;
            case 42 -> 45;
            case 43 -> 14;
            case 44 -> 17;
            case 45 -> 32;
            case 46 -> 60;
            case 47 -> 22;
            case 48 -> 40;
            case 49 -> 11;
            case 50 -> 33;
            case 51 -> 61;
            case 52 -> 46;
            case 53 -> 35;
            case 54 -> 49;
            case 55 -> 1;
            case 56 -> 51;
            case 57 -> 42;
            case 58 -> 26;
            case 59 -> 25;
            case 60 -> 18;
            case 61 -> 9;
            case 62 -> 0;
            default -> 63;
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
        CipherUtil3.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1111() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0018<j_x3\u0018<}\u0003t<\u0002w}\u001dt)\u0005\u0006,B j";
        objectArray[1] = "{\u00112\u0007/\u0015M42\u00078IA;(L8WA./=i\b\u0015mg";
        objectArray[2] = Integer.TYPE;
        CipherUtil3.listOfString[2] = "java/lang/Integer";
        objectArray[3] = "\u001a\u0015C\u001a%{\u0006\u000fAF?o\u0016\f\nW;g\u0010\tP\u001a\u01b2";
        objectArray[4] = "pu";
        objectArray[5] = "1j@$JC:eQk+M1nU1";
        objectArray[6] = "\u0006[v9B=\u0013W$K\u00057\u000fM\"0{.\u0017W7s\u0007<T\u0000O";
        objectArray[7] = "\u001f}niWB\nq<\u001b\t[\u001ew1r\n!Kl)j\u0010O\u0011x8\"n";
        objectArray[8] = "+}nNY!>q<<\u000e#+r;kY{~-i<\r)\u007fdn_\u0018%-";
        objectArray[9] = "u)E\u0017]\t`%\u0017e\n\u000bu&\u00102]S ~Ge\t\u0001!0E\u0006\u001c\rs";
        objectArray[10] = "Hv0H0&]zb:g$Hyem0|\u001d&2:d.\u001co0Yq\"N";
        objectArray[11] = "G?~\u000f9\u001cR3,}n\u001eG0+*9F\u0012ov}m\u0014\u0013&~\u001ex\u0018A";
        objectArray[12] = "hWQk%,(P\u000e$\u0015\u02d2R\u000b\t,/6=S]m/";
        objectArray[13] = "k\u0003\u001a;':~\u000fHIp8k\fO\u001e'`>S\u001eIs2?\u001a\u001a*f>m";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "Z&+\u000e\u0014_O*y|C]Z)~+\u0014\u0005\u000fv.|@W\u000e?+\u001fU[\\";
    }

    private static Class calcClass_995(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil3.calcInt_1391(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2985(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2986(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2987(long l, long l2) {
        int n = CipherUtil3.calcInt_1391(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil3.calcClass_995(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil3.calcClass_995(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil3.calcField_2985(clazz3, string2, clazz2)) != null) {
                    CipherUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil3.calcField_2986(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil3.calcClass_995(407819342967601L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2985(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2986(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2987(long l, long l2) {
        int n = CipherUtil3.calcInt_1391(l, l2);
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
                clazz3 = CipherUtil3.calcClass_995(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil3.calcClass_995(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil3.calcMethod_2985(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil3.calcClass_995(407819342967601L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil3.calcMethod_2986(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil3.calcClass_995(407819342967601L, 0L);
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

    private static MethodHandle calcMethodHandle_995(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c9' || c == '\u00a5' || c == '\u00d6' || c == '\u00c6') {
                field = CipherUtil3.calcField_2987(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d6' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil3.calcMethod_2987(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ef' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1402(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil3.calcMethodHandle_995(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1601(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil3.class, "calcObject_1402", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

