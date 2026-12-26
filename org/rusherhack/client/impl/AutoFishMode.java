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

public final class AutoFishMode
extends Enum<AutoFishMode> {
    public static final /* enum */ AutoFishMode PARTICLE;
    public static final /* enum */ AutoFishMode SOUND;
    public static final /* enum */ AutoFishMode NORMAL;
    private static final /* synthetic */ AutoFishMode[] CONST_1018;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(3301505748544623488L, -7273936932502746925L, MethodHandles.lookup().lookupClass()).calcLong_10(48612220988459L);
        long l = longValue ^ 0x51D1A21AF2AAL;
        listOfObject = new Object[17];
        listOfString = new String[17];
        AutoFishMode.doVoid_348();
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
        String string = "\u007fa8\u000e#\u0085t9\u00a6\u00a8\u00bc\u00fe\u0013s\u0093\u00e4\b^\u00e8ME\u00e9\u009d\u000b_\b\u00e76i\u00f18\u0091\u001a\u00cf";
        int n2 = "\u007fa8\u000e#\u0085t9\u00a6\u00a8\u00bc\u00fe\u0013s\u0093\u00e4\b^\u00e8ME\u00e9\u009d\u000b_\b\u00e76i\u00f18\u0091\u001a\u00cf".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = AutoFishMode.calcString_217(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new AutoFishMode();
                PARTICLE = new AutoFishMode();
                SOUND = new AutoFishMode();
                CONST_1018 = AutoFishMode.getAutoFishModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ AutoFishMode[] getAutoFishModeArray() {
        long l = longValue ^ 0x75AECE5D8A5CL;
        AutoFishMode[] autoFishModeArray = new AutoFishMode[3];
        autoFishModeArray[3 ^ 3] = NORMAL;
        autoFishModeArray[2 ^ 3] = PARTICLE;
        autoFishModeArray[2] = SOUND;
        return autoFishModeArray;
    }

    private AutoFishMode() {
        int n2 = n;
        AutoFishMode autoFishMode = this;
    }

    public static AutoFishMode[] values() {
        long l = longValue ^ 0x4305757ACE8EL;
        return (AutoFishMode[])CONST_1018.clone();
    }

    public static AutoFishMode valueOf(String string) {
        long l = longValue ^ 0x3199177A1941L;
        return Enum.valueOf(AutoFishMode.class, string);
    }

    private static String calcString_217(byte[] byArray) {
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

    private static int calcInt_361(long l, long l2) {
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
            case 0 -> 60;
            case 1 -> 32;
            case 2 -> 12;
            case 3 -> 10;
            case 4 -> 8;
            case 5 -> 6;
            case 6 -> 4;
            case 7 -> 11;
            case 8 -> 34;
            case 9 -> 38;
            case 10 -> 15;
            case 11 -> 0;
            case 12 -> 3;
            case 13 -> 41;
            case 14 -> 23;
            case 15 -> 30;
            case 16 -> 37;
            case 17 -> 55;
            case 18 -> 47;
            case 19 -> 13;
            case 20 -> 17;
            case 21 -> 14;
            case 22 -> 5;
            case 23 -> 29;
            case 24 -> 62;
            case 25 -> 59;
            case 26 -> 63;
            case 27 -> 57;
            case 28 -> 9;
            case 29 -> 21;
            case 30 -> 61;
            case 31 -> 35;
            case 32 -> 50;
            case 33 -> 43;
            case 34 -> 7;
            case 35 -> 33;
            case 36 -> 45;
            case 37 -> 28;
            case 38 -> 25;
            case 39 -> 16;
            case 40 -> 18;
            case 41 -> 27;
            case 42 -> 46;
            case 43 -> 48;
            case 44 -> 31;
            case 45 -> 40;
            case 46 -> 24;
            case 47 -> 26;
            case 48 -> 1;
            case 49 -> 49;
            case 50 -> 51;
            case 51 -> 53;
            case 52 -> 58;
            case 53 -> 42;
            case 54 -> 39;
            case 55 -> 22;
            case 56 -> 56;
            case 57 -> 2;
            case 58 -> 54;
            case 59 -> 19;
            case 60 -> 36;
            case 61 -> 20;
            case 62 -> 44;
            default -> 52;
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
        AutoFishMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_348() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u00143:\u0018>I\b)8D$]\u0018*sU U\u001e/)\u0018%Q\u000b-sO";
        objectArray[1] = "`|}YK|IEaCI SQq@\u00021WYwEX|R]bG\u0002+\u0000";
        objectArray[2] = "5k\u0004W\u001b3)q\u0006\u000b\u0001'9rM\u001a\u0005/?w\u0017W\b637\u0016\r\u0000*)7\f\u001b\u0003#9m\u0010W9*;`\u0006\u000b$#)j\u0002\u001e\f";
        objectArray[3] = "\u0005\u0017\u0014s\u0007\u0017\u000e\u0018\u0005<z\u000f\u001d\u001f\fu";
        objectArray[4] = "-4b\n-s1.`V7g!-+G0t'hpP6j1hHE+n\u00172lH,";
        objectArray[5] = "d/*\u0006\"@M\u00166\u001c \u001cW\u0002&\u001fk\rS\n \u001a1@V\u000e5\u0018k\u0017\u0004";
        objectArray[6] = "1d\u001cn\u0007w:k\r!lu.h";
        objectArray[7] = "v\u001d(NH\u0011}\u00129\u0001%\u0011}\u000f-";
        objectArray[8] = "BFhMdOIIy\u0002\u0005ABB}X";
        objectArray[9] = "2*qT\u001bLics%\u04a92hhu]TM&2tK";
        objectArray[10] = "\"LI(\u001e0y\u0005KY(\t\u001eq<\u001dn(<\b\u0004)\u0010su\n";
        objectArray[11] = "o]qD@i4\u0014s5\u0126\u00175\u001fuM\u000fh{Et[0";
        objectArray[12] = "j\r3FLv=\u0007qS<l?\u0003<Y{|VZ+\u000b\u0001ql[.ZZ\u0012l\u0003;H\u0003\",\u0007;\u000f<.<\u00153DXy6W&4";
        objectArray[13] = "\u001cq\u000eg\u001b\u0011G8\f\u00163& Us]/\"zoJ*\u001a\u001f\u00044\u0003(";
        objectArray[14] = "A\u001e\\^\u000b|\u001aW^/ Ez ,/\u001dz\u001b\u0017\u0010QF3\u0019";
        objectArray[15] = "774IV o/{@57\u000esmCI$>3iC\u000e\u001b4-sE\n+t)s\u00025";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "QG,\u00069 \u0011G#\u0001Clk\u0000*\u0016?\u007f[@.\u0016x@Q^4\u0010|p\u0011Z4WC";
    }

    private static Class calcClass_313(long l, long l2) {
        Class<?> clazz = null;
        int n = AutoFishMode.calcInt_361(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AutoFishMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_939(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_940(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_941(long l, long l2) {
        int n = AutoFishMode.calcInt_361(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoFishMode.calcClass_313(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoFishMode.calcClass_313(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoFishMode.calcField_939(clazz3, string2, clazz2)) != null) {
                    AutoFishMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoFishMode.calcField_940(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoFishMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoFishMode.calcClass_313(590861675800359L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_939(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_940(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_941(long l, long l2) {
        int n = AutoFishMode.calcInt_361(l, l2);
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
                clazz3 = AutoFishMode.calcClass_313(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoFishMode.calcClass_313(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoFishMode.calcMethod_939(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoFishMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoFishMode.calcClass_313(590861675800359L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoFishMode.calcMethod_940(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoFishMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoFishMode.calcClass_313(590861675800359L, 0L);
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

    private static MethodHandle calcMethodHandle_313(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'd' || c == '\u00e7' || c == '\u00d5' || c == 'O') {
                field = AutoFishMode.calcField_941(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e7' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AutoFishMode.calcMethod_941(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00df' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'S' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_387(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoFishMode.calcMethodHandle_313(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_410(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoFishMode.class, "calcObject_387", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

