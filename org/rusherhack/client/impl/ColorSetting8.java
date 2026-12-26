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
import org.rusherhack.client.impl.EntitylistHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class ColorSetting8
extends ColorSetting {
    private static final long longValue = VectorUtil.calcUtil3_2(4695078811143809236L, 4703873515106127776L, MethodHandles.lookup().lookupClass()).calcLong_10(130670961252976L);
    private static final Object[] listOfObject = new Object[21];
    private static final String[] listOfString = new String[21];

    @Override
    public boolean isThemeSync() {
        long l = longValue ^ 0x27AC35050EB4L;
        String[] stringArray = EntitylistHudElement.getStringArray_21();
        boolean bl = RusherHackAPI.getHudManager().isThemeColorSynced();
        if (stringArray == null) {
            if (bl) {
                return 5 >> 2;
            }
            bl = super.isThemeSync();
        }
        return bl;
    }

    public ColorSetting8(EntitylistHudElement entitylistHudElement, String string, Color object) {
        ColorSetting8 colorSetting8 = object2;
        Object object2 = object;
        object = colorSetting8;
        ((ColorSetting)object)(string, (Color)object2);
    }

    @Override
    public Color getValue() {
        block3: {
            IHudManager iHudManager;
            block2: {
                long l = longValue ^ 0x2D3B9EA4ACA5L;
                String[] stringArray = EntitylistHudElement.getStringArray_21();
                iHudManager = RusherHackAPI.getHudManager();
                if (stringArray != null) break block2;
                if (!iHudManager.isGlobalColorSynced()) break block3;
                iHudManager = RusherHackAPI.getHudManager();
            }
            return ColorUtils.transparency(iHudManager.getPrimaryColor(), this.getAlpha());
        }
        return super.getValue();
    }

    static {
        ColorSetting8.doVoid_735();
    }

    private static IdentifierException calcclass_151_342(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_887(long l, long l2) {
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
            case 0 -> 19;
            case 1 -> 34;
            case 2 -> 24;
            case 3 -> 12;
            case 4 -> 59;
            case 5 -> 61;
            case 6 -> 2;
            case 7 -> 44;
            case 8 -> 26;
            case 9 -> 56;
            case 10 -> 41;
            case 11 -> 58;
            case 12 -> 47;
            case 13 -> 37;
            case 14 -> 0;
            case 15 -> 6;
            case 16 -> 9;
            case 17 -> 38;
            case 18 -> 39;
            case 19 -> 1;
            case 20 -> 31;
            case 21 -> 63;
            case 22 -> 18;
            case 23 -> 32;
            case 24 -> 42;
            case 25 -> 50;
            case 26 -> 4;
            case 27 -> 52;
            case 28 -> 30;
            case 29 -> 17;
            case 30 -> 29;
            case 31 -> 22;
            case 32 -> 3;
            case 33 -> 57;
            case 34 -> 7;
            case 35 -> 8;
            case 36 -> 51;
            case 37 -> 55;
            case 38 -> 21;
            case 39 -> 25;
            case 40 -> 16;
            case 41 -> 36;
            case 42 -> 33;
            case 43 -> 35;
            case 44 -> 15;
            case 45 -> 10;
            case 46 -> 53;
            case 47 -> 46;
            case 48 -> 20;
            case 49 -> 45;
            case 50 -> 5;
            case 51 -> 23;
            case 52 -> 54;
            case 53 -> 60;
            case 54 -> 43;
            case 55 -> 27;
            case 56 -> 48;
            case 57 -> 28;
            case 58 -> 40;
            case 59 -> 13;
            case 60 -> 11;
            case 61 -> 14;
            case 62 -> 49;
            default -> 62;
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
        ColorSetting8.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_735() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001e&YQ0 \u0002<[\r*4\u0012?\u0010\u001c.<\u0014:JQ#%\u0018zl\n1=\u0014&v\u001e!>0\u0004w";
        objectArray[1] = "\nw\u0016uK\n\u0016m\u0014)Q\u001e\u0006n_8U\u0016\u0000k\u0005uX\u000f\f+\u0002\"J\u000b\u0000h_\u0012q\n\u0001H\u00105X\u0018\u0000w";
        objectArray[2] = "[i\u0004wOqGs\u0006+UeWpM:QmQu\u0017wTiDwM\u02e8";
        objectArray[3] = "\u001er\u000fbp{\u001er\u0018>|t\u00049\u0018 |a\u0003HJy,";
        objectArray[4] = "B\u007f\u0012~\u0015g^e\u0010\"\u000fsNf[3\u000b{Hc\u0001~\u000e\u007f]a[\u048e";
        objectArray[5] = "o7R\u00057b\u001a\u0017Y\n&-g\u000fJ\r/d\u000f";
        objectArray[6] = Boolean.TYPE;
        ColorSetting8.listOfString[6] = "java/lang/Boolean";
        objectArray[7] = "#9\u0002?\n\u0002?#\u0000c\u0010\u0016/ Kr\u0014\u001e)%\u0011?\u0019\u0007%e\u0016t\f\u0003%%\u0002?;\u0018 $\u0017B\u001d\u00038\"\u000bv";
        objectArray[8] = Integer.TYPE;
        ColorSetting8.listOfString[8] = "java/lang/Integer";
        objectArray[9] = "\u0012\u0010\u0013@y@\u000f\u0005Kb8M\u0017\u0003";
        objectArray[10] = "\u0017e\u0015\u00125y\u000b\u007f\u0017N/m\u001b|\\_(~\u001d9\u0007H.`\u000b91S+c\nB\u0006U+\u007f";
        objectArray[11] = "Q\n K\u0011MZ\u00051\u0004pCQ\u000e5^";
        objectArray[12] = "=\u0006I7/{f\u0000\u0017n]\u03e3\u0007A\u0011lcsh\u0018Eq\"\u001c";
        objectArray[13] = "'\\lG.\u0010&Ss\u0014\u0012\u0010w\u001e^\u001dj\u001fsb*\u001c~\u0016q\\q\u0016n\u001e\u001a";
        objectArray[14] = "T\u000f`0\u0011&\t[2Z\u000f4\u0013\u007f~6%0\tVl7\u001aYV\u000421\u00190T]>6`";
        objectArray[15] = "Qw\u001bN\u0004nQp\u001cX}-\u0014t\u0001\\\u00058\u0014p\u0001L\fQPr\u0016B\u00032^$\u001a@}l\u000bq\u000eLC7\u0001a\u0006'C>\u001fx\u0019DMh\u0013zg";
        objectArray[16] = "\u0011\u0000TY\nd\u0013YX^slSg\u0005_\u0016`c\\\u0001U\tVY]\u000e_\u001f\r\u0014G\u0003R\u000e7I\u0004\u001c\rs";
        objectArray[17] = "?\u0004vf\\\b|\u001b}nb\r\u0006[n\"Y\u0019c\r4n\u0013d<\u000b:'\u001f\u0001jQvmb";
        objectArray[18] = "}@\u001a\u0000FW\u007f\u0019\u0016\u0007?Q)\u0007s\u0011^[-\u0001Z XZ#\u0001+UPO!\u0005H[\u0006C#{";
        objectArray[19] = "\fR.\u001fn_\u000e\u000b\"\u0018\u0017WN&{\u0013}_Q\"x\u0010pLn\u0018y\u001fzZ5Uc\u0012wK\u000f\b \r(6";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "/K|\n\n\u0002lTw\u00024\u0001{RP\u0019P\u0013{.0\u001fE\u000bhM>II\t\u0016";
    }

    private static Class calcClass_652(long l, long l2) {
        Class<?> clazz = null;
        int n = ColorSetting8.calcInt_887(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ColorSetting8.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1956(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1957(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1958(long l, long l2) {
        int n = ColorSetting8.calcInt_887(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorSetting8.calcClass_652(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorSetting8.calcClass_652(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorSetting8.calcField_1956(clazz3, string2, clazz2)) != null) {
                    ColorSetting8.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorSetting8.calcField_1957(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorSetting8.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorSetting8.calcClass_652(824941019522606L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1956(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1957(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1958(long l, long l2) {
        int n = ColorSetting8.calcInt_887(l, l2);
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
                clazz3 = ColorSetting8.calcClass_652(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorSetting8.calcClass_652(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorSetting8.calcMethod_1956(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorSetting8.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorSetting8.calcClass_652(824941019522606L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorSetting8.calcMethod_1957(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorSetting8.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorSetting8.calcClass_652(824941019522606L, 0L);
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

    private static MethodHandle calcMethodHandle_652(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'a' || c == '\u00ee' || c == '\u00d0' || c == 'y') {
                field = ColorSetting8.calcField_1958(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'a' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ee' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ColorSetting8.calcMethod_1958(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'e' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_888(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ColorSetting8.calcMethodHandle_652(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1004(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ColorSetting8.class, "calcObject_888", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

