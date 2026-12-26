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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.CipherUtil38;
import org.rusherhack.client.impl.ColorUtil3;
import org.rusherhack.client.impl.SettingUtil4;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil3;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.local.LocalAccess;

public final class MatchExceptionUtil
extends VoidUtil3 {
    private final ColorUtil3 colorUtil3;
    private boolean boolValue;
    private String string;
    private final double doubleValue;
    private static final long longValue;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;
    private static /* synthetic */ CallSite siteCS_1400;
    private static /* synthetic */ CallSite siteCS_1401;

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean isHovered(double var1_1, double var3_2) {
        block6: {
            block7: {
                var5_3 = MatchExceptionUtil.longValue ^ 65789847619890L;
                var7_4 = VoidUtil3.isEnabled_830();
                v0 = this.cipherUtil38_1.getDouble_31();
                v1 = this.colorUtil3;
                if (!var7_4) ** GOTO lbl8
                if (v1 != null) {
                    v1 = this.colorUtil3;
lbl8:
                    // 2 sources

                    v2 = v1.doubleValue_1;
                } else {
                    v2 = 0.0;
                }
                var8_5 = v0 + v2;
                v3 = var1_1 == var8_5 ? 0 : (var1_1 > var8_5 ? 1 : -1);
                if (!var7_4) break block6;
                if (v3 < 0) break block7;
                cfr_temp_0 = var1_1 - (var8_5 + this.method());
                v3 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                if (!var7_4) break block6;
                if (v3 > 0) break block7;
                cfr_temp_1 = var3_2 - (this.cipherUtil38_1.getDouble_30() + this.doubleValue);
                v3 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                if (var7_4) {
                    if (v3 >= 0) {
                        cfr_temp_2 = var3_2 - (this.cipherUtil38_1.getDouble_30() + this.doubleValue + this.getDouble_28());
                        v3 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                        if (var7_4) {
                            if (v3 <= 0) {
                                return (boolean)(2 ^ 3);
                            } else {
                                ** GOTO lbl33
                            }
                        } else {
                            ** GOTO lbl32
                        }
                    } else {
                        ** GOTO lbl31
                    }
                }
                break block6;
lbl31:
                // 2 sources

                break block7;
lbl32:
                // 2 sources

                break block6;
            }
            v3 = (double)false;
        }
        return (boolean)v3;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        long l = longValue ^ 0x4DCB88D93DA2L;
        boolean bl = VoidUtil3.isEnabled_830();
        int n4 = n;
        MatchExceptionUtil matchExceptionUtil = this;
        boolean bl2 = matchExceptionUtil.boolValue;
        if (bl) {
            if (bl2) {
                int n5 = n4;
                if (bl) {
                    switch (n5) {
                        case 256: 
                        case 257: {
                            int n6;
                            block4: while (true) {
                                n6 = 0;
                                do {
                                    if (n6 != 0) continue block4;
                                    n6 = 2 & 5;
                                } while (!bl);
                                break;
                            }
                            matchExceptionUtil.boolValue = n6;
                            return (4 ^ 5) != 0;
                        }
                        case 259: {
                            boolean bl3 = matchExceptionUtil.string.isEmpty();
                            if (bl) {
                                if (!bl3) {
                                    matchExceptionUtil.string = matchExceptionUtil.string.substring(3 & 4, matchExceptionUtil.string.length() - (5 >> 2));
                                }
                                bl3 = true;
                            }
                            return bl3;
                        }
                    }
                    n5 = 1;
                }
                return n5 != 0;
            }
            bl2 = super.keyTyped(n4, n2, n3);
        }
        return bl2;
    }

    public String getString() {
        MatchExceptionUtil matchExceptionUtil;
        long l = longValue ^ 0x4EFB073B4744L;
        boolean bl = VoidUtil3.isEnabled_831();
        MatchExceptionUtil matchExceptionUtil2 = matchExceptionUtil = colorSetting;
        ColorSetting colorSetting = matchExceptionUtil2.cipherUtil38_1.colorSetting;
        ColorUtil3 colorUtil3 = matchExceptionUtil2.colorUtil3;
        if (!bl) {
            if (colorUtil3 == null) {
                return Integer.toHexString(colorSetting.getValueRGB());
            }
            colorUtil3 = matchExceptionUtil.colorUtil3;
        }
        int n = colorUtil3.gREENBLUEMode.ordinal();
        if (!bl) {
            switch (n) {
                default: {
                    throw new MatchException(null, null);
                }
                case 0: {
                    return Integer.toString(colorSetting.getRed());
                }
                case 1: {
                    return Integer.toString(colorSetting.getGreen());
                }
                case 2: {
                    return Integer.toString(colorSetting.getBlue());
                }
                case 3: 
            }
            n = colorSetting.getAlpha();
        }
        return Integer.toString(n);
    }

    @Override
    public double getDouble_28() {
        return 12.0;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void render(RenderContext var1_1, double var2_2, double var4_3) {
        var6_4 = MatchExceptionUtil.longValue ^ 45462311452613L;
        var8_5 = VoidUtil3.isEnabled_831();
        v0 = this;
        this = var1_1;
        v1 = var1_1 = v0;
        v2 = v1;
        this = v1.getRenderer();
        var9_6 = 0.0;
        if (!var8_5) {
            if (v2.colorUtil3 != null) {
                var9_6 = var1_1.colorUtil3.doubleValue_1;
            }
            this.drawRectangle(var9_6, var1_1.doubleValue, var1_1.method(), var1_1.getDouble_28(), 1.0f, Color.BLACK.getRGB(), SettingUtil4.settingUtil4.getPrimaryColor().getRGB());
            v2 = var1_1;
        }
        v3 = v2.getFontRenderer();
        v4 = var1_1;
        if (var8_5) ** GOTO lbl22
        if (v4.boolValue) {
            v5 = var1_1.string;
            v6 = var9_6;
        } else {
            v4 = var1_1;
lbl22:
            // 2 sources

            v5 = v4.getString();
            v6 = var9_6;
        }
        v3.drawString(v5, v6 + 2.0, var1_1.doubleValue + 2.0, Color.WHITE.getRGB());
    }

    public MatchExceptionUtil(CipherUtil38 cipherUtil38, double d, CipherUtil38 iClickable, double d2) {
        long l = longValue ^ 0x4847FF87EBD1L;
        MatchExceptionUtil matchExceptionUtil = iClickable2;
        IClickable iClickable2 = iClickable;
        IClickable iClickable3 = iClickable = matchExceptionUtil;
        IClickable iClickable4 = iClickable;
        super(cipherUtil38, d, (CipherUtil38)iClickable2);
        ((MatchExceptionUtil)iClickable4).boolValue = 3 >> 2;
        ((MatchExceptionUtil)iClickable4).string = "";
        ((MatchExceptionUtil)iClickable3).colorUtil3 = null;
        ((MatchExceptionUtil)iClickable3).doubleValue = d2;
    }

    public MatchExceptionUtil(CipherUtil38 cipherUtil38, double d, CipherUtil38 cipherUtil382, ColorUtil3 voidUtil3) {
        long l = longValue ^ 0x70F83E38F3B3L;
        MatchExceptionUtil matchExceptionUtil = voidUtil32;
        VoidUtil3 voidUtil32 = voidUtil3;
        VoidUtil3 voidUtil33 = voidUtil3 = matchExceptionUtil;
        VoidUtil3 voidUtil34 = voidUtil3;
        super(cipherUtil38, d, cipherUtil382);
        ((MatchExceptionUtil)voidUtil34).boolValue = 2 & 5;
        ((MatchExceptionUtil)voidUtil34).string = "";
        ((MatchExceptionUtil)voidUtil33).colorUtil3 = voidUtil32;
        ((MatchExceptionUtil)voidUtil33).doubleValue = ((ColorUtil3)voidUtil32).method();
    }

    /*
     * Exception decompiling
     */
    private void doVoid_581() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 7[CASE]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public boolean mouseClicked(double var1_1, double var3_2, int var5_3) {
        block12: {
            block13: {
                block14: {
                    block15: {
                        var6_4 = MatchExceptionUtil.longValue ^ 17857173704695L;
                        var8_5 = VoidUtil3.isEnabled_830();
                        var10_6 = this;
                        v0 = var10_6.isHovered(var1_1, var3_2);
                        if (!var8_5) break block12;
                        if (!v0) break block13;
                        v1 = var5_3;
                        if (!var8_5) break block14;
                        if (v1 != 0) break block15;
                        v2 = var10_6;
                        var9_7 = v2.cipherUtil38_1.colorSetting;
                        this = "";
                        v3 = v2.colorUtil3;
                        if (!var8_5) ** GOTO lbl20
                        if (v3 == null) {
                            this = Integer.toHexString(var9_7.getValueRGB());
                            v4 = var10_6;
                        } else {
                            v3 = var10_6.colorUtil3;
lbl20:
                            // 2 sources

                            switch (v3.gREENBLUEMode.ordinal()) {
                                case 0: {
                                    this = Integer.toString(var9_7.getRed());
                                    v4 = var10_6;
                                    break;
                                }
                                case 1: {
                                    this = Integer.toString(var9_7.getGreen());
                                    v4 = var10_6;
                                    break;
                                }
                                case 2: {
                                    this = Integer.toString(var9_7.getBlue());
                                    v4 = var10_6;
                                    break;
                                }
                                case 3: {
                                    this = Integer.toString(var9_7.getAlpha());
                                }
                                default: {
                                    v4 = var10_6;
                                }
                            }
                        }
                        v4.string = this;
                        var10_6.boolValue = 3 >> 1;
                        return var10_6.boolValue;
                    }
                    v1 = var10_6.boolValue;
                }
                if (var8_5) {
                    if (v1 != 0) {
                        var10_6.boolValue = 2 & 5;
                        var10_6.doVoid_581();
                    }
                    super.mouseClicked(var1_1, var3_2, var5_3);
                    v1 = 4 ^ 5;
                }
                return (boolean)v1;
            }
            v0 = var10_6.boolValue;
        }
        if (var8_5) {
            if (v0) {
                var10_6.boolValue = 5 >> 3;
                var10_6.doVoid_581();
            }
            v0 = false;
        }
        return v0;
    }

    private int getInt_67() {
        int n;
        block10: {
            MatchExceptionUtil matchExceptionUtil;
            block8: {
                block9: {
                    long l = longValue ^ 0x2EC19C41249CL;
                    boolean bl = VoidUtil3.isEnabled_831();
                    matchExceptionUtil = this;
                    if (bl) break block8;
                    if (matchExceptionUtil.colorUtil3 == null) break block9;
                    n = this.colorUtil3.gREENBLUEMode.ordinal();
                    if (bl) break block10;
                    switch (n) {
                        case 0: {
                            return this.cipherUtil38_1.colorSetting.getRed();
                        }
                        case 1: {
                            return this.cipherUtil38_1.colorSetting.getGreen();
                        }
                        case 2: {
                            return this.cipherUtil38_1.colorSetting.getBlue();
                        }
                        case 3: {
                            return this.cipherUtil38_1.colorSetting.getAlpha();
                        }
                    }
                }
                matchExceptionUtil = this;
            }
            n = matchExceptionUtil.cipherUtil38_1.colorSetting.getValueRGB();
        }
        return n;
    }

    @Override
    public double method() {
        long l = longValue ^ 0x5CF3470D0255L;
        return this.doubleValue;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean charTyped(char var1_2) {
        block9: {
            block10: {
                block13: {
                    block14: {
                        block19: {
                            block15: {
                                block16: {
                                    block17: {
                                        block18: {
                                            block11: {
                                                block12: {
                                                    var2_4 = MatchExceptionUtil.longValue ^ 24149536806368L;
                                                    var4_5 = VoidUtil3.isEnabled_831();
                                                    var0_1 = var1_2;
                                                    var1_3 = this;
                                                    v0 = var1_3.boolValue;
                                                    if (var4_5) break block9;
                                                    if (!v0) break block10;
                                                    v1 = var5_6 = var1_3.colorUtil3 != null ? 3 & 5 : 0;
                                                    if (var4_5) break block11;
                                                    if (v1 == 0) break block12;
                                                    v1 = (int)Character.isDigit((char)var0_1);
                                                    if (!var4_5) {
                                                        if (v1 == 0) {
                                                            return 5 >> 3;
                                                        }
                                                        v1 = Integer.parseInt(var1_3.string + (char)var0_1);
                                                    }
                                                    2347319214128926051L ^ var2_4;
                                                    v2 = 255;
                                                    if (var4_5) break block13;
                                                    if (v1 > v2) {
                                                        return (boolean)(3 ^ 3);
                                                    }
                                                    break block14;
                                                }
                                                var0_1 = Character.toLowerCase((char)var0_1);
                                                v1 = (int)Character.isDigit((char)var0_1);
                                            }
                                            if (var4_5) break block15;
                                            if (v1 != 0) break block16;
                                            v3 = var0_1;
                                            8956432267510535137L ^ var2_4;
                                            v4 = 97;
                                            if (var4_5) break block17;
                                            if (v3 < v4) break block18;
                                            v1 = var0_1;
                                            217924434023301690L ^ var2_4;
                                            v2 = 102;
                                            if (var4_5) break block19;
                                            if (v1 <= v2) break block16;
                                        }
                                        v3 = 0;
                                        v4 = 1;
                                    }
                                    return (boolean)v3;
                                }
                                v1 = var1_3.string.length();
                            }
                            9116794248959942131L ^ var2_4;
                            v2 = 8;
                        }
                        if (!var4_5) {
                            if (v1 == v2) {
                                return (boolean)(3 ^ 3);
                            } else {
                                ** GOTO lbl77
                            }
                        }
                        break block13;
                    }
                    var1_3.string = var1_3.string + (char)var0_1;
                    v1 = 2 ^ 3;
                    var1_3.doVoid_581();
                    v2 = 1;
                }
                return (boolean)v1;
            }
            v0 = false;
        }
        return v0;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                MatchExceptionUtil.longValue = VectorUtil.calcUtil3_2(-5024140415624532604L, -1296811737772836838L, MethodHandles.lookup().lookupClass()).calcLong_10(266840404730996L);
                MatchExceptionUtil.listOfObject = new Object[76];
                MatchExceptionUtil.listOfString = new String[76];
                MatchExceptionUtil.doVoid_582();
                MatchExceptionUtil.map = new HashMap<K, V>(13);
                var0 = MatchExceptionUtil.longValue ^ 17731124207843L;
                var2_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var8_3 = new long[6];
                var5_4 = 0;
                var6_5 = "\u00c4oJw\u00c7%m\u0081\u0007<\u00fa\u00de\u00d1M\u00f2\u00cf\u00e8\u00b5\u00e2\u00ecYks\u0018\t\u0000![\u00a0\u00dd\u00de\b";
                var7_6 = "\u00c4oJw\u00c7%m\u0081\u0007<\u00fa\u00de\u00d1M\u00f2\u00cf\u00e8\u00b5\u00e2\u00ecYks\u0018\t\u0000![\u00a0\u00dd\u00de\b".length();
                var4_7 = 0;
                while (true) {
                    var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                    v3 = var8_3;
                    v4 = var5_4++;
                    v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "\u00b3\u00f8`\u00c2\b\u00e5\u00e7QE\u008b\u0013\u00a1\u00c6\u001b+\u00a8";
                    var7_6 = "\u00b3\u00f8`\u00c2\b\u00e5\u00e7QE\u008b\u0013\u00a1\u00c6\u001b+\u00a8".length();
                    var4_7 = 0;
                    while (true) {
                        var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                        v3 = var8_3;
                        v4 = var5_4++;
                        v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    break block9;
                    break;
                }
            }
            var10_9 = v5;
            var12_10 = var2_1.doFinal(new byte[]{(byte)(var10_9 >>> 56), (byte)(var10_9 >>> 48), (byte)(var10_9 >>> 40), (byte)(var10_9 >>> 32), (byte)(var10_9 >>> 24), (byte)(var10_9 >>> 16), (byte)(var10_9 >>> 8), (byte)var10_9});
            v7 = ((long)var12_10[0] & 255L) << 56 | ((long)var12_10[1] & 255L) << 48 | ((long)var12_10[2] & 255L) << 40 | ((long)var12_10[3] & 255L) << 32 | ((long)var12_10[4] & 255L) << 24 | ((long)var12_10[5] & 255L) << 16 | ((long)var12_10[6] & 255L) << 8 | (long)var12_10[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl55:
                // 1 sources

                ** continue;
            }
        }
        MatchExceptionUtil.listOfLong = var8_3;
        MatchExceptionUtil.listOfInteger = new Integer[6];
        MatchExceptionUtil.listOfString[4] = "java/lang/Boolean";
        MatchExceptionUtil.listOfString[5] = "java/lang/Integer";
        MatchExceptionUtil.listOfString[6] = "java/lang/Void";
        MatchExceptionUtil.listOfString[7] = "java/lang/Double";
        MatchExceptionUtil.listOfString[15] = "java/lang/Character";
        MatchExceptionUtil.listOfString[19] = "java/lang/Long";
        MatchExceptionUtil.listOfString[23] = "java/lang/Float";
    }

    private static Throwable calcThrowable_22(Throwable throwable) {
        return throwable;
    }

    private static int calcInt_679(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xA24;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            MatchExceptionUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_680(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = MatchExceptionUtil.calcInt_679(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_763(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_681(long l, long l2) {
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
            case 0 -> 4;
            case 1 -> 2;
            case 2 -> 22;
            case 3 -> 59;
            case 4 -> 46;
            case 5 -> 8;
            case 6 -> 44;
            case 7 -> 30;
            case 8 -> 17;
            case 9 -> 20;
            case 10 -> 57;
            case 11 -> 11;
            case 12 -> 14;
            case 13 -> 27;
            case 14 -> 26;
            case 15 -> 15;
            case 16 -> 1;
            case 17 -> 25;
            case 18 -> 55;
            case 19 -> 54;
            case 20 -> 39;
            case 21 -> 45;
            case 22 -> 24;
            case 23 -> 23;
            case 24 -> 56;
            case 25 -> 3;
            case 26 -> 32;
            case 27 -> 37;
            case 28 -> 21;
            case 29 -> 33;
            case 30 -> 12;
            case 31 -> 47;
            case 32 -> 38;
            case 33 -> 42;
            case 34 -> 52;
            case 35 -> 60;
            case 36 -> 58;
            case 37 -> 13;
            case 38 -> 62;
            case 39 -> 6;
            case 40 -> 50;
            case 41 -> 49;
            case 42 -> 34;
            case 43 -> 16;
            case 44 -> 48;
            case 45 -> 61;
            case 46 -> 28;
            case 47 -> 31;
            case 48 -> 7;
            case 49 -> 0;
            case 50 -> 51;
            case 51 -> 29;
            case 52 -> 53;
            case 53 -> 18;
            case 54 -> 63;
            case 55 -> 41;
            case 56 -> 9;
            case 57 -> 10;
            case 58 -> 19;
            case 59 -> 40;
            case 60 -> 5;
            case 61 -> 36;
            case 62 -> 43;
            default -> 35;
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
        MatchExceptionUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_582() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0001S\u0015n\t\u0017\u001dI\u00172\u0013\u0003\rJ\\#\u0017\u000b\u000bO\u0006n\u0012\u000f\u001eM\\\u01a6";
        objectArray[1] = "s\ry\u0016u%x\u0002hY\b=k\u0005a\u0010";
        objectArray[2] = "w\u000e]\t\u0015>|\u0001LFo:o\u0000\\\tY>x";
        objectArray[3] = "SI1ne\u0007OS32\u007f\u0013_Px#{\u001bYU\"n~\u001fLWx\u0168";
        objectArray[4] = Boolean.TYPE;
        MatchExceptionUtil.listOfString[4] = "java/lang/Boolean";
        objectArray[5] = Integer.TYPE;
        MatchExceptionUtil.listOfString[5] = "java/lang/Integer";
        objectArray[6] = Void.TYPE;
        MatchExceptionUtil.listOfString[6] = "java/lang/Void";
        objectArray[7] = Double.TYPE;
        MatchExceptionUtil.listOfString[7] = "java/lang/Double";
        objectArray[8] = "\u000f?o*\\\u001b\u0013%mvF\u000f\u0003&&gB\u0007\u0005#|*O\u001e\tc{aZ\u001a\t#o*m\u0001\f\"zWK\u001a\u0014$fc";
        objectArray[9] = "\"J2H\u0014\u0005>P0\u0014\u000e\u0011.S{\u0005\n\u0019(V!H\u000f\u001d=T{\u052f";
        objectArray[10] = "xm<bh7dw>>r#ttu/v+rq/bs/gsu\u02db";
        objectArray[11] = "`7XM9\u0012|-Z\u0011#\u0006l.\u0011\u0000'\u000ej+KM\"\n\u007f)\u0011\u03bd";
        objectArray[12] = "]RAh/\u001dV]P'H\u001fCVPls";
        objectArray[13] = "t\u0017R}\f\u0000h\rP!\u0016\u0014x\u000e\u001b0\u0012\u001c~\u000bA}\u0017\u0018k\t\u001b\u010e";
        objectArray[14] = "<!&j)T7.7%DP721hs]$";
        objectArray[15] = Character.TYPE;
        MatchExceptionUtil.listOfString[15] = "java/lang/Character";
        objectArray[16] = "\u000f<Q\u0010\u001fC\u0013&SL\u0005W\u0003%\u0018]\u0002D\u0005`E[\u0019B\t Q\u0010>S\u0014:_P\n";
        objectArray[17] = "aN\u000f$!ujA\u001ek@{aJ\u001a1";
        objectArray[18] = "%q\u0017zSa.~\u000651b!w";
        objectArray[19] = Long.TYPE;
        MatchExceptionUtil.listOfString[19] = "java/lang/Long";
        objectArray[20] = "H\u0003C\u000fccU\u0016\u001b-\"nM\u0010";
        objectArray[21] = "\u001f>\u0003Cse\u0003$\u0001\u001fiq\u0013'J\u000emy\u0015\"\u0010C``\u0019b\u0016\bot\u0015>J$Su\u001e(\u0001\u001fdbB\b";
        objectArray[22] = "\u0007sh\u0019\u001c\u000e\u001bijE\u0006\u001a\u000bj!T\u0002\u0012\ro{\u0019\u0007\u0016\u0018m!\u0573";
        objectArray[23] = Float.TYPE;
        MatchExceptionUtil.listOfString[23] = "java/lang/Float";
        objectArray[24] = "^c\u0004\u001e\u0010\u001cBy\u0006B\n\bRzMS\u000e\u0000T\u007f\u0017\u001e\u0003\u0019X?\u0011U\f\rTcMV\r\u0007E?*v\r\u0007EC\u0006^\u0006\fCt\u0011";
        objectArray[25] = "R\u0007d\u007fE=N\u001df#_)^\u001e-2[!X\u001bw\u007fV8T[v8\u0019<U\u0010n4\u0019\u001cU\u0010n4u)N\u0010";
        objectArray[26] = "Ut\u0010u\u001aPC3MN\u01b6m\u0006\"\u0007-^\u000b\u0004!\u0004 %";
        objectArray[27] = "pqF\t3 )c\u000e^Pt \u007f4W-vM8\u0004\b9\"q\u007f\u0011J=\u001b";
        objectArray[28] = " 5Vp\u001a\u0006h>M}g\u0120\u001aeK:\\Sy4\u000boY=";
        objectArray[29] = "\u0002P\u001bdQ)\rYJb-pHmEuLm3HI|Fr\\ZFeR\u0011\t_\u001c!CrX\u001fI$-";
        objectArray[30] = "\b'\u000fh\b\f]4\u000e*r\u029e7{Jj\u0013N^4\u000b,M";
        objectArray[31] = "n\u0007Z,sy7\u0015\u0012{\u0010->\t+rh\":uYl++jI\u001eyi/S";
        objectArray[32] = "\u001dZG\f5$\u0012S\u0016\nI`Ko\u001f\r$fgB\u0003\u001fIuAM\u0013\u0011&gNT\u0007r qJ@\u001b\u001d2~STx";
        objectArray[33] = "a\u001d[t\u0000cwZ\u0006OV^7HW&\u0000 \u007f\u0018\u0005$?gaMTpA/1\u001fVO";
        objectArray[34] = "\u0001\u0006NC^BX\u0014\u0006\u0014=\u0016Q\b(\u0010Y\u0004Q.93=BFO\u001f@\u0001\u0005S\r\u001by";
        objectArray[35] = "x\\K.gNoBO \n\u0573\u0016NW#gDqYI'i";
        objectArray[36] = "q\u0007TA\u007f!7J\u0015\u0011\u001d'5P\u001f\rg=.UdJgg!\u0003X\rr%%:_\u000b&5q\u0006\u0018\u001ed1H\u0003YA->5E\u0014\u0000}\\";
        objectArray[37] = "}hB1{D\"hL&\u0005A$u^2D_1\u000f\u001cb5\t/rZ/tYM4_dl\u0000qsJ&h9";
        objectArray[38] = "L27\u0004?XO( \u001aQ\tY\"-#-\u001fB-=xhX\u0013{0\u0005.\u0015R+REl[\u0012r)E`\nLKoEoT\u001a0oI>\n#p(C8\\\u001f7=\u0001<e\u001evlIh\u001e\u001ez=\u0017Q";
        objectArray[39] = " \u0014\u0012W1\u001ay\u0006Z\u0000RZp\u001ap\u0000>!&\u001c\u0011\u0004k\u001da\tS\u0000R\u001dq\u0017I\u00164\u001fr\u0014Dm";
        objectArray[40] = "Mzi'rE[=4\u001c\u026dx\u001d,v!7HH?wc";
        objectArray[41] = "\u001eYSG8W\b\u001e\u000e|\u03a2jL^\u000bM>\u0011LRZ\u0013";
        objectArray[42] = "Q\u0010'h!6\b\u0002o?Bv\u0001\u001eP(/`\nb$(ydU^c=;`l^s#!v\n\\p ,\r";
        objectArray[43] = "Y\u001c\u007f'\u0007\u000f\u0011\u0017d*z[\u000e\nF8\u001cX\u000e\fq/zY\u0007I#?FI\u0000L-U";
        objectArray[44] = "49\u0010\u001f('of\u0010[R\u01ba\u0005kNXc%~kB\t=\u001c";
        objectArray[45] = "I1Njm\u0011[y_fUc`IfLUD\u0015cH7mV]rD";
        objectArray[46] = "O2\u0003r30\t\u007fB\"Q)\u001bi\\>1MMu\b+hq\n`J/Q";
        objectArray[47] = "\u0015Q*|~~S\u001ck,\u001cbW!\u007f4`r,Vdt'mO\u0007$!\"\u0003";
        objectArray[48] = "I\n'Ho\u0011Y\r\"F\u0005A^\u0007g-hFX\u0007~\u0018a@$S%I4\u0014_S)\u0018j-\u0019S&F<V\u0019_w\u0018\u0005\u0010\u0019P)N~\u0010\u0015\u0001ww8\u0010\u001a_!\f8\u001cK\u0001\u0018\u00189A\u001b\u0002v\u0012gQUn#\r>D\u001dRd\u0018|@$UbLl\u0014\u0018\u0012w\u000eh-\u0018\u0002i\u0014~K\u001a\u0001j\u0019\u0005";
        objectArray[49] = "yBpA\u0016Su\u0005zFrW{Dk\u00106HtQ\u0010DO\u001f\"\\m\u0002\u0002^r>+\u0007IF+\u0002l\u0012\u000bB\u0012R L\u0013\u001fo\\)\u001eI/";
        objectArray[50] = "-y9/s\u0014er\"\"\u000e\u01b3\u0017.gc?\u0016l.k2a";
        objectArray[51] = "\u0001\u000e\u000e5\u001a;\u0017IS\u000eD}.S\u0016c_k\u00024U3\u001b7WOU?Jin\tU0\u0014?\u0015\tYaJ\u0006TJP5Ke\u0005\n\u00050%";
        objectArray[52] = "b\u0002\u0010_\u001bx9]\u0010\u001ba\u00b7SPN\u0018Pz(PBI\u000eC";
        objectArray[53] = "j\"\u001bmw%?1\u001a/\r\u01abUs_n<,.sS?b";
        objectArray[54] = "\u0002*Cs;L\u0014m\u001eH\u0174qT-\u0015xf\f\u0012`T(\u0004";
        objectArray[55] = "H\u0003=&\u0010l^D`\u001d\u04cfQ\u001a\u0004e,\u0016*\u001a\b4r/";
        objectArray[56] = "_&~~\u0010TIa#E\u0184i\r!&t\u0016\u0012\r-w*/";
        objectArray[57] = "uK\fIE!=@\u0017D8\u01b0O\u001f\u0015\u0002Uw5\\\u000f\u0004\t";
        objectArray[58] = "5Io\u000f*\u001c`ZnMP\u04cc\n\u0018+\fa\u0015q\u0018']?,";
        objectArray[59] = "YK\"Yc0\u001aQ$\u0005\u000e\u03c8g\rwEm1\u0001\u000ftF`J";
        objectArray[60] = "lT\rvd1$_\u0016{\u0019\u0415V\u0004\u0010<\"d5UPi'\n";
        objectArray[61] = "c2xT B: 0\u0003C\u00163<\u000f\u0014.\u00148@{\u0014x\u0010g|<\u0001:\u0014^";
        objectArray[62] = "6\u0000,yQ\u0014i\u0000\"n/\u0015a<7mN\u000figpm\u0014\u0000?[7xV\u0004\u0006^v'\u001f\u000b{\u0018;fOi";
        objectArray[63] = "Z>JK1JT9\u0015QRKW +I3AS&\u0002x5@]&s^cG_dKL+VS\\";
        objectArray[64] = "d\u0005\u001ct\u0012j=\u0017T#q*4\u000bn*\f<YL^u\u0018he\u000bK7\u001cQe\u001bU-\n7g\u0018V q";
        objectArray[65] = "R!q]@,\u0011;w\u0001-\u0250lf:\b\u00175W?(@@";
        objectArray[66] = "\\)r\u000fJ1\u0005;:X)q\f'\u0003QQj\b[qO\u0012cXg6ZPgag&DJq\u0007e%GG\n";
        objectArray[67] = ";Hj/N\u001e.\u0010f3q\u001c<R\t%\u0015\u001a<.<rA\u0017<^g7K\u0004Q\u0012;=\u0012\u001c7\u00108>\u001fg";
        objectArray[68] = "]i\u0019ZF O!\bV~Gp\u0019&r~u\u0001;\u001f\u0007FgI*\u0013";
        objectArray[69] = "\u0012i\u001dkv\u001c\u0004.@P\u0130!DnK`+\\\u0002#\n0";
        objectArray[70] = "\rlY@H\u0018\u001f$HLpO\r!`j: ['\u0001LI\u001c\u001c2CHp";
        objectArray[71] = "\u0004u/Pz\u000e[u!G\u0004\u000fSR%N_\u000fNs.Q\u0004HN)!\u00078\u000f[k%>=N\u0004\"*C{\u0003ErH";
        objectArray[72] = ";<QK\u0014H-{\fp\u01ffunx\u000fKE\u0016?8ZN";
        objectArray[73] = "(\u00117\u0016yL`\u001a,\u001b\u0004\u0018\u007f\u0007\u001a\u0003b\u000bH\u00162\bi\r\u007f\u0001T\u000b}\u0012n\u0015i\bg\u0005p{";
        objectArray[74] = "\fg}\u0015KCC&;K9MF7#\u0012PN<`8OP\u0013\u0000'-\rT*";
        Object[] objectArray2 = objectArray;
        objectArray[75] = "\u000f=<{\u001d\u0012V/t,~F_3^,\u0012)\t5?(G\u0015N },~";
    }

    private static Class calcClass_513(long l, long l2) {
        Class<?> clazz = null;
        int n = MatchExceptionUtil.calcInt_681(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            MatchExceptionUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1539(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1540(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1541(long l, long l2) {
        int n = MatchExceptionUtil.calcInt_681(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = MatchExceptionUtil.calcClass_513(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MatchExceptionUtil.calcClass_513(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MatchExceptionUtil.calcField_1539(clazz3, string2, clazz2)) != null) {
                    MatchExceptionUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MatchExceptionUtil.calcField_1540(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MatchExceptionUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MatchExceptionUtil.calcClass_513(1236345788959004L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1539(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1540(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1541(long l, long l2) {
        int n = MatchExceptionUtil.calcInt_681(l, l2);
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
                clazz3 = MatchExceptionUtil.calcClass_513(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MatchExceptionUtil.calcClass_513(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MatchExceptionUtil.calcMethod_1539(clazz, string, clazz2, n2, classArray2)) != null) {
                        MatchExceptionUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MatchExceptionUtil.calcClass_513(1236345788959004L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MatchExceptionUtil.calcMethod_1540(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MatchExceptionUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MatchExceptionUtil.calcClass_513(1236345788959004L, 0L);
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

    private static MethodHandle calcMethodHandle_513(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'I' || c == 'g' || c == '\u00f3' || c == 'W') {
                field = MatchExceptionUtil.calcField_1541(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'I' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'g' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = MatchExceptionUtil.calcMethod_1541(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'e' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'P' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_681(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = MatchExceptionUtil.calcMethodHandle_513(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_764(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ CallSite plainSite_1400_init() {
        return MatchExceptionUtil.calcCallSite_764(MethodHandles.lookup(), "e", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)V", null));
    }

    private static /* synthetic */ void plainSite_1400(Object object, long l, long l2) {
        ((CipherUtil38)object).doVoid_1063();
    }

    private static /* synthetic */ CallSite plainSite_1401_init() {
        return MatchExceptionUtil.calcCallSite_764(MethodHandles.lookup(), "e", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)V", null));
    }

    private static /* synthetic */ void plainSite_1401(Object object, long l, long l2) {
        ((CipherUtil38)object).doVoid_1063();
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MatchExceptionUtil.class, "calcInt_680", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(MatchExceptionUtil.class, "calcObject_681", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

