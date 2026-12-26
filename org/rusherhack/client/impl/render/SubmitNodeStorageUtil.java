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
import org.rusherhack.client.impl.render.SubmitNodeCollectionUtil2;
import org.rusherhack.client.impl.render.VertexConsumerStringData;
import org.rusherhack.local.LocalAccess;

public final class SubmitNodeStorageUtil
extends SubmitNodeStorage {
    private int intValue;
    private final SubmitNodeStorage SubmitNodeStorage;
    private static final long longValue = VectorUtil.calcUtil3_2(-5975123915644029633L, -5377491104518898778L, MethodHandles.lookup().lookupClass()).calcLong_10(257488278532268L);
    private static final Object[] listOfObject = new Object[63];
    private static final String[] listOfString = new String[63];

    public void method_73483(PoseStack class_45872, RenderType class_19212, SubmitNodeCollector.class_11660 object) {
        block3: {
            SubmitNodeStorage class_116612;
            block2: {
                long l = longValue ^ 0x659341AE4FF4L;
                String string = VertexConsumerStringData.getString();
                SubmitNodeStorageUtil submitNodeStorageUtil = submitNodeStorageUtil2;
                SubmitNodeStorageUtil submitNodeStorageUtil2 = object;
                Object object2 = object = submitNodeStorageUtil;
                super.method_73531(5 >> 3).method_73483(class_45872, class_19212, (SubmitNodeCollector.class_11660)submitNodeStorageUtil2);
                class_116612 = object2.SubmitNodeStorage;
                if (string == null) break block2;
                if (class_116612 == null) break block3;
                class_116612 = object.SubmitNodeStorage;
            }
            class_116612.method_73483(class_45872, class_19212, (SubmitNodeCollector.class_11660)submitNodeStorageUtil2);
        }
    }

    public void method_73481(PoseStack class_45872, BlockState class_26802, int n, int n2, int n3) {
        block3: {
            SubmitNodeStorage class_116612;
            int n4;
            block2: {
                SubmitNodeStorageUtil submitNodeStorageUtil;
                long l = longValue ^ 0x1616EB2A2AD2L;
                String string = VertexConsumerStringData.getString();
                n4 = n2;
                SubmitNodeStorageUtil submitNodeStorageUtil2 = submitNodeStorageUtil = this;
                int n5 = submitNodeStorageUtil.intValue;
                int n6 = n4;
                int n7 = n;
                BlockState class_26803 = class_26802;
                PoseStack class_45873 = class_45872;
                SubmitNodeCollection class_117882 = super.method_73531(2 & 5);
                class_117882.method_73481(class_45873, class_26803, n7, n6, n5);
                class_116612 = submitNodeStorageUtil2.SubmitNodeStorage;
                if (string == null) break block2;
                if (class_116612 == null) break block3;
                class_116612 = submitNodeStorageUtil.SubmitNodeStorage;
            }
            int n8 = n3;
            int n9 = n4;
            int n10 = n;
            BlockState class_26804 = class_26802;
            PoseStack class_45874 = class_45872;
            SubmitNodeStorage class_116613 = class_116612;
            class_116613.method_73481(class_45874, class_26804, n10, n9, n8);
        }
    }

    public void method_73480(PoseStack class_45872, ItemDisplayContext DeathMessageType, int n, int n2, int n3, int[] nArray, List<BakedQuad> list, RenderType class_19212, ItemStackRenderState.class_10445 object) {
        block3: {
            SubmitNodeStorage class_116612;
            block2: {
                long l = longValue ^ 0x4884129D2AC2L;
                String string = VertexConsumerStringData.getString();
                SubmitNodeStorageUtil submitNodeStorageUtil = submitNodeStorageUtil2;
                SubmitNodeStorageUtil submitNodeStorageUtil2 = object;
                Object object2 = object = submitNodeStorageUtil;
                super.method_73531(3 >> 2).method_73480(class_45872, DeathMessageType, n, n2, object.intValue, nArray, list, class_19212, (ItemStackRenderState.class_10445)submitNodeStorageUtil2);
                class_116612 = object2.SubmitNodeStorage;
                if (string == null) break block2;
                if (class_116612 == null) break block3;
                class_116612 = object.SubmitNodeStorage;
            }
            class_116612.method_73480(class_45872, DeathMessageType, n, n2, n3, nArray, list, class_19212, (ItemStackRenderState.class_10445)submitNodeStorageUtil2);
        }
    }

    public SubmitNodeCollection method_73531(int n) {
        SubmitNodeStorageUtil submitNodeStorageUtil;
        long l = longValue ^ 0x22A5AE0E2A73L;
        int n2 = n;
        SubmitNodeStorageUtil submitNodeStorageUtil2 = submitNodeStorageUtil = this;
        return new SubmitNodeCollectionUtil2(submitNodeStorageUtil2, (OrderedSubmitNodeCollector)super.method_73531(n2), (OrderedSubmitNodeCollector)(submitNodeStorageUtil2.SubmitNodeStorage != null ? submitNodeStorageUtil.SubmitNodeStorage.method_73531(n2) : null));
    }

    public void method_73494(ModelPart class_6302, PoseStack class_45872, RenderType class_19212, int n, int n2, @Nullable TextureAtlasSprite DropChances, boolean bl, boolean bl2, int n3, @Nullable ModelFeatureRenderer.class_11792 class_117922, int n4) {
        block3: {
            SubmitNodeStorage class_116612;
            int n5;
            block2: {
                SubmitNodeStorageUtil submitNodeStorageUtil;
                long l = longValue ^ 0x2F11492D36E9L;
                String string = VertexConsumerStringData.getString();
                n5 = n3;
                SubmitNodeStorageUtil submitNodeStorageUtil2 = submitNodeStorageUtil = this;
                super.method_73531(2 & 5).method_73494(class_6302, class_45872, class_19212, n, n2, DropChances, bl, bl2, n5, null, submitNodeStorageUtil.intValue);
                class_116612 = submitNodeStorageUtil2.SubmitNodeStorage;
                if (string == null) break block2;
                if (class_116612 == null) break block3;
                class_116612 = submitNodeStorageUtil.SubmitNodeStorage;
            }
            class_116612.method_73494(class_6302, class_45872, class_19212, n, n2, DropChances, bl, bl2, n5, class_117922, n4);
        }
    }

    public void setInt_18(int n) {
        long l = longValue ^ 0x54E954ED5E91L;
        int n2 = n;
        SubmitNodeStorageUtil submitNodeStorageUtil = this;
        submitNodeStorageUtil.intValue = n2;
    }

    public void method_73488(PoseStack class_45872, EntityRenderState class_100172, Quaternionf object) {
        block3: {
            SubmitNodeStorage class_116612;
            block2: {
                long l = longValue ^ 0x71A6152FD31L;
                String string = VertexConsumerStringData.getString();
                SubmitNodeStorageUtil submitNodeStorageUtil = submitNodeStorageUtil2;
                SubmitNodeStorageUtil submitNodeStorageUtil2 = object;
                object = submitNodeStorageUtil;
                class_116612 = object.SubmitNodeStorage;
                if (string == null) break block2;
                if (class_116612 == null) break block3;
                class_116612 = object.SubmitNodeStorage;
            }
            class_116612.method_73488(class_45872, class_100172, (Quaternionf)submitNodeStorageUtil2);
        }
    }

    public void method_74315(SubmitNodeCollector.class_11947 object) {
        block3: {
            SubmitNodeStorage class_116612;
            block2: {
                long l = longValue ^ 0x50BE39CF7BBEL;
                String string = VertexConsumerStringData.getString();
                SubmitNodeStorageUtil submitNodeStorageUtil = submitNodeStorageUtil2;
                SubmitNodeStorageUtil submitNodeStorageUtil2 = object;
                object = submitNodeStorageUtil;
                class_116612 = object.SubmitNodeStorage;
                if (string == null) break block2;
                if (class_116612 == null) break block3;
                class_116612 = object.SubmitNodeStorage;
            }
            class_116612.method_74315((SubmitNodeCollector.class_11947)submitNodeStorageUtil2);
        }
    }

    public void method_73478(PoseStack class_45872, float f, float f2, FormattedCharSequence class_54812, boolean bl, Font.class_6415 class_64152, int n, int n2, int n3, int n4) {
        block3: {
            SubmitNodeStorage class_116612;
            int n5;
            block2: {
                long l = longValue ^ 0x1CBBD3E1D9E3L;
                String string = VertexConsumerStringData.getString();
                n5 = n4;
                SubmitNodeStorageUtil submitNodeStorageUtil = this;
                class_116612 = submitNodeStorageUtil.SubmitNodeStorage;
                if (string == null) break block2;
                if (class_116612 == null) break block3;
                class_116612 = submitNodeStorageUtil.SubmitNodeStorage;
            }
            class_116612.method_73478(class_45872, f, f2, class_54812, bl, class_64152, n, n2, n3, n5);
        }
    }

    public void method_73482(PoseStack class_45872, @Nullable Vec3 VanillaChestLoot, int n, Component class_25612, boolean bl, int n2, double d, CameraRenderState object) {
        block3: {
            SubmitNodeStorage class_116612;
            block2: {
                long l = longValue ^ 0x3F5A4517C230L;
                String string = VertexConsumerStringData.getString();
                SubmitNodeStorageUtil submitNodeStorageUtil = submitNodeStorageUtil2;
                SubmitNodeStorageUtil submitNodeStorageUtil2 = object;
                object = submitNodeStorageUtil;
                class_116612 = object.SubmitNodeStorage;
                if (string == null) break block2;
                if (class_116612 == null) break block3;
                class_116612 = object.SubmitNodeStorage;
            }
            class_116612.method_73482(class_45872, VanillaChestLoot, n, class_25612, bl, n2, d, (CameraRenderState)submitNodeStorageUtil2);
        }
    }

    public void method_72953() {
        long l = longValue ^ 0x6F3FBEA7DB25L;
        String string = VertexConsumerStringData.getString();
        SubmitNodeStorageUtil submitNodeStorageUtil = this;
        if (string != null) {
            if (submitNodeStorageUtil.SubmitNodeStorage != null) {
                this.SubmitNodeStorage.method_72953();
            }
            submitNodeStorageUtil = this;
        }
        super.method_72953();
    }

    public <S> void method_73490(Model<? super S> class_38792, S s, PoseStack class_45872, RenderType class_19212, int n, int n2, int n3, @Nullable TextureAtlasSprite object, int n4, @Nullable ModelFeatureRenderer.class_11792 class_117922) {
        block3: {
            SubmitNodeStorage class_116612;
            block2: {
                long l = longValue ^ 0x418E4B7E43L;
                String string = VertexConsumerStringData.getString();
                SubmitNodeStorageUtil submitNodeStorageUtil = submitNodeStorageUtil2;
                SubmitNodeStorageUtil submitNodeStorageUtil2 = object;
                Object object2 = object = submitNodeStorageUtil;
                super.method_73531(5 >> 3).method_73490(class_38792, s, class_45872, class_19212, n, n2, n3, (TextureAtlasSprite)submitNodeStorageUtil2, object.intValue, null);
                class_116612 = object2.SubmitNodeStorage;
                if (string == null) break block2;
                if (class_116612 == null) break block3;
                class_116612 = object.SubmitNodeStorage;
            }
            class_116612.method_73490(class_38792, s, class_45872, class_19212, n, n2, n3, (TextureAtlasSprite)submitNodeStorageUtil2, n4, class_117922);
        }
    }

    public void method_73485(PoseStack class_45872, MovingBlockRenderState object) {
        block3: {
            SubmitNodeStorage class_116612;
            block2: {
                long l = longValue ^ 0x1D6EAE196F3EL;
                String string = VertexConsumerStringData.getString();
                SubmitNodeStorageUtil submitNodeStorageUtil = submitNodeStorageUtil2;
                SubmitNodeStorageUtil submitNodeStorageUtil2 = object;
                Object object2 = object = submitNodeStorageUtil;
                super.method_73531(3 & 4).method_73485(class_45872, (MovingBlockRenderState)submitNodeStorageUtil2);
                class_116612 = object2.SubmitNodeStorage;
                if (string == null) break block2;
                if (class_116612 == null) break block3;
                class_116612 = object.SubmitNodeStorage;
            }
            class_116612.method_73485(class_45872, (MovingBlockRenderState)submitNodeStorageUtil2);
        }
    }

    public void method_73486(PoseStack class_45872, EntityRenderState.class_10018 object) {
        block3: {
            SubmitNodeStorage class_116612;
            block2: {
                long l = longValue ^ 0x7D33BD1D0D41L;
                String string = VertexConsumerStringData.getString();
                SubmitNodeStorageUtil submitNodeStorageUtil = submitNodeStorageUtil2;
                SubmitNodeStorageUtil submitNodeStorageUtil2 = object;
                object = submitNodeStorageUtil;
                class_116612 = object.SubmitNodeStorage;
                if (string == null) break block2;
                if (class_116612 == null) break block3;
                class_116612 = object.SubmitNodeStorage;
            }
            class_116612.method_73486(class_45872, (EntityRenderState.class_10018)submitNodeStorageUtil2);
        }
    }

    public void method_73479(PoseStack class_45872, float f, List<EntityRenderState.class_11680> object) {
        block3: {
            SubmitNodeStorage class_116612;
            block2: {
                long l = longValue ^ 0x5AC3EE55AD6CL;
                String string = VertexConsumerStringData.getString();
                SubmitNodeStorageUtil submitNodeStorageUtil = object2;
                Object object2 = object;
                object = submitNodeStorageUtil;
                class_116612 = ((SubmitNodeStorageUtil)((Object)object)).SubmitNodeStorage;
                if (string == null) break block2;
                if (class_116612 == null) break block3;
                class_116612 = ((SubmitNodeStorageUtil)((Object)object)).SubmitNodeStorage;
            }
            class_116612.method_73479(class_45872, f, (List)object2);
        }
    }

    public void method_73484(PoseStack class_45872, RenderType class_19212, BlockStateModel class_10872, float f, float f2, float f3, int n, int n2, int n3) {
        block3: {
            SubmitNodeStorage class_116612;
            int n4;
            block2: {
                SubmitNodeStorageUtil submitNodeStorageUtil;
                long l = longValue ^ 0x6A8CD1FD00E5L;
                String string = VertexConsumerStringData.getString();
                n4 = n2;
                SubmitNodeStorageUtil submitNodeStorageUtil2 = submitNodeStorageUtil = this;
                super.method_73531(3 ^ 3).method_73484(class_45872, class_19212, class_10872, f, f2, f3, n, n4, submitNodeStorageUtil.intValue);
                class_116612 = submitNodeStorageUtil2.SubmitNodeStorage;
                if (string == null) break block2;
                if (class_116612 == null) break block3;
                class_116612 = submitNodeStorageUtil.SubmitNodeStorage;
            }
            class_116612.method_73484(class_45872, class_19212, class_10872, f, f2, f3, n, n4, n3);
        }
    }

    public SubmitNodeStorageUtil(SubmitNodeStorage class_116612) {
        long l = longValue ^ 0x4E6D8EE52E5FL;
        SubmitNodeStorageUtil submitNodeStorageUtil = submitNodeStorageUtil2;
        SubmitNodeStorageUtil submitNodeStorageUtil2 = class_116612;
        SubmitNodeStorage class_116613 = class_116612 = submitNodeStorageUtil;
        class_116612();
        class_116613.intValue = 3 & 4;
        class_116613.SubmitNodeStorage = submitNodeStorageUtil2;
    }

    static {
        SubmitNodeStorageUtil.doVoid_332();
    }

    private static IdentifierException calcclass_151_154(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_345(long l, long l2) {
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
            case 0 -> 17;
            case 1 -> 10;
            case 2 -> 16;
            case 3 -> 0;
            case 4 -> 46;
            case 5 -> 18;
            case 6 -> 33;
            case 7 -> 13;
            case 8 -> 57;
            case 9 -> 41;
            case 10 -> 25;
            case 11 -> 14;
            case 12 -> 40;
            case 13 -> 2;
            case 14 -> 55;
            case 15 -> 26;
            case 16 -> 9;
            case 17 -> 36;
            case 18 -> 1;
            case 19 -> 7;
            case 20 -> 45;
            case 21 -> 37;
            case 22 -> 20;
            case 23 -> 58;
            case 24 -> 29;
            case 25 -> 4;
            case 26 -> 52;
            case 27 -> 42;
            case 28 -> 62;
            case 29 -> 43;
            case 30 -> 6;
            case 31 -> 5;
            case 32 -> 15;
            case 33 -> 21;
            case 34 -> 53;
            case 35 -> 12;
            case 36 -> 22;
            case 37 -> 44;
            case 38 -> 11;
            case 39 -> 28;
            case 40 -> 23;
            case 41 -> 34;
            case 42 -> 63;
            case 43 -> 54;
            case 44 -> 48;
            case 45 -> 24;
            case 46 -> 39;
            case 47 -> 49;
            case 48 -> 47;
            case 49 -> 8;
            case 50 -> 51;
            case 51 -> 27;
            case 52 -> 50;
            case 53 -> 56;
            case 54 -> 35;
            case 55 -> 38;
            case 56 -> 3;
            case 57 -> 60;
            case 58 -> 31;
            case 59 -> 61;
            case 60 -> 30;
            case 61 -> 19;
            case 62 -> 32;
            default -> 59;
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
        SubmitNodeStorageUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_332() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "C\u0012U+fuC\u0012BwjzYYBijo^(\u00104<$\u0015";
        objectArray[1] = "/\\)\u001e\u001c6/\\>B\u001095\u0017>\\\u0010,2fk\u0003A";
        objectArray[2] = "\u0011\u0019]b\u0016o\u0011\u0019J>\u001a`\u000bRJ \u001au\f#\u001dyC1";
        objectArray[3] = "-Jx~_'-Jo\"S(7\u0001o<S=0p=i\u0000\u007f";
        objectArray[4] = Integer.TYPE;
        SubmitNodeStorageUtil.listOfString[4] = "java/lang/Integer";
        objectArray[5] = "\u0019]\u001bJO:\u0019]\f\u0016C5\u0003\u0016\f\bC \u0004g^T\u0017k";
        objectArray[6] = Boolean.TYPE;
        SubmitNodeStorageUtil.listOfString[6] = "java/lang/Boolean";
        objectArray[7] = "\u0005/o#0;\u0005/x\u007f<4\u001fdxa<!\u0018\u0015*<kjXnxa<!\u0018\u0015*<jkY";
        objectArray[8] = Void.TYPE;
        SubmitNodeStorageUtil.listOfString[8] = "java/lang/Void";
        objectArray[9] = "r\u0018\u0013rG\fr\u0018\u0004.K\u0003hS\u00040K\u0016o\"Vm\u001cS-";
        objectArray[10] = "@71w[6\\-3+A\"L.x:E*J+\"w@._)x+L-K $w\u0100";
        objectArray[11] = "G]3Jc@LR\"\u0005\u001eX_U+L";
        objectArray[12] = "\u0005[>\u0016\bP\u0019A<J\u0012D\tBw[\u0016L\u000fG-\u0016\u0013H\u001aEwJ\u001fK\u000eL+\u0016\u0410";
        objectArray[13] = "O]\u0002<rFO]\u0015`~IU\u0016\u0015~~\\RgG'.";
        objectArray[14] = "t)<8\u0019@t)+d\u0015Onb+z\u0015Zi\u0013{.C\u0010";
        objectArray[15] = "\u0019[\u001b-_[\u0012T\nb>U\u0019_\u000e8";
        objectArray[16] = "Y\u0012T\u0005Y Y\u0012CYU/CYCGU:D(\u0011\u001a\u0002|\u000eSCGU:D(\u0011\u001a\r}\u0000";
        objectArray[17] = "\u00198yI}{\u00198n\u0015qt\u0003sn\u000bqa\u0004\u0002<V&'Nyn\u000bqa\u0004\u0002<V&$G";
        objectArray[18] = "\u000526k&k\u00052!7*d\u001fy!)*q\u0018\bst|;Z";
        objectArray[19] = "zo\u00178\u0007Wzo\u0000d\u000bX`$\u0000z\u000bMgUR&Z\u000f#.\u0000z\u000bMgUR&Z\u000f,";
        objectArray[20] = "sb9\u001a|\u0015sb.Fp\u001ai).Xp\u000fnX\u007f\u0002)L";
        objectArray[21] = "Oh4cj\u001dOh#?f\u0012U##!f\u0007RRq}7E\u0016";
        objectArray[22] = "EMXX\u0002IGS\u0011'\u001dG^ZM\u0018\u0001IDY";
        objectArray[23] = "4\u0011H\u00130g4\u0011_O<h.Z_Q<})+\u0004\fl";
        objectArray[24] = "L\b";
        objectArray[25] = "2:,5N\f,26z,\u0010+/";
        objectArray[26] = "I9\u001f-C'I9\bqO(Sr\boO=T\u0003Z3\u001az\u0013x\boO=T\u0003Z3\u001az\u0012";
        objectArray[27] = "=\u0010";
        objectArray[28] = "\t3a0H5\t3vlD:\u0013xvrD/\u0014\t$.\u001dk";
        objectArray[29] = Float.TYPE;
        SubmitNodeStorageUtil.listOfString[29] = "java/lang/Float";
        objectArray[30] = "$u\u001b^/\n$u\f\u0002#\u0005>>\f\u001c#\u00109OZDzR";
        objectArray[31] = "gT)\u0019P5gT>E\\:}\u001f>[\\/znn\u0005\nxj]<DN\u0003?\u0005l\u0002";
        objectArray[32] = "UA\u0003\u0012TPUA\u0014NX_O\n\u0014PXJH{E\b\n";
        objectArray[33] = "LL-rtGLL:.xHV\u0007:0x]Qvki/\u001f";
        objectArray[34] = Double.TYPE;
        SubmitNodeStorageUtil.listOfString[34] = "java/lang/Double";
        objectArray[35] = "!BF\u0012~W!BQNrX;\tQPrM<x\u0003\u000e#\tz";
        objectArray[36] = "\u0003\u001d\u0010?mZT\u0007\u001fEjNO\u001eF)X\u001c\bB\u0011x\u000f\u001aVAC81HN\u001d\u001bEdYH\u0017C'4NSO!{?\u001d\\\u001aX*\u007fDV~";
        objectArray[37] = "LeL\u0010Y\u0006\u001b\u007fCj^\u0012\u0000f\u001a\u0006l@G:LR;N\u0003?\u0012\u001b\u0003\u001d\u001ak\u001bjR\u000e\u001d<C\u0006\u0001\u000e\f8}S^@\u001e{C\u0001F\u001cF\u0006G\u0001\u0007\u0003\u0016kC\u0006B\u0012|=\u0010\u0018Z\u0011Mb\u001cR\\\u007fGk\u000f\u000bUN\u0018gE\r;D\u0011t\u001c\u0004\n\u001b\u001d>\u001aj\u0000\u001e\u0019:\u0007[J\u0015\u00139}QV\r\u001dhL\u000eZG\u001b\u0006@\u0003Q\u0005\u0002\u007fB\u0017JN|8MTT\u001b\u0005i\r\r^\u007f";
        objectArray[38] = "\u0014K8\u0005\u000bpXO|\u0007v$GR'\u001c\u001a\u0016\u0015\u0015{KOA\u0013Kx\u0019\u000b\u007fAS$Av,G@-\u0017O{GS,{M,XO)J\u0012 \u0012IG@\u001b3K@v\u001f\u0017yM.|\u0016\u0004 D\u001f#\u001aN&*\u0010wE\u0019%SA7\u001c\u0013A";
        objectArray[39] = "/\u001a\u007f\u001cGhc\u001e;\u001e:<|\u0003`\u0005V\u000e.D<S\u0006Yn\u001d9\u0006Q'u\u001b0b\u0003<.\u001d}\\Q$rE\u0000XQem\u0015m\\V |\u007f;\u000fH8\u007fNd\u0003\u0002>\u0011Dm\u0010[7 \u001baZ]Y*\u001ee^@h`\u0015o]:es\u001f?_E+`\u0018qb\u0006;q@=\u001dH(v\u000e\u0000YW+p\u00111\u0006[av\u007f=\u000bP#o\u0006?\u001fKh\u0011Dm\u0010[7 \u001baZ]Y/O>\r^ ~\u000fg\u0007:";
        objectArray[40] = "'{zA\u001c5k\u007f>CaatbeX\rS&\">\u0006\\\u0004s{tE\u0011hv'{\u0002a:) j[\u0018kiy`?";
        objectArray[41] = "N\u000bo+B+\u0002\u000f+)?\u007f\u001d\u0012p2SMOU,e\u0001\u001aI\u000b/7B$\u001b\u0013so?v\u0013\u001en5]jJ\u0012.U\u0001*N\u0001t,Pj\u0017\u000b\u0010";
        objectArray[42] = "\u0002-9\u0014\u0017\u0014N)}\u0016j@Q4&\r\u0006r\u0003szZP%\u0005-y\b\u0017\u001bW5%Pj@_sv\t\u0001XD/|jQHN)([\u000eD\u0004/F\fW\u0018[t{\u000e\u001bJMHz\b\n\u001a\u000174\u001b\rT<s+\u0018\u000bK\r,'R\r%Z+#V\u001bD\u0005&%\u0007jBE\"7S\u001bX\u00030yjT\u0015\u0002'\"\u0013\u0005U[-F";
        objectArray[43] = "\u0002BKVxyN\u001b\u001f@Bi2\u0013MO\"|[\u001b\u001b\fy\u0000\u0003M]P>i\u000b\u001b\u001e\u000bB";
        objectArray[44] = "u73)b79ng?X\u0258Ei?0&3t%;t$";
        objectArray[45] = "\u0016%\u0010q\t|Z!Tst(E<\u000fh\u0018\u001a\u0017{S?OM\u0011%Pm\tsC=\f5twC|\u0013e\u0019sD9\u0002\u000f\u001f'E*\u0001wM}P+o1DsG$\u0016`\u0004*M@";
        objectArray[46] = "\u0018XQm!nOB^\u0017&zT[\u0007{\u0014(\u0013\u0007P,C.M\u0004\u0002j}|UXZ\u0017y|\u0014G\nz}{QV`|)zBU\u0018.soC;^'}xLB\u000fg$r(";
        objectArray[47] = "r`KS,J%zD)+^>c\u001dE\u0019\fy?J\u0011N\n'<\u0018TpX?`@)!Y(bG\u00191]zsz\u0012#A#mKM/\u000b%\u0003AD<R,2\u001eHvTB8\u0017[/]sg\u001b\u0011)3 >G\u0010?\\|~CKNS'zAO~Y.b\u0000)tX~\u007f\u0010Dp_;nzHsN)8@S'H+\u0003D\u0019p\\&z\u0015Y)VB";
        objectArray[48] = "[e1U \u0004\u0017auW]P\b|.L1bZ;r\u001bm5\\eqI \u000b\u000e}-\u0011]X\u0003k*G,ZX0s+3K\u0006q$La\u0005\nlN\u0015m\u000b\nd7D-R\u0000\u0000";
        objectArray[49] = "t\u0005#+o.#\u001f,Qh:8\u0006u=Zh\u007fZ#m\r(&_v:s3 V\u0012hhh&\u001b,:p4~f(:1+.\u000b,=t:D]\u007f#l9u\u0002sijW\u007f\u000b`0cf \u0007*6\rl%\u0003.+<&.\t-Q15$Y/.\u007f&#\u0017\u0012mo7{[m#|05f)<\u007f6*Wv050D[{;w)=Yo <W\u007f\u000b`0cf \u0007*6\ritX}5t84\u0001wQ";
        objectArray[50] = "\u0005Sr^LPI\n&HvLXO{_\u001a~\n\b&\u0003O)\u000e^iY\u0018\u0018QR#_v\u0019V\u0002aZ\u000fNL\r\u001b";
        objectArray[51] = "C]U\bc/\u000fY\u0011\n\u001e{\u0010DJ\u0011rIB\u0003\u0016F\"\u001eD]\u0015\u0014c \u0016EIL\u001e$\u0016\u0004V\u001cs \u0011AGv|~\u0011\u0006R\u001fzw\u0006]*\u0015\u007f}LX\u0016Kb%F8I\u0017}/\u001d\u0004\u0017\n%%}[K\u0015/~A\u0005VM%\u001eFUX\u0017p/\u0019Y\u0012\u0011\u001e%\u0010JK\u0018/z\u001c\u0000Mv%s\u000fYDGz\u007fE_*H. \u0012\\S\u0019ny\u00188";
        objectArray[52] = "\u0006d5N\u000eJJ`qLs\u001eU}*W\u001f,\u0007:v\u000fB{\u0001duR\u000eES|)\ns\u0018Yb{POFD:q0\u0013\u001eA:,\u0000\u0019\u0017Y{J\u000eCEWe3_\u0003\u001c]\u0001";
        objectArray[53] = "U;c,\t2\u0019?'.tf\u0006\"|5\u0018TTe bL\u0003R;#0\t=\u0000#\u007fhtl\u00014}oD|\u0005flROn\u0019?rc\u0010bS9\u001ci\u0019q\n0-6\u0015;\f^'?\u0006b\u0005ox3Ldk<!oMr\u0004`ak\u0016\u0003\u000b;ei\u00123\u00012}(t9\u0000b`8\u0019=\u0007'qR\u0015>\u00165'h\u000ej\u00107\u001clD=\u0004:e=\u0004d\u000e^";
        objectArray[54] = "D;\u001b\u0006!\u0015\u0013!\u0014|&\u0001\b8M\u0010\u0014SOd\u001a@CU\u0011gH\u0001}\u0007\t;\u0010|y\u0007H$@\u0011}\u0000\r5*\u001e#\u0000J C\u0018*\u0017\u0011XI\u001d ]\u0014d\u0017\u0000xWt;K\u001fr\fHeVGxl\u00179IM#PI$\u0011GCW\u0019*K\u0012r\b\u0015`M|x\u0001\u00069DM'\rL?*G.\u001e\u00156\u001b\u0018\"T\u0013X\u0014L}\u0003\u0010!E\f$\tt";
        objectArray[55] = "):u87Qe>1:J\u0005z#j!&7(d6vw`.:5$7^|\"i|J\u000bm$c$([z?;FtP)0n?%\u0010p:\n";
        objectArray[56] = "\u001eNh\b\u0018*RJ,\ne~MWw\u0011\tL\u001f\u0010+IU\u001b\u0019N(\u0014\u0018%KVtLexAH&\u0016Y&\\\u0010,v\u0006zC\u001awJXg\u001b\u0010\u0017\u0012\ta]\u0017q\r\u0019k\u001f++\u0014\u0005$\u001dTe\u0007\u0002j OmK\u000b \u0011A+\u0016\u001f\u001b\u001bFe\u0017\u000b*DJ/\u0011e MYv\u0018T\u007fA\u0013pv^vRJyG\u0001z\u0018L\u0017M\biAE&\u0012\u0004#G+)F[tDRx\u0006\u0002~ ";
        objectArray[57] = "`;\u00172Qg,?S0,33\"\b+@\u0001aeT}\u0014Vo!Q#]n<8\u0005*,?/?Rr@l/.VL\u00153a<\u0015rG+=dhvGj\"4\u0005r@/3^S!^70o\f-\u00141^e\u0005>M8o:\ttKVe3\u001a-Bg:?P+,m?;T6\u001d'41WL\u0017;,?\u0006}H7f9hqE<$ \u0011sQ'o^V|\u00129:'\u0007<K3^";
        objectArray[58] = "@\u0004bx\t\u001aEG#69\u056b\u007f\u0001a%K\u0018\u0019Ro0Vs";
        objectArray[59] = " \u007f\u000bgiwl{Oe\u0014#sf\u0014~x\u0011!!I\"-F%w\u0006xzwz{L~\u0014v}+\u000e{m!g$t";
        objectArray[60] = "\t\txu!DEP,c\u001b\u04c79R|azS\b\rp+|";
        objectArray[61] = "536'nmb)9]iyy0`1[+>l7d\f-`oe 2\u007fx3=]ayk:kd6yx;\u0007fafd>69m,bP<0~ukac<4s\u0005kj/mz44fek\u0014;`92hmj `8\f";
        Object[] objectArray2 = objectArray;
        objectArray[62] = "up?3}a9t{1\u00005&i *l\u0007t/qp;Pu%~\"d)$e'(\u0000";
    }

    private static Class calcClass_299(long l, long l2) {
        Class<?> clazz = null;
        int n = SubmitNodeStorageUtil.calcInt_345(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            SubmitNodeStorageUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_897(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_898(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_899(long l, long l2) {
        int n = SubmitNodeStorageUtil.calcInt_345(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = SubmitNodeStorageUtil.calcClass_299(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SubmitNodeStorageUtil.calcClass_299(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SubmitNodeStorageUtil.calcField_897(clazz3, string2, clazz2)) != null) {
                    SubmitNodeStorageUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SubmitNodeStorageUtil.calcField_898(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SubmitNodeStorageUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SubmitNodeStorageUtil.calcClass_299(1112932596826698L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_897(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_898(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_899(long l, long l2) {
        int n = SubmitNodeStorageUtil.calcInt_345(l, l2);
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
                clazz3 = SubmitNodeStorageUtil.calcClass_299(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SubmitNodeStorageUtil.calcClass_299(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SubmitNodeStorageUtil.calcMethod_897(clazz, string, clazz2, n2, classArray2)) != null) {
                        SubmitNodeStorageUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SubmitNodeStorageUtil.calcClass_299(1112932596826698L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SubmitNodeStorageUtil.calcMethod_898(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SubmitNodeStorageUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SubmitNodeStorageUtil.calcClass_299(1112932596826698L, 0L);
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

    private static MethodHandle calcMethodHandle_299(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fa' || c == 'N' || c == '\u00c3' || c == '\u00aa') {
                field = SubmitNodeStorageUtil.calcField_899(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'N' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = SubmitNodeStorageUtil.calcMethod_899(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_369(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = SubmitNodeStorageUtil.calcMethodHandle_299(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_391(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SubmitNodeStorageUtil.class, "calcObject_369", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

