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
import org.rusherhack.client.impl.FeaturelistHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class ColorSetting5
extends ColorSetting {
    private static final long longValue = VectorUtil.calcUtil3_2(-4789223090176923736L, -835203176318364186L, MethodHandles.lookup().lookupClass()).calcLong_10(39641540477370L);
    private static final Object[] listOfObject = new Object[20];
    private static final String[] listOfString = new String[20];

    public ColorSetting5(FeaturelistHudElement featurelistHudElement, String string, Color object) {
        ColorSetting5 colorSetting5 = object2;
        Object object2 = object;
        object = colorSetting5;
        ((ColorSetting)object)(string, (Color)object2);
    }

    @Override
    public Color getValue() {
        block3: {
            IHudManager iHudManager;
            block2: {
                long l = longValue ^ 0x1B39CD0CF464L;
                boolean bl = FeaturelistHudElement.isEnabled_790();
                iHudManager = RusherHackAPI.getHudManager();
                if (!bl) break block2;
                if (!iHudManager.isGlobalColorSynced()) break block3;
                iHudManager = RusherHackAPI.getHudManager();
            }
            return ColorUtils.transparency(iHudManager.getPrimaryColor(), this.getAlpha());
        }
        return super.getValue();
    }

    @Override
    public boolean isThemeSync() {
        long l = longValue ^ 0x11AE66AD5675L;
        boolean bl = FeaturelistHudElement.isEnabled_790();
        boolean bl2 = RusherHackAPI.getHudManager().isThemeColorSynced();
        if (bl) {
            if (bl2) {
                return (2 ^ 3) != 0;
            }
            bl2 = super.isThemeSync();
        }
        return bl2;
    }

    static {
        ColorSetting5.doVoid_613();
    }

    private static IdentifierException calcclass_151_282(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_727(long l, long l2) {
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
            case 0 -> 46;
            case 1 -> 14;
            case 2 -> 48;
            case 3 -> 18;
            case 4 -> 33;
            case 5 -> 63;
            case 6 -> 9;
            case 7 -> 30;
            case 8 -> 23;
            case 9 -> 42;
            case 10 -> 56;
            case 11 -> 41;
            case 12 -> 19;
            case 13 -> 10;
            case 14 -> 44;
            case 15 -> 31;
            case 16 -> 7;
            case 17 -> 38;
            case 18 -> 2;
            case 19 -> 25;
            case 20 -> 22;
            case 21 -> 52;
            case 22 -> 27;
            case 23 -> 0;
            case 24 -> 4;
            case 25 -> 26;
            case 26 -> 35;
            case 27 -> 62;
            case 28 -> 50;
            case 29 -> 29;
            case 30 -> 37;
            case 31 -> 17;
            case 32 -> 3;
            case 33 -> 36;
            case 34 -> 49;
            case 35 -> 8;
            case 36 -> 47;
            case 37 -> 15;
            case 38 -> 57;
            case 39 -> 45;
            case 40 -> 16;
            case 41 -> 55;
            case 42 -> 21;
            case 43 -> 11;
            case 44 -> 39;
            case 45 -> 6;
            case 46 -> 12;
            case 47 -> 51;
            case 48 -> 5;
            case 49 -> 20;
            case 50 -> 40;
            case 51 -> 61;
            case 52 -> 32;
            case 53 -> 1;
            case 54 -> 59;
            case 55 -> 58;
            case 56 -> 60;
            case 57 -> 54;
            case 58 -> 24;
            case 59 -> 28;
            case 60 -> 34;
            case 61 -> 53;
            case 62 -> 43;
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
        ColorSetting5.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_613() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "1VLM4T-LN\u0011.@=O\u0005\u0000*H;J_M'Q7\nX\u00062U7JLM\u0005N2KY0#U*ME\u0004";
        objectArray[1] = Integer.TYPE;
        ColorSetting5.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "9\\\n\u001b[`%F\bGAt5ECVE|3@\u0019\u001bHe?\u0000?@Z}3\\%TJ~\u0017~$";
        objectArray[3] = "JY\u000400?VC\u0006l*+F@M}.#@E\u00170#:L\u0005\u0010g1>@FMW\n?Af\u0002p#-@Y";
        objectArray[4] = "eM6o\u001fTxXnM^Y`^";
        objectArray[5] = "cf C\u000ea\u007f|\"\u001f\u0014uo\u007fi\u000e\u0010}iz3C\u0015y|xi\u0163";
        objectArray[6] = Boolean.TYPE;
        ColorSetting5.listOfString[6] = "java/lang/Boolean";
        objectArray[7] = "2\u0004V\u0000\u0006\u0016.\u001eT\\\u001c\u0002>\u001d\u001fM\u0018\n8\u0018E\u0000\u001d\u000e-\u001a\u001f\u0234";
        objectArray[8] = "x`-\t+Qx`:U'^b+:K'KeZh\u0012w";
        objectArray[9] = "f\u0004c7T8z\u001eakN,j\u001d*zI?lXqmO!zXGvJ\"{#ppJ>";
        objectArray[10] = "$iVb\u001d\u001d/fG-|\u0013$mCw";
        objectArray[11] = "W\u0007h\u0006_F\u0013D6\u0014'\u056bk\u0007~\u0003_\u0016R\u0007iTN}";
        objectArray[12] = "\u0005^2CBR\t\n\"Y{GU\u001d\u0000Z\u001fUUadH\u001aXF\u00104I\u0005N8";
        objectArray[13] = "J8iBV\u0000O:v'UVZ\u000em_ZR&<9JB\u0000Z(rY:";
        objectArray[14] = "\u001an.!-&@/*tM&M+\u0003f!\fI1*t 3 m) &%C:;b/I";
        objectArray[15] = "|~\u001b\u0018TDp*\u000b\u0002mWA\u007fIV\t]z;\u001cV\u0006>\u007f\u007fI\f\u000e\u0005;*I\u0003m";
        objectArray[16] = "-\u0004nlb7\u007fZby\u00013i\fa}y&i\bampO)\u001efv\u007f>y\u001fy`\u00014#\b\u007f=} h\u001b\u0007<z.c\u001bvl{1ue";
        objectArray[17] = "#21>u\u0018t s7\u0019\u001ab\u0004j8|\u0016R?n2c h>a8u{%!m-rB%6:<\u0019";
        objectArray[18] = "L\u000f\u0012\u0000\u0015T\u001b\u001dP\tyX\u001b\u0019q\u0011\u0018R\u001f\u001fX \u001eS\u0011\u001f)Q\u0002V\u0006\u001bX\u0001\u0003I\u0010e";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "8','$9o5n.H;y\u0002s+\"3f\u0006p(/ Y<q'%6\u0002qn+01;qy|!Z";
    }

    private static Class calcClass_541(long l, long l2) {
        Class<?> clazz = null;
        int n = ColorSetting5.calcInt_727(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ColorSetting5.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1623(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1624(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1625(long l, long l2) {
        int n = ColorSetting5.calcInt_727(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorSetting5.calcClass_541(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorSetting5.calcClass_541(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorSetting5.calcField_1623(clazz3, string2, clazz2)) != null) {
                    ColorSetting5.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorSetting5.calcField_1624(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorSetting5.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorSetting5.calcClass_541(751077417165830L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1623(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1624(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1625(long l, long l2) {
        int n = ColorSetting5.calcInt_727(l, l2);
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
                clazz3 = ColorSetting5.calcClass_541(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorSetting5.calcClass_541(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorSetting5.calcMethod_1623(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorSetting5.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorSetting5.calcClass_541(751077417165830L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorSetting5.calcMethod_1624(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorSetting5.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorSetting5.calcClass_541(751077417165830L, 0L);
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

    private static MethodHandle calcMethodHandle_541(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'O' || c == 'd' || c == 'F' || c == '\u00a5') {
                field = ColorSetting5.calcField_1625(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'd' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'F' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ColorSetting5.calcMethod_1625(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'x' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_722(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ColorSetting5.calcMethodHandle_541(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_813(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ColorSetting5.class, "calcObject_722", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

