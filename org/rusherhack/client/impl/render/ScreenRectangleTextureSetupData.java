/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.util.function.Consumer;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.render.IMixinGuiGraphics;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class ScreenRectangleTextureSetupData
extends Record
implements GuiElementRenderState {
    private final ScreenRectangle ScreenRectangle;
    private final TextureSetup TextureSetup;
    private final RenderPipeline renderPipeline;
    private final ScreenRectangle class_8030_1;
    private final Consumer<VertexConsumer> consumer;
    private static final long longValue = VectorUtil.calcUtil3_2(4060939183856204922L, 75395162003985034L, MethodHandles.lookup().lookupClass()).calcLong_10(38701793839597L);
    private static final Object[] listOfObject = new Object[13];
    private static final String[] listOfString = new String[13];

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ScreenRectangleTextureSetupData.class, "\u02a4;\u00da;\u0577;\u01e9;\u0373", "renderPipeline", "TextureSetup", "class_8030_1", "ScreenRectangle", "consumer"}, this);
    }

    public ScreenRectangleTextureSetupData(RenderPipeline renderPipeline, TextureSetup class_112312, GuiGraphics class_3322, ScreenRectangle class_80302, Consumer<VertexConsumer> object) {
        ScreenRectangleTextureSetupData screenRectangleTextureSetupData = object2;
        Object object2 = object;
        object = screenRectangleTextureSetupData;
        ((ScreenRectangleTextureSetupData)object)(renderPipeline, class_112312, ((IMixinGuiGraphics)class_3322).getScissorStack().method_70863(), class_80302, (Consumer<VertexConsumer>)object2);
    }

    public ScreenRectangleTextureSetupData(RenderPipeline renderPipeline, TextureSetup class_112312, ScreenRectangle class_80302, ScreenRectangle class_80303, Consumer<VertexConsumer> object) {
        ScreenRectangleTextureSetupData screenRectangleTextureSetupData = object2;
        Object object2 = object;
        Object object3 = object = screenRectangleTextureSetupData;
        Object object4 = object;
        ((Record)object)();
        ((ScreenRectangleTextureSetupData)object).renderPipeline = renderPipeline;
        ((ScreenRectangleTextureSetupData)object4).TextureSetup = class_112312;
        ((ScreenRectangleTextureSetupData)object4).class_8030_1 = class_80302;
        ((ScreenRectangleTextureSetupData)object3).ScreenRectangle = class_80303;
        ((ScreenRectangleTextureSetupData)object3).consumer = object2;
    }

    public RenderPipeline pipeline() {
        long l = longValue ^ 0x7E374E557456L;
        return this.renderPipeline;
    }

    public void method_70917(VertexConsumer object) {
        long l = longValue ^ 0x6E4207759DDEL;
        ScreenRectangleTextureSetupData screenRectangleTextureSetupData = screenRectangleTextureSetupData2;
        ScreenRectangleTextureSetupData screenRectangleTextureSetupData2 = object;
        object = screenRectangleTextureSetupData;
        object.consumer.accept((VertexConsumer)screenRectangleTextureSetupData2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ScreenRectangleTextureSetupData.class, "\u02a4;\u00da;\u0577;\u01e9;\u0373", "renderPipeline", "TextureSetup", "class_8030_1", "ScreenRectangle", "consumer"}, this);
    }

    public ScreenRectangle scissorArea() {
        long l = longValue ^ 0x25E4F08077E8L;
        return this.class_8030_1;
    }

    @Override
    public final boolean equals(Object object) {
        ScreenRectangleTextureSetupData screenRectangleTextureSetupData = object2;
        Object object2 = object;
        object = screenRectangleTextureSetupData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ScreenRectangleTextureSetupData.class, "\u02a4;\u00da;\u0577;\u01e9;\u0373", "renderPipeline", "TextureSetup", "class_8030_1", "ScreenRectangle", "consumer"}, object, object2);
    }

    public ScreenRectangle bounds() {
        long l = longValue ^ 0x584D8EFC4EB3L;
        return this.ScreenRectangle;
    }

    public Consumer<VertexConsumer> getConsumer() {
        long l = longValue ^ 0x5407B884DF5L;
        return this.consumer;
    }

    public TextureSetup textureSetup() {
        long l = longValue ^ 0x2E0225045917L;
        return this.TextureSetup;
    }

    static {
        ScreenRectangleTextureSetupData.doVoid_317();
    }

    private static int calcInt_330(long l, long l2) {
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
            case 0 -> 37;
            case 1 -> 63;
            case 2 -> 57;
            case 3 -> 27;
            case 4 -> 32;
            case 5 -> 40;
            case 6 -> 31;
            case 7 -> 29;
            case 8 -> 20;
            case 9 -> 4;
            case 10 -> 45;
            case 11 -> 41;
            case 12 -> 36;
            case 13 -> 12;
            case 14 -> 56;
            case 15 -> 54;
            case 16 -> 50;
            case 17 -> 44;
            case 18 -> 22;
            case 19 -> 34;
            case 20 -> 13;
            case 21 -> 19;
            case 22 -> 11;
            case 23 -> 47;
            case 24 -> 5;
            case 25 -> 30;
            case 26 -> 16;
            case 27 -> 23;
            case 28 -> 0;
            case 29 -> 43;
            case 30 -> 38;
            case 31 -> 1;
            case 32 -> 26;
            case 33 -> 60;
            case 34 -> 53;
            case 35 -> 10;
            case 36 -> 8;
            case 37 -> 18;
            case 38 -> 33;
            case 39 -> 17;
            case 40 -> 14;
            case 41 -> 51;
            case 42 -> 2;
            case 43 -> 48;
            case 44 -> 6;
            case 45 -> 24;
            case 46 -> 42;
            case 47 -> 46;
            case 48 -> 62;
            case 49 -> 21;
            case 50 -> 15;
            case 51 -> 28;
            case 52 -> 61;
            case 53 -> 7;
            case 54 -> 3;
            case 55 -> 35;
            case 56 -> 55;
            case 57 -> 25;
            case 58 -> 9;
            case 59 -> 59;
            case 60 -> 49;
            case 61 -> 39;
            case 62 -> 52;
            default -> 58;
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
        ScreenRectangleTextureSetupData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_317() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "vN+ghHjT);r\\zWb*vT|R8gsPiPb;\u007fS}Y>g\u0221";
        objectArray[1] = "vSi\u001aemvS~Fibl\u0018~Xiwki,\u0005:7)";
        objectArray[2] = "!/zz\u000eL(!y3MA.!m1PGl0~$\u0006O+.rz1F,$r&3J2%{=\rF";
        objectArray[3] = "\buck\u0018a\but7\u0014n\u0012>t)\u0014{\u0015O/uF8";
        objectArray[4] = "Kn-\u0001X6Uf7N\u00106Ol/\t\u0019-\u000fL4\u000e\u00056Lj)";
        objectArray[5] = "5m\"9l(>b3v\r&5i7,";
        objectArray[6] = Void.TYPE;
        ScreenRectangleTextureSetupData.listOfString[6] = "java/lang/Void";
        objectArray[7] = "382?\u00033xm-Z\u0516\u000e9?1(\u00171`c,0";
        objectArray[8] = ")9#'_Qbl<B\u034el\"7&9QQsc}y";
        objectArray[9] = "\u0011*\u000fwV\u0013Z\u007f\u0010\u0012\u01dd.\u001b-\f`B\u0011Bq\u0011x";
        objectArray[10] = "be\u0002P~,)0\u001d5\u00c6\u0011k<UGx*hkS^";
        objectArray[11] = "Cy\u001c%\"d\b,\u0003@\u02e4YJb\u001d'p \tt\r&";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "\u000fmGV%\\^9\u001c\u0016A\b_l@U=a\u000f`\u001cV/\u0003_iAAA]Sa\\Cq\u001cHnS-";
    }

    private static Class calcClass_287(long l, long l2) {
        Class<?> clazz = null;
        int n = ScreenRectangleTextureSetupData.calcInt_330(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ScreenRectangleTextureSetupData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_861(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_862(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_863(long l, long l2) {
        int n = ScreenRectangleTextureSetupData.calcInt_330(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ScreenRectangleTextureSetupData.calcClass_287(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ScreenRectangleTextureSetupData.calcClass_287(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ScreenRectangleTextureSetupData.calcField_861(clazz3, string2, clazz2)) != null) {
                    ScreenRectangleTextureSetupData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ScreenRectangleTextureSetupData.calcField_862(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ScreenRectangleTextureSetupData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ScreenRectangleTextureSetupData.calcClass_287(373153674651601L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_861(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_862(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_863(long l, long l2) {
        int n = ScreenRectangleTextureSetupData.calcInt_330(l, l2);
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
                clazz3 = ScreenRectangleTextureSetupData.calcClass_287(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ScreenRectangleTextureSetupData.calcClass_287(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ScreenRectangleTextureSetupData.calcMethod_861(clazz, string, clazz2, n2, classArray2)) != null) {
                        ScreenRectangleTextureSetupData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ScreenRectangleTextureSetupData.calcClass_287(373153674651601L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ScreenRectangleTextureSetupData.calcMethod_862(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ScreenRectangleTextureSetupData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ScreenRectangleTextureSetupData.calcClass_287(373153674651601L, 0L);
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

    private static MethodHandle calcMethodHandle_287(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'D' || c == '\u00d5' || c == 'H' || c == '\u00c0') {
                field = ScreenRectangleTextureSetupData.calcField_863(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'D' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ScreenRectangleTextureSetupData.calcMethod_863(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00eb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_353(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ScreenRectangleTextureSetupData.calcMethodHandle_287(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_374(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ScreenRectangleTextureSetupData.class, "calcObject_353", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

