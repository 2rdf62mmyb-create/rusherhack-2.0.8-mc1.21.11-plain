/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.platform.TextureUtil;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.font.GlyphStitcher;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.font.FontSet;
import com.mojang.blaze3d.font.GlyphProvider;
import com.mojang.blaze3d.font.TrueTypeGlyphProvider;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.client.gui.font.providers.FreeTypeUtil;
import net.minecraft.client.gui.font.FontOption;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.freetype.FT_Face;
import org.lwjgl.util.freetype.FreeType;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.FontPathData;
import org.rusherhack.client.impl.render.FontSetObjectsData;
import org.rusherhack.client.impl.render.IllegalStateExceptionUtil2;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class IllegalStateExceptionUtil
implements IFontRenderer {
    private boolean boolValue;
    public static final String CONST_807;
    public static final IllegalStateExceptionUtil CONST_808;
    private boolean boolValue_1;
    private static final float CONST_810 = 5.0f;
    private int intValue;
    private static int intValue_1;
    private FontPathData fontPathData;
    private FontSet FontSet;
    private final Font Font;
    private Font class_327_1;
    public static final IllegalStateExceptionUtil CONST_817;
    private GlyphProvider GlyphProvider;
    private GuiGraphics GuiGraphics;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public boolean isBuilding() {
        long l = longValue ^ 0x9670B9FCCCBL;
        IllegalStateExceptionUtil illegalStateExceptionUtil = this;
        return illegalStateExceptionUtil.boolValue_1;
    }

    @Override
    public void popScissorBox() {
    }

    @Override
    public void setDefaultShadowState(boolean bl) {
        long l = longValue ^ 0x95E5DC2D9E2L;
        boolean bl2 = bl;
        IllegalStateExceptionUtil illegalStateExceptionUtil = this;
        boolean bl3 = bl2;
        IllegalStateExceptionUtil illegalStateExceptionUtil2 = illegalStateExceptionUtil;
        illegalStateExceptionUtil2.boolValue = bl3;
    }

    public IllegalStateExceptionUtil(Font object) {
        long l = longValue ^ 0x2B49E493F2DBL;
        IllegalStateExceptionUtil illegalStateExceptionUtil = illegalStateExceptionUtil2;
        IllegalStateExceptionUtil illegalStateExceptionUtil2 = object;
        object = illegalStateExceptionUtil;
        int n = (int)longValue_1;
        int n2 = 3 ^ 3;
        Object object2 = object;
        ((IllegalStateExceptionUtil)object2).boolValue_1 = n2;
        int n3 = 2 ^ 3;
        Object object3 = object2;
        ((IllegalStateExceptionUtil)object3).boolValue = n3;
        Object var13_7 = null;
        Object object4 = object;
        ((IllegalStateExceptionUtil)object4).class_327_1 = var13_7;
        Object var17_9 = null;
        Object object5 = object4;
        ((IllegalStateExceptionUtil)object5).fontPathData = var17_9;
        Object var21_11 = null;
        Object object6 = object;
        ((IllegalStateExceptionUtil)object6).GlyphProvider = var21_11;
        Object var25_13 = null;
        Object object7 = object6;
        ((IllegalStateExceptionUtil)object7).FontSet = var25_13;
        int n4 = n;
        Object object8 = object;
        ((IllegalStateExceptionUtil)object8).intValue = n4;
        object.Font = illegalStateExceptionUtil2;
    }

    @Override
    public boolean getDefaultShadowState() {
        long l = longValue ^ 0x27AA2CE6F9FAL;
        IllegalStateExceptionUtil illegalStateExceptionUtil = this;
        return illegalStateExceptionUtil.boolValue;
    }

    @Override
    public void end() {
        long l = longValue ^ 0x4EB331B9462BL;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        IllegalStateExceptionUtil illegalStateExceptionUtil = this;
        if (stringArray != null) {
            IllegalStateExceptionUtil illegalStateExceptionUtil2 = illegalStateExceptionUtil;
            if (!illegalStateExceptionUtil2.isBuilding()) {
                long cfr_ignored_0 = 0x3A53C2DC8DED2800L ^ l;
                String string = "x\u001dBRT\u0007_\u001eR\u001bX\u0015";
                throw new IllegalStateException("Not building");
            }
            illegalStateExceptionUtil = this;
        }
        int n = 3 ^ 3;
        IllegalStateExceptionUtil illegalStateExceptionUtil3 = this;
        illegalStateExceptionUtil3.boolValue_1 = n;
        Object var21_7 = null;
        IllegalStateExceptionUtil illegalStateExceptionUtil4 = illegalStateExceptionUtil;
        illegalStateExceptionUtil4.GuiGraphics = var21_7;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    IllegalStateExceptionUtil.longValue = VectorUtil.calcUtil3_2(7932268362662786424L, -5967796813887724125L, MethodHandles.lookup().lookupClass()).calcLong_10(38649354454937L);
                    var14 = IllegalStateExceptionUtil.longValue ^ 10918987376684L;
                    IllegalStateExceptionUtil.listOfObject = new Object[112];
                    IllegalStateExceptionUtil.listOfString_2 = new String[112];
                    IllegalStateExceptionUtil.doVoid_303();
                    IllegalStateExceptionUtil.map = new HashMap<K, V>(13);
                    var5_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var14 >>> 56);
                    for (var6_2 = 1; var6_2 < 8; ++var6_2) {
                        v2 = v2;
                        v2[var6_2] = (byte)(var14 << var6_2 * 8 >>> 56);
                    }
                    var5_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var12_3 = new String[10];
                    var10_4 = 0;
                    var9_5 = "\u00f3\u00f7\u00db\u00ee'\u001c\u00f6O\u001d\u0093V\u0000\u00ec\u008e\u00c6\u001a\u00cbn\u00a6\u00bf\u001eg\u008f\u008c!\u00ea\u00f5\u0096\u00d4`\u0010\u0011Kp\u001d\u00fa\u00ef\u00a4^\u008c \f\u00ce\u00ba6\u00c3\u00b7\u00dd0\u00a8\u00ef\u0006\u00afS\u00e3\u0005VTR@\u00aa\u00f3\u00d9$IMv\u00b1\u00d7\u00f9\"\u00fd\u001e(\u00e3\u00c3\u0013\u000b\u00c6\u00cd\u00d4T\u00de\u0089\u008e\r8\u00deB\u00c6\f\u0084A\u00ec\u00b2\u0099 \u009c\u0098Tv\u00bek-[G\"\u00eaJPN/\u00fd\u007f 8\u00cb$.\u000f\u0012\u0093?8*\u0017\u00d7\u00a8m,\u0090>\u00b1s\u00ddFB\u00eddTh\u00b8Qf?\u001fI(,\u00e7\u00e5U\u007f\u00ee#uN'\u0089\u00e6T\u00b8`\u000edj\u000e\u00cdz\u00fe\u00fa\u00c6\u0091\u00af\u00f8\u0002\u0085\u00b4e\u00fb\u00a3\u00a4\u00f7\u0006;j\u0003%0\u00cd@)]?\u00e1\u00d3\u00ab\u00bb\u00b6\u000e\u00b3\u00dfo\u00d4\u009ci\u00d0\u00c4Q *\u00d0\u0011\u00cc\u00f4\u001b\"\u0083\u00f4Pa\u001d\u009eC\u0082\u00c7\u00f8\u00ca\u00ae\u00c8\u00cc\u00cee\b\u00dfv\u00d1 \u00f6\u00aaH\u008c\u009d7\u0005k\u0082\u009b\u00a9\u00fc\u000f\u00a4\u00f86\u000b/L\u00ab\r4\u00f0\u00f0\u00e7\u00b9\u00ae#(\u00e8\u0017\u00ff \b\u00f0\u00db\u00ed\u0090\u00e2bgc\u0083r\u00e6\u0080\u00eb\u00e8\u0004\u00d9\u00d1\u00e4P#m\u0019\u00bd`\u00b9f\u00ca\u000b{m\u0080";
                    var11_6 = "\u00f3\u00f7\u00db\u00ee'\u001c\u00f6O\u001d\u0093V\u0000\u00ec\u008e\u00c6\u001a\u00cbn\u00a6\u00bf\u001eg\u008f\u008c!\u00ea\u00f5\u0096\u00d4`\u0010\u0011Kp\u001d\u00fa\u00ef\u00a4^\u008c \f\u00ce\u00ba6\u00c3\u00b7\u00dd0\u00a8\u00ef\u0006\u00afS\u00e3\u0005VTR@\u00aa\u00f3\u00d9$IMv\u00b1\u00d7\u00f9\"\u00fd\u001e(\u00e3\u00c3\u0013\u000b\u00c6\u00cd\u00d4T\u00de\u0089\u008e\r8\u00deB\u00c6\f\u0084A\u00ec\u00b2\u0099 \u009c\u0098Tv\u00bek-[G\"\u00eaJPN/\u00fd\u007f 8\u00cb$.\u000f\u0012\u0093?8*\u0017\u00d7\u00a8m,\u0090>\u00b1s\u00ddFB\u00eddTh\u00b8Qf?\u001fI(,\u00e7\u00e5U\u007f\u00ee#uN'\u0089\u00e6T\u00b8`\u000edj\u000e\u00cdz\u00fe\u00fa\u00c6\u0091\u00af\u00f8\u0002\u0085\u00b4e\u00fb\u00a3\u00a4\u00f7\u0006;j\u0003%0\u00cd@)]?\u00e1\u00d3\u00ab\u00bb\u00b6\u000e\u00b3\u00dfo\u00d4\u009ci\u00d0\u00c4Q *\u00d0\u0011\u00cc\u00f4\u001b\"\u0083\u00f4Pa\u001d\u009eC\u0082\u00c7\u00f8\u00ca\u00ae\u00c8\u00cc\u00cee\b\u00dfv\u00d1 \u00f6\u00aaH\u008c\u009d7\u0005k\u0082\u009b\u00a9\u00fc\u000f\u00a4\u00f86\u000b/L\u00ab\r4\u00f0\u00f0\u00e7\u00b9\u00ae#(\u00e8\u0017\u00ff \b\u00f0\u00db\u00ed\u0090\u00e2bgc\u0083r\u00e6\u0080\u00eb\u00e8\u0004\u00d9\u00d1\u00e4P#m\u0019\u00bd`\u00b9f\u00ca\u000b{m\u0080".length();
                    var8_7 = 40;
                    var7_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v3 = ++var7_8;
                        v4 = var9_5.substring(v3, v3 + var8_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = IllegalStateExceptionUtil.calcString_191(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "y~\u0085\u0081\u00b9\u0010\u00d6<\u00c6\u00eev\u00e5\u001b\u00cb\u0005\u00ed\u00ab\u00b0\u00f2\u00bfhH\u00d5\u00c0p\u001b\u00e3h&*\u00bb\u00ce(\u00c5\u00805\u00a4\u00da6\\\u00a4\u00de\u00d4\u00a1=2\u00e9,\u00b3u/m\u00a3]!\u00c2\u001cZ*\u008d* \u0005\u00a6S\u0090r\u00df\u00fe\u00b3\u00fc\u00f8\u00f1";
                        var11_6 = "y~\u0085\u0081\u00b9\u0010\u00d6<\u00c6\u00eev\u00e5\u001b\u00cb\u0005\u00ed\u00ab\u00b0\u00f2\u00bfhH\u00d5\u00c0p\u001b\u00e3h&*\u00bb\u00ce(\u00c5\u00805\u00a4\u00da6\\\u00a4\u00de\u00d4\u00a1=2\u00e9,\u00b3u/m\u00a3]!\u00c2\u001cZ*\u008d* \u0005\u00a6S\u0090r\u00df\u00fe\u00b3\u00fc\u00f8\u00f1".length();
                        var8_7 = 32;
                        var7_8 = -1;
lbl37:
                        // 2 sources

                        while (true) {
                            v6 = ++var7_8;
                            v4 = var9_5.substring(v6, v6 + var8_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = IllegalStateExceptionUtil.calcString_191(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_9 = var5_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            IllegalStateExceptionUtil.listOfString = var12_3;
            IllegalStateExceptionUtil.listOfString_1 = new String[10];
            5898233286297963501L ^ var14;
            IllegalStateExceptionUtil.CONST_807 = "rusherhack:custom_font/";
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var14 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var14 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl72:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = 4649733507568531085L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        IllegalStateExceptionUtil.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        var16_14 = Globals.Minecraft;
        IllegalStateExceptionUtil.CONST_817 = new IllegalStateExceptionUtil(var16_14.font);
        var19_15 = Globals.Minecraft;
        IllegalStateExceptionUtil.CONST_808 = new IllegalStateExceptionUtil(var19_15.font);
        IllegalStateExceptionUtil.intValue_1 = 2 & 5;
        IllegalStateExceptionUtil.listOfString_2[1] = "java/lang/Integer";
        IllegalStateExceptionUtil.listOfString_2[8] = "java/lang/Boolean";
        IllegalStateExceptionUtil.listOfString_2[13] = "java/lang/Void";
        IllegalStateExceptionUtil.listOfString_2[15] = "java/lang/Long";
        IllegalStateExceptionUtil.listOfString_2[32] = "java/lang/Float";
        IllegalStateExceptionUtil.listOfString_2[40] = "java/lang/Double";
    }

    /*
     * Unable to fully structure code
     */
    public void doFontPathData(FontPathData var1_3, int var2_4) {
        block10: {
            block8: {
                block9: {
                    var3_6 = IllegalStateExceptionUtil.longValue ^ 98225613036054L;
                    var5_7 = IllegalStateExceptionUtil2.getStringArray_6();
                    var0_1 = var2_4;
                    var2_5 = this;
                    v0 = var1_3;
                    if (var5_7 == null) break block8;
                    if (v0 == null) break block9;
                    v0 = var1_3;
                    if (var5_7 != null) {
                        var12_8 = var2_5;
                        var15_10 = v0;
                        var16_9 = var12_8.fontPathData;
                        if (var15_10.equals(var16_9)) {
                            var22_11 = var2_5;
                            if (var0_1 == var22_11.intValue) {
                                return;
                            } else {
                                ** GOTO lbl18
                            }
                        } else {
                            ** GOTO lbl18
                        }
                    }
                    break block8;
                }
                v1 = var2_5;
                if (var5_7 == null) break block10;
                var31_12 = var2_5;
                var31_12.doVoid_302();
                var35_13 = var1_3;
                var34_14 = var31_12;
                var34_14.fontPathData = var35_13;
                var39_15 = var0_1;
                var38_16 = v1;
                var38_16.intValue = var39_15;
                v0 = var1_3;
            }
            if (v0 == null) {
                var46_17 = null;
                var45_18 = var2_5;
                var45_18.class_327_1 = var46_17;
                return;
            }
            v1 = var2_5;
        }
        var55_19 = 5.0f;
        var54_20 = (float)var0_1 / 2.0f;
        var53_21 = var1_3;
        var52_22 = v1;
        var1_3 = var52_22.calcclass_390(var53_21, var54_20, var55_19);
        4967842401623763205L ^ var3_6;
        v2 = IllegalStateExceptionUtil.intValue_1;
        IllegalStateExceptionUtil.intValue_1 = v2 + (5 >> 2);
        4316908796522157283L ^ var3_6;
        var59_23 = "custom_font/" + v2;
        var58_24 = "rusherhack";
        var0_2 = Identifier.method_60655((String)var58_24, (String)var59_23);
        var62_25 = Globals.Minecraft;
        var67_26 = Set.of();
        var66_27 = List.of(new GlyphProvider.class_9241((GlyphProvider)var1_3, FontOption.class_9244.ALWAYS_PASS));
        var65_28 = var0_2 = new FontSet(new GlyphStitcher(var62_25.method_1531(), var0_2));
        ((FontSet)var65_28).method_2004(var66_27, var67_26);
        var71_29 = var1_3;
        var70_30 = var2_5;
        var70_30.GlyphProvider = var71_29;
        var75_31 = var0_2;
        var74_32 = var2_5;
        var74_32.FontSet = var75_31;
        v3 = var2_5;
        var79_33 = new Font((Font.class_11602)new FontSetObjectsData((FontSet)var0_2));
        var78_34 = var70_30;
        var78_34.class_327_1 = var79_33;
    }

    @Override
    public double getFontHeight() {
        long l = longValue ^ 0x64B4BF4BAAB7L;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        IllegalStateExceptionUtil illegalStateExceptionUtil = this;
        Font PackMetadataSection = illegalStateExceptionUtil.class_327_1;
        if (stringArray != null) {
            if (PackMetadataSection != null) {
                IllegalStateExceptionUtil illegalStateExceptionUtil2 = this;
                return (double)illegalStateExceptionUtil2.intValue / 2.0;
            }
            IllegalStateExceptionUtil illegalStateExceptionUtil3 = this;
            PackMetadataSection = Objects.requireNonNull(illegalStateExceptionUtil3.Font);
        }
        return 9.0;
    }

    @Override
    public void scissorBox(double d, double d2, double d3, double d4) {
    }

    public Font getclass_327() {
        long l = longValue ^ 0x5A5E359AA5C6L;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        IllegalStateExceptionUtil illegalStateExceptionUtil = this;
        Font PackMetadataSection = illegalStateExceptionUtil.class_327_1;
        if (stringArray != null) {
            if (PackMetadataSection == null) {
                IllegalStateExceptionUtil illegalStateExceptionUtil2 = this;
                return illegalStateExceptionUtil2.Font;
            }
            IllegalStateExceptionUtil illegalStateExceptionUtil3 = this;
            PackMetadataSection = illegalStateExceptionUtil3.class_327_1;
        }
        return PackMetadataSection;
    }

    @Override
    public double drawString(PoseStack object, FormattedCharSequence class_54812, double d, double d2, int n, boolean bl) {
        long l = longValue ^ 0xB0D7070029CL;
        IllegalStateExceptionUtil illegalStateExceptionUtil = illegalStateExceptionUtil2;
        IllegalStateExceptionUtil illegalStateExceptionUtil2 = object;
        Object object2 = object = illegalStateExceptionUtil;
        illegalStateExceptionUtil2 = ((IllegalStateExceptionUtil)object2).getclass_327();
        Object object3 = object2;
        boolean bl2 = bl;
        int n2 = n;
        int n3 = (int)d2;
        int n4 = (int)d;
        FormattedCharSequence class_54813 = class_54812;
        IllegalStateExceptionUtil illegalStateExceptionUtil3 = illegalStateExceptionUtil2;
        GuiGraphics class_3322 = ((IllegalStateExceptionUtil)object3).GuiGraphics;
        class_3322.method_51430((Font)illegalStateExceptionUtil3, class_54813, n4, n3, n2, bl2);
        FormattedCharSequence class_54814 = class_54812;
        IllegalStateExceptionUtil illegalStateExceptionUtil4 = illegalStateExceptionUtil2;
        return d + (double)((Font)illegalStateExceptionUtil4).method_30880(class_54814);
    }

    @Override
    public double drawString(PoseStack object, String string, double d, double d2, int n, boolean bl) {
        long l = longValue ^ 0x1828242B9F9BL;
        IllegalStateExceptionUtil illegalStateExceptionUtil = illegalStateExceptionUtil2;
        IllegalStateExceptionUtil illegalStateExceptionUtil2 = object;
        Object object2 = object = illegalStateExceptionUtil;
        illegalStateExceptionUtil2 = ((IllegalStateExceptionUtil)object2).getclass_327();
        Object object3 = object2;
        boolean bl2 = bl;
        int n2 = n;
        int n3 = (int)d2;
        int n4 = (int)d;
        String string2 = string;
        IllegalStateExceptionUtil illegalStateExceptionUtil3 = illegalStateExceptionUtil2;
        GuiGraphics class_3322 = ((IllegalStateExceptionUtil)object3).GuiGraphics;
        class_3322.method_51433((Font)illegalStateExceptionUtil3, string2, n4, n3, n2, bl2);
        String string3 = string;
        IllegalStateExceptionUtil illegalStateExceptionUtil4 = illegalStateExceptionUtil2;
        return d + (double)((Font)illegalStateExceptionUtil4).method_1727(string3);
    }

    @Override
    public double drawWrappedText(PoseStack class_45872, FormattedText object, double d, double d2, int n, boolean bl, double d3, double d4) {
        Iterator iterator;
        long l = longValue ^ 0x3AA9283000C7L;
        IllegalStateExceptionUtil illegalStateExceptionUtil = object2;
        Object object2 = object;
        Object object3 = object = illegalStateExceptionUtil;
        class_45872 = ((IllegalStateExceptionUtil)object3).getclass_327();
        double d5 = 0.0;
        int n2 = (int)d3;
        IllegalStateExceptionUtil illegalStateExceptionUtil2 = object2;
        PoseStack class_45873 = class_45872;
        List list = ((Font)class_45873).method_1728((FormattedText)illegalStateExceptionUtil2, n2);
        Object object4 = object2 = list.iterator();
        while ((iterator = object4).hasNext()) {
            Object object5 = object2;
            FormattedCharSequence class_54812 = (FormattedCharSequence)((Iterator)object5).next();
            object4 = object2;
            Object object6 = object;
            boolean bl2 = bl;
            int n3 = n;
            int n4 = (int)(d2 + d5);
            int n5 = (int)d;
            FormattedCharSequence class_54813 = class_54812;
            PoseStack class_45874 = class_45872;
            GuiGraphics class_3322 = ((IllegalStateExceptionUtil)object6).GuiGraphics;
            class_3322.method_51430((Font)class_45874, class_54813, n5, n4, n3, bl2);
            Object object7 = object;
            d5 += ((IllegalStateExceptionUtil)object7).getFontHeight() + d4;
        }
        return d5;
    }

    @Override
    public double getStringWidth(String object) {
        long l = longValue ^ 0x4F94DC9CA05FL;
        IllegalStateExceptionUtil illegalStateExceptionUtil = object2;
        Object object2 = object;
        Object object3 = object = illegalStateExceptionUtil;
        Object object4 = object2;
        Font PackMetadataSection = ((IllegalStateExceptionUtil)object3).getclass_327();
        return PackMetadataSection.method_1727((String)object4);
    }

    private void doVoid_302() {
        long l = longValue ^ 0x5CEE13735240L;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        IllegalStateExceptionUtil illegalStateExceptionUtil = this;
        if (stringArray != null) {
            IllegalStateExceptionUtil illegalStateExceptionUtil2 = illegalStateExceptionUtil;
            if (illegalStateExceptionUtil2.FontSet != null) {
                IllegalStateExceptionUtil illegalStateExceptionUtil3 = this;
                FontSet class_3772 = illegalStateExceptionUtil3.FontSet;
                class_3772.close();
                Object var17_6 = null;
                IllegalStateExceptionUtil illegalStateExceptionUtil4 = illegalStateExceptionUtil3;
                illegalStateExceptionUtil4.FontSet = var17_6;
            }
            illegalStateExceptionUtil = this;
        }
        if (stringArray != null) {
            IllegalStateExceptionUtil illegalStateExceptionUtil5 = illegalStateExceptionUtil;
            if (illegalStateExceptionUtil5.GlyphProvider != null) {
                IllegalStateExceptionUtil illegalStateExceptionUtil6 = this;
                GlyphProvider net.minecraft.util.Unit = illegalStateExceptionUtil6.GlyphProvider;
                net.minecraft.util.Unit.close();
                Object var36_11 = null;
                IllegalStateExceptionUtil illegalStateExceptionUtil7 = illegalStateExceptionUtil6;
                illegalStateExceptionUtil7.GlyphProvider = var36_11;
            }
            illegalStateExceptionUtil = this;
        }
        Object var43_13 = null;
        IllegalStateExceptionUtil illegalStateExceptionUtil8 = this;
        illegalStateExceptionUtil8.class_327_1 = var43_13;
        Object var47_15 = null;
        IllegalStateExceptionUtil illegalStateExceptionUtil9 = illegalStateExceptionUtil;
        illegalStateExceptionUtil9.fontPathData = var47_15;
    }

    @Override
    public void begin(GuiGraphics object) {
        block2: {
            long l = longValue ^ 0x4DD7DB54F012L;
            String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
            IllegalStateExceptionUtil illegalStateExceptionUtil = illegalStateExceptionUtil2;
            IllegalStateExceptionUtil illegalStateExceptionUtil2 = object;
            Object object2 = object = illegalStateExceptionUtil;
            if (stringArray != null) {
                Object object3 = object2;
                if (((IllegalStateExceptionUtil)object3).isBuilding()) {
                    long cfr_ignored_0 = 0x6A5FD4B5404D67EAL ^ l;
                    String string = "Qsbzq{i?rjystv~x";
                    throw new IllegalStateException("Already building");
                }
                object2 = object;
            }
            IllegalStateExceptionUtil illegalStateExceptionUtil3 = illegalStateExceptionUtil2;
            Object object4 = object;
            ((IllegalStateExceptionUtil)object4).GuiGraphics = illegalStateExceptionUtil3;
            int n = 3 & 5;
            Object object5 = object4;
            ((IllegalStateExceptionUtil)object5).boolValue_1 = n;
            int n2 = n;
            Object object6 = object2;
            ((IllegalStateExceptionUtil)object6).boolValue = n2;
            if (Setting.isEnabled_2550()) break block2;
            String[] stringArray2 = new String[5];
            IllegalStateExceptionUtil2.setStringArray_6(stringArray2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private GlyphProvider calcclass_390(FontPathData fontPathData, float f, float f2) {
        Object object;
        long l = longValue ^ 0x374062ABFED1L;
        IllegalStateExceptionUtil illegalStateExceptionUtil = object;
        Object object2 = null;
        ByteBuffer byteBuffer = null;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        try {
            Object object3;
            block20: {
                FontPathData fontPathData2 = fontPathData;
                OpenOption[] openOptionArray = new OpenOption[3 >> 2];
                Path path = fontPathData2.getPath();
                Object object4 = Files.newInputStream(path, openOptionArray);
                try {
                    InputStream inputStream = object4;
                    byteBuffer = TextureUtil.readResource((InputStream)inputStream);
                    object3 = object4;
                    if (stringArray == null) break block20;
                }
                catch (Throwable throwable) {
                    Throwable throwable2;
                    InputStream inputStream = object4;
                    if (stringArray != null) {
                        if (inputStream == null) {
                            throwable2 = throwable;
                            throw throwable2;
                        }
                        inputStream = object4;
                    }
                    InputStream inputStream2 = inputStream;
                    inputStream2.close();
                    throwable2 = throwable;
                    throw throwable2;
                }
                if (object3 != null) {
                    InputStream inputStream = object4;
                    inputStream.close();
                }
                object3 = object4 = FreeTypeUtil.LIBRARY_LOCK;
            }
            synchronized (object3) {
                Object object5;
                block24: {
                    block21: {
                        Object object6;
                        object = MemoryStack.stackPush();
                        try {
                            PointerBuffer pointerBuffer;
                            int n = 3 & 5;
                            Object object7 = object;
                            PointerBuffer pointerBuffer2 = pointerBuffer = ((MemoryStack)object7).mallocPointer(n);
                            long l2 = 0L;
                            ByteBuffer byteBuffer2 = byteBuffer;
                            long l3 = FreeTypeUtil.method_56143();
                            long cfr_ignored_0 = 0x2B2D49B5719B62ABL ^ l;
                            String string = "Yqyky~|vjv~x0y\u007fqd?v~sz";
                            String string2 = "Initializing font face";
                            int n2 = FreeType.FT_New_Memory_Face((long)l3, (ByteBuffer)byteBuffer2, (long)l2, (PointerBuffer)pointerBuffer2);
                            FreeTypeUtil.method_59837((int)n2, (String)string2);
                            PointerBuffer pointerBuffer3 = pointerBuffer;
                            object2 = FT_Face.create((long)pointerBuffer3.get());
                            if (object == null) break block21;
                            object5 = object2;
                            object6 = object;
                        }
                        catch (Throwable throwable) {
                            Throwable throwable3;
                            block23: {
                                Throwable throwable4;
                                Object object8;
                                block22: {
                                    object8 = object;
                                    if (stringArray == null) break block22;
                                    if (object8 == null) break block23;
                                    object8 = object;
                                }
                                Object object9 = object8;
                                ((MemoryStack)object9).close();
                                throwable3 = throwable;
                                if (stringArray != null) throw throwable3;
                                Throwable throwable5 = throwable4 = throwable3;
                                Throwable throwable6 = throwable;
                                throwable6.addSuppressed(throwable5);
                            }
                            throwable3 = throwable;
                            throw throwable3;
                        }
                        ((MemoryStack)object6).close();
                        break block24;
                    }
                    object5 = object2;
                }
                Object object10 = object5;
                object = FreeType.FT_Get_Font_Format((FT_Face)((FT_Face)object10));
                long cfr_ignored_1 = 0x69F3BB072ABF2235L ^ l;
                String string = "b\u0000C\u0017b\u000bF\u0017";
                Object object11 = object;
                String string3 = "TrueType";
                int n = string3.equals(object11);
                if (stringArray != null) {
                    if (n == 0) {
                        long cfr_ignored_2 = 0x77811A99D8829AF4L ^ l;
                        throw new IOException("Font is not in TTF format, was " + (String)object);
                    }
                    int n3 = FreeType.FT_ENCODING_UNICODE;
                    Object object12 = object2;
                    n = FreeType.FT_Select_Charmap((FT_Face)((FT_Face)object12), (int)n3);
                }
                long cfr_ignored_3 = 0x2386D4606D042687L ^ l;
                String string4 = "Vv~{0j~vsptz0|x~brqo";
                String string5 = "Find unicode charmap";
                int n4 = n;
                FreeTypeUtil.method_59837((int)n4, (String)string5);
                // ** MonitorExit[var9_13] (shouldn't be in output)
                return new TrueTypeGlyphProvider(byteBuffer, (FT_Face)object2, f, f2, 0.0f, 0.0f, "");
            }
        }
        catch (Exception exception) {
            object = FreeTypeUtil.LIBRARY_LOCK;
            synchronized (object) {
                Object object13 = object2;
                if (stringArray != null) {
                    if (object13 != null) {
                        Object object14 = object2;
                        FreeType.FT_Done_Face((FT_Face)((FT_Face)object14));
                    }
                    object13 = object;
                }
                // ** MonitorExit[v7] (shouldn't be in output)
                ByteBuffer byteBuffer3 = byteBuffer;
                MemoryUtil.memFree((Buffer)byteBuffer3);
                Exception exception2 = exception;
                if (stringArray != null) {
                    if (!(exception2 instanceof IOException)) {
                        FontPathData fontPathData3 = fontPathData;
                        long cfr_ignored_4 = 0xE1D32D8580582C2L ^ l;
                        throw new IOException("Failed to load font: " + fontPathData3.getName(), exception);
                    }
                    exception2 = exception;
                }
                object = (IOException)exception2;
                throw object;
            }
        }
    }

    @Override
    public double drawWrappedText(PoseStack class_45872, String string, double d, double d2, int n, boolean bl, double d3, double d4) {
        long l = longValue ^ 0x5591B57F4979L;
        boolean bl2 = bl;
        IllegalStateExceptionUtil illegalStateExceptionUtil = this;
        String string2 = string;
        double d5 = d4;
        double d6 = d3;
        boolean bl3 = bl2;
        int n2 = n;
        double d7 = d2;
        double d8 = d;
        MutableComponent class_52502 = Component.method_43470((String)string2);
        PoseStack class_45873 = class_45872;
        IllegalStateExceptionUtil illegalStateExceptionUtil2 = illegalStateExceptionUtil;
        return illegalStateExceptionUtil2.drawWrappedText(class_45873, (FormattedText)class_52502, d8, d7, n2, bl3, d6, d5);
    }

    private static Throwable calcThrowable_10(Throwable throwable) {
        return throwable;
    }

    private static String calcString_191(byte[] byArray) {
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

    private static String calcString_192(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7D3A;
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
            IllegalStateExceptionUtil.listOfString_1[n2] = IllegalStateExceptionUtil.calcString_191(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_341(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = IllegalStateExceptionUtil.calcString_192(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_361(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_317(long l, long l2) {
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
            case 0 -> 30;
            case 1 -> 9;
            case 2 -> 53;
            case 3 -> 16;
            case 4 -> 49;
            case 5 -> 58;
            case 6 -> 33;
            case 7 -> 6;
            case 8 -> 10;
            case 9 -> 8;
            case 10 -> 41;
            case 11 -> 54;
            case 12 -> 35;
            case 13 -> 12;
            case 14 -> 63;
            case 15 -> 27;
            case 16 -> 23;
            case 17 -> 5;
            case 18 -> 62;
            case 19 -> 25;
            case 20 -> 7;
            case 21 -> 48;
            case 22 -> 37;
            case 23 -> 60;
            case 24 -> 20;
            case 25 -> 39;
            case 26 -> 18;
            case 27 -> 19;
            case 28 -> 51;
            case 29 -> 21;
            case 30 -> 24;
            case 31 -> 15;
            case 32 -> 44;
            case 33 -> 0;
            case 34 -> 3;
            case 35 -> 29;
            case 36 -> 14;
            case 37 -> 28;
            case 38 -> 52;
            case 39 -> 55;
            case 40 -> 1;
            case 41 -> 38;
            case 42 -> 2;
            case 43 -> 59;
            case 44 -> 45;
            case 45 -> 57;
            case 46 -> 17;
            case 47 -> 46;
            case 48 -> 56;
            case 49 -> 31;
            case 50 -> 40;
            case 51 -> 13;
            case 52 -> 22;
            case 53 -> 11;
            case 54 -> 32;
            case 55 -> 42;
            case 56 -> 4;
            case 57 -> 50;
            case 58 -> 26;
            case 59 -> 61;
            case 60 -> 47;
            case 61 -> 43;
            case 62 -> 34;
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
        IllegalStateExceptionUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_303() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "ln\u0013'8\rpt\u0011{\"\u0019`wZj&\u0011fr\u0000'#\u0015spZ{/\u0016gy\u0006'\u013b";
        objectArray[1] = Integer.TYPE;
        IllegalStateExceptionUtil.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = "GNg9\t1YF}vh&GJr,T";
        objectArray[3] = "\u0007y#1\u0016\u0000\fv2~w\u000e\u0007}6$";
        objectArray[4] = "`hun\u000fT|rw2\u0015@lq<#\u0011Hjtfn\u0014L\u007fv<2\u0018Ok\u007f`n\u0267";
        objectArray[5] = "\u001b\u0002W_83n\"\\P)|\u0013:OW 5{";
        objectArray[6] = "G*\u000bED;L%\u001a\n>?_$\nE\b;H";
        objectArray[7] = "\u0002x\"(k1\u0002x5tg>\u001835jg+\u001fBe41";
        objectArray[8] = Boolean.TYPE;
        IllegalStateExceptionUtil.listOfString_2[8] = "java/lang/Boolean";
        objectArray[9] = " .Y\u0006Ha<4[ZRu,7\u0010KV}*2J\u0006Sy?0\u0010Z_z+9L\u0006\u0129";
        objectArray[10] = "\u0005:?\u0004\u0002w\u00064g\u0003Eu\nu\u0019\u0004Xq";
        objectArray[11] = "G+\\o!\u0003G+K3-\f]`K--\u0019Z\u0011\u0011p}[";
        objectArray[12] = "g]\u001f&KIlR\u000ei6Q\u007fU\u0007 ";
        objectArray[13] = Void.TYPE;
        IllegalStateExceptionUtil.listOfString_2[13] = "java/lang/Void";
        objectArray[14] = "\u0017+#GiB\u0012>(GpA\u00115j\u000fwP\u001d-=\u0019`\u001b>+!\fQL\b<";
        objectArray[15] = Long.TYPE;
        IllegalStateExceptionUtil.listOfString_2[15] = "java/lang/Long";
        objectArray[16] = "4~(cz\u00177pp@-\r;]+d2\u001c,";
        objectArray[17] = "y+0\u001d~F|>;\u001dB^\u007f7#V`sc?1V`";
        objectArray[18] = "|6q}R\b`,s!H\u001cp/80L\u0014v*b}A\rzjc'I\u0011`j_'E\u0010F0\u007f?S";
        objectArray[19] = "\u0015\u001ep$<\u0019\u0010\u000b{$#\u0017\t\u0018rg~#\u001f\u0001xx)=\u000e\rta";
        objectArray[20] = "\"\u0003\u0007g\u0015U!\r_`RW-L7oW^;";
        objectArray[21] = "=Y25$\u001cH{1;|\u001b\u000fy=z\u001d\r\u0003{\u0017$&\u0014\t{c";
        objectArray[22] = "/k;X[\u001b*$\u0004W\u0005\u00071Y9K\u0010\u0013(";
        objectArray[23] = "N+Icy?K>Bcf1R-K ;\u0005D4A?l\u001dU0B";
        objectArray[24] = "\u001d\u0010\u0014E>\u0010\u001e\u001eLfe\u0018\u0011\u0014\u0010";
        objectArray[25] = "v0\u0018^8Fs%\u0013^!Ep.Q\u0016&T|6\u0006\u00001\u001f_\u0016 65R|";
        objectArray[26] = "=\u0000r\nQ'!\u001apVK31\u0019;GO;7\u001ca\nJ?\"\u001e;VF<6\u0017g\n\u024e";
        objectArray[27] = "j\u0019a&#Rc\u0017bo`_e\u0017vm}Y'\u0006`i:[f\u0004a&\u001aXq\u0002yz+h}\u001f`";
        objectArray[28] = "}8\u001f\u00046-}8\bX:\"gs\bF:7`\u0002R\u0018ow7>\u0007K(7LdY\u001eo";
        objectArray[29] = "& \u000fwM\u001e& \u0018+A\u0011<k\u00185A\u0004;\u001aHn\u0017";
        objectArray[30] = "=\u001ap9m?#\u0012jv\u000f#$\u000f";
        objectArray[31] = "LvP' #R~Jh]3R";
        objectArray[32] = Float.TYPE;
        IllegalStateExceptionUtil.listOfString_2[32] = "java/lang/Float";
        objectArray[33] = "c\u000f\u000e\u0019&ac\u000f\u0019E*nyD\u0019[*{~5I\u000e{";
        objectArray[34] = "bPjvp\u0014bP}*|\u001bx\u001b}4|\u000e\u007fj,a+M";
        objectArray[35] = "-L\u00124CC-L\u0005hOL7\u0007\u0005vOY0vU+\u001e";
        objectArray[36] = "bQgk17bQp7=8x\u001ap)=-\u007fk\"ujn";
        objectArray[37] = "ad>ogI}~<3}]m}w\"yUkx-otLg8\u001e-z^oz*";
        objectArray[38] = "d%\u0007Q/)d%\u0010\r#&~n\u0010\u0013#3y\u001fGJzw";
        objectArray[39] = "FH\u001c%s1FH\u000by\u007f>\\\u0003\u000bg\u007f+[r]8*`";
        objectArray[40] = Double.TYPE;
        IllegalStateExceptionUtil.listOfString_2[40] = "java/lang/Double";
        objectArray[41] = "\"0\f7o?\"0\u001bkc08{\u001buc%?\nJ,4g";
        objectArray[42] = "\tX|\u0003f3\tXk_j<\u0013\u0013kAj)\u0014b=\u001f>j";
        objectArray[43] = "0zh{q\u00020z\u007f'}\r*1\u007f9}\u0018-@/f.";
        objectArray[44] = "\u0018\u0013\u0005\u0005i7\u0018\u0013\u0012Ye8\u0002X\u0012Ge-\u0005)D\u001f<o";
        objectArray[45] = "Z\n~'N\u0010D\u0002dh)\u0011U\u0019i2\u000f\u0017";
        objectArray[46] = "\nyPp\u001f\u000b\u0016cR,\u0005\u001f\u0006`\u0019=\u0002\f\u0000%D;\u0019\n\fePp>\u001b\u0011\u007f^0\n";
        objectArray[47] = "\u0014\u001dc\u0018IAa=h\u0017X\u000e\u001c%{\u0010QGt";
        objectArray[48] = "\u0006S%0\\)\u0003O&3%\u01308\u00105bY*U_):D\u0013";
        objectArray[49] = "PJ\u0019\u001a+t[A]\u0012W\u0002ete\u000e(\u001b|NF\u0004-=nmJ\b:LPC[\f-q\\A\u0013\u0012W&W\u0013O\r&!ZAAc>,ALY^2.\tR#\bjuP\u001cARj.\b#X_<2\u0000\u001d\\\u0002&L";
        objectArray[50] = "\u0007|B$1\\\u001cvD#\fR\u0005+J-[\u0000U\u007f\u0017q\f_^*K|lDT,L";
        objectArray[51] = "\"j5$\u000bp\"!qdez =v9e ug0k\u0000-(>pT";
        objectArray[52] = "j p-;O\u007fj&zD\u001a\u0001b!?8_qbw\":6186>-F1n+<D";
        objectArray[53] = "aFq\u0010d(b\u0013tA[!1\u0002k\u001b7\u0013eA1C[t6\u0003w\u0015+t`\u001eu| x7\u00002B$%-~";
        objectArray[54] = "}\u0004q8\u0011ur\nvohu}\u0017Se\u0010nl3ny\u0005zuh-aYo)\u0005b}\u0001r\u0010\u0006-=\tui\u0013il\f\u0013~\bkeRhz\u0016qnh";
        objectArray[55] = "\f5+Id|\u001b06\u000e\u000et\u00040!\u001e\u000e.QjgLk#\f3's";
        objectArray[56] = "Bc1\u0000|JIhu\b\u0000<w]P\u0014d\u001f@v\\2`\u001bQob\u0001\u0000\u0012Rgp\u000bn\u000fRsdy{N@t2G\u007f\u0013Z\npEk\f\u00124t\u0018qr";
        objectArray[57] = "hnE.n|2u\u000e%Ugcj\u0014/9U0.Juh\u0002>|\t4<r>*\u00146U2dk\b!%22v\nH3z?pO6iat{t";
        objectArray[58] = "3\u0015\u0004u\u001e\b;^\f1.\u0016+H\f`R\u0010-%\btK\u0014%DJ7O\u001cW";
        objectArray[59] = "\u0019$\u0001ZwaC$Z\u0002Hl\u001fe8Z({\u001dc\u0005V*3\u0003\u0019";
        objectArray[60] = "&.\u0017\b.\u0004#2\u0014\u000bWSa/\f\u000f,>\"1\u0005\u0019l[#m\u0005\u000fW\u0003z1Z\n(\u000ef6\u000ek";
        objectArray[61] = "by|F3u8mxHC-hl~\u0011/\u001f<-%OC0k`{M{%iiev";
        objectArray[62] = "\u001blm\u0017a6\u0014o,,\u00feYKj-@95H?(\u0011";
        objectArray[63] = "4(63 R?#r;\\$\u0001\u0016@-:\u0007\n\u000fe!1j=8a1.\u0004 8u%\\\u0011a*rsb\u0015<0\f";
        objectArray[64] = "1,\u001aw\u0012a>/[L\u0223\u000e'.K2L0#sQ";
        objectArray[65] = "5~}\u0011\u000b\u0016:}<*\u00a9yiqz\u0017S\u001cd,#Wl";
        objectArray[66] = "]SUT|\bXOVW\u0005]\u000eSa^`_c\u001fMJy[\u0013\u001f\u001bW{2";
        objectArray[67] = "K`,N f\u0010?qK_\u023f*?\u007f\n#sZ?)\u0017!\u001a\u001aeh\u000b6j\u001a3u\t_";
        objectArray[68] = "Q6%[V_Rc \niV\u0001r?P\u0005dW6o\u0007Q3\u0011jbF\u0018P\u00000aMiHPe!\u000eWL\r\u007f_";
        objectArray[69] = "U]ENW\fQC_Em\u001c_ZGEmF\n\u0000\u0001\u0017\bKWYA(";
        objectArray[70] = "L[GP\bpVGUE1rBJML]@\u0015\u000e\u0015\u00171s\u001fDQ\u001bN{TL\u0015+UeJ\u000bLJ[tE\t-\u001a\u0000*\u0012\tH\u0017]sR6";
        objectArray[71] = "\r\\g\u0013q]\u001d\u0003#\u0014\u0000\u03fdrP9\u001d?G\r]%\u001ak&";
        objectArray[72] = "v\u0006kX,\u0016y\u0005*c$\u0014gv6\u000579vY>\u00037y`\u0001#\u001f,\u0015 ]:YK";
        objectArray[73] = "C\u0018rsf\u0003L\u001b3Hhl\u0012Lx:pWO[tt\u0001PD\u0016:9:\rS\u001atH";
        objectArray[74] = "r4\u0006`\u001f[}7G[\u01414\"h_d\u0019K/tX0";
        objectArray[75] = "rt \u001d\u0003Jhh2\b:Fu~1\u000b:\u001c $wY_\u0011}}7f";
        objectArray[76] = "\u000e0i\u0003G\f\u0005;-\u000b;z;\u000e\u001c\u0017Gc)>5\u0006lz\u0000#6\u0013G4\u0007 >\u0001IZ\u001a *\u0015;\u0004\r$/\u0013K\u0004[9-z";
        objectArray[77] = "\u001ePg4X;CGkz)iNV\f;QxXW,=Dl\"\u0006=v[q\u0019[*z\u0015\u0000\u0013\u000bj{\u0016e\u001eV3;)";
        objectArray[78] = "?u'\u0002\u0012Ra|?\u000epMmx-\u000e\u001c\u007f=:tUK(id5\u0006\n\u0015ef}\u0018p";
        objectArray[79] = "\u001a=9<N\u001c\u0014,6>/\u001a\u0010O8sJ@\u001f.6bEB~";
        objectArray[80] = "\u00147>aT\u0010J>&m6\u000fF:4mZ=\u0016wd1\tjPz?t\u000fTT'%\n\u0006\u0000V:=z\u0006VK8T;\u0007W\u0016y16Z\u000eVF";
        objectArray[81] = "@\"\u000b\u001eDF\bhYB$Z\u0014)\u001b\u001a^M?7\u0000=YD\u001dP\\\u0018DRB5]DDDyj\u0005\u001bV\u001b\u001ckY\u001b@ ";
        objectArray[82] = "b]-#\u0013\")Dx=)\u0438XVvbCf>C!bV]";
        objectArray[83] = "e=/\rTNr82J>H`;:PUun>8KSW\t$b\\@\u00147 ?F>F4f7\b\\\u001c4=o7";
        objectArray[84] = "oJ4\bDS$Sa\u0016~\u0208UAoI\u0014\u00173T8I\u0001,d\u0000cIAIi]:\t~";
        objectArray[85] = "uE\u001abC:zF[YH/q\u0004\u007f#M-`\u0016L\u0005I%d{Y'\u0014+$\u0018\u001d%Hd\u0018\u0001@fMi}F\u00197\u001aUcBR%C9#\u001eKc$.!\t\\>Hn}\u0010\u001aY_is\u0005\u0019g[4i{\u001d;Gjy\u0004\u0010'@>\u0018\u0000\u0019+X2t@E2\u001eUcBR%C9#\u001eKc$.!\t\\>Hn}\u0010\u001aY";
        objectArray[86] = "A73Q}%N4rj\u016dJ\u0012u{\tcp\u0017ix\n";
        objectArray[87] = "\u001a\u0010{\fQ/XS\u007f\u0004#(\t\u001dbo\u0019-\u0004\u001f%\n\u0018q\u0004\t\u001e";
        objectArray[88] = "\u001d1\t~[^\u000b4\u0019t1Q\u001f:5v\\Yr?\u0012=\n\t\u000b#J}\b4CnF1\u000eQN3\u001fq1";
        objectArray[89] = "]\t\u0000^Z,]\u0017J\f3;K\u0005X\u0007_\t\u001aB\u0004_\u000b^\u0016\u0013E\u001cZ.\u0016EX\u001e3\"\u0018\u0016\t\u001eMgY\u0018Y`";
        objectArray[90] = "p\u0013\u001e\u000eO\f\u007f\u0010_5\u052ec`\u001cANN_x_\u001eY";
        objectArray[91] = ";^z\u0004\r*4];?\u02d6E0PxO\u0004$0\u001b<\u000f";
        objectArray[92] = "M'M{+XZ\"P<A@],W\"\u0019FZ%<-#J\u001b/_:&W\\E";
        objectArray[93] = "\u001fy]PV*]:YX$+\b\u007f~^T7a9ZP\u001b*\u001e4FWOK";
        objectArray[94] = "\u0006\u000eh-\r\u0014\\\u001al#}G\u0000\nnq*\u0010^X0\u001d@\u0011\u001b\u000b5qCD\u001eZ";
        objectArray[95] = "EL?&k0JO~\u001d\u0537_K\u001fof58Q\u0003}s";
        objectArray[96] = "]ZDE9eRY\u0005~?qz\u0019\u001f\u001a2kV\u000b~C<i\u000f\u0005\u0001N n[d";
        objectArray[97] = "\u001f;c\rfc\u00108\"6\u0170\f\t92H82\rd(";
        objectArray[98] = "K<Jh\u0019eD?\u000bS\u039e\n\u001b:\n?Af\u0018o\u000fn~";
        objectArray[99] = "h\u0003!\u0011\u0012\rp@~\u0006tTxN$\r\u0018f(\u000bxQL1(\n>\u0006K]+_;WtLq\u000f5\u001b\u0017]+\f>j\u000f\r~L}T\u000bPd2?V\u001fO,\f;\u000b\u00051n\u000e/\u0014M\u000fjS5jISv\r%\u0015DOqYD[E\f(\r!V\u0018Uh2";
        objectArray[100] = "\t\u0010\ta_\f\u0006\u0013HZ\u0396cYLPeY\u001cTPW1";
        objectArray[101] = "N_B{\u0007\u0011ET\u0006s{g{a5D0nkw>M,taw3E7d'MDi\u0005\u0010\u0019I\u0019s";
        objectArray[102] = "||NS\n\t\"uV_h\u001d\"`@T?Nz1\u0014\u0003hI mV\u0003\rH|m@";
        objectArray[103] = "}qMO3w/eOSW}rr]k:|xfKZ:\u0007q{HWm|ueR\\Wmq+]_&j|yS1";
        objectArray[104] = "J\u0017z\u000fwnIB\u007f^Hg\u001aS`\u0004$UN\u0010:SHx\u0017\u0010i_-?NA>c3>\u001cQ9]7c\u0006/dS:~GPl\u00182:w";
        objectArray[105] = "^iV\u0016v\u000fQj\u0017-\u0506`\u000eo\u0016A.\f\r:\u0013\u0010";
        objectArray[106] = "O\u0003k%C\u0006@\u0000*\u001e\u0207i\u001cA#}]S\u0019] ~$\f[]kqY\rIL/\u001eA\u0010B\u0007>c@\u0002SCQx\u0014QRS0x_\u0015\u0012=";
        objectArray[107] = "7?:;\b\u00137i'9a\u000e~(.#\u001ac=6'5Z\u0006<j'#a^e6x&\u001eSy1,G";
        objectArray[108] = "\u0007?\u001d.f-\u000ft\u0015jV5\r\u000fU16 XjTm66ck_ *b\u001cc\u0014(nR";
        objectArray[109] = "\u001e\u0017};\u0019\u0000\u0006T\",\u007fY\u000eZx'\u0013k^\u001f${D<^\u001eb,@P]Kg}\u007f\f\t[d)\u000f\f_Ff@\u0004\u0000\bX!~\u0000]\u0012&c|\u0014BZ\u0018g!\u000e<\u0018\u001as>F\u0002\u001cGi@B^\u0000\u0019y?OB\u0007M\u0018qN\u0001^\u0019}|\u0013X\u001e&";
        objectArray[110] = "\u000fXIe\u0004M\u001eZCb9\u0010\u001c#\u0014o[E\u0007\u001eN{_K";
        Object[] objectArray2 = objectArray;
        objectArray[111] = "\u001d\u0018dI4k\u0000\u0018p]Fn\u0007\f`N+\u0005\u0014\u0001q]<8\u0018\u00039CFe\u0004\fr@(x\u0004\u0018f2";
    }

    private static Class calcClass_279(long l, long l2) {
        Class<?> clazz = null;
        int n = IllegalStateExceptionUtil.calcInt_317(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IllegalStateExceptionUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_837(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_838(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_839(long l, long l2) {
        int n = IllegalStateExceptionUtil.calcInt_317(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = IllegalStateExceptionUtil.calcClass_279(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IllegalStateExceptionUtil.calcClass_279(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IllegalStateExceptionUtil.calcField_837(clazz3, string2, clazz2)) != null) {
                    IllegalStateExceptionUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IllegalStateExceptionUtil.calcField_838(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IllegalStateExceptionUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IllegalStateExceptionUtil.calcClass_279(260950708157097L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_837(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_838(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_839(long l, long l2) {
        int n = IllegalStateExceptionUtil.calcInt_317(l, l2);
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
                clazz3 = IllegalStateExceptionUtil.calcClass_279(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IllegalStateExceptionUtil.calcClass_279(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IllegalStateExceptionUtil.calcMethod_837(clazz, string, clazz2, n2, classArray2)) != null) {
                        IllegalStateExceptionUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IllegalStateExceptionUtil.calcClass_279(260950708157097L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IllegalStateExceptionUtil.calcMethod_838(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IllegalStateExceptionUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IllegalStateExceptionUtil.calcClass_279(260950708157097L, 0L);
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

    private static MethodHandle calcMethodHandle_279(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'I' || c == 'X' || c == '\u00e3' || c == 'n') {
                field = IllegalStateExceptionUtil.calcField_839(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'I' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'X' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IllegalStateExceptionUtil.calcMethod_839(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'A' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_342(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IllegalStateExceptionUtil.calcMethodHandle_279(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_362(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IllegalStateExceptionUtil.class, "calcObject_341", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(IllegalStateExceptionUtil.class, "calcObject_342", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

