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
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.CipherUtil38;
import org.rusherhack.client.impl.GREENBLUEMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil3;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class ColorUtil3
extends VoidUtil3 {
    private double doubleValue;
    private final double doubleValue_1;
    private final GREENBLUEMode gREENBLUEMode;
    private boolean boolValue;
    private static final long longValue = VectorUtil.calcUtil3_2(-875069221230718575L, -5109421563309331930L, MethodHandles.lookup().lookupClass()).calcLong_10(5257793015940L);
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString;
    private static /* synthetic */ CallSite siteCS_884;

    public ColorUtil3(CipherUtil38 cipherUtil38, double d, CipherUtil38 cipherUtil382, GREENBLUEMode object) {
        block11: {
            Object object2;
            Object object3;
            boolean bl;
            block10: {
                Object gREENBLUEMode;
                long l = longValue ^ 0x11B473B20E29L;
                bl = VoidUtil3.isEnabled_831();
                ColorUtil3 colorUtil3 = gREENBLUEMode;
                gREENBLUEMode = object;
                Object object3 = object = colorUtil3;
                object3 = gREENBLUEMode;
                object3 = object3;
                ((VoidUtil3)object)(cipherUtil38, d, cipherUtil382);
                ((ColorUtil3)object).boolValue = 3 & 4;
                ((ColorUtil3)object4).gREENBLUEMode = object5;
                ((ColorUtil3)object4).doubleValue = ((VoidUtil3)object).cipherUtil38_1.getWidth() - 2.0;
                if (bl) break block10;
                if (object3 != GREENBLUEMode.ALPHA) {
                    ((ColorUtil3)object).doubleValue = (((VoidUtil3)object).cipherUtil38_1.getWidth() - 4.0) / 3.0;
                }
                object2 = object;
                if (bl) break block11;
                object3 = ((ColorUtil3)object2).gREENBLUEMode;
            }
            switch (((Enum)object3).ordinal()) {
                case 1: {
                    int n;
                    Object object6 = object;
                    block4: while (true) {
                        n = false;
                        do {
                            if (n != false) continue block4;
                            object6 = object6;
                            n = (int)(((ColorUtil3)object6).doubleValue + 1.0);
                        } while (bl);
                        break;
                    }
                    ((ColorUtil3)object6).doubleValue_1 = n;
                    return;
                }
                case 2: {
                    ((ColorUtil3)object).doubleValue_1 = (int)(((ColorUtil3)object).doubleValue * 2.0 + 2.0);
                    return;
                }
            }
            object2 = object;
        }
        ((ColorUtil3)object2).doubleValue_1 = 0.0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isHovered(double d, double d2) {
        long l = longValue ^ 0x20B4AAC7CE97L;
        double d3 = this.cipherUtil38_1.getDouble_31() + this.doubleValue_1;
        boolean bl = VoidUtil3.isEnabled_830();
        double d4 = d == d3 ? 0 : (d > d3 ? 1 : -1);
        if (!bl) return (boolean)d4;
        if (d4 >= 0) {
            double d5 = d - (d3 + this.method());
            d4 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
            if (!bl) return (boolean)d4;
            if (d4 <= 0) {
                double d6 = d2 - (this.cipherUtil38_1.getDouble_30() + ((VoidUtil3)this).doubleValue);
                d4 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                if (!bl) return (boolean)d4;
                if (d4 >= 0) {
                    double d7 = d2 - (this.cipherUtil38_1.getDouble_30() + ((VoidUtil3)this).doubleValue + this.getDouble_28());
                    d4 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                    if (!bl) return (boolean)d4;
                    if (d4 <= 0) {
                        return (3 & 5) != 0;
                    }
                }
            }
        }
        d4 = 0.0;
        return (boolean)d4;
    }

    @Override
    public double getDouble_28() {
        return 6.0;
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        Object object2;
        int n;
        int n2;
        ColorSetting colorSetting;
        Object object4;
        block35: {
            int n3;
            block36: {
                Object object3;
                int n4;
                boolean bl;
                long l;
                block37: {
                    block38: {
                        l = longValue ^ 0x32384A543860L;
                        bl = VoidUtil3.isEnabled_831();
                        ColorUtil3 colorUtil3 = object4;
                        object4 = object;
                        Object object5 = object = colorUtil3;
                        object4 = ((VoidUtil3)object5).getRenderer();
                        colorSetting = ((VoidUtil3)object5).cipherUtil38_1.colorSetting;
                        n4 = ((ColorUtil3)object5).boolValue;
                        if (bl) break block37;
                        if (n4 == 0) break block38;
                        n4 = colorSetting.isRainbow();
                        if (bl) break block37;
                        if (n4 != 0) {
                            ((ColorUtil3)object).boolValue = 5 >> 3;
                        }
                    }
                    n4 = ((ColorUtil3)object).boolValue;
                }
                if (!bl) {
                    if (n4 != 0) {
                        Object object6;
                        Object object7 = object;
                        double d3 = ((VoidUtil3)object).cipherUtil38_1.getDouble_31() + ((ColorUtil3)object7).doubleValue_1;
                        double d4 = MathUtils.clamp(d - d3, 0.0, ((ColorUtil3)object).method());
                        double d5 = d4 / ((ColorUtil3)object).method() * 255.0;
                        switch (((ColorUtil3)object7).gREENBLUEMode.ordinal()) {
                            case 0: {
                                colorSetting.setRed((int)d5);
                                object6 = object;
                                break;
                            }
                            case 1: {
                                colorSetting.setGreen((int)d5);
                                object6 = object;
                                break;
                            }
                            case 2: {
                                colorSetting.setBlue((int)d5);
                                object6 = object;
                                break;
                            }
                            case 3: {
                                colorSetting.setAlpha((int)d5);
                            }
                            default: {
                                object6 = object;
                            }
                        }
                        ColorUtil3.plainSite_884(((VoidUtil3)object6).cipherUtil38_1, -6245117561181753304L, l);
                    }
                    n4 = Color.BLACK.getRGB();
                }
                int n5 = n4;
                int n6 = 3 >> 2;
                switch (((ColorUtil3)object).gREENBLUEMode.ordinal()) {
                    case 0: {
                        n6 = Color.RED.getRGB();
                        object3 = object4;
                        break;
                    }
                    case 1: {
                        n6 = Color.GREEN.getRGB();
                        object3 = object4;
                        break;
                    }
                    case 2: {
                        n6 = Color.BLUE.getRGB();
                        object3 = object4;
                        break;
                    }
                    case 3: {
                        int n7 = 3 & 5;
                        n5 = new Color(n7, n7, n7, 3 ^ 3).getRGB();
                        n6 = ColorUtils.transparency((Color)colorSetting.getValue(), (int)longValue_1).getRGB();
                    }
                    default: {
                        object3 = object4;
                    }
                }
                object3.scissorBox(((ColorUtil3)object).doubleValue_1, ((VoidUtil3)object).doubleValue, ((ColorUtil3)object).doubleValue_1 + ((ColorUtil3)object).method(), ((VoidUtil3)object).doubleValue + ((ColorUtil3)object).getDouble_28());
                n3 = ((ColorUtil3)object).gREENBLUEMode.equals((Object)GREENBLUEMode.ALPHA);
                if (!bl) {
                    int n8;
                    if (n3 != 0) {
                        int n9 = n2 = 3 >> 2;
                        while ((double)n9 < ((ColorUtil3)object).getDouble_28()) {
                            int n10;
                            n = n2 / 3 % 2;
                            if (bl) break block35;
                            if (!bl) {
                                n10 = n == 0 ? 3 >> 1 : 0;
                            }
                            int n11 = n10;
                            int n12 = 2 & 5;
                            while ((double)n12 < ((ColorUtil3)object).method()) {
                                int n13;
                                int n8 = n13 / 3 % 2;
                                n8 = n11;
                                if (!bl) {
                                    int n14;
                                    double d3;
                                    if (!bl) {
                                        n8 = n8 != 0 ? 3 >> 1 : 0;
                                    }
                                    int n15 = n3 == n8 ? Color.LIGHT_GRAY.getRGB() : Color.WHITE.getRGB();
                                    double d5 = n13;
                                    d5 = ((VoidUtil3)object).doubleValue + (double)n2;
                                    if (n11 != 0) {
                                        d3 = 4.0;
                                        n14 = n15;
                                    } else {
                                        d3 = 3.0;
                                        n14 = n15;
                                    }
                                    object4.drawRectangle(d4, d5, 3.0, d3, n14);
                                    n12 = n13 += 3;
                                    continue;
                                }
                                break block36;
                            }
                            n9 = n2 += 3;
                        }
                    }
                    object4.popScissorBox();
                    object4.drawGradientRectangle(((ColorUtil3)object).doubleValue_1, ((VoidUtil3)object).doubleValue, ((ColorUtil3)object).doubleValue_1 + ((ColorUtil3)object).method(), ((VoidUtil3)object).doubleValue, ((ColorUtil3)object).method(), ((ColorUtil3)object).getDouble_28(), n5, n6);
                    int n8 = 3 ^ 3;
                    n8 = 1;
                }
            }
            n2 = n3;
            n = ((ColorUtil3)object).gREENBLUEMode.ordinal();
        }
        switch (n) {
            case 0: {
                n2 = colorSetting.getRed();
                object2 = object;
                break;
            }
            case 1: {
                n2 = colorSetting.getGreen();
                object2 = object;
                break;
            }
            case 2: {
                n2 = colorSetting.getBlue();
                object2 = object;
                break;
            }
            case 3: {
                n2 = colorSetting.getAlpha();
            }
            default: {
                object2 = object;
            }
        }
        double d9 = ((ColorUtil3)object2).doubleValue_1 + (double)((float)n2 / 255.0f) * ((ColorUtil3)object).method();
        object4.drawRectangle(d9 - 0.75, ((VoidUtil3)object).doubleValue, 1.0, 6.0, -1);
    }

    @Override
    public double method() {
        long l = longValue ^ 0x479209B585F0L;
        return this.doubleValue;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        long l = longValue ^ 0x3214640A026L;
        int n2 = n;
        ColorUtil3 colorUtil3 = this;
        colorUtil3.boolValue = 3 ^ 3;
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = longValue ^ 0xB5CFCC64852L;
        int n2 = n;
        ColorUtil3 colorUtil3 = this;
        colorUtil3.boolValue = 5 >> 2;
        super.mouseClicked(d, d2, n2);
        return (3 & 5) != 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[60];
        listOfString = new String[60];
        ColorUtil3.doVoid_713();
        long l = longValue ^ 0x2AD813D8BF0DL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 6255612014265402510L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                longValue_1 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                ColorUtil3.listOfString[3] = "java/lang/Boolean";
                ColorUtil3.listOfString[4] = "java/lang/Integer";
                ColorUtil3.listOfString[6] = "java/lang/Double";
                ColorUtil3.listOfString[10] = "java/lang/Void";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_329(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_856(long l, long l2) {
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
            case 0 -> 32;
            case 1 -> 2;
            case 2 -> 16;
            case 3 -> 45;
            case 4 -> 22;
            case 5 -> 51;
            case 6 -> 34;
            case 7 -> 38;
            case 8 -> 58;
            case 9 -> 28;
            case 10 -> 60;
            case 11 -> 48;
            case 12 -> 54;
            case 13 -> 49;
            case 14 -> 23;
            case 15 -> 61;
            case 16 -> 7;
            case 17 -> 43;
            case 18 -> 36;
            case 19 -> 20;
            case 20 -> 6;
            case 21 -> 15;
            case 22 -> 0;
            case 23 -> 30;
            case 24 -> 63;
            case 25 -> 62;
            case 26 -> 17;
            case 27 -> 35;
            case 28 -> 8;
            case 29 -> 9;
            case 30 -> 39;
            case 31 -> 24;
            case 32 -> 12;
            case 33 -> 53;
            case 34 -> 1;
            case 35 -> 50;
            case 36 -> 52;
            case 37 -> 5;
            case 38 -> 55;
            case 39 -> 31;
            case 40 -> 56;
            case 41 -> 57;
            case 42 -> 46;
            case 43 -> 59;
            case 44 -> 19;
            case 45 -> 13;
            case 46 -> 18;
            case 47 -> 40;
            case 48 -> 4;
            case 49 -> 47;
            case 50 -> 29;
            case 51 -> 33;
            case 52 -> 27;
            case 53 -> 41;
            case 54 -> 11;
            case 55 -> 3;
            case 56 -> 37;
            case 57 -> 25;
            case 58 -> 14;
            case 59 -> 42;
            case 60 -> 21;
            case 61 -> 44;
            case 62 -> 26;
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
        ColorUtil3.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_713() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "#x\u0016j\u0006\u0005?b\u00146\u001c\u0011/a_'\u0018\u0019)d\u0005j\u0015\u0000%$\u0002!\u0000\u0004%d\u0016j7\u001f e\u0003\u0017\u0011\u00048c\u001f#";
        objectArray[1] = "\u0014G/\u0013\u001di\tRw1\\d\u0011T";
        objectArray[2] = "\b\u0006:*\b\u001b\u0014\u001c8v\u0012\u000f\u0004\u001fsg\u0016\u0007\u0002\u001a)*\u0013\u0003\u0017\u0018s\u012c";
        objectArray[3] = Boolean.TYPE;
        ColorUtil3.listOfString[3] = "java/lang/Boolean";
        objectArray[4] = Integer.TYPE;
        ColorUtil3.listOfString[4] = "java/lang/Integer";
        objectArray[5] = "=k}^-\\!q\u007f\u00027H1r4\u00133@7wn^6D\"u4\u02e7";
        objectArray[6] = Double.TYPE;
        ColorUtil3.listOfString[6] = "java/lang/Double";
        objectArray[7] = ")A\\6{Q5[^jaE%X\u0015{eM#]O6`I6_\u0015\u03c6";
        objectArray[8] = "\u0001\\1Y[\\\u001dF3\u0005AH\rEx\u0014F[\u000b\u0000#\u0003@E\u001d\u0000\u001b\u0016]A;Z?\u001bZ";
        objectArray[9] = "ub}*yhix\u007fvc|y{4ggt\u007f~n*bpj|4\u054d";
        objectArray[10] = Void.TYPE;
        ColorUtil3.listOfString[10] = "java/lang/Void";
        objectArray[11] = "8\u0006W3#>$\u001cUo9*4\u001f\u001e~=\"2\u001aD30;>ZBx?/2\u0006\u001eT\u0002(>\u0007Cr#*5\u0018U";
        objectArray[12] = "N.\u0000R\u0017\u0006N.\u0017\u000e\u001b\tTe\u0017\u0010\u001b\u001cS\u0014EIK";
        objectArray[13] = "4BB\u0019{)(X@Ea=8[\u000bTe5>^Q\u0019h,2\u001eWRg8>B\u000b~[95T@El.it";
        objectArray[14] = "pL\u0006V\fD{C\u0017\u0019mJpH\u0013C";
        objectArray[15] = "\u0002AO)4i\u001e[Mu.}\u000eX\u0006d*u\b]\\)/q\u001d_\u0006\u015a";
        objectArray[16] = "YY7W\u001axEC5\u000b\u0000lU@~\u001a\u0007\u007fS\u0005%\r\u0001aE\u0005\u0013\u0016\u0004bD~$\u0010\u0004~";
        objectArray[17] = "@\u0001\u007fH\u0003~K\u0019zq\u0003aX$s\u0015\u0011a$\u0001z\u001d\u0015|CG|\u000el";
        objectArray[18] = "-@Nf:P.\u0000Dt\\\u012a\u0017CAp&]+\u0013Bw=7";
        objectArray[19] = "?\fp9F]4\u0014u\u0000FB'=q}D/`H+9SDe\u0013s~)";
        objectArray[20] = "9S[2[Ha\\_2b\u00d3P\r\n$RD3[\r`\u001f'";
        objectArray[21] = ").:\r5d++iQI\u01ab\u0012hi\u0012yvq>nV4";
        objectArray[22] = "Z9GX^[X<\u0014\u0004\"\u0181a\u007f\u0014G\u0012I\u0002)\u0013\u0003_*";
        objectArray[23] = "7\b\u0004e\u0000\\5\rW9|\u027b\fH^y\u0006G0\u0018]~\u001d";
        objectArray[24] = "B\u0017\u001dT4\u0007@\u0012N\bH\u02d4yQWU+M\bTG\\\"";
        objectArray[25] = "]c#Z\u001dbV{&c\u001d}EQ\"\u001b\u0012y9#y]KjR&\"\u0005\f\u0010";
        objectArray[26] = "\u0015IhTY8O_bA$4L]uK$cAN PG5F\nm3\u00186R\u0004sPN1\u0016I\u0010\u000fM%\u0018WsYJaU4,Z^oKWz]\u001a\"(";
        objectArray[27] = "U\u001f\u0016\u0017>m^\u0007\u0013.0dk\r\u0012H;xNdIN(e[X\u0019M/~1";
        objectArray[28] = "<;x\u001dM\u0012>>+A1\u0483\u0007}+\u0002\u0001\u0000d+,FLc";
        objectArray[29] = "]Y\u0012M\u001b ^\u0019\u0018_}\u01edg^\u0001\u001c\u0007;\u0001XGP\u0004";
        objectArray[30] = "\u001ay>!\u000f*\u001c?r\"s\u03ce$:c1Ov\u0019`z6\u0002L";
        objectArray[31] = "j\u000eA[KF:BY\u001c)\\=H}HH_!W\\iNTZ\u000fEI\u0015\u001egU\\NX$";
        objectArray[32] = "V\u0011#xK^T\u0014p$7Fm[erV\u0010\n\u0019\u007fqM/]\u0017v|\bH\u001f\rug7";
        objectArray[33] = "K4\u001b'\u0013)@,\u001e\u001e\u00136S\u0000\u0004s\u0011=/tA E!Dq\u001ax\u0002[";
        objectArray[34] = "z(vbQ=yh|p7\u0445@+ytM0|{zsVZ";
        objectArray[35] = ",'J\u0016\u00136)7C\u001f(\u000eT\u000fn<({`3MNY~p:D";
        objectArray[36] = "|;UA^\b:=F8a5J\u0016\u007f8U\u000fk\"I_\u0013\tx";
        objectArray[37] = "\u001c`z3FyZfiJ|Z:M\u00161Vr\u001epqwPa";
        objectArray[38] = "x_B~~9sGGGj&`nC:|K'\u001b\u0019~k \"@A9\u0011t\u007fN\u001b},.fIVG";
        objectArray[39] = " ja[\u000eU\"o2\u0007r\u012e\u001b,2DBGxz5\u0000\u000f";
        objectArray[40] = "DVm\u001b1O\u0014\u001au\\SV\u001f\tq\u00184W>\u000fzcoD\u000eXi\u00009CJ\u0015\n_:WD\u000bi\t=\u0013\th6\n)\u001d\u0017\u000b`\rmPtTc\u0019cN\u0017\u0002d].-K\u000b`_i\u0010\u0011\u0012g\u0012S";
        objectArray[41] = "r/=&\u000bA4)._!kEO*?\u0017_y(l9\u0004";
        objectArray[42] = "\u000bml\t95\r+ \nE\u02555u)\u0016|<G~1\u0013";
        objectArray[43] = "\u001cR\u0007W\u0007XL[\u0003ZkQWR\u0001v\u0011TAZ\u0013_\u0017g@P\u0002P\rRIV~\u0005\u0002G\u001dX\u001dS\u0005\u0003P;BP\u0011\rNX\u0014WU@-\u0007\u0017C[^NQ\u0010\u0007\u0016=\u0011R\u0004\t\b^GU@Dk\u0001DANZ\bWC\u0005\u00039WTW\u000b\u001dZ\u0001S\u0013F~\u0002T\u0003\u0014A\u0015\u0007\u000f[S;E\u0006U\u0004WP@]\rC-\u0004\u001dSW\u0007\u0010^\u0004T\u001a=";
        objectArray[44] = "\u0010B7V's\u001bZ2o3l\bc?\u0003H:K\u0007k\u0015#?\u0010_,owb\u001e\u0005hR-{\u0019HR";
        objectArray[45] = "71f>m\u0000<)c\u0007y\u001f/\u0003g\u007fb\u001bSq<9;\b8tga|rl)i;8O60nv\u0002";
        objectArray[46] = "V%Rw?\u0010S5[~\u0004\f\u0013(_p\u007fa\u0003oQjc\u0001Z?T(\u0004[\n,L~8\u000b\t+W\u0014";
        objectArray[47] = "Od!u|~D|$LhaWP>!~j+${r*v@! *m\f\u0014|.p)1Ne)=\u0013";
        objectArray[48] = "2|V\u0000J7tzEye\u0010\b@wyA0%eJ\u001e\u000766";
        objectArray[49] = "_=4YKk\\}>K-c\bx\u0001[K`\b~6L-=\f}5ZHm\u0005y86";
        objectArray[50] = "r\u001c^uHQ4\u001aM\fW[u&}F8\r6B\u000bvS\bm\u001aL\f";
        objectArray[51] = "W\u0016\u0016~Y8\u0007\u001f\u0012s51\u001c\u0016\u0010JX6\u001a\u0016\t\u007fQ0fC\u0006j\u0005>\u0005\u0015\u0001.H]Z\u0016\u0015 V>\f\u0011Qm5a\u000f\u0005_sV7\bA\u0012\u0010\t4\u001cO\fs_3X\u0002o+\nc_\u0005\u0004.Q;\u0018\u007fPs_a\\B\njX,f";
        objectArray[52] = "NX\u0003)z\u001e\u0016W\u0007)C\u01d7'\u0006R?s\u0012DPU{>q";
        objectArray[53] = "TC  ?\u0014\u0012E3Y\u00057fh\u000fY4\u0013CZ<>r\u0015P";
        objectArray[54] = "Zn^aK\u000e\u001chM\u0018\u007f(nNnOt3h_2c[\u0005X~U%]\u0016";
        objectArray[55] = "\u0018M|td\u0014\n\u001d=$XR\b\u0018'n G\b\u001c'~).\t\u0011-l(IO\u0017>\u0015c\u0011LH;~fJ\u0014\u000fAn8B\u000b\u0001&(>Qr";
        objectArray[56] = "I5\\=/\u0013\u0011:X=\u0016\u0013M+;0z\u0000@WX8lLC4\u000e?(\u0001 ";
        objectArray[57] = "#4I\t5Z&$@\u0000\u000eLe(L\fgO\u001f\u007f\u0012T7QtzI\fp+";
        objectArray[58] = "|*\fMiG\u007fj\u0006_\u000f\u01bcF/\nX?C%y\r\u001cr";
        Object[] objectArray2 = objectArray;
        objectArray[59] = "\tQ\u0006gvk\u0002I\u0003^vt\u0011p\u000e2\u0019\"R\u0014Z$r'\tL\u001d^";
    }

    private static Class calcClass_630(long l, long l2) {
        Class<?> clazz = null;
        int n = ColorUtil3.calcInt_856(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ColorUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1890(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1891(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1892(long l, long l2) {
        int n = ColorUtil3.calcInt_856(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorUtil3.calcClass_630(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorUtil3.calcClass_630(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorUtil3.calcField_1890(clazz3, string2, clazz2)) != null) {
                    ColorUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorUtil3.calcField_1891(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorUtil3.calcClass_630(1023191486819680L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1890(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1891(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1892(long l, long l2) {
        int n = ColorUtil3.calcInt_856(l, l2);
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
                clazz3 = ColorUtil3.calcClass_630(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorUtil3.calcClass_630(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorUtil3.calcMethod_1890(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorUtil3.calcClass_630(1023191486819680L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorUtil3.calcMethod_1891(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorUtil3.calcClass_630(1023191486819680L, 0L);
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

    private static MethodHandle calcMethodHandle_630(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'l' || c == '\u00ea' || c == '\u00fe' || c == '\u00ba') {
                field = ColorUtil3.calcField_1892(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'l' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ea' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fe' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ColorUtil3.calcMethod_1892(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_853(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ColorUtil3.calcMethodHandle_630(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_964(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ CallSite plainSite_884_init() {
        return ColorUtil3.calcCallSite_964(MethodHandles.lookup(), "\u00fc", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)V", null));
    }

    private static /* synthetic */ void plainSite_884(Object object, long l, long l2) {
        ((CipherUtil38)object).doVoid_1063();
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ColorUtil3.class, "calcObject_853", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

