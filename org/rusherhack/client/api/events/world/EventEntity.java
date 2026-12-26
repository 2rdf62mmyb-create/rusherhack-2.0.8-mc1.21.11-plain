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
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public abstract class EventEntity
extends EventCancellable {
    private final Entity Entity;
    private static int[] listOfInt;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public EventEntity(Entity object) {
        EventEntity eventEntity = eventEntity2;
        EventEntity eventEntity2 = object;
        object = eventEntity;
        object.Entity = eventEntity2;
    }

    public Entity getEntity() {
        long l = longValue ^ 0x329B054B516BL;
        EventEntity eventEntity = this;
        return eventEntity.Entity;
    }

    public static void setIntArray_5(int[] nArray) {
        listOfInt = nArray;
    }

    public static int[] getIntArray_5() {
        return listOfInt;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(3877129121821232501L, -2835536383412206536L, MethodHandles.lookup().lookupClass()).calcLong_10(58509414751247L);
        long l = longValue ^ 0x684ADBA9A893L;
        listOfObject = new Object[9];
        listOfString = new String[9];
        EventEntity.doVoid_59();
        if (EventEntity.getIntArray_5() == null) {
            EventEntity.setIntArray_5(new int[4]);
        }
    }

    private static int calcInt_59(long l, long l2) {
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
            case 0 -> 55;
            case 1 -> 0;
            case 2 -> 23;
            case 3 -> 38;
            case 4 -> 58;
            case 5 -> 3;
            case 6 -> 63;
            case 7 -> 19;
            case 8 -> 21;
            case 9 -> 8;
            case 10 -> 9;
            case 11 -> 15;
            case 12 -> 13;
            case 13 -> 12;
            case 14 -> 14;
            case 15 -> 50;
            case 16 -> 40;
            case 17 -> 61;
            case 18 -> 36;
            case 19 -> 6;
            case 20 -> 4;
            case 21 -> 49;
            case 22 -> 41;
            case 23 -> 60;
            case 24 -> 2;
            case 25 -> 62;
            case 26 -> 44;
            case 27 -> 30;
            case 28 -> 48;
            case 29 -> 1;
            case 30 -> 22;
            case 31 -> 57;
            case 32 -> 33;
            case 33 -> 53;
            case 34 -> 39;
            case 35 -> 35;
            case 36 -> 26;
            case 37 -> 17;
            case 38 -> 47;
            case 39 -> 56;
            case 40 -> 45;
            case 41 -> 59;
            case 42 -> 32;
            case 43 -> 18;
            case 44 -> 7;
            case 45 -> 43;
            case 46 -> 31;
            case 47 -> 20;
            case 48 -> 34;
            case 49 -> 24;
            case 50 -> 54;
            case 51 -> 27;
            case 52 -> 52;
            case 53 -> 37;
            case 54 -> 11;
            case 55 -> 16;
            case 56 -> 28;
            case 57 -> 46;
            case 58 -> 42;
            case 59 -> 29;
            case 60 -> 25;
            case 61 -> 51;
            case 62 -> 10;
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
        EventEntity.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_59() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "3fhi@'/|j5Z3?\u007f!$^;9z{iS\"5:j1W<(g!0] 0p!\u0002D72`J)F;(m";
        objectArray[1] = "=s";
        objectArray[2] = Void.TYPE;
        EventEntity.listOfString[2] = "java/lang/Void";
        objectArray[3] = "^+";
        objectArray[4] = "9pa\u001b[c9pvGWl#;vYWy$J$\u0007\u000f=";
        objectArray[5] = "\u001f|j\u0002F\u000f\u0014s{M'\u0001\u001fx\u007f\u0017";
        objectArray[6] = "d\u0000T\u0016@\u0017#Q\u0019x\u01bfhb\u0007SE\r\u0001aZQA1Q5_Z\u0004\u0001\u0018c\f\u0013x";
        objectArray[7] = "\u0015C\u0003)_<R\u0012NG\u0430C\u0013D\u0004z\u0012*\u0010\u0019\u0006~.";
        Object[] objectArray2 = objectArray;
        objectArray[8] = "K\u001b=\u0018ec\fJpv\u00a6\u001cLG\"\u001a%v\u001eC%\f";
    }

    private static Class calcClass_59(long l, long l2) {
        Class<?> clazz = null;
        int n = EventEntity.calcInt_59(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventEntity.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_177(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_178(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_179(long l, long l2) {
        int n = EventEntity.calcInt_59(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventEntity.calcClass_59(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventEntity.calcClass_59(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventEntity.calcField_177(clazz3, string2, clazz2)) != null) {
                    EventEntity.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventEntity.calcField_178(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventEntity.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventEntity.calcClass_59(357984100684448L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_177(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_178(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_179(long l, long l2) {
        int n = EventEntity.calcInt_59(l, l2);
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
                clazz3 = EventEntity.calcClass_59(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventEntity.calcClass_59(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventEntity.calcMethod_177(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventEntity.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventEntity.calcClass_59(357984100684448L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventEntity.calcMethod_178(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventEntity.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventEntity.calcClass_59(357984100684448L, 0L);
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

    private static MethodHandle calcMethodHandle_59(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fc' || c == '\u00f5' || c == '\u00f3' || c == 'N') {
                field = EventEntity.calcField_179(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventEntity.calcMethod_179(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'e' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_64(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventEntity.calcMethodHandle_59(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_64(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventEntity.class, "calcObject_64", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

