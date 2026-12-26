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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public final class EventLoadWorld
extends Event {
    private static final long longValue = VectorUtil.calcUtil3_2(2181839599217438544L, -4544153211509930494L, MethodHandles.lookup().lookupClass()).calcLong_10(1836407056173L);
    private static final Object[] listOfObject = new Object[3];
    private static final String[] listOfString = new String[3];

    @Override
    public Stage getPreferredStage() {
        long l = longValue ^ 0x48653DD3D785L;
        return Stage.POST;
    }

    static {
        EventLoadWorld.doVoid_62();
    }

    private static int calcInt_62(long l, long l2) {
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
            case 1 -> 47;
            case 2 -> 17;
            case 3 -> 12;
            case 4 -> 40;
            case 5 -> 58;
            case 6 -> 4;
            case 7 -> 15;
            case 8 -> 20;
            case 9 -> 52;
            case 10 -> 35;
            case 11 -> 14;
            case 12 -> 45;
            case 13 -> 56;
            case 14 -> 61;
            case 15 -> 2;
            case 16 -> 28;
            case 17 -> 50;
            case 18 -> 55;
            case 19 -> 26;
            case 20 -> 16;
            case 21 -> 1;
            case 22 -> 62;
            case 23 -> 53;
            case 24 -> 42;
            case 25 -> 9;
            case 26 -> 30;
            case 27 -> 31;
            case 28 -> 0;
            case 29 -> 6;
            case 30 -> 23;
            case 31 -> 29;
            case 32 -> 57;
            case 33 -> 8;
            case 34 -> 54;
            case 35 -> 24;
            case 36 -> 22;
            case 37 -> 11;
            case 38 -> 13;
            case 39 -> 44;
            case 40 -> 41;
            case 41 -> 7;
            case 42 -> 43;
            case 43 -> 59;
            case 44 -> 3;
            case 45 -> 25;
            case 46 -> 60;
            case 47 -> 39;
            case 48 -> 21;
            case 49 -> 63;
            case 50 -> 49;
            case 51 -> 51;
            case 52 -> 32;
            case 53 -> 18;
            case 54 -> 33;
            case 55 -> 5;
            case 56 -> 19;
            case 57 -> 38;
            case 58 -> 37;
            case 59 -> 10;
            case 60 -> 46;
            case 61 -> 36;
            case 62 -> 27;
            default -> 34;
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
        EventLoadWorld.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_62() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ",j;VVq0p9\nLe sr\u001bKv&69\u000eAj76/\fEc&6\u000f\fEc&";
        objectArray[1] = "9/\nd6o2 \u001b+Wa9+\u001fq";
        Object[] objectArray2 = objectArray;
        objectArray[2] = "MF_N\u001cw\u0011[\u001b*.\rrggN\u000brMQZ\u0012\u00166";
    }

    private static Class calcClass_62(long l, long l2) {
        Class<?> clazz = null;
        int n = EventLoadWorld.calcInt_62(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventLoadWorld.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_186(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_187(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_188(long l, long l2) {
        int n = EventLoadWorld.calcInt_62(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventLoadWorld.calcClass_62(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventLoadWorld.calcClass_62(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventLoadWorld.calcField_186(clazz3, string2, clazz2)) != null) {
                    EventLoadWorld.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventLoadWorld.calcField_187(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventLoadWorld.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventLoadWorld.calcClass_62(118260905859873L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_186(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_187(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_188(long l, long l2) {
        int n = EventLoadWorld.calcInt_62(l, l2);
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
                clazz3 = EventLoadWorld.calcClass_62(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventLoadWorld.calcClass_62(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventLoadWorld.calcMethod_186(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventLoadWorld.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventLoadWorld.calcClass_62(118260905859873L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventLoadWorld.calcMethod_187(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventLoadWorld.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventLoadWorld.calcClass_62(118260905859873L, 0L);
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

    private static MethodHandle calcMethodHandle_62(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c3' || c == '\u00ed' || c == 'a' || c == '\u00de') {
                field = EventLoadWorld.calcField_188(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ed' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'a' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventLoadWorld.calcMethod_188(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_67(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventLoadWorld.calcMethodHandle_62(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_67(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventLoadWorld.class, "calcObject_67", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

