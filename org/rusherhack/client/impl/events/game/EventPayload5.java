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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventPayload5
extends EventCancellable {
    private boolean boolValue;
    private static final long longValue = VectorUtil.calcUtil3_2(-8017238011729921185L, -6170615040721619767L, MethodHandles.lookup().lookupClass()).calcLong_10(42771092395437L);
    private static final Object[] listOfObject = new Object[4];
    private static final String[] listOfString = new String[4];

    public void setBool_13(boolean bl) {
        long l = longValue ^ 0x6E32342B4D1EL;
        boolean bl2 = bl;
        EventPayload5 eventPayload5 = this;
        eventPayload5.boolValue = bl2;
    }

    public EventPayload5(boolean bl) {
        long l = longValue ^ 0x3C4CC4BDC28FL;
        boolean bl2 = bl;
        EventPayload5 eventPayload5 = this;
        eventPayload5.boolValue = bl2;
    }

    public boolean getBool_1() {
        long l = longValue ^ 0x12AA2147AA2EL;
        return this.boolValue;
    }

    static {
        EventPayload5.doVoid_265();
    }

    private static int calcInt_286(long l, long l2) {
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
            case 0 -> 3;
            case 1 -> 14;
            case 2 -> 59;
            case 3 -> 47;
            case 4 -> 8;
            case 5 -> 16;
            case 6 -> 7;
            case 7 -> 37;
            case 8 -> 58;
            case 9 -> 45;
            case 10 -> 13;
            case 11 -> 42;
            case 12 -> 1;
            case 13 -> 43;
            case 14 -> 53;
            case 15 -> 57;
            case 16 -> 23;
            case 17 -> 60;
            case 18 -> 25;
            case 19 -> 49;
            case 20 -> 2;
            case 21 -> 28;
            case 22 -> 11;
            case 23 -> 10;
            case 24 -> 29;
            case 25 -> 36;
            case 26 -> 21;
            case 27 -> 30;
            case 28 -> 52;
            case 29 -> 27;
            case 30 -> 20;
            case 31 -> 46;
            case 32 -> 56;
            case 33 -> 50;
            case 34 -> 51;
            case 35 -> 9;
            case 36 -> 39;
            case 37 -> 44;
            case 38 -> 19;
            case 39 -> 4;
            case 40 -> 26;
            case 41 -> 40;
            case 42 -> 0;
            case 43 -> 61;
            case 44 -> 41;
            case 45 -> 12;
            case 46 -> 33;
            case 47 -> 55;
            case 48 -> 54;
            case 49 -> 5;
            case 50 -> 62;
            case 51 -> 35;
            case 52 -> 32;
            case 53 -> 34;
            case 54 -> 17;
            case 55 -> 18;
            case 56 -> 6;
            case 57 -> 63;
            case 58 -> 48;
            case 59 -> 22;
            case 60 -> 31;
            case 61 -> 15;
            case 62 -> 38;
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
        EventPayload5.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_265() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0019\n\u0017h79\u0005\u0010\u00154--\u0015\u0013^%)%\u0013\u0016\u0004h,!\u0006\u0014^#3)\u0018\f\u0003h\"-\u001b\u001d^\u0445";
        objectArray[1] = Boolean.TYPE;
        EventPayload5.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "\u0011X^N\"D\u001aWO\u0001CJ\u0011\\K[";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "`\u0019zOm\rbDrt\u0559\u007f9Be\u000e)\u0014q\u0014rI";
    }

    private static Class calcClass_255(long l, long l2) {
        Class<?> clazz = null;
        int n = EventPayload5.calcInt_286(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventPayload5.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_765(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_766(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_767(long l, long l2) {
        int n = EventPayload5.calcInt_286(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventPayload5.calcClass_255(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventPayload5.calcClass_255(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventPayload5.calcField_765(clazz3, string2, clazz2)) != null) {
                    EventPayload5.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventPayload5.calcField_766(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventPayload5.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventPayload5.calcClass_255(154086887262897L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_765(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_766(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_767(long l, long l2) {
        int n = EventPayload5.calcInt_286(l, l2);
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
                clazz3 = EventPayload5.calcClass_255(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventPayload5.calcClass_255(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventPayload5.calcMethod_765(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventPayload5.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventPayload5.calcClass_255(154086887262897L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventPayload5.calcMethod_766(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventPayload5.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventPayload5.calcClass_255(154086887262897L, 0L);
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

    private static MethodHandle calcMethodHandle_255(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d1' || c == '\u00c2' || c == '\u00ce' || c == 'f') {
                field = EventPayload5.calcField_767(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ce' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventPayload5.calcMethod_767(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'O' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_310(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventPayload5.calcMethodHandle_255(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_326(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventPayload5.class, "calcObject_310", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

