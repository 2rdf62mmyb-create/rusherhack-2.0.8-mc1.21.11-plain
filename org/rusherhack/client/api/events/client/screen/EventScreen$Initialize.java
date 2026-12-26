/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client.screen;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.gui.screens.Screen;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.screen.EventScreen;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.local.LocalAccess;

public final class EventScreen$Initialize
extends EventScreen {
    private static final long longValue = VectorUtil.calcUtil3_2(-8342165404429071133L, -8401278553372502337L, MethodHandles.lookup().lookupClass()).calcLong_10(129668028301459L);
    private static final Object[] listOfObject = new Object[3];
    private static final String[] listOfString = new String[3];

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    @Override
    public Stage getPreferredStage() {
        long l = longValue ^ 0x105924FB2D2L;
        return Stage.POST;
    }

    public EventScreen$Initialize(Screen object) {
        EventScreen$Initialize eventScreen$Initialize = eventScreen$Initialize2;
        EventScreen$Initialize eventScreen$Initialize2 = object;
        object = eventScreen$Initialize;
        super((Screen)eventScreen$Initialize2);
    }

    static {
        EventScreen$Initialize.doVoid_27();
    }

    private static int calcInt_27(long l, long l2) {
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
            case 1 -> 4;
            case 2 -> 56;
            case 3 -> 9;
            case 4 -> 36;
            case 5 -> 59;
            case 6 -> 34;
            case 7 -> 23;
            case 8 -> 22;
            case 9 -> 41;
            case 10 -> 53;
            case 11 -> 38;
            case 12 -> 7;
            case 13 -> 24;
            case 14 -> 58;
            case 15 -> 3;
            case 16 -> 32;
            case 17 -> 44;
            case 18 -> 55;
            case 19 -> 31;
            case 20 -> 42;
            case 21 -> 50;
            case 22 -> 49;
            case 23 -> 47;
            case 24 -> 5;
            case 25 -> 28;
            case 26 -> 26;
            case 27 -> 60;
            case 28 -> 16;
            case 29 -> 61;
            case 30 -> 0;
            case 31 -> 20;
            case 32 -> 48;
            case 33 -> 1;
            case 34 -> 2;
            case 35 -> 15;
            case 36 -> 12;
            case 37 -> 25;
            case 38 -> 19;
            case 39 -> 10;
            case 40 -> 33;
            case 41 -> 18;
            case 42 -> 27;
            case 43 -> 21;
            case 44 -> 51;
            case 45 -> 43;
            case 46 -> 11;
            case 47 -> 8;
            case 48 -> 45;
            case 49 -> 35;
            case 50 -> 63;
            case 51 -> 30;
            case 52 -> 14;
            case 53 -> 40;
            case 54 -> 37;
            case 55 -> 52;
            case 56 -> 54;
            case 57 -> 13;
            case 58 -> 17;
            case 59 -> 62;
            case 60 -> 46;
            case 61 -> 29;
            case 62 -> 39;
            default -> 6;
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
        EventScreen$Initialize.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_27() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "O\u0015\\k^jS\u000f^7D~C\f\u0015&CmEI^3IqTIH1MxEIh1MxE";
        objectArray[1] = "L\u00168D\u0013cG\u0019)\u000brmL\u0012-Q";
        Object[] objectArray2 = objectArray;
        objectArray[2] = "39tHN.vi/7*\tQ^H\u000eIru>(K\u0019)";
    }

    private static Class calcClass_27(long l, long l2) {
        Class<?> clazz = null;
        int n = EventScreen$Initialize.calcInt_27(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventScreen$Initialize.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_81(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_82(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_83(long l, long l2) {
        int n = EventScreen$Initialize.calcInt_27(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventScreen$Initialize.calcClass_27(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventScreen$Initialize.calcClass_27(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventScreen$Initialize.calcField_81(clazz3, string2, clazz2)) != null) {
                    EventScreen$Initialize.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventScreen$Initialize.calcField_82(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventScreen$Initialize.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventScreen$Initialize.calcClass_27(107064045773076L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_81(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_82(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_83(long l, long l2) {
        int n = EventScreen$Initialize.calcInt_27(l, l2);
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
                clazz3 = EventScreen$Initialize.calcClass_27(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventScreen$Initialize.calcClass_27(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventScreen$Initialize.calcMethod_81(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventScreen$Initialize.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventScreen$Initialize.calcClass_27(107064045773076L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventScreen$Initialize.calcMethod_82(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventScreen$Initialize.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventScreen$Initialize.calcClass_27(107064045773076L, 0L);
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

    private static MethodHandle calcMethodHandle_27(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dc' || c == 'P' || c == 'n' || c == 'K') {
                field = EventScreen$Initialize.calcField_83(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'P' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'n' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventScreen$Initialize.calcMethod_83(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00db' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_32(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventScreen$Initialize.calcMethodHandle_27(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_32(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventScreen$Initialize.class, "calcObject_32", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

