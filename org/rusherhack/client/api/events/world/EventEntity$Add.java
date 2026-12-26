/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.world.entity.Entity;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.local.LocalAccess;

public final class EventEntity$Add
extends EventEntity {
    private static final long longValue = VectorUtil.calcUtil3_2(-4441540724320191141L, 4951965466733277834L, MethodHandles.lookup().lookupClass()).calcLong_10(39477202391242L);
    private static final Object[] listOfObject = new Object[3];
    private static final String[] listOfString = new String[3];

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public EventEntity$Add(Entity object) {
        EventEntity$Add eventEntity$Add = eventEntity$Add2;
        EventEntity$Add eventEntity$Add2 = object;
        object = eventEntity$Add;
        super((Entity)eventEntity$Add2);
    }

    @Override
    public Stage getPreferredStage() {
        long l = longValue ^ 0x764E7FD43D5BL;
        return Stage.POST;
    }

    static {
        EventEntity$Add.doVoid_60();
    }

    private static int calcInt_60(long l, long l2) {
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
            case 0 -> 48;
            case 1 -> 26;
            case 2 -> 57;
            case 3 -> 6;
            case 4 -> 61;
            case 5 -> 63;
            case 6 -> 58;
            case 7 -> 30;
            case 8 -> 36;
            case 9 -> 8;
            case 10 -> 37;
            case 11 -> 53;
            case 12 -> 0;
            case 13 -> 35;
            case 14 -> 52;
            case 15 -> 31;
            case 16 -> 1;
            case 17 -> 11;
            case 18 -> 19;
            case 19 -> 17;
            case 20 -> 41;
            case 21 -> 42;
            case 22 -> 12;
            case 23 -> 20;
            case 24 -> 23;
            case 25 -> 3;
            case 26 -> 39;
            case 27 -> 32;
            case 28 -> 60;
            case 29 -> 9;
            case 30 -> 7;
            case 31 -> 28;
            case 32 -> 5;
            case 33 -> 34;
            case 34 -> 13;
            case 35 -> 44;
            case 36 -> 33;
            case 37 -> 38;
            case 38 -> 49;
            case 39 -> 45;
            case 40 -> 16;
            case 41 -> 15;
            case 42 -> 50;
            case 43 -> 22;
            case 44 -> 56;
            case 45 -> 47;
            case 46 -> 54;
            case 47 -> 40;
            case 48 -> 27;
            case 49 -> 14;
            case 50 -> 43;
            case 51 -> 2;
            case 52 -> 18;
            case 53 -> 46;
            case 54 -> 24;
            case 55 -> 21;
            case 56 -> 55;
            case 57 -> 59;
            case 58 -> 10;
            case 59 -> 62;
            case 60 -> 25;
            case 61 -> 51;
            case 62 -> 29;
            default -> 4;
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
        EventEntity$Add.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_60() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "]pBE\u0003[Aj@\u0019\u0019OQi\u000b\b\u001e\\W,@\u001d\u0014@F,V\u001f\u0010IW,v\u001f\u0010IW";
        objectArray[1] = "?=3?%W42\"pDY?9&*";
        Object[] objectArray2 = objectArray;
        objectArray[2] = "]\u0004^\u0001\u0019[XW@?0\":62\u0003\u0006\t_\u001b\f\u0006U\u0017";
    }

    private static Class calcClass_60(long l, long l2) {
        Class<?> clazz = null;
        int n = EventEntity$Add.calcInt_60(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventEntity$Add.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_180(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_181(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_182(long l, long l2) {
        int n = EventEntity$Add.calcInt_60(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventEntity$Add.calcClass_60(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventEntity$Add.calcClass_60(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventEntity$Add.calcField_180(clazz3, string2, clazz2)) != null) {
                    EventEntity$Add.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventEntity$Add.calcField_181(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventEntity$Add.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventEntity$Add.calcClass_60(113000473708350L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_180(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_181(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_182(long l, long l2) {
        int n = EventEntity$Add.calcInt_60(l, l2);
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
                clazz3 = EventEntity$Add.calcClass_60(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventEntity$Add.calcClass_60(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventEntity$Add.calcMethod_180(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventEntity$Add.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventEntity$Add.calcClass_60(113000473708350L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventEntity$Add.calcMethod_181(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventEntity$Add.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventEntity$Add.calcClass_60(113000473708350L, 0L);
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

    private static MethodHandle calcMethodHandle_60(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00de' || c == 'u' || c == 'J' || c == '\u00e3') {
                field = EventEntity$Add.calcField_182(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00de' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'u' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'J' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventEntity$Add.calcMethod_182(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_65(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventEntity$Add.calcMethodHandle_60(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_65(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventEntity$Add.class, "calcObject_65", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

