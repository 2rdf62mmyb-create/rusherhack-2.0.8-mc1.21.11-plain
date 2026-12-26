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
import net.minecraft.world.entity.Entity;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public final class EventRenderEntity$Nametag$Check
extends Event {
    private final Entity Entity;
    private boolean boolValue;
    private static final long longValue = VectorUtil.calcUtil3_2(-5101471144614672453L, 5470418733704220037L, MethodHandles.lookup().lookupClass()).calcLong_10(127092665586967L);
    private static final Object[] listOfObject = new Object[6];
    private static final String[] listOfString = new String[6];

    public boolean shouldShowName() {
        long l = longValue ^ 0x455EF6E4B4AEL;
        return this.boolValue;
    }

    public EventRenderEntity$Nametag$Check(Entity class_12972, boolean bl) {
        EventRenderEntity$Nametag$Check eventRenderEntity$Nametag$Check;
        long l = longValue ^ 0x7C8525529F43L;
        boolean bl2 = bl;
        EventRenderEntity$Nametag$Check eventRenderEntity$Nametag$Check2 = eventRenderEntity$Nametag$Check = this;
        eventRenderEntity$Nametag$Check2.Entity = class_12972;
        eventRenderEntity$Nametag$Check2.boolValue = bl2;
    }

    public Entity getEntity() {
        long l = longValue ^ 0x60755562630DL;
        EventRenderEntity$Nametag$Check eventRenderEntity$Nametag$Check = this;
        return eventRenderEntity$Nametag$Check.Entity;
    }

    public void setShouldShowName(boolean bl) {
        long l = longValue ^ 0x7377F056342AL;
        boolean bl2 = bl;
        EventRenderEntity$Nametag$Check eventRenderEntity$Nametag$Check = this;
        eventRenderEntity$Nametag$Check.boolValue = bl2;
    }

    static {
        EventRenderEntity$Nametag$Check.doVoid_53();
    }

    private static int calcInt_53(long l, long l2) {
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
            case 0 -> 16;
            case 1 -> 57;
            case 2 -> 30;
            case 3 -> 10;
            case 4 -> 44;
            case 5 -> 62;
            case 6 -> 19;
            case 7 -> 18;
            case 8 -> 58;
            case 9 -> 32;
            case 10 -> 51;
            case 11 -> 6;
            case 12 -> 22;
            case 13 -> 46;
            case 14 -> 5;
            case 15 -> 45;
            case 16 -> 36;
            case 17 -> 3;
            case 18 -> 37;
            case 19 -> 35;
            case 20 -> 39;
            case 21 -> 61;
            case 22 -> 23;
            case 23 -> 38;
            case 24 -> 21;
            case 25 -> 31;
            case 26 -> 0;
            case 27 -> 11;
            case 28 -> 7;
            case 29 -> 55;
            case 30 -> 33;
            case 31 -> 49;
            case 32 -> 47;
            case 33 -> 60;
            case 34 -> 54;
            case 35 -> 13;
            case 36 -> 4;
            case 37 -> 43;
            case 38 -> 15;
            case 39 -> 63;
            case 40 -> 29;
            case 41 -> 50;
            case 42 -> 12;
            case 43 -> 52;
            case 44 -> 14;
            case 45 -> 24;
            case 46 -> 27;
            case 47 -> 53;
            case 48 -> 8;
            case 49 -> 40;
            case 50 -> 56;
            case 51 -> 1;
            case 52 -> 26;
            case 53 -> 48;
            case 54 -> 59;
            case 55 -> 25;
            case 56 -> 42;
            case 57 -> 20;
            case 58 -> 34;
            case 59 -> 2;
            case 60 -> 9;
            case 61 -> 17;
            case 62 -> 28;
            default -> 41;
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
        EventRenderEntity$Nametag$Check.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_53() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0018\u001f%3[*\u0004\u0005'oA>\u0014\u0006l~E6\u0012\u000363H/\u001eC'kL1\u0003\u001eloL1\u0013\b03l)\u0012\u00036OL1\u0013\b0XG+\u001e\u0019;9g>\u001a\b6|N{4\u0005'~B";
        objectArray[1] = Boolean.TYPE;
        EventRenderEntity$Nametag$Check.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "5T [1{5T7\u0007=t/\u001f7\u0019=a(neGe%";
        objectArray[3] = "o^2G\u000b\u0012dQ#\bj\u001coZ'R";
        objectArray[4] = "v\u0016.\f.)x\u000b{n\u0153O~Ms\b+*{\u0019+\u000f";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "fi\u007f/H'ht*M\u01bcAnwsrRpgi&0";
    }

    private static Class calcClass_53(long l, long l2) {
        Class<?> clazz = null;
        int n = EventRenderEntity$Nametag$Check.calcInt_53(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventRenderEntity$Nametag$Check.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_159(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_160(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_161(long l, long l2) {
        int n = EventRenderEntity$Nametag$Check.calcInt_53(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRenderEntity$Nametag$Check.calcClass_53(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRenderEntity$Nametag$Check.calcClass_53(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRenderEntity$Nametag$Check.calcField_159(clazz3, string2, clazz2)) != null) {
                    EventRenderEntity$Nametag$Check.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRenderEntity$Nametag$Check.calcField_160(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRenderEntity$Nametag$Check.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRenderEntity$Nametag$Check.calcClass_53(247933930055592L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_159(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_160(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_161(long l, long l2) {
        int n = EventRenderEntity$Nametag$Check.calcInt_53(l, l2);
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
                clazz3 = EventRenderEntity$Nametag$Check.calcClass_53(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRenderEntity$Nametag$Check.calcClass_53(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRenderEntity$Nametag$Check.calcMethod_159(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRenderEntity$Nametag$Check.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRenderEntity$Nametag$Check.calcClass_53(247933930055592L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRenderEntity$Nametag$Check.calcMethod_160(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRenderEntity$Nametag$Check.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRenderEntity$Nametag$Check.calcClass_53(247933930055592L, 0L);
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

    private static MethodHandle calcMethodHandle_53(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'N' || c == 'u' || c == '\u00d0' || c == '\u00f8') {
                field = EventRenderEntity$Nametag$Check.calcField_161(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'N' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'u' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventRenderEntity$Nametag$Check.calcMethod_161(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'i' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_58(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventRenderEntity$Nametag$Check.calcMethodHandle_53(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_58(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventRenderEntity$Nametag$Check.class, "calcObject_58", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

