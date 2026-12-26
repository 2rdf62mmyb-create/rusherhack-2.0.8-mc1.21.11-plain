/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.internal;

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
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public class EventRusherHack
extends Event {
    private static String[] listOfString;
    private static final Object[] listOfObject;
    private static final String[] listOfString_1;
    private static /* synthetic */ CallSite siteCS_427;

    public static void setStringArray_2(String[] stringArray) {
        listOfString = stringArray;
    }

    public static String[] getStringArray_2() {
        return listOfString;
    }

    static {
        long l = VectorUtil.calcUtil3_2(-1254066308838292933L, -5689645928958515075L, MethodHandles.lookup().lookupClass()).calcLong_10(93249209191772L) ^ 0xC2A16E32338L;
        listOfObject = new Object[7];
        listOfString_1 = new String[7];
        EventRusherHack.doVoid_31();
        if (EventRusherHack.getStringArray_2() != null) {
            EventRusherHack.plainSite_427(new String[4], 2009928105425254891L, l);
        }
    }

    private static int calcInt_31(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_1[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 50;
            case 1 -> 23;
            case 2 -> 10;
            case 3 -> 26;
            case 4 -> 62;
            case 5 -> 57;
            case 6 -> 9;
            case 7 -> 38;
            case 8 -> 41;
            case 9 -> 31;
            case 10 -> 37;
            case 11 -> 39;
            case 12 -> 24;
            case 13 -> 4;
            case 14 -> 13;
            case 15 -> 2;
            case 16 -> 18;
            case 17 -> 63;
            case 18 -> 3;
            case 19 -> 47;
            case 20 -> 51;
            case 21 -> 49;
            case 22 -> 15;
            case 23 -> 48;
            case 24 -> 43;
            case 25 -> 34;
            case 26 -> 11;
            case 27 -> 6;
            case 28 -> 21;
            case 29 -> 30;
            case 30 -> 40;
            case 31 -> 35;
            case 32 -> 5;
            case 33 -> 44;
            case 34 -> 17;
            case 35 -> 14;
            case 36 -> 7;
            case 37 -> 58;
            case 38 -> 28;
            case 39 -> 45;
            case 40 -> 60;
            case 41 -> 36;
            case 42 -> 33;
            case 43 -> 22;
            case 44 -> 55;
            case 45 -> 29;
            case 46 -> 61;
            case 47 -> 59;
            case 48 -> 8;
            case 49 -> 42;
            case 50 -> 52;
            case 51 -> 46;
            case 52 -> 53;
            case 53 -> 25;
            case 54 -> 56;
            case 55 -> 16;
            case 56 -> 12;
            case 57 -> 27;
            case 58 -> 1;
            case 59 -> 32;
            case 60 -> 0;
            case 61 -> 19;
            case 62 -> 20;
            default -> 54;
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
        EventRusherHack.listOfString_1[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_31() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0004f!}\rP\u0018|#!\u0017D\b\u007fh0\u0013L\u000ez2}\u001eU\u0002:#%\u001aK\u001fgh:\u0011Q\u000ef(2\u0013\u000b.b#=\u000bw\u001eg.6\rm\nw-";
        objectArray[1] = "M(i%nS8\bb*\u007f\u001cE\u0010q-vU-";
        objectArray[2] = "\t&`I5V|\u0006kF$\u0019\u0001\u001exA-Pi";
        objectArray[3] = Void.TYPE;
        EventRusherHack.listOfString_1[3] = "java/lang/Void";
        objectArray[4] = "z|\u007f\bG\u0005qsnG&\u000bzxj\u001d";
        objectArray[5] = "\u0011#\tF=aB!\u0005)\u046e\u0001\u0014.\u001dEp:_%\u0015\u0016\u0002";
        Object[] objectArray2 = objectArray;
        objectArray[6] = "9I\u0003\u0017/\njK\u000fx\u025aj<D\u0017\u0014bQwO\u001fG\u0010P5ET\u001fqW\u007f\u0016\u001ax";
    }

    private static Class calcClass_31(long l, long l2) {
        Class<?> clazz = null;
        int n = EventRusherHack.calcInt_31(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventRusherHack.listOfObject[n] = clazz = RenameBridge.forName(listOfString_1[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_93(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_94(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_95(long l, long l2) {
        int n = EventRusherHack.calcInt_31(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_1[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRusherHack.calcClass_31(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRusherHack.calcClass_31(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRusherHack.calcField_93(clazz3, string2, clazz2)) != null) {
                    EventRusherHack.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRusherHack.calcField_94(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRusherHack.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRusherHack.calcClass_31(283764050021787L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_93(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_94(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_95(long l, long l2) {
        int n = EventRusherHack.calcInt_31(l, l2);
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
                String string2 = listOfString_1[n];
                int n3 = string2.indexOf(8);
                clazz3 = EventRusherHack.calcClass_31(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRusherHack.calcClass_31(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRusherHack.calcMethod_93(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRusherHack.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRusherHack.calcClass_31(283764050021787L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRusherHack.calcMethod_94(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRusherHack.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRusherHack.calcClass_31(283764050021787L, 0L);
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

    private static MethodHandle calcMethodHandle_31(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ff' || c == '\u00e4' || c == 'H' || c == '\u00fb') {
                field = EventRusherHack.calcField_95(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventRusherHack.calcMethod_95(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_36(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventRusherHack.calcMethodHandle_31(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_36(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ void plainSite_427(Object object, long l, long l2) {
        CallSite callSite = siteCS_427;
        if (callSite == null) {
            callSite = siteCS_427 = EventRusherHack.calcCallSite_36(MethodHandles.lookup(), "d", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, l, l2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventRusherHack.class, "calcObject_36", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

