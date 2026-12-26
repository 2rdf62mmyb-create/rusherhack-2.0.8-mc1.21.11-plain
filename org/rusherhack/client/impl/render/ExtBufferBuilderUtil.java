/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.pip.GuiBannerResultRenderer;
import net.minecraft.client.gui.render.pip.GuiBookModelRenderer;
import net.minecraft.client.gui.render.pip.GuiEntityRenderer;
import net.minecraft.client.gui.render.pip.GuiProfilerChartRenderer;
import net.minecraft.client.gui.render.pip.GuiSignRenderer;
import net.minecraft.client.gui.render.pip.GuiSkinRenderer;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.resources.model.AtlasManager;
import net.minecraft.client.resources.model.MaterialSet;
import com.mojang.blaze3d.textures.GpuSampler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.util.ARGB;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import org.rusherhack.client.CipherUtil6;
import org.rusherhack.client.CipherUtil8;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.render.IMixinGuiGraphics;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.IScissorable;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.ByteArrayInputStreamUtil;
import org.rusherhack.client.impl.render.IllegalStateExceptionUtil;
import org.rusherhack.client.impl.render.PipelineManager;
import org.rusherhack.client.impl.render.ResourceIdentifierData;
import org.rusherhack.client.impl.render.ScreenRectangleTextureSetupData;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;
import org.rusherhack.mixin.duck.ExtBufferBuilder;

public final class ExtBufferBuilderUtil
implements IRenderer2D {
    private final FeatureRenderDispatcher FeatureRenderDispatcher;
    private IFontRenderer iFontRenderer;
    private int intValue;
    private final GuiRenderer GuiRenderer;
    public static final ExtBufferBuilderUtil CONST_960;
    private boolean boolValue;
    private boolean boolValue_1;
    private GuiGraphics GuiGraphics;
    private final GuiRenderState GuiRenderState;
    private final SubmitNodeStorage SubmitNodeStorage;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_1801;
    private static /* synthetic */ CallSite siteCS_1802;
    private static /* synthetic */ CallSite siteCS_1803;
    private static /* synthetic */ CallSite siteCS_1804;
    private static /* synthetic */ CallSite siteCS_1805;
    private static /* synthetic */ CallSite siteCS_1806;
    private static /* synthetic */ CallSite siteCS_1807;
    private static /* synthetic */ CallSite siteCS_1808;
    private static /* synthetic */ CallSite siteCS_1809;
    private static /* synthetic */ CallSite siteCS_1810;
    private static /* synthetic */ CallSite siteCS_1811;
    private static /* synthetic */ CallSite siteCS_1812;
    private static /* synthetic */ CallSite siteCS_1813;
    private static /* synthetic */ CallSite siteCS_1814;
    private static /* synthetic */ CallSite siteCS_1815;
    private static /* synthetic */ CallSite siteCS_1816;
    private static /* synthetic */ CallSite siteCS_1819;
    private static /* synthetic */ CallSite siteCS_1820;
    private static /* synthetic */ CallSite siteCS_1821;
    private static /* synthetic */ CallSite siteCS_1822;
    private static /* synthetic */ CallSite siteCS_1823;
    private static /* synthetic */ CallSite siteCS_1824;
    private static /* synthetic */ CallSite siteCS_1826;
    private static /* synthetic */ CallSite siteCS_1827;
    private static /* synthetic */ CallSite siteCS_1828;
    private static /* synthetic */ CallSite siteCS_1829;
    private static /* synthetic */ CallSite siteCS_1830;
    private static /* synthetic */ CallSite siteCS_1831;
    private static /* synthetic */ CallSite siteCS_1832;
    private static /* synthetic */ CallSite siteCS_1833;
    private static /* synthetic */ CallSite siteCS_1834;
    private static /* synthetic */ CallSite siteCS_1835;
    private static /* synthetic */ CallSite siteCS_1836;
    private static /* synthetic */ CallSite siteCS_1837;
    private static /* synthetic */ CallSite siteCS_1838;
    private static /* synthetic */ CallSite siteCS_1839;
    private static /* synthetic */ CallSite siteCS_1840;
    private static /* synthetic */ CallSite siteCS_1842;
    private static /* synthetic */ CallSite siteCS_1843;
    private static /* synthetic */ CallSite siteCS_1846;
    private static /* synthetic */ CallSite siteCS_1847;
    private static /* synthetic */ CallSite siteCS_1848;
    private static /* synthetic */ CallSite siteCS_1849;
    private static /* synthetic */ CallSite siteCS_1850;
    private static /* synthetic */ CallSite siteCS_1851;
    private static /* synthetic */ CallSite siteCS_1852;
    private static /* synthetic */ CallSite siteCS_1853;
    private static /* synthetic */ CallSite siteCS_1854;
    private static /* synthetic */ CallSite siteCS_1855;
    private static /* synthetic */ CallSite siteCS_1856;
    private static /* synthetic */ CallSite siteCS_1857;
    private static /* synthetic */ CallSite siteCS_1858;
    private static /* synthetic */ CallSite siteCS_1859;
    private static /* synthetic */ CallSite siteCS_1860;
    private static /* synthetic */ CallSite siteCS_1861;
    private static /* synthetic */ CallSite siteCS_1862;
    private static /* synthetic */ CallSite siteCS_1863;
    private static /* synthetic */ CallSite siteCS_1865;
    private static /* synthetic */ CallSite siteCS_1866;
    private static /* synthetic */ CallSite siteCS_1867;
    private static /* synthetic */ CallSite siteCS_1868;
    private static /* synthetic */ CallSite siteCS_1869;
    private static /* synthetic */ CallSite siteCS_1870;
    private static /* synthetic */ CallSite siteCS_1871;
    private static /* synthetic */ CallSite siteCS_1872;

    @Override
    public void end() {
        int n;
        GuiGraphics class_3322;
        ExtBufferBuilderUtil extBufferBuilderUtil;
        long l;
        block8: {
            int n2;
            l = longValue ^ 0x6F464EFB2F9FL;
            String[] stringArray = ResourceIdentifierData.getStringArray_7();
            ExtBufferBuilderUtil extBufferBuilderUtil2 = extBufferBuilderUtil = this;
            if (stringArray == null) {
                if (!extBufferBuilderUtil2.isBuilding()) {
                    throw new IllegalStateException(ExtBufferBuilderUtil.plainSite_1805(ExtBufferBuilderUtil.plainSite_1804(23631, 0x16F6EB24BBBA0248L ^ l), 7226087531522638791L, l));
                }
                extBufferBuilderUtil2 = extBufferBuilderUtil;
            }
            class_3322 = extBufferBuilderUtil2.GuiGraphics;
            n = n2 = 3 ^ 3;
            while (n < extBufferBuilderUtil.intValue) {
                ExtBufferBuilderUtil.plainSite_1806(class_3322, 7228060542737914453L, l);
                n = ++n2;
                if (stringArray == null) {
                    continue;
                }
                break block8;
            }
            ExtBufferBuilderUtil extBufferBuilderUtil3 = extBufferBuilderUtil;
            if (stringArray == null) {
                if (extBufferBuilderUtil3.iFontRenderer != null) {
                    extBufferBuilderUtil.iFontRenderer.end();
                }
                ExtBufferBuilderUtil extBufferBuilderUtil4 = extBufferBuilderUtil;
                extBufferBuilderUtil3 = extBufferBuilderUtil4;
                ((ExtBufferBuilderUtil)extBufferBuilderUtil4).iFontRenderer = null;
                n2 = extBufferBuilderUtil4.boolValue ? 1 : 0;
                ((ExtBufferBuilderUtil)extBufferBuilderUtil4).boolValue_1 = 3 >> 2;
                ((ExtBufferBuilderUtil)extBufferBuilderUtil4).GuiGraphics = null;
                ((ExtBufferBuilderUtil)extBufferBuilderUtil4).boolValue = 5 >> 3;
            }
            ((ExtBufferBuilderUtil)extBufferBuilderUtil3).intValue = 3 ^ 3;
            n = n2;
        }
        if (n == 0) {
            return;
        }
        class_3322 = RenderSystem.getShaderFog();
        if (class_3322 == null) {
            throw new IllegalStateException(ExtBufferBuilderUtil.plainSite_1813(ExtBufferBuilderUtil.plainSite_1812(3628, 0x771E1FA786B45029L ^ l), 7224059463243318512L, l));
        }
        ExtBufferBuilderUtil extBufferBuilderUtil5 = extBufferBuilderUtil;
        ExtBufferBuilderUtil extBufferBuilderUtil6 = extBufferBuilderUtil5;
        GuiGraphics class_3323 = class_3322;
        extBufferBuilderUtil6 = extBufferBuilderUtil6.GuiRenderer;
        ((GuiRenderer)extBufferBuilderUtil6).method_70890((GpuBufferSlice)class_3323);
        extBufferBuilderUtil6 = extBufferBuilderUtil5;
        ExtBufferBuilderUtil.plainSite_1814(extBufferBuilderUtil6.GuiRenderer, 7226211377586427582L, l);
        ExtBufferBuilderUtil.plainSite_1815(extBufferBuilderUtil5.SubmitNodeStorage, 7241218258856431767L, l);
        ExtBufferBuilderUtil.plainSite_1816(extBufferBuilderUtil5.FeatureRenderDispatcher, 7229036563667124242L, l);
    }

    @Override
    public void begin(GuiGraphics object) {
        long l = longValue ^ 0x32F6360EF2F6L;
        ExtBufferBuilderUtil extBufferBuilderUtil = extBufferBuilderUtil2;
        ExtBufferBuilderUtil extBufferBuilderUtil2 = object;
        object = extBufferBuilderUtil;
        IllegalStateExceptionUtil illegalStateExceptionUtil = IllegalStateExceptionUtil.CONST_817;
        ExtBufferBuilderUtil extBufferBuilderUtil3 = extBufferBuilderUtil2;
        Object object2 = object;
        ((ExtBufferBuilderUtil)object2).begin((GuiGraphics)extBufferBuilderUtil3, (IFontRenderer)illegalStateExceptionUtil);
    }

    @Override
    public void drawEllipse(double d, double d2, double d3, double d4, float f, int n, int n2) {
        ScreenRectangleTextureSetupData screenRectangleTextureSetupData;
        long l = longValue ^ 0x2CF598CDB965L;
        float f2 = f;
        ExtBufferBuilderUtil extBufferBuilderUtil = this;
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)extBufferBuilderUtil.GuiGraphics.method_51448());
        float f3 = (float)(d - d3);
        float f4 = (float)(d2 - d4);
        float f5 = (float)d3 * 2.0f;
        float f6 = (float)d4 * 2.0f;
        ScreenRectangleTextureSetupData screenRectangleTextureSetupData2 = screenRectangleTextureSetupData = new ScreenRectangleTextureSetupData(PipelineManager.CONST_745, TextureSetup.method_70899(), extBufferBuilderUtil.GuiGraphics, extBufferBuilderUtil.calcclass_8030_2(f3, f4, f5, f6), class_45882 -> {
            long l = longValue ^ 0x2A415BFFE892L;
            Matrix3x2f matrix3x2f = matrix3x2f;
            matrix3x2f = class_45882;
            class_45882 = matrix3x2f;
            matrix3x2f = (ExtBufferBuilder)matrix3x2f;
            float f6 = f4 + f6;
            float f7 = f3;
            VertexConsumer class_45883 = class_45882;
            Object object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f7, f6);
            matrix3x2f.method_22913(0.0f, 0.0f);
            matrix3x2f.rusherhack$setDimensions(f5, f6);
            matrix3x2f.method_75298(f2);
            matrix3x2f.method_39415(n);
            matrix3x2f.rusherhack$setOutlineColor(n2);
            f6 = f4 + f6;
            f7 = f3 + f5;
            class_45883 = class_45882;
            object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f7, f6);
            matrix3x2f.method_22913(f5, 0.0f);
            matrix3x2f.rusherhack$setDimensions(f5, f6);
            matrix3x2f.method_75298(f2);
            matrix3x2f.method_39415(n);
            matrix3x2f.rusherhack$setOutlineColor(n2);
            f6 = f4;
            f7 = f3 + f5;
            class_45883 = class_45882;
            object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f7, f6);
            matrix3x2f.method_22913(f5, f6);
            matrix3x2f.rusherhack$setDimensions(f5, f6);
            matrix3x2f.method_75298(f2);
            matrix3x2f.method_39415(n);
            matrix3x2f.rusherhack$setOutlineColor(n2);
            f6 = f4;
            f7 = f3;
            class_45883 = class_45882;
            object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f7, f6);
            matrix3x2f.method_22913(0.0f, f6);
            matrix3x2f.rusherhack$setDimensions(f5, f6);
            matrix3x2f.method_75298(f2);
            matrix3x2f.method_39415(n);
            matrix3x2f.rusherhack$setOutlineColor(n2);
        });
        GuiRenderState class_112462 = ((IMixinGuiGraphics)extBufferBuilderUtil.GuiGraphics).getGuiRenderState();
        class_112462.method_70919((GuiElementRenderState)screenRectangleTextureSetupData2);
    }

    @Override
    public void drawGradientRectangle(double d, double d2, double d3, double d4, double d5, double d6, int n, int n2) {
        ScreenRectangleTextureSetupData screenRectangleTextureSetupData;
        long l = longValue ^ 0x494A311D655L;
        int n3 = n;
        ExtBufferBuilderUtil extBufferBuilderUtil = this;
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)extBufferBuilderUtil.GuiGraphics.method_51448());
        float f = (float)(d3 - d);
        float f2 = (float)(d4 - d2);
        ScreenRectangleTextureSetupData screenRectangleTextureSetupData2 = screenRectangleTextureSetupData = new ScreenRectangleTextureSetupData(PipelineManager.CONST_750, TextureSetup.method_70899(), extBufferBuilderUtil.GuiGraphics, extBufferBuilderUtil.calcclass_8030_2(d, d2, d5, d6), class_45882 -> {
            long l = longValue ^ 0x610B9EBB032L;
            Matrix3x2f matrix3x2f = matrix3x2f;
            matrix3x2f = class_45882;
            class_45882 = matrix3x2f;
            matrix3x2f = (ExtBufferBuilder)matrix3x2f;
            float f3 = (float)d2;
            float f4 = (float)d;
            VertexConsumer class_45883 = class_45882;
            Object object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f4, f3);
            ExtBufferBuilderUtil.plainSite_1832(matrix3x2f, 0.0f, 0.0f, -292971580816931857L, l);
            matrix3x2f.rusherhack$setDimensions(f, f2);
            matrix3x2f.method_39415(n3);
            matrix3x2f.rusherhack$setOutlineColor(n2);
            f3 = (float)(d2 + d6);
            f4 = (float)d;
            class_45883 = class_45882;
            object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f4, f3);
            ExtBufferBuilderUtil.plainSite_1833(matrix3x2f, 0.0f, (float)d6, -292971580816931857L, l);
            matrix3x2f.rusherhack$setDimensions(f, f2);
            matrix3x2f.method_39415(n3);
            matrix3x2f.rusherhack$setOutlineColor(n2);
            f3 = (float)(d2 + d6);
            f4 = (float)(d + d5);
            class_45883 = class_45882;
            object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f4, f3);
            ExtBufferBuilderUtil.plainSite_1834(matrix3x2f, (float)d5, (float)d6, -292971580816931857L, l);
            matrix3x2f.rusherhack$setDimensions(f, f2);
            matrix3x2f.method_39415(n3);
            matrix3x2f.rusherhack$setOutlineColor(n2);
            f3 = (float)d2;
            f4 = (float)(d + d5);
            class_45883 = class_45882;
            object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f4, f3);
            ExtBufferBuilderUtil.plainSite_1835(matrix3x2f, (float)d5, 0.0f, -292971580816931857L, l);
            matrix3x2f.rusherhack$setDimensions(f, f2);
            matrix3x2f.method_39415(n3);
            matrix3x2f.rusherhack$setOutlineColor(n2);
        });
        GuiRenderState class_112462 = ((IMixinGuiGraphics)extBufferBuilderUtil.GuiGraphics).getGuiRenderState();
        class_112462.method_70919((GuiElementRenderState)screenRectangleTextureSetupData2);
    }

    @Override
    public void drawLine(double d, double d2, double d3, double d4, float f, int n) {
        ScreenRectangleTextureSetupData screenRectangleTextureSetupData;
        float f2;
        long l = longValue ^ 0x4D44B9CED60BL;
        ExtBufferBuilderUtil extBufferBuilderUtil = this;
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)extBufferBuilderUtil.GuiGraphics.method_51448());
        String[] stringArray = ResourceIdentifierData.getStringArray_7();
        float f3 = (float)d;
        float f4 = (float)d2;
        float f5 = (float)d3;
        float f6 = (float)d4;
        float f7 = f5 - f3;
        float f8 = f6 - f4;
        float f9 = f7;
        float f10 = f8;
        float f11 = f2 = (float)ExtBufferBuilderUtil.plainSite_1819(f9 * f9 + f10 * f10, -7068046967267143788L, l);
        float f12 = 1.0E-5f;
        if (stringArray == null) {
            if (f11 < f12) {
                return;
            }
            f11 = f;
            f12 = 0.5f;
        }
        float f13 = f11 * f12;
        f8 = -f8 / f2 * f13;
        f7 = f7 / f2 * f13;
        f2 = f3 + f8;
        f13 = f4 + f7;
        f3 -= f8;
        f4 -= f7;
        float f14 = f5 + f8;
        float f15 = f6 + f7;
        f5 -= f8;
        f6 -= f7;
        double d5 = ExtBufferBuilderUtil.plainSite_1820(f, -7067199863987592078L, l) + 2.0;
        double d6 = ExtBufferBuilderUtil.plainSite_1821(d, d3, -7074360138708993847L, l) - d5;
        double d7 = ExtBufferBuilderUtil.plainSite_1822(d2, d4, -7074360138708993847L, l) - d5;
        d = ExtBufferBuilderUtil.plainSite_1823(d3 - d, -7067468392616661907L, l) + d5 * 2.0;
        d2 = ExtBufferBuilderUtil.plainSite_1824(d4 - d2, -7067468392616661907L, l) + d5 * 2.0;
        ScreenRectangleTextureSetupData screenRectangleTextureSetupData2 = screenRectangleTextureSetupData = new ScreenRectangleTextureSetupData(PipelineManager.CONST_752, TextureSetup.method_70899(), extBufferBuilderUtil.GuiGraphics, extBufferBuilderUtil.calcclass_8030_2(d6, d7, d, d2), class_45882 -> {
            long l = longValue ^ 0x5D5EF6BA8ED0L;
            Matrix3x2f matrix3x2f2 = matrix3x2f;
            matrix3x2f = class_45882;
            class_45882 = matrix3x2f2;
            float f9 = f13;
            float f10 = f2;
            VertexConsumer class_45883 = class_45882;
            Matrix3x2f matrix3x2f3 = matrix3x2f;
            ((VertexConsumer)matrix3x2f3).method_70815((Matrix3x2fc)class_45883, f10, f9).method_39415(n);
            f9 = f15;
            f10 = f14;
            class_45883 = class_45882;
            matrix3x2f3 = matrix3x2f;
            ((VertexConsumer)matrix3x2f3).method_70815((Matrix3x2fc)class_45883, f10, f9).method_39415(n);
            f9 = f6;
            f10 = f5;
            class_45883 = class_45882;
            matrix3x2f3 = matrix3x2f;
            ((VertexConsumer)matrix3x2f3).method_70815((Matrix3x2fc)class_45883, f10, f9).method_39415(n);
            f9 = f4;
            f10 = f3;
            class_45883 = class_45882;
            matrix3x2f3 = matrix3x2f;
            ((VertexConsumer)matrix3x2f3).method_70815((Matrix3x2fc)class_45883, f10, f9).method_39415(n);
            f9 = f6;
            f10 = f5;
            class_45883 = class_45882;
            matrix3x2f3 = matrix3x2f;
            ((VertexConsumer)matrix3x2f3).method_70815((Matrix3x2fc)class_45883, f10, f9).method_39415(n);
            f9 = f13;
            f10 = f2;
            class_45883 = class_45882;
            matrix3x2f3 = matrix3x2f;
            ((VertexConsumer)matrix3x2f3).method_70815((Matrix3x2fc)class_45883, f10, f9).method_39415(n);
        });
        GuiRenderState class_112462 = ((IMixinGuiGraphics)extBufferBuilderUtil.GuiGraphics).getGuiRenderState();
        class_112462.method_70919((GuiElementRenderState)screenRectangleTextureSetupData2);
    }

    private void doclass_332_1(GuiGraphics object, Matrix3x2fStack matrix3x2fStack, IFontRenderer iFontRenderer, boolean bl) {
        block6: {
            IFontRenderer iFontRenderer2;
            Object object2;
            ExtBufferBuilderUtil extBufferBuilderUtil;
            block5: {
                long l = longValue ^ 0x298328D53710L;
                String[] stringArray = ResourceIdentifierData.getStringArray_7();
                ExtBufferBuilderUtil extBufferBuilderUtil2 = extBufferBuilderUtil3;
                ExtBufferBuilderUtil extBufferBuilderUtil3 = object;
                Object object3 = object = extBufferBuilderUtil2;
                if (stringArray == null) {
                    if (((ExtBufferBuilderUtil)object3).isBuilding()) {
                        String string = ExtBufferBuilderUtil.plainSite_1826(25367, 0x557F154B48BF259CL ^ l);
                        throw new IllegalStateException(PlayerMessage.calcString_112(string));
                    }
                    Object object4 = object;
                    ((ExtBufferBuilderUtil)object4).GuiGraphics = (GuiGraphics)extBufferBuilderUtil3;
                    extBufferBuilderUtil = matrix3x2fStack;
                    object2 = (IMixinGuiGraphics)((ExtBufferBuilderUtil)object4).GuiGraphics;
                    ((IMixinGuiGraphics)object2).setPose((Matrix3x2fStack)extBufferBuilderUtil);
                    Object object5 = object;
                    object3 = object5;
                    Object object6 = object;
                    ((ExtBufferBuilderUtil)object6).boolValue_1 = 5 >> 2;
                    ((ExtBufferBuilderUtil)object6).boolValue = bl;
                    ((ExtBufferBuilderUtil)object5).intValue = 3 & 4;
                    ((ExtBufferBuilderUtil)object5).iFontRenderer = iFontRenderer;
                }
                iFontRenderer2 = ((ExtBufferBuilderUtil)object3).iFontRenderer;
                if (stringArray != null) break block5;
                if (iFontRenderer2 == null) break block6;
                iFontRenderer2 = ((ExtBufferBuilderUtil)object).iFontRenderer;
            }
            extBufferBuilderUtil = extBufferBuilderUtil3;
            object2 = iFontRenderer2;
            object2.begin((GuiGraphics)extBufferBuilderUtil);
        }
    }

    public ExtBufferBuilderUtil() {
        ExtBufferBuilderUtil extBufferBuilderUtil;
        long l = longValue ^ 0x2958A29283F2L;
        ExtBufferBuilderUtil extBufferBuilderUtil2 = extBufferBuilderUtil = extBufferBuilderUtil6;
        ExtBufferBuilderUtil extBufferBuilderUtil3 = extBufferBuilderUtil;
        ((ExtBufferBuilderUtil)extBufferBuilderUtil3).boolValue_1 = (2 & 5) != 0;
        ((ExtBufferBuilderUtil)extBufferBuilderUtil3).GuiGraphics = null;
        ((ExtBufferBuilderUtil)extBufferBuilderUtil2).boolValue = (3 ^ 3) != 0;
        ((ExtBufferBuilderUtil)extBufferBuilderUtil2).iFontRenderer = null;
        ExtBufferBuilderUtil extBufferBuilderUtil4 = extBufferBuilderUtil;
        extBufferBuilderUtil.GuiRenderState = new GuiRenderState();
        ExtBufferBuilderUtil extBufferBuilderUtil5 = extBufferBuilderUtil;
        extBufferBuilderUtil.SubmitNodeStorage = new SubmitNodeStorage();
        ((ExtBufferBuilderUtil)extBufferBuilderUtil).intValue = 5 >> 3;
        ExtBufferBuilderUtil extBufferBuilderUtil6 = Globals.Minecraft.method_22940().method_23000();
        AtlasManager class_116972 = Globals.Minecraft.method_72703();
        ExtBufferBuilderUtil extBufferBuilderUtil7 = extBufferBuilderUtil;
        extBufferBuilderUtil.FeatureRenderDispatcher = new FeatureRenderDispatcher(extBufferBuilderUtil.SubmitNodeStorage, Globals.Minecraft.method_1541(), (MultiBufferSource.class_4598)extBufferBuilderUtil6, class_116972, Globals.Minecraft.method_22940().method_23003(), Globals.Minecraft.method_22940().method_23001(), Globals.Minecraft.font);
        ExtBufferBuilderUtil extBufferBuilderUtil8 = extBufferBuilderUtil;
        ExtBufferBuilderUtil extBufferBuilderUtil9 = extBufferBuilderUtil;
        extBufferBuilderUtil7.GuiRenderer = new GuiRenderer(extBufferBuilderUtil.GuiRenderState, (MultiBufferSource.class_4598)extBufferBuilderUtil6, (SubmitNodeCollector)extBufferBuilderUtil9.SubmitNodeStorage, extBufferBuilderUtil9.FeatureRenderDispatcher, List.of(new GuiEntityRenderer((MultiBufferSource.class_4598)extBufferBuilderUtil6, Globals.Minecraft.method_1561()), new GuiSkinRenderer((MultiBufferSource.class_4598)extBufferBuilderUtil6), new GuiBookModelRenderer((MultiBufferSource.class_4598)extBufferBuilderUtil6), new GuiBannerResultRenderer((MultiBufferSource.class_4598)extBufferBuilderUtil6, (MaterialSet)class_116972), new GuiSignRenderer((MultiBufferSource.class_4598)extBufferBuilderUtil6, (MaterialSet)class_116972), new GuiProfilerChartRenderer((MultiBufferSource.class_4598)extBufferBuilderUtil6)));
    }

    @Override
    public void drawRectangle(double d, double d2, double d3, double d4, float f, int n, int n2) {
        ScreenRectangleTextureSetupData screenRectangleTextureSetupData;
        long l = longValue ^ 0x7BA837E21DD7L;
        float f2 = f;
        ExtBufferBuilderUtil extBufferBuilderUtil = this;
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)extBufferBuilderUtil.GuiGraphics.method_51448());
        ScreenRectangleTextureSetupData screenRectangleTextureSetupData2 = screenRectangleTextureSetupData = new ScreenRectangleTextureSetupData(PipelineManager.CONST_760, TextureSetup.method_70899(), extBufferBuilderUtil.GuiGraphics, extBufferBuilderUtil.calcclass_8030_2(d, d2, d3, d4), class_45882 -> {
            long l = longValue ^ 0x74F02F9AB51DL;
            Matrix3x2f matrix3x2f = matrix3x2f;
            matrix3x2f = class_45882;
            class_45882 = matrix3x2f;
            matrix3x2f = (ExtBufferBuilder)matrix3x2f;
            float f2 = (float)(d2 + d4);
            float f3 = (float)d;
            VertexConsumer class_45883 = class_45882;
            Object object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f3, f2);
            matrix3x2f.method_22913(0.0f, 0.0f);
            matrix3x2f.rusherhack$setDimensions((float)d3, (float)d4);
            matrix3x2f.method_75298(f2);
            matrix3x2f.method_39415(n);
            matrix3x2f.rusherhack$setOutlineColor(n2);
            f2 = (float)(d2 + d4);
            f3 = (float)(d + d3);
            class_45883 = class_45882;
            object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f3, f2);
            matrix3x2f.method_22913((float)d3, 0.0f);
            matrix3x2f.rusherhack$setDimensions((float)d3, (float)d4);
            matrix3x2f.method_75298(f2);
            matrix3x2f.method_39415(n);
            matrix3x2f.rusherhack$setOutlineColor(n2);
            f2 = (float)d2;
            f3 = (float)(d + d3);
            class_45883 = class_45882;
            object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f3, f2);
            matrix3x2f.method_22913((float)d3, (float)d4);
            matrix3x2f.rusherhack$setDimensions((float)d3, (float)d4);
            matrix3x2f.method_75298(f2);
            matrix3x2f.method_39415(n);
            matrix3x2f.rusherhack$setOutlineColor(n2);
            f2 = (float)d2;
            f3 = (float)d;
            class_45883 = class_45882;
            object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f3, f2);
            matrix3x2f.method_22913(0.0f, (float)d4);
            matrix3x2f.rusherhack$setDimensions((float)d3, (float)d4);
            matrix3x2f.method_75298(f2);
            matrix3x2f.method_39415(n);
            matrix3x2f.rusherhack$setOutlineColor(n2);
        });
        GuiRenderState class_112462 = ((IMixinGuiGraphics)extBufferBuilderUtil.GuiGraphics).getGuiRenderState();
        class_112462.method_70919((GuiElementRenderState)screenRectangleTextureSetupData2);
    }

    @Override
    public boolean isBuilding() {
        long l = longValue ^ 0x13FF5C8E82FL;
        return this.boolValue_1;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ExtBufferBuilderUtil.longValue = VectorUtil.calcUtil3_2(675770972823201544L, -9202428870549059799L, MethodHandles.lookup().lookupClass()).calcLong_10(62682828492402L);
                ExtBufferBuilderUtil.listOfObject = new Object[157];
                ExtBufferBuilderUtil.listOfString_2 = new String[157];
                ExtBufferBuilderUtil.doVoid_330();
                ExtBufferBuilderUtil.map = new HashMap<K, V>(13);
                var0 = ExtBufferBuilderUtil.longValue ^ 34743319242507L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[4];
                var7_4 = 0;
                var6_5 = "\u009ca\u00f8\u00d4\u00c9\u00ab\u00890\u0002\u00fd\u00f6j\u0013\u00ac\u0081(\u00f3\u00d1\u00c5r\u009fL\fPuo\u00ee\u00cc\u00da\u009e\u009b\u00b16\u00b3\u001a\u009c\u008a\u00ad\u008b\u00bb0\u00cb\u0095\u00d6;\u0092DE@\u0010\u00ff\u00d0`30\u009fj\u00ab\u001d\u001e\u00db}'\u001bh\u0015\b\u00e1\u00bavw\u00d1\u00c1\u00fe\u0091\u00db\u0084\u00b4\u00dc\u0092\u000e\u00b0>\u0012\u00e9\u00e2U\u00ea\u001a\u000b\f\u0084}\u00dd{` \u00cd\u0002u\u001a\u009f.3\u0090\u00ee\u00c1\u00e5\u00a0f\u00c2Z>";
                var8_6 = "\u009ca\u00f8\u00d4\u00c9\u00ab\u00890\u0002\u00fd\u00f6j\u0013\u00ac\u0081(\u00f3\u00d1\u00c5r\u009fL\fPuo\u00ee\u00cc\u00da\u009e\u009b\u00b16\u00b3\u001a\u009c\u008a\u00ad\u008b\u00bb0\u00cb\u0095\u00d6;\u0092DE@\u0010\u00ff\u00d0`30\u009fj\u00ab\u001d\u001e\u00db}'\u001bh\u0015\b\u00e1\u00bavw\u00d1\u00c1\u00fe\u0091\u00db\u0084\u00b4\u00dc\u0092\u000e\u00b0>\u0012\u00e9\u00e2U\u00ea\u001a\u000b\f\u0084}\u00dd{` \u00cd\u0002u\u001a\u009f.3\u0090\u00ee\u00c1\u00e5\u00a0f\u00c2Z>".length();
                var5_7 = 48;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = ExtBufferBuilderUtil.calcString_206(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0082\u00a7W\u001c\u00a9\u008c\u00da\u0003\u00a8\u00b8g'\u00f7\u0011\u00dex\u007f$\u0087\u00ac\u00bd?\u008b=\u00d1\u00d1\u00c3\u00faE\u00ac\u00c0\u00e2\u00bb\u00bf*+\f\u00db\u00d6\u00db \u00f1O\u00f7\u00ac\u00aeN\u00ef\u00bb\u00db\u0082\u00e4N\u00ed[\u00f5\u00848\u00df\u00d4\u007fZ\u00db\u00b7\u00e1\u0081\u00cb\u00cf\u00b9\u008a\u0081\u001a\u00e6";
                    var8_6 = "\u0082\u00a7W\u001c\u00a9\u008c\u00da\u0003\u00a8\u00b8g'\u00f7\u0011\u00dex\u007f$\u0087\u00ac\u00bd?\u008b=\u00d1\u00d1\u00c3\u00faE\u00ac\u00c0\u00e2\u00bb\u00bf*+\f\u00db\u00d6\u00db \u00f1O\u00f7\u00ac\u00aeN\u00ef\u00bb\u00db\u0082\u00e4N\u00ed[\u00f5\u00848\u00df\u00d4\u007fZ\u00db\u00b7\u00e1\u0081\u00cb\u00cf\u00b9\u008a\u0081\u001a\u00e6".length();
                    var5_7 = 40;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = ExtBufferBuilderUtil.calcString_206(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        ExtBufferBuilderUtil.listOfString = var9_3;
        ExtBufferBuilderUtil.listOfString_1 = new String[4];
        ExtBufferBuilderUtil.CONST_960 = new ExtBufferBuilderUtil();
        ExtBufferBuilderUtil.listOfString[3] = "\u0082pPi\u00a7\u00d3~\u0080>F\u0087\u00aa\u00a6\u00b0.\u00bc";
        ExtBufferBuilderUtil.listOfString_2[1] = "java/lang/Integer";
        ExtBufferBuilderUtil.listOfString_2[3] = "java/lang/Float";
        ExtBufferBuilderUtil.listOfString_2[7] = "java/lang/Double";
        ExtBufferBuilderUtil.listOfString_2[8] = "org.rusherhack.client.impl.render.\u042a";
        ExtBufferBuilderUtil.listOfString_2[12] = "java/lang/Void";
        ExtBufferBuilderUtil.listOfString_2[16] = "net.minecraft.client.gui.GuiGraphics";
        ExtBufferBuilderUtil.listOfString_2[34] = "org.rusherhack.client.api.render.font.IFontRenderer";
        ExtBufferBuilderUtil.listOfString_2[35] = "java/lang/Boolean";
    }

    @Override
    public void popScissorBox() {
        long l = longValue ^ 0x3B18714B2926L;
        ExtBufferBuilderUtil extBufferBuilderUtil = this;
        Object object = extBufferBuilderUtil.GuiGraphics;
        object.method_44380();
        ((ExtBufferBuilderUtil)extBufferBuilderUtil).intValue = extBufferBuilderUtil.intValue - (2 ^ 3);
        if (extBufferBuilderUtil.intValue < 0) {
            object = ExtBufferBuilderUtil.plainSite_1843(31449, 0x335033D90984A266L ^ l);
            throw new IllegalStateException(CipherUtil8.calcString_1168((String)object));
        }
    }

    @Override
    public void drawGraphicRectangle(IGraphic iGraphic, double d, double d2, double d3, double d4, float f, double d5) {
        Object object;
        IGraphic iGraphic2;
        ExtBufferBuilderUtil extBufferBuilderUtil;
        block13: {
            block12: {
                Object object2;
                block11: {
                    String[] stringArray;
                    block10: {
                        block7: {
                            double d6;
                            block9: {
                                block8: {
                                    long l = longValue ^ 0x16C7FB9142FEL;
                                    stringArray = ResourceIdentifierData.getStringArray_7();
                                    extBufferBuilderUtil = object;
                                    if (iGraphic == null) break block7;
                                    double d7 = d3 - 0.0;
                                    d6 = d7 == 0.0 ? 0 : (d7 > 0.0 ? 1 : -1);
                                    if (stringArray != null) break block8;
                                    if (d6 == false) break block7;
                                    double d8 = d4 - 0.0;
                                    d6 = d8 == 0.0 ? 0 : (d8 > 0.0 ? 1 : -1);
                                }
                                if (stringArray != null) break block9;
                                if (d6 == false) break block7;
                                float f2 = f - 0.0f;
                                d6 = f2 == 0.0f ? 0 : (f2 < 0.0f ? -1 : 1);
                            }
                            if (d6 > 0) break block10;
                        }
                        return;
                    }
                    iGraphic2 = iGraphic;
                    object2 = object = ByteArrayInputStreamUtil.calcVoidUtil(iGraphic2);
                    if (stringArray != null) break block11;
                    if (object2 == null) break block12;
                    object2 = object;
                }
                if (((CipherUtil6)object2).getclass_2960() != null) break block13;
            }
            return;
        }
        Object object3 = ((CipherUtil6)object).getclass_2960();
        iGraphic2 = Globals.Minecraft.method_1531();
        AbstractTexture ItemModels = ((TextureManager)iGraphic2).method_4619(object3);
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)extBufferBuilderUtil.GuiGraphics.method_51448());
        IGraphic iGraphic3 = iGraphic;
        float f3 = (float)iGraphic3.getXOffset() / (float)((CipherUtil6)object).getInt_97();
        float f4 = (float)iGraphic3.getYOffset() / (float)((CipherUtil6)object).getInt_96();
        float f5 = (float)(iGraphic3.getXOffset() + iGraphic.getWidth()) / (float)((CipherUtil6)object).getInt_97();
        float f6 = (float)(iGraphic3.getYOffset() + iGraphic.getHeight()) / (float)((CipherUtil6)object).getInt_96();
        int n = ARGB.method_61317((float)f);
        if (d5 <= 0.0) {
            object3 = ItemModels.method_75484();
            iGraphic2 = ItemModels.method_71659();
            object = new ScreenRectangleTextureSetupData(RenderPipelines.GUI_TEXTURED, TextureSetup.method_70900((GpuTextureView)((GpuTextureView)iGraphic2), (GpuSampler)((GpuSampler)object3)), extBufferBuilderUtil.GuiGraphics, extBufferBuilderUtil.calcclass_8030_2(d, d2, d3, d4), class_45882 -> {
                long l = longValue ^ 0x324C9A5EBB3CL;
                Matrix3x2f matrix3x2f2 = matrix3x2f;
                matrix3x2f = class_45882;
                class_45882 = matrix3x2f2;
                float f5 = (float)d2;
                float f6 = (float)d;
                VertexConsumer class_45883 = class_45882;
                Matrix3x2f matrix3x2f3 = matrix3x2f;
                ((VertexConsumer)matrix3x2f3).method_70815((Matrix3x2fc)class_45883, f6, f5).method_22913(f3, f4).method_39415(n);
                f5 = (float)(d2 + d4);
                f6 = (float)d;
                class_45883 = class_45882;
                matrix3x2f3 = matrix3x2f;
                ((VertexConsumer)matrix3x2f3).method_70815((Matrix3x2fc)class_45883, f6, f5).method_22913(f3, f6).method_39415(n);
                f5 = (float)(d2 + d4);
                f6 = (float)(d + d3);
                class_45883 = class_45882;
                matrix3x2f3 = matrix3x2f;
                ((VertexConsumer)matrix3x2f3).method_70815((Matrix3x2fc)class_45883, f6, f5).method_22913(f5, f6).method_39415(n);
                f5 = (float)d2;
                f6 = (float)(d + d3);
                class_45883 = class_45882;
                matrix3x2f3 = matrix3x2f;
                ((VertexConsumer)matrix3x2f3).method_70815((Matrix3x2fc)class_45883, f6, f5).method_22913(f5, f4).method_39415(n);
            });
            object3 = object;
            iGraphic2 = ((IMixinGuiGraphics)extBufferBuilderUtil.GuiGraphics).getGuiRenderState();
            ((GuiRenderState)iGraphic2).method_70919((GuiElementRenderState)object3);
            return;
        }
        object3 = ItemModels.method_75484();
        iGraphic2 = ItemModels.method_71659();
        object = new ScreenRectangleTextureSetupData(PipelineManager.CONST_754, TextureSetup.method_70900((GpuTextureView)((GpuTextureView)iGraphic2), (GpuSampler)((GpuSampler)object3)), extBufferBuilderUtil.GuiGraphics, extBufferBuilderUtil.calcclass_8030_2(d, d2, d3, d4), class_45882 -> {
            long l = longValue ^ 0x514CD7825660L;
            Matrix3x2f matrix3x2f = matrix3x2f;
            matrix3x2f = class_45882;
            class_45882 = matrix3x2f;
            matrix3x2f = (ExtBufferBuilder)matrix3x2f;
            float f5 = (float)d2;
            float f6 = (float)d;
            VertexConsumer class_45883 = class_45882;
            Object object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f6, f5);
            matrix3x2f.method_22913(f3, f4);
            ExtBufferBuilderUtil.plainSite_1867(matrix3x2f, 0.0f, 0.0f, 2142992942576870845L, l);
            matrix3x2f.rusherhack$setDimensions((float)d3, (float)d4);
            matrix3x2f.rusherhack$setRadius((float)d5);
            matrix3x2f.method_39415(n);
            f5 = (float)(d2 + d4);
            f6 = (float)d;
            class_45883 = class_45882;
            object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f6, f5);
            matrix3x2f.method_22913(f3, f6);
            ExtBufferBuilderUtil.plainSite_1868(matrix3x2f, 0.0f, (float)d4, 2142992942576870845L, l);
            matrix3x2f.rusherhack$setDimensions((float)d3, (float)d4);
            matrix3x2f.rusherhack$setRadius((float)d5);
            matrix3x2f.method_39415(n);
            f5 = (float)(d2 + d4);
            f6 = (float)(d + d3);
            class_45883 = class_45882;
            object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f6, f5);
            matrix3x2f.method_22913(f5, f6);
            ExtBufferBuilderUtil.plainSite_1869(matrix3x2f, (float)d3, (float)d4, 2142992942576870845L, l);
            matrix3x2f.rusherhack$setDimensions((float)d3, (float)d4);
            matrix3x2f.rusherhack$setRadius((float)d5);
            matrix3x2f.method_39415(n);
            f5 = (float)d2;
            f6 = (float)(d + d3);
            class_45883 = class_45882;
            object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f6, f5);
            matrix3x2f.method_22913(f5, f4);
            ExtBufferBuilderUtil.plainSite_1870(matrix3x2f, (float)d3, 0.0f, 2142992942576870845L, l);
            matrix3x2f.rusherhack$setDimensions((float)d3, (float)d4);
            matrix3x2f.rusherhack$setRadius((float)d5);
            matrix3x2f.method_39415(n);
        });
        object3 = object;
        iGraphic2 = ((IMixinGuiGraphics)extBufferBuilderUtil.GuiGraphics).getGuiRenderState();
        ((GuiRenderState)iGraphic2).method_70919((GuiElementRenderState)object3);
    }

    private ScreenRectangle calcclass_8030_2(double d, double d2, double d3, double d4) {
        long l = longValue ^ 0x2C5C8730B0E9L;
        ExtBufferBuilderUtil extBufferBuilderUtil = this;
        ScreenRectangle class_80302 = ((IMixinGuiGraphics)extBufferBuilderUtil.GuiGraphics).getScissorStack().method_70863();
        int n = Mth.method_15357((double)d);
        String[] stringArray = ResourceIdentifierData.getStringArray_7();
        int n2 = Mth.method_15357((double)d2);
        int n3 = Mth.method_15384((double)(d + d3));
        int n4 = Mth.method_15384((double)(d2 + d4));
        int n5 = n;
        Matrix3x2fStack matrix3x2fStack = extBufferBuilderUtil.GuiGraphics.method_51448();
        ScreenRectangle class_80303 = new ScreenRectangle(n5, n2, n3 - n5, n4 - n2);
        ScreenRectangle class_80304 = class_80303.method_71523((Matrix3x2fc)matrix3x2fStack);
        ScreenRectangle class_80305 = class_80302;
        if (stringArray == null) {
            if (class_80305 != null) {
                return ExtBufferBuilderUtil.plainSite_1846(class_80302, class_80304, -356177433881644574L, l);
            }
            class_80305 = class_80304;
        }
        return class_80305;
    }

    @Override
    public void begin(GuiGraphics class_3322, IFontRenderer iScissorable) {
        IScissorable iScissorable2;
        long l = longValue ^ 0x59C1EDEBBDB8L;
        ExtBufferBuilderUtil extBufferBuilderUtil = iScissorable2;
        iScissorable2 = iScissorable;
        iScissorable = extBufferBuilderUtil;
        GuiGraphics class_3323 = class_3322;
        boolean bl = 2 & 5;
        IScissorable iScissorable3 = iScissorable2;
        Matrix3x2fStack matrix3x2fStack = class_3323.method_51448();
        GuiGraphics PlayerList = class_3323;
        IScissorable iScissorable4 = iScissorable;
        ((ExtBufferBuilderUtil)iScissorable4).doclass_332_1(PlayerList, matrix3x2fStack, (IFontRenderer)iScissorable3, bl);
    }

    @Override
    public void scissorBox(double d, double d2, double d3, double d4) {
        long l = longValue ^ 0x1AC51B63D88L;
        ExtBufferBuilderUtil extBufferBuilderUtil = this;
        int n = Mth.method_15384((double)(d2 + d4));
        int n2 = Mth.method_15384((double)(d + d3));
        int n3 = Mth.method_15357((double)d2);
        int n4 = Mth.method_15357((double)d);
        GuiGraphics class_3322 = extBufferBuilderUtil.GuiGraphics;
        class_3322.method_44379(n4, n3, n2, n);
        ((ExtBufferBuilderUtil)extBufferBuilderUtil).intValue = extBufferBuilderUtil.intValue + (3 & 5);
    }

    @Override
    public void queue(Runnable object) {
        ExtBufferBuilderUtil extBufferBuilderUtil = object2;
        Object object2 = object;
        object = extBufferBuilderUtil;
    }

    @Override
    public void drawTriangle(double d, double d2, double d3, double d4, float f, int n, int n2) {
        long l = longValue ^ 0x21B6E6613383L;
        ExtBufferBuilderUtil extBufferBuilderUtil = this;
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)extBufferBuilderUtil.GuiGraphics.method_51448());
        d4 = ExtBufferBuilderUtil.plainSite_1848(d4, 8675141423084885653L, l);
        double d5 = d3 / 2.0 * ExtBufferBuilderUtil.plainSite_1849(3.0, 8674263051012942364L, l) * 2.0 / 3.0;
        float f2 = (float)(d + d5 * ExtBufferBuilderUtil.plainSite_1850(d4 + 1.5707963267948966, 8674636527294389479L, l));
        float f3 = (float)(d2 - d5 * ExtBufferBuilderUtil.plainSite_1851(d4 + 1.5707963267948966, 8673001551155745649L, l));
        float f4 = (float)(d + d5 * ExtBufferBuilderUtil.plainSite_1852(d4 + 1.5707963267948966 + 2.0943951023931953, 8674636527294389479L, l));
        float f5 = (float)(d2 - d5 * ExtBufferBuilderUtil.plainSite_1853(d4 + 1.5707963267948966 + 2.0943951023931953, 8673001551155745649L, l));
        float f6 = (float)(d + d5 * ExtBufferBuilderUtil.plainSite_1854(d4 + 1.5707963267948966 + 4.1887902047863905, 8674636527294389479L, l));
        float f7 = (float)(d2 - d5 * ExtBufferBuilderUtil.plainSite_1855(d4 + 1.5707963267948966 + 4.1887902047863905, 8673001551155745649L, l));
        d = ExtBufferBuilderUtil.plainSite_1857(f2, ExtBufferBuilderUtil.plainSite_1856(f4, f6, 8671559664184266897L, l), 8671559664184266897L, l);
        d2 = ExtBufferBuilderUtil.plainSite_1859(f3, ExtBufferBuilderUtil.plainSite_1858(f5, f7, 8671559664184266897L, l), 8671559664184266897L, l);
        d4 = ExtBufferBuilderUtil.plainSite_1861(f2, ExtBufferBuilderUtil.plainSite_1860(f4, f6, 8671922760120419688L, l), 8671922760120419688L, l);
        d5 = ExtBufferBuilderUtil.plainSite_1863(f3, ExtBufferBuilderUtil.plainSite_1862(f5, f7, 8671922760120419688L, l), 8671922760120419688L, l);
        ScreenRectangleTextureSetupData screenRectangleTextureSetupData = new ScreenRectangleTextureSetupData(PipelineManager.CONST_761, TextureSetup.method_70899(), extBufferBuilderUtil.GuiGraphics, extBufferBuilderUtil.calcclass_8030_2(d, d2, d4 -= d, d5 -= d2), class_45882 -> {
            long l = longValue ^ 0x1FDA765FB0A8L;
            Matrix3x2f matrix3x2f = matrix3x2f;
            matrix3x2f = class_45882;
            class_45882 = matrix3x2f;
            matrix3x2f = (ExtBufferBuilder)matrix3x2f;
            float f8 = f3;
            float f9 = f2;
            VertexConsumer class_45883 = class_45882;
            Object object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f9, f8);
            matrix3x2f.method_22913(1.0f, 0.0f);
            matrix3x2f.rusherhack$setDimensions((float)d3, (float)d3);
            object2 = Globals.Minecraft;
            matrix3x2f.method_75298(f * (float)ExtBufferBuilderUtil.plainSite_1801(((Minecraft)object2).method_22683(), -326181682731982967L, l));
            matrix3x2f.method_39415(n);
            matrix3x2f.rusherhack$setOutlineColor(n2);
            f8 = f5;
            f9 = f4;
            class_45883 = class_45882;
            object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f9, f8);
            matrix3x2f.method_22913(0.0f, 1.0f);
            matrix3x2f.rusherhack$setDimensions((float)d3, (float)d3);
            object2 = Globals.Minecraft;
            matrix3x2f.method_75298(f * (float)ExtBufferBuilderUtil.plainSite_1802(((Minecraft)object2).method_22683(), -326181682731982967L, l));
            matrix3x2f.method_39415(n);
            matrix3x2f.rusherhack$setOutlineColor(n2);
            f8 = f7;
            f9 = f6;
            class_45883 = class_45882;
            object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f9, f8);
            matrix3x2f.method_22913(0.0f, 0.0f);
            matrix3x2f.rusherhack$setDimensions((float)d3, (float)d3);
            object2 = Globals.Minecraft;
            matrix3x2f.method_75298(f * (float)ExtBufferBuilderUtil.plainSite_1803(((Minecraft)object2).method_22683(), -326181682731982967L, l));
            matrix3x2f.method_39415(n);
            matrix3x2f.rusherhack$setOutlineColor(n2);
        });
        String[] stringArray = ResourceIdentifierData.getStringArray_7();
        ExtBufferBuilderUtil.plainSite_1865(((IMixinGuiGraphics)extBufferBuilderUtil.GuiGraphics).getGuiRenderState(), screenRectangleTextureSetupData, 8670086366738890010L, l);
        String[] stringArray2 = stringArray;
        if (stringArray2 != null) {
            ExtBufferBuilderUtil.plainSite_1866(!Setting.isEnabled_2550(), 8673299990998890662L, l);
        }
    }

    @Override
    public void begin(Matrix3x2fStack matrix3x2fStack, IFontRenderer iFontRenderer) {
        long l = longValue ^ 0x140E4E1EC0BL;
        ExtBufferBuilderUtil extBufferBuilderUtil = this;
        Object object = Globals.Minecraft;
        object = Globals.Minecraft;
        int n = (int)ExtBufferBuilderUtil.plainSite_1871(object.mouseHandler, object.method_22683(), -6345772321567034116L, l);
        object = Globals.Minecraft;
        object = Globals.Minecraft;
        int n2 = (int)ExtBufferBuilderUtil.plainSite_1872(object.mouseHandler, object.method_22683(), -6352615754332733436L, l);
        boolean bl = 3 & 5;
        IFontRenderer iFontRenderer2 = iFontRenderer;
        Matrix3x2fStack matrix3x2fStack2 = matrix3x2fStack;
        GuiGraphics class_3322 = new GuiGraphics(Globals.Minecraft, extBufferBuilderUtil.GuiRenderState, n, n2);
        object = extBufferBuilderUtil;
        ((ExtBufferBuilderUtil)object).doclass_332_1(class_3322, matrix3x2fStack2, iFontRenderer2, bl);
    }

    @Override
    public void flushQueue() {
    }

    @Override
    public void drawRoundedRectangle(double d, double d2, double d3, double d4, double d5, float f, int n, int n2) {
        ScreenRectangleTextureSetupData screenRectangleTextureSetupData;
        long l = longValue ^ 0x1C7E2AC04AC5L;
        float f2 = f;
        ExtBufferBuilderUtil extBufferBuilderUtil = this;
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)extBufferBuilderUtil.GuiGraphics.method_51448());
        ScreenRectangleTextureSetupData screenRectangleTextureSetupData2 = screenRectangleTextureSetupData = new ScreenRectangleTextureSetupData(PipelineManager.CONST_757, TextureSetup.method_70899(), extBufferBuilderUtil.GuiGraphics, extBufferBuilderUtil.calcclass_8030_2(d, d2, d3, d4), class_45882 -> {
            long l = longValue ^ 0x3E3922FAA4A3L;
            Matrix3x2f matrix3x2f = matrix3x2f;
            matrix3x2f = class_45882;
            class_45882 = matrix3x2f;
            matrix3x2f = (ExtBufferBuilder)matrix3x2f;
            float f2 = (float)(d2 + d4);
            float f3 = (float)d;
            VertexConsumer class_45883 = class_45882;
            Object object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f3, f2);
            matrix3x2f.method_22913(0.0f, 0.0f);
            matrix3x2f.rusherhack$setDimensions((float)d3, (float)d4);
            matrix3x2f.rusherhack$setRadius((float)d5);
            matrix3x2f.method_75298(f2);
            matrix3x2f.method_39415(n);
            matrix3x2f.rusherhack$setOutlineColor(n2);
            f2 = (float)(d2 + d4);
            f3 = (float)(d + d3);
            class_45883 = class_45882;
            object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f3, f2);
            matrix3x2f.method_22913((float)d3, 0.0f);
            matrix3x2f.rusherhack$setDimensions((float)d3, (float)d4);
            matrix3x2f.rusherhack$setRadius((float)d5);
            matrix3x2f.method_75298(f2);
            matrix3x2f.method_39415(n);
            matrix3x2f.rusherhack$setOutlineColor(n2);
            f2 = (float)d2;
            f3 = (float)(d + d3);
            class_45883 = class_45882;
            object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f3, f2);
            matrix3x2f.method_22913((float)d3, (float)d4);
            matrix3x2f.rusherhack$setDimensions((float)d3, (float)d4);
            matrix3x2f.rusherhack$setRadius((float)d5);
            matrix3x2f.method_75298(f2);
            matrix3x2f.method_39415(n);
            matrix3x2f.rusherhack$setOutlineColor(n2);
            f2 = (float)d2;
            f3 = (float)d;
            class_45883 = class_45882;
            object2 = matrix3x2f;
            ((VertexConsumer)object2).method_70815((Matrix3x2fc)class_45883, f3, f2);
            matrix3x2f.method_22913(0.0f, (float)d4);
            matrix3x2f.rusherhack$setDimensions((float)d3, (float)d4);
            matrix3x2f.rusherhack$setRadius((float)d5);
            matrix3x2f.method_75298(f2);
            matrix3x2f.method_39415(n);
            matrix3x2f.rusherhack$setOutlineColor(n2);
        });
        GuiRenderState class_112462 = ((IMixinGuiGraphics)extBufferBuilderUtil.GuiGraphics).getGuiRenderState();
        class_112462.method_70919((GuiElementRenderState)screenRectangleTextureSetupData2);
    }

    @Override
    public IFontRenderer getFontRenderer() {
        long l = longValue ^ 0x41572C79BA44L;
        return this.iFontRenderer;
    }

    @Override
    public void begin(Matrix3x2fStack object) {
        long l = longValue ^ 0x33AAB06B612CL;
        ExtBufferBuilderUtil extBufferBuilderUtil = extBufferBuilderUtil2;
        ExtBufferBuilderUtil extBufferBuilderUtil2 = object;
        object = extBufferBuilderUtil;
        IllegalStateExceptionUtil illegalStateExceptionUtil = IllegalStateExceptionUtil.CONST_817;
        ExtBufferBuilderUtil extBufferBuilderUtil3 = extBufferBuilderUtil2;
        Object object2 = object;
        ((ExtBufferBuilderUtil)object2).begin((Matrix3x2fStack)extBufferBuilderUtil3, (IFontRenderer)illegalStateExceptionUtil);
    }

    private static IllegalStateException calcIllegalStateException_2(IllegalStateException illegalStateException) {
        return illegalStateException;
    }

    private static String calcString_206(byte[] byArray) {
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

    private static String calcString_207(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3A59;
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
            ExtBufferBuilderUtil.listOfString_1[n2] = ExtBufferBuilderUtil.calcString_206(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_367(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ExtBufferBuilderUtil.calcString_207(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_389(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_344(long l, long l2) {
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
            case 1 -> 15;
            case 2 -> 47;
            case 3 -> 39;
            case 4 -> 23;
            case 5 -> 60;
            case 6 -> 28;
            case 7 -> 9;
            case 8 -> 63;
            case 9 -> 40;
            case 10 -> 2;
            case 11 -> 29;
            case 12 -> 32;
            case 13 -> 62;
            case 14 -> 35;
            case 15 -> 17;
            case 16 -> 12;
            case 17 -> 41;
            case 18 -> 22;
            case 19 -> 14;
            case 20 -> 3;
            case 21 -> 26;
            case 22 -> 18;
            case 23 -> 45;
            case 24 -> 49;
            case 25 -> 27;
            case 26 -> 34;
            case 27 -> 51;
            case 28 -> 57;
            case 29 -> 13;
            case 30 -> 59;
            case 31 -> 1;
            case 32 -> 50;
            case 33 -> 6;
            case 34 -> 25;
            case 35 -> 5;
            case 36 -> 7;
            case 37 -> 0;
            case 38 -> 33;
            case 39 -> 58;
            case 40 -> 56;
            case 41 -> 8;
            case 42 -> 4;
            case 43 -> 11;
            case 44 -> 48;
            case 45 -> 53;
            case 46 -> 54;
            case 47 -> 21;
            case 48 -> 19;
            case 49 -> 37;
            case 50 -> 55;
            case 51 -> 43;
            case 52 -> 16;
            case 53 -> 38;
            case 54 -> 24;
            case 55 -> 10;
            case 56 -> 31;
            case 57 -> 46;
            case 58 -> 36;
            case 59 -> 61;
            case 60 -> 44;
            case 61 -> 52;
            case 62 -> 20;
            default -> 42;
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
        ExtBufferBuilderUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_330() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0010+U\u0001\u001b\u0012\u0010+B]\u0017\u001d\n`BC\u0017\b\r\u0011\u0015\u001aNC";
        objectArray[1] = Integer.TYPE;
        ExtBufferBuilderUtil.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = "\u0003\u001b'r\u001b\u0004\u0001\u0005n\u0011\u0010\u001f\u001e\u00008o\tY\n\n";
        objectArray[3] = Float.TYPE;
        ExtBufferBuilderUtil.listOfString_2[3] = "java/lang/Float";
        objectArray[4] = "4\u001bkD\u0005#(\u0001i\u0018\u001f78\u0002\"\t\u001b?>\u0007xD\u0016&2Gm\t\u00143(\u001ac\u0018\u0004x)\fb\u000e\u0012$u A\u0003\u000f?5.y\u00030$:\u0019d\u0003\u0014%";
        objectArray[5] = "\u0010aDs/\u0011\u0010aS/#\u001e\n*S1#\u000b\r[\u0001lpLH";
        objectArray[6] = "8\u001d\u000f3\u0011\u00153\u0012\u001e|r\u0018&\u0014";
        objectArray[7] = Double.TYPE;
        ExtBufferBuilderUtil.listOfString_2[7] = "java/lang/Double";
        objectArray[8] = "rm]n\u0018!nw_2\u00025~t\u0014#\u0006=xqNn\u00039ms\u00142\u000f:yzHn\u0440";
        objectArray[9] = "\u0011=$c}\u0005\u0011=3?q\n\u000bv3!q\u001f\f\u0007h}#\\";
        objectArray[10] = "05dA8t05s\u001d4{*~s\u00034n-\u000f!^g.o";
        objectArray[11] = "\f4SQ\n{\f4D\r\u0006t\u0016\u007fD\u0013\u0006a\u0011\u000e\u0016NU&V";
        objectArray[12] = Void.TYPE;
        ExtBufferBuilderUtil.listOfString_2[12] = "java/lang/Void";
        objectArray[13] = "C\u001b\u0017Ww\u007fH\u0014\u0006\u0018\u0010\u007fE\u001f\u0006W5@]\u001b\u0015S\u001ckJ\u001f\u0011B0|G";
        objectArray[14] = ";0\u0006im''*\u00045w37)O$s;1,\u0015iv?$.O5z<0'\u0013i\u0380";
        objectArray[15] = "bE\r|2\u000b\u0017e\u0006s#Dj}\u0015t*\r\u0002";
        objectArray[16] = "lP!SB9lP6\u000fN6v\u001b6\u0011N#qjfN\u001d";
        objectArray[17] = "\u0013={Q+\u0019\u0011#22 \u0002\u000e&dL9D\u001a\u001ch\u001e\"\u001d";
        objectArray[18] = "\f0\n\u001e\u000f^\u0010*\bB\u0015J\u0000)CS\u0011B\u0006,\u0019\u001e\u0014F\u0013.CB\u0018E\u0007'\u001f\u001e-B\u0013'\u0001Y\u0013N.#\u0003Q\u001aN\u0011";
        objectArray[19] = "\u0004(\f!?6\r&\u000fh|;\u000b&\u001bja=I7\b\u007f75\u000e)\u0004!\u0000<\t#\u0004}\u00020\u0017\"\rf<<";
        objectArray[20] = "itFu`\u0014unD)z\u0000em\u000f6{\u0019oh\u000f?g\u0002m(d#f#s`G>`#soM?w\u0013";
        objectArray[21] = "4[Ku1\u0000(AI)+\u00148B\u00028/\u001c>GXu\u0258";
        objectArray[22] = "7K1\u0001\u000bV7K&]\u0007Y-\u0000&C\u0007L*q|\u0017R\u0007";
        objectArray[23] = "%0\u001boWr%0\f3[}?{\f-[h8\n^q\f+";
        objectArray[24] = "\u007fR3E'`\u007fR$\u0019+oe\u0019$\u0007+zbhuR|9";
        objectArray[25] = ")\u0015\u0010^k\u0002)\u0015\u0007\u0002g\r3^\u0007\u001cg\u00184/U@2_";
        objectArray[26] = "\u0006eZ{2F\u001a\u007fX'(R\n|\u00136,Z\fyI{!C\u00009O0.W\fe\u001322R\u0019\u007fT6nz.e\\%(Z\n";
        objectArray[27] = "\u0015y\f/VA\u001cw\u000ff\u0015L\u001aw\u001bd\bJXb\u0004yO[\u0004s\u0012/|^\u0003B\u0004yO[\u0004s7h^Y";
        objectArray[28] = "b\u00170\u0013n&b\u0017'Ob)x\\'Qb<\u007f-u\u000f2|;";
        objectArray[29] = "RI$\u000b:{RI3W6tH\u00023I6aOsa\u0015`+\u0005";
        objectArray[30] = "Xq6\u001b=^Xq!G1QB:!Y1DEKq\u0004`";
        objectArray[31] = "\u001b\u0004~Oh\u0010\u0007\u001e|\u0013r\u0004\u0017\u001d7\u0002v\f\u0011\u0018mOs\b\u0004\u001a7\u0013\u007f\u000b\u0010\u0013kO\u0539";
        objectArray[32] = "[K\u0011SO<GQ\u0013\u000fU(WRX\u001eQ QW\u0002ST$DUX\u000fX'P\\\u0004S\u0243";
        objectArray[33] = "K&QvSJW<S*I^G?\u0018;MVA:Bv@OMzq4N]E8E";
        objectArray[34] = "\u0018uF\u001c\b\u001a\u0004oD@\u0012\u000e\u0014l\u000fQ\u0016\u0006\u0012iU\u001c\u001b\u001f\u001e)SW\u0014\u000b\u0012u\u000fT\u0015\u0001\u0003)ht\u0015\u0001\u0003UD\\\u001e\n\u0005bS";
        objectArray[35] = Boolean.TYPE;
        ExtBufferBuilderUtil.listOfString_2[35] = "java/lang/Boolean";
        objectArray[36] = "~re\u0007Q\"~rr[]-d9rE]8cH \u0018\u000ey(";
        objectArray[37] = "\nU<A(I\nU+\u001d$F\u0010\u001e+\u0003$S\u0017oy^s\u0018P";
        objectArray[38] = "i\u0019Wj>``\u0017T#}mf\u0017@!`k$\u0005C7'jg\u0005\u0014\u00166an\u0013H\u0017*|~\u0013W";
        objectArray[39] = "0zyW<h9tz\u001e\u007fe?tn\u001cbc}wa\u001f7b!f:>!r\u0011`r\u001f4u\u0000y}\u001a4";
        objectArray[40] = "M@Gz\u001a4QZE&\u0000 AY\u000e7\u0004(G\\Tz\t1K\u001cU \u0001-Q\u001cO6\u0002$AFSz8-CKE&%$QAA3\r";
        objectArray[41] = "\u000f\u000f\u000f\u00006<\u0004\u0000\u001eOK$\u0017\u0007\u0017\u0006";
        objectArray[42] = "hKp\u007fOhhKg#Cgr\u0000g=Cruq5`\u001477";
        objectArray[43] = "[c;)Z@Gy9u@TWzrdD\\Q\u007f()\u03ec";
        objectArray[44] = "eRU^GMeRB\u0002KB\u007f\u0019B\u001cKWxh\u0010@\u001e\u0015";
        objectArray[45] = "2 ns\u0006\u00122 y/\n\u001d(ky1\n\b/\u001a)hXI";
        objectArray[46] = "u;1\u001f~pu;&Cr\u007fop&]rjh\u0001v\u0002!=x2$B`F#lt\u0005";
        objectArray[47] = "WR\u0017\u001et\\WR\u0000BxSM\u0019\u0000\\xFJhW\u0005 \f";
        objectArray[48] = "0(=q\u0011\u0000. '>s\u001c)=";
        objectArray[49] = "S \u001c83{X/\rwRuS$\t-";
        objectArray[50] = "Wm\u001c;\\<Wm\u000bgP3M&\u000byP&JW_\"\u0007";
        objectArray[51] = "\u0012`w\u0017f7\u0012``Kj8\b+`Uj-\u000fZ;\u00003";
        objectArray[52] = "q\u001a~aa\u000eq\u001ai=m\u0001kQi#m\u0014l ;~:^(";
        objectArray[53] = "3$rs{)3$e/w&)oe1w3.\u001e2k'x";
        objectArray[54] = "GL9j&tGL.6*{]\u0007.(*nZvyqr*\rJ!%8nv\u001dx}s";
        objectArray[55] = "ua\u0003Qi\u000bua\u0014\re\u0004o*\u0014\u0013e\u0011h[DM3";
        objectArray[56] = "\u0010\u00113?S\u0013\f\u000b1cI\u0007\u001c\bzrN\u0014\u001aM'tU\u0012\u0016\r3?r\u0003\u000b\u0017=\u007fF";
        objectArray[57] = "FKlz&qFK{&*~\\\u0000{8*k[q+ey";
        objectArray[58] = "xJ\u0015\u0001\u001d6dP\u0017]\u0007\"tS\\L\u0003*rV\u0006\u0001\u0006.gT\\]\n-s]\u0000\u0001\u011e";
        objectArray[59] = "j]C*FR?DD6\u007f]=Sa;\u001eh=IB+\u0005i,FR+\u007f\t4ML<\u0001\u000e?KOF";
        objectArray[60] = "wDy:\u0011uvR#=\u007f\u0547\u001a\u001a\u007f0\u0000pjAy.\u001aO";
        objectArray[61] = "wM\tNG\f6\f\nKyQ29IT\u001d\\(\u0015[5\u001eS/\rR[\bN.C4";
        objectArray[62] = "m?\ntWou=\f,j`dy\u0013,\u0006R3?BwR\u0005vzHp\u000ew9c\u000e-j";
        objectArray[63] = "\u0002\u0018\"'HY\u000b\u0015})8Z\u0016U~$ThD\u0015.z\u0007?KSf|\u0002GK\u0014# 8";
        objectArray[64] = "s:AZ\u0002\u00132{B_<\u041aM9\u001e\u001cLT-|\u001c]@/pfAQGO5d\u0000]<\u0012/9\fZ\\W-x\u0000!\u0001Mpt\u0007ADO1x|\u001f]\u0015$|\u0013\u0010UN(\u0004";
        objectArray[65] = ":`&HP*g2b\\;#huxCW\u0011:1)\u001c\u0003Fdy}NQ;jl\u007fG;$hy~^\n887%$\u0004/;esHY}\u007fq\u0018";
        objectArray[66] = ";8x\u0018 d>af\n\u001b:7$F3u;!5kt\"9='(\u0004y?#=\u0017";
        objectArray[67] = "_`+nTj\u0010ym30}Mcp2\\O\u001a$(m\u000b\u0018\u0019&/hHeC |6\n\u0018";
        objectArray[68] = "tcn,JXzp\u007fERGkqx)`\u0010- &~7\u0010ya ([\u0013,lxE\rDg.r)\u000e\u0011jv\u001f&E[~lm(VJ\u0017";
        objectArray[69] = "xz0wO6,fpv\"\u0249Ii(\"P 'q~&A]";
        objectArray[70] = "icFx \u0017qa@ \u001d\u0018`%_ q*4d\u0004~\u001d\u0012af^xz\u0010waGG";
        objectArray[71] = "#\u0018D[\u0007X}\u0004[[6\u0558G\u001fFXZSv\u001a\u001fFHh\"\u0014TP\n\u000b$\u0005_\u00076";
        objectArray[72] = "\u000bqr\u000eR?J0q\u000bl\u02e95t+\u0017\u000eyKs \u0011\r";
        objectArray[73] = "xB4n\u001ac{\u00152{qh\u007fYim\u001dZ.\u00192:I\r\"_q5Ku\"\u00184iq";
        objectArray[74] = "3A\u0014`5T<IOlM^`\\Nn!l2\u0019\u00133v;4@\u0014dt\n}\u001d\u00159M\u0005l\u001aGq\"\ndAK\t";
        objectArray[75] = "#2M!\u0004T(t\u000f4uL 2\u0012(\u0019~swIvJ)w \u0002p\u0018Etu\u000f(u\u0010!)\rp\u0005K'7\u0017O";
        objectArray[76] = "l;6e\u001e*s\"zt!.|\"*iM\u001c-b{3!r}951Q){'/\u000e";
        objectArray[77] = "\\\u0001Y,#T[\n_/YO\n\u0019[)5}X]\nwh*WX\n7f\u0017\u001d^\u00067Y\u001a\u001d\u001d\u0004t!\u001aZXXN";
        objectArray[78] = "/s[h\u000een2Xm0\u018e\u00115\u0002i]#+)\u001f~\f";
        objectArray[79] = "L<-6^]\u0003%kk:J^?vjVx\tx.5\u0002/\nzy7\\E\n8\u007f4P/";
        objectArray[80] = "5V& NYt\u0017%%p\f\u000bY\u007fe\u0000\biW|8\u001fe:\f%+\u001d\u00074\u000fx4p";
        objectArray[81] = "\u000eZ4\t\nuACrTnb\u001cYoU\u0002PK\u001e7\nW\u0007H\u001c`\b\bmH^f\u000b\u0004\u0007";
        objectArray[82] = "P4GRi\u0019_!\u0006\u0005T\u0019]1[X8+\u000ft\u0005\u0002e|Q=^U>\u0001_(\\\\T";
        objectArray[83] = "[xY\u000eL\fS!I\u001fs\u01580s^\u0017\u0017\u000e@}C\u001b\u000e";
        objectArray[84] = "M+<$(c\fj?!\u0016\u0102sik>(9\t/o5+";
        objectArray[85] = "9qJ0\"#;uJwD\u02f3D2\u000ev<p\u007f!\ro:\u001f8vIq+$+uPwD";
        objectArray[86] = "Y=\u000b]k\u007f\u0007$\u0006G\u0017`Y+v\u0016mu\u0000}\u000e\u0016*0\\G";
        objectArray[87] = "8d\u0003\u001a b$y\u0014KZ=-|\u0019\u00106\u000f\u007f8IHkXpz\u0001H` p=D\u0014Z";
        objectArray[88] = "\u001f}\u001cm\r\u0014\u0004&\u001en`I\fg\u00003\f{X&[i_,\\y]$\u001bL\u0019{\u001c(`\u0015\r|\u001fk\u0010N\u000bb\u0005T";
        objectArray[89] = "q)M\u0010;<l\u007f@\u0012RiqnMH>['#\u0011\u0016o\f%~JPm|~xTJRoncDR a}r-";
        objectArray[90] = "@yatk#\u0005s{s\u0014v\u001dp\u0018rzcC{tq/n\u001b\u0016\"&d,\u0011z!sit|,v8+~\u0010/#5s\u0013";
        objectArray[91] = "c{#*\u001bX~-.(r\rc<#r\u001e?1}y$Bh4.3*\u001f\u00047{>rr\u000b|1*h\u0000\u0005o C";
        objectArray[92] = "\f3\r\u0010\u007f\"Mr\u000e\u0015A\u05942gWV%u\\d\u0000P0\u001eYg]Zzf\u000e|T\u0011AxHpK\u00173&Q}Qk&}TsV\u00050`U=0[;f\r7H[|#Q\r";
        objectArray[93] = "tZ_AoYlXY\u0019R]q\rB\u0012\u0005\n/_\u001c~k\tu\\E\u0013(K.\u0004L";
        objectArray[94] = "{6a\u001dSSsoq\fl\u00f2\u0010=f\u0004\bQ`3{\b\u0011";
        objectArray[95] = "e\u0017!l\u0013\b`\u0012caN5\u0325+b \fE9\u0016g%NHd";
        objectArray[96] = "\ri$c/<L('f\u0011\u020f30z~of]&g\u007f!";
        objectArray[97] = "M-\\k4M\u00184[w\rV\u001a#i`v@w4[j<\u0016\u000fc@cw-G%I87UGb\fd\r";
        objectArray[98] = "=Npyd9%Lv!Y=8\u0019m*\u000ejfN8F`h&\u0012378*?\u001b2";
        objectArray[99] = "Mp\u001fx+ME)\u000fi\u0014\u0185&{\u0018apOVu\u0005mi";
        objectArray[100] = "\u000eG\u00012yp\u001dW\u0005;G/\u0010(\u000f$',AS\u0019$<)~Y\u001a #w\u0005O\u001a;&H\u000fL\u001e$x3\u0019L\u0005!G9\u001aH\u001a\u007f</\u001aS\u001f@6,\u001eLA; ,\u0005I~1#(\u001a\u0017\u0005'#3\u001f(\u000e/8:@\u0010\u001d?<3~";
        objectArray[101] = "V\f/\u001a_&N\u000e)Bb)_J6B\u000e\u001b\u000b\u000bj\u001cb>\u000f\u000b-O\u0012%[\u000f-%";
        objectArray[102] = "Q;\u0004/B<B8Vx;hS7\u000f%l;\fj[r;jT;\u000f.KdI7\u0016";
        objectArray[103] = "\fd\bB'GIn\u0012EX\u0012Y{qD6\u0007\u000ff\u001dGc\nW\u000bK\u0010(H]gHE%\u001001\u001f\u000eg\u001a\\2J\u0003?w";
        objectArray[104] = "MI7\fYVP\u001f:\u000e0\u0003M\u000e7T\\1\u001fJg\n\rf\u0019\u0012m^\tWPOl\u00030\\N\u0002h^\\_\u001b\u000f03\n\bPM:_\t]]\u0015WPB\u0017I\u000f%^Q\u0006 ";
        objectArray[105] = "Zy-T\\\u0004G/ V5NJ9-\u0006OT^).GNYK\u00050\u0017QUQ/\u0006\fQSMBt\u0007RK\b2/\u0001LQ7!?\u001a\\IE/,\u000b5";
        objectArray[106] = "\u0014\u0001U2_r\u0015\u0017\u000f51\u049dy_S8Nw\t\u0004U&TH";
        objectArray[107] = "\u001a()\u0002CVO1.\u001ezYM&\u001f\u0005\u001bM[=>5\u0006_K9D\u0011ATN*>\u0013D\u000b\u001dZ";
        objectArray[108] = "L+<Wu>\rj?RKh\u001fz`JKh\u0015(eG%kB.p,-x\u000fn}^sa\u0002t\u0001\u001c1zM/y\u001cv?\u0011\u0015";
        objectArray[109] = "cB^fi\u000b`\u0015Xs\u0002\u0000dY\u0003en25\u0019X=3e0I\u0004}=\u0015kO\u001ag\u0002\\eB\u001c=r\u0007c\\\u0006\u0002;\tnZ\\r`\u000fp@c;n\u0002v\u001a\u0013`h\u001cl%SxzZ3]S??\u0006\t";
        objectArray[110] = "\u0003\u0018P%^gF\u0012J\"!2^\u0011)$CjO\fIaA+Cw\u0014{\u001c'D\u0017Qy]+?JK$Q,_\u000fIe]W";
        objectArray[111] = "\u0007IL{\u001a\u0002\u0002\u0010Ri!\\\u000bU|vMO\u0006)\u001a{FLYYA}XVf";
        objectArray[112] = "Df4>U\u0000\u0005'7;k\u054ez!8y\u000fL\u001c(5&\u0001";
        objectArray[113] = "iV+\u0002{j|\nq\u0000\u0017/\u0012\u001b\"\u001fol)\b!\u0006i\u0003n_e\u0018x8}\\|\u001e\u0017";
        objectArray[114] = "\u000f05H8M\u000e&oOV\u0447b8&G'\u0010\u00106/K=w";
        objectArray[115] = "X/<$b\n]lnv+1\u0185\u00145|=O\u0007z#a<\u0001a$(gd\u000b\u0019$o\"81";
        objectArray[116] = "\u001c)d\u001c%\u0004\u0014pt\r\u001a\u0558w\"c\u0005~\u0006\u0007,~\tg";
        objectArray[117] = "bf\u000eZ$2g?\u0010H\u001flnz![~lcza\u000fsd|9\u0011Tuzf\u0006";
        objectArray[118] = "1L~N!\btFdI^ClE\u0007O<\u0005}Xg\n>Dq#:\u0010cHvC\u007f\u0012\"D\r";
        objectArray[119] = "KPsV\u0004\u000eIFtO;\fI@,PW>\u0018\u0002u\u0006;\u0006]^=PI\bTR'7[\u0010XQqRT\u0005\u0019\u0006L";
        objectArray[120] = "3x<R\u001d\u001d6;n\u0000T&\u03d1C5\nBXl-#\u0017C\u0016\n";
        objectArray[121] = "59\u0018a\u0019\ttx\u001bd'_fhD|'^aj\u0014!_\tzc_\u001aAOv|Yh\u001fV{f%*]M4=]*\u001a\bh\u0007";
        objectArray[122] = "#\t\u001a<_L~[^(4Eq\u001cD7Xw#X\u0014a\u0005 #\t\u001a<_L~[^(4";
        objectArray[123] = "7W\u000301`v\u0016\u00005\u000f\u04df\tPR,pcy\u000bT2j";
        objectArray[124] = "\u000ex[A)O\u0013.VC@\u0005\u001e8[\u0013:\u001f\n(XR;\u0012\u001f\u0007\\\u0015)\u001b($\\\u0004,\u007fY-KA-\u0013ZxF\u0019@E\r3\u0004\u0013,FX>\\~#\r\u0012*F\f-\u001e\u0003C";
        objectArray[125] = ",\u0016'#p\u00061@*!\u0019S,Q'{ua{\u0017v%\"6{C7#tZx\u0016:{\u0019\f/]xqu\u000fzP \u001czD0D:ntW!-";
        objectArray[126] = "|i_\"7\u0010y0A0\fNpu`\tbOfdLN5Mzv\u000f>nKdl0";
        objectArray[127] = "6kQ8\u0017Zn)H1\u0016+j=R>JGXn\u001en\u001d\u0010\u000f-K\"F\u0014n2RnW+22\u0013.VKw0R\"-";
        objectArray[128] = "WR\u0018~\u0002\u0016\u0012X\u0002y}]\u0012G\u001dB@DVM\u001a\"\u0005F\u0017Aa\u007f\u001f\u001b\u001bF\u0001:\u001dZ\u0017=";
        objectArray[129] = "A\b\no=\u0017\\^\u0007mT]QH\n=.GEX\t|/JPi\u0003<5ZW3P>$\u0018A_Sk)@,P\u0018!=Z^^\u000b0T";
        objectArray[130] = "\u001eSrY\f1XWyZj.\u000fEs\u0000\u0006\u001c]\u0003\"ZVKRCkXP3R\u0004.\u0004j";
        objectArray[131] = "3\bwoU\u0012+\nq7h\u001d:Nn7\u0004/m\b0`Sx*Wr;W\u00195N>*h";
        objectArray[132] = "4-gjCXuldo}\u042b\nu l\u0006\u0018x+9a\u001c";
        objectArray[133] = "\f\u001cK\u0000&^M]H\u0005\u0018\u02272E\u0015\u001df\u0004\\S\b\u001c(";
        objectArray[134] = "m^hh;5o[7;K*\u007f\u0019ja'\u0018-]:8pO,\u00040o3 #\fkcK";
        objectArray[135] = "ScSfcB[:Cw\\\u04028hT\u007f8@HfIs!";
        objectArray[136] = "xQ<|#-=[&{\\t.EE}> 4E%8<a8>x\"am?^=  aD";
        objectArray[137] = "\n\u0005;\\V%\u0002\\+Mi\u01a2a\u000e<E\r'\u0011\u0000!I\u0014";
        objectArray[138] = "#\u0001XyCk>WU{*!3AX+P;'Q[jQ62vY#G=5[_ Q[tTHyG7w\u0001E!*a J\u0007+FbuG_FI)?SE4G:.:";
        objectArray[139] = "u,9\u000bS\tnw;\b>Tf6%URf2w~\u0002\u000216(xBEQs*9N>\bg-:\rNSa3 2";
        objectArray[140] = "\u0013\f\u0001\r\\DRJN_&Z\u0007\u000f%\\OY\u0007\t0[I5\u0010LFDMD[\u001aOQ&";
        objectArray[141] = "gf,\u0005@,\"l6\u0002?w<rU\u0004]!+r5A_`'\th[\u0002l i-YC`[";
        objectArray[142] = "4LVGeP,NP\u001fX_=\nO\u001f4miK\u0011AXH/\u0004CC1Qj\bJx";
        objectArray[143] = "M'\r5/!E~\u001d$\u0010\u02c5&,\n,t#V\"\u0017 m";
        objectArray[144] = " TDZyt.GU3ak?FR_S9{\u0016\f\u000e\u0004?#\u001cX\n5v~\u001d\u00053>h3\u0019X_==>A5\tjv|KY\n?{$&VAuo>TXRd\u0006";
        objectArray[145] = "u)n O*+0c:32~<r=32tnw0]1#hb[\u0003\"kl)#\u0003e.0\u0013";
        objectArray[146] = "u58\u001a9\u0012z yM\u0004\u0012x0$\u0010h *qxG8ww!4\u0011~FkqzJ\u0004";
        objectArray[147] = "[1pvV\u001dG,g',BN)j|@p\u001cm:*\u0014'Yj2cGV\u0012<;v,\u0017Y-5!T\u0017\u001ehi\u001b";
        objectArray[148] = "\u0005,hA34@&rFLoT\"u}qf\u00043j\u001d4dE?\u0011@.9I8q\u0005,xEC";
        objectArray[149] = "\u007fS\u001b!]\u0019:Y\u0001&\"U$f\u000bqC@%Gb @\u00143G\u0002eBU?<_\u007f\u001fY8\\\u001a}^UC";
        objectArray[150] = "p l[\u0015~\u007f(7Wmt#=6U\u0001Frpi\nT\u0011p l[\u0015~\u007f(7Wm//{?J\u0002 ' 32";
        objectArray[151] = "\u0000(;N6h\u000e;*'.w\u001f:-K\u001c!Rfs\u001aK#\u000f=5\u0018;x\t#/'(h\u001237U&{\u0003Z";
        objectArray[152] = "S! A\u0019\u000bK#&\u0019$\u0004Zg9\u0019H6\b!fF\u001fa\u000e#9D\u001bYHp(D\u001da";
        objectArray[153] = "\u0014M\r@*^L\u000f\u0014I+/H\u001b\u000eFwCzHB\u0016/\u001e-\u000b\u0017Z{\u0010L\u0014\u000e\u0016j/\u0010\u0014OVkOU\u0016\u000eZ\u0010";
        objectArray[154] = "]\u001bg-E\u0007\u001cZd({\u01cacO=k\u001fP\rLjm\n";
        objectArray[155] = "$OVm U'\u0018PxK^#T\u000bn'ls\u0011W5{;%B\u00068pCrY\u000fsK";
        Object[] objectArray2 = objectArray;
        objectArray[156] = "8\u0018&?\u0010=<\f8t)f6i0>P<`\u0003(<Vd";
    }

    private static Class calcClass_298(long l, long l2) {
        Class<?> clazz = null;
        int n = ExtBufferBuilderUtil.calcInt_344(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ExtBufferBuilderUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_894(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_895(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_896(long l, long l2) {
        int n = ExtBufferBuilderUtil.calcInt_344(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ExtBufferBuilderUtil.calcClass_298(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ExtBufferBuilderUtil.calcClass_298(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ExtBufferBuilderUtil.calcField_894(clazz3, string2, clazz2)) != null) {
                    ExtBufferBuilderUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ExtBufferBuilderUtil.calcField_895(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ExtBufferBuilderUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ExtBufferBuilderUtil.calcClass_298(3513660209441874L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_894(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_895(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_896(long l, long l2) {
        int n = ExtBufferBuilderUtil.calcInt_344(l, l2);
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
                clazz3 = ExtBufferBuilderUtil.calcClass_298(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ExtBufferBuilderUtil.calcClass_298(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ExtBufferBuilderUtil.calcMethod_894(clazz, string, clazz2, n2, classArray2)) != null) {
                        ExtBufferBuilderUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ExtBufferBuilderUtil.calcClass_298(3513660209441874L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ExtBufferBuilderUtil.calcMethod_895(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ExtBufferBuilderUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ExtBufferBuilderUtil.calcClass_298(3513660209441874L, 0L);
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

    private static MethodHandle calcMethodHandle_298(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a2' || c == '\u00ba' || c == 'k' || c == 'W') {
                field = ExtBufferBuilderUtil.calcField_896(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ba' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'k' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ExtBufferBuilderUtil.calcMethod_896(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_368(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ExtBufferBuilderUtil.calcMethodHandle_298(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_390(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ CallSite plainSite_1801_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)I", null));
    }

    private static /* synthetic */ int plainSite_1801(Object object, long l, long l2) {
        return ((Window)object).method_4495();
    }

    private static /* synthetic */ CallSite plainSite_1802_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)I", null));
    }

    private static /* synthetic */ int plainSite_1802(Object object, long l, long l2) {
        return ((Window)object).method_4495();
    }

    private static /* synthetic */ CallSite plainSite_1803_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)I", null));
    }

    private static /* synthetic */ int plainSite_1803(Object object, long l, long l2) {
        return ((Window)object).method_4495();
    }

    private static /* synthetic */ String plainSite_1804(int n, long l) {
        CallSite callSite = siteCS_1804;
        if (callSite == null) {
            callSite = siteCS_1804 = ExtBufferBuilderUtil.calcCallSite_389(MethodHandles.lookup(), "p", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ CallSite plainSite_1805_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Ljava/lang/String;", null));
    }

    private static /* synthetic */ String plainSite_1805(Object object, long l, long l2) {
        return CipherUtil8.calcString_1168((String)object);
    }

    private static /* synthetic */ CallSite plainSite_1806_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)V", null));
    }

    private static /* synthetic */ void plainSite_1806(Object object, long l, long l2) {
        ((GuiGraphics)object).method_44380();
    }

    private static /* synthetic */ CallSite plainSite_1807_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00ba", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lorg/rusherhack/client/api/render/font/IFontRenderer;JJ)V", null));
    }

    private static /* synthetic */ CallSite plainSite_1808_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00ba", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;ZJJ)V", null));
    }

    private static /* synthetic */ CallSite plainSite_1809_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00ba", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lnet/minecraft/GuiGraphics;JJ)V", null));
    }

    private static /* synthetic */ CallSite plainSite_1810_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00ba", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;ZJJ)V", null));
    }

    private static /* synthetic */ CallSite plainSite_1811_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00ba", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;IJJ)V", null));
    }

    private static /* synthetic */ String plainSite_1812(int n, long l) {
        CallSite callSite = siteCS_1812;
        if (callSite == null) {
            callSite = siteCS_1812 = ExtBufferBuilderUtil.calcCallSite_389(MethodHandles.lookup(), "p", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ CallSite plainSite_1813_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Ljava/lang/String;", null));
    }

    private static /* synthetic */ String plainSite_1813(Object object, long l, long l2) {
        return PlayerMessage.calcString_112((String)object);
    }

    private static /* synthetic */ CallSite plainSite_1814_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)V", null));
    }

    private static /* synthetic */ void plainSite_1814(Object object, long l, long l2) {
        ((GuiRenderer)object).method_70879();
    }

    private static /* synthetic */ CallSite plainSite_1815_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)V", null));
    }

    private static /* synthetic */ void plainSite_1815(Object object, long l, long l2) {
        ((SubmitNodeStorage)object).method_72954();
    }

    private static /* synthetic */ CallSite plainSite_1816_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)V", null));
    }

    private static /* synthetic */ void plainSite_1816(Object object, long l, long l2) {
        ((FeatureRenderDispatcher)object).method_74817();
    }

    private static /* synthetic */ CallSite plainSite_1819_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_1819(double d, long l, long l2) {
        return Math.sqrt(d);
    }

    private static /* synthetic */ CallSite plainSite_1820_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_1820(double d, long l, long l2) {
        return Math.ceil(d);
    }

    private static /* synthetic */ CallSite plainSite_1821_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(DDJJ)D", null));
    }

    private static /* synthetic */ double plainSite_1821(double d, double d2, long l, long l2) {
        return Math.min(d, d2);
    }

    private static /* synthetic */ CallSite plainSite_1822_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(DDJJ)D", null));
    }

    private static /* synthetic */ double plainSite_1822(double d, double d2, long l, long l2) {
        return Math.min(d, d2);
    }

    private static /* synthetic */ CallSite plainSite_1823_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_1823(double d, long l, long l2) {
        return Math.abs(d);
    }

    private static /* synthetic */ CallSite plainSite_1824_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_1824(double d, long l, long l2) {
        return Math.abs(d);
    }

    private static /* synthetic */ String plainSite_1826(int n, long l) {
        CallSite callSite = siteCS_1826;
        if (callSite == null) {
            callSite = siteCS_1826 = ExtBufferBuilderUtil.calcCallSite_389(MethodHandles.lookup(), "p", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ CallSite plainSite_1827_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00ba", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lnet/minecraft/GuiGraphics;JJ)V", null));
    }

    private static /* synthetic */ CallSite plainSite_1828_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00ba", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;ZJJ)V", null));
    }

    private static /* synthetic */ CallSite plainSite_1829_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00ba", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;ZJJ)V", null));
    }

    private static /* synthetic */ CallSite plainSite_1830_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00ba", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;IJJ)V", null));
    }

    private static /* synthetic */ CallSite plainSite_1831_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00ba", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lorg/rusherhack/client/api/render/font/IFontRenderer;JJ)V", null));
    }

    private static /* synthetic */ CallSite plainSite_1832_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;FFJJ)Lnet/minecraft/VertexConsumer;", null));
    }

    private static /* synthetic */ VertexConsumer plainSite_1832(Object object, float f, float f2, long l, long l2) {
        return ((ExtBufferBuilder)object).rusherhack$setLocalCoord(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_1833_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;FFJJ)Lnet/minecraft/VertexConsumer;", null));
    }

    private static /* synthetic */ VertexConsumer plainSite_1833(Object object, float f, float f2, long l, long l2) {
        return ((ExtBufferBuilder)object).rusherhack$setLocalCoord(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_1834_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;FFJJ)Lnet/minecraft/VertexConsumer;", null));
    }

    private static /* synthetic */ VertexConsumer plainSite_1834(Object object, float f, float f2, long l, long l2) {
        return ((ExtBufferBuilder)object).rusherhack$setLocalCoord(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_1835_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;FFJJ)Lnet/minecraft/VertexConsumer;", null));
    }

    private static /* synthetic */ VertexConsumer plainSite_1835(Object object, float f, float f2, long l, long l2) {
        return ((ExtBufferBuilder)object).rusherhack$setLocalCoord(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_1836_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00ba", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;ZJJ)V", null));
    }

    private static /* synthetic */ CallSite plainSite_1837_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00ba", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lnet/minecraft/GuiGraphics;JJ)V", null));
    }

    private static /* synthetic */ CallSite plainSite_1838_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00ba", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;ZJJ)V", null));
    }

    private static /* synthetic */ CallSite plainSite_1839_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00ba", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lorg/rusherhack/client/api/render/font/IFontRenderer;JJ)V", null));
    }

    private static /* synthetic */ CallSite plainSite_1840_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00ba", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;IJJ)V", null));
    }

    private static /* synthetic */ CallSite plainSite_1842_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00ba", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;IJJ)V", null));
    }

    private static /* synthetic */ String plainSite_1843(int n, long l) {
        CallSite callSite = siteCS_1843;
        if (callSite == null) {
            callSite = siteCS_1843 = ExtBufferBuilderUtil.calcCallSite_389(MethodHandles.lookup(), "p", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ CallSite plainSite_1846_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/ScreenRectangle;", null));
    }

    private static /* synthetic */ ScreenRectangle plainSite_1846(Object object, Object object2, long l, long l2) {
        return ((ScreenRectangle)object).method_49701((ScreenRectangle)object2);
    }

    private static /* synthetic */ CallSite plainSite_1847_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00ba", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;IJJ)V", null));
    }

    private static /* synthetic */ CallSite plainSite_1848_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_1848(double d, long l, long l2) {
        return Math.toRadians(d);
    }

    private static /* synthetic */ CallSite plainSite_1849_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_1849(double d, long l, long l2) {
        return Math.sqrt(d);
    }

    private static /* synthetic */ CallSite plainSite_1850_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_1850(double d, long l, long l2) {
        return Math.cos(d);
    }

    private static /* synthetic */ CallSite plainSite_1851_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_1851(double d, long l, long l2) {
        return Math.sin(d);
    }

    private static /* synthetic */ CallSite plainSite_1852_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_1852(double d, long l, long l2) {
        return Math.cos(d);
    }

    private static /* synthetic */ CallSite plainSite_1853_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_1853(double d, long l, long l2) {
        return Math.sin(d);
    }

    private static /* synthetic */ CallSite plainSite_1854_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_1854(double d, long l, long l2) {
        return Math.cos(d);
    }

    private static /* synthetic */ CallSite plainSite_1855_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_1855(double d, long l, long l2) {
        return Math.sin(d);
    }

    private static /* synthetic */ CallSite plainSite_1856_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(FFJJ)F", null));
    }

    private static /* synthetic */ float plainSite_1856(float f, float f2, long l, long l2) {
        return Math.min(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_1857_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(FFJJ)F", null));
    }

    private static /* synthetic */ float plainSite_1857(float f, float f2, long l, long l2) {
        return Math.min(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_1858_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(FFJJ)F", null));
    }

    private static /* synthetic */ float plainSite_1858(float f, float f2, long l, long l2) {
        return Math.min(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_1859_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(FFJJ)F", null));
    }

    private static /* synthetic */ float plainSite_1859(float f, float f2, long l, long l2) {
        return Math.min(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_1860_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(FFJJ)F", null));
    }

    private static /* synthetic */ float plainSite_1860(float f, float f2, long l, long l2) {
        return Math.max(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_1861_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(FFJJ)F", null));
    }

    private static /* synthetic */ float plainSite_1861(float f, float f2, long l, long l2) {
        return Math.max(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_1862_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(FFJJ)F", null));
    }

    private static /* synthetic */ float plainSite_1862(float f, float f2, long l, long l2) {
        return Math.max(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_1863_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(FFJJ)F", null));
    }

    private static /* synthetic */ float plainSite_1863(float f, float f2, long l, long l2) {
        return Math.max(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_1865_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)V", null));
    }

    private static /* synthetic */ void plainSite_1865(Object object, Object object2, long l, long l2) {
        ((GuiRenderState)object).method_70919((GuiElementRenderState)object2);
    }

    private static /* synthetic */ CallSite plainSite_1866_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00c5", MethodType.fromMethodDescriptorString("(ZJJ)V", null));
    }

    private static /* synthetic */ void plainSite_1866(boolean bl, long l, long l2) {
        Setting.setBool_49(bl);
    }

    private static /* synthetic */ CallSite plainSite_1867_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;FFJJ)Lnet/minecraft/VertexConsumer;", null));
    }

    private static /* synthetic */ VertexConsumer plainSite_1867(Object object, float f, float f2, long l, long l2) {
        return ((ExtBufferBuilder)object).rusherhack$setLocalCoord(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_1868_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;FFJJ)Lnet/minecraft/VertexConsumer;", null));
    }

    private static /* synthetic */ VertexConsumer plainSite_1868(Object object, float f, float f2, long l, long l2) {
        return ((ExtBufferBuilder)object).rusherhack$setLocalCoord(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_1869_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;FFJJ)Lnet/minecraft/VertexConsumer;", null));
    }

    private static /* synthetic */ VertexConsumer plainSite_1869(Object object, float f, float f2, long l, long l2) {
        return ((ExtBufferBuilder)object).rusherhack$setLocalCoord(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_1870_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;FFJJ)Lnet/minecraft/VertexConsumer;", null));
    }

    private static /* synthetic */ VertexConsumer plainSite_1870(Object object, float f, float f2, long l, long l2) {
        return ((ExtBufferBuilder)object).rusherhack$setLocalCoord(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_1871_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ double plainSite_1871(Object object, Object object2, long l, long l2) {
        return ((MouseHandler)object).method_68879((Window)object2);
    }

    private static /* synthetic */ CallSite plainSite_1872_init() {
        return ExtBufferBuilderUtil.calcCallSite_390(MethodHandles.lookup(), "\u00f5", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ double plainSite_1872(Object object, Object object2, long l, long l2) {
        return ((MouseHandler)object).method_68883((Window)object2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ExtBufferBuilderUtil.class, "calcObject_367", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ExtBufferBuilderUtil.class, "calcObject_368", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

