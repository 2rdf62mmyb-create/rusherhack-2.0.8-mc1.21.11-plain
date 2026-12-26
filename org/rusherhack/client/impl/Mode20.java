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

public final class Mode20
extends Enum<Mode20> {
    public static final /* enum */ Mode20 NORMAL;
    public static final /* enum */ Mode20 INSTANT;
    private static final /* synthetic */ Mode20[] CONST_2265;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private static /* synthetic */ Mode20[] getMode20Array() {
        long l = longValue ^ 0x694DB36EBF51L;
        Mode20[] mode20Array = new Mode20[2];
        mode20Array[2 & 5] = NORMAL;
        mode20Array[3 & 5] = INSTANT;
        return mode20Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-2535001596850843591L, -6183131976477600039L, MethodHandles.lookup().lookupClass()).calcLong_10(26108075535533L);
        long l = longValue ^ 0x183CAA79F8A7L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        Mode20.doVoid_628();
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
        String string = "<\u0081\u00d2%\u0018K\u00c8\u00b8\b\u00db\u00f66\u008e\u00b63\u00f1T";
        int n2 = "<\u0081\u00d2%\u0018K\u00c8\u00b8\b\u00db\u00f66\u008e\u00b63\u00f1T".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Mode20.calcString_535(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new Mode20();
                INSTANT = new Mode20();
                CONST_2265 = Mode20.getMode20Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Mode20 valueOf(String string) {
        long l = longValue ^ 0x1D59E3FFCA29L;
        return Enum.valueOf(Mode20.class, string);
    }

    private Mode20() {
        int n2 = n;
        Mode20 mode20 = this;
    }

    public static Mode20[] values() {
        long l = longValue ^ 0x55B96C8E4A89L;
        return (Mode20[])CONST_2265.clone();
    }

    private static String calcString_535(byte[] byArray) {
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

    private static int calcInt_744(long l, long l2) {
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
            case 1 -> 48;
            case 2 -> 56;
            case 3 -> 42;
            case 4 -> 62;
            case 5 -> 28;
            case 6 -> 39;
            case 7 -> 63;
            case 8 -> 52;
            case 9 -> 7;
            case 10 -> 16;
            case 11 -> 22;
            case 12 -> 26;
            case 13 -> 4;
            case 14 -> 21;
            case 15 -> 50;
            case 16 -> 58;
            case 17 -> 18;
            case 18 -> 5;
            case 19 -> 33;
            case 20 -> 34;
            case 21 -> 44;
            case 22 -> 0;
            case 23 -> 40;
            case 24 -> 24;
            case 25 -> 29;
            case 26 -> 10;
            case 27 -> 61;
            case 28 -> 43;
            case 29 -> 14;
            case 30 -> 51;
            case 31 -> 17;
            case 32 -> 19;
            case 33 -> 35;
            case 34 -> 38;
            case 35 -> 47;
            case 36 -> 36;
            case 37 -> 60;
            case 38 -> 6;
            case 39 -> 1;
            case 40 -> 30;
            case 41 -> 49;
            case 42 -> 32;
            case 43 -> 59;
            case 44 -> 37;
            case 45 -> 3;
            case 46 -> 11;
            case 47 -> 41;
            case 48 -> 53;
            case 49 -> 8;
            case 50 -> 9;
            case 51 -> 57;
            case 52 -> 31;
            case 53 -> 13;
            case 54 -> 54;
            case 55 -> 55;
            case 56 -> 12;
            case 57 -> 45;
            case 58 -> 46;
            case 59 -> 15;
            case 60 -> 2;
            case 61 -> 20;
            case 62 -> 23;
            default -> 25;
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
        Mode20.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_628() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\nlj\u001cZ)\u0016vh@@=\u0006u#QD5\u0000py\u001cA1\u0015r#\u021c";
        objectArray[1] = "J\u001f0\u0001j+c&,\u001bhwy2<\u0018#f}::\u001dy+x>/\u001f#\u022b*";
        objectArray[2] = "-jT\u0014%\u0010&eE[N\u00122f";
        objectArray[3] = "\u001a\u0007jn(\\\u0011\b{!E\\\u0011\u0015o";
        objectArray[4] = "Xz\u0015cFuSu\u0004,;m@r\re";
        objectArray[5] = ":%\u0011X6\u0017\u0013\u001c\rB4K\t\b\u001dA\u007fZ\r\u0000\u001bD%\u0017\b\u0004\u000eF\u007f\u0217Z";
        objectArray[6] = "%z:*bG9`8vxS)csg\u007f@/&(py^9&\u0010edZ\u001f|4hc";
        objectArray[7] = "\u001aO}CB\u0017\u0006U\u007f\u001fX\u0003\u0016V4\u000e\\\u000b\u0010SnCQ\u0012\u001c\u0013h\b^\u0006\u0010O4)B\u0003\u0002pu\tU";
        objectArray[8] = "Oo!c\u001c\u001aD`0,}\u0014Ok4v";
        objectArray[9] = "\u0015l\\>VZL>\tB-`,\u0018~\u0006kDG6K\u007f\u0016\u001d\u0015c";
        objectArray[10] = "SM\u000e4\u0001nZEP.{-\u0003S\u00172<=j\rZg\u0017c\u0011X[0\u0003SPL\u0012\"C6\u0015NR<{j\u0010S\u0001%Fc\u0018\r\u001b_";
        objectArray[11] = "F\u0010(8J!\u001fB}D\u0518\\\u001e[:=O2\\Q><";
        objectArray[12] = " |8Fhpy.m:\u0014K\u0018\u0011\u001a|\t\r |8Fhpy.m";
        objectArray[13] = "r\u0002o=\u001b~+P:A\u0478\u0003*I}8\u001emhCy9&";
        objectArray[14] = "\u001c2-I^Y\u001b!.\u001e$\r b*_Y\u0019E'(\u001fG!\u001a#)Z\u001cD_!iD$";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "X\u000e}gHf]Aq\u007f12dDanL&\u0001\u0001c.R\u001e^\u0005bk\t{\u001b\u0007\"u1";
    }

    private static Class calcClass_555(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode20.calcInt_744(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode20.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1665(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1666(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1667(long l, long l2) {
        int n = Mode20.calcInt_744(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode20.calcClass_555(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode20.calcClass_555(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode20.calcField_1665(clazz3, string2, clazz2)) != null) {
                    Mode20.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode20.calcField_1666(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode20.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode20.calcClass_555(617902149936656L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1665(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1666(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1667(long l, long l2) {
        int n = Mode20.calcInt_744(l, l2);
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
                clazz3 = Mode20.calcClass_555(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode20.calcClass_555(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode20.calcMethod_1665(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode20.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode20.calcClass_555(617902149936656L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode20.calcMethod_1666(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode20.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode20.calcClass_555(617902149936656L, 0L);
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

    private static MethodHandle calcMethodHandle_555(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ce' || c == '$' || c == '\u00df' || c == '\u00c8') {
                field = Mode20.calcField_1667(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ce' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '$' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00df' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode20.calcMethod_1667(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'P' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_742(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode20.calcMethodHandle_555(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_834(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode20.class, "calcObject_742", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

