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

public final class Mode24
extends Enum<Mode24> {
    private static final /* synthetic */ Mode24[] CONST_2003;
    public static final /* enum */ Mode24 PACKET;
    public static final /* enum */ Mode24 NORMAL;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private Mode24() {
        int n2 = n;
        Mode24 mode24 = this;
    }

    public static Mode24[] values() {
        long l = longValue ^ 0x74CEA9E2A549L;
        return (Mode24[])CONST_2003.clone();
    }

    public static Mode24 valueOf(String string) {
        long l = longValue ^ 0x799C192181C9L;
        return Enum.valueOf(Mode24.class, string);
    }

    private static /* synthetic */ Mode24[] getMode24Array() {
        long l = longValue ^ 0x237F6DA0F05EL;
        Mode24[] mode24Array = new Mode24[2];
        mode24Array[3 & 4] = NORMAL;
        mode24Array[5 >> 2] = PACKET;
        return mode24Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(781619821493787846L, -7299880028140351891L, MethodHandles.lookup().lookupClass()).calcLong_10(146554991698685L);
        long l = longValue ^ 0x2BDE746AC97EL;
        listOfObject = new Object[16];
        listOfString = new String[16];
        Mode24.doVoid_559();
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
        String string = "2s[\u00a0C> F\b^\u00dfr\u00a6\u0085<\u00d0\u00c4";
        int n2 = "2s[\u00a0C> F\b^\u00dfr\u00a6\u0085<\u00d0\u00c4".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Mode24.calcString_444(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new Mode24();
                PACKET = new Mode24();
                CONST_2003 = Mode24.getMode24Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_444(byte[] byArray) {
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

    private static int calcInt_654(long l, long l2) {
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
            case 0 -> 51;
            case 1 -> 55;
            case 2 -> 30;
            case 3 -> 39;
            case 4 -> 14;
            case 5 -> 33;
            case 6 -> 35;
            case 7 -> 13;
            case 8 -> 16;
            case 9 -> 26;
            case 10 -> 20;
            case 11 -> 7;
            case 12 -> 5;
            case 13 -> 60;
            case 14 -> 41;
            case 15 -> 15;
            case 16 -> 58;
            case 17 -> 19;
            case 18 -> 27;
            case 19 -> 45;
            case 20 -> 63;
            case 21 -> 37;
            case 22 -> 9;
            case 23 -> 12;
            case 24 -> 29;
            case 25 -> 62;
            case 26 -> 53;
            case 27 -> 17;
            case 28 -> 40;
            case 29 -> 1;
            case 30 -> 57;
            case 31 -> 44;
            case 32 -> 31;
            case 33 -> 56;
            case 34 -> 18;
            case 35 -> 50;
            case 36 -> 38;
            case 37 -> 61;
            case 38 -> 6;
            case 39 -> 2;
            case 40 -> 42;
            case 41 -> 54;
            case 42 -> 25;
            case 43 -> 47;
            case 44 -> 3;
            case 45 -> 28;
            case 46 -> 22;
            case 47 -> 8;
            case 48 -> 10;
            case 49 -> 59;
            case 50 -> 23;
            case 51 -> 49;
            case 52 -> 32;
            case 53 -> 11;
            case 54 -> 43;
            case 55 -> 0;
            case 56 -> 24;
            case 57 -> 52;
            case 58 -> 34;
            case 59 -> 4;
            case 60 -> 36;
            case 61 -> 48;
            case 62 -> 46;
            default -> 21;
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
        Mode24.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_559() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "{)Ym*\u0014g3[10\u0000w0\u0010 4\bq5Jm1\fd7\u0010\u018f";
        objectArray[1] = "?>\n\u0004E/\u0016\u0007\u0016\u001eGs\f\u0013\u0006\u001d\fb\b\u001b\u0000\u0018V/\r\u001f\u0015\u001a\f\u01cd_";
        objectArray[2] = "\u001a*\u0017R\u0015,\u00060\u0015\u000e\u000f8\u00163^\u001f\u000b0\u00106\u0004R\u0006)\u001cv\u0002\u0019\t=\u0010*^.\u00027\u0011=\u0002?\b7\u0001=\b\b";
        objectArray[3] = "\u0007<&\u0018~\u0006\f37W\u0003\u001e\u001f4>\u001e";
        objectArray[4] = "xs8+q\"QJ$1s~K^428oOV27b\"JR'58\u01c0\u0018";
        objectArray[5] = "\u0017\u0003|\u0017h\u0012\u000b\u0019~Kr\u0006\u001b\u001a5Zv\u000e\u001d\u001fo\u0017{\u0017\u0011_nMs\u000b\u000b_RM\u007f\n-\u0005rUi";
        objectArray[6] = "\u000e\u001b-I>8\u0005\u0014<\u0006U:\u0011\u0017";
        objectArray[7] = "\u00133RN`\u0016\u0018<C\u0001\r\u0016\u0018!W";
        objectArray[8] = "\tgI\u0013=\u0017\u0002hX\\\\\u0019\tc\\\u0006";
        objectArray[9] = "U\"\u0013\u001aEcH`R{;A`\\g?}i\u0001$OC\u0018tCe";
        objectArray[10] = "U\u0010U\u0017\u0005@\u0006\u0000\u0003\u0000n\u0002lJ\u0000\u001e\u000eU\u000f\u001c\u000f\n\u0013.V\u001e\u0002\u0012\u0015M\u0000\u0011\u0016\u000fn";
        objectArray[11] = "b_RuY~\u007f\u001d\u0013\u0014\u0440\u001b6]\u001dr\u0002#h\u0001\u0015/a";
        objectArray[12] = "\u0001\fB\\\u0019xRHI\u001fv==\fCO\u0016j^ZL[\u000b\u0011\u0007XAC\rrQWU^v";
        objectArray[13] = "\u0016\u001d+zK:RG60\"{CD.'ek*\u001c,1X`\u0017M-,\u0013\u0005\u0010N?*YfFA+7\"9\u0017Xc#\u001d}ME)J";
        objectArray[14] = "\u007f\u0000mdu8bB,\u0005\u0015\u0014[x\u001dYM2+\u00061=(/iG";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "{mS\u000f]/f/\u0012n\u01dcJ/o\u001c\b\u0006rq3\u0014U";
    }

    private static Class calcClass_494(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode24.calcInt_654(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode24.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1482(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1483(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1484(long l, long l2) {
        int n = Mode24.calcInt_654(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode24.calcClass_494(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode24.calcClass_494(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode24.calcField_1482(clazz3, string2, clazz2)) != null) {
                    Mode24.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode24.calcField_1483(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode24.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode24.calcClass_494(597589831438344L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1482(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1483(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1484(long l, long l2) {
        int n = Mode24.calcInt_654(l, l2);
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
                clazz3 = Mode24.calcClass_494(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode24.calcClass_494(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode24.calcMethod_1482(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode24.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode24.calcClass_494(597589831438344L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode24.calcMethod_1483(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode24.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode24.calcClass_494(597589831438344L, 0L);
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

    private static MethodHandle calcMethodHandle_494(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00db' || c == '\u00ca' || c == 'n' || c == '\u00f1') {
                field = Mode24.calcField_1484(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00db' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ca' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'n' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode24.calcMethod_1484(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'm' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_650(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode24.calcMethodHandle_494(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_729(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode24.class, "calcObject_650", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

