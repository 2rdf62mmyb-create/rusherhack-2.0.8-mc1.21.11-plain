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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventPlayer
extends Event {
    private final Player Player;
    private static Setting[] listOfSetting;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public Player getclass_1657() {
        long l = longValue ^ 0x589DD6BFE18DL;
        EventPlayer eventPlayer = this;
        return eventPlayer.Player;
    }

    public EventPlayer(Player object) {
        EventPlayer eventPlayer = eventPlayer2;
        EventPlayer eventPlayer2 = object;
        object = eventPlayer;
        object.Player = eventPlayer2;
    }

    public int getInt_32() {
        long l = longValue ^ 0x78EE55D4C720L;
        EventPlayer eventPlayer = this;
        Player class_16572 = eventPlayer.Player;
        return ((Entity)class_16572).method_5628();
    }

    public static void setSettingArray_14(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_14() {
        return listOfSetting;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(974916827812540480L, -2778470279239551051L, MethodHandles.lookup().lookupClass()).calcLong_10(19870010877969L);
        long l = longValue ^ 0x1E859D74AA45L;
        listOfObject = new Object[11];
        listOfString = new String[11];
        EventPlayer.doVoid_248();
        if (EventPlayer.getSettingArray_14() == null) {
            EventPlayer.setSettingArray_14(new Setting[5]);
        }
    }

    private static int calcInt_269(long l, long l2) {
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
            case 0 -> 18;
            case 1 -> 9;
            case 2 -> 38;
            case 3 -> 15;
            case 4 -> 60;
            case 5 -> 6;
            case 6 -> 11;
            case 7 -> 26;
            case 8 -> 7;
            case 9 -> 58;
            case 10 -> 43;
            case 11 -> 50;
            case 12 -> 63;
            case 13 -> 22;
            case 14 -> 12;
            case 15 -> 25;
            case 16 -> 44;
            case 17 -> 33;
            case 18 -> 35;
            case 19 -> 30;
            case 20 -> 37;
            case 21 -> 62;
            case 22 -> 16;
            case 23 -> 1;
            case 24 -> 17;
            case 25 -> 48;
            case 26 -> 42;
            case 27 -> 51;
            case 28 -> 27;
            case 29 -> 29;
            case 30 -> 61;
            case 31 -> 14;
            case 32 -> 49;
            case 33 -> 47;
            case 34 -> 23;
            case 35 -> 53;
            case 36 -> 34;
            case 37 -> 39;
            case 38 -> 52;
            case 39 -> 40;
            case 40 -> 21;
            case 41 -> 4;
            case 42 -> 24;
            case 43 -> 5;
            case 44 -> 28;
            case 45 -> 46;
            case 46 -> 20;
            case 47 -> 19;
            case 48 -> 3;
            case 49 -> 8;
            case 50 -> 10;
            case 51 -> 56;
            case 52 -> 2;
            case 53 -> 54;
            case 54 -> 32;
            case 55 -> 0;
            case 56 -> 31;
            case 57 -> 59;
            case 58 -> 36;
            case 59 -> 57;
            case 60 -> 45;
            case 61 -> 41;
            case 62 -> 55;
            default -> 13;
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
        EventPlayer.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_248() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "K\u007f\u0005v\"yWe\u0007*8mGfL;<eAc\u0016v9aTaL=&iJy\u0011v7mIhL\u0166";
        objectArray[1] = "\u00147)\u0000n*\u00147>\\b%\u000e|>Bb0\t\rl\u00186t";
        objectArray[2] = Integer.TYPE;
        EventPlayer.listOfString[2] = "java/lang/Integer";
        objectArray[3] = "0\u00111MR\f\u0019(-WPP\u0003<=T\u001bA\u0004/;\u0011FG\u001f)7QR\f88*K\\L\ff";
        objectArray[4] = Void.TYPE;
        EventPlayer.listOfString[4] = "java/lang/Void";
        objectArray[5] = "~B\u0017x\u001c&W{\u000bb\u001ezMo\u001baUkJ|\u001d$\bmQz\u0011d\u001c&vk\f~\u0012fB5";
        objectArray[6] = "\u0000GRndt\u000bHC!\u0005z\u0000CG{";
        objectArray[7] = "*\u001cp6f\b#\u000b4R\u03e29r\u001f<jkE/\t?<\r\u0002pT?+fWp\u00020R";
        objectArray[8] = "\u007f*+R@\u0000v=o6\u01901')g\u000eMMz?dX+";
        objectArray[9] = "\u000f{\u007f^%\u0017\u0006l;:\u04a6&U62\u0003qH]y0K";
        Object[] objectArray2 = objectArray;
        objectArray[10] = ":C\u0014Y3'2\f\u0016\u0011\f,n\u0000\u0004\u0007`\u001e>B^P\fp\u007f\u0007\u0014\u001di$q\u0017\u0004`";
    }

    private static Class calcClass_238(long l, long l2) {
        Class<?> clazz = null;
        int n = EventPlayer.calcInt_269(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventPlayer.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_714(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_715(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_716(long l, long l2) {
        int n = EventPlayer.calcInt_269(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventPlayer.calcClass_238(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventPlayer.calcClass_238(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventPlayer.calcField_714(clazz3, string2, clazz2)) != null) {
                    EventPlayer.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventPlayer.calcField_715(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventPlayer.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventPlayer.calcClass_238(466278419132720L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_714(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_715(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_716(long l, long l2) {
        int n = EventPlayer.calcInt_269(l, l2);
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
                clazz3 = EventPlayer.calcClass_238(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventPlayer.calcClass_238(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventPlayer.calcMethod_714(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventPlayer.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventPlayer.calcClass_238(466278419132720L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventPlayer.calcMethod_715(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventPlayer.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventPlayer.calcClass_238(466278419132720L, 0L);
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

    private static MethodHandle calcMethodHandle_238(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e9' || c == '\u00e5' || c == 'T' || c == '\u00e8') {
                field = EventPlayer.calcField_716(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventPlayer.calcMethod_716(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_293(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventPlayer.calcMethodHandle_238(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_309(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventPlayer.class, "calcObject_293", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

