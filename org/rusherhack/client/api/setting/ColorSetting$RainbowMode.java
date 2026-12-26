/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.setting;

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

public final class ColorSetting$RainbowMode
extends Enum<ColorSetting$RainbowMode> {
    public static final /* enum */ ColorSetting$RainbowMode RAINBOW;
    public static final /* enum */ ColorSetting$RainbowMode DEFAULT;
    public static final /* enum */ ColorSetting$RainbowMode GRADIENT;
    private static final /* synthetic */ ColorSetting$RainbowMode[] CONST_225;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static ColorSetting$RainbowMode valueOf(String string) {
        long l = longValue ^ 0x44B618E15FD9L;
        return Enum.valueOf(ColorSetting$RainbowMode.class, string);
    }

    private ColorSetting$RainbowMode() {
        int n2 = n;
        ColorSetting$RainbowMode colorSetting$RainbowMode = this;
    }

    private static /* synthetic */ ColorSetting$RainbowMode[] getColorSettingRainbowModeArray() {
        long l = longValue ^ 0x40CB073C6F90L;
        ColorSetting$RainbowMode[] colorSetting$RainbowModeArray = new ColorSetting$RainbowMode[3];
        colorSetting$RainbowModeArray[2 & 5] = DEFAULT;
        colorSetting$RainbowModeArray[4 ^ 5] = RAINBOW;
        colorSetting$RainbowModeArray[2] = GRADIENT;
        return colorSetting$RainbowModeArray;
    }

    public static ColorSetting$RainbowMode[] values() {
        long l = longValue ^ 0x39F478167AC8L;
        return (ColorSetting$RainbowMode[])CONST_225.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-149913537846557909L, 4549357267329566173L, MethodHandles.lookup().lookupClass()).calcLong_10(250565606636597L);
        long l = longValue ^ 0x2FDC2218671CL;
        listOfObject = new Object[15];
        listOfString = new String[15];
        ColorSetting$RainbowMode.doVoid_113();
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
        String string = "B,\u00bb \r\u00d4\u009fR\u0010\u0002\u00bbk\u00c0?\u000fa\u00ff^\u00d6\\:v!D\u001a\b\u00f5c\u00c7EV;Pu";
        int n2 = "B,\u00bb \r\u00d4\u009fR\u0010\u0002\u00bbk\u00c0?\u000fa\u00ff^\u00d6\\:v!D\u001a\b\u00f5c\u00c7EV;Pu".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ColorSetting$RainbowMode.calcString_62(byArray3).intern();
            if ((n4 += n3) >= n2) {
                DEFAULT = new ColorSetting$RainbowMode();
                RAINBOW = new ColorSetting$RainbowMode();
                GRADIENT = new ColorSetting$RainbowMode();
                CONST_225 = ColorSetting$RainbowMode.getColorSettingRainbowModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_62(byte[] byArray) {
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

    private static int calcInt_119(long l, long l2) {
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
            case 1 -> 15;
            case 2 -> 23;
            case 3 -> 32;
            case 4 -> 6;
            case 5 -> 7;
            case 6 -> 49;
            case 7 -> 13;
            case 8 -> 11;
            case 9 -> 51;
            case 10 -> 58;
            case 11 -> 3;
            case 12 -> 28;
            case 13 -> 8;
            case 14 -> 41;
            case 15 -> 19;
            case 16 -> 48;
            case 17 -> 54;
            case 18 -> 46;
            case 19 -> 9;
            case 20 -> 38;
            case 21 -> 22;
            case 22 -> 39;
            case 23 -> 59;
            case 24 -> 26;
            case 25 -> 29;
            case 26 -> 21;
            case 27 -> 17;
            case 28 -> 16;
            case 29 -> 20;
            case 30 -> 56;
            case 31 -> 42;
            case 32 -> 18;
            case 33 -> 24;
            case 34 -> 50;
            case 35 -> 35;
            case 36 -> 55;
            case 37 -> 4;
            case 38 -> 14;
            case 39 -> 31;
            case 40 -> 10;
            case 41 -> 40;
            case 42 -> 5;
            case 43 -> 63;
            case 44 -> 2;
            case 45 -> 53;
            case 46 -> 25;
            case 47 -> 33;
            case 48 -> 37;
            case 49 -> 52;
            case 50 -> 0;
            case 51 -> 1;
            case 52 -> 36;
            case 53 -> 61;
            case 54 -> 34;
            case 55 -> 47;
            case 56 -> 62;
            case 57 -> 30;
            case 58 -> 60;
            case 59 -> 45;
            case 60 -> 44;
            case 61 -> 12;
            case 62 -> 43;
            default -> 57;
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
        ColorSetting$RainbowMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_113() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\t\u001by\u0004[T\u0015\u0001{XA@\u0005\u00020IEH\u0003\u0007j\u0004HQ\u000fGmO]U\u000f\u0007y\u0004jN\n\u0006lyLU\u0012\u0000pM\rs\u0007\u0000pHFV+\u0006zO";
        objectArray[1] = "f%\u0001\u0007.[O\u001c\u001d\u001d,\u0007U\b\r\u001eg\u0016Q\u0000\u000b\u001b=[\\\u0019\u0007[:\u0010I\u001d\u0007\u001b.[~\u0006\u0002\u001a;&X\u001d\u001a\u001c'\u0012\u0019;\u000f\u001c'\u0017R\u001e#\u001a-\u0010\u0006";
        objectArray[2] = "bA*\u0012pF~[(NjRnXc_mAh\u001d.So^l])\u0012gKnV=Hk\\c@cxk@}R9_jvuP(LvZb]";
        objectArray[3] = "F1\n|z`M>\u001b3\u0007x^9\u0012z";
        objectArray[4] = "`HJCq>kG[\f\u001a<\u007fD";
        objectArray[5] = "9?Hq^T20Y>3T2-M";
        objectArray[6] = "\u0012>N\u001c/i;\u0007R\u0006-5!\u0013B\u0005f$%\u001bD\u0000<i(\u0002H@;\"=\u0006H\u0000/i\n\u001dM\u0001:\u0014,\u0006U\u0007& m @\u0007&%&\u0005l\u0001,\"r";
        objectArray[7] = "\u000ezgl8I\u0005uv#YG\u000e~ry";
        objectArray[8] = "\u007f!A?7/p6\u0010\u0005E\u0016[\u0006>HL\u0010\u0012'\u0014;0qq(\u0003j";
        objectArray[9] = "J\u000fk%d>E\u0018:\u001f\u02fb]\u001b\u001c<{e&\u001fTh{Y";
        objectArray[10] = "U\u0014BQJ\u000eZ\u0003\u0013k; v6!/+mU\u0014BQJ\u000eZ\u0003\u0013";
        objectArray[11] = "aLb#Q\u000en[3\u0019\u04c7m0_5}P\u00164\u0017a}";
        objectArray[12] = "8)&`U%=gl7<7j|`6{'\u0003#|7N4`vm:YI9xg&R(='s&<r2#&2Pw|iq[";
        objectArray[13] = "iUj\u001cZ\u0002:\\-\u001b3\u0010SW4\u0002NR2Sk\u0016N<i\r.\u0005]]mR:\u00053";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "\u000e\u007fePUh\u0001h4j2B\"R\u0011-7\u000b\u000e\u007fePUh\u0001h4";
    }

    private static Class calcClass_113(long l, long l2) {
        Class<?> clazz = null;
        int n = ColorSetting$RainbowMode.calcInt_119(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ColorSetting$RainbowMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_339(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_340(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_341(long l, long l2) {
        int n = ColorSetting$RainbowMode.calcInt_119(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorSetting$RainbowMode.calcClass_113(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorSetting$RainbowMode.calcClass_113(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorSetting$RainbowMode.calcField_339(clazz3, string2, clazz2)) != null) {
                    ColorSetting$RainbowMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorSetting$RainbowMode.calcField_340(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorSetting$RainbowMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorSetting$RainbowMode.calcClass_113(559571044247518L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_339(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_340(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_341(long l, long l2) {
        int n = ColorSetting$RainbowMode.calcInt_119(l, l2);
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
                clazz3 = ColorSetting$RainbowMode.calcClass_113(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorSetting$RainbowMode.calcClass_113(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorSetting$RainbowMode.calcMethod_339(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorSetting$RainbowMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorSetting$RainbowMode.calcClass_113(559571044247518L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorSetting$RainbowMode.calcMethod_340(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorSetting$RainbowMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorSetting$RainbowMode.calcClass_113(559571044247518L, 0L);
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

    private static MethodHandle calcMethodHandle_113(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'n' || c == '\u00a3' || c == 'P' || c == 'Z') {
                field = ColorSetting$RainbowMode.calcField_341(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'n' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'P' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ColorSetting$RainbowMode.calcMethod_341(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ee' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ea' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_135(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ColorSetting$RainbowMode.calcMethodHandle_113(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_138(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ColorSetting$RainbowMode.class, "calcObject_135", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

