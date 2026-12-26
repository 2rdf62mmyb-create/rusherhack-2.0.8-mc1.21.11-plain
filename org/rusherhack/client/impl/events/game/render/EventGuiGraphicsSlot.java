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
import net.minecraft.world.inventory.Slot;
import net.minecraft.client.gui.GuiGraphics;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventGuiGraphicsSlot
extends EventCancellable {
    private final GuiGraphics GuiGraphics;
    private final Slot Slot;
    private static final long longValue = VectorUtil.calcUtil3_2(3328038561409317770L, 683560368239270337L, MethodHandles.lookup().lookupClass()).calcLong_10(6811661796158L);
    private static final Object[] listOfObject = new Object[8];
    private static final String[] listOfString = new String[8];

    public Slot getclass_1735() {
        long l = longValue ^ 0x1631E270E0D2L;
        return this.Slot;
    }

    @Override
    public Stage getPreferredStage() {
        long l = longValue ^ 0x5A1CFD87A4B8L;
        return Stage.POST;
    }

    public GuiGraphics getclass_332() {
        long l = longValue ^ 0x4B2D673ED81AL;
        return this.GuiGraphics;
    }

    public EventGuiGraphicsSlot(GuiGraphics class_3322, Slot object) {
        EventGuiGraphicsSlot eventGuiGraphicsSlot = eventGuiGraphicsSlot2;
        EventGuiGraphicsSlot eventGuiGraphicsSlot2 = object;
        Object object2 = object = eventGuiGraphicsSlot;
        object2.GuiGraphics = class_3322;
        object2.Slot = eventGuiGraphicsSlot2;
    }

    static {
        EventGuiGraphicsSlot.doVoid_243();
    }

    private static int calcInt_262(long l, long l2) {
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
            case 1 -> 35;
            case 2 -> 23;
            case 3 -> 20;
            case 4 -> 2;
            case 5 -> 58;
            case 6 -> 22;
            case 7 -> 28;
            case 8 -> 24;
            case 9 -> 57;
            case 10 -> 29;
            case 11 -> 60;
            case 12 -> 31;
            case 13 -> 12;
            case 14 -> 52;
            case 15 -> 50;
            case 16 -> 4;
            case 17 -> 43;
            case 18 -> 41;
            case 19 -> 56;
            case 20 -> 5;
            case 21 -> 45;
            case 22 -> 62;
            case 23 -> 34;
            case 24 -> 53;
            case 25 -> 49;
            case 26 -> 15;
            case 27 -> 59;
            case 28 -> 46;
            case 29 -> 0;
            case 30 -> 8;
            case 31 -> 55;
            case 32 -> 3;
            case 33 -> 48;
            case 34 -> 19;
            case 35 -> 1;
            case 36 -> 30;
            case 37 -> 16;
            case 38 -> 61;
            case 39 -> 21;
            case 40 -> 54;
            case 41 -> 39;
            case 42 -> 14;
            case 43 -> 40;
            case 44 -> 7;
            case 45 -> 63;
            case 46 -> 6;
            case 47 -> 25;
            case 48 -> 47;
            case 49 -> 13;
            case 50 -> 27;
            case 51 -> 10;
            case 52 -> 33;
            case 53 -> 32;
            case 54 -> 9;
            case 55 -> 11;
            case 56 -> 44;
            case 57 -> 36;
            case 58 -> 26;
            case 59 -> 37;
            case 60 -> 17;
            case 61 -> 51;
            case 62 -> 18;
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
        EventGuiGraphicsSlot.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_243() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0002u= ub\u001eo?|ov\u000eltmk~\bi. nz\u001dktkqr\u0003s) `v\u0000bt|by\tb( \u0517";
        objectArray[1] = "\u001ew1!03\u001ew&}<<\u0004<&c<)\u0003Mv<o";
        objectArray[2] = "hf \bLKhf7T@Dr-7J@Qu\\e\u0011\u0012\u0017";
        objectArray[3] = "@H\u0018KZ\u0015\\R\u001a\u0017@\u0001LQQ\u0006G\u0012J\u0014\u001a\u0013M\u000e[\u0014\f\u0011I\u0007J\u0014,\u0011I\u0007J";
        objectArray[4] = "=\u001a\r\u0016;~6\u0015\u001cYZp=\u001e\u0018\u0003";
        objectArray[5] = "f\u000b&Jr<{T+z\u0428F?\u0016*\n|)8\u000f$\u001a";
        objectArray[6] = "@Q5\u000e\u007f!\u0005Oo[\u000e\u0013=pXe41K@u\u000fq/\u0011\u0015";
        Object[] objectArray2 = objectArray;
        objectArray[7] = "!ZWN\u001eo<\u0005Z~\u0100\u0015xWH@A)0NJC";
    }

    private static Class calcClass_233(long l, long l2) {
        Class<?> clazz = null;
        int n = EventGuiGraphicsSlot.calcInt_262(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventGuiGraphicsSlot.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_699(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_700(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_701(long l, long l2) {
        int n = EventGuiGraphicsSlot.calcInt_262(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventGuiGraphicsSlot.calcClass_233(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventGuiGraphicsSlot.calcClass_233(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventGuiGraphicsSlot.calcField_699(clazz3, string2, clazz2)) != null) {
                    EventGuiGraphicsSlot.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventGuiGraphicsSlot.calcField_700(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventGuiGraphicsSlot.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventGuiGraphicsSlot.calcClass_233(343438300734662L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_699(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_700(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_701(long l, long l2) {
        int n = EventGuiGraphicsSlot.calcInt_262(l, l2);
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
                clazz3 = EventGuiGraphicsSlot.calcClass_233(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventGuiGraphicsSlot.calcClass_233(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventGuiGraphicsSlot.calcMethod_699(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventGuiGraphicsSlot.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventGuiGraphicsSlot.calcClass_233(343438300734662L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventGuiGraphicsSlot.calcMethod_700(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventGuiGraphicsSlot.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventGuiGraphicsSlot.calcClass_233(343438300734662L, 0L);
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

    private static MethodHandle calcMethodHandle_233(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'o' || c == '\u00d9' || c == 'J' || c == '\u00e1') {
                field = EventGuiGraphicsSlot.calcField_701(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'o' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'J' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventGuiGraphicsSlot.calcMethod_701(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_288(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventGuiGraphicsSlot.calcMethodHandle_233(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_303(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventGuiGraphicsSlot.class, "calcObject_288", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

