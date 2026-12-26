/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.resources.Identifier;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.BufferUtils;
import org.rusherhack.client.impl.ExtraTooltips;
import org.rusherhack.client.impl.FULLMode;
import org.rusherhack.client.impl.PlayerviewHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ShulkerBoxBlockUtil
extends ResizeableHudElement {
    private final ColorSetting colorSetting;
    private final EnumSetting<FULLMode> enumSetting;
    public static Identifier Identifier;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void renderContent(RenderContext var1_2, double var2_5, double var4_7) {
        block14: {
            block17: {
                block13: {
                    var6_9 = ShulkerBoxBlockUtil.longValue ^ 61960800722611L;
                    var9_10 = this;
                    v0 = var1_2;
                    var2_6 = v0.pose();
                    var3_11 = v0.graphics();
                    var4_8 = var9_10.getFontRenderer();
                    v1 = PlayerviewHudElement.getSettingArray_25();
                    var5_12 = 5 >> 3;
                    var2_6.pushMatrix();
                    var2_6.translate(0.0f, 0.0f);
                    var9_10.doRenderContext_2(var1_2, 0.0f, 0.0f, var9_10.colorSetting.getValue().getRGB());
                    var1_3 = 3 >> 2;
                    var8_13 = v1;
                    v2 = var1_3;
                    while (true) {
                        block16: {
                            block15: {
                                566538056011736075L ^ var6_9;
                                if (v2 >= 27) break;
                                var12_17 = Globals.Minecraft;
                                var15_18 = var12_17.player;
                                2932158852729271008L ^ var6_9;
                                var19_20 = var1_3 + 9;
                                var18_19 = ((Player)var15_18).method_31548();
                                this = var18_19.method_5438(var19_20);
                                var22_21 = this;
                                v3 = (int)var22_21.method_7960();
                                if (var8_13 != null) break block13;
                                if (var8_13 != null) break block15;
                                if (v3 != 0) break block16;
                                v3 = (int)((FULLMode)var9_10.enumSetting.getValue()).equals((Object)FULLMode.FULL);
                            }
                            if (var8_13 != null) ** GOTO lbl58
                            if (v3 != 0) {
                                6455847343614343375L ^ var6_9;
                                v3 = 8;
                                v4 = var1_3;
                            } else {
                                v3 = 1;
lbl58:
                                // 2 sources

                                v4 = var1_3;
                            }
                            6151047987307433529L ^ var6_9;
                            4815964823922203789L ^ var6_9;
                            var10_14 = v3 + v4 % 9 * 18;
                            v5 = ((FULLMode)var9_10.enumSetting.getValue()).equals((Object)FULLMode.FULL);
                            if (var8_13 != null) ** GOTO lbl84
                            if (v5 != 0) {
                                2082209732611480516L ^ var6_9;
                                v5 = 7;
                                v6 = var1_3;
                            } else {
                                v5 = 2;
lbl84:
                                // 2 sources

                                v6 = var1_3;
                            }
                            6151047987307433529L ^ var6_9;
                            5597260526400683372L ^ var6_9;
                            var11_16 = v5 + v6 / 9 * 18;
                            v2 = var5_12;
                            var28_25 = var11_16;
                            var27_24 = var10_14;
                            var26_23 = this;
                            var25_22 = var3_11;
                            var25_22.method_51427((ItemStack)var26_23, var27_24, var28_25);
                            if (var8_13 == null) {
                                if (v2 == 0) {
                                    var35_30 = var11_16;
                                    var34_29 = var10_14;
                                    var33_28 = this;
                                    var32_27 = Globals.Minecraft.font;
                                    var31_26 = var3_11;
                                    var31_26.method_51431(var32_27, (ItemStack)var33_28, var34_29, var35_30);
                                }
                                var38_31 = this;
                                var41_32 = ((ItemStack)var38_31).method_7909();
                                v2 = Block.method_9503((Item)var41_32) instanceof ShulkerBoxBlock;
                            }
                            if (var8_13 != null) continue;
                            if (v2 != 0) {
                                var59_37 = var11_16;
                                var58_36 = var10_14;
                                var57_35 = var3_11;
                                var56_34 = this;
                                var55_33 = ExtraTooltips.extraTooltips;
                                var55_33.doclass_1799((ItemStack)var56_34, var57_35, var58_36, var59_37);
                            }
                        }
                        v2 = ++var1_3;
                    }
                    v3 = var5_12;
                }
                if (v3 == 0) break block17;
                var1_4 = var9_10.getRenderer();
                var1_4.begin(var3_11, var4_8);
                var2_6.translate(0.0f, 0.0f);
                var0_1 = 3 ^ 3;
                v7 = var0_1;
                while (true) {
                    block19: {
                        block18: {
                            3410990998179633627L ^ var6_9;
                            if (v7 >= 27) break;
                            if (var8_13 != null) break block14;
                            var44_38 = Globals.Minecraft;
                            var47_39 = var44_38.player;
                            6151047987307433529L ^ var6_9;
                            var51_41 = var0_1 + 9;
                            var50_40 = ((Player)var47_39).method_31548();
                            var54_42 = var10_15 = var50_40.method_5438(var51_41);
                            v8 = var54_42.method_7960();
                            if (var8_13 != null) break block18;
                            if (v8 != 0) break block19;
                            v8 = ((FULLMode)var9_10.enumSetting.getValue()).equals((Object)FULLMode.FULL);
                        }
                        if (var8_13 != null) ** GOTO lbl171
                        if (v8 != 0) {
                            2411915428167028807L ^ var6_9;
                            v8 = 8;
                            v9 = var0_1;
                        } else {
                            v8 = 1;
lbl171:
                            // 2 sources

                            v9 = var0_1;
                        }
                        6151047987307433529L ^ var6_9;
                        5597260526400683372L ^ var6_9;
                        var11_16 = v8 + v9 % 9 * 18;
                        v10 = ((FULLMode)var9_10.enumSetting.getValue()).equals((Object)FULLMode.FULL);
                        if (var8_13 != null) ** GOTO lbl197
                        if (v10 != 0) {
                            2082209732611480516L ^ var6_9;
                            v10 = 7;
                            v11 = var0_1;
                        } else {
                            v10 = 2;
lbl197:
                            // 2 sources

                            v11 = var0_1;
                        }
                        6151047987307433529L ^ var6_9;
                        5597260526400683372L ^ var6_9;
                        v10 + v11 / 9 * 18;
                    }
                    v7 = ++var0_1;
                }
                var1_4.end();
            }
            var2_6.popMatrix();
        }
    }

    private void doRenderContext_2(RenderContext object, float f, float f2, int n) {
        long l = longValue ^ 0x3254208B5B6DL;
        ShulkerBoxBlockUtil shulkerBoxBlockUtil = object2;
        Object object2 = object;
        object = shulkerBoxBlockUtil;
        if (Identifier == null) {
            return;
        }
        object2 = ((RenderContext)object2).graphics();
        switch (((FULLMode)((Object)((ShulkerBoxBlockUtil)object).enumSetting.getValue())).ordinal()) {
            case 1: {
                long cfr_ignored_0 = 0x4A030F4EC5F3589CL ^ l;
                long cfr_ignored_1 = 0x5042C69AE5661BF0L ^ l;
                long cfr_ignored_2 = 0x50847E2108EC47D9L ^ l;
                object2.method_25293(RenderPipelines.GUI_TEXTURED, Identifier, (int)f, (int)f2, 176.0f, 66.0f, 3 ^ 3, 2 & 5, 176, 66, 176, 66, n);
                return;
            }
            case 2: {
                long cfr_ignored_3 = 0x70B394C2F861526FL ^ l;
                long cfr_ignored_4 = 0x7DBE4AD7FCBD896L ^ l;
                long cfr_ignored_5 = 0x64E9D13F4C38639DL ^ l;
                long cfr_ignored_6 = 0x16771F1C18C5CD43L ^ l;
                long cfr_ignored_7 = 0x50847E2108EC47D9L ^ l;
                object2.method_25293(RenderPipelines.GUI_TEXTURED, Identifier, (int)f, (int)f2, 162.0f, 55.0f, 7, 5, 162, 55, 176, 66, n);
            }
        }
    }

    public ShulkerBoxBlockUtil() {
        long l = longValue ^ 0x41AB6173836EL;
        long cfr_ignored_0 = 0x43F34F8FF8B3DFB3L ^ l;
        super("Inventory");
        ShulkerBoxBlockUtil shulkerBoxBlockUtil = this;
        long cfr_ignored_1 = 0x5DEE8BB0A95456D4L ^ l;
        this.enumSetting = new EnumSetting<FULLMode>("Texture", FULLMode.OFF);
        ShulkerBoxBlockUtil shulkerBoxBlockUtil2 = this;
        long cfr_ignored_2 = 0x31184FC7F50501FL ^ l;
        shulkerBoxBlockUtil.colorSetting = new ColorSetting("Color", Color.WHITE).setVisibility(() -> {
            long l = longValue ^ 0x3A84BA98EDC0L;
            Setting[] settingArray = PlayerviewHudElement.getSettingArray_25();
            boolean bl = ((FULLMode)((Object)((Object)this.enumSetting.getValue()))).equals((Object)FULLMode.OFF);
            if (settingArray == null) {
                if (!bl) {
                    return (4 ^ 5) != 0;
                }
                bl = false;
            }
            return bl;
        });
        ShulkerBoxBlockUtil shulkerBoxBlockUtil3 = this;
        long cfr_ignored_3 = 0x22BDBC6CEFBF80B9L ^ l;
        shulkerBoxBlockUtil3.setDescription("Shows all items in the player's inventory");
        Setting[] settingArray = new Setting[2];
        settingArray[3 ^ 3] = this.enumSetting;
        settingArray[2 ^ 3] = this.colorSetting;
        shulkerBoxBlockUtil3.registerSettings(settingArray);
    }

    @Override
    public double getHeight() {
        long l = longValue ^ 0x566ABF843876L;
        if (((FULLMode)((Object)this.enumSetting.getValue())).equals((Object)FULLMode.FULL)) {
            return 76.0;
        }
        return 54.0;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block28: {
            block27: {
                block26: {
                    block25: {
                        block24: {
                            block23: {
                                ShulkerBoxBlockUtil.longValue = VectorUtil.calcUtil3_2(4867385585591052882L, -2954219996042045767L, MethodHandles.lookup().lookupClass()).calcLong_10(80741351623379L);
                                var20 = ShulkerBoxBlockUtil.longValue ^ 32825303575004L;
                                ShulkerBoxBlockUtil.listOfObject = new Object[98];
                                ShulkerBoxBlockUtil.listOfString_2 = new String[98];
                                ShulkerBoxBlockUtil.doVoid_670();
                                ShulkerBoxBlockUtil.map = new HashMap<K, V>(13);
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
                                var15_5 = "\u00e6\u00c9O\u007f]\u00d8?B\u0086\u00da\u00d2\u00b5\u00a1J\u00cd\u0007\r\u001c\u00c0\u00bf\b\u009f\u00d8\u00f9\u008d@\u00c51\u00eb3c\u00f7\u0015\u00ca+\u00c0\u00ff4\u00f2f3\u00ef\u008e\u00fbpa\u00b6\u000e\\\u0001\u00cf.\u00da\u00e2\u008e\u0086RM\u0014n\u009e\u00e0\u00b4\u00a3\u00fd\u00c5\u001e\u00af}GS\"P\u00ed\u0081\u009ceFchr8\u00e9\u0081I\u0011\u00e0\u00c5\u0093\u00bf\u0004\u00a3S\u0012\t\u0003,\u0016\u00d1\u00bf\u0086f{%{w\u00c2R\u00fd\u00b7\u000bL\u0088u=)\u0082\u00b9)i\u00faz\u00b5\u00f4B\u00e0\u0004\u0097'\u00e9\u00a9\u001d\u00aa\nL\u00d0\u0019P\u0081\u0018\u0003\u00b5E\u00ec\u0093\u00d6\u00c18\u0093\r\u00f3\u00ed\\8\u00ea\u00ae\u0090\u00b2\u00b1\u00fc\u001f\u00dfM\u00c3\u00d2%kB\u00eb<Jd\u0092\u00bf\u009f\u008cv\u00d0\"9h\n\u00bb\t\u0017\u0005\u00c1\u00f0\u00b0\u00aafn\u0014X\u00168\u00e4dt\u00be\u00d0!3\u00b9\u00e9\u00f4\u00f9\u0017h\u00c0\u0010T\u00b8+\"U2(T#F \u00c1q[\u008e\u00918\u00e8\u00cc\u000f\u0011\u008d\u00aeH/\u00c4\u00baw\u0013\u0000F\u00cb;\u00e8\u00d9G\u009d\u00e2h\u0095q\u00ae\u00ec-\u0013\u00e1\u00a5J\u00e6N\u00eaz\u00ab\u00d6\u00ea\u00f5GG \u0017;!P6\u00ef%\u00b4C\u00e1\u00bc2\u0080\"\u0018\u00de\u00e9\u00df6\u00c8Z\u00e4\u00a5\u009eZE\u00b7\u00af\u00ce\u00dc\u00b1)g>!=\u00b7\u00f5\u00c7";
                                var17_6 = "\u00e6\u00c9O\u007f]\u00d8?B\u0086\u00da\u00d2\u00b5\u00a1J\u00cd\u0007\r\u001c\u00c0\u00bf\b\u009f\u00d8\u00f9\u008d@\u00c51\u00eb3c\u00f7\u0015\u00ca+\u00c0\u00ff4\u00f2f3\u00ef\u008e\u00fbpa\u00b6\u000e\\\u0001\u00cf.\u00da\u00e2\u008e\u0086RM\u0014n\u009e\u00e0\u00b4\u00a3\u00fd\u00c5\u001e\u00af}GS\"P\u00ed\u0081\u009ceFchr8\u00e9\u0081I\u0011\u00e0\u00c5\u0093\u00bf\u0004\u00a3S\u0012\t\u0003,\u0016\u00d1\u00bf\u0086f{%{w\u00c2R\u00fd\u00b7\u000bL\u0088u=)\u0082\u00b9)i\u00faz\u00b5\u00f4B\u00e0\u0004\u0097'\u00e9\u00a9\u001d\u00aa\nL\u00d0\u0019P\u0081\u0018\u0003\u00b5E\u00ec\u0093\u00d6\u00c18\u0093\r\u00f3\u00ed\\8\u00ea\u00ae\u0090\u00b2\u00b1\u00fc\u001f\u00dfM\u00c3\u00d2%kB\u00eb<Jd\u0092\u00bf\u009f\u008cv\u00d0\"9h\n\u00bb\t\u0017\u0005\u00c1\u00f0\u00b0\u00aafn\u0014X\u00168\u00e4dt\u00be\u00d0!3\u00b9\u00e9\u00f4\u00f9\u0017h\u00c0\u0010T\u00b8+\"U2(T#F \u00c1q[\u008e\u00918\u00e8\u00cc\u000f\u0011\u008d\u00aeH/\u00c4\u00baw\u0013\u0000F\u00cb;\u00e8\u00d9G\u009d\u00e2h\u0095q\u00ae\u00ec-\u0013\u00e1\u00a5J\u00e6N\u00eaz\u00ab\u00d6\u00ea\u00f5GG \u0017;!P6\u00ef%\u00b4C\u00e1\u00bc2\u0080\"\u0018\u00de\u00e9\u00df6\u00c8Z\u00e4\u00a5\u009eZE\u00b7\u00af\u00ce\u00dc\u00b1)g>!=\u00b7\u00f5\u00c7".length();
                                var14_7 = 72;
                                var13_8 = -1;
lbl23:
                                // 2 sources

                                while (true) {
                                    v3 = ++var13_8;
                                    v4 = var15_5.substring(v3, v3 + var14_7);
                                    v5 = -1;
                                    break block23;
                                    break;
                                }
lbl28:
                                // 1 sources

                                while (true) {
                                    var18_3[var16_4++] = ShulkerBoxBlockUtil.calcString_598(var19_9).intern();
                                    if ((var13_8 += var14_7) < var17_6) {
                                        var14_7 = var15_5.charAt(var13_8);
                                        ** continue;
                                    }
                                    var15_5 = "\u001a\u00cef\u00c8\u00ba\u00e4\u0086\u00ff\u00d6,\u00c5\u00a6\u007f\u00ec\u00b7;\u0018\u00cel\u00ad\u00f1\u001b\u0018\u00f8Y\u00ae\u00ca\u00a7\u00bbg\u00a0(\u000f\u00a1x\u0003t\t\u00d9\u00cbi";
                                    var17_6 = "\u001a\u00cef\u00c8\u00ba\u00e4\u0086\u00ff\u00d6,\u00c5\u00a6\u007f\u00ec\u00b7;\u0018\u00cel\u00ad\u00f1\u001b\u0018\u00f8Y\u00ae\u00ca\u00a7\u00bbg\u00a0(\u000f\u00a1x\u0003t\t\u00d9\u00cbi".length();
                                    var14_7 = 16;
                                    var13_8 = -1;
lbl37:
                                    // 2 sources

                                    while (true) {
                                        v6 = ++var13_8;
                                        v4 = var15_5.substring(v6, v6 + var14_7);
                                        v5 = 0;
                                        break block23;
                                        break;
                                    }
                                    break;
                                }
lbl42:
                                // 1 sources

                                while (true) {
                                    var18_3[var16_4++] = ShulkerBoxBlockUtil.calcString_598(var19_9).intern();
                                    if ((var13_8 += var14_7) < var17_6) {
                                        var14_7 = var15_5.charAt(var13_8);
                                        ** continue;
                                    }
                                    break block24;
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
                        ShulkerBoxBlockUtil.listOfString = var18_3;
                        ShulkerBoxBlockUtil.listOfString_1 = new String[8];
                        ShulkerBoxBlockUtil.map_1 = new HashMap<K, V>(13);
                        var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                        v7 = SecretKeyFactory.getInstance("DES");
                        v8 = new byte[8];
                        v9 = v8;
                        v8[0] = (byte)(var20 >>> 56);
                        for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                            v9 = v9;
                            v9[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                        }
                        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                        var6_12 = new long[16];
                        var3_13 = 0;
                        var4_14 = "8\u009a\u008b{%\u00d3\u009c\u00dcZ\u00e9\\}\u00b9\u00c4\u0098\u00d9\u0001W\u0094M\u00be75=o\u00b1\u0003\u001f\u00e1E\u009c?\u00f5c\u00bf\r\u0018\u00b2\u00bfr\u0088\u00ba\u00cb\u00053\u00b4N\u00eb\u0011\u0016\u00ac\u009d\u0081\u00f0\u00f8\u00ac\u0097\u009b\u00d2\u0097l\u009cI\u00a35\u00e4\u0007\u00d3qA\u0083\u0085\u00be(Z\u0086(\u00d8\u0018\u0090\u00d3n\u009d.B\u00a6\u0011\u0081\u00f1\u0095\u001f@\u00b4\u009f\u0099\u00dd[\u00ffD\u00962yS\u009fC\u001b\rZ\u00f3\u008b\u009f\u0085";
                        var5_15 = "8\u009a\u008b{%\u00d3\u009c\u00dcZ\u00e9\\}\u00b9\u00c4\u0098\u00d9\u0001W\u0094M\u00be75=o\u00b1\u0003\u001f\u00e1E\u009c?\u00f5c\u00bf\r\u0018\u00b2\u00bfr\u0088\u00ba\u00cb\u00053\u00b4N\u00eb\u0011\u0016\u00ac\u009d\u0081\u00f0\u00f8\u00ac\u0097\u009b\u00d2\u0097l\u009cI\u00a35\u00e4\u0007\u00d3qA\u0083\u0085\u00be(Z\u0086(\u00d8\u0018\u0090\u00d3n\u009d.B\u00a6\u0011\u0081\u00f1\u0095\u001f@\u00b4\u009f\u0099\u00dd[\u00ffD\u00962yS\u009fC\u001b\rZ\u00f3\u008b\u009f\u0085".length();
                        var2_16 = 0;
                        while (true) {
                            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                            v10 = var6_12;
                            v11 = var3_13++;
                            v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                            v13 = -1;
                            break block25;
                            break;
                        }
lbl81:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var2_16 < var5_15) ** continue;
                            var4_14 = "8 \u00ddGIu\u00fd\u0018Ef\u00f0\u0096~\u00a9j\u00c9";
                            var5_15 = "8 \u00ddGIu\u00fd\u0018Ef\u00f0\u0096~\u00a9j\u00c9".length();
                            var2_16 = 0;
                            while (true) {
                                var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                                v10 = var6_12;
                                v11 = var3_13++;
                                v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                                v13 = 0;
                                break block25;
                                break;
                            }
                            break;
                        }
lbl94:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var2_16 < var5_15) ** continue;
                            break block26;
                            break;
                        }
                    }
                    var8_18 = v12;
                    var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
                    v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    switch (v13) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl107:
                        // 1 sources

                        ** continue;
                    }
                }
                ShulkerBoxBlockUtil.listOfLong = var6_12;
                ShulkerBoxBlockUtil.listOfInteger = new Integer[16];
                ShulkerBoxBlockUtil.Identifier = null;
                5719662720122341452L ^ var20;
                var22_20 = NativeImage.method_4324((ByteBuffer)BufferUtils.resourceToByteBuffer(ShulkerBoxBlockUtil.class.getClassLoader(), "rusherhack/graphics/misc/27container.png"));
                try {
                    var23_21 = new DynamicTexture((Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$static$0(), ()Ljava/lang/String;)(), var22_20);
                    8765877660142929307L ^ var20;
                    4265576239355259695L ^ var20;
                    ShulkerBoxBlockUtil.Identifier = net.minecraft.resources.Identifier.method_60655((String)"rusherhack", (String)"rusherhack_inventory_texture");
                    Globals.Minecraft.method_1531().method_4616(ShulkerBoxBlockUtil.Identifier, (AbstractTexture)var23_21);
                    if (var22_20 == null) break block27;
                }
                catch (Throwable var23_22) {
                    block29: {
                        if (var22_20 == null) break block29;
                        var22_20.close();
                        v15 = var23_22;
                        ** GOTO lbl139
                    }
                    try {
                        v15 = var23_22;
lbl139:
                        // 2 sources

                        throw v15;
                    }
                    catch (Exception v16) {
                        ShulkerBoxBlockUtil.Identifier = null;
                    }
                }
                var22_20.close();
                break block28;
            }
            ShulkerBoxBlockUtil.listOfString_2[1] = "java/lang/Integer";
            ShulkerBoxBlockUtil.listOfString_2[7] = "java/lang/Float";
            ShulkerBoxBlockUtil.listOfString_2[8] = "java/lang/Void";
            ShulkerBoxBlockUtil.listOfString_2[23] = "java/lang/Boolean";
        }
    }

    @Override
    public double getWidth() {
        long l = longValue ^ 0x4824C3D88D9CL;
        if (((FULLMode)((Object)this.enumSetting.getValue())).equals((Object)FULLMode.FULL)) {
            return 176.0;
        }
        return 162.0;
    }

    private static /* synthetic */ String lambda$static$0() {
        long l = longValue ^ 0x366C78A1065AL;
        long cfr_ignored_0 = 0x1190B83AD5BC31FDL ^ l;
        return "rusherhack_inventory_texture";
    }

    private static IdentifierException calcclass_151_308(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_598(byte[] byArray) {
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

    private static String calcString_599(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3F04;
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
            ShulkerBoxBlockUtil.listOfString_1[n2] = ShulkerBoxBlockUtil.calcString_598(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_800(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ShulkerBoxBlockUtil.calcString_599(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_900(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_799(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x12EE;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_1.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_1.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            ShulkerBoxBlockUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_800(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ShulkerBoxBlockUtil.calcInt_799(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_901(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_801(long l, long l2) {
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
            case 0 -> 28;
            case 1 -> 38;
            case 2 -> 3;
            case 3 -> 61;
            case 4 -> 13;
            case 5 -> 56;
            case 6 -> 47;
            case 7 -> 11;
            case 8 -> 8;
            case 9 -> 35;
            case 10 -> 6;
            case 11 -> 41;
            case 12 -> 36;
            case 13 -> 59;
            case 14 -> 14;
            case 15 -> 43;
            case 16 -> 1;
            case 17 -> 17;
            case 18 -> 21;
            case 19 -> 39;
            case 20 -> 57;
            case 21 -> 42;
            case 22 -> 22;
            case 23 -> 26;
            case 24 -> 40;
            case 25 -> 53;
            case 26 -> 54;
            case 27 -> 63;
            case 28 -> 52;
            case 29 -> 27;
            case 30 -> 20;
            case 31 -> 51;
            case 32 -> 9;
            case 33 -> 58;
            case 34 -> 37;
            case 35 -> 23;
            case 36 -> 5;
            case 37 -> 15;
            case 38 -> 30;
            case 39 -> 19;
            case 40 -> 2;
            case 41 -> 31;
            case 42 -> 7;
            case 43 -> 62;
            case 44 -> 33;
            case 45 -> 18;
            case 46 -> 55;
            case 47 -> 10;
            case 48 -> 34;
            case 49 -> 25;
            case 50 -> 0;
            case 51 -> 45;
            case 52 -> 49;
            case 53 -> 60;
            case 54 -> 50;
            case 55 -> 12;
            case 56 -> 32;
            case 57 -> 29;
            case 58 -> 24;
            case 59 -> 4;
            case 60 -> 46;
            case 61 -> 44;
            case 62 -> 16;
            default -> 48;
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
        ShulkerBoxBlockUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_670() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0007O\u0011Ie\u001b\u001bU\u0013\u0015\u007f\u000f\u000bVX\u0004{\u0007\rS\u0002I~\u0003\u0018QX\u04a3";
        objectArray[1] = Integer.TYPE;
        ShulkerBoxBlockUtil.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = "\u001f)TJi?\u00033V\u0016s+\u00130\u001d\u0007w#\u00155GJr'\u00007\u001d\u0207";
        objectArray[3] = "\u001c\u0010>>(l\u0000\n<b2x\u0010\tws5k\u0016L*u.m\u001a\f>>\u001fw\u0006\u000f\nu.m\u001a\f>";
        objectArray[4] = "b+cBe2b+t\u001ei=x`t\u0000i(\u007f\u0011$_:";
        objectArray[5] = ",vM3y|%xNz:q#xZx'waiImq\u007f&wE3Fv!}EoDz?|Ltzv";
        objectArray[6] = "\\)lIu\u0000\\){\u0015y\u000fFb{\u000by\u001aA\u0013*^.Y";
        objectArray[7] = Float.TYPE;
        ShulkerBoxBlockUtil.listOfString_2[7] = "java/lang/Float";
        objectArray[8] = Void.TYPE;
        ShulkerBoxBlockUtil.listOfString_2[8] = "java/lang/Void";
        objectArray[9] = "Ft+4~wZn)hdcJmbycpL(?\u007fxv@h+4_g]r%tk";
        objectArray[10] = "Y\\U66LRSDyWBYX@#";
        objectArray[11] = "CZ\u0011\u0006,n_@\u0013Z6zOCXK2rIF\u0002\u0006?kE\u0006\u0004M0\u007fIZXz;uHM\u0004k1uXM\u000e\\";
        objectArray[12] = "lR8lV\"lR/0Z-v\u0019/.Z8qh}r\fr;";
        objectArray[13] = "/w_y\te/wH%\u0005j5<H;\u0005\u007f2M\u001abU";
        objectArray[14] = "S5+\u0017trO/)Knf_,bZjnY)8\u0017gwUi?\\rsU)+\u0017EhP(>jcsH.\"^";
        objectArray[15] = "+,,[J.69ty\u000b#.?";
        objectArray[16] = "{s\rR\u00151e{\u0017\u001d]1\u007fq\u000fZT*?P\u0014\\W!p|(FK4}{\u001eA";
        objectArray[17] = ",'F'Q\\0=D{KH >\u000fjO@&;U'BY*{GlB]6'D'K\\'{i|Gl/0LlM]";
        objectArray[18] = "LSZ;\u0018\u0007G\\Kte\u001fT[B=";
        objectArray[19] = "~MD5)$bWFi30rT\rx78tQW52<aS\r\u00da";
        objectArray[20] = "s\u001f\u0014$jao\u0005\u0016xpu\u007f\u0006]iwfyC\u0015oy`i\u001f\u0016$QRy\f\u0007\u007fjq_\u0002\u001dlqsi\u001f\u0012htq";
        objectArray[21] = "gV\u0003\u0012\u001e/No\u001f\b\u001csT{\u000f\u000bWbSh\tN\ndHn\u0005\u000e\u001e/o\u007f\u0018\u0014\u0010o[!";
        objectArray[22] = "=\u0000+iW\u0004!\u001a)5M\u00101\u0019b$I\u00187\u001c8iD\u0001;\\*\"D\u0005'\u0000)iF\u001e?\u001f-)A_3\u0000+iu\u001d3\u000b)5w\u00144\u0017>\"K\u00127";
        objectArray[23] = Boolean.TYPE;
        ShulkerBoxBlockUtil.listOfString_2[23] = "java/lang/Boolean";
        objectArray[24] = "^w7\u007f\u0001|Bm5#\u001bhRn~2\u001f`Tk$\u007f\u001adAi~\u0474";
        objectArray[25] = "\u001cRM2\u0017]5kQ(\u0015\u0001/\u007fA+^\u0010(lGn\u0003\u00163jK.\u0017]\u0014{V4\u0019\u001d %";
        objectArray[26] = "sq\u0001\u001b\u0012Yok\u0003G\bM\u007fhHV\fEym\u0012\u001b\u0001\\u-\u0014P\u000eHyqH|2Irg\u0003G\u0001NpfTq";
        objectArray[27] = "-\u0007\u001e)+R1\u001d\u001cu1F!\u001eWd5N'\u001b\r)8W+[\u000bb7C'\u0007WN\u000bB,\u0011\u001cu<Up1";
        objectArray[28] = "t5q\u000b\u0015{v+8h\u001e`i.n\u0016\u0007&}\u0014bD\u001c\u007f";
        objectArray[29] = "[\t\\Z^_[\tK\u0006RPABK\u0018REF3\u001bE\u0003";
        objectArray[30] = "R\u0013d#g\u0018R\u0013s\u007fk\u0017HXsak\u0002O)'9<";
        objectArray[31] = "d\u0018cyf\u0015x\u0002a%|\u0001h\u0001*4x\tn\u0004pyu\u0010bDv2z\u0004n\u0018*1{\u000e\u007fDM\u0011{\u000e\u007f8a9p\u0005y\u000fv";
        objectArray[32] = "c\f\u0007]63c\f\u0010\u0001:<yG\u0010\u001f:)~6BEmk";
        objectArray[33] = "\u001a\u0005@,\\\u0019\u001a\u0005WpP\u0016\u0000NWnP\u0003\u0007?\u00055\bI";
        objectArray[34] = "OWR&\u0015\u0015OWEz\u0019\u001aU\u001cEd\u0019\u000fRm\u0015:O";
        objectArray[35] = ";\fk>:<'\u0016ib (7\u0015\"s$ 1\u0010x>!$$\u0012\"\u04fd";
        objectArray[36] = "\u0007a\u001fYzc\u0007a\b\u0005vl\u001d*\b\u001bvy\u001a[Z@.8";
        objectArray[37] = "H\u001cB\u000fp,H\u001cUS|#RWUM|6U&\u0004\u0013)}";
        objectArray[38] = "we\u001a\u0018('u{S{#<j~\u0005\u0005:z~";
        objectArray[39] = "`\\CJ\u0015\u0016|FA\u0016\u000f\u0002lE\n\u0007\u000b\nj@PJ\u0006\u0013f\u0000c\b\b\u0001nBW";
        objectArray[40] = "8;x\u0005\n1$!zY\u0010%4\"1H\u0014-2'k\u0005\u00194>gj_\u0011($g]^\u001e\"2;J_\u0011($";
        objectArray[41] = "at\u000bSXSj{\u001a\u001c5Sjf\u000e~\u0019^op\u000f";
        objectArray[42] = "\u001diXr\u0012G\u001eg\u0000QE]\u0012J[uZL\u0005";
        objectArray[43] = "\u0010\u0016CEH\u0014\u0010\u0016T\u0019D\u001b\n]T\u0007D\u000e\r,\u0006[\u0014L";
        objectArray[44] = "+k\u0002{;\u001e d\u00134V\u001e y\u0007";
        objectArray[45] = "vf4{h+vf#'d$l-#9d1k\\qe3r";
        objectArray[46] = "TDn4\u0004\u0015_K\u007f{~\u0011LJo4H\u0015[";
        objectArray[47] = "}uRQFR}uE\rJ]g>E\u0013JH`O\u0017O\u001f\u000f";
        objectArray[48] = "%,\u001c&m/k:\u0010*W1y 2\"3#y\\\u0005,'cibT,0.\u0014";
        objectArray[49] = "f\u000eE>/t6\u0005\u0010\u007fQuj\u0015s(7vj\u0013D?Qxl\u0000V9!tb\bGE";
        objectArray[50] = "P\u0007IqR&\b\u001d\u001e\u0014-\nu=su\u001dmTH\u0002-\u0007:";
        objectArray[51] = "\u0013'\u0010A\u00047F|Q\u001cz\u01cc*{\u001fN\nc\u0012|@\\\n";
        objectArray[52] = "3VAG/\u001ft\t\u001d\u0007O\u0010`\u001b'\u0010+\u0002`gFE$\r`\u0004\u0006\u0003#\u000f\r";
        objectArray[53] = " ZoWF\u0002,TgF:\u0018/^gN:H>@lU^\u001d>T~(^\f8K}J\u0000\u0012%]\u0006\u0015_\u000f:@cCJ\u000e,1";
        objectArray[54] = "lsF\u0001K\u0018\"n\u0000\u000e*\u0017)hEQK\u0013(\u0001\u0007M[\u0012.eRMO\u0000S";
        objectArray[55] = "\n\u001b!9\u001bsQ\u0000|cz.\u0002\u001c-g\u0016\u001cR\\v0z;^\u0000+mD9\u0005\u0003MfC;\u0004\u00196|@ \u0017`";
        objectArray[56] = "[Y.\u0012j+\u000eY:\u0000\u0017*\fY?\u001f{\u0018\\\u001ccC.O\u0007[:\u0007i#\nWe\u001e\u0017)XU4\u0001l3[N'xg~\u0001C2Fe%\u0002%/Iw)\f\u001b-\u0012tO\\@\"\u0000f*\nU#\u0016\u0017";
        objectArray[57] = "r\u001dd\u000fZ9uB$\u000f\"3#\u0006:\u0002N\u0001pBdX\u001fV%\u0006+[CgqAa\u0005\"=2\u000bd\u0004\u0013iuA:e\u001e1p\u0010\"\n\u0019n0\u0010Z";
        objectArray[58] = ")>\t\u0006)\u0006q;V\u000eH\u001f',Y\u0006$-sm\u0002XH\u0004t*^]:\u0018zo\u0006a";
        objectArray[59] = "z&4*V-+#pv:gzv.5FpmB\"2F|qv4NZclh4-\u0002ymsOs_`oh*%Jay\u0019";
        objectArray[60] = "H#\u0017. L\u00109@KVsg]L5+X\u0018,\u0014/|";
        objectArray[61] = ":P\u0006\"}\b&J\u0010k\u001b\u05e7]R\u001c-k\u000b8N\u0006;\"";
        objectArray[62] = "R\b\".Z|^\u0006*?&aV\u000fKlCqH\u0012.:Vp^c";
        objectArray[63] = "\u007f[6\rV9cUsUj.l\u0019,\r\u0006\u001c=[uTjwf[&\u0012\u0005p9\u001b&j\u001arzXs\t\u0014(<\u000fLW\u000f6y\u0014)\u0001\u001a7oe";
        objectArray[64] = "76<q\u001f\u0000bm},a\u0003\u000ea2*\u001a\u0007`?po\u0007i?n3n\u000f\u0007a,vsa";
        objectArray[65] = "?I\u0003Ev\u001fgST  \u00142V_I#n.\u0006YF*P,]Z ";
        objectArray[66] = "@\u0016yr5\u0013J\u0014|%X\u001bF\u0005I)>\bq\u0014a\"5\u000eF\u0003\u0007*&\u000eQ\u0002et8\u0013Gy";
        objectArray[67] = "\u0014i\u001a\n1\u0016Zt\\\u0005P\u000eL`\f:2\u0010\u001b~\u001bC1\u000fAda";
        objectArray[68] = "cH\u0006O9Q6\u0013G\u0012GfZ\u0011DPwY:_Y\u0016x8g\u0015\u000f\u0012y[kC\tUG\u0005a\u0017\u000f\u0015$\t7\u0011H+7\t:H[\u00155R9.\u000bN:@+K][;VZ";
        objectArray[69] = "\u00170wfpm\u001b2c*\u0010t\u000ejaz\u0010\"\u000fpbfut\u001aqt\u0017";
        objectArray[70] = "\u0016d \u0011\\^\u0015{z\u000b&[\u000ekv\u000fBN\bo\u0010I\u001d\u001eM<sEK\u0018\n\u0002-O\u001f\u001eJa!\u0019\u0019Yt{v\u001d\\\u0016\u0018;lI@'";
        objectArray[71] = "#*&-[R%a*q8R-$-(T`{aps\b7%#!vY\u000f~8|,8";
        objectArray[72] = "\u0002=3wwR\u0001\"im\rS\u001d cWdW\u001a:s\u0012oMP>yklR\n$\u0003";
        objectArray[73] = "N:\u000fgL:Sm\u000b{|(]?7a\u00049K>\u0017g\u0011-1,\u0005\u007f\u0007qJ1R{\u001bA\f6\u0011d\r$Z#\u0010r|";
        objectArray[74] = "`53\u0019 >~%c\u0019\u001b/\u000e.~\u001a%b?z9P{\u0003e9sUz21~9\u000b\u001b";
        objectArray[75] = "#\u0013.~?p{\ty\u001bcx?\u0004p`\u000e>~\u0006fvm~8\u0001d\u001ba0?\\}}kx&Q\u0014";
        objectArray[76] = "Uu^\u000f\u000fMB|Z\nc\u02b3:e\u001e\u001e\u0012JY=\u0004\u001f\t1";
        objectArray[77] = "=\u0003\u0003e.{hXB8P\u02be\u0004TCq=(u\u001aU}1";
        objectArray[78] = "KsD\u0014=\u0012Hl\u001e\u000eG\u0013Nm1\u0018;\u0011Het\u0013![Lo\r\u0010>\u0001V\u0015";
        objectArray[79] = "m<%c\u0018\u00028<1qe\u0003:<4n\t1m}n8^fl$n2\u0019\u0017g*&beZ0~>q\n]o>>\t\u0015W7&97\u0017\f4@$8\u0005\u0000:~&c\u0006fj{m0[\u0005f-kwe[lym7\u0006W:\u007f*\t\u0015W7&97\u0017\f4@$8\u0005\u0000:~&c\u0006f'q4o\bX%*7\t\u0015W7&97\u0017\f4@$8\u0005\u0000:~&c\u0006f'q4o\bX%*7\t\u0015W7&97\u0017\f4@il\u0018\u001e&%?y\u0019\bW";
        objectArray[80] = "~,'\u0013\u0007`&)x\u001bfr|/s\u00181%\"x+t\u0005nv t\u0011\u0003%z|";
        objectArray[81] = "<\bd@\u0010\u0004r\u001ehL*\u000e`\u0004JLQ\u0014g\u0019pLV\u0004\r\u0012*BO\u0017q\u0016$\u0015\u0015u<\bd@\u0010\u0004r\u001ehL*";
        objectArray[82] = "e\t\u0012C\u0014\\8Y\u000e\u001ff\u04d3\t\u000f\t\u0002XD8[NH\u0006%b\u0018\u0004M\u0007\u00146_N\u0013f";
        objectArray[83] = "G`\u0019\u007f1p\u001feFwPbEcMt\u00075\u001b1\u0013\u00186rAqWt;~\u001eh";
        objectArray[84] = "2\u000eZ|\u0003M(\rAozS9KJp\u0016ak\u0006\u0012&zNnZIf\u0011\u0007o]J\u0017";
        objectArray[85] = "6?\u0005X\u0006;g?\u0012\u0015{Z\u001f\u0019)({l8(H\u0018E=8?\u0005";
        objectArray[86] = "\u001eEf\\QJT\u00198Z8]\b\u0000a\u001dBL\b'a*I[\b1{\u000eVJ\u001f{}\u001e\u0002\\\u001e\u001f8\u0004R_e\u0010z\u0011\u0006FTD=[X'\u0019\u0011j\u0007CJX@{^8";
        objectArray[87] = "N@\u000ej*Z\u001f@\u0019'W\u000bJ[$\u0018\u001ddW\u0016\u001e1:ZUM\u001dW";
        objectArray[88] = "!\u0005R>n2+\u0007Wi\u0003.'\u0016`ox>0\u000bT~b2,jG~rk+[\u0013985JWI\u007f{$/\u0001\\~mU";
        objectArray[89] = "Pj\\z\u001b|\u0005jHhf}\u0007jMw\nOW/\u0011*Y\u0018\f/]{\u001fc\u0016,Fhfh[vK}Xj\u0000u-`Wx\f{\u0013b\f{j+Hm\u001ei\u000f}]l\b\u0018";
        objectArray[90] = "\u0003t0z)\u0015\u000bknbIJRt5\u007f\u001e\u0019\r)a(I\u001fW#jo8\u0014Yk:";
        objectArray[91] = "~\u001b)bIg6Rh(9xk\u0017q=UJ7V)a9e<\u0006r+R,=\u0001qZAm>Sa \t$\u007f\u0019\u0011";
        objectArray[92] = "\u007fb2]>4ea)NG*t'\"Q+\u0018&j|\u000eG (&s_!*`?~6";
        objectArray[93] = "1^\u0000\u0000\u0016c3\u0002\u0017])m!A Z@y7y\fWEo6=\u0010@\u0013y7YUZCzL";
        objectArray[94] = "3'\b<\u000b\u0003/=\u001eum\u0238T$N<\u0006\u001f/>M'\u0015fn>\u0006&\u0010\u0002;>\u00124m\u0016e\"\u0011!S\u0014>!w<\\\u00062/I>\u0007\u0005T\u007f\u00121\u0015\u00171)\u00070\u0003f";
        objectArray[95] = "P\r\u0005+\u0014q\u0005VDvj\u0149iWRq\u0000`\u0006P\r1\u0000";
        objectArray[96] = "n/v*\rep-n\"f~\u007fKn\"V|u76'\tt";
        Object[] objectArray2 = objectArray;
        objectArray[97] = "Zl34\fIVn'xl^J->\"\u0000l\u001bjdylGM=9>\u0001\u0006\u001c,`E\u0011\u0006J >7\u001d\u0004^l^";
    }

    private static Class calcClass_593(long l, long l2) {
        Class<?> clazz = null;
        int n = ShulkerBoxBlockUtil.calcInt_801(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ShulkerBoxBlockUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1779(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1780(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1781(long l, long l2) {
        int n = ShulkerBoxBlockUtil.calcInt_801(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ShulkerBoxBlockUtil.calcClass_593(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ShulkerBoxBlockUtil.calcClass_593(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ShulkerBoxBlockUtil.calcField_1779(clazz3, string2, clazz2)) != null) {
                    ShulkerBoxBlockUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ShulkerBoxBlockUtil.calcField_1780(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ShulkerBoxBlockUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ShulkerBoxBlockUtil.calcClass_593(723221575306917L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1779(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1780(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1781(long l, long l2) {
        int n = ShulkerBoxBlockUtil.calcInt_801(l, l2);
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
                clazz3 = ShulkerBoxBlockUtil.calcClass_593(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ShulkerBoxBlockUtil.calcClass_593(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ShulkerBoxBlockUtil.calcMethod_1779(clazz, string, clazz2, n2, classArray2)) != null) {
                        ShulkerBoxBlockUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ShulkerBoxBlockUtil.calcClass_593(723221575306917L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ShulkerBoxBlockUtil.calcMethod_1780(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ShulkerBoxBlockUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ShulkerBoxBlockUtil.calcClass_593(723221575306917L, 0L);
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

    private static MethodHandle calcMethodHandle_593(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f9' || c == '\u00ee' || c == 'L' || c == 'a') {
                field = ShulkerBoxBlockUtil.calcField_1781(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ee' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'L' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ShulkerBoxBlockUtil.calcMethod_1781(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_801(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ShulkerBoxBlockUtil.calcMethodHandle_593(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_902(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ShulkerBoxBlockUtil.class, "calcObject_800", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ShulkerBoxBlockUtil.class, "calcInt_800", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(ShulkerBoxBlockUtil.class, "calcObject_801", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

