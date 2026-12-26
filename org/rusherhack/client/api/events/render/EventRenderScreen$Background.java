/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventRenderScreen$Background
extends EventCancellable {
    private final GuiGraphics GuiGraphics;
    private final Screen Screen;
    private static final long longValue = VectorUtil.calcUtil3_2(-8531081498008002228L, 4155603090669830044L, MethodHandles.lookup().lookupClass()).calcLong_10(11592577356824L);
    private static final Object[] listOfObject = new Object[6];
    private static final String[] listOfString = new String[6];

    public EventRenderScreen$Background(Screen class_4372, GuiGraphics object) {
        EventRenderScreen$Background eventRenderScreen$Background = eventRenderScreen$Background2;
        EventRenderScreen$Background eventRenderScreen$Background2 = object;
        Object object2 = object = eventRenderScreen$Background;
        object2.Screen = class_4372;
        object2.GuiGraphics = eventRenderScreen$Background2;
    }

    public GuiGraphics getGraphics() {
        long l = longValue ^ 0x19F672B7D063L;
        return this.GuiGraphics;
    }

    public Screen getScreen() {
        long l = longValue ^ 0x3D7E84465737L;
        return this.Screen;
    }

    static {
        EventRenderScreen$Background.doVoid_56();
    }

    private static int calcInt_56(long l, long l2) {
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
            case 0 -> 0;
            case 1 -> 48;
            case 2 -> 53;
            case 3 -> 46;
            case 4 -> 58;
            case 5 -> 52;
            case 6 -> 21;
            case 7 -> 7;
            case 8 -> 31;
            case 9 -> 63;
            case 10 -> 39;
            case 11 -> 49;
            case 12 -> 27;
            case 13 -> 50;
            case 14 -> 19;
            case 15 -> 20;
            case 16 -> 35;
            case 17 -> 22;
            case 18 -> 6;
            case 19 -> 18;
            case 20 -> 51;
            case 21 -> 3;
            case 22 -> 40;
            case 23 -> 43;
            case 24 -> 16;
            case 25 -> 36;
            case 26 -> 62;
            case 27 -> 28;
            case 28 -> 26;
            case 29 -> 23;
            case 30 -> 32;
            case 31 -> 29;
            case 32 -> 44;
            case 33 -> 60;
            case 34 -> 41;
            case 35 -> 54;
            case 36 -> 15;
            case 37 -> 8;
            case 38 -> 25;
            case 39 -> 38;
            case 40 -> 9;
            case 41 -> 12;
            case 42 -> 10;
            case 43 -> 17;
            case 44 -> 57;
            case 45 -> 14;
            case 46 -> 5;
            case 47 -> 4;
            case 48 -> 24;
            case 49 -> 1;
            case 50 -> 11;
            case 51 -> 2;
            case 52 -> 30;
            case 53 -> 56;
            case 54 -> 42;
            case 55 -> 45;
            case 56 -> 55;
            case 57 -> 37;
            case 58 -> 47;
            case 59 -> 61;
            case 60 -> 33;
            case 61 -> 59;
            case 62 -> 13;
            default -> 34;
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
        EventRenderScreen$Background.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_56() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "w1k\u001ax\tk+iFb\u001d{(\"Wf\u0015}-x\u001ak\fqmiBo\u0012l0\"Fo\u0012|&~\u001aO\n}-xfo\u0012|&~gi\u000e}&b\u0010H\u001d{(kFe\tv'";
        objectArray[1] = "\u0016\n\u0011S6[\u0016\n\u0006\u000f:T\fA\u0006\u0011:A\u000b0VNi";
        objectArray[2] = "\rUX95\u0010\rUOe9\u001f\u0017\u001eO{9\n\u0010o\u0018$o";
        objectArray[3] = "'`\u0007z8\u001b,o\u00165Y\u0015'd\u0012o";
        objectArray[4] = "\u0016\u0006W\u0001T\u0011YULb\u04f2,WNG\u0004\tPDY\u0014";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "[K)\u0006h&\u0014\u00182e\u0261\u001b]\u0016m\u0018bjU\u000b&\t";
    }

    private static Class calcClass_56(long l, long l2) {
        Class<?> clazz = null;
        int n = EventRenderScreen$Background.calcInt_56(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventRenderScreen$Background.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_168(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_169(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_170(long l, long l2) {
        int n = EventRenderScreen$Background.calcInt_56(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRenderScreen$Background.calcClass_56(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRenderScreen$Background.calcClass_56(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRenderScreen$Background.calcField_168(clazz3, string2, clazz2)) != null) {
                    EventRenderScreen$Background.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRenderScreen$Background.calcField_169(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRenderScreen$Background.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRenderScreen$Background.calcClass_56(246096858325412L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_168(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_169(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_170(long l, long l2) {
        int n = EventRenderScreen$Background.calcInt_56(l, l2);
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
                clazz3 = EventRenderScreen$Background.calcClass_56(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRenderScreen$Background.calcClass_56(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRenderScreen$Background.calcMethod_168(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRenderScreen$Background.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRenderScreen$Background.calcClass_56(246096858325412L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRenderScreen$Background.calcMethod_169(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRenderScreen$Background.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRenderScreen$Background.calcClass_56(246096858325412L, 0L);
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

    private static MethodHandle calcMethodHandle_56(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dd' || c == '\u00d0' || c == 'j' || c == '\u00df') {
                field = EventRenderScreen$Background.calcField_170(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d0' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'j' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventRenderScreen$Background.calcMethod_170(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_61(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventRenderScreen$Background.calcMethodHandle_56(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_61(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventRenderScreen$Background.class, "calcObject_61", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

