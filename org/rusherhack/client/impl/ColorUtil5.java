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
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.CipherUtil38;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil3;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class ColorUtil5
extends VoidUtil3 {
    private double doubleValue;
    private final float floatValue;
    private double doubleValue_1;
    private boolean boolValue;
    private static final long longValue = VectorUtil.calcUtil3_2(-1862322769568873205L, -8595693960333647845L, MethodHandles.lookup().lookupClass()).calcLong_10(163262152737953L);
    private static final Object[] listOfObject = new Object[58];
    private static final String[] listOfString = new String[58];

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = longValue ^ 0x25EA1042F361L;
        int n2 = n;
        ColorUtil5 colorUtil5 = this;
        colorUtil5.boolValue = 4 ^ 5;
        super.mouseClicked(d, d2, n2);
        return (4 ^ 5) != 0;
    }

    @Override
    public double getDouble_28() {
        long l = longValue ^ 0x56D130915851L;
        return this.floatValue;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        long l = longValue ^ 0x2D97AAC41B15L;
        int n2 = n;
        ColorUtil5 colorUtil5 = this;
        colorUtil5.boolValue = 2 & 5;
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        float f;
        ColorUtil5 colorUtil5;
        boolean bl;
        block8: {
            ColorUtil5 colorUtil52;
            block7: {
                boolean bl2;
                block5: {
                    block6: {
                        long l = longValue ^ 0x1C8EA6D08353L;
                        bl = VoidUtil3.isEnabled_831();
                        ColorUtil5 colorUtil53 = colorUtil5 = colorSetting;
                        object = colorUtil53.getRenderer();
                        ColorSetting colorSetting = colorUtil53.cipherUtil38_1.colorSetting;
                        f = colorUtil53.cipherUtil38_1.voidUtil4.floatValue;
                        bl2 = colorUtil53.boolValue;
                        if (bl) break block5;
                        if (!bl2) break block6;
                        bl2 = colorSetting.isRainbow();
                        if (bl) break block5;
                        if (bl2) {
                            colorUtil5.boolValue = 3 ^ 3;
                        }
                    }
                    colorUtil52 = colorUtil5;
                    if (bl) break block7;
                    bl2 = colorUtil52.boolValue;
                }
                if (!bl2) break block8;
                colorUtil52 = colorUtil5;
            }
            double d3 = colorUtil52.cipherUtil38_1.getDouble_31();
            double d4 = colorUtil52.cipherUtil38_1.getDouble_30() + ((VoidUtil3)colorUtil5).doubleValue;
            d = MathUtils.clamp(d - d3, 0.0, (double)colorUtil5.floatValue);
            d2 = MathUtils.clamp(d2 - d4, 0.0, (double)colorUtil5.floatValue);
            colorUtil5.doubleValue_1 = d;
            colorUtil52.doubleValue = d2;
            ColorSetting colorSetting = colorSetting;
            Object object2 = colorSetting;
            ((Setting)object2).setValue(ColorUtils.transparency(new Color(colorUtil5.cipherUtil38_1.voidUtil4.calcInt_509(d, d2)), ((ColorSetting)object2).getAlpha()));
        }
        Object object3 = object;
        object.drawRectangle(0.0, ((VoidUtil3)colorUtil5).doubleValue, colorUtil5.floatValue, colorUtil5.floatValue, Color.HSBtoRGB(f, 1.0f, 1.0f));
        object3.drawGradientRectangle(0.0, ((VoidUtil3)colorUtil5).doubleValue, colorUtil5.floatValue, 0.0, colorUtil5.floatValue, colorUtil5.floatValue, Color.WHITE.getRGB(), ColorUtils.transparency(Color.WHITE.getRGB(), 5 >> 3));
        object3.drawGradientRectangle(0.0, ((VoidUtil3)colorUtil5).doubleValue, 0.0, ((VoidUtil3)colorUtil5).doubleValue + (double)colorUtil5.floatValue, colorUtil5.floatValue, colorUtil5.floatValue, ColorUtils.transparency(Color.WHITE.getRGB(), 2 & 5), Color.BLACK.getRGB());
        double[] dArray = colorUtil5.getDoubleArray();
        object.drawCircleOutline(dArray[2 & 5], ((VoidUtil3)colorUtil5).doubleValue + dArray[4 ^ 5], 1.5, 0.5f, -1);
        if (!Setting.isEnabled_2550()) {
            VoidUtil3.setBool_24(!bl);
        }
    }

    public double[] getDoubleArray() {
        Object object;
        long l = longValue ^ 0x18B3AEC061EDL;
        boolean bl = VoidUtil3.isEnabled_830();
        ColorUtil5 colorUtil5 = object;
        object = colorUtil5.cipherUtil38_1.colorSetting;
        int n = ((ColorSetting)object).isRainbow();
        if (bl) {
            if (n != 0) {
                object = Color.RGBtoHSB(((ColorSetting)object).getRed(), ((ColorSetting)object).getGreen(), ((ColorSetting)object).getBlue(), null);
                double[] dArray = new double[2];
                dArray[5 >> 3] = colorUtil5.floatValue * object[4 ^ 5];
                dArray[3 >> 1] = colorUtil5.floatValue * (1.0f - object[2]);
                return dArray;
            }
            n = 2;
        }
        double[] dArray = new double[n];
        dArray[3 >> 2] = colorUtil5.doubleValue_1;
        dArray[3 & 5] = colorUtil5.doubleValue;
        return dArray;
    }

    public ColorUtil5(CipherUtil38 cipherUtil38, int n, CipherUtil38 iClickable) {
        long l = longValue ^ 0x37BC0D62E377L;
        ColorUtil5 colorUtil5 = iClickable2;
        IClickable iClickable2 = iClickable;
        IClickable iClickable3 = iClickable = colorUtil5;
        super(cipherUtil38, n, (CipherUtil38)iClickable2);
        ((ColorUtil5)iClickable3).boolValue = 3 ^ 3;
        ((ColorUtil5)iClickable3).doubleValue = 0.0;
        ((ColorUtil5)iClickable).floatValue = (float)(((VoidUtil3)iClickable).cipherUtil38_1.getWidth() - 2.0);
    }

    static {
        ColorUtil5.doVoid_1029();
    }

    private static IdentifierException calcclass_151_490(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1282(long l, long l2) {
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
            case 0 -> 7;
            case 1 -> 18;
            case 2 -> 58;
            case 3 -> 34;
            case 4 -> 50;
            case 5 -> 24;
            case 6 -> 26;
            case 7 -> 11;
            case 8 -> 13;
            case 9 -> 54;
            case 10 -> 4;
            case 11 -> 12;
            case 12 -> 0;
            case 13 -> 31;
            case 14 -> 44;
            case 15 -> 30;
            case 16 -> 38;
            case 17 -> 62;
            case 18 -> 60;
            case 19 -> 57;
            case 20 -> 5;
            case 21 -> 9;
            case 22 -> 16;
            case 23 -> 6;
            case 24 -> 51;
            case 25 -> 61;
            case 26 -> 63;
            case 27 -> 14;
            case 28 -> 20;
            case 29 -> 39;
            case 30 -> 32;
            case 31 -> 29;
            case 32 -> 21;
            case 33 -> 17;
            case 34 -> 35;
            case 35 -> 56;
            case 36 -> 49;
            case 37 -> 42;
            case 38 -> 19;
            case 39 -> 55;
            case 40 -> 45;
            case 41 -> 25;
            case 42 -> 52;
            case 43 -> 28;
            case 44 -> 53;
            case 45 -> 47;
            case 46 -> 48;
            case 47 -> 59;
            case 48 -> 41;
            case 49 -> 23;
            case 50 -> 33;
            case 51 -> 2;
            case 52 -> 40;
            case 53 -> 27;
            case 54 -> 22;
            case 55 -> 36;
            case 56 -> 15;
            case 57 -> 8;
            case 58 -> 37;
            case 59 -> 1;
            case 60 -> 43;
            case 61 -> 46;
            case 62 -> 3;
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
        ColorUtil5.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1029() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\rS\u0000u5L\u0011I\u0002)/X\u0001JI8+P\u0007O\u0013u.T\u0012MI\u0106";
        objectArray[1] = Double.TYPE;
        ColorUtil5.listOfString[1] = "java/lang/Double";
        objectArray[2] = "\u0015=O9MQ\t'MeWE\u0019$\u0006tSM\u001f!\\9VI\n#\u0006\u013f";
        objectArray[3] = Boolean.TYPE;
        ColorUtil5.listOfString[3] = "java/lang/Boolean";
        objectArray[4] = ",u3%)p1`k\u0007h})f";
        objectArray[5] = Float.TYPE;
        ColorUtil5.listOfString[5] = "java/lang/Float";
        objectArray[6] = Integer.TYPE;
        ColorUtil5.listOfString[6] = "java/lang/Integer";
        objectArray[7] = "\u0014f\u0004D8h\b|\u0006\u0018\"|\u0018\u007fM\t&t\u001ez\u0017D+m\u0012:\u0010\u000f>i\u0012z\u0004D\tr\u0017{\u00119/i\u000f}\r\r";
        objectArray[8] = "\b\u0002HI\u0002W\u0014\u0018J\u0015\u0018C\u0004\u001b\u0001\u0004\u001fP\u0002^Z\u0013\u0019N\u0014^b\u0006\u0004J2\u0004F\u000b\u0003";
        objectArray[9] = "lGamK6p]c1Q\"`^( U*f[rmP.sY(\u050a";
        objectArray[10] = "q\u0014d(d\u0018m\u000eft~\f}\r-ez\u0004{\bw(\u007f\u0000n\n-\u014f";
        objectArray[11] = "H%G\u0004R\u001cT?EXH\bD<\u000eIL\u0000B9T\u0004I\u0004W;\u000e\u0532";
        objectArray[12] = "\u0006\u0005+0|\u0015\u001a\u001f)lf\u0001\n\u001cb}b\t\f\u001980o\u0010\u0000Y>{`\u0004\f\u0005bW\\\u0005\u0007\u0013)lk\u0012[3";
        objectArray[13] = Void.TYPE;
        ColorUtil5.listOfString[13] = "java/lang/Void";
        objectArray[14] = ">D-l\u0003\u0004\"^/0\u0019\u00102]d!\u001e\u00034\u0018?6\u0018\u001d\"\u0018\t-\u001d\u001e#c>+\u001d\u0002";
        objectArray[15] = "\u001c\u007f2an[\u0000e0=tO\u0010f{,s\\\u0016#&*hZ\u001ac2aOK\u0007y<!{";
        objectArray[16] = "\u0003\u0014\r\u001d\u001e\u0017\b\u001b\u001cR\u007f\u0019\u0003\u0010\u0018\b";
        objectArray[17] = "cz";
        objectArray[18] = "a\u0000m M\u001da\u0000z|A\u0012{KzbA\u0007|:(;\u0011";
        objectArray[19] = "p&";
        objectArray[20] = "W\u0002";
        objectArray[21] = "~6\bqHH#&\u001aH\u00c3qv6\u0000.R\t#e\u000777";
        objectArray[22] = "m'?\"8\u000f4hk/\u0007\u016aTck9a\u0016jd/8;w";
        objectArray[23] = "Di\u0002\u00102tC \u001bW\u0003W$\u001b\u0006\tYX5QA\u0016~&Gk\u0011Qj)\u007fj\u0002\u00132/E:E\u0007=\u0017D)\u0007_;-\u0014n\u0013P\u0003+\u001dk\u001e\u000brmAk\u0004n";
        objectArray[24] = "Gup]=y\b{/\t\u0003|\u0017`^\b~~z vVgv\u000bf*V}\u0013";
        objectArray[25] = "N~K1\u0000\u0016\u0001p\u0014e>\u0013\u001ekfdF\u001c\u001a\u0017\u0013b\u0004\u0018\u0016fU>\u0004\u0002s";
        objectArray[26] = ">5\u0017\\`39tD\u000b\u0004'g,\u001d\u001d\u0004uj'\u001e\u0000| 9 \u0007e=%a#\u001d\u001dhvf:x\\m.e \u0000\t>)|EA\ff*f=\u0014_a3\u0003";
        objectArray[27] = "Y\bjf<\u0016\u0016\u000652\u0002\u001d\u001f;g6d\u0016\u0003\u001e\u000em<\r\u0002\u00000jx\fXa";
        objectArray[28] = "G_\u001a'n\u0019\u001e\u0010N*Q\u01cb~\u001f\u0012,(\u0013\u001eHH01";
        objectArray[29] = "U/kCx\u0018\u0002uwZ\n\u0156kr;Vz\bR2p\u0004q";
        objectArray[30] = ">\u0014\u001dvd\"mV\u001b~\u0016\u02d9\u0001T@mp#?S\u0004l*";
        objectArray[31] = "\u0019aI\u0007+e@.\u001d\n\u0014\u0402 %\u001d\u001cr|\u001e\"Y\u001d(\u001d";
        objectArray[32] = "K]\u0005\n!\t\u0004SZ^\u001f\f\u001bH.Ar\u000e\u00104]Y%\u0007\u0013E\u001b\u0005%\u001dv";
        objectArray[33] = "&\u0000b P>u]}.-6l\u000f{\u0007L }\u0002i\u000bP&r\u0007b!-c\u007f\u0004b)U6,\u0003{L\u00143t\u0000a4A`s\u0019\u0004uD8p\u0003| \u0017?if?4Pk.\\osDd\u0016ZfvI?g\u001c:vSZ'\u0004f#\\e.\b\u007f>-";
        objectArray[34] = "\\\u0000X2=]VKP+_A\u0017\u0013O9'T\u0017\u0017O).=Q\u0018\u0013&:L\u0017D\u0013<_\u0001\u000f@M'.GS@WBc_W\u001eL3%\u0003W\u0004)";
        objectArray[35] = "\u001aFv-^OM\u001cj4,\u0229$\u0019~0\u001d\u0011NVpoI";
        objectArray[36] = "ckA-l506^#\u0011=)dX\u000ek8?lJ'm\u000b>f[(w>7`'xx35h_-+4,\r\u001e(s76uK{t.S4N#w4+a\u001d$nQjdE't)?7B>\u0011h:oA$i=ihXA(81kB9}k6r'}sk7hV;/k-\r\u001b#+56|]\u007f+/S<E#~ l5I:cQ";
        objectArray[37] = "b\u00011@h\n;NeMW\u0276[Ee[1\u0013eB!Zkrj\u001d9E&Mc\u0011 XW";
        objectArray[38] = "\u0016\u007f7p>]V4e{N\u04d3)w2b(\u0001Q\"ae1d\u0010'9f+\u001cEt>\u007fNXKt?e?\u001e\u0017t%\u0000";
        objectArray[39] = "=\u0019\u0011\u0004H60\u001d\u0010_7,9\u00066WS*9z\u0002]\u000f%j\bP\u0005\rhTK\n\\X&kB\u0006EEW";
        objectArray[40] = "\r\u001a,D\u001a\u001a\u0000\u001e-\u001fe\u03a0dCk\u000f\u0003\u001aZD/\u000eY{";
        objectArray[41] = "y%\u0014l\u001f1~l\r+.\r\u0002\\0_.ize\u0012#Mn3|U";
        objectArray[42] = ">L6\\R2g\u0003bQm%jN\u0006[\u000b&jH1LmzaT0K\t)<K>6";
        objectArray[43] = "W9aJ^-Ppx\ro!\u0001}C{%NPc#P\n?\u0016?#Jo";
        objectArray[44] = "\u0015Fz6K~F\u001be86v_Ic\u0000[qYIz5Rw%\u0019u8P\u007f]L&?I\u001a\u001cI~<SbI\u001ay%6#LBz?Nv\u001fEcZ\u000fsGFy\"Z @_\u001cfT AEm \b [ -8TuT\u001f$4Mh%";
        objectArray[45] = "n+,\f\rqib5K<H\u001aY(\u0015|I\u001f\u0013h\u0010\u0006v0b.L\u0006lU/6HXw$ijHB\u0012iqn\u0016Yc/-n\f<\u007f9j9LA-nv:rQ~,~j\u000f\u0003)0}T";
        objectArray[46] = "YcKNL\n\u0004sYw\u01953QcC\u0011VK\u00040D\b3";
        objectArray[47] = "bKj-G>e\u0002sjv\u0017\u001d:Y\u0010vfa\u000blb\u0015a(\u0012+";
        objectArray[48] = "\u001dkHAqNN)NI\u0003\u04e4\"*SV2\u0016\u0018z\u0014B=";
        objectArray[49] = "U&rZKp\u0006dtR9\u022fjexR_u\u00120+UF";
        objectArray[50] = "ZXn>d)\u001a\u0013<5\u0014\u0134eRz3%(_\u0002='*";
        objectArray[51] = "\u00193zi26\u0013xrpP*R mb(?R$mr!V\u0013qsga5\u00148j PjJso|!,\u0016su\u0019knP7:zl'Ip\u000b";
        objectArray[52] = "\u00188qSaEE(cjq\u0011U\u000ez\u0006b\u001c)hr\bx\u0019Q=!\u000fa|";
        objectArray[53] = "Q\u0005;;A\u0007\u0002G=33\u03a1nF13U\u0002\u0016\u0013b4L";
        objectArray[54] = "\u00025~*Xe[z*'g\u0181;r}\"\u0001xC'.%\u0018";
        objectArray[55] = " K\u0019XpNs\t\u001fP\u0002\u0170\u001f[\u0004\u000byM/\u0001\u0004\fk.";
        objectArray[56] = "A\"] \b2\u0012`[(z;~3Ct\u0007kD*L:\u0016R\u0015%\u00007Ch\f*N&z";
        Object[] objectArray2 = objectArray;
        objectArray[57] = "wXuwC%8V*#} 'MK+\u0011OvS+\"\u0018>0\u000f+8}";
    }

    private static Class calcClass_921(long l, long l2) {
        Class<?> clazz = null;
        int n = ColorUtil5.calcInt_1282(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ColorUtil5.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2763(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2764(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2765(long l, long l2) {
        int n = ColorUtil5.calcInt_1282(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorUtil5.calcClass_921(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorUtil5.calcClass_921(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorUtil5.calcField_2763(clazz3, string2, clazz2)) != null) {
                    ColorUtil5.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorUtil5.calcField_2764(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorUtil5.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorUtil5.calcClass_921(1173658330471039L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2763(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2764(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2765(long l, long l2) {
        int n = ColorUtil5.calcInt_1282(l, l2);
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
                clazz3 = ColorUtil5.calcClass_921(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorUtil5.calcClass_921(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorUtil5.calcMethod_2763(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorUtil5.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorUtil5.calcClass_921(1173658330471039L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorUtil5.calcMethod_2764(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorUtil5.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorUtil5.calcClass_921(1173658330471039L, 0L);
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

    private static MethodHandle calcMethodHandle_921(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'K' || c == 'A' || c == '\u00e9' || c == 'j') {
                field = ColorUtil5.calcField_2765(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'K' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'A' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ColorUtil5.calcMethod_2765(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '$' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1286(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ColorUtil5.calcMethodHandle_921(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1469(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ColorUtil5.class, "calcObject_1286", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

