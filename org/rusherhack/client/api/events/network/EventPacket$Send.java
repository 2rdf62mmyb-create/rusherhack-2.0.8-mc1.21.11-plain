/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.network;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.network.protocol.Packet;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventPacket$Send
extends EventPacket {
    private static Setting[] listOfSetting;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public EventPacket$Send(Packet<?> class_25962) {
        Packet<?> class_25963 = class_25964;
        Packet<?> class_25964 = class_25962;
        class_25962 = class_25963;
        super(class_25964);
    }

    public static void setSettingArray_1(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_1() {
        return listOfSetting;
    }

    static {
        long l = VectorUtil.calcUtil3_2(-3932994298493628587L, -191599038295116173L, MethodHandles.lookup().lookupClass()).calcLong_10(28371428845655L) ^ 0x5102BDF0A49BL;
        listOfObject = new Object[7];
        listOfString = new String[7];
        EventPacket$Send.doVoid_34();
        if (EventPacket$Send.getSettingArray_1() == null) {
            EventPacket$Send.setSettingArray_1(new Setting[5]);
        }
    }

    private static int calcInt_34(long l, long l2) {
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
            case 0 -> 0;
            case 1 -> 53;
            case 2 -> 57;
            case 3 -> 15;
            case 4 -> 24;
            case 5 -> 28;
            case 6 -> 38;
            case 7 -> 47;
            case 8 -> 7;
            case 9 -> 16;
            case 10 -> 19;
            case 11 -> 37;
            case 12 -> 42;
            case 13 -> 5;
            case 14 -> 50;
            case 15 -> 29;
            case 16 -> 48;
            case 17 -> 55;
            case 18 -> 12;
            case 19 -> 13;
            case 20 -> 61;
            case 21 -> 32;
            case 22 -> 8;
            case 23 -> 11;
            case 24 -> 14;
            case 25 -> 58;
            case 26 -> 10;
            case 27 -> 39;
            case 28 -> 49;
            case 29 -> 1;
            case 30 -> 2;
            case 31 -> 31;
            case 32 -> 59;
            case 33 -> 25;
            case 34 -> 33;
            case 35 -> 56;
            case 36 -> 20;
            case 37 -> 44;
            case 38 -> 9;
            case 39 -> 46;
            case 40 -> 40;
            case 41 -> 27;
            case 42 -> 30;
            case 43 -> 21;
            case 44 -> 54;
            case 45 -> 35;
            case 46 -> 62;
            case 47 -> 36;
            case 48 -> 6;
            case 49 -> 43;
            case 50 -> 63;
            case 51 -> 18;
            case 52 -> 22;
            case 53 -> 4;
            case 54 -> 60;
            case 55 -> 52;
            case 56 -> 41;
            case 57 -> 45;
            case 58 -> 23;
            case 59 -> 26;
            case 60 -> 51;
            case 61 -> 17;
            case 62 -> 34;
            default -> 3;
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
        EventPacket$Send.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_34() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "?_\u0006@\u0010,#E\u0004\u001c\n83FO\r\u000e05C\u0015@\u0003)9\u0003\u0004\u0018\u00077$^O\u0000\u0007-'B\u0013\u0005L\u001c&H\u000f\u001a283F\u0004\u001aF\n5C\u0005";
        objectArray[1] = "\u001d^/)\u000ek4g33\f7.s#0G&)`%u\u001a 2f)5\u000ek\u0015w4/\u0000+!)";
        objectArray[2] = Void.TYPE;
        EventPacket$Send.listOfString[2] = "java/lang/Void";
        objectArray[3] = "zcu@h(SZiZjtINyY!eN]\u007f\u001c|cU[s\\h(rJnFfhF\u0014";
        objectArray[4] = "F\n\u0015KCBM\u0005\u0004\u0004\"LF\u000e\u0000^";
        objectArray[5] = "@XNw#\u0012_\\P\u001e\u04d8~\u001dER}}\u0010H\u001d\u000f~@GHIQs/\u0007NGS\u001e";
        Object[] objectArray2 = objectArray;
        objectArray[6] = "\u00173S\u000b\u0001\n\b7Mb\u056cfJ.O\u0001_\b\u001fv\u0012\u0002b";
    }

    private static Class calcClass_34(long l, long l2) {
        Class<?> clazz = null;
        int n = EventPacket$Send.calcInt_34(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventPacket$Send.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_102(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_103(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_104(long l, long l2) {
        int n = EventPacket$Send.calcInt_34(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventPacket$Send.calcClass_34(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventPacket$Send.calcClass_34(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventPacket$Send.calcField_102(clazz3, string2, clazz2)) != null) {
                    EventPacket$Send.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventPacket$Send.calcField_103(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventPacket$Send.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventPacket$Send.calcClass_34(340363492194611L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_102(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_103(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_104(long l, long l2) {
        int n = EventPacket$Send.calcInt_34(l, l2);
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
                clazz3 = EventPacket$Send.calcClass_34(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventPacket$Send.calcClass_34(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventPacket$Send.calcMethod_102(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventPacket$Send.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventPacket$Send.calcClass_34(340363492194611L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventPacket$Send.calcMethod_103(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventPacket$Send.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventPacket$Send.calcClass_34(340363492194611L, 0L);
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

    private static MethodHandle calcMethodHandle_34(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'p' || c == '\u00c5' || c == 'I' || c == 'b') {
                field = EventPacket$Send.calcField_104(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'p' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'I' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventPacket$Send.calcMethod_104(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'T' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_39(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventPacket$Send.calcMethodHandle_34(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_39(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventPacket$Send.class, "calcObject_39", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

