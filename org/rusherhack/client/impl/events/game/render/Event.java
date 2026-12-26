/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game.render;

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
import org.rusherhack.client.impl.events.game.render.Mode;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class Event
extends EventCancellable {
    private final Mode mode;
    private static final long longValue = VectorUtil.calcUtil3_2(3206418289461873767L, 6288567739349599451L, MethodHandles.lookup().lookupClass()).calcLong_10(132654518391520L);
    private static final Object[] listOfObject = new Object[4];
    private static final String[] listOfString = new String[4];

    public Event(Mode object) {
        Event event = object2;
        Object object2 = object;
        object = event;
        ((Event)object).mode = object2;
    }

    public Mode getMode() {
        long l = longValue ^ 0x208092B20D42L;
        return this.mode;
    }

    static {
        Event.doVoid_238();
    }

    private static int calcInt_257(long l, long l2) {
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
            case 0 -> 47;
            case 1 -> 37;
            case 2 -> 21;
            case 3 -> 50;
            case 4 -> 11;
            case 5 -> 16;
            case 6 -> 24;
            case 7 -> 33;
            case 8 -> 6;
            case 9 -> 25;
            case 10 -> 34;
            case 11 -> 32;
            case 12 -> 39;
            case 13 -> 61;
            case 14 -> 22;
            case 15 -> 18;
            case 16 -> 9;
            case 17 -> 43;
            case 18 -> 26;
            case 19 -> 17;
            case 20 -> 41;
            case 21 -> 27;
            case 22 -> 7;
            case 23 -> 19;
            case 24 -> 58;
            case 25 -> 48;
            case 26 -> 57;
            case 27 -> 45;
            case 28 -> 29;
            case 29 -> 12;
            case 30 -> 23;
            case 31 -> 53;
            case 32 -> 31;
            case 33 -> 56;
            case 34 -> 28;
            case 35 -> 63;
            case 36 -> 15;
            case 37 -> 38;
            case 38 -> 49;
            case 39 -> 40;
            case 40 -> 52;
            case 41 -> 35;
            case 42 -> 14;
            case 43 -> 0;
            case 44 -> 10;
            case 45 -> 60;
            case 46 -> 13;
            case 47 -> 51;
            case 48 -> 4;
            case 49 -> 46;
            case 50 -> 30;
            case 51 -> 42;
            case 52 -> 3;
            case 53 -> 59;
            case 54 -> 44;
            case 55 -> 36;
            case 56 -> 1;
            case 57 -> 55;
            case 58 -> 8;
            case 59 -> 54;
            case 60 -> 2;
            case 61 -> 5;
            case 62 -> 20;
            default -> 62;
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

    private static void doVoid_238() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "t\u001c-ik9h\u0006/5q-x\u0005d$u%~\u0000>ip!k\u0002d\"o)u\u001a9i~-v\u000bd5|\"\u007f\u000b8i\u0417";
        objectArray[1] = "\u000f\u0015Vl[`\u0013\u000fT0At\u0003\f\u001f!E|\u0005\tEl@x\u0010\u000b\u001f'_p\u000e\u0013BlNt\r\u0002\u001f0L{\u0004\u0002Cl\u056a";
        objectArray[2] = "\u0007p2hI/\f\u007f#'(!\u0007t'}";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "'j<\u00135(/d8|\u04af\u0017/!1\u001b=|*b;\u0017";
    }

    private static Class calcClass_228(long l, long l2) {
        Class<?> clazz = null;
        int n = Event.calcInt_257(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Event.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_684(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_685(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_686(long l, long l2) {
        int n = Event.calcInt_257(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Event.calcClass_228(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Event.calcClass_228(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Event.calcField_684(clazz3, string2, clazz2)) != null) {
                    Event.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Event.calcField_685(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Event.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Event.calcClass_228(188952695143121L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_684(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_685(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_686(long l, long l2) {
        int n = Event.calcInt_257(l, l2);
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
                clazz3 = Event.calcClass_228(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Event.calcClass_228(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Event.calcMethod_684(clazz, string, clazz2, n2, classArray2)) != null) {
                        Event.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Event.calcClass_228(188952695143121L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Event.calcMethod_685(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Event.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Event.calcClass_228(188952695143121L, 0L);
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

    private static MethodHandle calcMethodHandle_228(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'w' || c == '\u00ba' || c == '\u00a5' || c == '\u00cf') {
                field = Event.calcField_686(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'w' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ba' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Event.calcMethod_686(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_283(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Event.calcMethodHandle_228(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_298(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Event.class, "calcObject_283", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

