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
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ScrollableView;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.IFeatureUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.WindowUtil3;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class ListViewUtil3
extends WindowViewHandlerBase {
    public final /* synthetic */ WindowUtil3 windowUtil3;
    private static final long longValue = VectorUtil.calcUtil3_2(-6757808279707200032L, 1565559090742774825L, MethodHandles.lookup().lookupClass()).calcLong_10(13920898527949L);
    private static final Object[] listOfObject = new Object[109];
    private static final String[] listOfString = new String[109];

    /*
     * Unable to fully structure code
     */
    public double calcDouble_11(ScrollableView var1_2, Scrollbar var2_3, double var3_5, double var5_6) {
        block9: {
            block10: {
                var7_7 = ListViewUtil3.longValue ^ 40663581866953L;
                v0 = this;
                this = var1_2;
                v1 = var1_2 = v0;
                var10_8 = v1.windowHandler.getRenderer();
                var11_9 = v1.windowHandler.getWindowColor(this.getWindow());
                var9_10 = IFeatureUtil.getInt_90();
                v2 = this;
                var12_11 = v2.getX() + this.getWidth() - 10.0;
                var14_12 = v2.getY();
                var10_8.drawOutlinedRectangle(var12_11, var14_12, 10.0, this.getHeight() - 1.0, 1.5f, ColorUtils.transparency(5 >> 3, 0.25f), 5 >> 3);
                if (!v2.canScroll()) break block9;
                var12_11 += 1.0;
                var14_12 = var14_12 + 1.0 + var2_3.getRenderOffset(this.getHeight(), this.getContentHeight(), this.getHeight() - 3.0);
                v3 = this;
                var16_13 = var2_3.getRenderHeight(v3.getHeight(), this.getContentHeight(), this.getHeight() - 3.0);
                v4 = v3.isHovered(var3_5, var5_6);
                if (var9_10 != 0) break block10;
                if (v4 == 0) ** GOTO lbl-1000
                v4 = var3_5 == var12_11 ? 0 : (var3_5 > var12_11 ? 1 : -1);
                if (var9_10 != 0) break block10;
                if (v4 < 0) ** GOTO lbl-1000
                cfr_temp_0 = var3_5 - (var12_11 + 8.0);
                v4 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                if (var9_10 != 0) break block10;
                if (v4 <= 0) {
                    v4 = var5_6 == var14_12 ? 0 : (var5_6 > var14_12 ? 1 : -1);
                    if (var9_10 == 0) {
                        if (v4 >= 0) {
                            cfr_temp_1 = var5_6 - (var14_12 + var16_13);
                            v4 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                            if (var9_10 == 0) {
                                ** if (v4 > 0) goto lbl-1000
lbl-1000:
                                // 1 sources

                                {
                                    v4 = 3 & 5;
                                    ** GOTO lbl49
                                }
                            } else {
                                ** GOTO lbl45
                            }
                        } else {
                            ** GOTO lbl44
                        }
                    } else {
                        ** GOTO lbl43
                    }
                }
                ** GOTO lbl-1000
lbl43:
                // 2 sources

                break block10;
lbl44:
                // 2 sources

                ** GOTO lbl-1000
lbl45:
                // 2 sources

                break block10;
lbl-1000:
                // 5 sources

                {
                    v4 = 0;
                }
            }
            var2_4 = v4;
            v5 = this.isDraggingScrollbarGrip();
            if (var9_10 != 0) ** GOTO lbl57
            if (v5 != 0) {
                v5 = var11_9.darker().getRGB();
            } else {
                v5 = var2_4;
lbl57:
                // 2 sources

                if (var9_10 == 0) {
                    v6 = var11_9;
                    v5 = v5 != 0 ? v6.brighter().getRGB() : v6.getRGB();
                }
            }
            var0_1 = v5;
            var10_8.drawRectangle(var12_11, var14_12, 8.0, var16_13, var0_1);
        }
        return 10.0;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void handleRenderViewContent(WindowView var1_1, double var2_2, double var4_3) {
        block92: {
            block94: {
                block93: {
                    block91: {
                        block78: {
                            block79: {
                                block90: {
                                    block72: {
                                        block89: {
                                            block84: {
                                                block82: {
                                                    block83: {
                                                        block81: {
                                                            block80: {
                                                                block73: {
                                                                    block74: {
                                                                        block71: {
                                                                            var6_4 = ListViewUtil3.longValue ^ 79482261128513L;
                                                                            var8_5 = IFeatureUtil.getInt_90();
                                                                            var16_6 = this;
                                                                            v0 = var1_1;
                                                                            var9_7 = v0.getRenderer();
                                                                            var10_8 = v0.getFontRenderer();
                                                                            v1 = var1_1;
                                                                            var11_9 = var16_6.windowUtil3.getWindowColor(v1.getWindow());
                                                                            var12_10 = v1.getX();
                                                                            var14_11 = v0.getY();
                                                                            v2 = v0 instanceof ListView;
                                                                            if (var8_5 != 0) break block73;
                                                                            if (!v2) break block74;
                                                                            this = (ListView)var1_1;
                                                                            v3 = var12_10;
                                                                            var9_7.drawRectangleOutline(v3, var14_11, this.getWidth(), this.getHeight(), 1.0f, 2 & 5);
                                                                            var17_12 = v3;
                                                                            v4 = var19_15 = this.getColumns().iterator();
                                                                            while (v4.hasNext()) {
                                                                                block77: {
                                                                                    block76: {
                                                                                        block75: {
                                                                                            var20_17 = var19_15.next();
                                                                                            var21_20 = var20_17.getName();
                                                                                            v5 = this;
                                                                                            v6 = v5;
                                                                                            var22_22 = v5.getColumnWidth(var20_17);
                                                                                            if (var8_5 != 0) break block71;
                                                                                            v7 = v6.isHovered(var2_2, var4_3);
                                                                                            if (var8_5 != 0) break block75;
                                                                                            if (v7 == 0) ** GOTO lbl-1000
                                                                                            v7 = var2_2 == var17_12 ? 0 : (var2_2 > var17_12 ? 1 : -1);
                                                                                            if (var8_5 != 0) break block75;
                                                                                            if (v7 < 0) ** GOTO lbl-1000
                                                                                            cfr_temp_0 = var2_2 - (var17_12 + var22_22);
                                                                                            v7 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                                            if (var8_5 != 0) break block75;
                                                                                            if (v7 <= 0) {
                                                                                                v7 = var4_3 == var14_11 ? 0 : (var4_3 > var14_11 ? 1 : -1);
                                                                                                if (var8_5 == 0) {
                                                                                                    if (v7 >= 0) {
                                                                                                        cfr_temp_1 = var4_3 - (var14_11 + 12.0);
                                                                                                        v7 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                                                                                        if (var8_5 == 0) {
                                                                                                            ** if (v7 > 0) goto lbl-1000
lbl-1000:
                                                                                                            // 1 sources

                                                                                                            {
                                                                                                                v7 = 5 >> 2;
                                                                                                                ** GOTO lbl56
                                                                                                            }
                                                                                                        } else {
                                                                                                            ** GOTO lbl52
                                                                                                        }
                                                                                                    } else {
                                                                                                        ** GOTO lbl51
                                                                                                    }
                                                                                                } else {
                                                                                                    ** GOTO lbl50
                                                                                                }
                                                                                            }
                                                                                            ** GOTO lbl-1000
lbl50:
                                                                                            // 2 sources

                                                                                            break block75;
lbl51:
                                                                                            // 2 sources

                                                                                            ** GOTO lbl-1000
lbl52:
                                                                                            // 2 sources

                                                                                            break block75;
lbl-1000:
                                                                                            // 5 sources

                                                                                            {
                                                                                                v7 = 0;
                                                                                            }
                                                                                        }
                                                                                        var24_24 = v7;
                                                                                        if (var24_24 != 0) {
                                                                                            var16_6.windowUtil3.listViewColumn = var20_17;
                                                                                        }
                                                                                        v8 = this.getSortColumn();
                                                                                        if (var8_5 != 0) break block76;
                                                                                        if (v8 == null) break block77;
                                                                                        v8 = this.getSortColumn();
                                                                                    }
                                                                                    if (v8.equals(var20_17)) {
                                                                                        var25_26 = 6.0;
                                                                                        var27_28 = var17_12 + var22_22 - 3.0 - 2.0;
                                                                                        var29_30 = var14_11 + 6.0;
                                                                                        var31_32 = this.isSortAscending();
                                                                                        var9_7.drawOutlinedTriangle(var27_28, var29_30, 6.0, var31_32 != false ? 0.0 : 180.0, 0.5f, var11_9.getRGB(), Color.BLACK.getRGB());
                                                                                    }
                                                                                }
                                                                                var9_7.drawOutlinedRectangle(var17_12, var14_11, var22_22, 12.0, 0.7f, ColorUtils.transparency(3 & 4, 0.3f), Color.BLACK.getRGB());
                                                                                v4 = var19_15;
                                                                                var10_8.drawString(var21_20, var17_12 + 2.0, var14_11 + 2.0, -1);
                                                                                var17_12 += var22_22;
                                                                            }
                                                                            v6 = this;
                                                                        }
                                                                        v6.getItemView().setX(var12_10);
                                                                        this.getItemView().setY(var14_11 + 12.0);
                                                                        v9 = this;
                                                                        v10 = this;
                                                                        v9.getItemView().setViewWidth(v10.getWidth());
                                                                        v9.getItemView().setViewHeight(this.getHeight() - 12.0);
                                                                        super.handleRenderViewContent((WindowView)v10, var2_2, var4_3);
                                                                        return;
                                                                    }
                                                                    v2 = var1_1 instanceof TabbedView;
                                                                }
                                                                if (var8_5 != 0) break block78;
                                                                if (!v2) break block79;
                                                                this = (TabbedView)var1_1;
                                                                var17_13 = this.getTabs();
                                                                var18_34 = this.getActiveTabView();
                                                                if (var18_34 != null) break block80;
                                                                v11 = var17_13.isEmpty();
                                                                if (var8_5 != 0) break block81;
                                                                if (v11 == 0) {
                                                                    this.setActiveTabView(var17_13.get(2 & 5));
                                                                }
                                                            }
                                                            v11 = var17_13.size();
                                                        }
                                                        v12 = 2 ^ 3;
                                                        if (var8_5 == 0) {
                                                            if (v11 == v12) {
                                                                v11 = 2 ^ 3;
                                                            } else {
                                                                v11 = 0;
                                                                v12 = 1;
                                                            }
                                                        }
                                                        var19_16 = v11;
                                                        v13 = this.getContent().isEmpty();
                                                        if (var8_5 == 0) {
                                                            v13 = v13 == 0 ? 3 & 5 : 0;
                                                        }
                                                        var20_18 = v13;
                                                        var21_21 = var12_10;
                                                        var23_36 = var14_11;
                                                        v14 = this;
                                                        var25_27 = v14.getWidth();
                                                        var27_29 = v14.getTabViewHeight();
                                                        v15 = v14.getWindow() instanceof ResizeableWindow;
                                                        if (var8_5 != 0) break block82;
                                                        if (v15 == 0) break block83;
                                                        v15 = (int)this.getWindow().getRootView().equals(this);
                                                        if (var8_5 != 0) break block82;
                                                        if (v15 == 0) break block83;
                                                        v15 = var20_18;
                                                        if (var8_5 != 0) break block82;
                                                        if (v15 == 0) {
                                                            var27_29 -= 4.0;
                                                        }
                                                    }
                                                    v15 = var19_16;
                                                }
                                                if (v15 != 0) break block84;
                                                var29_31 = 2.0;
                                                var31_33 = var10_8.getFontHeight() + 4.0;
                                                var14_11 += 1.0;
                                                var21_21 += 1.0;
                                                var23_36 += var31_33 + 1.0;
                                                var25_27 -= 2.0;
                                                var27_29 -= var31_33 + 1.0;
                                                var12_10 += 1.0;
                                                v16 = var33_37 = var17_13.iterator();
                                                while (v16.hasNext()) {
                                                    block88: {
                                                        block86: {
                                                            block87: {
                                                                block85: {
                                                                    var34_39 = var33_37.next();
                                                                    var35_40 = var34_39.getDisplayName();
                                                                    v17 = this;
                                                                    var29_31 = var10_8.getStringWidth(var35_40) + 4.0;
                                                                    v18 = var2_2;
                                                                    if (var8_5 != 0) break block72;
                                                                    v19 = v17.isHovered(v18, var4_3);
                                                                    if (var8_5 != 0) break block85;
                                                                    if (v19 == 0) ** GOTO lbl-1000
                                                                    v19 = var2_2 == var12_10 ? 0 : (var2_2 > var12_10 ? 1 : -1);
                                                                    if (var8_5 != 0) break block85;
                                                                    if (v19 < 0) ** GOTO lbl-1000
                                                                    cfr_temp_2 = var2_2 - (var12_10 + var29_31);
                                                                    v19 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                                    if (var8_5 != 0) break block85;
                                                                    if (v19 <= 0) {
                                                                        cfr_temp_3 = var4_3 - (var14_11 - 1.0);
                                                                        v19 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                                                                        if (var8_5 == 0) {
                                                                            if (v19 >= 0) {
                                                                                cfr_temp_4 = var4_3 - (var14_11 + var31_33);
                                                                                v19 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
                                                                                if (var8_5 == 0) {
                                                                                    ** if (v19 >= 0) goto lbl-1000
lbl-1000:
                                                                                    // 1 sources

                                                                                    {
                                                                                        v19 = 2 ^ 3;
                                                                                        ** GOTO lbl194
                                                                                    }
                                                                                } else {
                                                                                    ** GOTO lbl190
                                                                                }
                                                                            } else {
                                                                                ** GOTO lbl189
                                                                            }
                                                                        } else {
                                                                            ** GOTO lbl188
                                                                        }
                                                                    }
                                                                    ** GOTO lbl-1000
lbl188:
                                                                    // 2 sources

                                                                    break block85;
lbl189:
                                                                    // 2 sources

                                                                    ** GOTO lbl-1000
lbl190:
                                                                    // 2 sources

                                                                    break block85;
lbl-1000:
                                                                    // 5 sources

                                                                    {
                                                                        v19 = 0;
                                                                    }
                                                                }
                                                                var36_41 = v19;
                                                                var37_42 = var34_39 == var18_34 ? 3 & 5 : 0;
                                                                v20 = var36_41;
                                                                if (var8_5 == 0) {
                                                                    if (v20 != 0) {
                                                                        var16_6.windowUtil3.windowView = var34_39;
                                                                    }
                                                                    v20 = var37_42;
                                                                }
                                                                if (var8_5 != 0) break block86;
                                                                if (v20 == 0) break block87;
                                                                v21 = var11_9.getRGB();
                                                                break block88;
                                                            }
                                                            v20 = var36_41;
                                                        }
                                                        if (var8_5 != 0) ** GOTO lbl215
                                                        v22 = var11_9;
                                                        if (v20 != 0) {
                                                            v21 = ColorUtils.transparency(v22.getRGB(), 0.35f);
                                                        } else {
                                                            v20 = v22.getRGB();
lbl215:
                                                            // 2 sources

                                                            v21 = ColorUtils.transparency(v20, 0.2f);
                                                        }
                                                    }
                                                    var34_38 = v21;
                                                    v16 = var33_37;
                                                    v23 = var12_10;
                                                    var9_7.drawRectangle(v23, var14_11, var29_31, var31_33, var34_38);
                                                    var38_43 = v23 + 2.0;
                                                    var40_44 = var14_11 + 2.0;
                                                    var10_8.drawString(var35_40, var38_43, var40_44, -1);
                                                    var12_10 += var29_31 + 2.0;
                                                }
                                            }
                                            v17 = var18_34;
                                            if (var8_5 != 0) break block89;
                                            if (v17 == null) break block90;
                                            v17 = var18_34;
                                        }
                                        v18 = var21_21;
                                    }
                                    v17.setX(v18);
                                    var18_34.setY(var23_36);
                                    v24 = var18_34;
                                    v24.setViewWidth(var25_27);
                                    v24.setViewHeight(var27_29);
                                    v25 = var9_7;
                                    v25.scissorBox(var21_21, var23_36, var25_27, var27_29);
                                    var16_6.windowHandler.getContentHandler().handleRenderContent(var18_34, var2_2, var4_3, (WindowView)this);
                                    v25.popScissorBox();
                                }
                                v26 = this;
                                var9_7.drawRectangleOutline(var21_21, var23_36, var25_27, var27_29, 0.7f, var11_9.getRGB());
                                var9_7.scissorBox(v26.getX(), this.getY(), this.getWidth(), this.getHeight());
                                super.handleRenderViewContent((WindowView)v26, var2_2, var4_3);
                                var9_7.popScissorBox();
                                return;
                            }
                            v27 = var1_1;
                            if (var8_5 != 0) break block91;
                            v2 = v27 instanceof ScrollableView;
                        }
                        if (!v2) break block92;
                        v27 = var1_1;
                    }
                    v28 = var10_8 = (ScrollableView)v27;
                    var17_14 = var10_8.getScrollbar();
                    if (var8_5 != 0) break block93;
                    if (!v28.isDraggingScrollbarGrip()) break block94;
                    v28 = var10_8;
                }
                var18_35 = v28.getY();
                var20_19 = var18_35 + 1.0 + var17_14.getRenderOffset(var10_8.getHeight(), var10_8.getContentHeight(), var10_8.getHeight() - 3.0);
                var22_23 = (float)(v28.getContentHeight() / (var10_8.getHeight() - 3.0));
                var24_25 = (var4_3 - var20_19 - var10_8.dragDeltaY) * var22_23;
                v29 = var17_14;
                v29.scroll(var24_25, 5 >> 3);
                v29.clamp(3 >> 1, 0.0, var10_8.getContentHeight() - var10_8.getHeight() + 3.0);
            }
            v30 = var16_6;
            v31 = var10_8;
            var18_35 = v30.calcDouble_11((ScrollableView)v31, var17_14, var2_2, var4_3) + 0.5;
            v32 = var10_8;
            v32.setViewWidthModifier(-var18_35);
            var9_7.scissorBox(v32.getX(), var10_8.getY(), var10_8.getWidth() - var18_35, var10_8.getHeight());
            super.handleRenderViewContent((WindowView)v31, var2_2, var4_3);
            var9_7.popScissorBox();
            return;
        }
        super.handleRenderViewContent(var1_1, var2_2, var4_3);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public boolean handleViewMouseClicked(WindowView var1_1, double var2_2, double var4_3, int var6_4) {
        block38: {
            block39: {
                block40: {
                    block28: {
                        block33: {
                            block34: {
                                block35: {
                                    block29: {
                                        block30: {
                                            block31: {
                                                block32: {
                                                    var7_5 = ListViewUtil3.longValue ^ 29866437095205L;
                                                    var9_6 = IFeatureUtil.getInt_91();
                                                    v0 = this;
                                                    this = var1_1;
                                                    var1_1 = v0;
                                                    v1 = this.isHovered(var2_2, var4_3);
                                                    if (var9_6 == 0) break block29;
                                                    if (v1 == 0) break block30;
                                                    v1 = this instanceof ScrollableView;
                                                    if (var9_6 == 0) break block31;
                                                    if (v1 == 0) break block32;
                                                    v2 = var10_7 = (ScrollableView)this;
                                                    var13_9 = var10_7.getX() + v2.getWidth() - 10.0;
                                                    var15_10 = v2.getY();
                                                    var17_11 = var10_7.getHeight();
                                                    var19_12 = var10_7.getContentHeight();
                                                    v1 = (int)var10_7.canScroll();
                                                    if (var9_6 == 0) break block29;
                                                    if (v1 == 0) break block30;
                                                    v1 = var2_2 == var13_9 ? 0 : (var2_2 > var13_9 ? 1 : -1);
                                                    if (var9_6 == 0) break block29;
                                                    if (v1 < 0) break block30;
                                                    cfr_temp_0 = var2_2 - (var13_9 + 10.0);
                                                    v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                    if (var9_6 == 0) break block29;
                                                    if (v1 > 0) break block30;
                                                    v1 = var4_3 == var15_10 ? 0 : (var4_3 > var15_10 ? 1 : -1);
                                                    if (var9_6 == 0) break block29;
                                                    if (v1 < 0) break block30;
                                                    cfr_temp_1 = var4_3 - (var15_10 + var17_11);
                                                    v1 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                                    if (var9_6 == 0) break block29;
                                                    if (v1 > 0) break block30;
                                                    var21_13 = var10_7.getScrollbar();
                                                    v3 = var17_11;
                                                    var15_10 = var15_10 + 1.0 + var21_13.getRenderOffset(v3, var19_12, v3 - 2.0);
                                                    v4 = var17_11;
                                                    var17_11 = var21_13.getRenderHeight(v4, var19_12, v4 - 2.0);
                                                    cfr_temp_2 = var2_2 - (var13_9 += 1.0);
                                                    v1 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                    if (var9_6 == 0) break block29;
                                                    if (v1 < 0) break block30;
                                                    cfr_temp_3 = var2_2 - (var13_9 + 8.0);
                                                    v1 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                    if (var9_6 == 0) break block29;
                                                    if (v1 > 0) break block30;
                                                    v1 = var4_3 == var15_10 ? 0 : (var4_3 > var15_10 ? 1 : -1);
                                                    if (var9_6 == 0) break block29;
                                                    if (v1 < 0) break block30;
                                                    cfr_temp_4 = var4_3 - (var15_10 + var17_11);
                                                    v1 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
                                                    if (var9_6 == 0) break block29;
                                                    if (v1 <= 0) {
                                                        v5 = 3 >> 1;
                                                        var10_7.setDraggingGrip(v5, var4_3 - var15_10);
                                                        return v5;
                                                    }
                                                    break block30;
                                                }
                                                v1 = this instanceof TabbedView;
                                            }
                                            if (var9_6 != 0) {
                                                if (v1 != 0) {
                                                    var11_14 = (TabbedView)this;
                                                    v6 = var1_1.windowUtil3.windowView;
                                                    if (var9_6 != 0) {
                                                        if (v6 != null) {
                                                            var11_14.setActiveTabView(var1_1.windowUtil3.windowView);
                                                            return (boolean)(2 ^ 3);
                                                        } else {
                                                            ** GOTO lbl-1000
                                                        }
                                                    }
                                                } else lbl-1000:
                                                // 3 sources

                                                {
                                                    v6 = this;
                                                }
                                                v1 = v6 instanceof ListView;
                                            }
                                            if (var9_6 != 0) {
                                                if (v1 != 0) {
                                                    var12_15 = (ListView)this;
                                                    if (var1_1.windowUtil3.listViewColumn != null) {
                                                        var12_15.sortByColumn(var1_1.windowUtil3.listViewColumn);
                                                        return (boolean)(2 ^ 3);
                                                    } else {
                                                        ** GOTO lbl87
                                                    }
                                                } else {
                                                    ** GOTO lbl87
                                                }
                                            }
                                            break block29;
                                        }
                                        v1 = 0;
                                    }
                                    var10_8 = v1;
                                    v7 = this;
                                    if (var9_6 == 0) break block33;
                                    if (!(v7 instanceof TabbedView)) break block34;
                                    var11_14 = (TabbedView)this;
                                    var12_15 = var11_14.getActiveTabView();
                                    v7 = var12_15;
                                    if (var9_6 == 0) break block33;
                                    if (v7 == null) break block34;
                                    v7 = var12_15;
                                    if (var9_6 == 0) break block33;
                                    if (!v7.isHovered(var2_2, var4_3)) break block34;
                                    v8 = var1_1.handleViewMouseClicked((WindowView)var12_15, var2_2, var4_3, var6_4);
                                    if (var9_6 == 0) break block35;
                                    if (v8 == 0) break block34;
                                    v8 = 4 ^ 5;
                                }
                                var10_8 = v8;
                            }
                            v7 = this;
                        }
                        for (WindowContent var12_15 : v7.getContent()) {
                            block37: {
                                block36: {
                                    v9 = (int)var1_1.windowHandler.getContentHandler().handleMouseClicked(var12_15, var2_2, var4_3, var6_4, (WindowView)this);
                                    if (var9_6 == 0) break block28;
                                    if (var9_6 != 0) {
                                        if (v9 != 0) {
                                            4 ^ 5;
                                            if (var9_6 != 0) continue;
                                        }
                                        v10 = var6_4;
                                    }
                                    if (var9_6 == 0) break block36;
                                    if (v10 != 3 >> 1) continue;
                                    v11 = var12_15;
                                    if (var9_6 == 0) break block37;
                                    v10 = (int)v11.isHovered(var2_2, var4_3);
                                }
                                if (v10 == 0) continue;
                                v11 = var12_15;
                            }
                            v12 = v11.getContextMenu();
                            if (var9_6 != 0) {
                                if (v12 == null) continue;
                                v12 = var1_1.windowUtil3.list;
                            }
                            v12.addAll(var12_15.getContextMenu());
                            if (var9_6 != 0) continue;
                        }
                        v9 = this.isHovered(var2_2, var4_3);
                    }
                    if (var9_6 == 0) break block38;
                    if (v9 == 0) break block39;
                    v9 = var6_4;
                    if (var9_6 == 0) break block38;
                    if (v9 != (4 ^ 5)) break block39;
                    v13 = this.getContextMenu();
                    if (var9_6 == 0) break block40;
                    if (v13 == null) break block39;
                    v13 = var1_1.windowUtil3.list;
                }
                v13.addAll(this.getContextMenu());
            }
            v9 = var10_8;
        }
        return (boolean)v9;
    }

    public ListViewUtil3(WindowUtil3 windowUtil3, WindowUtil3 object) {
        ListViewUtil3 listViewUtil3 = object2;
        Object object2 = object;
        object = listViewUtil3;
        ((ListViewUtil3)object).windowUtil3 = windowUtil3;
        ((WindowViewHandlerBase)object)((WindowHandlerBase)object2);
    }

    static {
        ListViewUtil3.doVoid_741();
    }

    private static IdentifierException calcclass_151_346(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_892(long l, long l2) {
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
            case 0 -> 43;
            case 1 -> 34;
            case 2 -> 58;
            case 3 -> 35;
            case 4 -> 63;
            case 5 -> 14;
            case 6 -> 40;
            case 7 -> 50;
            case 8 -> 59;
            case 9 -> 24;
            case 10 -> 32;
            case 11 -> 51;
            case 12 -> 12;
            case 13 -> 20;
            case 14 -> 62;
            case 15 -> 23;
            case 16 -> 21;
            case 17 -> 10;
            case 18 -> 52;
            case 19 -> 53;
            case 20 -> 2;
            case 21 -> 39;
            case 22 -> 5;
            case 23 -> 8;
            case 24 -> 27;
            case 25 -> 31;
            case 26 -> 57;
            case 27 -> 44;
            case 28 -> 18;
            case 29 -> 46;
            case 30 -> 15;
            case 31 -> 29;
            case 32 -> 28;
            case 33 -> 48;
            case 34 -> 6;
            case 35 -> 0;
            case 36 -> 60;
            case 37 -> 13;
            case 38 -> 36;
            case 39 -> 42;
            case 40 -> 30;
            case 41 -> 61;
            case 42 -> 55;
            case 43 -> 9;
            case 44 -> 26;
            case 45 -> 49;
            case 46 -> 38;
            case 47 -> 41;
            case 48 -> 56;
            case 49 -> 47;
            case 50 -> 33;
            case 51 -> 22;
            case 52 -> 11;
            case 53 -> 37;
            case 54 -> 25;
            case 55 -> 16;
            case 56 -> 4;
            case 57 -> 3;
            case 58 -> 19;
            case 59 -> 54;
            case 60 -> 1;
            case 61 -> 7;
            case 62 -> 17;
            default -> 45;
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
        ListViewUtil3.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_741() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\tQ\u0014I\u0007N\u0015K\u0016\u0015\u001dZ\u0005H]\u0004\u0019R\u0003M\u0007I\u0014K\u000f\r\u0006\u000e[L\u000fM\u0017\b\u0002\u0015\u0005L\u001d\u0013\u0010U\u0012\r$\u000e\u001b_\tT0\b\u001bO\u0003M\u0007";
        objectArray[1] = Double.TYPE;
        ListViewUtil3.listOfString[1] = "java/lang/Double";
        objectArray[2] = "\u001d$\u00182{\u0018\u0001>\u001ana\f\u0011=Q\u007ff\u001f\u0017x\u0016r}\b\u00000\u001e\u007fl\u001e\\\u001f1}d\b\u0016";
        objectArray[3] = "\u0015:+ML\u0016\u001e5:\u00021\u000e\r23K";
        objectArray[4] = "x:Of_7d M:E#t#\u0006+A+r&\\fL2~f]!\u00035~&L'Zla!M?\u0003\u0011t:G$A#u$M\u001eD'`";
        objectArray[5] = Boolean.TYPE;
        ListViewUtil3.listOfString[5] = "java/lang/Boolean";
        objectArray[6] = "Qea0Y\nM\u007fclC\u001e]|(}G\u0016[yr0J\u000fW9sw\u0005\bWybq\\QH~ci\u0005+_ud{O)Wrq";
        objectArray[7] = ".H<6\u0003\f2R>j\u0019\u0018\"Qu{\u001d\u0010$T/6\u0010\t(\u0014.q_\u000e(T?w\u0006W7S>o_.(T?w\u0006/(_,";
        objectArray[8] = Void.TYPE;
        ListViewUtil3.listOfString[8] = "java/lang/Void";
        objectArray[9] = ")Z(]a\u001d5@*\u0001{\t%Ca\u0010\u007f\u0001#F;]r\u0018/\u0006=\u0016}\f#Za\u0015|\u00062\u0006\u00065|\u00062z*\u001dw\r4M=";
        objectArray[10] = "$>8!T\u001c:6\"n6\u0000=+";
        objectArray[11] = Integer.TYPE;
        ListViewUtil3.listOfString[11] = "java/lang/Integer";
        objectArray[12] = "!\"Q\u0003TP=8S_ND-;\u0018NJL+>B\u0003GU'~PHGQ;\"S\u0003QL 4YZ\br'>RBQ";
        objectArray[13] = "\u001f}9\u0016v\t\u0001u#Y\u0011\b\u0010n.\u00037\u000e";
        objectArray[14] = ",#\u0010IPV09\u0012\u0015JB :Y\u0004NJ&?\u0003ICS*\u007f\u0002\u000e\fT*?\u0013\bU\r\u00148\u0019\u0003MT\u0000>\u0019\u0013GM7\u0019\u0016\tFO&#5\u0006QF";
        objectArray[15] = "\u0001(tf:|\u001d2v: h\r1=+$`\u000b4gf!d\u001e6=\u0500";
        objectArray[16] = "\u001b\u0010!t\"|\u0007\n#(8h\u0017\th9<`\u0011\f2t1y\u001dL33~~\u001d\f\"5''\u0002\u000b#-~E\u001d\u00112\f9l\u0003";
        objectArray[17] = "\u0005</Vp3\u0019&-\nj'\t%f\u001bn/\u000f <Vc6\u0003`=\fk*\u0019`'\u001ah#\t:;VQ%\u0018!$\u0014`'\u0018";
        objectArray[18] = "v\u00054G\u0011\u0000j\u001f6\u001b\u000b\u0014z\u001c}\n\u000f\u001c|\u0019'G\u0002\u0005pY!\f\r\u0011|\u0005} 1\u0010w\u00136\u001b\u0006\u0007+3";
        objectArray[19] = "f)\u0001Z5b{<Yxtoc:";
        objectArray[20] = "</\f48F7 \u001d{YH<+\u0019!";
        objectArray[21] = "\u001bl\u00141?\u001c\u0007v\u0016m%\b\u0017u]|!\u0000\u0011p\u00071$\u0004\u0004r]\u02df";
        objectArray[22] = "3`]\u001bM\f3`JGA\u0003)+JYA\u0016.Z\u0018\u0000\u0011";
        objectArray[23] = Float.TYPE;
        ListViewUtil3.listOfString[23] = "java/lang/Float";
        objectArray[24] = "\u0001Jyn\u007f5\u001dP{2e!\rS0#a)\u000bVjnl0\u0007\u0016k)#7\u0007Vz/zn\u0018Q{7#\f\u0007Kj\u0016d%\u0019\u001c]/a5\u0003V";
        objectArray[25] = "gQqShA{Ks\u000frUkH8\u001euFm\rc\tsX{\rU\u0012v[zvb\u0014vG";
        objectArray[26] = "\u0001kaL V\u001dqc\u0010:B\rr(\u0001>J\u000bwrL3S\u00077t\u0007<G\u000bk(+\u0001@\u0007ju\r B\fuc";
        objectArray[27] = "\u0001\u001a\u0019\b\u0002M\u001d\u0000\u001bT\u0018Y\r\u0003PE\u001cQ\u000b\u0006\n\b\u0019U\u001e\u0004P\u04ac";
        objectArray[28] = "~t):_\nbn+fE\u001erm`wA\u0016th::L\u000fx(;}\u0003\bxh*{ZQgo+c\u0003,xk>xH)xc9";
        objectArray[29] = "U]V@Z\u0005IGT\u001c@\u0011YD\u001f\rD\u0019_AE@I\u0000S\u0001D\u0007\u0006\u0007SAU\u0001_^mF_\nG\u0007rN_\nD\u0015HmP\u001dM";
        objectArray[30] = "\u0000p\u0016o\u00152\u001cj\u00143\u000f&\fi_\"\u000b.\nl\u0005o\u00067\u0006,\u0004(I0\u0006l\u0015.\u0010i\u0019k\u00146I\u000b\u0006q\u0005\u0017\u000e\"\u0018&=(\u00143&v\u0014,1.\nu";
        objectArray[31] = "<(Dw.\u001d 2F+4\t01\r:0\u000164Ww=\u0018:tV0r\u001f:4G6+F\u00043M=3\u001f\u00053F.\u0014\t=>O<.*2)F";
        objectArray[32] = ",\u0016f3\n92\u001e||g#*\u001bu1P%)\u0019";
        objectArray[33] = "\u0000\u001bTNx\u0019\u001c\u0001V\u0012b\r\f\u0002\u001d\u0003f\u0005\n\u0007GNk\u001c\u0006GA\u0005d\b\n\u001b\u001d)X\t\u0001\rV\u0012k\u000e\u0003\f\u0001$";
        objectArray[34] = "@bc\u0002N<N \u0011\f]%.\u001ai\u001cPhOb \u0003ZY";
        objectArray[35] = "e\u007fi%\u0016}z%-t+jn9I'Min?~0+ny~)qLoy+\u007fJ";
        objectArray[36] = "\bs*P1KJt6A\u0000Z\\v\u0005Z{MUc8}iP\\\nsUkWP4r@rT1";
        objectArray[37] = "D*N\u0006\\y\u0002>Q\u001d#~\u0004\u000fK\u001dLp\u001e%^/He\u0018'U\u001eJe09P\f#$\u001c#Q\u0017\u0013s\u00043]t";
        objectArray[38] = "rwk\bW{ $k\u0000ha#fN\f\u0014{0w[\u000e\u0002D/wxgU\"%~7Z\u0006q5d\u0007YSc%{v\u001dY\u007fu\u001a";
        objectArray[39] = "\u001eOxQ~-\u0010\r\n_m4q7rO`y\u0011O;PjH";
        objectArray[40] = "sn?5`0|ay'\u00029 wY)x7+d]4n*-\u000b8;i4,59.p7Ms}53f5:b?\u0002";
        objectArray[41] = "I\u0016jJ\u00145\u000fJn\u0010vu\u0017Zl.I|\u0012U>\u0016Jj\u0011M\u0001";
        objectArray[42] = "\u000b0r0#\u0013\u0005r\u0000*0\neHx.=G\u00040117vL7``m\u000e\u0005(jQ";
        objectArray[43] = "\u0016\u0010\u0016yl\t]\u001aI~\u0011\u0007K\t|\u007fv\u0014x\u0014Kg\u0011U\u001e\u001eB(,\u0006M\u000eX\u0018";
        objectArray[44] = "NF+-\u0007\"QT}{j9JQ|p\u0007\u0007BZoQ\r$XZ[p\u000b2@Z|\u0014WaHS )\u00042XI\u0010l\u00159\u0012\u0007h%\n3#Oot[i[\u0006p~jfQSm+ReGPu\u0014Q:CWs$\u0006\"S[\u0010";
        objectArray[45] = ">D\u0005i]7l\u0017\u0005ab9oU5o\b\bcD\u0016F\u000f7mI\u0015\u0006\u001a)b\u0018Y~S6h)";
        objectArray[46] = "o\u007f\u0004}d9:?\u000be\r2y/\u000ffq5yN\f7i#j/Ywf;\u0003";
        objectArray[47] = "<ce\u001d)bz?aGK8\u007f0t\u00107>y]?\u0014)!n1c\u0017.;\u0003";
        objectArray[48] = "Q\u0011N\u0007O\u0013\u0017MJ]-A\u0002Cl\u0007I(\u000bWZ\u0002LA\n]I\u0000-\u0013\rOE\u0000\u001dD\u0015_Ic";
        objectArray[49] = "\u000287\b]\u0000\r7q\u001a?\nF4u3C\u001c];eh\u0005\bW?kV\u0004\u001dN<\n\u0010@\u0006\rmrY_\f<%u\b\u000eVDlj\u0002?YN9wW\u0007ZX:ohG\u0019\\l:\u0010\u000e\u0006V]";
        objectArray[50] = "D.@1\f$Jl2?\u001f=51T,(,\u001d:_*\u001f;{hWm\u0012#\u001dgX+\u0000A";
        objectArray[51] = ">\u0003\\\u000b\u0005<)MW\u0017{$>ZY\f\u0016\u001e:ZY\u0005\u0001\u000f0ZI\u0005\u001d8W\u0003M\u001a\u001a:2\r\u000fh\u0003;7\r\u0005\u0010J$=<M\u0017\u001bugD\u0004\b\u0011Dj\u0004^\fKy9WN\u0016{zlE^\t\n>fY\u000eh";
        objectArray[52] = "OFcT-F\u0019\n(W]\u0203&\u0007![9\u0015\u001bTrK#";
        objectArray[53] = "3k\u001bE}\u00194a\u0003\u0004\u0017G4,0\u001csU<6\u0000{(\u001624\u0019@nJ6n{";
        objectArray[54] = "\u0013qk,Y\u0017@\"{6iQC5^)\u0004Un$a'\tV.1\u007f(X\u001aVx`\"i\u0014\u00150k)\u0018P\u001f,;H";
        objectArray[55] = "=\u000ehc\u0004<(Muib?:\u0000Vk\u0004<:\u0006Lk\u0003?7\u0000\f~\u001d0fLt7\u0002:W\u0004sfS`/Mllb((\u001c=6\u001aa7\u0016\f~\u001d0fLt7\u0002:W";
        objectArray[56] = "\u000b?cg\u007f\u0011^\u007fl\u007f\u0016\u001c\u000etdqlp\u000b?cg\u007f\u0011^\u007fl\u007f\u0016";
        objectArray[57] = "h[]\u000406}\u0018@\u000eV5oUc\f06oS~\u000f8!oU9\u0019):3\u0019AP60\u0002QF\u0001gjz\u0018Y\u000bV\"}I\bQ.kbC9\u0019):3\u0019AP60\u0002";
        objectArray[58] = "N/}rTG\u001d|mhd\u0001\u001ekHw\t\u0005,vzj\u0004z\u000bhv'T\u0002Bw|\u0016ZA\n|wg\u001eK\u0016,\u0016";
        objectArray[59] = "/~k0:hijt+Eayk_%#ryqh\u0002(o{whB=qt&$:tn~\u0017";
        objectArray[60] = "0cw\u0014\u0016\u00127ioU|X=\"k`\rh=<jO\u001a#5!&J\u0016Ie:(G|\u001da!|K\rYk=,*";
        objectArray[61] = "c\u0019aE}'0Jq_Mu3]U@!f>!r^-+nY;A'\u001a";
        objectArray[62] = "#O.\\im\"O{\nRf2\\j<?a4\\s\t6gHMj\u0006c:0\u0004u\fRr7U$V*;(_\u0015\u001e-jy\u0005mW2`HMj\u0006c:0\u0004u\fR5:QhYj6,Rpfl11^t\u0017(;-\u000e\u0015";
        objectArray[63] = "\u0006x`\u00016\u0002S8o\u0019_).\u0000O9_\u000f[-\u007f\u0013>Z\u001b\"g";
        objectArray[64] = "$JNO8\u001ar\u0006\u0005LH\u0392M\t\n@,\u001bvOVDv";
        objectArray[65] = "<\u0015t{\u001f zIp!}tnW\u001f \u000f\u007f~\u0014'#\u0019|f+r}\u0019vf\u0017xs\u001ek\u0003";
        objectArray[66] = "w\u0019|\u000fM\u001a$Jl\u0015}H']W\u0006\u001cH*]\u0017\u0013\u0002G{\u0011oZ\u001dMJ";
        objectArray[67] = "J\u00114:\u000ff\f\u0005+!pl\u000b\u0011$\u0004\u001dd\r\u0011\u001aH\b\u007f\u0011I{0A`\u001b";
        objectArray[68] = "\u0019RvMuy\u0006@ \u001b\u0018htM$\u0014t3\u001bY \n`\u0002\u001aJ-\u0018)m\u000eN3\f\u0018";
        objectArray[69] = "|4\u0001\u0013n:/g\u0011\t^h,p!\u00108{,j\u0016wa9*h\bL'e.2j";
        objectArray[70] = "\u0013*. O\u0016\u0012*{vt\u001d\u00029j]\t\r\u001c1sw\u0018+\u0015;is\u0012\u001e\u001c=\u0015b\u000b\u0011I`m+\u0014\u001bx(jzEA\u0000aupt\t\u00070$*\f@\u0018:\u0015b\u000b\u0011I`m+\u0014\u001bx?,kH\u0003\u0012*d!LqG\"qgKID4r\u007ftN\n4h%LM\u001c7p\u001aJJ\u0001;tk\u000e@\u001dk\u0015";
        objectArray[71] = "\u0011\u000eU~n\u000e\u0010\u000e\u0000(U\u0005\u0000\u001d\u0011\u001e8\u0002\u0006\u001d\b+1\u0004=\t\u0012 4\u000f\u0017t\u0016;5XJ\f_$?i\u0002\u000b\u000eue\u0011K\u0014\u0004D-\u0016\u001aE^<d\t\u0010t\u0016;5XJ\f_$?i\u0015M\u001fx'\u0003\u0000\u0005U|UV\b\u0010\u0013{mU\u001e\u0013\u000bDkR\u0003\u001f\u000f5/X\u001fOn";
        objectArray[72] = "=B{ \u001d>:Hcaw`:\u0005@y\rs\u001c\u001e\u007fc\u0012iW\u0016b/\u0017e=Fy!\u001a\u000f";
        objectArray[73] = "\u0007\\\u0013VeK\t\u001eaXvRsC\u0007Kv^Da\fQf.\u0007\u001a\nSy\u0015AF\u000e\t\u001b";
        objectArray[74] = "rhX\\R1g+EV4&s`[]P]`e\\\b\u0004%)zV9\u000f>xz_\tX&hv<\u0007\u000f$s{MC\u00058#\u001a";
        objectArray[75] = "#\u001a\u0019;;\u0014<\bOmV\u018dNPK}$\u0010(\u0016_b?o$\u0019Fg0\u00031Z[mV\u00171\u000b\u00132.^.\u0001\"z)\u000f\u007f[Z36\u0005N\u0013]bg_6ZBhV";
        objectArray[76] = "\tn\f93Y\u000bs\u0000:\u0002O\u0013{\u0006:zZ\u0013\u007f\u0006*s3V`\u0004<=\u000bUv\u0007$\u0002\\Pc\\3hI\u0018)XA=A\ro_y>W\u000ew`";
        objectArray[77] = "@Y&llU\u0006M9w\u0013H\u0016L\u0015dz\\\u0014Q?q\\I\u001aHY%pS\u001bSirhC\u00170!as\u0002KHh~y3E\u000b urB\u0001\u0001<%\u0013";
        objectArray[78] = "\\[rQb\u0019R\u0019\u0000_q\u00009Nf\\q\u0006\u000eY\u0000[fGY\u0018gZf\u0012\u000f#";
        objectArray[79] = "\u0006\u000e\u0012N6$T]\u0012F\t*W\u001f7Ju$D\u000e\"Hc\u001b[\u000e\u0001!4}Q\u0007N\u001cg.A\u001d~";
        objectArray[80] = "J\u001f(\u0012\u007f\u0015\u0016\u001c/\b\u0012\u001f\u0016\u00026j\u007f\u001b\u001f\u001f/Vu\u0015\u0018\u0002J";
        objectArray[81] = "\"s0!\b\u0006<!=3jG$5\t:\u000bD8*(\u001b\rOCsi(\u0001^27c4Q?";
        objectArray[82] = "@b\u0007\b\nB\u0006>\u0003Rh\u0018\u0004\u0011\t\u0014\u0014\b\u007fg\u000f\f\b\u001aO0\u0017\u001c\u0004y";
        objectArray[83] = "\tc\"j[<\u000ei:+1l\u0018\u0003%.MD\u00183/2]l\u00057BoRm\u0003;r8J}\u000fX";
        objectArray[84] = "ovg\u0015h 3u`\u000f\u0005,7`C\u0000u0^ f\re/nw~\u001diL";
        objectArray[85] = "_\u0007G*\u001cuV\u0016\u000b  \u0474=T\u000b<]u\u0005W\u001d?EJ";
        objectArray[86] = "x<\u000f'cpg.Yq\u000e\u03e2\u0015$Hdj{vr\u0004/i";
        objectArray[87] = "t_zMpE2KeV\u000fL\"J^TuD+RoVu#%DaZiO0\u0007|P\u000f";
        objectArray[88] = "Pr_\u0005]&N R\u0017?dZ-F\u000eXe{+MuG`Q}\r\r\u000e\u007f[LE\n_.\u00014\f\u0015U\u001fI3]D\u000fg\u0000,WuG`Q}\r\r\u000e\u007f[L\u0003NFtP=GDZ$1";
        objectArray[89] = "T\u001f]R\u000f'\u0004\u0004S_e\"V\u001a*[\u0000 ;\\\u0002Y\u0007,\u0005]\u0017@\u0004M";
        objectArray[90] = "#E@C{H([E\u0017C],I~M.Y\u001eTLP#c&YAB\"K;5XS#\u0017qM\u0011L)&\u007f\u000eYG\"W;\u0004E\u0017C";
        objectArray[91] = "c\"Uy<`%6JbCm1-q`9a</*0 f8(\u001ag8v4K";
        objectArray[92] = "#\u0004\u0014[y\u0010$\u000e\f\u001a\u0013N$C?\u0002w\\,Y+\u0004\u007f])?\u001b\u001c\"A#UK\u0007,LIG\u000b\u0005\"\u00111\u000e\u0014\u000f\u0013";
        objectArray[93] = "\u000bH\n\u0007\r\u000f]\u0004A\u0004}\u00bbb[\tR\u001d\u0006\b\u000b\u0012\\\u0010";
        objectArray[94] = "O\u00040{\u0016pF\u0001.ff\"A\u0002\u0013w\u0000!K\u0001\u0007q\u0002*V~|sV,Q\u001f7y\t+,\u0012}r\u001d$MG=}\u0005M";
        objectArray[95] = "ZF1aY0SW}ke\u01e18\u0015}w\u00180\u0000\u0016kt\u0000\u000f";
        objectArray[96] = "\rO\bt!/X\u000f\u0007lH!\f\u00026@\u0002N^\f\brwv]\u001a\u000bjH";
        objectArray[97] = "l\u0016~xMze\u0013`e=(b\u0010Ir[;b\n~UT!c\boo=.0\u0005akE9~\u000e}\u0015";
        objectArray[98] = "Xf\u0016e\u0010;V$de\u0015\u001e\u0000`\t~\u00032gf\u001bd_n\u001f/\u0004nn&\u0018~U4\u0016o\u0007td?\r>\u0007}Th\u0015.\u000b\u001e";
        objectArray[99] = "+7G{=\u0004,=_:WZ,pf9:P\u001fmJ:WQzn\u001c?h\nqg\u001eE";
        objectArray[100] = "{?nJ9\u0001)lnB\u0006\u000f*.^Ll\u001bGm<Nb\u0002|+`J8`";
        objectArray[101] = "=&/,)**h$0W2=\u007f*+:\u00173d=\"\u001c65r%\";Rka4.)7e#F7(2e)>~78Ta9/fb,(&%Wm&};pon0~#Ojj?}vr99/gFt424zv#,\"8\u0019";
        objectArray[102] = "'\u0013d \u000b]~\u001bi&oO\"\u0012nz\u0010p*\u0012ny\u0002JC\u0017xa\u0002@~\u001e}\u007f\u001f";
        objectArray[103] = "EMVV3iK\u000f$X p%TB[*sz\u0005A\u0007,q\u001bNKX+\f";
        objectArray[104] = "3%iQpC=g\u001bKcZ\\]cOn\u0017<%*Pd&t\"{\u0001>^==q0";
        objectArray[105] = "\u0010-_28GB~_:\u0007IA<x:aZA&O]8\u0018G$Qf~DC~3";
        objectArray[106] = "}\u0001ML60|\u0001\u0018\u001a\r;l\u0012\t1p+r\u001a\u0010\u001ba\u000bl\u001a\u001f\u0010b3{{\u000e\tmf&\u0003G\u0016gWn\u0004\u0016G=/'\u001b\u001cvu(vJF\u000e<7|{\u000e\tmf&\u0003G\u0016gWyB\u0007J\u007f=l\nMN\rhd\u001f\u000bI5kr\u001c\u0013v2%r\u0006IN13q\u001evH6.}\u001a\u0007\f<2-{";
        objectArray[107] = "|mH\u0007;\u0000i.U\r]\u0007rvI\u001a]Wu\u007fL\u0001m\u0000mo@b%\u0013v.\u001c\u001al\f|\u001fT\u001d=]&g\u001d\u00027l($U\t<\u001dl.IY]";
        Object[] objectArray2 = objectArray;
        objectArray[108] = ">#bG\u007f\u00181,$U\u001d\u0011m:\u0011@{\u0002@+>H}\u0002\u0000> G,Nxw?M\u001d";
    }

    private static Class calcClass_657(long l, long l2) {
        Class<?> clazz = null;
        int n = ListViewUtil3.calcInt_892(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListViewUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1971(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1972(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1973(long l, long l2) {
        int n = ListViewUtil3.calcInt_892(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ListViewUtil3.calcClass_657(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListViewUtil3.calcClass_657(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListViewUtil3.calcField_1971(clazz3, string2, clazz2)) != null) {
                    ListViewUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListViewUtil3.calcField_1972(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListViewUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListViewUtil3.calcClass_657(1477117942109889L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1971(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1972(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1973(long l, long l2) {
        int n = ListViewUtil3.calcInt_892(l, l2);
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
                clazz3 = ListViewUtil3.calcClass_657(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListViewUtil3.calcClass_657(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListViewUtil3.calcMethod_1971(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListViewUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListViewUtil3.calcClass_657(1477117942109889L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListViewUtil3.calcMethod_1972(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListViewUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListViewUtil3.calcClass_657(1477117942109889L, 0L);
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

    private static MethodHandle calcMethodHandle_657(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a2' || c == 'c' || c == '\u00c1' || c == '\u00f5') {
                field = ListViewUtil3.calcField_1973(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'c' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListViewUtil3.calcMethod_1973(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'p' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_895(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListViewUtil3.calcMethodHandle_657(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1011(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListViewUtil3.class, "calcObject_895", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

