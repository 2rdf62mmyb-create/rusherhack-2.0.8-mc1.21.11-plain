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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.impl.CharacterUtil;
import org.rusherhack.client.impl.RIGHTBOTTOMMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public abstract class ScaledElementBaseUtil
extends ScaledElementBase
implements IRenderable2D,
IClickable,
ITypeable,
ITickable {
    public static final Color CONST_3690;
    private RIGHTBOTTOMMode rIGHTBOTTOMMode;
    public final Animation animation;
    private boolean boolValue;
    private boolean boolValue_1;
    private boolean boolValue_2;
    private static final long longValue;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public abstract void method(RenderContext var1, double var2, double var4, double var6, double var8);

    public boolean isEnabled_2086() {
        return (2 ^ 3) != 0;
    }

    public boolean isEnabled_2087() {
        long l = longValue ^ 0x63B1848EC7AL;
        return this.boolValue;
    }

    public void setBool_39(boolean bl) {
        long l = longValue ^ 0x36C0025E8542L;
        boolean bl2 = bl;
        ScaledElementBaseUtil scaledElementBaseUtil = this;
        scaledElementBaseUtil.boolValue_2 = bl2;
    }

    public double getDouble_36() {
        return 3.0;
    }

    public double getDouble_32() {
        long l = longValue ^ 0xE063F8954A6L;
        return this.animation.get();
    }

    @Override
    public boolean charTyped(char c) {
        char c2 = c;
        ScaledElementBaseUtil scaledElementBaseUtil = this;
        return 3 >> 2;
    }

    public boolean isEnabled_2090() {
        return (3 & 5) != 0;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void render(RenderContext var1_1, double var2_2, double var4_3) {
        block9: {
            var6_4 = ScaledElementBaseUtil.longValue ^ 86109326833943L;
            var8_5 = CharacterUtil.getStringArray_11();
            var14_6 /* !! */  = this;
            if (!var14_6 /* !! */ .isEnabled_2086()) ** GOTO lbl-1000
            v0 = var9_7 = Globals.Minecraft.method_22683();
            var10_9 = (double)v0.method_4486() / 2.0;
            var12_10 = (double)v0.method_4502() / 2.0;
            this = var14_6 /* !! */ .getRIGHTBOTTOMMode();
            block0 : switch (this.ordinal()) {
                case 0: {
                    v1 = var14_6 /* !! */ ;
lbl12:
                    // 2 sources

                    while (true) {
                        v2 = var14_6 /* !! */ ;
                        v2.setX(0.0);
                        v2.setY(var12_10 - var14_6 /* !! */ .getScaledHeight() / 2.0);
                        break block0;
                        break;
                    }
                }
                case 1: {
                    v1 = var14_6 /* !! */ ;
                    v3 = var14_6 /* !! */ ;
                    v3.setX((double)var9_7.method_4486() - var14_6 /* !! */ .getScaledWidth());
                    v3.setY(var12_10 - var14_6 /* !! */ .getScaledHeight() / 2.0);
                    break;
                }
                case 2: {
                    v1 = var14_6 /* !! */ ;
                    v4 = var14_6 /* !! */ ;
                    v4.setX(var10_9 - v4.getScaledWidth() / 2.0);
                    v5 = var14_6 /* !! */ ;
                    v5.setY((double)var9_7.method_4502() - v5.getScaledHeight());
                    if (var8_5 != null) break;
                    Setting.setBool_49(Setting.isEnabled_2549() == false);
                    ** continue;
                }
                case 3: {
                    v6 = var14_6 /* !! */ ;
                    v6.setX(var10_9 - v6.getScaledWidth() / 2.0);
                    var14_6 /* !! */ .setY(0.0);
                }
                default: lbl-1000:
                // 2 sources

                {
                    v1 = var14_6 /* !! */ ;
                }
            }
            var9_8 = v1.getScale();
            v7 = var14_6 /* !! */ ;
            v7.boolValue = v7.isHovered(var2_2, var4_3);
            var12_11 = v7.getInt_68();
            var13_12 = ColorUtils.transparency(v7.getColor().getRGB(), 1.0f);
            this = v7.getRenderer();
            var11_13 = var1_1.pose();
            v8 = var15_14 = this.isBuilding();
            if (var8_5 != null) {
                if (!v8) {
                    this.begin(var1_1.graphics(), var14_6 /* !! */ .getFontRenderer());
                }
                var11_13.pushMatrix();
                var11_13.translate((float)var14_6 /* !! */ .getX(), (float)var14_6 /* !! */ .getY());
                var11_13.scale((float)var9_8, (float)var9_8);
                var14_6 /* !! */ .doDouble_6(0.0, 0.0, var14_6 /* !! */ .getWidth(), var14_6 /* !! */ .getHeight(), var12_11, var13_12, (IRenderer2D)this);
                var14_6 /* !! */ .method(var1_1, 0.0, 0.0, var2_2, var4_3);
                var11_13.popMatrix();
                v8 = var15_14;
            }
            if (v8) break block9;
            this.end();
        }
    }

    @Override
    public void tick() {
    }

    public abstract Color getColor();

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = longValue ^ 0x773455440925L;
        String[] stringArray = CharacterUtil.getStringArray_11();
        int n2 = n;
        ScaledElementBaseUtil scaledElementBaseUtil = this;
        int n3 = scaledElementBaseUtil.isEnabled_2087();
        if (stringArray != null) {
            if (n3 != 0) {
                boolean bl = 4 ^ 5;
                ScaledElementBaseUtil scaledElementBaseUtil2 = scaledElementBaseUtil;
                scaledElementBaseUtil2.setBool_33(5 >> 2);
                scaledElementBaseUtil2.setBool_39(bl);
                return bl;
            }
            boolean bl = 5 >> 3;
            scaledElementBaseUtil.setBool_33(bl);
            scaledElementBaseUtil.setBool_39(bl);
            n3 = 2 & 5;
        }
        return n3 != 0;
    }

    public boolean isEnabled_11() {
        long l = longValue ^ 0x5167870C2B4DL;
        return this.boolValue_1;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        ScaledElementBaseUtil scaledElementBaseUtil = this;
        return (2 & 5) != 0;
    }

    public boolean isEnabled_10() {
        return (2 & 5) != 0;
    }

    public void setBool_33(boolean n) {
        ScaledElementBaseUtil scaledElementBaseUtil;
        long l = longValue ^ 0x79DA4E9E4B3AL;
        String[] stringArray = CharacterUtil.getStringArray_11();
        int n2 = n;
        ScaledElementBaseUtil scaledElementBaseUtil2 = scaledElementBaseUtil = this;
        if (stringArray != null) {
            if (scaledElementBaseUtil2.boolValue_1 == n2) {
                return;
            }
            scaledElementBaseUtil2 = scaledElementBaseUtil;
            scaledElementBaseUtil.boolValue_1 = n2;
        }
        Animation animation = scaledElementBaseUtil2.animation;
        int n3 = n2;
        if (stringArray != null) {
            n3 = n3 == 0 ? 5 >> 2 : 0;
        }
        animation.setDirection(n3 != 0).play();
    }

    public ScaledElementBaseUtil() {
        long l = longValue ^ 0x57528255A404L;
        String[] stringArray = CharacterUtil.getStringArray_11();
        ScaledElementBaseUtil scaledElementBaseUtil = this;
        this.rIGHTBOTTOMMode = RIGHTBOTTOMMode.TOP;
        this.boolValue_1 = 3 & 4;
        scaledElementBaseUtil.boolValue = this.boolValue_1;
        scaledElementBaseUtil.boolValue_2 = 3 ^ 3;
        ScaledElementBaseUtil scaledElementBaseUtil2 = this;
        scaledElementBaseUtil.animation = new Animation(Easing.LINEAR, longValue_1);
        if (Setting.isEnabled_2549()) {
            CharacterUtil.setStringArray_11(new String[2]);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-1090625567964705805L, 6394576784468524011L, MethodHandles.lookup().lookupClass()).calcLong_10(230528371187456L);
        listOfObject = new Object[88];
        listOfString = new String[88];
        ScaledElementBaseUtil.doVoid_998();
        long l = longValue ^ 0x3B99BF83F606L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 2015179293443149872L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                longValue_1 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                CONST_3690 = new Color(0.0f, 0.0f, 0.0f, 0.5f);
                ScaledElementBaseUtil.listOfString[1] = "java/lang/Double";
                ScaledElementBaseUtil.listOfString[3] = "java/lang/Integer";
                ScaledElementBaseUtil.listOfString[8] = "java/lang/Boolean";
                ScaledElementBaseUtil.listOfString[13] = "java/lang/Void";
                ScaledElementBaseUtil.listOfString[15] = "java/lang/Float";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    public RIGHTBOTTOMMode getRIGHTBOTTOMMode() {
        long l = longValue ^ 0x2B684864AE6FL;
        return this.rIGHTBOTTOMMode;
    }

    @Override
    public double getX() {
        long l = longValue ^ 0x63C2E74AD297L;
        ScaledElementBaseUtil scaledElementBaseUtil = this;
        double d = super.getX();
        ScaledElementBaseUtil scaledElementBaseUtil2 = this;
        double d2 = scaledElementBaseUtil.getWidth() - scaledElementBaseUtil2.getDouble_36();
        switch (scaledElementBaseUtil2.getRIGHTBOTTOMMode().ordinal()) {
            case 0: {
                return d - d2 + d2 * this.getDouble_32();
            }
            case 1: {
                return d + d2 - d2 * this.getDouble_32();
            }
        }
        return d;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isHovered(double d, double d2) {
        long l = longValue ^ 0x5CDC03458FE0L;
        String[] stringArray = CharacterUtil.getStringArray_11();
        double d3 = d - this.getX();
        double d4 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
        if (stringArray == null) return (boolean)d4;
        if (d4 >= 0) {
            double d5 = d - (this.getX() + this.getScaledWidth());
            d4 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
            if (stringArray == null) return (boolean)d4;
            if (d4 <= 0) {
                double d6 = d2 - this.getY();
                d4 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                if (stringArray == null) return (boolean)d4;
                if (d4 >= 0) {
                    double d7 = d2 - (this.getY() + this.getScaledHeight());
                    d4 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                    if (stringArray == null) return (boolean)d4;
                    if (d4 <= 0) {
                        return (3 & 5) != 0;
                    }
                }
            }
        }
        d4 = 0.0;
        return (boolean)d4;
    }

    public int getInt_68() {
        long l = longValue ^ 0x3B13EF24AA45L;
        return CONST_3690.getRGB();
    }

    public void doDouble_6(double d, double d2, double d3, double d4, int n, int n2, IRenderer2D object) {
        long l = longValue ^ 0x7D3B851C0DEL;
        String[] stringArray = CharacterUtil.getStringArray_11();
        ScaledElementBaseUtil scaledElementBaseUtil = object2;
        Object object2 = object;
        object = scaledElementBaseUtil;
        if (stringArray != null) {
            if (((ScaledElementBaseUtil)object).isEnabled_2090()) {
                int n3;
                float f;
                Object object3;
                Object object4 = object;
                double d5 = ((ScaledElementBaseUtil)object4).getDouble_36();
                switch (((ScaledElementBaseUtil)object4).getRIGHTBOTTOMMode().ordinal()) {
                    case 0: {
                        d -= d5;
                        d3 += d5;
                        object3 = object2;
                        break;
                    }
                    case 1: {
                        d3 += d5;
                        object3 = object2;
                        break;
                    }
                    case 2: {
                        d4 += d5;
                        object3 = object2;
                        break;
                    }
                    case 3: {
                        d2 -= d5;
                        d4 += d5;
                    }
                    default: {
                        object3 = object2;
                    }
                }
                if (((ScaledElementBaseUtil)object).isEnabled_10()) {
                    f = 1.0f;
                    n3 = n;
                } else {
                    f = 0.0f;
                    n3 = n;
                }
                object3.drawRoundedRectangle(d, d2, d3, d4, d5, f, n3, n2);
                return;
            }
            object2.drawRectangle(d, d2, d3, d4, 1.0f, n, n2);
        }
    }

    public void setRIGHTBOTTOMMode(RIGHTBOTTOMMode object) {
        long l = longValue ^ 0xC9F42054240L;
        ScaledElementBaseUtil scaledElementBaseUtil = object2;
        Object object2 = object;
        object = scaledElementBaseUtil;
        ((ScaledElementBaseUtil)object).rIGHTBOTTOMMode = object2;
    }

    public boolean isEnabled_2094() {
        long l = longValue ^ 0x6DE6B00CFE91L;
        return this.boolValue_2;
    }

    @Override
    public double getY() {
        long l = longValue ^ 0x6E6CB064BED7L;
        ScaledElementBaseUtil scaledElementBaseUtil = this;
        double d = super.getY();
        ScaledElementBaseUtil scaledElementBaseUtil2 = this;
        double d2 = scaledElementBaseUtil.getHeight() - scaledElementBaseUtil2.getDouble_36();
        switch (scaledElementBaseUtil2.getRIGHTBOTTOMMode().ordinal()) {
            case 2: {
                return d + d2 - d2 * this.getDouble_32();
            }
            case 3: {
                return d - d2 + d2 * this.getDouble_32();
            }
        }
        return d;
    }

    private static IdentifierException calcclass_151_473(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1242(long l, long l2) {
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
            case 0 -> 29;
            case 1 -> 57;
            case 2 -> 52;
            case 3 -> 17;
            case 4 -> 62;
            case 5 -> 34;
            case 6 -> 25;
            case 7 -> 9;
            case 8 -> 30;
            case 9 -> 16;
            case 10 -> 44;
            case 11 -> 53;
            case 12 -> 63;
            case 13 -> 18;
            case 14 -> 8;
            case 15 -> 26;
            case 16 -> 43;
            case 17 -> 59;
            case 18 -> 45;
            case 19 -> 7;
            case 20 -> 11;
            case 21 -> 54;
            case 22 -> 55;
            case 23 -> 32;
            case 24 -> 20;
            case 25 -> 38;
            case 26 -> 22;
            case 27 -> 24;
            case 28 -> 37;
            case 29 -> 56;
            case 30 -> 1;
            case 31 -> 40;
            case 32 -> 60;
            case 33 -> 12;
            case 34 -> 51;
            case 35 -> 21;
            case 36 -> 3;
            case 37 -> 15;
            case 38 -> 2;
            case 39 -> 13;
            case 40 -> 46;
            case 41 -> 36;
            case 42 -> 61;
            case 43 -> 39;
            case 44 -> 0;
            case 45 -> 6;
            case 46 -> 41;
            case 47 -> 35;
            case 48 -> 33;
            case 49 -> 49;
            case 50 -> 23;
            case 51 -> 28;
            case 52 -> 27;
            case 53 -> 48;
            case 54 -> 5;
            case 55 -> 31;
            case 56 -> 19;
            case 57 -> 42;
            case 58 -> 58;
            case 59 -> 50;
            case 60 -> 4;
            case 61 -> 47;
            case 62 -> 10;
            default -> 14;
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
        ScaledElementBaseUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_998() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "g\u0010kJ^D{\ni\u0016DPk\t\"\u0007@Xm\fxJE\\x\u000e\"\u0496";
        objectArray[1] = Double.TYPE;
        ScaledElementBaseUtil.listOfString[1] = "java/lang/Double";
        objectArray[2] = "@\u000b^l?-\\\u0011\\0%9L\u0012\u0017!!1J\u0017Ml$5_\u0015\u0017\u0263";
        objectArray[3] = Integer.TYPE;
        ScaledElementBaseUtil.listOfString[3] = "java/lang/Integer";
        objectArray[4] = "~3v\u0017d;~3aKh4dxaUh!c\t3\f8";
        objectArray[5] = "\u0011Bb\u001a{D\rX`FaP\u001d[+WeX\u001b^q\u001ahA\u0017\u001ep]'t\u0012UhQgE<QvQ";
        objectArray[6] = "G\b\u001eN\u0004[[\u0012\u001c\u0012\u001eOK\u0011W\u0003\u0019\\MT\u0018\u000e\u001fCI\u000e\u0010\u000f\u0018\u0000i\u0014\u0010\r\u0017ZA\u0015\u0017";
        objectArray[7] = "@\u001aj7/J\\\u0000hk5^L\u0003#z2MJF~|)KF\u0006j7\u000eZ[\u001cdw:";
        objectArray[8] = Boolean.TYPE;
        ScaledElementBaseUtil.listOfString[8] = "java/lang/Boolean";
        objectArray[9] = "n\u0015=A%fr\u000f?\u001d?rb\ft\f;zd\t.A>~q\u000bt\u0113";
        objectArray[10] = "\u0018W\u001a\u0005Uimw\u0011\nD&\u0010o\u0002\rMox";
        objectArray[11] = "fq\u00003y\u0007zk\u0002oc\u0013jhI~d\u0000l-\u0006sb\u001fhw\u000ere\\Lb\u0014te\u0015";
        objectArray[12] = "7\u001e7\f\u0013\\B><\u0003\u0002\u0013?&/\u0004\u000bZW";
        objectArray[13] = Void.TYPE;
        ScaledElementBaseUtil.listOfString[13] = "java/lang/Void";
        objectArray[14] = "H}^fUHTg\\:O\\Dd\u0017+KTBaMfFMN!K-IYB}\u0017\u0001uXIk\\:BO\u0015K";
        objectArray[15] = Float.TYPE;
        ScaledElementBaseUtil.listOfString[15] = "java/lang/Float";
        objectArray[16] = ",E  \u0012M0_\"|\bY \\im\fQ&Y3 \u0001H*\u00195k\u000e\\&EiG2]-S\"|\u0001Z/RuJ";
        objectArray[17] = "\u000e {u<^\u0012:y)&J\u0002928\"B\u0004<hu/[\b|i2`x\u00023p>*n\r7q> _#3o>";
        objectArray[18] = "!!\u000fS%p#?F0.k<:\u0010N7-(\u0000\u001c\u001c,t";
        objectArray[19] = ",I\r}S[1\\U_\u0012V)Z";
        objectArray[20] = "\"$\u001fJ>V\"$\b\u00162Y8o\b\b2L?\u001eXWa";
        objectArray[21] = "\t\u0011\u001ajHA\u0015\u000b\u00186RU\u0005\bS'V]\u0003\r\tj[D\u000fM\u000f!TP\u0003\u0011S\"UZ\u0012M4\u0002UZ\u00121\u0018*^Q\u0014\u0006\u000f";
        objectArray[22] = "c(v^,Kc(a\u0002 Dyca\u001c Q~\u00123@u\u0013";
        objectArray[23] = "=cz<+N!yx`1Z1z3q5R7\u007fi<8K;?ow7_7c3@<U6toQ6U&tef";
        objectArray[24] = "fz\u0017/KEdd^L@^{a\b2Y\u0018o";
        objectArray[25] = "5QS?\n.5QDc\u0006!/\u001aD}\u00064(k\u0014 W";
        objectArray[26] = "!y\u0017|Zf=c\u0015 @r-`^1Dz+e\u0004|Ic'%7>Gq/g\u0003";
        objectArray[27] = ".\\&zXU2F$&BA\"Eo7ER$\u00004 CL2\u0000\u0002;FO3{5=FS";
        objectArray[28] = "iSi\u0004mqb\\xK\f\u007fiW|\u0011";
        objectArray[29] = "^Te\u0014\u0015\u001d\u0016N>l\u0019\u0014/I~\u0001\u0002\u0002\u0003.x\u0006@\u0010RSc\u0006\u0005o\u0017D8\u0013E\u0012\fD}lE\f\tWmR\u0012\u000f\u0013S\u0000";
        objectArray[30] = "S,/y)p\u00030o0Y T=\u0005d?#T;2sY&\t,o2ip\u0006z/\t";
        objectArray[31] = "KOP|J1\u0003U\u000b\u0004\u047eCGVS}J}\u0010UIy'";
        objectArray[32] = "'ch\u0005Aboy3}\u01e3\u0010*(rAH{(wj\u001d";
        objectArray[33] = "D>|\u001e1\u001c\f$'f\u00b9nH'\u007f\u001f1P\u001f$e\u001b\\";
        objectArray[34] = "m8yUt\n8\u007fi\u0010\u000e-\u0013\u001d\u0002\u0014s\n,?yA4\u001ai";
        objectArray[35] = "^`K>= \u0016z\u0010F\u03e0RU'K6 o_q\u0012?P";
        objectArray[36] = "\b\u0010O\u000es+^\u001f\u0019NHq\fOCXHv_\\^\u0004+f^FY>%a\u000f\\\u001aL4k\u0006N\"\u000fr+^@\u0012Y3w[ ";
        objectArray[37] = "|/1\u0012\u001bS('?OiN\u007f7 \u0010\u0005|.wpIi\u0011/.0\u0007T\u001byw9w";
        objectArray[38] = "0p3H\frxjh0\u0387\u0000y`nO\\}b`+0";
        objectArray[39] = "D\u007fik+'\u0010ze,\u0015xQ||rt|P\u0015i,ik\u0011vy-sl+";
        objectArray[40] = "\u0012\u0017E`\u0000qZ\r\u001e\u0018\u0226\u0003[\u0007\u0018gP~@\u0007]\u0018\u0015i\u001b\u0012\u001de\u000ei^mXrU|\u001e\u0010Cr\u0010\u0003[\u0007\u0018gP~@\u0007]\u0018W>F\u001dP%]h\u001f\u0014 \"PfS\u001d\u001d(\u0006?ZmI(\u00003\u0018]\u001f'Vs#\\\u001a(Rc\u0013\n[tW\u0003";
        objectArray[41] = "V^;O;a\u001eD`7\u0546\u0013\bN3Nh#\\K?\tVk\r\u001c!\n+p\rY^O<+\u0018\u0019#T<ng\\4\u000f).\u001aG4JVk\r\u001c!\n+p\rY^\u0006l#XDnP-\u007f]$";
        objectArray[42] = "\u001a9W\u0010l+J%\u0017Y\u001c{\u001d(i\u0007zh*9A\fqn\u001d.'\rfz\flU\u001cls\u001eT";
        objectArray[43] = "\u0006,6E[\u001c\u0004s.\u0019?\fWa\u0005\u0018E\u001aQa(\u001eYw\u0007~/\u0000RIP}5\u0004?K\u000bbu\u001dTITz)y";
        objectArray[44] = ">\n;C\f;v\u0010`;\u056aI2\u00138B\fwe\u0010\"Fax5@a[Q.t\u001cd;";
        objectArray[45] = "\u000bw;[\n\u001b_%6X7\u01966u'\u0000N\u001f\b\"$\u001aJr\u0007rtYWBQ3(\\7";
        objectArray[46] = "P])2\u0018\u0000\u0018GrJ\u01abr\u0019Mt5H\u000f\u0002M1J";
        objectArray[47] = "Q\u001c)\u0010k^\u0019\u0006rhiA\u001c6L\u0010l\u0014\u001f[1\u000blQ`";
        objectArray[48] = "\"\u0010V\u0000CQ/\b\u0007\u0015?P%\u0012f\u0001V[%nE\u0000\u0007@u\u0013^\u0000B?";
        objectArray[49] = "\u0003e4*>5Ujbj\u0005h\f9Y+?5U5i}~iPU";
        objectArray[50] = ";I\n\\ ;o\u001b\u0007_\u001d\u0553\u0006K\u0016\u0007d?8\u001c\u0015\u001d`R";
        objectArray[51] = "\\obVw ^0z\n\u00133\u00047lj/z\u001fby\u0001-%\u0007>\u001d";
        objectArray[52] = "\u0014\u000b-%\u000bhAL=`qtW\u001a7;\u0018w-Lk8\u0001c\u0010F=a\b\u0013";
        objectArray[53] = "\u000fP\u000eu\\\u0005GJU\r\u04daw\u0003I\rt\\ITJ\u0017p1F\u0004\u001aTm\u0001\u0010EFQ\r";
        objectArray[54] = ":M\u0012 N#nH\u001egpk2\\\u0012Y\u001bomD\u001c+\t/+H\u007f";
        objectArray[55] = "\u000fkdX7]\u001d+\"TTT\u000f~8VTE]ld\u00038M\u0005i9;>\u0016\u001f/dW6N\u001ar\\[dH\u0006y2\u0001%\u0010\u0001\u0017";
        objectArray[56] = "h%\u0010_\u0007bi3O\u00026p>\"ybNak!\u0015\u001fUa.^\u0019X\u000643nO\u0019Z1S";
        objectArray[57] = "%w\f\u001aTbsxZZo>6.\u001ep\u000290.\u0007E\u000b?L?\u000b\u0012\u0010o1$\u000bWo*&\u007f\u001e\u0017\u00121&:aR\u0005j3z\u001cI\u0005/L?\u000b\u0012\u0010o1$\u000bWo8u<Y\u0012\u00030-9\u0004*Uo)7\u0011\u0017_9p>a\u0010R7<7\\\u001a\u0004n5GP\u0010_m,w\u0006Q\u0003hL";
        objectArray[58] = "\u000b?\u0007(B[]0Qhy\n\u0019E\u0017y\u001d\u0007\u0003i\u0005\u0018D\b\u0004v\u0007&\u0013\u000b\u001erj";
        objectArray[59] = "L\u000b}IZ7W\u0013a\u0015#7A\u000f{\u0012O\u0005\u0016I%E\u0018RB\u0017j\u0010Q*\u0016\u001fdM#";
        objectArray[60] = "Wf+g\r\u001aE&mkn\u0014Fsu\u007f\n\u0001@w\u0013nW\u0013\u0004\"\u007ff\u000f\u0016Y\u001ay=\u0015P\u0004vqe\u0010\r<z#c\f\u0006R b;\u000bh";
        objectArray[61] = "\u0014!k17E\\;0I\u05017\u001c&u1 LIaetZ";
        objectArray[62] = "40\u00001\u0002\"&pF=a(\"7X\u0017\b,%-HR\n,g/[ \u0018l!#8";
        objectArray[63] = "(=\b\rlO`'Su\u0543=$$\u000b\fl\u0003s'\u0011\b";
        objectArray[64] = "n|\u0001\u0007\u0002?oj^Z398{f[_*5\u0007AP\u000b)hzZPNV";
        objectArray[65] = "N\rf\u000e\u007f\u0003\u0006\u0017=v\u0431q\u0013\u0015c\u0010k\tD\u000bh\u001a";
        objectArray[66] = "\u0004\r&>W?\u0019O/n.8\u001cTy/V-\u001cPy?_D\\\u0000z$^yVV#-.._F'lB&\u0007CzT\u0014y\u0003Moi\u001e/ZD\u001f";
        objectArray[67] = "w&X\u0016Kyz>\t\u00037xp$h\u0017^sp4s\u0011Vx}$3\u0004]/beN\u001f]j\u001d";
        objectArray[68] = "{ks(\u000fZi+5$lPwo\u000e\"\u0010RqgK \u0010\u0010st92PV\u007f\u0017";
        objectArray[69] = "\u0000 Z\n~\u001bH:\u0001r\u00e5i]8_\u0014j\u0011\n&T\u001e\u0013";
        objectArray[70] = "nK\f\u001e\u00181&QWf\u001fCeJ\u0002^\u001erg[\u000b\u0004uy$ZQ\rD{5S\u000bf";
        objectArray[71] = "g\u0014Hfk\u000e/\u000e\u0013\u001e\u047d|k\rKgkB<\u000eQc\u0006";
        objectArray[72] = "\\\u001f*J~E]\tu\u0017OW\n\u0018Bw7F_\u001b/\n,F\u001ad#M\u007f\u0013\u0007Tu\f#\u0016g";
        objectArray[73] = "HwklAnEo:y=oOu[mTdOe_gQ|B\txl\u0005\u007f\u001ftcl@\u0000";
        objectArray[74] = "sNfA=[;T=9\u0442)\u007fWe@=\u0017(T\u007fD";
        objectArray[75] = "\u001d~\u0014[6U\u001chK\u0006\u0007SKyl\u000bfSFy,\u001em\u0004Y8Q\u0005mA&";
        objectArray[76] = "\u0013l+EVFEc}\u0005m\u001a\u000059/\n\u000b\u001c0+\u00197\u001b\u0011 /\u0013\u0002\u0012\u0017\\>\u001fU\tG!%\u001f\u0010v\u00026~\nP\u000b\u00196;u\u0015\u001cB#{\b\u000e\u001c\u0007\\>\u001fU\tG!%\u001f\u0010v\u00026~\nP\u000b\u00196;u\u0007O\u0001d~\u0019\u000f\u0017\u00049FOP\u0013\n,{E\u0006J\u0003\\|H\b\u0006\nav\u001eQ\u000fzm|ER\u0016J;=\u0019Wv";
        objectArray[77] = "l_\u001bpA!n\u0000\u0003,%%=\u0012d4Or/S\u0019/O7P";
        objectArray[78] = "\u0007\u0013\u0018\u000f0U_\u001eOE[\u01559\u0012LH*\u0001FP\u001b\f;?";
        objectArray[79] = ")H\u0004 \b\u007f~V\u000f*qh(V>\t;\u0007\u007f\u0017\u00016\u0001:uAX?q";
        objectArray[80] = "}@W\u001bD\u00055Z\fc\u04f8wqYT\u001aDI&ZN\u001e";
        objectArray[81] = "GHoRJ>O\u0014b]4\u000563\u0012enAGHoRJ>O\u0014b]";
        objectArray[82] = "892\u0019\b+p#ia\u0479Y0>,\u0019\u001f\"ey<\\";
        objectArray[83] = ";\">+pZs8eSrEv\t[+w\u0010ue&0wU\n";
        objectArray[84] = "\"vQp{Zz{\u0006:\u0010\u03f6\u001cw\u00057a\u000ec5Rsp0-}Xtp\u0000{<\u0004q\u0010";
        objectArray[85] = "\tNW\u0019\u0014?AT\fa\u0398M\u0005WT\u0018\u0014sRTN\u001cy";
        objectArray[86] = "'dncr*sl`>\u00007$|\u007fal\u0005u='<\u0000hteov=b\"<f\u0006";
        Object[] objectArray2 = objectArray;
        objectArray[87] = "\u000e/\u0010Q\ry\u000em\u0011\nwp\u0004\u0011\u001e\u0015\u0011)\u0016t\u0005\r\ru";
    }

    private static Class calcClass_895(long l, long l2) {
        Class<?> clazz = null;
        int n = ScaledElementBaseUtil.calcInt_1242(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ScaledElementBaseUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2685(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2686(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2687(long l, long l2) {
        int n = ScaledElementBaseUtil.calcInt_1242(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ScaledElementBaseUtil.calcClass_895(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ScaledElementBaseUtil.calcClass_895(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ScaledElementBaseUtil.calcField_2685(clazz3, string2, clazz2)) != null) {
                    ScaledElementBaseUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ScaledElementBaseUtil.calcField_2686(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ScaledElementBaseUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ScaledElementBaseUtil.calcClass_895(1971445680877626L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2685(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2686(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2687(long l, long l2) {
        int n = ScaledElementBaseUtil.calcInt_1242(l, l2);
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
                clazz3 = ScaledElementBaseUtil.calcClass_895(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ScaledElementBaseUtil.calcClass_895(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ScaledElementBaseUtil.calcMethod_2685(clazz, string, clazz2, n2, classArray2)) != null) {
                        ScaledElementBaseUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ScaledElementBaseUtil.calcClass_895(1971445680877626L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ScaledElementBaseUtil.calcMethod_2686(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ScaledElementBaseUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ScaledElementBaseUtil.calcClass_895(1971445680877626L, 0L);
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

    private static MethodHandle calcMethodHandle_895(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ef' || c == 'n' || c == '\u00d6' || c == 'f') {
                field = ScaledElementBaseUtil.calcField_2687(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ef' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'n' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d6' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ScaledElementBaseUtil.calcMethod_2687(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'a' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1252(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ScaledElementBaseUtil.calcMethodHandle_895(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1428(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ScaledElementBaseUtil.class, "calcObject_1252", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

