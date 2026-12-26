/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.world.level.block.Block;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public final class EventBlock
extends Event {
    private float floatValue;
    private final Block Block;
    private static final long longValue = VectorUtil.calcUtil3_2(-4636482512785175945L, -1826917905008793662L, MethodHandles.lookup().lookupClass()).calcLong_10(219915380869267L);
    private static final Object[] listOfObject = new Object[6];
    private static final String[] listOfString = new String[6];

    public EventBlock(Block class_22482, float f) {
        EventBlock eventBlock;
        long l = longValue ^ 0x541EA0B82063L;
        float f2 = f;
        EventBlock eventBlock2 = eventBlock = this;
        eventBlock2.Block = class_22482;
        eventBlock2.floatValue = f2;
    }

    public void setFloat_13(float f) {
        long l = longValue ^ 0x3BE1D05B01BFL;
        float f2 = f;
        EventBlock eventBlock = this;
        eventBlock.floatValue = f2;
    }

    public Block getclass_2248() {
        long l = longValue ^ 0x7DF5D35D6697L;
        return this.Block;
    }

    public float getFloat_11() {
        long l = longValue ^ 0x7C983DB32004L;
        return this.floatValue;
    }

    static {
        EventBlock.doVoid_253();
    }

    private static int calcInt_274(long l, long l2) {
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
            case 1 -> 43;
            case 2 -> 8;
            case 3 -> 55;
            case 4 -> 41;
            case 5 -> 32;
            case 6 -> 22;
            case 7 -> 9;
            case 8 -> 17;
            case 9 -> 36;
            case 10 -> 0;
            case 11 -> 38;
            case 12 -> 45;
            case 13 -> 15;
            case 14 -> 28;
            case 15 -> 14;
            case 16 -> 60;
            case 17 -> 18;
            case 18 -> 10;
            case 19 -> 37;
            case 20 -> 31;
            case 21 -> 63;
            case 22 -> 3;
            case 23 -> 20;
            case 24 -> 25;
            case 25 -> 30;
            case 26 -> 35;
            case 27 -> 58;
            case 28 -> 23;
            case 29 -> 44;
            case 30 -> 29;
            case 31 -> 34;
            case 32 -> 59;
            case 33 -> 13;
            case 34 -> 27;
            case 35 -> 48;
            case 36 -> 53;
            case 37 -> 12;
            case 38 -> 7;
            case 39 -> 24;
            case 40 -> 46;
            case 41 -> 21;
            case 42 -> 11;
            case 43 -> 42;
            case 44 -> 54;
            case 45 -> 56;
            case 46 -> 52;
            case 47 -> 49;
            case 48 -> 39;
            case 49 -> 6;
            case 50 -> 5;
            case 51 -> 47;
            case 52 -> 50;
            case 53 -> 62;
            case 54 -> 4;
            case 55 -> 16;
            case 56 -> 2;
            case 57 -> 26;
            case 58 -> 1;
            case 59 -> 33;
            case 60 -> 19;
            case 61 -> 40;
            case 62 -> 57;
            default -> 61;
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
        EventBlock.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_253() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "A+ts\u0010+]1v/\n?M2=>\u000e7K7gs\u000b3^5=8\u0014;@-`s\u0005?C<=\u01f3";
        objectArray[1] = Float.TYPE;
        EventBlock.listOfString[1] = "java/lang/Float";
        objectArray[2] = "*G6\u0003)8*G!_%70\f!A%\"7}p\u001fpi";
        objectArray[3] = "\u000egS7~\u0004\u0005hBx\u001f\n\u000ecF\"";
        objectArray[4] = "S(\u0014^\n\u0006\u00184U\"\u050foPt\u0011L\n\u001dT>L\u0013";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "w]qd<8<A0\u0018\u0448Qt\\q`?(5V<{";
    }

    private static Class calcClass_243(long l, long l2) {
        Class<?> clazz = null;
        int n = EventBlock.calcInt_274(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventBlock.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_729(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_730(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_731(long l, long l2) {
        int n = EventBlock.calcInt_274(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventBlock.calcClass_243(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventBlock.calcClass_243(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventBlock.calcField_729(clazz3, string2, clazz2)) != null) {
                    EventBlock.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventBlock.calcField_730(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventBlock.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventBlock.calcClass_243(219149724232558L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_729(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_730(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_731(long l, long l2) {
        int n = EventBlock.calcInt_274(l, l2);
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
                clazz3 = EventBlock.calcClass_243(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventBlock.calcClass_243(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventBlock.calcMethod_729(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventBlock.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventBlock.calcClass_243(219149724232558L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventBlock.calcMethod_730(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventBlock.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventBlock.calcClass_243(219149724232558L, 0L);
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

    private static MethodHandle calcMethodHandle_243(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f6' || c == '\u00e9' || c == 'f' || c == '\u00e5') {
                field = EventBlock.calcField_731(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'f' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventBlock.calcMethod_731(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'g' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_298(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventBlock.calcMethodHandle_243(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_314(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventBlock.class, "calcObject_298", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

