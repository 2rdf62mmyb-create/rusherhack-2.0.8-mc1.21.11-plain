/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponents;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.HolderUtil;
import org.rusherhack.client.ListHitResultData;
import org.rusherhack.client.LootParamsUtil;
import org.rusherhack.client.OTHERMode;
import org.rusherhack.client.ObjectsData;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.entity.IMixinThrowableProjectile;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.DrawModeUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Vec3Util2
implements Globals {
    private static final long longValue = VectorUtil.calcUtil3_2(1867688512483996872L, -1594564097783341534L, MethodHandles.lookup().lookupClass()).calcLong_10(53691140420219L);
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static ListHitResultData calcListHitResultData(LivingEntity class_13092, int n) {
        Vec3 VanillaChestLoot;
        LivingEntity class_13093;
        long l = longValue ^ 0x5C26DBEC89E2L;
        LivingEntity class_13094 = class_13093 = class_13092;
        float f = Mth.method_15362((double)(-((Entity)class_13094).method_36454() * ((float)Math.PI / 180) - (float)Math.PI));
        LivingEntity class_13095 = class_13094;
        float f2 = Mth.method_15374((double)(-((Entity)class_13095).method_36454() * ((float)Math.PI / 180) - (float)Math.PI));
        LivingEntity class_13096 = class_13094;
        float f3 = -Mth.method_15362((double)(-((Entity)class_13096).method_36455() * ((float)Math.PI / 180)));
        LivingEntity class_13097 = class_13094;
        float f4 = Mth.method_15374((double)(-((Entity)class_13097).method_36455() * ((float)Math.PI / 180)));
        float f5 = Globals.Minecraft.method_61966().method_60637((3 & 5) != 0);
        LivingEntity class_13098 = class_13094;
        Vec3 PlayerWallHeadBlock = ((Entity)class_13098).method_5836(f5).method_1023((double)f2 * 0.3, 0.0, (double)f * 0.3);
        Vec3 VanillaEntityLoot = VanillaChestLoot = new Vec3((double)(-f2), (double)Mth.method_15363((float)(-(f4 / f3)), (float)-5.0f, (float)5.0f), (double)(-f));
        VanillaChestLoot = VanillaEntityLoot.method_1021(0.6 / VanillaEntityLoot.method_1033() + 0.5);
        int n2 = BlockHitResultUtil.getInt_98();
        ArrayList<Vec3> arrayList = new ArrayList<Vec3>();
        arrayList.add(PlayerWallHeadBlock.method_1019(VanillaChestLoot.method_18805(0.25, 0.25, 0.25)));
        HitResult ItemParticleOption = null;
        Minecraft class_3102 = Globals.Minecraft;
        FishingHook class_15362 = new FishingHook(EntityType.FISHING_BOBBER, (Level)class_3102.level);
        int n3 = 3 & 4;
        int n4 = n3;
        while (n4 < n) {
            FluidState class_36102;
            block9: {
                double d;
                block11: {
                    double d2;
                    double d3;
                    block10: {
                        BlockPos class_23382 = WorldUtils.getBlockPos(PlayerWallHeadBlock);
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        BlockPos class_23383 = class_23382;
                        ClientLevel NarrationElementOutput = MonsterRoomFeature.level;
                        class_36102 = ((Level)NarrationElementOutput).method_8316(class_23383);
                        float f6 = 0.0f;
                        TagKey class_68622 = FluidTags.WATER;
                        FluidState class_36103 = class_36102;
                        int n5 = class_36103.method_15767(class_68622);
                        if (n2 != 0) {
                            float f7;
                            if (n5 != 0) {
                                Minecraft SaveAllCommand = Globals.Minecraft;
                                BlockPos class_23384 = class_23382;
                                ClientLevel NarrationSupplier = SaveAllCommand.level;
                                FluidState class_36104 = class_36102;
                                f6 = class_36104.method_15763((BlockGetter)NarrationSupplier, class_23384);
                            }
                            n5 = (f7 = f6 - 0.0f) == 0.0f ? 0 : (f7 > 0.0f ? 1 : -1);
                        }
                        if (n5 <= 0) break block9;
                        d = PlayerWallHeadBlock.y + VanillaChestLoot.y - (double)class_23382.method_10264() - (double)f6;
                        d3 = Math.abs(d);
                        d2 = 0.01;
                        if (n2 == 0) break block10;
                        if (!(d3 < d2)) break block11;
                        double d4 = d;
                        d3 = d4;
                        d2 = Math.signum(d4) * 0.1;
                    }
                    d = d3 + d2;
                }
                VanillaChestLoot = new Vec3(VanillaChestLoot.x * 0.9, VanillaChestLoot.y - d * 0.5 * 0.2, VanillaChestLoot.z * 0.9);
            }
            Vec3 PlayerHeadBlock = PlayerWallHeadBlock;
            FishingHook class_15363 = class_15362;
            ((Entity)class_15363).method_33574(PlayerHeadBlock);
            Vec3 PoweredBlock = VanillaChestLoot;
            FishingHook class_15364 = class_15363;
            ((Entity)class_15364).method_18799(PoweredBlock);
            Predicate<Entity> predicate = class_12972 -> {
                boolean bl;
                block4: {
                    block5: {
                        boolean bl2;
                        block2: {
                            block3: {
                                long l = longValue ^ 0x2CB1ABC3932EL;
                                int n = BlockHitResultUtil.getInt_98();
                                Entity class_12973 = class_12972;
                                bl2 = class_12973.method_49108();
                                if (n == 0) break block2;
                                if (bl2) break block3;
                                Entity class_12974 = class_12972;
                                bl = class_12974.method_5805();
                                if (n == 0) break block4;
                                if (!bl) break block5;
                                bl = class_12972 instanceof ItemEntity;
                                if (n == 0) break block4;
                                if (!bl) break block5;
                            }
                            bl2 = true;
                        }
                        return bl2;
                    }
                    bl = false;
                }
                return bl;
            };
            FishingHook class_15365 = class_15362;
            ItemParticleOption = ProjectileUtil.method_49997((Entity)((Entity)class_15365), predicate);
            if (ItemParticleOption.method_17783() != HitResult.class_240.MISS) {
                arrayList.add(ItemParticleOption.method_17784());
                return new ListHitResultData(arrayList, ItemParticleOption);
            }
            PlayerWallHeadBlock = PlayerWallHeadBlock.method_1019(VanillaChestLoot);
            TagKey class_68623 = FluidTags.WATER;
            FluidState class_36105 = class_36102;
            n4 = class_36105.method_15767(class_68623) ? 1 : 0;
            if (n2 == 0) continue;
            if (n4 == 0) {
                VanillaChestLoot = VanillaChestLoot.method_1031(0.0, -0.03, 0.0);
            }
            VanillaChestLoot = VanillaChestLoot.method_1021(0.92);
            arrayList.add(PlayerWallHeadBlock);
            n4 = ++n3;
        }
        ListHitResultData listHitResultData = new ListHitResultData(arrayList, ItemParticleOption);
        if (n2 == 0) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
        return listHitResultData;
    }

    /*
     * Unable to fully structure code
     */
    public static ListHitResultData calcListHitResultData_1(Projectile var0, int var1_1) {
        var2_2 = Vec3Util2.longValue ^ 87251950061110L;
        var8_3 = var0;
        var5_4 = 0.0;
        var7_5 = OTHERMode.OTHER;
        var4_6 = BlockHitResultUtil.getInt_98();
        v0 = var8_3 instanceof ThrowableProjectile;
        if (var4_6 == 0) ** GOTO lbl15
        if (v0) {
            var0 = (ThrowableProjectile)var8_3;
            var5_4 = ((IMixinThrowableProjectile)var0).invokeGetGravity();
            var7_5 = OTHERMode.THROWN_ITEM;
            v1 = var8_3;
        } else {
            v0 = var8_3 instanceof Arrow;
lbl15:
            // 2 sources

            if (v0) {
                var5_4 = 0.05;
            }
            v1 = var8_3;
        }
        var10_7 = v1;
        var0 = ((Entity)var10_7).method_73189();
        var13_8 = var8_3;
        var9_9 = ((Entity)var13_8).method_18798();
        return Vec3Util2.calcListHitResultData_3((Vec3)var0, var9_9, var1_1, var5_4, var7_5);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static ListHitResultData calcListHitResultData_2(LivingEntity var0, boolean var1_2, int var2_4) {
        var3_5 = Vec3Util2.longValue ^ 113130915095782L;
        var5_6 = BlockHitResultUtil.getInt_99();
        var12_7 = var0;
        var22_8 = var1_2;
        var21_9 = var12_7;
        v0 = var1_3 = Vec3Util2.calcObjectsData_2(var21_9, var22_8);
        if (var5_6 == 0) {
            if (v0 == null) {
                return null;
            }
            v0 = var1_3;
        }
        if (v0.oTHERMode == OTHERMode.FISHING_HOOK) {
            var26_10 = var2_4;
            var25_11 = var12_7;
            return Vec3Util2.calcListHitResultData(var25_11, var26_10);
        }
        var6_12 = Globals.Minecraft.method_61966().method_60637(3 >> 1);
        v1 = var12_7;
        v2 = v1;
        var30_14 = var6_12;
        var29_15 = v1;
        var6_13 = ((Entity)var29_15).method_5836(var30_14);
        v3 = var1_3;
        var7_16 = v3.doubleValue;
        var9_17 = v3.doubleValue_1;
        var11_18 = v3.floatValue;
        if (var5_6 != 0) ** GOTO lbl40
        if (!(v2 instanceof LocalPlayer)) ** GOTO lbl-1000
        v4 = DrawModeUtil.drawModeUtil;
        if (var5_6 != 0) ** GOTO lbl31
        if (v4.isEnabled_244()) {
            v4 = DrawModeUtil.drawModeUtil;
lbl31:
            // 2 sources

            var14_20 /* !! */  = v4.getFloatArray();
            var0_1 = var14_20 /* !! */ [3 ^ 3];
            var13_21 = var14_20 /* !! */ [4 ^ 5];
        } else lbl-1000:
        // 2 sources

        {
            v2 = var12_7;
lbl40:
            // 2 sources

            var33_22 = v2;
            var0_1 = ((Entity)var33_22).method_36454();
            var36_23 = v2;
            var13_21 = ((Entity)var36_23).method_36455();
        }
        var14_20 /* !! */  = (float[])new Vec3(Math.cos(var0_1 / 180.0f * 3.1415927f) * 0.20000000298023224, 0.1, Math.sin(var0_1 / 180.0f * 3.1415927f) * 0.20000000298023224);
        var6_13 = var6_13.method_1020((Vec3)var14_20 /* !! */ );
        var15_24 = -Math.sin((double)var0_1 * 0.017453292519943295) * Math.cos((double)var13_21 * 0.017453292519943295);
        var17_25 = -Math.sin((var13_21 + var11_18) * 0.017453292f);
        var19_26 = Math.cos((double)var0_1 * 0.017453292519943295) * Math.cos((double)var13_21 * 0.017453292519943295);
        var11_19 = new Vec3(var15_24, var17_25, var19_26).method_1029().method_1021(var9_17);
        return Vec3Util2.calcListHitResultData_3(var6_13, var11_19, var2_4, var7_16, var1_3.oTHERMode);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static ObjectsData calcObjectsData_2(LivingEntity var0, boolean var1_1) {
        var2_2 = Vec3Util2.longValue ^ 13104271379915L;
        var14_3 = var0;
        var9_4 = 0.0f;
        var4_5 = BlockHitResultUtil.getInt_99();
        var11_6 = InteractionHand.values();
        var12_7 = var11_6.length;
        v0 = var13_8 = 3 ^ 3;
        while (v0 < var12_7) {
            block11: {
                block17: {
                    block38: {
                        block39: {
                            block36: {
                                block37: {
                                    block35: {
                                        block33: {
                                            block34: {
                                                block32: {
                                                    block31: {
                                                        block29: {
                                                            block30: {
                                                                block25: {
                                                                    block26: {
                                                                        block28: {
                                                                            block27: {
                                                                                block18: {
                                                                                    block19: {
                                                                                        block24: {
                                                                                            block23: {
                                                                                                block22: {
                                                                                                    block21: {
                                                                                                        block20: {
                                                                                                            block12: {
                                                                                                                block13: {
                                                                                                                    block16: {
                                                                                                                        block14: {
                                                                                                                            block15: {
                                                                                                                                block10: {
                                                                                                                                    block8: {
                                                                                                                                        block9: {
                                                                                                                                            var0 = var11_6[var13_8];
                                                                                                                                            v1 = var14_3;
                                                                                                                                            if (var4_5 != 0) break block8;
                                                                                                                                            var16_14 = Globals.Minecraft;
                                                                                                                                            var19_15 = v1;
                                                                                                                                            var20_16 = var16_14.player;
                                                                                                                                            if (!((Entity)var19_15).equals((Object)var20_16) || var0 != InteractionHand.OFF_HAND) break block9;
                                                                                                                                            var23_17 = Globals.Minecraft;
                                                                                                                                            var26_18 = var23_17.player;
                                                                                                                                            v2 = ((LivingEntity)var26_18).method_6047();
                                                                                                                                            if (var4_5 != 0) break block10;
                                                                                                                                            var98_52 = v2;
                                                                                                                                            var99_53 = Globals.Minecraft.hitResult;
                                                                                                                                            if (HolderUtil.calcBool_161(var98_52, var99_53) && var4_5 == 0) break block11;
                                                                                                                                        }
                                                                                                                                        v1 = var14_3;
                                                                                                                                    }
                                                                                                                                    var30_20 = var0;
                                                                                                                                    var29_19 = v1;
                                                                                                                                    v2 = var29_19.method_5998((InteractionHand)var30_20);
                                                                                                                                }
                                                                                                                                var0 = v2;
                                                                                                                                var34_22 = net.minecraft.world.item.Items.BOW;
                                                                                                                                var33_21 = v2;
                                                                                                                                v0 = (int)var33_21.method_31574(var34_22);
                                                                                                                                if (var4_5 != 0) break block12;
                                                                                                                                if (v0 == 0) break block13;
                                                                                                                                var15_12 = 1.0f;
                                                                                                                                var37_23 = var14_3;
                                                                                                                                v3 = var37_23.method_6115();
                                                                                                                                if (var4_5 != 0) break block14;
                                                                                                                                if (!v3) break block15;
                                                                                                                                var40_24 = var14_3;
                                                                                                                                var15_12 = BowItem.method_7722((int)var40_24.method_6048());
                                                                                                                                if (var4_5 == 0) break block16;
                                                                                                                            }
                                                                                                                            v3 = var1_1;
                                                                                                                        }
                                                                                                                        if (v3 && var4_5 == 0) break block11;
                                                                                                                    }
                                                                                                                    var5_9 = 0.05;
                                                                                                                    var7_10 = (double)var15_12 * 3.0;
                                                                                                                    var10_11 = OTHERMode.OTHER;
                                                                                                                    if (var4_5 == 0) break block17;
                                                                                                                }
                                                                                                                var44_26 = net.minecraft.world.item.Items.CROSSBOW;
                                                                                                                var43_25 = var0;
                                                                                                                v0 = (int)((ItemStack)var43_25).method_31574(var44_26);
                                                                                                            }
                                                                                                            if (var4_5 != 0) break block18;
                                                                                                            if (v0 == 0) break block19;
                                                                                                            v4 = var1_1;
                                                                                                            if (var4_5 != 0) break block20;
                                                                                                            if (v4 == 0) break block21;
                                                                                                            v5 /* !! */  = var0;
                                                                                                            if (var4_5 != 0) break block22;
                                                                                                            var47_27 = v5 /* !! */ ;
                                                                                                            v4 = CrossbowItem.method_7781((ItemStack)((ItemStack)var47_27));
                                                                                                        }
                                                                                                        if (v4 == 0 && var4_5 == 0) break block11;
                                                                                                    }
                                                                                                    var51_29 = DataComponents.CHARGED_PROJECTILES;
                                                                                                    var50_28 = var0;
                                                                                                    v5 /* !! */  = ((DataComponentHolder)var50_28).method_58694(var51_29);
                                                                                                }
                                                                                                v6 = (ChargedProjectiles)v5 /* !! */ ;
                                                                                                if (var4_5 != 0) break block23;
                                                                                                if (v6 == null) ** GOTO lbl-1000
                                                                                                v6 = var15_13;
                                                                                            }
                                                                                            if ((var54_30 = v6).method_57438(var55_31 = net.minecraft.world.item.Items.FIREWORK_ROCKET)) {
                                                                                                v7 = 0.0;
                                                                                            } else lbl-1000:
                                                                                            // 2 sources

                                                                                            {
                                                                                                v7 = 0.05;
                                                                                            }
                                                                                            var5_9 = v7;
                                                                                            v8 = var15_13;
                                                                                            if (var4_5 != 0) break block24;
                                                                                            if (v8 == null) ** GOTO lbl-1000
                                                                                            v8 = var15_13;
                                                                                        }
                                                                                        if ((var58_32 = v8).method_57438(var59_33 = net.minecraft.world.item.Items.FIREWORK_ROCKET)) {
                                                                                            v9 = 1.600000023841858;
                                                                                        } else lbl-1000:
                                                                                        // 2 sources

                                                                                        {
                                                                                            v9 = 3.1500000953674316;
                                                                                        }
                                                                                        var7_10 = v9;
                                                                                        var10_11 = OTHERMode.OTHER;
                                                                                        if (var4_5 == 0) break block17;
                                                                                    }
                                                                                    var63_35 = net.minecraft.world.item.Items.TRIDENT;
                                                                                    var62_34 = var0;
                                                                                    v0 = (int)((ItemStack)var62_34).method_31574(var63_35);
                                                                                }
                                                                                if (var4_5 != 0) break block25;
                                                                                if (v0 == 0) break block26;
                                                                                var66_36 = var0;
                                                                                v0 = (int)LootParamsUtil.calcBool_172((ItemStack)var66_36);
                                                                                if (var4_5 != 0) break block25;
                                                                                if (v0 != 0) break block26;
                                                                                v10 = var1_1;
                                                                                if (var4_5 != 0) break block27;
                                                                                if (v10 == 0) break block28;
                                                                                var69_37 = var14_3;
                                                                                v10 = var69_37.method_6048();
                                                                            }
                                                                            1386037660268569817L ^ var2_2;
                                                                            if (v10 < 10 && var4_5 == 0) break block11;
                                                                        }
                                                                        var5_9 = 0.05;
                                                                        var7_10 = 2.5;
                                                                        var10_11 = OTHERMode.OTHER;
                                                                        if (var4_5 == 0) break block17;
                                                                    }
                                                                    var73_39 = net.minecraft.world.item.Items.EXPERIENCE_BOTTLE;
                                                                    var72_38 = var0;
                                                                    v0 = (int)((ItemStack)var72_38).method_31574(var73_39);
                                                                }
                                                                if (var4_5 != 0) break block29;
                                                                if (v0 == 0) break block30;
                                                                var5_9 = 0.07;
                                                                var7_10 = 0.7;
                                                                var9_4 = -20.0f;
                                                                var10_11 = OTHERMode.THROWN_ITEM;
                                                                if (var4_5 == 0) break block17;
                                                            }
                                                            var77_41 = net.minecraft.world.item.Items.SPLASH_POTION;
                                                            var76_40 = var0;
                                                            v0 = (int)((ItemStack)var76_40).method_31574(var77_41);
                                                        }
                                                        if (var4_5 != 0) break block31;
                                                        if (v0 != 0) break block32;
                                                        var81_43 = net.minecraft.world.item.Items.LINGERING_POTION;
                                                        var80_42 = var0;
                                                        v0 = (int)((ItemStack)var80_42).method_31574(var81_43);
                                                    }
                                                    if (var4_5 != 0) break block33;
                                                    if (v0 == 0) break block34;
                                                }
                                                var5_9 = 0.05;
                                                var7_10 = 0.5;
                                                var9_4 = -20.0f;
                                                var10_11 = OTHERMode.THROWN_ITEM;
                                                if (var4_5 == 0) break block17;
                                            }
                                            var85_45 = net.minecraft.world.item.Items.SNOWBALL;
                                            var84_44 = var0;
                                            v0 = (int)((ItemStack)var84_44).method_31574(var85_45);
                                        }
                                        if (var4_5 != 0) break block35;
                                        if (v0 != 0) break block36;
                                        var89_47 = net.minecraft.world.item.Items.EGG;
                                        var88_46 = var0;
                                        v0 = (int)((ItemStack)var88_46).method_31574(var89_47);
                                    }
                                    if (var4_5 != 0) break block37;
                                    if (v0 != 0) break block36;
                                    var93_49 = net.minecraft.world.item.Items.ENDER_PEARL;
                                    var92_48 = var0;
                                    v0 = (int)((ItemStack)var92_48).method_31574(var93_49);
                                }
                                if (var4_5 != 0) break block38;
                                if (v0 == 0) break block39;
                            }
                            var5_9 = 0.03;
                            var7_10 = 1.5;
                            var10_11 = OTHERMode.THROWN_ITEM;
                            if (var4_5 == 0) break block17;
                        }
                        var97_51 = net.minecraft.world.item.Items.FISHING_ROD;
                        var96_50 = var0;
                        v0 = (int)((ItemStack)var96_50).method_31574(var97_51);
                    }
                    if (var4_5 != 0) continue;
                    if (v0 == 0) break block11;
                    var5_9 = 0.03;
                    var7_10 = 0.3;
                    var10_11 = OTHERMode.FISHING_HOOK;
                }
                return new ObjectsData(var5_9, var7_10, var9_4, var10_11);
            }
            v0 = ++var13_8;
        }
        return null;
    }

    private static ListHitResultData calcListHitResultData_3(Vec3 VanillaChestLoot, Vec3 PlayerWallHeadBlock, int n, double d, OTHERMode oTHERMode) {
        double d2;
        long l = longValue ^ 0x2E7C7C547299L;
        Vec3 VanillaEntityLoot = VanillaChestLoot;
        VanillaChestLoot = PlayerWallHeadBlock;
        PlayerWallHeadBlock = VanillaEntityLoot;
        int n2 = BlockHitResultUtil.getInt_99();
        ArrayList<Vec3> arrayList = new ArrayList<Vec3>();
        arrayList.add(PlayerWallHeadBlock.method_1019(VanillaChestLoot.method_18805(0.25, 0.25, 0.25)));
        EntityHitResult class_39662 = null;
        int n3 = n2;
        double d3 = d - 0.0;
        double d4 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
        if (n3 == 0) {
            if (d4 == false) {
                long cfr_ignored_1 = 0x63E68708BC3DD2D6L ^ l;
                n /= 10;
            }
            d4 = 0.0;
        }
        double d5 = d2 = d4;
        while (d5 < n) {
            Vec3 PlayerHeadBlock;
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3102.player;
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
            AABB HorizontalDirectionalBlock = ((Entity)ChatTypeDecoration).method_5829().method_18804(VanillaChestLoot).method_1009(1.0, 1.0, 1.0);
            double d6 = 1000.0;
            Predicate<Entity> predicate = class_12972 -> {
                long l = longValue ^ 0x2B25A97105F1L;
                int n = BlockHitResultUtil.getInt_98();
                Entity class_12973 = class_12972;
                boolean bl = class_12973.method_7325();
                if (n != 0) {
                    if (!bl) {
                        return (4 ^ 5) != 0;
                    }
                    bl = false;
                }
                return bl;
            };
            AABB InfestedBlock = HorizontalDirectionalBlock;
            Vec3 PoweredBlock = PlayerWallHeadBlock.method_1019(VanillaChestLoot);
            LocalPlayer class_7464 = class_7462;
            EntityHitResult class_39663 = ProjectileUtil.method_18075((Entity)((Entity)class_7464), (Vec3)PlayerHeadBlock, (Vec3)PoweredBlock, (AABB)InfestedBlock, predicate, (double)d6);
            if (n3 == 0) {
                if (class_39663 == null) {
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    Vec3 VanillaFishingLoot = PlayerWallHeadBlock;
                    Minecraft class_3105 = Globals.Minecraft;
                    ClipContext class_39592 = new ClipContext(VanillaFishingLoot, VanillaFishingLoot.method_1019(VanillaChestLoot), ClipContext.class_3960.COLLIDER, ClipContext.class_242.NONE, (Entity)class_3105.player);
                    ClientLevel NarrationElementOutput = SaveAllCommand.level;
                    class_39662 = ((BlockGetter)NarrationElementOutput).method_17742(class_39592);
                }
                class_39663 = class_39662;
            }
            if (class_39663.method_17783() != HitResult.class_240.MISS) {
                arrayList.add(class_39662.method_17784());
                return new ListHitResultData(arrayList, (HitResult)class_39662);
            }
            PlayerWallHeadBlock = PlayerWallHeadBlock.method_1019(VanillaChestLoot);
            if (n3 == 0) {
                if (oTHERMode == OTHERMode.THROWN_ITEM) {
                    class_7462 = WorldUtils.getBlockPos(PlayerWallHeadBlock);
                    Minecraft SaveOffCommand = Globals.Minecraft;
                    LocalPlayer class_7465 = class_7462;
                    ClientLevel NarrationSupplier = SaveOffCommand.level;
                    TagKey class_68622 = FluidTags.WATER;
                    FluidState class_36102 = ((Level)NarrationSupplier).method_8316((BlockPos)class_7465);
                    boolean bl = class_36102.method_15767(class_68622);
                    VanillaChestLoot = VanillaChestLoot.method_1021(bl ? 0.8 : 0.99);
                }
                VanillaChestLoot = VanillaChestLoot.method_1031(0.0, -d, 0.0);
                arrayList.add(PlayerWallHeadBlock);
            }
            d5 = ++d2;
        }
        return new ListHitResultData((List<Vec3>)arrayList, (HitResult)class_39662);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[156];
        listOfString = new String[156];
        Vec3Util2.doVoid_1119();
        map = new HashMap(13);
        long l = longValue ^ 0x6E8569A9D4C5L;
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
        String string = "_\u0018\u00bf\u00d8=E-I\u001aP\fo\u00fe\u00c2\u00a7\u00a5";
        int n2 = "_\u0018\u00bf\u00d8=E-I\u001aP\fo\u00fe\u00c2\u00a7\u00a5".length();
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
        Vec3Util2.listOfString[1] = "java/lang/Double";
        Vec3Util2.listOfString[20] = "java/lang/Integer";
        Vec3Util2.listOfString[24] = "java/lang/Boolean";
        Vec3Util2.listOfString[31] = "java/lang/Void";
        Vec3Util2.listOfString[35] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_535(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1402(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3A03;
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
            Vec3Util2.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1403(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Vec3Util2.calcInt_1402(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1613(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1404(long l, long l2) {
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
            case 0 -> 7;
            case 1 -> 1;
            case 2 -> 32;
            case 3 -> 30;
            case 4 -> 6;
            case 5 -> 50;
            case 6 -> 22;
            case 7 -> 44;
            case 8 -> 23;
            case 9 -> 13;
            case 10 -> 28;
            case 11 -> 2;
            case 12 -> 42;
            case 13 -> 0;
            case 14 -> 18;
            case 15 -> 40;
            case 16 -> 57;
            case 17 -> 52;
            case 18 -> 20;
            case 19 -> 61;
            case 20 -> 47;
            case 21 -> 5;
            case 22 -> 31;
            case 23 -> 49;
            case 24 -> 21;
            case 25 -> 24;
            case 26 -> 11;
            case 27 -> 27;
            case 28 -> 10;
            case 29 -> 58;
            case 30 -> 55;
            case 31 -> 38;
            case 32 -> 33;
            case 33 -> 62;
            case 34 -> 19;
            case 35 -> 63;
            case 36 -> 36;
            case 37 -> 51;
            case 38 -> 41;
            case 39 -> 8;
            case 40 -> 17;
            case 41 -> 39;
            case 42 -> 37;
            case 43 -> 16;
            case 44 -> 54;
            case 45 -> 59;
            case 46 -> 26;
            case 47 -> 35;
            case 48 -> 4;
            case 49 -> 29;
            case 50 -> 25;
            case 51 -> 60;
            case 52 -> 15;
            case 53 -> 43;
            case 54 -> 9;
            case 55 -> 34;
            case 56 -> 12;
            case 57 -> 56;
            case 58 -> 3;
            case 59 -> 46;
            case 60 -> 48;
            case 61 -> 14;
            case 62 -> 45;
            default -> 53;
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
        Vec3Util2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1119() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "hRlDkrhR{\u0018g}r\u0019{\u0006ghuh*^5";
        objectArray[1] = Double.TYPE;
        Vec3Util2.listOfString[1] = "java/lang/Double";
        objectArray[2] = "1>\u0006E\u001f&1>\u0011\u0019\u0013)+u\u0011\u0007\u0013<,\u0004ARGv{8\u001e\n\u0001<\u0000iFY";
        objectArray[3] = "~i<\u0011QS~i+M]\\d\"+S]IcS~\f\u0004";
        objectArray[4] = "_&$WDu_&3\u000bHzEm3\u0015HoB\u001cbJ\u001a$";
        objectArray[5] = "5+\u0013#\u001b\u00125+\u0004\u007f\u0017\u001d/`\u0004a\u0017\b(\u0011T;GK";
        objectArray[6] = "\\\\eek\u000b\\\\r9g\u0004F\u0017r'g\u0011Af\"z6";
        objectArray[7] = "|GoL^=|Gx\u0010R2f\fx\u000eR'a},V\u0005";
        objectArray[8] = "$<PC\u0014h8&R\u001f\u000e|(%\u0019\u000e\nt. CC\u0007m\"`B\u0019\u000fq8``\u0002\u0014q/\u001bC\u0004\nn";
        objectArray[9] = "W\"I\u0015v\tW\"^Iz\u0006Mi^Wz\u0013J\u0018\u000f\b\"DZ+\\Hh?\u000bs\r";
        objectArray[10] = "+yQ\u001c1<7cS@+('`\u0018Q/ !eB\u001c\u0214";
        objectArray[11] = "qu\u001cP5#qu\u000b\f9,k>\u000b\u001299lOYHo\u007f";
        objectArray[12] = "e\u0005ao46e\u0005v389\u007fNv-8,x?$s`h";
        objectArray[13] = "mL>\u0018X>mL)DT1w\u0007)ZT$pvx\u0005\r";
        objectArray[14] = "FZ\u0012{FKXR\b4\u000eKBX\u0010s\u0007P\u0002k\u0016\u007f\fWOZ\u0010\u007f";
        objectArray[15] = "LK:#BmLK-\u007fNbV\u0000-aNwQq}4\u00192";
        objectArray[16] = "e%W%v\u0002e%@yz\r\u007fn@gz\u0018x\u001f\u00102.R/#Ojh\u0018Ts\u001a=+";
        objectArray[17] = "\u00067H~OO\u00067_\"C@\u001c|_<CU\u001b\r\u000fd\u001a\u0010";
        objectArray[18] = "\u0005^j\u0002\u0007T\u0005^}^\u000b[\u001f\u0015}@\u000bN\u0018d(\u0014\\\u000f";
        objectArray[19] = "\u00024q sD\u001e.s|iP\u000e-8mmX\b(b \u0447";
        objectArray[20] = Integer.TYPE;
        Vec3Util2.listOfString[20] = "java/lang/Integer";
        objectArray[21] = "I`MAj[I`Z\u001dfTS+Z\u0003fATZ\u000b\\>";
        objectArray[22] = "\r<{.\bG\u00134aaj[\u0014)";
        objectArray[23] = "Rgf:pLYhwu\u0011BRcs/";
        objectArray[24] = Boolean.TYPE;
        Vec3Util2.listOfString[24] = "java/lang/Boolean";
        objectArray[25] = "\u001f\u0005Um$\u0017\u0003\u001fW1>\u0003\u0013\u001c\u001c :\u000b\u0015\u0019Fm7\u0012\u0019Yu/9\u0000\u0011\u001bA";
        objectArray[26] = "\u001c7~=z\r\u001c7iav\u0002\u0006|i\u007fv\u0017\u0001\r9*\"]";
        objectArray[27] = "O\u0017P{\u0006$O\u0017G'\n+U\\G9\n>R-\u0017l]x";
        objectArray[28] = "Xn|\u001bQ\u001aDt~GK\u000eTw5VO\u0006Rro\u001b\u0284";
        objectArray[29] = "I+.[=+I+9\u00071$S`9\u001911T\u0011k@a";
        objectArray[30] = "Bc\u0014zX*Bc\u0003&T%X(\u00038T0_YQa\u0006u";
        objectArray[31] = Void.TYPE;
        Vec3Util2.listOfString[31] = "java/lang/Void";
        objectArray[32] = "7BM-#o7BZq/`-\tZo/u*x\b1w?";
        objectArray[33] = "X\u0002[X&]S\rJ\u0017EPF\u000b";
        objectArray[34] = "lx.4\r-lx9h\u0001\"v39v\u00017qBk)P}";
        objectArray[35] = Float.TYPE;
        Vec3Util2.listOfString[35] = "java/lang/Float";
        objectArray[36] = "\fNTxS2\fNC$_=\u0016\u0005C:_(\u0011t\u0013c\ri";
        objectArray[37] = "\u0016\u000eANX\u0002\n\u0014C\u0012B\u0016\u001a\u0017\b\u0003E\u0005\u001cRU\u0005^\u0003\u0010\u0012ANy\u0012\r\bO\u000eM";
        objectArray[38] = "\u0017D\u0019<#\u001b\u0017D\u000e`/\u0014\r\u000f\u000e~/\u0001\n~\\+|@";
        objectArray[39] = "(#\u0014<\u0002p(#\u0003`\u000e\u007f2h\u0003~\u000ej5\u0019Y%X ";
        objectArray[40] = "E=\u001cdwfY'\u001e8mrI$U)izO!\u000fd\u017b";
        objectArray[41] = "2_\u0000tG\u001a.E\u0002(]\u000e>FI9Y\u00068C\u0013t\\\u0002-AI;";
        objectArray[42] = "aQ2\u0007.x}K0[4lmH{J0dkM!\u0007\u042b";
        objectArray[43] = "\u001c+";
        objectArray[44] = "yo\u000eOc\u000feu\f\u0013y\u001buvG\u0002}\u0013ss\u001dO\u0167";
        objectArray[45] = "&\u000f2`' &\u000f%<+/<D%\"+:;5wysp";
        objectArray[46] = "v`u\u001e\u0000wv`bB\fxl+b\\\fmkZ0\b],";
        objectArray[47] = "K~|{3sK~k'?|Q5k9?iVD9bg(";
        objectArray[48] = "#xuM\u0000b#xb\u0011\fm93b\u000f\fx>B8P^:";
        objectArray[49] = "8=e\u0007\r\"8=r[\u0001-\"vrE\u00018%\u0007(\u001aS\u007f";
        objectArray[50] = "\u0000\u0001\u000bz\u007f\\\u0000\u0001\u001c&sS\u001aJ\u001c8sF\u001d;Nf$\r";
        objectArray[51] = "\u0011+ut\u0018W\r1w(\u0002C\u001d2<9\u0006K\u001b7ft\u00a0";
        objectArray[52] = "@-\r2\u0014?v\b\r2\u0003cz\u0007\u0017y\u0003}z\u0012\u0010\bQ#-YX";
        objectArray[53] = "H-uNIxH-b\u0012EwRfb\fEbU\u00170W\u0012%";
        objectArray[54] = "zN\n7\u001f\bzN\u001dk\u0013\u0007`\u0005\u001du\u0013\u0012gtO.GR";
        objectArray[55] = "i~\u0012\":+i~\u0005~6$s5\u0005`61tD_>`z";
        objectArray[56] = " 9\u000eY<\u0013 9\u0019\u00050\u001c:r\u0019\u001b0\t=\u0003KAfL";
        objectArray[57] = "}OLh\u0016\u001caUN4\f\bqV\u0005%\b\u0000wS_h\u0005\u0019{\u0013J%\u0007\faND4\u0017GwS_/\u0010\u0010<tf/\u001c\u0000|iC4\u000b\u001es_G#4\u001b}WN%\u0010\u0000~X";
        objectArray[58] = "xt\u0003\u0019CVcnLU%Bvv^\u000fIp\":\u0001Y\u0014' n\u0001\u0007[\u0017~iThAUz6T\u0012\u0015U+j>";
        objectArray[59] = "d\u0003i_l*j\u000fbI\u0005>z^aKR`+\u000b>'uhuRoG;>uS";
        objectArray[60] = "$r,\u001e . d<\u0013\u001f  x9OHpx-f#z)0(bC~? %";
        objectArray[61] = "J\ra)\rE\u000bMkyfL\u001a\bPw\u0001H\u0014,}hf\u0018\u0013KumVF\u0014\u001e\u001a)\u001dL\u0010\u0005d~\u0006[\u0019t";
        objectArray[62] = "\tI Ck8\u000eM#O\u000b\u0138rT!Gh8\u0012S%Dd";
        objectArray[63] = "\u0019\u0013QE&\u001dT@F\u001dO=g%{9\t<q>|?\fs\u0019\u0013QE&\u001dT@F\u001d";
        objectArray[64] = "G\bxom\u0002\u0019\u000f-\u0000v_\u0000\f lD\u000bDW~\u0000*YES\u007f8mI\u001d\fG9x\u000bCT\u007f~hS\u001cl~k*\rDT9{rR|W#?|LL\t$j\u0013";
        objectArray[65] = "o_*X\u0010oaS!Ny{q\u0002\"L.%.Tz \t-~\u000e,@G{~\u000f";
        objectArray[66] = "\f_I`>fHTJaSo\u0019M\u0012`?]M\fI9i\nMZK8k2\nJ\u0013gSm\t\u000b\u0003<c5KI\u000f\u0007";
        objectArray[67] = "+\u0012d\u0011W$u\u00151~Gu}\u00127)\u0010/-O[GB-/Nc\u0000Rup";
        objectArray[68] = "\u0016\u001a\u0015qw\u0006\u0019\u001f\t/\u0010\bK\u001e\u0013p|:\u0019YI*\u0010\u0002Y\u0007I&v\u0014\u0018\u0001\u000b\u0017";
        objectArray[69] = "$\b8O,\u0006vL>\u0015I\\v\u000ff\u0017%n\"C>Ot9+\u000b`\u0016.R$\u000e|HI\u0002\u007fLi\u000ey\\x\u0019\u0006K-\u0006t\r6\u0015*S\u001bB=\u0017tId\fk\u001d+9*\u00028@.\u0002b\nwAI\u0000pJ9HqG`\u0012fp ^\"\u0018d\u00199I&B\u0006";
        objectArray[70] = ",\b=*jv*\u001fz<[|;\u0011f)7NhU8ud\u00199\u0012ctj\u007f/Se6[~+Wwuk&i\u0015{N";
        objectArray[71] = "P)'\u007fU*\u001e\u007f- %0\fn %I\u0002X\"pz\u0019UZv\u007f-[e\u0004q*B\u0014n\u0006/0=Z8\fp@";
        objectArray[72] = "bYshn+|\u0019b$\u0001tiYbrmF9\u00159+\u0001vy\u001fs.1.;]\u007f\u0015:u;J|%drn%";
        objectArray[73] = "^$\u0004hdzP(\u000f~\rn@y\f|Z0\u001b$W\u0010}8Ou\u0002p3nOt";
        objectArray[74] = "E\u001f\r\u001ayAJ\u001a\u0011D\u001eO\u0018\u001b\u000b\u001br}HWSA\u001eE\n\u0002QMxSK\u0004\u0013|";
        objectArray[75] = "\u001fnaJ\\#G-aN\u0007\\C9yR\u000b0qi:\u000eWl&$=\\\r6Fjk\\\f\\I+`\b]:_jfJl";
        objectArray[76] = "\u0006,~\u0010`\u0001\u0000lq\nP\u0016eue\u0018;\u0007\u001c&r\u00036\u007f\u0006|w\u000b(\u0006Ukl\u0006P";
        objectArray[77] = " \u0018E\u0016~\u0003)\u0006J\u0010\u0006\u0104L\u0016KPlP/B\u0011Ib>";
        objectArray[78] = "aT[S5%<P\u001dK\u000e*9@\u0005UY}c\u0011Q97=bGZXj9$_";
        objectArray[79] = "\u0018`\u00119\u0010H\u0017e\rgwFEd\u00178\u001bt\u0014)NgG#Gg\u0012eFEQ&\u0014'w";
        objectArray[80] = "\u0012T}\tm\u0010\u000bNl\u0001]\u04eah\u0014}UbWPSm\r=";
        objectArray[81] = "V?\u0013p\u0016(\b8F\u001f\u0006y\u0000?@HQ#Pc,&\u0003!Rc\u0014a\u0013y\r";
        objectArray[82] = "g<>o\u000e\u0010*o)7g\"\u0018\u000b\u0013\r!)\u0019\r\u0019\u0017gA5;i;\t\ff,1";
        objectArray[83] = "\u0016\u0018Cs\u001f\u007f\r\u0002\f?yk\u0018\u001a\u001ee\u0015YN]C=E\u000eN\u0002Am\u0007>\u0010\u0005\u0014\u0002\u001d|\u0014Z\u0014xI|E\u0006~";
        objectArray[84] = "5q9\u001d:6t:i\nJnd4i\u001d&\\0u6Dq\u000bp(9G'lqu9CJ1r'n\u000b4fi0gz-v392Ju4q5\t";
        objectArray[85] = "V{fLs\t\b|3#hT\u0011\u007f>OZ\u0000U%a#6]Rp'\u0013hZ\u0007\u001fbG2V\u0013/<@g9";
        objectArray[86] = "\u0006n#\u001827\u000b22E\rc\r8-\u0013Z4ShtO\rgW?.@7j\u000b.s";
        objectArray[87] = "\u0016npm\u0004\u0015\u0018b{{m\u0001\b3xy:_Ro-\u0015\u001dW\u0007?vuS\u0001\u0007>";
        objectArray[88] = "~\u0010-\u0005\u0007)w\u000e\"\u0003\u007f\u0552\u0012\u001e#C\u0015zqJyZ\u001b\u0014";
        objectArray[89] = "\u000e)!&z=\\'u!\u000b0\f$Kuk>\u0004)s\u007fg\"\u000fH$encQ.2$h!`";
        objectArray[90] = "o\u001c2U/\u0017x\f3\u0007\u0011\u05f4\u001d\u001cn\bx\u001b}\u001b \u0007,zp\u001fg\u001b*\u0005q]>\u0012\u0011\u0015b\u0007e[w\u0003#\u0001'j";
        objectArray[91] = "\u0000ogT \u001e\u00187e\rF\u0011\u001b:&\u0006=oKfg\u0014\"\u001f\u000fa>\u000f:o";
        objectArray[92] = "\u0002L9Uy*\u001bV(]I\u0493x\f9\tvm@K)Q)";
        objectArray[93] = "C\u007f\u000f\u0011Bs\u0007t\f\u0010/zVmT\u0011CH\u0002,\u000fH\u0014\u001f\\l\u000e\u0007\u0014/\u0004.L\u000b/xF+EM\u001f \u0004iIvHb\u0001`\u000fF\u0010 Cl4\u0011R%J*\u0004I\u0010gF\u0011";
        objectArray[94] = "\u0001A_\u0005\u0007x\u0006E\\\tg\u039fz[D\u0007_e\u0018G\t\u0014\u0007\u0018";
        objectArray[95] = "<J6c$j\"\n'/K=#K.z0P5V z*h?Z<qK?%S}/-)dU?\u001e";
        objectArray[96] = ">M\u0012N$~l\tT^<\u001eb\u0019\u0014P>rPKW\nc\u001ej\u0014\u0011Z7}>N\bTYyzN\u0019\u000bi!8\f\u00150";
        objectArray[97] = "\r#aA^G\u0013cp\r1\u0018\u0006#p[]*Uf)\u00011\u0012\u0014:*\rW\u0004U<h<";
        objectArray[98] = "\u0018.@[c\u001d\u0016\"KM\n\t\u0006sHO]WZ\"\u0017#z_\t\u007fFC4\t\t~";
        objectArray[99] = "cJ2\u001cj\u0011=MgsqL$Nj\u001fC\u0018`\u00156s-Ja\u00115KjZ9N\r";
        objectArray[100] = "l\u0003{n4?;\u0018lgE$;\u0004tn)\u0016o@.7yA;\u0018mc+\"oBtmE";
        objectArray[101] = "\u0017\u0015&XFkI\u0012s7]6P\u0011~[ob\u001cA!\n8bGH&\u000f\u0000%W\u0010y7\u00010\u0015N!\u000fF M\u0011\u0019\u000eSb\u0013I!IC:Lq\"S\u00074RA|TR[";
        objectArray[102] = "whg#\bIh-!!g\u03cf\noi\u007f\u000e\u0013jh'pZren='V\u0014s/;eg";
        objectArray[103] = "1\u001c8G:\u0019?\u00103QS\r/A0S\u0004Sw\u0011l?#[ M>_m\r L";
        objectArray[104] = "P\u0013$P==^\u001f/FT)NN,D\u0003w\u0013\u0018v($\u007fAB\"Hj)AC";
        objectArray[105] = "z-d\".t}ckvOqi`f,#C9,8zs\u0014tagq/)~ =5O{d{b*wqhgiK";
        objectArray[106] = "(r\u0005\u001ae\u000f1h\u0014\u0012U\u01bcRl\u0013E$Kb4Q\u0007(";
        objectArray[107] = "\u001cy\u001cD4rCj_\u0015_,AiC\u0019\b{\u001e4\u0018ue:MgV\u0018#(Lv";
        objectArray[108] = "S\u0014J1\nu\u0001K\r0\u000b\u0012\u000bII/\u0011\u007f%BK\u0007\b{\u0014NK9r+\u0001\u0016\bpJl\u0011NWH";
        objectArray[109] = "5X\\\u0005R*5\u001d\u0018\u0000i\u01b5L\u000e\u001e\u0003S`*\u0018_\u0005\u0011Q(\u0013\u0000Z\u0003+|\u0013Q\u0006i";
        objectArray[110] = "Zr\u000fz\u001e2\\2\u0000`.\u01de9.\u0002{S#\u00030Bj\u001fLV7\u001b0\u001f*@v\u001dr.6@#\u001b:Q/Z2\u0013\n";
        objectArray[111] = "\u00017x=Z\u001d^$;l1C\\''`f\u0014\u0002t~\f\\P\u0005;xs]\u0012\\2";
        objectArray[112] = "6]\t~z*0\u001d\u0006dJ\u00bbU\\\u001c1%*e\u0002\u001bdJo1X\u0017pz16\rxc*-?\t\u001b7p41gAeskm_\u0006u+4UX\u0015dw=;\u0015Fs/T)\u0001Fb,.;[ApJ";
        objectArray[113] = "G\u0018\t\r~\u0016MCSR\u0001EMD]\u0003V\u0012\u0011\u0014\u0000P\u0001@L\u0014\u0003Wk\u0017\u0012ND";
        objectArray[114] = "5[Gyg} C\u0006h^i1O{-5+o\u0011Cj%s0)B\u007fg-h\u0011\u0005o?rP";
        objectArray[115] = "J\b\u00181\b\b\u0014\u000fM^\u0013U\r\f@2!\u0001IV\u0016^M\\N\u0003Yn\u0013[\u001bl";
        objectArray[116] = "d\"\bI(L|z\n\u0010NSw~P\u001a\u0019\u0000&*\fv<\f*,R\u0007$T(u";
        objectArray[117] = "\u0012{')(\tL|rF8XD{t\u0011o\u0002\u0014%\u0018\u007f=\u0000\u0016' 8-XI";
        objectArray[118] = "R\u0012Zl:g\f\u0015\u000f\u0003!:\u0015\u0016\u0002o\u0013nQL\\\u0003}<PI];:,\b\u0016e8 h\u0006\bUf'=i";
        objectArray[119] = "p\u0001b7TVpD&2o\u03f6\tW 1U\u001coAa7\u0017-";
        objectArray[120] = ",\u001bu\f!m-\u001b&\u0013bTpO5\u0010}8B\u001dv@#Tk\u0013+\u0019{4l]$M\u001a;jGsA|-+A1p";
        objectArray[121] = "\u0010\u0005DM\\\u0015\u0005\u001d\u0005\\e\u0001\u0014\u0018\u001e]\u0000zL\u001cA\u001f]B\u000b\f\u0019@eC\u001eNG\u0018]\u0004\u000e\u0016\u0018 ";
        objectArray[122] = "wY>-[!)^kB@|0]f.r(t\u0007:B\u001czu\u00029z[j-]\u0001{N(s\u00059<^p,=8)\u001c.t\u0005\u007f9DqL\u0006e}Jo|Xb(%";
        objectArray[123] = "S$H\u0006\u001c\u007f\r#\u001di\u0007\"\u0014 \u0010\u00055vPyFiY+W/\tY\u0007,\u0002@L\r] \u0016p\u0012\n\bO";
        objectArray[124] = ")X;OMd0B*G}\u03d5S\u001e=@@r=SnW\u0018";
        objectArray[125] = "LLf\u001fO;\n^g\u000e>3\u001bHk\u001bR\u0001F\u000f2B>l\r[l\r@;\u0016Le|\u0002oFS{AC$\u0016D\u000b";
        objectArray[126] = "#sh\u0005=3|`+TVm~c7X\u0001: 4o4j|fw/V;n{r";
        objectArray[127] = "+\u0001\u0001\u000eJf>\u0019@\u001fs`$\b=Z\u00180qK\u0005\u001d\bh.s\u0004\bJ6vKC\u0018\u0012iN";
        objectArray[128] = "\u0000q\u0017z\u0004d\u001e1\u00066k;\u000bq\u0006`\u0007\t]3Z:V^\u0001p\\vPnY2\u001ezk";
        objectArray[129] = "\u0016)\u000ft\\1\u00031Nee5\u0014 3 \u000egLc\u000bg\u001e?\u0013[\nr\\aKcMb\u0004>s";
        objectArray[130] = "D\u0010OgL>ZP^+#aO\u0010^}OS\u0019R\u0002'\u001f\u0004E\u0011\u0004k\u00184\u001dSFg#";
        objectArray[131] = "\u0019h%g2W\u0013areR\u0006\tkyl\u0005TY8!1R\u0018\u0015g'`o\u0012T=c";
        objectArray[132] = "2\u0018\u0007n_F<\u0014\fx6R,E\u000fza\fv\u0017[\u0016F\u0004#I\u0001v\bR#H";
        objectArray[133] = "NgP\u00109GI)_DXB]*R\u001e4p\u000bo\u000fFd'@n\\\u00182G\u000e8\\\u0019XHO3\bH>^\u000e5Jy";
        objectArray[134] = "\u0016\u0001U\n\\gXNQ\u000faoI]O\u001f68\u0013\u000b\u0010s_0VI\u0016\u0015\u0011\u007fRL";
        objectArray[135] = "gT!97Cy\u00140uX\u001clT0#4.<\u0019atX\u000b0\u0014o\")\u0013h\u00166D&HcA1$!\u0006l\u0015P";
        objectArray[136] = "\u0016\u001f|\u0012\u0015UI\f?C~\u0000G\u001e'D\u00122\u0014[v\u001d@eP\u0007|GO\nV\u0010;Q~";
        objectArray[137] = "EOyy99KCroP-[\u0012qm\u0007s\u0004D$\u0001 {T\u001e\u007fan-T\u001f";
        objectArray[138] = "T>\fu\u001buU|U| oT?TcL]\u0000|\u000b4\u001b\n\u0007rJ}\u001dlI=Nx ";
        objectArray[139] = "EGD\u0002\u0002mBCG\u000eb\u01dd>N\\\u0004X<XX\u001d\u0002\u001a\r";
        objectArray[140] = "\r<BPh=\u000b|MJX\u04d6n`OQ%,T~\u000f@iC\u0003fJJ6 W<SDX?\b8_F\"-R?M ";
        objectArray[141] = "\u000b!\u00176\u0001kFr\u0000nhBh\f0Qh:Y&@b\u0006w\n1\u0018";
        objectArray[142] = "RC\nEZ'\u0006\tN\n\u001e\u0016\u000e\u0015K\u0015Gz<G\fL\u0010'kCSJOh[\u001dT\u001f ";
        objectArray[143] = "@?}zzx^\u007fl6\u0015'K?l`y\u0015\u0018{07\u0015/F:fiv{\u001c#h\u0007";
        objectArray[144] = "pu\u001e\"Et~y\u00154,`n(\u00166{>6}HZ\\6a$\u0018:\u0012`a%";
        objectArray[145] = "xT\u000bg\u0015`y\u0016Rn.zxUSqBH,\u0016\f&\u0012\u001f.M\fyP/pJY\u0016";
        objectArray[146] = "%WQ\u000fr(tEL\n\u000e/tTH\u0011b\u001d$\u0018\u0012G\u000e{\"O\u0015\u0006q5tEJv";
        objectArray[147] = "\u0017)\u000eE\u00126F;\u0013@n1F*\u0017[\u0002\u0003\u0015nK\u0003n*\u001a4\u001e]\u000e-T;J<";
        objectArray[148] = "\u0004\u00186'y>ESf0\tfU]f'eT\u0001\u001c9~6\u0003SA;z1i\u0004\u001fa=\tlGD<qoz\u0006B~@";
        objectArray[149] = "{.[\"\u000fd5xQ}\u007f~'i\\x\u0013Ls-\u0004.\u007f\"!,\u0003'Ge1t\\\u001fFps*\u0004'\u0001`+u<&\u0014\"u-\u0004a\u0004z*\u0015\r$\u0018&:jCr\u0012yJ";
        objectArray[150] = "$v\u0007\u007fpAv2\u0001%\u0015\u001bvqY'y)'<\bq*~+u_&r\u0015$pCx\u0015Oj3\t'.\u0007b|\b@x\u0003#|\u0002?yAzu9";
        objectArray[151] = "w\u0012;n\b+3\u00198oe\"b\u0000`n\t\u00106A;6YG6\u001796]\u007fq\u0007aie rFq2Ux0\u0004}\t";
        objectArray[152] = "*\u00113y3\u001b~[w6w*vGr).FD\u0013>vx\u001a\u0013\u0011jv&T#Om#I";
        objectArray[153] = ":\naF<C$\u0011\u007fVYH1u1Tb\u001c1EnG!M";
        objectArray[154] = "S[]\u0000,\u0015]WV\u0016E\u0001M\u0006U\u0014\u0012_\u0011W\u000ex5WB\n[\u0018{\u0001B\u000b";
        Object[] objectArray2 = objectArray;
        objectArray[155] = "6\u0016xIe_p\u0004yX\u0014Wa\u0012uMxe5Q*\u0016.2m\t+R}Vb\u0002.@\u0014P5QtZyBj\u0000g*";
    }

    private static Class calcClass_1003(long l, long l2) {
        Class<?> clazz = null;
        int n = Vec3Util2.calcInt_1404(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Vec3Util2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3009(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3010(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3011(long l, long l2) {
        int n = Vec3Util2.calcInt_1404(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Vec3Util2.calcClass_1003(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Vec3Util2.calcClass_1003(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Vec3Util2.calcField_3009(clazz3, string2, clazz2)) != null) {
                    Vec3Util2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Vec3Util2.calcField_3010(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Vec3Util2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Vec3Util2.calcClass_1003(1674845716924240L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3009(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3010(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3011(long l, long l2) {
        int n = Vec3Util2.calcInt_1404(l, l2);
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
                clazz3 = Vec3Util2.calcClass_1003(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Vec3Util2.calcClass_1003(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Vec3Util2.calcMethod_3009(clazz, string, clazz2, n2, classArray2)) != null) {
                        Vec3Util2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Vec3Util2.calcClass_1003(1674845716924240L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Vec3Util2.calcMethod_3010(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Vec3Util2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Vec3Util2.calcClass_1003(1674845716924240L, 0L);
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

    private static MethodHandle calcMethodHandle_1003(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'r' || c == 'o' || c == '\u00cc' || c == '\u00e7') {
                field = Vec3Util2.calcField_3011(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'o' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Vec3Util2.calcMethod_3011(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1413(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Vec3Util2.calcMethodHandle_1003(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1614(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Vec3Util2.class, "calcInt_1403", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Vec3Util2.class, "calcObject_1413", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

