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
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventServerAddressServerData
extends Event {
    private final ServerAddress ServerAddress;
    private final ServerData ServerData;
    private static boolean boolValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public ServerData getclass_642() {
        long l = longValue ^ 0x5E2ECA76D636L;
        return this.ServerData;
    }

    public EventServerAddressServerData(ServerAddress class_6392, ServerData object) {
        long l = longValue ^ 0x14392A6E6AAFL;
        EventServerAddressServerData eventServerAddressServerData = eventServerAddressServerData2;
        EventServerAddressServerData eventServerAddressServerData2 = object;
        object = eventServerAddressServerData;
        boolean bl = EventServerAddressServerData.isEnabled_369();
        Object object2 = object;
        object2.ServerAddress = class_6392;
        object2.ServerData = eventServerAddressServerData2;
        boolean bl2 = bl;
        if (!bl2) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public ServerAddress getclass_639() {
        long l = longValue ^ 0x1E51B884635FL;
        return this.ServerAddress;
    }

    public static void setBool_12(boolean bl) {
        boolValue = bl;
    }

    public static boolean isEnabled_369() {
        return boolValue;
    }

    public static boolean isEnabled_370() {
        boolean bl = EventServerAddressServerData.isEnabled_369();
        return !bl;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(5070865201523864786L, 234774408726905813L, MethodHandles.lookup().lookupClass()).calcLong_10(83155234988451L);
        long l = longValue ^ 0x47B4BBE3A100L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        EventServerAddressServerData.doVoid_264();
        if (EventServerAddressServerData.isEnabled_370()) {
            EventServerAddressServerData.setBool_12(true);
        }
    }

    private static IdentifierException calcclass_151_135(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_285(long l, long l2) {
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
            case 0 -> 3;
            case 1 -> 4;
            case 2 -> 8;
            case 3 -> 9;
            case 4 -> 7;
            case 5 -> 51;
            case 6 -> 45;
            case 7 -> 46;
            case 8 -> 21;
            case 9 -> 14;
            case 10 -> 33;
            case 11 -> 20;
            case 12 -> 56;
            case 13 -> 36;
            case 14 -> 5;
            case 15 -> 19;
            case 16 -> 27;
            case 17 -> 11;
            case 18 -> 10;
            case 19 -> 6;
            case 20 -> 61;
            case 21 -> 60;
            case 22 -> 48;
            case 23 -> 29;
            case 24 -> 42;
            case 25 -> 28;
            case 26 -> 23;
            case 27 -> 39;
            case 28 -> 43;
            case 29 -> 24;
            case 30 -> 32;
            case 31 -> 62;
            case 32 -> 34;
            case 33 -> 0;
            case 34 -> 1;
            case 35 -> 30;
            case 36 -> 18;
            case 37 -> 26;
            case 38 -> 22;
            case 39 -> 37;
            case 40 -> 54;
            case 41 -> 52;
            case 42 -> 58;
            case 43 -> 47;
            case 44 -> 25;
            case 45 -> 2;
            case 46 -> 63;
            case 47 -> 40;
            case 48 -> 16;
            case 49 -> 49;
            case 50 -> 17;
            case 51 -> 12;
            case 52 -> 44;
            case 53 -> 59;
            case 54 -> 53;
            case 55 -> 41;
            case 56 -> 31;
            case 57 -> 35;
            case 58 -> 38;
            case 59 -> 50;
            case 60 -> 13;
            case 61 -> 55;
            case 62 -> 15;
            default -> 57;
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
        EventServerAddressServerData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_264() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "X\u0012#\u0012q\u007fD\b!NkkT\u000bj_ocR\u000e0\u0012jgG\fjYuoY\u00147\u0012dkZ\u0005j\u03de";
        objectArray[1] = "\u0006Gnq%g\u0006Gy-)h\u001c\fy3)}\u001b},lq";
        objectArray[2] = "M4\u001fKUgQ.\u001d\u0017OsA-V\u0006H`Gh\u000b\u0000SfK(\u001fKtwV2\u0011\u000b@";
        objectArray[3] = Boolean.TYPE;
        EventServerAddressServerData.listOfString[3] = "java/lang/Boolean";
        objectArray[4] = Void.TYPE;
        EventServerAddressServerData.listOfString[4] = "java/lang/Void";
        objectArray[5] = "R~a>7^R~vb;QH5v|;DOD$%k";
        objectArray[6] = "!\u0001\u000e&\u001a\u007f!\u0001\u0019z\u0016p;J\u0019d\u0016e<;L<E";
        objectArray[7] = "\u0018\u007f1c0h\u0013p ,Qf\u0018{$v";
        objectArray[8] = "]\"\u0018K<\u000e\u001e|\u001d)\u01a9lZ#\u0019E:T\u0012q\u0013KXW^'\u001b\u0011h\u0002\u0004r\u0006)";
        objectArray[9] = "(fS\u0015uYc?S\u0002\u000e\u0182\u0011>V\u0017b\u0004)v\u0004\u001dlf*:R\u00156V\u007f`\u0007\b\u000e";
        objectArray[10] = "\fgU9rDG>U.\t\u03a05?P;e\u0019\rw\u00021k{";
        objectArray[11] = "\u0000\u001e$|yTC@!\u001e\u051a6\u0001\b/wxJP\n0y";
        objectArray[12] = "jdBm]U):G\u000f\u05217meCc[\u000f%7Im9";
        objectArray[13] = "GBrZE\u001c\u0004\u001cw8H~F\u00171WFG\u0018_3^!B@\u0015f_\u0018\u001c\b\u0017o8";
        objectArray[14] = "6\u0016\"m\u0015\u0015uH'\u000f\u0119wu\u001fan\u000f\t;\u0010+";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\b\u001bFX\u001fCKEC:\u026a!\u000f\u001aGV\u0019\u0019GHMX{";
    }

    private static Class calcClass_254(long l, long l2) {
        Class<?> clazz = null;
        int n = EventServerAddressServerData.calcInt_285(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventServerAddressServerData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_762(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_763(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_764(long l, long l2) {
        int n = EventServerAddressServerData.calcInt_285(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventServerAddressServerData.calcClass_254(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventServerAddressServerData.calcClass_254(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventServerAddressServerData.calcField_762(clazz3, string2, clazz2)) != null) {
                    EventServerAddressServerData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventServerAddressServerData.calcField_763(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventServerAddressServerData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventServerAddressServerData.calcClass_254(554200480372371L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_762(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_763(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_764(long l, long l2) {
        int n = EventServerAddressServerData.calcInt_285(l, l2);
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
                clazz3 = EventServerAddressServerData.calcClass_254(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventServerAddressServerData.calcClass_254(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventServerAddressServerData.calcMethod_762(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventServerAddressServerData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventServerAddressServerData.calcClass_254(554200480372371L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventServerAddressServerData.calcMethod_763(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventServerAddressServerData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventServerAddressServerData.calcClass_254(554200480372371L, 0L);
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

    private static MethodHandle calcMethodHandle_254(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f3' || c == 'f' || c == '\u00fc' || c == 'I') {
                field = EventServerAddressServerData.calcField_764(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'f' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventServerAddressServerData.calcMethod_764(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_309(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventServerAddressServerData.calcMethodHandle_254(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_325(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventServerAddressServerData.class, "calcObject_309", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

