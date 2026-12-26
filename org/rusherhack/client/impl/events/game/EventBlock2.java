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

public final class EventBlock2
extends Event {
    private final Block Block;
    private float floatValue;
    private static final long longValue = VectorUtil.calcUtil3_2(4712814413787465948L, -3606282645377229227L, MethodHandles.lookup().lookupClass()).calcLong_10(157894010740425L);
    private static final Object[] listOfObject = new Object[6];
    private static final String[] listOfString = new String[6];

    public void setFloat_14(float f) {
        long l = longValue ^ 0x275C23567C2EL;
        float f2 = f;
        EventBlock2 eventBlock2 = this;
        eventBlock2.floatValue = f2;
    }

    public Block getclass_2248() {
        long l = longValue ^ 0x68654252F050L;
        return this.Block;
    }

    public EventBlock2(Block class_22482, float f) {
        EventBlock2 eventBlock2;
        long l = longValue ^ 0x668C5F51920FL;
        float f2 = f;
        EventBlock2 eventBlock22 = eventBlock2 = this;
        eventBlock22.Block = class_22482;
        eventBlock22.floatValue = f2;
    }

    public float getFloat_12() {
        long l = longValue ^ 0x562B8E64A40EL;
        return this.floatValue;
    }

    static {
        EventBlock2.doVoid_256();
    }

    private static int calcInt_277(long l, long l2) {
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
            case 0 -> 46;
            case 1 -> 43;
            case 2 -> 53;
            case 3 -> 61;
            case 4 -> 28;
            case 5 -> 57;
            case 6 -> 8;
            case 7 -> 63;
            case 8 -> 58;
            case 9 -> 14;
            case 10 -> 21;
            case 11 -> 25;
            case 12 -> 0;
            case 13 -> 40;
            case 14 -> 51;
            case 15 -> 26;
            case 16 -> 50;
            case 17 -> 55;
            case 18 -> 39;
            case 19 -> 16;
            case 20 -> 10;
            case 21 -> 7;
            case 22 -> 1;
            case 23 -> 42;
            case 24 -> 35;
            case 25 -> 32;
            case 26 -> 49;
            case 27 -> 17;
            case 28 -> 52;
            case 29 -> 31;
            case 30 -> 22;
            case 31 -> 45;
            case 32 -> 47;
            case 33 -> 2;
            case 34 -> 44;
            case 35 -> 19;
            case 36 -> 48;
            case 37 -> 30;
            case 38 -> 12;
            case 39 -> 34;
            case 40 -> 36;
            case 41 -> 11;
            case 42 -> 29;
            case 43 -> 38;
            case 44 -> 4;
            case 45 -> 9;
            case 46 -> 33;
            case 47 -> 59;
            case 48 -> 54;
            case 49 -> 5;
            case 50 -> 3;
            case 51 -> 27;
            case 52 -> 20;
            case 53 -> 56;
            case 54 -> 24;
            case 55 -> 6;
            case 56 -> 13;
            case 57 -> 62;
            case 58 -> 18;
            case 59 -> 15;
            case 60 -> 41;
            case 61 -> 60;
            case 62 -> 37;
            default -> 23;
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
        EventBlock2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_256() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "s5Vv':o/T*=.\u007f,\u001f;9&y)Ev<\"l+\u001f=#*r3Bv2.q\"\u001f\u0263";
        objectArray[1] = "\u0005'*r\u00129\u0005'=.\u001e6\u001fl=0\u001e#\u0018\u001dlnKh";
        objectArray[2] = Float.TYPE;
        EventBlock2.listOfString[2] = "java/lang/Float";
        objectArray[3] = "9wg\u00037!2xvLV/9sr\u0016";
        objectArray[4] = "4z\u0003\u007f\n~`3\t\u000e\u0211N3mRc\u000f0g`\u0003`";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "C@\u0015r\u001a:\u0017\t\u001f\u0003\u013a\n\u0005ZB:Fs\u0016VG";
    }

    private static Class calcClass_246(long l, long l2) {
        Class<?> clazz = null;
        int n = EventBlock2.calcInt_277(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventBlock2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_738(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_739(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_740(long l, long l2) {
        int n = EventBlock2.calcInt_277(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventBlock2.calcClass_246(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventBlock2.calcClass_246(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventBlock2.calcField_738(clazz3, string2, clazz2)) != null) {
                    EventBlock2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventBlock2.calcField_739(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventBlock2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventBlock2.calcClass_246(222864017542736L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_738(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_739(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_740(long l, long l2) {
        int n = EventBlock2.calcInt_277(l, l2);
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
                clazz3 = EventBlock2.calcClass_246(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventBlock2.calcClass_246(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventBlock2.calcMethod_738(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventBlock2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventBlock2.calcClass_246(222864017542736L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventBlock2.calcMethod_739(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventBlock2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventBlock2.calcClass_246(222864017542736L, 0L);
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

    private static MethodHandle calcMethodHandle_246(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'O' || c == 'L' || c == '\u00df' || c == 'K') {
                field = EventBlock2.calcField_740(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'L' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00df' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventBlock2.calcMethod_740(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_301(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventBlock2.calcMethodHandle_246(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_317(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventBlock2.class, "calcObject_301", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

