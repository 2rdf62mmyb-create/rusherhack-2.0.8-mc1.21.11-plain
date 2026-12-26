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
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil16 {
    public static final /* synthetic */ int[] CONST_2572;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(8760599988143652645L, 1396988278526913002L, MethodHandles.lookup().lookupClass()).calcLong_10(98940804773077L) ^ 0x7B597DD62A72L;
        listOfObject = new Object[12];
        listOfString = new String[12];
        StringBufferUtil16.doVoid_698();
        CONST_2572 = new int[net.minecraft.world.entity.ai.attributes.AttributeModifier.class_1323.values().length];
        try {
            StringBufferUtil16.CONST_2572[net.minecraft.world.entity.ai.attributes.AttributeModifier.class_1323.ADD_VALUE.ordinal()] = 5 >> 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil16.CONST_2572[net.minecraft.world.entity.ai.attributes.AttributeModifier.class_1323.ADD_MULTIPLIED_BASE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil16.CONST_2572[net.minecraft.world.entity.ai.attributes.AttributeModifier.class_1323.ADD_MULTIPLIED_TOTAL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_838(long l, long l2) {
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
            case 0 -> 17;
            case 1 -> 29;
            case 2 -> 8;
            case 3 -> 12;
            case 4 -> 20;
            case 5 -> 13;
            case 6 -> 54;
            case 7 -> 25;
            case 8 -> 51;
            case 9 -> 57;
            case 10 -> 27;
            case 11 -> 22;
            case 12 -> 3;
            case 13 -> 55;
            case 14 -> 35;
            case 15 -> 45;
            case 16 -> 63;
            case 17 -> 34;
            case 18 -> 10;
            case 19 -> 9;
            case 20 -> 52;
            case 21 -> 5;
            case 22 -> 38;
            case 23 -> 0;
            case 24 -> 47;
            case 25 -> 58;
            case 26 -> 21;
            case 27 -> 16;
            case 28 -> 1;
            case 29 -> 19;
            case 30 -> 15;
            case 31 -> 32;
            case 32 -> 41;
            case 33 -> 23;
            case 34 -> 48;
            case 35 -> 50;
            case 36 -> 33;
            case 37 -> 49;
            case 38 -> 7;
            case 39 -> 62;
            case 40 -> 53;
            case 41 -> 46;
            case 42 -> 43;
            case 43 -> 30;
            case 44 -> 44;
            case 45 -> 39;
            case 46 -> 26;
            case 47 -> 42;
            case 48 -> 36;
            case 49 -> 37;
            case 50 -> 18;
            case 51 -> 40;
            case 52 -> 6;
            case 53 -> 4;
            case 54 -> 59;
            case 55 -> 11;
            case 56 -> 31;
            case 57 -> 60;
            case 58 -> 28;
            case 59 -> 24;
            case 60 -> 61;
            case 61 -> 56;
            case 62 -> 2;
            default -> 14;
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
        StringBufferUtil16.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_698() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "|\u001c @,@`\u0006\"\u001c6Tp\u0005i\r2\\v\u00003@7Xc\u0002i\u02ed";
        objectArray[1] = "c&";
        objectArray[2] = "\n\nb\u0014i.\n\nuHe!\u0010AuVe4\u00170'\t6u@\fz[w4;^%\b7";
        objectArray[3] = Integer.TYPE;
        StringBufferUtil16.listOfString[3] = "java/lang/Integer";
        objectArray[4] = "\"3gP\u000b/\u0014\u0016gP\u001cs\u0018\u0019}\u001b\u001cm\u0018\fzjN2KM-V\u0013`\n\fV\u0004L3JD";
        objectArray[5] = "\u001d|Q\u0015e\u0016\u0016s@Z\u0004\u0018\u001dxD\u0000";
        objectArray[6] = "D`m#|k\u0010\"|E\u044b\f\u0012`l7)3G<a%";
        objectArray[7] = "@R(ZJ\u001e\u0005\u000b9_)M\u001b\u0006#\u000e~\u001dAP~b\u0013\u001a\u0015S$_VC\u0004V";
        objectArray[8] = "\u0011\u001dc(0\u0017TDr-SDJIh|\u0004\u0014\u0010\u001f4\u0010i\u0013D\u001co-,JU\u0019";
        objectArray[9] = "=B\u0015\u0012#\u001cx\u001b\u0004\u0017@F}\u0017\u001bL)E\u0007A\u001eZ-B<E\u0000\u001b !";
        objectArray[10] = "\u001d0\u007f\u0014\f Xin\u0011ocNmmA\u0014\u001d\u001c5kGVxWk-Co";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "\f\u00024\u001aVGI[%\u001f5\u0014WV?NbD\r\u0001k\"\u000fCY\u00038\u001fJ\u001aH\u0006";
    }

    private static Class calcClass_616(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil16.calcInt_838(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil16.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1848(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1849(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1850(long l, long l2) {
        int n = StringBufferUtil16.calcInt_838(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil16.calcClass_616(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil16.calcClass_616(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil16.calcField_1848(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil16.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil16.calcField_1849(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil16.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil16.calcClass_616(370935310466990L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1848(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1849(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1850(long l, long l2) {
        int n = StringBufferUtil16.calcInt_838(l, l2);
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
                clazz3 = StringBufferUtil16.calcClass_616(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil16.calcClass_616(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil16.calcMethod_1848(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil16.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil16.calcClass_616(370935310466990L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil16.calcMethod_1849(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil16.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil16.calcClass_616(370935310466990L, 0L);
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

    private static MethodHandle calcMethodHandle_616(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c5' || c == '\u00f0' || c == '\u00e9' || c == 'w') {
                field = StringBufferUtil16.calcField_1850(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f0' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil16.calcMethod_1850(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ee' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_837(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil16.calcMethodHandle_616(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_946(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil16.class, "calcObject_837", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

