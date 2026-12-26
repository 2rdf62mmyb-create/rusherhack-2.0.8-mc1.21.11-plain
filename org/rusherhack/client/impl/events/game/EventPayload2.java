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

public final class EventPayload2
extends EventCancellable {
    private static String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;
    private static /* synthetic */ CallSite siteCS_1770;

    public static void setString(String string) {
        EventPayload2.string = string;
    }

    public static String getString() {
        return string;
    }

    static {
        long l = VectorUtil.calcUtil3_2(-3383777264137728785L, -6021811183726000465L, MethodHandles.lookup().lookupClass()).calcLong_10(205114009719247L) ^ 0x6E787149FEC8L;
        listOfObject = new Object[6];
        listOfString = new String[6];
        EventPayload2.doVoid_254();
        if (EventPayload2.getString() != null) {
            EventPayload2.plainSite_1770("VFB3fb", -79581089067411848L, l);
        }
    }

    private static int calcInt_275(long l, long l2) {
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
            case 0 -> 57;
            case 1 -> 26;
            case 2 -> 9;
            case 3 -> 38;
            case 4 -> 12;
            case 5 -> 6;
            case 6 -> 62;
            case 7 -> 53;
            case 8 -> 44;
            case 9 -> 29;
            case 10 -> 10;
            case 11 -> 55;
            case 12 -> 52;
            case 13 -> 61;
            case 14 -> 34;
            case 15 -> 27;
            case 16 -> 11;
            case 17 -> 3;
            case 18 -> 24;
            case 19 -> 43;
            case 20 -> 56;
            case 21 -> 28;
            case 22 -> 40;
            case 23 -> 50;
            case 24 -> 4;
            case 25 -> 63;
            case 26 -> 54;
            case 27 -> 0;
            case 28 -> 20;
            case 29 -> 17;
            case 30 -> 51;
            case 31 -> 49;
            case 32 -> 14;
            case 33 -> 22;
            case 34 -> 13;
            case 35 -> 19;
            case 36 -> 30;
            case 37 -> 60;
            case 38 -> 25;
            case 39 -> 35;
            case 40 -> 48;
            case 41 -> 23;
            case 42 -> 5;
            case 43 -> 16;
            case 44 -> 8;
            case 45 -> 59;
            case 46 -> 41;
            case 47 -> 31;
            case 48 -> 36;
            case 49 -> 21;
            case 50 -> 39;
            case 51 -> 45;
            case 52 -> 32;
            case 53 -> 7;
            case 54 -> 1;
            case 55 -> 46;
            case 56 -> 37;
            case 57 -> 47;
            case 58 -> 33;
            case 59 -> 58;
            case 60 -> 15;
            case 61 -> 2;
            case 62 -> 18;
            default -> 42;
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
        EventPayload2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_254() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0004_ssZq\u0018Eq/@e\bF:>Dm\u000eC`sAi\u001bA:8^a\u0005YgsOe\u0006H:\u01a1";
        objectArray[1] = "yK~gh\u0003rDo(\u0015\u001baCfa";
        objectArray[2] = Void.TYPE;
        EventPayload2.listOfString[2] = "java/lang/Void";
        objectArray[3] = "\u000e,)Akh\u0005#8\u000e\nf\u000e(<T";
        objectArray[4] = "\u001b\u0006!DQD\u001e\u00014z\u0485-\u001d_5\u0001\u0012]]\f-\bn";
        Object[] objectArray2 = objectArray;
        objectArray[5] = ":jzq%<?moO\u01ccU<3n4f%|`v=\u001alch?s%395fO";
    }

    private static Class calcClass_244(long l, long l2) {
        Class<?> clazz = null;
        int n = EventPayload2.calcInt_275(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventPayload2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_732(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_733(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_734(long l, long l2) {
        int n = EventPayload2.calcInt_275(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventPayload2.calcClass_244(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventPayload2.calcClass_244(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventPayload2.calcField_732(clazz3, string2, clazz2)) != null) {
                    EventPayload2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventPayload2.calcField_733(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventPayload2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventPayload2.calcClass_244(276759071992726L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_732(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_733(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_734(long l, long l2) {
        int n = EventPayload2.calcInt_275(l, l2);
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
                clazz3 = EventPayload2.calcClass_244(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventPayload2.calcClass_244(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventPayload2.calcMethod_732(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventPayload2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventPayload2.calcClass_244(276759071992726L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventPayload2.calcMethod_733(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventPayload2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventPayload2.calcClass_244(276759071992726L, 0L);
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

    private static MethodHandle calcMethodHandle_244(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'r' || c == '\u00e5' || c == '\u00f9' || c == 'R') {
                field = EventPayload2.calcField_734(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventPayload2.calcMethod_734(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_299(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventPayload2.calcMethodHandle_244(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_315(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ void plainSite_1770(Object object, long l, long l2) {
        CallSite callSite = siteCS_1770;
        if (callSite == null) {
            callSite = siteCS_1770 = EventPayload2.calcCallSite_315(MethodHandles.lookup(), "\u00fb", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, l, l2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventPayload2.class, "calcObject_299", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

