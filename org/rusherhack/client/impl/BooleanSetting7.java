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
import java.util.Map;
import java.util.function.Supplier;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.PacketLogger;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.local.LocalAccess;

public final class BooleanSetting7
extends BooleanSetting {
    public final /* synthetic */ Map.Entry mapEntry;
    private static final long longValue = VectorUtil.calcUtil3_2(-1556239603137204463L, 4778549100987427484L, MethodHandles.lookup().lookupClass()).calcLong_10(13923186606589L);
    private static final Object[] listOfObject = new Object[7];
    private static final String[] listOfString = new String[7];

    @Override
    public String getDisplayName() {
        long l = longValue ^ 0x2B083DA5A354L;
        return (String)((Supplier)this.mapEntry.getValue()).get();
    }

    public BooleanSetting7(PacketLogger packetLogger, String string, Boolean bl, Map.Entry object) {
        BooleanSetting7 booleanSetting7 = object2;
        Object object2 = object;
        object = booleanSetting7;
        ((BooleanSetting7)object).mapEntry = object2;
        ((BooleanSetting)object)(string, bl);
    }

    static {
        BooleanSetting7.doVoid_818();
    }

    private static int calcInt_999(long l, long l2) {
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
            case 1 -> 25;
            case 2 -> 42;
            case 3 -> 6;
            case 4 -> 46;
            case 5 -> 55;
            case 6 -> 32;
            case 7 -> 30;
            case 8 -> 17;
            case 9 -> 35;
            case 10 -> 56;
            case 11 -> 29;
            case 12 -> 62;
            case 13 -> 9;
            case 14 -> 26;
            case 15 -> 21;
            case 16 -> 11;
            case 17 -> 8;
            case 18 -> 15;
            case 19 -> 16;
            case 20 -> 58;
            case 21 -> 49;
            case 22 -> 37;
            case 23 -> 43;
            case 24 -> 47;
            case 25 -> 10;
            case 26 -> 61;
            case 27 -> 34;
            case 28 -> 59;
            case 29 -> 20;
            case 30 -> 7;
            case 31 -> 13;
            case 32 -> 28;
            case 33 -> 63;
            case 34 -> 48;
            case 35 -> 39;
            case 36 -> 0;
            case 37 -> 40;
            case 38 -> 44;
            case 39 -> 45;
            case 40 -> 38;
            case 41 -> 14;
            case 42 -> 24;
            case 43 -> 57;
            case 44 -> 51;
            case 45 -> 53;
            case 46 -> 1;
            case 47 -> 54;
            case 48 -> 23;
            case 49 -> 52;
            case 50 -> 33;
            case 51 -> 22;
            case 52 -> 4;
            case 53 -> 60;
            case 54 -> 31;
            case 55 -> 3;
            case 56 -> 19;
            case 57 -> 12;
            case 58 -> 50;
            case 59 -> 36;
            case 60 -> 27;
            case 61 -> 2;
            case 62 -> 41;
            default -> 5;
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
        BooleanSetting7.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_818() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "I\r>F\u001fiW\u0005$\t|}SH\rIEnZ";
        objectArray[1] = "]Oa\u0003wdV@pL\u0016j]Kt\u0016";
        objectArray[2] = "\r k+8i\u0011:iw\"}\u00019\"f&u\u0007<x+#q\u0012>\"\u03e1";
        objectArray[3] = "'w.A]\"9\u007f4\u000e\u0015\"#u,I\u001c9cE-P\u0003;$s*";
        objectArray[4] = "\u0012=\u0016\u0003T\u007f_r\u0006gD-S]\u0006\u0003V-/q\u0001\f\u0012#C:QZ+";
        objectArray[5] = "x\fQ]Rq}\u0016R\t0d/\u0017k\u001f^`{\b\u0007T\u000e6B";
        Object[] objectArray2 = objectArray;
        objectArray[6] = "R}L\u0018\u0010\u001a\u0004aS\u0004~\u0435k'\u0000\u001d\u001a\u001eTjO\r";
    }

    private static Class calcClass_727(long l, long l2) {
        Class<?> clazz = null;
        int n = BooleanSetting7.calcInt_999(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BooleanSetting7.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2181(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2182(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2183(long l, long l2) {
        int n = BooleanSetting7.calcInt_999(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BooleanSetting7.calcClass_727(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BooleanSetting7.calcClass_727(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BooleanSetting7.calcField_2181(clazz3, string2, clazz2)) != null) {
                    BooleanSetting7.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BooleanSetting7.calcField_2182(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BooleanSetting7.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BooleanSetting7.calcClass_727(99940525276973L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2181(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2182(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2183(long l, long l2) {
        int n = BooleanSetting7.calcInt_999(l, l2);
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
                clazz3 = BooleanSetting7.calcClass_727(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BooleanSetting7.calcClass_727(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BooleanSetting7.calcMethod_2181(clazz, string, clazz2, n2, classArray2)) != null) {
                        BooleanSetting7.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BooleanSetting7.calcClass_727(99940525276973L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BooleanSetting7.calcMethod_2182(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BooleanSetting7.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BooleanSetting7.calcClass_727(99940525276973L, 0L);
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

    private static MethodHandle calcMethodHandle_727(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f2' || c == 'Z' || c == '\u00ed' || c == '\u00cc') {
                field = BooleanSetting7.calcField_2183(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'Z' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ed' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BooleanSetting7.calcMethod_2183(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'n' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1005(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BooleanSetting7.calcMethodHandle_727(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1141(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BooleanSetting7.class, "calcObject_1005", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

