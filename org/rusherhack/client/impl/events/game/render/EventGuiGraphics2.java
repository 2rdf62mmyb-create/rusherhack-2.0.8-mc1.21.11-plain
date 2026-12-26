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
import net.minecraft.client.gui.GuiGraphics;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventGuiGraphics2
extends EventCancellable {
    private final GuiGraphics GuiGraphics;
    private static final long longValue = VectorUtil.calcUtil3_2(887991355596262301L, 1560397499262648112L, MethodHandles.lookup().lookupClass()).calcLong_10(194995772069909L);
    private static final Object[] listOfObject = new Object[4];
    private static final String[] listOfString = new String[4];

    public EventGuiGraphics2(GuiGraphics object) {
        EventGuiGraphics2 eventGuiGraphics2 = eventGuiGraphics22;
        EventGuiGraphics2 eventGuiGraphics22 = object;
        object = eventGuiGraphics2;
        object.GuiGraphics = eventGuiGraphics22;
    }

    public GuiGraphics getclass_332() {
        long l = longValue ^ 0x515DB5A2BE87L;
        return this.GuiGraphics;
    }

    static {
        EventGuiGraphics2.doVoid_240();
    }

    private static int calcInt_259(long l, long l2) {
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
            case 0 -> 36;
            case 1 -> 5;
            case 2 -> 59;
            case 3 -> 61;
            case 4 -> 12;
            case 5 -> 11;
            case 6 -> 33;
            case 7 -> 18;
            case 8 -> 62;
            case 9 -> 28;
            case 10 -> 57;
            case 11 -> 26;
            case 12 -> 53;
            case 13 -> 0;
            case 14 -> 14;
            case 15 -> 50;
            case 16 -> 32;
            case 17 -> 35;
            case 18 -> 47;
            case 19 -> 40;
            case 20 -> 42;
            case 21 -> 10;
            case 22 -> 16;
            case 23 -> 29;
            case 24 -> 21;
            case 25 -> 38;
            case 26 -> 34;
            case 27 -> 7;
            case 28 -> 27;
            case 29 -> 30;
            case 30 -> 20;
            case 31 -> 49;
            case 32 -> 13;
            case 33 -> 6;
            case 34 -> 56;
            case 35 -> 17;
            case 36 -> 8;
            case 37 -> 24;
            case 38 -> 4;
            case 39 -> 43;
            case 40 -> 60;
            case 41 -> 2;
            case 42 -> 1;
            case 43 -> 63;
            case 44 -> 58;
            case 45 -> 45;
            case 46 -> 23;
            case 47 -> 3;
            case 48 -> 54;
            case 49 -> 39;
            case 50 -> 37;
            case 51 -> 52;
            case 52 -> 22;
            case 53 -> 44;
            case 54 -> 41;
            case 55 -> 51;
            case 56 -> 48;
            case 57 -> 19;
            case 58 -> 25;
            case 59 -> 9;
            case 60 -> 46;
            case 61 -> 55;
            case 62 -> 31;
            default -> 15;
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
        EventGuiGraphics2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_240() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "%0Spc59*Q,y!))\u001a=})/,@px-:.\u001a;g%$6Gpv!''\u001a,t..'Fp\u0446";
        objectArray[1] = "\u0004\u0018\u0018#\t\\\u0004\u0018\u000f\u007f\u0005S\u001eS\u000fa\u0005F\u0019\"_>V";
        objectArray[2] = "\u001e#/EW@\u0015,>\n6N\u001e':P";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "zQ1\u001a\u0007t,\u0010=%\u011f\u0019o^&]\u0015 d\\j";
    }

    private static Class calcClass_230(long l, long l2) {
        Class<?> clazz = null;
        int n = EventGuiGraphics2.calcInt_259(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventGuiGraphics2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_690(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_691(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_692(long l, long l2) {
        int n = EventGuiGraphics2.calcInt_259(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventGuiGraphics2.calcClass_230(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventGuiGraphics2.calcClass_230(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventGuiGraphics2.calcField_690(clazz3, string2, clazz2)) != null) {
                    EventGuiGraphics2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventGuiGraphics2.calcField_691(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventGuiGraphics2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventGuiGraphics2.calcClass_230(190868667030635L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_690(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_691(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_692(long l, long l2) {
        int n = EventGuiGraphics2.calcInt_259(l, l2);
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
                clazz3 = EventGuiGraphics2.calcClass_230(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventGuiGraphics2.calcClass_230(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventGuiGraphics2.calcMethod_690(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventGuiGraphics2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventGuiGraphics2.calcClass_230(190868667030635L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventGuiGraphics2.calcMethod_691(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventGuiGraphics2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventGuiGraphics2.calcClass_230(190868667030635L, 0L);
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

    private static MethodHandle calcMethodHandle_230(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'y' || c == 'F' || c == '\u00f2' || c == 'R') {
                field = EventGuiGraphics2.calcField_692(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'y' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'F' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventGuiGraphics2.calcMethod_692(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'k' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_285(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventGuiGraphics2.calcMethodHandle_230(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_300(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventGuiGraphics2.class, "calcObject_285", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

