/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client.input;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.input.EventMouse;
import org.rusherhack.client.api.utils.InputUtils;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class EventMouse$Scroll
extends EventMouse {
    private final double doubleValue;
    private final double doubleValue_1;
    private static final long longValue = VectorUtil.calcUtil3_2(-4577049259072415721L, 8760176360433722243L, MethodHandles.lookup().lookupClass()).calcLong_10(98876212322L);
    private static final Object[] listOfObject = new Object[5];
    private static final String[] listOfString = new String[5];

    public double getScrollDeltaX() {
        long l = longValue ^ 0x7810B3E661D6L;
        return this.doubleValue;
    }

    public EventMouse$Scroll(double d, double d2) {
        EventMouse$Scroll eventMouse$Scroll = this;
        super(InputUtils.getMouseX(), InputUtils.getMouseY());
        eventMouse$Scroll.doubleValue = d;
        eventMouse$Scroll.doubleValue_1 = d2;
    }

    public double getScrollDeltaY() {
        long l = longValue ^ 0x2007B786B54BL;
        return this.doubleValue_1;
    }

    static {
        EventMouse$Scroll.doVoid_22();
    }

    private static int calcInt_22(long l, long l2) {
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
            case 0 -> 5;
            case 1 -> 58;
            case 2 -> 59;
            case 3 -> 15;
            case 4 -> 61;
            case 5 -> 29;
            case 6 -> 42;
            case 7 -> 18;
            case 8 -> 36;
            case 9 -> 54;
            case 10 -> 17;
            case 11 -> 41;
            case 12 -> 34;
            case 13 -> 20;
            case 14 -> 26;
            case 15 -> 49;
            case 16 -> 62;
            case 17 -> 14;
            case 18 -> 33;
            case 19 -> 48;
            case 20 -> 24;
            case 21 -> 11;
            case 22 -> 1;
            case 23 -> 13;
            case 24 -> 63;
            case 25 -> 35;
            case 26 -> 4;
            case 27 -> 31;
            case 28 -> 25;
            case 29 -> 50;
            case 30 -> 7;
            case 31 -> 2;
            case 32 -> 27;
            case 33 -> 37;
            case 34 -> 28;
            case 35 -> 10;
            case 36 -> 8;
            case 37 -> 39;
            case 38 -> 0;
            case 39 -> 30;
            case 40 -> 6;
            case 41 -> 53;
            case 42 -> 52;
            case 43 -> 23;
            case 44 -> 32;
            case 45 -> 45;
            case 46 -> 60;
            case 47 -> 46;
            case 48 -> 9;
            case 49 -> 51;
            case 50 -> 3;
            case 51 -> 22;
            case 52 -> 57;
            case 53 -> 12;
            case 54 -> 43;
            case 55 -> 47;
            case 56 -> 56;
            case 57 -> 40;
            case 58 -> 21;
            case 59 -> 38;
            case 60 -> 16;
            case 61 -> 19;
            case 62 -> 44;
            default -> 55;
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
        EventMouse$Scroll.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_22() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "w\u0012}\u00003Bk\b\u007f\\)V{\u000b4M-^}\u000en\u0000 GqN\u007fX$Yl\u00134M-^}\u000en\u0000(Yh\u0015n\u0000\u0004A}\u000enc.Bk\u0005>}\"Ew\fv";
        objectArray[1] = Double.TYPE;
        EventMouse$Scroll.listOfString[1] = "java/lang/Double";
        objectArray[2] = "\u007f\u0006dD{&t\tu\u000b\u001a(\u007f\u0002qQ";
        objectArray[3] = " jq\u001bQU!<i~\u0148%a<s\u001eRT :1";
        Object[] objectArray2 = objectArray;
        objectArray[4] = "Esja)&D%r\u0004\u01bbV\u0004%hd*'E#*";
    }

    private static Class calcClass_22(long l, long l2) {
        Class<?> clazz = null;
        int n = EventMouse$Scroll.calcInt_22(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventMouse$Scroll.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_66(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_67(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_68(long l, long l2) {
        int n = EventMouse$Scroll.calcInt_22(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventMouse$Scroll.calcClass_22(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventMouse$Scroll.calcClass_22(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventMouse$Scroll.calcField_66(clazz3, string2, clazz2)) != null) {
                    EventMouse$Scroll.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventMouse$Scroll.calcField_67(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventMouse$Scroll.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventMouse$Scroll.calcClass_22(176878883892688L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_66(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_67(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_68(long l, long l2) {
        int n = EventMouse$Scroll.calcInt_22(l, l2);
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
                clazz3 = EventMouse$Scroll.calcClass_22(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventMouse$Scroll.calcClass_22(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventMouse$Scroll.calcMethod_66(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventMouse$Scroll.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventMouse$Scroll.calcClass_22(176878883892688L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventMouse$Scroll.calcMethod_67(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventMouse$Scroll.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventMouse$Scroll.calcClass_22(176878883892688L, 0L);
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

    private static MethodHandle calcMethodHandle_22(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fb' || c == '\u00c6' || c == '\u00f1' || c == '\u00db') {
                field = EventMouse$Scroll.calcField_68(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fb' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventMouse$Scroll.calcMethod_68(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'm' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'I' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_27(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventMouse$Scroll.calcMethodHandle_22(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_27(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventMouse$Scroll.class, "calcObject_27", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

