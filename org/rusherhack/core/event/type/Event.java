/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.event.type;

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
import org.rusherhack.core.event.stage.IStageable;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class Event
implements IStageable {
    private Stage stage;
    private static Setting[] listOfSetting;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public void setStage(Stage object) {
        long l = longValue ^ 0x77A250BC451DL;
        Event event = object2;
        Object object2 = object;
        object = event;
        ((Event)object).stage = object2;
    }

    public Event(Stage object) {
        long l = longValue ^ 0x16CC023BB375L;
        Event event = object2;
        Object object2 = object;
        object = event;
        ((Event)object).stage = object2;
    }

    public Stage getPreferredStage() {
        long l = longValue ^ 0x8FC280F63FFL;
        return Stage.ON;
    }

    @Override
    public Stage getStage() {
        long l = longValue ^ 0x6F752AD2D01L;
        return this.stage;
    }

    public Event() {
        long l = longValue ^ 0xE2B993AEAEDL;
        this.stage = Stage.ON;
    }

    public static void setSettingArray_32(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_31() {
        return listOfSetting;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(8304571985357312960L, 7199636018695195820L, MethodHandles.lookup().lookupClass()).calcLong_10(224913826296090L);
        long l = longValue ^ 0x1DDF19B4895AL;
        listOfObject = new Object[10];
        listOfString = new String[10];
        Event.doVoid_1175();
        if (Event.getSettingArray_31() == null) {
            Event.setSettingArray_32(new Setting[2]);
        }
    }

    private static int calcInt_1466(long l, long l2) {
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
            case 0 -> 27;
            case 1 -> 22;
            case 2 -> 16;
            case 3 -> 44;
            case 4 -> 10;
            case 5 -> 63;
            case 6 -> 46;
            case 7 -> 9;
            case 8 -> 5;
            case 9 -> 13;
            case 10 -> 50;
            case 11 -> 52;
            case 12 -> 29;
            case 13 -> 43;
            case 14 -> 35;
            case 15 -> 53;
            case 16 -> 32;
            case 17 -> 36;
            case 18 -> 12;
            case 19 -> 14;
            case 20 -> 0;
            case 21 -> 45;
            case 22 -> 54;
            case 23 -> 62;
            case 24 -> 28;
            case 25 -> 42;
            case 26 -> 57;
            case 27 -> 40;
            case 28 -> 15;
            case 29 -> 23;
            case 30 -> 20;
            case 31 -> 21;
            case 32 -> 18;
            case 33 -> 24;
            case 34 -> 47;
            case 35 -> 39;
            case 36 -> 11;
            case 37 -> 51;
            case 38 -> 49;
            case 39 -> 26;
            case 40 -> 8;
            case 41 -> 2;
            case 42 -> 48;
            case 43 -> 25;
            case 44 -> 31;
            case 45 -> 41;
            case 46 -> 60;
            case 47 -> 59;
            case 48 -> 17;
            case 49 -> 34;
            case 50 -> 33;
            case 51 -> 7;
            case 52 -> 3;
            case 53 -> 38;
            case 54 -> 37;
            case 55 -> 6;
            case 56 -> 61;
            case 57 -> 1;
            case 58 -> 19;
            case 59 -> 30;
            case 60 -> 58;
            case 61 -> 4;
            case 62 -> 55;
            default -> 56;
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
        Event.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1175() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "J-=@\u0001\u0015V7?\u001c\u001b\u0001F4t\r\u001c\u0012@q?\u0018\u0016\u000eQq.\u0017\u0003\u0005\u000b\u001a,\u000b\u001d\u0014";
        objectArray[1] = "\r\u0006\u001eh\u0016e$?\u0002r\u00149>+\u0012q_(98\u00144\u0002.\">\u0018t\u0016e\u0005/\u0005n\u0018%1q";
        objectArray[2] = "/@L\\me\u0006yPFo9\u001cm@E$(\u001b~F\u0000y.\u0000xJ@me'iWZc%\u00137";
        objectArray[3] = Void.TYPE;
        Event.listOfString[3] = "java/lang/Void";
        objectArray[4] = "6\u0015ZpD2*\u000fX,^&:\f\u0013=Y5<IX(S)-IN*W <In*W <";
        objectArray[5] = "b\u0016rSx\u000bi\u0019c\u001c\u0019\u0005b\u0012gF";
        objectArray[6] = "!8]!`}\u007f4\u0015\u0011\u0211\u0007%9_+?d`#\u001c(X";
        objectArray[7] = "\u0002\u0000h~2\u0005\\\f N\u0557\u007f\u0006\u0001jtm\u001cC\u001b)w\nE\u0004\\j54\u0000B\u0005(N";
        objectArray[8] = "\u0002Hw\u0000n#\\D?0\u022aY\u0005Q9S* G\u001e;\u000f";
        Object[] objectArray2 = objectArray;
        objectArray[9] = "\u0011\u000f\tyBQS@\u000b%>omp\re\u0000KW\tO*\u0002\u0017";
    }

    private static Class calcClass_1056(long l, long l2) {
        Class<?> clazz = null;
        int n = Event.calcInt_1466(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Event.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3168(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3169(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3170(long l, long l2) {
        int n = Event.calcInt_1466(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Event.calcClass_1056(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Event.calcClass_1056(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Event.calcField_3168(clazz3, string2, clazz2)) != null) {
                    Event.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Event.calcField_3169(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Event.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Event.calcClass_1056(418814125798908L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3168(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3169(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3170(long l, long l2) {
        int n = Event.calcInt_1466(l, l2);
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
                clazz3 = Event.calcClass_1056(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Event.calcClass_1056(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Event.calcMethod_3168(clazz, string, clazz2, n2, classArray2)) != null) {
                        Event.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Event.calcClass_1056(418814125798908L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Event.calcMethod_3169(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Event.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Event.calcClass_1056(418814125798908L, 0L);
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

    private static MethodHandle calcMethodHandle_1056(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d8' || c == '\u00d3' || c == 'I' || c == 'i') {
                field = Event.calcField_3170(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'I' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Event.calcMethod_3170(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'U' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1479(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Event.calcMethodHandle_1056(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1685(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Event.class, "calcObject_1479", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

