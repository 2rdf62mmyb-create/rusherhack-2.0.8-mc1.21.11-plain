/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.common.collect.Lists;
import java.awt.Color;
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
import java.util.Iterator;
import java.util.Map;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.screens.ChatScreen;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.HudElement$Alignment;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.impl.CustomFont;
import org.rusherhack.client.impl.HUD;
import org.rusherhack.client.impl.IFeatureUtil;
import org.rusherhack.client.impl.IHudElementUtil;
import org.rusherhack.client.impl.MouseButtonEventUtil;
import org.rusherhack.client.impl.SettingUtil4;
import org.rusherhack.client.impl.StringBufferUtil29;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.IllegalStateExceptionUtil3;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class ListHudElementUtil4
extends HudHandlerBase {
    private ElementBase elementBase;
    private final IHudElementUtil iHudElementUtil;
    private boolean boolValue;
    private final HashMap<HudElement$SnapPoint, Double> hashMap;
    private static final long longValue;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public boolean isElementHovered(HudElement iDraggable, double d, double d2) {
        long l = longValue ^ 0x218F0F2505ACL;
        ListHudElementUtil4 listHudElementUtil4 = iDraggable2;
        IDraggable iDraggable2 = iDraggable;
        iDraggable = listHudElementUtil4;
        if (((ListHudElementUtil4)iDraggable).elementBase == iDraggable2) {
            return 5 >> 2;
        }
        return false;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void doHudElement(HudElement var1_1, HudElement$SnapPoint var2_2, double var3_3) {
        block19: {
            block18: {
                block16: {
                    block17: {
                        var5_4 = ListHudElementUtil4.longValue ^ 14813268192609L;
                        v0 = this;
                        this = var1_1;
                        var1_1 = v0;
                        v1 = IFeatureUtil.getInt_90();
                        var8_5 = Globals.Minecraft.method_22683();
                        v2 = this;
                        v2.getX();
                        v2.getY();
                        var7_6 = v1;
                        v3 = Globals.Minecraft.screen instanceof ChatScreen;
                        if (var7_6 == 0) {
                            if (v3 != 0) {
                                4369968376888875802L ^ var5_4;
                                v3 = 13;
                            } else {
                                v3 = 0;
                            }
                        }
                        var9_7 = v3;
                        v4 /* !! */  = var2_2;
                        if (var7_6 != 0) break block16;
                        if (v4 /* !! */  == null) break block17;
                        v5 = var8_5;
                        var10_8 = v5.method_4486();
                        var11_10 = v5.method_4502();
                        var12_11 = 0.0;
                        var14_12 = 0.0;
                        switch (StringBufferUtil29.CONST_3622[var2_2.ordinal()]) {
                            case 1: {
                                var12_11 = (double)var10_8 / 2.0 - this.getScaledWidth() / 2.0;
                                v6 = var14_12 = 0.0;
                                break;
                            }
                            case 2: {
                                var12_11 = var10_8;
                                v6 = var14_12 = 0.0;
                                break;
                            }
                            case 3: {
                                var12_11 = var2_2.doubleValue;
                                v6 = var14_12 = (double)(var11_10 - var9_7);
                                break;
                            }
                            case 4: {
                                var12_11 = var10_8;
                                var14_12 = var11_10 - var9_7;
                            }
                            default: {
                                v6 = var14_12;
                            }
                        }
                        v7 = 0.0;
                        if (var7_6 != 0) ** GOTO lbl61
                        if (v6 == v7) {
                            var14_12 = var3_3;
                            v8 = this;
                        } else {
                            v6 = var14_12;
                            v7 = var3_3;
lbl61:
                            // 2 sources

                            var14_12 = v6 - v7;
                            v8 = this;
                        }
                        v8.setX(var12_11);
                        this.setY(var14_12);
                        return;
                    }
                    v4 /* !! */  = HUD.CONST_3764.getValue();
                }
                v9 = (Boolean)v4 /* !! */ ;
                if (var7_6 != 0) break block18;
                if (v9) ** GOTO lbl-1000
                v9 = this.isDragging();
                if (var7_6 != 0) break block18;
                if (!v9) ** GOTO lbl-1000
                6670326338088035268L ^ var5_4;
                v9 = InputConstants.method_15987((Window)var8_5, (int)340);
                if (var7_6 == 0) {
                    if (!v9) {
                        1179725624704871108L ^ var5_4;
                        v9 = InputConstants.method_15987((Window)var8_5, (int)344);
                        if (var7_6 == 0) {
                            ** if (v9) goto lbl-1000
                        } else {
                            ** GOTO lbl93
                        }
                    } else {
                        ** GOTO lbl92
                    }
                }
                break block18;
lbl92:
                // 2 sources

                ** GOTO lbl-1000
lbl93:
                // 2 sources

                break block18;
lbl-1000:
                // 2 sources

                {
                    v9 = true;
                    ** GOTO lbl101
                }
lbl-1000:
                // 3 sources

                {
                    v9 = false;
                }
            }
            var10_9 = v9;
            if (!var10_9) break block19;
            super.setHudElement((HudElement)this);
        }
    }

    private HudElement$SnapPoint calcHudElementSnapPoint(HudElement hudElement) {
        Object object;
        block5: {
            int n;
            long l = longValue ^ 0x1D01D4AD4CD6L;
            ListHudElementUtil4 listHudElementUtil4 = object3;
            Window net.minecraft.client.data.models.model.package-info = Globals.Minecraft.method_22683();
            double d = ((Integer)HUD.CONST_3768.getValue()).intValue();
            Object object2 = null;
            int n2 = IFeatureUtil.getInt_91();
            HudElement$SnapPoint[] hudElement$SnapPointArray = HudElement$SnapPoint.values();
            int n3 = hudElement$SnapPointArray.length;
            int n4 = n = 2 & 5;
            while (n4 < n3) {
                double d2;
                Object object3 = hudElement$SnapPointArray[n];
                HudElement hudElement2 = hudElement;
                double d3 = hudElement2.getStartX();
                double d4 = hudElement2.getStartY();
                double d5 = d3;
                if (n2 != 0) {
                    Object object4 = object3;
                    object = object4;
                    d3 = d5 + ((HudElement$SnapPoint)((Object)object4)).doubleValue * hudElement.getScaledWidth();
                    d4 += ((HudElement$SnapPoint)((Object)object3)).doubleValue_1 * hudElement.getScaledHeight();
                    d3 -= ((HudElement$SnapPoint)((Object)object3)).doubleValue * (double)net.minecraft.client.data.models.model.package-info.method_4486();
                    d4 -= ((HudElement$SnapPoint)((Object)object3)).doubleValue_1 * (double)net.minecraft.client.data.models.model.package-info.method_4502();
                    if (n2 == 0) break block5;
                    if (object == HudElement$SnapPoint.TOP_CENTER) {
                        d3 = Math.abs(Math.abs(d3) - hudElement.getScaledWidth() / 3.0);
                    }
                    double d6 = d3;
                    double d7 = d4;
                    d5 = d3 = Math.sqrt(d6 * d6 + d7 * d7);
                }
                n4 = (d2 = d5 - d) == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
                if (n2 == 0) continue;
                if (n4 < 0) {
                    d = d3;
                    object2 = object3;
                }
                n4 = ++n;
            }
            object = object2;
        }
        return object;
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        int n2;
        block12: {
            int n3;
            block13: {
                int n4;
                ListHudElementUtil4 listHudElementUtil4;
                block10: {
                    block11: {
                        long l = longValue ^ 0x598DBEF889C2L;
                        listHudElementUtil4 = this;
                        n3 = 5 >> 3;
                        n4 = IFeatureUtil.getInt_90();
                        n2 = listHudElementUtil4.boolValue;
                        if (n4 == 0) {
                            if (n2 != 0) {
                                n3 = listHudElementUtil4.iHudElementUtil.mouseClicked(d, d2, n);
                            }
                            n2 = n3;
                        }
                        if (n4 != 0) break block10;
                        if (n2 != 0) break block11;
                        n2 = listHudElementUtil4.consumeMouseClick(d, d2, n);
                        if (n4 != 0) break block10;
                        if (n2 != 0) {
                            n3 = 5 >> 2;
                            listHudElementUtil4.boolValue = 3 & 4;
                        }
                    }
                    n2 = n3;
                }
                if (n4 != 0) break block12;
                if (n2 != 0) break block13;
                n2 = listHudElementUtil4.boolValue;
                if (n4 != 0) break block12;
                if (n2 == 0) {
                    n3 = listHudElementUtil4.iHudElementUtil.mouseClicked(d, d2, n) ? 1 : 0;
                    listHudElementUtil4.boolValue = 3 & 5;
                }
            }
            n2 = n3;
        }
        return n2 != 0;
    }

    public ListHudElementUtil4(SettingUtil4 jsonSerializable) {
        long l = longValue ^ 0x654A7152C8F1L;
        ListHudElementUtil4 listHudElementUtil4 = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        JsonSerializable jsonSerializable3 = jsonSerializable = listHudElementUtil4;
        super(5 >> 2);
        JsonSerializable jsonSerializable4 = jsonSerializable;
        ((ListHudElementUtil4)jsonSerializable4).hashMap = new HashMap(5);
        ((ListHudElementUtil4)jsonSerializable3).boolValue = 3 & 4;
        ((ListHudElementUtil4)jsonSerializable3).elementBase = null;
        JsonSerializable jsonSerializable5 = jsonSerializable;
        ((ListHudElementUtil4)jsonSerializable3).iHudElementUtil = new IHudElementUtil((ListHudElementUtil4)jsonSerializable, (SettingUtil4)jsonSerializable2);
    }

    private static /* synthetic */ void lambda$renderElements$0(float f, float f2, ListHudElement listHudElement, double[] dArray) {
        long l = longValue ^ 0x68515750419EL;
        double[] dArray2 = dArray;
        float f3 = f;
        IllegalStateExceptionUtil3.illegalStateExceptionUtil3.doFloat((float)((double)f3 + dArray2[3 >> 2]), (float)((double)f2 + dArray2[3 & 5]), (float)((double)f3 + dArray2[5 >> 3] + dArray2[2] * listHudElement.getScale()), (float)((double)f2 + dArray2[5 >> 2] + dArray2[3] * listHudElement.getScale()));
    }

    /*
     * Enabled aggressive block sorting
     */
    private ElementBase calcElementBase(double d, double d2) {
        block15: {
            boolean bl;
            ListHudElementUtil4 listHudElementUtil4;
            block14: {
                boolean bl2;
                int n;
                block13: {
                    HudElement hudElement;
                    long l = longValue ^ 0x42FC9AB32EC4L;
                    n = IFeatureUtil.getInt_91();
                    ListHudElementUtil4 listHudElementUtil42 = listHudElementUtil4 = this;
                    float f = listHudElementUtil42.iHudElementUtil.getScale();
                    ListHudElementUtil4 listHudElementUtil43 = listHudElementUtil4;
                    ListHudElementUtil4 listHudElementUtil44 = listHudElementUtil43;
                    bl2 = listHudElementUtil42.iHudElementUtil.isElementHovered(listHudElementUtil43.iHudElementUtil.colorUtil2, d / (double)f, d2 / (double)f);
                    if (n != 0) {
                        if (listHudElementUtil44.boolValue && bl2) {
                            return listHudElementUtil4.iHudElementUtil.colorUtil2;
                        }
                        listHudElementUtil44 = listHudElementUtil4;
                    }
                    Iterator iterator = Lists.reverse(listHudElementUtil44.getElements()).iterator();
                    block0: while (true) {
                        Iterator iterator2 = iterator;
                        block1: while (true) {
                            if (!iterator2.hasNext()) {
                                bl = listHudElementUtil4.boolValue;
                                break block13;
                            }
                            hudElement = (HudElement)iterator.next();
                            do {
                                boolean bl3;
                                HudElement hudElement2 = hudElement;
                                bl = listHudElementUtil4.isEnabled(hudElement2);
                                if (n == 0) break block13;
                                if (n != 0) {
                                    if (!bl) {
                                        iterator2 = iterator;
                                        continue block1;
                                    }
                                    bl3 = super.isElementHovered(hudElement2, d, d2);
                                }
                                if (!bl3) continue block0;
                                hudElement = hudElement2;
                            } while (n == 0);
                            break;
                        }
                        break;
                    }
                    return hudElement;
                }
                if (n == 0) break block14;
                if (bl) break block15;
                bl = bl2;
            }
            if (bl) {
                return listHudElementUtil4.iHudElementUtil.colorUtil2;
            }
        }
        return null;
    }

    @Override
    public void setDefaultPositions() {
        super.setDefaultPositions();
    }

    /*
     * Unable to fully structure code
     */
    private void setHudElement(HudElement var1_1) {
        block5: {
            var2_2 = ListHudElementUtil4.longValue ^ 137408842665066L;
            var5_3 = this;
            this = Globals.Minecraft.method_22683();
            v0 = var1_1;
            var6_4 = v0.getX();
            var8_5 = v0.getY();
            var4_6 = IFeatureUtil.getInt_91();
            cfr_temp_0 = var6_4 - 0.0;
            v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
            if (var4_6 == 0) ** GOTO lbl17
            if (v1 < 0) {
                v2 = var8_5;
                var1_1.setX(0.0);
            } else {
                cfr_temp_1 = var6_4 - (double)this.method_4486();
                v1 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
lbl17:
                // 2 sources

                if (v1 > 0) {
                    var1_1.setX(this.method_4486());
                }
                v2 = var8_5;
            }
            v3 = (cfr_temp_2 = v2 - 0.0) == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
            if (var4_6 != 0) {
                if (v3 < 0) {
                    var1_1.setY(0.0);
                    return;
                }
                cfr_temp_3 = var8_5 - (double)this.method_4502();
                v3 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
            }
            if (v3 <= 0) break block5;
            var1_1.setY(this.method_4502());
        }
    }

    @Override
    public void render(RenderContext renderContext, double d, double d2) {
        block16: {
            int n;
            int n2;
            int n3;
            GuiGraphics class_3322;
            IRenderer2D iRenderer2D;
            ListHudElementUtil4 listHudElementUtil4;
            block15: {
                block12: {
                    int n4;
                    Matrix3x2fStack matrix3x2fStack;
                    Window net.minecraft.client.data.models.model.package-info;
                    block14: {
                        boolean bl;
                        block13: {
                            long l = longValue ^ 0x60E9086AF9F0L;
                            listHudElementUtil4 = this;
                            iRenderer2D = listHudElementUtil4.getRenderer();
                            net.minecraft.client.data.models.model.package-info = Globals.Minecraft.method_22683();
                            RenderContext renderContext2 = renderContext;
                            class_3322 = renderContext2.graphics();
                            matrix3x2fStack = renderContext2.pose();
                            n3 = IFeatureUtil.getInt_90();
                            bl = (Boolean)SettingUtil4.CONST_3938.getValue();
                            if (n3 != 0) break block13;
                            if (!bl) break block14;
                            bl = (Boolean)SettingUtil4.CONST_3920.getValue();
                        }
                        if (!bl) {
                            ListHudElementUtil4 listHudElementUtil42 = listHudElementUtil4;
                            float f = listHudElementUtil42.iHudElementUtil.getScale();
                            IllegalStateExceptionUtil3.illegalStateExceptionUtil3.doVoid_319();
                            float f2 = (float)listHudElementUtil42.iHudElementUtil.colorUtil2.getX() * f;
                            float f3 = (float)listHudElementUtil42.iHudElementUtil.colorUtil2.getY() * f;
                            float f4 = (float)listHudElementUtil42.iHudElementUtil.colorUtil2.getWidth() * f;
                            float f5 = (float)listHudElementUtil42.iHudElementUtil.colorUtil2.getHeight() * f;
                            float f6 = f2;
                            IllegalStateExceptionUtil3.illegalStateExceptionUtil3.doFloat(f6, f3, f6 + f4, f3 + f5);
                            IllegalStateExceptionUtil3.illegalStateExceptionUtil3.doVoid_320();
                            IllegalStateExceptionUtil3.illegalStateExceptionUtil3.setInt_16((Integer)SettingUtil4.CONST_3939.getValue());
                        }
                    }
                    Object object = this = JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getClickGuiHandler().getFontRenderer();
                    iRenderer2D.begin(class_3322, (IFontRenderer)object);
                    object.setDefaultShadowState((Boolean)CustomFont.customFont.booleanSetting_3.getValue());
                    double d3 = ((Integer)HUD.CONST_3768.getValue()).intValue();
                    int n5 = ((Color)HUD.CONST_3766.getValue()).darker().getRGB();
                    HudElement$SnapPoint[] hudElement$SnapPointArray = HudElement$SnapPoint.values();
                    int n6 = hudElement$SnapPointArray.length;
                    int n7 = n4 = 3 ^ 3;
                    while (n7 < n6) {
                        HudElement$SnapPoint hudElement$SnapPoint;
                        HudElement$SnapPoint hudElement$SnapPoint2 = hudElement$SnapPoint = hudElement$SnapPointArray[n4];
                        double d4 = hudElement$SnapPoint2.doubleValue * (double)net.minecraft.client.data.models.model.package-info.method_4486();
                        double d5 = hudElement$SnapPoint2.doubleValue_1 * (double)net.minecraft.client.data.models.model.package-info.method_4502();
                        matrix3x2fStack.pushMatrix();
                        matrix3x2fStack.translate((float)d4, (float)d5);
                        iRenderer2D.drawCircle(0.0, 0.0, d3, n5);
                        matrix3x2fStack.popMatrix();
                        n2 = ++n4;
                        if (n3 == 0) {
                            continue;
                        }
                        break block12;
                    }
                    n2 = listHudElementUtil4.boolValue;
                }
                if (n3 == 0) {
                    if (n2 == 0) {
                        listHudElementUtil4.iHudElementUtil.render(renderContext, d, d2);
                    }
                    iRenderer2D.end();
                    ListHudElementUtil4 listHudElementUtil43 = listHudElementUtil4;
                    listHudElementUtil43.renderElements(renderContext, d, d2);
                    n2 = listHudElementUtil43.boolValue;
                }
                if (n3 != 0) break block15;
                if (n2 == 0) break block16;
                n2 = iRenderer2D.isBuilding();
            }
            int n8 = n = n2;
            if (n3 == 0) {
                if (n8 == 0) {
                    Object object = this;
                    iRenderer2D.begin(class_3322, (IFontRenderer)object);
                    object.setDefaultShadowState((Boolean)CustomFont.customFont.booleanSetting_3.getValue());
                }
                listHudElementUtil4.iHudElementUtil.render(renderContext, d, d2);
                n8 = n;
            }
            if (n8 == 0) {
                iRenderer2D.end();
            }
        }
    }

    @Override
    public void renderHudElement(HudElement hudElement, RenderContext renderContext, double d, double d2) {
        long l = longValue ^ 0x5668EED3EF31L;
        ListHudElementUtil4 listHudElementUtil4 = object;
        renderContext.pose();
        Object object = hudElement.getSnapPoint();
        ListHudElementUtil4 listHudElementUtil42 = listHudElementUtil4;
        listHudElementUtil42.hashMap.putIfAbsent((HudElement$SnapPoint)((Object)object), 0.0);
        double d3 = listHudElementUtil42.hashMap.get(object);
        ListHudElementUtil4 listHudElementUtil43 = listHudElementUtil4;
        listHudElementUtil43.doHudElement(hudElement, (HudElement$SnapPoint)((Object)object), d3);
        listHudElementUtil43.hashMap.replace((HudElement$SnapPoint)((Object)object), d3 + hudElement.getScaledHeight());
        super.renderHudElement(hudElement, renderContext, d, d2);
    }

    /*
     * Unable to fully structure code
     */
    public boolean calcBool_120(HudElement var1_1, double var2_2, double var4_4) {
        block7: {
            var6_6 = ListHudElementUtil4.longValue ^ 127477513919671L;
            v0 = this;
            this = var1_1;
            var1_1 = v0;
            var2_3 = super.consumeElementMouseMove(this, var2_2, var4_4);
            var8_7 = IFeatureUtil.getInt_91();
            var3_8 = Globals.Minecraft.method_22683();
            v1 = (Boolean)HUD.CONST_3764.getValue();
            if (var8_7 == 0) break block7;
            if (v1) ** GOTO lbl-1000
            v1 = this.isDragging();
            if (var8_7 == 0) break block7;
            if (!v1) ** GOTO lbl-1000
            7564482283947819646L ^ var6_6;
            v1 = InputConstants.method_15987((Window)var3_8, (int)340);
            if (var8_7 != 0) {
                if (!v1) {
                    662486735839526926L ^ var6_6;
                    v1 = InputConstants.method_15987((Window)var3_8, (int)344);
                    if (var8_7 != 0) {
                        ** if (v1) goto lbl-1000
                    } else {
                        ** GOTO lbl32
                    }
                } else {
                    ** GOTO lbl31
                }
            }
            break block7;
lbl31:
            // 2 sources

            ** GOTO lbl-1000
lbl32:
            // 2 sources

            break block7;
lbl-1000:
            // 2 sources

            {
                v1 = true;
                ** GOTO lbl40
            }
lbl-1000:
            // 3 sources

            {
                v1 = false;
            }
        }
        v2 = var4_5 = v1;
        if (var8_7 != 0) {
            if (v2) {
                super.setHudElement((HudElement)this);
            }
            v2 = var2_3;
        }
        return v2;
    }

    private static /* synthetic */ void lambda$renderHudElementBackground$1(IRenderer2D object, int n, double[] object2) {
        long l = longValue ^ 0x80615161908L;
        IRenderer2D iRenderer2D = object;
        object = object2;
        object2 = iRenderer2D;
        int n2 = n;
        object2.drawRectangle((double)object[2 & 5], (double)object[5 >> 2], (double)object[2], (double)object[3], 1.0f, n2, n2);
    }

    public void doRenderContext_3(RenderContext renderContext, int n) {
        int n2 = n;
        ListHudElementUtil4 listHudElementUtil4 = this;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void renderHudElementBackground(HudElement var1_1, RenderContext var2_2, IRenderer2D var3_3, double var4_4, double var6_5, int var8_6) {
        block10: {
            var9_7 = ListHudElementUtil4.longValue ^ 137821765859085L;
            v0 = this;
            this = var1_1;
            var1_1 = v0;
            v1 = IFeatureUtil.getInt_91();
            this.getFontRenderer().setDefaultShadowState((Boolean)CustomFont.customFont.booleanSetting_2.getValue());
            var11_8 = v1;
            v2 = (Boolean)HUD.CONST_3761.getValue();
            if (var11_8 != 0) {
                if (!v2) {
                    v2 = Globals.Minecraft.screen instanceof MouseButtonEventUtil;
                    if (var11_8 != 0) {
                        if (!v2) {
                            return;
                        } else {
                            ** GOTO lbl-1000
                        }
                    }
                } else lbl-1000:
                // 3 sources

                {
                    v2 = this.shouldDrawBackground();
                }
            }
            if (var11_8 == 0) break block10;
            if (!v2) {
                return;
            }
            v3 = this;
            if (var11_8 == 0) ** GOTO lbl26
            v2 = v3 instanceof ListHudElement;
        }
        if (v2) {
            v3 = this;
lbl26:
            // 2 sources

            this = (ListHudElement)v3;
            if (var11_8 != 0) {
                var12_9 = Globals.Minecraft;
                if (var12_9.level != null) {
                    super.doListHudElement((ListHudElement)this, (Consumer<double[]>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$renderHudElementBackground$1(org.rusherhack.client.api.render.IRenderer2D int double[] ), ([D)V)((IRenderer2D)var3_3, (int)var8_6));
                    return;
                } else {
                    ** GOTO lbl-1000
                }
            }
        } else lbl-1000:
        // 3 sources

        {
            v4 = var8_6;
            var3_3.drawRectangle(0.0, 0.0, var4_4, var6_5, 1.0f, v4, v4);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public boolean calcBool_121(HudElement var1_3, double var2_4, double var4_5, int var6_6) {
        block11: {
            block10: {
                var7_7 = ListHudElementUtil4.longValue ^ 58574508269711L;
                var10_8 = this;
                this = Globals.Minecraft.method_22683();
                var9_9 = IFeatureUtil.getInt_91();
                v0 = ((Boolean)HUD.CONST_3749.getValue()).booleanValue();
                if (var9_9 == 0) break block10;
                if (v0 == 0) ** GOTO lbl-1000
                7564418148189814342L ^ var7_7;
                v0 = InputConstants.method_15987((Window)this, (int)340);
                if (var9_9 == 0) break block10;
                if (v0 == 0) {
                    662564161870543926L ^ var7_7;
                    v0 = (int)InputConstants.method_15987((Window)this, (int)344);
                    if (var9_9 != 0) {
                        ** if (v0 != 0) goto lbl-1000
lbl-1000:
                        // 1 sources

                        {
                            v0 = 5 >> 2;
                            ** GOTO lbl33
                        }
                    } else {
                        ** GOTO lbl29
                    }
                }
                ** GOTO lbl-1000
lbl29:
                // 2 sources

                break block10;
lbl-1000:
                // 3 sources

                {
                    v0 = 0;
                }
            }
            v1 = var11_10 = v0;
            if (var9_9 == 0) break block11;
            if (v1 == 0) ** GOTO lbl-1000
            v1 = var1_3.isDragging();
            if (var9_9 == 0) break block11;
            if (v1 != 0) {
                v1 = var6_6;
                if (var9_9 != 0) {
                    ** if (v1 != 0) goto lbl-1000
lbl-1000:
                    // 1 sources

                    {
                        v1 = 4 ^ 5;
                        ** GOTO lbl52
                    }
                } else {
                    ** GOTO lbl48
                }
            }
            ** GOTO lbl-1000
lbl48:
            // 2 sources

            break block11;
lbl-1000:
            // 3 sources

            {
                v1 = 0;
            }
        }
        v2 = var0_1 = v1;
        if (var9_9 != 0) {
            if (v2 != 0) {
                var0_2 = var10_8.calcHudElementSnapPoint(var1_3);
                var1_3.setSnapPoint(var0_2);
            }
            super.consumeElementMouseRelease(var1_3, var2_4, var4_5, var6_6);
            v2 = 2 & 5;
        }
        return (boolean)v2;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void renderElements(RenderContext var1_2, double var2_3, double var4_4) {
        block26: {
            block19: {
                block25: {
                    block18: {
                        block21: {
                            block23: {
                                block22: {
                                    block20: {
                                        var6_5 = ListHudElementUtil4.longValue ^ 102052052937191L;
                                        v0 = this;
                                        this = var1_2;
                                        var1_2 = v0;
                                        v1 = IFeatureUtil.getInt_90();
                                        v2 = var1_2;
                                        v2.hashMap.clear();
                                        v2.elementBase = super.calcElementBase(var2_3, var4_4);
                                        var8_6 = v1;
                                        v3 = (Boolean)HUD.CONST_3754.getValue();
                                        if (var8_6 != 0) break block20;
                                        if (!v3) break block21;
                                        v3 = (Boolean)HUD.CONST_3761.getValue();
                                    }
                                    if (var8_6 != 0) break block22;
                                    if (v3) break block23;
                                    v3 = Globals.Minecraft.screen instanceof MouseButtonEventUtil;
                                }
                                if (!v3) break block21;
                            }
                            IllegalStateExceptionUtil3.illegalStateExceptionUtil3.doVoid_319();
                            v4 = var9_7 = var1_2.getElements().iterator();
                            while (v4.hasNext()) {
                                block24: {
                                    var10_8 = (HudElement)var9_7.next();
                                    v5 = var1_2;
                                    if (var8_6 != 0) break block18;
                                    if (!v5.isEnabled(var10_8)) {
                                        v4 = var9_7;
                                        continue;
                                    }
                                    v6 = var10_8;
                                    var11_9 = (float)v6.getStartX();
                                    var12_11 = (float)v6.getStartY();
                                    v7 = Globals.Minecraft;
                                    if (var8_6 != 0) break block24;
                                    var19_18 = v7;
                                    if (var19_18.player == null) ** GOTO lbl-1000
                                    v7 = var20_19 = Globals.Minecraft;
                                }
                                if (var20_19.level != null) {
                                    v8 = var10_8;
                                    if (var8_6 == 0) {
                                        if (v8 instanceof ListHudElement) {
                                            v9 = var13_13 = (ListHudElement)var10_8;
                                            super.doListHudElement(v9, (Consumer<double[]>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$renderElements$0(float float org.rusherhack.client.api.feature.hud.ListHudElement double[] ), ([D)V)((float)var11_9, (float)var12_11, (ListHudElement)v9));
                                            v4 = var9_7;
                                            continue;
                                        } else {
                                            ** GOTO lbl-1000
                                        }
                                    }
                                } else lbl-1000:
                                // 4 sources

                                {
                                    v8 = var10_8;
                                }
                                var13_14 = (float)v8.getScaledWidth();
                                var14_16 = (float)v8.getScaledHeight();
                                v10 = var11_9;
                                IllegalStateExceptionUtil3.illegalStateExceptionUtil3.doFloat(v10, var12_11, v10 + var13_14, var12_11 + var14_16);
                                v4 = var9_7;
                            }
                            IllegalStateExceptionUtil3.illegalStateExceptionUtil3.doVoid_320();
                            IllegalStateExceptionUtil3.illegalStateExceptionUtil3.setInt_16((Integer)SettingUtil4.CONST_3939.getValue());
                        }
                        v5 = var1_2;
                    }
                    v11 = this;
                    v12 = var1_2;
                    super.renderElements((RenderContext)this, var2_3, var4_4);
                    var9_7 = v11.pose();
                    var10_8 = v11.graphics();
                    var11_10 = v12.getRenderer();
                    var12_12 = v5.getFontRenderer();
                    v13 = Globals.Minecraft.screen instanceof MouseButtonEventUtil;
                    if (var8_6 != 0) break block25;
                    if (!v13) break block26;
                    v13 = var13_15 = var11_10.isBuilding();
                }
                if (!v13) {
                    var11_10.begin((GuiGraphics)var10_8, var12_12);
                }
                var14_17 = var1_2.getElements().iterator();
                block1: while (true) {
                    v14 = var14_17;
                    while (v14.hasNext()) {
                        block30: {
                            block33: {
                                block32: {
                                    block31: {
                                        block29: {
                                            block28: {
                                                block27: {
                                                    this = var14_17.next();
                                                    v15 = var1_2.isEnabled(this);
                                                    if (var8_6 != 0) break block19;
                                                    if (var8_6 != 0) break block27;
                                                    if (!v15) {
                                                        v14 = var14_17;
                                                        continue;
                                                    }
                                                    v16 = this;
                                                    if (var8_6 != 0) break block28;
                                                    v17 = v16 instanceof ResizeableHudElement;
                                                }
                                                if (!v17) continue block1;
                                                v16 = this;
                                            }
                                            var10_8 = (ResizeableHudElement)v16;
                                            v18 = this;
                                            var9_7.pushMatrix();
                                            var9_7.translate((float)v18.getStartX(), (float)this.getStartY());
                                            v19 = this;
                                            var15_20 = v19.getScaledWidth();
                                            var17_21 = v19.getScaledHeight();
                                            v20 = v18.isHovered(var2_3, var4_4);
                                            if (var8_6 != 0) break block29;
                                            if (v20 == 0) break block30;
                                            v20 = var10_8.isHoveredOverIndicator(var2_3, var4_4);
                                        }
                                        if (var8_6 != 0) break block31;
                                        if (v20 == 0) break block30;
                                        v20 = HUD.CONST_3766.getValueRGB();
                                    }
                                    var0_1 = v20;
                                    v21 = var10_8.isResizing();
                                    if (var8_6 != 0) break block32;
                                    if (v21 == 0) break block33;
                                    7694198868063960225L ^ var6_5;
                                    v21 = ColorUtils.interpolateColor(var0_1, -1056964609, 0.5);
                                }
                                var0_1 = v21;
                            }
                            var11_10.drawRectangle(var15_20 - 6.0, var17_21 - 6.0, 6.0, 6.0, var0_1);
                        }
                        v22 = var11_10;
                        v23 = var15_20;
                        v24 = var17_21;
                        var11_10.drawLine(var15_20 - 6.0, v24, var15_20, v24 - 6.0, 0.5f, -1);
                        v25 = var17_21;
                        v22.drawLine(v23 - 4.0, v25, var15_20, v25 - 4.0, 0.5f, -1);
                        v26 = var17_21;
                        v22.drawLine(v23 - 2.0, v26, var15_20, v26 - 2.0, 0.5f, -1);
                        var9_7.popMatrix();
                        if (var8_6 != 0) break block1;
                        continue block1;
                    }
                    break;
                }
                v15 = var13_15;
            }
            if (v15) break block26;
            var11_10.end();
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public Color getBackgroundColor(HudElement var1_2, double var2_3, double var4_4) {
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    private void doListHudElement(ListHudElement var1_1, Consumer<double[]> var2_2) {
        block18: {
            block17: {
                var3_3 = ListHudElementUtil4.longValue ^ 11664828894222L;
                var5_4 = IFeatureUtil.getInt_91();
                v0 = this;
                this = var1_1 /* !! */ ;
                var1_1 /* !! */  = v0;
                v1 = var6_5 = this.getAlignment();
                if (var5_4 == 0) break block17;
                if (v1 == null) ** GOTO lbl-1000
                v1 = var6_5;
            }
            v2 = v1.equals((Object)HudElement$Alignment.BOTTOM_LEFT);
            if (var5_4 == 0) break block18;
            if (v2) ** GOTO lbl-1000
            v2 = var6_5.equals((Object)HudElement$Alignment.BOTTOM_RIGHT);
            if (var5_4 != 0) {
                ** if (!v2) goto lbl-1000
            }
            break block18;
lbl-1000:
            // 2 sources

            {
                v2 = true;
                ** GOTO lbl25
            }
lbl-1000:
            // 2 sources

            {
                v2 = false;
            }
        }
        var7_6 = v2;
        var8_7 = 0.0;
        var10_8 = 0.0;
        var12_9 = 0.0;
        v3 = var14_10 = 5 >> 3;
        while (true) {
            block19: {
                block20: {
                    if (v3 >= this.getMembers().size()) {
                        return;
                    }
                    var15_11 = this.getMembers().get(var14_10);
                    var16_12 = var15_11.getWidth();
                    v4 = var14_10;
                    v5 = this.getMembers().size() - (3 >> 1);
                    if (var5_4 != 0) {
                        if (v4 == v5) {
                            v4 = 5 >> 2;
                        } else {
                            v4 = 0;
                            v5 = 1;
                        }
                    }
                    var18_13 = v4;
                    v6 = var16_12;
                    if (var5_4 != 0 && v6 > var12_9) {
                        v6 = var12_9 = var16_12;
                    }
                    if (var6_5 == null) break block19;
                    switch (StringBufferUtil29.CONST_3623[var6_5.ordinal()]) {
                        default: {
                            throw new MatchException(null, null);
                        }
                        case 1: 
                        case 2: {
                            v7 = var16_12;
                            ** GOTO lbl66
                        }
                        case 3: 
                        case 4: {
                            v8 = this.getWidth() - var16_12 - 1.0;
                            if (var5_4 != 0) break block20;
lbl66:
                            // 2 sources

                            v8 = -(v7 - v7) + 1.0;
                            break block20;
                        }
                        case 5: 
                    }
                    v8 = this.getWidth() / 2.0 - var16_12 / 2.0;
                }
                var8_7 = v8;
            }
            var16_12 += 2.0;
            v9 = var15_11.getHeight() + 1.0;
            v10 = var18_13;
            if (var5_4 != 0) {
                v10 = v10 != 0 ? 4 ^ 5 : 0;
            }
            var19_14 = v9 + (double)v10;
            var21_15 = var8_7 - 1.0;
            var23_16 = var7_6 != false ? this.getHeight() - var10_8 - var19_14 : var10_8;
            v11 = new double[4];
            v11[3 ^ 3] = var21_15;
            v11[2 ^ 3] = var23_16;
            v11[2] = var16_12;
            v11[3] = var19_14;
            var15_11 = v11;
            var2_2.accept((double[])var15_11);
            var10_8 += var19_14;
            v3 = ++var14_10;
        }
    }

    @Override
    public PanelHandlerBase<?> getHudManagerPanel() {
        long l = longValue ^ 0x31A32457346DL;
        return this.iHudElementUtil;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                ListHudElementUtil4.longValue = VectorUtil.calcUtil3_2(1101300230373054596L, -6062473569037762826L, MethodHandles.lookup().lookupClass()).calcLong_10(35162518592086L);
                ListHudElementUtil4.listOfObject = new Object[194];
                ListHudElementUtil4.listOfString = new String[194];
                ListHudElementUtil4.doVoid_864();
                ListHudElementUtil4.map = new HashMap<K, V>(13);
                var0 = ListHudElementUtil4.longValue ^ 50122022114987L;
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
                var8_3 = new long[9];
                var5_4 = 0;
                var6_5 = "\u009f|\u00b4-\u00ca\u0083\u007f[\u00d7\u00e4\u00fb\u00f84\u00be \u00b2\u00e3\u0018-\u00cc\u0086Yp\u00f0\u00c18\u00b3\u00f6>r\u00ceO\u008f\u0090\u00a3@\u00fa\u00de\u00bf\u00cd]\u0083\u00d4\u0017\u00d7\u00edL\"<\u00eb}:\u00d6n\u000eU";
                var7_6 = "\u009f|\u00b4-\u00ca\u0083\u007f[\u00d7\u00e4\u00fb\u00f84\u00be \u00b2\u00e3\u0018-\u00cc\u0086Yp\u00f0\u00c18\u00b3\u00f6>r\u00ceO\u008f\u0090\u00a3@\u00fa\u00de\u00bf\u00cd]\u0083\u00d4\u0017\u00d7\u00edL\"<\u00eb}:\u00d6n\u000eU".length();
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
                    var6_5 = "\u00cd\u0019js\u00b5\u000f\u00ac}\u00b7\u00d7\u0083Ak\u0016\u00ca\u00ba";
                    var7_6 = "\u00cd\u0019js\u00b5\u000f\u00ac}\u00b7\u00d7\u0083Ak\u0016\u00ca\u00ba".length();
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
        ListHudElementUtil4.listOfLong = var8_3;
        ListHudElementUtil4.listOfInteger = new Integer[9];
        ListHudElementUtil4.listOfString[1] = "java/lang/Double";
        ListHudElementUtil4.listOfString[2] = "java/lang/Integer";
        ListHudElementUtil4.listOfString[3] = "java/lang/Boolean";
        ListHudElementUtil4.listOfString[30] = "java/lang/Float";
        ListHudElementUtil4.listOfString[37] = "java/lang/Void";
    }

    private static MatchException calcMatchException_12(MatchException matchException) {
        return matchException;
    }

    private static int calcInt_1061(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2ED4;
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
            ListHudElementUtil4.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1062(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ListHudElementUtil4.calcInt_1061(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1216(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1063(long l, long l2) {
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
            case 0 -> 25;
            case 1 -> 11;
            case 2 -> 28;
            case 3 -> 0;
            case 4 -> 62;
            case 5 -> 54;
            case 6 -> 4;
            case 7 -> 17;
            case 8 -> 12;
            case 9 -> 5;
            case 10 -> 63;
            case 11 -> 30;
            case 12 -> 18;
            case 13 -> 21;
            case 14 -> 10;
            case 15 -> 26;
            case 16 -> 8;
            case 17 -> 35;
            case 18 -> 46;
            case 19 -> 50;
            case 20 -> 31;
            case 21 -> 13;
            case 22 -> 39;
            case 23 -> 43;
            case 24 -> 49;
            case 25 -> 36;
            case 26 -> 40;
            case 27 -> 16;
            case 28 -> 2;
            case 29 -> 45;
            case 30 -> 3;
            case 31 -> 55;
            case 32 -> 32;
            case 33 -> 24;
            case 34 -> 29;
            case 35 -> 23;
            case 36 -> 58;
            case 37 -> 52;
            case 38 -> 38;
            case 39 -> 53;
            case 40 -> 1;
            case 41 -> 7;
            case 42 -> 33;
            case 43 -> 42;
            case 44 -> 48;
            case 45 -> 60;
            case 46 -> 6;
            case 47 -> 9;
            case 48 -> 15;
            case 49 -> 47;
            case 50 -> 34;
            case 51 -> 27;
            case 52 -> 56;
            case 53 -> 61;
            case 54 -> 44;
            case 55 -> 37;
            case 56 -> 22;
            case 57 -> 20;
            case 58 -> 41;
            case 59 -> 19;
            case 60 -> 57;
            case 61 -> 14;
            case 62 -> 59;
            default -> 51;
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
        ListHudElementUtil4.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_864() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "(`\u000e\u001a,J4z\fF6^$yGW2V\"|\u001d\u001a?O.<\u001c]pz+w\u0004Q0K\u000fs\u0007P2Z5P\bG;";
        objectArray[1] = Double.TYPE;
        ListHudElementUtil4.listOfString[1] = "java/lang/Double";
        objectArray[2] = Integer.TYPE;
        ListHudElementUtil4.listOfString[2] = "java/lang/Integer";
        objectArray[3] = Boolean.TYPE;
        ListHudElementUtil4.listOfString[3] = "java/lang/Boolean";
        objectArray[4] = "8F}5Q:$\\\u007fiK.4_4xO&2Zn5J\"'X4\u043d";
        objectArray[5] = "\u0013TSBOP\u000fNQ\u001eUD\u001fM\u001a\u000fQL\u0019H@BTH\fJ\u001a\u041a";
        objectArray[6] = "'m\u0005w\u0016f;w\u0007+\fr+tL:\bz-q\u0016w\r~8sL\u04d3";
        objectArray[7] = "bl\u001ei\u0016$ic\u000f&u)|n\u0000M@+m}\u001caW&";
        objectArray[8] = "Z8Lq\u001d\u001dF\"N-\u0007\tV!\u0005<\u0003\u0001P$_q\u000e\u0018\\d^6A;V+G:\u000b-Y/F:\u0001\u001cw+X:";
        objectArray[9] = "\u001b\bq}:R\u0007\u0012s! F\u0017\u001180$N\u0011\u0014b})W\u001dTp6)S\u0001\bs} R\u0010T^&,b\u0018\u001f{6&SP)x28w\u001b\u0013x'";
        objectArray[10] = "\u0019\u0015C_R/0,_EPs*8OF\u001bb.0ICA/#)E\u0003Sd#-Y_P/*,H\u0003}t&\u001c@HXd,-\b~[`2\tCD[uy";
        objectArray[11] = "\u000e=BE&0\u0012'@\u0019<$\u0002$\u000b\b;7\u0004aV\u000e 1\b!BE\u0007 \u0015;L\u00053";
        objectArray[12] = ":z\u0019I]r1u\b\u0006<|:~\f\\";
        objectArray[13] = "O'd{K/O's'G Uls9G5R\u001d!e\u0012w";
        objectArray[14] = "\u0019\u0011-M\u0019C\u0012\u001e<\u0002zN\u0007\u0018";
        objectArray[15] = "\u0000\u0016\u0002W;6\u001c\f\u0000\u000b!\"\f\u000fK\u001a%*\n\n\u0011W .\u001f\bK\u0486";
        objectArray[16] = "UM/99*IW-e#>YTft$-_\u0011;r?+SQ/9\u0005*W]-e\u0018:NK!y,";
        objectArray[17] = "Y1\u0001Pi<R>\u0010\u001f\u000e>G5\u0010T5";
        objectArray[18] = "\f\npas\u0003\u0010\u0010r=i\u0017\u0000\u00139,m\u001f\u0006\u0016ca`\u0006\nVq*`\u0002\u0016\nrai\u0003\u0007V_:e3\u000f\u001dz*o\u0002";
        objectArray[19] = "{\u000ehT!3{\u000e\u007f\b-<aE\u007f\u0016-)f4/K|";
        objectArray[20] = "\u0011\u000f\u0013V\u0005~\r\u0015\u0011\n\u001fj\u001d\u0016Z\u001b\u001bb\u001b\u0013\u0000V\u0016{\u0017S3\u0014\u0018i\u001f\u0011\u0007";
        objectArray[21] = "3\u001aX~O4/\u0000Z\"U ?\u0003\u00113Q(9\u0006K~\\15FJ9\u0013\u00040\rR5S5\u001e\tL5";
        objectArray[22] = "b\r<S\u00117~\u0017>\u000f\u000b#n\u0014u\u001e\u000f+h\u0011/S\u00022dQ(\u0018\u00176d\u0011<S -a\u0010).\u00066y\u00165\u001a";
        objectArray[23] = "AM^H-\t]W\\\u00147\u001dMT\u0017\u00050\u000eK\u0011L\u00126\u0010]\u0011z\t3\u0013\\jM\u000f3\u000f";
        objectArray[24] = " \u0013(\t\u0001'<\t*U\u001b3,\naD\u001f;*\u000f;\t\u0012\"&O)B\u0012&:\u0013*\t\u001b'+O\u001dB\u0000;5\u0004.E\u001f7\u0007\u0014+b\u001f7\"\u0004!S";
        objectArray[25] = "&=6}A?:'4![+*$\u007f0_#,!%}R: a$:\u001d\"<+\u007f\u001bF.\u0001.?7_/;\r0 V";
        objectArray[26] = " PQFmL>XK\t\u000fP9E";
        objectArray[27] = "\u001a\u001b\u0015\t<s\u0006\u0001\u0017U&g\u0016\u0002\\D\"o\u0010\u0007\u0006\t'k\u0005\u0005\\\u00d7";
        objectArray[28] = "J\u0016\"|F\u001aT\u001e83!\u001bE\u00055i\u0007\u001d";
        objectArray[29] = "OZ>\u0015F~CR?^\u000frCX>TO?OZ?WDrX\u001b\u001fRRe_";
        objectArray[30] = Float.TYPE;
        ListHudElementUtil4.listOfString[30] = "java/lang/Float";
        objectArray[31] = "R\u000bD)\u0006~N\u0011Fu\u001cj^\u0012\rd\u0018bX\u0017W)\u0015{TWEb\u0015\u007fH\u000bF)\u001c~YWkr\u0010NQ\u001cNb\u001a\u007f\u00198On\u0013eP\u001cMs";
        objectArray[32] = "$>P\u0016;\u000e8$RJ!\u001a('\u0019[%\u0012.\"C\u0016(\u000b\"bQ](\u000f>>R\u0016!\u000e/b{Q:\u000f\u00039S}%\u001e&)YL";
        objectArray[33] = "\u001d8)\u001cEL\u0001\"+@_X\u0011!`Q[P\u0017$:\u001cVI\u001bd(WVM\u00078+\u001c_L\u0016d\u0002[DM:?*w[\\\u001f/ F\u0013u\u001b9:{C\\\u001f";
        objectArray[34] = "d0dGSEx*f\u001bIQh)-\nMYn,wGH]{.-\u048c";
        objectArray[35] = "R\u0003";
        objectArray[36] = "2#\u0018Lbh,+\u0002\u0003*h6!\u001aD#sv\u0001\u0001C?h5'\u001c";
        objectArray[37] = Void.TYPE;
        ListHudElementUtil4.listOfString[37] = "java/lang/Void";
        objectArray[38] = "40ZNVE(*X\u0012LQ8)\u0013\u0003HY>,INE@2l[\u0005ED.0XNLE?lt(QT\u001e.X\rA^/";
        objectArray[39] = ",zU\u0005XY0`WYBM c\u001cHFE&fF\u0005K\\*&@NDH&z\u001cMEB7&{mEB7ZWENI1m@";
        objectArray[40] = "Q\"\u0013\u000e\u000f<M8\u0011R\u0015(];ZC\u0011 [>\u0000\u000e\u0014$N<Z\u00da";
        objectArray[41] = "*P\u0004\u0014q\u001c*P\u0013H}\u00130\u001b\u0013V}\u00067jF\t$";
        objectArray[42] = "\f@#\\@=\u0010Z!\u0000Z)\u0000Yj\u0011]:\u0006\u001c7\u0017F<\n\\#\\p'\f^!\u0013\\\u001b\u0006F0\u001b\\/";
        objectArray[43] = "\b46H\u0007\u0004\u0003;'\u0007k\u0007\r9%HG";
        objectArray[44] = "\"\u0007eW\u0010{>\u001dg\u000b\no.\u001e,\u001a\u000eg(\u001bvW\u0003~$[p\u001c\fj(\u0007,00k#\u0011g\u000b\u0007|\u007f1";
        objectArray[45] = "\u001c\u0017m/\f'\u001c\u0017zs\u0000(\u0006\\zm\u0000=\u0001--2V";
        objectArray[46] = "\u0003vP2\rB\byA}gA\u001cuJ6";
        objectArray[47] = "\u001e)\u0013\t\u001cX\u00023\u0011U\u0006L\u00120ZD\u0002D\u00145\u0000\t\u000f]\u0018u\u0006B\u0000I\u0014)Zu\u000bC\u0015>\u0006d\u0001C\u0005>\fS";
        objectArray[48] = ">*[\u0012sZ<4\u0012qxA#1D\u000fa\u00077\u000bH]z^";
        objectArray[49] = "%8=\u0003Ss;0'L5g<1\u0006\u0003\r";
        objectArray[50] = "\u0013\u001e\u000b[Pk\u0013\u001e\u001c\u0007\\d\tU\u001c\u0019\\q\u000e$LC\n7";
        objectArray[51] = "L'";
        objectArray[52] = "S\u0010os,\u001dN\u00057Qm\u0010V\u0003";
        objectArray[53] = "sa\u001f(4Vo{\u001dt.B\u007fxVe*Jy}\f('Su=\nc(GyaVO\u0014Frw\u001dt'ApvJB";
        objectArray[54] = "-nv\u0005 31ttY:'!w?H>/'re\u0005;+2p?\u056f";
        objectArray[55] = "?DY-e\u0001#^[q\u007f\u00153]\u0010`{\u001d5XJ-\u0448";
        objectArray[56] = "\u0016\u000f\u0015\u0007IJ\n\u0015\u0017[S^\u001a\u0016\\JWV\u001c\u0013\u0006\u0007RR\t\u0011\\\u0489";
        objectArray[57] = "E?!\u001az\u0011E?6Fv\u001e_t6Xv\u000bX\u0005f\u0007%";
        objectArray[58] = ".\u0004\u001b/)e2\u001e\u0019s3q\"\u001dRb7y$\u0018\b/2}1\u001aRs>~%\u0013\u000e/\u0236";
        objectArray[59] = "z`7RI\u001fx~~1B\u0004g{(O[Bs";
        objectArray[60] = "\u0003c~_S:\u001fy|\u0003I.\u000fz7\u0012M&\t\u007fm_@?\u0005?l\u0018\u000f?\r\u007f|\u001d\u000f\u001f\r\u007f|\u001di.\u0002uu\u0014S\r\rb|";
        objectArray[61] = "H+/XE\u0004H+8\u0004I\u000bR`8\u001aI\u001eU\u0011lB\u001e";
        objectArray[62] = "=\t\u0015rbZn\\\u000eq,`\u052d0\t{f\u001a}\f\u001e.g\u0005";
        objectArray[63] = "}PQjpm2\u0000\blK,k^\u0010g\f<\u0002\u0003\u000731mhD\u0015v3R}PQjpm2\u0000\blK";
        objectArray[64] = "hAki6r;\u0014pjxH\u04b2xw`22(D`53-";
        objectArray[65] = "<=<[U:9asG4;?&\nAL4;Zz_Ion#x\u001d\f;R";
        objectArray[66] = "\u0019\bsu8QR^r//4\u051f2wt>[EK3wiE@2";
        objectArray[67] = "E.l\u0015%Y[)(\u0011JRU?7\nJ\u0001\u0004n:S;\u0004\u0002(n\u0012JB\b27\f&\u0007\u0000 nl2GCo7\u0013&Q\b-V";
        objectArray[68] = "VE\u0015PA\u001bXS\u000f\u0011\u007f\u001dYU>E\u001e\u001dTU~\u0011\u0015KN\u0016\u0014V\u0007\u000eL)";
        objectArray[69] = "\u001a,-\u0012<\f_$?K\\\u001b\r`\u0003\u001e2\t\u001dx3(<\t\f{0( \t\u001cqOI`P]z Ke\u0019\u0019\u001c7\f'_\u0001c#\u001al\u001d`";
        objectArray[70] = "\r)\ns[\u001e\buEo:\u001f\u000e2+d^\r\u000e\u0014:G:I\u00193N1CK[v\u001a\r";
        objectArray[71] = "jr-|\u0010v`qh.ug\u007f{~eutdm(~\n`r&j\u001f";
        objectArray[72] = "\u007fuc\u0003U\b?8;E\u000ef\u02e3Id\u0006P\u0018/vmX\u000f\u001fF-=XM\u000fy$c\u0007Jf\"tcEZY+*<B3\u0002{*~R\f\u000b%uy;K\u0019=vaD_\u000fv4\u0000";
        objectArray[73] = "MoL\u000b\fD\twL\u000b6\u02357a_LL\u0002\u000bv\nMS";
        objectArray[74] = "bc\u0019#P\u001ct#\u0002w/Ix<\u0007vFEA2\u0007fB#%gS&IL'b\u001ab/";
        objectArray[75] = "\u0011\u0011\u0010d.%E\u0010\u0004>N>\u0004\u0015\u001a%6+\u0004\u0011\u001a5?BG\u0006\u0001er;EDD1N{\u0004\u0001Gb7yFD\u0013^w8\u0003G@'uzF\u0013|";
        objectArray[76] = "\u0000(M0l*Rv[uQ4Q;zb8?QGE42%UxLjm\"<";
        objectArray[77] = "_pA\u000e\f\u001a\nrH\u00014\u0262dw\fQY\u001c\r.Y\u0007[";
        objectArray[78] = "\u00020K\u00159\u001dN\u007fH\t]\u0017R&+B'\u000f\b|R@eJ\\@\u0012\u0001 I\u000f9\u0010Ce\u001d3yQ\u0006fNJ{\u0013C2r";
        objectArray[79] = "HOo\u0002\u0018\u0012\u001dMf\r \u0449s\u0018\"]GANI/\bOqM\ne\\@\u0016L\u000f'X H\u0019MdYJ\u000f\u000b\bffX\u000e\bK\u007f\u0019L\u0018C\t\u001e";
        objectArray[80] = "\u0001$3+c[\u001f#w/\fW\u001a6\t*sAC;v>e\n\u0001Z";
        objectArray[81] = "Kt7Y!>\u001aybQ\u0011lJ4BYw\u007f}%jR|yJ2\fD!aF(`\u0001)s\u001fH";
        objectArray[82] = "F\\\u0001H<'\u000e\\F]cB\u0013\rEDa8\u007f]\u0007\u0019cr\u001a\u0015\u0007^v-\u007f";
        objectArray[83] = "{Fklm{.Mz\u000f`0\bKwjl-9o}ql1(C\u001abgq~K tcv//#e81zEdw}3E\u0016p6{t/QbsyK\u007f\u0013*2g$}\u0016cv\u0001";
        objectArray[84] = "s\u0004Pd$Im\u0003\u0014`KDt\u0013\u0015G&Cr\u0013\fr/E\u000eC\u0000$1\u0017d\u0004\u0012a3(7\u0010SgtBp\u0002\u0016eK\u0011dC\u0010\"!Vv\u0006\u0012\u001drB7\u0000Uw5Pr\u0002j$1U5F\u0013&s\u0010az\u0012b0\u0017o\u0005\u0006t{U\u000e";
        objectArray[85] = "\u0007\u0001N\u0004ff\u0015\u0003R\u0011Y\u0518mS\u0013\u0019g'WBA\u0011c";
        objectArray[86] = "/`\u0013]\u0011\u0001zk\u0002>\u0016Vwr\u001f[\u0010tvt\u0019S6Upb\u0001>D[(s]T\u0003Imqb\u0007\u0017\bk6\b@\u0005Mi\t[D\u0000\n-pY\u0006E^\u00113^\u000e@W~1[G\u00041";
        objectArray[87] = "\u0017)h\tF/\t.,\r)\"\u0010>-*D%\u0016>4\u001fM#jn8ISq\u0000)*\fQNS=k\n\u0016$\u0014/.\b)w\u0000n(OC0\u0012+*p\u0010$S-m\u001aW6\u0016/R\u0014\u0014-\u0014>m\u001dJr\u0013Wk\nTuV.iH\u0011!jn(\r\u0012r\u0013ljHFN\u0012()OH1\u0006>b\r)";
        objectArray[88] = "f(RMST3*[Bk\u0162]\u007f\u001f\u0012\f\u0007`.\u0012G\u00047cmX\u0013\u000bPbh\u001a\u0017k";
        objectArray[89] = "Oty2\u001dbQs=6roHc<\u000f\u0013e_\nz!Ky\r`=3\u000e{23)r\b<Xt;7\n\u0003\u000b`z1MiLr?3r:X39t\u0018}Jv;K\u0016>Qt*t\u001f`\u000esCr\b~\t6:pJ;]\n;4\t<Su/\"B~2";
        objectArray[90] = "Ht:]md\u0003\";\u0007z\u0001\u03b9N>]9;\u0018+u\u000b8a\u000f";
        objectArray[91] = ";\u0010ot\f\u0000j\u001d:|<R:P\u000foUG+}T*V\u0004-\u0013>mDA/,";
        objectArray[92] = "\u0005RpM\u0007/\u001e\u0012c\u0007e<\r\u0011[\u0011\u00009\r\u0017e|\u0004m\r\u0000 \u0012T-PU\u001e";
        objectArray[93] = "9>8\u0017\u0010x`kn\u0015u\u0234\u0005`o\u0011\r/lny\u000bL";
        objectArray[94] = "\u0015\r=\u0010\u0015<\u001b\u001b'Q+:\u001a\u001d\t\tG)\u0017ao\u0002\u0012/H\u000b(\u0010W-w";
        objectArray[95] = "rB\"\u001blS\"\nf\u0000\u0002C!\u0007\u0001\u000ekH!\u0017\u001a\bcC,\u0007Z\\h\u00156D0\u001bzP4{";
        objectArray[96] = "nUn.f\u000eyY){\u0003HyAQ~\u007fJ\u007fI\u0014goJ'\\*pc\rr9";
        objectArray[97] = "cLd<w\u00146Nm3O\u055eX\u0012*6~\u0015$\tj%4w Mt41M6\u0017ueO\u000f'\f*90\u001b1GhX";
        objectArray[98] = "oI\u0010f\u0014\u001d}K\fs+\u008e\u0005\r\u001c!Q\u001f9\u001aI N";
        objectArray[99] = "\u0015B[\u001b@;ISZYp8\bEMG\u000bUATV_K6\u001b\u0005\u001b_poM\b\u0019E\u001fmHA]#";
        objectArray[100] = "\u001c\u001d&zq1\u000e\u001f:oN\u01b4vY*=43JN\u007f<+";
        objectArray[101] = "QrJ\u001fGB\u0000\u007f\u001f\u0017w\u0010P2*\u001e\u001e\u0007e)\u0010\u001e\u000b\u007f\u00030\nB\u0017\u0018\u00025HFw";
        objectArray[102] = "[|!wNu\u001fd!wt\u052a!t,t\bp\u001e04t\b";
        objectArray[103] = "d\n/\u000e\u0016^e\u000fm\nvHZM>\r\f\u00060\n,H\u000e";
        objectArray[104] = "^n-\u00070*A:>TB(P&+mr\"O*l\u000e(s\u0002*W";
        objectArray[105] = "D\u001f8l:E\u0004R`*a+\u0541#b.!\u0010AZ`ldD}[$/cJ\u0002O2d!+";
        objectArray[106] = "'Vl\u0014\u000e)v[9\u001c>{&\u0016\u0006s\u0007~r\u0010h\u0019@l7\u0012W";
        objectArray[107] = "2d\t\u001cYCgf\u0000\u0013aZd9\u0014\u0015\u001bmm2\u001d\u0015\u0007\\r_\u0007\u0000_G4#\u0017\t\u0018\u0018\tf\u0012A\u001b\u001fc!\u0000\u0004\u0019 05A\u0002^Jw'\u0004\u0000aXv$G\u0019\u001eL`o\u0005x";
        objectArray[108] = "-5\u0017_I@mxO\u0019\u0012.\u04cd\t\f\u0018T\u0011uv\u0018\u000e\u001fS\u0014";
        objectArray[109] = ";.\u0018q[ln,\u0011~c\u0122\u0000yU.\u0004?=(X{\f\u000f9\u007fPo\\e~m\u0015mc6j,\u0013*\tqxi\u0011\u0015Zu}.UlX78zi/_?=s\u0006-Zvy\u0015";
        objectArray[110] = "\u0016;2\u0015\u0014UG6g\u001d$\u0007\u0017{@\u0016E\u0007\u001cbd\u0014Xh\u001e}vJ\u0014\u0006Blw\b$";
        objectArray[111] = "\u0005\u000e\u0014QwMUFPJ\u0019]VK7DpVV[3NuN[7UE H\u0004]\u0012WeJ;";
        objectArray[112] = "4Q$\u0019\u001dI+\u00057JoM>\u0012\u0018\u001e\u001fQWSbCRK8Qg\n\u0016-";
        objectArray[113] = "\u001deG\f\r\tO;QI0\u0446!3QH\u000bDX1\u0013\r_x";
        objectArray[114] = "dbO|LLw#H) Cp@H6APj|JM\u001a\u001e;'C\"\u0018\u001brc%";
        objectArray[115] = "\u001c\u0019e>\")\u0007J$}R\u040f{T{:(`\u0014]x{o";
        objectArray[116] = "\u00146eU\u000f;\u0014:)Y3%\u0019;Y\u000fU6.*q\u0004^0\u0019=\u0017\u0012\u0003(\u0015'{W\u000b:LG";
        objectArray[117] = "\u001c%\u0006,'h@4\u0007n\u0017L?\u0003%SRQ<\u00127H\u0017b\u0002 A$y>\u0013!\u0003";
        objectArray[118] = "XC\u001bToC\rA\u0012[WA\u00185\u000e]2M\u0005\u0004*W)M\u0019\u0015\u00060;\u001cX\u001fZ\rj\u0011\r\u0017j\t=\u0019\u0019G\u0000N/\\\u001bxSZnZ\\\u0012\u0014H+XcBV\u0000jF\f@SI. ";
        objectArray[119] = "\r7hj\u007f_\f2*n\u001f_I%r6v\\3pi-$\u0004Jr+hp8";
        objectArray[120] = "\u0003\u000e\u007f@(uR\u0003*H\u00183\u0002N\u0015'!\"VH{Mf0\u0013JD_g3PS;Kqx\u00122";
        objectArray[121] = "\u0017c[J)>CbO\u0010I8\u001erZ\n1>\u001cgK\u001d\u0002>\u001ciMpp#\u00055\u000b\tra@a7I3$C2NKqa\u0017\u000e\u000e\u001ap#GdI\b5!x7M\rre\u00015\u000fH&Y";
        objectArray[122] = "x\u0015Mn,J-\u0017Da\u0014\u022fC\u0014\u0000:)O,\u0016\u0005sm";
        objectArray[123] = "]?=zQ \u0016`4=n&\u0001~,f\u0002\u0014P?t;nz\u0016\u007fw=\u0017xT:#\u0001";
        objectArray[124] = "N5j\u0001%^\u0001<k\bW\u0004R21\u001f;6\u0006s`Hha\u000es \u0003h\u0002E,)DWXE3jD.Z\u0007v>xm]\u000fs7\u0017oXF7Q";
        objectArray[125] = "VqeE'\u0006DsyP\u0018\u057d<5i\u0002b\u0004\u0000\"<\u0003}";
        objectArray[126] = "d;&\u00171*19/\u0018\t\u0170_lkHnyb=f\u001dfIfjn\t6#!x+\u000b\tp59-Lc7'|/s3uo=1\u001c1p&yW";
        objectArray[127] = "gT[/M4b\b\u00143,5dOz8H'd3\u001di\u001259VUiU f3";
        objectArray[128] = "GnsMZp\u0012=|W\u001c\u000f\u0011;~}\ni\u0012;xJ\u001d\u000f\u0003(8^\bn\u001d/|Zg";
        objectArray[129] = "/:\u0017l{x~7BdK>.z|\u000br/z|\u0013a5=?~,s4>|gSg\"u>\u0006";
        objectArray[130] = "`5L{Cv18\u0019ss*wI\u0010b\u001e1aew%\u0019rv6\u001db\u000b7t\tNvJ13c\td\u000f3\f3K,N-c1Ne\nK";
        objectArray[131] = "b\\RVg\\9\u000f\u0000SX\b?\u001da[<\u001a?a\u000f^*\u001bi\u0002U\u000fg\u001bR";
        objectArray[132] = "N <,\\\u0013\u0005\u007f5kc\u0015\u0012a-0\u000f'C!}icI\u0005`vk\u001aKG%\"W";
        objectArray[133] = "zATx\u0013\u001ejH\u0013'.\r\u007fP\u0012\u007fO\t~9S#\u0010\u000e:HV%VZ{9";
        objectArray[134] = "NB:\t\u001f1\\@&\u001c \u04fc$\u00066NZ3\u0018\u0011cOE";
        objectArray[135] = "{\u0019Xb\u0006H*\u0014\rj6\u0014li\u0019lY\u001avC\f\u0005\fI'\u0018\u0005j\u000eLn\\c";
        objectArray[136] = "\u0019V\u0019rvUI\u0016D'H@\u0019\u001a\u0019\u001fqA\u0005SHfs\u0003@\u0007t";
        objectArray[137] = "`#h)fRrigpY_m~f%\u000e\b2#=I\"M~od/?Vv\u007f";
        objectArray[138] = "cyZ@\u0005\u0004p8]\u0015i\u000bwAW\u000f\u0004\u0010amw\u000f\u0004\u0010Mg\\\u0010\u0002\u0003pfJqP\u00005{\u000f\u001b\u0017\u0012py0H\u0003Sv>Z\u000f\u0011\u0016t\u0001\nMYWjn\bH\u0010\u0013\f";
        objectArray[139] = "VA9B\u0017!\u0006\u0001d\u0017).K\u0012.FU(M\u007f7\u0017S%E\u001b(C@v7";
        objectArray[140] = "\u0010\b\u0015`Dg_XLf\u007f4\b\u001fCd\u0012\u0006\u0006\u0006Tm\u007fa\u0005[S?\u0015&\u0017\u001eQ\u0000";
        objectArray[141] = "NCC\u0018bz\u0017\u0016\u0015\u001a\u0007i\u001f\u0019\u0014\u0018}\u0013\r\u0007F\u0012:o\u001d\u000e\u0001M\u0007*\u0018F\u0002Jmm\n\u0003\u0000u>yK\u0005G\u001fyk\u000e\u0007x\rxhM\u001e\u0007\u0019n#\u000f\u007f";
        objectArray[142] = "\b#\u000fs\ra\u0013pN0}\u048don\u0011w\u0007(\u0000g\u00126@";
        objectArray[143] = "H8=lHyB;x>-{D FadiB1as-3U.{4Ni\u0004c{\u000f\u001doK <lG>\u0006 \u0007?AqEgde\u0010<E\\";
        objectArray[144] = "i-+f#\u0018rm8,A\u000ban\u001a6-\u0018l\u0012|=x\u001e3x;/=\u001c\f";
        objectArray[145] = "K]PgbC\u000fEPgX91SC \"\u0005\rD\u0016!=";
        objectArray[146] = "\u000b\u001a\u0006N,5KW^\bw[\u0141&\u001d\t1dSY\t\u001fz&2";
        objectArray[147] = "c\u0001\u0010jx>}\u0006Tn\u00173d\u0016UXv%u\u001bG\u0013.5'\u0005\u0015yi'b\u0007**}fd@@mo#f\u007f\u0013y.%!\u0015Tkk'\u001eFPn,cgD\u0012+x_f\u0000Q,v r\u0016\u001an\u0017";
        objectArray[148] = "#x2\"\b\u000f\"}p&h\u0016tb4u\u0013h\"f+'\u0005\u0016&v%th";
        objectArray[149] = "\u0007t\u007f\t@1\u001c4lC\"\"\u000f7QUC\"\u00027\u0011\u0001Ht\u0018t{FZ1\u001aK";
        objectArray[150] = "`\u0003X;<Up\n\u001fd\u0001Qx\u0000\u000b\\qEeB\u0003bfI\"\u0017f";
        objectArray[151] = "ng\u001e\u0011C'dd[C&2r\u007f$BJ/c8G\u0018\u001bbc\u0003\u0014\u001eT!$`NO\u0019!\u001f";
        objectArray[152] = ")x|\b\tjxu)\u000098(8\u001c\u0004P3(D~\u0005\u0000-z.9\u0017E/E";
        objectArray[153] = "[$\u001b3\u007f^\u000bdFfA_Wfvg;M\u0001&\u000fey\bU\u001aF23L\u0001y\u001cc~L:";
        objectArray[154] = "do3W\u0017\u0011ejqSw\u0006Z(\"T\rI0o0\u0011\u000f";
        objectArray[155] = "<CDDB\u000bp\fGX&\u001ftIX*\u001f\u000e4I\u001b@X\u001cqK$\u0013L]w\fNT^\u0018u3";
        objectArray[156] = "\u007f\\MV{Ea[\tR\u0014Eyh\nNpHcD\u0018/.\u00182\u001f\u0011@,\u001d{[w";
        objectArray[157] = "z\u0015,\u001fxZh_#FG\\{Y&\u0018+n,\u001fxO|9'\u00187\u0004xZlG>CG";
        objectArray[158] = ")GU\u0007_?>K\u0012R:}#BIE^h%F/Z\u0007b'B\u0010SY= +K\u0003Y\u007f0\u0014B]\u0006xY\u0012\u0012QVj9F\u0011@ElY";
        objectArray[159] = "WVk\u0007\u000eO\u0002Tb\b6\u043el\u001c~YUI\u0016\u0016}\u001c\u0007";
        objectArray[160] = "\nUj{'|\u001cQm*C)\nO\u0000@z,^Io*=>\u001bKP";
        objectArray[161] = "`\u0018\u001eV\u0005p$\u001bIH\u0000\t6N\rr\u0004h2@>D\u0001I0E\u001d]\rsY\u001aL_\u0005o=\u001b\u0017V\ndY";
        objectArray[162] = "Z\u0017z\u0012L\u001dM\u001b=G)[W\u0000`n@_P\u001ap+YOPBe\u0015NC\u0017\u0017\u0000";
        objectArray[163] = "8l;`PE8`wll[5a\u00049\u0001Q5{5&lUfp$c\u0002\u0005&-q]";
        objectArray[164] = "\u0010D-F\u007f\u001cSWy\u001dC^\tL?\u0019/i\u0013B=7*N\nD8\u001a>C\u0005+xAs\u0018\u000fDzD:\\i";
        objectArray[165] = "RX\u000fd\"]\u000eI\u000e&\u0012yq~,\u001bWdlc?\u001cN3RX\u000fd\"]\u000eI\u000e&";
        objectArray[166] = "g\u000e\u001b\\}X'CC\u001a&6\u04092AXx\u000e8\\\u0001\u0015 Hc";
        objectArray[167] = "S-j=]@\u001fbi!9F\b&\njS\u0016\u0018b`-AS\u001a]39\u0000U]7t+EWb";
        objectArray[168] = "3kLN9x!!C\u0017\u0006u>6BBQ\"`a\u001a.?%9`]H`jfcK";
        objectArray[169] = "0>\u001b=(Ne5\n^%\u0005C1\u00034 \u0013bW\u00078~Ejm\u0011<y\u0014\u000emVny\u0018aoS'=~";
        objectArray[170] = "sm?]\b4rh}Yh\u000f\nK\u0013,%\u0015\u0011^\u001egV-6)$\u0000W(t-";
        objectArray[171] = "b&;\u0016^$8(kE#-id\u0015CB-ddU\u0017I{~'?P[>|\u0018";
        objectArray[172] = "w`|v\u0001wuuzcgnzpBz\u0003rq\f%i\u001a4 u'+_`\u001c";
        objectArray[173] = "\u0016\u0016k\u0016\u000ft\b@y\u0015~`\u0018\u0006m\f\u0005wu\u0019>\u001b\u0013$\u001bI~FF\u001a\u0014Fm\u001b@tD\u00060N~";
        objectArray[174] = "Nw\u007f\u0015${\u001fz*\u001d\u0014)O7\u001f\u000e}<^\u001bDK~\u007fXt.\fl:ZK";
        objectArray[175] = "zh\u0015;rphj\t.M\u0111\u0010>\u001283j~;Nw/";
        objectArray[176] = "M6W-\u0015\t\u00184^\"-\u051fva\u001arJZK0\u0017'Bj\u000er]vL\u0015\u001ad\u00164-";
        objectArray[177] = "e<\u0006TZ`0>\u000f[b\u02b8^j\u0011\nYgd|\u0015\r\b";
        objectArray[178] = "jF\tMPBx\f\u0006\u0014oOg\u001b\u0007A8\u00189K^-\u0011Ke\u0004Z\u0014\u0013PcF";
        objectArray[179] = "ITQhT`\u0015EP*diWBO6\rj-\u0017T-_2T\u0015\u0016h\u000b\u000e";
        objectArray[180] = "JW0~\u0017L\\\r1/i\u001fY\u0006<j\u0015v\u0002\u0001#nR\u0015XPnni\u000eM\u0016ns\u0016\u001a[],\u0012";
        objectArray[181] = "-\u0001k\u0005u\u0000,Zb\n~d{Qq.t\u0002hf`\u0006\u007f\tnQw`iTv]m\f,\\d\u0004\r";
        objectArray[182] = "HM\u001d\u0011\u001aq\u0019@H\u0019*#I\rvv\u0013&\u001d\u000b\u0019\u001cT4X\t&";
        objectArray[183] = "S\u001fpEPr\u0006\u0014a&Y%\u0010\rlmX#\u0006\u0015lJ<{\u0007O{\u0019V<\u0015\ny&\u0005(T\f>LB:\u0011\u000e\u0001\u001fF?VJx\u001d\u0004z\u0002v;\u001a\f\u007f\u000b\u00199\u001fE;m";
        objectArray[184] = "#(nq[,qvx4f\u01b3\u001f~x5]af|:p\t]";
        objectArray[185] = "\u007f.y'\u0004F7.>2[#){;\u0012{iF/=5\u000f\u001f?-\u007fp[#";
        objectArray[186] = "uZ:?v8/Tjl\u000b1~\u0018\u000bfg\"sdmm2$,\u000e*\u007fw&\u0013";
        objectArray[187] = "sUu*\u007f\u001d \u0000n)1'\u0419l\u007fr!\u0019pVn )\u001d";
        objectArray[188] = "o}m'\u0001\re~(ud\rsa3-\u000f\u001a\u001e);6\u0018L}sj{\u0018w.u%8_\u0014t$h8dGrk+\u007f\u0007\u001d#&+D";
        objectArray[189] = "b #\u001b`rt$$J\u0004'b:H =\"6<&Jz0s>\u0019";
        objectArray[190] = "xc:;\r\u000f/yi=b\u0013\u007f\u0012<6\b\u0016+q.|\u0007O";
        objectArray[191] = "\fvXoP1YtQ`h\u01b17tC2\u0012m]3Qw\u0010R\u000e'\u0010qW8I5Ush?Qw\u0012oR)UpC\u000b";
        objectArray[192] = "\u000f2-qn\u0019^?xy^_\u000erMp7\\;iwp\"$]pm,>C\\u/(^\\\u001cu)w!H\n>k\u0016";
        Object[] objectArray2 = objectArray;
        objectArray[193] = "%L_addpNVn\\n\u001eJO}%jl\bAhg\u0007#\u0016V|1ua\u0018C>\\";
    }

    private static Class calcClass_767(long l, long l2) {
        Class<?> clazz = null;
        int n = ListHudElementUtil4.calcInt_1063(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListHudElementUtil4.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2301(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2302(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2303(long l, long l2) {
        int n = ListHudElementUtil4.calcInt_1063(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElementUtil4.calcClass_767(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElementUtil4.calcClass_767(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElementUtil4.calcField_2301(clazz3, string2, clazz2)) != null) {
                    ListHudElementUtil4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElementUtil4.calcField_2302(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElementUtil4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElementUtil4.calcClass_767(851960170086185L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2301(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2302(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2303(long l, long l2) {
        int n = ListHudElementUtil4.calcInt_1063(l, l2);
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
                clazz3 = ListHudElementUtil4.calcClass_767(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElementUtil4.calcClass_767(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElementUtil4.calcMethod_2301(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElementUtil4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElementUtil4.calcClass_767(851960170086185L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElementUtil4.calcMethod_2302(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElementUtil4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElementUtil4.calcClass_767(851960170086185L, 0L);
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

    private static MethodHandle calcMethodHandle_767(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e0' || c == '\u00c2' || c == '\u00d2' || c == '$') {
                field = ListHudElementUtil4.calcField_2303(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListHudElementUtil4.calcMethod_2303(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'N' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1068(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListHudElementUtil4.calcMethodHandle_767(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1217(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElementUtil4.class, "calcInt_1062", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ListHudElementUtil4.class, "calcObject_1068", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

