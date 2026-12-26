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
import net.minecraft.IdentifierException;
import net.minecraft.client.KeyMapping;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class EventKeyMapping
extends Event {
    private final KeyMapping KeyMapping;
    private static boolean boolValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public KeyMapping getclass_304() {
        long l = longValue ^ 0x4BBDA4A18346L;
        return this.KeyMapping;
    }

    public EventKeyMapping(KeyMapping object) {
        long l = longValue ^ 0x26CD479167D4L;
        EventKeyMapping eventKeyMapping = eventKeyMapping2;
        EventKeyMapping eventKeyMapping2 = object;
        object = eventKeyMapping;
        boolean bl = EventKeyMapping.isEnabled_385();
        object.KeyMapping = eventKeyMapping2;
        boolean bl2 = bl;
        if (!Setting.isEnabled_2550()) {
            EventKeyMapping.setBool_14(!bl2);
        }
    }

    public static void setBool_14(boolean bl) {
        boolValue = bl;
    }

    public static boolean isEnabled_384() {
        return boolValue;
    }

    public static boolean isEnabled_385() {
        boolean bl = EventKeyMapping.isEnabled_384();
        return !bl;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-7268824428510182887L, 6588487125378396579L, MethodHandles.lookup().lookupClass()).calcLong_10(25210043405842L);
        long l = longValue ^ 0x15424CE96EDEL;
        listOfObject = new Object[12];
        listOfString = new String[12];
        EventKeyMapping.doVoid_271();
        if (!EventKeyMapping.isEnabled_385()) {
            EventKeyMapping.setBool_14(true);
        }
    }

    private static IdentifierException calcclass_151_138(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_292(long l, long l2) {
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
            case 0 -> 50;
            case 1 -> 53;
            case 2 -> 5;
            case 3 -> 48;
            case 4 -> 32;
            case 5 -> 23;
            case 6 -> 62;
            case 7 -> 27;
            case 8 -> 35;
            case 9 -> 39;
            case 10 -> 52;
            case 11 -> 13;
            case 12 -> 25;
            case 13 -> 3;
            case 14 -> 26;
            case 15 -> 63;
            case 16 -> 16;
            case 17 -> 43;
            case 18 -> 38;
            case 19 -> 20;
            case 20 -> 60;
            case 21 -> 37;
            case 22 -> 46;
            case 23 -> 1;
            case 24 -> 10;
            case 25 -> 19;
            case 26 -> 58;
            case 27 -> 12;
            case 28 -> 55;
            case 29 -> 15;
            case 30 -> 9;
            case 31 -> 17;
            case 32 -> 24;
            case 33 -> 56;
            case 34 -> 59;
            case 35 -> 34;
            case 36 -> 4;
            case 37 -> 6;
            case 38 -> 28;
            case 39 -> 33;
            case 40 -> 57;
            case 41 -> 18;
            case 42 -> 41;
            case 43 -> 7;
            case 44 -> 47;
            case 45 -> 51;
            case 46 -> 45;
            case 47 -> 2;
            case 48 -> 61;
            case 49 -> 44;
            case 50 -> 8;
            case 51 -> 54;
            case 52 -> 29;
            case 53 -> 22;
            case 54 -> 42;
            case 55 -> 0;
            case 56 -> 49;
            case 57 -> 31;
            case 58 -> 21;
            case 59 -> 36;
            case 60 -> 11;
            case 61 -> 30;
            case 62 -> 14;
            default -> 40;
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
        EventKeyMapping.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_271() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "^fy$~>B|{xd*R\u007f0i`\"Tzj$e&Ax0oz._`m$k*\\q0\u058c";
        objectArray[1] = Boolean.TYPE;
        EventKeyMapping.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        EventKeyMapping.listOfString[2] = "java/lang/Void";
        objectArray[3] = "\u001aKG|&R\u001aKP *]\u0000\u0000P>*H\u0007q\u0000b\u007f";
        objectArray[4] = "3\\\u0012}>!3\\\u0005!2.)\u0017\u0005?2;.fWfb";
        objectArray[5] = "YO\u0019iB%EU\u001b5X1UVP$_\"S\u0013\r\"D$_S\u0019ic5BI\u0017)W";
        objectArray[6] = "$j3:\u0001F/e\"u`H$n&/";
        objectArray[7] = "\u0000Hu#.g\u0000\u0015pY\"\u001c\u0004\u0011t(*xD\u0007$=K'VG:8/g@\u0017/Y";
        objectArray[8] = "\t/\u0018\u0006c&\tr\u001d|\u02aa]\u000f'EFkfR FA\u0006";
        objectArray[9] = "|\u001c$ 2\\|\u0004seK\u03e0G^vzqV|\u0003qyv;";
        objectArray[10] = ";c\u0007$A\u007f;>\u0002^\u0112\u0004=kZdI?`lYc$={!Hf[?g2\u0007^";
        Object[] objectArray2 = objectArray;
        objectArray[11] = ".U%%}\u001f.\b _\u0590d+Y`3|\u0007(T#9";
    }

    private static Class calcClass_261(long l, long l2) {
        Class<?> clazz = null;
        int n = EventKeyMapping.calcInt_292(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventKeyMapping.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_783(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_784(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_785(long l, long l2) {
        int n = EventKeyMapping.calcInt_292(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventKeyMapping.calcClass_261(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventKeyMapping.calcClass_261(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventKeyMapping.calcField_783(clazz3, string2, clazz2)) != null) {
                    EventKeyMapping.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventKeyMapping.calcField_784(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventKeyMapping.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventKeyMapping.calcClass_261(479438324347229L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_783(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_784(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_785(long l, long l2) {
        int n = EventKeyMapping.calcInt_292(l, l2);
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
                clazz3 = EventKeyMapping.calcClass_261(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventKeyMapping.calcClass_261(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventKeyMapping.calcMethod_783(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventKeyMapping.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventKeyMapping.calcClass_261(479438324347229L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventKeyMapping.calcMethod_784(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventKeyMapping.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventKeyMapping.calcClass_261(479438324347229L, 0L);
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

    private static MethodHandle calcMethodHandle_261(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ee' || c == 't' || c == '\u00c7' || c == '\u00e2') {
                field = EventKeyMapping.calcField_785(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ee' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 't' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c7' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventKeyMapping.calcMethod_785(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ef' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'x' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_316(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventKeyMapping.calcMethodHandle_261(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_332(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventKeyMapping.class, "calcObject_316", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

