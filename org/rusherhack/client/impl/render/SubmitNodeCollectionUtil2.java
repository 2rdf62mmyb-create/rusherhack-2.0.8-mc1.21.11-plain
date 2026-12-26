/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BlockStateModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.block.MovingBlockRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.IdentifierException;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.Model;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.world.item.ItemDisplayContext;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.SubmitNodeStorageUtil;
import org.rusherhack.client.impl.render.VertexConsumerStringData;
import org.rusherhack.local.LocalAccess;

public final class SubmitNodeCollectionUtil2
extends SubmitNodeCollection {
    public final /* synthetic */ SubmitNodeStorageUtil submitNodeStorageUtil;
    private final OrderedSubmitNodeCollector OrderedSubmitNodeCollector;
    private final OrderedSubmitNodeCollector class_11785_1;
    private static final long longValue = VectorUtil.calcUtil3_2(-2430932974430537056L, 4577063944441819135L, MethodHandles.lookup().lookupClass()).calcLong_10(234182954456098L);
    private static final Object[] listOfObject = new Object[54];
    private static final String[] listOfString = new String[54];

    public void method_73483(PoseStack class_45872, RenderType class_19212, SubmitNodeCollector.class_11660 object) {
        block3: {
            OrderedSubmitNodeCollector class_117852;
            block2: {
                long l = longValue ^ 0x207586B980L;
                String string = VertexConsumerStringData.getString();
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil2 = submitNodeCollectionUtil22;
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil22 = object;
                Object object2 = object = submitNodeCollectionUtil2;
                object2.OrderedSubmitNodeCollector.method_73483(class_45872, class_19212, (SubmitNodeCollector.class_11660)submitNodeCollectionUtil22);
                class_117852 = object2.class_11785_1;
                if (string == null) break block2;
                if (class_117852 == null) break block3;
                class_117852 = object.class_11785_1;
            }
            class_117852.method_73483(class_45872, class_19212, (SubmitNodeCollector.class_11660)submitNodeCollectionUtil22);
        }
    }

    private SubmitNodeCollectionUtil2(SubmitNodeStorageUtil object, OrderedSubmitNodeCollector class_117852, OrderedSubmitNodeCollector class_117853) {
        SubmitNodeCollectionUtil2 submitNodeCollectionUtil2 = object2;
        Object object2 = object;
        Object object3 = object = submitNodeCollectionUtil2;
        ((SubmitNodeCollectionUtil2)((Object)object)).submitNodeStorageUtil = object2;
        super((SubmitNodeStorage)object2);
        ((SubmitNodeCollectionUtil2)((Object)object3)).OrderedSubmitNodeCollector = class_117852;
        ((SubmitNodeCollectionUtil2)((Object)object3)).class_11785_1 = class_117853;
    }

    public void method_73478(PoseStack class_45872, float f, float f2, FormattedCharSequence class_54812, boolean bl, Font.class_6415 class_64152, int n, int n2, int n3, int n4) {
        block3: {
            OrderedSubmitNodeCollector class_117852;
            int n5;
            block2: {
                long l = longValue ^ 0x5C2EAB44B81EL;
                String string = VertexConsumerStringData.getString();
                n5 = n4;
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil2 = this;
                class_117852 = submitNodeCollectionUtil2.class_11785_1;
                if (string == null) break block2;
                if (class_117852 == null) break block3;
                class_117852 = submitNodeCollectionUtil2.class_11785_1;
            }
            class_117852.method_73478(class_45872, f, f2, class_54812, bl, class_64152, n, n2, n3, n5);
        }
    }

    public void method_73482(PoseStack class_45872, @Nullable Vec3 VanillaChestLoot, int n, Component class_25612, boolean bl, int n2, double d, CameraRenderState object) {
        block3: {
            OrderedSubmitNodeCollector class_117852;
            block2: {
                long l = longValue ^ 0x1D4909861A6DL;
                String string = VertexConsumerStringData.getString();
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil2 = submitNodeCollectionUtil22;
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil22 = object;
                object = submitNodeCollectionUtil2;
                class_117852 = object.class_11785_1;
                if (string == null) break block2;
                if (class_117852 == null) break block3;
                class_117852 = object.class_11785_1;
            }
            class_117852.method_73482(class_45872, VanillaChestLoot, n, class_25612, bl, n2, d, (CameraRenderState)submitNodeCollectionUtil22);
        }
    }

    public void method_73494(ModelPart class_6302, PoseStack class_45872, RenderType class_19212, int n, int n2, @Nullable TextureAtlasSprite DropChances, boolean bl, boolean bl2, int n3, @Nullable ModelFeatureRenderer.class_11792 class_117922, int n4) {
        block3: {
            OrderedSubmitNodeCollector class_117852;
            int n5;
            block2: {
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil2;
                long l = longValue ^ 0x7E38B4F9279DL;
                String string = VertexConsumerStringData.getString();
                n5 = n3;
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil22 = submitNodeCollectionUtil2 = this;
                submitNodeCollectionUtil22.OrderedSubmitNodeCollector.method_73494(class_6302, class_45872, class_19212, n, n2, DropChances, bl, bl2, n5, null, submitNodeCollectionUtil2.submitNodeStorageUtil.intValue);
                class_117852 = submitNodeCollectionUtil22.class_11785_1;
                if (string == null) break block2;
                if (class_117852 == null) break block3;
                class_117852 = submitNodeCollectionUtil2.class_11785_1;
            }
            class_117852.method_73494(class_6302, class_45872, class_19212, n, n2, DropChances, bl, bl2, n5, class_117922, n4);
        }
    }

    public void method_73488(PoseStack class_45872, EntityRenderState class_100172, Quaternionf object) {
        block3: {
            OrderedSubmitNodeCollector class_117852;
            block2: {
                long l = longValue ^ 0x5984994B5C49L;
                String string = VertexConsumerStringData.getString();
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil2 = submitNodeCollectionUtil22;
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil22 = object;
                object = submitNodeCollectionUtil2;
                class_117852 = object.class_11785_1;
                if (string == null) break block2;
                if (class_117852 == null) break block3;
                class_117852 = object.class_11785_1;
            }
            class_117852.method_73488(class_45872, class_100172, (Quaternionf)submitNodeCollectionUtil22);
        }
    }

    public void method_73481(PoseStack class_45872, BlockState class_26802, int n, int n2, int n3) {
        block3: {
            OrderedSubmitNodeCollector class_117852;
            int n4;
            block2: {
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil2;
                long l = longValue ^ 0x7BE030D1406EL;
                String string = VertexConsumerStringData.getString();
                n4 = n2;
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil22 = submitNodeCollectionUtil2 = this;
                int n5 = submitNodeCollectionUtil2.submitNodeStorageUtil.intValue;
                int n6 = n4;
                int n7 = n;
                BlockState class_26803 = class_26802;
                PoseStack class_45873 = class_45872;
                OrderedSubmitNodeCollector class_117853 = submitNodeCollectionUtil22.OrderedSubmitNodeCollector;
                class_117853.method_73481(class_45873, class_26803, n7, n6, n5);
                class_117852 = submitNodeCollectionUtil22.class_11785_1;
                if (string == null) break block2;
                if (class_117852 == null) break block3;
                class_117852 = submitNodeCollectionUtil2.class_11785_1;
            }
            int n8 = n3;
            int n9 = n4;
            int n10 = n;
            BlockState class_26804 = class_26802;
            PoseStack class_45874 = class_45872;
            OrderedSubmitNodeCollector class_117854 = class_117852;
            class_117854.method_73481(class_45874, class_26804, n10, n9, n8);
        }
    }

    public void method_73480(PoseStack class_45872, ItemDisplayContext DeathMessageType, int n, int n2, int n3, int[] nArray, List<BakedQuad> list, RenderType class_19212, ItemStackRenderState.class_10445 object) {
        block3: {
            OrderedSubmitNodeCollector class_117852;
            block2: {
                long l = longValue ^ 0x7943311FF4A1L;
                String string = VertexConsumerStringData.getString();
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil2 = submitNodeCollectionUtil22;
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil22 = object;
                Object object2 = object = submitNodeCollectionUtil2;
                object2.OrderedSubmitNodeCollector.method_73480(class_45872, DeathMessageType, n, n2, object.submitNodeStorageUtil.intValue, nArray, list, class_19212, (ItemStackRenderState.class_10445)submitNodeCollectionUtil22);
                class_117852 = object2.class_11785_1;
                if (string == null) break block2;
                if (class_117852 == null) break block3;
                class_117852 = object.class_11785_1;
            }
            class_117852.method_73480(class_45872, DeathMessageType, n, n2, n3, nArray, list, class_19212, (ItemStackRenderState.class_10445)submitNodeCollectionUtil22);
        }
    }

    public void method_73479(PoseStack class_45872, float f, List<EntityRenderState.class_11680> object) {
        block3: {
            OrderedSubmitNodeCollector class_117852;
            block2: {
                long l = longValue ^ 0x640AB8E7B92BL;
                String string = VertexConsumerStringData.getString();
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil2 = object2;
                Object object2 = object;
                object = submitNodeCollectionUtil2;
                class_117852 = ((SubmitNodeCollectionUtil2)((Object)object)).class_11785_1;
                if (string == null) break block2;
                if (class_117852 == null) break block3;
                class_117852 = ((SubmitNodeCollectionUtil2)((Object)object)).class_11785_1;
            }
            class_117852.method_73479(class_45872, f, (List)object2);
        }
    }

    public void method_73486(PoseStack class_45872, EntityRenderState.class_10018 object) {
        block3: {
            OrderedSubmitNodeCollector class_117852;
            block2: {
                long l = longValue ^ 0x31D29C7EB0A0L;
                String string = VertexConsumerStringData.getString();
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil2 = submitNodeCollectionUtil22;
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil22 = object;
                object = submitNodeCollectionUtil2;
                class_117852 = object.class_11785_1;
                if (string == null) break block2;
                if (class_117852 == null) break block3;
                class_117852 = object.class_11785_1;
            }
            class_117852.method_73486(class_45872, (EntityRenderState.class_10018)submitNodeCollectionUtil22);
        }
    }

    public void method_74315(SubmitNodeCollector.class_11947 object) {
        block3: {
            OrderedSubmitNodeCollector class_117852;
            block2: {
                long l = longValue ^ 0xD8844A4356DL;
                String string = VertexConsumerStringData.getString();
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil2 = submitNodeCollectionUtil22;
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil22 = object;
                object = submitNodeCollectionUtil2;
                class_117852 = object.class_11785_1;
                if (string == null) break block2;
                if (class_117852 == null) break block3;
                class_117852 = object.class_11785_1;
            }
            class_117852.method_74315((SubmitNodeCollector.class_11947)submitNodeCollectionUtil22);
        }
    }

    public void method_73484(PoseStack class_45872, RenderType class_19212, BlockStateModel class_10872, float f, float f2, float f3, int n, int n2, int n3) {
        block3: {
            OrderedSubmitNodeCollector class_117852;
            int n4;
            block2: {
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil2;
                long l = longValue ^ 0x3D6C2806756L;
                String string = VertexConsumerStringData.getString();
                n4 = n2;
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil22 = submitNodeCollectionUtil2 = this;
                submitNodeCollectionUtil22.OrderedSubmitNodeCollector.method_73484(class_45872, class_19212, class_10872, f, f2, f3, n, n4, submitNodeCollectionUtil2.submitNodeStorageUtil.intValue);
                class_117852 = submitNodeCollectionUtil22.class_11785_1;
                if (string == null) break block2;
                if (class_117852 == null) break block3;
                class_117852 = submitNodeCollectionUtil2.class_11785_1;
            }
            class_117852.method_73484(class_45872, class_19212, class_10872, f, f2, f3, n, n4, n3);
        }
    }

    public void method_73485(PoseStack class_45872, MovingBlockRenderState object) {
        block3: {
            OrderedSubmitNodeCollector class_117852;
            block2: {
                long l = longValue ^ 0x3CA608FA4738L;
                String string = VertexConsumerStringData.getString();
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil2 = submitNodeCollectionUtil22;
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil22 = object;
                Object object2 = object = submitNodeCollectionUtil2;
                object2.OrderedSubmitNodeCollector.method_73485(class_45872, (MovingBlockRenderState)submitNodeCollectionUtil22);
                class_117852 = object2.class_11785_1;
                if (string == null) break block2;
                if (class_117852 == null) break block3;
                class_117852 = object.class_11785_1;
            }
            class_117852.method_73485(class_45872, (MovingBlockRenderState)submitNodeCollectionUtil22);
        }
    }

    public <S> void method_73490(Model<? super S> class_38792, S s, PoseStack class_45872, RenderType class_19212, int n, int n2, int n3, @Nullable TextureAtlasSprite object, int n4, @Nullable ModelFeatureRenderer.class_11792 class_117922) {
        block3: {
            OrderedSubmitNodeCollector class_117852;
            block2: {
                long l = longValue ^ 0x78FE572B7F12L;
                String string = VertexConsumerStringData.getString();
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil2 = submitNodeCollectionUtil22;
                SubmitNodeCollectionUtil2 submitNodeCollectionUtil22 = object;
                Object object2 = object = submitNodeCollectionUtil2;
                object2.OrderedSubmitNodeCollector.method_73490(class_38792, s, class_45872, class_19212, n, n2, n3, (TextureAtlasSprite)submitNodeCollectionUtil22, object.submitNodeStorageUtil.intValue, null);
                class_117852 = object2.class_11785_1;
                if (string == null) break block2;
                if (class_117852 == null) break block3;
                class_117852 = object.class_11785_1;
            }
            class_117852.method_73490(class_38792, s, class_45872, class_19212, n, n2, n3, (TextureAtlasSprite)submitNodeCollectionUtil22, n4, class_117922);
        }
    }

    static {
        SubmitNodeCollectionUtil2.doVoid_337();
    }

    private static IdentifierException calcclass_151_156(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_350(long l, long l2) {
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
            case 0 -> 50;
            case 1 -> 11;
            case 2 -> 53;
            case 3 -> 13;
            case 4 -> 15;
            case 5 -> 30;
            case 6 -> 40;
            case 7 -> 41;
            case 8 -> 8;
            case 9 -> 38;
            case 10 -> 44;
            case 11 -> 22;
            case 12 -> 61;
            case 13 -> 10;
            case 14 -> 43;
            case 15 -> 48;
            case 16 -> 59;
            case 17 -> 36;
            case 18 -> 23;
            case 19 -> 16;
            case 20 -> 57;
            case 21 -> 7;
            case 22 -> 60;
            case 23 -> 32;
            case 24 -> 29;
            case 25 -> 27;
            case 26 -> 14;
            case 27 -> 46;
            case 28 -> 31;
            case 29 -> 35;
            case 30 -> 6;
            case 31 -> 2;
            case 32 -> 28;
            case 33 -> 37;
            case 34 -> 62;
            case 35 -> 26;
            case 36 -> 63;
            case 37 -> 12;
            case 38 -> 58;
            case 39 -> 56;
            case 40 -> 18;
            case 41 -> 33;
            case 42 -> 17;
            case 43 -> 45;
            case 44 -> 24;
            case 45 -> 1;
            case 46 -> 51;
            case 47 -> 54;
            case 48 -> 3;
            case 49 -> 4;
            case 50 -> 39;
            case 51 -> 47;
            case 52 -> 19;
            case 53 -> 34;
            case 54 -> 52;
            case 55 -> 55;
            case 56 -> 0;
            case 57 -> 42;
            case 58 -> 5;
            case 59 -> 9;
            case 60 -> 20;
            case 61 -> 25;
            case 62 -> 21;
            default -> 49;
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
        SubmitNodeCollectionUtil2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_337() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "7OH]9\u000b+UJ\u0001#\u001f;V\u0001\u0010'\u0017=S[]\"\u0013(Q\u0001\u0001.\u0010<X]]\u04d6";
        objectArray[1] = "\u001f\u000fGb}a\u001f\u000fP>qn\u0005DP q{\u00025\u0002y!";
        objectArray[2] = "\f\u0000T\u001c\u0014H\f\u0000C@\u0018G\u0016KC^\u0018R\u0011:\u0011\u0003N\u0019W";
        objectArray[3] = "K4CJC*W.A\u0016Y>G-\n\u0007]6A(PJX2T*\n\u0016T1@#VJ\u0118";
        objectArray[4] = "eg)KBbnh8\u0004?z}o1M";
        objectArray[5] = "44\r\u0006_H44\u001aZSG.\u007f\u001aDSR)\u000eM\u001d\n\u0016";
        objectArray[6] = "j\u000b?\u000bz*j\u000b(Wv%p@(Iv0w1s\u0014&";
        objectArray[7] = Integer.TYPE;
        SubmitNodeCollectionUtil2.listOfString[7] = "java/lang/Integer";
        objectArray[8] = "5\u0017";
        objectArray[9] = "U$\u001a\u0019X~K,\u0000V:bL1";
        objectArray[10] = "5Y09TI5Y'eXF/\u0012'{XS(cu.\u000b\u0011";
        objectArray[11] = "\u001bb\u001dcST\u001bb\n?_[\u0001)\n!_N\u0006XX}\n\tA#\n!_N\u0006XX}\n\t@";
        objectArray[12] = Void.TYPE;
        SubmitNodeCollectionUtil2.listOfString[12] = "java/lang/Void";
        objectArray[13] = "N\u007fbVRbRe`\nHvBf+\u001bL~DcqVIzQa+\nEyEhwV\u044a";
        objectArray[14] = "@\u0006\u001eN\u001eL@\u0006\t\u0012\u0012CZM\t\f\u0012V]<[QE\u0010\u0017G\t\f\u0012V]<[QJ\u0011\u0019";
        objectArray[15] = Float.TYPE;
        SubmitNodeCollectionUtil2.listOfString[15] = "java/lang/Float";
        objectArray[16] = "}<#4+4}<4h';gw4v'.`\u0006b.~l";
        objectArray[17] = Boolean.TYPE;
        SubmitNodeCollectionUtil2.listOfString[17] = "java/lang/Boolean";
        objectArray[18] = "uKQ`z~uKF<vqo\u0000F\"vdhq\u0016| 3xBD=dH-\u001a\u0014{";
        objectArray[19] = "b)1\u0005a\u0002b)&Ym\rxb&Gm\u0018\u007f\u0013v\u0013;R";
        objectArray[20] = "\u00174JW% \u001c;[\u0018D.\u00170_B";
        objectArray[21] = "J}(r\rVJ}?.\u0001YP6?0\u0001LWGmlU\u0007";
        objectArray[22] = "*v ,)x*v7p%w0=7n%b7Le3r)w77n%b7Le3s(v";
        objectArray[23] = "a\u001b(E$.a\u001b?\u0019(!{P?\u0007(4|!mZ\u007fr6Z?\u0007(4|!mZ\u007fq?";
        objectArray[24] = "\u001f.\u0018\n^~\u001f.\u000fVRq\u0005e\u000fHRd\u0002\u0014]\u0014\u0003&F";
        objectArray[25] = "\nRa9=Z\bL(F\"T\u0011Ety>Z\u000bF";
        objectArray[26] = "\u001aC4d@N\u001aC#8LA\u0000\b#&LT\u0007yr|\u0015\u0017";
        objectArray[27] = "\u0001tfR|Y\u0001tq\u000epV\u001b?q\u0010pC\u001cN$O!";
        objectArray[28] = "Z\u001b\bk\u007fbZ\u001b\u001f7sm@P\u001f)sxG!Nq!";
        objectArray[29] = "!v\"k3,!v57?#;=5)?6<Ldpht";
        objectArray[30] = Double.TYPE;
        SubmitNodeCollectionUtil2.listOfString[30] = "java/lang/Double";
        objectArray[31] = "\\\u001aff6=\\\u001aq::2FQq$:'A #zkc\u0007";
        objectArray[32] = " Rghw& Rp4{):\u0019p*{<=h\"w-v\u007f";
        objectArray[33] = "e\\m\u0003(]e\\z_$R\u007f\u0017zA$Gxf(\u001du\u0005<\u001dzA$Gxf(\u001du\u00053";
        objectArray[34] = "&+\u000f\"&3&+\u0018~*<<`\u0018`*);\u0011J<sm";
        objectArray[35] = "!Qb%'ntHw\u0015uT#\u00035~no`C1g\u001cm!\u0004bg'.a\u0000{\u0015";
        objectArray[36] = "[N^\\'=\u001c\u001eH\u001aV6\u000f\\P\u0005:\u0004]\u001b\fRmS^\u001bH\u0010o9\u0004K\f\u0004Vl\u000fKS].3\u001eE\u0001b9l\u001cEZ\u0001f)\u001fB0R6j\u001fBO\u001a;b\u0000 ";
        objectArray[37] = "\u0015vU4ckR&Cr\u0012`Ad[m~R\u0013#\u0007:+\u0005\u0010#Cx+oJs\u0007l\u0012d@#\u0002xo9\u001ce\u0002\n.xJi\u0007khlJ(;6oc]$Zp{c\u001c\u0018\u0007wtt\u0010yAct5,([3ogS`V;p\u0005";
        objectArray[38] = "\u000e\t\u0001<=BIY\u0017zLIZ\u001b\u000fe {\b\\S3p,U\u000b^h)\u0015\\W\u001ezL\u0010\f\u001f\u001d;&J\\[\t\u0002sA\\\u0004Pz,PRVo>1JF[\u000ex%J\u0007gS\u007f*]\u000b\u0006\u0015k*\u001c7\tVs<P\\\rW`u,\\\fP;tPU\f\u0004xLG\\XV:0N\\\f\u0015\u0002pQQ\u0016Sc6EQWol}\\RW\u000fh(\u0014KgS\u007f*]\u000b\u0006\u0015k*\u001c7W\u000f;1NH\u001f\u00023.,";
        objectArray[39] = "\u0016a{T~\u0011Q1m\u0012\u000f\u001aBsu\rc(\u00104)Z2\u007f\u00134m\u00186\u0015Id)\f\u000f\u001aNl{\u00141\u001bNe~j?\u001f\u0016rw\u0015w\u0012\u001em\u0015";
        objectArray[40] = "`\"\u001e\"\u0018S'r\bdiX40\u0010{\u0005jfwL,S=ew\bnPW?'Lzi_'r\u0016y\u000b\u0005;7\u0016\u001cU@?=L}\u0013T?|p\u007f\u0002@++\n,\u0012R`L\u001bwV\u0004a0\u0012w\u0002GYp\rz\u0018\u000186\u0019zY=:<M'R]c3\u001fxiXb=Hc\u0002X5s\f\u001cY]`1\u0012c\u0011Ph.p";
        objectArray[41] = "\\\u0000ZCFD\u001bPL\u00057O\b\u0012T\u001a[}ZR\u000fD\n*T\u001cID\tV\u0007\n\t\u00077\u001a\u0005WI\u001fHR\b_V}";
        objectArray[42] = ",@\u0015*K0yY\u0000\u001a\u01f4\n.G\u0010$\u0001di\u0017\u0006b";
        objectArray[43] = "w`?nP#00)(!(#r17M\u001aq5mo\u0010Mr5)\"\u0018'(em6!$,6i\"O#1v=P\u001f/%c/0_0/pQ`At3l.(L|,\u000e";
        objectArray[44] = "-}p\u000e\u0019oxde>\u014fU/zu\u0000S;h*cF";
        objectArray[45] = "IM\u000fV\\pBM\u001bU;\u0555s\u0017NVXrN@\u0001VDM";
        objectArray[46] = "<j#K^c{:5\r/hhx-\u0012CZ:?qE\u0017\r9?5\u0007\u0016gcoq\u0013/1b|)\u000f\u0017rwe?u\u0013pcuq\u0014Udc4MIRkt8,\u000fFk5\u0004q\bI|9e7\u001cI=\u00059?\u001aAju{}\n\u0011\r;f&\u0018Qm{y,\u000b/2ho.JWmya|u\u001fd5h7\u000fOta}MEO4xf2\rB<g\u0004";
        objectArray[47] = "C\u001d\u0018x\u001fF\u0004M\u000e>nM\u0017\u000f\u0016!\u0002\u007fEHJwV(\u0016\n\u0010#\u0002B\u0015\u001d\u000e)nE\u001b\u000fN _WK\u0014\u001dFR\u0013\u0002\u0001O,\bCF\u0015vy\u0003C\u0019L\u000e&\u0012MKsJ;\bYF\u0012\f/\b\u0018zO\u000b \u001f\u0014\u001b\t\u001f ^(F\u000e\u00107RI\u0000\u001a\u0010vnFC\u0002\u0006:\u0005BB\u0011OFRU\u001c\u0002J'\u0014A\u001cCv(_X\u001fC\u0016,\n\u0010\u0006sF&WU\u0018\f\u000e+_Jz";
        objectArray[48] = "'hMs\u0007\u001eoyQ!=\u04de\u0016=JxL\u0018w{^x\r";
        objectArray[49] = "\u0011KP1\u000f\u0013DRE\u0001\u01f8)\u001bKAl\u000e\u0013SZ]>";
        objectArray[50] = "qR*t{k6\u0002<2\n`%@$-fRw\u0007xu:\u0005t\u0007<83o.Wx,\nl*\u0004|8dk7D(Jcgp\u00046$dz0PD 7<u[(2r:3</!5<p@&!a\u007fHP| i9p\u0005+q1\u0005tA\";6d2U\"z\n95Z5vk\u007f!ZtJ6x.Mx+pl.\fDvwc9\u0000%0ccx<t*3x*C<';gH";
        objectArray[51] = ":N\u0016\r+O}\u001e\u0000KZDn\\\u0018T6v<\u001bD\u0003d!?\u001b\u0000AcKeKDUZGc\u001e\u0016J1D~\u001a\u00193jA:]\u001aL\"L2Bx";
        objectArray[52] = "#;|\u0003\u0014MdkjEeFw)rZ\tt%n.\rY#&njO\\I|>.[e\u001cw>q\u0002\u001dCf0#=\u0002\u001e**#\u0003\\\u001c{'\u0012T\u0007\u001b\"'|S\u001a[vU{_]\u001bh;|B\u001dO\u001a<p\u0005]Qt;mE\t#&(tLYB`<t\re\u001fg3c\u0001\u0004Ys3\"=Y^|$.\\\u001fJ|e\u0012\r\u0005\u001ag7mE\b\u0012xU";
        Object[] objectArray2 = objectArray;
        objectArray[53] = "!O\u001c\f]Af\u001f\nJ,Ju]\u0012U@x'\u001aN\u0002\u001c/$\u001a\n@\u0015E~JNT,@c^IL@\u0011zA\u00132LTj\u0011B\u0002VP Sr\u0002L\u0016eC\rJA\u001ez!";
    }

    private static Class calcClass_304(long l, long l2) {
        Class<?> clazz = null;
        int n = SubmitNodeCollectionUtil2.calcInt_350(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            SubmitNodeCollectionUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_912(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_913(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_914(long l, long l2) {
        int n = SubmitNodeCollectionUtil2.calcInt_350(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = SubmitNodeCollectionUtil2.calcClass_304(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SubmitNodeCollectionUtil2.calcClass_304(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SubmitNodeCollectionUtil2.calcField_912(clazz3, string2, clazz2)) != null) {
                    SubmitNodeCollectionUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SubmitNodeCollectionUtil2.calcField_913(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SubmitNodeCollectionUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SubmitNodeCollectionUtil2.calcClass_304(1474893339794940L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_912(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_913(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_914(long l, long l2) {
        int n = SubmitNodeCollectionUtil2.calcInt_350(l, l2);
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
                clazz3 = SubmitNodeCollectionUtil2.calcClass_304(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SubmitNodeCollectionUtil2.calcClass_304(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SubmitNodeCollectionUtil2.calcMethod_912(clazz, string, clazz2, n2, classArray2)) != null) {
                        SubmitNodeCollectionUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SubmitNodeCollectionUtil2.calcClass_304(1474893339794940L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SubmitNodeCollectionUtil2.calcMethod_913(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SubmitNodeCollectionUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SubmitNodeCollectionUtil2.calcClass_304(1474893339794940L, 0L);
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

    private static MethodHandle calcMethodHandle_304(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a2' || c == '\u00ba' || c == 'l' || c == 'W') {
                field = SubmitNodeCollectionUtil2.calcField_914(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ba' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'l' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = SubmitNodeCollectionUtil2.calcMethod_914(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'I' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_374(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = SubmitNodeCollectionUtil2.calcMethodHandle_304(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_396(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SubmitNodeCollectionUtil2.class, "calcObject_374", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

