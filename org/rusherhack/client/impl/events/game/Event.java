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
import org.rusherhack.client.impl.events.game.RAINSNOWTHUNDERMode;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class Event
extends EventCancellable {
    private final RAINSNOWTHUNDERMode rAINSNOWTHUNDERMode;
    private static final long longValue = VectorUtil.calcUtil3_2(3118255249080944351L, 1330218188066071550L, MethodHandles.lookup().lookupClass()).calcLong_10(38550295753133L);
    private static final Object[] listOfObject = new Object[4];
    private static final String[] listOfString = new String[4];

    public Event(RAINSNOWTHUNDERMode object) {
        Event event = object2;
        Object object2 = object;
        object = event;
        ((Event)object).rAINSNOWTHUNDERMode = object2;
    }

    public RAINSNOWTHUNDERMode getRAINSNOWTHUNDERMode() {
        long l = longValue ^ 0x6DBEDD78FB74L;
        return this.rAINSNOWTHUNDERMode;
    }

    static {
        Event.doVoid_251();
    }

    private static int calcInt_272(long l, long l2) {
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
            case 0 -> 42;
            case 1 -> 49;
            case 2 -> 17;
            case 3 -> 60;
            case 4 -> 55;
            case 5 -> 33;
            case 6 -> 27;
            case 7 -> 6;
            case 8 -> 63;
            case 9 -> 54;
            case 10 -> 25;
            case 11 -> 43;
            case 12 -> 9;
            case 13 -> 50;
            case 14 -> 26;
            case 15 -> 34;
            case 16 -> 21;
            case 17 -> 35;
            case 18 -> 11;
            case 19 -> 46;
            case 20 -> 51;
            case 21 -> 62;
            case 22 -> 36;
            case 23 -> 14;
            case 24 -> 52;
            case 25 -> 23;
            case 26 -> 32;
            case 27 -> 45;
            case 28 -> 44;
            case 29 -> 16;
            case 30 -> 41;
            case 31 -> 24;
            case 32 -> 61;
            case 33 -> 15;
            case 34 -> 28;
            case 35 -> 37;
            case 36 -> 20;
            case 37 -> 22;
            case 38 -> 29;
            case 39 -> 53;
            case 40 -> 18;
            case 41 -> 57;
            case 42 -> 48;
            case 43 -> 10;
            case 44 -> 5;
            case 45 -> 38;
            case 46 -> 31;
            case 47 -> 56;
            case 48 -> 58;
            case 49 -> 39;
            case 50 -> 19;
            case 51 -> 47;
            case 52 -> 30;
            case 53 -> 0;
            case 54 -> 4;
            case 55 -> 1;
            case 56 -> 7;
            case 57 -> 3;
            case 58 -> 2;
            case 59 -> 59;
            case 60 -> 8;
            case 61 -> 40;
            case 62 -> 13;
            default -> 12;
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
        Event.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_251() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0007\u000bIA2\u0010\u001b\u0011K\u001d(\u0004\u000b\u0012\u0000\f,\f\r\u0017ZA)\b\u0018\u0015\u0000\n6\u0000\u0006\r]A'\u0004\u0005\u001c\u0000\u01e9";
        objectArray[1] = "w*:Fp9k08\u001aj-{3s\u000bn%}6)Fk!h4s\rt)v,.Fe-u=s\u022f";
        objectArray[2] = "|&U\u007f#Ww)D0BY|\"@j";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "\"\u0000I\u001cN~0\u0004Yr\u01e9\u00046T\\\u000f\u0013x=\u0005\u000f";
    }

    private static Class calcClass_241(long l, long l2) {
        Class<?> clazz = null;
        int n = Event.calcInt_272(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Event.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_723(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_724(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_725(long l, long l2) {
        int n = Event.calcInt_272(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Event.calcClass_241(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Event.calcClass_241(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Event.calcField_723(clazz3, string2, clazz2)) != null) {
                    Event.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Event.calcField_724(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Event.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Event.calcClass_241(177320252673997L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_723(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_724(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_725(long l, long l2) {
        int n = Event.calcInt_272(l, l2);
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
                clazz3 = Event.calcClass_241(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Event.calcClass_241(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Event.calcMethod_723(clazz, string, clazz2, n2, classArray2)) != null) {
                        Event.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Event.calcClass_241(177320252673997L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Event.calcMethod_724(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Event.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Event.calcClass_241(177320252673997L, 0L);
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

    private static MethodHandle calcMethodHandle_241(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'N' || c == '\u00e6' || c == '\u00ed' || c == 'v') {
                field = Event.calcField_725(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'N' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ed' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Event.calcMethod_725(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'e' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_296(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Event.calcMethodHandle_241(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_312(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Event.class, "calcObject_296", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

