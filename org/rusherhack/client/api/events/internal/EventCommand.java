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
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.internal.EventRusherHack;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventCommand
extends Event {
    private Component Component;
    private final String string;
    private static final long longValue = VectorUtil.calcUtil3_2(4703078151846347169L, -7208777121105569456L, MethodHandles.lookup().lookupClass()).calcLong_10(6489388346751L);
    private static final Object[] listOfObject = new Object[18];
    private static final String[] listOfString = new String[18];

    @Nullable
    public Component getOutputAsComponent() {
        long l = longValue ^ 0x24FD32789EA0L;
        return this.Component;
    }

    public void setOutput(Component object) {
        long l = longValue ^ 0x17AAB6B62577L;
        EventCommand eventCommand = eventCommand2;
        EventCommand eventCommand2 = object;
        object = eventCommand;
        object.Component = eventCommand2;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public String getInput() {
        long l = longValue ^ 0xEFF6F037AEAL;
        return this.string;
    }

    @Deprecated
    @Nullable
    public String getOutput() {
        long l = longValue ^ 0x7D5C7BC0C00CL;
        String[] stringArray = EventRusherHack.getStringArray_2();
        Component class_25612 = this.Component;
        if (stringArray == null) {
            if (class_25612 == null) {
                return null;
            }
            class_25612 = this.Component;
        }
        return class_25612.getString();
    }

    public EventCommand(String object) {
        block0: {
            long l = longValue ^ 0x18AB3F35E1D7L;
            EventCommand eventCommand = object2;
            Object object2 = object;
            Object object3 = object = eventCommand;
            ((Event)object)();
            ((EventCommand)object3).Component = null;
            ((EventCommand)object3).string = object2;
            String[] stringArray = EventRusherHack.getStringArray_2();
            if (!Setting.isEnabled_2549()) break block0;
            EventRusherHack.setStringArray_2(new String[1]);
        }
    }

    static {
        EventCommand.doVoid_28();
    }

    private static IdentifierException calcclass_151_13(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_28(long l, long l2) {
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
            case 0 -> 4;
            case 1 -> 9;
            case 2 -> 24;
            case 3 -> 5;
            case 4 -> 60;
            case 5 -> 13;
            case 6 -> 41;
            case 7 -> 16;
            case 8 -> 32;
            case 9 -> 48;
            case 10 -> 45;
            case 11 -> 17;
            case 12 -> 50;
            case 13 -> 3;
            case 14 -> 33;
            case 15 -> 54;
            case 16 -> 14;
            case 17 -> 63;
            case 18 -> 55;
            case 19 -> 8;
            case 20 -> 35;
            case 21 -> 61;
            case 22 -> 23;
            case 23 -> 10;
            case 24 -> 26;
            case 25 -> 15;
            case 26 -> 2;
            case 27 -> 31;
            case 28 -> 36;
            case 29 -> 19;
            case 30 -> 53;
            case 31 -> 47;
            case 32 -> 0;
            case 33 -> 43;
            case 34 -> 18;
            case 35 -> 40;
            case 36 -> 57;
            case 37 -> 52;
            case 38 -> 11;
            case 39 -> 59;
            case 40 -> 34;
            case 41 -> 6;
            case 42 -> 27;
            case 43 -> 21;
            case 44 -> 7;
            case 45 -> 1;
            case 46 -> 51;
            case 47 -> 62;
            case 48 -> 12;
            case 49 -> 49;
            case 50 -> 22;
            case 51 -> 28;
            case 52 -> 37;
            case 53 -> 46;
            case 54 -> 58;
            case 55 -> 44;
            case 56 -> 29;
            case 57 -> 20;
            case 58 -> 25;
            case 59 -> 42;
            case 60 -> 30;
            case 61 -> 39;
            case 62 -> 56;
            default -> 38;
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
        EventCommand.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_28() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "K.y\u000ee5W4{R\u007f!G70Cx2ArmEc4M2y\u000eD%P(wNp";
        objectArray[1] = Boolean.TYPE;
        EventCommand.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "#H\nK_d?R\b\u0017Ep/QC\u0006Ax)T\u0019KLa%\u0014\b\u0013H\u007f8IC\fCe)H\u0003\u0004A?\tL\b\u000bYR#W\u0000\u0004Cu";
        objectArray[3] = "t\"?}xlt\"(!tcni(?tvi\u0018yf#4";
        objectArray[4] = "[}\u0011#,@[}\u0006\u007f OA6\u0006a ZFGT8p";
        objectArray[5] = "\u0014 ^9QX\b:\\eKL\u00189\u0017tOD\u001e<M9B]\u0012|\\aFC\u000f!\u0017~MY\u001e WvO\u0003>$\\yW\u007f\u000e!QrQe\u001a1R";
        objectArray[6] = "{wD\u0004\u001b\u0014\u000eWO\u000b\n[sO\\\f\u0003\u0012\u001b";
        objectArray[7] = "Y\u0004*g\u00166,$!h\u0007yQ<2o\u000e09";
        objectArray[8] = Void.TYPE;
        EventCommand.listOfString[8] = "java/lang/Void";
        objectArray[9] = "t\"[)op\u007f-Jf\u0012hl*C/";
        objectArray[10] = "&x\u000e N\u0015-w\u001fo/\u001b&|\u001b5";
        objectArray[11] = "*\u00057k\u0019\u0003,\u001c\u0006\u055bx\u00017\u001f}+\nE%\u001e\u0006";
        objectArray[12] = "sA\u0015\u0012\u001dPsB\u0001\u000fv\u0530J\u0019\t\u0001\u001d\u001e*M[\u001dH";
        objectArray[13] = "/,L#\b>,4N>l\u043e\u0014tSf\u0013h(7Rd\bR";
        objectArray[14] = "/b%|HJ/a1a#\u001d\u0016;<d\u001f\t&gmp@t-k.!^Dq::~#";
        objectArray[15] = "8Ee\u00054M;]g\u0018P\u026b\u0003\u001dz@/\u001b?^{B4!>[`A\"N{H3\u001aP";
        objectArray[16] = "p\u0019\u0010\fLkp\u001a\u0004\u0011'\u03f1IE\u001d\u0011^2'\u001c\u000bQ]";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "y\u0018k<!^-JwiQQ.\nB++_%\u0019\u0019i.B:\u0011w08\u00029v";
    }

    private static Class calcClass_28(long l, long l2) {
        Class<?> clazz = null;
        int n = EventCommand.calcInt_28(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_84(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_85(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_86(long l, long l2) {
        int n = EventCommand.calcInt_28(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventCommand.calcClass_28(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventCommand.calcClass_28(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventCommand.calcField_84(clazz3, string2, clazz2)) != null) {
                    EventCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventCommand.calcField_85(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventCommand.calcClass_28(725698438056493L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_84(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_85(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_86(long l, long l2) {
        int n = EventCommand.calcInt_28(l, l2);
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
                clazz3 = EventCommand.calcClass_28(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventCommand.calcClass_28(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventCommand.calcMethod_84(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventCommand.calcClass_28(725698438056493L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventCommand.calcMethod_85(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventCommand.calcClass_28(725698438056493L, 0L);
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

    private static MethodHandle calcMethodHandle_28(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d1' || c == 'R' || c == '\u00f2' || c == '\u00aa') {
                field = EventCommand.calcField_86(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'R' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventCommand.calcMethod_86(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ed' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_33(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventCommand.calcMethodHandle_28(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_33(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventCommand.class, "calcObject_33", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

