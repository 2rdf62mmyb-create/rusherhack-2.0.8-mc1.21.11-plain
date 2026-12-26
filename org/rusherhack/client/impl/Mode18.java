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

public final class Mode18
extends Enum<Mode18> {
    private static final /* synthetic */ Mode18[] CONST_2158;
    public static final /* enum */ Mode18 NORMAL;
    public static final /* enum */ Mode18 HEALTH;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private Mode18() {
        int n2 = n;
        Mode18 mode18 = this;
    }

    private static /* synthetic */ Mode18[] getMode18Array() {
        long l = longValue ^ 0x1332CF588797L;
        Mode18[] mode18Array = new Mode18[2];
        mode18Array[3 & 4] = NORMAL;
        mode18Array[2 ^ 3] = HEALTH;
        return mode18Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-5108147005482589187L, -1363052707339800081L, MethodHandles.lookup().lookupClass()).calcLong_10(171210215643027L);
        long l = longValue ^ 0x2FE857ECD200L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        Mode18.doVoid_601();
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
        String string = "\u00c0I\u00e3j\u00c4C\u0092d\b\u00e5\u0013\u001f\u00c9\u00ef\u0098B\u0004";
        int n2 = "\u00c0I\u00e3j\u00c4C\u0092d\b\u00e5\u0013\u001f\u00c9\u00ef\u0098B\u0004".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Mode18.calcString_495(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new Mode18();
                HEALTH = new Mode18();
                CONST_2158 = Mode18.getMode18Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Mode18[] values() {
        long l = longValue ^ 0x512755991241L;
        return (Mode18[])CONST_2158.clone();
    }

    public static Mode18 valueOf(String string) {
        long l = longValue ^ 0x1FD2C0231F99L;
        return Enum.valueOf(Mode18.class, string);
    }

    private static String calcString_495(byte[] byArray) {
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

    private static int calcInt_710(long l, long l2) {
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
            case 0 -> 57;
            case 1 -> 32;
            case 2 -> 43;
            case 3 -> 50;
            case 4 -> 27;
            case 5 -> 47;
            case 6 -> 53;
            case 7 -> 22;
            case 8 -> 38;
            case 9 -> 14;
            case 10 -> 12;
            case 11 -> 18;
            case 12 -> 4;
            case 13 -> 29;
            case 14 -> 42;
            case 15 -> 51;
            case 16 -> 62;
            case 17 -> 24;
            case 18 -> 45;
            case 19 -> 37;
            case 20 -> 40;
            case 21 -> 56;
            case 22 -> 0;
            case 23 -> 15;
            case 24 -> 7;
            case 25 -> 26;
            case 26 -> 34;
            case 27 -> 2;
            case 28 -> 10;
            case 29 -> 6;
            case 30 -> 11;
            case 31 -> 21;
            case 32 -> 59;
            case 33 -> 52;
            case 34 -> 9;
            case 35 -> 49;
            case 36 -> 48;
            case 37 -> 54;
            case 38 -> 39;
            case 39 -> 63;
            case 40 -> 25;
            case 41 -> 30;
            case 42 -> 16;
            case 43 -> 17;
            case 44 -> 28;
            case 45 -> 31;
            case 46 -> 60;
            case 47 -> 41;
            case 48 -> 33;
            case 49 -> 46;
            case 50 -> 5;
            case 51 -> 58;
            case 52 -> 55;
            case 53 -> 3;
            case 54 -> 20;
            case 55 -> 23;
            case 56 -> 1;
            case 57 -> 8;
            case 58 -> 35;
            case 59 -> 36;
            case 60 -> 13;
            case 61 -> 61;
            case 62 -> 19;
            default -> 44;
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
        Mode18.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_601() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Dq\u0002\u0014?BXk\u0000H%VHhKY!^Nm\u0011\u0014$Z[oK\u0239";
        objectArray[1] = "\u001aFA\bN\u00133\u007f]\u0012LO)kM\u0011\u0007^-cK\u0014]\u0013(g^\u0016\u0007\u023ez";
        objectArray[2] = "a\u0006\\(#Wj\tMgHU~\n";
        objectArray[3] = ">bM)xK5m\\f\u0015K5pH";
        objectArray[4] = "V,\u0001b$W]#\u0010-YON$\u0019d";
        objectArray[5] = "\b>Y\\<<\u0014$[\u0000&(\u0004'\u0010\u0011!;\u0002bK\u0006'%\u0014bn\u0013';";
        objectArray[6] = "vm[>\u00116_TG$\u0013jE@W'X{AHQ\"\u00026DLD X\u021b\u0016";
        objectArray[7] = "}\u001d\u001f&kRa\u0007\u001dzqFq\u0004VkvUwA\u0019fpJs\u001b\u0011gw\tS\u0001\u0011exS{\u0000\u0016";
        objectArray[8] = "\u0005<\u0006+bA\u000e3\u0017d\u0003O\u00058\u0013>";
        objectArray[9] = "]l\u001a\\!\n\u001dp\bW\\\u0016f(\u001e\u0000$Q\u0017}\u001d@::]yEI7K\bz\u0005W\\";
        objectArray[10] = "\u0017\u0003#<u3P^tP\u00baN\u0014R*7<<QGpiN";
        objectArray[11] = "yB6^\u001f!>\u001fa2d\u0011\u000f=\u0003r$c}\u00103\tY$ G";
        objectArray[12] = "F\\47w\u001d\u001dZ/j\u0016\\{]9>n\u001b\n\b:~pp@\fbw}\u0001\u0015\u000f\"i\u0016";
        objectArray[13] = ",a[I4'n{\u0015A^+|e\u0017O\u0019;\u0015;\u000eMf-yx\u0010\u001d U.k[Z5${h\u001bD^lu0\u0001H,.o~\t\"";
        objectArray[14] = "<>y''n{c.K\u0546\u0013?op,nazz*r";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "DQzn%7\u0003\f-\u0002X\r!/ZF\u001eu@\u0003\u007f9c2\u001dT";
    }

    private static Class calcClass_530(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode18.calcInt_710(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode18.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1590(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1591(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1592(long l, long l2) {
        int n = Mode18.calcInt_710(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode18.calcClass_530(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode18.calcClass_530(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode18.calcField_1590(clazz3, string2, clazz2)) != null) {
                    Mode18.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode18.calcField_1591(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode18.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode18.calcClass_530(580917973840840L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1590(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1591(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1592(long l, long l2) {
        int n = Mode18.calcInt_710(l, l2);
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
                clazz3 = Mode18.calcClass_530(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode18.calcClass_530(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode18.calcMethod_1590(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode18.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode18.calcClass_530(580917973840840L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode18.calcMethod_1591(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode18.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode18.calcClass_530(580917973840840L, 0L);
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

    private static MethodHandle calcMethodHandle_530(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c5' || c == '\u00aa' || c == '\u00d2' || c == '\u00ff') {
                field = Mode18.calcField_1592(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00aa' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode18.calcMethod_1592(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'r' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Y' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_704(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode18.calcMethodHandle_530(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_792(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode18.class, "calcObject_704", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

