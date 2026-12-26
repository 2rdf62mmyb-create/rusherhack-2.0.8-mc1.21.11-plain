/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.render.EventRenderEntity$ItemFrameParts$Part;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventRenderEntity$ItemFrameParts
extends EventCancellable {
    private final EventRenderEntity$ItemFrameParts$Part eventRenderEntityItemFramePartsPart;
    private static final long longValue = VectorUtil.calcUtil3_2(-6588510164856264713L, -6786951051460882508L, MethodHandles.lookup().lookupClass()).calcLong_10(213523927776181L);
    private static final Object[] listOfObject = new Object[4];
    private static final String[] listOfString = new String[4];

    public EventRenderEntity$ItemFrameParts(EventRenderEntity$ItemFrameParts$Part object) {
        EventRenderEntity$ItemFrameParts eventRenderEntity$ItemFrameParts = object2;
        Object object2 = object;
        object = eventRenderEntity$ItemFrameParts;
        ((EventRenderEntity$ItemFrameParts)object).eventRenderEntityItemFramePartsPart = object2;
    }

    public EventRenderEntity$ItemFrameParts$Part getPart() {
        long l = longValue ^ 0x37B3A021CF2CL;
        return this.eventRenderEntityItemFramePartsPart;
    }

    static {
        EventRenderEntity$ItemFrameParts.doVoid_50();
    }

    private static int calcInt_50(long l, long l2) {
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
            case 0 -> 47;
            case 1 -> 14;
            case 2 -> 44;
            case 3 -> 39;
            case 4 -> 53;
            case 5 -> 13;
            case 6 -> 50;
            case 7 -> 49;
            case 8 -> 52;
            case 9 -> 16;
            case 10 -> 59;
            case 11 -> 46;
            case 12 -> 9;
            case 13 -> 31;
            case 14 -> 30;
            case 15 -> 35;
            case 16 -> 7;
            case 17 -> 12;
            case 18 -> 37;
            case 19 -> 17;
            case 20 -> 23;
            case 21 -> 55;
            case 22 -> 42;
            case 23 -> 61;
            case 24 -> 29;
            case 25 -> 41;
            case 26 -> 26;
            case 27 -> 56;
            case 28 -> 10;
            case 29 -> 0;
            case 30 -> 22;
            case 31 -> 43;
            case 32 -> 2;
            case 33 -> 36;
            case 34 -> 28;
            case 35 -> 6;
            case 36 -> 24;
            case 37 -> 60;
            case 38 -> 1;
            case 39 -> 62;
            case 40 -> 33;
            case 41 -> 54;
            case 42 -> 20;
            case 43 -> 45;
            case 44 -> 48;
            case 45 -> 32;
            case 46 -> 21;
            case 47 -> 40;
            case 48 -> 18;
            case 49 -> 51;
            case 50 -> 15;
            case 51 -> 11;
            case 52 -> 57;
            case 53 -> 63;
            case 54 -> 58;
            case 55 -> 19;
            case 56 -> 8;
            case 57 -> 4;
            case 58 -> 3;
            case 59 -> 34;
            case 60 -> 38;
            case 61 -> 25;
            case 62 -> 5;
            default -> 27;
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
        EventRenderEntity$ItemFrameParts.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_50() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "H)@T\\$T3B\bF0D0\t\u0019B8B5STO!NuB\fK?S(\t\bK?C>UTk'B5S(K?C>U?@%N/^^g%B6a\bO<B\u000bF\bZ\"";
        objectArray[1] = "D\u0017\\biCX\r^>sWH\u000e\u0015/w_N\u000bObzFBK^:~X_\u0016\u0015>~XO\u0000Ib^@N\u000bO\u001e~XO\u0000I\tuBB\u0011BhRBN\b}>z[N5Z>oE\u000f5Z>o";
        objectArray[2] = ":LJXb[1C[\u0017\u0003U:H_M";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "J$\u0006-&V]%\u000eQ\u01dcl\u001f}\u001f3x\u0006D!\u0018n";
    }

    private static Class calcClass_50(long l, long l2) {
        Class<?> clazz = null;
        int n = EventRenderEntity$ItemFrameParts.calcInt_50(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventRenderEntity$ItemFrameParts.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_150(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_151(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_152(long l, long l2) {
        int n = EventRenderEntity$ItemFrameParts.calcInt_50(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRenderEntity$ItemFrameParts.calcClass_50(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRenderEntity$ItemFrameParts.calcClass_50(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRenderEntity$ItemFrameParts.calcField_150(clazz3, string2, clazz2)) != null) {
                    EventRenderEntity$ItemFrameParts.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRenderEntity$ItemFrameParts.calcField_151(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRenderEntity$ItemFrameParts.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRenderEntity$ItemFrameParts.calcClass_50(149143210653787L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_150(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_151(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_152(long l, long l2) {
        int n = EventRenderEntity$ItemFrameParts.calcInt_50(l, l2);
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
                clazz3 = EventRenderEntity$ItemFrameParts.calcClass_50(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRenderEntity$ItemFrameParts.calcClass_50(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRenderEntity$ItemFrameParts.calcMethod_150(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRenderEntity$ItemFrameParts.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRenderEntity$ItemFrameParts.calcClass_50(149143210653787L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRenderEntity$ItemFrameParts.calcMethod_151(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRenderEntity$ItemFrameParts.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRenderEntity$ItemFrameParts.calcClass_50(149143210653787L, 0L);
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

    private static MethodHandle calcMethodHandle_50(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e0' || c == 'p' || c == '\u00fc' || c == '\u00ca') {
                field = EventRenderEntity$ItemFrameParts.calcField_152(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'p' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventRenderEntity$ItemFrameParts.calcMethod_152(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_55(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventRenderEntity$ItemFrameParts.calcMethodHandle_50(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_55(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventRenderEntity$ItemFrameParts.class, "calcObject_55", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

