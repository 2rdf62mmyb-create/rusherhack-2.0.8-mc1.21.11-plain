/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client;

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

public final class EventUpdate
extends Event {
    private static int[] listOfInt;
    private static final Object[] listOfObject;
    private static final String[] listOfString;
    private static /* synthetic */ CallSite siteCS_426;

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public static void setIntArray(int[] nArray) {
        listOfInt = nArray;
    }

    public static int[] getIntArray() {
        return listOfInt;
    }

    static {
        long l = VectorUtil.calcUtil3_2(1775310826045805615L, 2756105831048248085L, MethodHandles.lookup().lookupClass()).calcLong_10(98335860421202L) ^ 0x732F3A3F91B4L;
        listOfObject = new Object[7];
        listOfString = new String[7];
        EventUpdate.doVoid_14();
        if (EventUpdate.getIntArray() != null) {
            EventUpdate.plainSite_426(new int[4], -3331874530864065738L, l);
        }
    }

    private static int calcInt_14(long l, long l2) {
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
            case 0 -> 44;
            case 1 -> 3;
            case 2 -> 45;
            case 3 -> 8;
            case 4 -> 32;
            case 5 -> 34;
            case 6 -> 29;
            case 7 -> 42;
            case 8 -> 27;
            case 9 -> 12;
            case 10 -> 57;
            case 11 -> 6;
            case 12 -> 36;
            case 13 -> 19;
            case 14 -> 20;
            case 15 -> 50;
            case 16 -> 28;
            case 17 -> 49;
            case 18 -> 1;
            case 19 -> 16;
            case 20 -> 10;
            case 21 -> 13;
            case 22 -> 47;
            case 23 -> 46;
            case 24 -> 51;
            case 25 -> 40;
            case 26 -> 21;
            case 27 -> 48;
            case 28 -> 58;
            case 29 -> 0;
            case 30 -> 39;
            case 31 -> 54;
            case 32 -> 5;
            case 33 -> 38;
            case 34 -> 61;
            case 35 -> 15;
            case 36 -> 56;
            case 37 -> 4;
            case 38 -> 26;
            case 39 -> 7;
            case 40 -> 35;
            case 41 -> 22;
            case 42 -> 14;
            case 43 -> 41;
            case 44 -> 2;
            case 45 -> 59;
            case 46 -> 55;
            case 47 -> 18;
            case 48 -> 31;
            case 49 -> 9;
            case 50 -> 53;
            case 51 -> 37;
            case 52 -> 24;
            case 53 -> 17;
            case 54 -> 63;
            case 55 -> 43;
            case 56 -> 11;
            case 57 -> 33;
            case 58 -> 60;
            case 59 -> 25;
            case 60 -> 52;
            case 61 -> 23;
            case 62 -> 30;
            default -> 62;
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
        EventUpdate.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_14() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "=b0|\u0017e!x2 \rq1{y1\ty7~#|\u0004`;>2$\u0000~&cy1\ty7~#| f7~#\u0007\u0015t3d2";
        objectArray[1] = " E";
        objectArray[2] = "=v";
        objectArray[3] = Void.TYPE;
        EventUpdate.listOfString[3] = "java/lang/Void";
        objectArray[4] = "EA\u0014Q=8NN\u0005\u001e\\6EE\u0001D";
        objectArray[5] = "@\u000b]E\u0016\u001a]\u0007D9\u027a#\u001f\u0018^PS_X\u0019GZ/";
        Object[] objectArray2 = objectArray;
        objectArray[6] = "\r\u0017PxO_\u0010\u001bI\u0004\u050ffR\u0004Sm\n\u001a\u0015\u0005Jgv\\U\u0017V=\u0007\u0005\u001a\u001a^\u0004";
    }

    private static Class calcClass_14(long l, long l2) {
        Class<?> clazz = null;
        int n = EventUpdate.calcInt_14(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventUpdate.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_42(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_43(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_44(long l, long l2) {
        int n = EventUpdate.calcInt_14(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventUpdate.calcClass_14(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventUpdate.calcClass_14(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventUpdate.calcField_42(clazz3, string2, clazz2)) != null) {
                    EventUpdate.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventUpdate.calcField_43(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventUpdate.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventUpdate.calcClass_14(310491238062193L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_42(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_43(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_44(long l, long l2) {
        int n = EventUpdate.calcInt_14(l, l2);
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
                clazz3 = EventUpdate.calcClass_14(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventUpdate.calcClass_14(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventUpdate.calcMethod_42(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventUpdate.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventUpdate.calcClass_14(310491238062193L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventUpdate.calcMethod_43(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventUpdate.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventUpdate.calcClass_14(310491238062193L, 0L);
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

    private static MethodHandle calcMethodHandle_14(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 't' || c == 'p' || c == '\u00ce' || c == '\u00f8') {
                field = EventUpdate.calcField_44(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'p' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ce' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventUpdate.calcMethod_44(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'T' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_19(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventUpdate.calcMethodHandle_14(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_19(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ void plainSite_426(Object object, long l, long l2) {
        CallSite callSite = siteCS_426;
        if (callSite == null) {
            callSite = siteCS_426 = EventUpdate.calcCallSite_19(MethodHandles.lookup(), "\u00c1", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, l, l2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventUpdate.class, "calcObject_19", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

