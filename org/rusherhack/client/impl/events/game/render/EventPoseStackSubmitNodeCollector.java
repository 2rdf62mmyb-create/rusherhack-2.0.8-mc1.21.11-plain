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
import net.minecraft.client.renderer.SubmitNodeCollector;
import com.mojang.blaze3d.vertex.PoseStack;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventPoseStackSubmitNodeCollector
extends EventCancellable {
    private final float floatValue;
    private final PoseStack PoseStack;
    private SubmitNodeCollector SubmitNodeCollector;
    private static final long longValue = VectorUtil.calcUtil3_2(1474192838737310500L, 3041371441435811791L, MethodHandles.lookup().lookupClass()).calcLong_10(262641650923763L);
    private static final Object[] listOfObject = new Object[10];
    private static final String[] listOfString = new String[10];

    public void setclass_11659(SubmitNodeCollector object) {
        long l = longValue ^ 0xC1AC827F73EL;
        EventPoseStackSubmitNodeCollector eventPoseStackSubmitNodeCollector = eventPoseStackSubmitNodeCollector2;
        EventPoseStackSubmitNodeCollector eventPoseStackSubmitNodeCollector2 = object;
        object = eventPoseStackSubmitNodeCollector;
        object.SubmitNodeCollector = eventPoseStackSubmitNodeCollector2;
    }

    @Override
    public Stage getPreferredStage() {
        long l = longValue ^ 0x77DCBE4C3C05L;
        return Stage.PRE;
    }

    public SubmitNodeCollector getclass_11659() {
        long l = longValue ^ 0x2D4E21F0BE8AL;
        return this.SubmitNodeCollector;
    }

    public PoseStack getclass_4587() {
        long l = longValue ^ 0x7D6567BE9169L;
        return this.PoseStack;
    }

    public float getFloat_7() {
        long l = longValue ^ 0x3D1FB4BF13BBL;
        return this.floatValue;
    }

    public EventPoseStackSubmitNodeCollector(PoseStack class_45872, float f, SubmitNodeCollector object) {
        long l = longValue ^ 0x2C06B9F031A0L;
        EventPoseStackSubmitNodeCollector eventPoseStackSubmitNodeCollector = eventPoseStackSubmitNodeCollector2;
        EventPoseStackSubmitNodeCollector eventPoseStackSubmitNodeCollector2 = object;
        Object object2 = object = eventPoseStackSubmitNodeCollector;
        object.PoseStack = class_45872;
        object2.floatValue = f;
        object2.SubmitNodeCollector = eventPoseStackSubmitNodeCollector2;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    static {
        EventPoseStackSubmitNodeCollector.doVoid_230();
    }

    private static int calcInt_249(long l, long l2) {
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
            case 1 -> 40;
            case 2 -> 26;
            case 3 -> 19;
            case 4 -> 5;
            case 5 -> 58;
            case 6 -> 15;
            case 7 -> 8;
            case 8 -> 16;
            case 9 -> 7;
            case 10 -> 42;
            case 11 -> 10;
            case 12 -> 2;
            case 13 -> 56;
            case 14 -> 48;
            case 15 -> 3;
            case 16 -> 30;
            case 17 -> 31;
            case 18 -> 1;
            case 19 -> 28;
            case 20 -> 50;
            case 21 -> 47;
            case 22 -> 38;
            case 23 -> 17;
            case 24 -> 9;
            case 25 -> 52;
            case 26 -> 34;
            case 27 -> 46;
            case 28 -> 49;
            case 29 -> 27;
            case 30 -> 21;
            case 31 -> 22;
            case 32 -> 20;
            case 33 -> 57;
            case 34 -> 6;
            case 35 -> 13;
            case 36 -> 25;
            case 37 -> 33;
            case 38 -> 54;
            case 39 -> 43;
            case 40 -> 4;
            case 41 -> 61;
            case 42 -> 55;
            case 43 -> 0;
            case 44 -> 35;
            case 45 -> 60;
            case 46 -> 62;
            case 47 -> 18;
            case 48 -> 51;
            case 49 -> 14;
            case 50 -> 29;
            case 51 -> 11;
            case 52 -> 32;
            case 53 -> 59;
            case 54 -> 44;
            case 55 -> 12;
            case 56 -> 63;
            case 57 -> 39;
            case 58 -> 41;
            case 59 -> 23;
            case 60 -> 45;
            case 61 -> 53;
            case 62 -> 36;
            default -> 24;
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
        EventPoseStackSubmitNodeCollector.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_230() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "j()\u0010'Tv2+L=@f1`]9H`4:\u0010<Lu6`[#Dk.=\u00102@h?`L0Oa?<\u0010\u0098";
        objectArray[1] = "\u000b>\\aE\u0001\u000b>K=I\u000e\u0011uK#I\u001b\u0016\u0004\u0019~\u001e]\\";
        objectArray[2] = "\u0001\u0004\")@-\u001d\u001e uZ9\r\u001dkd]*\u000bX qW6\u001aX6sS?\u000bX\u0016sS?\u000b";
        objectArray[3] = Float.TYPE;
        EventPoseStackSubmitNodeCollector.listOfString[3] = "java/lang/Float";
        objectArray[4] = "CEK\u0007h\u0007CE\\[d\bY\u000e\\Ed\u001d^\u007f\u000b\u001c=Y";
        objectArray[5] = "DN{>%\u0007OAjqD\tDJn+";
        objectArray[6] = "\tGo1{\u0000\u0001\u0007w\r\u042aiQ\u0002{j\u007fWX[{d";
        objectArray[7] = "dYl5tn&]\"n\n\f\u0007z\u001cfd$7I&$`jl";
        objectArray[8] = ")NB\"|P!\u000eZ\u001e\u04d99r\u000b\rbeB:\u0004L\u007f";
        Object[] objectArray2 = objectArray;
        objectArray[9] = "h\u0019A\u0014gu`YY(\u0412\u001c3\u0013ZFp&p\u0010FR";
    }

    private static Class calcClass_220(long l, long l2) {
        Class<?> clazz = null;
        int n = EventPoseStackSubmitNodeCollector.calcInt_249(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventPoseStackSubmitNodeCollector.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_660(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_661(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_662(long l, long l2) {
        int n = EventPoseStackSubmitNodeCollector.calcInt_249(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventPoseStackSubmitNodeCollector.calcClass_220(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventPoseStackSubmitNodeCollector.calcClass_220(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventPoseStackSubmitNodeCollector.calcField_660(clazz3, string2, clazz2)) != null) {
                    EventPoseStackSubmitNodeCollector.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventPoseStackSubmitNodeCollector.calcField_661(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventPoseStackSubmitNodeCollector.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventPoseStackSubmitNodeCollector.calcClass_220(411546536547078L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_660(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_661(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_662(long l, long l2) {
        int n = EventPoseStackSubmitNodeCollector.calcInt_249(l, l2);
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
                clazz3 = EventPoseStackSubmitNodeCollector.calcClass_220(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventPoseStackSubmitNodeCollector.calcClass_220(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventPoseStackSubmitNodeCollector.calcMethod_660(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventPoseStackSubmitNodeCollector.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventPoseStackSubmitNodeCollector.calcClass_220(411546536547078L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventPoseStackSubmitNodeCollector.calcMethod_661(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventPoseStackSubmitNodeCollector.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventPoseStackSubmitNodeCollector.calcClass_220(411546536547078L, 0L);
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

    private static MethodHandle calcMethodHandle_220(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'x' || c == 'w' || c == '\u00dd' || c == 'g') {
                field = EventPoseStackSubmitNodeCollector.calcField_662(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'x' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'w' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00dd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventPoseStackSubmitNodeCollector.calcMethod_662(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'X' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_275(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventPoseStackSubmitNodeCollector.calcMethodHandle_220(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_290(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventPoseStackSubmitNodeCollector.class, "calcObject_275", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

