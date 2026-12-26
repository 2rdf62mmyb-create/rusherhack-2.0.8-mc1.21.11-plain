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
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventRenderScreen
extends EventCancellable {
    private final Screen Screen;
    private int intValue;
    private final GuiGraphics GuiGraphics;
    private int intValue_1;
    private final float floatValue;
    private static final long longValue = VectorUtil.calcUtil3_2(-1000017465437905997L, 1479918333338155654L, MethodHandles.lookup().lookupClass()).calcLong_10(35960203558163L);
    private static final Object[] listOfObject = new Object[15];
    private static final String[] listOfString = new String[15];

    public int getMouseX() {
        long l = longValue ^ 0x3E1B7491B7F6L;
        return this.intValue;
    }

    public Screen getScreen() {
        long l = longValue ^ 0x3222B66556D3L;
        return this.Screen;
    }

    public int getMouseY() {
        long l = longValue ^ 0x4568890792C6L;
        return this.intValue_1;
    }

    @Override
    public Stage getPreferredStage() {
        long l = longValue ^ 0x378EFA907C95L;
        return Stage.POST;
    }

    public void setMouseX(int n) {
        long l = longValue ^ 0x203FAF50F517L;
        int n2 = n;
        EventRenderScreen eventRenderScreen = this;
        eventRenderScreen.intValue = n2;
    }

    public GuiGraphics getGraphics() {
        long l = longValue ^ 0x7191056E56E8L;
        return this.GuiGraphics;
    }

    public Matrix3x2fStack getMatrixStack() {
        long l = longValue ^ 0x78210F2E1652L;
        return this.GuiGraphics.method_51448();
    }

    public void setMouseY(int n) {
        long l = longValue ^ 0x1AA406022049L;
        int n2 = n;
        EventRenderScreen eventRenderScreen = this;
        eventRenderScreen.intValue_1 = n2;
    }

    public EventRenderScreen(Screen class_4372, GuiGraphics class_3322, int n, int n2, float f) {
        EventRenderScreen eventRenderScreen;
        long l = longValue ^ 0x43F1BD8180A3L;
        float f2 = f;
        EventRenderScreen eventRenderScreen2 = eventRenderScreen = this;
        EventRenderScreen eventRenderScreen3 = eventRenderScreen;
        eventRenderScreen.Screen = class_4372;
        eventRenderScreen3.GuiGraphics = class_3322;
        eventRenderScreen3.intValue = n;
        eventRenderScreen2.intValue_1 = n2;
        eventRenderScreen2.floatValue = f2;
    }

    public float getPartialTick() {
        long l = longValue ^ 0x379CB12220D1L;
        return this.floatValue;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    static {
        EventRenderScreen.doVoid_55();
    }

    private static int calcInt_55(long l, long l2) {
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
            case 0 -> 51;
            case 1 -> 52;
            case 2 -> 62;
            case 3 -> 36;
            case 4 -> 53;
            case 5 -> 50;
            case 6 -> 17;
            case 7 -> 55;
            case 8 -> 54;
            case 9 -> 61;
            case 10 -> 32;
            case 11 -> 10;
            case 12 -> 56;
            case 13 -> 49;
            case 14 -> 34;
            case 15 -> 13;
            case 16 -> 16;
            case 17 -> 20;
            case 18 -> 33;
            case 19 -> 35;
            case 20 -> 59;
            case 21 -> 27;
            case 22 -> 24;
            case 23 -> 25;
            case 24 -> 26;
            case 25 -> 4;
            case 26 -> 28;
            case 27 -> 1;
            case 28 -> 45;
            case 29 -> 2;
            case 30 -> 15;
            case 31 -> 21;
            case 32 -> 11;
            case 33 -> 7;
            case 34 -> 31;
            case 35 -> 58;
            case 36 -> 40;
            case 37 -> 37;
            case 38 -> 60;
            case 39 -> 42;
            case 40 -> 6;
            case 41 -> 47;
            case 42 -> 23;
            case 43 -> 29;
            case 44 -> 48;
            case 45 -> 46;
            case 46 -> 0;
            case 47 -> 14;
            case 48 -> 3;
            case 49 -> 44;
            case 50 -> 19;
            case 51 -> 8;
            case 52 -> 41;
            case 53 -> 38;
            case 54 -> 5;
            case 55 -> 18;
            case 56 -> 12;
            case 57 -> 43;
            case 58 -> 57;
            case 59 -> 22;
            case 60 -> 9;
            case 61 -> 30;
            case 62 -> 39;
            default -> 63;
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
        EventRenderScreen.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_55() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "G=O\u0005Pg['MYJsK$\u0006HN{M!\\\u0005CbAaM]G|\\<\u0006YG|L*Z\u0005gdM!\\yG|L*ZxA`M*F";
        objectArray[1] = Integer.TYPE;
        EventRenderScreen.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "V\u0007Q(<aV\u0007Ft0nLLFj0{K=\u00165c";
        objectArray[3] = "O[P\u0000^AME\u0019cUZR@O\u001dL\u001cFzCOWE";
        objectArray[4] = Float.TYPE;
        EventRenderScreen.listOfString[4] = "java/lang/Float";
        objectArray[5] = ":Wo3CS:WxoO\\ \u001cxqOI'm/.\u0019";
        objectArray[6] = "\u0018J\"p\u001dU\u0004P ,\u0007A\u0014Sk=\u0000R\u0012\u0016 (\nN\u0003\u00166*\u000eG\u0012\u0016\u0016*\u000eG\u0012";
        objectArray[7] = "V\rT*~\u0010]\u0002Ee\u001f\u001eV\tA?";
        objectArray[8] = "+N=\u0010\u000b\u000bqMzt\u020an,I}\u0017O\u0007wN|\u0016";
        objectArray[9] = "-\u0018SB\u0005#rLD\u001et8y\tKB\u0018\n)L\u0017\u0019D].\u0018@Z\u0014=o\u000bDJt";
        objectArray[10] = "\u0016Qy\b2\u000fLR>l\u0399j\u0011E?\u0001-[T]yQ";
        objectArray[11] = "D\u000bQ\u0015?\u001e\u001e\b\u0016q\u0252{A\f\u0003A;A@\u001f\u0007K";
        objectArray[12] = "\\~iEbi\u0006}.!\u03c4\fYy;\u0011f6Xj?\u001b";
        objectArray[13] = "V(>by\u000f\u0015.55\u001f,-\u001a\u0013X#\u001d\u001b{)#`\u001b\u0010,";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "u[\u0018j~\u001c/X_\u000e\u03e4ypZXit\u0007/\u000eO5";
    }

    private static Class calcClass_55(long l, long l2) {
        Class<?> clazz = null;
        int n = EventRenderScreen.calcInt_55(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventRenderScreen.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_165(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_166(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_167(long l, long l2) {
        int n = EventRenderScreen.calcInt_55(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRenderScreen.calcClass_55(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRenderScreen.calcClass_55(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRenderScreen.calcField_165(clazz3, string2, clazz2)) != null) {
                    EventRenderScreen.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRenderScreen.calcField_166(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRenderScreen.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRenderScreen.calcClass_55(547760087837829L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_165(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_166(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_167(long l, long l2) {
        int n = EventRenderScreen.calcInt_55(l, l2);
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
                clazz3 = EventRenderScreen.calcClass_55(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRenderScreen.calcClass_55(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRenderScreen.calcMethod_165(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRenderScreen.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRenderScreen.calcClass_55(547760087837829L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRenderScreen.calcMethod_166(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRenderScreen.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRenderScreen.calcClass_55(547760087837829L, 0L);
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

    private static MethodHandle calcMethodHandle_55(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'C' || c == '\u00a4' || c == 'r' || c == '\u00e7') {
                field = EventRenderScreen.calcField_167(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'C' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'r' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventRenderScreen.calcMethod_167(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'N' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'B' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_60(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventRenderScreen.calcMethodHandle_55(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_60(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventRenderScreen.class, "calcObject_60", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

