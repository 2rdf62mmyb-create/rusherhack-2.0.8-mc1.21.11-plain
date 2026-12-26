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
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public final class EventRenderEntity$State
extends Event {
    public final EntityRenderState renderState;
    public final float partialTicks;
    public final Entity entity;
    private static final long longValue = VectorUtil.calcUtil3_2(2793420293552418993L, 4955077089602239870L, MethodHandles.lookup().lookupClass()).calcLong_10(28367476574012L);
    private static final Object[] listOfObject = new Object[8];
    private static final String[] listOfString = new String[8];

    public EntityRenderState getRenderState() {
        long l = longValue ^ 0x38DF059D8C74L;
        return this.renderState;
    }

    public float getPartialTicks() {
        long l = longValue ^ 0x4A6D00F78611L;
        return this.partialTicks;
    }

    public EventRenderEntity$State(Entity class_12972, EntityRenderState class_100172, float f) {
        EventRenderEntity$State eventRenderEntity$State;
        float f2 = f;
        EventRenderEntity$State eventRenderEntity$State2 = eventRenderEntity$State = this;
        eventRenderEntity$State.entity = class_12972;
        eventRenderEntity$State2.renderState = class_100172;
        eventRenderEntity$State2.partialTicks = f2;
    }

    public Entity getEntity() {
        long l = longValue ^ 0x549B0FB3343DL;
        EventRenderEntity$State eventRenderEntity$State = this;
        return eventRenderEntity$State.entity;
    }

    static {
        EventRenderEntity$State.doVoid_54();
    }

    private static int calcInt_54(long l, long l2) {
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
            case 0 -> 21;
            case 1 -> 38;
            case 2 -> 29;
            case 3 -> 51;
            case 4 -> 62;
            case 5 -> 22;
            case 6 -> 54;
            case 7 -> 5;
            case 8 -> 47;
            case 9 -> 14;
            case 10 -> 4;
            case 11 -> 17;
            case 12 -> 7;
            case 13 -> 30;
            case 14 -> 59;
            case 15 -> 3;
            case 16 -> 63;
            case 17 -> 60;
            case 18 -> 2;
            case 19 -> 50;
            case 20 -> 61;
            case 21 -> 34;
            case 22 -> 24;
            case 23 -> 33;
            case 24 -> 18;
            case 25 -> 57;
            case 26 -> 41;
            case 27 -> 1;
            case 28 -> 43;
            case 29 -> 44;
            case 30 -> 10;
            case 31 -> 6;
            case 32 -> 13;
            case 33 -> 8;
            case 34 -> 35;
            case 35 -> 9;
            case 36 -> 26;
            case 37 -> 56;
            case 38 -> 39;
            case 39 -> 19;
            case 40 -> 49;
            case 41 -> 53;
            case 42 -> 32;
            case 43 -> 25;
            case 44 -> 16;
            case 45 -> 48;
            case 46 -> 58;
            case 47 -> 12;
            case 48 -> 46;
            case 49 -> 55;
            case 50 -> 15;
            case 51 -> 36;
            case 52 -> 42;
            case 53 -> 28;
            case 54 -> 45;
            case 55 -> 52;
            case 56 -> 0;
            case 57 -> 31;
            case 58 -> 40;
            case 59 -> 23;
            case 60 -> 27;
            case 61 -> 20;
            case 62 -> 11;
            default -> 37;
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
        EventRenderEntity$State.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_54() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "xDo\u001a\u0005yd^mF\u001fmt]&W\u001berX|\u001a\u0016|~\u0018mB\u0012bcE&F\u0012bsSz\u001a2zrX|f\u0012bsSzq\u0019x~Bq\u0010$xvBm";
        objectArray[1] = ":t]-`\\:tJqlS ?JolF'N\u00183=\u0004c";
        objectArray[2] = "9\u000e\f8Ym9\u000e\u001bdUb#E\u001bzUw$4I$\r3";
        objectArray[3] = Float.TYPE;
        EventRenderEntity$State.listOfString[3] = "java/lang/Float";
        objectArray[4] = "PX+h\u0002\u001e[W:'c\u0010P\\>}";
        objectArray[5] = "%Nr{j{9_?\u001ek& R#dJ7/B#\u001e(u|\u0001+%j 9C";
        objectArray[6] = "gl*~\u0007\u000e{}g\u001b\u0004W~`wr\u0018bewu`|\u0004;vqxA\u0001v%x";
        Object[] objectArray2 = objectArray;
        objectArray[7] = "\nYzR\u0002C\u0016H77\u0014\u0015\u0015H:FyJ\bI?\u0006\u0013M\u0015T8";
    }

    private static Class calcClass_54(long l, long l2) {
        Class<?> clazz = null;
        int n = EventRenderEntity$State.calcInt_54(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventRenderEntity$State.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_162(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_163(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_164(long l, long l2) {
        int n = EventRenderEntity$State.calcInt_54(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRenderEntity$State.calcClass_54(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRenderEntity$State.calcClass_54(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRenderEntity$State.calcField_162(clazz3, string2, clazz2)) != null) {
                    EventRenderEntity$State.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRenderEntity$State.calcField_163(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRenderEntity$State.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRenderEntity$State.calcClass_54(347098907227053L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_162(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_163(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_164(long l, long l2) {
        int n = EventRenderEntity$State.calcInt_54(l, l2);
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
                clazz3 = EventRenderEntity$State.calcClass_54(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRenderEntity$State.calcClass_54(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRenderEntity$State.calcMethod_162(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRenderEntity$State.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRenderEntity$State.calcClass_54(347098907227053L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRenderEntity$State.calcMethod_163(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRenderEntity$State.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRenderEntity$State.calcClass_54(347098907227053L, 0L);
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

    private static MethodHandle calcMethodHandle_54(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'x' || c == '\u00fb' || c == '\u00ee' || c == 'f') {
                field = EventRenderEntity$State.calcField_164(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'x' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fb' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ee' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventRenderEntity$State.calcMethod_164(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_59(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventRenderEntity$State.calcMethodHandle_54(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_59(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventRenderEntity$State.class, "calcObject_59", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

