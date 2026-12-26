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
import java.security.Key;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateHolder;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.item.ItemDisplayContext;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.CipherUtil2;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public class ItemStackUtil2 {
    private static FeatureRenderDispatcher FeatureRenderDispatcher;
    private static final CipherUtil2 CONST_2091;
    private List<ItemStack> list;
    private static final SubmitNodeStorage CONST_2093;
    public final BlockPos BlockPos;
    private static boolean boolValue;
    private static final long longValue;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString;
    private static /* synthetic */ CallSite siteCS_1278;
    private static /* synthetic */ CallSite siteCS_1279;
    private static /* synthetic */ CallSite siteCS_1280;
    private static /* synthetic */ CallSite siteCS_1281;
    private static /* synthetic */ CallSite siteCS_1282;
    private static /* synthetic */ CallSite siteCS_1283;
    private static /* synthetic */ CallSite siteCS_1284;
    private static /* synthetic */ CallSite siteCS_1285;
    private static /* synthetic */ CallSite siteCS_1286;

    public void setClass_4587(PoseStack class_45872) {
        long l = longValue ^ 0x6C2A17E6219AL;
        ItemStackUtil2 itemStackUtil2 = iterator;
        Minecraft class_3102 = Globals.Minecraft;
        GameRenderer class_7572 = class_3102.gameRenderer;
        Camera class_41842 = class_7572.method_19418();
        Vec3 VanillaChestLoot = class_41842.method_71156();
        double d = 0.0;
        double d2 = 0.0;
        double d3 = 0.5;
        String string = ItemStackUtil2.plainSite_1278(298364433195632511L, l);
        ItemStackUtil2 itemStackUtil22 = itemStackUtil2;
        List<ItemStack> list = itemStackUtil22.list;
        Iterator<ItemStack> iterator = list.iterator();
        block0: while (true) {
            Iterator<ItemStack> iterator2;
            Iterator<ItemStack> iterator3 = iterator;
            while (((Iterator)(iterator2 = iterator3)).hasNext()) {
                double d4;
                double d5;
                block7: {
                    double d6;
                    block6: {
                        Iterator<ItemStack> iterator4 = iterator;
                        ItemStack class_17992 = (ItemStack)((Iterator)iterator4).next();
                        ItemStack class_17993 = class_17992;
                        if (class_17993.method_7960()) {
                            iterator3 = iterator;
                            continue;
                        }
                        ItemStackUtil2 itemStackUtil23 = itemStackUtil2;
                        BlockPos class_23382 = itemStackUtil23.BlockPos;
                        double d7 = (double)((Vec3i)class_23382).method_10263() + d;
                        ItemStackUtil2 itemStackUtil24 = itemStackUtil23;
                        BlockPos class_23383 = itemStackUtil24.BlockPos;
                        double d8 = (double)((Vec3i)class_23383).method_10264() + 0.8 - d2;
                        ItemStackUtil2 itemStackUtil25 = itemStackUtil23;
                        BlockPos class_23384 = itemStackUtil25.BlockPos;
                        double d9 = (double)((Vec3i)class_23384).method_10260() + d3;
                        Vec3 PlayerWallHeadBlock = VanillaChestLoot;
                        Vec3 VanillaEntityLoot = VanillaChestLoot;
                        Vec3 PlayerHeadBlock = VanillaChestLoot;
                        ItemStackUtil2 itemStackUtil26 = itemStackUtil2;
                        BlockPos class_23385 = itemStackUtil26.BlockPos;
                        int n = ((Vec3i)class_23385).hashCode();
                        float f = 0.25f;
                        double d10 = d9 - PlayerHeadBlock.z;
                        double d11 = d8 - VanillaEntityLoot.y;
                        double d12 = d7 - PlayerWallHeadBlock.x;
                        ItemStack class_17994 = class_17992;
                        PoseStack class_45873 = class_45872;
                        ItemStackUtil2.doclass_4587_40(class_45873, class_17994, d12, d11, d10, f, n);
                        double d13 = (d += 0.15) - 1.0;
                        d6 = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
                        if (string != null) break block6;
                        if (d6 < 0) continue block0;
                        d = 0.0;
                        d5 = d2 + 0.15;
                        d4 = 1.0;
                        if (string != null) break block7;
                        double d14 = d5 - d4;
                        d6 = d14 == 0.0 ? 0 : (d14 > 0.0 ? 1 : -1);
                    }
                    if (d6 < 0) continue block0;
                    d2 = 0.0;
                    d5 = d3;
                    d4 = 0.15;
                }
                d3 = d5 + d4;
                if (string != null) break block0;
                continue block0;
            }
            break;
        }
    }

    public List<ItemStack> getList() {
        Iterator<ItemStack> iterator;
        long l = longValue ^ 0x4624D44C53E2L;
        ItemStackUtil2 itemStackUtil2 = iterator2;
        ArrayList<ItemStack> arrayList = new ArrayList<ItemStack>();
        ItemStackUtil2 itemStackUtil22 = itemStackUtil2;
        List<ItemStack> list = itemStackUtil22.list;
        Iterator<ItemStack> iterator2 = list.iterator();
        String string = ItemStackUtil2.plainSite_1279(8528738874784412935L, l);
        while (((Iterator)(iterator = iterator2)).hasNext()) {
            ItemStack class_17992;
            Iterator<ItemStack> iterator3 = iterator2;
            ItemStack class_17993 = class_17992 = (ItemStack)((Iterator)iterator3).next();
            boolean bl = class_17993.method_7960();
            if (string == null) {
                if (bl) continue;
                ItemStack class_17994 = class_17992;
                ArrayList<ItemStack> arrayList2 = arrayList;
                bl = ((List)arrayList2).add(class_17994);
            }
            if (string == null) continue;
        }
        return arrayList;
    }

    public boolean calcBool_68(Predicate<ItemStack> predicate) {
        Iterator<ItemStack> iterator;
        Iterator<ItemStack> iterator2;
        ItemStackUtil2 itemStackUtil2;
        long l = longValue ^ 0x7DC4DE388645L;
        ItemStackUtil2 itemStackUtil22 = itemStackUtil2 = iterator2;
        List<ItemStack> list = itemStackUtil22.getList();
        iterator2 = list.iterator();
        String string = ItemStackUtil2.plainSite_1280(-6630687120734150496L, l);
        while (((Iterator)(iterator = iterator2)).hasNext()) {
            ItemStack class_17992;
            Object iterator3 = iterator2;
            ItemStack class_17993 = class_17992 = (ItemStack)((Iterator)iterator3).next();
            Predicate<ItemStack> predicate2 = predicate;
            boolean bl = predicate2.test(class_17993);
            while (bl) {
                bl = 2 ^ 3;
                if (string != null) continue;
                return bl;
            }
        }
        return false;
    }

    public int getInt_66() {
        int n;
        block3: {
            long l = longValue ^ 0x2A7E1DD2F620L;
            ItemStackUtil2 itemStackUtil2 = iterator;
            int n2 = 5 >> 3;
            ItemStackUtil2 itemStackUtil22 = itemStackUtil2;
            List<ItemStack> list = itemStackUtil22.list;
            Iterator<ItemStack> iterator = list.iterator();
            String string = ItemStackUtil2.plainSite_1281(-3198041122370203451L, l);
            block0: while (true) {
                Iterator<ItemStack> iterator2 = iterator;
                boolean bl = ((Iterator)iterator2).hasNext();
                while (bl) {
                    Iterator<ItemStack> iterator3 = iterator;
                    ItemStack class_17992 = (ItemStack)((Iterator)iterator3).next();
                    n = class_17992.method_7960() ? 1 : 0;
                    if (string == null) {
                        if (string != null) continue;
                        if (n == 0) continue block0;
                        ++n2;
                        if (string != null) break block0;
                        continue block0;
                    }
                    break block3;
                }
                break;
            }
            n = n2;
        }
        return n;
    }

    public boolean isEnabled_1137() {
        long l = longValue ^ 0x1BAF7CB0488DL;
        ItemStackUtil2 itemStackUtil2 = this;
        List<ItemStack> list = itemStackUtil2.getList();
        return list.isEmpty();
    }

    public int getInt_65() {
        long l = longValue ^ 0x55BC12AC30F2L;
        Color color = Color.RED;
        return ColorUtils.transparency(color.getRGB(), 0.25f);
    }

    public static void doVoid_579() {
        long l = longValue ^ 0x777C90DC12E5L;
        String string = ItemStackUtil2.plainSite_1282(3988812172355875840L, l);
        int n = boolValue;
        if (string == null) {
            if (n == 0) {
                return;
            }
            FeatureRenderDispatcher class_116842 = ItemStackUtil2.getclass_11684();
            class_116842.method_73002();
            SubmitNodeStorage class_116612 = CONST_2093;
            class_116612.method_72954();
            Minecraft class_3102 = Globals.Minecraft;
            RenderBuffers class_45992 = class_3102.method_22940();
            MultiBufferSource.class_4598 class_45982 = class_45992.method_23000();
            class_45982.method_22993();
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            RenderBuffers class_45993 = MonsterRoomFeature.method_22940();
            MultiBufferSource.class_4598 class_45983 = class_45993.method_23001();
            class_45983.method_22993();
            Minecraft SaveAllCommand = Globals.Minecraft;
            RenderBuffers class_45994 = SaveAllCommand.method_22940();
            OutlineBufferSource class_46182 = class_45994.method_23003();
            class_46182.method_23285();
            n = 3 >> 2;
        }
        boolValue = n;
    }

    private static FeatureRenderDispatcher getclass_11684() {
        long l = longValue ^ 0x70FB32BF13A2L;
        String string = ItemStackUtil2.plainSite_1283(3899022224444994887L, l);
        FeatureRenderDispatcher class_116842 = FeatureRenderDispatcher;
        if (string == null) {
            if (class_116842 == null) {
                Minecraft class_3102 = Globals.Minecraft;
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                RenderBuffers class_45992 = MonsterRoomFeature.method_22940();
                Minecraft SaveAllCommand = Globals.Minecraft;
                Minecraft class_3105 = Globals.Minecraft;
                RenderBuffers class_45993 = class_3105.method_22940();
                Minecraft SaveOffCommand = Globals.Minecraft;
                RenderBuffers class_45994 = SaveOffCommand.method_22940();
                Minecraft SaveOnCommand = Globals.Minecraft;
                FeatureRenderDispatcher = new FeatureRenderDispatcher(CONST_2093, class_3102.method_1541(), class_45992.method_23000(), SaveAllCommand.method_72703(), class_45993.method_23003(), class_45994.method_23001(), SaveOnCommand.font);
            }
            class_116842 = FeatureRenderDispatcher;
        }
        return class_116842;
    }

    public void setIRenderer3D(IRenderer3D iRenderer3D) {
        int n;
        ItemStackUtil2 itemStackUtil23;
        ItemStackUtil2 itemStackUtil2;
        long l = longValue ^ 0x40EF640E766DL;
        ItemStackUtil2 itemStackUtil22 = itemStackUtil2 = itemStackUtil23;
        BlockPos[] class_2338Array = itemStackUtil22.getclass_2338Array();
        int n2 = class_2338Array.length;
        int n3 = n = 5 >> 3;
        while (n3 < n2) {
            boolean bl;
            itemStackUtil23 = class_2338Array[n];
            Minecraft class_3102 = Globals.Minecraft;
            ItemStackUtil2 itemStackUtil24 = itemStackUtil23;
            ClientLevel NarrationElementOutput = class_3102.level;
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            ItemStackUtil2 itemStackUtil25 = itemStackUtil23;
            ClientLevel NarrationSupplier = MonsterRoomFeature.level;
            BlockState class_26802 = ((Level)NarrationElementOutput).method_8320((BlockPos)itemStackUtil24);
            VoxelShape class_2652 = ((BlockBehaviour.class_4971)class_26802).method_26218((BlockGetter)NarrationSupplier, (BlockPos)itemStackUtil25);
            ItemStackUtil2 itemStackUtil26 = itemStackUtil23;
            ItemStackUtil2 itemStackUtil27 = itemStackUtil23;
            ItemStackUtil2 itemStackUtil28 = itemStackUtil23;
            boolean cfr_ignored_0 = 5 >> 2;
            ItemStackUtil2 itemStackUtil29 = itemStackUtil2;
            int n4 = itemStackUtil29.getInt_65();
            boolean bl2 = 3 & 4;
            double d = ((Vec3i)itemStackUtil28).method_10260();
            double d2 = ((Vec3i)itemStackUtil27).method_10264();
            double d3 = ((Vec3i)itemStackUtil26).method_10263();
            VoxelShape class_2654 = class_2652;
            IRenderer3D iRenderer3D2 = iRenderer3D;
            iRenderer3D2.drawShape(class_2654, d3, d2, d, bl2, bl, n4);
            n3 = ++n;
        }
    }

    public ItemStackUtil2(BlockPos class_23382, List<ItemStack> object) {
        long l = longValue ^ 0x46E1D5087998L;
        ItemStackUtil2 itemStackUtil2 = object2;
        Object object2 = object;
        object = itemStackUtil2;
        object();
        ((ItemStackUtil2)object).BlockPos = class_23382;
        Object object3 = object2;
        Object object4 = object;
        ((ItemStackUtil2)object4).list = object3;
    }

    public void setList(List<ItemStack> object) {
        long l = longValue ^ 0x6A44281A0476L;
        ItemStackUtil2 itemStackUtil2 = object2;
        Object object2 = object;
        object = itemStackUtil2;
        Object object3 = object2;
        Object object4 = object;
        ((ItemStackUtil2)object4).list = object3;
    }

    public List<ItemStack> getList_2() {
        long l = longValue ^ 0x3334653424C5L;
        ItemStackUtil2 itemStackUtil2 = this;
        return itemStackUtil2.list;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-8620649797444677589L, -8774496611017852603L, MethodHandles.lookup().lookupClass()).calcLong_10(254817061019674L);
        long l = longValue ^ 0x5BF570F085F8L;
        listOfObject = new Object[120];
        listOfString = new String[120];
        ItemStackUtil2.doVoid_580();
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray2 = new byte[8];
        byArray2 = byArray2;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 8137406489528564468L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                longValue_1 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                CONST_2093 = new SubmitNodeStorage();
                boolean bl = 3 >> 2;
                CONST_2091 = new CipherUtil2((SubmitNodeCollector)CONST_2093, bl, -1, bl);
                FeatureRenderDispatcher = null;
                boolValue = 3 & 4;
                ItemStackUtil2.listOfString[4] = "java/lang/Void";
                ItemStackUtil2.listOfString[7] = "java/lang/Boolean";
                ItemStackUtil2.listOfString[24] = "java/lang/Integer";
                ItemStackUtil2.listOfString[29] = "java/lang/Double";
                ItemStackUtil2.listOfString[41] = "java/lang/Float";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    public boolean calcBool_69(BlockPos class_23382) {
        int n;
        block3: {
            int n2;
            ItemStackUtil2 itemStackUtil2;
            long l = longValue ^ 0x5EE23B3A27D8L;
            ItemStackUtil2 itemStackUtil22 = itemStackUtil2 = this;
            BlockPos[] class_2338Array = itemStackUtil22.getclass_2338Array();
            int n3 = class_2338Array.length;
            String string = ItemStackUtil2.plainSite_1284(172880710785335613L, l);
            n = n2 = 5 >> 3;
            while (n < n3) {
                BlockPos class_23383 = class_23382;
                BlockPos class_23384 = class_2338Array[n2];
                n = ((Vec3i)class_23384).equals((Object)class_23383);
                if (string == null) {
                    if (string != null) continue;
                    if (n != 0) {
                        return (4 ^ 5) != 0;
                    }
                    n = ++n2;
                    continue;
                }
                break block3;
            }
            n = 0;
        }
        return n != 0;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public BlockPos[] getclass_2338Array() {
        block11: {
            block12: {
                block9: {
                    block10: {
                        block8: {
                            var1_1 = ItemStackUtil2.longValue ^ 94449834794313L;
                            var4_2 = this;
                            var6_3 = Globals.Minecraft;
                            var9_4 = var4_2;
                            var13_5 = var9_4.BlockPos;
                            var12_6 = var6_3.level;
                            this = ((Level)var12_6).method_8321(var13_5);
                            var3_7 = ItemStackUtil2.plainSite_1285(4104812342376709036L, var1_1);
                            var16_8 = var4_2;
                            if (var16_8.BlockPos == null) break block8;
                            v0 = this;
                            if (var3_7 != null) break block9;
                            if (v0 != null) break block10;
                        }
                        return new BlockPos[0];
                    }
                    v0 = this;
                }
                v1 = v0 instanceof ChestBlockEntity;
                if (var3_7 != null) break block11;
                if (v1 == 0) break block12;
                (ChestBlockEntity)this;
                var31_9 = Globals.Minecraft;
                var34_10 = var4_2;
                var38_11 = var34_10.BlockPos;
                var37_12 = var31_9.level;
                this = ((Level)var37_12).method_8320(var38_11);
                v2 /* !! */  = this;
                v3 = ChestBlock.TYPE;
                if (var3_7 != null) ** GOTO lbl41
                var41_14 = v2 /* !! */ ;
                var42_13 = v3;
                if (((StateHolder)var41_14).method_28498((Property)var42_13)) {
                    v2 /* !! */  = this;
                    v3 = ChestBlock.TYPE;
lbl41:
                    // 2 sources

                    var52_15 = v3;
                    var51_16 = v2 /* !! */ ;
                    v4 = (ChestType)((StateHolder)var51_16).method_11654((Property)var52_15);
                } else {
                    v4 = ChestType.SINGLE;
                }
                var5_17 = v4;
                var56_18 = ChestType.SINGLE;
                var55_19 = var5_17;
                v1 = (int)((Enum)var55_19).equals(var56_18);
                if (var3_7 == null) {
                    if (v1 == 0) {
                        var62_20 = this;
                        this = ChestBlock.method_9758((BlockState)((BlockState)var62_20));
                        v5 = new BlockPos[2];
                        var65_21 = var4_2;
                        v5[5 >> 3] = var65_21.BlockPos;
                        var68_22 = var4_2;
                        var72_23 = this;
                        var71_24 = var68_22.BlockPos;
                        v5[4 ^ 5] = var71_24.method_10093((Direction)var72_23);
                        return v5;
                    } else {
                        ** GOTO lbl71
                    }
                }
                break block11;
            }
            v1 = 1;
        }
        v6 = new BlockPos[v1];
        var75_25 = var4_2;
        v6[3 & 4] = var75_25.BlockPos;
        return v6;
    }

    public static void doclass_4587_40(PoseStack class_45872, ItemStack class_17992, double d, double d2, double d3, float f, int n) {
        ItemStack class_17993;
        long l = longValue ^ 0x589F5BDDCF38L;
        String string = ItemStackUtil2.plainSite_1286(-1547491790842009123L, l);
        PoseStack class_45873 = class_45872;
        Minecraft class_3102 = Globals.Minecraft;
        if (class_3102.level == null || (class_17993 = class_17992).method_7960()) {
            return;
        }
        class_45872 = new ItemStackRenderState();
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        Minecraft SaveAllCommand = Globals.Minecraft;
        int n2 = n;
        Object var37_15 = null;
        ClientLevel NarrationElementOutput = SaveAllCommand.level;
        ItemDisplayContext DeathMessageType = ItemDisplayContext.GROUND;
        ItemStack class_17994 = class_17992;
        PoseStack class_45874 = class_45872;
        ItemModelResolver class_104422 = MonsterRoomFeature.method_65386();
        class_104422.method_65598((ItemStackRenderState)class_45874, class_17994, DeathMessageType, (Level)NarrationElementOutput, (ItemOwner)var37_15, n2);
        PoseStack class_45875 = class_45872;
        int n3 = ((ItemStackRenderState)class_45875).method_65606();
        if (string == null) {
            float f2;
            if (n3 != 0) {
                return;
            }
            PoseStack class_45876 = class_45873;
            class_45876.method_22903();
            double d4 = d3;
            double d5 = d2;
            double d6 = d;
            PoseStack class_45877 = class_45873;
            class_45877.method_22904(d6, d5, d4);
            float f3 = f2 = f;
            float f4 = f;
            PoseStack class_45878 = class_45877;
            class_45878.method_22905(f4, f3, f2);
            int n4 = 3 ^ 3;
            int n5 = OverlayTexture.NO_OVERLAY;
            int n6 = (int)longValue_1;
            CipherUtil2 cipherUtil2 = CONST_2091;
            PoseStack class_45879 = class_45877;
            PoseStack class_458710 = class_45872;
            ((ItemStackRenderState)class_458710).method_65604(class_45879, (SubmitNodeCollector)cipherUtil2, n6, n5, n4);
            PoseStack class_458711 = class_45873;
            class_458711.method_22909();
            n3 = 2 ^ 3;
        }
        boolValue = n3;
    }

    private static IdentifierException calcclass_151_268(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_678(long l, long l2) {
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
            case 0 -> 21;
            case 1 -> 44;
            case 2 -> 19;
            case 3 -> 30;
            case 4 -> 12;
            case 5 -> 55;
            case 6 -> 47;
            case 7 -> 28;
            case 8 -> 26;
            case 9 -> 36;
            case 10 -> 24;
            case 11 -> 63;
            case 12 -> 52;
            case 13 -> 23;
            case 14 -> 41;
            case 15 -> 61;
            case 16 -> 4;
            case 17 -> 40;
            case 18 -> 5;
            case 19 -> 11;
            case 20 -> 45;
            case 21 -> 42;
            case 22 -> 33;
            case 23 -> 18;
            case 24 -> 16;
            case 25 -> 53;
            case 26 -> 6;
            case 27 -> 9;
            case 28 -> 14;
            case 29 -> 35;
            case 30 -> 51;
            case 31 -> 34;
            case 32 -> 57;
            case 33 -> 8;
            case 34 -> 62;
            case 35 -> 10;
            case 36 -> 49;
            case 37 -> 25;
            case 38 -> 59;
            case 39 -> 38;
            case 40 -> 32;
            case 41 -> 3;
            case 42 -> 7;
            case 43 -> 48;
            case 44 -> 46;
            case 45 -> 54;
            case 46 -> 20;
            case 47 -> 2;
            case 48 -> 39;
            case 49 -> 29;
            case 50 -> 22;
            case 51 -> 50;
            case 52 -> 17;
            case 53 -> 60;
            case 54 -> 27;
            case 55 -> 15;
            case 56 -> 43;
            case 57 -> 37;
            case 58 -> 0;
            case 59 -> 31;
            case 60 -> 56;
            case 61 -> 58;
            case 62 -> 1;
            default -> 13;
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
        ItemStackUtil2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_580() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\";\u0016\u0014xo>!\u0014Hb{.\"_Yfs('\u0005\u0014cw=%_\u01df";
        objectArray[1] = "X+BgP=X+U;\\2B`U%\\'E\u0011\u0007x\u000bl\u0002";
        objectArray[2] = "|Q\u0006\u0002Jb|Q\u0011^Fmf\u001a\u0011@FxakA\u001d\u0017";
        objectArray[3] = "\u001d+\u001d6k\\\u001d+\njgS\u0007`\ntgF\u0000\u0011]-?\f";
        objectArray[4] = Void.TYPE;
        ItemStackUtil2.listOfString[4] = "java/lang/Void";
        objectArray[5] = "`K\n{t~`K\u001d'xqz\u0000\u001d9xd}qJc(/";
        objectArray[6] = "*'SpwC*'D,{L0lD2{Y7\u001d\u0013k#\u001d`!K?iY\u001bv\u0012g\"";
        objectArray[7] = Boolean.TYPE;
        ItemStackUtil2.listOfString[7] = "java/lang/Boolean";
        objectArray[8] = "^~\nkzL^~\u001d7vCD5\u001d)vVCDOt!\u0013\u0001";
        objectArray[9] = "K\u00107IfMK\u0010 \u0015jBQ[ \u000bjWV*rR:";
        objectArray[10] = "-\u0002]\u0019 \u001e1\u0018_E:\n!\u001b\u0014T>\u0002'\u001eN\u00193\u001b+^}[=\t#\u001cI";
        objectArray[11] = "|N\t/3\u0007`T\u000bs)\u0013pW@b-\u001bvR\u001a/(\u001fcP@\u0401";
        objectArray[12] = "aeL\n\u0007\u0019jj]Ez\u0001ymT\f";
        objectArray[13] = "+\u0002,\b?F+\u0002;T3I1I;J3\\68n\u0015j";
        objectArray[14] = "Afgo\u0013`Afp3\u001fo[-p-\u001fz\\\\!rM1";
        objectArray[15] = "<\\`\u000bP\t<\\wW\\\u0006&\u0017wI\\\u0013!f&\u0013\u0005P";
        objectArray[16] = "\u0019\u0002\n`IP\u0019\u0002\u001d<E_\u0003I\u001d\"EJ\u00048L}\u0011\t";
        objectArray[17] = "`\b^x6\u0018`\bI$:\u0017zCI::\u0002}2\u0018ccG";
        objectArray[18] = ":|8-[r:|/qW} 7/oWh'F~4\u0002.";
        objectArray[19] = "v\u001cg\u001cHK}\u0013vS)Ev\u0018r\t";
        objectArray[20] = "9gPjhx9gG6dw#,G(db$]\u0016s3(";
        objectArray[21] = "d3,Wc*o<=\u0018\u000e)c\";D,$b7";
        objectArray[22] = "2tH\u00134q2t_O8~(?_Q8k/N\u000e\u000fa)";
        objectArray[23] = "N\\\u001d\\l9N\\\n\u0000`6T\u0017\n\u001e`#Sf[E4d";
        objectArray[24] = Integer.TYPE;
        ItemStackUtil2.listOfString[24] = "java/lang/Integer";
        objectArray[25] = "G@VauKqeVab\u0017}jL*b\t}\u007fK[3V/4\u0003";
        objectArray[26] = "-v<\fe\u000f-v+Pi\u00007=+Ni\u00150Ly\u001b:T";
        objectArray[27] = "\u000b\u0017xGDQ\u000b\u0017o\u001bH^\u0011\\o\u0005HK\u0016->_\u001c";
        objectArray[28] = "\u0018u\u0016\u0016WY\u0004o\u0014JMM\u0014l_[IE\u0012i\u0005\u0016D\\\u001e)\u0003]KH\u0012u_qwI\u0019c\u0014J@^DC";
        objectArray[29] = Double.TYPE;
        ItemStackUtil2.listOfString[29] = "java/lang/Double";
        objectArray[30] = "eN8DJ~{F\"\u000b(b|[";
        objectArray[31] = "=\u0000<- \u0017#\b&bG\u00162\u0013+8a\u0010";
        objectArray[32] = "^Hue\n\n^Hb9\u0006\u0005D\u0003b'\u0006\u0010Cr0|^Z";
        objectArray[33] = "tXcb>\u000bjPy-v\u000bpZaj\u007f\u00100igft\u0017}Xaf";
        objectArray[34] = "\u001e();# \u001e(>g//\u0004c>y/:\u0003\u0012l%z}B";
        objectArray[35] = "S[R\u000b\tKS[EW\u0005DI\u0010EI\u0005QNa\u0017\u0015P\u0016\t";
        objectArray[36] = "\u001a\u001cGy\u0002[\u001a\u001cP%\u000eT\u0000WP;\u000eA\u0007&\u000bf^";
        objectArray[37] = "'u6#\u0017\b'u!\u007f\u001b\u0007=>!a\u001b\u0012:Os4IV";
        objectArray[38] = "DjW/lXDj@s`W^!@m`BYP\u001204\u0007\u001c";
        objectArray[39] = ":K\u0018P)S&Q\u001a\f3G6RQ\u001d7O0W\u000bP2K%UQ\f>H1\\\rP\u01a1";
        objectArray[40] = "pbh\nr4pb\u007fV~;j)\u007fH~.mX(\u0011'j";
        objectArray[41] = Float.TYPE;
        ItemStackUtil2.listOfString[41] = "java/lang/Float";
        objectArray[42] = "M\u0006&]\u0003%M\u00061\u0001\u000f*WM1\u001f\u000f?P<fE^t";
        objectArray[43] = "R(.|ExR(9 IwHc9>IbO\u0012kc\u001e$\u0005";
        objectArray[44] = "7\u0006xU$\u0002*\u0013 we\u000f2\u0015";
        objectArray[45] = "\u0010{D\u0019.O\faFE4[\u001cb\rT3H\u001a'VC5V\f'`X0U\r\\W^0I";
        objectArray[46] = "<nw\u000eB4<n`RN;&%`LN.!T7\u0011\u0017i";
        objectArray[47] = "F\u001f\u000b*7\u001dF\u001f\u001cv;\u0012\\T\u001ch;\u0007[%M0i";
        objectArray[48] = "o)K)\u001fto)\\u\u0013{ub\\k\u0013nr\u0013\b2E";
        objectArray[49] = "|\n\u0010U=n|\n\u0007\t1afA\u0007\u00171ta0SLf";
        objectArray[50] = "q9J\u0017\t\u001dq9]K\u0005\u0012kr]U\u0005\u0007l\u0003\u000f\bRM(";
        objectArray[51] = "-\u001c\u0016+\u0000\u0014-\u001c\u0001w\f\u001b7W\u0001i\f\u000e0&Q7Z";
        objectArray[52] = ";W`\u0005u)|Ske\u050fM;\u00030\u001ci,}\u0010n\u0003\u000f";
        objectArray[53] = "+\u001cz]\u00185!Kw]'#;X.G\\N.N?[Vr<^~@'ss^z@\u0019\u007f C*#";
        objectArray[54] = ",~Ya|6j4]mA\"xp\u0000f-\u0010/6Q=yG/n\u001c||6tk\u0005}A";
        objectArray[55] = "Rg$?Rp\u0015c/_\u01a3\u0014\u0011$\"9RyS6* (qTa/\"Rf\u001a'*_Kr\r1t2Z~\u001a1M<Nr\u0002a -Be\u0002X.9N}R5?5Y}k#)eSe\b)7\"\u0016\u0014\u0004$5gB(\u0010=4&(/\u0007\"$!D/\u000e)5_";
        objectArray[56] = "\u007f p9a\u0014~u~n\u001f\u001a.g{3s(y !d\"\u007fxwa=a\u0013x~j,\u001f";
        objectArray[57] = "\b6o#d^J$g:\u001eV\u001f6`\"rdHp1}#3\t.:>oP\u00030}{\u001eH\u0016p{4}B\b7>EeWH1q&oI\u000ft\u0000~rI\u001b4l~{B\nJ";
        objectArray[58] = "hy\u0013\u0003v@it\u0017D\u0015\u0015u)\u000eSBA-xV\u0003\u0015\u0014h<RU)\u0000q=\u0013";
        objectArray[59] = "?\u0011\u001b\u0007B\u001ad\u0014\u0002\u0006\u007f\u000eh\u000f\u0007\u001d\u0013<?H_BDk9H\f\u0017\u0001\u00008\u001d\u0002@\u007f";
        objectArray[60] = "S\r\u0003#Wx\u0015G\u0007/jg\u000b\u0012^/=0TO\u0005C[e\u0011\u0016Q2\u000ff\u001a\u0005";
        objectArray[61] = "+fFVm\u007f7zKL\u0012!3gRUn'5\nLNo\u007fuh\u0013F* O";
        objectArray[62] = "\u001d[A\u001bG\u001fZ_J{\u0440{K\u0018PCWG_\u0001Q\u0002=";
        objectArray[63] = "LJx\u0011O%U\u001bn\f26]\u0017p\u0004ea\u0007G-hQ>Z\u0013-\u0005@2M\u0013";
        objectArray[64] = "\u0011>7{'PV:<\u001b\u04904\u0015y`yb\u0005\u0019\u007fb ";
        objectArray[65] = "h}Cn`y=xD;Q\u01cfXw\u0018m#g\"(@?:\u0016";
        objectArray[66] = "5fF\u0000\u0007{aeM\u0013loiv]\u000e\u0000]41\u0007Plc=7CV\u0017ij:Ci\u00072ep\f\u0007\u001dn9l=";
        objectArray[67] = "55UCU\u0004,dC^(\u0017$h]V\u007f@~8\u0003:K\u001f#l\u0000WZ\u00134l";
        objectArray[68] = "J\u0019o/\ni@Nb/5wN\\26YE\u001a\u0018ho\u000e\u0012L\\*i_.XE+(5";
        objectArray[69] = "@5ky~fA |y\u0018jK0rstX\u0018q/%(\u000fA /kdqJ/k{\u0018j\u0019upib}W3u\u0014`3\u0019#iz\"jE!\u0012la}Iv(y\u007f~[Lkl(oA)j\u007fs\u007f&#nl e\u001a7wma\u000f\u001d h}fc\u001d)cl\u0018";
        objectArray[70] = "'3\u0018=d[ejD?\u001f[>bC>H\td6\u0017Rg\t``\\<%P<b";
        objectArray[71] = ",\u0017t:+3'\u00180*W(&\u0007)\";\u001auFw}iMvJ2x4sz\u0019/(W";
        objectArray[72] = "89\u0019[u<\u007f=\u0012;\u04f9Xa{\f\ne3>9MU\u000f";
        objectArray[73] = "fWSavO?J\u0007a\u001aXbR\u00029vj5\u001e^o*=b\u0016\u0010a%EdP\u0012$\u001a\u0000>U_=$\fmH\u000f^";
        objectArray[74] = ";\u001b[Dz>`\u001eBEG*l\u0005G^+\u0018;B\u001f\u0001\u007fO=I\u001aX62gIDHG";
        objectArray[75] = "\u0015sHkD8NvQjy,BmTq\u0015\u001e\u0015*\f.@I\u0013!\tw\b4I!Wgy";
        objectArray[76] = "\u0004\u0007$OA(\u0004\u0017sN'|\u0007\u0007u\u0013KN[D(D'p\u0013J*\u0018U)\u000e\u001e*tM'\u0001\u001f,\u0005Fp\bC\u0015";
        objectArray[77] = "O QrFV\b$Z\u0012\u01ab2K.C/_\fG}^\u007f";
        objectArray[78] = "\u001e\u0012XHs\u000b\u0012\u0014Z\u0011L_N\u0016\u0006M m\u001cPW\u0017p:\u0018\u0006\u001cC2V\u0018\u000f\u0017RL";
        objectArray[79] = "\u0015dI\u0015H2S.M\u0019u-M{\u0014\u0019\"z\u0013)Ku\u0005!\u001cj\u001c\u0014\u0005>\\&";
        objectArray[80] = "_2]Q\brXlOPebTqK4\tuArF\b\u001be\u0000i7\tTe\u0004i\t\u0005\u0007xT\n";
        objectArray[81] = "3LmR\u001b6q^eKa>$LbS\r\fs\n3\f][*Vd]X6;Zs]a8/Vk\r\f)#Ak4\u0002=/Y;Y\u001318Y\u0002\u000f\r! Nn\u000f\u0004*10";
        objectArray[82] = "\u0013pvUtV\u0013o6\u0019\u0018R\u000en&Nt`Z#z\u0010(7\u001dl$QjJ\u0000l\u007f\u0013\u0018";
        objectArray[83] = "\t\u000e\u001a\u00120]\u0005\u0007\u0019\u0015YK\r\u0001\u0004\f!^\r\u0005\u0004\u001c(7\u0018\u0014\u001aO3\u000b\f\r\u001b\u000eYL\u0013R\u0019\u0006:F\r\u0015\\w6K\u000fP\bK\"R\u000e\u0011b";
        objectArray[84] = "9PN\u0015l33\u0007C\u0015S-=\u0015\u0013\f?\u001fiQIUkH?\u0015\u000bS9t+\f\n\u0012S";
        objectArray[85] = "AA\u001bQRIH\u0000\u0017\u001d6\u0015T\u0001\u001c\tMxA\u0017\r\u0015GDS\u0007L\u000e6E\u001c\u0007H\u000e\bIO\u001a\u0018m";
        objectArray[86] = "X5r/|.\u001f1yO\u0538J\u001bl|/w'Qv}5";
        objectArray[87] = "x\u001eaFy\u0000!\u00035F\u0015\u0017|\u001b0\u001ey%(^nD)r|_\"F*\nz\u0019 \u0003\u0015\u001fj\u000e\"\u0016v\u001d~\u0004/y";
        objectArray[88] = "(rt@w\u001bwz1\u001fM\u001f!pu\u007f!\u00124xxC3\u0002uc\t";
        objectArray[89] = "\u0015\fb2\u0002p\u001e\u0003&\"~k\u001f\u001c?*\u0012YL]auB\u000e\b\u001c0+\u0004cJ\u000e82~s\u001c]?5\u001b\u007f\u0014\n:M\u0011r\nX5q\u0005k\u000b\u0019_\"\u0002vJ\nc6\u001bw\u000b`01\u00066\u0018\\$(\u0007wr[37\u0017p\u001e[:<\u0006\u000e";
        objectArray[90] = "`\u0015U\u0004\u001fq:\u0015\u000b\u0014ni1Y\b\u0002\u0002[f\u001fYTU\fgI\u0012\f\u0010`g@\u0019\u001dn";
        objectArray[91] = "8\u0003,;\u000e#$\u001f!!q}'\"')\rm\\Rs*L\u007fb^ 7\u001c\u001c";
        objectArray[92] = "7\u001e\u0006a~o=I\u000baAt7\\[T&x3'Tc9,4\u001b@z8m^";
        objectArray[93] = "f]<\u0000r\u00199Uy_H\u001bkT\u0007R8\u0007\u0002\u0012pDu\u0018<\u001e#Y%{";
        objectArray[94] = "Juk~Ge\rq`\u001e\u01e1\u0001J!;g[`\f2ex";
        objectArray[95] = "\u001c$4=2\u0000\u0005u\" O\u0013\ry<(\u0018DW)`D,\u001b\n}a)=\u0017\u001d}";
        objectArray[96] = "\u0018W\u0007\baQ^\u001d\u0003\u0004\\N@HZ\u0004\u000b\u0019\u001e\u001a\u0004h.BM[Y\u00125\u001c\u0010L";
        objectArray[97] = "/\\zP3\u0001,\u001c#]P\u00017J5d0\u00045NJ]k\b6MtP.\u0013-#)Y6\u0004tN8U!\u0004M@,Y9T Q N9m.E,Vi\u0000?I;VPP|Xw\\n\\/E'?m\\6\u001e)\u0001a\u000f+NJP,\u0015uIvD5\u00144#qS*\u00043OqZ!\u0015M";
        objectArray[98] = "g_\u0013\u0007sL\u007fN\u001b\u000b\u0018{Wk*\u001c`\u0018|LG\u0004q\u0010p";
        objectArray[99] = "M'j\u001eyV\u000f5b\u0007\u0003^Z'e\u001fol\ra4@8;\f7\u007f\u0011}W\f>t\u0000\u0003";
        objectArray[100] = "\\}\u0013Q?;\b~\u0018BT/\u0000m\b_8\u001d]*R\u0000T#T,\u0016\u0007/)\u0003!\u00168=3\\.\u0004Jd.\b.h";
        objectArray[101] = "}6|7?\\waq7\u0000Bys!.lp-7yx;'~1*-9Vuf#q\u0000N-2?v{Dz??I";
        objectArray[102] = "@\u001b0N\bJ]\u001bk\fzRS\u00192Q\u0016`\u0001\\k\u000bD7NU>O\u0007JW\u0004(Rz";
        objectArray[103] = "Z&:[\u0016X\u001d\"1;\u0400<\u0007u=Q\u0013\u0003\u001bi0K";
        objectArray[104] = "Y[{tzmEGvn\u0005;Q[\u0015rn*EF)`~k^7(/~o^\t$|c?=";
        objectArray[105] = "\u001allYP\u001c]hg9\u0388xG?kSUG[#fI*";
        objectArray[106] = "j\u0010Im\u0012t,\u0003\u0017rtp>\u0007\u0010s\u0018Bl@H,N\u0015h\u0017\n}\nyh\u001e\u0001lt";
        objectArray[107] = "im\u00144\u000f3q|\u001c8d1yiw\u001d.^{iUj\u000ebopT+d";
        objectArray[108] = "{\u001b\nT~\u0004=Q\u000eXC\u0010/\u0015SS/\"{T\u000f\rC\u0004\u007fYHZ(N+X\\4";
        objectArray[109] = "(\u0003Y_)F(\u0013\u000e^O\u0019'\u0012\f\b\u0018N~@W\\O\u0018$\u000f\u0011[wN7\u001c\u0018";
        objectArray[110] = "i|hRtR.xc2\u023169z<L1M3-1L";
        objectArray[111] = "\u001cXw])'Z\u0012sQ\u00143HV.Zx\u0001\u001a\u0010q\u0005/VW\u00142Al3O\u0010w@\u0014";
        objectArray[112] = "\u001b\\Cg\u000e\"\f\u0012\u0005bs=\u0013\u001f\u001ab\u001f\u000fARD=seO\u0018GfMi\u001c\u0005\u0017\u0005";
        objectArray[113] = "d&rn]\u0018\"lvb`\f0(+i\f>cip>^i;-2c\u0006\u0000:8%c`";
        objectArray[114] = "\u0011\u001c\rH\npS\u000e\u0005Qpx\u0006\u001c\u0002I\u001cJQZS\u0016A\u001dP\f\u0018G\u000eqP\u0005\u0013Vp";
        objectArray[115] = "\u0015Ck.HcL^?.$t\u0011F:vHFF\u0004`(\u0014\u0011\u001d\u0004gq\u001b \u0007E=~$xE\u0007$._r\u0012\n$\u0011F*\u0019A4/Ko\u0002ZZ";
        objectArray[116] = "W\u000fnI\\ \u0010\u000be)ODPTc[M>UKiN&z\nTuB\\\u007f\u0015^`)";
        objectArray[117] = "\u001b\u0015H\u000fj.\u0012TDC\u000eq\u0016EB_Y&M\u0015\u0018\u0002\u000esJF\u001aW?z\u000bJV";
        objectArray[118] = "\u0004:X5ukUeW+\u0017aP^\u0007=.d\u0006/Aw*h";
        Object[] objectArray2 = objectArray;
        objectArray[119] = "\u0007|E,\"U\r+H,\u001dK\u00039\u00185qyW}Bl!.\u00019\u0000jw\u0012\u0015 \u0001+\u001d";
    }

    private static Class calcClass_512(long l, long l2) {
        Class<?> clazz = null;
        int n = ItemStackUtil2.calcInt_678(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ItemStackUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1536(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1537(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1538(long l, long l2) {
        int n = ItemStackUtil2.calcInt_678(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemStackUtil2.calcClass_512(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemStackUtil2.calcClass_512(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemStackUtil2.calcField_1536(clazz3, string2, clazz2)) != null) {
                    ItemStackUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemStackUtil2.calcField_1537(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemStackUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemStackUtil2.calcClass_512(1356148343290808L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1536(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1537(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1538(long l, long l2) {
        int n = ItemStackUtil2.calcInt_678(l, l2);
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
                clazz3 = ItemStackUtil2.calcClass_512(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemStackUtil2.calcClass_512(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemStackUtil2.calcMethod_1536(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemStackUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemStackUtil2.calcClass_512(1356148343290808L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemStackUtil2.calcMethod_1537(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemStackUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemStackUtil2.calcClass_512(1356148343290808L, 0L);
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

    private static MethodHandle calcMethodHandle_512(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'X' || c == 'z' || c == '\u00e3' || c == 'm') {
                field = ItemStackUtil2.calcField_1538(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'X' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'z' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ItemStackUtil2.calcMethod_1538(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 's' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_680(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ItemStackUtil2.calcMethodHandle_512(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_762(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ String plainSite_1278(long l, long l2) {
        CallSite callSite = siteCS_1278;
        if (callSite == null) {
            callSite = siteCS_1278 = ItemStackUtil2.calcCallSite_762(MethodHandles.lookup(), "\u00f9", MethodType.fromMethodDescriptorString("(JJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_1279(long l, long l2) {
        CallSite callSite = siteCS_1279;
        if (callSite == null) {
            callSite = siteCS_1279 = ItemStackUtil2.calcCallSite_762(MethodHandles.lookup(), "\u00f9", MethodType.fromMethodDescriptorString("(JJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_1280(long l, long l2) {
        CallSite callSite = siteCS_1280;
        if (callSite == null) {
            callSite = siteCS_1280 = ItemStackUtil2.calcCallSite_762(MethodHandles.lookup(), "\u00f9", MethodType.fromMethodDescriptorString("(JJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_1281(long l, long l2) {
        CallSite callSite = siteCS_1281;
        if (callSite == null) {
            callSite = siteCS_1281 = ItemStackUtil2.calcCallSite_762(MethodHandles.lookup(), "\u00f9", MethodType.fromMethodDescriptorString("(JJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_1282(long l, long l2) {
        CallSite callSite = siteCS_1282;
        if (callSite == null) {
            callSite = siteCS_1282 = ItemStackUtil2.calcCallSite_762(MethodHandles.lookup(), "\u00f9", MethodType.fromMethodDescriptorString("(JJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_1283(long l, long l2) {
        CallSite callSite = siteCS_1283;
        if (callSite == null) {
            callSite = siteCS_1283 = ItemStackUtil2.calcCallSite_762(MethodHandles.lookup(), "\u00f9", MethodType.fromMethodDescriptorString("(JJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_1284(long l, long l2) {
        CallSite callSite = siteCS_1284;
        if (callSite == null) {
            callSite = siteCS_1284 = ItemStackUtil2.calcCallSite_762(MethodHandles.lookup(), "\u00f9", MethodType.fromMethodDescriptorString("(JJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_1285(long l, long l2) {
        CallSite callSite = siteCS_1285;
        if (callSite == null) {
            callSite = siteCS_1285 = ItemStackUtil2.calcCallSite_762(MethodHandles.lookup(), "\u00f9", MethodType.fromMethodDescriptorString("(JJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_1286(long l, long l2) {
        CallSite callSite = siteCS_1286;
        if (callSite == null) {
            callSite = siteCS_1286 = ItemStackUtil2.calcCallSite_762(MethodHandles.lookup(), "\u00f9", MethodType.fromMethodDescriptorString("(JJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemStackUtil2.class, "calcObject_680", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

