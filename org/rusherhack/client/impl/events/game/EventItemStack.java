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
import java.util.List;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventNativeImage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventItemStack
extends Event {
    private final List<Component> list;
    private final ItemStack ItemStack;
    private static final long longValue = VectorUtil.calcUtil3_2(7064140832164643444L, 430274944118792549L, MethodHandles.lookup().lookupClass()).calcLong_10(152729370827908L);
    private static final Object[] listOfObject = new Object[16];
    private static final String[] listOfString = new String[16];

    public ItemStack getclass_1799() {
        long l = longValue ^ 0x5C12A74C8A38L;
        EventItemStack eventItemStack = this;
        return eventItemStack.ItemStack;
    }

    public List<Component> getList() {
        long l = longValue ^ 0x890159639CBL;
        return this.list;
    }

    public EventItemStack(ItemStack class_17992, List<Component> object) {
        long l = longValue ^ 0x2876AA323C8DL;
        EventItemStack eventItemStack = object2;
        Object object2 = object;
        Object object3 = object = eventItemStack;
        ((Event)object)();
        ((EventItemStack)object3).ItemStack = class_17992;
        ((EventItemStack)object3).list = object2;
        Setting[] settingArray = EventNativeImage.getSettingArray_15();
        if (settingArray != null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    static {
        EventItemStack.doVoid_268();
    }

    private static IdentifierException calcclass_151_137(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_289(long l, long l2) {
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
            case 0 -> 55;
            case 1 -> 59;
            case 2 -> 26;
            case 3 -> 8;
            case 4 -> 10;
            case 5 -> 19;
            case 6 -> 1;
            case 7 -> 37;
            case 8 -> 15;
            case 9 -> 22;
            case 10 -> 49;
            case 11 -> 6;
            case 12 -> 28;
            case 13 -> 57;
            case 14 -> 44;
            case 15 -> 50;
            case 16 -> 51;
            case 17 -> 41;
            case 18 -> 31;
            case 19 -> 12;
            case 20 -> 21;
            case 21 -> 32;
            case 22 -> 29;
            case 23 -> 9;
            case 24 -> 39;
            case 25 -> 0;
            case 26 -> 40;
            case 27 -> 61;
            case 28 -> 48;
            case 29 -> 3;
            case 30 -> 17;
            case 31 -> 56;
            case 32 -> 36;
            case 33 -> 16;
            case 34 -> 24;
            case 35 -> 43;
            case 36 -> 34;
            case 37 -> 20;
            case 38 -> 42;
            case 39 -> 30;
            case 40 -> 46;
            case 41 -> 53;
            case 42 -> 7;
            case 43 -> 58;
            case 44 -> 54;
            case 45 -> 14;
            case 46 -> 27;
            case 47 -> 47;
            case 48 -> 38;
            case 49 -> 13;
            case 50 -> 4;
            case 51 -> 35;
            case 52 -> 33;
            case 53 -> 23;
            case 54 -> 60;
            case 55 -> 63;
            case 56 -> 2;
            case 57 -> 25;
            case 58 -> 62;
            case 59 -> 52;
            case 60 -> 45;
            case 61 -> 5;
            case 62 -> 18;
            default -> 11;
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
        EventItemStack.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_268() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "RX}lZNNB\u007f0@Z^A4!DRXDnlAVMF4'^^S^ilOZPO4\u0437";
        objectArray[1] = "bM\u0013QNv|E\t\u001e,j{X";
        objectArray[2] = "6ovB\u000bD6oa\u001e\u0007K,$a\u0000\u0007^+U3[_\u0014";
        objectArray[3] = "uq9c{\u0010ik;?a\u0004yhp.f\u0017\u007f--(}\u0011sm9cZ\u0000nw7#n";
        objectArray[4] = Boolean.TYPE;
        EventItemStack.listOfString[4] = "java/lang/Boolean";
        objectArray[5] = "pD\u000ev&>l^\f*<*|]G;8\"zX\u001dv=&oZG=\".qB\u001av3*rSG\u0439";
        objectArray[6] = ";K\u0016\u001e\u001e0\u0012r\n\u0004\u001cl\bf\u001a\u0007W}\u000fu\u001cB\n{\u0014s\u0010\u0002\u001e03b\r\u0018\u0010p\u0007<";
        objectArray[7] = "\">\u0003c\u0007p\">\u0014?\u000b\u007f8u\u0014!\u000bj?\u0004Fx[";
        objectArray[8] = Void.TYPE;
        EventItemStack.listOfString[8] = "java/lang/Void";
        objectArray[9] = "!\n97{Q*\u0005(x\u001a_!\u000e,\"";
        objectArray[10] = "s\"e'\u0015\u00041n0&m\u019fI)8`\r\u0001),&fV{tb8x\u0006\n8i4km";
        objectArray[11] = "[\u0012R\u007f\u001e\u0010\u0001\u001dG\u001c\u014cu^UYfF\r^\u0015Z~";
        objectArray[12] = "\r\u001bS=5`OW\u0006<M\u03c47\u0010\u000ez-eW\u0015\u0010|v\u001f";
        objectArray[13] = "^L\u00049P\u007fXD\u000bl7\u00dfe\u0016P0\u000bg\\\u0013\u0011e^\u0018";
        objectArray[14] = "\u0004\u0010@\u001cr\n^\u001fU\u007fzo\u0005\u0015@@w\u001f@\u0015\u001c\u0004\u0013R\u0003K\u001a\u001bc\u0017\u0003\u0017^\u007f";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "!0\nlb~{?\u001f\u000f\u0413\u001bm>\u0003p8t~t\t";
    }

    private static Class calcClass_258(long l, long l2) {
        Class<?> clazz = null;
        int n = EventItemStack.calcInt_289(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventItemStack.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_774(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_775(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_776(long l, long l2) {
        int n = EventItemStack.calcInt_289(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventItemStack.calcClass_258(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventItemStack.calcClass_258(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventItemStack.calcField_774(clazz3, string2, clazz2)) != null) {
                    EventItemStack.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventItemStack.calcField_775(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventItemStack.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventItemStack.calcClass_258(690329017746157L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_774(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_775(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_776(long l, long l2) {
        int n = EventItemStack.calcInt_289(l, l2);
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
                clazz3 = EventItemStack.calcClass_258(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventItemStack.calcClass_258(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventItemStack.calcMethod_774(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventItemStack.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventItemStack.calcClass_258(690329017746157L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventItemStack.calcMethod_775(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventItemStack.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventItemStack.calcClass_258(690329017746157L, 0L);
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

    private static MethodHandle calcMethodHandle_258(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ec' || c == 'J' || c == '\u00f1' || c == 'I') {
                field = EventItemStack.calcField_776(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ec' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'J' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventItemStack.calcMethod_776(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_313(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventItemStack.calcMethodHandle_258(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_329(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventItemStack.class, "calcObject_313", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

