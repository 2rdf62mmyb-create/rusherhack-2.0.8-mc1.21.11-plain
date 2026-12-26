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

public final class Mode33
extends Enum<Mode33> {
    public static final /* enum */ Mode33 SURVIVAL;
    private static final /* synthetic */ Mode33[] CONST_2842;
    public static final /* enum */ Mode33 CREATIVE;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private Mode33() {
        int n2 = n;
        Mode33 mode33 = this;
    }

    public static Mode33 valueOf(String string) {
        long l = longValue ^ 0x46D3C40E3FCEL;
        return Enum.valueOf(Mode33.class, string);
    }

    private static /* synthetic */ Mode33[] getMode33Array() {
        long l = longValue ^ 0x17095DD003AFL;
        Mode33[] mode33Array = new Mode33[2];
        mode33Array[3 >> 2] = SURVIVAL;
        mode33Array[4 ^ 5] = CREATIVE;
        return mode33Array;
    }

    public static Mode33[] values() {
        long l = longValue ^ 0x333176DDB245L;
        return (Mode33[])CONST_2842.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-5404350356033413670L, -1731931617914431770L, MethodHandles.lookup().lookupClass()).calcLong_10(208092359379424L);
        long l = longValue ^ 0x449B51FF9A46L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        Mode33.doVoid_781();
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
        String string = "\u00bc\u0007(\u00f3\u00c3id\u00cf\u00f9ZI\u0001\u00df0\u00e3;\u0010\u0094\u007f\u00f7\u0094\u00e8\u00f7\u00b6\u00c7w$N\u000f\u0017\u0083\u00ee\u00ad";
        int n2 = "\u00bc\u0007(\u00f3\u00c3id\u00cf\u00f9ZI\u0001\u00df0\u00e3;\u0010\u0094\u007f\u00f7\u0094\u00e8\u00f7\u00b6\u00c7w$N\u000f\u0017\u0083\u00ee\u00ad".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Mode33.calcString_736(byArray3).intern();
            if ((n4 += n3) >= n2) {
                SURVIVAL = new Mode33();
                CREATIVE = new Mode33();
                CONST_2842 = Mode33.getMode33Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_736(byte[] byArray) {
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

    private static int calcInt_950(long l, long l2) {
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
            case 0 -> 33;
            case 1 -> 32;
            case 2 -> 57;
            case 3 -> 58;
            case 4 -> 43;
            case 5 -> 63;
            case 6 -> 56;
            case 7 -> 55;
            case 8 -> 46;
            case 9 -> 26;
            case 10 -> 34;
            case 11 -> 25;
            case 12 -> 3;
            case 13 -> 11;
            case 14 -> 12;
            case 15 -> 20;
            case 16 -> 9;
            case 17 -> 40;
            case 18 -> 31;
            case 19 -> 35;
            case 20 -> 21;
            case 21 -> 44;
            case 22 -> 22;
            case 23 -> 14;
            case 24 -> 10;
            case 25 -> 42;
            case 26 -> 4;
            case 27 -> 19;
            case 28 -> 39;
            case 29 -> 59;
            case 30 -> 15;
            case 31 -> 6;
            case 32 -> 38;
            case 33 -> 45;
            case 34 -> 49;
            case 35 -> 61;
            case 36 -> 23;
            case 37 -> 36;
            case 38 -> 24;
            case 39 -> 53;
            case 40 -> 18;
            case 41 -> 27;
            case 42 -> 60;
            case 43 -> 8;
            case 44 -> 48;
            case 45 -> 5;
            case 46 -> 62;
            case 47 -> 2;
            case 48 -> 29;
            case 49 -> 17;
            case 50 -> 1;
            case 51 -> 16;
            case 52 -> 50;
            case 53 -> 28;
            case 54 -> 41;
            case 55 -> 7;
            case 56 -> 51;
            case 57 -> 47;
            case 58 -> 37;
            case 59 -> 0;
            case 60 -> 13;
            case 61 -> 54;
            case 62 -> 52;
            default -> 30;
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
        Mode33.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_781() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "R\u0016(\n6qN\f*V,e^\u000faG(mX\n;\n-iM\ba\u0394";
        objectArray[1] = "pR\u0002rfC{]\u0013=\rAo^";
        objectArray[2] = "\rEE\u001c'\r\u0006JTSJ\r\u0006W@";
        objectArray[3] = "/21hmY$= '\u0010A7:)n";
        objectArray[4] = ",Um+Y-\u0005lq1[q\u001fxa2\u0010`\u001bpg7J-\u001etr5\u0010\u03b3L";
        objectArray[5] = "Ih=K\u001f&Ur?\u0017\u00052Eqt\u0006\u0002!C44\n\u0019:@s9\u0004\u0019:Itt\u0011\u0014#C4\u0014\n\u0019:@s9\u0004\u0019:It";
        objectArray[6] = ",AMg\n~0[O;\u0010j X\u0004*\u0017y&\u001d_=\u0011g0\u001d~ \u0015n1";
        objectArray[7] = ";7\u0003\u0004Im\u0012\u000e\u001f\u001eK1\b\u001a\u000f\u001d\u0000 \f\u0012\t\u0018Zm\t\u0016\u001c\u001a\u0000\u03f3[";
        objectArray[8] = "Q$\nYe>Z+\u001b\u0016\u00040Q \u001fL";
        objectArray[9] = "\\\u007fWk\u0014a\u0004|\u001fS\u0253\u0006[uAhG?\u0018\"Uo%";
        objectArray[10] = "]hl\fV%\u0005k$4<\u001f=Q]j.\u0006g5{D_s\u0000mx\f";
        objectArray[11] = "ZlU\"$\\_o\u0003Xb\tC}T\u001fr`\u001ex\u00044n\u0010_|]9\u001cZM|W(\u007f\tD{IXa\fKz\u0001dd\u000f\u001d\u0000";
        objectArray[12] = "\u001di\u001aK)\u001a\u001cwYIOV&(AQ!\nE{HV?z\u001cxWC?\u0019OqP]O";
        objectArray[13] = ")\u000bs\u001c\u001f%q\b;$e\u0018^%_ep\u000f\u0013VdT\u0016st\u000eg\u001c";
        objectArray[14] = "w\u0002\u0005ZR\u0018/\u0001Mb\u017b\u007fp\b\u0013Y\u0001F3_\u0007^";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "(\u00016\u001b2j.\u001bh\u0002O&\u0014Ze\u0001!zw\tl\u0006?\n.\ns\u0013?i}\u0003t\rO";
    }

    private static Class calcClass_692(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode33.calcInt_950(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode33.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2076(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2077(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2078(long l, long l2) {
        int n = Mode33.calcInt_950(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode33.calcClass_692(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode33.calcClass_692(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode33.calcField_2076(clazz3, string2, clazz2)) != null) {
                    Mode33.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode33.calcField_2077(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode33.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode33.calcClass_692(626983907175390L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2076(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2077(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2078(long l, long l2) {
        int n = Mode33.calcInt_950(l, l2);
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
                clazz3 = Mode33.calcClass_692(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode33.calcClass_692(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode33.calcMethod_2076(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode33.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode33.calcClass_692(626983907175390L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode33.calcMethod_2077(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode33.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode33.calcClass_692(626983907175390L, 0L);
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

    private static MethodHandle calcMethodHandle_692(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a3' || c == 'T' || c == 'w' || c == 'N') {
                field = Mode33.calcField_2078(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'w' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode33.calcMethod_2078(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cf' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_951(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode33.calcMethodHandle_692(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1079(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode33.class, "calcObject_951", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

