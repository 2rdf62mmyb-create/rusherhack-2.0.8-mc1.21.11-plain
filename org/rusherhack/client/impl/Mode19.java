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

public final class Mode19
extends Enum<Mode19> {
    public static final /* enum */ Mode19 FURTHEST;
    public static final /* enum */ Mode19 HIGHEST;
    public static final /* enum */ Mode19 LOWEST;
    private static final /* synthetic */ Mode19[] CONST_2191;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static Mode19[] values() {
        long l = longValue ^ 0x2D7DA88F50E5L;
        return (Mode19[])CONST_2191.clone();
    }

    private static /* synthetic */ Mode19[] getMode19Array() {
        long l = longValue ^ 0x3E6703594CAL;
        Mode19[] mode19Array = new Mode19[3];
        mode19Array[3 & 4] = FURTHEST;
        mode19Array[3 >> 1] = LOWEST;
        mode19Array[2] = HIGHEST;
        return mode19Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-7032859109343180316L, -3812681609900400579L, MethodHandles.lookup().lookupClass()).calcLong_10(113850368263474L);
        long l = longValue ^ 0x4DADB8B1FF9FL;
        listOfObject = new Object[17];
        listOfString = new String[17];
        Mode19.doVoid_610();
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
        String string = "\\6\u00d3\u00e77\u00fb\u00ec*\u0010O*J\u00a0Cd\u00c5\u00a9\"rx\u0002K\u007f*\u00b4\bH\u00fa\u00e0q\u0018A\u00e5\u00e0";
        int n2 = "\\6\u00d3\u00e77\u00fb\u00ec*\u0010O*J\u00a0Cd\u00c5\u00a9\"rx\u0002K\u007f*\u00b4\bH\u00fa\u00e0q\u0018A\u00e5\u00e0".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Mode19.calcString_513(byArray3).intern();
            if ((n4 += n3) >= n2) {
                FURTHEST = new Mode19();
                LOWEST = new Mode19();
                HIGHEST = new Mode19();
                CONST_2191 = Mode19.getMode19Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private Mode19() {
        int n2 = n;
        Mode19 mode19 = this;
    }

    public static Mode19 valueOf(String string) {
        long l = longValue ^ 0x7F62776EA7ADL;
        return Enum.valueOf(Mode19.class, string);
    }

    private static String calcString_513(byte[] byArray) {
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

    private static int calcInt_723(long l, long l2) {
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
            case 0 -> 30;
            case 1 -> 35;
            case 2 -> 54;
            case 3 -> 38;
            case 4 -> 17;
            case 5 -> 42;
            case 6 -> 63;
            case 7 -> 33;
            case 8 -> 25;
            case 9 -> 22;
            case 10 -> 60;
            case 11 -> 61;
            case 12 -> 31;
            case 13 -> 8;
            case 14 -> 50;
            case 15 -> 39;
            case 16 -> 1;
            case 17 -> 58;
            case 18 -> 44;
            case 19 -> 57;
            case 20 -> 19;
            case 21 -> 21;
            case 22 -> 32;
            case 23 -> 41;
            case 24 -> 29;
            case 25 -> 11;
            case 26 -> 53;
            case 27 -> 52;
            case 28 -> 10;
            case 29 -> 12;
            case 30 -> 49;
            case 31 -> 7;
            case 32 -> 48;
            case 33 -> 14;
            case 34 -> 3;
            case 35 -> 9;
            case 36 -> 2;
            case 37 -> 27;
            case 38 -> 24;
            case 39 -> 26;
            case 40 -> 4;
            case 41 -> 40;
            case 42 -> 6;
            case 43 -> 37;
            case 44 -> 47;
            case 45 -> 23;
            case 46 -> 46;
            case 47 -> 55;
            case 48 -> 62;
            case 49 -> 16;
            case 50 -> 43;
            case 51 -> 45;
            case 52 -> 0;
            case 53 -> 56;
            case 54 -> 51;
            case 55 -> 5;
            case 56 -> 28;
            case 57 -> 15;
            case 58 -> 36;
            case 59 -> 13;
            case 60 -> 18;
            case 61 -> 59;
            case 62 -> 20;
            default -> 34;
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
        Mode19.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_610() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0002ns*P`\u001etqvJt\u000ew:gN|\br`*Kx\u001dp:\u0213";
        objectArray[1] = "ur\u0004~^\u001c\\K\u0018d\\@F_\bg\u0017QBW\u000ebM\u001cGS\u001b`\u0017\u0225\u0015";
        objectArray[2] = ":\b{4\f\t1\u0007j{g\u000b%\u0004";
        objectArray[3] = "\t@+\u0001Ve\u0002O:N;e\u0002R.";
        objectArray[4] = "=\u00000\u0014S\u001a6\u000f![.\u0002%\b(\u0012";
        objectArray[5] = "\u001fMwcD\u00116tkyFM,`{z\r\\(h}\u007fW\u0011-lh}\r\u0228\u007f";
        objectArray[6] = ",% R\u0018P0?\"\u000e\u0002D <i\u001f\u0006L&93R\u000bU*y2\b\u0003I0y\u000e\u0012\u001aP7\u00152\u0015\u0006A&%";
        objectArray[7] = "J*]_p`V0_\u0003jtF3\u0014\u0012n|@6N_ceLvO\u0005kyVvU\u0013hpF,I_RyD!_\u0003OpV+[\u0016g";
        objectArray[8] = "\tv\u001e^>\n\u0002y\u000f\u0011_\u0004\tr\u000bK";
        objectArray[9] = "B.X#z&B6RN\u00ea\u001cE,D.!&\u0013(Nv\u001d";
        objectArray[10] = "rvs6?vrny[\u0018\r\u0001IN\u0000\u0004Lrvs6?vrny";
        objectArray[11] = "l\rK\u0006k[l\u0015Ak\u0527ak\u000fW\u000b0[=\u000b]S";
        objectArray[12] = "U3\u0016\u001eO\u001b\n9GW\u007f\u0001\u00056S\u00028\u0011lh\u0011\u0017\u001c\u0014\nm_\u0015\u0016\u007fWkC\u0003\u0019E\f ^\u001f\u007fF\rj__\u001b\u0019\u0007;\u0016o";
        objectArray[13] = "\r\u0005)\u001f*{\r\u001d#r\t\u0006n7\u0002.M}N\n4\u0015w}V\u0000";
        objectArray[14] = "nQ^-|/?M\u0004pC`R\b_q/*hS\u0014l3Li\n\u000bp%v2A\u0016lC";
        objectArray[15] = "nLeR*)nTo?\u0003N\boUr\u0016OR\u000fjO th\u000frE";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "# &K\u001c\u0006bu.\u000f%N\u001e#v\u001bI\u0004$x=\u0006Ub%!\"\u001aCX~j?\u0006%";
    }

    private static Class calcClass_539(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode19.calcInt_723(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode19.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1617(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1618(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1619(long l, long l2) {
        int n = Mode19.calcInt_723(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode19.calcClass_539(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode19.calcClass_539(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode19.calcField_1617(clazz3, string2, clazz2)) != null) {
                    Mode19.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode19.calcField_1618(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode19.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode19.calcClass_539(593888770791559L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1617(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1618(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1619(long l, long l2) {
        int n = Mode19.calcInt_723(l, l2);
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
                clazz3 = Mode19.calcClass_539(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode19.calcClass_539(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode19.calcMethod_1617(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode19.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode19.calcClass_539(593888770791559L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode19.calcMethod_1618(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode19.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode19.calcClass_539(593888770791559L, 0L);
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

    private static MethodHandle calcMethodHandle_539(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'N' || c == 't' || c == 's' || c == '\u00fd') {
                field = Mode19.calcField_1619(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'N' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 't' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 's' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode19.calcMethod_1619(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'l' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_719(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode19.calcMethodHandle_539(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_809(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode19.class, "calcObject_719", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

