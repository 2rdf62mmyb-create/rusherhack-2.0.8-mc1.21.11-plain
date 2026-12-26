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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class SettingUtil {
    public final String string;
    private static Setting[] listOfSetting;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public SettingUtil(String object) {
        SettingUtil settingUtil = object2;
        Object object2 = object;
        object = settingUtil;
        object();
        ((SettingUtil)object).string = object2;
    }

    public String getString() {
        long l = longValue ^ 0x78B4C1C34824L;
        return "%" + this.string + "%";
    }

    public abstract String getString_6();

    public static void setSettingArray_22(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_22() {
        return listOfSetting;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-6557884914902829799L, -6465541380291681561L, MethodHandles.lookup().lookupClass()).calcLong_10(113857415588295L);
        long l = longValue ^ 0x4F5917D311C9L;
        listOfObject = new Object[9];
        listOfString = new String[9];
        SettingUtil.doVoid_660();
        if (SettingUtil.getSettingArray_22() == null) {
            SettingUtil.setSettingArray_22(new Setting[3]);
        }
    }

    private static int calcInt_787(long l, long l2) {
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
            case 0 -> 39;
            case 1 -> 22;
            case 2 -> 51;
            case 3 -> 0;
            case 4 -> 5;
            case 5 -> 6;
            case 6 -> 18;
            case 7 -> 13;
            case 8 -> 34;
            case 9 -> 10;
            case 10 -> 32;
            case 11 -> 33;
            case 12 -> 43;
            case 13 -> 3;
            case 14 -> 14;
            case 15 -> 17;
            case 16 -> 11;
            case 17 -> 49;
            case 18 -> 62;
            case 19 -> 53;
            case 20 -> 50;
            case 21 -> 46;
            case 22 -> 44;
            case 23 -> 26;
            case 24 -> 2;
            case 25 -> 54;
            case 26 -> 19;
            case 27 -> 29;
            case 28 -> 8;
            case 29 -> 36;
            case 30 -> 48;
            case 31 -> 57;
            case 32 -> 7;
            case 33 -> 12;
            case 34 -> 45;
            case 35 -> 20;
            case 36 -> 24;
            case 37 -> 35;
            case 38 -> 15;
            case 39 -> 58;
            case 40 -> 59;
            case 41 -> 42;
            case 42 -> 40;
            case 43 -> 41;
            case 44 -> 55;
            case 45 -> 16;
            case 46 -> 28;
            case 47 -> 31;
            case 48 -> 4;
            case 49 -> 9;
            case 50 -> 21;
            case 51 -> 38;
            case 52 -> 63;
            case 53 -> 37;
            case 54 -> 56;
            case 55 -> 47;
            case 56 -> 30;
            case 57 -> 27;
            case 58 -> 23;
            case 59 -> 60;
            case 60 -> 61;
            case 61 -> 1;
            case 62 -> 25;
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
        SettingUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_660() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "E\u0007vx\u001bOY\u001dt$\u0001[I\u001e?5\u0005SO\u001bex\u0000WZ\u0019?\u020f";
        objectArray[1] = "p#NF\u0006p{,_\t{hh+V@";
        objectArray[2] = "<V~K\u0012\u0004\u0015obQ\u0010X\u000f{rR[I\bht\u0017\u0006O\u0013nxW\u0012\u00044\u007feM\u001cD\u0000!";
        objectArray[3] = "m\f\u0006k\u001e\"D5\u001aq\u001c~^!\nrWoY2\f7\niB4\u0000w\u001e\"e%\u001dm\u0010bQ{";
        objectArray[4] = Void.TYPE;
        SettingUtil.listOfString[4] = "java/lang/Void";
        objectArray[5] = "\u001aYE0#x\u0011VT\u007fBv\u001a]P%";
        objectArray[6] = "N~\u001dyb^\u0011`\u0004\u0002\u0498c\u00143\u00169*^S\u007f\u001cy";
        objectArray[7] = "\u0013,\u0010)\u0000=L2\tR\u02bb\u0000JmT-El\r(\u0004>8";
        Object[] objectArray2 = objectArray;
        objectArray[8] = "P\u0011I\u0015\u0019D\u000f\u000fPn\u0184y\tP\r\u0011\\\u0015N\u0015]\u0002!B_\u0000Z\bL\u0006\tS\u0001n";
    }

    private static Class calcClass_584(long l, long l2) {
        Class<?> clazz = null;
        int n = SettingUtil.calcInt_787(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            SettingUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1752(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1753(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1754(long l, long l2) {
        int n = SettingUtil.calcInt_787(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = SettingUtil.calcClass_584(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SettingUtil.calcClass_584(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SettingUtil.calcField_1752(clazz3, string2, clazz2)) != null) {
                    SettingUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SettingUtil.calcField_1753(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SettingUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SettingUtil.calcClass_584(379221117459648L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1752(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1753(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1754(long l, long l2) {
        int n = SettingUtil.calcInt_787(l, l2);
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
                clazz3 = SettingUtil.calcClass_584(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SettingUtil.calcClass_584(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SettingUtil.calcMethod_1752(clazz, string, clazz2, n2, classArray2)) != null) {
                        SettingUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SettingUtil.calcClass_584(379221117459648L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SettingUtil.calcMethod_1753(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SettingUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SettingUtil.calcClass_584(379221117459648L, 0L);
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

    private static MethodHandle calcMethodHandle_584(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'L' || c == '\u00c5' || c == 'p' || c == '\u00f1') {
                field = SettingUtil.calcField_1754(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'L' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'p' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = SettingUtil.calcMethod_1754(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 's' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_785(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = SettingUtil.calcMethodHandle_584(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_884(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SettingUtil.class, "calcObject_785", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

