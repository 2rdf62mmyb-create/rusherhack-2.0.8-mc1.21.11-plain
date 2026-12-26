/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game;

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
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public final class EventPayload
extends Event {
    private final float floatValue;
    private static final long longValue = VectorUtil.calcUtil3_2(5207222513083283160L, -2443942003456524178L, MethodHandles.lookup().lookupClass()).calcLong_10(141162170863475L);
    private static final Object[] listOfObject = new Object[4];
    private static final String[] listOfString = new String[4];

    public float getFloat_10() {
        long l = longValue ^ 0x1448424D33CFL;
        return this.floatValue;
    }

    public EventPayload(float f) {
        float f2 = f;
        EventPayload eventPayload = this;
        eventPayload.floatValue = f2;
    }

    static {
        EventPayload.doVoid_252();
    }

    private static int calcInt_273(long l, long l2) {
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
            case 1 -> 29;
            case 2 -> 43;
            case 3 -> 8;
            case 4 -> 0;
            case 5 -> 23;
            case 6 -> 15;
            case 7 -> 55;
            case 8 -> 17;
            case 9 -> 27;
            case 10 -> 57;
            case 11 -> 49;
            case 12 -> 56;
            case 13 -> 20;
            case 14 -> 39;
            case 15 -> 35;
            case 16 -> 19;
            case 17 -> 31;
            case 18 -> 16;
            case 19 -> 32;
            case 20 -> 61;
            case 21 -> 5;
            case 22 -> 45;
            case 23 -> 58;
            case 24 -> 25;
            case 25 -> 40;
            case 26 -> 26;
            case 27 -> 11;
            case 28 -> 41;
            case 29 -> 3;
            case 30 -> 9;
            case 31 -> 53;
            case 32 -> 44;
            case 33 -> 13;
            case 34 -> 34;
            case 35 -> 14;
            case 36 -> 22;
            case 37 -> 62;
            case 38 -> 33;
            case 39 -> 54;
            case 40 -> 28;
            case 41 -> 51;
            case 42 -> 21;
            case 43 -> 63;
            case 44 -> 59;
            case 45 -> 36;
            case 46 -> 4;
            case 47 -> 37;
            case 48 -> 1;
            case 49 -> 18;
            case 50 -> 48;
            case 51 -> 6;
            case 52 -> 52;
            case 53 -> 12;
            case 54 -> 24;
            case 55 -> 50;
            case 56 -> 30;
            case 57 -> 2;
            case 58 -> 47;
            case 59 -> 10;
            case 60 -> 46;
            case 61 -> 60;
            case 62 -> 7;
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
        EventPayload.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_252() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "s^+aZMoD)=@Y\u007fGb,DQyB8aAUl@b*^]rX?aOYqIb\u01d3";
        objectArray[1] = Float.TYPE;
        EventPayload.listOfString[1] = "java/lang/Float";
        objectArray[2] = "A\u000eLXeDJ\u0001]\u0017\u0004JA\nYM";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "\u0007/u\u0007Pt\u0007+z?\u0409\n\u00182(\u0007\b1\u000e,\u007f";
    }

    private static Class calcClass_242(long l, long l2) {
        Class<?> clazz = null;
        int n = EventPayload.calcInt_273(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventPayload.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_726(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_727(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_728(long l, long l2) {
        int n = EventPayload.calcInt_273(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventPayload.calcClass_242(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventPayload.calcClass_242(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventPayload.calcField_726(clazz3, string2, clazz2)) != null) {
                    EventPayload.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventPayload.calcField_727(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventPayload.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventPayload.calcClass_242(203956048324524L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_726(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_727(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_728(long l, long l2) {
        int n = EventPayload.calcInt_273(l, l2);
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
                clazz3 = EventPayload.calcClass_242(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventPayload.calcClass_242(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventPayload.calcMethod_726(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventPayload.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventPayload.calcClass_242(203956048324524L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventPayload.calcMethod_727(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventPayload.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventPayload.calcClass_242(203956048324524L, 0L);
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

    private static MethodHandle calcMethodHandle_242(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f6' || c == 'N' || c == 'O' || c == '\u00ff') {
                field = EventPayload.calcField_728(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'N' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'O' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventPayload.calcMethod_728(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_297(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventPayload.calcMethodHandle_242(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_313(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventPayload.class, "calcObject_297", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

