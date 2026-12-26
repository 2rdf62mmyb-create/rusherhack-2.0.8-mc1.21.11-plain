/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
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
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.renderer.state.LevelRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.rendertype.LayeringTransform;
import net.minecraft.client.renderer.rendertype.OutputTarget;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.GameRenderer;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.PipelineManager;
import org.rusherhack.client.impl.render.ResourceIdentifierData;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CameraRenderStateUtil
implements IRenderer3D {
    private boolean boolValue;
    private static final RenderType RenderType;
    private PoseStack PoseStack;
    private boolean boolValue_1;
    public Matrix4f matrix4f;
    private static final RenderType CONST_929;
    public static final RenderType CONST_930;
    private static final RenderType CONST_931;
    public Matrix4f matrix4f_1;
    private static final RenderType CONST_933;
    private Matrix4f matrix4f_2;
    public static final CameraRenderStateUtil CONST_935;
    private MultiBufferSource.class_4598 class_4597class_4598;
    private final CameraRenderState CameraRenderState;
    public static final RenderType CONST_938;
    private Frustum Frustum;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private RenderType getclass_1921() {
        long l = longValue ^ 0x584E17A4F552L;
        CameraRenderStateUtil cameraRenderStateUtil = this;
        if (cameraRenderStateUtil.boolValue) {
            return CONST_933;
        }
        return CONST_929;
    }

    public CameraRenderStateUtil() {
        long l = longValue ^ 0x29BFD07AD670L;
        Object var4_2 = null;
        CameraRenderStateUtil cameraRenderStateUtil = this;
        cameraRenderStateUtil.PoseStack = var4_2;
        Object var8_4 = null;
        CameraRenderStateUtil cameraRenderStateUtil2 = cameraRenderStateUtil;
        cameraRenderStateUtil2.class_4597class_4598 = var8_4;
        CameraRenderStateUtil cameraRenderStateUtil3 = this;
        cameraRenderStateUtil.CameraRenderState = new CameraRenderState();
        int n = 2 & 5;
        CameraRenderStateUtil cameraRenderStateUtil4 = this;
        cameraRenderStateUtil4.boolValue_1 = n;
        int n2 = 3 ^ 3;
        CameraRenderStateUtil cameraRenderStateUtil5 = cameraRenderStateUtil4;
        cameraRenderStateUtil5.boolValue = n2;
    }

    @Override
    public void setDepthTest(boolean bl) {
        long l = longValue ^ 0x713E3894A030L;
        boolean bl2 = bl;
        CameraRenderStateUtil cameraRenderStateUtil = this;
        boolean bl3 = bl2;
        CameraRenderStateUtil cameraRenderStateUtil2 = cameraRenderStateUtil;
        cameraRenderStateUtil2.boolValue = bl3;
    }

    public Frustum getclass_4604() {
        long l = longValue ^ 0x260687B7B97EL;
        CameraRenderStateUtil cameraRenderStateUtil = this;
        return cameraRenderStateUtil.Frustum;
    }

    public void doclass_4184(Camera class_41842, Matrix4f matrix4f, Matrix4f matrix4f2, Matrix4f matrix4f3, Frustum object) {
        long l = longValue ^ 0x53F13165DC17L;
        CameraRenderStateUtil cameraRenderStateUtil = cameraRenderStateUtil2;
        CameraRenderStateUtil cameraRenderStateUtil2 = object;
        object = cameraRenderStateUtil;
        CameraRenderStateUtil cameraRenderStateUtil3 = cameraRenderStateUtil2;
        Object object2 = object;
        ((CameraRenderStateUtil)object2).Frustum = cameraRenderStateUtil3;
        Matrix4f matrix4f4 = matrix4f2;
        Object object3 = object2;
        ((CameraRenderStateUtil)object3).matrix4f_1 = matrix4f4;
        Matrix4f matrix4f5 = matrix4f3;
        Object object4 = object;
        ((CameraRenderStateUtil)object4).matrix4f_2 = matrix4f5;
        Matrix4f matrix4f6 = matrix4f;
        Object object5 = object4;
        ((CameraRenderStateUtil)object5).matrix4f = matrix4f6;
    }

    private RenderType getclass_1921_2() {
        long l = longValue ^ 0x3E2F8302A828L;
        CameraRenderStateUtil cameraRenderStateUtil = this;
        if (cameraRenderStateUtil.boolValue) {
            return CONST_930;
        }
        return CONST_938;
    }

    @Override
    public void drawLine(double d, double d2, double d3, double d4, double d5, double d6, float f, int n, int n2) {
        CameraRenderStateUtil cameraRenderStateUtil;
        long l = longValue ^ 0x3FC1017810EFL;
        CameraRenderStateUtil cameraRenderStateUtil2 = cameraRenderStateUtil = cameraRenderStateUtil5;
        CameraRenderStateUtil cameraRenderStateUtil3 = cameraRenderStateUtil;
        RenderType class_19212 = cameraRenderStateUtil3.getclass_1921_2();
        MultiBufferSource.class_4598 class_45982 = cameraRenderStateUtil2.class_4597class_4598;
        VertexConsumer class_45882 = class_45982.method_73477(class_19212);
        CameraRenderStateUtil cameraRenderStateUtil4 = cameraRenderStateUtil2;
        PoseStack class_45872 = cameraRenderStateUtil4.PoseStack;
        CameraRenderStateUtil cameraRenderStateUtil5 = class_45872.method_23760();
        CameraRenderStateUtil cameraRenderStateUtil6 = cameraRenderStateUtil;
        CameraRenderState class_120752 = cameraRenderStateUtil6.CameraRenderState;
        Vec3 VanillaChestLoot = class_120752.pos;
        float f2 = (float)(d - VanillaChestLoot.method_10216());
        CameraRenderStateUtil cameraRenderStateUtil7 = cameraRenderStateUtil;
        CameraRenderState class_120753 = cameraRenderStateUtil7.CameraRenderState;
        Vec3 PlayerWallHeadBlock = class_120753.pos;
        float f3 = (float)(d2 - PlayerWallHeadBlock.method_10214());
        CameraRenderStateUtil cameraRenderStateUtil8 = cameraRenderStateUtil;
        CameraRenderState class_120754 = cameraRenderStateUtil8.CameraRenderState;
        Vec3 VanillaEntityLoot = class_120754.pos;
        float f4 = (float)(d3 - VanillaEntityLoot.method_10215());
        CameraRenderStateUtil cameraRenderStateUtil9 = cameraRenderStateUtil;
        CameraRenderState class_120755 = cameraRenderStateUtil9.CameraRenderState;
        Vec3 PlayerHeadBlock = class_120755.pos;
        float f5 = (float)(d4 - PlayerHeadBlock.method_10216());
        CameraRenderStateUtil cameraRenderStateUtil10 = cameraRenderStateUtil;
        CameraRenderState class_120756 = cameraRenderStateUtil10.CameraRenderState;
        Vec3 PoweredBlock = class_120756.pos;
        float f6 = (float)(d5 - PoweredBlock.method_10214());
        CameraRenderStateUtil cameraRenderStateUtil11 = cameraRenderStateUtil;
        CameraRenderState class_120757 = cameraRenderStateUtil11.CameraRenderState;
        Vec3 VanillaFishingLoot = class_120757.pos;
        float f7 = (float)(d6 - VanillaFishingLoot.method_10215());
        float f8 = f;
        int n3 = n2;
        float f9 = f7;
        float f10 = f6;
        float f11 = f5;
        int n4 = n;
        float f12 = f4;
        float f13 = f3;
        float f14 = f2;
        CameraRenderStateUtil cameraRenderStateUtil12 = cameraRenderStateUtil5;
        VertexConsumer class_45883 = class_45882;
        CameraRenderStateUtil cameraRenderStateUtil13 = cameraRenderStateUtil3;
        cameraRenderStateUtil13.doclass_4588_1(class_45883, (PoseStack.class_4665)cameraRenderStateUtil12, f14, f13, f12, n4, f11, f10, f9, n3, f8);
    }

    private void doclass_4588_1(VertexConsumer class_45882, PoseStack.class_4665 object, float f, float f2, float f3, int n, float f4, float f5, float f6, int n2, float f7) {
        long l = longValue ^ 0xFDBA45DD8E5L;
        CameraRenderStateUtil cameraRenderStateUtil = cameraRenderStateUtil2;
        CameraRenderStateUtil cameraRenderStateUtil2 = object;
        object = cameraRenderStateUtil;
        Vector3f vector3f = new Vector3f(f4 - f, f5 - f2, f6 - f3);
        Vector3f vector3f2 = vector3f.normalize();
        float f8 = f3;
        float f9 = f2;
        float f10 = f;
        CameraRenderStateUtil cameraRenderStateUtil3 = cameraRenderStateUtil2;
        VertexConsumer class_45883 = class_45882;
        int n3 = n;
        VertexConsumer class_45884 = class_45883.method_56824((PoseStack.class_4665)cameraRenderStateUtil3, f10, f9, f8);
        Vector3f vector3f3 = vector3f2;
        CameraRenderStateUtil cameraRenderStateUtil4 = cameraRenderStateUtil2;
        VertexConsumer class_45885 = class_45884.method_39415(n3);
        float f11 = f7;
        VertexConsumer class_45886 = class_45885.method_61959((PoseStack.class_4665)cameraRenderStateUtil4, vector3f3);
        class_45886.method_75298(f11);
        float f12 = f6;
        float f13 = f5;
        float f14 = f4;
        CameraRenderStateUtil cameraRenderStateUtil5 = cameraRenderStateUtil2;
        VertexConsumer class_45887 = class_45882;
        int n4 = n2;
        VertexConsumer class_45888 = class_45887.method_56824((PoseStack.class_4665)cameraRenderStateUtil5, f14, f13, f12);
        Vector3f vector3f4 = vector3f2;
        CameraRenderStateUtil cameraRenderStateUtil6 = cameraRenderStateUtil2;
        VertexConsumer class_45889 = class_45888.method_39415(n4);
        float f15 = f7;
        VertexConsumer class_458810 = class_45889.method_61959((PoseStack.class_4665)cameraRenderStateUtil6, vector3f4);
        class_458810.method_75298(f15);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                CameraRenderStateUtil.longValue = VectorUtil.calcUtil3_2(4068562742983965644L, -7250087628636809434L, MethodHandles.lookup().lookupClass()).calcLong_10(186307862999099L);
                var9 = CameraRenderStateUtil.longValue ^ 112852603455114L;
                CameraRenderStateUtil.listOfObject = new Object[136];
                CameraRenderStateUtil.listOfString_2 = new String[136];
                CameraRenderStateUtil.doVoid_326();
                CameraRenderStateUtil.map = new HashMap<K, V>(13);
                var0_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[8];
                var5_4 = 0;
                var4_5 = "S\u00ceO\u00a1L*\u00ae\u00fd\u00d6\u0011\u0004\u008a\u001f\u0013\u00e8\u001b%\u001f1\u00ee\u00f6\u00f0-\u00e0\u00a2\u00b8\u009b\u00e8\u00dc\u008d\u0097\u00e0\u009a\u0004\u00e5G\u009e\u0093\u0006'\u00c3eI{ \u00ed;\u001d\u00eb\u00d9$Q\u00a0\u00cc\u0006\u00182su\u00b6f\u00bd\u00d3\u0084@\u0002\u00dae\"\u0007\u00d5\u008f\u00a6\u00d0\u00d6d\u001c\u00d7\u0014\u00a8\u001cZ\u00d4\u00ec\u00ea\u00d9\u0085\u00cf>H\u0018Z\u00e2\u00fey\u00d4\u00d0\u00df\u00a4\u00d4\tx\"\u00e7\u00b4Hu\u00f6\u0001(\u00d4\u00f0G*\u00f9\u00bd\u0019\u0015\u00ca\u00b0\u00b2!,+\u00b5\u00ad\u0003\u00b1O(\u00cfPa\u000e\u00a9\u001c\\?\u00cd\u00db\u00ab\"K-\u00af\u0019\u00a9\u00b1&l]\u00c1\u009e\u00fa\u000b\u008d\u00cd7/\u00d2\u007fQ\u0099\u0006\f;\u0007\u00df\u00ab\u000eP\u00bd\u00ad\u00a2\u00bb\u0099\u0084\u0099\u0016\u001a\u00d7*)\u00fc\u0010\u00e6S\u00ef.\u00f3\u00f3\u0084g1\u00f7\u00d2G\u008b\u0087Y\u00c8+\u00d3\u00c4X\u00e6\u00c2\"\u0014s\u00c12s\u008a\u00a9X\u0002\u00b1k\u00e3\u008bcm\u00bdx-\u00fe6\u00d8Q\u00ddU\u00ebi\u0015c\u00b1\u00c97\u00b1R\u0095\u00d2t\u0097<F\u00db\u0014E$0ht!\u00e8a\u00fd\u000f\u00a5!\u00dd-\u00e0[S\u00f4\u001e\u000f*\u00c3\u0006\u00b5\u00b6\u00ff\u00fc>->]\u008e\u00bc4\u00d1B)\u00ec\u0000\u00e6\\0!\u000f\u00f2\u00a2H\u00d5\b\u0007\u00e1(\u00a3L2XY&Q.\u00c22\u0019W\u00c2\u008b\u00b9\u008e\u00d0\u00d7\u00e3\u008d\u00b2wP^,\u0016b\u00a3i2\u00c4\u00c7_\u0012\u00aa\u00e6\u00b55[\u00e7";
                var6_6 = "S\u00ceO\u00a1L*\u00ae\u00fd\u00d6\u0011\u0004\u008a\u001f\u0013\u00e8\u001b%\u001f1\u00ee\u00f6\u00f0-\u00e0\u00a2\u00b8\u009b\u00e8\u00dc\u008d\u0097\u00e0\u009a\u0004\u00e5G\u009e\u0093\u0006'\u00c3eI{ \u00ed;\u001d\u00eb\u00d9$Q\u00a0\u00cc\u0006\u00182su\u00b6f\u00bd\u00d3\u0084@\u0002\u00dae\"\u0007\u00d5\u008f\u00a6\u00d0\u00d6d\u001c\u00d7\u0014\u00a8\u001cZ\u00d4\u00ec\u00ea\u00d9\u0085\u00cf>H\u0018Z\u00e2\u00fey\u00d4\u00d0\u00df\u00a4\u00d4\tx\"\u00e7\u00b4Hu\u00f6\u0001(\u00d4\u00f0G*\u00f9\u00bd\u0019\u0015\u00ca\u00b0\u00b2!,+\u00b5\u00ad\u0003\u00b1O(\u00cfPa\u000e\u00a9\u001c\\?\u00cd\u00db\u00ab\"K-\u00af\u0019\u00a9\u00b1&l]\u00c1\u009e\u00fa\u000b\u008d\u00cd7/\u00d2\u007fQ\u0099\u0006\f;\u0007\u00df\u00ab\u000eP\u00bd\u00ad\u00a2\u00bb\u0099\u0084\u0099\u0016\u001a\u00d7*)\u00fc\u0010\u00e6S\u00ef.\u00f3\u00f3\u0084g1\u00f7\u00d2G\u008b\u0087Y\u00c8+\u00d3\u00c4X\u00e6\u00c2\"\u0014s\u00c12s\u008a\u00a9X\u0002\u00b1k\u00e3\u008bcm\u00bdx-\u00fe6\u00d8Q\u00ddU\u00ebi\u0015c\u00b1\u00c97\u00b1R\u0095\u00d2t\u0097<F\u00db\u0014E$0ht!\u00e8a\u00fd\u000f\u00a5!\u00dd-\u00e0[S\u00f4\u001e\u000f*\u00c3\u0006\u00b5\u00b6\u00ff\u00fc>->]\u008e\u00bc4\u00d1B)\u00ec\u0000\u00e6\\0!\u000f\u00f2\u00a2H\u00d5\b\u0007\u00e1(\u00a3L2XY&Q.\u00c22\u0019W\u00c2\u008b\u00b9\u008e\u00d0\u00d7\u00e3\u008d\u00b2wP^,\u0016b\u00a3i2\u00c4\u00c7_\u0012\u00aa\u00e6\u00b55[\u00e7".length();
                var3_7 = 64;
                var2_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = CameraRenderStateUtil.calcString_204(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "#Dt\u00db]\u00067\u00c6XB\u00c6Pm\u00e9\u0097\u00f4\u0019\u009bU\u00a1\u00feh\u0081\to\u00de\u00b2\u00b6\u007f\u0000\u00da\u00f5('9\u0091\u001e)\u0001\u0098 G\u00fcY\u00c0{\u0096/\u00a3\u0013\u00c4\u00fck0\u000e6y\u0014_\u00c9\u00c7\u00a5\u00e0\u00f6:\u001223n3d\u001eg";
                    var6_6 = "#Dt\u00db]\u00067\u00c6XB\u00c6Pm\u00e9\u0097\u00f4\u0019\u009bU\u00a1\u00feh\u0081\to\u00de\u00b2\u00b6\u007f\u0000\u00da\u00f5('9\u0091\u001e)\u0001\u0098 G\u00fcY\u00c0{\u0096/\u00a3\u0013\u00c4\u00fck0\u000e6y\u0014_\u00c9\u00c7\u00a5\u00e0\u00f6:\u001223n3d\u001eg".length();
                    var3_7 = 40;
                    var2_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var2_8;
                        v4 = var4_5.substring(v6, v6 + var3_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = CameraRenderStateUtil.calcString_204(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        CameraRenderStateUtil.listOfString = var7_3;
        CameraRenderStateUtil.listOfString_1 = new String[8];
        CameraRenderStateUtil.CONST_935 = new CameraRenderStateUtil();
        2149683876372407114L ^ var9;
        var11_10 = "S8R%D?I,B&~!H#D>~~E";
        var14_11 = PipelineManager.CONST_747;
        var18_12 = LayeringTransform.VIEW_OFFSET_Z_LAYERING;
        var17_13 = RenderSetup.method_75927((RenderPipeline)var14_11);
        var22_14 = OutputTarget.MAIN_TARGET;
        var21_15 = var17_13.method_75930(var18_12);
        var25_16 = var21_15.method_75931(var22_14);
        var29_17 = var25_16.method_75938();
        var28_18 = "rusherhack_lines_3d";
        CameraRenderStateUtil.CONST_930 = net.minecraft.client.renderer.rendertype.RenderType.method_75940((String)var28_18, (RenderSetup)var29_17);
        2963993796013281875L ^ var9;
        var32_19 = "u t=b'o4d>X9n;b&Xfc\ni:X1b%s=X!b&s";
        var35_20 = PipelineManager.CONST_759;
        var39_21 = OutputTarget.MAIN_TARGET;
        var38_22 = RenderSetup.method_75927((RenderPipeline)var35_20);
        var42_23 = var38_22.method_75931(var39_21);
        var46_24 = var42_23.method_75938();
        var45_25 = "rusherhack_lines_3d_no_depth_test";
        CameraRenderStateUtil.CONST_938 = net.minecraft.client.renderer.rendertype.RenderType.method_75940((String)var45_25, (RenderSetup)var46_24);
        4761236112329598308L ^ var9;
        var49_26 = "S8R%D?I,B&~)D/T*~+H!M(E\u0012C\"Y";
        var52_27 = PipelineManager.CONST_751;
        var55_28 = RenderSetup.method_75927((RenderPipeline)var52_27);
        var59_29 = LayeringTransform.VIEW_OFFSET_Z_LAYERING;
        var58_30 = var55_28.method_75937();
        var62_31 = var58_30.method_75930(var59_29);
        var66_32 = var62_31.method_75938();
        var65_33 = "rusherhack_debug_filled_box";
        CameraRenderStateUtil.CONST_931 = net.minecraft.client.renderer.rendertype.RenderType.method_75940((String)var65_33, (RenderSetup)var66_32);
        1507565075310561612L ^ var9;
        var69_34 = "u t=b'o4d>X1b7r2X3n9k0c\ne:\u007f\ni:X1b%s=X!b&s";
        var72_35 = PipelineManager.CONST_753;
        var75_36 = RenderSetup.method_75927((RenderPipeline)var72_35);
        var79_37 = LayeringTransform.VIEW_OFFSET_Z_LAYERING;
        var78_38 = var75_36.method_75937();
        var82_39 = var78_38.method_75930(var79_37);
        var86_40 = var82_39.method_75938();
        var85_41 = "rusherhack_debug_filled_box_no_depth_test";
        CameraRenderStateUtil.RenderType = net.minecraft.client.renderer.rendertype.RenderType.method_75940((String)var85_41, (RenderSetup)var86_40);
        4902243629623926120L ^ var9;
        var89_42 = "?T>I(S%@.J\u0012E(C8F\u0012P8@)R";
        var92_43 = PipelineManager.CONST_762;
        var95_44 = RenderSetup.method_75927((RenderPipeline)var92_43);
        var98_45 = var95_44.method_75937();
        var102_46 = var98_45.method_75938();
        var101_47 = "rusherhack_debug_quads";
        CameraRenderStateUtil.CONST_933 = net.minecraft.client.renderer.rendertype.RenderType.method_75940((String)var101_47, (RenderSetup)var102_46);
        3657321725348441463L ^ var9;
        var105_48 = "'r&o0u=f6l\nc0e `\nv f1t\ni:X1b%s=X!b&s";
        var108_49 = PipelineManager.CONST_764;
        var111_50 = RenderSetup.method_75927((RenderPipeline)var108_49);
        var114_51 = var111_50.method_75937();
        var118_52 = var114_51.method_75938();
        var117_53 = "rusherhack_debug_quads_no_depth_test";
        CameraRenderStateUtil.CONST_929 = net.minecraft.client.renderer.rendertype.RenderType.method_75940((String)var117_53, (RenderSetup)var118_52);
        CameraRenderStateUtil.listOfString[2] = "Fa'\u0090\u00e4\u00b8ka\u00bf\u00fa\u00f2\u0080j@q\u00b6P\u0097\u00e5\u0089rZ\u00d9\u00b0";
        CameraRenderStateUtil.listOfString_2[3] = "java/lang/Boolean";
        CameraRenderStateUtil.listOfString_2[6] = "java/lang/Float";
        CameraRenderStateUtil.listOfString_2[8] = "java/lang/Integer";
        CameraRenderStateUtil.listOfString_2[18] = "java/lang/Void";
        CameraRenderStateUtil.listOfString_2[30] = "java/lang/Double";
    }

    private void doclass_4588_2(VertexConsumer class_45882, PoseStack.class_4665 class_46652, double d, double d2, double d3, int n, double d4, double d5, double d6, int n2, double d7, double d8, double d9, int n3, double d10, double d11, double d12, int n4) {
        long l = longValue ^ 0x64D3801DC89DL;
        int n5 = n4;
        CameraRenderStateUtil cameraRenderStateUtil = this;
        int n6 = n5;
        float f = (float)d12;
        float f2 = (float)d11;
        float f3 = (float)d10;
        int n7 = n3;
        float f4 = (float)d9;
        float f5 = (float)d8;
        float f6 = (float)d7;
        int n8 = n2;
        float f7 = (float)d6;
        float f8 = (float)d5;
        float f9 = (float)d4;
        int n9 = n;
        float f10 = (float)d3;
        float f11 = (float)d2;
        float f12 = (float)d;
        PoseStack.class_4665 class_46653 = class_46652;
        VertexConsumer class_45883 = class_45882;
        CameraRenderStateUtil cameraRenderStateUtil2 = cameraRenderStateUtil;
        cameraRenderStateUtil2.doclass_4588_4(class_45883, class_46653, f12, f11, f10, n9, f9, f8, f7, n8, f6, f5, f4, n7, f3, f2, f, n6);
    }

    @Override
    public void drawBox(BlockPos class_23382, double d, boolean bl, boolean bl2, float f, int n, int n2) {
        long l = longValue ^ 0x60D041FE3872L;
        int n3 = n2;
        CameraRenderStateUtil cameraRenderStateUtil = this;
        BlockPos class_23383 = class_23382;
        double d2 = ((Vec3i)class_23383).method_10263();
        BlockPos class_23384 = class_23383;
        double d3 = ((Vec3i)class_23384).method_10264();
        BlockPos class_23385 = class_23383;
        double d4 = ((Vec3i)class_23385).method_10260();
        double d5 = 1.0;
        double d6 = 1.0;
        double d7 = 1.0;
        d2 -= d;
        d3 -= d;
        d4 -= d;
        d5 += d * 2.0;
        d6 += d * 2.0;
        d7 += d * 2.0;
        int n4 = n3;
        int n5 = n;
        float f2 = f;
        boolean bl3 = bl2;
        boolean bl4 = bl;
        double d8 = d7;
        double d9 = d6;
        double d10 = d5;
        double d11 = d4;
        double d12 = d3;
        double d13 = d2;
        CameraRenderStateUtil cameraRenderStateUtil2 = cameraRenderStateUtil;
        cameraRenderStateUtil2.drawBox(d13, d12, d11, d10, d9, d8, bl4, bl3, f2, n5, n4);
    }

    @Override
    public void begin(PoseStack class_45872, MultiBufferSource.class_4598 class_45982, CameraRenderState object) {
        long l = longValue ^ 0x29204488C499L;
        String[] stringArray = ResourceIdentifierData.getStringArray_7();
        CameraRenderStateUtil cameraRenderStateUtil = cameraRenderStateUtil2;
        CameraRenderStateUtil cameraRenderStateUtil2 = object;
        Object object2 = object = cameraRenderStateUtil;
        if (stringArray == null) {
            Object object3 = object2;
            if (((CameraRenderStateUtil)object3).boolValue_1) {
                long cfr_ignored_0 = 0x71178765A38E09B6L ^ l;
                String string = "\fM?D,E4\u0001/T$M)H#F";
                throw new IllegalStateException("Already building");
            }
            Object object4 = object;
            object2 = object4;
            int n = 2 ^ 3;
            Object object5 = object;
            ((CameraRenderStateUtil)object5).boolValue_1 = n;
            PoseStack class_45873 = class_45872;
            Object object6 = object;
            ((CameraRenderStateUtil)object6).PoseStack = class_45873;
            MultiBufferSource.class_4598 class_45983 = class_45982;
            Object object7 = object4;
            ((CameraRenderStateUtil)object7).class_4597class_4598 = class_45983;
            Object object8 = object6;
            CameraRenderStateUtil cameraRenderStateUtil3 = cameraRenderStateUtil2;
            Vec3 VanillaChestLoot = ((CameraRenderState)cameraRenderStateUtil3).pos;
            CameraRenderState class_120752 = ((CameraRenderStateUtil)object8).CameraRenderState;
            class_120752.pos = VanillaChestLoot;
            Object object9 = object4;
            CameraRenderStateUtil cameraRenderStateUtil4 = cameraRenderStateUtil2;
            BlockPos class_23382 = ((CameraRenderState)cameraRenderStateUtil4).blockPos;
            CameraRenderState class_120753 = ((CameraRenderStateUtil)object9).CameraRenderState;
            class_120753.blockPos = class_23382;
            Object object10 = object4;
            CameraRenderStateUtil cameraRenderStateUtil5 = cameraRenderStateUtil2;
            Vec3 PlayerWallHeadBlock = ((CameraRenderState)cameraRenderStateUtil5).entityPos;
            CameraRenderState class_120754 = ((CameraRenderStateUtil)object10).CameraRenderState;
            class_120754.entityPos = PlayerWallHeadBlock;
            Object object11 = object4;
            CameraRenderStateUtil cameraRenderStateUtil6 = cameraRenderStateUtil2;
            Quaternionf quaternionf = ((CameraRenderState)cameraRenderStateUtil6).orientation;
            CameraRenderState class_120755 = ((CameraRenderStateUtil)object11).CameraRenderState;
            class_120755.orientation = quaternionf;
        }
        Object object12 = object2;
        CameraRenderStateUtil cameraRenderStateUtil7 = cameraRenderStateUtil2;
        boolean bl = ((CameraRenderState)cameraRenderStateUtil7).initialized;
        CameraRenderState class_120756 = ((CameraRenderStateUtil)object12).CameraRenderState;
        class_120756.initialized = bl;
    }

    @Override
    public Vec2 projectToScreen(Vec3 object) {
        Vec2 VanillaAdventureAdvancements;
        block1: {
            CameraRenderStateUtil cameraRenderStateUtil;
            long l = longValue ^ 0x22617DFF9D44L;
            CameraRenderStateUtil cameraRenderStateUtil2 = cameraRenderStateUtil3;
            CameraRenderStateUtil cameraRenderStateUtil3 = object;
            object = cameraRenderStateUtil2;
            Minecraft class_3102 = Globals.Minecraft;
            GameRenderer class_7572 = class_3102.gameRenderer;
            LevelRenderState class_116582 = class_7572.method_72912();
            CameraRenderState class_120752 = class_116582.cameraRenderState;
            Vec3 VanillaChestLoot = class_120752.pos;
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            Window net.minecraft.client.data.models.model.package-info = MonsterRoomFeature.method_22683();
            int[] nArray = new int[4];
            nArray[2 & 5] = 3 >> 2;
            nArray[2 ^ 3] = 2 & 5;
            Window net.minecraft.client.data.models.package-info = net.minecraft.client.data.models.model.package-info;
            nArray[2] = net.minecraft.client.data.models.package-info.method_4489();
            Window net.minecraft.client.data.package-info = net.minecraft.client.data.models.model.package-info;
            nArray[3] = net.minecraft.client.data.package-info.method_4506();
            int[] nArray2 = nArray;
            CameraRenderStateUtil cameraRenderStateUtil4 = cameraRenderStateUtil3;
            Vec3 PlayerWallHeadBlock = VanillaChestLoot;
            double d = ((Vec3)cameraRenderStateUtil4).x - PlayerWallHeadBlock.x;
            CameraRenderStateUtil cameraRenderStateUtil5 = cameraRenderStateUtil4;
            Vec3 VanillaEntityLoot = VanillaChestLoot;
            double d2 = ((Vec3)cameraRenderStateUtil5).y - VanillaEntityLoot.y;
            CameraRenderStateUtil cameraRenderStateUtil6 = cameraRenderStateUtil4;
            Vec3 PlayerHeadBlock = VanillaChestLoot;
            double d3 = ((Vec3)cameraRenderStateUtil6).z - PlayerHeadBlock.z;
            String[] stringArray = ResourceIdentifierData.getStringArray_7();
            Object object2 = object;
            Matrix4f matrix4f = ((CameraRenderStateUtil)object2).matrix4f;
            Vector4f vector4f = new Vector4f((float)d, (float)d2, (float)d3, 1.0f);
            cameraRenderStateUtil3 = vector4f.mul((Matrix4fc)matrix4f);
            Object object3 = object;
            CameraRenderStateUtil cameraRenderStateUtil7 = cameraRenderStateUtil = cameraRenderStateUtil3;
            CameraRenderStateUtil cameraRenderStateUtil8 = cameraRenderStateUtil3;
            int[] nArray3 = nArray2;
            Vector3f vector3f = new Vector3f();
            int[] nArray4 = nArray2;
            float f = ((Vector4f)cameraRenderStateUtil8).z;
            float f2 = ((Vector4f)cameraRenderStateUtil7).y;
            float f3 = ((Vector4f)cameraRenderStateUtil).x;
            Matrix4f matrix4f2 = ((CameraRenderStateUtil)object3).matrix4f_1;
            cameraRenderStateUtil3 = matrix4f2.project(f3, f2, f, nArray4, vector3f);
            Vector3f vector3f2 = cameraRenderStateUtil3;
            if (Math.abs(vector3f2.z) > 1.0f) {
                return null;
            }
            CameraRenderStateUtil cameraRenderStateUtil9 = cameraRenderStateUtil3;
            Window AbstractTextAreaWidget = net.minecraft.client.data.models.model.package-info;
            Window class_10416 = net.minecraft.client.data.models.model.package-info;
            CameraRenderStateUtil cameraRenderStateUtil10 = cameraRenderStateUtil3;
            Window class_10417 = net.minecraft.client.data.models.model.package-info;
            VanillaAdventureAdvancements = new Vec2(((Vector3f)cameraRenderStateUtil9).x / (float)AbstractTextAreaWidget.method_4495(), ((float)class_10416.method_4506() - ((Vector3f)cameraRenderStateUtil10).y) / (float)class_10417.method_4495());
            if (Setting.isEnabled_2550()) break block1;
            String[] stringArray2 = new String[1];
            ResourceIdentifierData.setStringArray_7(stringArray2);
        }
        return VanillaAdventureAdvancements;
    }

    private void doclass_4588_3(VertexConsumer class_45882, PoseStack.class_4665 object, float f, float f2, float f3, float f4, float f5, float f6, int n, float f7) {
        long l = longValue ^ 0x63762CB2A66CL;
        CameraRenderStateUtil cameraRenderStateUtil = cameraRenderStateUtil2;
        CameraRenderStateUtil cameraRenderStateUtil2 = object;
        object = cameraRenderStateUtil;
        Vector3f vector3f = new Vector3f(f4 - f, f5 - f2, f6 - f3);
        Vector3f vector3f2 = vector3f.normalize();
        float f8 = f3;
        float f9 = f2;
        float f10 = f;
        CameraRenderStateUtil cameraRenderStateUtil3 = cameraRenderStateUtil2;
        VertexConsumer class_45883 = class_45882;
        int n2 = n;
        VertexConsumer class_45884 = class_45883.method_56824((PoseStack.class_4665)cameraRenderStateUtil3, f10, f9, f8);
        Vector3f vector3f3 = vector3f2;
        CameraRenderStateUtil cameraRenderStateUtil4 = cameraRenderStateUtil2;
        VertexConsumer class_45885 = class_45884.method_39415(n2);
        float f11 = f7;
        VertexConsumer class_45886 = class_45885.method_61959((PoseStack.class_4665)cameraRenderStateUtil4, vector3f3);
        class_45886.method_75298(f11);
        float f12 = f6;
        float f13 = f5;
        float f14 = f4;
        CameraRenderStateUtil cameraRenderStateUtil5 = cameraRenderStateUtil2;
        VertexConsumer class_45887 = class_45882;
        int n3 = n;
        VertexConsumer class_45888 = class_45887.method_56824((PoseStack.class_4665)cameraRenderStateUtil5, f14, f13, f12);
        Vector3f vector3f4 = vector3f2;
        CameraRenderStateUtil cameraRenderStateUtil6 = cameraRenderStateUtil2;
        VertexConsumer class_45889 = class_45888.method_39415(n3);
        float f15 = f7;
        VertexConsumer class_458810 = class_45889.method_61959((PoseStack.class_4665)cameraRenderStateUtil6, vector3f4);
        class_458810.method_75298(f15);
    }

    private RenderType getclass_1921_3() {
        long l = longValue ^ 0x64B431A35279L;
        CameraRenderStateUtil cameraRenderStateUtil = this;
        if (cameraRenderStateUtil.boolValue) {
            return CONST_931;
        }
        return RenderType;
    }

    @Override
    public void end() {
        long l = longValue ^ 0x2CE80EB08983L;
        String[] stringArray = ResourceIdentifierData.getStringArray_7();
        CameraRenderStateUtil cameraRenderStateUtil = this;
        if (stringArray == null) {
            CameraRenderStateUtil cameraRenderStateUtil2 = cameraRenderStateUtil;
            if (!cameraRenderStateUtil2.boolValue_1) {
                long cfr_ignored_0 = 0x6DA1193AB7FBAD25L ^ l;
                String string = "\u001bh!'7r<k1n;`";
                throw new IllegalStateException("Not building");
            }
            cameraRenderStateUtil = this;
        }
        CameraRenderStateUtil cameraRenderStateUtil3 = this;
        MultiBufferSource.class_4598 class_45982 = cameraRenderStateUtil3.class_4597class_4598;
        class_45982.method_22993();
        int n = 3 >> 2;
        CameraRenderStateUtil cameraRenderStateUtil4 = cameraRenderStateUtil3;
        cameraRenderStateUtil4.boolValue_1 = n;
        Object var27_9 = null;
        CameraRenderStateUtil cameraRenderStateUtil5 = this;
        cameraRenderStateUtil5.PoseStack = var27_9;
        Object var31_11 = null;
        CameraRenderStateUtil cameraRenderStateUtil6 = cameraRenderStateUtil5;
        cameraRenderStateUtil6.class_4597class_4598 = var31_11;
        int n2 = 2 & 5;
        CameraRenderStateUtil cameraRenderStateUtil7 = cameraRenderStateUtil;
        cameraRenderStateUtil7.boolValue = n2;
    }

    @Override
    public void drawQuad(double d, double d2, double d3, int n, double d4, double d5, double d6, int n2, double d7, double d8, double d9, int n3, double d10, double d11, double d12, int n4) {
        CameraRenderStateUtil cameraRenderStateUtil;
        long l = longValue ^ 0x4E420036805EL;
        CameraRenderStateUtil cameraRenderStateUtil2 = cameraRenderStateUtil = cameraRenderStateUtil5;
        CameraRenderStateUtil cameraRenderStateUtil3 = cameraRenderStateUtil;
        RenderType class_19212 = cameraRenderStateUtil3.getclass_1921();
        MultiBufferSource.class_4598 class_45982 = cameraRenderStateUtil2.class_4597class_4598;
        VertexConsumer class_45882 = class_45982.method_73477(class_19212);
        CameraRenderStateUtil cameraRenderStateUtil4 = cameraRenderStateUtil2;
        PoseStack class_45872 = cameraRenderStateUtil4.PoseStack;
        CameraRenderStateUtil cameraRenderStateUtil5 = class_45872.method_23760();
        CameraRenderStateUtil cameraRenderStateUtil6 = cameraRenderStateUtil;
        CameraRenderState class_120752 = cameraRenderStateUtil6.CameraRenderState;
        Vec3 VanillaChestLoot = class_120752.pos;
        CameraRenderStateUtil cameraRenderStateUtil7 = cameraRenderStateUtil;
        CameraRenderState class_120753 = cameraRenderStateUtil7.CameraRenderState;
        Vec3 PlayerWallHeadBlock = class_120753.pos;
        CameraRenderStateUtil cameraRenderStateUtil8 = cameraRenderStateUtil;
        CameraRenderState class_120754 = cameraRenderStateUtil8.CameraRenderState;
        Vec3 VanillaEntityLoot = class_120754.pos;
        CameraRenderStateUtil cameraRenderStateUtil9 = cameraRenderStateUtil;
        CameraRenderState class_120755 = cameraRenderStateUtil9.CameraRenderState;
        Vec3 PlayerHeadBlock = class_120755.pos;
        CameraRenderStateUtil cameraRenderStateUtil10 = cameraRenderStateUtil;
        CameraRenderState class_120756 = cameraRenderStateUtil10.CameraRenderState;
        Vec3 PoweredBlock = class_120756.pos;
        CameraRenderStateUtil cameraRenderStateUtil11 = cameraRenderStateUtil;
        CameraRenderState class_120757 = cameraRenderStateUtil11.CameraRenderState;
        Vec3 VanillaFishingLoot = class_120757.pos;
        CameraRenderStateUtil cameraRenderStateUtil12 = cameraRenderStateUtil;
        CameraRenderState class_120758 = cameraRenderStateUtil12.CameraRenderState;
        Vec3 LootTableProvider = class_120758.pos;
        CameraRenderStateUtil cameraRenderStateUtil13 = cameraRenderStateUtil;
        CameraRenderState class_120759 = cameraRenderStateUtil13.CameraRenderState;
        Vec3 PotatoBlock = class_120759.pos;
        CameraRenderStateUtil cameraRenderStateUtil14 = cameraRenderStateUtil;
        CameraRenderState class_1207510 = cameraRenderStateUtil14.CameraRenderState;
        Vec3 class_24310 = class_1207510.pos;
        CameraRenderStateUtil cameraRenderStateUtil15 = cameraRenderStateUtil;
        CameraRenderState class_1207511 = cameraRenderStateUtil15.CameraRenderState;
        Vec3 class_24311 = class_1207511.pos;
        CameraRenderStateUtil cameraRenderStateUtil16 = cameraRenderStateUtil;
        CameraRenderState class_1207512 = cameraRenderStateUtil16.CameraRenderState;
        Vec3 class_24312 = class_1207512.pos;
        CameraRenderStateUtil cameraRenderStateUtil17 = cameraRenderStateUtil;
        CameraRenderState class_1207513 = cameraRenderStateUtil17.CameraRenderState;
        Vec3 class_24313 = class_1207513.pos;
        int n5 = n4;
        double d13 = d12 - class_24313.method_10215();
        double d14 = d11 - class_24312.method_10214();
        double d15 = d10 - class_24311.method_10216();
        int n6 = n3;
        double d16 = d9 - class_24310.method_10215();
        double d17 = d8 - PotatoBlock.method_10214();
        double d18 = d7 - LootTableProvider.method_10216();
        int n7 = n2;
        double d19 = d6 - VanillaFishingLoot.method_10215();
        double d20 = d5 - PoweredBlock.method_10214();
        double d21 = d4 - PlayerHeadBlock.method_10216();
        int n8 = n;
        double d22 = d3 - VanillaEntityLoot.method_10215();
        double d23 = d2 - PlayerWallHeadBlock.method_10214();
        double d24 = d - VanillaChestLoot.method_10216();
        CameraRenderStateUtil cameraRenderStateUtil18 = cameraRenderStateUtil5;
        VertexConsumer class_45883 = class_45882;
        CameraRenderStateUtil cameraRenderStateUtil19 = cameraRenderStateUtil3;
        cameraRenderStateUtil19.doclass_4588_2(class_45883, (PoseStack.class_4665)cameraRenderStateUtil18, d24, d23, d22, n8, d21, d20, d19, n7, d18, d17, d16, n6, d15, d14, d13, n5);
    }

    @Override
    public void drawShape(VoxelShape object, double d7, double d8, double d9, boolean bl, boolean bl2, float f, int n, int n2) {
        Object object2;
        String[] stringArray;
        block9: {
            boolean bl3;
            CameraRenderStateUtil cameraRenderStateUtil;
            block8: {
                long l = longValue ^ 0x1202914F5FECL;
                stringArray = ResourceIdentifierData.getStringArray_7();
                CameraRenderStateUtil cameraRenderStateUtil2 = cameraRenderStateUtil;
                cameraRenderStateUtil = object;
                object = cameraRenderStateUtil2;
                CameraRenderStateUtil cameraRenderStateUtil3 = cameraRenderStateUtil;
                bl3 = ((VoxelShape)cameraRenderStateUtil3).method_1110();
                if (stringArray != null) break block8;
                if (bl3) {
                    return;
                }
                object2 = object;
                if (stringArray != null) break block9;
                Object object3 = object2;
                CameraRenderStateUtil cameraRenderStateUtil4 = cameraRenderStateUtil;
                double d10 = d9;
                double d11 = d8;
                double d12 = d7;
                AABB InfestedBlock = ((VoxelShape)cameraRenderStateUtil4).method_1107();
                AABB WritableRegistry = InfestedBlock.method_989(d12, d11, d10);
                Frustum class_46042 = ((CameraRenderStateUtil)object3).Frustum;
                bl3 = class_46042.method_23093(WritableRegistry);
            }
            if (!bl3) {
                return;
            }
            Object object4 = object;
            CameraRenderState class_120752 = ((CameraRenderStateUtil)object4).CameraRenderState;
            Vec3 VanillaChestLoot = class_120752.pos;
            Object object5 = object;
            CameraRenderState class_120753 = ((CameraRenderStateUtil)object5).CameraRenderState;
            Vec3 PlayerWallHeadBlock = class_120753.pos;
            Object object6 = object;
            CameraRenderState class_120754 = ((CameraRenderStateUtil)object6).CameraRenderState;
            Vec3 VanillaEntityLoot = class_120754.pos;
            double d13 = d9 - VanillaEntityLoot.method_10215();
            double d14 = d8 - PlayerWallHeadBlock.method_10214();
            double d15 = d7 - VanillaChestLoot.method_10216();
            CameraRenderStateUtil cameraRenderStateUtil5 = cameraRenderStateUtil;
            cameraRenderStateUtil = ((VoxelShape)cameraRenderStateUtil5).method_1096(d15, d14, d13);
            object2 = object;
        }
        Object object7 = object2;
        PoseStack class_45872 = ((CameraRenderStateUtil)object7).PoseStack;
        PoseStack.class_4665 class_46652 = class_45872.method_23760();
        boolean bl4 = bl;
        if (stringArray == null) {
            if (bl4) {
                Object object8 = object;
                Object object9 = object;
                RenderType class_19212 = ((CameraRenderStateUtil)object9).getclass_1921_3();
                MultiBufferSource.class_4598 class_45982 = ((CameraRenderStateUtil)object8).class_4597class_4598;
                VertexConsumer class_45882 = class_45982.method_73477(class_19212);
                Shapes.class_260 ClientGamePacketListener = (d, d2, d3, d4, d5, d6) -> {
                    long l = longValue ^ 0x1D1F77F47986L;
                    int n2 = n;
                    CameraRenderStateUtil cameraRenderStateUtil = this;
                    float f = (float)(d4 - d);
                    float f2 = (float)(d5 - d2);
                    float f3 = (float)(d6 - d3);
                    int n3 = n2;
                    double d7 = f3;
                    double d8 = f2;
                    double d9 = f;
                    double d10 = (float)d3;
                    double d11 = (float)d2;
                    double d12 = (float)d;
                    PoseStack.class_4665 class_46653 = class_46652;
                    VertexConsumer class_45883 = class_45882;
                    CameraRenderStateUtil cameraRenderStateUtil2 = cameraRenderStateUtil;
                    cameraRenderStateUtil2.doclass_4588_5(class_45883, class_46653, d12, d11, d10, d9, d8, d7, n3);
                };
                CameraRenderStateUtil cameraRenderStateUtil = cameraRenderStateUtil;
                ((VoxelShape)cameraRenderStateUtil).method_1089(ClientGamePacketListener);
            }
            bl4 = bl2;
        }
        if (bl4) {
            Object object10 = object;
            Object object11 = object;
            RenderType class_19213 = ((CameraRenderStateUtil)object11).getclass_1921_2();
            MultiBufferSource.class_4598 class_45983 = ((CameraRenderStateUtil)object10).class_4597class_4598;
            VertexConsumer class_45883 = class_45983.method_73477(class_19213);
            Shapes.class_260 DaylightDetectorBlockEntity = (d, d2, d3, d4, d5, d6) -> {
                long l = longValue ^ 0x5758084306A6L;
                float f2 = f;
                CameraRenderStateUtil cameraRenderStateUtil = this;
                float f3 = f2;
                int n2 = n2;
                float f4 = (float)d6;
                float f5 = (float)d5;
                float f6 = (float)d4;
                float f7 = (float)d3;
                float f8 = (float)d2;
                float f9 = (float)d;
                PoseStack.class_4665 class_46653 = class_46652;
                VertexConsumer class_45883 = class_45883;
                CameraRenderStateUtil cameraRenderStateUtil2 = cameraRenderStateUtil;
                cameraRenderStateUtil2.doclass_4588_3(class_45883, class_46653, f9, f8, f7, f6, f5, f4, n2, f3);
            };
            CameraRenderStateUtil cameraRenderStateUtil = cameraRenderStateUtil;
            ((VoxelShape)cameraRenderStateUtil).method_1104(DaylightDetectorBlockEntity);
        }
    }

    private void doclass_4588_4(VertexConsumer class_45882, PoseStack.class_4665 object, float f, float f2, float f3, int n, float f4, float f5, float f6, int n2, float f7, float f8, float f9, int n3, float f10, float f11, float f12, int n4) {
        long l = longValue ^ 0x2F0F292B450AL;
        CameraRenderStateUtil cameraRenderStateUtil = cameraRenderStateUtil2;
        CameraRenderStateUtil cameraRenderStateUtil2 = object;
        object = cameraRenderStateUtil;
        float f13 = f3;
        float f14 = f2;
        float f15 = f;
        CameraRenderStateUtil cameraRenderStateUtil3 = cameraRenderStateUtil2;
        VertexConsumer class_45883 = class_45882;
        int n5 = n;
        VertexConsumer class_45884 = class_45883.method_56824((PoseStack.class_4665)cameraRenderStateUtil3, f15, f14, f13);
        class_45884.method_39415(n5);
        float f16 = f6;
        float f17 = f5;
        float f18 = f4;
        CameraRenderStateUtil cameraRenderStateUtil4 = cameraRenderStateUtil2;
        VertexConsumer class_45885 = class_45882;
        int n6 = n2;
        VertexConsumer class_45886 = class_45885.method_56824((PoseStack.class_4665)cameraRenderStateUtil4, f18, f17, f16);
        class_45886.method_39415(n6);
        float f19 = f9;
        float f20 = f8;
        float f21 = f7;
        CameraRenderStateUtil cameraRenderStateUtil5 = cameraRenderStateUtil2;
        VertexConsumer class_45887 = class_45882;
        int n7 = n3;
        VertexConsumer class_45888 = class_45887.method_56824((PoseStack.class_4665)cameraRenderStateUtil5, f21, f20, f19);
        class_45888.method_39415(n7);
        float f22 = f12;
        float f23 = f11;
        float f24 = f10;
        CameraRenderStateUtil cameraRenderStateUtil6 = cameraRenderStateUtil2;
        VertexConsumer class_45889 = class_45882;
        int n8 = n4;
        VertexConsumer class_458810 = class_45889.method_56824((PoseStack.class_4665)cameraRenderStateUtil6, f24, f23, f22);
        class_458810.method_39415(n8);
    }

    private void doclass_4588_5(VertexConsumer class_45882, PoseStack.class_4665 class_46652, double d, double d2, double d3, double d4, double d5, double d6, int n) {
        long l = longValue ^ 0x4AEC4C3A6CE5L;
        int n2 = n;
        CameraRenderStateUtil cameraRenderStateUtil = this;
        float f = (float)d;
        float f2 = (float)d2;
        float f3 = (float)d3;
        float f4 = (float)((double)f + d4);
        float f5 = (float)((double)f2 + d5);
        float f6 = (float)((double)f3 + d6);
        int n3 = n2;
        float f7 = f6;
        float f8 = f2;
        float f9 = f4;
        int n4 = n2;
        float f10 = f6;
        float f11 = f5;
        float f12 = f4;
        int n5 = n2;
        float f13 = f3;
        float f14 = f5;
        float f15 = f4;
        int n6 = n2;
        float f16 = f3;
        float f17 = f2;
        float f18 = f4;
        PoseStack.class_4665 class_46653 = class_46652;
        VertexConsumer class_45883 = class_45882;
        CameraRenderStateUtil cameraRenderStateUtil2 = cameraRenderStateUtil;
        cameraRenderStateUtil2.doclass_4588_4(class_45883, class_46653, f18, f17, f16, n6, f15, f14, f13, n5, f12, f11, f10, n4, f9, f8, f7, n3);
        int n7 = n2;
        float f19 = f3;
        float f20 = f5;
        float f21 = f;
        int n8 = n2;
        float f22 = f6;
        float f23 = f5;
        float f24 = f;
        int n9 = n2;
        float f25 = f6;
        float f26 = f2;
        float f27 = f;
        int n10 = n2;
        float f28 = f3;
        float f29 = f2;
        float f30 = f;
        PoseStack.class_4665 class_46654 = class_46652;
        VertexConsumer class_45884 = class_45882;
        CameraRenderStateUtil cameraRenderStateUtil3 = cameraRenderStateUtil2;
        cameraRenderStateUtil3.doclass_4588_4(class_45884, class_46654, f30, f29, f28, n10, f27, f26, f25, n9, f24, f23, f22, n8, f21, f20, f19, n7);
        int n11 = n2;
        float f31 = f3;
        float f32 = f2;
        float f33 = f4;
        int n12 = n2;
        float f34 = f3;
        float f35 = f5;
        float f36 = f4;
        int n13 = n2;
        float f37 = f3;
        float f38 = f5;
        float f39 = f;
        int n14 = n2;
        float f40 = f3;
        float f41 = f2;
        float f42 = f;
        PoseStack.class_4665 class_46655 = class_46652;
        VertexConsumer class_45885 = class_45882;
        CameraRenderStateUtil cameraRenderStateUtil4 = cameraRenderStateUtil;
        cameraRenderStateUtil4.doclass_4588_4(class_45885, class_46655, f42, f41, f40, n14, f39, f38, f37, n13, f36, f35, f34, n12, f33, f32, f31, n11);
        int n15 = n2;
        float f43 = f6;
        float f44 = f2;
        float f45 = f;
        int n16 = n2;
        float f46 = f6;
        float f47 = f5;
        float f48 = f;
        int n17 = n2;
        float f49 = f6;
        float f50 = f5;
        float f51 = f4;
        int n18 = n2;
        float f52 = f6;
        float f53 = f2;
        float f54 = f4;
        PoseStack.class_4665 class_46656 = class_46655;
        VertexConsumer class_45886 = class_45882;
        CameraRenderStateUtil cameraRenderStateUtil5 = cameraRenderStateUtil;
        cameraRenderStateUtil5.doclass_4588_4(class_45886, class_46656, f54, f53, f52, n18, f51, f50, f49, n17, f48, f47, f46, n16, f45, f44, f43, n15);
        int n19 = n2;
        float f55 = f3;
        float f56 = f5;
        float f57 = f4;
        int n20 = n2;
        float f58 = f6;
        float f59 = f5;
        float f60 = f4;
        int n21 = n2;
        float f61 = f6;
        float f62 = f5;
        float f63 = f;
        int n22 = n2;
        float f64 = f3;
        float f65 = f5;
        float f66 = f;
        PoseStack.class_4665 class_46657 = class_46652;
        VertexConsumer class_45887 = class_45886;
        CameraRenderStateUtil cameraRenderStateUtil6 = cameraRenderStateUtil;
        cameraRenderStateUtil6.doclass_4588_4(class_45887, class_46657, f66, f65, f64, n22, f63, f62, f61, n21, f60, f59, f58, n20, f57, f56, f55, n19);
        int n23 = n2;
        float f67 = f6;
        float f68 = f2;
        float f69 = f;
        int n24 = n2;
        float f70 = f6;
        float f71 = f2;
        float f72 = f4;
        int n25 = n2;
        float f73 = f3;
        float f74 = f2;
        float f75 = f4;
        int n26 = n2;
        float f76 = f3;
        float f77 = f2;
        float f78 = f;
        PoseStack.class_4665 class_46658 = class_46652;
        VertexConsumer class_45888 = class_45882;
        CameraRenderStateUtil cameraRenderStateUtil7 = cameraRenderStateUtil6;
        cameraRenderStateUtil7.doclass_4588_4(class_45888, class_46658, f78, f77, f76, n26, f75, f74, f73, n25, f72, f71, f70, n24, f69, f68, f67, n23);
    }

    @Override
    public void drawBox(double d, double d2, double d3, double d4, double d5, double d6, boolean bl, boolean bl2, float f, int n, int n2) {
        block4: {
            long l = longValue ^ 0x18527802D041L;
            CameraRenderStateUtil cameraRenderStateUtil = cameraRenderStateUtil2;
            CameraRenderStateUtil cameraRenderStateUtil2 = new AABB(d, d2, d3, d + d4, d2 + d5, d3 + d6);
            String[] stringArray = ResourceIdentifierData.getStringArray_7();
            CameraRenderStateUtil cameraRenderStateUtil3 = cameraRenderStateUtil;
            if (stringArray == null) {
                CameraRenderStateUtil cameraRenderStateUtil4 = cameraRenderStateUtil3;
                Frustum class_46042 = cameraRenderStateUtil4.Frustum;
                CameraRenderStateUtil cameraRenderStateUtil5 = cameraRenderStateUtil2;
                if (!class_46042.method_23093((AABB)cameraRenderStateUtil5)) {
                    return;
                }
                cameraRenderStateUtil3 = cameraRenderStateUtil;
            }
            CameraRenderStateUtil cameraRenderStateUtil6 = cameraRenderStateUtil3;
            PoseStack class_45872 = cameraRenderStateUtil6.PoseStack;
            cameraRenderStateUtil2 = class_45872.method_23760();
            CameraRenderStateUtil cameraRenderStateUtil7 = cameraRenderStateUtil;
            CameraRenderState class_120752 = cameraRenderStateUtil7.CameraRenderState;
            Vec3 VanillaChestLoot = class_120752.pos;
            d -= VanillaChestLoot.method_10216();
            CameraRenderStateUtil cameraRenderStateUtil8 = cameraRenderStateUtil;
            CameraRenderState class_120753 = cameraRenderStateUtil8.CameraRenderState;
            Vec3 PlayerWallHeadBlock = class_120753.pos;
            d2 -= PlayerWallHeadBlock.method_10214();
            CameraRenderStateUtil cameraRenderStateUtil9 = cameraRenderStateUtil;
            CameraRenderState class_120754 = cameraRenderStateUtil9.CameraRenderState;
            Vec3 VanillaEntityLoot = class_120754.pos;
            d3 -= VanillaEntityLoot.method_10215();
            boolean bl3 = bl;
            if (stringArray == null) {
                if (bl3) {
                    CameraRenderStateUtil cameraRenderStateUtil10 = cameraRenderStateUtil;
                    CameraRenderStateUtil cameraRenderStateUtil11 = cameraRenderStateUtil;
                    RenderType class_19212 = cameraRenderStateUtil11.getclass_1921_3();
                    MultiBufferSource.class_4598 class_45982 = cameraRenderStateUtil10.class_4597class_4598;
                    int n3 = n;
                    double d7 = d6;
                    double d8 = d5;
                    double d9 = d4;
                    double d10 = d3;
                    double d11 = d2;
                    double d12 = d;
                    CameraRenderStateUtil cameraRenderStateUtil12 = cameraRenderStateUtil2;
                    VertexConsumer class_45882 = class_45982.method_73477(class_19212);
                    CameraRenderStateUtil cameraRenderStateUtil13 = cameraRenderStateUtil11;
                    cameraRenderStateUtil13.doclass_4588_5(class_45882, (PoseStack.class_4665)cameraRenderStateUtil12, d12, d11, d10, d9, d8, d7, n3);
                }
                bl3 = bl2;
            }
            if (!bl3) break block4;
            CameraRenderStateUtil cameraRenderStateUtil14 = cameraRenderStateUtil;
            CameraRenderStateUtil cameraRenderStateUtil15 = cameraRenderStateUtil;
            RenderType class_19213 = cameraRenderStateUtil15.getclass_1921_2();
            MultiBufferSource.class_4598 class_45983 = cameraRenderStateUtil14.class_4597class_4598;
            int n4 = n2;
            float f2 = f;
            double d13 = d6;
            double d14 = d5;
            double d15 = d4;
            double d16 = d3;
            double d17 = d2;
            double d18 = d;
            CameraRenderStateUtil cameraRenderStateUtil16 = cameraRenderStateUtil2;
            VertexConsumer class_45883 = class_45983.method_73477(class_19213);
            CameraRenderStateUtil cameraRenderStateUtil17 = cameraRenderStateUtil15;
            cameraRenderStateUtil17.doclass_4588_6(class_45883, (PoseStack.class_4665)cameraRenderStateUtil16, d18, d17, d16, d15, d14, d13, f2, n4);
        }
    }

    private void doclass_4588_6(VertexConsumer class_45882, PoseStack.class_4665 class_46652, double d, double d2, double d3, double d4, double d5, double d6, float f, int n) {
        long l = longValue ^ 0xDF2CEA6500FL;
        int n2 = n;
        CameraRenderStateUtil cameraRenderStateUtil = this;
        float f2 = f;
        int n3 = n2;
        float f3 = (float)d3;
        float f4 = (float)d2;
        float f5 = (float)(d + d4);
        float f6 = (float)d3;
        float f7 = (float)d2;
        float f8 = (float)d;
        PoseStack.class_4665 class_46653 = class_46652;
        VertexConsumer class_45883 = class_45882;
        CameraRenderStateUtil cameraRenderStateUtil2 = cameraRenderStateUtil;
        cameraRenderStateUtil2.doclass_4588_3(class_45883, class_46653, f8, f7, f6, f5, f4, f3, n3, f2);
        float f9 = f;
        int n4 = n2;
        float f10 = (float)(d3 + d6);
        float f11 = (float)d2;
        float f12 = (float)(d + d4);
        float f13 = (float)d3;
        float f14 = (float)d2;
        float f15 = (float)(d + d4);
        PoseStack.class_4665 class_46654 = class_46653;
        VertexConsumer class_45884 = class_45882;
        CameraRenderStateUtil cameraRenderStateUtil3 = cameraRenderStateUtil;
        cameraRenderStateUtil3.doclass_4588_3(class_45884, class_46654, f15, f14, f13, f12, f11, f10, n4, f9);
        float f16 = f;
        int n5 = n2;
        float f17 = (float)(d3 + d6);
        float f18 = (float)d2;
        float f19 = (float)d;
        float f20 = (float)(d3 + d6);
        float f21 = (float)d2;
        float f22 = (float)(d + d4);
        PoseStack.class_4665 class_46655 = class_46652;
        VertexConsumer class_45885 = class_45884;
        CameraRenderStateUtil cameraRenderStateUtil4 = cameraRenderStateUtil;
        cameraRenderStateUtil4.doclass_4588_3(class_45885, class_46655, f22, f21, f20, f19, f18, f17, n5, f16);
        float f23 = f;
        int n6 = n2;
        float f24 = (float)d3;
        float f25 = (float)d2;
        float f26 = (float)d;
        float f27 = (float)(d3 + d6);
        float f28 = (float)d2;
        float f29 = (float)d;
        PoseStack.class_4665 class_46656 = class_46652;
        VertexConsumer class_45886 = class_45882;
        CameraRenderStateUtil cameraRenderStateUtil5 = cameraRenderStateUtil4;
        cameraRenderStateUtil5.doclass_4588_3(class_45886, class_46656, f29, f28, f27, f26, f25, f24, n6, f23);
        float f30 = f;
        int n7 = n2;
        float f31 = (float)d3;
        float f32 = (float)(d2 + d5);
        float f33 = (float)(d + d4);
        float f34 = (float)d3;
        float f35 = (float)(d2 + d5);
        float f36 = (float)d;
        PoseStack.class_4665 class_46657 = class_46652;
        VertexConsumer class_45887 = class_45882;
        CameraRenderStateUtil cameraRenderStateUtil6 = cameraRenderStateUtil;
        cameraRenderStateUtil6.doclass_4588_3(class_45887, class_46657, f36, f35, f34, f33, f32, f31, n7, f30);
        float f37 = f;
        int n8 = n2;
        float f38 = (float)(d3 + d6);
        float f39 = (float)(d2 + d5);
        float f40 = (float)(d + d4);
        float f41 = (float)d3;
        float f42 = (float)(d2 + d5);
        float f43 = (float)(d + d4);
        PoseStack.class_4665 class_46658 = class_46657;
        VertexConsumer class_45888 = class_45882;
        CameraRenderStateUtil cameraRenderStateUtil7 = cameraRenderStateUtil;
        cameraRenderStateUtil7.doclass_4588_3(class_45888, class_46658, f43, f42, f41, f40, f39, f38, n8, f37);
        float f44 = f;
        int n9 = n2;
        float f45 = (float)(d3 + d6);
        float f46 = (float)(d2 + d5);
        float f47 = (float)d;
        float f48 = (float)(d3 + d6);
        float f49 = (float)(d2 + d5);
        float f50 = (float)(d + d4);
        PoseStack.class_4665 class_46659 = class_46652;
        VertexConsumer class_45889 = class_45888;
        CameraRenderStateUtil cameraRenderStateUtil8 = cameraRenderStateUtil;
        cameraRenderStateUtil8.doclass_4588_3(class_45889, class_46659, f50, f49, f48, f47, f46, f45, n9, f44);
        float f51 = f;
        int n10 = n2;
        float f52 = (float)d3;
        float f53 = (float)(d2 + d5);
        float f54 = (float)d;
        float f55 = (float)(d3 + d6);
        float f56 = (float)(d2 + d5);
        float f57 = (float)d;
        PoseStack.class_4665 class_466510 = class_46652;
        VertexConsumer class_458810 = class_45882;
        CameraRenderStateUtil cameraRenderStateUtil9 = cameraRenderStateUtil8;
        cameraRenderStateUtil9.doclass_4588_3(class_458810, class_466510, f57, f56, f55, f54, f53, f52, n10, f51);
        float f58 = f;
        int n11 = n2;
        float f59 = (float)d3;
        float f60 = (float)(d2 + d5);
        float f61 = (float)d;
        float f62 = (float)d3;
        float f63 = (float)d2;
        float f64 = (float)d;
        PoseStack.class_4665 class_466511 = class_46652;
        VertexConsumer class_458811 = class_45882;
        CameraRenderStateUtil cameraRenderStateUtil10 = cameraRenderStateUtil;
        cameraRenderStateUtil10.doclass_4588_3(class_458811, class_466511, f64, f63, f62, f61, f60, f59, n11, f58);
        float f65 = f;
        int n12 = n2;
        float f66 = (float)d3;
        float f67 = (float)(d2 + d5);
        float f68 = (float)(d + d4);
        float f69 = (float)d3;
        float f70 = (float)d2;
        float f71 = (float)(d + d4);
        PoseStack.class_4665 class_466512 = class_466511;
        VertexConsumer class_458812 = class_45882;
        CameraRenderStateUtil cameraRenderStateUtil11 = cameraRenderStateUtil;
        cameraRenderStateUtil11.doclass_4588_3(class_458812, class_466512, f71, f70, f69, f68, f67, f66, n12, f65);
        float f72 = f;
        int n13 = n2;
        float f73 = (float)(d3 + d6);
        float f74 = (float)(d2 + d5);
        float f75 = (float)(d + d4);
        float f76 = (float)(d3 + d6);
        float f77 = (float)d2;
        float f78 = (float)(d + d4);
        PoseStack.class_4665 class_466513 = class_46652;
        VertexConsumer class_458813 = class_458812;
        CameraRenderStateUtil cameraRenderStateUtil12 = cameraRenderStateUtil;
        cameraRenderStateUtil12.doclass_4588_3(class_458813, class_466513, f78, f77, f76, f75, f74, f73, n13, f72);
        float f79 = f;
        int n14 = n2;
        float f80 = (float)(d3 + d6);
        float f81 = (float)(d2 + d5);
        float f82 = (float)d;
        float f83 = (float)(d3 + d6);
        float f84 = (float)d2;
        float f85 = (float)d;
        PoseStack.class_4665 class_466514 = class_46652;
        VertexConsumer class_458814 = class_45882;
        CameraRenderStateUtil cameraRenderStateUtil13 = cameraRenderStateUtil12;
        cameraRenderStateUtil13.doclass_4588_3(class_458814, class_466514, f85, f84, f83, f82, f81, f80, n14, f79);
    }

    @Override
    public boolean isBuilding() {
        long l = longValue ^ 0x445DDA748373L;
        CameraRenderStateUtil cameraRenderStateUtil = this;
        return cameraRenderStateUtil.boolValue_1;
    }

    private static IllegalStateException calcIllegalStateException_1(IllegalStateException illegalStateException) {
        return illegalStateException;
    }

    private static String calcString_204(byte[] byArray) {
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

    private static String calcString_205(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x94A;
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
            CameraRenderStateUtil.listOfString_1[n2] = CameraRenderStateUtil.calcString_204(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_362(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CameraRenderStateUtil.calcString_205(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_384(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_340(long l, long l2) {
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
            case 0 -> 22;
            case 1 -> 44;
            case 2 -> 61;
            case 3 -> 58;
            case 4 -> 1;
            case 5 -> 51;
            case 6 -> 18;
            case 7 -> 35;
            case 8 -> 19;
            case 9 -> 62;
            case 10 -> 25;
            case 11 -> 3;
            case 12 -> 26;
            case 13 -> 34;
            case 14 -> 63;
            case 15 -> 49;
            case 16 -> 47;
            case 17 -> 15;
            case 18 -> 54;
            case 19 -> 21;
            case 20 -> 56;
            case 21 -> 53;
            case 22 -> 43;
            case 23 -> 39;
            case 24 -> 33;
            case 25 -> 0;
            case 26 -> 17;
            case 27 -> 36;
            case 28 -> 2;
            case 29 -> 10;
            case 30 -> 31;
            case 31 -> 55;
            case 32 -> 52;
            case 33 -> 38;
            case 34 -> 59;
            case 35 -> 41;
            case 36 -> 40;
            case 37 -> 48;
            case 38 -> 30;
            case 39 -> 16;
            case 40 -> 29;
            case 41 -> 6;
            case 42 -> 23;
            case 43 -> 7;
            case 44 -> 24;
            case 45 -> 28;
            case 46 -> 13;
            case 47 -> 14;
            case 48 -> 11;
            case 49 -> 20;
            case 50 -> 50;
            case 51 -> 37;
            case 52 -> 12;
            case 53 -> 8;
            case 54 -> 9;
            case 55 -> 45;
            case 56 -> 4;
            case 57 -> 46;
            case 58 -> 5;
            case 59 -> 42;
            case 60 -> 27;
            case 61 -> 32;
            case 62 -> 60;
            default -> 57;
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
        CameraRenderStateUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_326() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "/*N\u001eE@30LB_T#3\u0007S[\\%6]\u001e^X04\u0007BR[$=[\u001e\u03fc";
        objectArray[1] = "'\"\u0012]%1,-\u0003\u0012B1!&\u0003]g\u000e9\"\u0010YN%.&\u0014Hb2#";
        objectArray[2] = "\u001d\u0015>#YY\u001d\u0015)\u007fUV\u0007^)aUC\u0000/{4\u0006\u0001";
        objectArray[3] = Boolean.TYPE;
        CameraRenderStateUtil.listOfString_2[3] = "java/lang/Boolean";
        objectArray[4] = "Z|mP\u0011WZ|z\f\u001dX@7z\u0012\u001dMGF-KD\u0006";
        objectArray[5] = "9*\b\u001d;J9*\u001fA7E#a\u001f_7P$\u0010H\u0006n\u0014s,\u0010R%P\b{J\u0005c";
        objectArray[6] = Float.TYPE;
        CameraRenderStateUtil.listOfString_2[6] = "java/lang/Float";
        objectArray[7] = "}jTP6\u007f\u007ft\u001d(9sfwAM:";
        objectArray[8] = Integer.TYPE;
        CameraRenderStateUtil.listOfString_2[8] = "java/lang/Integer";
        objectArray[9] = "A)|\u000f1\u001f]3~S+\u000bM05B/\u0003K5o\u000f*\u0007^75S&\u0004J>i\u000f\u0013\u0003^>wH-\u000fc:u@$\u000f\\";
        objectArray[10] = "\u000f\u0014\u001a0D0\u0006\u001a\u0019y\u0007=\u0000\u001a\r{\u001a;B\u000b\u001enL3\u0005\u0015\u00120{:\u0002\u001f\u0012ly6\u001c\u001e\u001bwG:";
        objectArray[11] = "$\u0014B\u0016\n.8\u000e@J\u0010:(\r\u000b[\u0017).HFW\u00156*\bA\u0016;4&\u000bDV\u001c\u000e?\u000fIK";
        objectArray[12] = "r&K}K#y)Z26;j.S{";
        objectArray[13] = "][O\u0010F\u0000][XLJ\u000fG\u0010XRJ\u001a@a\n\f\u0019]\u0004";
        objectArray[14] = "6G:p\u0010\u001d6G-,\u001c\u0012,\f-2\u001c\u0007+}\u007flO@o\u0006-2\u001c\u0007+}\u007flO@`";
        objectArray[15] = "2X4\u0017\u0017\u001a2X#K\u001b\u0015(\u0013#U\u001b\u0000/bq\u000bHGi";
        objectArray[16] = "H5\u001cRL\u0005H5\u000b\u000e@\nR~\u000b\u0010@\u001fU\u000fYN\u0013X\u0010";
        objectArray[17] = "\u000b\u0002+}`\u001b\u0017\u0018)!z\u000f\u0007\u001bb0~\u0007\u0001\u001e8}{\u0003\u0014\u001cb\u012f";
        objectArray[18] = Void.TYPE;
        CameraRenderStateUtil.listOfString_2[18] = "java/lang/Void";
        objectArray[19] = ";!ZA\u001ba;!M\u001d\u0017n!jM\u0003\u0017{&\u001b\u001f_B9";
        objectArray[20] = "n[zR\u00043eTk\u001dg>pR";
        objectArray[21] = "yF=S[{{Xt+Twb[(IW";
        objectArray[22] = "\u0003\u000e6<?*\u0003\u000e!`3%\u0019E!~30\u001e4u'e";
        objectArray[23] = "1BUA\u0017\u00141BB\u001d\u001b\u001b+\tB\u0003\u001b\u000e,x\u0010^LHg";
        objectArray[24] = "\"\n o\u0002# \u0014i\f\t8?\u0011?u\u000e";
        objectArray[25] = "fu";
        objectArray[26] = "=\u001e\u0019o\u0000\u0016=\u001e\u000e3\f\u0019'U\u000e-\f\f $\\s]Hf";
        objectArray[27] = "\u0019'S\nN\u0000\u0019'DVB\u000f\u0003lDHB\u001a\u0004\u001d\u0015\u0010\u0010";
        objectArray[28] = "I8\\|+\u0003U\"^ 1\u0017E!\u001515\u001fC$O|0\u001bV&\u0015 <\u0018B/I|\u03c6";
        objectArray[29] = "n\u000f\u001b/\u001e\u0011\u001b/\u0010 \u000f^f7\u0003'\u0006\u0017\u000e";
        objectArray[30] = Double.TYPE;
        CameraRenderStateUtil.listOfString_2[30] = "java/lang/Double";
        objectArray[31] = "@9L+j`\\#NwptL \u0005fwgJeX`laF%L+Kp[?Bk\u007f";
        objectArray[32] = "\u000bug\bGT~Ul\u0007V\u001b\u0003M\u007f\u0000_Rk";
        objectArray[33] = "\fwE\u0007II\fwR[EF\u0016<REES\u0011M\u0002\u0018\u0014";
        objectArray[34] = "Hyi\u0007t\u001bTck[n\u000fD` Jj\u0007Bez\u0007g\u001eN%IEi\fFg}";
        objectArray[35] = "%c\u0000Jc_'}I)hD8x\u001fPoS";
        objectArray[36] = "Nv%VptNv2\n|{T=2\u0014|nSLcK.%";
        objectArray[37] = "\u0006R\u0017u\r\u001e\u0006R\u0000)\u0001\u0011\u001c\u0019\u00007\u0001\u0004\u001bhWmPC";
        objectArray[38] = "\u0004vx%NU\u0004voyBZ\u001e=ogBO\u0019L>8\u001b";
        objectArray[39] = "\u000e\u0007\u0001\u001950\u000e\u0007\u0016E9?\u0014L\u0016[9*\u0013=A\u0002anD\u0001\u0019V+*?V@\u000e`";
        objectArray[40] = "\u00038\u0005_i&\u00038\u0012\u0003e)\u0019s\u0012\u001de<\u001e\u0002ED<x";
        objectArray[41] = "d:W71Id:@k=F~q@u=Sy\u0000\u0011/i";
        objectArray[42] = "X\u001aBp\u000e\u0000X\u001aU,\u0002\u000fBQU2\u0002\u001aE \u0004kZMU\u0013W-\u00106\u0004I\u0006";
        objectArray[43] = " *Llpn\"4\u0005\u0013o`;=Y,sn!>";
        objectArray[44] = "XL\u0003bO\u001dSC\u0012-.\u0013XH\u0016w";
        objectArray[45] = "+k\u007fd$_~;k\u001e\u016e$-1yukF-+\u007fq\u0014";
        objectArray[46] = "-l\u0011l\u0007P<c\u0015vxH,|\u001ar\u0014z}<J$x\u0010:i\u0007o\u001c\u0015}:\u000b\u0015";
        objectArray[47] = "M(SX\u001ek\u0018xG\"e\u0010HaAXT(J/\u0005Y.+\u000e/V\u0013HyN.W\"\u0012s\u0018i_\u001e\u001f*\u001f(:\u001eMz\nt\u0006\u0013\u0014}K\u0011\u0006ADh\u0017-\u000b\u0018C)r,AKSj\u0016)\u0006\u0018_\u0010NrPZK,C+W\u001b.,\u0011{BG\u0012!H|\u0003\"\u0012s\u0018i_\u001e\u001f*\u001f(:\u001fUy\u000fk^\u001a\u0012*\u0003\u0011\u0006ADh\u0017-\u000b\u0018C)r-YHVuN \u0000O\u0017\u0010NrPZK,C+W\u001b.-\txGXJ(N+K\"\u0012s\u0018i_\u001e\u001f*\u001f(:\u001eMz\nt\u0006\u0013\u0014}K\u0011\u0006ADh\u0017-\u000b\u0018C)r,AKSj\u0016)\u0006\u0018_\u0010\u0019p@\u001cW}\u001bt[A.";
        objectArray[48] = "\u007f/\u0011>iL*\u007f\u0005D07>'B8h\t+y\u001cD'\u0006zjIz2X$\u0016";
        objectArray[49] = "ZWTb|>C\u0017\u0010e\u0006fN\u0017\u000bxjT\u0019PS.=\u0003Z\u0019W`~gL\f\u0000g\u00069\u001f\t\u0016d;~_ZP\u001f";
        objectArray[50] = "\u0012.\u0003\u0000kV\u00168X_\u0017\r\u0004=\u0000V{?PyQ\u000f\u0017\u000b\u0018\u007f\u0018Ci\u0012\u000b/\u00031t\u0019W9\u0012Om\n\u0007\"`RfV\u00113\u001eKu\u0006\nA\u001b^tY\u0015\u007f\u001fH/\u0006i";
        objectArray[51] = "\u0012\f]^\u001f6J\u001eC\t`n\u001e\b\\R\f\\JL\u0006\f]\u000b\u0010\u0005\u0002M\u0012u\t\u0016RV`";
        objectArray[52] = "e\u0002\u0010 WU0R\u0004Z\u0205.:\u0007\u0002g\u001fN=\u0006\u0010<";
        objectArray[53] = "\u00063\t553\u00037\u0007pN\u02248b\u001egt\"BmA|s";
        objectArray[54] = "\u007f@\b\u001eX={VSA$fiS\u000bHHT=\u0016S\u0010$zv\u0013\u0014W@lcD\u0013/";
        objectArray[55] = "}k\"P\u001a;(;6*\u0487@x\"0PPxzltQ*{>l'\u001bL)~m&*I1|*9TP\",1KI[~: 5PH.!R([\u001480,1HD#B1:\u0014R2<()DI@!#uRX>80%I*#3l3XT: <(*\u0016#(*.\u0016\u001bz/kK\u0017Q)?(/\u0012\u0016z3R KP~;?\"OK#B";
        objectArray[56] = " \u000bGw\nlu[S\r\u0240\u0017%BUw@/'\f\u0011v:,c\fB<\\~#\rC\r\u0006tuJK1\u000b-r\u000b.1Y}gW\u0012<\u0000z&2\u0012nPoz\u000e\u001f7W.\u001f\u000fUdGm{\n\u00127K\u0017#QDu_+.\bC4:+|XVh\u0006&%_\u0017\r\u0006tuJK1\u000b-r\u000b.0A~bHJ5\u0006-n2\u0012nPoz\u000e\u001f7W.\u001fYOw\u0004nr[KlY\u0017";
        objectArray[57] = "i\rX9;\\l\u0019\u0000.\u000b\u0230\u000b\u0017\u0018?zT6\u000e\u0003ya$";
        objectArray[58] = "ru#xL\u007f'%7\u0002\u01b8\u0004w<1x\u0006<uruy|?1r&3\u001amqs'\u0002\u001fus48|\u0006f#/Ja\r:5>4x\u001ej.L)sB|?20`\u0012gM/;<\u0004v36(l\u001f\u0004.=tz\u000ez7.$a|g<r2p\u0002~/\")\u0002A\u007f$10fD8w=Ji\u001d~s5'k\u0019e.L";
        objectArray[59] = "HH-P8<\u0010Z3\u0007GoH](W\u00108\u0012\ru;$p\u0017H>E=cGS";
        objectArray[60] = "m3\nQ|A8c\u001e+\u0472:ki\f@3Xks\nD";
        objectArray[61] = "ix`O\u00007<(t5\u01c9L6}r\bH,1|`S";
        objectArray[62] = "\u001a\u001fU\u0013\"a\u001a\u0005S\u0017]fN\u0000Z\u001f1T\u001cA\u000bDe\u0003\u0013\u0006[\u0000c2\u001f@\nH]2N\fPA9cQ\u0015Zxd`L\u0017E\u001adzJ\u0013:";
        objectArray[63] = "?\u0016oh[@jF{\u0012\u0386;y\u00139o\u0011\u0006`S}h";
        objectArray[64] = ".&>[S\u000f{v*!\u03dbt(|8J\u001c\u0016(f>N";
        objectArray[65] = "LJF>hE\u0019\u001aRD\u018e>J\u0010@/'\\J\nF+X";
        objectArray[66] = "z)gK]1~?<\u0014!jl:d\u001dMX8\u007f<F!s?,h\u0016A~k vzJn{x}\u0017Hj`%\u0004";
        objectArray[67] = "_}O \u001boQ{B3g9T\u007f\u001a10i\u000e#Neg=Z#\u0003!_3\\.\u0010";
        objectArray[68] = "XPC\u001fo{\r\u0000We\u0437\u0000\u0007UQX'`\u0000TC\u0003";
        objectArray[69] = "E}$\u0014wSShs\u0013\u000fRQsx\fc`\r?)klF\u0002wj\u0015uURl\u0018\b~\tD}f\u0011mY_\u000f{\u001a1ONqb\taT<vjWpOX`\u007f\u0000w7";
        objectArray[70] = "I\\\u0002/.\u000bZ\u0019\n5\u0013UI\t\u0003#D\u0005\u0013\\Xp\u0013CEU\r=+Q\u0018\b\u0016";
        objectArray[71] = "j~v}2\u00162lh*MEjksz\u001a\u00120;-\u0016.Z5~eh7Iee";
        objectArray[72] = ";rSV\u001e+)/\u000eMlv.c\u0002[\u0000Dz'X\u0002W\u0013~d\u000bA\u0016w{#XMl";
        objectArray[73] = "\u007f\u0012DV\"^{\u0004\u001f\t^\u0005i\u0001G\u000027=E\u0017V^\u001c:\u0017K\u000b>\u0011n\u001bUg5\u0001~C^\n7\u0005e\u001e'";
        objectArray[74] = "\u0017Q\u0017\u001f\"m\u001fU\u0015\u0017N\u03ces\tN\r3nNN\u000e^u\u0015";
        objectArray[75] = "6eK6 74+\u000f7ZjaiP+6X1+\u0000vf\u000f7i\u000e kie)\u000f!Z3o\u007fH)f>6x\tLflfmUpk5a,0p9etp\f}`b5\u0015\n<!uv-\bret\f";
        objectArray[76] = "E wQBN\u0010pc+\u04975@%|V\t\b\u0007e/\u0010";
        objectArray[77] = "y&\u0003m(vh)\u0007wWnx6\bs;\\)vY)W6n#\u0015n33)p\u0019\u0014";
        objectArray[78] = "FN3+\u0006F\u000f\u001aktjZvN .\u0012HGBf\u007fZvF\u0004;7TGJBj\u007fj";
        objectArray[79] = "\u00127\u00053`2\u00173\u000bv\u001b\u04bb,f\u0012a!#ViMz&";
        objectArray[80] = "r3L\u0000\u001d}#,U\n$|.\"\\\rHN|c\rP\u001b\u0019|;VP[csdMW$(3b\u0004SYt~$\fj";
        objectArray[81] = "\n\u0007)u\u00156\u0019B!o(h\nR(y\u007f8P\u0007s$(<W]1n\u0015{\u0017\u000ew";
        objectArray[82] = "{\u0015@)\tI.ETS\u02702}OF8FP}U@<";
        objectArray[83] = ")M\nI\u0015\u0011|\u001d\u001e3@j,H\u0001N^Wk\bR\b";
        objectArray[84] = "\u0018\u0006~K<u\u001d\u0002p\u000eG\u0567&Wi\u0019}d\\X6\u0002z";
        objectArray[85] = "]\u000fF[6=\b_R!j<\u000bIeFvF\u0001G\u0011Yt8\u0018TAB\u0006%\u0013\bWSx<\u0000XL!e7\\N]_|$\fU/Bwx\u001aDQ[d(\u00016LP8>\u0010HUCh%bU^\u001f~4\u001cLMOeFX\nM\\}{\u001fJ\u001e\u001a\u0006|^TRZ;;\u001e\u0007\u0014!:%\bNJ\u001d7|\u000f\u000f/\u001c}/\u001fLK\u0019:|\u00136\u0012Zo;\u0018R\u0017\u001d<7b]N[8?\u000f_J@eF";
        objectArray[86] = "(*\u0000t\u001cU,<[+`\u000e>9\u0003\"\f<j|Z}`Qo'\u001e>]\u0016/tXE";
        objectArray[87] = "|\b>\u0016F;\"\\/Uz/rU0\u0007-\u007f(\u0000dQz +]4VJ3nU.";
        objectArray[88] = "4\u0004wi>J#W}h\u0004\u001f?A&wh-h\u0007x ?z>Q-i{\u0007/^)s\u0004";
        objectArray[89] = "\u0010zrh\"_E*f\u0012\u0126$U${hkTO?{o";
        objectArray[90] = "\u0002y\u000e/\u000e\u001f^4H'7\u0007^uRp[5\f4\u0003,\bb\u0002y\u000e/\u000e\u001f^4H'7";
        objectArray[91] = ":\u0004Go)i-WMn\u00137=P\u0012zD`c\u0002M\u0016}20TLxn6;@";
        objectArray[92] = "n,,%(58-eb\u0017,\u0003hw1o;?e.6.";
        objectArray[93] = "\n~\u0016\u0003hQ\u000f}\u000e\u0001U\u000e\u001c:\u0010\u00029<K}O[mkJ:N\td\r\u0018zO\bU";
        objectArray[94] = ")S\u0002\u0017\u0002A\u007fRKP=O9O:\u000eQL8UP\u0003XH!+W\u0011\u0005T{@\u0001\u0010L\u0013D";
        objectArray[95] = ")yH>,\u007f|)\\D\u0235\u0004,0Z>f<.~\u001e?\u001c?j~Muzm*\u007fLD\u007fu(8S:ffx#!'m:n2_>~ju@B5\"|d>[&rg\u0016}Z-a~rx\u001d~m\u0004u1\u001f<nzl\"O'\u001cgg~Y6b~t.BD\u007fu(8S:ffx#!ygmk:E| >g@B5\"|d>[&rg\u0016#Pzdvh:C*\u007f\u0004u1\u001f<nzl\"O'\u001c9m)\\>x<*zPD\u007fu(8S:ffx#!'m:n2_>~ju@B5\"|d>[&rg\u0016}Z-a~rx\u001d~m\u0004}![zei\u007f%@'\u001c";
        objectArray[96] = "U_+zpX\t\u0012mrI@\tSw%%r[\u0012&yy%UBg(pA\u0004]~\"I";
        objectArray[97] = " \u000b%*u\u0003,\u0015#(\u0018Z&\u000e\u001a-{Y4\u0010& \"^uu&rrK)I++u\nL";
        objectArray[98] = "jHe\u001bv:<I,\\I!\u0007\f>\u000f14;\u0001g\bp";
        objectArray[99] = "s^6V\u0006ZvZ8\u0013}\u0381M\u000f!\u0004GK7\u0000~\u001f@";
        objectArray[100] = "\rz-\u0001RC\u001e~&\u0015hH\u000em!\u000f\u0004z\\+pQR-\f!+\u0015TWRu:Vh";
        objectArray[101] = "\u0000Y\u001df80\u0002\u000b\u0013dZ==\u000b\u001em\"*\u0001\u0006Gjc";
        objectArray[102] = "By<ercP$a~\u0000>Whmhl\f\u0003,718[\u0007odrz?\u0002(7~\u0000";
        objectArray[103] = "=\u0014\f{I}.Q\u0004at#=A\rw#sg\u0014Y#t,$M\u0002dIt6SU";
        objectArray[104] = "\u001d2C\u0005\\3\u001f|\u0007\u0004&nJ>X\u0018J\\\u0019{\tB\u0017\u000b\u001c>\u0006\u0013\u0017mN~\u0007\u0012&6I\"Y\u001dY4\u001b,[\u007f\u001c{\\8BG\u001e5\u001898";
        objectArray[105] = "\u0012d<\u0011x(\u0015e.J\u00000\b?%Ak4rd$Fx-Ni}A9HN;-TetCb*\u0015\u0000t\u00112?I<yH5~,`%H*.Mk&\ffG\u0011n(\u0013:8\u0013<&\u0011XzB`)\u0010'x\u0010n+r";
        objectArray[106] = "O5mi>gJ1c,E\u025cqdz;\u007fv\u000bk% x";
        objectArray[107] = "Xf_\u0001v6Ii[\u001b\t.YvT\u001fe\u001c\b7\fF\tvOcI\u0002ms\b0Ex";
        objectArray[108] = "l\u001f\u0019VZ<v\u0004\u0019Q#){\u0004\u0019KO\u001b)CE\u0013\u001cL/\u001b\u0016G\\./\u0001\u0010C#vf\u0003\u0003V\u001bt(G\u0002,";
        objectArray[109] = "p\u0010Yv^^cUQlc\u0000pEXz4P*\u0010\f/c\u0013 \u0017\u0000j\u001f\u0012qMA";
        objectArray[110] = "5et?\"%cd=x\u001d?X!/+e+d,v,$";
        objectArray[111] = "\u0001\u0007,&_F\u0012B$<b\u0018\u0001R-*5H[\u0007vvb\u0017\u0018^\"9_O\n@u";
        objectArray[112] = "YeE\u0012ZF\f5Qh\u038b=\u001ddJ\u000eW\u0007\u0018gR\f";
        objectArray[113] = "\u0012\u0000\u0005\u0014N\u0003\b\u001b\u0005\u00137\u0016\u0005\u001b\u0005\t[$R]T_\fs\u0003\u0006\u001fPN\u001e\u0001\u0002\u0004\r7";
        objectArray[114] = "?\ro\u0004l\u001dj]{~\u039bf9Wi\u0015#\u00049Mo\u0011";
        objectArray[115] = "FJ\u0018\u0016\u000f\u007f\u0014O\f\u0011j/NY\u0010\u0005=\u007f\u0014\u0005KWj(QX\u000b\fTzTL\f";
        objectArray[116] = "YcP\u0016S\u0012\u0005.\u0016\u001ej\n\u0005o\fI\u00068W.]\u0015So\u0002|]S\u0016W\fzP@j^\u0018/T\u0017\u0017\u0002Ui\\.";
        objectArray[117] = "V\u000fbo<\u001e\nB$g\u0005\u0006\n\u0003>0i4XBol=c\u000e\u00012(`]\\\u0004&/\u0005R\u0017Cfnx\u000eZ\u0005nW";
        objectArray[118] = ")e9(\"Hqw'\u007f]\u001b)p</\nLs `C>\u0004ve*='\u0017&~";
        objectArray[119] = "p0G\"d\u0014u4Ig\u001f\u0460NaPp%\u00054n\u000fk\"";
        objectArray[120] = "N\u0017DI\n|LEJKhrsEGB\u0010fOH\u001eEQ";
        objectArray[121] = "+\nB\u0016:))XL\u0014X&\u0016XA\u001d 3*U\u0018\u001aa";
        objectArray[122] = "*-]\u0013QS/9\u0005\u0004a\u01cfH7\u001d\u0015\u0010[u.\u0006S\u000b+#3\u001dV\u0018F!7\u0006\u000ba";
        objectArray[123] = "\u001fi:o\u0005\u000eG{$8zV\u0013m;c\u0016dG)a=D3\u001d`e|\bM\u0004s5gz";
        objectArray[124] = "\u0016{{;]!C+oA\u0576Z\u0010!}*\u00128\u0010;{.";
        objectArray[125] = "c\u001f2ce\u0019aQvb\u001fD4\u0013)~svb^u \"!d\u0014 deEaSsh\u001f\u001b)\u00143c'\u0019gP2\u0019";
        objectArray[126] = "r\u0010_a\u0004\u0007'@K\u001b\u052e|tJYpK\u001etP_t4";
        objectArray[127] = "\u0018\u0004g\tz7\u001aJ#\b\u0000jO\b|\u0014lX\u001dI&B0\u000f\u001e\u0017v\u000be3\u0013NqJ\u00005R\u000ff\t87\u001cKgs";
        objectArray[128] = "oB;Pt7:\u0012/*\tLi\u0018=A;.i\u0002;E";
        objectArray[129] = "i}VF'6m+DYZ\u0126\u0002qO^\"13}\t\u000fj\u000f2;TGd>>}\u0005\u000fZ";
        objectArray[130] = "\u000f\"\u0012\u0010y\u000e\u0010+KE\u0014\u0013\u0002G\u0010\u0013%\u000fSw\u0007@/\u000e";
        objectArray[131] = "\u001c>ol)0\u001elanK)F*jd/.S=\u000f0%/@2p2w!BP";
        objectArray[132] = "~a\u00051K'+1\u0011K\u047a\\ `\t+Fl3%\u00011";
        objectArray[133] = "\"?K\u0003\u0016;z-UTic.;J\u000f\u0005Qz\u007f\u0010QU\u0006 6\u0014\u0010\u001bx9%D\u000bi";
        objectArray[134] = "B\u0017#\f4{\u0017G7v\u01d0\u0000G^1\f~8E\u0010u\r\u0004;\u0001\u0010&GbiA\u0011'v8c\u0017V/J5:\u0010\u0017JJgj\u0005KvG>mD.v\u0015nx\u0018\u0012{Li9}\u0012)\u001c|eA\u001fp\u001b=\u0000AM \u000ea<L\u0014'O\u0004<\u001eD2\u001381GCsv9{\u0014S0\u0012<<G_JJgj\u0005KvG>mD.!\u0017~>\u0004C#\u0013ec}";
        Object[] objectArray2 = objectArray;
        objectArray[135] = ":J@j!V(\u0017\u001dqS\u000b/[\u0011g?9{\u001fK>on\u007f\\\u0018})\nz\u001bKqS";
    }

    private static Class calcClass_294(long l, long l2) {
        Class<?> clazz = null;
        int n = CameraRenderStateUtil.calcInt_340(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CameraRenderStateUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_882(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_883(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_884(long l, long l2) {
        int n = CameraRenderStateUtil.calcInt_340(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CameraRenderStateUtil.calcClass_294(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CameraRenderStateUtil.calcClass_294(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CameraRenderStateUtil.calcField_882(clazz3, string2, clazz2)) != null) {
                    CameraRenderStateUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CameraRenderStateUtil.calcField_883(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CameraRenderStateUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CameraRenderStateUtil.calcClass_294(3156306821726611L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_882(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_883(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_884(long l, long l2) {
        int n = CameraRenderStateUtil.calcInt_340(l, l2);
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
                clazz3 = CameraRenderStateUtil.calcClass_294(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CameraRenderStateUtil.calcClass_294(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CameraRenderStateUtil.calcMethod_882(clazz, string, clazz2, n2, classArray2)) != null) {
                        CameraRenderStateUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CameraRenderStateUtil.calcClass_294(3156306821726611L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CameraRenderStateUtil.calcMethod_883(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CameraRenderStateUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CameraRenderStateUtil.calcClass_294(3156306821726611L, 0L);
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

    private static MethodHandle calcMethodHandle_294(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cd' || c == '\u00d3' || c == '\u00e5' || c == 'S') {
                field = CameraRenderStateUtil.calcField_884(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CameraRenderStateUtil.calcMethod_884(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_363(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CameraRenderStateUtil.calcMethodHandle_294(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_385(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CameraRenderStateUtil.class, "calcObject_362", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CameraRenderStateUtil.class, "calcObject_363", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

