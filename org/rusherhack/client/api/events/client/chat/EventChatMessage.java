/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client.chat;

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

public final class EventChatMessage
extends EventCancellable {
    private String string;
    private static final long longValue = VectorUtil.calcUtil3_2(-2712310830394188440L, 3857990902209037791L, MethodHandles.lookup().lookupClass()).calcLong_10(229314401443632L);
    private static final Object[] listOfObject = new Object[4];
    private static final String[] listOfString = new String[4];

    public EventChatMessage(String object) {
        long l = longValue ^ 0x509E94685B80L;
        EventChatMessage eventChatMessage = object2;
        Object object2 = object;
        object = eventChatMessage;
        ((EventCancellable)object)();
        ((EventChatMessage)object).string = object2;
    }

    public void setMessage(String object) {
        long l = longValue ^ 0x2F1B817AB9E0L;
        EventChatMessage eventChatMessage = object2;
        Object object2 = object;
        object = eventChatMessage;
        ((EventChatMessage)object).string = object2;
    }

    public String getMessage() {
        long l = longValue ^ 0x2451C830BEB9L;
        return this.string;
    }

    static {
        EventChatMessage.doVoid_17();
    }

    private static int calcInt_17(long l, long l2) {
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
            case 0 -> 38;
            case 1 -> 43;
            case 2 -> 45;
            case 3 -> 53;
            case 4 -> 28;
            case 5 -> 54;
            case 6 -> 6;
            case 7 -> 37;
            case 8 -> 4;
            case 9 -> 62;
            case 10 -> 55;
            case 11 -> 42;
            case 12 -> 22;
            case 13 -> 11;
            case 14 -> 35;
            case 15 -> 18;
            case 16 -> 46;
            case 17 -> 29;
            case 18 -> 61;
            case 19 -> 36;
            case 20 -> 60;
            case 21 -> 14;
            case 22 -> 31;
            case 23 -> 63;
            case 24 -> 13;
            case 25 -> 20;
            case 26 -> 51;
            case 27 -> 30;
            case 28 -> 23;
            case 29 -> 57;
            case 30 -> 39;
            case 31 -> 2;
            case 32 -> 59;
            case 33 -> 56;
            case 34 -> 3;
            case 35 -> 16;
            case 36 -> 49;
            case 37 -> 0;
            case 38 -> 41;
            case 39 -> 8;
            case 40 -> 58;
            case 41 -> 1;
            case 42 -> 48;
            case 43 -> 24;
            case 44 -> 52;
            case 45 -> 5;
            case 46 -> 33;
            case 47 -> 34;
            case 48 -> 50;
            case 49 -> 32;
            case 50 -> 40;
            case 51 -> 19;
            case 52 -> 15;
            case 53 -> 10;
            case 54 -> 21;
            case 55 -> 17;
            case 56 -> 9;
            case 57 -> 44;
            case 58 -> 27;
            case 59 -> 26;
            case 60 -> 12;
            case 61 -> 47;
            case 62 -> 25;
            default -> 7;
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
        EventChatMessage.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_17() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "EStG\u0002xYIv\u001b\u0018lIJ=\n\u001cdOOgG\u0011}C\u000fv\u001f\u0015c^R=\n\u001cdOOgG\u0013eKU=,\u0006hDUP\u0001\u0011ygD`\u001a\u0011jO";
        objectArray[1] = "\u0016;\u007f`\u0006\u000e\u001d4n/{\u0016\u000e3gf";
        objectArray[2] = "s\u000eU\u001d\u001e-x\u0001DR\u007f#s\n@\b";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "2Y\u00030rBmI\u0010Q\u0225+6NVhl\u0014rM\tl";
    }

    private static Class calcClass_17(long l, long l2) {
        Class<?> clazz = null;
        int n = EventChatMessage.calcInt_17(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventChatMessage.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_51(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_52(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_53(long l, long l2) {
        int n = EventChatMessage.calcInt_17(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventChatMessage.calcClass_17(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventChatMessage.calcClass_17(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventChatMessage.calcField_51(clazz3, string2, clazz2)) != null) {
                    EventChatMessage.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventChatMessage.calcField_52(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventChatMessage.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventChatMessage.calcClass_17(163616586143809L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_51(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_52(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_53(long l, long l2) {
        int n = EventChatMessage.calcInt_17(l, l2);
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
                clazz3 = EventChatMessage.calcClass_17(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventChatMessage.calcClass_17(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventChatMessage.calcMethod_51(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventChatMessage.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventChatMessage.calcClass_17(163616586143809L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventChatMessage.calcMethod_52(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventChatMessage.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventChatMessage.calcClass_17(163616586143809L, 0L);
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

    private static MethodHandle calcMethodHandle_17(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'h' || c == '\u00fe' || c == '\u00ff' || c == '\u00c5') {
                field = EventChatMessage.calcField_53(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'h' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fe' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ff' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventChatMessage.calcMethod_53(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ca' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ba' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_22(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventChatMessage.calcMethodHandle_17(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_22(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventChatMessage.class, "calcObject_22", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

