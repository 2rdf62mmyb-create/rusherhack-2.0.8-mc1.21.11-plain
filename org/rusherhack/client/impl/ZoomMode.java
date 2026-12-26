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

public final class ZoomMode
extends Enum<ZoomMode> {
    private static final /* synthetic */ ZoomMode[] CONST_3372;
    public static final /* enum */ ZoomMode HOLD;
    public static final /* enum */ ZoomMode TOGGLE;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static ZoomMode valueOf(String string) {
        long l = longValue ^ 0x5F2D33745A48L;
        return Enum.valueOf(ZoomMode.class, string);
    }

    private ZoomMode() {
        int n2 = n;
        ZoomMode zoomMode = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-4921287727468439949L, 4664814180146348050L, MethodHandles.lookup().lookupClass()).calcLong_10(274947528699386L);
        long l = longValue ^ 0x5D237BC38828L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        ZoomMode.doVoid_926();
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
        String string = "\u0000\u00c9\u00a4\u00d9\u00e8>\u00e9\u00b4\b\u00dbs\u0087l\u00ff\u001a\u008f\u00f3";
        int n2 = "\u0000\u00c9\u00a4\u00d9\u00e8>\u00e9\u00b4\b\u00dbs\u0087l\u00ff\u001a\u008f\u00f3".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ZoomMode.calcString_924(byArray3).intern();
            if ((n4 += n3) >= n2) {
                HOLD = new ZoomMode();
                TOGGLE = new ZoomMode();
                CONST_3372 = ZoomMode.getZoomModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ ZoomMode[] getZoomModeArray() {
        long l = longValue ^ 0x3D3F55CFF479L;
        ZoomMode[] zoomModeArray = new ZoomMode[2];
        zoomModeArray[2 & 5] = HOLD;
        zoomModeArray[5 >> 2] = TOGGLE;
        return zoomModeArray;
    }

    public static ZoomMode[] values() {
        long l = longValue ^ 0x78BDDE9EC9CBL;
        return (ZoomMode[])CONST_3372.clone();
    }

    private static String calcString_924(byte[] byArray) {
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

    private static int calcInt_1146(long l, long l2) {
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
            case 0 -> 18;
            case 1 -> 36;
            case 2 -> 59;
            case 3 -> 53;
            case 4 -> 2;
            case 5 -> 27;
            case 6 -> 34;
            case 7 -> 44;
            case 8 -> 29;
            case 9 -> 41;
            case 10 -> 24;
            case 11 -> 19;
            case 12 -> 10;
            case 13 -> 39;
            case 14 -> 3;
            case 15 -> 45;
            case 16 -> 52;
            case 17 -> 37;
            case 18 -> 1;
            case 19 -> 4;
            case 20 -> 23;
            case 21 -> 58;
            case 22 -> 26;
            case 23 -> 33;
            case 24 -> 30;
            case 25 -> 50;
            case 26 -> 31;
            case 27 -> 43;
            case 28 -> 60;
            case 29 -> 54;
            case 30 -> 62;
            case 31 -> 35;
            case 32 -> 25;
            case 33 -> 21;
            case 34 -> 57;
            case 35 -> 20;
            case 36 -> 22;
            case 37 -> 6;
            case 38 -> 7;
            case 39 -> 55;
            case 40 -> 48;
            case 41 -> 0;
            case 42 -> 11;
            case 43 -> 5;
            case 44 -> 28;
            case 45 -> 40;
            case 46 -> 63;
            case 47 -> 17;
            case 48 -> 32;
            case 49 -> 12;
            case 50 -> 46;
            case 51 -> 47;
            case 52 -> 42;
            case 53 -> 13;
            case 54 -> 14;
            case 55 -> 15;
            case 56 -> 56;
            case 57 -> 9;
            case 58 -> 51;
            case 59 -> 8;
            case 60 -> 49;
            case 61 -> 16;
            case 62 -> 38;
            default -> 61;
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
        ZoomMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_926() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "}=]\u00047Ta'_X-@q$\u0014I)Hw!N\u0004,Lb#\u0014\u0450";
        objectArray[1] = "~*A\u007fJ\u0012W\u0013]eHNM\u0007Mf\u0003_I\u000fKcY\u0012L\u000b^a\u0003\u0446\u001e";
        objectArray[2] = "\u0019~*2;w\u0012q;}Pu\u0006r";
        objectArray[3] = "RKop[%YD~?6%YYj";
        objectArray[4] = "\u0010\u0018yv<\u007f\u001b\u0017h9Ag\b\u0010ap";
        objectArray[5] = "\u00072\u000e\u0000|m\u001b(\f\\fy\u000b+GMbq\r.\u001d\u0000gu\u0018,G\\kv\f%\u001b\u0000\u0117";
        objectArray[6] = "q$v\u0010\u000fvm>tL\u0015b}=?]\u0011j{8e\u0010\u001cswxdJ\u0014omx~\\\u0017f}\"b\u0010-o\u007f/tL4mn#e";
        objectArray[7] = "Wi9!*]~P%;(\u0001dD58c\u0010`L3=9]eH&?c\u04097";
        objectArray[8] = "\u0003Yj\r*3\bV{BK=\u0003]\u007f\u0018";
        objectArray[9] = "oCs\t{N8S%\u0003\u0010\u0497T\u0007w\u000b,\u0011;Vc\u0000troU|Us\u001d>Aw\r\u0010";
        objectArray[10] = "\u001f\u0015\u0005;Z!M\u0017\u000e#8cO\t\u00127\u007fs&W\u0002?\u0003z@\u000e\u00040S\u001d\u001d\u0004\rf[rL\u0010\u0006>8$^\u0007\u000e8\u0004v\\\f\u0016Z";
        objectArray[11] = "\u0018\u001c5\n\u000bQV\u0005&X;\u0012$C&\u0004\u0007]K\u00122\u000f_>\u001f\u0011-ZXQN\u0005&\u0002;";
        objectArray[12] = "jwA %5{(BQ\u0005BD\\.;\"jqp\u001e*}i";
        objectArray[13] = "x;\u0002\u001bRdid\u0001jn\u0013]\u0013)'2>u3\u001c\n\u0002/*0";
        objectArray[14] = "f\u000b\fS\u007f\u0002wT\u000f\"\u055721\r\u001dP{\t}\u0016\\\u001e";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\r4(\u001c0E\u001ck+m\u0233uZ29\u001f4N\u0016)xQP";
    }

    private static Class calcClass_828(long l, long l2) {
        Class<?> clazz = null;
        int n = ZoomMode.calcInt_1146(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ZoomMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2484(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2485(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2486(long l, long l2) {
        int n = ZoomMode.calcInt_1146(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ZoomMode.calcClass_828(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ZoomMode.calcClass_828(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ZoomMode.calcField_2484(clazz3, string2, clazz2)) != null) {
                    ZoomMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ZoomMode.calcField_2485(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ZoomMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ZoomMode.calcClass_828(573014050201498L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2484(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2485(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2486(long l, long l2) {
        int n = ZoomMode.calcInt_1146(l, l2);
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
                clazz3 = ZoomMode.calcClass_828(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ZoomMode.calcClass_828(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ZoomMode.calcMethod_2484(clazz, string, clazz2, n2, classArray2)) != null) {
                        ZoomMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ZoomMode.calcClass_828(573014050201498L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ZoomMode.calcMethod_2485(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ZoomMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ZoomMode.calcClass_828(573014050201498L, 0L);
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

    private static MethodHandle calcMethodHandle_828(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d3' || c == '\u00f6' || c == 'I' || c == 't') {
                field = ZoomMode.calcField_2486(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'I' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ZoomMode.calcMethod_2486(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'L' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1152(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ZoomMode.calcMethodHandle_828(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1313(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ZoomMode.class, "calcObject_1152", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

