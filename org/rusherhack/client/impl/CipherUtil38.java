/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.CipherUtil27;
import org.rusherhack.client.impl.ColorSettingUtil2;
import org.rusherhack.client.impl.ColorUtil3;
import org.rusherhack.client.impl.ColorUtil5;
import org.rusherhack.client.impl.GREENBLUEMode;
import org.rusherhack.client.impl.IPanelItemUtil;
import org.rusherhack.client.impl.MatchExceptionUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil3;
import org.rusherhack.client.impl.VoidUtil4;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil38
extends IPanelItemUtil {
    private static Color color;
    private final CipherUtil27 cipherUtil27;
    private final ColorUtil3 colorUtil3;
    private final ColorSetting colorSetting;
    private static final IGraphic CONST_3978;
    private final MatchExceptionUtil matchExceptionUtil;
    private static final IGraphic CONST_3980;
    private final ColorUtil5 colorUtil5;
    private final VoidUtil4 voidUtil4;
    private final CipherUtil27 cipherUtil27_1;
    private final MatchExceptionUtil matchExceptionUtil_1;
    private final ColorUtil3 colorUtil3_1;
    private final MatchExceptionUtil matchExceptionUtil_2;
    private Color color_1;
    private final ColorUtil3 colorUtil3_2;
    private final MatchExceptionUtil matchExceptionUtil_3;
    private final ColorUtil3 colorUtil3_3;
    private static final IGraphic CONST_3991;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     */
    static {
        block22: {
            block21: {
                block20: {
                    block19: {
                        CipherUtil38.longValue = VectorUtil.calcUtil3_2(7038692681934281413L, -3767352309121779901L, MethodHandles.lookup().lookupClass()).calcLong_10(258462825104353L);
                        var20 = CipherUtil38.longValue ^ 104403204686545L;
                        CipherUtil38.listOfObject = new Object[111];
                        CipherUtil38.listOfString_2 = new String[111];
                        CipherUtil38.doVoid_1064();
                        CipherUtil38.map = new HashMap<K, V>(13);
                        var11_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            v2 = v2;
                            v2[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[8];
                        var16_4 = 0;
                        var15_5 = "\u00df3\u0089\u00d0u\u0003\u0013\u00beDw\u00c5\u00b4q\u00f6\u00bb\u00de\u007f+z\u00da8\u00ffIB@\u00ad\u00cd\u0089\u00cb\u00195\u000b\u00d2\u00a6\u00a6\u00faTX\u00c9+_\u0018^L/i\u008b\u00d2\u0087m\u00121\u00dbw\u00bc9v\u00b8Ye\u0012\u00db\u00be\u00f2Hcc-\u00f3\u001cli1\u00e2\u009d\u00b9\u000fmdv\u00a6N\u00d4e@ST\u0090\u001a\u00b6z\u0096\u00ee\u008f\u00de\u00ec:\u00dcq\u0085\u00c0,N\u001bo\u0017g\u00a7?\u00eb\u00b0Y},;\u0096a\u008d\n\u00ea,\u0003\\\u00bf(\u0081\u00a0\u008a\u009d\u00a1\u008d\u00fd\u00f9D\u00cf\u00bd\u00b7@\u00e9-[\u00a1\u00bfPp\u00d8\u00a2\u00b5\u00ca\u00a7\\\u00da\u00d4\u009f\u0000np\u00a9\u00fa\u0096T\u00cd\u00bf}\u00e7:X\u00bd\u00ac:\u008f\u00d8+\u00e2\u008d<\u001a\bF\u0096s\u00e0\u009dp\u001f\u00dd\u00c3\u00f3c@29iE\u00e2\u0016\u0081\u00a1\u0090{\u00bc\u00b9@\u0098\u00bd7w7\u00c7\u0093oV\u00e7\u00ca\u00b2\u00e4 \u00c7M\t\u0084M\u00f7zt\u00fc\u009a\u00fa\u008b\u00b8*\u009d\u00d4\u0005\u001a\u00f5]\u00a2\u00f8KR\u00fd\u00d4j\u0019\u008d:{\u0087\u00fa\u0098\u00de\r\u0086\u008f1\u0093E\u00ca\u001a\u00e2=!\u0002\u00d2w\b\u0010\u00d6\u00e3\u0083R\u009cR\u0017\u00ec1=/\u00f3~ \u008d\u0082HO\u007fqu\u00d9Kc4j\u008c\u00a6\b\u0080D\u00d9\u00c9\u00d07\u00c6\u00a9b\t\u001a\u0003S\u009c|\u00ff\u0094\u0016\u00f6\u00db\u0015\u00dc\u00cd\u00868b\u00c0(\u00fe-\u00fb\u00a9\u0088\u009c\u0002\u008d\u008e\u00f1\u00b1K\u00f0\u00e76>\u0087\u00ecNZ\u00fb\u009f76\u00af\u00bf\t>7\u00e4\u0017\u00bd";
                        var17_6 = "\u00df3\u0089\u00d0u\u0003\u0013\u00beDw\u00c5\u00b4q\u00f6\u00bb\u00de\u007f+z\u00da8\u00ffIB@\u00ad\u00cd\u0089\u00cb\u00195\u000b\u00d2\u00a6\u00a6\u00faTX\u00c9+_\u0018^L/i\u008b\u00d2\u0087m\u00121\u00dbw\u00bc9v\u00b8Ye\u0012\u00db\u00be\u00f2Hcc-\u00f3\u001cli1\u00e2\u009d\u00b9\u000fmdv\u00a6N\u00d4e@ST\u0090\u001a\u00b6z\u0096\u00ee\u008f\u00de\u00ec:\u00dcq\u0085\u00c0,N\u001bo\u0017g\u00a7?\u00eb\u00b0Y},;\u0096a\u008d\n\u00ea,\u0003\\\u00bf(\u0081\u00a0\u008a\u009d\u00a1\u008d\u00fd\u00f9D\u00cf\u00bd\u00b7@\u00e9-[\u00a1\u00bfPp\u00d8\u00a2\u00b5\u00ca\u00a7\\\u00da\u00d4\u009f\u0000np\u00a9\u00fa\u0096T\u00cd\u00bf}\u00e7:X\u00bd\u00ac:\u008f\u00d8+\u00e2\u008d<\u001a\bF\u0096s\u00e0\u009dp\u001f\u00dd\u00c3\u00f3c@29iE\u00e2\u0016\u0081\u00a1\u0090{\u00bc\u00b9@\u0098\u00bd7w7\u00c7\u0093oV\u00e7\u00ca\u00b2\u00e4 \u00c7M\t\u0084M\u00f7zt\u00fc\u009a\u00fa\u008b\u00b8*\u009d\u00d4\u0005\u001a\u00f5]\u00a2\u00f8KR\u00fd\u00d4j\u0019\u008d:{\u0087\u00fa\u0098\u00de\r\u0086\u008f1\u0093E\u00ca\u001a\u00e2=!\u0002\u00d2w\b\u0010\u00d6\u00e3\u0083R\u009cR\u0017\u00ec1=/\u00f3~ \u008d\u0082HO\u007fqu\u00d9Kc4j\u008c\u00a6\b\u0080D\u00d9\u00c9\u00d07\u00c6\u00a9b\t\u001a\u0003S\u009c|\u00ff\u0094\u0016\u00f6\u00db\u0015\u00dc\u00cd\u00868b\u00c0(\u00fe-\u00fb\u00a9\u0088\u009c\u0002\u008d\u008e\u00f1\u00b1K\u00f0\u00e76>\u0087\u00ecNZ\u00fb\u009f76\u00af\u00bf\t>7\u00e4\u0017\u00bd".length();
                        var14_7 = 64;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block19;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = CipherUtil38.calcString_1093(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u000e:\u00ea\u00fbg;\u00f7\u001e\u00dco6\u0013\u0080\u00eagO\u00f2D\u00e8\u00c2\u00d7\u00c0\u0081\u00b3\f\u00a2\u001f\u00ec^\u00fd+\u00a3c\u00f55\u00e7e_\u00e7\u009cro\u009782\u0015\u00f2\u00c7\u00ca\u00e1x\u000e\u001fn\u00b1i\u0010WB-z9\u00da\u00d9\u0000\u001f\u0081\u0083\u00874\u00f3BN";
                            var17_6 = "\u000e:\u00ea\u00fbg;\u00f7\u001e\u00dco6\u0013\u0080\u00eagO\u00f2D\u00e8\u00c2\u00d7\u00c0\u0081\u00b3\f\u00a2\u001f\u00ec^\u00fd+\u00a3c\u00f55\u00e7e_\u00e7\u009cro\u009782\u0015\u00f2\u00c7\u00ca\u00e1x\u000e\u001fn\u00b1i\u0010WB-z9\u00da\u00d9\u0000\u001f\u0081\u0083\u00874\u00f3BN".length();
                            var14_7 = 56;
                            var13_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block19;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = CipherUtil38.calcString_1093(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block20;
                            break;
                        }
                    }
                    var19_9 = var11_1.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                CipherUtil38.listOfString = var18_3;
                CipherUtil38.listOfString_1 = new String[8];
                var1_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var2_11 = 1; var2_11 < 8; ++var2_11) {
                    v9 = v9;
                    v9[var2_11] = (byte)(var20 << var2_11 * 8 >>> 56);
                }
                var1_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var0_12 = new long[2];
                var4_13 = 0;
                var5_14 = "\u009b\u009b\"Q\u00c4\u00f2\u00e4I\u000b\u00fdj\u0097\u00f3.\u007f#";
                var6_15 = "\u009b\u009b\"Q\u00c4\u00f2\u00e4I\u000b\u00fdj\u0097\u00f3.\u007f#".length();
                var3_16 = 0;
                while (true) {
                    break block21;
                    break;
                }
lbl75:
                // 1 sources

                while (true) {
                    var0_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var3_16 < var6_15) ** continue;
                    break block22;
                    break;
                }
            }
            var7_17 = var5_14.substring(var3_16, var3_16 += 8).getBytes("ISO-8859-1");
            v10 = var4_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var1_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        var22_20 = null;
        try {
            3601460309586225712L ^ var20;
            v11 = var22_20 = new VectorGraphic("rusherhack/graphics/icon/copy.svg", (int)var0_12[0], (int)var0_12[1]);
        }
        catch (IOException var23_21) {
            6567354453231377393L ^ var20;
            JsonConfigurationUtil.CONST_4230.warn("Failed to load Classic theme copy icon");
            v11 = var22_20;
        }
        CipherUtil38.CONST_3978 = v11;
        var23_22 = null;
        try {
            2138237148843855249L ^ var20;
            v12 = var23_22 = new VectorGraphic("rusherhack/graphics/icon/paste.svg", (int)var0_12[1], (int)var0_12[1]);
        }
        catch (IOException var24_23) {
            5757881622750862586L ^ var20;
            JsonConfigurationUtil.CONST_4230.warn("Failed to load Classic theme paste icon");
            v12 = var23_22;
        }
        CipherUtil38.CONST_3991 = v12;
        var24_24 = null;
        try {
            4669211763453084949L ^ var20;
            v13 = var24_24 = new VectorGraphic("rusherhack/graphics/icon/success.svg", (int)var0_12[1], (int)var0_12[1]);
        }
        catch (IOException v14) {
            3042861132942975207L ^ var20;
            JsonConfigurationUtil.CONST_4230.warn("Failed to load Classic theme success icon");
            v13 = var24_24;
        }
        CipherUtil38.CONST_3980 = v13;
        CipherUtil38.color = null;
        CipherUtil38.listOfString[7] = " T\u009d\u00ca\u00e96\u0097\u00a0";
        CipherUtil38.listOfString_2[3] = "java/lang/Boolean";
        CipherUtil38.listOfString_2[5] = "java/lang/Character";
        CipherUtil38.listOfString_2[9] = "java/lang/Void";
        CipherUtil38.listOfString_2[18] = "java/lang/Double";
        CipherUtil38.listOfString_2[19] = "java/lang/Integer";
        CipherUtil38.listOfString_2[25] = "java/lang/Float";
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean mouseClicked(double var1_2, double var3_3, int var5_4) {
        block17: {
            block16: {
                var6_6 = CipherUtil38.longValue ^ 72378699391433L;
                var8_7 = VoidUtil3.isEnabled_830();
                var0_1 = var5_4;
                var5_5 = this;
                v0 = var5_5.colorUtil5.isHovered(var1_2, var3_3);
                if (var8_7) {
                    if (v0) {
                        return var5_5.colorUtil5.mouseClicked(var1_2, var3_3, var0_1);
                    }
                    v0 = var5_5.voidUtil4.isHovered(var1_2, var3_3);
                }
                if (var8_7) {
                    if (v0) {
                        return var5_5.voidUtil4.mouseClicked(var1_2, var3_3, var0_1);
                    }
                    v0 = var5_5.colorUtil3_3.isHovered(var1_2, var3_3);
                }
                if (var8_7) {
                    if (v0) {
                        return var5_5.colorUtil3_3.mouseClicked(var1_2, var3_3, var0_1);
                    }
                    v0 = var5_5.colorUtil3.isHovered(var1_2, var3_3);
                }
                if (!var8_7) break block16;
                if (v0) {
                    return var5_5.colorUtil3.mouseClicked(var1_2, var3_3, var0_1);
                }
                v1 = var5_5.colorUtil3_2;
                if (!var8_7) break block17;
                v0 = v1.isHovered(var1_2, var3_3);
            }
            if (v0) {
                return var5_5.colorUtil3_2.mouseClicked(var1_2, var3_3, var0_1);
            }
            v2 = var5_5;
            if (!var8_7) ** GOTO lbl38
            v1 = v2.colorUtil3_1;
        }
        if (v1 != null) {
            v3 = var5_5.colorUtil3_1.isHovered(var1_2, var3_3);
            if (var8_7) {
                if (v3) {
                    return var5_5.colorUtil3_1.mouseClicked(var1_2, var3_3, var0_1);
                } else {
                    ** GOTO lbl-1000
                }
            }
        } else lbl-1000:
        // 3 sources

        {
            v2 = var5_5;
lbl38:
            // 2 sources

            v3 = v2.cipherUtil27.isHovered(var1_2, var3_3);
        }
        if (var8_7) {
            if (v3) {
                return var5_5.cipherUtil27.mouseClicked(var1_2, var3_3, var0_1);
            }
            v3 = var5_5.cipherUtil27_1.isHovered(var1_2, var3_3);
        }
        if (var8_7) {
            if (v3) {
                return var5_5.cipherUtil27_1.mouseClicked(var1_2, var3_3, var0_1);
            }
            v4 = var5_5;
            v5 = var1_2;
            v4.matchExceptionUtil.mouseClicked(var1_2, var3_3, var0_1);
            var5_5.matchExceptionUtil_2.mouseClicked(v5, var3_3, var0_1);
            var5_5.matchExceptionUtil_3.mouseClicked(var1_2, var3_3, var0_1);
            var5_5.matchExceptionUtil_1.mouseClicked(var1_2, var3_3, var0_1);
            v3 = super.mouseClicked(v5, var3_3, var0_1);
        }
        return v3;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        long l = longValue ^ 0x1C25C00D539CL;
        boolean bl = VoidUtil3.isEnabled_830();
        int n4 = n3;
        CipherUtil38 cipherUtil38 = this;
        boolean bl2 = cipherUtil38.matchExceptionUtil.keyTyped(n, n2, n4);
        if (bl) {
            if (bl2) {
                return (4 ^ 5) != 0;
            }
            bl2 = cipherUtil38.matchExceptionUtil_2.keyTyped(n, n2, n4);
        }
        if (bl) {
            if (bl2) {
                return 5 >> 2;
            }
            bl2 = cipherUtil38.matchExceptionUtil_3.keyTyped(n, n2, n4);
        }
        if (bl) {
            if (bl2) {
                return (3 & 5) != 0;
            }
            bl2 = cipherUtil38.matchExceptionUtil_1.keyTyped(n, n2, n4);
        }
        if (bl) {
            if (bl2) {
                return (2 ^ 3) != 0;
            }
            bl2 = super.keyTyped(n, n2, n4);
        }
        return bl2;
    }

    @Override
    public double getHeight(boolean bl) {
        long l = longValue ^ 0x11D4379103F8L;
        boolean bl2 = bl;
        CipherUtil38 cipherUtil38 = this;
        return super.getHeight(bl2) + ((VoidUtil3)cipherUtil38.matchExceptionUtil_1).doubleValue + 1.0;
    }

    /*
     * Unable to fully structure code
     */
    public void doVoid_1063() {
        block10: {
            block11: {
                block9: {
                    block8: {
                        var1_1 = CipherUtil38.longValue ^ 92843201507886L;
                        var3_2 = VoidUtil3.isEnabled_830();
                        v0 = var4_3 = this;
                        if (!var3_2) ** GOTO lbl14
                        if (v0.color_1 != null) {
                            v1 = var4_3.colorSetting.getRealValue().equals(var4_3.color_1);
                            if (var3_2) {
                                if (v1) {
                                    return;
                                } else {
                                    ** GOTO lbl-1000
                                }
                            }
                        } else lbl-1000:
                        // 3 sources

                        {
                            v2 = var4_3;
                            v0 = v2;
                            v2.color_1 = v2.colorSetting.getValue();
lbl14:
                            // 2 sources

                            v1 = v0.colorUtil5.boolValue;
                        }
                        if (!var3_2) break block8;
                        if (v1) break block9;
                        v3 = var4_3;
                        if (!var3_2) break block10;
                        v1 = v3.voidUtil4.boolValue;
                    }
                    if (!v1) break block11;
                }
                return;
            }
            v3 = var4_3;
        }
        v3.voidUtil4.floatValue = var4_3.colorSetting.getHue();
        this = Color.RGBtoHSB(v3.colorSetting.getRed(), var4_3.colorSetting.getGreen(), var4_3.colorSetting.getBlue(), null);
        var4_3.colorUtil5.doubleValue_1 = var4_3.colorUtil5.floatValue * this[4 ^ 5];
        v3.colorUtil5.doubleValue = var4_3.colorUtil5.floatValue * (1.0f - this[2]);
    }

    /*
     * Unable to fully structure code
     */
    public CipherUtil38(PanelBase<?> var1_1, ColorSettingUtil2 var2_2, ColorSetting var3_3) {
        var4_4 = CipherUtil38.longValue ^ 37279323549004L;
        var6_5 = VoidUtil3.isEnabled_831();
        v0 = this;
        this = var3_3;
        v1 = var3_3 = v0;
        v2 = var3_3;
        var3_3(var1_1, var2_2);
        v2.color_1 = null;
        v2.colorSetting = this;
        v3 = var3_3;
        v4 = var3_3;
        var3_3.colorUtil5 = new ColorUtil5((CipherUtil38)v4, 3 & 5, (CipherUtil38)v4);
        v5 = var3_3;
        v6 = var3_3;
        v3.voidUtil4 = new VoidUtil4((CipherUtil38)v6, var3_3.colorUtil5.getDouble_27() + 2.0, (CipherUtil38)v6);
        v7 = var3_3;
        v8 = var3_3;
        var3_3.colorUtil3_3 = new ColorUtil3((CipherUtil38)v8, var3_3.voidUtil4.getDouble_27() + 2.0, (CipherUtil38)v8, GREENBLUEMode.RED);
        v9 = var3_3;
        v10 = var3_3;
        var3_3.colorUtil3 = new ColorUtil3((CipherUtil38)v10, var3_3.voidUtil4.getDouble_27() + 2.0, (CipherUtil38)v10, GREENBLUEMode.GREEN);
        v11 = var3_3;
        v12 = var3_3;
        var3_3.colorUtil3_2 = new ColorUtil3((CipherUtil38)v12, var3_3.voidUtil4.getDouble_27() + 2.0, (CipherUtil38)v12, GREENBLUEMode.BLUE);
        v13 = var3_3;
        v14 = var3_3;
        var3_3.matchExceptionUtil = new MatchExceptionUtil((CipherUtil38)v14, var3_3.colorUtil3_3.getDouble_27() + 1.0, (CipherUtil38)v14, var3_3.colorUtil3_3);
        v15 = var3_3;
        v16 = var3_3;
        var3_3.matchExceptionUtil_2 = new MatchExceptionUtil((CipherUtil38)v16, var3_3.colorUtil3_3.getDouble_27() + 1.0, (CipherUtil38)v16, var3_3.colorUtil3);
        v17 = var3_3;
        v18 = var3_3;
        var3_3.matchExceptionUtil_3 = new MatchExceptionUtil((CipherUtil38)v18, var3_3.colorUtil3_3.getDouble_27() + 1.0, (CipherUtil38)v18, var3_3.colorUtil3_2);
        if (var6_5) ** GOTO lbl61
        if (v1.colorSetting.isAlphaAllowed()) {
            v19 = var3_3;
            v20 = var3_3;
            var3_3.colorUtil3_1 = new ColorUtil3((CipherUtil38)v20, var3_3.matchExceptionUtil.getDouble_27() + 2.0, (CipherUtil38)v20, GREENBLUEMode.ALPHA);
        } else {
            v1 = var3_3;
lbl61:
            // 2 sources

            v19 = v1;
            v1.colorUtil3_1 = null;
        }
        v21 = var3_3;
        if (v21.colorUtil3_1 != null) {
            v22 = var3_3.colorUtil3_1.getDouble_27() + 2.0;
            v23 = var3_3;
        } else {
            v22 = var3_3.matchExceptionUtil.getDouble_27() + 2.0;
            v23 = var3_3;
        }
        v19.matchExceptionUtil_1 = new MatchExceptionUtil((CipherUtil38)v21, v22, (CipherUtil38)v23, var3_3.colorUtil5.method() - 26.0);
        v24 = var3_3;
        2668300511742131835L ^ var4_4;
        v25 = var3_3;
        var3_3.cipherUtil27 = new CipherUtil27((CipherUtil38)var3_3, "Copy", var3_3.colorUtil5.method() - 25.0, var3_3.matchExceptionUtil_1.doubleValue, (CipherUtil38)v25, var3_3.matchExceptionUtil_1, (Function<MatchExceptionUtil, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$new$0(org.rusherhack.client.impl.MatchExceptionUtil ), (Lorg/rusherhack/client/impl/MatchExceptionUtil;)Ljava/lang/Boolean;)((CipherUtil38)v25), CipherUtil38.CONST_3978);
        v26 = var3_3;
        4425646931255676229L ^ var4_4;
        v27 = var3_3;
        var3_3.cipherUtil27_1 = new CipherUtil27((CipherUtil38)var3_3, "Paste", var3_3.colorUtil5.method() - 12.0, var3_3.matchExceptionUtil_1.doubleValue, (CipherUtil38)v27, var3_3.matchExceptionUtil_1, (Function<MatchExceptionUtil, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$new$1(org.rusherhack.client.impl.MatchExceptionUtil ), (Lorg/rusherhack/client/impl/MatchExceptionUtil;)Ljava/lang/Boolean;)((CipherUtil38)v27), CipherUtil38.CONST_3991);
        if (var6_5) {
            Setting.setBool_49(Setting.isEnabled_2550() == false);
        }
    }

    @Override
    public boolean charTyped(char c) {
        long l = longValue ^ 0x441888447BDEL;
        boolean bl = VoidUtil3.isEnabled_830();
        char c2 = c;
        CipherUtil38 cipherUtil38 = this;
        boolean bl2 = cipherUtil38.matchExceptionUtil.charTyped(c2);
        if (bl) {
            if (bl2) {
                return 3 >> 1;
            }
            bl2 = cipherUtil38.matchExceptionUtil_2.charTyped(c2);
        }
        if (bl) {
            if (bl2) {
                return 5 >> 2;
            }
            bl2 = cipherUtil38.matchExceptionUtil_3.charTyped(c2);
        }
        if (bl) {
            if (bl2) {
                return (4 ^ 5) != 0;
            }
            bl2 = cipherUtil38.matchExceptionUtil_1.charTyped(c2);
        }
        if (bl) {
            if (bl2) {
                return (4 ^ 5) != 0;
            }
            bl2 = super.charTyped(c2);
        }
        return bl2;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        CipherUtil38 cipherUtil38;
        long l = longValue ^ 0x49AE402C49BDL;
        boolean bl = VoidUtil3.isEnabled_830();
        int n2 = n;
        CipherUtil38 cipherUtil382 = cipherUtil38 = this;
        CipherUtil38 cipherUtil383 = cipherUtil382;
        cipherUtil382.colorUtil5.mouseReleased(d, d2, n2);
        cipherUtil382.voidUtil4.mouseReleased(d, d2, n2);
        cipherUtil382.colorUtil3_3.mouseReleased(d, d2, n2);
        cipherUtil382.colorUtil3.mouseReleased(d, d2, n2);
        cipherUtil382.colorUtil3_2.mouseReleased(d, d2, n2);
        if (bl) {
            if (cipherUtil383.colorUtil3_1 != null) {
                cipherUtil38.colorUtil3_1.mouseReleased(d, d2, n2);
            }
            cipherUtil383 = cipherUtil38;
        }
        cipherUtil383.matchExceptionUtil.mouseReleased(d, d2, n2);
        cipherUtil383.matchExceptionUtil_2.mouseReleased(d, d2, n2);
        cipherUtil383.matchExceptionUtil_3.mouseReleased(d, d2, n2);
        cipherUtil383.matchExceptionUtil_1.mouseReleased(d, d2, n2);
        double d3 = d;
        cipherUtil383.cipherUtil27.mouseReleased(d3, d2, n2);
        cipherUtil383.cipherUtil27_1.mouseReleased(d, d2, n2);
        super.mouseReleased(d3, d2, n2);
    }

    private /* synthetic */ Boolean lambda$new$0(MatchExceptionUtil iClickable) {
        long l = longValue ^ 0x6A26F0370D9EL;
        CipherUtil38 cipherUtil38 = iClickable2;
        IClickable iClickable2 = iClickable;
        iClickable = cipherUtil38;
        Globals.Minecraft.keyboardHandler.method_1455(((MatchExceptionUtil)iClickable2).getString());
        color = ((CipherUtil38)iClickable).colorSetting.getRealValue();
        return (3 & 5) != 0;
    }

    private /* synthetic */ Boolean lambda$new$1(MatchExceptionUtil iClickable) {
        Object object;
        Object object2;
        block8: {
            block6: {
                Object object3;
                boolean bl;
                block7: {
                    block5: {
                        long l = longValue ^ 0x4E93C12A42ADL;
                        CipherUtil38 cipherUtil38 = object4;
                        Object object4 = iClickable;
                        iClickable = cipherUtil38;
                        object4 = Globals.Minecraft.keyboardHandler.method_1460();
                        bl = VoidUtil3.isEnabled_830();
                        object2 = color;
                        object3 = object4;
                        if (!bl) break block5;
                        if (object3 == null) break block6;
                        object3 = object4;
                    }
                    if (!bl) break block7;
                    if (((String)object3).isBlank()) break block6;
                    object3 = object4;
                }
                object = object4 = ColorUtils.parseColor((String)object3);
                if (!bl) break block8;
                if (object != null) {
                    object2 = object4;
                }
            }
            object = object2;
        }
        if (object != null) {
            ((CipherUtil38)iClickable).colorSetting.setValue(object2);
            return 5 >> 2;
        }
        return false;
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        long l = longValue ^ 0x78B74C38D1FBL;
        boolean bl = VoidUtil3.isEnabled_830();
        CipherUtil38 cipherUtil38 = object2;
        Object object2 = object;
        Object object3 = object = cipherUtil38;
        Object object4 = object3;
        super.doVoid_1063();
        ((CipherUtil38)object3).colorUtil5.render((RenderContext)object2, d, d2);
        ((CipherUtil38)object3).voidUtil4.render((RenderContext)object2, d, d2);
        ((CipherUtil38)object3).colorUtil3_3.render((RenderContext)object2, d, d2);
        ((CipherUtil38)object3).colorUtil3.render((RenderContext)object2, d, d2);
        ((CipherUtil38)object3).colorUtil3_2.render((RenderContext)object2, d, d2);
        ((CipherUtil38)object3).matchExceptionUtil.render((RenderContext)object2, d, d2);
        ((CipherUtil38)object3).matchExceptionUtil_2.render((RenderContext)object2, d, d2);
        ((CipherUtil38)object3).matchExceptionUtil_3.render((RenderContext)object2, d, d2);
        if (bl) {
            if (((CipherUtil38)object4).colorUtil3_1 != null) {
                ((CipherUtil38)object).colorUtil3_1.render((RenderContext)object2, d, d2);
            }
            Object object5 = object;
            object4 = object5;
            ((CipherUtil38)object5).matchExceptionUtil_1.render((RenderContext)object2, d, d2);
            ((CipherUtil38)object5).cipherUtil27.render((RenderContext)object2, d, d2);
        }
        ((CipherUtil38)object4).cipherUtil27_1.render((RenderContext)object2, d, d2);
    }

    private static IdentifierException calcclass_151_506(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1093(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static String calcString_1094(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6398;
        if (listOfString_1[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l2, objectArray);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = listOfString[n2].getBytes("ISO-8859-1");
            CipherUtil38.listOfString_1[n2] = CipherUtil38.calcString_1093(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1334(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil38.calcString_1094(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1525(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1329(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_2[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 38;
            case 1 -> 52;
            case 2 -> 44;
            case 3 -> 6;
            case 4 -> 15;
            case 5 -> 42;
            case 6 -> 18;
            case 7 -> 57;
            case 8 -> 1;
            case 9 -> 7;
            case 10 -> 10;
            case 11 -> 19;
            case 12 -> 2;
            case 13 -> 24;
            case 14 -> 39;
            case 15 -> 48;
            case 16 -> 61;
            case 17 -> 60;
            case 18 -> 34;
            case 19 -> 54;
            case 20 -> 5;
            case 21 -> 8;
            case 22 -> 55;
            case 23 -> 47;
            case 24 -> 21;
            case 25 -> 22;
            case 26 -> 43;
            case 27 -> 45;
            case 28 -> 3;
            case 29 -> 63;
            case 30 -> 35;
            case 31 -> 51;
            case 32 -> 46;
            case 33 -> 37;
            case 34 -> 40;
            case 35 -> 32;
            case 36 -> 29;
            case 37 -> 25;
            case 38 -> 28;
            case 39 -> 30;
            case 40 -> 41;
            case 41 -> 16;
            case 42 -> 58;
            case 43 -> 17;
            case 44 -> 56;
            case 45 -> 12;
            case 46 -> 53;
            case 47 -> 4;
            case 48 -> 0;
            case 49 -> 11;
            case 50 -> 59;
            case 51 -> 50;
            case 52 -> 23;
            case 53 -> 13;
            case 54 -> 33;
            case 55 -> 14;
            case 56 -> 27;
            case 57 -> 20;
            case 58 -> 26;
            case 59 -> 49;
            case 60 -> 62;
            case 61 -> 9;
            case 62 -> 31;
            default -> 36;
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
        CipherUtil38.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1064() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u00123e<J2\u000e)g`P&\u001e*,qT.\u0018/v<Q*\r-,\u055b";
        objectArray[1] = "I.<\u0019(YU4>E2ME7uT6EC2/\u00193AV0u\u01d1";
        objectArray[2] = "~`vhG\u0014bzt4]\u0000ry?%Y\bt|eh\\\fa~?\u016e";
        objectArray[3] = Boolean.TYPE;
        CipherUtil38.listOfString_2[3] = "java/lang/Boolean";
        objectArray[4] = "e\u000eE\u000eYGe\u000eRRUH\u007fERLU]x4\u0000\u0015\u0005";
        objectArray[5] = Character.TYPE;
        CipherUtil38.listOfString_2[5] = "java/lang/Character";
        objectArray[6] = "\u001d\u0015$2pp\u0001\u000f&njd\u0011\fm\u007fnl\u0017\t72cu\u001bI0yvq\u001b\t$2Aj\u001e\b1Ogq\u0006\u000e-{";
        objectArray[7] = "?7\u0004&5;?7\u0013z94%|\u0013d9!\"\rC8a";
        objectArray[8] = "Q+<#v\fZ$-l\u000b\u0014I#$%";
        objectArray[9] = Void.TYPE;
        CipherUtil38.listOfString_2[9] = "java/lang/Void";
        objectArray[10] = "e1EsMxe1R/Aw\u007fzR1Abx\u000b\u0002l\u0010";
        objectArray[11] = "d:[<[\u0010o5Js7\u0013a7H<\u001b";
        objectArray[12] = "%V\u0016\u0014\u0013\u001d8CN6R\u0010 E";
        objectArray[13] = "PN(B.NLT*\u001e4Z\\Wa\u000f0RZR;B=KV\u0012\b\u00003Y^P<";
        objectArray[14] = "-\u0014\u0005eeh1\u000e\u00079\u007f|!\rL(xo'H\u0017?~q1H!${r03\u0016\"{n";
        objectArray[15] = "]\u0002U\u0016A2A\u0018WJ[&Q\u001b\u001c[\\5W^A]G3[\u001eU\u0016`\"F\u0004[VT";
        objectArray[16] = "\u00171\r:]\u0014\u001c>\u001cu<\u001a\u00175\u0018/";
        objectArray[17] = "i\u000f/\r\"Wu\u0015-Q8Ce\u0016f@<Kc\u0013<\r9Ov\u0011f\u053b";
        objectArray[18] = Double.TYPE;
        CipherUtil38.listOfString_2[18] = "java/lang/Double";
        objectArray[19] = Integer.TYPE;
        CipherUtil38.listOfString_2[19] = "java/lang/Integer";
        objectArray[20] = "d}JN*\u0010xgH\u00120\u0004hd\u0003\u00034\fnaYN1\b{c\u0003\u045e";
        objectArray[21] = "H\u007fl\"\u00045Ten~\u001e!Df%o\u001a)Bc\u007f\"\u001f-Wa%\u029b";
        objectArray[22] = "yfyX2Ve|{\u0004(Bu\u007f0\u0015,JszjX)Nfx0\u013f";
        objectArray[23] = "Ek";
        objectArray[24] = "\u000eT";
        objectArray[25] = Float.TYPE;
        CipherUtil38.listOfString_2[25] = "java/lang/Float";
        objectArray[26] = "`z!Y*>|`#\u00050*lch\u00144\"jf2Y1&\u007fdh\u03a9";
        objectArray[27] = "\t\u0018k^6r\u0015\u0002i\u0002,f\u0005\u0001\"\u0013(n\u0003\u0004x^%w\u000fD~\u0015*c\u0003\u0018\"\u00176f\u0016\u0002e\u0013jN!\u0018m\u0000,n\u0005";
        objectArray[28] = "A^\u000bN J]D\t\u0012:^MGB\u0003>VKB\u0018N;R^@B\u03c9";
        objectArray[29] = "9\u0019\"'9a%\u0003 {#u5\u0000kj$f3E0}\"x%E\u0011`&q$";
        objectArray[30] = "?T\u000f|8s#N\r \"g3MF1%t5\b\u0001<>c\"@\t1/u~o+>#e;G\n>/";
        objectArray[31] = "mWy\u007f\u0004\u0017qM{#\u001e\u0003aN02\u0019\u0010g\u000br>\u0011\u0005kKy\u007f:\reB{#";
        objectArray[32] = "M\b_e'*Q\u0012]9=>A\u0011\u0016(96G\u0014Le\u040a";
        objectArray[33] = "O\f@QwOS\u0016B\rm[C\u0015\t\u001ciSE\u0010SQdJIPU\u001ak^E\f\t-`TD\u001bU<jTT\u001b_\u000b";
        objectArray[34] = "\u0010R\u001cMm\u001a\u0012\r\u0018H\u0002\nAO-\\f\u0018A3CIeU@X\u0018^8Z,";
        objectArray[35] = "Y(W\u001c@\f[wS\u0019/\u001c\b5r\u0000R\u001ee%E\bR\u0010Tr]\n\u0011s";
        objectArray[36] = "k$a]\u0012.1e3Xi\u0155Rfo]U+k\"b@\u000fH";
        objectArray[37] = "\u001a\u001evSOXO\u0019`\u000b)^\u001a^\u007f\\bA\u0017C~1\u0017\u001dK\u00159N\u0016H\u0018\u001e\u0004\u0001UACHoZB\u001cL$";
        objectArray[38] = " \u0001\rYYi1\u0007\u0001\u0012bK\f |\u0001\u000f`xW\u0004\u0010\tl3";
        objectArray[39] = "Z\u0003/MA\u0017X\u0019\"\u0010q\u0017L&,\r\u001c\fZ\nK\u0018\u0012\nG\u001b(\f\u0016LLf \u0010\r\u0006J\u00054\u0014K\r7\\)\u0010M\u0015\u000e\u0018$\r\u0017v";
        objectArray[40] = "cLF@Q90\u0019\u001c0\u03b5\u0004c\u0012\u0019\u000e\u001aea\b\u0014S";
        objectArray[41] = "\u0006\"LF\u0018!Uw\u00166\u014d\u001c\u0005f\u0018Q\u0013'\u0019(\u0014\t";
        objectArray[42] = "\u0007n5ea$T;o\u0015\u0285\u0019Z)i%vr\u0001>4*";
        objectArray[43] = "OuX\u001f-F@iXYO\u0001BtR\"qE\u0013?\t]p\u0010@44\u001c0\u000fDiQZ NT\u000e";
        objectArray[44] = "4fw\u0004\u0002\u0002g3-t\u00b3?46!M\u001e\u0001+21L";
        objectArray[45] = "9'RGw8jr\b7\u017e\u0005/mVE3;2-\u0010";
        objectArray[46] = "6S;@9G'U7\u000b\u0002v\u0013f\n0\u0002^:OsBzO<C8";
        objectArray[47] = "\u0018\u0018<^8a\u001aG8[W\u007f_07^7wm\u001d7A(sHyiD4\"G@-I)x$";
        objectArray[48] = "\u000f`d4n\u0006_nsn_\u019cf>olc\u001b_zbq9xX{|`8\u001d\u001ek=p_";
        objectArray[49] = "Lmt?$U\u0016,&:_R\u000eU\u007f\"2I\u0018y\u00187<O\u0005h{#8\t\u000e\u0015s?#C\bvg;eHu/z?cPLkw\"93";
        objectArray[50] = "R_q\u0003\u0013zN\u0011}[c;QFr\t\u0019AZB|\u000b\n~YBg\u0000c*_\\n\u0019\u0000>[\u001aed\b\"@Pc\u0007\u001c&\u0006[\u001eZ\u001c0SG{\u001c\fqC ";
        objectArray[51] = "\u001be6PFL\u0006%p\"\u0003\u001f\u0006xdXy\u0014\u0002vfKF\u0017\u0002mm\"\u0012\u0011\u001cdtA\u0006\u0015Zo\tI\u001a\u000e\u0010ij]\u001eH\u001b\u00147]\b\u001d\u0007qqMI\r`";
        objectArray[52] = "JCkl\u001e\u0003L\u0000ge.Y\u001a\u0001lmBkNA17.\u0002LE=7Q\u0003\u0019\u00166\n\u0010C\u0006\u0012koVSG\u0002\f";
        objectArray[53] = "v<cBH~\"`8D:,(kaDm{v99(\u0007|.`5\u0017\u0001?\"i";
        objectArray[54] = "\u0007T\u0002m\u0003tT\u0001X\u001d\u011eI\bQFd\n7\u0000RSf";
        objectArray[55] = "tVr\n\u001f[h\u0018~Ro\u01df\u001a\u0013\u007f\u000eS\u0003#Wr\u0013\t";
        objectArray[56] = "Xm2\f/A\bc%V\u001e\u03e4139T\"\\\bw4Ix?";
        objectArray[57] = "\u007f\n\u007f\f:1>\u000fyS@s)\u000ba]\u0007c@U~S|ny\u0011sN&\r\u007f\n\u007f\f:1>\u000fyS@";
        objectArray[58] = ";#P:V/`4\r5:\u001eD\u0015Kmz\u001fA_[wV9hn\foTz\u000b3JfG':dRd\u0004Dg\"[wYu0:Y4:$52Eu\u0000;;0E\nZzf-H0Etd-7";
        objectArray[59] = "H\u0005k+y>\u001bP1[\u02b8\u0003HU=be=WQ-c";
        objectArray[60] = "i!G{Q)uoK#!w`#Sq{\u007fc3AgL~\u00075K`Qod!O&Z\u0012l=Tl\\qx9\u0012g!~z2U\u007f\u0010)b0\u0016\u001c\u001fmv1OyY}7!(";
        objectArray[61] = "\u0001hFMBq\u001d&J\u00152\u016eowFHJ-\u000fpNX\n";
        objectArray[62] = "BW<\rDt\u0018\u0016n\b?\u012b{D3\u0012Oo\u0018P7TD\u0012";
        objectArray[63] = "?\u0005\u0004\u0000g-lP^pu\u0010i\u0002R\u0011&m=\u000fZO\u001c+nS^Ja\u007fc[\u0000p";
        objectArray[64] = "m:\"\u0016 \u0001oe&\u0013O\u0011<'\r\u0013\"~14/\u0016(\u001e6<?VO";
        objectArray[65] = "7\u001eb\u0011!0`V/\u0012\u0011.1B3BkT:F=@xk9F&K\u0011??X/Rr+;\u001e$/z7 T\"Ln3f__\u0011n%3C:W~d#$";
        objectArray[66] = "{x|n>'(-&\u001e\u0276\u001a{&# u{y<.}";
        objectArray[67] = "vuP`\u0004K,4\u0002e\u007f\u01b1Of_\u007f\u000fP,r[9\u0004";
        objectArray[68] = "9 Pcge8u\u0003hZ{|Q\f;<y\u0007!\n1fy>e\u0007,<\u001a";
        objectArray[69] = "\u0000\u0011z\u00005GSD p\u03f2z\u0016[~\u0002qD\u000b\u001b8";
        objectArray[70] = "\u000e\u001eXzdmS\u0018Y%\u00060mA\u001b'7!\u0012@Nt<\u001cSD\u0018.;cR\u0011K%\u0006";
        objectArray[71] = "\\F;R\u0015.A\u0006} \u015a\u0010\u0019\f<\u0011\u0017o\u0018Yo\u001a*";
        objectArray[72] = "\u0017\u0010@;\u0017\b\nP\u0006IMQ\u0011\u001a\u0012\u0002LW\u0007\u0002\u0012%(]\u000f\u001d\u000f4KI\u000b[\u0004ICU\u0010\u0011\u0002*WQV\u001a\u007f%UZ\u0011\u0002NrMXRaE+K\n\u000fX\u0001&VPl";
        objectArray[73] = "}O!;Sy.\u001a{K\u0559Dk\u0005%9\u0017zvEc";
        objectArray[74] = "SC\u001fP$pQY\u0012\r\u0014tY[\u0000\u0003_u_M\u0018\u0003x\u0011UE\u0007\u001eirAAA\u0015\u0014z]Z\u000b\u0013wnY\u001c\u0000nxlR[\u0018_/tP\u0018{Tvr\u0002EB\u0010{oX&";
        objectArray[75] = "wkJ\u0012o8 #\u0007\u0011_\u02c7\u001ck\u0015Oc?%/\u0018R9";
        objectArray[76] = "~L\u0000\u001c~S-\u0019Zl\u0387n-\bJ\u0003b\u000bk\u0018\u000b\u0013\u0005";
        objectArray[77] = "[2\u0005v\u0003qG|\t.s/R0\u0011|8.T&\t|\u001fJ^.\u0016a\u000e)J*Pjs!V1\u001al\u00105Rw\u0011\u0011\u001f7Y0\t H/[sj+\u0011)\t.So\u001c4SM";
        objectArray[78] = "T*p\u0010\u0014\u0015\u000ek\"\u0015o\u046cmh~\u0010S\u0010T,s\r\ts";
        objectArray[79] = "\u0004\u0016\tLBq\u0006I\rI-aU\u000b)N@c^w\nIAs[F]QC08";
        objectArray[80] = "I\"u~i'H7;\"Q\u0566,<0,l(\u00143,,*";
        objectArray[81] = "\f\u0003d2d_\u000e\\`7\u000bO]\u001eQ'bDn\u000bo7f \u0000\u001elzgK[\t1u\u000b";
        objectArray[82] = "\u0000RGTel\u001d\u0012\u0001&12\u0012Y$W\"?\u0017#CGd/\u001e\u001e\u0003K&0{\u0019\u001aEf1B]\u0017X<R";
        objectArray[83] = "lq)m;\u001e?$s\u001d\u02ed#16u-,Hj!(\"";
        objectArray[84] = "`HgoA*f\u000bkfqp0\n`n\u001dBdJ>1q+fN14\u000e*3\u001d:\t";
        objectArray[85] = "^v\t/`M\r#S_\u0271pXw\u000fa+\u0014\u000f?Bb";
        objectArray[86] = "\n\u0017hQgSQ\u00005^\u000bUC\u0016f\u0005p8PTs\u0000iY\u0000Z}[\u000b\u0002X\b3\u00022FU\u0015ia";
        objectArray[87] = "\">\u007f\u0016.\u000euv2\u0015\u001e\u000f.y9EU\u000e(o!Erj\"g>Xc\t6cxS\u001e\u0001*x2U}\u0015.>9(r\u0017%y!\u0019%\u000f':B\u0012|\tug{Vq\u0014/\u0004";
        objectArray[88] = "-dy\u0013\u0000p~1#c\u027dM|>-\u001b\u00142~a)\u001e";
        objectArray[89] = "JW\u0012xG)US\u0002y v\\|\u0018?MmJP\u007f*CkWA\u001c>G-\\<\u0014\"\\gZ_\u0000&\u001al'\u0006\u001d\"\u001ct\u001eB\u0010?F\u0017";
        objectArray[90] = "R \u0004Z\u0011\nO`B(MYX\rJPCX)=FDSW\u0018j^F\u00104E,WUM\u0005\u00124U\u0016.XT=FK\u001f\u000fL?\u0005(\u0014VJmX\u0011P[W7;";
        objectArray[91] = "\\\r2\u0012\u0016F\f\u0003%H'CX\u0015\u0005@CEXi1\u0016[YW\ba\u0018U\u00025W$XH_P\u00114\u0019X8";
        objectArray[92] = "C\u000eK\u0015S+\\\u000b\u0018\u0007)\u0010 \t\u0019B\u0018p_\bL\u0011\u0013M\u001e\f\u001aK\u00142\u001fYI@)";
        objectArray[93] = "\u00009 R/B\u001f=0SH\u0019\n/6\u0006\u0003\u0018\f9.\u0006$|\u000611\u001b5\u001f\u00125w\u0010H\u0017\u000e.=\u0016+\u0003\nh6k$\u0001\u0001/.Zs\u0019\u0003lMQ*\u001fQ1t\u0015'\u0002\u000bR";
        objectArray[94] = "\u0006\u00107`h\u001eQXzcX\u04b0mJe< \u001d\rMm,`";
        objectArray[95] = "Sd\bc;5Bb\u0004(\u0000\u0007vT4Za C0B\"p&O{";
        objectArray[96] = "W\u0016\u0000\u0005:.\u0000^M\u0006\n\u0275<G^Gz7_SZ\u0001q";
        objectArray[97] = "\u0017v5c$1D#o\u0013\u00a3\f\u0017(j-om\u00152gp";
        objectArray[98] = "8\u0018\t\u001a\u0016~'\u001c\u0019\u001bq:8\u0015\bN\u000b@3\u0011\u0006L\u0018\u007f0\u0011\u001dGq+6\u000f\u0014^\u0012?2I\u001f#\u001a#)\u0003\u0019@\u000e'o\bd\u001d\u000e1:\u0014\u0001[\u001ep*s";
        objectArray[99] = "\u000e&\bXz\u0005]sR(\u02238\u000exW\u00161Y\fbZK";
        objectArray[100] = "i!y:nY3`+?\u0015\u04dfP2v%eB3&rcn?";
        objectArray[101] = "R\bn\u0012g>Z\u000es\u0002\f$Q\u001am\u000eV,R\n\u007f\u0018a-6\fu\u001f|<U\u0018qYwA]\u0004j\u0013q\"I\u0000,\u0018\f-K\u000bk\u0000=zS\t(c2>G\bq\u0006t.\u0006\u0018\u0016";
        objectArray[102] = "v\u0012{\t\u001e\u007ft\bvT.{|\ndZts\u007f\u001avLCr\u001b\u001c|K^cx\bx\rU\u001ep\u0014cGS}d\u0010%L.rf\u001bbT\u001f%~\u0019!7\u0010aj\u0018xRVq+\b\u001f";
        objectArray[103] = " \u000e\u0016``rs[L\u0010\u0459O/\u000bRii1'\bGk";
        objectArray[104] = ";~\u001aP\u0010ch+@ \u0560^-4\u001eRT`0tX";
        objectArray[105] = "{3%p`+,{hsP\u0389\u0010b{2 2sv\u007ft+";
        objectArray[106] = ".\\[[)I&I\u000bY\u0012^t9^\u001etQm\u0005\nB/W";
        objectArray[107] = "\u000eww\"\u0016\u007f\f(s'yo_jB7\u0015\u0000^kt'\u001a1\tsvdy";
        objectArray[108] = "\u0005C\u0005\u0001<^\u0014E\tJ\u0007i>c9~\u0007G\t_M\u0003\u007fV\u000fS\u0006";
        objectArray[109] = "9A+pG_n\tfsw^5\u0006m#-V6\u0016\u007f5\u001aWR\u0010u2\u0007F1\u0004qt\f;9\u0018j>\nX-\u001c,5wW/\u0017k-F\u00007\u0015(NID#\u0014q+\u000fTb\u0004\u0016";
        Object[] objectArray2 = objectArray;
        objectArray[110] = "\u0000k\u000f$\u000b\u001a\u0002q\u0002y;\u0001\u0000h\u0007wA{\u000bl\tuRD\bl\u0012~;\u0010\u000er\u001bgX\u0004\n4\u0010\u001aP\u0018\u0011~\u0016yD\u001cWuk$D\n\u0002i\u000ebTK\u0012\u000e";
    }

    private static Class calcClass_951(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil38.calcInt_1329(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil38.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2853(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2854(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2855(long l, long l2) {
        int n = CipherUtil38.calcInt_1329(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil38.calcClass_951(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil38.calcClass_951(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil38.calcField_2853(clazz3, string2, clazz2)) != null) {
                    CipherUtil38.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil38.calcField_2854(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil38.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil38.calcClass_951(1139220214742270L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2853(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2854(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2855(long l, long l2) {
        int n = CipherUtil38.calcInt_1329(l, l2);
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
                String string2 = listOfString_2[n];
                int n3 = string2.indexOf(8);
                clazz3 = CipherUtil38.calcClass_951(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil38.calcClass_951(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil38.calcMethod_2853(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil38.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil38.calcClass_951(1139220214742270L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil38.calcMethod_2854(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil38.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil38.calcClass_951(1139220214742270L, 0L);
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

    private static MethodHandle calcMethodHandle_951(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'k' || c == '\u00d6' || c == '\u00ee' || c == 'v') {
                field = CipherUtil38.calcField_2855(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'k' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ee' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil38.calcMethod_2855(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1335(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil38.calcMethodHandle_951(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1526(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil38.class, "calcObject_1334", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil38.class, "calcObject_1335", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

