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
import net.minecraft.client.GuiMessage;
import net.minecraft.client.gui.GuiGraphics;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventGuiGraphicsGuiMessageLine
extends EventCancellable {
    private int intValue;
    private final GuiGraphics GuiGraphics;
    private int intValue_1;
    private final GuiMessage.class_7590 class_303class_7590;
    private int intValue_2;
    private int intValue_3;
    private int intValue_4;
    private static final long longValue = VectorUtil.calcUtil3_2(-1981014274193703186L, -8130907278287220084L, MethodHandles.lookup().lookupClass()).calcLong_10(194777092388921L);
    private static final Object[] listOfObject = new Object[12];
    private static final String[] listOfString = new String[12];

    public int getInt_27() {
        long l = longValue ^ 0x36B45166F6E2L;
        return this.intValue_2;
    }

    public void setInt_8(int n) {
        long l = longValue ^ 0x1B889109D4A4L;
        int n2 = n;
        EventGuiGraphicsGuiMessageLine eventGuiGraphicsGuiMessageLine = this;
        eventGuiGraphicsGuiMessageLine.intValue = n2;
    }

    public int getInt_28() {
        long l = longValue ^ 0x5B416446604L;
        return this.intValue_1;
    }

    public void setInt_9(int n) {
        long l = longValue ^ 0x3D7EE72DB16AL;
        int n2 = n;
        EventGuiGraphicsGuiMessageLine eventGuiGraphicsGuiMessageLine = this;
        eventGuiGraphicsGuiMessageLine.intValue_2 = n2;
    }

    public GuiGraphics getclass_332() {
        long l = longValue ^ 0x65471085DB20L;
        return this.GuiGraphics;
    }

    public int getInt_29() {
        long l = longValue ^ 0x70BE246BDBADL;
        return this.intValue;
    }

    public EventGuiGraphicsGuiMessageLine(GuiMessage.class_7590 class_75902, GuiGraphics class_3322, int n, int n2, int n3, int n4, int n5) {
        EventGuiGraphicsGuiMessageLine eventGuiGraphicsGuiMessageLine;
        long l = longValue ^ 0x4E4E06C77685L;
        int n6 = n5;
        EventGuiGraphicsGuiMessageLine eventGuiGraphicsGuiMessageLine2 = eventGuiGraphicsGuiMessageLine = this;
        EventGuiGraphicsGuiMessageLine eventGuiGraphicsGuiMessageLine3 = eventGuiGraphicsGuiMessageLine;
        EventGuiGraphicsGuiMessageLine eventGuiGraphicsGuiMessageLine4 = eventGuiGraphicsGuiMessageLine;
        eventGuiGraphicsGuiMessageLine.class_303class_7590 = class_75902;
        eventGuiGraphicsGuiMessageLine4.GuiGraphics = class_3322;
        eventGuiGraphicsGuiMessageLine4.intValue_3 = n;
        eventGuiGraphicsGuiMessageLine3.intValue_4 = n2;
        eventGuiGraphicsGuiMessageLine3.intValue = n3;
        eventGuiGraphicsGuiMessageLine2.intValue_2 = n4;
        eventGuiGraphicsGuiMessageLine2.intValue_1 = n6;
    }

    public void setInt_10(int n) {
        long l = longValue ^ 0x14719BA878B9L;
        int n2 = n;
        EventGuiGraphicsGuiMessageLine eventGuiGraphicsGuiMessageLine = this;
        eventGuiGraphicsGuiMessageLine.intValue_1 = n2;
    }

    public void setInt_11(int n) {
        long l = longValue ^ 0x63923CB6D8E2L;
        int n2 = n;
        EventGuiGraphicsGuiMessageLine eventGuiGraphicsGuiMessageLine = this;
        eventGuiGraphicsGuiMessageLine.intValue_3 = n2;
    }

    public void setInt_12(int n) {
        long l = longValue ^ 0x63E791DB0DDBL;
        int n2 = n;
        EventGuiGraphicsGuiMessageLine eventGuiGraphicsGuiMessageLine = this;
        eventGuiGraphicsGuiMessageLine.intValue_4 = n2;
    }

    public GuiMessage.class_7590 getclass_303class_7590() {
        long l = longValue ^ 0x2BF64AE0BB51L;
        return this.class_303class_7590;
    }

    public int getInt_30() {
        long l = longValue ^ 0x5D0E103A60F0L;
        return this.intValue_3;
    }

    public int getInt_31() {
        long l = longValue ^ 0x68780BB48DA4L;
        return this.intValue_4;
    }

    static {
        EventGuiGraphicsGuiMessageLine.doVoid_242();
    }

    private static int calcInt_261(long l, long l2) {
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
            case 0 -> 28;
            case 1 -> 14;
            case 2 -> 44;
            case 3 -> 21;
            case 4 -> 51;
            case 5 -> 18;
            case 6 -> 9;
            case 7 -> 49;
            case 8 -> 33;
            case 9 -> 23;
            case 10 -> 24;
            case 11 -> 55;
            case 12 -> 37;
            case 13 -> 3;
            case 14 -> 41;
            case 15 -> 16;
            case 16 -> 57;
            case 17 -> 12;
            case 18 -> 59;
            case 19 -> 36;
            case 20 -> 25;
            case 21 -> 2;
            case 22 -> 26;
            case 23 -> 27;
            case 24 -> 35;
            case 25 -> 48;
            case 26 -> 53;
            case 27 -> 34;
            case 28 -> 40;
            case 29 -> 45;
            case 30 -> 52;
            case 31 -> 42;
            case 32 -> 62;
            case 33 -> 11;
            case 34 -> 38;
            case 35 -> 32;
            case 36 -> 63;
            case 37 -> 61;
            case 38 -> 19;
            case 39 -> 43;
            case 40 -> 8;
            case 41 -> 56;
            case 42 -> 0;
            case 43 -> 46;
            case 44 -> 39;
            case 45 -> 7;
            case 46 -> 17;
            case 47 -> 1;
            case 48 -> 20;
            case 49 -> 31;
            case 50 -> 15;
            case 51 -> 50;
            case 52 -> 58;
            case 53 -> 13;
            case 54 -> 4;
            case 55 -> 29;
            case 56 -> 22;
            case 57 -> 6;
            case 58 -> 47;
            case 59 -> 10;
            case 60 -> 30;
            case 61 -> 60;
            case 62 -> 54;
            default -> 5;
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
        EventGuiGraphicsGuiMessageLine.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_242() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "wZ\u0014io\u001dk@\u00165u\t{C]$q\u0001}F\u0007it\u0005hD]\"k\rv\\\u0000iz\tuM]5x\u0006|M\u0001i\u051a";
        objectArray[1] = Integer.TYPE;
        EventGuiGraphicsGuiMessageLine.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "[SXC\"=[SO\u001f.2A\u0018O\u0001.'Fi\u001f]|pVZM\u001e<\u000b\u0002\u0003\u0015]";
        objectArray[3] = "sZpkcssZg7o|i\u0011g)oin`7v<";
        objectArray[4] = "M1:8\u001dsF>+w|}M5/-";
        objectArray[5] = "j\u0014>\u000eX\u0000m\u0015,3\u0169om\u001a4K\u0019^nE)S";
        objectArray[6] = ":t\u0005;\u001fU=u\u0017\u0006\u04b8:|\"WxMT;$\t";
        objectArray[7] = "\u001a\u0016\tQPi\u001d\u0017\u001bl\u0561\u0006\\@[\u0012\u0002h\u001bF\u0005";
        objectArray[8] = "\"q\nX\u001fR%p\u0018e\u049f=d'X\u001bMS#!\u0006";
        objectArray[9] = "w\u0013\u0010}\u0019+p\u0012\u0002@\u0118Ds^F$E!zA\u0002?";
        objectArray[10] = "#FLPo!$G^m\u0190Ne\u0010\u001e\u0013= \"\u0016@";
        Object[] objectArray2 = objectArray;
        objectArray[11] = ":\b6LGj=\t$q\u0530\u0005|^d\u000f\u0015k;X:";
    }

    private static Class calcClass_232(long l, long l2) {
        Class<?> clazz = null;
        int n = EventGuiGraphicsGuiMessageLine.calcInt_261(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventGuiGraphicsGuiMessageLine.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_696(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_697(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_698(long l, long l2) {
        int n = EventGuiGraphicsGuiMessageLine.calcInt_261(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventGuiGraphicsGuiMessageLine.calcClass_232(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventGuiGraphicsGuiMessageLine.calcClass_232(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventGuiGraphicsGuiMessageLine.calcField_696(clazz3, string2, clazz2)) != null) {
                    EventGuiGraphicsGuiMessageLine.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventGuiGraphicsGuiMessageLine.calcField_697(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventGuiGraphicsGuiMessageLine.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventGuiGraphicsGuiMessageLine.calcClass_232(333085189354838L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_696(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_697(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_698(long l, long l2) {
        int n = EventGuiGraphicsGuiMessageLine.calcInt_261(l, l2);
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
                clazz3 = EventGuiGraphicsGuiMessageLine.calcClass_232(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventGuiGraphicsGuiMessageLine.calcClass_232(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventGuiGraphicsGuiMessageLine.calcMethod_696(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventGuiGraphicsGuiMessageLine.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventGuiGraphicsGuiMessageLine.calcClass_232(333085189354838L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventGuiGraphicsGuiMessageLine.calcMethod_697(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventGuiGraphicsGuiMessageLine.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventGuiGraphicsGuiMessageLine.calcClass_232(333085189354838L, 0L);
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

    private static MethodHandle calcMethodHandle_232(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00aa' || c == '\u00a2' || c == 'e' || c == '\u00cd') {
                field = EventGuiGraphicsGuiMessageLine.calcField_698(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00aa' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventGuiGraphicsGuiMessageLine.calcMethod_698(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'f' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'V' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_287(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventGuiGraphicsGuiMessageLine.calcMethodHandle_232(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_302(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventGuiGraphicsGuiMessageLine.class, "calcObject_287", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

