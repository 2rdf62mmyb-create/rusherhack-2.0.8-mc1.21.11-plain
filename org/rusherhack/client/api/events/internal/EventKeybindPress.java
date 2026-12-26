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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.bind.key.GLFWKey;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.bind.key.MouseKey;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.internal.EventKeybindPress$Type;
import org.rusherhack.client.api.events.internal.EventRusherHack;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventKeybindPress
extends Event {
    private final EventKeybindPress$Type eventKeybindPressType;
    private final int intValue;
    private static final long longValue = VectorUtil.calcUtil3_2(-7747480134307863778L, 5086720331159098675L, MethodHandles.lookup().lookupClass()).calcLong_10(4590135764684L);
    private static final Object[] listOfObject = new Object[20];
    private static final String[] listOfString = new String[20];

    public EventKeybindPress(EventMouse$Key event) {
        long l = longValue ^ 0x8E5BB7B16E6L;
        EventKeybindPress eventKeybindPress = event2;
        Event event2 = event;
        event = eventKeybindPress;
        super(EventKeybindPress$Type.MOUSE, ((EventMouse$Key)event2).getButton());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean doesMatch(IKey object) {
        long l = longValue ^ 0x3A82FB471011L;
        String[] stringArray = EventRusherHack.getStringArray_2();
        EventKeybindPress eventKeybindPress = object2;
        Object object2 = object;
        object = eventKeybindPress;
        boolean bl = object2 instanceof GLFWKey;
        if (stringArray == null) {
            if (!bl) {
                return (3 ^ 3) != 0;
            }
            bl = object2 instanceof KeyboardKey;
        }
        if (stringArray == null) {
            if (bl) {
                Object object3 = object;
                if (stringArray == null) {
                    if (((EventKeybindPress)object3).eventKeybindPressType != EventKeybindPress$Type.KEYBOARD) return false;
                    object3 = object;
                }
                boolean bl2 = ((EventKeybindPress)object3).intValue;
                int n = ((KeyboardKey)object2).getKeyCode();
                if (stringArray != null) return bl2;
                if (bl2 != n) return false;
                return (4 ^ 5) != 0;
            }
            bl = object2 instanceof MouseKey;
        }
        if (stringArray != null) return bl;
        if (!bl) return false;
        Object object4 = object;
        if (stringArray == null) {
            if (((EventKeybindPress)object4).eventKeybindPressType != EventKeybindPress$Type.MOUSE) return false;
            object4 = object;
        }
        boolean bl3 = ((EventKeybindPress)object4).intValue;
        int n = ((GLFWKey)object2).getKeyCode();
        if (stringArray != null) return bl3;
        if (bl3 != n) return false;
        return (2 ^ 3) != 0;
    }

    public int getKeyCode() {
        long l = longValue ^ 0x746355A80654L;
        return this.intValue;
    }

    public EventKeybindPress$Type getType() {
        long l = longValue ^ 0x75919D5542FCL;
        return this.eventKeybindPressType;
    }

    public EventKeybindPress(EventKeybindPress$Type eventKeybindPress$Type, int n) {
        long l = longValue ^ 0x703457475557L;
        int n2 = n;
        EventKeybindPress eventKeybindPress = this;
        String[] stringArray = EventRusherHack.getStringArray_2();
        EventKeybindPress eventKeybindPress2 = eventKeybindPress;
        eventKeybindPress2.eventKeybindPressType = eventKeybindPress$Type;
        eventKeybindPress2.intValue = n2;
        String[] stringArray2 = stringArray;
        if (stringArray2 != null) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    public EventKeybindPress(EventKeyboard event) {
        long l = longValue ^ 0x57A515558605L;
        EventKeybindPress eventKeybindPress = event2;
        Event event2 = event;
        event = eventKeybindPress;
        super(EventKeybindPress$Type.KEYBOARD, ((EventKeyboard)event2).getKey());
    }

    static {
        EventKeybindPress.doVoid_29();
    }

    private static IdentifierException calcclass_151_14(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_29(long l, long l2) {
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
            case 0 -> 53;
            case 1 -> 14;
            case 2 -> 50;
            case 3 -> 47;
            case 4 -> 11;
            case 5 -> 44;
            case 6 -> 12;
            case 7 -> 48;
            case 8 -> 61;
            case 9 -> 32;
            case 10 -> 16;
            case 11 -> 15;
            case 12 -> 5;
            case 13 -> 42;
            case 14 -> 19;
            case 15 -> 33;
            case 16 -> 46;
            case 17 -> 43;
            case 18 -> 49;
            case 19 -> 17;
            case 20 -> 1;
            case 21 -> 38;
            case 22 -> 62;
            case 23 -> 58;
            case 24 -> 28;
            case 25 -> 56;
            case 26 -> 24;
            case 27 -> 6;
            case 28 -> 34;
            case 29 -> 29;
            case 30 -> 31;
            case 31 -> 23;
            case 32 -> 36;
            case 33 -> 8;
            case 34 -> 13;
            case 35 -> 3;
            case 36 -> 55;
            case 37 -> 18;
            case 38 -> 9;
            case 39 -> 0;
            case 40 -> 37;
            case 41 -> 59;
            case 42 -> 20;
            case 43 -> 22;
            case 44 -> 63;
            case 45 -> 40;
            case 46 -> 25;
            case 47 -> 52;
            case 48 -> 27;
            case 49 -> 41;
            case 50 -> 45;
            case 51 -> 54;
            case 52 -> 26;
            case 53 -> 60;
            case 54 -> 21;
            case 55 -> 57;
            case 56 -> 51;
            case 57 -> 39;
            case 58 -> 30;
            case 59 -> 35;
            case 60 -> 7;
            case 61 -> 4;
            case 62 -> 2;
            default -> 10;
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
        EventKeybindPress.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_29() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "94t4\u000fw%.vh\u0015c5-=y\u0011k3(g4\u001cr?hvl\u0018l\"5=s\u0013v34}{\u0011,\u00130vt\tI3?qs\u0013f\u00064vi\u000e&\u0002?c\u007f";
        objectArray[1] = "=?i>V=!%kbL)1& sH!7#z>E8;ckfA&&> yJ<7?`qHf\u0017;k~P\u000374lyJ,\u0002?kcW";
        objectArray[2] = Integer.TYPE;
        EventKeybindPress.listOfString[2] = "java/lang/Integer";
        objectArray[3] = "\u0005\u001ev3\u001a\"\u0005\u001eao\u0016-\u001fUaq\u00168\u0018$3(F";
        objectArray[4] = "(`6_t\u000e4z4\u0003n\u001a$y\u007f\u0012j\u0012\"|%_g\u000b.<4\u0007c\u00153a\u007f\u0018h\u000f\"`?\u0010jU\u0002d4\u001fr)2a9\u0014t3&q:";
        objectArray[5] = "hI4=\u0003>\u001di?2\u0012q`q,5\u001b8\b";
        objectArray[6] = "\u00168\u0003Uc\\\n\"\u0001\tyH\u001a!J\u0018}@\u001c$\u0010UpY\u0010d\u0006\u0012\u007fMW!\u0001\u0002?n5\f30tP";
        objectArray[7] = "\u00170\"\u0007wA\u000b* [mU\u001b)kJjF\u001dl6Lq@\u0011,\"\u0007VQ\f6,Gb";
        objectArray[8] = Boolean.TYPE;
        EventKeybindPress.listOfString[8] = "java/lang/Boolean";
        objectArray[9] = Void.TYPE;
        EventKeybindPress.listOfString[9] = "java/lang/Void";
        objectArray[10] = "hBuD/\u001bcMd\u000bN\u0015hF`Q";
        objectArray[11] = "ps\u001f!X\u0017)x\u001et=\u0577M#\u0019\u007f_\u0013?`X \u0006v";
        objectArray[12] = "D_\u0019]\te\u0012E\u0012;|Gpf&;Pb_[[^\u0006xT";
        objectArray[13] = "ghFLh\b`nVI\u0011\r^h\\\u0015(X%b^\u001e`dd2\u0007\u0017-\u001fn0\f_\u0011";
        objectArray[14] = "\u0018\u000eA\u007f\u0000>F\u0013_zy\u046c\"EE1\u0000<\\\u001eP D\u0000";
        objectArray[15] = "\u0016\bG\u000eZ$O\u0003F[?\u01a1+XAP] Y\u001b\u0000\u000f\u0004E\u0015\u001a@\n\u000e&\u001b]\u0005\u000f?";
        objectArray[16] = "\u0019>\u001b<\\:\u001e8\u000b9%\u03fd =\u0019$\u001f?\u0011y\n#F";
        objectArray[17] = "4C_}\u0005t3EOx|\u019d\r\u0010Gm\u001a(hF]f";
        objectArray[18] = "}\nT<O1+\u0010_Z<\u0019E\"a\u0013%\u0018\u0014\u0001D(\u0019dqW^#";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "\\\u0017~P-L\u001c\u0007qQ\u0011J\r\u0017Y@`n\u0007\u0007w-(]\u001aQs\u001clN\u001d\b\u001a";
    }

    private static Class calcClass_29(long l, long l2) {
        Class<?> clazz = null;
        int n = EventKeybindPress.calcInt_29(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventKeybindPress.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_87(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_88(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_89(long l, long l2) {
        int n = EventKeybindPress.calcInt_29(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventKeybindPress.calcClass_29(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventKeybindPress.calcClass_29(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventKeybindPress.calcField_87(clazz3, string2, clazz2)) != null) {
                    EventKeybindPress.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventKeybindPress.calcField_88(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventKeybindPress.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventKeybindPress.calcClass_29(752905941339021L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_87(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_88(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_89(long l, long l2) {
        int n = EventKeybindPress.calcInt_29(l, l2);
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
                clazz3 = EventKeybindPress.calcClass_29(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventKeybindPress.calcClass_29(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventKeybindPress.calcMethod_87(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventKeybindPress.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventKeybindPress.calcClass_29(752905941339021L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventKeybindPress.calcMethod_88(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventKeybindPress.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventKeybindPress.calcClass_29(752905941339021L, 0L);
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

    private static MethodHandle calcMethodHandle_29(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'c' || c == '\u00fa' || c == '\u00c8' || c == 'l') {
                field = EventKeybindPress.calcField_89(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'c' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fa' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c8' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventKeybindPress.calcMethod_89(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'o' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'D' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_34(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventKeybindPress.calcMethodHandle_29(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_34(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventKeybindPress.class, "calcObject_34", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

