/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphMetrics;
import java.awt.font.GlyphVector;
import java.awt.geom.RectangularShape;
import java.awt.image.BufferedImage;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import com.mojang.blaze3d.textures.GpuSampler;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Style;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.StringSplitter;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import org.rusherhack.client.CipherUtil6;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.render.IMixinGuiGraphics;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.impl.CustomFont;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.BufferedImageObjectsData;
import org.rusherhack.client.impl.render.FontPathData;
import org.rusherhack.client.impl.render.ListObjectsData;
import org.rusherhack.client.impl.render.ListObjectsData2;
import org.rusherhack.client.impl.render.ObjectsData;
import org.rusherhack.client.impl.render.ObjectsData2;
import org.rusherhack.client.impl.render.ObjectsData3;
import org.rusherhack.client.impl.render.ObjectsStringsData2;
import org.rusherhack.client.impl.render.ScreenRectangleRenderPipelineData;
import org.rusherhack.client.impl.render.ScreenRectangleTextureSetupData2;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class IllegalStateExceptionUtil2
implements IFontRenderer {
    private final CipherUtil6 cipherUtil6;
    private int intValue;
    private GuiGraphics GuiGraphics;
    private boolean boolValue;
    private final Map<Integer, Font> map;
    private final StringSplitter StringSplitter;
    private Font font;
    private static final int CONST_843;
    private double doubleValue;
    private int intValue_1;
    private static final int CONST_846;
    private double doubleValue_1;
    private static final int CONST_848;
    private int intValue_2;
    private static final int intValue_3 = 1;
    private static final float CONST_850 = 0.5f;
    private final Map<ObjectsStringsData2, Double> map_1;
    private int intValue_4;
    private boolean boolValue_1;
    private static final double doubleValue_2 = 0.7777777777777778;
    private static final int CONST_854;
    private static final int CONST_855;
    private FontPathData fontPathData;
    private static final int CONST_857;
    private static final int intValue_5 = 0;
    private int intValue_6;
    private int intValue_7;
    public static final IllegalStateExceptionUtil2 CONST_860;
    private final Map<ObjectsStringsData2, ObjectsData> map_2;
    private final Map<ObjectsStringsData2, BufferedImageObjectsData> map_3;
    private static String[] listOfString;
    private static final long longValue;
    private static final String[] listOfString_1;
    private static final String[] listOfString_2;
    private static final Map map_4;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_5;
    private static final Object[] listOfObject;
    private static final String[] listOfString_3;

    @Override
    public void setDefaultShadowState(boolean bl) {
        long l = longValue ^ 0x33C1337A9AA0L;
        boolean bl2 = bl;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = this;
        illegalStateExceptionUtil2.boolValue = bl2;
    }

    private NativeImage getclass_1011() {
        block3: {
            DynamicTexture BundleSelectedItemSpecialRenderer;
            block2: {
                long l = longValue ^ 0x1B07CB96B0BL;
                String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
                BundleSelectedItemSpecialRenderer = this.cipherUtil6.getclass_1043();
                if (stringArray == null) break block2;
                if (BundleSelectedItemSpecialRenderer == null) break block3;
                BundleSelectedItemSpecialRenderer = this.cipherUtil6.getclass_1043();
            }
            return BundleSelectedItemSpecialRenderer.method_4525();
        }
        return null;
    }

    private void doVoid_310() {
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2;
        long l;
        block6: {
            block7: {
                block5: {
                    String[] stringArray;
                    block4: {
                        l = longValue ^ 0x2825FF0B89EEL;
                        stringArray = IllegalStateExceptionUtil2.getStringArray_6();
                        illegalStateExceptionUtil2 = this;
                        if (stringArray == null) break block4;
                        if (!illegalStateExceptionUtil2.isBuilding()) break block5;
                        illegalStateExceptionUtil2 = this;
                    }
                    if (stringArray == null) break block6;
                    if (illegalStateExceptionUtil2.GuiGraphics != null) break block7;
                }
                long cfr_ignored_0 = 0x40481C4CAA920390L ^ l;
                throw new IllegalStateException("Font renderer is not building");
            }
            illegalStateExceptionUtil2 = this;
        }
        if (illegalStateExceptionUtil2.font == null) {
            long cfr_ignored_1 = 0x30CC12AFBF9B6215L ^ l;
            throw new IllegalStateException("No font has been selected");
        }
    }

    @Override
    public double getFontHeight() {
        long l = longValue ^ 0x5E2BD1F3E9F5L;
        return this.doubleValue;
    }

    private double calcDouble_1(int n, Style object) {
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2;
        long l = longValue ^ 0x7F6E62714C68L;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        int n2 = n;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil22 = illegalStateExceptionUtil2 = this;
        if (stringArray != null) {
            if (illegalStateExceptionUtil22.font == null) {
                return 0.0;
            }
            illegalStateExceptionUtil22 = illegalStateExceptionUtil2;
        }
        IllegalStateExceptionUtil2 illegalStateExceptionUtil23 = illegalStateExceptionUtil2;
        ObjectsStringsData2 objectsStringsData2 = illegalStateExceptionUtil23.calcObjectsStringsData2(n2, illegalStateExceptionUtil23.calcInt_323((Style)object));
        Object object2 = object = illegalStateExceptionUtil22.map_2.get(objectsStringsData2);
        if (stringArray != null) {
            if (object2 != null) {
                return ((ObjectsData)object).getDouble_14();
            }
            object2 = illegalStateExceptionUtil2.map_1.computeIfAbsent(objectsStringsData2, illegalStateExceptionUtil2::calcDouble_2);
        }
        return (Double)object2;
    }

    private int calcInt_323(Style class_25832) {
        long l = longValue ^ 0x5F5F04C7B512L;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = this;
        int n = 2 & 5;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        int n2 = class_25832.method_10984();
        if (stringArray != null) {
            if (n2 != 0) {
                n |= 2 ^ 3;
            }
            n2 = class_25832.method_10966();
        }
        if (stringArray != null) {
            if (n2 != 0) {
                n |= 2;
            }
            n2 = n;
        }
        return n2;
    }

    private boolean isEnabled_476() {
        int n;
        long l = longValue ^ 0xCEC6E671B85L;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = this;
        int n2 = illegalStateExceptionUtil2.intValue_6;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        block0: while (true) {
            if (n2 <= 0) {
                long cfr_ignored_0 = 0x31C6307FAC5EEA77L ^ l;
                n = 512;
            } else {
                n = n2 * 2;
            }
            do {
                int n3 = n2 = n;
                if (stringArray != null) {
                    long cfr_ignored_1 = 0x342F246FBED2A228L ^ l;
                    if (n3 > 4096) {
                        return 3 >> 2;
                    }
                    n3 = illegalStateExceptionUtil2.calcBool_20(n2) ? 1 : 0;
                }
                if (n3 == 0) continue block0;
                n = 3 >> 1;
            } while (stringArray == null);
            break;
        }
        return n != 0;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        IllegalStateExceptionUtil2.longValue = VectorUtil.calcUtil3_2(5875590621362200850L, -7811960055769568519L, MethodHandles.lookup().lookupClass()).calcLong_10(193816786767510L);
                        var20 = IllegalStateExceptionUtil2.longValue ^ 41315042405059L;
                        IllegalStateExceptionUtil2.listOfObject = new Object[272];
                        IllegalStateExceptionUtil2.listOfString_3 = new String[272];
                        IllegalStateExceptionUtil2.doVoid_315();
                        IllegalStateExceptionUtil2.map_4 = new HashMap<K, V>(13);
                        IllegalStateExceptionUtil2.setStringArray_6(new String[5]);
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
                        var18_3 = new String[4];
                        var16_4 = 0;
                        var15_5 = "\u0015LGg\u00d3\u00a4h\u00f6/&\u008c\u001c\u00d3w{\r\u00c3\u00c3\u00b9T\u00a03&\u0082\u00c5\u00b4\u00fd\u0095Xa\u0098=\u0011#q\u001e\u0016\u00de\u00a3\u00b80\u00bf\u009cc\u00d3I\u00a5\u00f2\u0010~*\u00ab\u00ec\u0093\u00ef\u00bbX\u00f2^\u00cb\u00e2\u00d9\u00bcz\u00c6\u00ecRb\u0082h\u0017\u0089GV\u00e4$#\u00ff\u001c\u00e6\u00aa\u0012V\u00c0\u00f8b\u00a8\u00af\u00b0";
                        var17_6 = "\u0015LGg\u00d3\u00a4h\u00f6/&\u008c\u001c\u00d3w{\r\u00c3\u00c3\u00b9T\u00a03&\u0082\u00c5\u00b4\u00fd\u0095Xa\u0098=\u0011#q\u001e\u0016\u00de\u00a3\u00b80\u00bf\u009cc\u00d3I\u00a5\u00f2\u0010~*\u00ab\u00ec\u0093\u00ef\u00bbX\u00f2^\u00cb\u00e2\u00d9\u00bcz\u00c6\u00ecRb\u0082h\u0017\u0089GV\u00e4$#\u00ff\u001c\u00e6\u00aa\u0012V\u00c0\u00f8b\u00a8\u00af\u00b0".length();
                        var14_7 = 40;
                        var13_8 = -1;
lbl24:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = IllegalStateExceptionUtil2.calcString_197(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00d9\u00bf\u00a3\u007f\u00b3\u00d0\u0097\u00af\u00ccKe\u00e6\u00cc\u00b3\u00b9\u00bd\u00bc\u00d7\u0087\u00d3`\u00dc\u008b\u00a88X\u00ee\u00a2\u001eZ\u008d\u0094\u00a2h\u000f\u001fn#\u00d7Y\u001e\u00cd\u008d\u0082R\u00c9\u00d8(\u00bc!!$\u00f4%M\u0095\u00f2\u00dd\u00a0!B~\u00969i\u00ac\u0010\\3\u00c3\u00e0;\u0082\u0081\u0011\u00e0r=\u009e\u00008";
                            var17_6 = "\u00d9\u00bf\u00a3\u007f\u00b3\u00d0\u0097\u00af\u00ccKe\u00e6\u00cc\u00b3\u00b9\u00bd\u00bc\u00d7\u0087\u00d3`\u00dc\u008b\u00a88X\u00ee\u00a2\u001eZ\u008d\u0094\u00a2h\u000f\u001fn#\u00d7Y\u001e\u00cd\u008d\u0082R\u00c9\u00d8(\u00bc!!$\u00f4%M\u0095\u00f2\u00dd\u00a0!B~\u00969i\u00ac\u0010\\3\u00c3\u00e0;\u0082\u0081\u0011\u00e0r=\u009e\u00008".length();
                            var14_7 = 24;
                            var13_8 = -1;
lbl38:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = IllegalStateExceptionUtil2.calcString_197(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11_1.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                IllegalStateExceptionUtil2.listOfString_1 = var18_3;
                IllegalStateExceptionUtil2.listOfString_2 = new String[4];
                IllegalStateExceptionUtil2.map_5 = new HashMap<K, V>(13);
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
                var6_12 = new long[25];
                var3_13 = 0;
                var4_14 = "\u00b1\u009cr~%u\u00f5\u001bi\u009a\rC\u00859\u0083\u00e9\u00f5\u00aa\u00f0\u00e9]\u000b\u00c9\u00b3\u00b2c9I\u00f9\u0094k\u00c9x\"o-\u008a\u0088\u00d47i0\u00d4\u00f8\u00f9\u00c0m\u0091\u00e0\u00ce\u00d0o\u008c\u00c5\u00de\u0005\u00a6\u00f8\u00f4\u00df\u0089\u00f4fN\u00e9\u0018-\u00e7\u00daT\u00cfu\u009e\u00d2\u00cd\u00b5\u00d2W\u00b7\u00c3_\u00ad\u008c\u00b3\u00e0vg\"\u000eG\u00c4-\u00cd\u00ec3\u00e7\u00a9\u00dc\u0094\u009b\u0084sIdN\u0019x\u00aa|\u0087\u00e9\u0092T\u0005[)\u000fp\u00b9,\u0098b\u0007\u0083\u008bP\u00b9\u0098\u00ce\u009e\u008d\u00c0\u0093\u008c\u00c7p\u0000\u00f5$\"\u00c8\u00ee0\u0010\u0018\u00b6\u00fb\u00d6Y\u0013\u00dcR\u001c['W\u00c1O#\u008bL\u00b3\u00cf\u00d0\u00a2\u00de\u00ab\u00e4\u00a3\u00f9\u00f8\u00af\u0080\u0010\u00db\u00ca\u00eaL\u00c1S\u0097~|m";
                var5_15 = "\u00b1\u009cr~%u\u00f5\u001bi\u009a\rC\u00859\u0083\u00e9\u00f5\u00aa\u00f0\u00e9]\u000b\u00c9\u00b3\u00b2c9I\u00f9\u0094k\u00c9x\"o-\u008a\u0088\u00d47i0\u00d4\u00f8\u00f9\u00c0m\u0091\u00e0\u00ce\u00d0o\u008c\u00c5\u00de\u0005\u00a6\u00f8\u00f4\u00df\u0089\u00f4fN\u00e9\u0018-\u00e7\u00daT\u00cfu\u009e\u00d2\u00cd\u00b5\u00d2W\u00b7\u00c3_\u00ad\u008c\u00b3\u00e0vg\"\u000eG\u00c4-\u00cd\u00ec3\u00e7\u00a9\u00dc\u0094\u009b\u0084sIdN\u0019x\u00aa|\u0087\u00e9\u0092T\u0005[)\u000fp\u00b9,\u0098b\u0007\u0083\u008bP\u00b9\u0098\u00ce\u009e\u008d\u00c0\u0093\u008c\u00c7p\u0000\u00f5$\"\u00c8\u00ee0\u0010\u0018\u00b6\u00fb\u00d6Y\u0013\u00dcR\u001c['W\u00c1O#\u008bL\u00b3\u00cf\u00d0\u00a2\u00de\u00ab\u00e4\u00a3\u00f9\u00f8\u00af\u0080\u0010\u00db\u00ca\u00eaL\u00c1S\u0097~|m".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl82:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00ff?FG8@\u0099w\u00a8+\u00e1\u00b7\u00af\u00ca\u00cd\u00e4";
                    var5_15 = "\u00ff?FG8@\u0099w\u00a8+\u00e1\u00b7\u00af\u00ca\u00cd\u00e4".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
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
lbl108:
                // 1 sources

                ** continue;
            }
        }
        IllegalStateExceptionUtil2.listOfLong = var6_12;
        IllegalStateExceptionUtil2.listOfInteger = new Integer[25];
        var20 ^ 781609520998317401L;
        IllegalStateExceptionUtil2.CONST_843 = 8;
        var20 ^ 1968279377654341072L;
        IllegalStateExceptionUtil2.CONST_857 = 63;
        var20 ^ 8556816311166530780L;
        IllegalStateExceptionUtil2.CONST_848 = 4096;
        var20 ^ 8507058781755687105L;
        IllegalStateExceptionUtil2.CONST_846 = 512;
        var20 ^ 8928004857632849062L;
        IllegalStateExceptionUtil2.CONST_855 = 4;
        var20 ^ 6161391832282290439L;
        IllegalStateExceptionUtil2.CONST_854 = 2;
        IllegalStateExceptionUtil2.CONST_860 = new IllegalStateExceptionUtil2();
        IllegalStateExceptionUtil2.listOfString_3[2] = "java/lang/Void";
        IllegalStateExceptionUtil2.listOfString_3[4] = "java/lang/Boolean";
        IllegalStateExceptionUtil2.listOfString_3[15] = "java/lang/Double";
        IllegalStateExceptionUtil2.listOfString_3[19] = "java/lang/Integer";
        IllegalStateExceptionUtil2.listOfString_3[23] = "java/lang/Float";
    }

    private Font calcFont(int n2) {
        long l = longValue ^ 0x3B70D4ADF5BCL;
        int n3 = n2;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = this;
        return illegalStateExceptionUtil2.map.computeIfAbsent(n3, n -> {
            int n2;
            IllegalStateExceptionUtil2 illegalStateExceptionUtil2;
            block6: {
                int n3;
                block5: {
                    long l = longValue ^ 0x221447097348L;
                    illegalStateExceptionUtil2 = this;
                    n2 = 3 >> 2;
                    String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
                    n3 = n & 5 >> 2;
                    if (stringArray != null) {
                        if (n3 != 0) {
                            n2 |= 3 & 5;
                        }
                        n3 = n & 2;
                    }
                    if (stringArray == null) break block5;
                    if (n3 == 0) break block6;
                    n3 = n2 | 2;
                }
                n2 = n3;
            }
            return illegalStateExceptionUtil2.font.deriveFont(n2, (float)((double)illegalStateExceptionUtil2.intValue / 2.0 * 4.0));
        });
    }

    private double calcDouble_2(ObjectsStringsData2 object) {
        Object object2;
        long l = longValue ^ 0x3677387CAAE1L;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = object2;
        object2 = object;
        object = illegalStateExceptionUtil2;
        String string = new String(Character.toChars(((ObjectsStringsData2)object2).getInt_37()));
        object2 = super.calcFont(((ObjectsStringsData2)object2).getInt_36());
        boolean bl = 3 >> 1;
        FontRenderContext fontRenderContext = new FontRenderContext(null, bl, bl);
        return ((Font)object2).createGlyphVector(fontRenderContext, string).getGlyphMetrics(3 ^ 3).getAdvanceX() / 4.0f;
    }

    private List<ObjectsData2> calcList(List<ObjectsData2> object) {
        long l = longValue ^ 0x12664BB290C6L;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = iterator;
        Iterator iterator = object;
        object = illegalStateExceptionUtil2;
        ArrayList<ObjectsData2> arrayList = new ArrayList<ObjectsData2>(iterator.size());
        double d = Math.toRadians(((Integer)CustomFont.CONST_1194.getValue()).intValue());
        double d2 = ((Float)CustomFont.CONST_1209.getValue()).floatValue();
        double d3 = Math.cos(d) * d2;
        d = Math.sin(d) * d2;
        int n = (Integer)CustomFont.CONST_1208.getValue();
        Iterator iterator2 = iterator = iterator.iterator();
        while (iterator2.hasNext()) {
            ObjectsData2 objectsData2 = (ObjectsData2)iterator.next();
            iterator2 = iterator;
            long cfr_ignored_0 = 0x49A1FF49BD2EF736L ^ l;
            int n2 = objectsData2.getInt_48() >>> 24;
            long cfr_ignored_1 = 0x19CD8F943FAF36FCL ^ l;
            n2 = n * n2 / 255;
            long cfr_ignored_2 = 0x49A1FF49BD2EF736L ^ l;
            arrayList.add(new ObjectsData2(objectsData2.getObjectsData(), objectsData2.getDouble_16() + d3, objectsData2.getDouble_17() + d, n2 << 24));
        }
        return arrayList;
    }

    @Override
    public boolean isBuilding() {
        long l = longValue ^ 0x33F865278F89L;
        return this.boolValue_1;
    }

    private int calcInt_324(int n, Style object) {
        long l = longValue ^ 0x153A9C1C6195L;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = illegalStateExceptionUtil22;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil22 = object;
        object = illegalStateExceptionUtil2;
        if ((illegalStateExceptionUtil22 = illegalStateExceptionUtil22.method_10973()) == null) {
            return n;
        }
        long cfr_ignored_0 = 0x10CC83777251F99DL ^ l;
        return n & 0xFF000000 | illegalStateExceptionUtil22.method_27716();
    }

    private /* synthetic */ boolean lambda$collectGlyphRuns$3(double[] dArray, double d, List list, double d2, int n, int n2, Style class_25832, int n3) {
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2;
        String[] stringArray;
        block6: {
            int n4;
            block5: {
                long l = longValue ^ 0x36E25CA2C206L;
                stringArray = IllegalStateExceptionUtil2.getStringArray_6();
                int n5 = n2;
                illegalStateExceptionUtil2 = this;
                n4 = n3;
                long cfr_ignored_0 = 0x50EB59C7F9BD9C2EL ^ l;
                int n6 = 10;
                if (stringArray == null) break block5;
                if (n4 != n6) break block6;
                n4 = 3 >> 1;
                dArray[3 >> 2] = d;
                n6 = 1;
            }
            return n4 != 0;
        }
        ObjectsData objectsData = illegalStateExceptionUtil2.calcObjectsData(n3, class_25832);
        int n7 = objectsData.isEnabled_514();
        if (stringArray != null) {
            if (n7 != 0) {
                list.add(new ObjectsData2(objectsData, dArray[2 & 5], d2 + illegalStateExceptionUtil2.doubleValue_1, illegalStateExceptionUtil2.calcInt_324(n, class_25832)));
            }
            int n8 = 2 & 5;
            dArray[n8] = dArray[n8] + objectsData.getDouble_14();
            n7 = 5 >> 2;
        }
        return n7 != 0;
    }

    private void doVoid_311() {
        block3: {
            DynamicTexture BundleSelectedItemSpecialRenderer;
            block2: {
                long l = longValue ^ 0x4C40EE332DADL;
                String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
                BundleSelectedItemSpecialRenderer = this.cipherUtil6.getclass_1043();
                if (stringArray == null) break block2;
                if (BundleSelectedItemSpecialRenderer == null) break block3;
                BundleSelectedItemSpecialRenderer = this.cipherUtil6.getclass_1043();
            }
            BundleSelectedItemSpecialRenderer.method_4524();
        }
    }

    private void doVoid_312() {
        int n;
        long l = longValue ^ 0x7C262904A824L;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = this;
        long cfr_ignored_0 = 0x6DE0F8E0F46D5A75L ^ l;
        int n2 = n = 32;
        while (true) {
            long cfr_ignored_1 = 0x1AA1B9B9DC745F1FL ^ l;
            if (n2 >= 127) break;
            ObjectsStringsData2 objectsStringsData2 = new ObjectsStringsData2(n, 5 >> 3);
            int n3 = 3 >> 1;
            illegalStateExceptionUtil2.doObjectsStringsData2(objectsStringsData2, (3 & 4) != 0);
            n2 = ++n;
        }
    }

    @Override
    public void end() {
        long l = longValue ^ 0x742C5F010569L;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = this;
        if (stringArray != null) {
            if (!illegalStateExceptionUtil2.isBuilding()) {
                long cfr_ignored_0 = 0x64A990691362EE23L ^ l;
                throw new IllegalStateException("Not building");
            }
            illegalStateExceptionUtil2 = this;
        }
        this.boolValue_1 = 3 ^ 3;
        illegalStateExceptionUtil2.GuiGraphics = null;
    }

    private void doVoid_313() {
        long l = longValue ^ 0x2CE664DE8AC1L;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = this;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil22 = this;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil23 = this;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil24 = this;
        illegalStateExceptionUtil24.map_2.clear();
        illegalStateExceptionUtil24.map_1.clear();
        illegalStateExceptionUtil24.map_3.clear();
        illegalStateExceptionUtil23.map.clear();
        illegalStateExceptionUtil23.cipherUtil6.setClass_1011(null);
        illegalStateExceptionUtil23.fontPathData = null;
        illegalStateExceptionUtil22.font = null;
        illegalStateExceptionUtil22.doubleValue = Math.max(1.0, (double)this.intValue / 2.0);
        this.doubleValue_1 = this.doubleValue * 0.7777777777777778;
        this.intValue_6 = 2 & 5;
        this.intValue_4 = this.intValue_6;
        this.intValue_7 = 2 & 5;
        illegalStateExceptionUtil2.intValue_1 = this.intValue_7;
        illegalStateExceptionUtil2.intValue_2 = 5 >> 3;
    }

    private /* synthetic */ boolean lambda$prepareGlyphs$2(Set set, List list, int n, Style class_25832, int n2) {
        boolean bl;
        block9: {
            block10: {
                IllegalStateExceptionUtil2 illegalStateExceptionUtil2;
                String[] stringArray;
                block8: {
                    int n3;
                    block7: {
                        long l = longValue ^ 0x5A29095EB358L;
                        stringArray = IllegalStateExceptionUtil2.getStringArray_6();
                        int n4 = n;
                        illegalStateExceptionUtil2 = this;
                        n3 = n2;
                        long cfr_ignored_0 = 0x50EB350CAC41ED70L ^ l;
                        int n5 = 10;
                        if (stringArray == null) break block7;
                        if (n3 != n5) break block8;
                        int n6 = 3 & 5;
                        n5 = n6;
                        n3 = n6;
                    }
                    return n3 != 0;
                }
                IllegalStateExceptionUtil2 illegalStateExceptionUtil22 = illegalStateExceptionUtil2;
                ObjectsStringsData2 objectsStringsData2 = illegalStateExceptionUtil22.calcObjectsStringsData2(n2, illegalStateExceptionUtil22.calcInt_323(class_25832));
                bl = illegalStateExceptionUtil2.map_2.containsKey(objectsStringsData2);
                if (stringArray == null) break block9;
                if (bl) break block10;
                bl = set.add(objectsStringsData2);
                if (stringArray == null) break block9;
                if (bl) {
                    list.add(objectsStringsData2);
                }
            }
            bl = true;
        }
        return bl;
    }

    private ObjectsData calcObjectsData(int n, Style object) {
        long l = longValue ^ 0x6D5865C6DA4CL;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = illegalStateExceptionUtil22;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil22 = object;
        Object object2 = object = illegalStateExceptionUtil2;
        return super.calcObjectsData_1(n, super.calcInt_323((Style)illegalStateExceptionUtil22));
    }

    @Override
    public void scissorBox(double d, double d2, double d3, double d4) {
        long l = longValue ^ 0x1427969D5308L;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = this;
        illegalStateExceptionUtil2.doVoid_310();
        illegalStateExceptionUtil2.GuiGraphics.method_44379(Mth.method_15357((double)d), Mth.method_15357((double)d2), Mth.method_15384((double)(d + d3)), Mth.method_15384((double)(d2 + d4)));
    }

    @Override
    public boolean getDefaultShadowState() {
        long l = longValue ^ 0x1D35425EBAB8L;
        return this.boolValue;
    }

    private BufferedImageObjectsData calcBufferedImageObjectsData(ObjectsStringsData2 objectsStringsData2) {
        Graphics2D graphics2D;
        int n;
        double d;
        int n2;
        Font font;
        Object object;
        Object object2;
        long l;
        block4: {
            int n3;
            block5: {
                block3: {
                    String[] stringArray;
                    block2: {
                        l = longValue ^ 0x8511924CCA5L;
                        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = object2;
                        String[] stringArray2 = IllegalStateExceptionUtil2.getStringArray_6();
                        object = new String(Character.toChars(objectsStringsData2.getInt_37()));
                        IllegalStateExceptionUtil2 illegalStateExceptionUtil22 = illegalStateExceptionUtil2;
                        font = illegalStateExceptionUtil22.calcFont(objectsStringsData2.getInt_36());
                        boolean bl = 2 ^ 3;
                        object2 = new FontRenderContext(null, bl, bl);
                        object = font.createGlyphVector((FontRenderContext)object2, (String)object);
                        GlyphMetrics glyphMetrics = ((GlyphVector)object).getGlyphMetrics(5 >> 3);
                        object2 = ((GlyphVector)object).getPixelBounds((FontRenderContext)object2, 0.0f, 0.0f);
                        n3 = Math.max(5 >> 3, Mth.method_15384((double)((RectangularShape)object2).getWidth()));
                        n2 = Math.max(3 & 4, Mth.method_15384((double)((RectangularShape)object2).getHeight()));
                        d = glyphMetrics.getAdvanceX() / 4.0f;
                        illegalStateExceptionUtil22.map_1.put(objectsStringsData2, d);
                        stringArray = stringArray2;
                        n = n3;
                        if (stringArray == null) break block2;
                        if (n <= 0) break block3;
                        n = n2;
                    }
                    if (stringArray == null) break block4;
                    if (n > 0) break block5;
                }
                return new BufferedImageObjectsData(3 & 4, 2 & 5, 0.0, 0.0, d, null);
            }
            long cfr_ignored_0 = 0x79FD7AB32081DA30L ^ l;
            n = n3 + 16;
        }
        int n4 = n;
        long cfr_ignored_1 = 0x5FBBDAFC6FA054BDL ^ l;
        int n5 = n2 + 16;
        BufferedImage bufferedImage = new BufferedImage(n4, n5, 2);
        Graphics2D graphics2D3 = graphics2D = bufferedImage.createGraphics();
        graphics2D3 = graphics2D;
        graphics2D3.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        graphics2D3.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphics2D3.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        graphics2D2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        graphics2D2.setFont(font);
        graphics2D2.setColor(Color.WHITE);
        graphics2D.drawGlyphVector((GlyphVector)object, (float)(8.0 - ((RectangularShape)object2).getX()), (float)(8.0 - ((RectangularShape)object2).getY()));
        graphics2D.dispose();
        return new BufferedImageObjectsData(n4, n5, (((RectangularShape)object2).getX() - 8.0) / 4.0, (((RectangularShape)object2).getY() - 8.0) / 4.0, d, bufferedImage);
    }

    private ObjectsData calcObjectsData_1(int n, int n2) {
        ObjectsData objectsData;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2;
        long l = longValue ^ 0x13F9BDDB5234L;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        int n3 = n2;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil22 = illegalStateExceptionUtil2 = this;
        if (stringArray != null) {
            if (illegalStateExceptionUtil22.font == null) {
                return ObjectsData.CONST_888;
            }
            illegalStateExceptionUtil22 = illegalStateExceptionUtil2;
        }
        ObjectsStringsData2 objectsStringsData2 = illegalStateExceptionUtil22.calcObjectsStringsData2(n, n3);
        ObjectsData objectsData2 = objectsData = illegalStateExceptionUtil22.map_2.get(objectsStringsData2);
        if (stringArray != null) {
            if (objectsData2 != null) {
                return objectsData;
            }
            IllegalStateExceptionUtil2 illegalStateExceptionUtil23 = illegalStateExceptionUtil2;
            illegalStateExceptionUtil23.doObjectsStringsData2(objectsStringsData2, 5 >> 2);
            objectsData2 = objectsData = illegalStateExceptionUtil23.map_2.get(objectsStringsData2);
        }
        if (stringArray != null) {
            if (objectsData2 != null) {
                return objectsData;
            }
            objectsData2 = ObjectsData.CONST_888;
        }
        return objectsData2;
    }

    private ListObjectsData calcListObjectsData(String string) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        ArrayList<ObjectsData3> arrayList;
        block9: {
            double d6;
            block8: {
                int n;
                block7: {
                    int n2;
                    long l = longValue ^ 0x11ABDB66154BL;
                    IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = objectsData;
                    arrayList = new ArrayList<ObjectsData3>(string.length());
                    d5 = 0.0;
                    String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
                    d4 = Double.POSITIVE_INFINITY;
                    d3 = Double.POSITIVE_INFINITY;
                    d2 = Double.NEGATIVE_INFINITY;
                    d = Double.NEGATIVE_INFINITY;
                    n = n2 = 2 & 5;
                    while (n < string.length()) {
                        int n3 = string.codePointAt(n2);
                        n2 += Character.charCount(n3);
                        ObjectsData objectsData = illegalStateExceptionUtil2.calcObjectsData_1(n3, 5 >> 3);
                        n = objectsData.isEnabled_514() ? 1 : 0;
                        if (stringArray != null) {
                            if (stringArray == null) continue;
                            if (n != 0) {
                                arrayList.add(new ObjectsData3(objectsData, d5));
                                d4 = Math.min(d4, d5 + objectsData.getDouble_13());
                                d3 = Math.min(d3, illegalStateExceptionUtil2.doubleValue_1 + objectsData.getDouble_11());
                                d2 = Math.max(d2, d5 + objectsData.getDouble_13() + objectsData.getDouble_15());
                                d = Math.max(d, illegalStateExceptionUtil2.doubleValue_1 + objectsData.getDouble_11() + objectsData.getDouble_12());
                            }
                            d5 += objectsData.getDouble_14();
                            n = n2;
                            continue;
                        }
                        break block7;
                    }
                    d6 = d4;
                    if (stringArray == null) break block8;
                    n = Double.isFinite(d6) ? 1 : 0;
                }
                if (n != 0) break block9;
                d = 0.0;
                d2 = 0.0;
                d6 = d3 = 0.0;
            }
            d4 = d6;
        }
        return new ListObjectsData(List.copyOf(arrayList), d5, d4, d3, d2, d);
    }

    private boolean calcBool_20(int n) {
        long l = longValue ^ 0x4610A49B3CAEL;
        int n2 = n;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = this;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        int n3 = n2;
        NativeImage LootData = new NativeImage(NativeImage.class_1012.RGBA, n3, n3, (3 & 4) != 0);
        int n4 = n2;
        int n5 = 3 ^ 3;
        LootData.method_4326(n5, n5, n4, n4, n5);
        IllegalStateExceptionUtil2 illegalStateExceptionUtil22 = illegalStateExceptionUtil2;
        int n6 = illegalStateExceptionUtil22.intValue_6;
        int n7 = illegalStateExceptionUtil22.intValue_4;
        int n8 = illegalStateExceptionUtil22.intValue_7;
        int n9 = illegalStateExceptionUtil22.intValue_1;
        int n10 = illegalStateExceptionUtil22.intValue_2;
        HashMap<ObjectsStringsData2, ObjectsData> hashMap = new HashMap<ObjectsStringsData2, ObjectsData>(illegalStateExceptionUtil2.map_2);
        illegalStateExceptionUtil22.map_2.clear();
        illegalStateExceptionUtil22.intValue_6 = n2;
        illegalStateExceptionUtil22.intValue_4 = n2;
        illegalStateExceptionUtil2.intValue_7 = 3 >> 2;
        illegalStateExceptionUtil2.intValue_1 = 3 >> 2;
        illegalStateExceptionUtil2.intValue_2 = 3 & 4;
        Iterator<Map.Entry<ObjectsStringsData2, BufferedImageObjectsData>> iterator = illegalStateExceptionUtil2.map_3.entrySet().iterator();
        String[] stringArray2 = stringArray;
        while (iterator.hasNext()) {
            Map.Entry<ObjectsStringsData2, BufferedImageObjectsData> entry = iterator.next();
            int n11 = illegalStateExceptionUtil2.calcBool_21(entry.getKey(), entry.getValue(), LootData);
            while (n11 == 0) {
                n11 = 3 & 4;
                LootData.close();
                IllegalStateExceptionUtil2 illegalStateExceptionUtil23 = illegalStateExceptionUtil2;
                IllegalStateExceptionUtil2 illegalStateExceptionUtil24 = illegalStateExceptionUtil2;
                IllegalStateExceptionUtil2 illegalStateExceptionUtil25 = illegalStateExceptionUtil2;
                illegalStateExceptionUtil25.map_2.clear();
                illegalStateExceptionUtil25.map_2.putAll(hashMap);
                illegalStateExceptionUtil24.intValue_6 = n6;
                illegalStateExceptionUtil24.intValue_4 = n7;
                illegalStateExceptionUtil23.intValue_7 = n8;
                illegalStateExceptionUtil23.intValue_1 = n9;
                illegalStateExceptionUtil23.intValue_2 = n10;
                if (stringArray2 == null) continue;
                return n11 != 0;
            }
        }
        illegalStateExceptionUtil2.cipherUtil6.setClass_1011(LootData);
        return (4 ^ 5) != 0;
    }

    private ListObjectsData2 calcListObjectsData2(FormattedCharSequence class_54812, double d, double d2, int n) {
        long l = longValue ^ 0x86DEA89EA93L;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = object;
        ArrayList<ObjectsData2> arrayList = new ArrayList<ObjectsData2>();
        double[] dArray = new double[2 ^ 3];
        dArray[3 & 4] = d;
        Object object = dArray;
        class_54812.accept((arg_0, arg_1, arg_2) -> illegalStateExceptionUtil2.lambda$collectGlyphRuns$3((double[])object, d, arrayList, d2, n, arg_0, arg_1, arg_2));
        return new ListObjectsData2(arrayList, (double)object[3 ^ 3]);
    }

    private ScreenRectangle calcclass_8030(ListObjectsData object, double d, double d2, boolean bl) {
        double d3;
        double d4;
        block3: {
            double d5;
            block2: {
                long l = longValue ^ 0x73D70298585L;
                IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = object2;
                Object object2 = object;
                object = illegalStateExceptionUtil2;
                d4 = d + ((ListObjectsData)object2).getDouble_6();
                d3 = d2 + ((ListObjectsData)object2).getDouble_10();
                String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
                d += ((ListObjectsData)object2).getDouble_9();
                d5 = d2 + ((ListObjectsData)object2).getDouble_7();
                if (stringArray == null) break block2;
                d2 = d5;
                if (!bl) break block3;
                d5 = Math.max(1.0, (double)((Float)CustomFont.CONST_1209.getValue()).floatValue());
            }
            double d6 = d5;
            d4 -= d6;
            d3 -= d6;
            d += d6;
            d2 += d6;
        }
        return new ScreenRectangle(Mth.method_15357((double)d4), Mth.method_15357((double)d3), Mth.method_15384((double)(d - d4)), Mth.method_15384((double)(d2 - d3))).method_71523((Matrix3x2fc)((IllegalStateExceptionUtil2)object).GuiGraphics.method_51448());
    }

    @Override
    public void begin(GuiGraphics object) {
        long l = longValue ^ 0x7748B5ECB350L;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = illegalStateExceptionUtil22;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil22 = object;
        Object object2 = object = illegalStateExceptionUtil2;
        if (stringArray != null) {
            if (((IllegalStateExceptionUtil2)object2).isBuilding()) {
                long cfr_ignored_0 = 0x652EB7A03DEF4343L ^ l;
                throw new IllegalStateException("Already building");
            }
            object2 = object;
        }
        ((IllegalStateExceptionUtil2)object).GuiGraphics = illegalStateExceptionUtil22;
        ((IllegalStateExceptionUtil2)object).boolValue_1 = 2 ^ 3;
        ((IllegalStateExceptionUtil2)object2).boolValue = ((IllegalStateExceptionUtil2)object).boolValue_1;
        if (stringArray == null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    private boolean calcBool_21(ObjectsStringsData2 objectsStringsData2, BufferedImageObjectsData object, NativeImage LootData) {
        Object object2;
        String[] stringArray;
        block14: {
            int n;
            block13: {
                int n2;
                block12: {
                    block11: {
                        int n3;
                        block10: {
                            long l = longValue ^ 0x72433F268AC1L;
                            stringArray = IllegalStateExceptionUtil2.getStringArray_6();
                            IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = object2;
                            object2 = object;
                            object = illegalStateExceptionUtil2;
                            n3 = ((BufferedImageObjectsData)object2).isEnabled_580();
                            if (stringArray == null) break block10;
                            if (n3 != 0) break block11;
                            int n4 = 4 ^ 5;
                            n4 = 3 & 4;
                            ((IllegalStateExceptionUtil2)object).map_2.put(objectsStringsData2, new ObjectsData(n4, n4, 5 >> 3, n4, 0.0, 0.0, 0.0, 0.0, ((BufferedImageObjectsData)object2).getDouble_18()));
                        }
                        return n3 != 0;
                    }
                    if (LootData == null) break block12;
                    int n2 = ((BufferedImageObjectsData)object2).getInt_50();
                    n2 = ((IllegalStateExceptionUtil2)object).intValue_6;
                    if (stringArray == null) break block13;
                    if (n > n2) break block12;
                    int n2 = ((BufferedImageObjectsData)object2).getInt_49();
                    n2 = ((IllegalStateExceptionUtil2)object).intValue_4;
                    if (stringArray == null) break block13;
                    if (n <= n2) break block14;
                }
                int n2 = 0;
                n2 = 1;
            }
            return n != 0;
        }
        Object object3 = object;
        int n = ((IllegalStateExceptionUtil2)object3).intValue_7;
        int n5 = ((IllegalStateExceptionUtil2)object3).intValue_1;
        int n6 = ((IllegalStateExceptionUtil2)object3).intValue_2;
        int n8 = n + ((BufferedImageObjectsData)object2).getInt_50();
        n8 = ((IllegalStateExceptionUtil2)object).intValue_6;
        if (stringArray != null) {
            if (n7 > n8) {
                n = 2 & 5;
                n5 += n6;
                n6 = 3 >> 2;
            }
            int n8 = n5 + ((BufferedImageObjectsData)object2).getInt_49();
            n8 = ((IllegalStateExceptionUtil2)object).intValue_4;
        }
        if (stringArray != null) {
            if (n7 > n8) {
                return 5 >> 3;
            }
            Object object4 = object;
            super.doBufferedImageObjectsData((BufferedImageObjectsData)object2, LootData, n, n5);
            ((IllegalStateExceptionUtil2)object4).map_2.put(objectsStringsData2, new ObjectsData(n, n5, ((BufferedImageObjectsData)object2).getInt_50(), ((BufferedImageObjectsData)object2).getInt_49(), ((BufferedImageObjectsData)object2).getDouble_19(), ((BufferedImageObjectsData)object2).getDouble_20(), (double)((BufferedImageObjectsData)object2).getInt_50() / 4.0, (double)((BufferedImageObjectsData)object2).getInt_49() / 4.0, ((BufferedImageObjectsData)object2).getDouble_18()));
            Object object5 = object;
            ((IllegalStateExceptionUtil2)object).intValue_7 = n + ((BufferedImageObjectsData)object2).getInt_50();
            ((IllegalStateExceptionUtil2)object5).intValue_1 = n5;
            ((IllegalStateExceptionUtil2)object5).intValue_2 = Math.max(n6, ((BufferedImageObjectsData)object2).getInt_49());
            int n7 = 4 ^ 5;
            n7 = n7;
            n7 = n9;
        }
        return n7 != 0;
    }

    private void doBufferedImageObjectsData(BufferedImageObjectsData bufferedImageObjectsData, NativeImage LootData, int n, int n2) {
        int n3;
        long l = longValue ^ 0x50830CB44DF1L;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = this;
        BufferedImage bufferedImage = bufferedImageObjectsData.getBufferedImage();
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        int n4 = n3 = 3 & 4;
        block0: while (n4 < bufferedImageObjectsData.getInt_49()) {
            int n5 = 5 >> 3;
            while (n5 < bufferedImageObjectsData.getInt_50()) {
                int n6;
                LootData.method_61941(n + n6, n2 + n3, bufferedImage.getRGB(n6++, n3));
                n4 = n6;
                if (stringArray == null) continue block0;
            }
            n4 = ++n3;
        }
    }

    private void doListObjectsData(ListObjectsData listObjectsData, double d, double d2, int n, boolean bl) {
        Object object;
        ScreenRectangle class_80302;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2;
        long l = longValue ^ 0x7DB1AF9B4D48L;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        IllegalStateExceptionUtil2 illegalStateExceptionUtil22 = illegalStateExceptionUtil2 = illegalStateExceptionUtil23;
        if (stringArray != null) {
            if (illegalStateExceptionUtil22.cipherUtil6.getclass_1043() == null) {
                return;
            }
            illegalStateExceptionUtil22 = illegalStateExceptionUtil2;
        }
        IllegalStateExceptionUtil2 illegalStateExceptionUtil23 = illegalStateExceptionUtil22.calcclass_8030(listObjectsData, d, d2, bl);
        IllegalStateExceptionUtil2 illegalStateExceptionUtil24 = illegalStateExceptionUtil2;
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)illegalStateExceptionUtil24.GuiGraphics.method_51448());
        GpuSampler class_121372 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
        class_121372 = TextureSetup.method_70900((GpuTextureView)illegalStateExceptionUtil24.cipherUtil6.getclass_1043().method_71659(), (GpuSampler)class_121372);
        Object object2 = class_80302 = ((IMixinGuiGraphics)illegalStateExceptionUtil22.GuiGraphics).getScissorStack().method_70863();
        if (stringArray != null) {
            object2 = object2 != null ? class_80302.method_49701((ScreenRectangle)illegalStateExceptionUtil23) : illegalStateExceptionUtil23;
        }
        Object object3 = object = object2;
        if (stringArray != null) {
            if (object3 == null) {
                return;
            }
            object3 = CustomFont.CONST_1194.getValue();
        }
        double d3 = Math.toRadians(((Integer)object3).intValue());
        double d4 = ((Float)CustomFont.CONST_1209.getValue()).floatValue();
        double d5 = Math.cos(d3) * d4;
        d3 = Math.sin(d3) * d4;
        long cfr_ignored_0 = 0x9911E928511449L ^ l;
        long cfr_ignored_1 = 0x187722E4D0F39FC8L ^ l;
        int n2 = (Integer)CustomFont.CONST_1208.getValue() * (n >>> 24) / 255;
        long cfr_ignored_2 = 0x49A1909E59072AB8L ^ l;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil25 = illegalStateExceptionUtil2;
        ((IMixinGuiGraphics)illegalStateExceptionUtil2.GuiGraphics).getGuiRenderState().method_70919((GuiElementRenderState)new ScreenRectangleTextureSetupData2(RenderPipelines.GUI_TEXTURED, (TextureSetup)class_121372, class_80302, (ScreenRectangle)object, matrix3x2f, listObjectsData, (float)d, (float)(d2 + illegalStateExceptionUtil2.doubleValue_1), n, bl, (float)d5, (float)d3, n2 << 24, illegalStateExceptionUtil25.intValue_6, illegalStateExceptionUtil25.intValue_4));
    }

    private void doVoid_314() {
        long l = longValue ^ 0x19875AEBC0BFL;
        this.doubleValue = Math.max(1.0, (double)this.intValue / 2.0);
        this.doubleValue_1 = this.doubleValue * 0.7777777777777778;
    }

    @Override
    public double drawString(PoseStack object, String object2, double d, double d2, int n, boolean bl) {
        Object object4;
        block14: {
            block12: {
                int n2;
                block13: {
                    String[] stringArray;
                    long l;
                    block11: {
                        block9: {
                            block10: {
                                block8: {
                                    Object object3;
                                    block7: {
                                        l = longValue ^ 0x22B74A93DCD9L;
                                        stringArray = IllegalStateExceptionUtil2.getStringArray_6();
                                        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = object4;
                                        object4 = object2;
                                        object2 = illegalStateExceptionUtil2;
                                        object3 = object4;
                                        if (stringArray == null) break block7;
                                        if (object3 == null) break block8;
                                        object3 = object4;
                                    }
                                    n2 = ((String)object3).isEmpty();
                                    if (stringArray == null) break block9;
                                    if (n2 == 0) break block10;
                                }
                                return d;
                            }
                            n2 = Language.method_10517().method_29428();
                        }
                        if (stringArray == null) break block11;
                        if (n2 != 0) break block12;
                        long cfr_ignored_0 = 0x6B245107456A4427L ^ l;
                        n2 = ((String)object4).indexOf(10);
                    }
                    if (stringArray == null) break block13;
                    if (n2 >= 0) break block12;
                    long cfr_ignored_1 = 0x1AA6D55E22279ED6L ^ l;
                    n2 = ((String)object4).indexOf(167);
                }
                if (n2 < 0) break block14;
            }
            return ((IllegalStateExceptionUtil2)object2).drawString((PoseStack)object, Language.method_10517().method_30934(FormattedText.method_29430((String)object4)), d, d2, n, bl);
        }
        Object object6 = object2;
        object6 = object4;
        super.doVoid_310();
        super.setString((String)object6);
        object = super.calcListObjectsData((String)object6);
        if (((ListObjectsData)object).getList().isEmpty()) {
            return d + ((ListObjectsData)object).getDouble_8();
        }
        super.doListObjectsData((ListObjectsData)object, d, d2, super.calcInt_325(n), bl);
        return d + ((ListObjectsData)object).getDouble_8();
    }

    /*
     * Unable to fully structure code
     */
    private ScreenRectangle calcclass_8030_1(List<ObjectsData2> var1_1, boolean var2_2) {
        block6: {
            block5: {
                var3_3 = IllegalStateExceptionUtil2.longValue ^ 130770930214659L;
                v0 = this;
                this = var1_1;
                var1_1 = v0;
                var6_4 = Infinity;
                var8_5 = Infinity;
                var10_6 = -Infinity;
                var5_7 = IllegalStateExceptionUtil2.getStringArray_6();
                var12_8 = -Infinity;
                v1 = var14_9 = this.iterator();
                while (v1.hasNext()) {
                    v2 = (ObjectsData2)var14_9.next();
                    this = v2.getObjectsData();
                    var16_11 = v2.getDouble_16() + this.getDouble_13();
                    var18_12 = v2.getDouble_17() + this.getDouble_11();
                    var20_13 = var16_11 + this.getDouble_15();
                    var22_14 = var18_12 + this.getDouble_12();
                    var6_4 = Math.min(var6_4, var16_11);
                    var8_5 = Math.min(var8_5, var18_12);
                    var10_6 = Math.max(var10_6, var20_13);
                    var12_8 = Math.max(var12_8, var22_14);
                    if (var5_7 != null) {
                        v1 = var14_9;
                        continue;
                    }
                    break block5;
                }
                v3 = Double.isFinite(var6_4);
                if (var5_7 != null) {
                    if (!v3) {
                        return ScreenRectangle.method_48248();
                    } else {
                        ** GOTO lbl31
                    }
                }
                break block6;
            }
            v3 = var2_2;
        }
        if (v3) {
            var14_10 = Math.max(1.0, (double)((Float)CustomFont.CONST_1209.getValue()).floatValue());
            var6_4 -= var14_10;
            var8_5 -= var14_10;
            var10_6 += var14_10;
            var12_8 += var14_10;
        }
        return new ScreenRectangle(Mth.method_15357((double)var6_4), Mth.method_15357((double)var8_5), Mth.method_15384((double)(var10_6 - var6_4)), Mth.method_15384((double)(var12_8 - var8_5))).method_71523((Matrix3x2fc)var1_1.GuiGraphics.method_51448());
    }

    private ObjectsStringsData2 calcObjectsStringsData2(int n, int n2) {
        int n3;
        block3: {
            int n4;
            block2: {
                long l = longValue ^ 0x629FC8E42E34L;
                IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = this;
                n3 = n;
                String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
                n4 = illegalStateExceptionUtil2.font.canDisplay(n);
                if (stringArray == null) break block2;
                if (n4 != 0) break block3;
                long cfr_ignored_0 = 0x49F7EE7206ABEB27L ^ l;
                n4 = 63;
            }
            n3 = n4;
        }
        return new ObjectsStringsData2(n3, n2);
    }

    private void setclass_5481(FormattedCharSequence object) {
        block4: {
            long l = longValue ^ 0x4E4B06D6EC5BL;
            IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = object2;
            Object object2 = new ArrayList();
            String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
            HashSet hashSet = new HashSet();
            object.accept((arg_0, arg_1, arg_2) -> illegalStateExceptionUtil2.lambda$prepareGlyphs$2(hashSet, (List)object2, arg_0, arg_1, arg_2));
            Object object3 = object2;
            if (stringArray != null) {
                if (object3.isEmpty()) {
                    return;
                }
                object3 = object2;
            }
            object = object3.iterator();
            Iterator iterator = object;
            while (iterator.hasNext()) {
                object2 = (ObjectsStringsData2)object.next();
                if (stringArray != null) {
                    iterator = object;
                    illegalStateExceptionUtil2.doObjectsStringsData2((ObjectsStringsData2)object2, 3 >> 2);
                    continue;
                }
                break block4;
            }
            illegalStateExceptionUtil2.doVoid_311();
        }
    }

    @Override
    public double drawWrappedText(PoseStack class_45872, FormattedText object, double d, double d2, int n, boolean bl, double d3, double d4) {
        long l = longValue ^ 0x3646884385L;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = object2;
        Object object2 = object;
        object = illegalStateExceptionUtil2;
        double d5 = 0.0;
        Object object3 = object2 = ((IllegalStateExceptionUtil2)object).StringSplitter.method_27495((FormattedText)object2, Mth.method_15384((double)d3), Style.EMPTY).iterator();
        while (object3.hasNext()) {
            FormattedText class_53482 = (FormattedText)object2.next();
            object3 = object2;
            ((IllegalStateExceptionUtil2)object).drawString(class_45872, Language.method_10517().method_30934(class_53482), d, d2 + d5, n, bl);
            d5 += ((IllegalStateExceptionUtil2)object).getFontHeight() + d4;
        }
        return d5;
    }

    @Override
    public double getStringWidth(String object) {
        Object object2;
        block4: {
            block5: {
                block3: {
                    Object object3;
                    String[] stringArray;
                    block2: {
                        long l = longValue ^ 0x750BB224E31DL;
                        stringArray = IllegalStateExceptionUtil2.getStringArray_6();
                        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = object4;
                        Object object4 = object;
                        object = illegalStateExceptionUtil2;
                        object3 = object4;
                        if (stringArray == null) break block2;
                        if (object3 == null) break block3;
                        object3 = object4;
                    }
                    if (((String)object3).isEmpty()) break block3;
                    object2 = object;
                    if (stringArray == null) break block4;
                    if (((IllegalStateExceptionUtil2)object2).font != null) break block5;
                }
                return 0.0;
            }
            object2 = object;
        }
        return ((IllegalStateExceptionUtil2)object2).StringSplitter.method_27482((String)object4);
    }

    public IllegalStateExceptionUtil2() {
        long l = longValue ^ 0xEE5E3BC87A9L;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = this;
        this.map_2 = new HashMap<ObjectsStringsData2, ObjectsData>();
        IllegalStateExceptionUtil2 illegalStateExceptionUtil22 = this;
        illegalStateExceptionUtil2.map_1 = new HashMap<ObjectsStringsData2, Double>();
        IllegalStateExceptionUtil2 illegalStateExceptionUtil23 = this;
        this.map_3 = new LinkedHashMap<ObjectsStringsData2, BufferedImageObjectsData>();
        IllegalStateExceptionUtil2 illegalStateExceptionUtil24 = this;
        this.map = new HashMap<Integer, Font>();
        IllegalStateExceptionUtil2 illegalStateExceptionUtil25 = this;
        this.cipherUtil6 = new CipherUtil6();
        IllegalStateExceptionUtil2 illegalStateExceptionUtil26 = this;
        this.StringSplitter = new StringSplitter((n, object) -> {
            long l = longValue ^ 0x33B1810D47BCL;
            IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = illegalStateExceptionUtil22;
            IllegalStateExceptionUtil2 illegalStateExceptionUtil22 = object;
            object = illegalStateExceptionUtil2;
            return (float)super.calcDouble_1(n, (Style)illegalStateExceptionUtil22);
        });
        IllegalStateExceptionUtil2 illegalStateExceptionUtil27 = this;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil28 = this;
        long cfr_ignored_0 = 0x46AF36F313599C24L ^ l;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil29 = this;
        illegalStateExceptionUtil29.boolValue_1 = 3 >> 2;
        illegalStateExceptionUtil29.boolValue = 4 ^ 5;
        illegalStateExceptionUtil28.intValue = 18;
        illegalStateExceptionUtil28.doubleValue = 9.0;
        this.doubleValue_1 = 7.0;
        this.intValue_6 = 3 >> 2;
        this.intValue_4 = this.intValue_6;
        this.intValue_7 = 3 ^ 3;
        illegalStateExceptionUtil27.intValue_1 = this.intValue_7;
        illegalStateExceptionUtil27.intValue_2 = 5 >> 3;
    }

    @Override
    public double drawString(PoseStack object, FormattedCharSequence object2, double d, double d2, int n, boolean bl) {
        long l = longValue ^ 0x31921EC841DEL;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = object3;
        Object object3 = object;
        object = illegalStateExceptionUtil2;
        super.doVoid_310();
        if (object2 == null) {
            return d;
        }
        super.setclass_5481((FormattedCharSequence)object2);
        object3 = super.calcListObjectsData2((FormattedCharSequence)object2, d, d2, super.calcInt_325(n));
        boolean bl2 = ((ListObjectsData2)object3).getList().isEmpty();
        if (stringArray != null) {
            if (bl2) {
                return ((ListObjectsData2)object3).getDouble_22();
            }
            bl2 = bl;
        }
        if (bl2) {
            object2 = super.calcList(((ListObjectsData2)object3).getList());
            ArrayList<ObjectsData2> arrayList = new ArrayList<ObjectsData2>(object2.size() + ((ListObjectsData2)object3).getList().size());
            Object object4 = object3;
            arrayList.addAll((Collection<ObjectsData2>)object2);
            arrayList.addAll(((ListObjectsData2)object4).getList());
            Object object5 = object;
            super.doList(arrayList, super.calcclass_8030_1(arrayList, 3 >> 1));
            return ((ListObjectsData2)object4).getDouble_22();
        }
        super.doList(((ListObjectsData2)object3).getList(), super.calcclass_8030_1(((ListObjectsData2)object3).getList(), 3 >> 2));
        return ((ListObjectsData2)object3).getDouble_22();
    }

    @Override
    public double drawWrappedText(PoseStack class_45872, String string, double d, double d2, int n, boolean bl, double d3, double d4) {
        long l = longValue ^ 0x6F0EDBC70A3BL;
        boolean bl2 = bl;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = this;
        return illegalStateExceptionUtil2.drawWrappedText(class_45872, FormattedText.method_29430((String)string), d, d2, n, bl2, d3, d4);
    }

    /*
     * Unable to fully structure code
     */
    public void doFontPathData_1(FontPathData var1_1, int var2_2) {
        block9: {
            block7: {
                block8: {
                    var3_3 = IllegalStateExceptionUtil2.longValue ^ 26476932307618L;
                    var5_4 = IllegalStateExceptionUtil2.getStringArray_6();
                    v0 = this;
                    this = var1_1;
                    var1_1 = v0;
                    v1 = this;
                    if (var5_4 == null) break block7;
                    if (v1 == null) break block8;
                    v1 = this;
                    if (var5_4 != null) {
                        if (v1.equals(var1_1.fontPathData) && var2_2 == var1_1.intValue) {
                            return;
                        } else {
                            ** GOTO lbl14
                        }
                    }
                    break block7;
                }
                super.doVoid_313();
                var1_1.fontPathData = this;
                var1_1.intValue = var2_2;
                if (var5_4 == null) break block9;
                v1 = this;
            }
            if (v1 == null) {
                return;
            }
            v2 = var1_1;
            5594743208847458473L ^ var3_3;
            v3 = var1_1;
            var1_1.font = this.getFont();
            super.doVoid_314();
            super.setInt_14(512);
            super.doVoid_312();
            super.doVoid_311();
        }
    }

    private void setString(String string) {
        block12: {
            Iterator iterator;
            ArrayList<ObjectsStringsData2> arrayList;
            String[] stringArray;
            IllegalStateExceptionUtil2 illegalStateExceptionUtil2;
            block13: {
                boolean bl;
                ArrayList<ObjectsStringsData2> arrayList2;
                block11: {
                    long l = longValue ^ 0x1993A44C29E8L;
                    illegalStateExceptionUtil2 = this;
                    arrayList2 = new ArrayList<ObjectsStringsData2>();
                    HashSet<ObjectsStringsData2> hashSet = new HashSet<ObjectsStringsData2>();
                    int n = 3 ^ 3;
                    stringArray = IllegalStateExceptionUtil2.getStringArray_6();
                    while (n < string.length()) {
                        int n2 = string.codePointAt(n);
                        n += Character.charCount(n2);
                        ObjectsStringsData2 objectsStringsData2 = illegalStateExceptionUtil2.calcObjectsStringsData2(n2, 3 >> 2);
                        bl = illegalStateExceptionUtil2.map_2.containsKey(objectsStringsData2);
                        if (stringArray != null) {
                            boolean bl2;
                            if (stringArray != null) {
                                if (bl) continue;
                                bl2 = hashSet.add(objectsStringsData2);
                            }
                            if (stringArray != null) {
                                if (!bl2) continue;
                                bl2 = arrayList2.add(objectsStringsData2);
                            }
                            if (stringArray != null) continue;
                        }
                        break block11;
                    }
                    arrayList = arrayList2;
                    if (stringArray == null) break block13;
                    bl = arrayList.isEmpty();
                }
                if (bl) {
                    return;
                }
                arrayList = arrayList2;
            }
            Iterator iterator2 = iterator = arrayList.iterator();
            while (iterator2.hasNext()) {
                ObjectsStringsData2 objectsStringsData2 = (ObjectsStringsData2)iterator.next();
                if (stringArray != null) {
                    iterator2 = iterator;
                    illegalStateExceptionUtil2.doObjectsStringsData2(objectsStringsData2, (2 & 5) != 0);
                    continue;
                }
                break block12;
            }
            illegalStateExceptionUtil2.doVoid_311();
        }
    }

    private void doList(List<ObjectsData2> list, ScreenRectangle class_80302) {
        ScreenRectangle class_80303;
        ScreenRectangle class_80304;
        long l = longValue ^ 0x2492B8E6B714L;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = illegalStateExceptionUtil22;
        if (list.isEmpty() || illegalStateExceptionUtil2.cipherUtil6.getclass_1043() == null) {
            return;
        }
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)illegalStateExceptionUtil2.GuiGraphics.method_51448());
        IllegalStateExceptionUtil2 illegalStateExceptionUtil22 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
        IllegalStateExceptionUtil2 illegalStateExceptionUtil23 = illegalStateExceptionUtil2;
        illegalStateExceptionUtil22 = TextureSetup.method_70900((GpuTextureView)illegalStateExceptionUtil23.cipherUtil6.getclass_1043().method_71659(), (GpuSampler)illegalStateExceptionUtil22);
        ScreenRectangle class_80305 = class_80304 = ((IMixinGuiGraphics)illegalStateExceptionUtil23.GuiGraphics).getScissorStack().method_70863();
        if (stringArray != null) {
            class_80305 = class_80303 = class_80305 != null ? class_80304.method_49701(class_80302) : class_80302;
        }
        if (stringArray != null) {
            if (class_80303 == null) {
                return;
            }
            IllegalStateExceptionUtil2 illegalStateExceptionUtil24 = illegalStateExceptionUtil2;
            ((IMixinGuiGraphics)illegalStateExceptionUtil2.GuiGraphics).getGuiRenderState().method_70919((GuiElementRenderState)new ScreenRectangleRenderPipelineData(RenderPipelines.GUI_TEXTURED, (TextureSetup)illegalStateExceptionUtil22, class_80304, class_80303, matrix3x2f, illegalStateExceptionUtil24.intValue_6, illegalStateExceptionUtil24.intValue_4, List.copyOf(list)));
        }
    }

    private void setInt_14(int n) {
        long l = longValue ^ 0x190A25C92A3CL;
        int n2 = n;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = this;
        int n3 = n2;
        NativeImage LootData = new NativeImage(NativeImage.class_1012.RGBA, n3, n3, 5 >> 3);
        int n4 = n2;
        int n5 = 2 & 5;
        LootData.method_4326(n5, n5, n4, n4, n5);
        illegalStateExceptionUtil2.intValue_4 = illegalStateExceptionUtil2.intValue_6 = n2;
        illegalStateExceptionUtil2.intValue_7 = 3 >> 2;
        illegalStateExceptionUtil2.intValue_1 = illegalStateExceptionUtil2.intValue_7;
        illegalStateExceptionUtil2.intValue_2 = 2 & 5;
        illegalStateExceptionUtil2.cipherUtil6.setClass_1011(LootData);
    }

    @Override
    public void popScissorBox() {
        long l = longValue ^ 0x2E93B66047A6L;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = this;
        illegalStateExceptionUtil2.doVoid_310();
        illegalStateExceptionUtil2.GuiGraphics.method_44380();
    }

    private void doObjectsStringsData2(ObjectsStringsData2 object, boolean bl) {
        block14: {
            int n;
            block13: {
                Object object2;
                Object object3;
                String[] stringArray;
                block11: {
                    block12: {
                        block10: {
                            block9: {
                                long l = longValue ^ 0x158C2D47CAE5L;
                                stringArray = IllegalStateExceptionUtil2.getStringArray_6();
                                IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = object3;
                                object3 = object;
                                object2 = object = illegalStateExceptionUtil2;
                                if (stringArray == null) break block9;
                                if (((IllegalStateExceptionUtil2)object2).map_3.containsKey(object3)) break block10;
                                object2 = object;
                            }
                            if (stringArray == null) break block11;
                            if (((IllegalStateExceptionUtil2)object2).font != null) break block12;
                        }
                        return;
                    }
                    object2 = object;
                }
                BufferedImageObjectsData bufferedImageObjectsData = super.calcBufferedImageObjectsData((ObjectsStringsData2)object3);
                ((IllegalStateExceptionUtil2)object2).map_3.put((ObjectsStringsData2)object3, bufferedImageObjectsData);
                int n2 = 3 >> 2;
                n = super.calcBool_21((ObjectsStringsData2)object3, bufferedImageObjectsData, super.getclass_1011());
                if (stringArray != null) {
                    if (n == 0) {
                        boolean bl2 = super.isEnabled_476();
                        if (stringArray != null) {
                            if (!bl2) {
                                ((IllegalStateExceptionUtil2)object).map_3.remove(object3);
                                ((IllegalStateExceptionUtil2)object).map_2.put((ObjectsStringsData2)object3, ObjectsData.CONST_888);
                                return;
                            }
                            bl2 = true;
                        }
                        n2 = bl2 ? 1 : 0;
                    }
                    n = bl;
                }
                if (stringArray == null) break block13;
                if (n == 0) break block14;
                n = n2;
            }
            if (n == 0) {
                super.doVoid_311();
            }
        }
    }

    private int calcInt_325(int n) {
        long l = longValue ^ 0x32BC9AB9F522L;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        int n2 = n;
        IllegalStateExceptionUtil2 illegalStateExceptionUtil2 = this;
        long cfr_ignored_0 = 0x4B269A82C5D28B8BL ^ l;
        int n3 = n2 & 0xFC000000;
        if (stringArray != null) {
            if (n3 == 0) {
                long cfr_ignored_1 = 0x3B0A0971B5CBFEB9L ^ l;
                return n2 | 0xFF000000;
            }
            n3 = n2;
        }
        return n3;
    }

    public static void setStringArray_6(String[] stringArray) {
        listOfString = stringArray;
    }

    public static String[] getStringArray_6() {
        return listOfString;
    }

    private static IllegalStateException calcIllegalStateException(IllegalStateException illegalStateException) {
        return illegalStateException;
    }

    private static String calcString_197(byte[] byArray) {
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

    private static String calcString_198(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4E4D;
        if (listOfString_2[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_4.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_4.put(l2, objectArray);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = listOfString_1[n2].getBytes("ISO-8859-1");
            IllegalStateExceptionUtil2.listOfString_2[n2] = IllegalStateExceptionUtil2.calcString_197(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_2[n2];
    }

    private static Object calcObject_350(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = IllegalStateExceptionUtil2.calcString_198(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_370(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_326(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7396;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_5.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_5.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            IllegalStateExceptionUtil2.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_327(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = IllegalStateExceptionUtil2.calcInt_326(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_371(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_328(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_3[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 0;
            case 1 -> 30;
            case 2 -> 4;
            case 3 -> 27;
            case 4 -> 59;
            case 5 -> 38;
            case 6 -> 11;
            case 7 -> 46;
            case 8 -> 42;
            case 9 -> 52;
            case 10 -> 25;
            case 11 -> 45;
            case 12 -> 62;
            case 13 -> 34;
            case 14 -> 48;
            case 15 -> 16;
            case 16 -> 21;
            case 17 -> 47;
            case 18 -> 14;
            case 19 -> 53;
            case 20 -> 55;
            case 21 -> 37;
            case 22 -> 57;
            case 23 -> 54;
            case 24 -> 8;
            case 25 -> 60;
            case 26 -> 49;
            case 27 -> 3;
            case 28 -> 31;
            case 29 -> 22;
            case 30 -> 29;
            case 31 -> 43;
            case 32 -> 50;
            case 33 -> 1;
            case 34 -> 40;
            case 35 -> 20;
            case 36 -> 19;
            case 37 -> 13;
            case 38 -> 23;
            case 39 -> 36;
            case 40 -> 44;
            case 41 -> 35;
            case 42 -> 6;
            case 43 -> 15;
            case 44 -> 33;
            case 45 -> 2;
            case 46 -> 5;
            case 47 -> 18;
            case 48 -> 39;
            case 49 -> 58;
            case 50 -> 61;
            case 51 -> 17;
            case 52 -> 10;
            case 53 -> 32;
            case 54 -> 56;
            case 55 -> 41;
            case 56 -> 24;
            case 57 -> 28;
            case 58 -> 63;
            case 59 -> 26;
            case 60 -> 12;
            case 61 -> 51;
            case 62 -> 7;
            default -> 9;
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
        IllegalStateExceptionUtil2.listOfString_3[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_315() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "[A\u001a \\\u0015G[\u0018|F\u0001WXSmB\tQ]\t G\rD_S|K\u000ePV\u000f \u0234";
        objectArray[1] = ";}\u001a\u0006\u0016}%u\u0000Iui!";
        objectArray[2] = Void.TYPE;
        IllegalStateExceptionUtil2.listOfString_3[2] = "java/lang/Void";
        objectArray[3] = "b}\u0002Y\u000bCir\u0013\u0016jMby\u0017L";
        objectArray[4] = Boolean.TYPE;
        IllegalStateExceptionUtil2.listOfString_3[4] = "java/lang/Boolean";
        objectArray[5] = "hX\u001dI$7uMEne8v";
        objectArray[6] = " puu>9<jw)$-,i<8 %*lfu%!?n<))\"+g`u\u0273";
        objectArray[7] = "ogwoO.\u001aG|`^ag_ogW(\u000f";
        objectArray[8] = "a1\u00040YQ}+\u0006lCEm(M}GMk-\u00170BI~/MlNJj&\u00110\u01b2";
        objectArray[9] = "\\p3\t\u0011\u001a@j1U\u000b\u000ePizD\u000f\u0006Vl \t\n\u0002CnzU\u0006\u0001Wg&\t\u0471";
        objectArray[10] = "gC\u000e{y\u001dgC\u0019'u\u0012}\b\u00199u\u0007zyKe%E";
        objectArray[11] = "[wykc\u001cPxh$\u0004\u001c]shk!#Ew{o\b\bRs\u007f~$\u001f_";
        objectArray[12] = "\nv@\u0012S<\u0016lBNI(\u0006o\t_M \u0000jS\u0012H$\u0015h\t\u00c6";
        objectArray[13] = "\tQ<9E\u0014\u0015K>e_\u0000\u0005HutX\u0013\u0003\r(rC\u0015\u000fM<9y\u0014\u000bA>ed\u0004\u0012W2yP";
        objectArray[14] = "s~\u001eOD&xq\u000f\u0000'+mw";
        objectArray[15] = Double.TYPE;
        IllegalStateExceptionUtil2.listOfString_3[15] = "java/lang/Double";
        objectArray[16] = "\u001f\u000b\u0002 {\"\u0003\u0011\u0000|a6\u0013\u0012Kme>\u0015\u0017\u0011 `:\u0000\u0015K|l9\u0014\u001c\u0017 \u0401";
        objectArray[17] = "\u001c\u0003 ^\"8\u0002\u000b:\u0011@$\u0005\u0016";
        objectArray[18] = "\u000bE\u001bt;I\u0017_\u0019(!]\u0007\\R9&N\u0001\u0019\u000f?=H\rY\u001bt\u001aY\u0010C\u00154.";
        objectArray[19] = Integer.TYPE;
        IllegalStateExceptionUtil2.listOfString_3[19] = "java/lang/Integer";
        objectArray[20] = "\u001fTJd\u001eX\u0001\\P+yY\u0010G]q__";
        objectArray[21] = "a>\u0017k?\u000ej1\u0006$X\f\u007f:\u0006oc";
        objectArray[22] = "A\u001aWFtFJ\u0015F\t\u001cFD\u001aU";
        objectArray[23] = Float.TYPE;
        IllegalStateExceptionUtil2.listOfString_3[23] = "java/lang/Float";
        objectArray[24] = "6\u0013M\u000f$C=\u001c\\@Y[.\u001bU\t";
        objectArray[25] = ".\nA\u001e\n=2\u0010CB\u0010)\"\u0013\bS\u0014!$\u0016R\u001e\u0011%1\u0014\bB\u001d&%\u001dT\u001e\u0187";
        objectArray[26] = "-\r4?q\u0007-\r#c}\b7F#}}\u001d07u\"(V";
        objectArray[27] = "\u000e$>\u0011:[\u000e$)M6T\u0014o)S6A\u0013\u001e~\no\u0005";
        objectArray[28] = "\u001a\u0014\u0004&\"\u007f\u001a\u0014\u0013z.p\u0000_\u0013d.e\u0007.E<w'";
        objectArray[29] = "h'PO\u00032h'G\u0013\u000f=rlG\r\u000f(u\u001d\u0016UYl";
        objectArray[30] = "PZVO\u0004\u0012PZA\u0013\b\u001dJ\u0011A\r\b\bM`\u0011TZI";
        objectArray[31] = "J= [MXJ=7\u0007AWPv7\u0019ABW\u0007lE\u0013\u0001";
        objectArray[32] = "\r, z\u001bp\u000f2i\u0019\u0010k\u00107?g\t-\u0004=";
        objectArray[33] = "V\"\tl1\u000e]-\u0018#[\rI!\u0013h";
        objectArray[34] = "pY\tjg\u0013pY\u001e6k\u001cj\u0012\u001e(k\tmcNw8";
        objectArray[35] = "\u0016}\u00151%B\u0014c\\R.Y\u000bf\n,7\u001f\u001f\\\u0006~,F";
        objectArray[36] = ",O\nYoC,O\u001d\u0005cL6\u0004\u001d\u001bcY1uLB:\u0019";
        objectArray[37] = "\u001bEsOT]\u0005Mi\u00007I\u0001\u0000@@\u000eZ\b";
        objectArray[38] = "9=b9_w9=ueSx#vu{Sm$\u0007''\u0003/s;zvAm\bi&&\u0000";
        objectArray[39] = "t(lz3\nj v5N\u001aj";
        objectArray[40] = "\\G`a'd@]b==pP^),9xV[sa\u024e";
        objectArray[41] = "'\u0004|W\u0002o;\u001e~\u000b\u0018{+\u001d5\u001a\u001cs-\u0018oW\u0019w8\u001a5\u000b\u0015t,\u0013iW\u0163";
        objectArray[42] = "\t)\u000e\tA9|\t\u0005\u0006Pv\u0001\u0011\u0016\u0001Y?i";
        objectArray[43] = "J\"6>Z\u000bT*,q\u0012\u000bN 46\u001b\u0010\u000e\u000551\u0017\nI,.";
        objectArray[44] = "DIl\r\u0001PXSnQ\u001bDHP%@\u001fLNU\u007f\r\u0012UB\u0015~J]RBUoL\u0004\u000bHTeW\u0016]_\u0015HL\u001dQNC\u007fb\u0010QBTe";
        objectArray[45] = "J\u0001\u0000`y?V\u001b\u0002<c+F\u0018I-g#@\u001d\u0013`j:L]\u0012'%\u000fI\u0016\n+e>g\u0012\u0014+";
        objectArray[46] = "\u0018&)qo[\u00053qy,[\u0015\"qR4\\\u0014\"-u%s\u001f&8u";
        objectArray[47] = "g'\u0011(--g'\u0006t!\"}l\u0006j!7z\u001dT6tw";
        objectArray[48] = "\u0006>zxH1\u000f0y1\u000b<\t0m3\u0016:K%r.Q+\u00174dxb.\u0010\u0005r.Q+\u00174A?@)";
        objectArray[49] = "\u000f\u0010\u0016E@\\\u0013\n\u0014\u0019ZH\u0003\t_\b^@\u0005\f\u0005ESY\tL\u0010\bQL\u0013\u0011\u001e\u0019A\u0007\u0012\u0007\u001f\u000fW[N+<\u0002J@\u000e%\u0004\u0002u[\u0001\u0012\u0019\u0002QZ";
        objectArray[50] = "HSZ\u001e!\u0015HSMB-\u001aR\u0018M\\-\u000fUi\u001f\u0001~H\u0010";
        objectArray[51] = "4eo>,[=klwoV;kxurPy~gh5A%oq>\u0007];~gb\f[3o";
        objectArray[52] = "p\bQ'*Np\bF{&AjCFe&Tm2\u0016:u\u0003}\u0001Dz4x&_\u0014=";
        objectArray[53] = "l\u0010;\f\u007f^l\u0010,PsQv[,NsDq*~\u0010#\u00044";
        objectArray[54] = "V.<\u001dJpV.+AF\u007fLe+_FjK\u0014y\u0001\u0016*\u000f";
        objectArray[55] = "2\u007fjh\u001a!2\u007f}4\u0016.(4}*\u0016;/E/wE{m";
        objectArray[56] = "\u000f|\b\u000b!\u001e\u000f|\u001fW-\u0011\u00157\u001fI-\u0004\u0012FM\u0015{NX";
        objectArray[57] = "vYJp\u001f\u0013\u007fWI9\\\u001eyW];A\u0018;FN.\u0017\u0010|XBp \u0019{RB,\"\u0015eSK7\u001c\u0019";
        objectArray[58] = "e\u0002qk=Se\u0002f71\\\u007fIf)1Ix84tb\u000e?";
        objectArray[59] = "U\u0017\u001f8\u007f9K\u001f\u0005w\u0012#S\u001a\f:%%P\u0018";
        objectArray[60] = "8&d#\u0005\t1(gjF\u00047(sh[\u0002u:p~\u001c\u00036:'_\r\b?,{^\u0011\u0015/,d";
        objectArray[61] = "P8^2\u001a\u007f[7O}w{[+I0@vH";
        objectArray[62] = "9\"\u0001\u0003\u001dG%8\u0003_\u0007S5;HN\u0003[3>\u0012\u0003\u0006_&<H_\n\\25\u0014\u0003\u04fd";
        objectArray[63] = "[&hrRqF30T\u000eqA/wp\u000f\"u";
        objectArray[64] = "5\u0014a|o9(\u00019^.40\u0007";
        objectArray[65] = "sp";
        objectArray[66] = "S\u007f\u0015\u0011_;NjM\u0017\u00145T01\u0015\u0012.Xp\u0004\u001c\u0014h}";
        objectArray[67] = "?pe\u0012ip\"e=!\"\u007f1ta\u001a)v\u001dx}\u00074";
        objectArray[68] = "6\u000f\u0011,\u0014Z+\u001aI\u001f_U8\u000b\u0015$T\\\u0014\u0007\t9I\u001f\u0017\u000b\u001e";
        objectArray[69] = "-;\u0015':\u00060.M {\t3t$*m\u0017/\f\u0006%`\b5";
        objectArray[70] = "\u0016U\f\u0005\u0015=\u000b@T\u0002T2\b\u001a=\bB,\u0014y\u001f\u0010I5\u001fG";
        objectArray[71] = "/\u0000\u0016\"Qf2\u0015N%\u0010i1O&,\u0011s\u0017\u0004\u000e'\u001au\u0006\u000e\u000e7\u001a\u007f1";
        objectArray[72] = "0+1#,0->i\u0010g2.+)%n4";
        objectArray[73] = "\u0001K<U\u0016o\u0001K+\t\u001a`\u001b\u0000+\u0017\u001au\u001cq}II2";
        objectArray[74] = "s^\u000bH#=s^\u001c\u0014/2i\u0015\u001c\n/'ndJT{e";
        objectArray[75] = "F$\u007f\u007ftHF$h#xG\\oh=xR[\u001e>c+\u0014";
        objectArray[76] = "'\u001f\u0017h\u0007k/\u000e@ij>x\bQ%1>btQo\u00047 K\u00127Z+\u001e";
        objectArray[77] = "'\tE0~o0\u0002M\rxk\u0002\u0016\u0015iuq.\u0004t7hp'\u0001Idt,2k";
        objectArray[78] = "y<ZG\u0012[po]JW$%?ZN\tH\u0017h\u0019\u0011W\u001a@>I\u0015\n\u001cp4IH\b$";
        objectArray[79] = ")\t\u0016C1Lm\u0012\u0013@H\u001e+\u000b\u0005H3sh\u000f\u0002G%\u00155\u0019\\KHI#\u0016\u0003Fu\u001a?J\u0016,";
        objectArray[80] = "(7aS\f\u001a60w\u001dk\u025fH9uS\u0006\\3muR\u000f'";
        objectArray[81] = "ADm,3]VOe\u0011$\"\u0010Llc%]\u0012[ehT\u001dCX&i:\u001fPI>\u00118M\u0015Bd!2MH@\\};\u0019J\u001elw;DH&f(,CL\\#!.[.";
        objectArray[82] = "VR\u007f\u00131\u0011\u0019\\b\u0012Z\u0417f\u001d$\u0007%\u0000^\u001c}\u0016a";
        objectArray[83] = "2kA=\bI5f\u0002xi\u0014dp^?\u00046nlCA\u0005\u00172n\u0007q\u000f\u0017ol?.\u0005\u00176f],QAs\n\u0004 \u0017\u0004h;\u0003-TA\t";
        objectArray[84] = "_@_OU|HKWr\u0198\u0003\n\u001b\u0016\u0013PyO\u0012\u0014\u000b2";
        objectArray[85] = "9Cun,h!V\"7Rt2Gyj>Fc\u0007\"=j\u0011e\u0002al0k \u000bctR";
        objectArray[86] = "')\u00047\u000bN{\u007f\u0007u\u0005t]\r)X7.W\u000b$N>2W\u0004=B%._\u000b#\u000f@\u001eg}D2\u0014\u0018l~\n";
        objectArray[87] = "\u0010-7=hP\u0007&?\u0000cU\u00160]|uN\u0019 \u0006auCB4mr`\u001f\u0014Oe8hSAvjrrR\u007f&c1bT\u0004rc0k/\u0016*7mtTB*6d\u000fC\u0010tb8?I\u0010)`\u00005^\u001f l=fBC5\u0006ij\u001e\u00124}=j\u001f\u001bO";
        objectArray[88] = "-\u001emdSg/]k.,qP\rwoS4h\trvE]?\u0019vjEe;\u001co|,";
        objectArray[89] = "^1\u0005!:rI:\r\u001c\u045d\r]<\u000fxe=W<Rz]6P-H}l1]n\r\u001c";
        objectArray[90] = "z\n9I\u0013Q~\u000f _z\rx\u0017,J\u001aiy\u001exRBYs\u001e%Pz";
        objectArray[91] = "\u001a<^\u0016fr\u001e9G\u0000\u000f+\u000e\nA\u0011s;u}U\t` H.IUuJ";
        objectArray[92] = "T\u000e\u0004\u000fc=C\u0005\f2\u03e9B\u0001UMSf8D\\OK\u0004";
        objectArray[93] = "jQg.\u0003Q6\u0007dl\rk\u0010uJA+&\u0015tVL0-\u001c8\"|\bVo\u0005vz\u0003U!";
        objectArray[94] = "ce~bu3*3%++Q\u01ecZ}?$<!!)?%5Z";
        objectArray[95] = "1J\"TY\u0000$\u0019vR:]O\u001ag\u0013E\u0018w\u001eb\nSq \u000ef\u0016SI$\u000b\u007f\u0000:";
        objectArray[96] = "\u0011{!w99\u0013%)+Fc\u001878}*QLvc'y\u0006\u001c.iw=}H.h~Fj\u001ap<\"v`\u001a->\u001a";
        objectArray[97] = "F\u0016?5\u0002\rJ\u00166qm\fL\u001b$k\u0001>\u0018_u2Si\u001b\u0016$c\u0007TH\nxvm";
        objectArray[98] = "7\u0004\u001c]+U \u000f\u0014`\u05c1*8\u0001\\Q+\u0017&\u0006J\u001fLC=W@\u001b7\u0017=VI`%Oi\u000bV\u001bqOh\u0002-\f#\u0011<^\u001d\u0006#L>f\u0017\u0011,E2[D\rpPX\\\u0014\u0018-H\"\u0019\u001d\u001a5*";
        objectArray[99] = "\u0012!Ls\u0002\b\bc\u0018qpP\u000fPB|\u0011M\u0019\u001eJ\u007fA\\\u000fe\u001e\u007f@Ut$Rz\u001f[IwN&\n1";
        objectArray[100] = "g\u007fXnc&,8Y}rM\"&\u007fmg7%AXb5)fqRbh+^x\u0005n~uc/Xwaw^";
        objectArray[101] = "\u000b!<\u001fj7\u00030k\u001e\u0007dU/x^{bs$II|bT6\u0000\u0019~aY'fDh?UJ}\u001fk}I2yF~q2pyMlbT-o\u0013`\u000f";
        objectArray[102] = "Xx\u0004+f\u0010Os\f\u0016\u0225oKa\u0005h\u007f\u000eN\"K{\u0001U\u000ebTt{\u0010\u0007`L\u0016";
        objectArray[103] = "~x<}{\u0002is4@\u03c3}}u6$$Mwuk&\u001c\u0011~!ix,\u001b~|k@!\u0019w{n~z\u0013ug\r";
        objectArray[104] = "f,9+pIsqyk\nUfg}\u00150Je|lsm\\;p\u0001";
        objectArray[105] = "dXLd?B5\u001f\u00178A\u030eX\u001f\r5.\u0010eL\u0011i;z";
        objectArray[106] = ")\b\u000eL\u0015\u0016tE\u0003^Kt\u007fT\u0002|N\u0018lY~JJE}B\u0005\u001eJDt9";
        objectArray[107] = "!(voV\u0017h~-&\bu\u03c9\u0017v)\t\n%}f>RJ\u0018";
        objectArray[108] = "\u000eR+89/\u0002R\"|V.\u0004_0f:\u001cP\u001ba>mKPM,h*4Y\u001e+eoK";
        objectArray[109] = "q\u0007T\u0015^Io\u0000B[9\u0158\u0011\t@\u0015T\u000fj]@\u0014]t";
        objectArray[110] = "X?+Q-VMbk\u0011WL\\\u007fU\u0002'P5>b\u000f8F\bm~S-,";
        objectArray[111] = "\u001c8KdT?\u001e+Z|,4N)Uy@\u0006\u001dl\u0004\"\u0015QO:\u000ez\u0014aE:Sx,=LnQ&\u001c7L3S\u001e@>\u00181\r.J>E35$\u0015)B7Oa\u001c+ZU";
        objectArray[112] = "v@3\u0004\u0010laK;9\u03ac\u0013#\u001bzX\u0015if\u0012x@w";
        objectArray[113] = "\u0003\u0003\u0007\u0014[{\u0014\b\u000f)Si\u0010/QO@D\u0001\u0000YI@\u0004\u0005\u0004\u0007DG\u007fQ\u0004\u0006M<";
        objectArray[114] = "-viY=q$'u\n>\u0015z-vS?B)r+\u0007h\u0015-w|F1\u007fo#f\n-";
        objectArray[115] = "i`\u007fq[l{p?t'\u051e\u0012su~Dm/0qf\u0017\u0007";
        objectArray[116] = "9\u000b\u0001|\tFj@O|6\u0390SS\u001aw[\u0003(\u0007\u001avRx";
        objectArray[117] = "ie]\b\u0015\u0006~nU5\u0509y;c\nT\u0011G`i\bHrCwg\u0003_O\u0010k;\u00165H@~f\u000eO\rI|~l";
        objectArray[118] = "B)H-\u0017s\\.^cp\u014c\"'\\-\u001d5Ys\\,\u0014N";
        objectArray[119] = "8\u001aJUpp&\u001d\\\u001b\u0017\u053bX\u0014^Uz6#@^TsM";
        objectArray[120] = "<\u0006o\r;4+\rg0\u0537Kj\u000fb\f1sb\u001e5\r";
        objectArray[121] = "zS(\u0004|=mX 9\u0206BzJcFrz~OzP\u001b\"r@(^&<uVf9";
        objectArray[122] = "%\nwf\u0017\u00062\u0001\u007f[\u0182y \u0016y$M\u00130\u0001\"dp\u00134W9f\u001a\u0003#\fy[";
        objectArray[123] = "\u0011_o\u0007cm\u0006Tg:\u0141\u0012\u0012Re^<\"\u0018R8\\\u0004u\u000fFgU`y\u000fO#:h}EYf\nb}\u0018[^";
        objectArray[124] = "7u\n>]^%iB?g\u001d3iF, \rZaTz\u0003[jkT'\u0001c7u\n>]^%iB?g";
        objectArray[125] = "nk\u0018D\u0016&= VD)\u0216\u00043\u0003ODc\u007fg\u0003NM\u0018";
        objectArray[126] = "\u0004eH}\n2\u0012wM+p6\u0002b.)\u0014$\u0002\u001eJ9\u001e2\u0002x\u0017/@>o";
        objectArray[127] = "\n\t=Z\u0007,\u0004\u001f-Wn5\u0004\u001c6A\u0002\u0007PXk\u001fQP\n\t=Z\u0007,\u0004\u001f-Wn";
        objectArray[128] = "R\u0005Jf}$\u0016\u0003@-E)W\u0003La(\rW\u0007]}$)Vn\u001c-{=J\u000fL%  Bn";
        objectArray[129] = " ,]=\u0015B:n\t?g\u0017!nX0\n%/wO9g\u0012#\"_/\u001cF##VT";
        objectArray[130] = "3^Uf\u001dK%LP0g\u01c4X\u001f\u001c;\bJeL\u0000g\u001d b\u001c\u0015:\u0005Z'\u0015\u0017\"g";
        objectArray[131] = "{@\u001eoI\u0013yW\u0017d8'ECK,U\u0017>\u0017K-\\l";
        objectArray[132] = "=hL<\u0001q*cD\u0001\u000f\u000emt@s\u0016w74A~f1,7\u000fq\u001fkl6\u0002\u0001";
        objectArray[133] = "3\u001dx\u0014e\u00021\u001fv\u001a\u0006~\u0000!Vc\\:3\u001dx\u0014e\u00021\u001fv\u001a";
        objectArray[134] = "42p?+\n7q/:S\u001e<iN46T0t5`6U9\u000f'8b\b&ts8c\u0001]";
        objectArray[135] = "8\u001d\u000b\u0005H|iZPY6\u04a0\u0004\\F\u0004\u0007:<\r\u0001_[";
        objectArray[136] = "lJj?%XzXoi_\u03e8\u0007\u000b#b0Y:X?>%3";
        objectArray[137] = "+6ie\u001fL<=aX\u00153(;c<@\u0003\";>>xT5/a7\u001cX5&%XDNte&`\u0015\t/9X";
        objectArray[138] = "Yi(F\tN\tas[\u0001/\f8mA\tT\rY,\u0000\u0016N\u0002#i\t\u0014V`";
        objectArray[139] = "\u0003fj@33\u0001u{XK6XloWKg\u0005suX1\"\fqm:";
        objectArray[140] = "m-\u0000\u0015r+)6\u0005\u0016\u000b\u0125\u0016i\u001b\u0004wu'n\u0016G2\u0014";
        objectArray[141] = "hB\u0015G/\u00194\u0014\u0016\u0005!#\u000fb-\"\u0010t\u0018m5>\u0014g\u0010b2(\u001aeQ\u0011\u0010\u00116N7L\u0006O:";
        objectArray[142] = "\u000bbRY0-[7]EU:\u0001`R@\u000b=\u0001zV<:8\n8W^8l\\};";
        objectArray[143] = "\u0012SN\u0004C(\u0005XF9\u024aWG\b\u0007XF-\u0002\u0001\u0005@$";
        objectArray[144] = "\u0018t\u001e4\n D\"\u001dv\u0004\u001a\u007fT&Q5M{P$@5@vD?E<[}Lb6\u0001tJp\u0004k\u0017*F";
        objectArray[145] = "TC:7VR\u0017G\"d<\nFD<3P8\u0014\u0001bi\ro[Q>j\u0007^[Y\"%<";
        objectArray[146] = "3{\u001dJ\u000een6\u0010XP\u0007e'\u0011eYfe*\u0011%]b;'\u0016^\tb:.m";
        objectArray[147] = "kFHR*Qi\u0018@\u000eU\u000bb\nQX996K\n\u000finf\u0013\u0000R.\u00152\u0013\u0001[U\u0002`MU\u0007e\b`\u0010W?";
        objectArray[148] = "=\u00018&K\u001c>Bg#3\u00183G\u0006-VB9G}yVC0<o!\u0002\u001e/G;!\u0003\u0017T";
        objectArray[149] = "\u001ano\"_\u0014\br'#eH\u0011j\u00004\u0001T\u001a\u001622^MO&82\u0003Ow";
        objectArray[150] = "7\u0011.\f;\u0006kAyP={k\u0013o\t<\u0017YD,UjF\u000e\u001fuY$\u0004pC+\u000bd{b\u0011(\rcKh\u0011u\u000f[\u001c\u007f\u0005*\u0006?\u0010\u007f\fni1\u00051\u0001.\u0003!\u0012jA\u0013";
        objectArray[151] = "6\b\u0003\u0014b\u001b/M\u0004M\u000fD\"I<\u001f~+uL\u0011\u0019bM(ZO\u0015\u000f";
        objectArray[152] = ",|0+xZ;w8\u0016\u014b%y'yw}_<.{o\u001f";
        objectArray[153] = "`\u001f\u0000\u001d\u0006@w\u0014\b \u01e1?0\u0010OZ\u0019Q2\u0003^Ba";
        objectArray[154] = "\u00071\u0010!tW\u000b1\u0019e\u001bV\r<\u000b\u007fwdYxZ('3Z1\u000bwq\u000e\t-Wb\u001b";
        objectArray[155] = "I\u001blG\u0000l^\u0010dz$\u0013@\u00011\u0019\u0019jX\u0014f@";
        objectArray[156] = "oZ\u0018N)=+R\u0017Cx\r\t*8c[\roZ\u0018N)=+R\u0017Cx";
        objectArray[157] = "\u0019p3eC\u0001\u000e{;X\u0450~\u001cl='\u0019\u0014\f{fg$\u001a\u000elsaHO\u001b+nX\u001eG\u000es`\"[N\fk\u0002";
        objectArray[158] = "+\u001dF/{M#\f\u0011.\u0016\ro\n3wru+\u001dF/{M#\f\u0011.\u0016O+\u000e\u001bql\n\"\f\u0003\u0013";
        objectArray[159] = "\u001b\u0003\u0011{~2\f\b\u0019F\u04ddM\u001d\u0004\u0011+b6I\u0004\u0010\"";
        objectArray[160] = "\rkk\u0004R\u0002X~,\u0019k\u000b\u0004ou\u0012\u00079U\"*MRn\rkk\u0004R\u0002X~,\u0019k\n\u0011mdL\u0007_\u0004*yu";
        objectArray[161] = "DF\u0016\u0013\u0001FSM\u001e.\u009d9PHVG\u001aRBX\u0016B";
        objectArray[162] = "h\u001be\u0011Q&p\u000e2H/:c\u001fi\u0015C\b3Z5N\u001f_i\u001ad\u000e\u00115m\\8\u0010/";
        objectArray[163] = "ft\u0016\u000ew\u000fxs\u0000@\u0010\u00d3\u0006y\u0019\u0000o\u000fli\u000e[/2";
        objectArray[164] = "QY5>k\u000eSN<5\u001a\u038eo_jw~I_Uj*|q";
        objectArray[165] = "p9=}\f{!~f!r\u0192L-h}\u001f87yh|\u0016C";
        objectArray[166] = "QU\u0017),XF^\u001f\u0014\u0578'RX\u001dps\u0017XX@r";
        objectArray[167] = "\u0012#!$\u001ejV%+o&c\u00004\u0014\u0010l\f\u0001'u;\u001e<\u000b'(9&`\u0002s*g\u0016j\u0002.(_JcV,vo@c\u000b.N";
        objectArray[168] = "F|]*\u0000JQwU\u0017\u01945EqWs_\u0005Oq\nqgRXeUx\u0003^Xl\u0011\u0017\u000eP\u0018s\u0017lZP\u0019zl";
        objectArray[169] = "\u0004g\nfl6\u000b\"N4\u0000?\u0018$:wa\n\u0018>\u0019gz\u000b\t1\tg\u0000!\u0007`K2~,\u0007:I\n";
        objectArray[170] = "\u000bHg}=\"\t[veE)YYy`)\u001b\b\u001e#9E [\u001e}?u*[C\u007f\u0007)#\u000fA!7##RC\u0019k*wP\u001d)a**R%uh~(\f\u0015\u007fh#*4Iv<!t\u0004Cva#L\u000e\u001caf'6K\u0015c~E";
        objectArray[171] = "\r|?jK\u001e\u0005mhk&MSq\u007f?G@OTn'&\u001cMyh;@A['dV\u001cWTxikOK\bm\u0003";
        objectArray[172] = "Wf.\u0011K7M$z\u00139pX=<\u0015~`10$ITuJd$H]\u000eWf.\u0011K7M$z\u00139";
        objectArray[173] = "%\r\u000e\\e^2\u0006\u0006a\u0491!&\u0000\u0004\u0005:\u0011,\u0000Y\u0007";
        objectArray[174] = "\u0018p\u0010\u0013\u0013Y\u000f{\u0018.\u018a&McAA\u001e\u001b\u001e\u007f\u001dT";
        objectArray[175] = "\u000fR&\"]\u001f\u0018Y.\u001f\u04e4`Y[+#WXQJ|\"";
        objectArray[176] = "6&\u0016P\u0002X\u007fcJQ\u0006?jq[O\u001dSX#\u001f\u001eB\u0007\u000flNMD\u0004>lFQ\u000b?6%E\u001eD\u0006kz\u001d^\u0002?6&\u0016P\u0002X\u007fcJQ\u0006?";
        objectArray[177] = "qh\u0001&N2fc\t\u001b\u022dM'e\r~I0{5Z\"O";
        objectArray[178] = "!M<L;+}\u001b?\u000e5\u0011Fm\u0004)\u0004FDi\u0010(\u001eX^x\u0001=\rPQ\u007f\u00173\u000f\u0011\"].\u001f$w\u007fKp\u0013";
        objectArray[179] = "\u001e\u001c\u0011^\u0017\u0006E\u0016\u0013Bt\u02b5#\u0014\u0018\u0004\u0010\u0000\u0013\u001e\u0018Y\u00128";
        objectArray[180] = "tKQ%?osF\u0012`^55GF%3\u0011+[W9\u00003$VH#^g#IJeo,>\u0011\u0011?^14PP0f51IFYg4=CT2$.(F\u001fY";
        objectArray[181] = "}\\)`h>jW!]\u012cA/Z~<l\u007ftP| \u000f\u007fx\u000ej,p}o\u0007a]";
        objectArray[182] = "MV\u0017Muk\u0018CPPLbDR\t[ P\u0015\u001eS\u0000|\u0007MV\u0017Muk\u0018CPPL";
        objectArray[183] = "b;HNE\u0005u0@s\u0558zg'F\f\u001f\u0010w0\u001dL\"@|9\u0016\u0019\u001f\u0013`e\u0003sF\u0002s(@\u001f\u0013\u001745y";
        objectArray[184] = "v\n*m$\"*\\)/*\u0018\f.\u0007\u0002\nU\u001f?\u0001\u001c\u0010D\u000e*\u0012\u0014\u001fC\u000e%\u0019Uor6^jh;t=]$";
        objectArray[185] = "Jl*pP!Dz:}98Dy!kU\n\u0012=p7\u0005]HcqsF#\u0014=#39>\u0011b=2\u00001[x<\f";
        objectArray[186] = "\u0014(GM\u001ceEo\u001c\u0011b\u0090(<\u0012M\u000f&Sh\u0012L\u0006]";
        objectArray[187] = "z~'[|u/k`FE|sz9M)N!?d\u0010~\u0019{{+C{&`h\"DE}fx(\u0013)(s?5*";
        objectArray[188] = "\u0001@\bA[0\u001b@\u001d\u000f<c\u0019J\u0000\u0012k1I\u0016[~Ej\u0014\u0018\u0003C_j\u0001V";
        objectArray[189] = "?\u0006\u0015pn\nnAN,\u0010\u03e1\u0003\u0012@p}IxF@qt2";
        objectArray[190] = ",=iu-\u001e!=3w\u0015\u0005031,y7bw`r$`ds35u\r=~/rt`gv)*w\u001a\"\u007f+2\u0015";
        objectArray[191] = "=H+\u001a\u001a\u000b*C#'\u02c2t1\u0012}[CM>XgZ}\u001d7\u001bw\\\u0006I7\u001a~'\u0014\u0011cGa\\@\u0011bN\u001aK\u0012O6\u0012*A\u0012\u00124*#\u0018\u0017L2HjNL\u0005l*";
        objectArray[192] = "DhIW\nk\u000bfTVa\u03d1t'\u0012C\u001ezL&KRZ";
        objectArray[193] = "qWf.CvcG&+?\u01bf\n\u0004z9Eed\u0006i(]\u001d0\u0002o&]gu\u000bm>?";
        objectArray[194] = "6\f[T]s2\tBB4 >\u001bLsS*?\u000bhW4'6LE\u0013\u0004-6\u0011G+X$b\u0013\u0019\u001bR$?\u0011!";
        objectArray[195] = "/]p<W>8Vx\u0001\u03daA,Pze\bq&P'g0{1_.k\r(-\u0003;\u0001";
        objectArray[196] = "P\u0019\\\u000f\f\u000e\\\u0019UKc\u0004V\u0005CZ4P\u000bS\u0019\u000ec\rF\u0013\u001eY\u0007\u0001F\u001aZ";
        objectArray[197] = "8qoM\u0000-!4h\u0014mr,0MB\t`,L)R\u0003v,*tD]zA";
        objectArray[198] = "n-r7p=y&z\n\u0472B}4sti#xw=g\u0017";
        objectArray[199] = "\u0005(^]Bi\u0012#V`\u01b8\u0016\u0006%T\u0004\u001d&\f%\t\u0006%,S2\u000e\u0002_iZ0\u0016`";
        objectArray[200] = ";i\u001d\u0002lT8*B\u0007\u0014^;$#\f{\u00006l\u0013\u0006{]4TO\u000f/_jdE\u000fr]R8L[p\u0003b2L\u0006r;";
        objectArray[201] = ":z\u0005Qg4-q\rl\u0424K5\u007fE]gv+xS\u0013\u0000\"0)Y\u0017{v0(Pli.duO\u0017=.e|4Vq+:r\t\u0005mw/\u0018P\u0014~:lt\u0005\u00019'U";
        objectArray[202] = "eM\u001f\u0006@h&\u0015A\u001a~6c\u001b\u000b\u000b\u00020ev\u001cYFie\f\t\u0004\u0006)\u001f";
        objectArray[203] = "A\u0002\u0013+F.\u0011\nH6NO\u0003_Q\u000eL)\u0014_W5G 8SK(!v\u0012K\u0010h\u001c\"\u0014@\u0013&!u\u0001\\F9G(\u0017\u0002JT\u001bv\u0000SO.^\u007f\u0002K-";
        objectArray[204] = "d3^D&78e]\u0006(\r\u0003\u0013f!\u0019Z\u0013\u0000k7\bL\u001a\u001ck8\u0011@\u0001\u0000c7\u000fZ\u001a\u001c\"F-c67D\u001b;=:";
        objectArray[205] = "Eu`\"v4R~h\u001f\u00e5K\u0010f1p{vCzme\u0011";
        objectArray[206] = "w\u001b%#%Sg\f~c\u0018Pq\t\u001afaWv\b|;w\tze -xVwXs1$C\u001d";
        objectArray[207] = "v%f\u0003lAt2o\b\u001d\u0444Hu'\u0011rTu&;Mg>";
        objectArray[208] = "4*\t\u0016y\u000bgaG\u0016F\u01bb^w\u0018\u0017\"\rn}\u0018J 5";
        objectArray[209] = "['#;\r8\u0006j.)SZ\r{/\u000473\u0007'>/Lg\u0007&7T";
        objectArray[210] = "K\u0018 \u0019X\u0012O\u001d9\u000f1KB\u000f7\u0016vD$\u000f5]U\u0012\u0014\u00055\u0000W*H\fa\u0002\t\u001aB\f<\u00001";
        objectArray[211] = "71\\/0Kfv\u0007sN\u044f\u000b%\t/#\bpq\t.*s";
        objectArray[212] = "xzC\fq\u0019w?\u0007^\u001d\u0010d9g\u000b|\u0004r\"F;a\u0016b&<Y%Ag;E]`\u001fk{<";
        objectArray[213] = "`\u001cz`{s0\u0014!}s\u0012\"A8Q{t%,\u007f~bn8\u001dxs!+Y\u0016}g}p#Stee\u0012";
        objectArray[214] = ";\u0004n}dE<\t-8\u0005\u001fi\u0003\\`~\fd\fa\u0001i\u001b;\u0001(1c\u001bf\u0003\u0010;t\u0014o\u000f-hhHze";
        objectArray[215] = "?YqG\u0017^!^g\tp\u03ba_WeG\u001d\u0018$\u0003eF\u0014c";
        objectArray[216] = "6g  ^s!l(\u001dUv0zNgPt!h}AT|%\u0005pgU1\"ncr\tgYdw-Fs'8)\u007f\u0006\f0` pBwd`!y9e<4|fB1<5u\u001dUcba)-_c?c\u0011'Hl6o,tT0#\u0005xx\ba\"~,x\thYlt,Tw\"8t-]\f0` pBwd`!y9";
        objectArray[217] = "/\u000eV\u0016{\u0014~I\rJ\u0005\u0134\u0013\u001a\u0003\u0016hWhN\u0003\u0017a,";
        objectArray[218] = "w\u001a{w3xo\u000f,.Md|\u001ews!V-^,+|\u0001}\r,pu1w\rqrMm~Ys,}g~\u0004q\u0014!n*\u0006/$+nw\u0004\u0017x\":uZ'r\"gwb--5`s\u0018h$7x\u0011";
        objectArray[219] = "\u0011%\u007f^l\"A-$CdCSx=jl'OoA\u0018;\"Y*q\\3-T{A\u001b2;Iw;^;9Q\u0015";
        objectArray[220] = "q\u0006\u001d\u001cBP2\u0002\u0005O(\bc\u0001\u001b\u0018D:2@AC(W7\u0005\u001a\u001dR\u0012>\u0007\u0002\u007f";
        objectArray[221] = "$\u001dYE'\u0002&\nPNV\u0460\u001a\u001e\f\u0006;\u0006aJ\f\u00072}";
        objectArray[222] = "$esFdlx3p\u0004jV^A^)_\u0010AMF:W\u001fFMI1\u0016owu2B+;q~1\f";
        objectArray[223] = "J[5KA\u0011I\u0018jN9\u001bB\u0000\u000b@\\ON\u001dp\u0014\\NGfbL\b\u0013X\u001d6L\t\u001a#\u000fn\u0018T\u0005X[n\u0019]~";
        objectArray[224] = "\u001bw\u001c\u001bEVXm\t\u001e\u000e=Mp\u0012=ZLZ}+\u001fBGCv\u0015rRR\u0019yVBXRD{nKUXRy\nO\u000eS\u001d!n";
        objectArray[225] = "\fEG\u001aVr\u0003\u000f]\u001bh\"\u0004\u0016M\u001e\u0014KV\u0013\u0018\u0018\u00079\r\u000f\u001a\t\u000eKU\f@\t\u0002v\u0006\u0010\u001c\u001ch";
        objectArray[226] = "W\u0015\u0011\u001dt._\u0004F\u001c\u0019l\u0003\u001bJ_t\u0016T\u0007CJtp\t\u0011\u001dF\u0019,\u0017\u0010FL\u007fq\u0001NJ!";
        objectArray[227] = "\\B\tdvQ\u001c\u0006\r#=o\u0000\u0016M?!\u00032D\fewSe\tK<x\f]\u000bI2vo\\BSnxV\u0001\u001d\u000b.>o";
        objectArray[228] = "27\u0018?52%<\u0010\u0002\u01a6M40\u0018o)6`0\u0019f";
        objectArray[229] = "I\u00003.$\fY\u0017hn\u0019\u001dB\faQu\t\u0018\u001a4a\u007f\tE\u0018\f";
        objectArray[230] = "qo\u0014UJ(*e\u0016I)\u0519Lg\u001d\u000fM.|m\u001dRO\u0016";
        objectArray[231] = "OI\u001bb,XGXLcA\u000b\u0012ON$AZOZF<;\u001fFX^^";
        objectArray[232] = "C\u0003x^\u0019uM\u0015hSplM\u0016sE\u001c^\u001a[/\u0018@\t\u001a\u001bsM\u001a4I\u0007/Xp";
        objectArray[233] = "x\u0001$N\f}h\u0016\u007f\u000e1vn\u0012aXMph\u007fv\n\t)h\u0005cWIi\u0012";
        objectArray[234] = "L\u0001l8\u0016\u001b\\\u00167x+\u0018J\u0013\u001a#Oq\u001fC\"?N\u0017XB2~\u0011q\u001c\u000e3(ALO\u0012o=+";
        objectArray[235] = "<\u000fnxM=+\u0004fE\u044bBi\u001c?*@\u007f:\u0000c?";
        objectArray[236] = "Gi\u001db!xE~\u0014iP\u0509y|F\u007f+?\u001f8@u`\u0007";
        objectArray[237] = "Q\u001fm{^\u0011\u001e\u0011pz5\u04b6aP6oJ\u0000YQo~\u000e";
        objectArray[238] = "7C\u0002a\u001d\u0006 H\n\\\u048ay4N\b8BI>NU:";
        objectArray[239] = "\\%K^l\u0017\u001f!S\r\u0006ON\"MZj}\u001fc\u0017\u0000\u0006\u0015N WEh\u0017]1O=";
        objectArray[240] = ";Mzg7@?\u0016q(o$mKc^?Zk@tz\u0003$mJp(?Fo\u001e&mS";
        objectArray[241] = "k&\u000b%I\u001a|-\u0003\u0018\u0465e\u007f;@wWZ; Et";
        objectArray[242] = "\u0010x\u0018!&/\u0007s\u0010\u001c\u019bP\u001c\"N`\u007fi\u0013hTaAjFbH~;/O`P\u001c";
        objectArray[243] = "g\u001c\u0019G\u00042:Q\u0014UZP1@\u0015y>9;\u001c\u0004SEm;\u001d\r(";
        objectArray[244] = "'\f`91WtG.9\u000e\u04eaM\u0001c3?\u0017uP$hci";
        objectArray[245] = "~NB7*FiEJ\n\u03ff9}CHnu\twC\u0015lMU~\u0017\u00172}_~J\u0015\n";
        objectArray[246] = "W\u0015\u001do\u0002k\u001cR\u001c|\u0013\u0000\u0005K\u0018v$g\u0013M\r\f\u0003oUOI<\to\bMq`\u0000;\n\u0013Aj\u0000f\b+";
        objectArray[247] = "`\u001a\byO2w\u0011\u0000D\u015cM6\u0013\u0005xEu>\u0002Ry";
        objectArray[248] = "\u0007=\fK\u0011\u000e\u0017*W\u000b,\u000f\n;BsBdT\u007fBLI\u0002\u0013~R\r\u0016d\u0007=\fK\u0011\u000e\u0017*W\u000b,";
        objectArray[249] = "jI\u0002\u0000*E}B\n=\u04df:bZH\u0004\"^nZA@MVj\u0010W\u0005}\\jMU=";
        objectArray[250] = "5i\u000b\u007f]Ei7Y?\"^9s[gNln>\u0007;\u001a;;tA\u007fK\u0003?qXi\"Z2?D\u007f\\\u0006lm\u0004\u0000";
        objectArray[251] = "\u000f\u000fQ\u0003fZ\u0007\u001e\u0006\u0002\u000b\r[\u0018m\u0005r\f]\t\u000bXdRQdWFe\t[\u0002\nP;\u00056";
        objectArray[252] = "($e`s>,a;l3Gtq'nj+F#c>3|\u0011x#p|~}-67aG";
        objectArray[253] = "=hnA\\a>+1D$k=%PJA?9.+\u001eA>0U9F\u0015c/.mF\u0014jT<5\u0012Iu/h5\u0013@\u000e";
        objectArray[254] = "~*`\u0000H\u001a.\";\u001d@{+`7\u0000`\u001f6b>!B\u0010;}$\u007f\u0016\u00115s%\u0014U\u000b vn\u007f@\u0017(%2\u001dBC~`^\u0010C\u0014xv<\u0012\u0017B=\u001adFW\u001a%`!OU\u0002G";
        objectArray[255] = "HAH;*/XV\u0013{\u0017$Yr\u0012<k4\"\u0005\u0006$x/\u001fV\u001axmE";
        objectArray[256] = "I\tm&j*^\u0002e\u001b\u048fUI\u0010&ddmM\u0015?r\ro\u001f\u0013=yw*\u0016\u0011%\u001b";
        objectArray[257] = "A\u0006Z\fiMV\rR1\u04572B\u000bPU6\u0002H\u000b\rW";
        objectArray[258] = "oI!`QExB)]\u027f:=Ov<U\u0004fEt 6\u0004j\u001bb,I\u0006}\u0012i]\tW~Qh3\u000bDoI\u0010gGZoA-4[\u0006z+";
        objectArray[259] = "+f5Nt')q<E\u0005\u04c9\u0015e`\rh#n1`\faX";
        objectArray[260] = "*\fZk#\u0004=\u0007RV\u0452{)\u0001P2|K#\u0001\r0";
        objectArray[261] = "UvA\u0012wzB}I/\u03cb\u0005\u0001u\u000eSq4\u0006xM\u0016";
        objectArray[262] = "o\u0001'5}5g\u0010p4\u0010u+\u0016\u001b3ic=\u0007}n\u007f=1j!p~f;\f|f jVPbg{`0\rt9w\r";
        objectArray[263] = "I1{;i\u001bJr$>\u0011\bGV,5p\u001dFwE0tEMw>dtDD\f,< \u0019[wx<!\u0010 ";
        objectArray[264] = "'\u0013\u001e&aJdK@:_\u001c1Dpx&\u001b6E\u0016%0E:(J3?\u001a7\u0015\u0019/c\u000f]";
        objectArray[265] = "CXc )WAOj+Xh}^<i<\u0010MT<4>(";
        objectArray[266] = "q\u0017bnG2f\u001cjS\u012fMr\u001ah7\u0018}x\u001a55";
        objectArray[267] = "^4x\u000e\u000b;I?p3\u03beD\b=u\u000f\u0001|\u0000,\"\u000e";
        objectArray[268] = "\u0011\"b@BVR8wE\t=G%lqXME,ZND[D3\u0010\u0010U^Mt![H\u0006\u0016.\u0010FUR\u0017$rD\u0001\u0004RH\u007fEV\u0002D*}\u0011\u0000G(q}I@\f\u0014qh\u0010\u0001O(";
        objectArray[269] = "\u0010;e4\u0016#Lk2h\u0010^L9$1\u00112~ngmFd);#+\t7\u0011?&2\u001f^F87n\u001a<Dla+v";
        objectArray[270] = ":qpR\u0001Ha2zJ\u001d%l!jo\u0013@{({N1Lh,{4C\u001c;w&\n\u0003X?0m4";
        Object[] objectArray2 = objectArray;
        objectArray[271] = "\n\u007fT2VQ\u001dt\\\u000f\u0419.\tr^k\t\u001e\u0003r\u0003i1B\n&\u00017\u0001H\n{\u0003\u000f\rSU,\u001b7\\\u0014\u000epe";
    }

    private static Class calcClass_285(long l, long l2) {
        Class<?> clazz = null;
        int n = IllegalStateExceptionUtil2.calcInt_328(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IllegalStateExceptionUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_3[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_855(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_856(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_857(long l, long l2) {
        int n = IllegalStateExceptionUtil2.calcInt_328(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_3[n];
            int n2 = string.indexOf(8);
            Class clazz = IllegalStateExceptionUtil2.calcClass_285(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IllegalStateExceptionUtil2.calcClass_285(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IllegalStateExceptionUtil2.calcField_855(clazz3, string2, clazz2)) != null) {
                    IllegalStateExceptionUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IllegalStateExceptionUtil2.calcField_856(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IllegalStateExceptionUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IllegalStateExceptionUtil2.calcClass_285(277671241078584L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_855(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_856(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_857(long l, long l2) {
        int n = IllegalStateExceptionUtil2.calcInt_328(l, l2);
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
                String string2 = listOfString_3[n];
                int n3 = string2.indexOf(8);
                clazz3 = IllegalStateExceptionUtil2.calcClass_285(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IllegalStateExceptionUtil2.calcClass_285(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IllegalStateExceptionUtil2.calcMethod_855(clazz, string, clazz2, n2, classArray2)) != null) {
                        IllegalStateExceptionUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IllegalStateExceptionUtil2.calcClass_285(277671241078584L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IllegalStateExceptionUtil2.calcMethod_856(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IllegalStateExceptionUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IllegalStateExceptionUtil2.calcClass_285(277671241078584L, 0L);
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

    private static MethodHandle calcMethodHandle_285(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fc' || c == 'v' || c == 'T' || c == '\u00da') {
                field = IllegalStateExceptionUtil2.calcField_857(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'v' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IllegalStateExceptionUtil2.calcMethod_857(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_351(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IllegalStateExceptionUtil2.calcMethodHandle_285(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_372(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IllegalStateExceptionUtil2.class, "calcObject_350", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(IllegalStateExceptionUtil2.class, "calcInt_327", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(IllegalStateExceptionUtil2.class, "calcObject_351", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

