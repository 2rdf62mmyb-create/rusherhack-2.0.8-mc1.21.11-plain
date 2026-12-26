/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.io.PrintStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BlockStateModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.block.MovingBlockRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.TextureTransform;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.resources.Identifier;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.Model;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.client.renderer.entity.ItemRenderer;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.render.IMixinRenderType;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.PipelineManager;
import org.rusherhack.client.impl.render.VertexConsumerStringData;
import org.rusherhack.client.impl.render.VoidUtil2;
import org.rusherhack.local.LocalAccess;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public final class CipherUtil2
implements SubmitNodeCollector {
    private final boolean boolValue;
    private static final RenderType RenderType;
    private final int intValue;
    private final Map<RenderType, RenderType> map;
    private final boolean boolValue_1;
    private final SubmitNodeCollector SubmitNodeCollector;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                CipherUtil2.longValue = VectorUtil.calcUtil3_2(-2462748813242656747L, -7257061283517139746L, MethodHandles.lookup().lookupClass()).calcLong_10(15511542119115L);
                var9 = CipherUtil2.longValue ^ 46139849088087L;
                CipherUtil2.listOfObject = new Object[122];
                CipherUtil2.listOfString_2 = new String[122];
                CipherUtil2.doVoid_308();
                CipherUtil2.map_1 = new HashMap<K, V>(13);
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
                var7_3 = new String[7];
                var5_4 = 0;
                var4_5 = "(\u00ce1\u00b5\u00df\u001c\u000e\u00f6A\u00ef\u009a\u00b3\u0003\u00af\u00be\u00ccq\u0015\u0011\u00f2\u00fd,\u00bc^((|\u0095\u0087\u0087\u009e\u00ea\u00f1F\u00cek\u00c5\u00fe\u00e7\u009d\u00df2\u0002A\u0083\u0014\u001aF\u00b3D\u00c6\u00dd\u0098\u008b8\u00cb8\u008e]\u00c6\u00fa\u0086\u00f9\u00f4i\u0010\u00d1\u00ba\u0010c\u00a27\u0000\u001d\u00cf\u008a\u0012\u00c1y\b.\u00a6\u0018u\rw\\\u00ce\u0095\\\u00ad\u00b81\u00d7\u0019A\u00faF\u008ea\u00ef!P\u008b\u008f\u0006\u00130\u0094\u0082|2\u00b1\u00a8\u009a4j\u00a7\u00b1\u00c0\u0090q8r\u00b8\u00c5\u00cb\u00da\u00e5[}p\u00f8q\u00fex\u00a3fn\u001cq\u00e8A\u00ba\u0089\u0095k\\\u00ecH\u00e6\u00b6\u00b5v\u00db\u00ee";
                var6_6 = "(\u00ce1\u00b5\u00df\u001c\u000e\u00f6A\u00ef\u009a\u00b3\u0003\u00af\u00be\u00ccq\u0015\u0011\u00f2\u00fd,\u00bc^((|\u0095\u0087\u0087\u009e\u00ea\u00f1F\u00cek\u00c5\u00fe\u00e7\u009d\u00df2\u0002A\u0083\u0014\u001aF\u00b3D\u00c6\u00dd\u0098\u008b8\u00cb8\u008e]\u00c6\u00fa\u0086\u00f9\u00f4i\u0010\u00d1\u00ba\u0010c\u00a27\u0000\u001d\u00cf\u008a\u0012\u00c1y\b.\u00a6\u0018u\rw\\\u00ce\u0095\\\u00ad\u00b81\u00d7\u0019A\u00faF\u008ea\u00ef!P\u008b\u008f\u0006\u00130\u0094\u0082|2\u00b1\u00a8\u009a4j\u00a7\u00b1\u00c0\u0090q8r\u00b8\u00c5\u00cb\u00da\u00e5[}p\u00f8q\u00fex\u00a3fn\u001cq\u00e8A\u00ba\u0089\u0095k\\\u00ecH\u00e6\u00b6\u00b5v\u00db\u00ee".length();
                var3_7 = 24;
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
                    var7_3[var5_4++] = CipherUtil2.calcString_195(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "k\u00b7\u00ae\\\u00d8\u00ca:\u00dc\u00c4\u00bd\u0006\u00c5\u00c0\r\u00fe\u00df\u00d0$\u00f3P\u0017\u00ef\u0000i\u00cc'\u00f7\u0004\u00b3\u009d\u00b7J0\u00b6\u00b7\u0018\u0007!5z8+7\u00ad\u001b\bx\u00c7\u0098c\u0019\u0091/ \u0003\u009bgD>(\u00de\u009f\u00a5\u00f3/\u00ae\u00dc2\b\u00f4\u00c7\u0018\u00fc\u00d2\u00b18\u00c6\u00c4\u00b4\u00b8&";
                    var6_6 = "k\u00b7\u00ae\\\u00d8\u00ca:\u00dc\u00c4\u00bd\u0006\u00c5\u00c0\r\u00fe\u00df\u00d0$\u00f3P\u0017\u00ef\u0000i\u00cc'\u00f7\u0004\u00b3\u009d\u00b7J0\u00b6\u00b7\u0018\u0007!5z8+7\u00ad\u001b\bx\u00c7\u0098c\u0019\u0091/ \u0003\u009bgD>(\u00de\u009f\u00a5\u00f3/\u00ae\u00dc2\b\u00f4\u00c7\u0018\u00fc\u00d2\u00b18\u00c6\u00c4\u00b4\u00b8&".length();
                    var3_7 = 32;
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
                    var7_3[var5_4++] = CipherUtil2.calcString_195(var8_9).intern();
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
        CipherUtil2.listOfString = var7_3;
        CipherUtil2.listOfString_1 = new String[7];
        6741399944251090656L ^ var9;
        var11_10 = "\u0000C\u0001^\u0017D\u001aW\u0011]-U\u001aW\u001fE-S\u001cB\u001bB\u000bi\u0015Z\u001bX\u0006";
        var14_11 = PipelineManager.CONST_756;
        4716883838597453263L ^ var9;
        var17_12 = "\u0015\u000b+\u001a*\u000f4Z";
        var22_13 = ItemRenderer.ENCHANTED_GLINT_ITEM;
        var21_14 = "Sampler0";
        var20_15 = RenderSetup.method_75927((RenderPipeline)var14_11);
        var26_16 = TextureTransform.ENTITY_GLINT_TEXTURING;
        var25_17 = var20_15.method_75934(var21_14, var22_13);
        var29_18 = var25_17.method_75933(var26_16);
        var33_19 = var29_18.method_75938();
        var32_20 = "rusherhack_chams_entity_glint";
        CipherUtil2.RenderType = net.minecraft.client.renderer.rendertype.RenderType.method_75940((String)var32_20, (RenderSetup)var33_19);
        CipherUtil2.listOfString_2[1] = "java/lang/Boolean";
        CipherUtil2.listOfString_2[3] = "java/lang/Integer";
        CipherUtil2.listOfString_2[12] = "java/lang/Void";
        CipherUtil2.listOfString_2[26] = "java/lang/Float";
        CipherUtil2.listOfString_2[52] = "java/lang/Double";
    }

    public void method_73494(ModelPart class_6302, PoseStack class_45872, RenderType class_19212, int n, int n2, @Nullable TextureAtlasSprite DropChances, boolean bl, boolean bl2, int n3, @Nullable ModelFeatureRenderer.class_11792 class_117922, int n4) {
        block3: {
            CipherUtil2 cipherUtil2;
            int n5;
            block2: {
                CipherUtil2 cipherUtil22;
                long l = longValue ^ 0x225872D363D2L;
                String string = VertexConsumerStringData.getString();
                n5 = n4;
                cipherUtil2 = cipherUtil22 = this;
                if (string == null) break block2;
                CipherUtil2 cipherUtil23 = cipherUtil2;
                if (cipherUtil23.SubmitNodeCollector == null) break block3;
                cipherUtil2 = cipherUtil22;
            }
            CipherUtil2 cipherUtil24 = cipherUtil2;
            int n6 = n5;
            ModelFeatureRenderer.class_11792 class_117923 = class_117922;
            int n7 = n3;
            boolean bl3 = bl2;
            boolean bl4 = bl;
            TextureAtlasSprite InterpolationHandler = DropChances;
            int n8 = n2;
            int n9 = n;
            RenderType class_19213 = class_19212;
            PoseStack class_45873 = class_45872;
            ModelPart class_6303 = class_6302;
            SubmitNodeCollector class_116592 = cipherUtil24.SubmitNodeCollector;
            CipherUtil2 cipherUtil25 = cipherUtil2;
            cipherUtil25.doclass_11785_2((OrderedSubmitNodeCollector)class_116592, class_6303, class_45873, class_19213, n9, n8, InterpolationHandler, bl4, bl3, n7, class_117923, n6);
        }
    }

    public void method_73481(PoseStack class_45872, BlockState class_26802, int n, int n2, int n3) {
        block3: {
            SubmitNodeCollector class_116592;
            int n4;
            block2: {
                CipherUtil2 cipherUtil2;
                long l = longValue ^ 0x2906299FD026L;
                String string = VertexConsumerStringData.getString();
                n4 = n3;
                CipherUtil2 cipherUtil22 = cipherUtil2 = this;
                class_116592 = cipherUtil22.SubmitNodeCollector;
                if (string == null) break block2;
                if (class_116592 == null) break block3;
                CipherUtil2 cipherUtil23 = cipherUtil2;
                class_116592 = cipherUtil23.SubmitNodeCollector;
            }
            int n5 = n4;
            int n6 = n2;
            int n7 = n;
            BlockState class_26803 = class_26802;
            PoseStack class_45873 = class_45872;
            SubmitNodeCollector class_116593 = class_116592;
            ((OrderedSubmitNodeCollector)class_116593).method_73481(class_45873, class_26803, n7, n6, n5);
        }
    }

    private <S> void doclass_11785(OrderedSubmitNodeCollector class_117852, Model<? super S> class_38792, S s, PoseStack class_45872, RenderType class_19212, int n, int n2, int n3, @Nullable TextureAtlasSprite DropChances, int n4, @Nullable ModelFeatureRenderer.class_11792 class_117922) {
        block6: {
            Object object;
            int n5;
            block7: {
                boolean bl;
                block5: {
                    CipherUtil2 cipherUtil2;
                    long l = longValue ^ 0x30DCAD994BD6L;
                    String string = VertexConsumerStringData.getString();
                    n5 = n2;
                    CipherUtil2 cipherUtil22 = cipherUtil2 = this;
                    bl = cipherUtil22.boolValue_1;
                    if (string != null) {
                        if (bl) {
                            RenderType class_19213 = class_19212;
                            CipherUtil2 cipherUtil23 = cipherUtil2;
                            CipherUtil2 cipherUtil24 = cipherUtil2;
                            Object var38_20 = null;
                            int n6 = 5 >> 3;
                            TextureAtlasSprite InterpolationHandler = DropChances;
                            int n7 = cipherUtil24.intValue;
                            int n8 = n5;
                            int n9 = n;
                            RenderType class_19214 = cipherUtil23.calcclass_1921_1(class_19213);
                            PoseStack class_45873 = class_45872;
                            S s2 = s;
                            Model<? super S> class_38793 = class_38792;
                            OrderedSubmitNodeCollector class_117853 = class_117852;
                            class_117853.method_73490(class_38793, s2, class_45873, class_19214, n9, n8, n7, InterpolationHandler, n6, (ModelFeatureRenderer.class_11792)var38_20);
                            return;
                        }
                        RenderType class_19215 = class_19212;
                        CipherUtil2 cipherUtil25 = cipherUtil2;
                        ModelFeatureRenderer.class_11792 class_117923 = class_117922;
                        int n10 = n4;
                        TextureAtlasSprite class_10585 = DropChances;
                        int n11 = n3;
                        int n12 = n5;
                        int n13 = n;
                        RenderType class_19216 = cipherUtil25.calcclass_1921_2(class_19215);
                        PoseStack class_45874 = class_45872;
                        S s3 = s;
                        Model<? super S> class_38794 = class_38792;
                        OrderedSubmitNodeCollector class_117854 = class_117852;
                        class_117854.method_73490(class_38794, s3, class_45874, class_19216, n13, n12, n11, class_10585, n10, class_117923);
                        CipherUtil2 cipherUtil26 = cipherUtil2;
                        bl = cipherUtil26.boolValue;
                    }
                    if (string == null) break block5;
                    if (!bl) break block6;
                    object = cipherUtil2;
                    if (string == null) break block7;
                    RenderType class_19217 = class_19212;
                    Object object2 = object;
                    bl = ((CipherUtil2)object2).calcBool_19(class_19217);
                }
                if (bl) break block6;
                object = class_117852;
            }
            Object var87_47 = null;
            int n14 = 5 >> 3;
            Object var85_49 = null;
            int n15 = -1;
            int n16 = n5;
            int n17 = n;
            RenderType class_19218 = RenderType;
            PoseStack class_45875 = class_45872;
            S s4 = s;
            Model<? super S> class_38795 = class_38792;
            Object object3 = object;
            object3.method_73490(class_38795, s4, class_45875, class_19218, n17, n16, n15, (TextureAtlasSprite)var85_49, n14, (ModelFeatureRenderer.class_11792)var87_47);
        }
    }

    public void method_73484(PoseStack class_45872, RenderType class_19212, BlockStateModel class_10872, float f, float f2, float f3, int n, int n2, int n3) {
        block3: {
            SubmitNodeCollector class_116592;
            int n4;
            block2: {
                CipherUtil2 cipherUtil2;
                long l = longValue ^ 0x15F6AE5B26CL;
                String string = VertexConsumerStringData.getString();
                n4 = n3;
                CipherUtil2 cipherUtil22 = cipherUtil2 = this;
                class_116592 = cipherUtil22.SubmitNodeCollector;
                if (string == null) break block2;
                if (class_116592 == null) break block3;
                CipherUtil2 cipherUtil23 = cipherUtil2;
                class_116592 = cipherUtil23.SubmitNodeCollector;
            }
            int n5 = n4;
            int n6 = n2;
            int n7 = n;
            float f4 = f3;
            float f5 = f2;
            float f6 = f;
            BlockStateModel class_10873 = class_10872;
            RenderType class_19213 = class_19212;
            PoseStack class_45873 = class_45872;
            SubmitNodeCollector class_116593 = class_116592;
            ((OrderedSubmitNodeCollector)class_116593).method_73484(class_45873, class_19213, class_10873, f6, f5, f4, n7, n6, n5);
        }
    }

    public void method_73485(PoseStack class_45872, MovingBlockRenderState object) {
        block3: {
            SubmitNodeCollector class_116592;
            block2: {
                long l = longValue ^ 0x21CA46EFF8A3L;
                String string = VertexConsumerStringData.getString();
                CipherUtil2 cipherUtil2 = cipherUtil22;
                CipherUtil2 cipherUtil22 = object;
                Object object2 = object = cipherUtil2;
                class_116592 = ((CipherUtil2)object2).SubmitNodeCollector;
                if (string == null) break block2;
                if (class_116592 == null) break block3;
                Object object3 = object;
                class_116592 = ((CipherUtil2)object3).SubmitNodeCollector;
            }
            CipherUtil2 cipherUtil2 = cipherUtil22;
            PoseStack class_45873 = class_45872;
            SubmitNodeCollector class_116593 = class_116592;
            ((OrderedSubmitNodeCollector)class_116593).method_73485(class_45873, (MovingBlockRenderState)cipherUtil2);
        }
    }

    public void method_74315(SubmitNodeCollector.class_11947 object) {
        block3: {
            SubmitNodeCollector class_116592;
            block2: {
                long l = longValue ^ 0x2CA1BC22004FL;
                String string = VertexConsumerStringData.getString();
                CipherUtil2 cipherUtil2 = cipherUtil22;
                CipherUtil2 cipherUtil22 = object;
                Object object2 = object = cipherUtil2;
                class_116592 = ((CipherUtil2)object2).SubmitNodeCollector;
                if (string == null) break block2;
                if (class_116592 == null) break block3;
                Object object3 = object;
                class_116592 = ((CipherUtil2)object3).SubmitNodeCollector;
            }
            CipherUtil2 cipherUtil2 = cipherUtil22;
            SubmitNodeCollector class_116593 = class_116592;
            ((OrderedSubmitNodeCollector)class_116593).method_74315((SubmitNodeCollector.class_11947)cipherUtil2);
        }
    }

    public OrderedSubmitNodeCollector method_73529(int n) {
        CipherUtil2 cipherUtil2;
        long l = longValue ^ 0x13B353BD50E0L;
        int n2 = n;
        CipherUtil2 cipherUtil22 = cipherUtil2 = this;
        int n3 = n2;
        SubmitNodeCollector class_116592 = cipherUtil22.SubmitNodeCollector;
        return new VoidUtil2(cipherUtil22, class_116592.method_73529(n3));
    }

    public void method_73488(PoseStack class_45872, EntityRenderState class_100172, Quaternionf object) {
        block3: {
            SubmitNodeCollector class_116592;
            block2: {
                long l = longValue ^ 0x3B47DC011F9FL;
                String string = VertexConsumerStringData.getString();
                CipherUtil2 cipherUtil2 = cipherUtil22;
                CipherUtil2 cipherUtil22 = object;
                Object object2 = object = cipherUtil2;
                class_116592 = ((CipherUtil2)object2).SubmitNodeCollector;
                if (string == null) break block2;
                if (class_116592 == null) break block3;
                Object object3 = object;
                class_116592 = ((CipherUtil2)object3).SubmitNodeCollector;
            }
            CipherUtil2 cipherUtil2 = cipherUtil22;
            EntityRenderState class_100173 = class_100172;
            PoseStack class_45873 = class_45872;
            SubmitNodeCollector class_116593 = class_116592;
            ((OrderedSubmitNodeCollector)class_116593).method_73488(class_45873, class_100173, (Quaternionf)cipherUtil2);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void method_73483(PoseStack var1_1, RenderType var2_2, SubmitNodeCollector.class_11660 var3_3) {
        block3: {
            block2: {
                var4_4 = CipherUtil2.longValue ^ 83554918062304L;
                var6_5 = VertexConsumerStringData.getString();
                v0 = this;
                this = var3_3 /* !! */ ;
                var7_6 /* !! */  = var3_3 /* !! */  = v0;
                v1 = ((CipherUtil2)var7_6 /* !! */ ).SubmitNodeCollector;
                if (var6_5 == null) break block2;
                if (v1 == null) break block3;
                var13_7 /* !! */  = var3_3 /* !! */ ;
                v1 = ((CipherUtil2)var13_7 /* !! */ ).SubmitNodeCollector;
            }
            v2 /* !! */  = var3_3 /* !! */ ;
            if (var6_5 == null) ** GOTO lbl17
            var19_8 /* !! */  = v2 /* !! */ ;
            if (((CipherUtil2)var19_8 /* !! */ ).boolValue_1) {
                v2 /* !! */  = var3_3 /* !! */ ;
lbl17:
                // 2 sources

                var29_9 = var2_2;
                var28_10 /* !! */  = v2 /* !! */ ;
                v3 = ((CipherUtil2)var28_10 /* !! */ ).calcclass_1921_1(var29_9);
                v4 = this;
            } else {
                v3 = var2_2;
                v4 = this;
            }
            var35_11 = v4;
            var34_12 = v3;
            var33_13 = var1_1;
            var32_14 = v1;
            ((OrderedSubmitNodeCollector)var32_14).method_73483(var33_13, var34_12, (SubmitNodeCollector.class_11660)var35_11);
        }
    }

    public void doclass_11785_1(OrderedSubmitNodeCollector class_117852, PoseStack class_45872, ItemDisplayContext DeathMessageType, int n, int n2, int n3, int[] nArray, List<BakedQuad> list, RenderType object, ItemStackRenderState.class_10445 class_104452) {
        block7: {
            Object object2;
            block8: {
                boolean bl;
                block6: {
                    String string;
                    block5: {
                        long l = longValue ^ 0x6F80FAD84CD5L;
                        string = VertexConsumerStringData.getString();
                        CipherUtil2 cipherUtil2 = cipherUtil22;
                        CipherUtil2 cipherUtil22 = object;
                        Object object3 = object = cipherUtil2;
                        if (string != null) {
                            Object object4 = object3;
                            if (((CipherUtil2)object4).boolValue_1) {
                                int[] nArray2 = nArray;
                                Object object5 = object;
                                CipherUtil2 cipherUtil23 = cipherUtil22;
                                Object object6 = object;
                                ItemStackRenderState.class_10445 class_104453 = ItemStackRenderState.class_10445.NONE;
                                RenderType class_19212 = ((CipherUtil2)object6).calcclass_1921_1((RenderType)cipherUtil23);
                                List<BakedQuad> list2 = list;
                                int[] nArray3 = ((CipherUtil2)object5).calcIntArray(nArray2);
                                int n4 = 2 & 5;
                                int n5 = n2;
                                int n6 = n;
                                ItemDisplayContext Display = DeathMessageType;
                                PoseStack class_45873 = class_45872;
                                OrderedSubmitNodeCollector class_117853 = class_117852;
                                class_117853.method_73480(class_45873, Display, n6, n5, n4, nArray3, list2, class_19212, class_104453);
                                return;
                            }
                            object3 = class_117852;
                        }
                        CipherUtil2 cipherUtil24 = cipherUtil22;
                        Object object7 = object;
                        ItemStackRenderState.class_10445 class_104454 = ItemStackRenderState.class_10445.NONE;
                        RenderType class_19213 = ((CipherUtil2)object7).calcclass_1921_2((RenderType)cipherUtil24);
                        List<BakedQuad> list3 = list;
                        int[] nArray4 = nArray;
                        int n7 = n3;
                        int n8 = n2;
                        int n9 = n;
                        ItemDisplayContext class_8114 = DeathMessageType;
                        PoseStack class_45874 = class_45872;
                        Object object8 = object3;
                        ((OrderedSubmitNodeCollector)object8).method_73480(class_45874, class_8114, n9, n8, n7, nArray4, list3, class_19213, class_104454);
                        if (class_104452 != ItemStackRenderState.class_10445.NONE) break block5;
                        Object object9 = object;
                        bl = ((CipherUtil2)object9).boolValue;
                        if (string == null) break block6;
                        if (!bl) break block7;
                    }
                    object2 = object;
                    if (string == null) break block8;
                    CipherUtil2 cipherUtil2 = cipherUtil22;
                    Object object10 = object2;
                    bl = ((CipherUtil2)object10).calcBool_19((RenderType)cipherUtil2);
                }
                if (bl) break block7;
                object2 = class_117852;
            }
            ItemStackRenderState.class_10445 class_104455 = ItemStackRenderState.class_10445.NONE;
            RenderType class_19214 = RenderType;
            List<BakedQuad> list4 = list;
            int[] nArray5 = nArray;
            int n10 = 3 & 4;
            int n11 = n2;
            int n12 = n;
            ItemDisplayContext class_8115 = DeathMessageType;
            PoseStack class_45875 = class_45872;
            Object object11 = object2;
            ((OrderedSubmitNodeCollector)object11).method_73480(class_45875, class_8115, n12, n11, n10, nArray5, list4, class_19214, class_104455);
        }
    }

    private int[] calcIntArray(int[] object) {
        Object object2;
        block2: {
            int n;
            long l = longValue ^ 0x50936DDBD743L;
            CipherUtil2 cipherUtil2 = object3;
            Object object3 = object;
            object = cipherUtil2;
            object3 = (int[])object3.clone();
            String string = VertexConsumerStringData.getString();
            int n2 = n = 3 ^ 3;
            while (n2 < ((Object)object3).length) {
                object2 = object3;
                if (string != null) {
                    Object object4 = object;
                    object2[n++] = ((CipherUtil2)object4).intValue;
                    n2 = n;
                    continue;
                }
                break block2;
            }
            object2 = object3;
        }
        return object2;
    }

    public void method_73482(PoseStack class_45872, @Nullable Vec3 VanillaChestLoot, int n, Component class_25612, boolean bl, int n2, double d, CameraRenderState class_120752) {
        CipherUtil2 cipherUtil2;
        long l = longValue ^ 0x63D0FF0030EEL;
        String string = VertexConsumerStringData.getString();
        CipherUtil2 cipherUtil22 = cipherUtil2 = cipherUtil23;
        if (cipherUtil22.SubmitNodeCollector != null) {
            CipherUtil2 cipherUtil23 = new CallbackInfo("", 5 >> 2);
            CipherUtil2 cipherUtil24 = cipherUtil2;
            int n3 = -1;
            CipherUtil2 cipherUtil25 = cipherUtil23;
            int n4 = n2;
            SubmitNodeCollector class_116592 = cipherUtil24.SubmitNodeCollector;
            PoseStack class_45873 = class_45872;
            Component class_25613 = class_25612;
            Entity class_12972 = MixinHelper.getCurrentRenderEntity();
            class_25612 = MixinHelper.onRenderEntityNametag(class_12972, class_25613, class_45873, class_116592, n4, (CallbackInfo)cipherUtil25, n3);
            if (string != null) {
                CipherUtil2 cipherUtil26 = cipherUtil23;
                if (((CallbackInfo)cipherUtil26).isCancelled()) {
                    return;
                }
                CipherUtil2 cipherUtil27 = cipherUtil2;
                CameraRenderState class_120753 = class_120752;
                double d2 = d;
                int n5 = n2;
                boolean bl2 = bl;
                Component class_25614 = class_25612;
                int n6 = n;
                Vec3 PlayerWallHeadBlock = VanillaChestLoot;
                PoseStack class_45874 = class_45872;
                SubmitNodeCollector class_116593 = cipherUtil27.SubmitNodeCollector;
                ((OrderedSubmitNodeCollector)class_116593).method_73482(class_45874, PlayerWallHeadBlock, n6, class_25614, bl2, n5, d2, class_120753);
            }
            CipherUtil2 cipherUtil28 = cipherUtil2;
            int n7 = 5 >> 2;
            CipherUtil2 cipherUtil29 = cipherUtil23;
            int n8 = n2;
            SubmitNodeCollector class_116594 = cipherUtil28.SubmitNodeCollector;
            PoseStack class_45875 = class_45872;
            Component class_25615 = class_25612;
            Entity class_12973 = MixinHelper.getCurrentRenderEntity();
            MixinHelper.onRenderEntityNametag(class_12973, class_25615, class_45875, class_116594, n8, (CallbackInfo)cipherUtil29, n7);
        }
    }

    private RenderType calcclass_1921_1(RenderType object) {
        long l = longValue ^ 0x7FB3EF220A32L;
        CipherUtil2 cipherUtil2 = cipherUtil22;
        CipherUtil2 cipherUtil22 = object;
        object = cipherUtil2;
        CipherUtil2 cipherUtil23 = cipherUtil22;
        Object object2 = object;
        return ((CipherUtil2)object2).calcclass_1921_2((RenderType)cipherUtil23);
    }

    private boolean calcBool_19(RenderType object) {
        long l = longValue ^ 0x12221FEAE81AL;
        CipherUtil2 cipherUtil2 = cipherUtil22;
        CipherUtil2 cipherUtil22 = object;
        object = cipherUtil2;
        CipherUtil2 cipherUtil23 = cipherUtil22;
        Locale locale = Locale.ROOT;
        String string = ((RenderType)cipherUtil23).toString();
        long cfr_ignored_0 = 0x52EA68A8F9A621FEL ^ l;
        String string2 = "\r*\u0003(\u001e";
        String string3 = "glint";
        String string4 = string.toLowerCase(locale);
        return string4.contains(string3);
    }

    public void doclass_11785_2(OrderedSubmitNodeCollector class_117852, ModelPart class_6302, PoseStack class_45872, RenderType class_19212, int n, int n2, @Nullable TextureAtlasSprite DropChances, boolean bl, boolean bl2, int n3, @Nullable ModelFeatureRenderer.class_11792 class_117922, int n4) {
        block7: {
            CipherUtil2 cipherUtil2;
            boolean bl3;
            block8: {
                boolean bl4;
                block5: {
                    CipherUtil2 cipherUtil22;
                    String string;
                    block6: {
                        long l = longValue ^ 0x145920D7BA3FL;
                        string = VertexConsumerStringData.getString();
                        bl3 = bl;
                        CipherUtil2 cipherUtil23 = cipherUtil22 = this;
                        bl4 = cipherUtil23.boolValue_1;
                        if (string != null) {
                            if (bl4) {
                                RenderType class_19213 = class_19212;
                                CipherUtil2 cipherUtil24 = cipherUtil22;
                                CipherUtil2 cipherUtil25 = cipherUtil22;
                                int n5 = 3 & 4;
                                Object var39_22 = null;
                                int n6 = cipherUtil25.intValue;
                                int n7 = n5;
                                boolean bl5 = bl3;
                                TextureAtlasSprite InterpolationHandler = DropChances;
                                int n8 = n2;
                                int n9 = n;
                                RenderType class_19214 = cipherUtil24.calcclass_1921_1(class_19213);
                                PoseStack class_45873 = class_45872;
                                ModelPart class_6303 = class_6302;
                                OrderedSubmitNodeCollector class_117853 = class_117852;
                                class_117853.method_73494(class_6303, class_45873, class_19214, n9, n8, InterpolationHandler, bl5, n7 != 0, n6, (ModelFeatureRenderer.class_11792)var39_22, n5);
                                return;
                            }
                            RenderType class_19215 = class_19212;
                            CipherUtil2 cipherUtil26 = cipherUtil22;
                            int n10 = n4;
                            ModelFeatureRenderer.class_11792 class_117923 = class_117922;
                            int n11 = n3;
                            boolean bl6 = 3 & 4;
                            boolean bl7 = bl3;
                            TextureAtlasSprite class_10585 = DropChances;
                            int n12 = n2;
                            int n13 = n;
                            RenderType class_19216 = cipherUtil26.calcclass_1921_2(class_19215);
                            PoseStack class_45874 = class_45872;
                            ModelPart class_6304 = class_6302;
                            OrderedSubmitNodeCollector class_117854 = class_117852;
                            class_117854.method_73494(class_6304, class_45874, class_19216, n13, n12, class_10585, bl7, bl6, n11, class_117923, n10);
                            bl4 = bl2;
                        }
                        if (string == null) break block5;
                        if (bl4) break block6;
                        CipherUtil2 cipherUtil27 = cipherUtil22;
                        bl4 = cipherUtil27.boolValue;
                        if (string == null) break block5;
                        if (!bl4) break block7;
                    }
                    cipherUtil2 = cipherUtil22;
                    if (string == null) break block8;
                    RenderType class_19217 = class_19212;
                    CipherUtil2 cipherUtil28 = cipherUtil2;
                    bl4 = cipherUtil28.calcBool_19(class_19217);
                }
                if (bl4) break block7;
                cipherUtil2 = class_117852;
            }
            int n14 = 5 >> 3;
            Object var96_51 = null;
            int n15 = -1;
            int n16 = n14;
            boolean bl8 = bl3;
            Object var92_55 = null;
            int n17 = n2;
            int n18 = n;
            RenderType class_19218 = RenderType;
            PoseStack class_45875 = class_45872;
            ModelPart com.mojang.math.package-info = class_6302;
            CipherUtil2 cipherUtil29 = cipherUtil2;
            ((OrderedSubmitNodeCollector)cipherUtil29).method_73494(com.mojang.math.package-info, class_45875, class_19218, n18, n17, (TextureAtlasSprite)var92_55, bl8, n16 != 0, n15, (ModelFeatureRenderer.class_11792)var96_51, n14);
        }
    }

    public CipherUtil2(SubmitNodeCollector class_116592, boolean bl, int n, boolean bl2) {
        CipherUtil2 cipherUtil2;
        boolean bl3 = bl2;
        CipherUtil2 cipherUtil22 = cipherUtil2 = this;
        CipherUtil2 cipherUtil23 = cipherUtil2;
        CipherUtil2 cipherUtil24 = cipherUtil2;
        cipherUtil24.map = new HashMap<RenderType, RenderType>();
        cipherUtil23.SubmitNodeCollector = class_116592;
        cipherUtil23.boolValue_1 = bl;
        cipherUtil22.intValue = n;
        cipherUtil22.boolValue = bl3;
    }

    public void method_73479(PoseStack class_45872, float f, List<EntityRenderState.class_11680> object) {
        block3: {
            SubmitNodeCollector class_116592;
            block2: {
                long l = longValue ^ 0x69A6D726EBFL;
                String string = VertexConsumerStringData.getString();
                CipherUtil2 cipherUtil2 = object2;
                Object object2 = object;
                Object object3 = object = cipherUtil2;
                class_116592 = ((CipherUtil2)object3).SubmitNodeCollector;
                if (string == null) break block2;
                if (class_116592 == null) break block3;
                Object object4 = object;
                class_116592 = ((CipherUtil2)object4).SubmitNodeCollector;
            }
            Object object5 = object2;
            float f2 = f;
            PoseStack class_45873 = class_45872;
            SubmitNodeCollector class_116593 = class_116592;
            ((OrderedSubmitNodeCollector)class_116593).method_73479(class_45873, f2, (List)object5);
        }
    }

    private RenderType calcclass_1921_2(RenderType object) {
        long l = longValue ^ 0x3E5BD5C3952EL;
        CipherUtil2 cipherUtil2 = cipherUtil22;
        CipherUtil2 cipherUtil22 = object;
        object = cipherUtil2;
        IMixinRenderType iMixinRenderType = (IMixinRenderType)((Object)cipherUtil22);
        RenderSetup class_122472 = iMixinRenderType.getRenderSetup();
        long cfr_ignored_0 = 0x2C10DD405FB77C03L ^ l;
        String string = "Original RenderType: " + String.valueOf(cipherUtil22);
        PrintStream printStream = System.out;
        printStream.println(string);
        RenderSetup class_122473 = class_122472;
        long cfr_ignored_1 = 0x4C828333037F5C02L ^ l;
        String string2 = "Textures: " + String.valueOf(class_122473.textures);
        PrintStream printStream2 = System.out;
        printStream2.println(string2);
        Object object2 = object;
        Function<RenderType, RenderType> function = class_19212 -> {
            long l = longValue ^ 0x54498A012525L;
            IMixinRenderType iMixinRenderType = (IMixinRenderType)class_19212;
            RenderSetup class_122472 = iMixinRenderType.getRenderSetup();
            Map map = class_122472.textures;
            Collection collection = map.values();
            Stream stream = collection.stream();
            Function<RenderSetup.class_12338, Identifier> function = RenderSetup.class_12338::location;
            Optional optional = stream.findFirst();
            Function<Identifier, RenderType> function2 = class_29602 -> {
                long l = longValue ^ 0x11260C5CD0E2L;
                long cfr_ignored_0 = 0x2DE991C8158A1AF2L ^ l;
                String string = "D\u0007E\u001aS\u0000^\u0013U\u0019i\u0011^\u0013[\u0001i\u0017X\u0006_\u0006O-P\u001bZ\u001e";
                RenderPipeline renderPipeline = PipelineManager.CONST_746;
                long cfr_ignored_1 = 0x582DB2D67D006AC4L ^ l;
                String string2 = "\u0015\u000b+\u001a*\u000f4Z";
                Identifier class_29603 = class_29602;
                String string3 = "Sampler0";
                RenderSetup.class_12248 class_122482 = RenderSetup.method_75927((RenderPipeline)renderPipeline);
                RenderSetup.class_12248 class_122483 = class_122482.method_75934(string3, class_29603);
                RenderSetup.class_12248 class_122484 = class_122483.method_75928();
                RenderSetup.class_12248 class_122485 = class_122484.method_75935();
                RenderSetup.class_12248 class_122486 = class_122485.method_75937();
                RenderSetup class_122472 = class_122486.method_75938();
                String string4 = "rusherhack_chams_entity_fill";
                return net.minecraft.client.renderer.rendertype.RenderType.method_75940((String)string4, (RenderSetup)class_122472);
            };
            Optional<Identifier> optional2 = optional.map(function);
            RenderType class_19213 = class_19212;
            Optional<RenderType> optional3 = optional2.map(function2);
            return optional3.orElse(class_19213);
        };
        CipherUtil2 cipherUtil23 = cipherUtil22;
        Map<RenderType, RenderType> map = ((CipherUtil2)object2).map;
        return map.computeIfAbsent((RenderType)cipherUtil23, function);
    }

    public <S> void method_73490(Model<? super S> class_38792, S s, PoseStack class_45872, RenderType class_19212, int n, int n2, int n3, @Nullable TextureAtlasSprite DropChances, int n4, @Nullable ModelFeatureRenderer.class_11792 object) {
        block3: {
            Object object2;
            block2: {
                long l = longValue ^ 0x24BE7B708EE3L;
                String string = VertexConsumerStringData.getString();
                CipherUtil2 cipherUtil2 = cipherUtil22;
                CipherUtil2 cipherUtil22 = object;
                object2 = object = cipherUtil2;
                if (string == null) break block2;
                Object object3 = object2;
                if (((CipherUtil2)object3).SubmitNodeCollector == null) break block3;
                object2 = object;
            }
            Object object4 = object2;
            CipherUtil2 cipherUtil2 = cipherUtil22;
            int n5 = n4;
            TextureAtlasSprite InterpolationHandler = DropChances;
            int n6 = n3;
            int n7 = n2;
            int n8 = n;
            RenderType class_19213 = class_19212;
            PoseStack class_45873 = class_45872;
            S s2 = s;
            Model<? super S> class_38793 = class_38792;
            SubmitNodeCollector class_116592 = ((CipherUtil2)object4).SubmitNodeCollector;
            Object object5 = object2;
            ((CipherUtil2)object5).doclass_11785((OrderedSubmitNodeCollector)class_116592, class_38793, s2, class_45873, class_19213, n8, n7, n6, InterpolationHandler, n5, (ModelFeatureRenderer.class_11792)cipherUtil2);
        }
    }

    public void method_73486(PoseStack class_45872, EntityRenderState.class_10018 object) {
        block3: {
            SubmitNodeCollector class_116592;
            block2: {
                long l = longValue ^ 0x35FEAA913BBAL;
                String string = VertexConsumerStringData.getString();
                CipherUtil2 cipherUtil2 = cipherUtil22;
                CipherUtil2 cipherUtil22 = object;
                Object object2 = object = cipherUtil2;
                class_116592 = ((CipherUtil2)object2).SubmitNodeCollector;
                if (string == null) break block2;
                if (class_116592 == null) break block3;
                Object object3 = object;
                class_116592 = ((CipherUtil2)object3).SubmitNodeCollector;
            }
            CipherUtil2 cipherUtil2 = cipherUtil22;
            PoseStack class_45873 = class_45872;
            SubmitNodeCollector class_116593 = class_116592;
            ((OrderedSubmitNodeCollector)class_116593).method_73486(class_45873, (EntityRenderState.class_10018)cipherUtil2);
        }
    }

    public void method_73478(PoseStack class_45872, float f, float f2, FormattedCharSequence class_54812, boolean bl, Font.class_6415 class_64152, int n, int n2, int n3, int n4) {
        block3: {
            SubmitNodeCollector class_116592;
            int n5;
            block2: {
                CipherUtil2 cipherUtil2;
                long l = longValue ^ 0x7DAEBDE32279L;
                String string = VertexConsumerStringData.getString();
                n5 = n4;
                CipherUtil2 cipherUtil22 = cipherUtil2 = this;
                class_116592 = cipherUtil22.SubmitNodeCollector;
                if (string == null) break block2;
                if (class_116592 == null) break block3;
                CipherUtil2 cipherUtil23 = cipherUtil2;
                class_116592 = cipherUtil23.SubmitNodeCollector;
            }
            int n6 = n5;
            int n7 = n3;
            int n8 = n2;
            int n9 = n;
            Font.class_6415 class_64153 = class_64152;
            boolean bl2 = bl;
            FormattedCharSequence class_54813 = class_54812;
            float f3 = f2;
            float f4 = f;
            PoseStack class_45873 = class_45872;
            SubmitNodeCollector class_116593 = class_116592;
            ((OrderedSubmitNodeCollector)class_116593).method_73478(class_45873, f4, f3, class_54813, bl2, class_64153, n9, n8, n7, n6);
        }
    }

    public void method_73480(PoseStack class_45872, ItemDisplayContext DeathMessageType, int n, int n2, int n3, int[] nArray, List<BakedQuad> list, RenderType class_19212, ItemStackRenderState.class_10445 object) {
        block3: {
            Object object2;
            block2: {
                long l = longValue ^ 0x496D1AA374C0L;
                String string = VertexConsumerStringData.getString();
                CipherUtil2 cipherUtil2 = cipherUtil22;
                CipherUtil2 cipherUtil22 = object;
                object2 = object = cipherUtil2;
                if (string == null) break block2;
                Object object3 = object2;
                if (((CipherUtil2)object3).SubmitNodeCollector == null) break block3;
                object2 = object;
            }
            Object object4 = object2;
            CipherUtil2 cipherUtil2 = cipherUtil22;
            RenderType class_19213 = class_19212;
            List<BakedQuad> list2 = list;
            int[] nArray2 = nArray;
            int n4 = n3;
            int n5 = n2;
            int n6 = n;
            ItemDisplayContext Display = DeathMessageType;
            PoseStack class_45873 = class_45872;
            SubmitNodeCollector class_116592 = ((CipherUtil2)object4).SubmitNodeCollector;
            Object object5 = object2;
            ((CipherUtil2)object5).doclass_11785_1((OrderedSubmitNodeCollector)class_116592, class_45873, Display, n6, n5, n4, nArray2, list2, class_19213, (ItemStackRenderState.class_10445)cipherUtil2);
        }
    }

    private static IdentifierException calcclass_151_147(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_195(byte[] byArray) {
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

    private static String calcString_196(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3EDA;
        if (listOfString_1[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_1.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_1.put(l2, objectArray);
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
            CipherUtil2.listOfString_1[n2] = CipherUtil2.calcString_195(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_347(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil2.calcString_196(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_367(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_321(long l, long l2) {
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
            case 0 -> 36;
            case 1 -> 49;
            case 2 -> 34;
            case 3 -> 19;
            case 4 -> 58;
            case 5 -> 4;
            case 6 -> 45;
            case 7 -> 29;
            case 8 -> 21;
            case 9 -> 10;
            case 10 -> 15;
            case 11 -> 54;
            case 12 -> 2;
            case 13 -> 16;
            case 14 -> 57;
            case 15 -> 42;
            case 16 -> 48;
            case 17 -> 50;
            case 18 -> 6;
            case 19 -> 40;
            case 20 -> 24;
            case 21 -> 41;
            case 22 -> 0;
            case 23 -> 63;
            case 24 -> 1;
            case 25 -> 5;
            case 26 -> 38;
            case 27 -> 51;
            case 28 -> 23;
            case 29 -> 27;
            case 30 -> 26;
            case 31 -> 52;
            case 32 -> 25;
            case 33 -> 44;
            case 34 -> 62;
            case 35 -> 35;
            case 36 -> 8;
            case 37 -> 13;
            case 38 -> 28;
            case 39 -> 32;
            case 40 -> 46;
            case 41 -> 33;
            case 42 -> 18;
            case 43 -> 17;
            case 44 -> 11;
            case 45 -> 60;
            case 46 -> 22;
            case 47 -> 20;
            case 48 -> 47;
            case 49 -> 56;
            case 50 -> 14;
            case 51 -> 59;
            case 52 -> 30;
            case 53 -> 61;
            case 54 -> 37;
            case 55 -> 3;
            case 56 -> 31;
            case 57 -> 39;
            case 58 -> 12;
            case 59 -> 53;
            case 60 -> 7;
            case 61 -> 9;
            case 62 -> 55;
            default -> 43;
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
        CipherUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_308() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u000b(u\";\u001b\u00172w~!\u000f\u00071<o%\u0007\u00014f\" \u0003\u00146<~,\u0000\u0000?`\"\u01b3";
        objectArray[1] = Boolean.TYPE;
        CipherUtil2.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "#\u00150Zy\u0000#\u0015'\u0006u\u000f9^'\u0018u\u001a>/uM&X";
        objectArray[3] = Integer.TYPE;
        CipherUtil2.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = "\u0012\r\u0000PN1\u000e\u0017\u0002\fT%\u001e\u0014I\u001dP-\u0018\u0011\u0013PU)\r\u0013I\fY*\u0019\u001a\u0015P\u0115";
        objectArray[5] = "Qo5vY.Z`$9$6Ig-p";
        objectArray[6] = "~Eiqt\u0018~E~-x\u0017d\u000e~3x\u0002c\u007f,n.I%";
        objectArray[7] = "\u0015}O\u0011\u000b!\u0015}XM\u0007.\u000f6XS\u0007;\bG\b\u0007Qq";
        objectArray[8] = "k;\u0013\u001bX3`4\u0002T9=k?\u0006\u000e";
        objectArray[9] = "Qa\u0014%)\u0010Qa\u0003y%\u001fK*\u0003g%\nL[T>|N";
        objectArray[10] = "1\u001d$\u0014]/1\u001d3HQ +V3VQ5,'a\n\u0005~";
        objectArray[11] = "\u001e_\"o)\\\u001e_53%S\u0004\u00145-%F\u0003egpr\rC\u001e5-%F\u0003egps\fB";
        objectArray[12] = Void.TYPE;
        CipherUtil2.listOfString_2[12] = "java/lang/Void";
        objectArray[13] = "\u000e\u001cCE k\u000e\u001cT\u0019,d\u0014WT\u0007,q\u0013&\u0006^|";
        objectArray[14] = ")r.\u0001UX)r9]YW399CYB4Hb\u001e\t";
        objectArray[15] = ".\u0004";
        objectArray[16] = "\u001aYBgVl\u0004QX(4p\u0003L";
        objectArray[17] = "u\u000f\"\u001aj\ru\u000f5Ff\u0002oD5Xf\u0017h5g\u00043P/N5Xf\u0017h5g\u00043P.";
        objectArray[18] = "5Q";
        objectArray[19] = "\u0017z";
        objectArray[20] = "\u0010wX `\u0007\u000e\u007fBo\u0002\u001d\u0019wB$";
        objectArray[21] = "@\u0004\f6;z\\\u001e\u000ej!nL\u001dE{&}JX\bw$bN\u0018\u000f6,wL\u0013\u001bl `A\u0005E\\ |_\u0017\u001f{!JW\u0015\u000eh=f@\u0018";
        objectArray[22] = "$\u001f/i2C/\u0010>&_G/\f\nmmZ+\u0010:m";
        objectArray[23] = "(l]V<\"(lJ\n0-2'J\u0014085V\u0018Ig~\u007f";
        objectArray[24] = "b]\u0005\u0015F\tb]\u0012IJ\u0006x\u0016\u0012WJ\u0013\u007fg@\u000b\u001bQ;";
        objectArray[25] = "\u0017}z*M$\u0015c3UR*\fjojN$\u0016i";
        objectArray[26] = Float.TYPE;
        CipherUtil2.listOfString_2[26] = "java/lang/Float";
        objectArray[27] = "b\u0005\u0017p\u001dVb\u0005\u0000,\u0011YxN\u00002\u0011L\u007f?QhH\u000f";
        objectArray[28] = "U w-YtU `qU{Ok`oUnH\u001a21\u0006)\fa`oUnH\u001a21\u0006)\u0003";
        objectArray[29] = "\n]H\u0006\\\u0012\n]_ZP\u001d\u0010\u0016_DP\b\u0017g\u000e\u0011\u0007K";
        objectArray[30] = "#\bmQn~?\u0012o\rtj/\u0011$\u001cpb)\u0014~Q}{%T\u007f\u000bug?TC\u000byf\u0019\u000ec\u0013o";
        objectArray[31] = "D,w~2YD,`\">V^g`<>CY\u00162bm\u0005\u001a";
        objectArray[32] = "'8&\u0011\u0006\u0018;\"$M\u001c\f+!o\\\u0018\u0004-$5\u0011\u001d\u00008&oM\u0011\u0003,/3\u0011$\u00048/-V\u001a\b\u0005+/^\u0013\b:";
        objectArray[33] = "#|}BG9*r~\u000b\u00044,rj\t\u00192ncy\u001cO:)}uBx3.wu\u001ez?0v|\u0005D3";
        objectArray[34] = "!\f[\u0006|\u0019!\fLZp\u0016;GLDp\u0003<6\u001e\u001a#Dx";
        objectArray[35] = "}J!\u0006Ao}J6ZM`g\u00016DMu`pl\u0019\u0014";
        objectArray[36] = "zV\u000e\u00119azV\u0019M5n`\u001d\u0019S5{glO\u000bl9";
        objectArray[37] = "\u0010U\u0014'\u00166\u0010U\u0003{\u001a9\n\u001e\u0003e\u001a,\roS;L{\u001d\\\u0001z\b\u0000H\u0004Q<";
        objectArray[38] = "3\u0003(-:73\u0003?q68)H?o6-.9j0g";
        objectArray[39] = "oH\u000f*[\u0011q@\u0015e8\u0005u";
        objectArray[40] = "wV0F\u001f&i^*\tW&sT2N^=3q3IR'tX(";
        objectArray[41] = "\b\u000f3h\u0013\\\r@\u0015{T[\u0016=1{XT\u000f";
        objectArray[42] = "=D\ns+36K\u001b<V&$Q\u0019\u007f";
        objectArray[43] = "<HwhqY Ru4kM0Q>%oE6Tdhb\\:\u0014q%`I I\u007f4p\u0002!_~\"f^}s]/{E=hu(gI!ni6f";
        objectArray[44] = "L9soL\fL9d3@\u0003Vrd-@\u0016Q\u00036p\u0016\\\u0013";
        objectArray[45] = "f]fGJwf]q\u001bFx|\u0016q\u0005Fm{g#Y\u0017/?\u001cq\u0005Fm{g#Y\u0017/0";
        objectArray[46] = "\u0010\u001bH_\u0002v\u0010\u001b_\u0003\u000ey\nP_\u001d\u000el\r!\r@Y*GZ_\u001d\u000el\r!\r@Y)N";
        objectArray[47] = "\n3Q\u0013\u007fN\u0014;K\\\"O\u00127F\u001f\u007fh\u0014 B\u0013<";
        objectArray[48] = "2\b\u001e%\u001c},\u0000\u0004j}x,\u0000\u0007*Sd";
        objectArray[49] = "V\t\f1CNH\u0001\u0016~.TP\u0004\u001f3\u0019RS\u0006";
        objectArray[50] = "N\u0006\u0000/>uN\u0006\u0017s2zTM\u0017m2oS<F5`";
        objectArray[51] = ";'pd\bH;'g8\u0004G!lg&\u0004R&\u001d6\u007fS\u0010";
        objectArray[52] = Double.TYPE;
        CipherUtil2.listOfString_2[52] = "java/lang/Double";
        objectArray[53] = "@\f~\u007fv\u0016@\fi#z\u0019ZGi=z\f]6;c+H\u001b";
        objectArray[54] = "^UPj\u0013\t^IP!\u0010\u0016FBE!\u0004WPTZj\r\u0010INYj\t\u0017[BT0\t\u0016_\tT%\f\u0015SFT/N:PK[&\u0001\u001aZnY\"\u000f";
        objectArray[55] = "V+*S1nJ1(\u000f+zZ2c\u0010*cP7c0*cP7\u0005\u0018/k\\+";
        objectArray[56] = "\u00154I|s\u0004\u00154^ \u007f\u000b\u000f\u007f^>\u007f\u001e\b\u000e\f`'Z";
        objectArray[57] = "X7\\FO3X7K\u001aC<B|K\u0004C)E\r\u0019X\u001am";
        objectArray[58] = "GA";
        objectArray[59] = "\u0014\"I5\u0010W\u0014\"^i\u001cX\u000ei^w\u001cM\t\u0018\f*K\u000bCc^w\u001cM\t\u0018\f*D\nM";
        objectArray[60] = "mC$u\u0013:9\u0014?\u0018\u042b\u0000eHyiK\u007f3\u0016\"{";
        objectArray[61] = "\u001du>'qWI\"%J\u0150m\u00150b+.\f\u001d%.7HTSq=,)\\F=!J";
        objectArray[62] = "nt+wMMt5>$\"\u000b\np42CNp%-4H'135*K]d*3!\"";
        objectArray[63] = "\u00018Ni7k\u0007o\u001eo^c\u0003)Gj2QQn\u001b=d\u0006P1^v,v\u0001:\u0019|^t^6Cbb?\t)\u001b\rd=\u00145K4\"\u007f\u000f)'\u007f'>\u0016k^j=t\rU\u001e<aw\u000f*Hb:eno\u001cw>jW)^l\"\u0006WmL4'~\u0013']6/\u0006WmVs7lQ/[u=\u0006^4\u0016w5\u007f\u0017;Nt^";
        objectArray[64] = "\fj\t/R\u0000\u000ft\u0015n<\u0007\rn\u0002/X\u0019w4\u001c*]\u0016\ra\u0005,V\u007fGnU)W\u0006\u000ea\r*<";
        objectArray[65] = "O4\u0013@7xVq\u0013BXvI!O\u0014\u000f$\u0013t\u001bGX{Q5F\u0005b{Sq[";
        objectArray[66] = "\u001dEp\u001a\u0005\u000e\fP E;\u0004\u0010Ur\u0014^\u007f\u0013L}BF\u0019\bKe\u0010;";
        objectArray[67] = ";qs\u0003\u001b0o&hn\u01d3\n6*n_@op6.U\"su%r\u0014A4u&`n\u001cns0c\u001eMe4:\u0011W]4k-p_HxwK+UXjfrm\u0017Cv\nq*\u0014Bf37h\u000f^\n5{x\u0001\u0012n1:q\u0013\"3;t`\u000f]ee/rn\u001b;5:p\u0011Men(\u0011T\u0019pj'(\u0012[kvK.\u0010P{dt`\u0010\u0018{\nq*\u0014Bf37h\u000f^\n:* \u0014Iss%x\u0017\"";
        objectArray[68] = "/\nt\u0014N\n'\u001f8\b(\u0017q.6\u000fI\ryuq\rQ\n\u007f\u000f$\u0014W\u0001\u0016";
        objectArray[69] = "7I?Y\"%?\\sED!cJa_(\u00131\u000b0\u0004|D5NxY->`W~RD\"r\u000emV :sGe8};0WgYu.|K\u0001";
        objectArray[70] = "\u0004oWv\u0003\u0001P8L\u001b\u0486;\t4J*X^O(\n :\u0005Q,NiJTZkD\u001b\u000bJ\fhG~EA\r85!\u0001AU9\fgCZIU\u000f @[YlIb[G5o\u000eaZW\f)LzF;\fi^%UUZ1S~F;_jI{\u000b\u0001L1Vp:\u0002JkT}[\n_'H\u001bPKW?Z&TGXi5+[\nO>LbTRLU";
        objectArray[71] = "\u0013i\u007fk\u0010}\u0017ep=\u007f.\u0018tym(}D\"!8\u007f*\t{wnB.\u0005t!";
        objectArray[72] = ";Q9r5\r3\u0006id\u0005\b5\u0016`mi:gW119mc\u0012ykl\u00176\u000b\u007f`\u0005\u000e!\u0013mw?\u000e#Wp\nfVa\u00120jn\u00011\u0004\u0000";
        objectArray[73] = "BJ\u0016\u001dR\u0005W\\VOi\u0003QD\u0017\u001d\u0012}IJ\u0005\u0017W\fX_UHi";
        objectArray[74] = "\tM\u0013f\u0012^]\u001a\b\u000b\u0137d\u0001FNzJ\u001bW\u0018\u0015h";
        objectArray[75] = "%\"9!yX<|e=\u001aZ (1,M\n}}jx\u001aP&)4#vIxu(";
        objectArray[76] = "\u001fSM@@\u001d\u0007R\u0004H.\u001c\u0014S\u0015KB.F\u0012D\u0016\u0011y\u001f\u0010\u0011RCA\u0005\u0010\u000fT.\u001aB\u0016\r\u001cN\u0012\u0015F\u001b,";
        objectArray[77] = ",Bz3Nk*\u0015*5'c.Ss0KQ|\u0014/g\u0017\u0006}Kj,Uv,@-&'i:D+%Zg-\u0017rWG|~\u001e\u007fn\u001f};D\u0013gF79Dj.Io:/";
        objectArray[78] = "d'%KJFbpuM#Nf6,HO|4qp\u001f\u001f+5.5TQ[d%r^#\u0012tt-IB\u001aa81/\u001a\u0010t()BCKnz2/BOf.#MD\u001300LNGFo%.H\u001b\u0010qJ-KNOd(+\u0017\u0018Q\u000bpwUCG265N_+1q6OO\u0012w3-S#\u001100,C\u001aWr+0/\u0013J:0'VZEb3L";
        objectArray[79] = "~9\u000e\u0012FM*n\u0015\u007f\u030cwv|R\u001e\u0019\u0016~i\u001e\u0002\u007fN~<\u001d\u001e\u0000\u0018 g\u000f\u007f";
        objectArray[80] = "Qb\u001f\nIKY5O\u001cyN_%F\u0015\u0015|\rd\u0017IF+Qb\u001f\nIKY5O\u001cy";
        objectArray[81] = "U@E%8{\u0013\\\u0005/Z{\u0004]Zs6IV\u001a\u0006$b\u001eWECo(n\u0006N\u0004eZ/\u0018\u0018\u0007f?a\u0013\u0019W\u0014`%\u0013AV-&g\b]:.ad\tM\u0003h#\u007f\u0015!\u0000/ ~\u0005\u0018Fm;bi\u0018\u0006\u007fdq\u0007N^r?biK\u0005h:/SX^w1\u001eP^\u0004u<\u007fXKHiZt\u0019CP{gp\u0015L\u0006\u0014j\u007fX[Qm#p\u0000X:";
        objectArray[82] = "5\"R\u001cM^auIq\u001dd5$VHM\u000eo`\u000e\u000etU8~\tH\u001e\u000f|&Oq";
        objectArray[83] = ":-_<3ort\\`#\u000elzN\u001a5tyzT-\u0012ce{_+\u0005h\u007fvN H78{\b r>byI?H";
        objectArray[84] = "Q*:\\9*\u0005}!1R\u0010Y,3\u000fo~\u000ft>T|\u0010Y,3\u000fo~\u000ft>T|\u0010";
        objectArray[85] = "x^>Z\u0002n~\tn\\kfzO7Y\u0007T(\bk\u0001Z\u0003)W.E\u0019sx\\iOkbs^3Q\td/\b->\u0001<kSf\u0004\u0012gtXW\u000e\n2mX.G\u0005jn3";
        objectArray[86] = "\\NafHMT\u00191pxHR\t8y\u0014z\u0000Hi%H-Y\t`r\u0016IA\b)zx";
        objectArray[87] = "/\u0005{-w|z\u001c}&\u001ex}\u0019\u007f!Yh\u0014C8%``v\u0017o'~\u0006/\u0005{-w|z\u001c}&\u001e";
        objectArray[88] = "u{\u00075f5n|\u001fg\u001b=k~\tDz)qdezf.:$\tuf.2\u0018";
        objectArray[89] = "\u000e/\u0001i4u\rfE&\u0005\u016bk1B<{aS+B\"}";
        objectArray[90] = "\u001fyUEt]J`SN\u001d[CEK[p]ohWI\u001dKZ1VZ-\u0016CgU$&_]`E^sF[k,";
        objectArray[91] = "#\u000b\u0011}2\"e\u0017QwP\"r\u0016\u000e+<\u0010 QR}lGf\u0015\u0000/*$!\u0015\u0003=Py{\u0013\u0015> (pT\u001fLi8!\u000b\b-a-m\u0017nvk=\u007f\u0006W0)&cjTw*'sS\u001251;\u001fU^%?w{Q\u001f,-G&[Q=18p\u0005\n/P~.U\u001f-/(p\u000e\rLj|e\n\u0002u,>~\u0016ns.5n\u0004Q=.}njTw*'sS\u001251;\u001fZ\u000f}*,f\u0013\u0000%)G";
        objectArray[92] = "wfOpZ\u0018xfOxf\u0013}VV;\u000bt9![>\u0000\u0016mvY fJ=rL&\u0004\u001ejpR@";
        objectArray[93] = "*#@s\u007f^r%C~z,rah|gG~~Gxm,*+\u001cd`S|uGv\u0001";
        objectArray[94] = "\\{\u000b^\u0019sImK\f\"`At\u000fN^fg\u007f>YYf@mw\r\u0018bXw\u0015YO`F\u0011\rOD3Ep\u0013ONk&/MZ\\mD{\u001aXB\u000b";
        objectArray[95] = "0\u00106R\u0011(6GfTx 2\u0001?Q\u0014\u0012`Fc\u0006EEa\u0019&M\n50\u0012aGx;c\u00121\u000b\u0017)5D66H$n\u00074O\u0001+6\u0004_";
        objectArray[96] = "\u000e\u0013g3HC\bD75!K\f\u0002n0My^E2g\u001a._\u001aw,S^\u000e\u00110&!\u0017\u001e@o1@\u001f\u000b\fsW^\u001f\u001d\u001e47]S\u000fB\u000eg@\u001f\u001b\u0015w.OG\u0018~";
        objectArray[97] = "\u0007`\u007f$\u0003^S7dI\u03a4d\fag)V]J#|5";
        objectArray[98] = "!~\u0013\u000bOI6bXK\u007fUL<\u001bH\u001e\u00106i\u0002N\u0015yw\u007f\u001aP\u0016\u0003\"f\u001c[\u007f";
        objectArray[99] = "E8Kz\u00075Fq\u000f56\u00ae &\b/H!\u0018<\b1N";
        objectArray[100] = "\u001b[J@1[\u001d\f\u001aFXS\u0019JCC4aK\r\u001f\u001bh6JRZ_*F\u001bY\u001dUXW\u0010[GK:QL\rY$9R\u0019RLF?\u000eOL#\\f\f\u001d_\u001eO*U\u001f6\u001a\u0015gG\u0015ILK<UtN]\u001a)\rOICV36N\rYD4\u000f\bOBXX\fOLCHaJ\rW_$b\r\u000eVO\u001d$O\u0015J#\u001ecL\u0014Z\u001aX!W\b6\u0013EiL\u001fOZJ1Ot";
        objectArray[101] = "\u001d+!P_QI|:=\u013dk\u0010p<\f\u0004\u000eVl|\u0006fV\u0010z8\u0005\u0005\u000e\u0015w3=XQEo%_\f\u0006GqC\u0003\u0002\u0012Wc3R\tU]\u0011zBX\nJprW\u0014\u0016,+xG\u0006\u0007\u0015m:\\\u001ak\u0016*9]\nRPh\"AfQ\u0017k#Q_\u0017Up?=Y[E~sY]\u001aLlC\u0007]\u0011L}zA\u001f\nP\u0011|C\u0014\u001aB.2C\\\u001a,!\"\f\u001c\u0000Uh-T\u001fk";
        objectArray[102] = "M*_\u0018i~\u0005s\\Dy\u001f\u0013vh\u0018ts\u0019j\u007f\u0013n~\bat\u001cwr\by]u+$\u0018*CO\"~\u001ak\\u`fLh\f\fu|\u0006s2Kvf\u000fbB\u001a}!\u0005\u0010]\u0018{{\u001d}[O+}t*\t\u000frsMlK\u0014n\u001fM)Q\u0013lm\u0015/R\u001ei\u001fN+H\u0015~&\biS\t\u0012m\r(JKkx\u0017bQu";
        objectArray[103] = "o@Xr_u)\\\u0018x=u>]G$QGl\u001a\u001br\u0005\u0010n\u001dL8\u0005s6\u0018A3=.iHY%_z>JGC\u0003t*ZU3R\u007fmP'zB.2GFrWb.!\u001dxGp?\u0018[:\\lS\u001b\u001c9]|j]^\"A\u0010i\u001a]#Q)/XF?=/cHHsY+\"AZC\u0007+)AKzAi2]'|Cb\"O\u00182C*\"!\u0017\"\fj8X^-TiS";
        objectArray[104] = ",#5!Emxt.L\u01ccW$fi-\u001a6,s%1|nb'6*\u001dfwk*L";
        objectArray[105] = "\u0018@\u000b\u0003\u0002\u0018\u0000AB\u000bl\u0012\u001fQW\u0003;BE\r\u0003Pl\u0006\u0014@^T\u0014\u0013\u0002\u0000\f";
        objectArray[106] = "u0V5\u0004~sg\u00063mvw!_6\u0001D%f\u0002k\\\u0013 fE1\u0001*f$^-m/{\"\u000e3\bigb\u0004Q";
        objectArray[107] = "\u0006~\u001b$S\u0002\u000e)K2c\u0007\b9B;\u000f5Zx\u0013fSb\u0006~\u001b$S\u0002\u000e)K2c";
        objectArray[108] = "V'ON%>Pp\u001fHL6T6FM \u0004\u0006v\u001d\u0013qS\u0000w\u001bG>4Wr]U>S\t+\u0017P'*@$OSL";
        objectArray[109] = "H4s@F%\u001cch-\u0149\u001f\u0016cxI\u0016r\u00104(O";
        objectArray[110] = "\"JB;?~$\u001d\u0012=Vv [K8:Dr\u001c\u0017oo\u0013sCR$$c\"H\u0015.Vr4\u0018\u0017/(z6\u001bV_l(7GGf*j,[+emi-K\u0012#/r1'\u0011d,s!\u001eW&7oM\u0017Jn,x4^E6/\u0013";
        objectArray[111] = "\u0002XX\u0001!hV\u000fCljR\n\u001d\u0004\r~3\u0002\bH\u0011";
        objectArray[112] = "W~lDsc_)<RCfY95[/T\u000bxd\u0007x\u0003P\"9] oI|eAC`\u000f|-\f#hX,;<";
        objectArray[113] = "6\u0001\u0000{\u0014>0VP}}64\u0010\tx\u0011\u0004fWU/CSg\b\u0010d\u000f#6\u0003Wn}-:\n\u0011z\u0012b+\u001c\u0007\u001fM2h\u0016\u0002f\u0004=0\u0015i";
        objectArray[114] = "D\u001f\u0019J.TK\u001f\u0019B\u0012]]\u001ad\u0000n^\f\u0001\u0005\u001enTTb\u0014\u0007o\b\b\u000e\u001b\u0007o\u00004";
        objectArray[115] = "d1L5\u0004{$\"\u0011ba\u051e_a\u000b|\u0000o%4\u0012z\u000b\u0006";
        objectArray[116] = "\u001dxcCG\\HaeH.MAffKO@]\u0000tM\u0017B\u001c:$PGX&9+\u001d_GYouFM&";
        objectArray[117] = "$v\u0016M\u0013%p!\r \u026c\u001fo&\bM\u0011gz0H\u001f";
        objectArray[118] = "9Rb\u000bT\u001b8\u0011b\u00002\u00168\u0013ZKW\u001c9\u0001%HI\u0000x";
        objectArray[119] = "\fj\n5G7Qs\\69]'SfOUyPnD\u007f\b`\u0006m";
        objectArray[120] = "&\u001c\u0007#Nt`\u000bX73t7\u00103(Uw7\u00162(Of\"l\u000f9\u000bw4\b\u00178B\u007fZ";
        Object[] objectArray2 = objectArray;
        objectArray[121] = "$`y7Bf,7)!rc*' (\u001eQxfqtO\u0006$`y7Bf,7)!r";
    }

    private static Class calcClass_283(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil2.calcInt_321(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_849(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_850(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_851(long l, long l2) {
        int n = CipherUtil2.calcInt_321(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil2.calcClass_283(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil2.calcClass_283(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil2.calcField_849(clazz3, string2, clazz2)) != null) {
                    CipherUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil2.calcField_850(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil2.calcClass_283(615854504885345L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_849(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_850(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_851(long l, long l2) {
        int n = CipherUtil2.calcInt_321(l, l2);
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
                clazz3 = CipherUtil2.calcClass_283(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil2.calcClass_283(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil2.calcMethod_849(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil2.calcClass_283(615854504885345L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil2.calcMethod_850(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil2.calcClass_283(615854504885345L, 0L);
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

    private static MethodHandle calcMethodHandle_283(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'y' || c == 'e' || c == 'M' || c == '\u00db') {
                field = CipherUtil2.calcField_851(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'y' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'M' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil2.calcMethod_851(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_348(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil2.calcMethodHandle_283(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_368(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil2.class, "calcObject_347", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil2.class, "calcObject_348", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

