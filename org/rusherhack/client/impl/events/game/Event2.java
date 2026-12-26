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
import org.rusherhack.client.impl.events.game.WATERENTITYMode;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class Event2
extends EventCancellable {
    private final WATERENTITYMode wATERENTITYMode;
    private static final long longValue = VectorUtil.calcUtil3_2(5807464588213570232L, -2003111130315178167L, MethodHandles.lookup().lookupClass()).calcLong_10(240698809386400L);
    private static final Object[] listOfObject = new Object[4];
    private static final String[] listOfString = new String[4];

    public Event2(WATERENTITYMode object) {
        Event2 event2 = object2;
        Object object2 = object;
        object = event2;
        ((Event2)object).wATERENTITYMode = object2;
    }

    public WATERENTITYMode getWATERENTITYMode() {
        long l = longValue ^ 0x73648BAA9B31L;
        return this.wATERENTITYMode;
    }

    static {
        Event2.doVoid_255();
    }

    private static int calcInt_276(long l, long l2) {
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
            case 0 -> 15;
            case 1 -> 33;
            case 2 -> 17;
            case 3 -> 18;
            case 4 -> 20;
            case 5 -> 35;
            case 6 -> 47;
            case 7 -> 61;
            case 8 -> 40;
            case 9 -> 62;
            case 10 -> 53;
            case 11 -> 38;
            case 12 -> 11;
            case 13 -> 51;
            case 14 -> 37;
            case 15 -> 0;
            case 16 -> 7;
            case 17 -> 55;
            case 18 -> 13;
            case 19 -> 39;
            case 20 -> 46;
            case 21 -> 3;
            case 22 -> 54;
            case 23 -> 41;
            case 24 -> 48;
            case 25 -> 36;
            case 26 -> 25;
            case 27 -> 6;
            case 28 -> 16;
            case 29 -> 63;
            case 30 -> 31;
            case 31 -> 42;
            case 32 -> 10;
            case 33 -> 49;
            case 34 -> 56;
            case 35 -> 57;
            case 36 -> 50;
            case 37 -> 19;
            case 38 -> 8;
            case 39 -> 29;
            case 40 -> 32;
            case 41 -> 5;
            case 42 -> 43;
            case 43 -> 52;
            case 44 -> 60;
            case 45 -> 58;
            case 46 -> 4;
            case 47 -> 45;
            case 48 -> 1;
            case 49 -> 34;
            case 50 -> 27;
            case 51 -> 23;
            case 52 -> 30;
            case 53 -> 24;
            case 54 -> 22;
            case 55 -> 59;
            case 56 -> 9;
            case 57 -> 2;
            case 58 -> 28;
            case 59 -> 12;
            case 60 -> 26;
            case 61 -> 21;
            case 62 -> 14;
            default -> 44;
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
        Event2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_255() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "s;\u0019T5\u001fo!\u001b\b/\u000b\u007f\"P\u0019+\u0003y'\nT.\u0007l%P\u001f1\u000fr=\rT \u000bq,P\u0256";
        objectArray[1] = "BK\u0001;j+^Q\u0003gp?NRHvt7HW\u0012;q3]UHpn;CM\u0015;\u007f?@\\H\u02a6";
        objectArray[2] = "T_h62,_PyyS\"T[}#";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "$D\u001c\"lt!\u000eGK\u0538\u001a}\u0005\u0016$1w5KDq";
    }

    private static Class calcClass_245(long l, long l2) {
        Class<?> clazz = null;
        int n = Event2.calcInt_276(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Event2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_735(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_736(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_737(long l, long l2) {
        int n = Event2.calcInt_276(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Event2.calcClass_245(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Event2.calcClass_245(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Event2.calcField_735(clazz3, string2, clazz2)) != null) {
                    Event2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Event2.calcField_736(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Event2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Event2.calcClass_245(188354064851947L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_735(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_736(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_737(long l, long l2) {
        int n = Event2.calcInt_276(l, l2);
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
                clazz3 = Event2.calcClass_245(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Event2.calcClass_245(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Event2.calcMethod_735(clazz, string, clazz2, n2, classArray2)) != null) {
                        Event2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Event2.calcClass_245(188354064851947L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Event2.calcMethod_736(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Event2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Event2.calcClass_245(188354064851947L, 0L);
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

    private static MethodHandle calcMethodHandle_245(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e7' || c == 'J' || c == '\u00d4' || c == '\u00dc') {
                field = Event2.calcField_737(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e7' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'J' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Event2.calcMethod_737(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_300(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Event2.calcMethodHandle_245(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_316(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Event2.class, "calcObject_300", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

