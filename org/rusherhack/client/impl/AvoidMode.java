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

public final class AvoidMode
extends Enum<AvoidMode> {
    public static final /* enum */ AvoidMode AVOID;
    public static final /* enum */ AvoidMode OFF;
    private static final /* synthetic */ AvoidMode[] CONST_1710;
    public static final /* enum */ AvoidMode AGGRAVATE;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static AvoidMode[] values() {
        long l = longValue ^ 0x12D34F1DF013L;
        return (AvoidMode[])CONST_1710.clone();
    }

    private AvoidMode() {
        int n2 = n;
        AvoidMode avoidMode = this;
    }

    public static AvoidMode valueOf(String string) {
        long l = longValue ^ 0x3F8490B42096L;
        return Enum.valueOf(AvoidMode.class, string);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(5115457621566580065L, 4331104363921513343L, MethodHandles.lookup().lookupClass()).calcLong_10(221862127537112L);
        long l = longValue ^ 0x21A878C05E1BL;
        listOfObject = new Object[17];
        listOfString = new String[17];
        AvoidMode.doVoid_496();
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
        String string = "\u000f\u00c2m\u00a8Q@.\u008f\u00f1\u0088\u00c5\u0091F\u00e1\u00b8\u00a6\b\u00d1\u00ecv\u00c2Y\u00ee\u00bet\b\u00ed\u00fa\u00e52z\u000f0v";
        int n2 = "\u000f\u00c2m\u00a8Q@.\u008f\u00f1\u0088\u00c5\u0091F\u00e1\u00b8\u00a6\b\u00d1\u00ecv\u00c2Y\u00ee\u00bet\b\u00ed\u00fa\u00e52z\u000f0v".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = AvoidMode.calcString_367(byArray3).intern();
            if ((n4 += n3) >= n2) {
                OFF = new AvoidMode();
                AVOID = new AvoidMode();
                AGGRAVATE = new AvoidMode();
                CONST_1710 = AvoidMode.getAvoidModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ AvoidMode[] getAvoidModeArray() {
        long l = longValue ^ 0x35A76B6FF2ECL;
        AvoidMode[] avoidModeArray = new AvoidMode[3];
        avoidModeArray[3 & 4] = OFF;
        avoidModeArray[3 & 5] = AVOID;
        avoidModeArray[2] = AGGRAVATE;
        return avoidModeArray;
    }

    private static String calcString_367(byte[] byArray) {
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

    private static int calcInt_563(long l, long l2) {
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
            case 0 -> 38;
            case 1 -> 50;
            case 2 -> 21;
            case 3 -> 45;
            case 4 -> 17;
            case 5 -> 13;
            case 6 -> 56;
            case 7 -> 18;
            case 8 -> 59;
            case 9 -> 51;
            case 10 -> 3;
            case 11 -> 23;
            case 12 -> 58;
            case 13 -> 27;
            case 14 -> 1;
            case 15 -> 44;
            case 16 -> 57;
            case 17 -> 20;
            case 18 -> 53;
            case 19 -> 24;
            case 20 -> 63;
            case 21 -> 26;
            case 22 -> 35;
            case 23 -> 14;
            case 24 -> 0;
            case 25 -> 15;
            case 26 -> 60;
            case 27 -> 48;
            case 28 -> 16;
            case 29 -> 22;
            case 30 -> 2;
            case 31 -> 62;
            case 32 -> 34;
            case 33 -> 7;
            case 34 -> 43;
            case 35 -> 32;
            case 36 -> 6;
            case 37 -> 36;
            case 38 -> 5;
            case 39 -> 19;
            case 40 -> 30;
            case 41 -> 61;
            case 42 -> 4;
            case 43 -> 8;
            case 44 -> 41;
            case 45 -> 39;
            case 46 -> 25;
            case 47 -> 46;
            case 48 -> 55;
            case 49 -> 52;
            case 50 -> 12;
            case 51 -> 49;
            case 52 -> 33;
            case 53 -> 31;
            case 54 -> 11;
            case 55 -> 37;
            case 56 -> 10;
            case 57 -> 47;
            case 58 -> 29;
            case 59 -> 9;
            case 60 -> 54;
            case 61 -> 28;
            case 62 -> 40;
            default -> 42;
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
        AvoidMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_496() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0017\u001e+k\u001d%\u000b\u0004)7\u00071\u001b\u0007b&\u00039\u001d\u00028k\u0006=\b\u0000b\u0134";
        objectArray[1] = "^\u001fD1nOw&X+l\u0013m2H('\u0002i:N-}Ol>[/'\u0110>";
        objectArray[2] = "\u0010(\u001cj\u000bT\f2\u001e6\u0011@\u001c1U'\u0015H\u001a4\u000fj\u0010L\u000f6U\u0085";
        objectArray[3] = "ws0\tt\u0017||!F\t\u000fo{(\u000f";
        objectArray[4] = "'#\u0014\u001a\u000b\r;9\u0016F\u0011\u0019+:]W\u0015\u0011-?\u0007\u001a\u0018\b!\u007f\u0006@\u0010\u0014;\u007f\u001cV\u0013\u001d+%\u0000\u001a*\u001b:>\u001fX\u001b\u0019:";
        objectArray[5] = "\u007f>!/7iV\u0007=555L\u0013-6~$H\u001b+3$iM\u001f>1~\u0136\u001f";
        objectArray[6] = "\u0002&`}\u0011N\t)q2zL\u001d*";
        objectArray[7] = "D*\t\b|hO%\u0018G\u0011hO8\f";
        objectArray[8] = "\u0013Oc$|\u0018\u0018@rk\u001d\u0016\u0013Kv1";
        objectArray[9] = "\u007f\u0016qU:<r\\6-\u0185\u0004r]6Kz??[5A@";
        objectArray[10] = "70W\u001bM\\:z\u0010c\u04dfd:{\u0010\u0005\r_w}\u0013\u000f";
        objectArray[11] = "co\f\t\t\u0019n%Kq4o\u001c\u001fB\u0001\fY('OKK";
        objectArray[12] = "E\r\u000e?\fe\u000e\u0002T%`\u04e2|WQ5Ps\u0018\u001f\u0006f\u0006\u0014FS\u0000j\u0007p\u000e\u0004S<`";
        objectArray[13] = "8)\u001cjO&5c[\u0012|@N\u0018/\u0012\u0004nv!\u0019*\t$1";
        objectArray[14] = "E,\u0005H49EpNDZy\u0010)BU\u001diyp\u0004S8k\u0018 [\u0005$\u0007CsP\b=c\u000b$\u0003^Z;\u0018wOVd;D<C8";
        objectArray[15] = "y*T\u000bdjt`\u0013sW\u001d\u0007\u0000b-W\u000e\u0005Z\u001a\u0003a*2b\u0017I&";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "stm~\u001aE#gsva\u0019H!7)QR,i`z\u00075r%fv\u0006Q:r5 a";
    }

    private static Class calcClass_434(long l, long l2) {
        Class<?> clazz = null;
        int n = AvoidMode.calcInt_563(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AvoidMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1302(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1303(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1304(long l, long l2) {
        int n = AvoidMode.calcInt_563(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = AvoidMode.calcClass_434(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AvoidMode.calcClass_434(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AvoidMode.calcField_1302(clazz3, string2, clazz2)) != null) {
                    AvoidMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AvoidMode.calcField_1303(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AvoidMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AvoidMode.calcClass_434(628727156419061L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1302(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1303(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1304(long l, long l2) {
        int n = AvoidMode.calcInt_563(l, l2);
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
                clazz3 = AvoidMode.calcClass_434(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AvoidMode.calcClass_434(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AvoidMode.calcMethod_1302(clazz, string, clazz2, n2, classArray2)) != null) {
                        AvoidMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AvoidMode.calcClass_434(628727156419061L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AvoidMode.calcMethod_1303(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AvoidMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AvoidMode.calcClass_434(628727156419061L, 0L);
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

    private static MethodHandle calcMethodHandle_434(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fc' || c == '\u00f6' || c == 'm' || c == '\u00cd') {
                field = AvoidMode.calcField_1304(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'm' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AvoidMode.calcMethod_1304(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'F' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '$' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_563(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AvoidMode.calcMethodHandle_434(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_627(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AvoidMode.class, "calcObject_563", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

