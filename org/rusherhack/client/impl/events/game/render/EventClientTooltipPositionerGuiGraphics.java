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
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventClientTooltipPositionerGuiGraphics
extends EventCancellable {
    private final int intValue;
    private final ClientTooltipPositioner ClientTooltipPositioner;
    private final int intValue_1;
    private final GuiGraphics GuiGraphics;
    private final List<ClientTooltipComponent> list;
    private static final long longValue = VectorUtil.calcUtil3_2(6331767877143531831L, 8031816076895869851L, MethodHandles.lookup().lookupClass()).calcLong_10(33208666160110L);
    private static final Object[] listOfObject = new Object[15];
    private static final String[] listOfString = new String[15];

    public int getInt_25() {
        long l = longValue ^ 0x7902C6CBEE21L;
        return this.intValue;
    }

    public EventClientTooltipPositionerGuiGraphics(GuiGraphics class_3322, List<ClientTooltipComponent> list, int n, int n2, ClientTooltipPositioner object) {
        EventClientTooltipPositionerGuiGraphics eventClientTooltipPositionerGuiGraphics = eventClientTooltipPositionerGuiGraphics2;
        EventClientTooltipPositionerGuiGraphics eventClientTooltipPositionerGuiGraphics2 = object;
        Object object2 = object = eventClientTooltipPositionerGuiGraphics;
        Object object3 = object;
        object.GuiGraphics = class_3322;
        object3.list = list;
        object3.intValue = n;
        object2.intValue_1 = n2;
        object2.ClientTooltipPositioner = eventClientTooltipPositionerGuiGraphics2;
    }

    public GuiGraphics getclass_332() {
        long l = longValue ^ 0x46162B96C653L;
        return this.GuiGraphics;
    }

    public Matrix3x2fStack getMatrix3x2fStack() {
        long l = longValue ^ 0x51D527AB5EDDL;
        return this.GuiGraphics.method_51448();
    }

    public int getInt_26() {
        long l = longValue ^ 0x13D7388F5F8CL;
        return this.intValue_1;
    }

    @Override
    public Stage getPreferredStage() {
        long l = longValue ^ 0x34EDAA6505F0L;
        return Stage.POST;
    }

    public ClientTooltipPositioner getclass_8000() {
        long l = longValue ^ 0x7D5F435086C6L;
        return this.ClientTooltipPositioner;
    }

    public List<ClientTooltipComponent> getList() {
        long l = longValue ^ 0x100DC2307037L;
        return this.list;
    }

    static {
        EventClientTooltipPositionerGuiGraphics.doVoid_239();
    }

    private static int calcInt_258(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 41;
            case 2 -> 53;
            case 3 -> 49;
            case 4 -> 60;
            case 5 -> 3;
            case 6 -> 10;
            case 7 -> 33;
            case 8 -> 8;
            case 9 -> 27;
            case 10 -> 6;
            case 11 -> 52;
            case 12 -> 30;
            case 13 -> 29;
            case 14 -> 9;
            case 15 -> 23;
            case 16 -> 25;
            case 17 -> 46;
            case 18 -> 5;
            case 19 -> 4;
            case 20 -> 7;
            case 21 -> 62;
            case 22 -> 35;
            case 23 -> 48;
            case 24 -> 28;
            case 25 -> 20;
            case 26 -> 57;
            case 27 -> 43;
            case 28 -> 32;
            case 29 -> 51;
            case 30 -> 11;
            case 31 -> 54;
            case 32 -> 15;
            case 33 -> 55;
            case 34 -> 63;
            case 35 -> 61;
            case 36 -> 22;
            case 37 -> 26;
            case 38 -> 56;
            case 39 -> 50;
            case 40 -> 24;
            case 41 -> 59;
            case 42 -> 34;
            case 43 -> 40;
            case 44 -> 39;
            case 45 -> 37;
            case 46 -> 12;
            case 47 -> 44;
            case 48 -> 2;
            case 49 -> 13;
            case 50 -> 42;
            case 51 -> 16;
            case 52 -> 36;
            case 53 -> 1;
            case 54 -> 0;
            case 55 -> 58;
            case 56 -> 17;
            case 57 -> 45;
            case 58 -> 38;
            case 59 -> 47;
            case 60 -> 21;
            case 61 -> 14;
            case 62 -> 18;
            default -> 19;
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
        EventClientTooltipPositionerGuiGraphics.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_239() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "?h,qB\t#r.-X\u001d3qe<\\\u00155t?qY\u0011 ve:F\u0019>n8qW\u001d=\u007fe-U\u00124\u007f9q\u041a";
        objectArray[1] = Integer.TYPE;
        EventClientTooltipPositionerGuiGraphics.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "J`I/8AJ`^s4NP+^m4[WZ\u00051e\u0018";
        objectArray[3] = "A;\u0012M^eA;\u0005\u0011Rj[p\u0005\u000fR\u007f\\\u0001UP\u0001";
        objectArray[4] = "[\u000e\u00058<\u0007Y\u0010L[7\u001cF\u0015\u001a%.ZR/\u0016w5\u0003";
        objectArray[5] = "o$RX0\u0000q,H\u0017R\u001cv1";
        objectArray[6] = ";f\u0013\u0004\u001c2'|\u0011X\u0006&7\u007fZI\u000151:\u0011\\\u000b) :\u0007^\u000f 1:'^\u000f 1";
        objectArray[7] = "c,;'M\u0012h#*h,\u001cc(.2";
        objectArray[8] = "\"AA \u0011Z{SQ?|Du_N)\u0010v%\u001a\u0012rL!\"QB)\u0010N#O\u0012r|";
        objectArray[9] = "\u000e7h/<N\u0013/rE\u0451/P9y#jR\u00041r.";
        objectArray[10] = "3VuXr\u0012.No2\u0201slKd\\r\b5YtC";
        objectArray[11] = "l?dN%Y/a?N\u0015m\u0017\u0003R4)R:\">Xj\fa\"";
        objectArray[12] = "tX\b3\u0014#i@\u0012Y\u01c3B(B\u0018$\u001c3i\u001c\u00198";
        objectArray[13] = "HO\u0002}:BUW\u0018\u0017\u0187#]\\\u0013z4\u001d@L\u0013";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "\"Cr\u0017\u0018m?[h}\u052b\f7Pc\u0010\u00162*@c";
    }

    private static Class calcClass_229(long l, long l2) {
        Class<?> clazz = null;
        int n = EventClientTooltipPositionerGuiGraphics.calcInt_258(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventClientTooltipPositionerGuiGraphics.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_687(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_688(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_689(long l, long l2) {
        int n = EventClientTooltipPositionerGuiGraphics.calcInt_258(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventClientTooltipPositionerGuiGraphics.calcClass_229(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventClientTooltipPositionerGuiGraphics.calcClass_229(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventClientTooltipPositionerGuiGraphics.calcField_687(clazz3, string2, clazz2)) != null) {
                    EventClientTooltipPositionerGuiGraphics.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventClientTooltipPositionerGuiGraphics.calcField_688(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventClientTooltipPositionerGuiGraphics.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventClientTooltipPositionerGuiGraphics.calcClass_229(555107275389584L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_687(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_688(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_689(long l, long l2) {
        int n = EventClientTooltipPositionerGuiGraphics.calcInt_258(l, l2);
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
                clazz3 = EventClientTooltipPositionerGuiGraphics.calcClass_229(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventClientTooltipPositionerGuiGraphics.calcClass_229(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventClientTooltipPositionerGuiGraphics.calcMethod_687(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventClientTooltipPositionerGuiGraphics.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventClientTooltipPositionerGuiGraphics.calcClass_229(555107275389584L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventClientTooltipPositionerGuiGraphics.calcMethod_688(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventClientTooltipPositionerGuiGraphics.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventClientTooltipPositionerGuiGraphics.calcClass_229(555107275389584L, 0L);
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

    private static MethodHandle calcMethodHandle_229(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c1' || c == 'l' || c == '\u00f1' || c == '\u00a2') {
                field = EventClientTooltipPositionerGuiGraphics.calcField_689(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'l' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventClientTooltipPositionerGuiGraphics.calcMethod_689(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'f' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_284(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventClientTooltipPositionerGuiGraphics.calcMethodHandle_229(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_299(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventClientTooltipPositionerGuiGraphics.class, "calcObject_284", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

