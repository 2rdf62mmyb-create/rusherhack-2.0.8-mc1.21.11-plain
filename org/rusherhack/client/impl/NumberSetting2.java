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
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.local.LocalAccess;

public final class NumberSetting2
extends NumberSetting<Float> {
    private static final long longValue = VectorUtil.calcUtil3_2(7780959001606714433L, -7223445947940335856L, MethodHandles.lookup().lookupClass()).calcLong_10(200573960877475L);
    private static final Object[] listOfObject = new Object[7];
    private static final String[] listOfString = new String[7];

    public NumberSetting2(String string, String string2, Float f, Float f2, Float numberSetting) {
        NumberSetting2 numberSetting2 = numberSetting3;
        NumberSetting<Object> numberSetting3 = numberSetting;
        numberSetting = numberSetting2;
        numberSetting(string, string2, f, f2, numberSetting3);
    }

    public Float getFloat() {
        long l = longValue ^ 0x2638C5C90CAAL;
        return (Float)this.getValue();
    }

    public Float getFloat_2() {
        long l = longValue ^ 0x2FB213E14DAFL;
        return (Float)this.getValue();
    }

    static {
        NumberSetting2.doVoid_1000();
    }

    private static int calcInt_1246(long l, long l2) {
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
            case 1 -> 45;
            case 2 -> 19;
            case 3 -> 4;
            case 4 -> 26;
            case 5 -> 8;
            case 6 -> 47;
            case 7 -> 22;
            case 8 -> 61;
            case 9 -> 0;
            case 10 -> 49;
            case 11 -> 44;
            case 12 -> 53;
            case 13 -> 41;
            case 14 -> 7;
            case 15 -> 54;
            case 16 -> 23;
            case 17 -> 31;
            case 18 -> 33;
            case 19 -> 6;
            case 20 -> 42;
            case 21 -> 27;
            case 22 -> 9;
            case 23 -> 17;
            case 24 -> 36;
            case 25 -> 62;
            case 26 -> 56;
            case 27 -> 28;
            case 28 -> 20;
            case 29 -> 51;
            case 30 -> 25;
            case 31 -> 5;
            case 32 -> 39;
            case 33 -> 32;
            case 34 -> 3;
            case 35 -> 24;
            case 36 -> 40;
            case 37 -> 11;
            case 38 -> 29;
            case 39 -> 43;
            case 40 -> 37;
            case 41 -> 50;
            case 42 -> 52;
            case 43 -> 57;
            case 44 -> 60;
            case 45 -> 55;
            case 46 -> 58;
            case 47 -> 15;
            case 48 -> 10;
            case 49 -> 13;
            case 50 -> 48;
            case 51 -> 34;
            case 52 -> 18;
            case 53 -> 46;
            case 54 -> 21;
            case 55 -> 63;
            case 56 -> 30;
            case 57 -> 59;
            case 58 -> 16;
            case 59 -> 14;
            case 60 -> 12;
            case 61 -> 35;
            case 62 -> 2;
            default -> 38;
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
        NumberSetting2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1000() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0012R-^M\t\u000eH/\u0002W\u001d\u001eKd\u0013P\u000e\u0018\u000e9\u0015K\b\u0014N-^l\u0019\tT#\u001eX";
        objectArray[1] = "S*\u0012ocuX%\u0003 \u0002{S.\u0007z";
        objectArray[2] = "\u0000/ik`P\u001c5k7zD\f6 &~L\n3zk{H\u001f1 \u04b1";
        objectArray[3] = "5^\u0005{\u000f\u0000>Q\u00144g\u00000^\u0007";
        objectArray[4] = "P\u000b\u0014\u0012\\X_SNpJ\tCh\u001a\u0014X\t?\u000fLLTXDUC\u0015Yd";
        objectArray[5] = "cx'\u0001mN8f?C\u000e\u01a0Z,.F6W=r}\u0003g(";
        Object[] objectArray2 = objectArray;
        objectArray[6] = "\"{\\\u0000\u0013PyeDBp\u0117\u001b/UGHI|q\u0006\u0002\u00196";
    }

    private static Class calcClass_897(long l, long l2) {
        Class<?> clazz = null;
        int n = NumberSetting2.calcInt_1246(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            NumberSetting2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2691(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2692(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2693(long l, long l2) {
        int n = NumberSetting2.calcInt_1246(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = NumberSetting2.calcClass_897(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NumberSetting2.calcClass_897(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NumberSetting2.calcField_2691(clazz3, string2, clazz2)) != null) {
                    NumberSetting2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NumberSetting2.calcField_2692(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NumberSetting2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NumberSetting2.calcClass_897(121695483114677L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2691(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2692(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2693(long l, long l2) {
        int n = NumberSetting2.calcInt_1246(l, l2);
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
                clazz3 = NumberSetting2.calcClass_897(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NumberSetting2.calcClass_897(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NumberSetting2.calcMethod_2691(clazz, string, clazz2, n2, classArray2)) != null) {
                        NumberSetting2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NumberSetting2.calcClass_897(121695483114677L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NumberSetting2.calcMethod_2692(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NumberSetting2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NumberSetting2.calcClass_897(121695483114677L, 0L);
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

    private static MethodHandle calcMethodHandle_897(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ea' || c == 'z' || c == 'd' || c == '\u00e1') {
                field = NumberSetting2.calcField_2693(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ea' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'z' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = NumberSetting2.calcMethod_2693(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'a' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'T' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1255(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = NumberSetting2.calcMethodHandle_897(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1432(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NumberSetting2.class, "calcObject_1255", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

