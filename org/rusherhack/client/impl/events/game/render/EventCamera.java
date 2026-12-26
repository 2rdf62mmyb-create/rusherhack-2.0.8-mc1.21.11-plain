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
import net.minecraft.client.Camera;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public abstract class EventCamera
extends Event {
    private final Camera Camera;
    private static final long longValue = VectorUtil.calcUtil3_2(-2010651272894964457L, 7233601421308763566L, MethodHandles.lookup().lookupClass()).calcLong_10(265171262163926L);
    private static final Object[] listOfObject = new Object[4];
    private static final String[] listOfString = new String[4];

    public EventCamera(Camera object) {
        EventCamera eventCamera = eventCamera2;
        EventCamera eventCamera2 = object;
        object = eventCamera;
        object.Camera = eventCamera2;
    }

    public Camera getclass_4184() {
        long l = longValue ^ 0x32C68FD51C9BL;
        return this.Camera;
    }

    static {
        EventCamera.doVoid_232();
    }

    private static int calcInt_251(long l, long l2) {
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
            case 0 -> 56;
            case 1 -> 61;
            case 2 -> 32;
            case 3 -> 39;
            case 4 -> 13;
            case 5 -> 55;
            case 6 -> 33;
            case 7 -> 1;
            case 8 -> 9;
            case 9 -> 28;
            case 10 -> 47;
            case 11 -> 4;
            case 12 -> 59;
            case 13 -> 31;
            case 14 -> 42;
            case 15 -> 36;
            case 16 -> 10;
            case 17 -> 52;
            case 18 -> 0;
            case 19 -> 35;
            case 20 -> 19;
            case 21 -> 46;
            case 22 -> 15;
            case 23 -> 50;
            case 24 -> 63;
            case 25 -> 48;
            case 26 -> 57;
            case 27 -> 53;
            case 28 -> 29;
            case 29 -> 18;
            case 30 -> 37;
            case 31 -> 51;
            case 32 -> 38;
            case 33 -> 5;
            case 34 -> 49;
            case 35 -> 3;
            case 36 -> 21;
            case 37 -> 11;
            case 38 -> 34;
            case 39 -> 7;
            case 40 -> 45;
            case 41 -> 54;
            case 42 -> 6;
            case 43 -> 27;
            case 44 -> 14;
            case 45 -> 30;
            case 46 -> 41;
            case 47 -> 60;
            case 48 -> 25;
            case 49 -> 26;
            case 50 -> 2;
            case 51 -> 24;
            case 52 -> 12;
            case 53 -> 62;
            case 54 -> 17;
            case 55 -> 40;
            case 56 -> 23;
            case 57 -> 44;
            case 58 -> 16;
            case 59 -> 22;
            case 60 -> 58;
            case 61 -> 20;
            case 62 -> 8;
            default -> 43;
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
        EventCamera.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_232() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0006I\u0016 c\u001b\u001aS\u0014|y\u000f\nP_m}\u0007\fU\u0005 x\u0003\u0019W_kg\u000b\u0007O\u0002 v\u000f\u0004^_|t\u0000\r^\u0003 \u01d8";
        objectArray[1] = ">[pD\u0019a>[g\u0018\u0015n$\u0010g\u0006\u0015{#a0[L<";
        objectArray[2] = "yHQA(DrG@\u000eIJyLDT";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "OWNr=\n\\\u0011[\u0011\u0382j\u001b\u0005Gm+\u0018NQC`";
    }

    private static Class calcClass_222(long l, long l2) {
        Class<?> clazz = null;
        int n = EventCamera.calcInt_251(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventCamera.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_666(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_667(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_668(long l, long l2) {
        int n = EventCamera.calcInt_251(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventCamera.calcClass_222(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventCamera.calcClass_222(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventCamera.calcField_666(clazz3, string2, clazz2)) != null) {
                    EventCamera.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventCamera.calcField_667(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventCamera.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventCamera.calcClass_222(151894388661209L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_666(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_667(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_668(long l, long l2) {
        int n = EventCamera.calcInt_251(l, l2);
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
                clazz3 = EventCamera.calcClass_222(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventCamera.calcClass_222(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventCamera.calcMethod_666(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventCamera.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventCamera.calcClass_222(151894388661209L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventCamera.calcMethod_667(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventCamera.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventCamera.calcClass_222(151894388661209L, 0L);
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

    private static MethodHandle calcMethodHandle_222(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c7' || c == 'u' || c == '\u00cb' || c == '\u00e5') {
                field = EventCamera.calcField_668(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c7' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'u' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cb' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventCamera.calcMethod_668(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_277(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventCamera.calcMethodHandle_222(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_292(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventCamera.class, "calcObject_277", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

