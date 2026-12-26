/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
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
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.impl.DirectionHudElement;
import org.rusherhack.client.impl.PlayerviewHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class ColorSetting3
extends ColorSetting {
    private static final long longValue = VectorUtil.calcUtil3_2(-1028844836156634759L, 3328793712582531044L, MethodHandles.lookup().lookupClass()).calcLong_10(74625343041605L);
    private static final Object[] listOfObject = new Object[21];
    private static final String[] listOfString = new String[21];

    @Override
    public Color getValue() {
        block3: {
            IHudManager iHudManager;
            block2: {
                long l = longValue ^ 0x2A4656081856L;
                Setting[] settingArray = PlayerviewHudElement.getSettingArray_25();
                iHudManager = RusherHackAPI.getHudManager();
                if (settingArray != null) break block2;
                if (!iHudManager.isGlobalColorSynced()) break block3;
                iHudManager = RusherHackAPI.getHudManager();
            }
            return ColorUtils.transparency(iHudManager.getSecondaryColor(), this.getAlpha());
        }
        return super.getValue();
    }

    public ColorSetting3(DirectionHudElement directionHudElement, String string, Color object) {
        ColorSetting3 colorSetting3 = object2;
        Object object2 = object;
        object = colorSetting3;
        ((ColorSetting)object)(string, (Color)object2);
    }

    @Override
    public boolean isThemeSync() {
        long l = longValue ^ 0x20D1FDA9BA47L;
        Setting[] settingArray = PlayerviewHudElement.getSettingArray_25();
        boolean bl = RusherHackAPI.getHudManager().isThemeColorSynced();
        if (settingArray == null) {
            if (bl) {
                return 3 >> 1;
            }
            bl = super.isThemeSync();
        }
        return bl;
    }

    static {
        ColorSetting3.doVoid_459();
    }

    private static IdentifierException calcclass_151_218(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_508(long l, long l2) {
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
            case 1 -> 32;
            case 2 -> 41;
            case 3 -> 47;
            case 4 -> 43;
            case 5 -> 53;
            case 6 -> 1;
            case 7 -> 60;
            case 8 -> 55;
            case 9 -> 39;
            case 10 -> 46;
            case 11 -> 23;
            case 12 -> 4;
            case 13 -> 17;
            case 14 -> 6;
            case 15 -> 31;
            case 16 -> 10;
            case 17 -> 18;
            case 18 -> 26;
            case 19 -> 29;
            case 20 -> 45;
            case 21 -> 52;
            case 22 -> 57;
            case 23 -> 30;
            case 24 -> 54;
            case 25 -> 14;
            case 26 -> 24;
            case 27 -> 35;
            case 28 -> 16;
            case 29 -> 8;
            case 30 -> 9;
            case 31 -> 12;
            case 32 -> 34;
            case 33 -> 15;
            case 34 -> 38;
            case 35 -> 48;
            case 36 -> 5;
            case 37 -> 50;
            case 38 -> 22;
            case 39 -> 61;
            case 40 -> 0;
            case 41 -> 40;
            case 42 -> 21;
            case 43 -> 25;
            case 44 -> 2;
            case 45 -> 19;
            case 46 -> 63;
            case 47 -> 28;
            case 48 -> 20;
            case 49 -> 59;
            case 50 -> 49;
            case 51 -> 13;
            case 52 -> 36;
            case 53 -> 11;
            case 54 -> 42;
            case 55 -> 44;
            case 56 -> 27;
            case 57 -> 62;
            case 58 -> 37;
            case 59 -> 7;
            case 60 -> 33;
            case 61 -> 56;
            case 62 -> 51;
            default -> 58;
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
        ColorSetting3.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_459() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "'\u0019G\u0019Y%;\u0003EEC1+\u0000\u000eTG9-\u0005T\u0019B=8\u0007\u000e\u017f";
        objectArray[1] = "\"\u000fzP^x?\u001a\"r\u001fu'\u001c";
        objectArray[2] = "\u0017W}FI1\u0017Wj\u001aE>\r\u001cj\u0004E+\nm8]\u0015";
        objectArray[3] = "\u0017\"[\t>r\u000b8YU$f\u001b;\u0012D n\u001d>H\t-w\u0011~OB8s\u0011>[\t\u000fh\u0014?Nt)s\f9R@";
        objectArray[4] = Integer.TYPE;
        ColorSetting3.listOfString[4] = "java/lang/Integer";
        objectArray[5] = "(\u0004p}PT4\u001er!J@$\u001d90NH\"\u0018c}CQ.XE&QI\"\u0004_2AJ\u0006&^";
        objectArray[6] = "\u0002H\u00072\u0011\r\u001eR\u0005n\u000b\u0019\u000eQN\u007f\u000f\u0011\bT\u00142\u0002\b\u0004\u0014\u0013e\u0010\f\bWNU+\r\tw\u0001r\u0002\u001f\bH";
        objectArray[7] = "kM-r}qwW/.gegTd?`va\u0011?(fhw\u0011\t3ckvj>5cw";
        objectArray[8] = Boolean.TYPE;
        ColorSetting3.listOfString[8] = "java/lang/Boolean";
        objectArray[9] = "I7/)b.U--ux:E.fd|2C+<)y6V)f\u0422";
        objectArray[10] = "E\u0014M#D6l-Q9Fjv9A:\r{q*G\u007fP}j,K?D6M=V%Jvyc";
        objectArray[11] = "`OEMqnk@T\u0002\u0010``KPX";
        objectArray[12] = "=*f\u0010T\u0012>whsX+f\":\bWP$w!\u001d1\u00121.#\u0015JPd56s";
        objectArray[13] = "3xG\u0011aC0n\u0018\b\u0003\u0016djl\u0011{\u0019`\u0016\u001f\b8\tl-H\u0018m\u0003\t";
        objectArray[14] = "\u001fSh%\rw\u0015]u\"c~I_G#\u000fTMEn1\u000ek$\u001fe/\u0003.AMa7S\u0011";
        objectArray[15] = "zI=ci~(M%3Vt+W\u0017n=| G%y'P!O+yVgw\u00145yjfwEL";
        objectArray[16] = "OARR\u0014\u0017\u0016HS^/[\bFQ\u0015WN\bBQ\u0005^'\u000e\u001e\b\u0017U\u001b\u000f\u001eYn\u0015ZI_RUBJ\u001cU7\u0012\u001e\u0018\u000bU\u000b\u0013\u001eIr";
        objectArray[17] = ":1'y(\fh5?)\u0017\b}\u000f6tr\u0004M42~m2w5=t{i;#'d-\u0016d,&~\u0017";
        objectArray[18] = "*[n8\u000b\nx_vh4\u000emv{?^\u0006rrx<S\u0015MHy3Y\u0003\u0016\u0004o)IUi[`(So";
        objectArray[19] = "A3\u0005\u000f{@Bn\u000blq\u0014_\u000bR\bc\u0014#)\nSg\u0003\u001f(\n\u0002\u001e";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "UQE1A,Z\u0007\b|$\u02cfk\bF~J1Q\u000e\t!\u001aM";
    }

    private static Class calcClass_406(long l, long l2) {
        Class<?> clazz = null;
        int n = ColorSetting3.calcInt_508(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ColorSetting3.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1218(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1219(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1220(long l, long l2) {
        int n = ColorSetting3.calcInt_508(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorSetting3.calcClass_406(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorSetting3.calcClass_406(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorSetting3.calcField_1218(clazz3, string2, clazz2)) != null) {
                    ColorSetting3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorSetting3.calcField_1219(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorSetting3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorSetting3.calcClass_406(828331596660771L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1218(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1219(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1220(long l, long l2) {
        int n = ColorSetting3.calcInt_508(l, l2);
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
                clazz3 = ColorSetting3.calcClass_406(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorSetting3.calcClass_406(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorSetting3.calcMethod_1218(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorSetting3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorSetting3.calcClass_406(828331596660771L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorSetting3.calcMethod_1219(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorSetting3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorSetting3.calcClass_406(828331596660771L, 0L);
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

    private static MethodHandle calcMethodHandle_406(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'F' || c == 'N' || c == 'i' || c == 'H') {
                field = ColorSetting3.calcField_1220(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'N' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'i' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ColorSetting3.calcMethod_1220(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ef' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_522(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ColorSetting3.calcMethodHandle_406(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_573(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ColorSetting3.class, "calcObject_522", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

