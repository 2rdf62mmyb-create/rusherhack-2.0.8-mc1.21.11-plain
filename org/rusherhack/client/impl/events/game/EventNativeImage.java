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
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventNativeImage
extends EventCancellable {
    private final NativeImage NativeImage;
    private static Setting[] listOfSetting;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public EventNativeImage(NativeImage object) {
        block0: {
            long l = longValue ^ 0x745021D4D3EDL;
            EventNativeImage eventNativeImage = eventNativeImage2;
            EventNativeImage eventNativeImage2 = object;
            object = eventNativeImage;
            Setting[] settingArray = EventNativeImage.getSettingArray_15();
            object.NativeImage = eventNativeImage2;
            Setting[] settingArray2 = settingArray;
            if (Setting.isEnabled_2550()) break block0;
            EventNativeImage.setSettingArray_15(new Setting[2]);
        }
    }

    public NativeImage getclass_1011() {
        long l = longValue ^ 0x52F94CA24A60L;
        return this.NativeImage;
    }

    public static void setSettingArray_15(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_15() {
        return listOfSetting;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-6279446675802614934L, -4469713802771632388L, MethodHandles.lookup().lookupClass()).calcLong_10(190576106638506L);
        long l = longValue ^ 0x5E3E124BFD4EL;
        listOfObject = new Object[14];
        listOfString = new String[14];
        EventNativeImage.doVoid_267();
        if (EventNativeImage.getSettingArray_15() != null) {
            EventNativeImage.setSettingArray_15(new Setting[5]);
        }
    }

    private static IdentifierException calcclass_151_136(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_288(long l, long l2) {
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
            case 1 -> 42;
            case 2 -> 35;
            case 3 -> 34;
            case 4 -> 7;
            case 5 -> 43;
            case 6 -> 61;
            case 7 -> 19;
            case 8 -> 23;
            case 9 -> 33;
            case 10 -> 8;
            case 11 -> 39;
            case 12 -> 26;
            case 13 -> 36;
            case 14 -> 11;
            case 15 -> 24;
            case 16 -> 46;
            case 17 -> 17;
            case 18 -> 52;
            case 19 -> 32;
            case 20 -> 2;
            case 21 -> 62;
            case 22 -> 38;
            case 23 -> 59;
            case 24 -> 1;
            case 25 -> 27;
            case 26 -> 55;
            case 27 -> 47;
            case 28 -> 49;
            case 29 -> 57;
            case 30 -> 22;
            case 31 -> 31;
            case 32 -> 3;
            case 33 -> 40;
            case 34 -> 58;
            case 35 -> 14;
            case 36 -> 5;
            case 37 -> 44;
            case 38 -> 51;
            case 39 -> 30;
            case 40 -> 63;
            case 41 -> 48;
            case 42 -> 6;
            case 43 -> 10;
            case 44 -> 60;
            case 45 -> 56;
            case 46 -> 9;
            case 47 -> 54;
            case 48 -> 28;
            case 49 -> 16;
            case 50 -> 41;
            case 51 -> 12;
            case 52 -> 37;
            case 53 -> 50;
            case 54 -> 29;
            case 55 -> 25;
            case 56 -> 45;
            case 57 -> 0;
            case 58 -> 53;
            case 59 -> 20;
            case 60 -> 15;
            case 61 -> 4;
            case 62 -> 13;
            default -> 21;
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
        EventNativeImage.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_267() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "s\n4BGQo\u00106\u001e]E\u007f\u0013}\u000fYMy\u0016'B\\Il\u0014}\tCAr\f BREq\u001d}\u040d";
        objectArray[1] = "u,2%7bu,%y;mog%g;xh\u0016w;k:";
        objectArray[2] = "1?+ey`\u0018\u00067\u007f{<\u0002\u0012'|0-\u0005\u0001!9m+\u001e\u0007-yy`9\u00160cw \rH";
        objectArray[3] = ":\bRLwA\u00131NVu\u001d\t%^U>\f\u000e6X\u0010c\n\u00150TPwA2!IJy\u0001\u0006\u007f";
        objectArray[4] = Void.TYPE;
        EventNativeImage.listOfString[4] = "java/lang/Void";
        objectArray[5] = "\u007f.\\oJ[c4^3POs7\u0015\"W\\urH$LZy2\\okKd(R/_";
        objectArray[6] = Boolean.TYPE;
        EventNativeImage.listOfString[6] = "java/lang/Boolean";
        objectArray[7] = "h\u0014Q,c4h\u0014Fpo;r_Fno.u.\u00147?";
        objectArray[8] = "}e-\u0016KXvj<Y*V}a8\u0003";
        objectArray[9] = "X5_Q_IA>\u001d.\u00e6,\u0003d\u0002\u0013YLW \\O";
        objectArray[10] = "&LB+\r;?G\u0000T\u0018^y\u0019\u0011k\u0000d8G@9qc}LB%K\"#\u001d\u0010T";
        objectArray[11] = "DhC!?%]c\u0001^\u01c4@\u001ceE%)1\u0019:FaC{K>\u0012?:)@y\u0000^";
        objectArray[12] = "cCf1d\u001c6\\~:\u0001\u03f9X\u0004jix@aW>oz\"";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "e9h\u0007w\u001a|2*x\u00cc\u007f=4n\u0003a\u000e8kmG\u000b";
    }

    private static Class calcClass_257(long l, long l2) {
        Class<?> clazz = null;
        int n = EventNativeImage.calcInt_288(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventNativeImage.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_771(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_772(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_773(long l, long l2) {
        int n = EventNativeImage.calcInt_288(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventNativeImage.calcClass_257(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventNativeImage.calcClass_257(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventNativeImage.calcField_771(clazz3, string2, clazz2)) != null) {
                    EventNativeImage.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventNativeImage.calcField_772(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventNativeImage.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventNativeImage.calcClass_257(604466709922645L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_771(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_772(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_773(long l, long l2) {
        int n = EventNativeImage.calcInt_288(l, l2);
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
                clazz3 = EventNativeImage.calcClass_257(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventNativeImage.calcClass_257(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventNativeImage.calcMethod_771(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventNativeImage.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventNativeImage.calcClass_257(604466709922645L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventNativeImage.calcMethod_772(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventNativeImage.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventNativeImage.calcClass_257(604466709922645L, 0L);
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

    private static MethodHandle calcMethodHandle_257(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'p' || c == '\u00fa' || c == '\u00f1' || c == 'j') {
                field = EventNativeImage.calcField_773(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'p' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fa' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventNativeImage.calcMethod_773(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_312(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventNativeImage.calcMethodHandle_257(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_328(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventNativeImage.class, "calcObject_312", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

