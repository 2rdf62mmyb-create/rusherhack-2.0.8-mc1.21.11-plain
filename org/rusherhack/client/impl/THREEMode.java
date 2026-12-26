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

public final class THREEMode
extends Enum<THREEMode> {
    public static final /* enum */ THREEMode TWO;
    public static final /* enum */ THREEMode THREE;
    private static final /* synthetic */ THREEMode[] CONST_1418;
    public static final /* enum */ THREEMode ONE;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private THREEMode() {
        int n2 = n;
        THREEMode tHREEMode = this;
    }

    public static THREEMode valueOf(String string) {
        long l = longValue ^ 0x2CF722E30842L;
        return Enum.valueOf(THREEMode.class, string);
    }

    private static /* synthetic */ THREEMode[] getTHREEModeArray() {
        long l = longValue ^ 0x3CAC195BB261L;
        THREEMode[] tHREEModeArray = new THREEMode[3];
        tHREEModeArray[3 >> 2] = ONE;
        tHREEModeArray[5 >> 2] = TWO;
        tHREEModeArray[2] = THREE;
        return tHREEModeArray;
    }

    public static THREEMode[] values() {
        long l = longValue ^ 0x7EE97E5EF797L;
        return (THREEMode[])CONST_1418.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-8965727754487852917L, -6525914275841015093L, MethodHandles.lookup().lookupClass()).calcLong_10(217161954222390L);
        long l = longValue ^ 0x35487AB778F4L;
        listOfObject = new Object[17];
        listOfString = new String[17];
        THREEMode.doVoid_462();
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
        String string = "\u00a2L]i\u00aeM\u00e4\u00ff\b\u00f3MDh\u00e5\u00d2L\u00ac\b\u000f\u001c\u00d8'\u00b6_K\u00cd";
        int n2 = "\u00a2L]i\u00aeM\u00e4\u00ff\b\u00f3MDh\u00e5\u00d2L\u00ac\b\u000f\u001c\u00d8'\u00b6_K\u00cd".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = THREEMode.calcString_333(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ONE = new THREEMode();
                TWO = new THREEMode();
                THREE = new THREEMode();
                CONST_1418 = THREEMode.getTHREEModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_333(byte[] byArray) {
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

    private static int calcInt_512(long l, long l2) {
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
            case 0 -> 1;
            case 1 -> 56;
            case 2 -> 10;
            case 3 -> 29;
            case 4 -> 62;
            case 5 -> 28;
            case 6 -> 35;
            case 7 -> 0;
            case 8 -> 55;
            case 9 -> 44;
            case 10 -> 54;
            case 11 -> 43;
            case 12 -> 38;
            case 13 -> 41;
            case 14 -> 26;
            case 15 -> 39;
            case 16 -> 27;
            case 17 -> 19;
            case 18 -> 3;
            case 19 -> 5;
            case 20 -> 12;
            case 21 -> 24;
            case 22 -> 25;
            case 23 -> 49;
            case 24 -> 17;
            case 25 -> 45;
            case 26 -> 47;
            case 27 -> 63;
            case 28 -> 36;
            case 29 -> 2;
            case 30 -> 32;
            case 31 -> 9;
            case 32 -> 16;
            case 33 -> 50;
            case 34 -> 59;
            case 35 -> 15;
            case 36 -> 37;
            case 37 -> 21;
            case 38 -> 33;
            case 39 -> 46;
            case 40 -> 11;
            case 41 -> 13;
            case 42 -> 30;
            case 43 -> 34;
            case 44 -> 23;
            case 45 -> 60;
            case 46 -> 48;
            case 47 -> 58;
            case 48 -> 52;
            case 49 -> 61;
            case 50 -> 8;
            case 51 -> 18;
            case 52 -> 14;
            case 53 -> 40;
            case 54 -> 31;
            case 55 -> 6;
            case 56 -> 7;
            case 57 -> 57;
            case 58 -> 4;
            case 59 -> 51;
            case 60 -> 20;
            case 61 -> 53;
            case 62 -> 42;
            default -> 22;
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
        THREEMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_462() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "/\u0010kuYh$\u001fz:2j0\u001c";
        objectArray[1] = "6kW\u0010\u0006==dF_k==yR";
        objectArray[2] = "\u0017iz\u001e\u0018V\u001cfkQeN\u000fab\u0018";
        objectArray[3] = "#\u0002Pa!L?\u0018R=;X/\u001b\u0019,?P)\u001eCa2I%^B;:U?^X-9\\/\u0004Da\u0003U-\tR=\u001aW<\u0005C";
        objectArray[4] = "}. \n\u0018\ta4\"V\u0002\u001dq7iG\u0006\u0015w23\n\u0003\u0011b0i\u0168";
        objectArray[5] = "X\u000b!e9\u0011q2=\u007f;Mk&-|p\\o.+y*\u0011j*>{p\u01738";
        objectArray[6] = "5k\"FE5)q \u001a_!9rk\u000bX2?7 \u001eR..76\u001dU39k,\nRn\tl'\u001bT23{ \u001au!)|";
        objectArray[7] = "NU/&j\u0012gl3<hN}x#?#_yp%:y\u0012|t08#\u0170.";
        objectArray[8] = "/\u0005'Ot=$\n6\u0000\u00153/\u00012Z";
        objectArray[9] = "t^a{G,4J;h-\u001b\u0011gQ;Sw4J:{G-'";
        objectArray[10] = "C'w4\u001ab\u001d p\u000eTm\u001bapID\u0004Fwt1Ix\u0019%|v*=\u0004%|g\u0017j\u0006{\"\u000e\u0016?\u0015&-hH8\u0012\u001c";
        objectArray[11] = "kDA0x|+P\u001b#\u0012\u0472Q\u0007L7vl.S\u000b+{\u0017";
        objectArray[12] = "Vo\u0000wmCSd\u0002!\u0010\u001fl;\u0001rqZQl\u0003,/3UyC*y\u000e\u0002{\u001dt\u0010";
        objectArray[13] = "\u0006D\u0000Mi\u0006FPZ^\u0003*zw0\r}]FP[Mi\u0007U";
        objectArray[14] = "c@n\nfB#T4\u0019\f\u018aY\u0003c\rhR&W$\u0011e";
        objectArray[15] = "Qj\u001aTI\u001c\u0011~@G#++Ngc#M\u0015$PDH\r\u0001~C";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "F6tky\u001a\u000b1c<\u0017Pzej>v\u0015G2h`(|C'(f~A\u0014%v8\u0017";
    }

    private static Class calcClass_409(long l, long l2) {
        Class<?> clazz = null;
        int n = THREEMode.calcInt_512(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            THREEMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1227(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1228(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1229(long l, long l2) {
        int n = THREEMode.calcInt_512(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = THREEMode.calcClass_409(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = THREEMode.calcClass_409(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = THREEMode.calcField_1227(clazz3, string2, clazz2)) != null) {
                    THREEMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = THREEMode.calcField_1228(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        THREEMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = THREEMode.calcClass_409(602402199259272L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1227(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1228(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1229(long l, long l2) {
        int n = THREEMode.calcInt_512(l, l2);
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
                clazz3 = THREEMode.calcClass_409(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = THREEMode.calcClass_409(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = THREEMode.calcMethod_1227(clazz, string, clazz2, n2, classArray2)) != null) {
                        THREEMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = THREEMode.calcClass_409(602402199259272L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = THREEMode.calcMethod_1228(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        THREEMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = THREEMode.calcClass_409(602402199259272L, 0L);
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

    private static MethodHandle calcMethodHandle_409(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'k' || c == '\u00d8' || c == '\u00d5' || c == '\u00e8') {
                field = THREEMode.calcField_1229(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'k' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = THREEMode.calcMethod_1229(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_525(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = THREEMode.calcMethodHandle_409(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_576(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(THREEMode.class, "calcObject_525", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

