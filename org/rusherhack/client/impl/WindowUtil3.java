/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.common.collect.Lists;
import java.awt.Color;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase$WindowSide;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.ui.window.content.component.ComboBoxComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.CustomFont;
import org.rusherhack.client.impl.IFeatureUtil;
import org.rusherhack.client.impl.ListViewUtil2;
import org.rusherhack.client.impl.ListViewUtil3;
import org.rusherhack.client.impl.RIGHTBOTTOMMode;
import org.rusherhack.client.impl.SettingUtil4;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.WindowUtil2;
import org.rusherhack.client.impl.render.IllegalStateExceptionUtil3;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class WindowUtil3
extends WindowHandlerBase {
    private IGraphic iGraphic;
    private ContextAction contextAction;
    private static final int CONST_3956;
    private static final int CONST_3957;
    private final ListViewUtil2 listViewUtil2;
    private ComboBoxComponent comboBoxComponent;
    private int intValue;
    private static final int CONST_3961;
    private final WindowUtil2 windowUtil2;
    private ListView$Column listViewColumn;
    private Window window;
    private WindowView windowView;
    private int intValue_1;
    private ComboBoxComponent comboBoxComponent_1;
    private IGraphic iGraphic_1;
    private List<ContextAction> list;
    private IGraphic iGraphic_2;
    private static final int CONST_3971;
    private static final int CONST_3972;
    private final ListViewUtil3 listViewUtil3;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public WindowUtil2 getWindowUtil2() {
        long l = longValue ^ 0x127D6FD1E343L;
        return this.windowUtil2;
    }

    @Override
    public WindowViewHandlerBase getViewHandler() {
        long l = longValue ^ 0x9219A6A2BL;
        return this.listViewUtil3;
    }

    /*
     * WARNING - void declaration
     */
    private Window calcWindow(double d, double d2) {
        long l = longValue ^ 0x7913EC388B5AL;
        WindowUtil3 windowUtil3 = this;
        Iterator iterator = Lists.reverse(RusherHackAPI.getWindowManager().getVisibleWindows()).iterator();
        int n = IFeatureUtil.getInt_91();
        while (iterator.hasNext()) {
            void var3_4;
            void var1_3;
            Window window;
            Window window2 = (Window)iterator.next();
            while (super.isElementHovered(window = window2, (double)var1_3, (double)var3_4)) {
                window2 = window;
                if (n == 0) continue;
                return window2;
            }
        }
        return null;
    }

    @Override
    public void renderElement(Window window, RenderContext renderContext, double d, double d2) {
        block4: {
            WindowUtil3 windowUtil3;
            block5: {
                long l = longValue ^ 0x24727F2354E2L;
                windowUtil3 = iDraggable;
                List<Window> list = RusherHackAPI.getWindowManager().getVisibleWindows();
                IDraggable iDraggable = list.get(list.size() - (5 >> 2));
                int n = IFeatureUtil.getInt_91();
                if (n == 0) break block4;
                if (!window.equals(iDraggable)) break block5;
                float f = windowUtil3.getScale();
                if (n == 0) break block4;
                if (((Boolean)SettingUtil4.CONST_3938.getValue()).booleanValue()) {
                    IllegalStateExceptionUtil3.illegalStateExceptionUtil3.doVoid_319();
                    Window window2 = window;
                    float f2 = (float)window2.getX() * f;
                    float f3 = (float)window2.getY() * f;
                    float f4 = (float)window2.getWidth() * f;
                    f = (float)window2.getHeight() * f;
                    float f5 = f2;
                    IllegalStateExceptionUtil3.illegalStateExceptionUtil3.doFloat(f5, f3, f5 + f4, f3 + f);
                    IllegalStateExceptionUtil3.illegalStateExceptionUtil3.doVoid_320();
                    IllegalStateExceptionUtil3.illegalStateExceptionUtil3.setInt_16((Integer)SettingUtil4.CONST_3939.getValue());
                }
            }
            super.renderElement(window, renderContext, d, d2);
        }
    }

    public WindowUtil3(SettingUtil4 jsonSerializable) {
        long l = longValue ^ 0x5FD0CE2CAE69L;
        WindowUtil3 windowUtil3 = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        JsonSerializable jsonSerializable3 = jsonSerializable = windowUtil3;
        JsonSerializable jsonSerializable4 = jsonSerializable;
        JsonSerializable jsonSerializable5 = jsonSerializable;
        JsonSerializable jsonSerializable6 = jsonSerializable;
        JsonSerializable jsonSerializable7 = jsonSerializable;
        JsonSerializable jsonSerializable8 = jsonSerializable;
        ((WindowUtil3)jsonSerializable8).iGraphic = null;
        ((WindowUtil3)jsonSerializable8).iGraphic_1 = null;
        ((WindowUtil3)jsonSerializable7).iGraphic_2 = null;
        ((WindowUtil3)jsonSerializable7).list = null;
        ((WindowUtil3)jsonSerializable6).intValue = 3 >> 2;
        ((WindowUtil3)jsonSerializable6).intValue_1 = 3 >> 2;
        ((WindowUtil3)jsonSerializable5).contextAction = null;
        ((WindowUtil3)jsonSerializable5).window = null;
        ((WindowUtil3)jsonSerializable4).windowView = null;
        ((WindowUtil3)jsonSerializable4).listViewColumn = null;
        ((WindowUtil3)jsonSerializable3).comboBoxComponent_1 = null;
        ((WindowUtil3)jsonSerializable3).comboBoxComponent = null;
        JsonSerializable jsonSerializable9 = jsonSerializable;
        JsonSerializable jsonSerializable10 = jsonSerializable;
        ((WindowUtil3)jsonSerializable).listViewUtil3 = new ListViewUtil3((WindowUtil3)jsonSerializable10, (WindowUtil3)jsonSerializable10);
        JsonSerializable jsonSerializable11 = jsonSerializable;
        JsonSerializable jsonSerializable12 = jsonSerializable;
        ((WindowUtil3)jsonSerializable9).listViewUtil2 = new ListViewUtil2((WindowUtil3)jsonSerializable12, (WindowUtil3)jsonSerializable12);
        JsonSerializable jsonSerializable13 = jsonSerializable;
        ((WindowUtil3)jsonSerializable).windowUtil2 = new WindowUtil2(2);
        ((WindowUtil3)jsonSerializable).windowUtil2.setRIGHTBOTTOMMode(RIGHTBOTTOMMode.BOTTOM);
        try {
            JsonSerializable jsonSerializable14 = jsonSerializable;
            long cfr_ignored_0 = 0x37DB55401FCA1B4EL ^ l;
            long cfr_ignored_1 = 0x655D38B8D969B508L ^ l;
            long cfr_ignored_2 = 0x1FA90523824BD08CL ^ l;
            ((WindowUtil3)jsonSerializable14).iGraphic = new VectorGraphic("rusherhack/graphics/cross.svg", 52, 52);
            JsonSerializable jsonSerializable15 = jsonSerializable;
            long cfr_ignored_3 = 0x445129378A1C7361L ^ l;
            long cfr_ignored_4 = 0x3A3DEFB45B63F4A5L ^ l;
            long cfr_ignored_5 = 0x7B31F3F3C09438CDL ^ l;
            ((WindowUtil3)jsonSerializable15).iGraphic_1 = new VectorGraphic("rusherhack/graphics/pin.svg", 64, 64);
            JsonSerializable jsonSerializable16 = jsonSerializable;
            long cfr_ignored_6 = 0x5FCF2DDEBAA62028L ^ l;
            long cfr_ignored_7 = 0x7B31F3F3C09438CDL ^ l;
            long cfr_ignored_8 = 0x7B31F3F3C09438CDL ^ l;
            ((WindowUtil3)jsonSerializable14).iGraphic_2 = new VectorGraphic("rusherhack/graphics/pin_alt.svg", 64, 64);
            return;
        }
        catch (IOException iOException) {
            long cfr_ignored_9 = 0x3C4A278E93E8C0FCL ^ l;
            Object[] objectArray = new Object[4 ^ 5];
            objectArray[3 & 4] = iOException;
            JsonConfigurationUtil.CONST_4230.error("Failed to load window icons", objectArray);
            return;
        }
    }

    private void doDouble_7(double d, double d2) {
        int n;
        WindowUtil3 windowUtil3;
        double d3;
        double d4;
        double d5;
        IRenderer2D iRenderer2D;
        WindowUtil3 windowUtil32;
        int n2;
        block13: {
            block15: {
                double d6;
                block14: {
                    block12: {
                        double d7;
                        block11: {
                            Iterator<ContextAction> iterator;
                            long l = longValue ^ 0x43A9B2D6C456L;
                            n2 = IFeatureUtil.getInt_91();
                            WindowUtil3 windowUtil33 = windowUtil32 = iFontRenderer;
                            iRenderer2D = windowUtil33.getRenderer();
                            IFontRenderer iFontRenderer = windowUtil33.getFontRenderer();
                            d5 = 0.0;
                            d4 = 1.0;
                            Iterator<ContextAction> iterator2 = iterator = windowUtil33.list.iterator();
                            while (iterator2.hasNext()) {
                                ContextAction contextAction = iterator.next();
                                if (n2 != 0) {
                                    iterator2 = iterator;
                                    d3 = iFontRenderer.getStringWidth(contextAction.name()) + 10.0;
                                    d5 = Math.max(d5, d3);
                                    d4 += iFontRenderer.getFontHeight() + 1.0;
                                    continue;
                                }
                                break block11;
                            }
                            double d8 = ((double)windowUtil32.intValue + d5) * (double)windowUtil32.getScale() - (double)Globals.Minecraft.method_22683().method_4486();
                            d6 = d8 == 0.0 ? 0 : (d8 > 0.0 ? 1 : -1);
                            if (n2 == 0) break block12;
                            if (d6 <= 0) break block11;
                            WindowUtil3 windowUtil34 = windowUtil32;
                            windowUtil3 = windowUtil34;
                            windowUtil34.intValue = (int)((double)((float)Globals.Minecraft.method_22683().method_4486() / windowUtil34.getScale()) - d5);
                            break block13;
                        }
                        d6 = (d7 = ((double)windowUtil32.intValue_1 + d4) * (double)windowUtil32.getScale() - (double)Globals.Minecraft.method_22683().method_4502()) == 0.0 ? 0 : (d7 > 0.0 ? 1 : -1);
                    }
                    if (n2 == 0) break block14;
                    if (d6 <= 0) break block15;
                    d6 = Globals.Minecraft.method_22683().method_4502();
                }
                windowUtil32.intValue_1 = (int)((double)((float)d6 / windowUtil32.getScale()) - d4);
            }
            windowUtil3 = windowUtil32;
        }
        double d9 = windowUtil3.intValue;
        d3 = windowUtil32.intValue_1;
        iRenderer2D.drawRectangle(d9, d3, d5, d4, ColorUtils.transparency(2 & 5, 0.8f));
        int n3 = n = 3 ^ 3;
        while (n3 < windowUtil32.list.size()) {
            ContextAction contextAction = windowUtil32.list.get(n);
            d4 = d3 + 1.0 + (double)n * (iFontRenderer.getFontHeight() + 1.0);
            n3 = d == d9 ? 0 : (d > d9 ? 1 : -1);
            if (n2 == 0) continue;
            if (n3 >= 0) {
                double d10 = d - (d9 + d5);
                n3 = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                if (n2 == 0) continue;
                if (n3 <= 0) {
                    n3 = d2 == d4 ? 0 : (d2 > d4 ? 1 : -1);
                    if (n2 == 0) continue;
                    if (n3 >= 0) {
                        double d11 = d2 - (d4 + iFontRenderer.getFontHeight());
                        n3 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                        if (n2 == 0) continue;
                        if (n3 <= 0) {
                            iRenderer2D.drawRectangle(d9, d4 - 1.0, d5, iFontRenderer.getFontHeight() + 2.0, RusherHackAPI.colors().primaryColor().getValueRGB());
                            windowUtil32.contextAction = contextAction;
                        }
                    }
                }
            }
            int n4 = 3 >> 1;
            iFontRenderer.drawString(contextAction.name(), d9 + 2.0, d4 + 1.0, -1);
            n3 = ++n;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void renderElements(RenderContext var1_3, double var2_4, double var4_5) {
        block32: {
            block33: {
                block40: {
                    block39: {
                        block38: {
                            block31: {
                                block37: {
                                    block35: {
                                        block34: {
                                            var6_6 = WindowUtil3.longValue ^ 138964117992761L;
                                            var12_7 = this;
                                            v0 = IFeatureUtil.getInt_90();
                                            v1 = var12_7;
                                            var9_8 = v1.getRenderer();
                                            var10_9 = v1.getFontRenderer();
                                            var1_3.pose();
                                            var9_8.isBuilding();
                                            v1.contextAction = null;
                                            v1.window = v1.calcWindow(var2_4, var4_5);
                                            v1.windowView = null;
                                            v1.listViewColumn = null;
                                            v1.comboBoxComponent_1 = null;
                                            var8_10 = v0;
                                            var11_11 = RusherHackAPI.getWindowManager().getVisibleWindows();
                                            if (var8_10 == 0) {
                                                if (((Boolean)SettingUtil4.CONST_3938.getValue()).booleanValue() && !((Boolean)SettingUtil4.CONST_3920.getValue()).booleanValue()) {
                                                    block30: {
                                                        IllegalStateExceptionUtil3.illegalStateExceptionUtil3.doVoid_319();
                                                        var0_1 = var12_7.getScale();
                                                        v2 = var13_13 = var11_11.iterator();
                                                        while (v2.hasNext()) {
                                                            var14_15 = var13_13.next();
                                                            if (var8_10 == 0) {
                                                                v2 = var13_13;
                                                                v3 = var14_15;
                                                                var15_16 = (float)v3.getX() * var0_1;
                                                                var16_18 = (float)v3.getY() * var0_1;
                                                                var17_19 = (float)v3.getWidth() * var0_1;
                                                                var18_21 = (float)v3.getHeight() * var0_1;
                                                                v4 = var15_16;
                                                                IllegalStateExceptionUtil3.illegalStateExceptionUtil3.doFloat(v4, var16_18, v4 + var17_19, var16_18 + var18_21);
                                                                continue;
                                                            }
                                                            break block30;
                                                        }
                                                        IllegalStateExceptionUtil3.illegalStateExceptionUtil3.doVoid_320();
                                                    }
                                                    IllegalStateExceptionUtil3.illegalStateExceptionUtil3.setInt_16((Integer)SettingUtil4.CONST_3939.getValue());
                                                }
                                                super.renderElements(var1_3, var2_4, var4_5);
                                            }
                                            if (var8_10 != 0) break block32;
                                            if (Globals.Minecraft.screen == null) break block33;
                                            var9_8.begin(var1_3.graphics(), var10_9);
                                            v5 /* !! */  = var12_7.comboBoxComponent;
                                            if (var8_10 != 0) break block34;
                                            if (v5 /* !! */  == null) break block35;
                                            v5 /* !! */  = this = var12_7.comboBoxComponent;
                                        }
                                        if (!v5 /* !! */ .isOpen()) break block35;
                                        v6 = this;
                                        var13_14 = v6.getX();
                                        var15_17 = v6.getY();
                                        var17_20 = v6.getWidth() + 12.0 + 2.0;
                                        var19_22 = v6.getHeight();
                                        var21_23 = (double)v6.getOptions().size() * var19_22;
                                        var9_8.drawRectangle(var13_14, var15_17 + var19_22, var17_20, var21_23, Color.BLACK.getRGB());
                                        v7 = var11_12 = 3 & 4;
                                        while (v7 < this.getOptions().size()) {
                                            block36: {
                                                var23_24 = this.getOptions().get(var11_12);
                                                var21_23 = var15_17 + var19_22 * (double)(var11_12 + (3 >> 1));
                                                v8 = var2_4 == var13_14 ? 0 : (var2_4 > var13_14 ? 1 : -1);
                                                if (var8_10 != 0) break block31;
                                                if (var8_10 != 0) break block36;
                                                if (v8 < 0) ** GOTO lbl-1000
                                                cfr_temp_0 = var2_4 - (var13_14 + var17_20);
                                                v8 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                if (var8_10 != 0) break block36;
                                                if (v8 > 0) ** GOTO lbl-1000
                                                v8 = var4_5 == var21_23 ? 0 : (var4_5 > var21_23 ? 1 : -1);
                                                if (var8_10 == 0) {
                                                    if (v8 >= 0) {
                                                        cfr_temp_1 = var4_5 - (var21_23 + var19_22);
                                                        v8 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                                        if (var8_10 == 0) {
                                                            ** if (v8 > 0) goto lbl-1000
lbl-1000:
                                                            // 1 sources

                                                            {
                                                                v8 = 4 ^ 5;
                                                                ** GOTO lbl89
                                                            }
                                                        } else {
                                                            ** GOTO lbl85
                                                        }
                                                    } else {
                                                        ** GOTO lbl84
                                                    }
                                                }
                                                break block36;
lbl84:
                                                // 2 sources

                                                ** GOTO lbl-1000
lbl85:
                                                // 2 sources

                                                break block36;
lbl-1000:
                                                // 4 sources

                                                {
                                                    v8 = 0;
                                                }
                                            }
                                            var24_25 = v8;
                                            if (var24_25 != 0) {
                                                var9_8.drawRectangle(var13_14, var21_23, var17_20, var19_22, var12_7.getWindowColor(this.getWindow()).getRGB());
                                            }
                                            v9 = var24_25;
                                            if (var8_10 == 0) {
                                                if (v9 != 0) {
                                                    v9 = -1;
                                                } else {
                                                    5840118179294821452L ^ var6_6;
                                                    v9 = -5592406;
                                                }
                                            }
                                            var10_9.drawString(var23_24, var13_14 + 2.0, var21_23 + 1.0, v9);
                                            v7 = ++var11_12;
                                        }
                                    }
                                    v10 = Globals.Minecraft;
                                    if (var8_10 != 0) break block37;
                                    if (v10.screen != RusherHackAPI.getThemeManager().getWindowsScreen()) break block38;
                                    v10 = Globals.Minecraft;
                                }
                                v8 = v10.method_22683().method_4495();
                            }
                            var0_2 = v8;
                            Globals.Minecraft.method_22683().method_15997(2);
                            var12_7.windowUtil2.render(var1_3, var2_4, var4_5);
                            Globals.Minecraft.method_22683().method_15997(var0_2);
                        }
                        v11 = var12_7;
                        if (var8_10 != 0) break block39;
                        if (v11.list == null) break block40;
                        v11 = var12_7;
                    }
                    v11.doDouble_7(var2_4, var4_5);
                }
                var9_8.end();
                return;
            }
            var12_7.list = null;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public IFontRenderer getFontRenderer() {
        long l = longValue ^ 0x5018EE4461EFL;
        int n = IFeatureUtil.getInt_90();
        CustomFont customFont = CustomFont.customFont;
        if (n != 0) return customFont.getVanillaFontRenderer();
        if (customFont.isToggled()) {
            customFont = CustomFont.customFont;
            if (n != 0) return customFont.getVanillaFontRenderer();
            if (((Boolean)customFont.booleanSetting_1.getValue()).booleanValue()) {
                return CustomFont.customFont.getFontRenderer();
            }
        }
        customFont = CustomFont.customFont;
        return customFont.getVanillaFontRenderer();
    }

    @Override
    public WindowContentHandlerBase getContentHandler() {
        long l = longValue ^ 0x5D24F9B1F7ECL;
        return this.listViewUtil2;
    }

    @Override
    public int getFramePadding(WindowHandlerBase$WindowSide windowHandlerBase$WindowSide) {
        int n;
        block0: {
            long l = longValue ^ 0x783E07D5D20DL;
            WindowUtil3 windowUtil3 = this;
            n = 3 >> 1;
            if (windowHandlerBase$WindowSide != WindowHandlerBase$WindowSide.TOP) break block0;
            n += 12;
        }
        return n;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void renderWindowFrame(Window var1_1, double var2_2, double var4_3) {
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
     * Exception decompiling
     */
    @Override
    public boolean consumeMouseClick(double var1_3, double var3_4, int var5_5) {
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
     * Exception decompiling
     */
    @Override
    public boolean consumeElementMouseClick(Window var1_1, double var2_2, double var4_3, int var6_4) {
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
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    public boolean isElementHovered(Window iDraggable, double d, double d2) {
        long l = longValue ^ 0x2D28A617C641L;
        WindowUtil3 windowUtil3 = iDraggable2;
        IDraggable iDraggable2 = iDraggable;
        iDraggable = windowUtil3;
        if (((WindowUtil3)iDraggable).window == iDraggable2) {
            return 5 >> 2;
        }
        return false;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        WindowUtil3.longValue = VectorUtil.calcUtil3_2(-4429901464133775583L, 3174330926161732245L, MethodHandles.lookup().lookupClass()).calcLong_10(134769419021096L);
                        WindowUtil3.listOfObject = new Object[183];
                        WindowUtil3.listOfString_2 = new String[183];
                        WindowUtil3.doVoid_1062();
                        WindowUtil3.map = new HashMap<K, V>(13);
                        var11 = WindowUtil3.longValue ^ 131861243398850L;
                        var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            v2 = v2;
                            v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[5];
                        var18_4 = 0;
                        var17_5 = "N\u00ff;raP\u0019\u0017K\u0082\u0006\u00ba\u0018\u00ff\u00a7\n\u00ad~\u00d5\u00dd\u0082X0\u00e6wk\u0013Z^\u00c8\u00f9\u008a5\u009e\u00af\u00d9}\\\u00e2\u00c6\u00f7{\u009fAnC\u0019\u00068)\u00ef\u00b7\u00ef:\\\u00fd\u0086iQ\u00e6a\u0080P\u00d7\u00d3\u00eb\u00f0\u00b4\u00c0\u00db\u00d2\u00c4g;\u00db\u00e6s\u00ee\u00b5\u00d4\u0091h(\u0089\u008c#Y\u00a6\u008c\u00f3\u0097zs\u0002&\u00ef\u00a2\u0016x\u00b3VL\u001f\u0095%8E\u008b\u00ae\u00e0\u00dd\u00d7\u00e3nM:\u0001|\u000f\u00a3\r\u00bb\u00c5\u00cb\u00e6\u0099\u00db\u00a2+\u0017\u00ac\u008b>\u00e2\u00ce\u00f5\u00ac\u0096\u00cc\u008e\u00dbw\u0018\u0016{8\u0010\u00bau\u00dci\u00d3\u00daO\u0080\u0017\u00ecV\u001c\u00a3\u009b\u0094";
                        var19_6 = "N\u00ff;raP\u0019\u0017K\u0082\u0006\u00ba\u0018\u00ff\u00a7\n\u00ad~\u00d5\u00dd\u0082X0\u00e6wk\u0013Z^\u00c8\u00f9\u008a5\u009e\u00af\u00d9}\\\u00e2\u00c6\u00f7{\u009fAnC\u0019\u00068)\u00ef\u00b7\u00ef:\\\u00fd\u0086iQ\u00e6a\u0080P\u00d7\u00d3\u00eb\u00f0\u00b4\u00c0\u00db\u00d2\u00c4g;\u00db\u00e6s\u00ee\u00b5\u00d4\u0091h(\u0089\u008c#Y\u00a6\u008c\u00f3\u0097zs\u0002&\u00ef\u00a2\u0016x\u00b3VL\u001f\u0095%8E\u008b\u00ae\u00e0\u00dd\u00d7\u00e3nM:\u0001|\u000f\u00a3\r\u00bb\u00c5\u00cb\u00e6\u0099\u00db\u00a2+\u0017\u00ac\u008b>\u00e2\u00ce\u00f5\u00ac\u0096\u00cc\u008e\u00dbw\u0018\u0016{8\u0010\u00bau\u00dci\u00d3\u00daO\u0080\u0017\u00ecV\u001c\u00a3\u009b\u0094".length();
                        var16_7 = 48;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = WindowUtil3.calcString_1091(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "h\u00c3C\u0017-\u00d1\u008c[\u00beM85\u00ddy\u00c3\u00ef\u0019\u0096\u009f3\u00a2f0\u00b7\u00b2\u00c3\u00b4\u00bf\u00a0X\u00a0\u00a8\u00bcS\u00c7\u00aa\u00a0\u0089\u00d7\u00e0\u00be\u00d0\u00f0\u00f9\u00de%4r\u00f2\u001c\u001887k\u000678\u0081\tt\u00aeCB\u0095\u00d0][\u00de\u0080\u00a91\u00baMIo:\u001cj|\u00c8p\u00af\u00b1\u00a0\u00ff!\u0004gW\u00e4j\u00b3\u007f\u00988\u00075Z\u00dc\u00bf\u00d9]\u0005\u00db#\u0093\u000b\u00b7\u0017S\u0095y\u0093";
                            var19_6 = "h\u00c3C\u0017-\u00d1\u008c[\u00beM85\u00ddy\u00c3\u00ef\u0019\u0096\u009f3\u00a2f0\u00b7\u00b2\u00c3\u00b4\u00bf\u00a0X\u00a0\u00a8\u00bcS\u00c7\u00aa\u00a0\u0089\u00d7\u00e0\u00be\u00d0\u00f0\u00f9\u00de%4r\u00f2\u001c\u001887k\u000678\u0081\tt\u00aeCB\u0095\u00d0][\u00de\u0080\u00a91\u00baMIo:\u001cj|\u00c8p\u00af\u00b1\u00a0\u00ff!\u0004gW\u00e4j\u00b3\u007f\u00988\u00075Z\u00dc\u00bf\u00d9]\u0005\u00db#\u0093\u000b\u00b7\u0017S\u0095y\u0093".length();
                            var16_7 = 56;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = WindowUtil3.calcString_1091(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                WindowUtil3.listOfString = var20_3;
                WindowUtil3.listOfString_1 = new String[5];
                WindowUtil3.map_1 = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[9];
                var3_13 = 0;
                var4_14 = "\u00db\u00c7\u00d4\u00cf6\u00d8b\u008a\u009f\u00d3u\u00e0#\u001d\u0089\u00ecl$*v\u00d0h\u00b6P\u00ff\u00de\u001d`9\u00de\u0001:\u00aa\u00b2am:\u001c/!\u00c4+\u00b1\u00ee\u00aa\u00e6\u0005\u00ff\u00f4\u0002\u0093\u00feV%][";
                var5_15 = "\u00db\u00c7\u00d4\u00cf6\u00d8b\u008a\u009f\u00d3u\u00e0#\u001d\u0089\u00ecl$*v\u00d0h\u00b6P\u00ff\u00de\u001d`9\u00de\u0001:\u00aa\u00b2am:\u001c/!\u00c4+\u00b1\u00ee\u00aa\u00e6\u0005\u00ff\u00f4\u0002\u0093\u00feV%][".length();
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
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "!\u0089\u00dc\u0089\u00ea\u008ch\u0013\u0082D\u00bb\u0002\u00cef \u0087";
                    var5_15 = "!\u0089\u00dc\u0089\u00ea\u008ch\u0013\u0082D\u00bb\u0002\u00cef \u0087".length();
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
lbl94:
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
lbl107:
                // 1 sources

                ** continue;
            }
        }
        WindowUtil3.listOfLong = var6_12;
        WindowUtil3.listOfInteger = new Integer[9];
        var11 ^ 8595593497490581873L;
        WindowUtil3.CONST_3961 = 12;
        var11 ^ 3155714443302637036L;
        WindowUtil3.CONST_3971 = 7;
        var11 ^ 2043415101834433386L;
        WindowUtil3.CONST_3972 = 8;
        var11 ^ 4106844020384579656L;
        WindowUtil3.CONST_3957 = 10;
        var11 ^ 2043415101834433386L;
        WindowUtil3.CONST_3956 = 8;
        WindowUtil3.listOfString_2[6] = "java/lang/Boolean";
        WindowUtil3.listOfString_2[11] = "java/lang/Integer";
        WindowUtil3.listOfString_2[15] = "java/lang/Void";
        WindowUtil3.listOfString_2[30] = "java/lang/Double";
        WindowUtil3.listOfString_2[41] = "java/lang/Float";
    }

    private static Exception calcException_12(Exception exception) {
        return exception;
    }

    private static String calcString_1091(byte[] byArray) {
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

    private static String calcString_1092(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2C07;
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
            WindowUtil3.listOfString_1[n2] = WindowUtil3.calcString_1091(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1332(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = WindowUtil3.calcString_1092(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1522(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1326(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x67A;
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
            WindowUtil3.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1327(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = WindowUtil3.calcInt_1326(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1523(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1328(long l, long l2) {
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
            case 0 -> 26;
            case 1 -> 42;
            case 2 -> 25;
            case 3 -> 58;
            case 4 -> 36;
            case 5 -> 43;
            case 6 -> 3;
            case 7 -> 46;
            case 8 -> 53;
            case 9 -> 12;
            case 10 -> 20;
            case 11 -> 18;
            case 12 -> 34;
            case 13 -> 15;
            case 14 -> 4;
            case 15 -> 31;
            case 16 -> 59;
            case 17 -> 32;
            case 18 -> 9;
            case 19 -> 45;
            case 20 -> 6;
            case 21 -> 11;
            case 22 -> 17;
            case 23 -> 47;
            case 24 -> 56;
            case 25 -> 23;
            case 26 -> 35;
            case 27 -> 1;
            case 28 -> 24;
            case 29 -> 13;
            case 30 -> 63;
            case 31 -> 14;
            case 32 -> 2;
            case 33 -> 39;
            case 34 -> 49;
            case 35 -> 21;
            case 36 -> 55;
            case 37 -> 60;
            case 38 -> 48;
            case 39 -> 16;
            case 40 -> 38;
            case 41 -> 41;
            case 42 -> 27;
            case 43 -> 52;
            case 44 -> 40;
            case 45 -> 50;
            case 46 -> 62;
            case 47 -> 0;
            case 48 -> 28;
            case 49 -> 8;
            case 50 -> 61;
            case 51 -> 51;
            case 52 -> 7;
            case 53 -> 44;
            case 54 -> 22;
            case 55 -> 5;
            case 56 -> 30;
            case 57 -> 33;
            case 58 -> 37;
            case 59 -> 57;
            case 60 -> 10;
            case 61 -> 19;
            case 62 -> 29;
            default -> 54;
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
        WindowUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1062() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "9my\u0017Y8%w{KC,5t0ZD?31m\\_9?qy\u0017x(\"kwWL";
        objectArray[1] = ":&mJK\u00141)|\u0005*\u001a:\"x_";
        objectArray[2] = "N\nH\u001e^aR\u0010JBDuB\u0013\u0001S@}D\u0016[\u001eEyQ\u0014\u0001\u00ca";
        objectArray[3] = "lo-`'rpu/<=f`vd-:uf39+!sjs-`\u0017hlq//;Tfi>';`";
        objectArray[4] = "\u0019Z)? 9\u0005@+c:-\u0015C`r>%\u0013F:?3<\u001f\u0006<t<(\u0013Z`w=\"\u0002\u0006\u0007W=\"\u0002z+\u007f6)\u0004M<";
        objectArray[5] = "\n\u0019T\r<$\u0001\u0016EBP'\u000f\u0014G\r|";
        objectArray[6] = Boolean.TYPE;
        WindowUtil3.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "2\u0015T0\u00048.\u000fVl\u001e,>\f\u001d}\u001a$8\tG0\u0017=4IU{\u00179(\u0015V0\u001b\"9\u0012_{X\u00192\u0000Tr\u0013,?\u000bVS\u0019)(\u000bV";
        objectArray[8] = "\t&c\u0000tN\u0015<a\\nZ\u0005?*MjR\u0003:p\u0000oV\u00168*\u0566";
        objectArray[9] = ":\u000f\u0015%$X1\u0000\u0004jOL3\u000b\u00130c[>";
        objectArray[10] = "\u001d%t\u001e}.\u0001?vBg:\u0011<=Sc2\u00179g\u001ef6\u0002;=\u04ba";
        objectArray[11] = Integer.TYPE;
        WindowUtil3.listOfString_2[11] = "java/lang/Integer";
        objectArray[12] = "'w9\bAn;m;T[z+npE\\i-+2IT|!k9\bzW'b";
        objectArray[13] = "7/\u00102h.< \u0001}\u00156/'\b4";
        objectArray[14] = "\u0011\u0002\u000b\u0019\u001a+d\"\u0000\u0016\u000bd\u0005,\u000b\u001d\u000f>q";
        objectArray[15] = Void.TYPE;
        WindowUtil3.listOfString_2[15] = "java/lang/Void";
        objectArray[16] = "g\"\u000460\u0015{8\u0006j*\u0001k;M{.\tm>\u00176#\u0010a~\u0016ql\u0017a>\u0007w5Nk?\rl'\u0018|~ w,\u0014m(\u0017Y!\u0014a?\r";
        objectArray[17] = "FV}\u001ch.ZL\u007f@r:JO4Qv2LJn\u001cs6YH4\u04c0";
        objectArray[18] = "t{\u007fw*\u0003ha}+0\u0017xb6:4\u001f~glw1\u001bke6\u0278";
        objectArray[19] = "Qi( 9lMs*|#x]pam'p[u; *iW5:genWu+a<7Hr*yeUWh;X\"|I?\fa'lSu";
        objectArray[20] = "b\u001e5\u0003R\t~\u00047_H\u001dn\u0007|NL\u0015h\u0002&\u0003A\fdB'D\u000e\u000bd\u00026BWRn\u0003<YE\u0012yB1BM\fb\u00027CTRN\u0003?OO>b\u0014\u0011BM\fb\u00027CT";
        objectArray[21] = ";)*$Fl'3(x\\x70ciXp159$Ui=u?oZ}1)cmFx$3$i\u001aP\u0013),z\\p7";
        objectArray[22] = "rvrU\u001d\u0004nlp\t\u0007\u0010~o;\u0018\u0003\u0018xjaU\u000e\u0001t*s\u001e\u000e\u0005hvpU\u0018\u0018s`z\fA&tjq\u0014\u0018";
        objectArray[23] = ";lIr0\u0012%dS=R\u000e\"y";
        objectArray[24] = "\u0019'P}(w\u0005=R!2c\u0015>\u001906k\u0013;C}3o\u00069\u0019\u008c";
        objectArray[25] = "\u0016Uz\u0000Q{\nOx\\Ko\u001aL3ML|\u001c\t~ANc\u0018Iy\u0000Fv\u001aBmZJa\u0017T3jJ}\tFiMKK\u0001Dx^Wg\u0016I";
        objectArray[26] = "J\u0014#-\u001aqV\u000e!q\u0000eF\rj`\u0004m@\b0-\u0437";
        objectArray[27] = "LsC_p\u0015PiA\u0003j\u0001@j\n\u0012m\u0012F/H\u001ee\u0007JoC_N\u000fDfA\u0003";
        objectArray[28] = "#&\u0006d\n]?<\u00048\u0010I/?O)\u0014A):\u0015d\u0019X%z\u0007/\u0019\\9&\u0004d\u001bG!9\u0000$\u001c\u0006-&\u0006d1\\)93/\u001eM>1\u000f)\u001d";
        objectArray[29] = "@s\u0012|%F\\i\u0010 ?RLj[1;ZJo\u0001|6CF/\u0000;yDFo\u0011= \u001dYh\u0010%ydFo\u0011= eFd\u0002";
        objectArray[30] = Double.TYPE;
        WindowUtil3.listOfString_2[30] = "java/lang/Double";
        objectArray[31] = "7Iy>1)+S{b+=;P0s/5=Uj>\",1\u0015lu-8=I0B&2<^lS,2,^fd";
        objectArray[32] = ",&VcZ90<T?@- ?\u001f.D%&:EcI<*zD$\u0006;*:U\"_b ;_9M\"7zf$F(,#r\"F8&:E";
        objectArray[33] = "2\u001b+O&Z9\u0014:\u0000ZC6\u0014<LdS";
        objectArray[34] = "[e~\u000b|\u0014G\u007f|Wf\u0000W|7Fb\bQym\u000bg\fD{7\u049a";
        objectArray[35] = "g9k\u0012nX{#iNtLk \"_pDm%x\u0012}]ae~YrIm9\"uNHf/iN}Od.>x";
        objectArray[36] = "\u001c4Q\u0012\u001e\u0012\u0000.SN\u0004\u0006\u0010-\u0018_\u0000\u000e\u0016(B\u0012\r\u0017\u001ahDY\u0002\u0003\u00164\u0018u>\u0002\u001d\"SN\t\u0015A\u0002";
        objectArray[37] = "L[X\u001ce<PAZ@\u007f(@B\u0011Q{ FGK\u001cv9J\u0007J[9>JG[]`gt@QVx>kHQV{,Qk^Ar";
        objectArray[38] = "p\r;6\u0007Mm\u0018c\u0014F@u\u001e";
        objectArray[39] = "+\\\u00151y\u00147F\u0017mc\u0000'E\\|d\u0013!\u0000\u001bq\u007f\u00046H\u0013|n\u0012jg\"ve\u000f%L\u001ez";
        objectArray[40] = "-\u000f&rel1\u0015$.\u007fx!\u0016o?{p'\u00135rvi+S459\\.\u0018,9ym\u0000\u001c29";
        objectArray[41] = Float.TYPE;
        WindowUtil3.listOfString_2[41] = "java/lang/Float";
        objectArray[42] = "_\u000f\u0003#l]C\u0015\u0001\u007fvIS\u0016JnqZUS\u0011ywDCS'brGB(\u0010dr[";
        objectArray[43] = "\u000eX\u0019qX%\u0012B\u001b-B1\u0002AP<F9\u0004D\nqK \b\u0004\r&Y$\u0004GP\u0016}9\u000fN\u0011(g1\u000fK\u0019:X";
        objectArray[44] = "<h\rH2d\"`\u0017\u0007Ue3{\u001a]sc";
        objectArray[45] = "M\u0018$2$~A\u0010%ymrA\u001a$s-?M\u0018%p&rZY\u0005u0e]";
        objectArray[46] = "lOPoQNpUR3KZ`V\u0019\"ORfSCoBKj\u0013e4PSfO\u007f @PBm~";
        objectArray[47] = "G\u0014O?Z}[\u000eMc@iK\r\u0006rDaM\b\\?AeX\n\u0006\u0555";
        objectArray[48] = "+(\u0017?:`72\u0015c t'1^r$|!4\u0004?!x46^c-{ ?\u0002?\u0225";
        objectArray[49] = "\"Mw\u000e\u0007B>WuR\u001dV.T>C\u0019^(Qd\u000e\u0014G$\u0011eI[r!Z}E\u001bC\u0005^~D\u0019R?}qS\u0010";
        objectArray[50] = "AWRlGB]MP0]VMN\u001b!ZEK\u000bF'ACGKRl{BCGP0fRZQ\\,R";
        objectArray[51] = "StL^\\\u001bX{]\u0011;\u0019Mp]Z\u0000";
        objectArray[52] = "X[ek\u0013#X[r7\u001f,B\u0010r)\u001f9Ea\"vL";
        objectArray[53] = "-f&\f;(1|$P!<!\u007foA%4'z5\f(-+:4Kg)*q,Gg\u0014\u0016|$O,\u0010#z E,/";
        objectArray[54] = ";uy8DQ;undH^!>nzHK&O9%\u001e";
        objectArray[55] = "M\u0010\u000f6QrO\u000eFUZiP\u000b\u0010+C/D1\u001cyXv";
        objectArray[56] = "L[\u0012P;HL[\u0005\f7GV\u0010\u0005\u00127RQaWNb\u0010";
        objectArray[57] = "\u000e5+z!X\u000e5<&-W\u0014~<8-B\u0013\u000fle|";
        objectArray[58] = "0$6EG0,>4\u0019]$<=\u007f\bY,:8%ET56x\u0016\u0007Z'>:\"";
        objectArray[59] = "8~DD\u000b\u0013$dF\u0018\u0011\u00074g\r\t\u0015\u000f2bWD\u0018\u0016>\"V\u0003W\u0011>bG\u0005\u000eH\u0000eM\u000e\u0016\u0011\u001fmM\u000e\u0015\u0003%NB\u0019\u001cB\u0000eM\u000e\u0016\u0011\u0004eG\u000f";
        objectArray[60] = "\u0013kjaPQ\u000fqh=JE\u001fr#,NM\u0019wyaKI\fu#\u0174";
        objectArray[61] = "Z\u0002 aO\u0000F\u0018\"=U\u0014V\u001bi,Q\u001cP\u001e3aT\u0018E\u001ci\u028f";
        objectArray[62] = "1t\f\u0013JY-n\u000eOPM=mE^TE;h\u001f\u0013Y\\7(\u0018DKX;kE~W@1t\u0018";
        objectArray[63] = "u!hB\u0002$i;j\u001e\u00180y8!\u000f\u001c8\u007f={B\u0011!s}|\t\u0004%s=hB3>v<}?\u0015%n:a\u000b";
        objectArray[64] = "+<!\u0002Pw 30M3z55";
        objectArray[65] = "6OF`\u00146*UD<\u000e\":V\u000f-\n*<SU`\u000730\u0013G+\u00077,OD`\u0011*7YN9H\u0011<NH4\u0003\";QD\u0019\u000f-=RV";
        objectArray[66] = "O,},pV\u001d,$-\u000f]_\u0006x5bFI*\u001f/eZN{/zj\u0003\u001cF{!iV\u0019v..0\u0004$z\u007f07P\u001b%!$l<";
        objectArray[67] = "@B\u0012\u0013\"@D\u001aJ\u0012\u0019WA\u0000\u0016\u0011\u007f>O\u000e\u0019\nhQ\u0014A\u001b\f\u0019";
        objectArray[68] = "\u0001y+\u0019\u0012\b\u001eq&\\v\u0518~&$_\u0015TFm.DK";
        objectArray[69] = "\u001e\\+0yc\u0001T&u\u001d\u04b9a\u0003$v~?YH.m ";
        objectArray[70] = "@\u00171z\\n\u0001Xfq$`UI9{$3\u0000E%c_uT\u001c*b$1\u0005[af_qZZ;\u001dMnJ\u001b7%\u0019d\u0002OX";
        objectArray[71] = ",\\Sdz;n\u001f\u000ba@1;\u001bbd&,;\u000b:9 1n\u000b\u0005f~%5gSa2w9_\u0007kz#V";
        objectArray[72] = "Xf6CX \u000fuu\u001f%\u027dey\u007f\u0000@3\u000ekt\u0003A";
        objectArray[73] = "Bj\u0003~\r\u0005\u001c~Wut\u04d6{?\u0007\u007f\u0017\u001cCt\rdI";
        objectArray[74] = "$9\u0012g\tY{:\u0011c{N,):[\u001fK'?WkJD~mj";
        objectArray[75] = "~F_n@R>\u0019^4;F(\u0007y+AH#\u0014}6WU%{\u00132UN~\u0006O/[EE\u001fH1Q\u0014uJGh\u0003)";
        objectArray[76] = "w\u0006^W=V \u0015\u001d\u000b@\u0524J\u0018I\u00148\u001c+\u0013\u0014\u0018#";
        objectArray[77] = "\u0012el\u001fX\u0018H=/CQgD7mz_\u0003V7Kk|g\u001bdvU_\u0019@8hE6";
        objectArray[78] = "A\u0006dD|\u0011\u0016\u0015'\u0018\u0001\u0011\u0011\u0011z\u0017{&\u0018\u001as\u0017g\u0017|\u0019{Cx\r\r\u001d'\u0011?k\u0018\rg\u0011bR\u0005\u0011d\u001f\u0001\u000f\u0016\u0011|G1Z\u0019H.ze\u0001\u001a\u001d+J0\u000eCO\u0016\u0013e\u0019A\u0018.GoQ\u0015w";
        objectArray[79] = "\u0011\n\u0004*\u007f\u0014\u0004\u0006\u001c'\u000e\u02caa\u0001\u001c#u\u000e\u0005\u0001J~|o\u001a\u001dC`o\u000b\u001aK\u001ei\u000e\u0014\u0006B\u0000zj\u0014P\u001f\t\u001bu\bY\u0001\u001a\u007fu^\u0004\b{rj\u001d\\\u0015C&`U\bz";
        objectArray[80] = "c\b;z\u0004!*S)u\u0005M5\\-\u0015\u0019+6V.1#& \\<,xtcKj-\u00045<@+1x";
        objectArray[81] = "\u000b\u0016:Q\u0006v\u000f\u000f$\u000f9sW\u000b1\u0002P\u007fn\u00051\u0012T\u0019\f\f.WU&SR:\f9";
        objectArray[82] = "hIhq#McA(r\\NkJ<) Ik+*+g\u001cnB!#'\u001f\u0011";
        objectArray[83] = "2U\u0012wO\u0017eFQ+2\u02c3\u000f\u0014^.C\u0004qO\u00020S";
        objectArray[84] = "*h({x\\}7>w\u0014Y*-\u0010yuY'-Pp~P-l`%q\t\u007fQ";
        objectArray[85] = "nNeU>dz@s\u0003\u00072|\u0003K[j8|:~]n2|\u0005\u0017\u0002>7!\u0003{Ke%.\u0002\u0017";
        objectArray[86] = "U\b\u00105ro\u0015W\u0011o\tx\u0014\\\u0012Wun\u000fS\u0002\f8q\u0000RVqdl\u000eYmhcr\u0004\b]=l+V5\tfo~S\u0005\\i6,n\u0005Skx}\u0010^\u000fuh\u0014\n_\u000bf4$_PR4\t";
        objectArray[87] = "E\u0016nu\u000fK\u0004Y9~wB[K\u0007{\u0013]\u0000H?/\u0019\u0015T'";
        objectArray[88] = "\tm\"N\u000e]^~a\u0012s\u02384rk\r\u0016N_``\u000e\u0017";
        objectArray[89] = "QGi\u00147<\u0006T*HJ\u04bal\u000f&R;\"]Rv[!+";
        objectArray[90] = "=\"\u001fP\u0001e|mH[ym?z\tm\u0014j9z\u0010X\u001dlEw\u001cQ\u0013<u\"\u0013\bA\u0001!y\u0010]D1tvI\u000fye/u\u001c\nI0 ,N7\u001dk#yK\u0007Hdz+v\u0007Gf4z\b\\\u001bx$\u0013\u001fS\u000b<*+KYChE";
        objectArray[91] = "(C\u0011Ar\u007f!\u0019\u001fLl\u001ci\u0006\u001eG\u007ff`7\u0018Fqf\u0011E@_-rn\u001f\u0018\u001cq{\u0011";
        objectArray[92] = "\\\u0005\u0002\u007f\u00169XYP8p'_\u0014dg\u001c4Rh_l\u0016\"\u000fX\ncOp2";
        objectArray[93] = ":_\n<E\u000e?^Qe\u0016>f\tL:ARTX\fk\u001b>3ZW+O@h\u0006I;&";
        objectArray[94] = "|s\u001bo\nU|2B:Xh>/\u0005QZ\u0013$0\u0018mXhy\"\u00023[W&|\u0016h7\f/$\u00136\u0007Y }A\u000bS\u0002#(D;\u0006\rzzybS\u001ax-A6YR,B";
        objectArray[95] = "\u0006h~\u0006\u007fI\u001bvaYD\u001fd+gQ#\b\u0019wz_(3U\u007flX\u007fN\tbbSD";
        objectArray[96] = "x0\u0019I\u000f\u00059\u007fNBw\rzh\u000fj\u0016\u0007m\u0001\u0014D\u0011\u000b=1AKHY\u0000e\u001aH\u001d\\00\u0015\u0011Oadk\u0016DJQ1dO\u0016w\u0005jg\u001a\u0013GPe>H.\f\u00068z\u0011J\fPesp\u001eI\u0006qh\u000eE\u0015\u0018a\u0001\u0019J\u0005\\o9M@M\b\u0000";
        objectArray[97] = "'D\u001dFI*|\u000b\u001f@8??PsS\\7\u007fYK\u0007V\u007f+6";
        objectArray[98] = "r?\r\u0016R\u001f3pZ\u001d*\u0017pg\u001b>P\u0012rn\u0005\u001ap\u0016ar\r\u0017E\u001fg\u000e\nJW\u001ece\u0018AT\u001f\nj\u000e\u0017@F:?\u0001N\u0012{nd\u0002\u001b\u0017K;k[I*\u001f`h\u000eL\u001aJo1\\qN\u0011ldYA\u001b\u001e56d\u0018N\t7a\\LDAc\u000e";
        objectArray[99] = "\r5\u0000/_XZ&Cs\"M]8<vD^j)\u0014}OX]>r*\u001f_\t?\tj@^SD";
        objectArray[100] = "~l\u001e\u001fYIyl\u0018\u001b6Lx}C\u0005NYxyC\u0015G02*B\u000f_Niv\\\u001f6Ke,^\u001fRK3qW~\u0006\u000eeeL\u0000]R{u%";
        objectArray[101] = "7\u001f6%%dr\u001f3.Ce'\b\f.8k \u0010?\u0010\"l&\u0013-4Ce(J-t%0'\u00153O";
        objectArray[102] = "Kt/#\u0006aO,w\"=yH/'F\fzO-q;PgA&J";
        objectArray[103] = "25bf2\u00126i0!T\u0004:\u0013?x/\u000e\\1?mi\fde5%=c";
        objectArray[104] = "!\u001epSc\r\u007f\n$X\u001a\u0511\u0018Hu@c\bd\u0016a\u0014h";
        objectArray[105] = "n+\r~&x9t\u001brJinn2i't\u0003.\u0015jr~<qK~)\u0012jv\u0007,%*>|OxJ";
        objectArray[106] = "jP\u000beuLcA\u001alL^\n\u0019\u0012n+IwE\u000f` r;M\u0019gw\u000fgP\u0017lL";
        objectArray[107] = "p`A\rvx's\u0002Q\u000b\u054eM|\nKdn'+U]h";
        objectArray[108] = "\u000f.m)\u001eH\t:e  J\u001f;|B\u0019@\u0012!z~E\u0017O:\u0000";
        objectArray[109] = "\u0003J\u000f.\u001fqTYLrb`Y]\u0006m\u0007fs_\u0010u\u000fmB~\u001am\u0019fu_\u001c{\u0001\u000bPVDi\u0004zT\n\u0016.boT]\u0017-R:[\u0004E\u0010\u0006aXQ@ Sn\u0001\u0003} \\lOR\u0003{\u0000r_;Ap\u00193R\u0004\u001e.\rh>";
        objectArray[110] = "tZX tgaV@-\u0005\u0520\u0004\u001a\u0019vtuzAEhd\u001cmNU,j$9D\u001dx\u0005";
        objectArray[111] = "\u0018o\n}9iEy\u0006>E\u052cyiK=~r\u001f{\u001a}5";
        objectArray[112] = "\u000b=X\u0005:\u0013\u001e1@\bK\u04b1{$CFv\u0007CpI\u000e\"h";
        objectArray[113] = "!&ty\u0002\r'2|p<\t58_\u007fL\u0015\\\u007fyi\u0004\u0005c '}_i";
        objectArray[114] = "-5\r\u000eeW(b_\u0017\u001a\u0458\u00125_\u0012k\u000fln\u0003\f{f";
        objectArray[115] = "P8p'\u000bp\rb*o5+P\u007fjz~*VirzYNShw}\b~\u0006g./5*]d{*\u0005\u007fR=)\u0017\u0005pPsxi^,Nc\u0011+U5\u000fn.t\u000b!T\u0002";
        objectArray[116] = "L(=\u001aVbHto]0|O9H\u0002KkF,u%YvOE5\u0006^t\u00198i\u001bP\u007f\"";
        objectArray[117] = "Qn\u000f\u001bj\f\u0006k\u0006L\u0018\u001a\u001bp\f\b\u0018F\u0004d\fIe\u001a\u0019j\u0007rqO[;ZB\u007fJ\u0004kk\u001b|\u0005\\eSOvM\b\n";
        objectArray[118] = "M\u0007z!T\nHXd:8\u0000SFm\u0016\\\bQUf'd\u0002h_x[V\b\rAf*RT_\u0006\u00002\\\u0017\tW8fV_]8";
        objectArray[119] = "\b[XO|\u001b_H\u001b\u0013\u0001\u00b65FH\u0010p\u0011HPJ\u000b{";
        objectArray[120] = "`U\b\u0001\f,e\n\u0016\u001a`,t\u0016-\u001a\u0006/~\u00159\u001c\u0004$cj\u001c\u0016Y:\u007f\u001b\u0018J\u000b}\u0019\u0013\u0010@X<p\u0018\u0018\u0000[C";
        objectArray[121] = "\rD\u001d`pPZ\u001b\u000bl\u001c[\u001b:\u001dbz:\\\u001d\u001e7p\u0005\u0003C\nl\u001c";
        objectArray[122] = "\u0012Y3v\u000brP\u001aks1b\u0013:;qWn\u0004bfwJ;\u0004]9)^`h";
        objectArray[123] = "\bB\u000bR\u0003}\rCP\u000bPMT\u0014MT\u0007!fE\f\fZM\u0001GVE\t3Z\u001bHU`";
        objectArray[124] = "WjgOa[\u0000q~L[W\u0011Vp\u00194R\u0007f\u0017J;MRf(\u0015eY\t\n";
        objectArray[125] = "fyG!\u0017[9zD%eLni`|\u0003Odj?s\b\u001azsNwTH=\u0015";
        objectArray[126] = "\fa]\u0006i)\u0018oKPP\u007f\u001e,p\t6|\u0014/j\u00016y\u001c=Uh-{\u0017:I\u0006h{\u00121/";
        objectArray[127] = "C\bAUy2\u001c\u000bBQ\u000b%K\u0018hio @\u000e\u0004Y:/\u0019\\9";
        objectArray[128] = "\u0017o2\u001a&t@0$\u0016Je\u0017*\u0011\u0018.s\u0011*'\u0019J/\u001f8-N7s\u00026&u#z\bk%Mwp@?J";
        objectArray[129] = "l\u0016X\n\u0002wg\f__a&f\u000bxX\u0007%f\rOOa1:\u001eEM\u0005puIN5";
        objectArray[130] = "\u001as{29\u007fM`8nDd\\Oma!hA~Ik:h]oe\f*h\u001e{o}.4L<\th.cM?9=!:\u001f\u0002mf\"o\u001a28i{='>iw|i\u0018a7c'\u0005";
        objectArray[131] = "-*jCKpz9)\u001f6\u03b0\u00101&\u0018S1n5~@R";
        objectArray[132] = "\u001fo\u0002.\brMo[/w\u03cbtiZvN|\u00139\u001b)K\u0018\u001da\u0012t\u0018 IkZ w";
        objectArray[133] = "K\u0002vo\u0013\u0014I\u000b \r\u0005G\\9$i\u0017G ^!m\u0000P\u001c\u0002v0\u001b*";
        objectArray[134] = "BO3LU;F\u0013a\u000b3+Wlm^N1AN\n\tS1\u0014N5V\r%O\"";
        objectArray[135] = "\n)\u007fd0`\u000f($=cPV\u007f9b4<d.y2mP\u0003,\"s:.Xp<cS";
        objectArray[136] = "\u001bn\u000b\u0016qh\u001f2YQ\u0017|\u0012~I\u0002\\}\u0014hQ\u0002{\u0019\u0011iT\u0005*)Df\rW\u0017}\u001feXR'(\u0010<\no''\u0012r[\u0011|{\fb2SwbMo\r\f)v\u0016\u0003";
        objectArray[137] = "?W,ReJ\"K/\\\u0006\u001c!D%Yg\u0018 -d\u0001e\u000e%V\"U<\u0001$-";
        objectArray[138] = "b]7Yrk7RhGIvlMd&y3jN`X\"ot^\t";
        objectArray[139] = "Q\u001c=A\ts\u000f\biJp`\u0005\u000f\tQ\u0016n\f\u0017>v\u0017i\u0014):^\u001cb\u0012\u001e-8K2\u0015J,C\u000bm\u0014\u0010W";
        objectArray[140] = "IW3\n\u000e|\u001cXl\u00145{ZXw\u001cI}\\5p\u0010Xq\u0018Qv\u0004Px&";
        objectArray[141] = "0b>y\u0007\u00194>l>a\u00133sKz\b\u00071naoaT>t?l^\u000b``d\u0000\u0005\u00028e:0P\ra7\u0007d\u000b\u000e4271\u0004Wf\u000fnd\u0013U17:n[\u0001^";
        objectArray[142] = "$r\u0005\u001e2~saFBO\u01d1\u0019g\u001dF%9)2\u0012\u001fw\u0004}i\u0011Jr4(fH\u0018Om}qJOw9w9\u001e ";
        objectArray[143] = "Wbn'\u000e<\u0000q-{s\u0260jp-'K8\u001a\u007f~bK";
        objectArray[144] = "\u00035u\f&b\u00169m\u0001W\u016as,nOjvKxd\u0007>\u0019";
        objectArray[145] = "|zfcl\u0002fq\";Q\u0004`h\u000298\u000f`\u0014\"5i\u0010lp\"c4\u0019\r";
        objectArray[146] = "Drc#^7\u0013a \u007f#\u0174yn(eL!\u00139ws@";
        objectArray[147] = "\u001b\t\f$H0\u0006\u0015\u000f*+q\u0018\b\u0010O\u00123\u0013\u0002F=@hN\u0012\u0007O";
        objectArray[148] = "Kh|U\u0015\u0006\u001c{?\th\u0397vvlU\u0017G\u0010#c\n\t";
        objectArray[149] = "LmP\u0013D\rGe\u0010\u0010;.qF h;\u001dW4STR\u0016_tP";
        objectArray[150] = "\u001d? \u001bX\u0007H0\u007f\u0005c\u000e\u001f!\u001eT]\u0006\u00034`\u000f\u0001\u0018\u0013]'\b\u0003\u000b\ba{_^\u0010r";
        objectArray[151] = "w\u001c\u001fu\u0015-%\u001cFtj=q\u0010\u0011\u007f\u0010Gx\f\fy\t~e\u0010\u000fwj#v\u0010\u0017/ZvyIE\u0012\u000e-z\u001c@\"[\"#N}{\u000e5!\u0019E/\u0004}uv";
        objectArray[152] = "$#*\u0016 )el}\u001dX,'X>\u0010<!=t,qd-'*/N;s3qC";
        objectArray[153] = "g&13!<&if8Y4e~'\u000e43c~>;=5Xj$08>r\u0017<>?2\"'i1f`\u001fs223e/&=kaX{}>>dh.rglY<uq2iiiz(`T\"?'l90\"izeXdg?n~&?;!~\u001710+ep/e:c1\u001f";
        objectArray[154] = "5\u000bZ(^2rKP|\u0014Si]VyK?[\n\u0010'\u001ch\f\t\u0011#J0<\f\u0010x\u0013c\f";
        objectArray[155] = "~8\"\u0002\u0019\t)+a^d\u001aCw+S\u0019B96 Z\\s}2?AU\t<96\u0004d";
        objectArray[156] = "(|G%E\u0018nz\u001d()\u001e>m}OM\u001b5{\u0010\u007f\u0018\u0014l)-";
        objectArray[157] = "\u001d!U(\u000eOJ2\u0016ts\u0192 `\u0019q\u0002\\^;Eo\u0012";
        objectArray[158] = "\u0015mkJu\u0006\u0000asG\u0004\u042aemd\u00045\f\u001exh\u001c8";
        objectArray[159] = "\t\u001cgl_\"\r@5+9<\n\r\u001exX<\u0007\r^qS5\rLn$\\l_q";
        objectArray[160] = "h\u0010]+84?\u0003\u001ewE\u0228U\u0005Es/sePJ*}N1\u000bI\u007fx~d\u0004\u0010-E 8XVs4$d\n\u0011\u0015";
        objectArray[161] = "\u007fR\u007fh/$k\\i>\u0016vg\u0007j|m\u001d9\\cer~0\u0006mhl\u001d";
        objectArray[162] = "j?sj{9=,06\u0006\u019cWw?-6\u007flw=mt8";
        objectArray[163] = "m~Y]N\u0004j%N\u0015Vg\b\u0005qg\n[$xT\u0004\r\u000030L";
        objectArray[164] = "Xwl\\Rr]{\u007f_\u0000\t\u0004.c6Yc\u0007-.\u0006\fl^\u007f\u0013RWo\u000bz#\u0007X6YGw\\[c\\w\"S\u00021a";
        objectArray[165] = "Otky2\u0017Q1l.T\u0013[uR,0\u000fP\t<{3\u0003Twg'-\u0013=";
        objectArray[166] = "*k\f1X\b}4\u001a=4\r*.3&H\u0003 4\u000f^[\u0000y-O8\u000e\u000f&3t";
        objectArray[167] = "g8<\u000f\\\u0010e%\"Zl\u0016t:4\u0018\u0017\u0001\u0019+;\\\u0013W\u007f~4\u0003\rlv&g\u001dW\n#)8\u0003l";
        objectArray[168] = "9\u001e\u000bs\u0012\b~^\u0001'XinD\u0016&\f>9\u001aF\u007f`P9_@%\u001c\u0011fT\u00019";
        objectArray[169] = "%t~\u0016\b\u0019!(,Qn\u0013&e\t\b\u0005\u00150t+oR\b0!+P\rV$zG\u0006\n\u001avv\u007fR\u0000R\"\u0019";
        objectArray[170] = "\u0019q \u00115\u0013\u001d-rVS\u0003\f\\~\u0016>\u0018\u001ap\u0019\f9\u0004\u001d!)Y6]O\u001c}\u00025\bJ,(\rlZw y\u0013k\u000eH\u007f'\u00070b";
        objectArray[171] = "Q\u0011S<\f1TF\u0001%s\u01een\u0011\u0001 \u0002i\u0010J]>\u0012\u0000";
        objectArray[172] = "d5Z\u0006;\u00073&\u0019ZF\u0537Y*E\u0001?\u001b(.\u0019Sx";
        objectArray[173] = "\u0019r6i\u0013QNau5n\u0551$m\u007f*\u000bBO\u007ft)\n";
        objectArray[174] = "gULo]=l]\fl\";sK-\u0018hT.\t\u0010&K*uU\u000e6\"";
        objectArray[175] = "_#\u0019R\"\u0019\b|\u000f^N\u001c_f>\\\"\u000fR\u001a\u0005W(\u0019\u000f*PXqK2";
        objectArray[176] = ":<\u0000sY3%4\r6=\u0459E(\u00196\u0002`:)\u000e(\u0003";
        objectArray[177] = ",\u001e\u0012\n!b|_M\u000fEO\u0007xqt\u0000\u0005,\u001e\u0012\n!b|_M\u000f";
        objectArray[178] = "\u001aa\u0001ICI\\g[D/O\fp:#KJ\u0007fV\u0013\u001eE^4k";
        objectArray[179] = "\u0019*\u001d3\u0015VG>I8lEM99-\nVz(\u0011&\u0001PM?wqQW\u0019>\f1\u000eVCE";
        objectArray[180] = "\u0013>eZU-Lpj\u001e\u0003MOi\u0003\u001f\u0000=\u001bpbX@7O:";
        objectArray[181] = "x\n!vWi8U ,,}.K\u0012(Jn\u0003Z= LnCS6)F/s\u00069p\u0014\u0012";
        Object[] objectArray2 = objectArray;
        objectArray[182] = "Bl\u0005:\u001dIGm^cNy\u001e:C<\u0019\u0015,n\u0002mOF{g\u0001;\u000f\u0010\u0005<]%\u001fy\u00123Ma\u0011AF9\u00055~";
    }

    private static Class calcClass_950(long l, long l2) {
        Class<?> clazz = null;
        int n = WindowUtil3.calcInt_1328(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            WindowUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2850(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2851(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2852(long l, long l2) {
        int n = WindowUtil3.calcInt_1328(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = WindowUtil3.calcClass_950(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WindowUtil3.calcClass_950(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WindowUtil3.calcField_2850(clazz3, string2, clazz2)) != null) {
                    WindowUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WindowUtil3.calcField_2851(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WindowUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WindowUtil3.calcClass_950(139592161196422L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2850(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2851(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2852(long l, long l2) {
        int n = WindowUtil3.calcInt_1328(l, l2);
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
                clazz3 = WindowUtil3.calcClass_950(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WindowUtil3.calcClass_950(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WindowUtil3.calcMethod_2850(clazz, string, clazz2, n2, classArray2)) != null) {
                        WindowUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WindowUtil3.calcClass_950(139592161196422L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WindowUtil3.calcMethod_2851(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WindowUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WindowUtil3.calcClass_950(139592161196422L, 0L);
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

    private static MethodHandle calcMethodHandle_950(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f9' || c == '\u00d6' || c == 'C' || c == '\u00fc') {
                field = WindowUtil3.calcField_2852(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'C' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = WindowUtil3.calcMethod_2852(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1333(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = WindowUtil3.calcMethodHandle_950(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1524(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WindowUtil3.class, "calcObject_1332", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WindowUtil3.class, "calcInt_1327", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(WindowUtil3.class, "calcObject_1333", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

