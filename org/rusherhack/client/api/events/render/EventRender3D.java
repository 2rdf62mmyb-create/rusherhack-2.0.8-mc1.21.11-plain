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
import net.minecraft.world.level.Level;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.vertex.PoseStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.render.EventRender;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class EventRender3D
extends EventRender {
    private final IRenderer3D iRenderer3D;
    private final PoseStack PoseStack;
    private static int[] listOfInt;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public EventRender3D(IRenderer3D iRenderer3D, PoseStack class_45872, float f) {
        EventRender3D eventRender3D;
        float f2 = f;
        EventRender3D eventRender3D2 = eventRender3D = this;
        super(f2);
        eventRender3D2.iRenderer3D = iRenderer3D;
        eventRender3D2.PoseStack = class_45872;
    }

    public IRenderer3D getRenderer() {
        long l = longValue ^ 0x258DE331A940L;
        return this.iRenderer3D;
    }

    public Level getLevel() {
        long l = longValue ^ 0x60836FF5797CL;
        Minecraft class_3102 = Globals.Minecraft;
        return class_3102.level;
    }

    public PoseStack getMatrixStack() {
        long l = longValue ^ 0xD96088935DEL;
        return this.PoseStack;
    }

    public static void setIntArray_4(int[] nArray) {
        listOfInt = nArray;
    }

    public static int[] getIntArray_4() {
        return listOfInt;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(5197010690765948512L, -3075635147407001731L, MethodHandles.lookup().lookupClass()).calcLong_10(10505260501047L);
        long l = longValue ^ 0x603E1D84A841L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        EventRender3D.doVoid_47();
        if (EventRender3D.getIntArray_4() != null) {
            EventRender3D.setIntArray_4(new int[2]);
        }
    }

    private static int calcInt_47(long l, long l2) {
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
            case 0 -> 26;
            case 1 -> 24;
            case 2 -> 12;
            case 3 -> 29;
            case 4 -> 58;
            case 5 -> 0;
            case 6 -> 27;
            case 7 -> 4;
            case 8 -> 19;
            case 9 -> 61;
            case 10 -> 39;
            case 11 -> 6;
            case 12 -> 35;
            case 13 -> 1;
            case 14 -> 33;
            case 15 -> 17;
            case 16 -> 23;
            case 17 -> 41;
            case 18 -> 42;
            case 19 -> 46;
            case 20 -> 13;
            case 21 -> 22;
            case 22 -> 45;
            case 23 -> 3;
            case 24 -> 53;
            case 25 -> 52;
            case 26 -> 63;
            case 27 -> 47;
            case 28 -> 18;
            case 29 -> 25;
            case 30 -> 38;
            case 31 -> 56;
            case 32 -> 15;
            case 33 -> 32;
            case 34 -> 54;
            case 35 -> 37;
            case 36 -> 30;
            case 37 -> 57;
            case 38 -> 62;
            case 39 -> 31;
            case 40 -> 2;
            case 41 -> 16;
            case 42 -> 9;
            case 43 -> 48;
            case 44 -> 11;
            case 45 -> 49;
            case 46 -> 5;
            case 47 -> 50;
            case 48 -> 28;
            case 49 -> 10;
            case 50 -> 21;
            case 51 -> 43;
            case 52 -> 55;
            case 53 -> 36;
            case 54 -> 59;
            case 55 -> 40;
            case 56 -> 20;
            case 57 -> 51;
            case 58 -> 14;
            case 59 -> 34;
            case 60 -> 44;
            case 61 -> 60;
            case 62 -> 8;
            default -> 7;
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
        EventRender3D.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_47() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "e&.y'\u0004y<,%=\u0010i?g49\u0018o:=y4\u0001cz,!0\u001f~'g%0\u001fn1;y\u0010\u0007o:=\u00050\u001fn1;d\u0011";
        objectArray[1] = "6g";
        objectArray[2] = "\\h";
        objectArray[3] = Void.TYPE;
        EventRender3D.listOfString[3] = "java/lang/Void";
        objectArray[4] = "9\u0017\u000b~8d%\r\t\"\"p5\u000eB3&x3\u000b\u0018~+a?K\u001e5$u3\u0017B\u0019\u0018t8\u0001\t\"/ce!";
        objectArray[5] = "lUC,>5lUTp2:v\u001eTn2/qo\u00037kk";
        objectArray[6] = "#\u001b\u00145E\u0014#\u001b\u0003iI\u001b9P\u0003wI\u000e>!S*\u0018";
        objectArray[7] = "\u00077I\u001f\u0005U\u00077^C\tZ\u001d|^]\tO\u001a\r\u000b\u0002P";
        objectArray[8] = "$#Ko^|89I3Dh(:\u0002\"@`.?XoMy\"\u007fk-Ck*=_";
        objectArray[9] = "JFseR-AIb*3#JBfp";
        objectArray[10] = "3^\u0007+DZc_U\u0011\u05ae4gQD`^I1\u001c\\j";
        objectArray[11] = "\u000b\tAZ\u0007uT\fVXfcV\u0001LM14\t\\\u0017!ZpP\u0000\u0019H\t5\r\u0003";
        objectArray[12] = "\u0001E!hTEQDsR\u04fc+W\u001afbYLQK`m7";
        objectArray[13] = "=s:D\u0018hmrh~\u01dc\u0006k,}N\u0015am}{A{<c5z\u0017\u0015ek2w~";
        objectArray[14] = "s@2x\u0007R#A`B\u018c< Cs\"\u001d\\`\u0016\u007f-";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "ZULa?U\u000eV\faVU\f3\td?K\u0006KVa(I";
    }

    private static Class calcClass_47(long l, long l2) {
        Class<?> clazz = null;
        int n = EventRender3D.calcInt_47(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventRender3D.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_141(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_142(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_143(long l, long l2) {
        int n = EventRender3D.calcInt_47(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRender3D.calcClass_47(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRender3D.calcClass_47(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRender3D.calcField_141(clazz3, string2, clazz2)) != null) {
                    EventRender3D.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRender3D.calcField_142(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRender3D.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRender3D.calcClass_47(640246577058538L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_141(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_142(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_143(long l, long l2) {
        int n = EventRender3D.calcInt_47(l, l2);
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
                clazz3 = EventRender3D.calcClass_47(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRender3D.calcClass_47(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRender3D.calcMethod_141(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRender3D.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRender3D.calcClass_47(640246577058538L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRender3D.calcMethod_142(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRender3D.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRender3D.calcClass_47(640246577058538L, 0L);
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

    private static MethodHandle calcMethodHandle_47(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c6' || c == 'K' || c == 'O' || c == '\u00a4') {
                field = EventRender3D.calcField_143(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'K' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'O' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventRender3D.calcMethod_143(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_52(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventRender3D.calcMethodHandle_47(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_52(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventRender3D.class, "calcObject_52", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

