/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.common.collect.Lists;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.impl.CipherUtil34;
import org.rusherhack.client.impl.ClickGUI;
import org.rusherhack.client.impl.ColorUtil;
import org.rusherhack.client.impl.ColorUtil2;
import org.rusherhack.client.impl.IPanelItemUtil;
import org.rusherhack.client.impl.IToggleableUtil;
import org.rusherhack.client.impl.SettingUtil4;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class IFeatureUtil
extends PanelHandlerBase<ColorUtil2> {
    public ColorUtil2 colorUtil2;
    public final SettingUtil4 settingUtil4;
    private static int intValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public void doIFeature(IFeature var1_1, Setting<?> var2_2) {
        block10: {
            var3_3 = IFeatureUtil.longValue ^ 44710504385078L;
            var6_4 = this;
            var9_5 = var6_4.panels.iterator();
            var5_6 = IFeatureUtil.getInt_90();
            block0: while (true) {
                v0 = var9_5.hasNext();
                block1: while (true) {
                    if (!v0) {
                        return;
                    }
                    var7_7 = (ColorUtil2)var9_5.next();
                    var8_8 = var7_7.getItemList().iterator();
                    block2: while (true) {
                        v1 = var8_8;
                        while (true) {
                            v2 = v1.hasNext();
                            do lbl-1000:
                            // 3 sources

                            {
                                if (!v2) continue block0;
                                this = (IPanelItemUtil)var8_8.next();
                                v2 = this instanceof IToggleableUtil;
                                if (var5_6 != 0) ** GOTO lbl-1000
                                if (var5_6 != 0) continue block1;
                                if (!v2) continue block2;
                                this = (IToggleableUtil)this;
                                v3 /* !! */  = this;
                                if (var5_6 != 0) break block10;
                                v2 = v3 /* !! */ .getIFeature().equals(var1_1);
                            } while (var5_6 != 0);
                            if (v2) break block0;
                            v1 = var8_8;
                        }
                        break;
                    }
                    break;
                }
                break;
            }
            v3 /* !! */  = this;
        }
        var8_8 = v3 /* !! */ ;
        var7_7.setBool_18((boolean)(2 ^ 3));
        if (var2_2 != null) {
            v4 = this;
            v4.setBool_25((boolean)(2 ^ 3));
            for (IPanelItemUtil v5 : v4.getSubItemList()) {
                if (var5_6 == 0) {
                    if (!(v5 /* !! */  instanceof CipherUtil34)) continue;
                    v5 /* !! */  = this;
                }
                this = (CipherUtil34)v5 /* !! */ ;
                v6 = this;
                if (var5_6 == 0) {
                    if (!v6.getSetting().equals(var2_2)) continue;
                    v6 = var8_8 = this;
                }
                if (var5_6 == 0) continue;
            }
        }
        var10_9 = var8_8;
        RusherHackAPI.schedule((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$highlightFeature$0(org.rusherhack.client.impl.ColorUtil org.rusherhack.client.impl.ColorUtil2 ), ()V)((ColorUtil)var10_9, (ColorUtil2)var7_7));
    }

    public ColorUtil2 getColorUtil2() {
        long l = longValue ^ 0x745F9BC9A1CBL;
        return this.colorUtil2;
    }

    /*
     * Exception decompiling
     */
    private static /* synthetic */ void lambda$highlightFeature$0(ColorUtil var0, ColorUtil2 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.markFirstStatementInBlock(Op03SimpleStatement.java:461)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Misc.markWholeBlock(Misc.java:251)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.considerAsSimpleIf(ConditionalRewriter.java:673)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.identifyNonjumpingConditionals(ConditionalRewriter.java:56)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:722)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public IFeatureUtil(SettingUtil4 jsonSerializable) {
        long l = longValue ^ 0x6A103024A1FEL;
        IFeatureUtil iFeatureUtil = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        JsonSerializable jsonSerializable3 = jsonSerializable = iFeatureUtil;
        super(5 >> 3);
        ((IFeatureUtil)jsonSerializable3).colorUtil2 = null;
        ((IFeatureUtil)jsonSerializable3).settingUtil4 = jsonSerializable2;
    }

    @Override
    public void renderElements(RenderContext object, double d, double d2) {
        long l = longValue ^ 0x7D0486B7CBEBL;
        IFeatureUtil iFeatureUtil = object2;
        Object object2 = object;
        Object object3 = object = iFeatureUtil;
        double d3 = d;
        ((IFeatureUtil)object3).colorUtil2 = ((IFeatureUtil)object3).calcColorUtil2_1(d3, d2);
        super.renderElements((RenderContext)object2, d3, d2);
    }

    public ColorUtil2 calcColorUtil2(String object) {
        IFeatureUtil iFeatureUtil = object2;
        Object object2 = object;
        object = iFeatureUtil;
        return new ColorUtil2((PanelHandlerBase<ColorUtil2>)object, (String)object2);
    }

    public IPanelItemUtil getIPanelItemUtil() {
        block3: {
            ColorUtil2 colorUtil2;
            block2: {
                long l = longValue ^ 0x5BE5E449F220L;
                int n = IFeatureUtil.getInt_90();
                colorUtil2 = this.colorUtil2;
                if (n != 0) break block2;
                if (colorUtil2 == null) break block3;
                colorUtil2 = this.colorUtil2;
            }
            return colorUtil2.getIPanelItemUtil();
        }
        return null;
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        block3: {
            IPanelItemUtil iPanelItemUtil;
            Object object2;
            block4: {
                IPanelItemUtil iPanelItemUtil2;
                ColorUtil2 colorUtil2;
                int n;
                block2: {
                    long l = longValue ^ 0x413D56801BFCL;
                    n = IFeatureUtil.getInt_90();
                    IFeatureUtil iFeatureUtil = object2;
                    object2 = object;
                    Object object3 = object = iFeatureUtil;
                    super.render((RenderContext)object2, d, d2);
                    colorUtil2 = ((IFeatureUtil)object3).colorUtil2;
                    if (n != 0) break block2;
                    if (colorUtil2 == null) break block3;
                    colorUtil2 = ((IFeatureUtil)object).colorUtil2;
                }
                iPanelItemUtil = iPanelItemUtil2 = colorUtil2.getIPanelItemUtil();
                if (n != 0) break block4;
                if (!(iPanelItemUtil instanceof IToggleableUtil)) break block3;
                iPanelItemUtil = iPanelItemUtil2;
            }
            object2 = (IToggleableUtil)iPanelItemUtil;
            SettingUtil4.settingUtil4.setObject(((IToggleableUtil)object2).getIFeature());
        }
    }

    @Override
    public float getScale() {
        float f;
        block3: {
            int n;
            block2: {
                long l = longValue ^ 0x1AEF725CD9A9L;
                IFeatureUtil iFeatureUtil = this;
                f = super.getScale() * ((Float)ClickGUI.CONST_1728.getValue()).floatValue();
                int n2 = IFeatureUtil.getInt_91();
                n = ((Boolean)SettingUtil4.CONST_3922.getValue()).booleanValue();
                if (n2 == 0) break block2;
                if (n == 0) break block3;
                n = Globals.Minecraft.method_22683().method_4506();
            }
            float f2 = (float)n / 1080.0f;
            f *= f2;
        }
        return f;
    }

    /*
     * Enabled aggressive block sorting
     */
    public ColorUtil2 calcColorUtil2_1(double d, double d2) {
        IDraggable iDraggable;
        long l = longValue ^ 0x66B5F3D975A5L;
        IFeatureUtil iFeatureUtil = iDraggable2;
        Iterator iterator = Lists.reverse(iFeatureUtil.getElements()).iterator();
        int n = IFeatureUtil.getInt_91();
        block0: while (true) {
            Iterator iterator2 = iterator;
            block1: while (true) {
                if (!iterator2.hasNext()) {
                    return null;
                }
                iDraggable = (ColorUtil2)iterator.next();
                do {
                    IDraggable iDraggable2 = iDraggable;
                    boolean bl = iFeatureUtil.isEnabled(iDraggable2);
                    if (n != 0) {
                        if (!bl) {
                            iterator2 = iterator;
                            continue block1;
                        }
                        bl = super.isElementHovered(iDraggable2, d, d2);
                    }
                    if (!bl) continue block0;
                    iDraggable = iDraggable2;
                } while (n == 0);
                break;
            }
            break;
        }
        return iDraggable;
    }

    public static void setInt_33(int n) {
        intValue = n;
    }

    public static int getInt_90() {
        return intValue;
    }

    public static int getInt_91() {
        int n = IFeatureUtil.getInt_90();
        if (n == 0) {
            return 95;
        }
        return 0;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(6945092865985265483L, 5659236515825150372L, MethodHandles.lookup().lookupClass()).calcLong_10(90968134296508L);
        long l = longValue ^ 0x3F43686F0C35L;
        listOfObject = new Object[76];
        listOfString = new String[76];
        IFeatureUtil.doVoid_932();
        if (IFeatureUtil.getInt_90() != 0) {
            IFeatureUtil.setInt_33(88);
        }
    }

    private static IdentifierException calcclass_151_441(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1154(long l, long l2) {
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
            case 0 -> 41;
            case 1 -> 15;
            case 2 -> 33;
            case 3 -> 35;
            case 4 -> 32;
            case 5 -> 21;
            case 6 -> 36;
            case 7 -> 42;
            case 8 -> 47;
            case 9 -> 60;
            case 10 -> 20;
            case 11 -> 16;
            case 12 -> 53;
            case 13 -> 0;
            case 14 -> 27;
            case 15 -> 22;
            case 16 -> 54;
            case 17 -> 38;
            case 18 -> 58;
            case 19 -> 17;
            case 20 -> 13;
            case 21 -> 46;
            case 22 -> 7;
            case 23 -> 1;
            case 24 -> 50;
            case 25 -> 31;
            case 26 -> 62;
            case 27 -> 25;
            case 28 -> 34;
            case 29 -> 44;
            case 30 -> 45;
            case 31 -> 11;
            case 32 -> 56;
            case 33 -> 12;
            case 34 -> 6;
            case 35 -> 30;
            case 36 -> 26;
            case 37 -> 48;
            case 38 -> 57;
            case 39 -> 4;
            case 40 -> 3;
            case 41 -> 24;
            case 42 -> 19;
            case 43 -> 5;
            case 44 -> 9;
            case 45 -> 59;
            case 46 -> 28;
            case 47 -> 51;
            case 48 -> 8;
            case 49 -> 10;
            case 50 -> 40;
            case 51 -> 49;
            case 52 -> 23;
            case 53 -> 37;
            case 54 -> 63;
            case 55 -> 18;
            case 56 -> 52;
            case 57 -> 14;
            case 58 -> 55;
            case 59 -> 61;
            case 60 -> 39;
            case 61 -> 43;
            case 62 -> 2;
            default -> 29;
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
        IFeatureUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_932() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Yio\t\u0015cEsmU\u000fwUp&D\u000b\u007fSu|\t\u0006f_5}NIfWumKIFWumK/wX\u007fdB\u0015TWhm";
        objectArray[1] = "W'^=m%I/Dr\u000f9N2";
        objectArray[2] = "=m\ta^\u0014!w\u000b=D\u00001t@,@\b7q\u001aaE\f\"s@\u04c5";
        objectArray[3] = Integer.TYPE;
        IFeatureUtil.listOfString[3] = "java/lang/Integer";
        objectArray[4] = "bT^258~N\\n/,nM\u0017\u007f+$hHM2&=d\bLui\baCTy)9EGWx+(\u007fdXo\"";
        objectArray[5] = "9T\u0000nLB%N\u00022VV5MI#R^3H\u0013n_G?\b\u0012)\u0010r:C\n%PC\u0014G\u0014%";
        objectArray[6] = Boolean.TYPE;
        IFeatureUtil.listOfString[6] = "java/lang/Boolean";
        objectArray[7] = ">k.\u0000C; c4O$:1x9\u0015\u0002<";
        objectArray[8] = "[\"\u0015lP\u0012P-\u0004#1\u001c[&\u0000y";
        objectArray[9] = "~W\u001f1\u0015{r_\u001ez\\wrU\u001fp\u001c:~W\u001es\u0017wi\u0016>v\u0001`n";
        objectArray[10] = "S^\r\u0016@?S^\u001aJL0I\u0015\u001aTL%NdH\r\u001c";
        objectArray[11] = "W\u0018!^3XK\u0002#\u0002)L[\u0001h\u0013-D]\u00042^(@H\u0006h\u0080";
        objectArray[12] = Void.TYPE;
        IFeatureUtil.listOfString[12] = "java/lang/Void";
        objectArray[13] = Double.TYPE;
        IFeatureUtil.listOfString[13] = "java/lang/Double";
        objectArray[14] = "\u0011d\u000bC~4\r~\t\u001fd \u001d}B\u000e`(\u001bx\u0018Ce,\u000ezB\u0529";
        objectArray[15] = "+CS\u001e\u001d\u00047YQB\u0007\u0010'Z\u001aS\u0003\u0018!_@\u001e\u0006\u001c4]\u001a\u016d";
        objectArray[16] = "&\t \u0014\f5:\u0013\"H\u0016!*\u0010iY\u0012),\u00153\u0014\u0017-9\u0017i\u052f";
        objectArray[17] = "`\u0015\u0015geK|\u000f\u0017;\u007f_l\f\\*xLjI\u0014,vJz\u0015\u0017g^xj\u0006\u0006<e[";
        objectArray[18] = "!-%{\u0002\u0006=7''\u0018\u0012-4l6\u001f\u0001+q10\u0004\u0007'1%{#\u0016:++;\u0017";
        objectArray[19] = "D2I\u0004tjD2^Xxe^y^FxpY\b\f\u001a-2";
        objectArray[20] = "\u0006GQ,\u001cF\u001a]Sp\u0006R\n^\u0018a\u0002Z\f[B,\u0007^\u0019Y\u0018\u0182";
        objectArray[21] = "~/\"CH\u0004b5 \u001fR\u0010r6k\u000eU\u0003ts6\bN\u0005x3\"Ct\u0004|? \u001fi\u0014e),\u0003]";
        objectArray[22] = "b90}K<~#2!Q(n y0V;he$6M=d%0}{&b'22W\u001ah?#:W.";
        objectArray[23] = "\u000f2Eb3?\u0004=T-_<\n?Vbs";
        objectArray[24] = "Eu}\u0019(4EujE$;_>j[$.XO:\u0006u";
        objectArray[25] = "myugg\u001dfvd(\u000f\u001dhyw";
        objectArray[26] = Float.TYPE;
        IFeatureUtil.listOfString[26] = "java/lang/Float";
        objectArray[27] = "IMb\u0010\u007f@UW`LeTET+]a\\CQq\u0010lEO\u0011BRbWGSv";
        objectArray[28] = "^'F.q\u0014U(Wa\f\fF/^(";
        objectArray[29] = "_=\f,\u0002SC'\u000ep\u0018GS$Ea\u001cOU!\u001f,\u0011VYa\u001ev\u0019JCa\u0004`\u001aCS;\u0018,#EB \u0007n\u0012GB";
        objectArray[30] = "*ME9QY6WGeKM&T\ftOE QV9JA5S\fM";
        objectArray[31] = "/nEW%\u00043tG\u000b?\u0010#w\f\u001a;\u0018%rVW6\u0001)2W\u0010y\u0001!rG\u0015y!!rG\u0015\u001e\u0005%q`\u0018$\u0014";
        objectArray[32] = "jL\tv\u0002\fvV\u000b*\u0018\u0018fU@;\u001c\u0010`P\u001av\u0011\tl\u0010<-\u0003\u0011`L&9\u0013\u0012Dn'";
        objectArray[33] = "o&\u0014T_%d)\u0005\u001b#<k)\u0003W\u001d,";
        objectArray[34] = "q$f#.\bm>d\u007f4\u001c}=/n0\u0014{8u#5\u0010n:/\u050c";
        objectArray[35] = "\bc\u001e\u001f\u0012a\u0014y\u001cC\bu\u0004zWR\f}\u0002\u007f\r\u001f\u0001d\u000e?\fXNd\u0006\u007f\u001c]ND\u0006\u007f\u001c]\"u\u0014t";
        objectArray[36] = "C(\u00043\u0019@D0\\h&\u00db*\u007f_a[\u0011F\u007f\u000bb[/";
        objectArray[37] = "\u007f`F'\u001b\u0013+%\u001avc\u0017~ $u\u0007\u0005~\\D%\u0003\u0007i:\u001by\u001f\u0001\u0013";
        objectArray[38] = "hK4@D\\<\u0012e\u001e6\r(=>\u0015\\\b>\u001cXGY\u0012=\u00131\u001aM\u000f/pd\u001dW\t4H;\u0000\u0007\u0015S";
        objectArray[39] = "\u0011>\u001eUb\u001dA#\u000fL\u0012\u048b {KRm\u001cF$\u0017Nkf\u0010)\rCm\u0004\u0011!\u0016_\u0012";
        objectArray[40] = "\u007f\u000e*\u001c3G8Mk\u0006R\u011aFK|N7C#H+\u0006oxv\u001dn\u000e-\u001aw\u0015u\u0012R";
        objectArray[41] = "Y5^o8\u000b\u0010m@b_\u000f\u0004 e~>\u000f\t %\"g\n\u0014bI\"3\t\u0014\\";
        objectArray[42] = "F,4L\u0018O\u000ft*A\u007fzv,)SG\u001b\u0019+1\u000b\u001c$";
        objectArray[43] = "\u001a\u0018cH8_\u001a\bmN\u0006\u001d\u0012\u000eiFbfHLd_8\nH\u0018g_\u0006V\u0015\u000b\u007f]dW\u001d\u0010c\"";
        objectArray[44] = "\u0003JKG\\uW\u001f\r\u0019$iS\u0001I\"\u001a6^\u000eODEjB\b5";
        objectArray[45] = "\u0015U5|p+I\u0010|s\rw\u0014SeqaEE\u0012=(\r(\u0014\u001e`-h+CV8\u0016";
        objectArray[46] = ".Fk\u001cECi\u0005*\u0006$\u01ac\u0017Zj\u0007_\u0005|\u0006=\u0005U|'P+\u0003C\u0017n\b5\u000e$";
        objectArray[47] = "QQMO`A\u0001L\\V\u0010\u0560`\u001bZDwJ\u001bKGUn";
        objectArray[48] = "oq\u001c!\u0007F8-\u001a m\u0105\u0002 ^2\u0002Ja0L*\u0004";
        objectArray[49] = "6A>\u0011LcnO6\u0002p\u0447R\u001f8\u0016\u0001q0\u001e0\r\u001d\u000e";
        objectArray[50] = "`b6D\u0018\u00030\u007f']h\u04d7Qw8]\u0019G,#0\u001f\u0004";
        objectArray[51] = "[ \u001eb\u000f\u007fY8\u000b$d\u051c==Y`_=Vi\u001c<\u000eE";
        objectArray[52] = "E<K\u001dv\u0013\u0011?\u0012GFR\u0016\"\u0019\u0003=E{%\u001f\u0005%KD&\bCFQ\u0010 \u0017\u001ayR\u0007ft";
        objectArray[53] = "@\u0013tV\u001d\u0011SA}Tt\u0012HLbC\u001d\u001eqBbS\u0019x\u0013JgK\u0013@LW7Wt";
        objectArray[54] = "T\u001a\u000bW\u0010\\W\rM4\u0012\u001f@\u000b\u001eH\u0014\u0019-LLJ\u0016\u001bW\u0018\u0019\fHc";
        objectArray[55] = "wz*g\u0005k#/l9}q#:\u0012o\rmJ}5c\u0018vr\"(3\u0004\u0011";
        objectArray[56] = "\u00003T:pP\u0016\"K'\u0013\u0007\n5j=~\r#(P=\u0013\u0011\f5H\",\u0012\u001bs+";
        objectArray[57] = "\u001c\u0019F\"\u000f#[Z\u00078n\u0422%\\\u0010p\u000b'@_G8S\u001c";
        objectArray[58] = "=;\b.6\u0016:#Pu\t\u00169!+{h\u00164!k*h\u00181:SuuH-]Z.c\u0004j1Zz`\u0004T";
        objectArray[59] = "N48=2%\twy'S\u0210w{j%/}\u001c22;\"";
        objectArray[60] = "\"!h\u0017h9eb)\r\tm\u001b`\"\ndekbcLd\u0006%/-\u0019jv'nk\u0019\t";
        objectArray[61] = "e,LEytn#]\u001a\u0014O\u000f!JOpa2v[Az\u001e";
        objectArray[62] = "a-n\u000eF0o(sqZ'k8k\n\"7f)l\u0012\u001d4qo";
        objectArray[63] = "(>Q\u000e~&&;Lqu58\u000bT\u001c\u007f5\":Kqc38%SN`$~F";
        objectArray[64] = "{\u0001o~x\"|\u00197%G\u0123\u0012[m'\"**\u0004pw>M\"\u000bs78/#\u0003h+G";
        objectArray[65] = "R>\td~\u001fR.\u0007b@I\\.?e:AU6#`.]\\.d?xLLl\b?,OLR";
        objectArray[66] = ".@MsFpi\u0003\fi'\u01a1\u0017\u0005\u001b!Btr\u0006Li\u001aO";
        objectArray[67] = "-7qL\u001fK0/7[|A$*\u0016J\u0016o5;(s\u001dU5V4\\\u0000M*i7KF.";
        objectArray[68] = ".QPQ\u0019m(\b\u0013\u0012{i U\u0004\u0006\u0006v&5\u000f\n\u001f)v\u0004\u0000U@kK\u0005\u0005\u0015\nm)\u0004\r\u000e\u0016\u0012";
        objectArray[69] = "FO-m6-\u000f\u00173`Q\u0264vE:|;xOE*r=F";
        objectArray[70] = "bEr(K\u0016?Qo:(\u00104V]F\u0019G3W2*\u0019\u00130W\f";
        objectArray[71] = "\"\u001c:gO\u007f+\u001b$u7w \u0007%q[EwA{&\f\u0012!\u0001u|J+}D<s7";
        objectArray[72] = "\n993=YCa'>Z\u01fc:l#.?U\u00023>~#2\n<=>%P\u000b4&\"Z";
        objectArray[73] = "\u0016F\u0011]Q\u0007GZ\u0016\u0001i\u0019\u0012ZA\u001b7\u001e\u0012@Eg\b\u0013\u0012VU[\u000bJNP(";
        objectArray[74] = "]o\u001d\u000bN9\u001a,\\\u0011/\u021cd!\u001e\u0002R8\b!J\u0001R\u0006U(L\u0015\u0011jU|O\u0015/6\rkZ\u000fD\u007fUuWh";
        Object[] objectArray2 = objectArray;
        objectArray[75] = "R\u0017f\u00068C\u000fM+\u0019\u0001\u0017[&5\u001d~\u0003HK<\u001a`\u0011";
    }

    private static Class calcClass_834(long l, long l2) {
        Class<?> clazz = null;
        int n = IFeatureUtil.calcInt_1154(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IFeatureUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2502(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2503(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2504(long l, long l2) {
        int n = IFeatureUtil.calcInt_1154(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = IFeatureUtil.calcClass_834(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IFeatureUtil.calcClass_834(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IFeatureUtil.calcField_2502(clazz3, string2, clazz2)) != null) {
                    IFeatureUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IFeatureUtil.calcField_2503(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IFeatureUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IFeatureUtil.calcClass_834(613584369829646L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2502(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2503(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2504(long l, long l2) {
        int n = IFeatureUtil.calcInt_1154(l, l2);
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
                clazz3 = IFeatureUtil.calcClass_834(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IFeatureUtil.calcClass_834(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IFeatureUtil.calcMethod_2502(clazz, string, clazz2, n2, classArray2)) != null) {
                        IFeatureUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IFeatureUtil.calcClass_834(613584369829646L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IFeatureUtil.calcMethod_2503(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IFeatureUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IFeatureUtil.calcClass_834(613584369829646L, 0L);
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

    private static MethodHandle calcMethodHandle_834(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'J' || c == '\u00c6' || c == 'k' || c == 'i') {
                field = IFeatureUtil.calcField_2504(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'J' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'k' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IFeatureUtil.calcMethod_2504(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'w' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1163(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IFeatureUtil.calcMethodHandle_834(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1325(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IFeatureUtil.class, "calcObject_1163", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

