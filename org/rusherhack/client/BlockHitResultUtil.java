/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.BlockPosUtil2;
import org.rusherhack.client.CipherUtil3;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.accessors.world.IMixinClipContext;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class BlockHitResultUtil
implements Globals {
    private static final Int2ObjectMap<Vec3[]> CONST_4194;
    private static int intValue;
    private static final long longValue;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static Vec3 calcclass_243_4(Entity class_12972, boolean bl) {
        Vec3 VanillaChestLoot;
        block7: {
            int n;
            Entity class_12973;
            long l = longValue ^ 0x1B05F3E46378L;
            Entity class_12974 = class_12973 = class_12972;
            AABB Vec3i = class_12974.method_5829();
            Vec3 PlayerWallHeadBlock = Vec3i.method_1005();
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3102.player;
            AABB HorizontalDirectionalBlock = Vec3i;
            Vec3 VanillaEntityLoot = BlockHitResultUtil.calcclass_243_5(((Entity)class_7462).method_33571(), HorizontalDirectionalBlock);
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
            Vec3 PlayerHeadBlock = ((Entity)ChatTypeDecoration).method_33571();
            Minecraft SaveAllCommand = Globals.Minecraft;
            LocalPlayer class_7464 = SaveAllCommand.player;
            CollisionContext class_37262 = CollisionContext.method_16195((Entity)((Entity)class_7464));
            Vec3[] class_243Array = BlockHitResultUtil.calcclass_243Array(HorizontalDirectionalBlock, 2.0);
            Vec3 PoweredBlock = PlayerWallHeadBlock;
            int n2 = BlockHitResultUtil.getInt_98();
            int n3 = class_243Array.length;
            if (n2 != 0) {
                if (n3 == 0) {
                    return PoweredBlock;
                }
                class_243Array[3 & 4] = VanillaEntityLoot.method_1020(Vec3i.method_61125());
                n3 = class_243Array.length;
            }
            int n4 = n3;
            int n5 = n = 5 >> 3;
            while (n5 < n4) {
                block9: {
                    Entity class_12975;
                    block13: {
                        double d;
                        block10: {
                            Vec3 VanillaFishingLoot;
                            block12: {
                                block11: {
                                    block8: {
                                        class_12972 = class_243Array[n];
                                        class_12972 = class_12972.method_1019(Vec3i.method_61125());
                                        VanillaChestLoot = PlayerHeadBlock;
                                        if (n2 == 0) break block7;
                                        double d2 = VanillaChestLoot.method_1025((Vec3)class_12972) - PlayerHeadBlock.method_1025(PoweredBlock);
                                        d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                                        if (n2 == 0) break block8;
                                        if (d > 0 && n2 != 0) break block9;
                                        d = (double)bl;
                                    }
                                    if (n2 == 0) break block10;
                                    if (d == false) break block11;
                                    d = (double)PoweredBlock.equals((Object)PlayerWallHeadBlock);
                                    if (n2 == 0) break block10;
                                    if (d != false) break block11;
                                    class_12975 = PlayerHeadBlock;
                                    VanillaFishingLoot = class_12972;
                                    if (n2 == 0) break block12;
                                    if (BlockHitResultUtil.calcclass_3965_18((Vec3)class_12975, VanillaFishingLoot, ClipContext.class_3960.OUTLINE, ClipContext.class_242.NONE, class_37262).method_17783() == HitResult.class_240.BLOCK && n2 != 0) break block9;
                                }
                                class_12975 = class_12972;
                                if (n2 == 0) break block13;
                                VanillaFishingLoot = VanillaEntityLoot;
                            }
                            d = (double)class_12975.equals((Object)VanillaFishingLoot);
                        }
                        if (d != false) {
                            return class_12972;
                        }
                        class_12975 = class_12972;
                    }
                    PoweredBlock = class_12975;
                }
                n5 = ++n;
            }
            VanillaChestLoot = PoweredBlock;
        }
        return VanillaChestLoot;
    }

    public static BlockHitResult calcclass_3965_14(ClipContext object) {
        long l = longValue ^ 0x51F739F03773L;
        ClipContext class_39592 = object;
        object = (IMixinClipContext)class_39592;
        return BlockHitResultUtil.calcclass_3965_18(class_39592.method_17750(), class_39592.method_17747(), object.getBlock(), object.getFluid(), object.getCollisionContext());
    }

    public static BlockHitResult calcclass_3965_15(ClipContext object, Predicate<BlockPos> predicate) {
        long l = longValue ^ 0x21D12BC1E626L;
        ClipContext class_39593 = object;
        object = (IMixinClipContext)class_39593;
        ClipContext class_39594 = class_39593;
        return (BlockHitResult)BlockGetter.method_17744((Vec3)class_39593.method_17750(), (Vec3)class_39593.method_17747(), (Object)class_39594, (arg_0, arg_1) -> BlockHitResultUtil.lambda$raycast$0(predicate, (IMixinClipContext)object, class_39594, arg_0, arg_1), class_39592 -> {
            long l = longValue ^ 0x5E8A891FDAF8L;
            return BlockHitResultUtil.calcclass_3965_19(class_39592.method_17750(), class_39592.method_17747());
        });
    }

    public static BlockHitResult calcclass_3965_16(Vec3 VanillaChestLoot, Vec3 PlayerWallHeadBlock, BlockPos class_23382, BlockState class_26802, ClipContext.class_3960 class_39602, ClipContext.class_242 BlockListReport, CollisionContext class_37262) {
        double d;
        VoxelShape class_2652;
        double d2;
        FluidState class_36102;
        int n;
        block9: {
            double d3;
            BlockHitResult class_39652;
            block10: {
                long l = longValue ^ 0x6D228309AF90L;
                n = BlockHitResultUtil.getInt_98();
                Vec3 VanillaEntityLoot = VanillaChestLoot;
                VanillaChestLoot = class_37262;
                class_37262 = VanillaEntityLoot;
                Minecraft class_3102 = Globals.Minecraft;
                ClipContext.class_3960 class_39603 = class_39602;
                BlockState class_26803 = class_26802;
                ClientLevel NarrationElementOutput = class_3102.level;
                BlockPos class_23383 = class_23382;
                Vec3 PlayerHeadBlock = VanillaChestLoot;
                if ((VanillaChestLoot = class_39603.get(class_26803, (BlockGetter)NarrationElementOutput, class_23383, (CollisionContext)PlayerHeadBlock).method_1092((Vec3)class_37262, PlayerWallHeadBlock, class_23382)) == null || class_39602 == ClipContext.class_3960.COLLIDER) break block9;
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                BlockPos class_23384 = class_23382;
                ClientLevel NarrationSupplier = MonsterRoomFeature.level;
                BlockState class_26804 = class_26802;
                class_36102 = ((BlockBehaviour.class_4971)class_26804).method_26224((BlockGetter)NarrationSupplier, class_23384).method_1092((Vec3)class_37262, PlayerWallHeadBlock, class_23382);
                class_39652 = class_36102;
                if (n == 0) break block10;
                if (class_39652 == null) break block9;
                class_39652 = class_36102;
            }
            CollisionContext class_37263 = class_37262;
            double d4 = class_37263.method_1025(VanillaChestLoot.method_17784());
            d2 = class_37263.method_1025(class_39652.method_17784());
            if (d3 < d4) {
                VanillaChestLoot = VanillaChestLoot.method_17779(class_36102.method_17780());
            }
        }
        if (BlockListReport == ClipContext.class_242.NONE) {
            return VanillaChestLoot;
        }
        ClipContext.class_242 NetherPortalBlock = BlockListReport;
        BlockState class_26805 = class_26802;
        class_36102 = ((BlockBehaviour.class_4971)class_26805).method_26227();
        FluidState class_36103 = class_36102;
        if (!NetherPortalBlock.method_17751(class_36103)) {
            return VanillaChestLoot;
        }
        Minecraft SaveAllCommand = Globals.Minecraft;
        BlockPos class_23385 = class_23382;
        ClientLevel NarrationThunk = SaveAllCommand.level;
        FluidState class_36104 = class_36102;
        VoxelShape ClientboundContainerSetSlotPacket = class_2652 = class_36104.method_17776((BlockGetter)NarrationThunk, class_23385);
        if (n != 0) {
            if (ClientboundContainerSetSlotPacket == Shapes.method_1073()) {
                return VanillaChestLoot;
            }
            ClientboundContainerSetSlotPacket = class_2652;
        }
        BlockHitResult class_39653 = ClientboundContainerSetSlotPacket.method_1092((Vec3)class_37262, PlayerWallHeadBlock, class_23382);
        d2 = VanillaChestLoot == null ? Double.MAX_VALUE : class_37262.method_1025(VanillaChestLoot.method_17784());
        double d5 = d = class_39653 == null ? Double.MAX_VALUE : class_37262.method_1025(class_39653.method_17784());
        if (d2 <= d) {
            return VanillaChestLoot;
        }
        return class_39653;
    }

    /*
     * Unable to fully structure code
     */
    public static boolean calcBool_179(BlockPos var0, Direction var1_1) {
        block18: {
            block16: {
                block17: {
                    block15: {
                        var2_2 = BlockHitResultUtil.longValue ^ 82135882323291L;
                        var4_3 = BlockHitResultUtil.getInt_99();
                        var19_5 = var5_4 = var0;
                        var16_6 = Globals.Minecraft;
                        var9_7 = var5_4;
                        var8_8 = var16_6.level;
                        var7_9 = BlockPosUtil2.calcclass_2680_1(var19_5);
                        var0 = ((BlockBehaviour.class_4971)var7_9).method_26218((BlockGetter)var8_8, var9_7);
                        v0 = var0;
                        if (var4_3 != 0) ** GOTO lbl15
                        if (v0.method_1110()) {
                            v1 = new AABB(var5_4);
                        } else {
                            v0 = var0.method_1096((double)var5_4.method_10263(), (double)var5_4.method_10264(), (double)var5_4.method_10260());
lbl15:
                            // 2 sources

                            v1 = v0.method_1107();
                        }
                        var6_10 = v1;
                        var12_11 = Globals.Minecraft;
                        var15_12 = var12_11.player;
                        var0 = ((Entity)var15_12).method_73189();
                        var0 = new AABB(var0.x, var0.y + 0.4, var0.z, var0.x, var0.y + 1.62, var0.z);
                        v2 = var0.method_994(var6_10);
                        if (var4_3 == 0) {
                            if (v2 != 0) {
                                return 3 >> 1;
                            }
                            v2 = CipherUtil3.CONST_4151[var1_1.ordinal()];
                        }
                        if (var4_3 != 0) break block15;
                        switch (v2 ? 1 : 0) {
                            default: {
                                throw new MatchException(null, null);
                            }
                            case 1: {
                                cfr_temp_0 = var0.minY - var6_10.minY;
                                v2 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                if (var4_3 != 0) break block16;
                                if (v2 <= 0) break block17;
                                break block18;
                            }
                            case 2: {
                                cfr_temp_1 = var0.maxY - var6_10.maxY;
                                v2 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                if (var4_3 != 0) break block16;
                                if (v2 >= 0) break block17;
                                break block18;
                            }
                            case 3: {
                                cfr_temp_2 = var0.minZ - var6_10.minZ;
                                v2 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                if (var4_3 != 0) break block16;
                                if (v2 <= 0) break block17;
                                break block18;
                            }
                            case 4: {
                                cfr_temp_3 = var0.maxZ - var6_10.maxZ;
                                v2 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                if (var4_3 != 0) break block16;
                                if (v2 >= 0) break block17;
                                break block18;
                            }
                            case 5: {
                                cfr_temp_4 = var0.minX - var6_10.minX;
                                v2 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                                if (var4_3 != 0) break block16;
                                if (v2 <= 0) break block17;
                                break block18;
                            }
                            case 6: {
                                cfr_temp_5 = var0.maxX - var6_10.maxX;
                                v2 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                            }
                        }
                    }
                    if (var4_3 != 0) break block16;
                    if (v2 < 0) break block18;
                }
                v2 = 1;
            }
            return (boolean)v2;
        }
        return false;
    }

    private static Vec3 calcclass_243_5(Vec3 VanillaChestLoot, AABB HorizontalDirectionalBlock) {
        long l = longValue ^ 0x5ADD93957F54L;
        Vec3 PlayerWallHeadBlock = VanillaChestLoot;
        VanillaChestLoot = HorizontalDirectionalBlock;
        AABB InfestedBlock = HorizontalDirectionalBlock = PlayerWallHeadBlock;
        float f = Mth.method_15363((float)((float)InfestedBlock.x), (float)((float)VanillaChestLoot.minX), (float)((float)VanillaChestLoot.maxX));
        float f2 = Mth.method_15363((float)((float)InfestedBlock.y), (float)((float)VanillaChestLoot.minY), (float)((float)VanillaChestLoot.maxY));
        float f3 = Mth.method_15363((float)((float)InfestedBlock.z), (float)((float)VanillaChestLoot.minZ), (float)((float)VanillaChestLoot.maxZ));
        return new Vec3((double)f, (double)f2, (double)f3);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static float calcFloat_22(BlockPos class_23382) {
        BlockPos class_23383;
        AABB HorizontalDirectionalBlock;
        BlockPos class_23384;
        long l = longValue ^ 0x2BE9529B0AA7L;
        int n = BlockHitResultUtil.getInt_99();
        BlockPos class_23385 = class_23384 = class_23382;
        Minecraft class_3102 = Globals.Minecraft;
        BlockPos class_23386 = class_23384;
        ClientLevel NarrationElementOutput = class_3102.level;
        BlockState class_26802 = BlockPosUtil2.calcclass_2680_1(class_23385);
        class_23382 = ((BlockBehaviour.class_4971)class_26802).method_26218((BlockGetter)NarrationElementOutput, class_23386);
        VoxelShape class_2652 = class_23382;
        if (n == 0) {
            if (class_2652.method_1110()) {
                HorizontalDirectionalBlock = Shapes.method_1077().method_1107();
                class_23383 = class_23384;
                return BlockHitResultUtil.calcFloat_23(HorizontalDirectionalBlock.method_996(class_23383));
            }
            class_2652 = class_23382;
        }
        HorizontalDirectionalBlock = class_2652.method_1107();
        class_23383 = class_23384;
        return BlockHitResultUtil.calcFloat_23(HorizontalDirectionalBlock.method_996(class_23383));
    }

    private static /* synthetic */ BlockHitResult lambda$raycast$0(Predicate predicate, IMixinClipContext iMixinClipContext, ClipContext class_39592, ClipContext class_39593, BlockPos class_23382) {
        BlockPos class_23383;
        BlockState class_26802;
        Predicate predicate2;
        block7: {
            Predicate predicate3;
            block6: {
                long l = longValue ^ 0x7645808331EFL;
                int n = BlockHitResultUtil.getInt_99();
                predicate3 = predicate2 = predicate;
                if (n != 0) break block6;
                if (predicate3 == null) break block7;
                predicate3 = predicate2;
            }
            if (!predicate3.test(class_23382)) {
                return null;
            }
        }
        if (((BlockBehaviour.class_4971)(class_26802 = (predicate = BlockPosUtil2.calcclass_2680_1(class_23383 = class_23382)))).method_26215()) {
            if (predicate2 == null) {
                return null;
            }
            Block class_22482 = net.minecraft.world.level.block.Blocks.BEDROCK;
            predicate = class_22482.method_9564();
        }
        CollisionContext class_37262 = ((IMixinClipContext)class_39592).getCollisionContext();
        ClipContext.class_242 BlockListReport = iMixinClipContext.getFluid();
        ClipContext.class_3960 class_39602 = iMixinClipContext.getBlock();
        Predicate predicate4 = predicate;
        BlockPos class_23384 = class_23382;
        Vec3 VanillaChestLoot = class_39593.method_17747();
        Vec3 PlayerWallHeadBlock = class_39593.method_17750();
        return BlockHitResultUtil.calcclass_3965_16(PlayerWallHeadBlock, VanillaChestLoot, class_23384, (BlockState)predicate4, class_39602, BlockListReport, class_37262);
    }

    private static boolean calcBool_180(AABB HorizontalDirectionalBlock, float f, float f2) {
        AABB InfestedBlock;
        block3: {
            int n;
            block2: {
                long l = longValue ^ 0xBB0526A038DL;
                InfestedBlock = HorizontalDirectionalBlock;
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                HorizontalDirectionalBlock = ((Entity)class_7462).method_33571();
                int n2 = BlockHitResultUtil.getInt_99();
                n = InfestedBlock.method_1006((Vec3)HorizontalDirectionalBlock);
                if (n2 != 0) break block2;
                if (n == 0) break block3;
                n = 4 ^ 5;
            }
            return n != 0;
        }
        AABB WritableRegistry = HorizontalDirectionalBlock;
        Vec3 VanillaChestLoot = WritableRegistry.method_1019(Vec3.method_1030((float)f2, (float)f).method_1021(WritableRegistry.method_1022(InfestedBlock.method_1005())));
        return InfestedBlock.method_992((Vec3)HorizontalDirectionalBlock, VanillaChestLoot).isPresent();
    }

    /*
     * Unable to fully structure code
     */
    public static Vec3 calcclass_243_6(BlockPos var0, @Nullable Direction var1_1, boolean var2_2) {
        block13: {
            block12: {
                var3_4 = BlockHitResultUtil.longValue ^ 4842960628089L;
                var5_5 = BlockHitResultUtil.getInt_99();
                var50_7 = var6_6 = var0;
                var47_8 = Globals.Minecraft;
                var20_9 = var6_6;
                var19_10 = var47_8.level;
                var18_11 = BlockPosUtil2.calcclass_2680_1((BlockPos)var50_7);
                v0 = var9_12 = ((BlockBehaviour.class_4971)var18_11).method_26218((BlockGetter)var19_10, (BlockPos)var20_9);
                if (var5_5 != 0) ** GOTO lbl14
                if (v0.method_1110()) {
                    v1 = Shapes.method_1077().method_1107();
                } else {
                    v0 = var9_12;
lbl14:
                    // 2 sources

                    v1 = v0.method_1107();
                }
                var7_13 = v1;
                var8_14 = var7_13.method_996((BlockPos)var6_6).method_1005();
                v2 = var1_1;
                if (var5_5 == 0) {
                    if (v2 == null) {
                        return var8_14;
                    }
                    v2 = var1_1;
                }
                var0 = v2.method_62676();
                var10_15 = var9_12.method_1105(var1_1.method_10166()) / 2.0;
                var9_12 = var8_14.method_1031(var0.x * var10_15, var0.y * var10_15, var0.z * var10_15);
                if (!var2_2) {
                    return var9_12;
                }
                var23_16 = Globals.Minecraft;
                var26_17 = var23_16.player;
                var2_3 = ((Entity)var26_17).method_33571();
                var8_14 = var9_12;
                var29_18 = Globals.Minecraft;
                var36_19 = var29_18.player;
                var35_20 = ClipContext.class_242.NONE;
                var34_21 = ClipContext.class_3960.OUTLINE;
                var33_22 = var8_14;
                var32_23 = var2_3;
                var0 = BlockHitResultUtil.calcclass_3965_17(var32_23, var33_22, var34_21, var35_20, (Entity)var36_19);
                v3 = var0.method_17783().equals(HitResult.class_240.BLOCK);
                if (var5_5 != 0) break block12;
                if (!v3) ** GOTO lbl-1000
                v3 = var0.method_17777().equals((Object)var6_6);
            }
            if (var5_5 != 0) break block13;
            if (!v3) ** GOTO lbl-1000
            v3 = var0.method_17780().equals(var1_1);
        }
        if (v3) {
            v4 = var2_3.method_1025(var8_14);
        } else lbl-1000:
        // 3 sources

        {
            v4 = 1.7976931348623157E308;
        }
        var10_15 = v4;
        var0 = Direction.values();
        var12_24 = var0.length;
        v5 = var13_25 = 3 & 4;
        while (v5 < var12_24) {
            block15: {
                block16: {
                    block17: {
                        block14: {
                            v6 = var0[var13_25];
                            if (var5_5 != 0) break block14;
                            if (v6.method_10166().equals(var1_1.method_10166()) && var5_5 == 0) break block15;
                            v6 = var14_26;
                        }
                        var15_27 = v6.method_62676();
                        var16_28 = var7_13.method_990(var14_26.method_10166()) / 3.0;
                        var14_26 = var9_12.method_1031(var15_27.x * var16_28, var15_27.y * var16_28, var15_27.z * var16_28);
                        var16_28 = var2_3.method_1025((Vec3)var14_26);
                        var39_29 = Globals.Minecraft;
                        var46_34 = var39_29.player;
                        var45_33 = ClipContext.class_242.NONE;
                        var44_32 = ClipContext.class_3960.OUTLINE;
                        var43_31 = var14_26;
                        var15_27 = BlockHitResultUtil.calcclass_3965_17(var42_30, var43_31, var44_32, var45_33, (Entity)var46_34);
                        v5 = (int)var15_27.method_17783().equals(HitResult.class_240.BLOCK);
                        if (var5_5 != 0) break block16;
                        if (v5 == 0) break block17;
                        v5 = (int)var15_27.method_17777().equals((Object)var6_6);
                        if (var5_5 != 0) continue;
                        if (v5 == 0) break block15;
                        v5 = (int)var15_27.method_17780().equals(var1_1);
                        if (var5_5 != 0) break block16;
                        if (v5 == 0 && var5_5 == 0) break block15;
                    }
                    v5 = var16_28 == var10_15 ? 0 : (var16_28 < var10_15 ? -1 : 1);
                }
                if (var5_5 != 0) continue;
                if (v5 < 0) {
                    var8_14 = var14_26;
                    var10_15 = var16_28;
                }
            }
            v5 = ++var13_25;
        }
        return var8_14;
    }

    public static BlockHitResult calcclass_3965_17(Vec3 VanillaChestLoot, Vec3 PlayerWallHeadBlock, ClipContext.class_3960 class_39602, ClipContext.class_242 BlockListReport, Entity class_12972) {
        long l = longValue ^ 0x35A03DE612B1L;
        Vec3 VanillaEntityLoot = VanillaChestLoot;
        VanillaChestLoot = class_12972;
        class_12972 = VanillaEntityLoot;
        Vec3 PlayerHeadBlock = VanillaChestLoot;
        return BlockHitResultUtil.calcclass_3965_18((Vec3)class_12972, PlayerWallHeadBlock, class_39602, BlockListReport, CollisionContext.method_16195((Entity)((Entity)PlayerHeadBlock)));
    }

    /*
     * Exception decompiling
     */
    public static BlockHitResult calcclass_3965_18(Vec3 var0, Vec3 var1_1, ClipContext.class_3960 var2_2, ClipContext.class_242 var3_3, CollisionContext var4_4) {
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

    private static int calcInt_1413(AABB HorizontalDirectionalBlock, double d) {
        long l = longValue ^ 0x6F028F3DDCEBL;
        AABB InfestedBlock = HorizontalDirectionalBlock;
        int n = Double.hashCode(InfestedBlock.method_17939());
        long cfr_ignored_0 = 0x22C2649EE3C6D0D4L ^ l;
        n = 31 * n + Double.hashCode(InfestedBlock.method_17940());
        long cfr_ignored_1 = 0x7B8E85A9422FEA20L ^ l;
        n = 31 * n + Double.hashCode(InfestedBlock.method_17941());
        long cfr_ignored_2 = 0x7B8E85A9422FEA20L ^ l;
        n = 31 * n + Double.hashCode(d);
        return n;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(4761514116331831058L, -671431701261197277L, MethodHandles.lookup().lookupClass()).calcLong_10(237646918587869L);
        long l = longValue ^ 0x3AE75A7D49C7L;
        listOfObject = new Object[187];
        listOfString = new String[187];
        BlockHitResultUtil.doVoid_1128();
        map = new HashMap(13);
        BlockHitResultUtil.setInt_36(67);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "A^\u00a4wdA\t3*\u001a\u00b1U\u00884\u000b\u00a1";
        int n2 = "A^\u00a4wdA\t3*\u001a\u00b1U\u00884\u000b\u00a1".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        listOfLong = lArray;
        listOfInteger = new Integer[2];
        CONST_4194 = new Int2ObjectOpenHashMap();
        BlockHitResultUtil.listOfString[1] = "java/lang/Double";
        BlockHitResultUtil.listOfString[4] = "java/lang/Integer";
        BlockHitResultUtil.listOfString[6] = "java/lang/Float";
        BlockHitResultUtil.listOfString[26] = "java/lang/Boolean";
        BlockHitResultUtil.listOfString[28] = "java/lang/Void";
    }

    @Deprecated
    public static boolean calcBool_181(Vec3 VanillaChestLoot) {
        long l = longValue ^ 0x5F0A77FB0CFDL;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        if (BlockHitResultUtil.calcclass_3965_14(new ClipContext(((Entity)class_7462).method_33571(), VanillaChestLoot, ClipContext.class_3960.OUTLINE, ClipContext.class_242.NONE, (Entity)MonsterRoomFeature.player)).method_17783() != HitResult.class_240.MISS) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    @Deprecated
    public static boolean calcBool_182(BlockPos class_23382) {
        boolean bl;
        block3: {
            block4: {
                block2: {
                    BlockPos class_23383;
                    long l = longValue ^ 0x6C282AE91299L;
                    BlockPos class_23384 = class_23383 = class_23382;
                    float f = BlockHitResultUtil.calcFloat_22(class_23384) + 1.74f;
                    Minecraft class_3102 = Globals.Minecraft;
                    LocalPlayer class_7462 = class_3102.player;
                    Vec3 VanillaChestLoot = ((Entity)class_7462).method_33571();
                    float[] fArray = RotationUtils.getRotations(Vec3.method_24953((Vec3i)class_23384));
                    int n = BlockHitResultUtil.getInt_98();
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    Vec3 PlayerWallHeadBlock = VanillaChestLoot.method_1019(((IMixinEntity)MonsterRoomFeature.player).invokeCalculateViewVector(fArray[3 & 5], fArray[5 >> 3]).method_1021((double)f));
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    if ((PlayerWallHeadBlock = BlockHitResultUtil.calcclass_3965_14(new ClipContext(VanillaChestLoot, PlayerWallHeadBlock, ClipContext.class_3960.OUTLINE, ClipContext.class_242.NONE, (Entity)SaveAllCommand.player))).method_17783() == HitResult.class_240.MISS) break block2;
                    bl = class_23383.equals((Object)PlayerWallHeadBlock.method_17777());
                    if (n == 0) break block3;
                    if (bl) break block4;
                }
                return true;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    public static Vec3 calcclass_243_7(BlockPos var0, @Nullable Direction var1_1) {
        var2_2 = BlockHitResultUtil.longValue ^ 3504440432910L;
        var4_3 = BlockHitResultUtil.getInt_99();
        var16_5 = var5_4 = var0;
        var13_6 = Globals.Minecraft;
        var12_7 = var5_4;
        var11_8 = var13_6.level;
        var10_9 = BlockPosUtil2.calcclass_2680_1(var16_5);
        v0 = var7_10 = ((BlockBehaviour.class_4971)var10_9).method_26218((BlockGetter)var11_8, var12_7);
        if (var4_3 != 0) ** GOTO lbl15
        if (v0.method_1110()) {
            v1 = Shapes.method_1077().method_1107();
            v2 = var5_4;
        } else {
            v0 = var7_10;
lbl15:
            // 2 sources

            v1 = v0.method_1107();
            v2 = var5_4;
        }
        var6_11 = v1.method_996(v2).method_1005();
        v3 = var1_1;
        if (var4_3 == 0) {
            if (v3 == null) {
                return var6_11;
            }
            v3 = var1_1;
        }
        var0 = v3.method_62676();
        var8_12 = var7_10.method_1105(var1_1.method_10166()) / 2.0;
        return var6_11.method_1031(var0.x * var8_12, var0.y * var8_12, var0.z * var8_12);
    }

    private static BlockHitResult calcclass_3965_19(Vec3 VanillaChestLoot, Vec3 PlayerWallHeadBlock) {
        long l = longValue ^ 0x5E595A365341L;
        Vec3 VanillaEntityLoot = VanillaChestLoot;
        VanillaChestLoot = PlayerWallHeadBlock;
        PlayerWallHeadBlock = VanillaEntityLoot;
        Vec3 PlayerHeadBlock = VanillaChestLoot;
        return BlockHitResult.method_17778((Vec3)PlayerHeadBlock, (Direction)Direction.method_58251((Vec3)PlayerWallHeadBlock.method_1020(VanillaChestLoot)), (BlockPos)BlockPos.method_49638((Position)PlayerHeadBlock));
    }

    private static float calcFloat_23(AABB HorizontalDirectionalBlock) {
        long l = longValue ^ 0x67D798B484E3L;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        Vec3 VanillaChestLoot = ((Entity)class_7462).method_33571();
        return (float)VanillaChestLoot.method_1022(BlockHitResultUtil.calcclass_243_5(VanillaChestLoot, HorizontalDirectionalBlock));
    }

    public static Vec3[] calcclass_243Array(AABB object, double d) {
        double d2;
        double d3;
        double d4;
        double d5;
        int n;
        double d6;
        Vec3[] class_243Array;
        block18: {
            Object object2;
            block17: {
                double d7;
                block15: {
                    block16: {
                        double d8;
                        block13: {
                            block14: {
                                long l = longValue ^ 0x7EBC4808C9CAL;
                                class_243Array = object;
                                class_243Array = class_243Array.method_989(-class_243Array.minX, -class_243Array.minY, -class_243Array.minZ);
                                d6 = 1.0 / ((class_243Array.maxX - class_243Array.minX) * d + 1.0);
                                n = BlockHitResultUtil.getInt_99();
                                d5 = 1.0 / ((class_243Array.maxY - class_243Array.minY) * d + 1.0);
                                d4 = 1.0 / ((class_243Array.maxZ - class_243Array.minZ) * d + 1.0);
                                double d9 = d6 - 0.0;
                                d8 = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                                if (n != 0) break block13;
                                if (d8 < 0) break block14;
                                double d10 = d5 - 0.0;
                                d8 = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                                if (n != 0) break block13;
                                if (d8 < 0) break block14;
                                double d11 = d4 - 0.0;
                                d7 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                                if (n != 0) break block15;
                                if (d7 >= 0) break block16;
                            }
                            d8 = 0.0;
                        }
                        return new Vec3[d8];
                    }
                    d7 = BlockHitResultUtil.calcInt_1413((AABB)class_243Array, d);
                }
                d3 = d7;
                object = (Vec3[])CONST_4194.get((int)d3);
                object2 = object;
                if (n != 0) break block17;
                if (object2 == null) break block18;
                object2 = object;
            }
            return object2;
        }
        d = (1.0 - Math.floor(1.0 / d6) * d6) / 2.0;
        double d12 = (1.0 - Math.floor(1.0 / d5) * d5) / 2.0;
        double d13 = (1.0 - Math.floor(1.0 / d4) * d4) / 2.0;
        object = new ArrayList();
        double d14 = d2 = 0.0;
        while (d14 <= 1.0) {
            double d15;
            block12: {
                double d16;
                double d17 = Mth.method_16436((double)(d2 + d), (double)class_243Array.minX, (double)class_243Array.maxX);
                double d18 = d16 = 0.0;
                block1: while (d18 <= 1.0) {
                    double d19 = Mth.method_16436((double)(d16 + d12), (double)class_243Array.minY, (double)class_243Array.maxY);
                    d15 = 0.0;
                    d14 = 0.0;
                    if (n == 0) {
                        double d20 = d15;
                        while (d14 <= 1.0) {
                            double d21 = Mth.method_16436((double)(d20 + d13), (double)class_243Array.minZ, (double)class_243Array.maxZ);
                            object.add(new Vec3(d17, d19, d21));
                            d18 = d20 += d4;
                            if (n != 0) continue block1;
                        }
                        d18 = d16 + d5;
                        continue;
                    }
                    break block12;
                }
                double d22 = d2 + d6;
                d15 = d22;
                d14 = d22;
            }
            d2 = d15;
        }
        Vec3 VanillaChestLoot = class_243Array.method_1005();
        object.sort(Comparator.comparingDouble(PlayerWallHeadBlock -> {
            long l = longValue ^ 0x7EF508F20D98L;
            Vec3 VanillaEntityLoot = VanillaChestLoot;
            VanillaChestLoot = PlayerWallHeadBlock;
            PlayerWallHeadBlock = VanillaEntityLoot;
            return VanillaChestLoot.method_1025(PlayerWallHeadBlock);
        }));
        Vec3[] class_243Array2 = object.toArray(new Vec3[2 & 5]);
        CONST_4194.put((int)d3, (Object)class_243Array2);
        return class_243Array2;
    }

    public static boolean calcBool_183(Entity class_12972, float f, float f2) {
        Entity class_12973;
        long l = longValue ^ 0x50A19406D092L;
        float f3 = f2;
        Entity class_12974 = class_12973 = class_12972;
        return BlockHitResultUtil.calcBool_180(class_12974.method_5829(), f, f3);
    }

    public static float calcFloat_24(Entity class_12972) {
        long l = longValue ^ 0x7A100CE26C49L;
        Entity class_12973 = class_12972;
        return BlockHitResultUtil.calcFloat_23(class_12973.method_5829());
    }

    public static boolean calcBool_184(BlockPos class_23382, float f, float f2) {
        Vec3 VanillaChestLoot;
        BlockPos class_23383;
        block5: {
            BlockState class_26802;
            block4: {
                long l = longValue ^ 0x508DD3869023L;
                int n = BlockHitResultUtil.getInt_99();
                BlockPos class_23384 = class_23383 = class_23382;
                class_23382 = BlockPosUtil2.calcclass_2680_1(class_23384);
                class_26802 = class_23382;
                if (n != 0) break block4;
                BlockState class_26803 = class_26802;
                if (!((BlockBehaviour.class_4971)class_26803).method_26215()) break block5;
                Block class_22482 = net.minecraft.world.level.block.Blocks.BEDROCK;
                class_26802 = class_22482.method_9564();
            }
            class_23382 = class_26802;
        }
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        Vec3 PlayerWallHeadBlock = VanillaChestLoot = ((Entity)class_7462).method_33571();
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
        CollisionContext class_37262 = CollisionContext.method_16195((Entity)((Entity)ChatTypeDecoration));
        ClipContext.class_242 BlockListReport = ClipContext.class_242.SOURCE_ONLY;
        ClipContext.class_3960 class_39602 = ClipContext.class_3960.OUTLINE;
        BlockPos class_23385 = class_23382;
        BlockPos class_23386 = class_23383;
        Vec3 VanillaEntityLoot = PlayerWallHeadBlock;
        Vec3 PlayerHeadBlock = PlayerWallHeadBlock.method_1019(Vec3.method_1030((float)f2, (float)f).method_1021(PlayerWallHeadBlock.method_1022(Vec3.method_24953((Vec3i)class_23383))));
        if (BlockHitResultUtil.calcclass_3965_16(VanillaEntityLoot, PlayerHeadBlock, class_23386, (BlockState)class_23385, class_39602, BlockListReport, class_37262) != null) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    public static void setInt_36(int n) {
        intValue = n;
    }

    public static int getInt_98() {
        return intValue;
    }

    public static int getInt_99() {
        int n = BlockHitResultUtil.getInt_98();
        if (n == 0) {
            return 24;
        }
        return 0;
    }

    private static MatchException calcMatchException_19(MatchException matchException) {
        return matchException;
    }

    private static int calcInt_1414(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4488;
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
            BlockHitResultUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1415(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BlockHitResultUtil.calcInt_1414(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1625(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1416(long l, long l2) {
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
            case 0 -> 20;
            case 1 -> 16;
            case 2 -> 34;
            case 3 -> 45;
            case 4 -> 37;
            case 5 -> 13;
            case 6 -> 1;
            case 7 -> 54;
            case 8 -> 17;
            case 9 -> 44;
            case 10 -> 7;
            case 11 -> 52;
            case 12 -> 35;
            case 13 -> 31;
            case 14 -> 61;
            case 15 -> 49;
            case 16 -> 55;
            case 17 -> 58;
            case 18 -> 8;
            case 19 -> 57;
            case 20 -> 32;
            case 21 -> 18;
            case 22 -> 48;
            case 23 -> 23;
            case 24 -> 10;
            case 25 -> 46;
            case 26 -> 21;
            case 27 -> 43;
            case 28 -> 5;
            case 29 -> 19;
            case 30 -> 41;
            case 31 -> 59;
            case 32 -> 63;
            case 33 -> 15;
            case 34 -> 14;
            case 35 -> 51;
            case 36 -> 56;
            case 37 -> 50;
            case 38 -> 9;
            case 39 -> 36;
            case 40 -> 39;
            case 41 -> 62;
            case 42 -> 33;
            case 43 -> 11;
            case 44 -> 3;
            case 45 -> 24;
            case 46 -> 0;
            case 47 -> 40;
            case 48 -> 30;
            case 49 -> 2;
            case 50 -> 47;
            case 51 -> 12;
            case 52 -> 29;
            case 53 -> 42;
            case 54 -> 6;
            case 55 -> 25;
            case 56 -> 38;
            case 57 -> 53;
            case 58 -> 27;
            case 59 -> 60;
            case 60 -> 26;
            case 61 -> 28;
            case 62 -> 4;
            default -> 22;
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
        BlockHitResultUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1128() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Mf\u0003\u0017I\rMf\u0014KE\u0002W-\u0014UE\u0017P\\E\r\u0017";
        objectArray[1] = Double.TYPE;
        BlockHitResultUtil.listOfString[1] = "java/lang/Double";
        objectArray[2] = "Wu%Q\u0012\u000bWu2\r\u001e\u0004M>2\u0013\u001e\u0011JOcLG";
        objectArray[3] = "\u0000pF\u007f)y\u000b\u007fW0Cz\u001fs\\{";
        objectArray[4] = Integer.TYPE;
        BlockHitResultUtil.listOfString[4] = "java/lang/Integer";
        objectArray[5] = "D'\u000e%9>D'\u0019y51^l\u0019g5$Y\u001dI>ge";
        objectArray[6] = Float.TYPE;
        BlockHitResultUtil.listOfString[6] = "java/lang/Float";
        objectArray[7] = "\u0014&Gt[X\u0014&P(WW\u000emP6WB\t\u001c\u0001i\u0005\t";
        objectArray[8] = "r.\u000bT\u001e4r.\u001c\b\u0012;he\u001c\u0016\u0012.o\u0014MIDi";
        objectArray[9] = "w\u001f\u0014bbyw\u001f\u0003>nvmT\u0003 ncj%Su9%";
        objectArray[10] = "q}(@\n4q}?\u001c\u0006;k6?\u0002\u0006.lGn]Rm";
        objectArray[11] = "\u0010 E-\u0004b\u0010 Rq\bm\nkRo\bx\r\u001a\u0002:\\2Z&]b\u001ax!w\u00051";
        objectArray[12] = "\u0016`\\$y\n\u0016`Kxu\u0005\f+Kfu\u0010\u000bZ\u001a9-G\u001biIyg<J1\u0018";
        objectArray[13] = "o)\u0016\u0000\u000bko)\u0001\\\u0007dub\u0001B\u0007qr\u0013Q\u001fV";
        objectArray[14] = "r\u0000G|\u001b\u0004r\u0000P \u0017\u000bhKP>\u0017\u001eo:\u0004f@";
        objectArray[15] = "\u001b\r\u0015{\u0003{\u001b\r\u0002'\u000ft\u0001F\u00029\u000fa\u00067Rl[+Q\u000b\r4\u001da*[Xc^";
        objectArray[16] = " &TZ\u0015(<<V\u0006\u000f<,?\u001d\u0017\u000b4*:GZ\u0421";
        objectArray[17] = "/5F\u0015E`/5QIIo5~QWIz2\u000f\u0001\u0002\u001d0";
        objectArray[18] = "H1\u007fp$}C>n?GpV3aTrrG }xe\u007f";
        objectArray[19] = ";Hcg5}'Ra;/i7Q**+a1Tpg&x=\u0014C%(j5Vw";
        objectArray[20] = ";x:\u007f\u0005\u0004;x-#\t\u000b!3-=\t\u001e&B|g]";
        objectArray[21] = "\u0013MXGV}\u0013MO\u001bZr\t\u0006O\u0005Zg\u000ew\u001eZ\u000e$YK@\bHg\"\u001a\u001f\\\n";
        objectArray[22] = "1KA8\u0007x1KVd\u000bw+\u0000Vz\u000bb,q\u0007#S";
        objectArray[23] = "w\u0018F\u000e,5w\u0018QR :mSQL /j\"\u0004\u0013y";
        objectArray[24] = "<y\u0003\u001fq{<y\u0014C}t&2\u0014]}a!CE\u0007$\"";
        objectArray[25] = "eh^r_=ehI.S2\u007f#I0S'xR\u001be\u0000f";
        objectArray[26] = Boolean.TYPE;
        BlockHitResultUtil.listOfString[26] = "java/lang/Boolean";
        objectArray[27] = "\u000fLR?\"4\u0013VPc8 \u0003U\u001br<(\u0005PA?\u056e";
        objectArray[28] = Void.TYPE;
        BlockHitResultUtil.listOfString[28] = "java/lang/Void";
        objectArray[29] = "H6FuR\u0018V>\\:3\u001dV>_z\u001d\u0001";
        objectArray[30] = "c>\u001f}D~g#\u001flY~$,P{^b~#]&Cy~9\u001fADc8\u0005SbOt~\u0007Px";
        objectArray[31] = "yO\\\u0018bEgGFW\u0000Y`Z";
        objectArray[32] = ",\u0004Z>\u0018\u0002'\u000bKqy\f,\u0000O+";
        objectArray[33] = "$i``pq:az/\u001dk#xws?p!z";
        objectArray[34] = "]074(CC8-{`CY25<iX\u0019\u0005.\u0011iCU=$\u0013sXT%(:h";
        objectArray[35] = "\f\u0019t{`=\u0007\u0016e4\u00030\u0012\u0010";
        objectArray[36] = "\u0006``eY<s@kjHs\u0012N`aL)f";
        objectArray[37] = "Ly\u0013\f\u0011e9Y\u0018\u0003\u0000*XW\u0013\b\u0004p,";
        objectArray[38] = "\u000blZ`qP\u000blM<}_\u0011'M\"}J\u0016V\u001dy.\u000f";
        objectArray[39] = "\u001bM-^0h\u001bM:\u0002<g\u0001\u0006:\u001c<r\u0006whBd6";
        objectArray[40] = "8l:tN9\u000eI:tYe\u0002F ?Y{\u0002S'N\b#P\u001b";
        objectArray[41] = "k1zv\u0019\\w+x*\u0003Hg(3;\u0007@a-iv\nYmm|;\bLw0r*\u0018\u0007s,o4\u000f\u0007M\u000et \u0002GG/t((Fj7x \u001f";
        objectArray[42] = "$]\u000eJbh\u0012x\u000eJu4\u001ew\u0014\u0001u*\u001eb\u0013p$uJ![";
        objectArray[43] = "\u00067=kG5\u0018?'$\u000f5\u00025?c\u0006.B\u0014\"L\u001c.\u000f\"\"e\u0007";
        objectArray[44] = "3\u001e\u0013wVX-\u0016\t8\u001eX7\u001c\u0011\u007f\u0017Cw9\u0010x\u001bY0\u0010\u000b";
        objectArray[45] = "s;QF\u007f;s;F\u001as4ipF\u0004s!n\u0001\u0016^#b";
        objectArray[46] = "o\\lm\u0002To\\{1\u000e[u\u0017{/\u000eNrf*q[\u000b";
        objectArray[47] = "B;w;\u0011mB;`g\u001dbXp`y\u001dw_\u00011'H<";
        objectArray[48] = "N\u0011`uy@P\u0019z:1@J\u0013b}8[\n dq3\\G\u0011bq";
        objectArray[49] = "#3\u0018\u001d4\u001b#3\u000fA8\u00149x\u000f_8\u0001>\t^\u000bhJ";
        objectArray[50] = "O^m/\"JO^zs.EU\u0015zm.PRd+2|\u001b\u0005Xu`<P~\t*2v";
        objectArray[51] = "*4L;\u0001I*4[g\rF0\u007f[y\rS7\u000e\t,^\u0013";
        objectArray[52] = "RVR\u0004ZlRVEXVcH\u001dEFVvOl\u0014\u0012\u00073";
        objectArray[53] = "\u0005\u0016cdv5\u0005\u0016t8z:\u001f]t&z/\u0018,%}\"m";
        objectArray[54] = "\n\"n<qp\n\"y`}\u007f\u0010iy~}j\u0017\u0018(!$+";
        objectArray[55] = "K~{g\u0013#Wdy;\t7Gg2*\r?Abhg\u0000&M\"i=\b:W\"N&\u00157Pes'4\"M`o";
        objectArray[56] = "z8";
        objectArray[57] = "5)~>m&)3|bw2907ss:?5m>~#3uxs|6)(vbl}?5myk*t\u0012Tyg:4\u001ewdv'#";
        objectArray[58] = ")m?Nsm5w=\u0012iy%tv\u0003mq#q,N\u01e4";
        objectArray[59] = "le";
        objectArray[60] = "f\u0012We)nf\u0013\u001bzF42\u0016Gx*\u0006fU\u0016#~Q'\u0010\\\"7)<\u0013\u001f\u001f";
        objectArray[61] = "\u000f\u0006\u0004;\u0004\u0001N\u0019^8v\u001a\\\u001d\u0002b\u001a(\b^]5M\u007f\u0001\u0003\\d\n\u0007Z\u0001\u0001jv";
        objectArray[62] = "'?{\u000fw\u0019\"w$ks\u001d`.y\u0007AI$t$k-\u0001y*\u007f\u0002(I&Nf\u0011mMm6}\u0012.p";
        objectArray[63] = ">M;y\u0007N;\r}hiMm\u000b#]\u000eAip;l\u0012\u0010u\b oQ->\u0000)iYA>@\u007fvi";
        objectArray[64] = "wm_K\t@-zEZgTva@Z\u001d^wktT\u001aUui8T_E!<VI\u0017Mk\u0004^Z\u0000G\u007f{\u0004M\u001aV\u0011";
        objectArray[65] = "\u001f\u001dsb={\u0007\u001eug^z\u0003\u001crj2HWX+5e\u001fT\u0010xrnsTP.m^%\u001e\nm=2%^\\r\rdo\u0004\u001f\"ad/R\u0000\u0012|#~\u0001\u0003vd x\u0004`";
        objectArray[66] = "K3OLa1\u001c/LP\u0002l\u001a2PMn^K\u007f\u000e\u00112\tIqNQ}v\r(AO\u00025\n1VI:b\u00162J*";
        objectArray[67] = "XWun)yXV9qF(\u0000Bax\u0011\u007fZ\u00159\u0014><\u001a\u0012tl%?Y";
        objectArray[68] = "(\u0012OA\u0004\r\"\u0006\rW?\u0013>\u000b~J[\u00182\fTJY74\u0011I@O\u0000S\u000eXQN\u0006m\u0019\\J\u000f|";
        objectArray[69] = "PF5\u0002c5X]&\u0005\u000egDJ0\u0000u\nXV<\tdg\u0001U=\\\u000ekQW?\u0004~eCThd";
        objectArray[70] = "+N\u001a8{e>V\\d\u0007a8R\u0003oP>`\u000f_\u0003=\u007f3@Wo=?e_";
        objectArray[71] = "G:h\u0007y\u0010\u001evjL\u0012\u0012_^}Zi\u001eBz\u0007V~\u0013BfwXl\u0010\u0015\u0006";
        objectArray[72] = "\u000f>D\u0016Ib\u0005p\u001a\n f\f0@\bLTQp\u0018U 9\u0011&__L9Qp@o\u001as\u000b3\u0010\u0003\u001a3], V\u0018n\u0001#R\u0002X}_! \u000eLc\u0007,P\u0000^`PL\u0019VK8X3J\u0013\u0018h\u0005L";
        objectArray[73] = "z\u000b'S[\u0007\u007fCx7_\u0003=\u001a%[mWyA{7B\u0014:G3OY\u0017yz:MAS0\u0002!N\u0002n9\u00009\nK\u0016\"\u0003z7\u0001\u001f$\u001e#^\u0004W{z";
        objectArray[74] = "\b:xzwN\u001b!g1\u001b\u0121bcpd\u007fV\u000bf8;\u001b\u000e\u001a({n$\u000e\u001bdd\u0001 F\u0007<`h%\u000eXX";
        objectArray[75] = "#R-2825\u000e%s\u0002k L!*nYt\b~v\u0002cvN|#ag,\u0001$M";
        objectArray[76] = "3'\u001caC0+$\u001ad 1/&\u001diL\u0003{bG0\u0018Tx*\u0017q\u00108xjAn ";
        objectArray[77] = "\rwW>%8\b?\bZ*0[b^\r}j\u000b?2\">*\u000bwJ9=i";
        objectArray[78] = "T|k7\u001ag\u0001+(z\u001b\u0000\u02f3@)7Mz\u001c{)kKd]";
        objectArray[79] = "v+cw\u0013]v*/h|\u0007\"/sj\u00105~b/\rE\u001a?)|2E\u001bs6\u0013l\u0010\u0002)3cb\u0002\u0001~S";
        objectArray[80] = "<}Z\u0001\u000b\u00186i\u0018\u00170\u0006*dn\tM\b+\u0018\u001f\bI\u0000=)_\u000eYPG";
        objectArray[81] = "\\[w\u00123|\\Z;\r\\&\b_g\u000f0\u0014\\\u001c6TeC\u001dY|U-;\u0006Z?h";
        objectArray[82] = "X/X\\<i]g\u000788m\u001f>ZT\n:_o\u0000\u0003]9YfDAlx\taO\\];\u0012;YY4>Zd=";
        objectArray[83] = ",aoobi{}ls\u00014}`pnm\u0006)$*7:Q*lzv1=*,,i\u0001";
        objectArray[84] = ":fv|\b)ad+rt<sy!y\u000fQoe-p\u001e<6f,%t0fd.}\u0004>tgy\u001d";
        objectArray[85] = " 2O\bMP$h\u0000P#V uQROdt0\b\r#R!iWUS\\3j\u00005";
        objectArray[86] = "Vq.\u0007~>Ej1L\u0012\u03f9<x8\fh&P.0\u0007qG\u0002t1B`9CkkA\u0012";
        objectArray[87] = "M<Pau%M=\u001c~\u001at\u0015)DwM#O~\u001b\u001bb`\u000fyQcycL";
        objectArray[88] = "v6Q!HE|\"\u00137s[`/a)\u0014_nSB-M\u0004d+\u0016 MO\r";
        objectArray[89] = "S*(%HEVbwALA\u0014;*-~\u0015P`uA\u0015M\u000526*H\u0017\u000e2M}HA\u0001 & \u0012J\u0001[v0LH\t2sx\u0013,";
        objectArray[90] = "@Ep\u0005>\"S^oNR\u0161*\u001dy\u0014-kF\u001d9B2[";
        objectArray[91] = "%\u001bD\u001aqAe\u001dTJ\u000b\u001e{\u0013Y\u001f\\I!B\rs4\u0015c\u0017GBt\u0013sG";
        objectArray[92] = "G\n7\u0001@\u001f\u0013\u001f&\u00199E\u0011\u0007(\u001bUwEFsA\u0006 \u0004\u00013AHX\u001f\u0002p|\u0003P\u0016\u0004x\u0010\u0003\u0010@\u001bH";
        objectArray[93] = "B\u000eDz>=L\u0003\u0017v]|\u0014[\u0007*&\u0002\u0001SA{4f\u001a^\u00105]";
        objectArray[94] = "fPC)[fc\u0018\u001cMWv HB6:j<DK'W3?E\u001eM[c=GF=Uq>\u0010&";
        objectArray[95] = "f[J\u0001E=fZ\u0006\u001e*g2_Z\u001cFUn\u0012\u0000{\u0011s:G[\u0012\u0014;e#\u0001\nOf>J\u0004B\u0010\u0002<\u001fUKAaeSW\u0000*";
        objectArray[96] = ")Zz?\n3}Ok'si\u007fWe%\u001f[+\u00159yM\fjQ~\u007f\u0002tqR=B\u000bvi\u0016t:\u0010u*+}8\b1cSf;K\fjQ~\u007f\u0002tqR=B";
        objectArray[97] = "\\q`NG\u0012J-h\u000f}K_olV\u0011y\u000b+3\u000e}C\tm1_\u001eGS\"i1";
        objectArray[98] = "5b29%,}1/r\u001e&(#3nr\u0014tbm5\u001e#}5.ly-y !\t";
        objectArray[99] = "Kv<w\u0015\u0004E{o{v^\u0019;b-\u001alIw8wO;O6g.\u0017RJ~8JI\nJzauG\u0007\u0019v\u0002";
        objectArray[100] = "^\u001bCo\u0019q[S\u001c\u000b\u0016y\b\u000eJ\\A#XR&s\u0002cX\u001b^h\u0001 ";
        objectArray[101] = "xs\u0002gm\u001f};]\u0003i\u001b?b\u0000o[O{8_\u00037\u0007&f\u0006j2Oy\u0002\\ri\u0012\"kY:6v";
        objectArray[102] = "]j) me\tg)k\u0004sUgs|S$\u000b7* \u0004tT4'y| Y4l";
        objectArray[103] = "\t\u0015\u0002yV0\u001a\u000e\u001d2:\u050fcM\u000bhEy\u000fMK>ZI";
        objectArray[104] = "Sm\u007fo\u0000\f@v`$l\u001096~d\u0016\u001a\u00066\u007f(\tu\u0005nk}\u0017\u001eX4`}lIXboo\u0007\u0014\u0002io\u0014\r\u0019Yifd\u0003\u000bZ>\u0006";
        objectArray[105] = "\u001a\u0007\u0014F\u0010}\u001e][\u001e~{\u001a@\n\u001c\u0012IN\u0005RF~s\u0006P\f\u0016A{\u001dC\u000b{\u0006d\f\u0001\u001b\u0003\u001dgO<";
        objectArray[106] = "\ffNW\u0010nH|\u001a\u0006+z\u001fbJ^GHK!\u0015\u0006\u0015\u001f\u0012a\u001a\u0004\u0011s\u0018sE\u0006+#\u000faLZ\u0013t\u0013bP9F$\f#DZB~C{*";
        objectArray[107] = "\u0018T9tD!\u0001Rfo.&\u0010_\u0003nO*\u0011Yn7L+D3bgN)\u001cCluM~|";
        objectArray[108] = "6~6_+o`v=FJf0m&B&Td.y\u0018r\u0003f`#A+jc(|%";
        objectArray[109] = "\u0017\u0007C\u0005sg\u0017\u0006\u000f\u001a\u001c6O\u0012W\u0013Ka\u0015E\n\u007fd\"UBB\u0007\u007f!\u0016";
        objectArray[110] = "tF)&\u000e\u001dlV,i?TjDP#OFh\b<#\u000f\u0010w85xZA}Ul{[\u0014\u0017]1|RFz\u00042}\u0007,";
        objectArray[111] = ".\u0002y\u001d6\bo\u001d#\u001eD\u0013}\u0019\u007fD(!)Z \u0013|v/T!\u001e'I!Yr\u0012D";
        objectArray[112] = "Gf)igo\u0006ysj\u0015t\u0014}/0yF@>ph%\u0011Bp*3txG8uW* G<,h$-\u00140Okhn\u001fbw<tm\u0003\u0001q0s/\u000b\u007f0/),y";
        objectArray[113] = "\u00124Qm&\u0007\u001c0DbC\u0005\u001fp[w/7H2\u0001)~`\u0013`[v#\u0010\u001drX!C";
        objectArray[114] = ",#\u001a0\u000enx6\u000b(w4z.\u0005*\u001b\u0006.o^sLQ+3\b$\f:vi\u0003$wmv?\f6\u001c0,4\fMK0z;\u001e&\u0016jq;eq\u0016<~)\u000e,L7~R";
        objectArray[115] = "C[\\[YlMV\u000fW:4\u0006\u0006\u0003\u0000S7|P\u0012\fEc\u0010PRZZS";
        objectArray[116] = " d<\u0004K:.`)\u000b.8- 6\u001eB\nzbl@\u001e] #fD\u00141*19F.a=#0\u001a\u00166! ,yCf>a8\u001aG<q9V";
        objectArray[117] = "\u0013rvw\u0006M@w46\u0019/E%6U\u0001SC4+h\u0000T*s;j\u0002NCvs5f\u0016\u0011\"s1ZW\u001b%.cf";
        objectArray[118] = "\u0018\u0005\u00145DM\u001b\u000eO|.\u01b5zT\u0003qHNB\u0003\u001frT-\u001aP\u0014sKJ\u0014T\u0001|.";
        objectArray[119] = "OW\u001ed!JOVR{N\u0010\u001bS\u000ey\"\"G\u001eP\u001er\b\tI\r&%\u0014\nUn'6\u0005\f@Q'7I\u0013/";
        objectArray[120] = ":D\u0019\u0002\u001f+mX\u001a\u001e|vkE\u0006\u0003\u0010D?\u0001\\Z@\u0013<I\f\u001bL\u007f<\tZ\u0004|";
        objectArray[121] = "OPxjZ[\u0018L{v9\u000e\nPnhBc\u0016LbaS\u000eOOc49\u0002\u001fMalI\f\rN6\f";
        objectArray[122] = "U@_x14\\DL#O;ISB}#\t\u0014\u0014\u0018\"ObYPDyw5ESX\u001a/fNRG}!b[]\"";
        objectArray[123] = "so&x\u0019+`t93u\u03c6\u00191\"|\u00131!f>\u007f\u000fR%l2j\u000e9x69ju";
        objectArray[124] = "c(u\fF\u0019c)9\u0013)C7,e\u0011Eqdi<L\u0014&a!`\u0012HOdi?v";
        objectArray[125] = "-\u0013g4Y?)I(l79-Tyn[\u000by\u0010(77$:S$xO?9\u0010\u0019qM'}YajNd@Pcr\n-8K`171{V$gT5!\u0019|\t";
        objectArray[126] = "\u0001\n\u0003\b@kA\f\u0013X:4_\u0002\u001e\rmc\u0005SGa\u0005?G\u0006\u0000PE9WV";
        objectArray[127] = "z\u0010~\u0019\u0003\u001f+T1\u000b\u007f\u001e~Ta\u001c\u0013,(\u0013<DF{(Yd\u001f\u001e\u0012-\u0011;{";
        objectArray[128] = ")l+0;~'ax<X${!uj4\u0016/e,3fA{,yk5~s7jlX";
        objectArray[129] = "n\u0017\u00140\tR}\f\u000b{e\u0382\u0004L\u0015;\u001fD;L\u0014w\u0000+|\u000f\u0016v\u0014Sg\fUK_[n\n]'_\u001b8\u0015m";
        objectArray[130] = "_=BRz5J%\u0004\u000e\u00061L![\u0005Qn\u0014|\u0006i</G3\u000f\u0005<o\u0011,";
        objectArray[131] = "I[L\u001aB<\u0015CB\u0001/7\u0019VY\u0011x`F\u000b\u0002}A+\u001cBT\u001cKeB^";
        objectArray[132] = "y?T\\\u0012_-2T\u0017{H}#j\fCMm:\r\u0002GXb_\n\u0013K\u001a*3\u0000\u0001\u0014\u0018\u0010c\u0017\u0013\u001dD(4\u000b\u0010\u0001'i2\u0016\u001d\u0001\u0019~6\r\\{J+!W\u0002\u0018Nqn\u000fl";
        objectArray[133] = "\r\rf\u0016V\u0012\tW)N8\u0014\rJxLT&Y\u000f \u00148H\u0018FbD\u0007H\u0019\n}+";
        objectArray[134] = "\u0018\r\nH\u0016%\u001cWE\u0010x#\u0018J\u0014\u0012\u0014\u0011L\u000eEOx}\u0004S\u0010\u0014\u0011xL\ftN\t#\u0011W\u001dKA|u\n\t\n\u001e%M]\u0015\t\u0002FKQ\u0012K\n8\nNHHx";
        objectArray[135] = "tNI\u0001&YgUVJJ\u0163\u001e\u0017A\u001f.Aw\u0012\t@J\u001boIT\u001b#\u001e'\u00160D-F ^N\u00052\u001c#,";
        objectArray[136] = "\u001a\u0012c\u001a\t\u001f\t\t|Qe\u0516pIb\u0011\u001f\tOIc]\u0000fL\u0011w\b\u001e\r\u0011K|\be";
        objectArray[137] = ">\u0005qByfoA>P\u0005g:AnGiUh\u00067\u00104\u0002lLkDdki\u00044 ";
        objectArray[138] = "a?\u0011W;X; \u0001E\u0007Jb$\u001cO\u0007\\|8FD\u007fG\u007f{{M}_;2\u0003V~\u001c\u0006";
        objectArray[139] = "\u0001Y-\fx7WQ&\u0015\u0019>\u0007J=\u0011u\fS\tbJ&[QG8\u0012x2T\u000fgv";
        objectArray[140] = "@D\u001cC\fu@EP\\c/\u0014@\f^\u000f\u001dH\f]9\u001b0\u0002\u0001\u001dA\u00003A<\u0014C\u0018w\bD\u000f@[J\u0001F\u0017\u0004\u00122\u001aET9Z2\tF\u0003\u0006Z3EYl";
        objectArray[141] = "Jt\u0005*\u000fNJuI5`\u001f\u0012a\u0011<7HH6HP\u0018\u000b\b1\u0004(\u0003\bK";
        objectArray[142] = "<\u0006g@SB<\u0007+_<\u0018h\u0002w]P*<F/\u0004<Ft\u001bs[UC<D\u0017[P\u001dc\u001egUB\u001e4~";
        objectArray[143] = "\u001666D\u0007H\u0013~i \b@@#?w_\u001a\u0010}SX\u001cZ\u00106+C\u001f\u0019";
        objectArray[144] = "xw\u0012QQ(}?M5U,?f\u0010Ygx{<N5H;8;\u0006MS8{\u0006LDU%\"oI\f\nA";
        objectArray[145] = "\u0002Z\u0012(G}YXO&;kSUH%l<\t\u0003\u0016I\u000bg\fYP1PeQW";
        objectArray[146] = "\tr \u001f=\u0004\u001ev;^G_\u001dc<\t+mI!e_z:\n$ \u0004-\n\u0001y=\u0004GC\u001dc-\u0014yT\u0019xln";
        objectArray[147] = "[\u0006xx-J\u001a\u0019\"{_Q\b\u001d~!3c\\^!yn4ZP {<\u000bT]sw_\n\u0002\u0007 4!K\u001d]#F";
        objectArray[148] = "C\u0012:<\"`C\u0013v#M1\u001b\u0007.*\u001afAPrF5%\u0001W;>.&B";
        objectArray[149] = "EzlJV\fE{ U9V\u0011~|WUdE=-\u000b\b3\u0004xg\rHK\u001f{$0";
        objectArray[150] = "\u000bNj:\u0015)_\u000eyd\u0017[\\\u0017j>\u0016\f\u000bL7bA[\u000bNj:\u0015)_\u000eyd\u0017";
        objectArray[151] = "Qz9\u0017w<X~*L\t3Mi$\u0012e\u0001\u0019/|M5VRd9Nu<G|\u007f\u0012\t";
        objectArray[152] = "2\u0017Mcy.!\fR(\u0015>X\u001eLce4>\b\u0004~*W3\rOhv1%ER'\u0015";
        objectArray[153] = "\u007f\u007fySz\u0002z7&7~\u00068n{[LR|7-7 \u001a!j}^%R~\u000e'F~\u000f%g\"\u000e!k";
        objectArray[154] = "\u0010\u00102I\u0003'[\u001e$\u000f:g\r\f'6_z\u0005\u001a1[\u0006y\u0004O[WV{\u0006\u0017+YDxQw";
        objectArray[155] = "\u0014*h\u0006iX@?y\u001e\u0010\u0002B'w\u001c|0\u0016f,K-gW!lFa\u001fL\"/{h\u001dTff\u0003s\u001e\u0017[";
        objectArray[156] = "a\u0004QIY-r\u001fN\u00025\u01e3\u000b_PBO;4_Q\u000ePTs\u001cS\u000fD,h\u001f\u00102N8g\u001fE^\r%{Z(";
        objectArray[157] = "x?kBX7}w4&\\3?.iJng{t3&\u0002/&*oO\u0007gyNv\\Bc26m_\u0001^";
        objectArray[158] = "%JDAJi<L\u001bZ {&d\u0004DIvATO\\\u00196\u007fL\u001f_\u001d\u00078\u001c\u001c\u0007\u00119 L\u001f\u0003 ";
        objectArray[159] = "s0E\t}\u000736UY\u0007S!)\\\u0007kauj\u0003]>62-X\u000e<Gv7\f_\u0007W 5Z\u0000wY26\r`";
        objectArray[160] = "Q\n\tM:\u0001B\u0011\u0016\u0006V\u0554;\u000b\u000eOiI\n\u0013\u001eJ&";
        objectArray[161] = "\u0019tj&\u0007\u0018\u0013f5$=\u0011\u0014w:|Q#@4e'\u0001tBz?\u007f\\\u001dG2`\u001b\u0006\u0005\u001co;r\u0003MC\u000b?zX\u0019\u0013ffyYLyv1j\fIBt&$Rt\u0004u?%\u0000\u0005\u000b:!c=\u0011\u0018n7qPH\u001bob\u001b";
        objectArray[162] = "j\u0019@>G%>\fQ&>\u007f<\u0014_$RMhW\u000fy\u0004\u001a)\u0012D~Ob2\u0011\u0007C\u0004j;\u0017\u000f/\u0004*m\b?";
        objectArray[163] = "XO\u001a~a\u0014\u000fS\u0019b\u0002I\tN\u0005\u007fn{]\n_&:,^B\u000fg2@^\u0002Yx\u0002";
        objectArray[164] = "\u0015D\r5Y5I\\\u0003.4>EI\u0018>ci\u001b\u001e@R]h[F\u00006\f,\u0014T";
        objectArray[165] = "\u007f\bf\b\t>\u007f\t*\u0017fd+\fv\u0015\nVwA.r\u000bp*\u0016{M\u0003k9\u0011\u0016\n\u001cz{\u0001n\u0011\u001f9F";
        objectArray[166] = "XOPn\u001d`VKEaxbU\u000bZt\u0014P\u0002I\u0000)G\u0007F\u000f^}Cv\u0002\u0015\n,x";
        objectArray[167] = "Ak\u000b\u0002\u0003:\u0000tQ\u0001q!\u0012p\r[\u001d\u0013F3R\fMDD}\bX\u0010-A5W<";
        objectArray[168] = "ra\u0016\tLUaz\tB \u03e8\u00188\u001e\u0017DMq=VH \u0017if\u000b\u0013I\u0012!9oN]S~`W\u0019APb\u0003\u000fJJQ}d\u0001N_^\u0018j\u000fL\u0010E`>\u0002L[,'f\u0016\u001bZ\u001dg`\u0006K Uu\u007f\u001e\b\u001eBqd_r\u001eK~=\u001d\f_T$>o";
        objectArray[169] = "au(\u0006XX:wu\b$N0zr\u000bs\u0019j,-g\u0014Bovj\u001fO@2x";
        objectArray[170] = " \fa\u001f&u3\u0017~TJ\u0275JUi\u0001.m#P!^J7;\u000b|\u0005#2sT\u0018\r*2z\u0007`Y'21n'\u00013e0_g\u0007#5J\u0014#\u0018 fz\u001f~\u0005 \ft\t~Z8r5\u0016$YJ";
        objectArray[171] = "zhX\u007fj2bx]0[ltj!z+if&Mzk?y\u0016D!>ns{\u001d\"?;\u0019";
        objectArray[172] = ">SoG(\u0006-Hp\fD\u0139T\ngY \u001e=\u000f/\u0006DD%Tr]-Am\u000b\u0016U$AdXn\u0001)A/1)Y=\u0016.\u0000i_-FTH{@5\u0005j_\u007f[t\u007fjVp\u00026\u0001+I*\u0001D";
        objectArray[173] = "+\u0013\u000fRfs%\u0017\u001a]\u0003q&W\u0005HoCq\u0015_\u0015?\u0014+TU\u00129x!F\n\u0010\u0003(6T\u0003L;\u007f*W\u001f/n/5\u0016\u000bLjuzNe";
        objectArray[174] = "\u0015\rX^-H\u0015\f\u0014AB\u0019M\u0018LH\u0015N\u0017O\u0012$:\rWHY\\!\u000e\u0014";
        objectArray[175] = "Q,\n9`UQ-F&\u000f\u000f\u0005(\u001a$c=QlB~\u000fQ\u00191\u001e\"fTQnz";
        objectArray[176] = "y6R=\u001eHw;\u00011}\u001a?z\u0005d\u0006w#f\tm\u0017\u001aze\b8}\u0016*g\n`\r\u00188d]\u0000";
        objectArray[177] = "LE\u000ew#MG\u0018\u0013wI\u0018[\u0002\u0012z%*\u000bNH,IDN\u000e\brvDOB\u0017\u001d";
        objectArray[178] = "\r1\u0019).\"Y<\u0019bG4\u0005<Cu\u0010c[l\u001a(G3\u0004o\u0017p?g\to\\";
        objectArray[179] = "]\u000e}97AE\r{<T@A\u000f|18r\u0015K&ho%\u0016\u0003v)dI\u0016C 6T";
        objectArray[180] = "G\u0013>Gw\u001a\tY,A\u0010\u0011YN6JGN\t\u0013m&`BY\u0013iI(\u0011DX";
        objectArray[181] = "\u0011\u00070L9h\u001f\nc@Z2CJn\u00166\u0000\u0010\f0NdW\u0015Gk\u0015;>\u0010\u000f4q";
        objectArray[182] = ".\u0002\u000b\u0006-ynG^Xa@vXL\u00072-\\WV\u000b,$~B_>0-h`_\u000b-'m>\u000e\u0001<)lUS[7)\u0017\u0002S\r8;|_\t\u00068@,OW\u00040))\u0007\b`";
        objectArray[183] = "6U,H\u001cQ%N3\u0003p\u0455\\\r%Y\u000f\u00180\re\u000f\u0010(>MmYJ\u00180V+Yp";
        objectArray[184] = "\u0000[\u0007=\u001d\u001cAD]>o\u0007S@\u0001d\u00035\u0007\u0003^<Pb\u0002A\u001ee\fZU]\u001dyo";
        objectArray[185] = "{4AhK.q.X5p$|Q\u000en\u0001&z4Rv\u000f=";
        Object[] objectArray2 = objectArray;
        objectArray[186] = "(ETu3O1C\u000bnYZ+X\u0012\n?H+Z\u0000ue_1Knh#\u0019&\u0018^f8_&\"";
    }

    private static Class calcClass_1012(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockHitResultUtil.calcInt_1416(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockHitResultUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3036(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3037(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3038(long l, long l2) {
        int n = BlockHitResultUtil.calcInt_1416(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockHitResultUtil.calcClass_1012(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockHitResultUtil.calcClass_1012(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockHitResultUtil.calcField_3036(clazz3, string2, clazz2)) != null) {
                    BlockHitResultUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockHitResultUtil.calcField_3037(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockHitResultUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockHitResultUtil.calcClass_1012(2286854200456740L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3036(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3037(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3038(long l, long l2) {
        int n = BlockHitResultUtil.calcInt_1416(l, l2);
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
                clazz3 = BlockHitResultUtil.calcClass_1012(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockHitResultUtil.calcClass_1012(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockHitResultUtil.calcMethod_3036(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockHitResultUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockHitResultUtil.calcClass_1012(2286854200456740L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockHitResultUtil.calcMethod_3037(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockHitResultUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockHitResultUtil.calcClass_1012(2286854200456740L, 0L);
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

    private static MethodHandle calcMethodHandle_1012(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00da' || c == 'l' || c == 'W' || c == '\u00f6') {
                field = BlockHitResultUtil.calcField_3038(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00da' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'l' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'W' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockHitResultUtil.calcMethod_3038(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'k' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1424(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockHitResultUtil.calcMethodHandle_1012(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1626(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockHitResultUtil.class, "calcInt_1415", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BlockHitResultUtil.class, "calcObject_1424", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

