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
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.gui.GuiGraphics;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public final class EventGuiGraphicsItemStack
extends Event {
    private final int intValue;
    private final int intValue_1;
    private final GuiGraphics GuiGraphics;
    private final ItemStack ItemStack;
    private final float floatValue;
    private static final long longValue = VectorUtil.calcUtil3_2(-2310885517676097680L, 1149080156013407678L, MethodHandles.lookup().lookupClass()).calcLong_10(41344974389108L);
    private static final Object[] listOfObject = new Object[11];
    private static final String[] listOfString = new String[11];

    public int getInt_17() {
        long l = longValue ^ 0x553202D912F6L;
        return this.intValue;
    }

    public GuiGraphics getclass_332() {
        long l = longValue ^ 0x7C8025F45824L;
        return this.GuiGraphics;
    }

    public float getFloat_8() {
        long l = longValue ^ 0x495AE507D010L;
        return this.floatValue;
    }

    public int getInt_18() {
        long l = longValue ^ 0x98A20C5F6BFL;
        return this.intValue_1;
    }

    public EventGuiGraphicsItemStack(GuiGraphics class_3322, int n, int n2, float f, ItemStack object) {
        EventGuiGraphicsItemStack eventGuiGraphicsItemStack = eventGuiGraphicsItemStack2;
        EventGuiGraphicsItemStack eventGuiGraphicsItemStack2 = object;
        Object object2 = object = eventGuiGraphicsItemStack;
        Object object3 = object;
        object.GuiGraphics = class_3322;
        object3.intValue = n;
        object3.intValue_1 = n2;
        object2.floatValue = f;
        object2.ItemStack = eventGuiGraphicsItemStack2;
    }

    public ItemStack getclass_1799() {
        long l = longValue ^ 0x4A5B5364B03AL;
        EventGuiGraphicsItemStack eventGuiGraphicsItemStack = this;
        return eventGuiGraphicsItemStack.ItemStack;
    }

    static {
        EventGuiGraphicsItemStack.doVoid_234();
    }

    private static int calcInt_253(long l, long l2) {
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
            case 0 -> 16;
            case 1 -> 15;
            case 2 -> 56;
            case 3 -> 50;
            case 4 -> 28;
            case 5 -> 58;
            case 6 -> 3;
            case 7 -> 46;
            case 8 -> 59;
            case 9 -> 37;
            case 10 -> 14;
            case 11 -> 0;
            case 12 -> 26;
            case 13 -> 63;
            case 14 -> 8;
            case 15 -> 57;
            case 16 -> 36;
            case 17 -> 51;
            case 18 -> 62;
            case 19 -> 22;
            case 20 -> 19;
            case 21 -> 21;
            case 22 -> 34;
            case 23 -> 54;
            case 24 -> 13;
            case 25 -> 52;
            case 26 -> 40;
            case 27 -> 18;
            case 28 -> 23;
            case 29 -> 32;
            case 30 -> 43;
            case 31 -> 39;
            case 32 -> 29;
            case 33 -> 47;
            case 34 -> 11;
            case 35 -> 10;
            case 36 -> 31;
            case 37 -> 30;
            case 38 -> 38;
            case 39 -> 20;
            case 40 -> 24;
            case 41 -> 44;
            case 42 -> 5;
            case 43 -> 4;
            case 44 -> 6;
            case 45 -> 33;
            case 46 -> 35;
            case 47 -> 42;
            case 48 -> 55;
            case 49 -> 45;
            case 50 -> 2;
            case 51 -> 1;
            case 52 -> 12;
            case 53 -> 49;
            case 54 -> 41;
            case 55 -> 9;
            case 56 -> 61;
            case 57 -> 60;
            case 58 -> 48;
            case 59 -> 7;
            case 60 -> 53;
            case 61 -> 27;
            case 62 -> 17;
            default -> 25;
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
        EventGuiGraphicsItemStack.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_234() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "jJs\u001db\u0013vPqAx\u0007fS:P|\u000f`V`\u001dy\u000buT:Vf\u0003kLg\u001dw\u0007h]:Au\ba]f\u001d\u02a0";
        objectArray[1] = Integer.TYPE;
        EventGuiGraphicsItemStack.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "'bYd;d'bN87k=)N&7~:X\u001eyd";
        objectArray[3] = "6\u0003O2\u0003=6\u0003Xn\u000f2,HXp\u000f'+9\n+Wm";
        objectArray[4] = Float.TYPE;
        EventGuiGraphicsItemStack.listOfString[4] = "java/lang/Float";
        objectArray[5] = "r[9\u000f~ByT(@\u001fLr_,\u001a";
        objectArray[6] = "\u001ctZ\u001dj!\u000fs^e\u0110MGs\u000f\u001cnw\u0019>VT";
        objectArray[7] = "]r\u0016\tl`Nu\u0012q\u04cb\f\u0006uC\bh6X8\u001a@";
        objectArray[8] = "@\nfyroS\rb\u0001\u020b\u0003\u001bVi`yyBAao";
        objectArray[9] = "M+-8>\u001c^,)@\u046ap\u0015+~$o\u0012Ht#2";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "=d\u00105cU.c\u0014M\u01cd9da\u001278Ic3\u00022";
    }

    private static Class calcClass_224(long l, long l2) {
        Class<?> clazz = null;
        int n = EventGuiGraphicsItemStack.calcInt_253(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventGuiGraphicsItemStack.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_672(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_673(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_674(long l, long l2) {
        int n = EventGuiGraphicsItemStack.calcInt_253(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventGuiGraphicsItemStack.calcClass_224(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventGuiGraphicsItemStack.calcClass_224(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventGuiGraphicsItemStack.calcField_672(clazz3, string2, clazz2)) != null) {
                    EventGuiGraphicsItemStack.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventGuiGraphicsItemStack.calcField_673(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventGuiGraphicsItemStack.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventGuiGraphicsItemStack.calcClass_224(375401557848771L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_672(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_673(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_674(long l, long l2) {
        int n = EventGuiGraphicsItemStack.calcInt_253(l, l2);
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
                clazz3 = EventGuiGraphicsItemStack.calcClass_224(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventGuiGraphicsItemStack.calcClass_224(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventGuiGraphicsItemStack.calcMethod_672(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventGuiGraphicsItemStack.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventGuiGraphicsItemStack.calcClass_224(375401557848771L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventGuiGraphicsItemStack.calcMethod_673(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventGuiGraphicsItemStack.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventGuiGraphicsItemStack.calcClass_224(375401557848771L, 0L);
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

    private static MethodHandle calcMethodHandle_224(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'e' || c == '\u00d2' || c == 'l' || c == '\u00e5') {
                field = EventGuiGraphicsItemStack.calcField_674(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'e' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'l' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventGuiGraphicsItemStack.calcMethod_674(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'b' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_279(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventGuiGraphicsItemStack.calcMethodHandle_224(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_294(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventGuiGraphicsItemStack.class, "calcObject_279", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

