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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.client.impl.PlayerUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class ColorSetting4
extends ColorSetting {
    public final /* synthetic */ PlayerUtil playerUtil;
    private static final long longValue = VectorUtil.calcUtil3_2(2193474125742306858L, 5988972847577075418L, MethodHandles.lookup().lookupClass()).calcLong_10(199493438146289L);
    private static final Object[] listOfObject = new Object[32];
    private static final String[] listOfString = new String[32];

    public ColorSetting4(PlayerUtil playerUtil, String string, Color object) {
        ColorSetting4 colorSetting4 = object2;
        Object object2 = object;
        object = colorSetting4;
        ((ColorSetting4)object).playerUtil = playerUtil;
        ((ColorSetting)object)(string, (Color)object2);
    }

    @Override
    public void setHue(float f) {
        long l = longValue ^ 0x14FC17833CB6L;
        float f2 = f;
        ColorSetting4 colorSetting4 = this;
        colorSetting4.playerUtil.primaryColor().setHue(f2);
    }

    @Override
    public void setBlue(int n) {
        long l = longValue ^ 0x35D57C87846BL;
        int n2 = n;
        ColorSetting4 colorSetting4 = this;
        colorSetting4.playerUtil.primaryColor().setBlue(n2);
    }

    @Override
    public boolean isAlphaAllowed() {
        long l = longValue ^ 0xC41CD0FCA97L;
        return this.playerUtil.primaryColor().isAlphaAllowed();
    }

    @Override
    public boolean isRainbow() {
        long l = longValue ^ 0x3A353CA47244L;
        return this.playerUtil.primaryColor().isRainbow();
    }

    @Override
    public void setAlpha(int n) {
        long l = longValue ^ 0x5E82FA3B64B6L;
        int n2 = n;
        ColorSetting4 colorSetting4 = this;
        colorSetting4.playerUtil.primaryColor().setAlpha(n2);
    }

    @Override
    public void setRed(int n) {
        long l = longValue ^ 0x1E6B5CB1BC3L;
        int n2 = n;
        ColorSetting4 colorSetting4 = this;
        colorSetting4.playerUtil.primaryColor().setRed(n2);
    }

    @Override
    public Color getValue() {
        long l = longValue ^ 0x292D0E9EE828L;
        return this.playerUtil.primaryColor().getValue();
    }

    @Override
    public void setGreen(int n) {
        long l = longValue ^ 0x6E8D199B9442L;
        int n2 = n;
        ColorSetting4 colorSetting4 = this;
        colorSetting4.playerUtil.primaryColor().setGreen(n2);
    }

    @Override
    public ColorSetting setRainbow(boolean bl) {
        long l = longValue ^ 0x28A3C129441DL;
        boolean bl2 = bl;
        ColorSetting4 colorSetting4 = this;
        return colorSetting4.playerUtil.primaryColor().setRainbow(bl2);
    }

    @Override
    public boolean isRainbowAllowed() {
        long l = longValue ^ 0x4838408625FDL;
        return this.playerUtil.primaryColor().isRainbowAllowed();
    }

    @Override
    public Color getRealValue() {
        long l = longValue ^ 0x644CA000547EL;
        return this.playerUtil.primaryColor().getValue();
    }

    @Override
    public int getAlpha() {
        long l = longValue ^ 0x4BC7BCA0FB5AL;
        return this.playerUtil.primaryColor().getAlpha();
    }

    public void setColor(Color object) {
        long l = longValue ^ 0x3238E5978EA2L;
        ColorSetting4 colorSetting4 = object2;
        Object object2 = object;
        object = colorSetting4;
        ((ColorSetting4)object).playerUtil.primaryColor().setValue(object2);
    }

    @Override
    public void setRainbowOffset(int n) {
        long l = longValue ^ 0x3B041C1A68A5L;
        int n2 = n;
        ColorSetting4 colorSetting4 = this;
        colorSetting4.playerUtil.primaryColor().setRainbowOffset(n2);
    }

    @Override
    public int getRainbowOffset() {
        long l = longValue ^ 0x26AF31BAB0A1L;
        return this.playerUtil.primaryColor().getRainbowOffset();
    }

    @Override
    public ColorSetting$RainbowMode getRainbowMode() {
        long l = longValue ^ 0x11766532E711L;
        return this.playerUtil.primaryColor().getRainbowMode();
    }

    @Override
    public boolean reset() {
        long l = longValue ^ 0x5DBE2DB26AB0L;
        return this.playerUtil.primaryColor().reset();
    }

    @Override
    public void setRainbowMode(ColorSetting$RainbowMode object) {
        long l = longValue ^ 0x2EDBB3B25B40L;
        ColorSetting4 colorSetting4 = object2;
        Object object2 = object;
        object = colorSetting4;
        ((ColorSetting4)object).playerUtil.primaryColor().setRainbowMode((ColorSetting$RainbowMode)((Object)object2));
    }

    static {
        ColorSetting4.doVoid_554();
    }

    private static int calcInt_649(long l, long l2) {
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
            case 0 -> 35;
            case 1 -> 39;
            case 2 -> 46;
            case 3 -> 7;
            case 4 -> 22;
            case 5 -> 40;
            case 6 -> 50;
            case 7 -> 58;
            case 8 -> 43;
            case 9 -> 24;
            case 10 -> 32;
            case 11 -> 42;
            case 12 -> 2;
            case 13 -> 62;
            case 14 -> 55;
            case 15 -> 25;
            case 16 -> 12;
            case 17 -> 56;
            case 18 -> 44;
            case 19 -> 27;
            case 20 -> 20;
            case 21 -> 1;
            case 22 -> 4;
            case 23 -> 51;
            case 24 -> 13;
            case 25 -> 33;
            case 26 -> 28;
            case 27 -> 19;
            case 28 -> 53;
            case 29 -> 49;
            case 30 -> 45;
            case 31 -> 48;
            case 32 -> 57;
            case 33 -> 15;
            case 34 -> 18;
            case 35 -> 29;
            case 36 -> 47;
            case 37 -> 59;
            case 38 -> 61;
            case 39 -> 52;
            case 40 -> 34;
            case 41 -> 3;
            case 42 -> 10;
            case 43 -> 41;
            case 44 -> 26;
            case 45 -> 30;
            case 46 -> 31;
            case 47 -> 14;
            case 48 -> 37;
            case 49 -> 16;
            case 50 -> 60;
            case 51 -> 17;
            case 52 -> 38;
            case 53 -> 36;
            case 54 -> 54;
            case 55 -> 0;
            case 56 -> 9;
            case 57 -> 23;
            case 58 -> 63;
            case 59 -> 11;
            case 60 -> 21;
            case 61 -> 5;
            case 62 -> 6;
            default -> 8;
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
        ColorSetting4.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_554() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "qaP\u0004Nhm{RXT|}x\u0019ISo{=DOHiw}P\u0004oxjg^D[";
        objectArray[1] = "\u0013?\u0007%W5\u00180\u0016j6;\u0013;\u00120";
        objectArray[2] = Void.TYPE;
        ColorSetting4.listOfString[2] = "java/lang/Void";
        objectArray[3] = "f\u0015Au\u0002:z\u000fC)\u0018.j\f\b8\u001c&l\tRu\u0019\"y\u000b\b\u01e6";
        objectArray[4] = "V sT\u0012\u0014J:q\b\b\u0000Z9:\u0019\f\b\\<`T\t\fI>:\u011c";
        objectArray[5] = "IM\u001f\u001bPlUW\u001dGJxETVVNpCQ\f\u001bCiO\u0011\u000bPVmOQ\u001f\u001bavJP\nfGmRV\u0016R";
        objectArray[6] = Boolean.TYPE;
        ColorSetting4.listOfString[6] = "java/lang/Boolean";
        objectArray[7] = Integer.TYPE;
        ColorSetting4.listOfString[7] = "java/lang/Integer";
        objectArray[8] = "/\\9w\u0004.3F;+\u001e:#Ep:\u001a2%@*w\u0017+)\u0000-<\u0002/)@9w54,A,\n\u0013/4G0>R\t!G0;\u0019,\rA:<";
        objectArray[9] = "'\rz\\-{:\u0018\"~lv\"\u001e";
        objectArray[10] = Float.TYPE;
        ColorSetting4.listOfString[10] = "java/lang/Float";
        objectArray[11] = "_j_5}K\njQ#\u0016\u0014\u000e-b7r\u0006\u000eQ\u0002<{\u0003\u0002(Ud*\u0007c";
        objectArray[12] = "h^#+\\\\o\u000ef0&\u0149R\n\u007f/^M+]'~Z,kR$$F\u001d9\n'#&";
        objectArray[13] = "{R%>|Y.R+(\u0017\u0012*\u0015\u001c8{izTz<.\u0006=\u00167<\u0017P!P 5&\u0002yS'U";
        objectArray[14] = "\u0007$d)`nR$j?\u000b%VcN&s>R\u001f:\u007f77\u0002p}=z7;&a{m>\nt9xj^";
        objectArray[15] = "KD\f\f\u001a\u000e\u001eD\u0002\u001aqQ\u001a\u0003&\u0003\t^\u001e\u007fRZMWN\u0010\u0015\u0018\u0000Ww";
        objectArray[16] = ")iDQ\u0006_/iU \u0002J7\fND\u0004JK*\u001fBCE-8\u001c\u0011y\u001e-kA@HLuhF ";
        objectArray[17] = "\u007f\u0014`(Z<*\u0014n>1w.SL9\\a%/>~\rez@y<@eC\u0016ezWlrD=yP\f";
        objectArray[18] = "~\bT|} +\bZj\u0016k/Om~wv(THRq|/3\nlsyzCOigzB\nQ.ppsX\t-w\u0010";
        objectArray[19] = "Kl0\u0014k\u001dMl!en\bR:/e(\u0002Y&.]\u007f\u0019JkS";
        objectArray[20] = "::\nC\u0017\u000b=jOXm\u03bb\u0000jEX\u0001\u0016{iV\u0015\u0007";
        objectArray[21] = "@^XkzH\u0015^V}\u0011\u0019\u0007?Raw\u0012\u001b\u001a;<v\b\r\u0018\u0003km\u001b@e";
        objectArray[22] = "\u0019!]F\u0017nL!SP|?^@WL\u001a4BewI\u00189ZwR-@9UkC\u0015\u0017\"F&>";
        objectArray[23] = "Y\t*J\u00024\f\t$\\i\u007f\bN\u0013H\bb\u000fU6!Uc\u0015C4\u0019\u0002x\u0006\u000eI\u001dRg\u000eYyHRi\u00182";
        objectArray[24] = "\u0012\u001e%~2wG\u001e+hY(CY\u001c|8!DB9R7)UH:\u0015dz\u0012L\u007fz#8_LF";
        objectArray[25] = "\u0003bDX\u000b/\u0000q\t^f,CrS]\u001c%rtRS\u001cT\u0005(U_\rdP([If";
        objectArray[26] = "&p\u0019v*Gsp\u0017`A\u0016a\u0002\u001ee!\u001eS/\u001ez>\u001avKFz1\u0006gs\u0011a\"K\u001a";
        objectArray[27] = "4\u001eD\u007f9\n3N\u0001dC\u0015c\b$\u007f'\u0007ctDt.\u0002o\r\u0013,\u007f\u0006\u000e";
        objectArray[28] = "!Q!\bxAtQ/\u001e\u0013\u001ep\u0016\u0018\nr\u0017w\r=&t\u001dpj\u007f\u0018v\u0018%\u001a:\u001db\u001b\u001d";
        objectArray[29] = "O`+t\u007fF\u001a`%b\u0014\r\u001e'\u0002{i\u001bsfu#}O\u001c!7n}vJ=qytG\u0018er~\u0014";
        objectArray[30] = "\u0003\u0001\u001eY\u001a\u0017V\u0001\u0010Oq\\RF=O\u001c'\u0000\u0000\u0004\u000f\u0000I\u0000\u0005BBq\u001eY\u0003\u001bR@L\u0001\u0000\u001c2";
        Object[] objectArray2 = objectArray;
        objectArray[31] = "k7@J-\u0016>7N\\F]:pyH'@=k\\f(H,a_!{\u001bke\u001aN<Y&e#\u0018 \u001f1l\u0012Jx\u001c6\f";
    }

    private static Class calcClass_489(long l, long l2) {
        Class<?> clazz = null;
        int n = ColorSetting4.calcInt_649(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ColorSetting4.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1467(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1468(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1469(long l, long l2) {
        int n = ColorSetting4.calcInt_649(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorSetting4.calcClass_489(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorSetting4.calcClass_489(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorSetting4.calcField_1467(clazz3, string2, clazz2)) != null) {
                    ColorSetting4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorSetting4.calcField_1468(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorSetting4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorSetting4.calcClass_489(70569260483301L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1467(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1468(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1469(long l, long l2) {
        int n = ColorSetting4.calcInt_649(l, l2);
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
                clazz3 = ColorSetting4.calcClass_489(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorSetting4.calcClass_489(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorSetting4.calcMethod_1467(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorSetting4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorSetting4.calcClass_489(70569260483301L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorSetting4.calcMethod_1468(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorSetting4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorSetting4.calcClass_489(70569260483301L, 0L);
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

    private static MethodHandle calcMethodHandle_489(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'Y' || c == 'X' || c == '\u00fc' || c == 'u') {
                field = ColorSetting4.calcField_1469(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Y' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'X' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ColorSetting4.calcMethod_1469(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00b5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_644(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ColorSetting4.calcMethodHandle_489(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_723(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ColorSetting4.class, "calcObject_644", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

