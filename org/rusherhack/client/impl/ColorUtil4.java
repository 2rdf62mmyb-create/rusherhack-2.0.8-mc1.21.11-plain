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
import java.util.Iterator;
import java.util.List;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.ElementBaseUtil;
import org.rusherhack.client.impl.IPanelItemUtil;
import org.rusherhack.client.impl.RIGHTBOTTOMMode;
import org.rusherhack.client.impl.ScaledElementBaseUtil;
import org.rusherhack.client.impl.StringBufferUtil5;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class ColorUtil4<T extends ElementBaseUtil>
extends ScaledElementBaseUtil {
    public final int intValue;
    public T elementBaseUtil;
    private static boolean boolValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public abstract List<T> getList();

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void method(RenderContext var1_2, double var2_3, double var4_4, double var6_5, double var8_1) {
        block19: {
            block21: {
                block20: {
                    var10_6 = ColorUtil4.longValue ^ 62750735832987L;
                    var18_7 = this;
                    var13_8 = var1_2.pose();
                    var12_9 = ColorUtil4.isEnabled_2008();
                    v0 = var18_7;
                    var14_10 = v0.getRenderer();
                    var15_11 = v0.getColor();
                    var16_12 = v0.getRIGHTBOTTOMMode();
                    v1 /* !! */  = var16_12;
                    v2 = RIGHTBOTTOMMode.TOP;
                    if (!var12_9) break block20;
                    if (v1 /* !! */  == v2) ** GOTO lbl-1000
                    v1 /* !! */  = var16_12;
                    v2 = RIGHTBOTTOMMode.BOTTOM;
                }
                if (v1 /* !! */  == v2) lbl-1000:
                // 2 sources

                {
                    v3 = true;
                } else {
                    v3 = false;
                }
                var17_13 = v3;
                if (!var12_9) break block19;
                v4 = var18_7;
                var16_12 = v4.getList();
                v4.elementBaseUtil = null;
                var13_8.pushMatrix();
                if (!v4.isEnabled_11()) break block21;
                var13_8.translate((float)(var2_3 + (double)var18_7.intValue), (float)(var4_4 + (double)var18_7.intValue));
                var2_3 += (double)var18_7.intValue;
                var4_4 += (double)var18_7.intValue;
                var16_12 = var16_12.iterator();
                while (var16_12.hasNext()) {
                    block27: {
                        block25: {
                            block26: {
                                block23: {
                                    block24: {
                                        block22: {
                                            this = (ElementBaseUtil)var16_12.next();
                                            if (!var12_9) break block19;
                                            cfr_temp_0 = var6_5 - (var18_7.getX() + var2_3 * var18_7.getScale());
                                            v5 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                            if (!var12_9) break block22;
                                            if (v5 < 0) ** GOTO lbl-1000
                                            cfr_temp_1 = var6_5 - (var18_7.getX() + (var2_3 + this.getWidth()) * var18_7.getScale());
                                            v5 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                            if (!var12_9) break block22;
                                            if (v5 > 0) ** GOTO lbl-1000
                                            cfr_temp_2 = var8_1 - (var18_7.getY() + var4_4 * var18_7.getScale());
                                            v5 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                            if (var12_9) {
                                                if (v5 >= 0) {
                                                    cfr_temp_3 = var8_1 - (var18_7.getY() + (var4_4 + this.getHeight()) * var18_7.getScale());
                                                    v5 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                    if (var12_9) {
                                                        ** if (v5 > 0) goto lbl-1000
lbl-1000:
                                                        // 1 sources

                                                        {
                                                            v5 = (double)(4 ^ 5);
                                                            ** GOTO lbl66
                                                        }
                                                    } else {
                                                        ** GOTO lbl62
                                                    }
                                                } else {
                                                    ** GOTO lbl61
                                                }
                                            }
                                            break block22;
lbl61:
                                            // 2 sources

                                            ** GOTO lbl-1000
lbl62:
                                            // 2 sources

                                            break block22;
lbl-1000:
                                            // 4 sources

                                            {
                                                v5 = (double)false;
                                            }
                                        }
                                        var19_14 = v5;
                                        if (var19_14 != false) {
                                            var18_7.elementBaseUtil = this;
                                        }
                                        v6 = 5 >> 3;
                                        var20_15 = new Color(v6, v6, 3 & 4, v6);
                                        v7 = this.isEnabled_3();
                                        if (!var12_9) break block23;
                                        if (v7) break block24;
                                        v8 = var19_14;
                                        if (!var12_9) break block25;
                                        if (v8 == false) break block26;
                                    }
                                    v7 = this.isEnabled_3();
                                }
                                var21_16 = v7;
                                var20_15 = v7 != false ? var15_11 : ScaledElementBaseUtil.CONST_3690;
                                v8 = var19_14;
                                if (!var12_9) break block25;
                                if (v8 != false) {
                                    var20_15 = var21_16 != false ? var20_15.darker() : IPanelItemUtil.CONST_1509;
                                }
                            }
                            this.doIRenderer2D(var14_10, var18_7.isEnabled_2090(), var18_7.getDouble_36(), var20_15.getRGB());
                            this.render(var1_2, var6_5, var8_1);
                            if (!var12_9) break block27;
                            v8 = (double)var17_13;
                        }
                        if (v8 != false) {
                            var2_3 += this.getWidth() + (double)var18_7.intValue;
                            var13_8.translate((float)(this.getWidth() + (double)var18_7.intValue), 0.0f);
                            if (var12_9) continue;
                            Setting.setBool_49(Setting.isEnabled_2550() == false);
                        }
                        var4_4 += this.getHeight() + (double)var18_7.intValue;
                        var13_8.translate(0.0f, (float)(this.getHeight() + (double)var18_7.intValue));
                    }
                    if (var12_9) continue;
                }
            }
            var13_8.popMatrix();
        }
    }

    public ColorUtil4(int n) {
        ColorUtil4 colorUtil4;
        long l = longValue ^ 0x12A418F84345L;
        int n2 = n;
        ColorUtil4 colorUtil42 = colorUtil4 = this;
        colorUtil42.elementBaseUtil = null;
        colorUtil42.intValue = n2;
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        boolean bl;
        block2: {
            block3: {
                block5: {
                    T t;
                    block4: {
                        long l = longValue ^ 0x34D5C3BEAA47L;
                        boolean bl2 = ColorUtil4.isEnabled_2008();
                        int n2 = n;
                        ColorUtil4 colorUtil4 = this;
                        bl = super.mouseClicked(d, d2, n2);
                        if (!bl2) break block2;
                        if (!bl) break block3;
                        t = colorUtil4.elementBaseUtil;
                        if (!bl2) break block4;
                        if (t == null) break block5;
                        t = colorUtil4.elementBaseUtil;
                    }
                    ((ElementBaseUtil)t).method();
                }
                return true;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getHeight() {
        double d;
        double d2;
        boolean bl;
        block7: {
            long l = longValue ^ 0x2DDA5F7AB273L;
            ColorUtil4 colorUtil4 = this;
            List<T> list = colorUtil4.getList();
            bl = ColorUtil4.isEnabled_2009();
            switch (StringBufferUtil5.CONST_1368[colorUtil4.getRIGHTBOTTOMMode().ordinal()]) {
                case 1: 
                case 2: {
                    double d3;
                    double d4 = colorUtil4.intValue;
                    Iterator<T> iterator = this = list.iterator();
                    while (iterator.hasNext()) {
                        ElementBaseUtil elementBaseUtil = (ElementBaseUtil)this.next();
                        d3 = d4 + (elementBaseUtil.getHeight() + (double)colorUtil4.intValue);
                        if (bl) return d3;
                        d4 = d3;
                        iterator = this;
                    }
                    d3 = d4;
                    return d3;
                }
            }
            double d5 = 0.0;
            for (ElementBaseUtil elementBaseUtil : list) {
                double d6 = elementBaseUtil.getHeight();
                if (!bl) {
                    d2 = d5;
                    if (bl) break block7;
                    if (!(d6 > d2)) continue;
                    d6 = d5 = elementBaseUtil.getHeight();
                }
                if (!bl) continue;
            }
            d = d5;
            d2 = colorUtil4.intValue * 2;
        }
        double d7 = d + d2;
        if (Setting.isEnabled_2550()) return d7;
        ColorUtil4.setBool_37(!bl);
        return d7;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getWidth() {
        double d;
        long l = longValue ^ 0x339423260799L;
        ColorUtil4 colorUtil4 = this;
        List<T> list = colorUtil4.getList();
        boolean bl = ColorUtil4.isEnabled_2009();
        int n = StringBufferUtil5.CONST_1368[colorUtil4.getRIGHTBOTTOMMode().ordinal()];
        if (!bl) {
            switch (n) {
                case 1: 
                case 2: {
                    double d2;
                    double d3;
                    double d4 = 0.0;
                    for (ElementBaseUtil elementBaseUtil : list) {
                        double d5 = elementBaseUtil.getWidth();
                        if (!bl) {
                            d3 = d4;
                            if (bl) return d2 + d3;
                            if (!(d5 > d3)) continue;
                            d5 = d4 = elementBaseUtil.getWidth();
                        }
                        if (!bl) continue;
                    }
                    d2 = d4;
                    d3 = colorUtil4.intValue * 2;
                    return d2 + d3;
                }
            }
            n = colorUtil4.intValue;
        }
        double d6 = n;
        Iterator<T> iterator = this = list.iterator();
        while (iterator.hasNext()) {
            ElementBaseUtil elementBaseUtil = (ElementBaseUtil)this.next();
            d = d6 + (elementBaseUtil.getWidth() + (double)colorUtil4.intValue);
            if (bl) return d;
            d6 = d;
            iterator = this;
        }
        d = d6;
        return d;
    }

    public static void setBool_37(boolean bl) {
        boolValue = bl;
    }

    public static boolean isEnabled_2008() {
        return boolValue;
    }

    public static boolean isEnabled_2009() {
        boolean bl = ColorUtil4.isEnabled_2008();
        return !bl;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-3500021795822579659L, 1446201400473929094L, MethodHandles.lookup().lookupClass()).calcLong_10(263920365997642L);
        long l = longValue ^ 0x167D74B1365L;
        listOfObject = new Object[64];
        listOfString = new String[64];
        ColorUtil4.doVoid_964();
        if (!ColorUtil4.isEnabled_2008()) {
            ColorUtil4.setBool_37(true);
        }
    }

    private static IdentifierException calcclass_151_458(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1197(long l, long l2) {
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
            case 0 -> 50;
            case 1 -> 1;
            case 2 -> 25;
            case 3 -> 7;
            case 4 -> 62;
            case 5 -> 32;
            case 6 -> 24;
            case 7 -> 29;
            case 8 -> 15;
            case 9 -> 37;
            case 10 -> 34;
            case 11 -> 47;
            case 12 -> 4;
            case 13 -> 31;
            case 14 -> 30;
            case 15 -> 44;
            case 16 -> 53;
            case 17 -> 40;
            case 18 -> 12;
            case 19 -> 58;
            case 20 -> 18;
            case 21 -> 33;
            case 22 -> 23;
            case 23 -> 54;
            case 24 -> 11;
            case 25 -> 14;
            case 26 -> 36;
            case 27 -> 16;
            case 28 -> 10;
            case 29 -> 63;
            case 30 -> 26;
            case 31 -> 27;
            case 32 -> 5;
            case 33 -> 61;
            case 34 -> 41;
            case 35 -> 6;
            case 36 -> 13;
            case 37 -> 3;
            case 38 -> 8;
            case 39 -> 9;
            case 40 -> 56;
            case 41 -> 57;
            case 42 -> 42;
            case 43 -> 21;
            case 44 -> 19;
            case 45 -> 46;
            case 46 -> 49;
            case 47 -> 2;
            case 48 -> 45;
            case 49 -> 0;
            case 50 -> 17;
            case 51 -> 55;
            case 52 -> 48;
            case 53 -> 38;
            case 54 -> 59;
            case 55 -> 52;
            case 56 -> 28;
            case 57 -> 60;
            case 58 -> 35;
            case 59 -> 51;
            case 60 -> 39;
            case 61 -> 22;
            case 62 -> 20;
            default -> 43;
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
        ColorUtil4.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_964() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\b7h\u0002\u0006\u0014\u0014-j^\u001c\u0000\u0004.!O\u0018\b\u0002+{\u0002\u001d\f\u0017)!\u0493";
        objectArray[1] = ">{_#\u0019# sEl{?'n";
        objectArray[2] = "\u00059\u001eG&U\u0019#\u001c\u001b<A\t W\n8I\u000f%\rG=M\u001a'W\u0147";
        objectArray[3] = "#\u0013";
        objectArray[4] = "C4I9t\u001e_.Ken\nO-\u0000tj\u0002I(Z9o\u0006\\*\u0000\u0236";
        objectArray[5] = Integer.TYPE;
        ColorUtil4.listOfString[5] = "java/lang/Integer";
        objectArray[6] = "m\u0002[?\"4s\nApE5b\u0011L*c3";
        objectArray[7] = "Cc4z~`Hl%5\u001fnCg!o";
        objectArray[8] = "\u001e@);u}\u001e@>gyr\u0004\u000b>yyg\u0003zl )";
        objectArray[9] = Boolean.TYPE;
        ColorUtil4.listOfString[9] = "java/lang/Boolean";
        objectArray[10] = "?<]\u0005c)#&_Yy=3%\u0014H}55 N\u0005x1 \"\u0014\u04d9";
        objectArray[11] = "f]PoW7zGR3M#jD\u0019\"I+lACoD2`\u0001B(\u000b\u0007eJZ$K6KND$";
        objectArray[12] = Double.TYPE;
        ColorUtil4.listOfString[12] = "java/lang/Double";
        objectArray[13] = ")\u0013n\u0017/\u001d5\tlK5\t%\n'Z1\u0001#\u000f}\u0017<\u0018/O{\\3\f#\u0013'p\u000f\r(\u0005lK<\n*\u0004;}";
        objectArray[14] = ":n\u0016\u0015\u0002A&t\u0014I\u0018U6w_X\u001c]0r\u0005\u0015\u0011D<2\u0003^\u001eP0n_r\"Q;x\u0014I\u0015FgX";
        objectArray[15] = "0k_7G$2u\u0016TL?-p@*Uy9JLxN ";
        objectArray[16] = "k\u000bZ\u0006Dpv\u001e\u0002$\u0005}n\u0018";
        objectArray[17] = "zfKL\u001b1f|I\u0010\u0001%v\u007f\u0002\u0001\u0005-pzXL\u0000)ex\u0002\u0091";
        objectArray[18] = Void.TYPE;
        ColorUtil4.listOfString[18] = "java/lang/Void";
        objectArray[19] = "2iT\\9\u0013.sV\u0000#\u0007>p\u001d\u0011'\u000f8uG\\*\u001645A\u0017%\u00028i\u001d .\b9~A1$\b)~K\u0006";
        objectArray[20] = "\u007fh[\u0016l\u000fcrYJv\u001bsq\u0012[r\u0013utH\u0016w\u0017`v\u0012\u0165";
        objectArray[21] = "5\rx!cs)\u0017z}yg9\u00141l~t?Qljer3\u0011x!Bc.\u000bvav";
        objectArray[22] = "\"='Vc\u0007>'%\ny\u0013.$n\u001b}\u001b(!4Vp\u0002$a5\u0011?!..,\u001du7!*-\u001d\u007f\u0006\u000f.3\u001d";
        objectArray[23] = Float.TYPE;
        ColorUtil4.listOfString[23] = "java/lang/Float";
        objectArray[24] = "3#E\u0001m\f1=\fbf\u0017.8Z\u001c\u007fQ:";
        objectArray[25] = "$cx?LPt8)d(Ux\u007f\u001f9NVxy(.(S,~&:ZWr}*T";
        objectArray[26] = "T5>\u001a6^Ru9\u001dHHZ5\u0011K4J\\=TK0Z\u00053:Mp]\u0002M";
        objectArray[27] = "3V\t\\C>i_P\u0013)\u001eN|`\u0018[+wN\u001cBRr8";
        objectArray[28] = ",a\n\u000e\u000b\u0000(1\u0015Vi\u008d\u00137\u0014[T\u001d)\"G\u0006\u0013{";
        objectArray[29] = "rl+++,v<4sI\u03b1M`7,)9(<7'xW";
        objectArray[30] = "&]v~I:m\u0004t\u001f\u04bdPw\u001fvu\u0003,e\u001dw|";
        objectArray[31] = "nY%JE\u00186_&\t/A?Rgt\u0013Y4E!\u0019\u001fN.\u001f\u001b";
        objectArray[32] = "2\t5],9yP7<yS5\r8Xw3fJnS";
        objectArray[33] = "B]:GG\u007fP_;N5\u0198(J`PVmZN>SZ\u0003\u0016_(_Vd\u0010\u001be@53HM9CPoHFh-\t;FG:MZ|\u0010LYFR;CO0B\fyC#";
        objectArray[34] = "a\"<8 T1ymcDD=$m>>><)k,*W=|jmD\u000e0,a=!R0'0St^>\"o6(^5s\u00018#\u0006;.h<}D;B";
        objectArray[35] = "VYM\u0015]8D\u0001OPe\u0578;\fV\u0014X.\u0001\u0019\u0005I\u001f";
        objectArray[36] = "H|8\u001aNX\f/\"eN^^>6\u0019HX3x$[\u0011H\f \"XR\"";
        objectArray[37] = "NA$f}X\u0005\u0018&\u0007(2H\r:lxWM\u0012>gE\u000f\u0005\u0000,: \n\u001a\u0004'\u0007";
        objectArray[38] = "Tk\u001eolPCl\fi\u0012\u01cc:n\u001bg`K]h_*\u007f(Q7_}~AUi\u001d}\u0012";
        objectArray[39] = "\"Z$?cWz\\'|\t\bwZ\\ly\u0014\u001e\u001ffp{\u000by\u0019\"=dh";
        objectArray[40] = "Pz`@\n\u0012BxaIx\u0420:od\u0012\u0013\u0002Sk:P\u0013n";
        objectArray[41] = ".1\t\fE\u0003*a\u0016T'\u0017|q%e\u0017\u0018\u007fm\u001b\u0000K\u0018t<u";
        objectArray[42] = "\u0000\u001aM\u001c i\u0015]RQX`\u0003\u001dpF1k\u0003a\u001bM6o\u0000\u0004GM=>n";
        objectArray[43] = "\u0011({lN4Zqy\r\u0217^\u0014hi\u007f\u00159\u0012,$`v";
        objectArray[44] = "[A@':0\u0004\u0013\u0002+\u0000`\u0006\u00029va`\u000b\u0002y+`a\u000b\u0010\u001cw`jZ~";
        objectArray[45] = ":C-\u000f\u0002\"q\u001a/n\u03c7HzG)\u0011[2>\u00143n";
        objectArray[46] = "CXf9\nSF\u001e1tk\u0247yZas\u000b\u0004C\fd3U";
        objectArray[47] = "gKrLa\u007fr\u0018/\u000b\u0007)dS-\u001c}EgKrLa\u007fr\u0018/\u000b\u0007";
        objectArray[48] = "w\u0002M]s@e\u0000LT\u0001\u03e1\u001dBRFs_zD\u0016\u000bl<";
        objectArray[49] = " \u000fPUlb7\bBS\u0012\u03c1N\nU]`y)\f\u0011\u0010\u007f\u001a";
        objectArray[50] = "Eoe\tOV\u001ff<F%M\u0005qm\u0011LN\u007f!4\u0019AI\u001frsOJ*";
        objectArray[51] = "e?C\\y\u0016pl\u001e\u001b\u001fCb!%.U,3e\u0011\u0005|L`\"G\u000e\u001f";
        objectArray[52] = "%f9n`\u000b$38/\u000e\u001a.v>\u0011g\u001a#5-\u007faZ$2S";
        objectArray[53] = "H\u0014~+RnLDas0z\u001aTSB\u0000u\u0019Hl'\\u\u0012\u0019\u0002";
        objectArray[54] = "\r&c4hI\tv|l\n\u048b2$c,xQU\"'ag2";
        objectArray[55] = "3?x\u001c\u0010c7ogDr\u03f9\f=x\u0004\u0000{k;<I\u001f\u0018";
        objectArray[56] = "9Q\u0016Y(\u0015cXO\u0016B#D\u007f#`\u0007i9Q\u0016Y(\u0015cXO\u0016";
        objectArray[57] = ",-\u000b\u0006jE*m\f\u0001\u0014W?<\u0007EpB98aQu\u0012{$ZAl\u0015yU\u000e_-\u00154n\u001eF*\u0017E5QP+Zt%\u0004@*+";
        objectArray[58] = "13^\u001er65cAF\u0010\u0516\u000e5P\u001en'roYG!M";
        objectArray[59] = "c\nc@&ieJdGX\u007fw\ti=1{p\u0013yx1\u007f`Jw\u00167?gM\t";
        objectArray[60] = "0@l\r\r\u0005{\u0019nl|o5\u0000~\u001eV\b3D3\u00015\u0004lDd\u0000\\\u00002\u0006dl";
        objectArray[61] = "K\u00148O9x\u0014FzC\u0003(\u0016W^\u0012o;\u001b+1\u0013m'\u0015Nm\u0013fv{";
        objectArray[62] = "0%(\u0003\"34u7[@\u046b\u000fs6V}.5fe\u000b:";
        Object[] objectArray2 = objectArray;
        objectArray[63] = "S'A.]d\u0018~CO\u02cf\u000eVgS=\u0006iP#\u001e\"e";
    }

    private static Class calcClass_864(long l, long l2) {
        Class<?> clazz = null;
        int n = ColorUtil4.calcInt_1197(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ColorUtil4.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2592(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2593(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2594(long l, long l2) {
        int n = ColorUtil4.calcInt_1197(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorUtil4.calcClass_864(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorUtil4.calcClass_864(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorUtil4.calcField_2592(clazz3, string2, clazz2)) != null) {
                    ColorUtil4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorUtil4.calcField_2593(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorUtil4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorUtil4.calcClass_864(495548997189305L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2592(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2593(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2594(long l, long l2) {
        int n = ColorUtil4.calcInt_1197(l, l2);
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
                clazz3 = ColorUtil4.calcClass_864(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorUtil4.calcClass_864(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorUtil4.calcMethod_2592(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorUtil4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorUtil4.calcClass_864(495548997189305L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorUtil4.calcMethod_2593(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorUtil4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorUtil4.calcClass_864(495548997189305L, 0L);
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

    private static MethodHandle calcMethodHandle_864(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '$' || c == 'y' || c == '\u00f6' || c == '\u00ea') {
                field = ColorUtil4.calcField_2594(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '$' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'y' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f6' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ColorUtil4.calcMethod_2594(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'm' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1204(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ColorUtil4.calcMethodHandle_864(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1372(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ColorUtil4.class, "calcObject_1204", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

