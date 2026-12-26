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
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public abstract class EventScreen
extends Event {
    private final Screen Screen;
    private static String string;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public Screen getScreen() {
        long l = longValue ^ 0x4782266B0E6CL;
        return this.Screen;
    }

    public EventScreen(Screen object) {
        EventScreen eventScreen = eventScreen2;
        EventScreen eventScreen2 = object;
        object = eventScreen;
        object.Screen = eventScreen2;
    }

    public static void setString(String string) {
        EventScreen.string = string;
    }

    public static String getString() {
        return string;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-3167777999560173071L, 1461517825959433245L, MethodHandles.lookup().lookupClass()).calcLong_10(172650004028254L);
        long l = longValue ^ 0x58DBBA4ABF85L;
        listOfObject = new Object[8];
        listOfString = new String[8];
        EventScreen.doVoid_24();
        if (EventScreen.getString() != null) {
            EventScreen.setString("Gme8mc");
        }
    }

    private static int calcInt_24(long l, long l2) {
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
            case 0 -> 45;
            case 1 -> 44;
            case 2 -> 22;
            case 3 -> 55;
            case 4 -> 13;
            case 5 -> 58;
            case 6 -> 49;
            case 7 -> 57;
            case 8 -> 24;
            case 9 -> 62;
            case 10 -> 47;
            case 11 -> 46;
            case 12 -> 14;
            case 13 -> 32;
            case 14 -> 52;
            case 15 -> 5;
            case 16 -> 25;
            case 17 -> 48;
            case 18 -> 26;
            case 19 -> 9;
            case 20 -> 39;
            case 21 -> 54;
            case 22 -> 37;
            case 23 -> 40;
            case 24 -> 3;
            case 25 -> 50;
            case 26 -> 35;
            case 27 -> 53;
            case 28 -> 51;
            case 29 -> 31;
            case 30 -> 21;
            case 31 -> 12;
            case 32 -> 4;
            case 33 -> 60;
            case 34 -> 16;
            case 35 -> 19;
            case 36 -> 15;
            case 37 -> 27;
            case 38 -> 30;
            case 39 -> 42;
            case 40 -> 41;
            case 41 -> 23;
            case 42 -> 61;
            case 43 -> 33;
            case 44 -> 20;
            case 45 -> 8;
            case 46 -> 18;
            case 47 -> 34;
            case 48 -> 36;
            case 49 -> 38;
            case 50 -> 6;
            case 51 -> 63;
            case 52 -> 11;
            case 53 -> 59;
            case 54 -> 56;
            case 55 -> 2;
            case 56 -> 43;
            case 57 -> 0;
            case 58 -> 29;
            case 59 -> 10;
            case 60 -> 7;
            case 61 -> 17;
            case 62 -> 1;
            default -> 28;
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
        EventScreen.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_24() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "3\u0010{\\D\\/\ny\u0000^H?\t2\u0011Z@9\fh\\WY5Ly\u0004SG(\u00112\u0011Z@9\fh\\EJ.\u0007y\u001c\u0018l*\u0007r\u0006eJ.\u0007y\u001c";
        objectArray[1] = ")\u0002$!k&)\u00023}g)3I3cg<48d<1";
        objectArray[2] = "\r\u0000s`zy\u0006\u000fb/\u0007a\u0015\bkf";
        objectArray[3] = Void.TYPE;
        EventScreen.listOfString[3] = "java/lang/Void";
        objectArray[4] = "\u001bE\txIf\u0010J\u00187(h\u001bA\u001cm";
        objectArray[5] = "k[ 1I+=\u0000y\f\u043a\u001anS)fX{0F:e";
        objectArray[6] = "!:9J^6wa`w\u03cd\u0007$*d\r\u00147$;%\u001b/=y!$\u000fAbp :w";
        Object[] objectArray2 = objectArray;
        objectArray[7] = "i0Z\u0010[}?k\u0003-\u03dbLl \u0007W\u0011|l1FA*";
    }

    private static Class calcClass_24(long l, long l2) {
        Class<?> clazz = null;
        int n = EventScreen.calcInt_24(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventScreen.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_72(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_73(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_74(long l, long l2) {
        int n = EventScreen.calcInt_24(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventScreen.calcClass_24(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventScreen.calcClass_24(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventScreen.calcField_72(clazz3, string2, clazz2)) != null) {
                    EventScreen.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventScreen.calcField_73(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventScreen.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventScreen.calcClass_24(344342668725694L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_72(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_73(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_74(long l, long l2) {
        int n = EventScreen.calcInt_24(l, l2);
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
                clazz3 = EventScreen.calcClass_24(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventScreen.calcClass_24(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventScreen.calcMethod_72(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventScreen.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventScreen.calcClass_24(344342668725694L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventScreen.calcMethod_73(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventScreen.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventScreen.calcClass_24(344342668725694L, 0L);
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

    private static MethodHandle calcMethodHandle_24(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c6' || c == 'F' || c == '\u00c9' || c == '\u00da') {
                field = EventScreen.calcField_74(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'F' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventScreen.calcMethod_74(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 's' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_29(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventScreen.calcMethodHandle_24(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_29(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventScreen.class, "calcObject_29", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

