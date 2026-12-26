/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.doubles.DoubleCollection;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import it.unimi.dsi.fastutil.ints.Int2ObjectFunction;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectArrayMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectFunction;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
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
import java.util.Map;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.CombatRules;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.SkullBlock;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.level.block.AbstractChestBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.CipherUtil;
import org.rusherhack.client.LootParamsUtil;
import org.rusherhack.client.StringBufferUtil3;
import org.rusherhack.client.Vec3Util3;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.accessors.world.IMixinDamageSources;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class BlockPosUtil2
implements Globals {
    private static final DamageSource CONST_4238;
    private static final Long2ObjectMap<BlockState> CONST_4239;
    private static final ThreadLocal<CipherUtil> CONST_4240;
    private static final Int2ObjectMap<double[]> CONST_4241;
    private static final long longValue;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;
    private static /* synthetic */ CallSite siteCS_216;
    private static /* synthetic */ CallSite siteCS_217;
    private static /* synthetic */ CallSite siteCS_218;
    private static /* synthetic */ CallSite siteCS_219;
    private static /* synthetic */ CallSite siteCS_220;
    private static /* synthetic */ CallSite siteCS_221;
    private static /* synthetic */ CallSite siteCS_222;
    private static /* synthetic */ CallSite siteCS_223;
    private static /* synthetic */ CallSite siteCS_224;
    private static /* synthetic */ CallSite siteCS_225;
    private static /* synthetic */ CallSite siteCS_226;
    private static /* synthetic */ CallSite siteCS_227;
    private static /* synthetic */ CallSite siteCS_228;
    private static /* synthetic */ CallSite siteCS_229;
    private static /* synthetic */ CallSite siteCS_230;
    private static /* synthetic */ CallSite siteCS_231;
    private static /* synthetic */ CallSite siteCS_232;
    private static /* synthetic */ CallSite siteCS_233;
    private static /* synthetic */ CallSite siteCS_234;
    private static /* synthetic */ CallSite siteCS_235;
    private static /* synthetic */ CallSite siteCS_236;
    private static /* synthetic */ CallSite siteCS_237;
    private static /* synthetic */ CallSite siteCS_238;
    private static /* synthetic */ CallSite siteCS_239;
    private static /* synthetic */ CallSite siteCS_240;
    private static /* synthetic */ CallSite siteCS_241;
    private static /* synthetic */ CallSite siteCS_242;
    private static /* synthetic */ CallSite siteCS_243;
    private static /* synthetic */ CallSite siteCS_244;
    private static /* synthetic */ CallSite siteCS_245;
    private static /* synthetic */ CallSite siteCS_246;
    private static /* synthetic */ CallSite siteCS_247;
    private static /* synthetic */ CallSite siteCS_248;
    private static /* synthetic */ CallSite siteCS_249;
    private static /* synthetic */ CallSite siteCS_250;
    private static /* synthetic */ CallSite siteCS_251;
    private static /* synthetic */ CallSite siteCS_252;
    private static /* synthetic */ CallSite siteCS_253;
    private static /* synthetic */ CallSite siteCS_254;
    private static /* synthetic */ CallSite siteCS_255;
    private static /* synthetic */ CallSite siteCS_256;
    private static /* synthetic */ CallSite siteCS_257;
    private static /* synthetic */ CallSite siteCS_258;
    private static /* synthetic */ CallSite siteCS_259;
    private static /* synthetic */ CallSite siteCS_260;
    private static /* synthetic */ CallSite siteCS_261;
    private static /* synthetic */ CallSite siteCS_262;
    private static /* synthetic */ CallSite siteCS_263;
    private static /* synthetic */ CallSite siteCS_264;
    private static /* synthetic */ CallSite siteCS_265;
    private static /* synthetic */ CallSite siteCS_266;
    private static /* synthetic */ CallSite siteCS_267;
    private static /* synthetic */ CallSite siteCS_268;
    private static /* synthetic */ CallSite siteCS_269;
    private static /* synthetic */ CallSite siteCS_270;
    private static /* synthetic */ CallSite siteCS_271;
    private static /* synthetic */ CallSite siteCS_272;
    private static /* synthetic */ CallSite siteCS_274;
    private static /* synthetic */ CallSite siteCS_275;
    private static /* synthetic */ CallSite siteCS_276;
    private static /* synthetic */ CallSite siteCS_277;
    private static /* synthetic */ CallSite siteCS_278;
    private static /* synthetic */ CallSite siteCS_279;
    private static /* synthetic */ CallSite siteCS_280;
    private static /* synthetic */ CallSite siteCS_281;
    private static /* synthetic */ CallSite siteCS_282;
    private static /* synthetic */ CallSite siteCS_283;
    private static /* synthetic */ CallSite siteCS_284;
    private static /* synthetic */ CallSite siteCS_285;
    private static /* synthetic */ CallSite siteCS_286;
    private static /* synthetic */ CallSite siteCS_287;
    private static /* synthetic */ CallSite siteCS_288;
    private static /* synthetic */ CallSite siteCS_289;
    private static /* synthetic */ CallSite siteCS_290;
    private static /* synthetic */ CallSite siteCS_291;
    private static /* synthetic */ CallSite siteCS_292;
    private static /* synthetic */ CallSite siteCS_293;
    private static /* synthetic */ CallSite siteCS_294;
    private static /* synthetic */ CallSite siteCS_295;
    private static /* synthetic */ CallSite siteCS_296;
    private static /* synthetic */ CallSite siteCS_297;
    private static /* synthetic */ CallSite siteCS_298;
    private static /* synthetic */ CallSite siteCS_299;
    private static /* synthetic */ CallSite siteCS_300;
    private static /* synthetic */ CallSite siteCS_301;
    private static /* synthetic */ CallSite siteCS_302;
    private static /* synthetic */ CallSite siteCS_303;
    private static /* synthetic */ CallSite siteCS_304;
    private static /* synthetic */ CallSite siteCS_305;
    private static /* synthetic */ CallSite siteCS_306;
    private static /* synthetic */ CallSite siteCS_307;
    private static /* synthetic */ CallSite siteCS_308;
    private static /* synthetic */ CallSite siteCS_309;
    private static /* synthetic */ CallSite siteCS_310;
    private static /* synthetic */ CallSite siteCS_311;
    private static /* synthetic */ CallSite siteCS_312;
    private static /* synthetic */ CallSite siteCS_313;
    private static /* synthetic */ CallSite siteCS_314;
    private static /* synthetic */ CallSite siteCS_315;
    private static /* synthetic */ CallSite siteCS_316;
    private static /* synthetic */ CallSite siteCS_317;
    private static /* synthetic */ CallSite siteCS_318;
    private static /* synthetic */ CallSite siteCS_319;
    private static /* synthetic */ CallSite siteCS_320;
    private static /* synthetic */ CallSite siteCS_321;
    private static /* synthetic */ CallSite siteCS_322;
    private static /* synthetic */ CallSite siteCS_323;
    private static /* synthetic */ CallSite siteCS_324;
    private static /* synthetic */ CallSite siteCS_325;
    private static /* synthetic */ CallSite siteCS_326;
    private static /* synthetic */ CallSite siteCS_327;
    private static /* synthetic */ CallSite siteCS_328;
    private static /* synthetic */ CallSite siteCS_329;
    private static /* synthetic */ CallSite siteCS_330;
    private static /* synthetic */ CallSite siteCS_331;
    private static /* synthetic */ CallSite siteCS_332;
    private static /* synthetic */ CallSite siteCS_333;
    private static /* synthetic */ CallSite siteCS_334;
    private static /* synthetic */ CallSite siteCS_335;
    private static /* synthetic */ CallSite siteCS_336;
    private static /* synthetic */ CallSite siteCS_337;
    private static /* synthetic */ CallSite siteCS_338;
    private static /* synthetic */ CallSite siteCS_339;
    private static /* synthetic */ CallSite siteCS_340;
    private static /* synthetic */ CallSite siteCS_341;
    private static /* synthetic */ CallSite siteCS_342;
    private static /* synthetic */ CallSite siteCS_343;
    private static /* synthetic */ CallSite siteCS_344;
    private static /* synthetic */ CallSite siteCS_345;

    public static BlockState calcclass_2680_1(BlockPos class_23382) {
        long l = longValue ^ 0x65431BC1F46BL;
        int n = BlockHitResultUtil.getInt_98();
        BlockPos class_23383 = class_23382;
        class_23382 = (BlockState)CONST_4239.get(class_23383.method_10063());
        BlockState class_26802 = class_23382;
        if (n != 0) {
            if (class_26802 != null) {
                return class_23382;
            }
            class_26802 = BlockPosUtil2.calcclass_2680_2(class_23383.method_10263(), class_23383.method_10264(), class_23383.method_10260());
        }
        return class_26802;
    }

    /*
     * Unable to fully structure code
     */
    private static boolean calcBool_185(double var0, double var2_2, double var4_3, Vec3 var6_4, CollisionContext var7_6, boolean var8_1) {
        block28: {
            block29: {
                block33: {
                    block32: {
                        block30: {
                            block31: {
                                var9_7 = BlockPosUtil2.longValue ^ 39612722284957L;
                                var11_8 = BlockPosUtil2.plainSite_216(5214535301015027859L, var9_7);
                                var26_9 = var6_4;
                                v0 = var0;
                                v1 = BlockPosUtil2.plainSite_217(var26_9, 5215196082188900050L, var9_7);
                                if (var11_8 != 0) break block30;
                                if (BlockPosUtil2.plainSite_218(v0, v1, 5211165524806117698L, var9_7) != 0) break block31;
                                v0 = var2_2;
                                v1 = BlockPosUtil2.plainSite_219(var26_9, 5212341787065490570L, var9_7);
                                if (var11_8 != 0) break block30;
                                if (BlockPosUtil2.plainSite_220(v0, v1, 5211165524806117698L, var9_7) == 0) {
                                    v0 = var4_3;
                                    v1 = BlockPosUtil2.plainSite_221(var26_9, 5214188084258131537L, var9_7);
                                    if (var11_8 == 0) {
                                        if (BlockPosUtil2.plainSite_222(v0, v1, 5211165524806117698L, var9_7) == 0) {
                                            return (boolean)(2 ^ 3);
                                        } else {
                                            ** GOTO lbl21
                                        }
                                    } else {
                                        ** GOTO lbl20
                                    }
                                }
                                break block31;
lbl20:
                                // 2 sources

                                break block30;
                            }
                            v0 = -1.0E-7;
                            v1 = BlockPosUtil2.plainSite_223(var26_9, 5215196082188900050L, var9_7);
                        }
                        var40_10 = var0;
                        var38_11 = v1;
                        var36_13 = v0;
                        var12_15 = Mth.method_16436((double)var36_13, (double)var38_11, (double)var40_10);
                        var40_10 = var2_2;
                        var38_11 = BlockPosUtil2.plainSite_224(var26_9, 5212341787065490570L, var9_7);
                        var36_13 = -1.0E-7;
                        var14_16 = Mth.method_16436((double)var36_13, (double)var38_11, (double)var40_10);
                        var40_10 = var4_3;
                        var38_11 = BlockPosUtil2.plainSite_225(var26_9, 5214188084258131537L, var9_7);
                        var36_13 = -1.0E-7;
                        var16_17 = Mth.method_16436((double)var36_13, (double)var38_11, (double)var40_10);
                        var40_10 = BlockPosUtil2.plainSite_226(var26_9, 5215196082188900050L, var9_7);
                        var38_11 = var0;
                        var36_13 = -1.0E-7;
                        var18_18 = Mth.method_16436((double)var36_13, (double)var38_11, (double)var40_10);
                        var40_10 = BlockPosUtil2.plainSite_227(var26_9, 5212341787065490570L, var9_7);
                        var38_11 = var2_2;
                        var36_13 = -1.0E-7;
                        var20_19 = Mth.method_16436((double)var36_13, (double)var38_11, (double)var40_10);
                        var40_10 = BlockPosUtil2.plainSite_228(var26_9, 5214188084258131537L, var9_7);
                        var38_11 = var4_3;
                        var36_13 = -1.0E-7;
                        var22_20 = Mth.method_16436((double)var36_13, (double)var38_11, (double)var40_10);
                        var24_21 = BlockPosUtil2.plainSite_229(var18_18, 5210993065777677724L, var9_7);
                        var25_22 = BlockPosUtil2.plainSite_230(var20_19, 5210993065777677724L, var9_7);
                        var6_5 = BlockPosUtil2.plainSite_231(var22_20, 5210993065777677724L, var9_7);
                        var27_23 = new BlockPos.class_2339(var24_21, var25_22, var6_5);
                        var45_24 = var8_1;
                        var44_25 = var7_6;
                        var43_26 = var27_23;
                        var42_27 = var26_9;
                        var40_10 = var4_3;
                        var38_11 = var2_2;
                        var36_13 = var0;
                        v2 = var28_28 = BlockPosUtil2.calcclass_3965_20(var36_13, var38_11, var40_10, var42_27, (BlockPos)var43_26, var44_25, var45_24);
                        if (var11_8 != 0) break block32;
                        if (v2 == null) break block33;
                        v2 = var28_28;
                    }
                    if (BlockPosUtil2.plainSite_232(v2, 5212915826909260484L, var9_7) == BlockPosUtil2.plainSite_233(5218840877247136385L, var9_7)) {
                        return 5 >> 2;
                    }
                    return false;
                }
                var29_29 = BlockPosUtil2.plainSite_234(var12_15 -= var18_18, 5219622607347635149L, var9_7);
                var30_30 = BlockPosUtil2.plainSite_235(var14_16 -= var20_19, 5219622607347635149L, var9_7);
                var31_31 = BlockPosUtil2.plainSite_236(var16_17 -= var22_20, 5219622607347635149L, var9_7);
                v3 = var29_29;
                if (var11_8 != 0) ** GOTO lbl80
                if (v3 == 0) {
                    v4 = 1.7976931348623157E308;
                } else {
                    v3 = var29_29;
lbl80:
                    // 2 sources

                    v4 = (double)v3 / var12_15;
                }
                var32_32 = v4;
                v5 = var30_30;
                if (var11_8 != 0) ** GOTO lbl88
                if (v5 == 0) {
                    v6 = 1.7976931348623157E308;
                } else {
                    v5 = var30_30;
lbl88:
                    // 2 sources

                    v6 = (double)v5 / var14_16;
                }
                var12_15 = v6;
                v7 = var31_31;
                if (var11_8 != 0) ** GOTO lbl96
                if (v7 == 0) {
                    v8 = 1.7976931348623157E308;
                } else {
                    v7 = var31_31;
lbl96:
                    // 2 sources

                    v8 = (double)v7 / var16_17;
                }
                var14_16 = v8;
                var16_17 = var32_32 * (var29_29 > 0 ? 1.0 - BlockPosUtil2.plainSite_237(var18_18, 5219256051044814215L, var9_7) : BlockPosUtil2.plainSite_238(var18_18, 5219256051044814215L, var9_7));
                var18_18 = var12_15 * (var30_30 > 0 ? 1.0 - BlockPosUtil2.plainSite_239(var20_19, 5219256051044814215L, var9_7) : BlockPosUtil2.plainSite_240(var20_19, 5219256051044814215L, var9_7));
                var20_19 = var14_16 * (var31_31 > 0 ? 1.0 - BlockPosUtil2.plainSite_241(var22_20, 5219256051044814215L, var9_7) : BlockPosUtil2.plainSite_242(var22_20, 5219256051044814215L, var9_7));
                block0: while (true) {
                    block36: {
                        block34: {
                            block35: {
                                if (!(var16_17 <= 1.0)) {
                                    cfr_temp_0 = var18_18 - 1.0;
                                    v9 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                    if (var11_8 == 0) {
                                        if (v9 > 0) {
                                            cfr_temp_1 = var20_19 - 1.0;
                                            v10 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                            if (var11_8 != 0) break block28;
                                            if (v10 > 0) break block29;
                                        } else {
                                            ** GOTO lbl-1000
                                        }
                                    }
                                } else lbl-1000:
                                // 4 sources

                                {
                                    v9 = var16_17 == var18_18 ? 0 : (var16_17 < var18_18 ? -1 : 1);
                                }
                                if (var11_8 != 0) break block34;
                                if (v9 >= 0) break block35;
                                v11 = var16_17 == var20_19 ? 0 : (var16_17 < var20_19 ? -1 : 1);
                                if (var11_8 != 0) ** GOTO lbl123
                                if (v11 < 0) {
                                    var24_21 += var29_29;
                                    var16_17 += var32_32;
                                    v12 = var0;
                                } else {
                                    v11 = var6_5 + var31_31;
lbl123:
                                    // 2 sources

                                    var6_5 = (int)v11;
                                    var20_19 += var14_16;
                                    v12 = var0;
                                }
                                break block36;
                            }
                            v9 = var18_18 == var20_19 ? 0 : (var18_18 < var20_19 ? -1 : 1);
                        }
                        if (var11_8 != 0) ** GOTO lbl137
                        if (v9 < 0) {
                            var25_22 += var30_30;
                            var18_18 += var12_15;
                            v12 = var0;
                        } else {
                            v9 = var6_5 + var31_31;
lbl137:
                            // 2 sources

                            var6_5 = (int)v9;
                            var20_19 += var14_16;
                            v12 = var0;
                        }
                    }
                    var39_34 = var6_5;
                    var38_12 = var25_22;
                    var37_33 = var24_21;
                    var36_14 = var27_23;
                    var45_24 = var8_1;
                    var44_25 = var7_6;
                    var43_26 = var36_14.method_10103(var37_33, var38_12, var39_34);
                    var42_27 = var26_9;
                    var40_10 = var4_3;
                    var38_11 = var2_2;
                    var36_13 = v12;
                    v13 = BlockPosUtil2.calcclass_3965_20(var36_13, var38_11, var40_10, var42_27, (BlockPos)var43_26, var44_25, var45_24);
                    do {
                        if (v13 == null) continue block0;
                        v13 = var28_28;
                    } while (var11_8 != 0);
                    break;
                }
                if (BlockPosUtil2.plainSite_243(v13, 5212915826909260484L, var9_7) == BlockPosUtil2.plainSite_244(5218840877247136385L, var9_7)) {
                    return (boolean)(4 ^ 5);
                }
                return false;
            }
            v10 = (double)true;
        }
        return (boolean)v10;
    }

    public static float calcFloat_25(EndCrystal class_15112, LivingEntity class_13092, boolean bl, int n) {
        EndCrystal class_15113;
        long l = longValue ^ 0x7012641A9E7L;
        int n2 = n;
        EndCrystal class_15114 = class_15113 = class_15112;
        int n3 = n2;
        boolean bl2 = bl;
        LivingEntity class_13093 = class_13092;
        DamageSource class_12822 = CONST_4238;
        float f = 6.0f;
        class_15114 = ((Entity)class_15114).method_73189();
        return BlockPosUtil2.calcFloat_27((Vec3)class_15114, f, class_12822, class_13093, bl2, n3);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static BlockState calcclass_2680_2(int var0, int var1_2, int var2_3) {
        block23: {
            block24: {
                block22: {
                    block21: {
                        block19: {
                            block20: {
                                block18: {
                                    block17: {
                                        block16: {
                                            block15: {
                                                block14: {
                                                    var3_4 = BlockPosUtil2.longValue ^ 63405617301852L;
                                                    var5_5 = BlockHitResultUtil.getInt_98();
                                                    var6_6 = var0;
                                                    v0 /* !! */  = Globals.Minecraft.level;
                                                    if (var5_5 != 0) {
                                                        if (v0 /* !! */ .method_31601(var1_2)) {
                                                            var11_7 = BlockPosUtil2.plainSite_245(622784016139565092L, var3_4);
                                                            return var11_7.method_9564();
                                                        }
                                                        v0 /* !! */  = BlockPosUtil2.CONST_4240.get();
                                                    }
                                                    v1 = var0_1 = (CipherUtil)v0 /* !! */ ;
                                                    if (var5_5 == 0) break block14;
                                                    if (v1.Level == Globals.Minecraft.level) break block15;
                                                    v1 = var0_1;
                                                }
                                                v2 = var0_1;
                                                v3 = BlockPosUtil2.plainSite_246(10509, 6149507043034471705L ^ var3_4);
                                                v4 = var0_1;
                                                BlockPosUtil2.plainSite_247(v4, (Level)Globals.Minecraft.level, 622612692384167568L, var3_4);
                                                BlockPosUtil2.plainSite_248(v4, null, 625634533028111424L, var3_4);
                                                BlockPosUtil2.plainSite_249(v2, null, 623040578200342663L, var3_4);
                                                BlockPosUtil2.plainSite_250(v1, v3, 619311133375481525L, var3_4);
                                                BlockPosUtil2.plainSite_251(v2, v3, 625513635618618235L, var3_4);
                                                BlockPosUtil2.plainSite_252(v1, v3, 622451021082099379L, var3_4);
                                            }
                                            var7_9 = var6_6 >> 4;
                                            var8_10 = var2_3 >> 4;
                                            v5 = var7_9;
                                            v6 = var0_1.intValue;
                                            if (var5_5 == 0) break block16;
                                            if (v5 != v6) break block17;
                                            v5 = var8_10;
                                            v6 = var0_1.intValue_2;
                                        }
                                        if (v5 == v6) break block18;
                                    }
                                    v7 = BlockPosUtil2.plainSite_253(28181, 590719476143282693L ^ var3_4);
                                    v8 = var0_1;
                                    BlockPosUtil2.plainSite_254(v8, var7_9, 622451021082099379L, var3_4);
                                    BlockPosUtil2.plainSite_255(v8, var8_10, 625513635618618235L, var3_4);
                                    var15_12 = 3 ^ 3;
                                    var14_13 = ChunkStatus.FULL;
                                    var13_14 = var8_10;
                                    var12_15 = var7_9;
                                    var11_8 = Globals.Minecraft.level;
                                    BlockPosUtil2.plainSite_256(v8, ((Level)var11_8).method_8402(var12_15, var13_14, var14_13, var15_12), 625634533028111424L, var3_4);
                                    BlockPosUtil2.plainSite_257(var0_1, v7, 619311133375481525L, var3_4);
                                }
                                if (var0_1.ChunkAccess == null) {
                                    var11_8 = BlockPosUtil2.plainSite_258(622300811493373543L, var3_4);
                                    return var11_8.method_9564();
                                }
                                var7_9 = Globals.Minecraft.level.method_31602(var1_2);
                                if (var7_9 == var0_1.intValue_1) break block19;
                                var8_11 = var0_1.ChunkAccess.method_12006();
                                v9 = var7_9;
                                if (var5_5 == 0) break block20;
                                if (v9 < 0) ** GOTO lbl-1000
                                v9 = var7_9;
                            }
                            if (v9 < var8_11.length) {
                                v10 = var0_1;
                                v11 = v10;
                                BlockPosUtil2.plainSite_259(v10, var8_11[var7_9], 623040578200342663L, var3_4);
                            } else lbl-1000:
                            // 2 sources

                            {
                                v12 = var0_1;
                                v11 = v12;
                                BlockPosUtil2.plainSite_260(v12, null, 623040578200342663L, var3_4);
                            }
                            BlockPosUtil2.plainSite_261(v11, var7_9, 619311133375481525L, var3_4);
                        }
                        v13 = var0_1.LevelChunkSection;
                        if (var5_5 == 0) break block21;
                        if (v13 == null) break block22;
                        v13 = var0_1.LevelChunkSection;
                    }
                    if (var5_5 == 0) break block23;
                    if (!v13.method_38292()) break block24;
                }
                var11_8 = BlockPosUtil2.plainSite_262(622300811493373543L, var3_4);
                return var11_8.method_9564();
            }
            v13 = var0_1.LevelChunkSection;
        }
        return v13.method_12254(var6_6 & BlockPosUtil2.plainSite_263(3834, 5348478488433179371L ^ var3_4), var1_2 & BlockPosUtil2.plainSite_264(18844, 3087610813075750286L ^ var3_4), var2_3 & BlockPosUtil2.plainSite_265(18844, 3087610813075750286L ^ var3_4));
    }

    private static BlockHitResult calcclass_3965_20(double d, double d2, double d3, Vec3 VanillaChestLoot, BlockPos class_23382, CollisionContext class_37262, boolean bl) {
        int n;
        BlockPos class_23383;
        Vec3 PlayerWallHeadBlock;
        int n2;
        long l;
        block8: {
            block9: {
                block7: {
                    block6: {
                        l = longValue ^ 0xF7F81274143L;
                        n2 = BlockPosUtil2.plainSite_266(-9186240142134310835L, l);
                        PlayerWallHeadBlock = VanillaChestLoot;
                        class_23383 = class_23382;
                        VanillaChestLoot = BlockPosUtil2.calcclass_2680_1(class_23383);
                        n = BlockPosUtil2.plainSite_267(VanillaChestLoot, -9185724888203737552L, l);
                        if (n2 != 0) break block6;
                        if (n != 0) break block7;
                        n = bl;
                    }
                    if (n2 != 0) break block8;
                    if (n == 0) break block9;
                    class_23383 = VanillaChestLoot;
                    class_23383 = ((BlockBehaviour.class_4971)class_23383).method_26204();
                    float f = ((Block)class_23383).method_9520() - 1200.0f;
                    n = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                    if (n2 != 0) break block8;
                    if (n >= 0) break block9;
                }
                return null;
            }
            double d4 = d3;
            double d5 = d2;
            double d6 = d;
            class_23383 = PlayerWallHeadBlock;
            double d7 = ((Vec3)class_23383).method_1028(d6, d5, d4) - 1.0E-7;
            n = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
        }
        if (n < 0) {
            return null;
        }
        CollisionContext class_37263 = class_37262;
        BlockPos class_23384 = class_23382;
        ClientLevel NarrationElementOutput = Globals.Minecraft.level;
        class_23383 = VanillaChestLoot;
        class_37262 = ((BlockBehaviour.class_4971)class_23383).method_26194((BlockGetter)NarrationElementOutput, class_23384, class_37263);
        VoxelShape class_2652 = class_37262;
        if (n2 == 0) {
            if (BlockPosUtil2.plainSite_268(class_2652, -9183496179507812567L, l)) {
                return null;
            }
            class_2652 = class_37262;
        }
        class_37263 = class_23382;
        class_23384 = PlayerWallHeadBlock;
        NarrationElementOutput = new Vec3(d, d2, d3);
        class_23383 = class_2652;
        return ((VoxelShape)class_23383).method_1092((Vec3)NarrationElementOutput, (Vec3)class_23384, (BlockPos)class_37263);
    }

    private static float calcFloat_26(Vec3 VanillaChestLoot, LivingEntity class_13092, boolean bl, int n) {
        int n2;
        int n3;
        block4: {
            long l = longValue ^ 0x16061E42001DL;
            int n4 = BlockPosUtil2.plainSite_269(-4477156117477865197L, l);
            Vec3 PlayerWallHeadBlock = VanillaChestLoot;
            IMixinEntity iMixinEntity = (IMixinEntity)class_13092;
            EntityDimensions class_40482 = iMixinEntity.getDimensions();
            int n5 = n;
            iMixinEntity = class_13092;
            Vec3 VanillaEntityLoot = Vec3Util3.calcclass_243_3((LivingEntity)iMixinEntity, n5);
            iMixinEntity = class_40482;
            AABB HorizontalDirectionalBlock = ((EntityDimensions)iMixinEntity).method_30757(VanillaEntityLoot);
            double[] dArray = BlockPosUtil2.calcDoubleArray((AABB)(iMixinEntity = HorizontalDirectionalBlock));
            if (dArray.length == 0) {
                return 0.0f;
            }
            iMixinEntity = class_13092;
            class_13092 = CollisionContext.method_16195((Entity)((Entity)iMixinEntity));
            int n6 = 5 >> 3;
            n2 = n3 = 2 & 5;
            while (n2 < dArray.length) {
                boolean bl2 = bl;
                LivingEntity class_13093 = class_13092;
                Vec3 PlayerHeadBlock = PlayerWallHeadBlock;
                double d = dArray[n3 + 2] + ((AABB)HorizontalDirectionalBlock).minZ;
                double d2 = dArray[n3 + (5 >> 2)] + ((AABB)HorizontalDirectionalBlock).minY;
                double d3 = dArray[n3] + ((AABB)HorizontalDirectionalBlock).minX;
                n2 = BlockPosUtil2.calcBool_185(d3, d2, d, PlayerHeadBlock, (CollisionContext)class_13093, bl2) ? 1 : 0;
                if (n4 == 0) {
                    if (n4 != 0) continue;
                    if (n2 != 0) {
                        ++n6;
                    }
                    n2 = n3 += 3;
                    continue;
                }
                break block4;
            }
            n3 = dArray.length / 3;
            n2 = n6;
        }
        return (float)n2 / (float)n3;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                BlockPosUtil2.longValue = VectorUtil.calcUtil3_2(-2497849483964804194L, 3918591366636192426L, MethodHandles.lookup().lookupClass()).calcLong_10(85997218330034L);
                var11 = BlockPosUtil2.longValue ^ 112597586146890L;
                BlockPosUtil2.listOfObject = new Object[188];
                BlockPosUtil2.listOfString = new String[188];
                BlockPosUtil2.doVoid_1138();
                BlockPosUtil2.map = new HashMap<K, V>(13);
                var0_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var11 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var11 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var6_3 = new long[5];
                var3_4 = 0;
                var4_5 = "\u00c9\u00a5<\u00bf\u00b3\u0098H\u00e3c\u009d\u009cO\u0018v\f\u001b\u0006\u007fF\u00b7\u00dc\u00f1\u00a2o";
                var5_6 = "\u00c9\u00a5<\u00bf\u00b3\u0098H\u00e3c\u009d\u009cO\u0018v\f\u001b\u0006\u007fF\u00b7\u00dc\u00f1\u00a2o".length();
                var2_7 = 0;
                while (true) {
                    var7_8 = var4_5.substring(var2_7, var2_7 += 8).getBytes("ISO-8859-1");
                    v3 = var6_3;
                    v4 = var3_4++;
                    v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_7 < var5_6) ** continue;
                    var4_5 = "J\u00c8\u001dS\u0083=\u00d0\u00ad\u0089?\u00d6r'\u00e5\u0015q";
                    var5_6 = "J\u00c8\u001dS\u0083=\u00d0\u00ad\u0089?\u00d6r'\u00e5\u0015q".length();
                    var2_7 = 0;
                    while (true) {
                        var7_8 = var4_5.substring(var2_7, var2_7 += 8).getBytes("ISO-8859-1");
                        v3 = var6_3;
                        v4 = var3_4++;
                        v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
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
                    if (var2_7 < var5_6) ** continue;
                    break block9;
                    break;
                }
            }
            var8_9 = v5;
            var10_10 = var0_1.doFinal(new byte[]{(byte)(var8_9 >>> 56), (byte)(var8_9 >>> 48), (byte)(var8_9 >>> 40), (byte)(var8_9 >>> 32), (byte)(var8_9 >>> 24), (byte)(var8_9 >>> 16), (byte)(var8_9 >>> 8), (byte)var8_9});
            v7 = ((long)var10_10[0] & 255L) << 56 | ((long)var10_10[1] & 255L) << 48 | ((long)var10_10[2] & 255L) << 40 | ((long)var10_10[3] & 255L) << 32 | ((long)var10_10[4] & 255L) << 24 | ((long)var10_10[5] & 255L) << 16 | ((long)var10_10[6] & 255L) << 8 | (long)var10_10[7] & 255L;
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
        BlockPosUtil2.listOfLong = var6_3;
        BlockPosUtil2.listOfInteger = new Integer[5];
        var18_11 = Globals.Minecraft.player;
        var17_12 = null;
        var16_13 = DamageTypes.PLAYER_EXPLOSION;
        var15_14 = (IMixinDamageSources)Globals.Minecraft.level.method_48963();
        BlockPosUtil2.CONST_4238 = var15_14.invokeSource((ResourceKey<DamageType>)var16_13, var17_12, (Entity)var18_11);
        BlockPosUtil2.CONST_4241 = new Int2ObjectOpenHashMap();
        var15_14 = (Supplier<CipherUtil>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, <init>(), ()Lorg/rusherhack/client/CipherUtil;)();
        BlockPosUtil2.CONST_4240 = ThreadLocal.withInitial((Supplier)var15_14);
        BlockPosUtil2.CONST_4239 = new Long2ObjectArrayMap();
        BlockPosUtil2.listOfString[5] = "java/lang/Double";
        BlockPosUtil2.listOfString[6] = "java/lang/Boolean";
        BlockPosUtil2.listOfString[8] = "java/lang/Integer";
        BlockPosUtil2.listOfString[17] = "java/lang/Float";
        BlockPosUtil2.listOfString[36] = "java/lang/Long";
        BlockPosUtil2.listOfString[56] = "org.rusherhack.client.\u00d9";
        BlockPosUtil2.listOfString[57] = "net.minecraft.world.level.Level";
        BlockPosUtil2.listOfString[58] = "net.minecraft.world.level.chunk.ChunkAccess";
        BlockPosUtil2.listOfString[59] = "net.minecraft.world.level.chunk.LevelChunkSection";
        BlockPosUtil2.listOfString[68] = "java/lang/Void";
    }

    public static BlockPos[] calcclass_2338Array_1(BlockPos class_23382, boolean bl) {
        BlockPos[] class_2338Array;
        block9: {
            int n;
            ClientLevel NarrationElementOutput;
            BlockPos class_23383;
            BlockPos class_23384;
            int n2;
            long l;
            block5: {
                block6: {
                    block8: {
                        block7: {
                            l = longValue ^ 0x3E23F8DEB2ECL;
                            n2 = BlockHitResultUtil.getInt_98();
                            class_23383 = class_23384 = class_23382;
                            NarrationElementOutput = Globals.Minecraft.level;
                            class_23382 = ((Level)NarrationElementOutput).method_8320(class_23383);
                            n = BlockPosUtil2.plainSite_274(class_23382, 8298602208532837791L, l);
                            if (n2 == 0) break block5;
                            if (n != 0) break block6;
                            NarrationElementOutput = class_23382;
                            n = ((BlockBehaviour.class_4971)NarrationElementOutput).method_26204() instanceof AbstractChestBlock;
                            if (n2 == 0) break block7;
                            if (n != 0) break block8;
                            NarrationElementOutput = class_23382;
                            n = ((BlockBehaviour.class_4971)NarrationElementOutput).method_26204() instanceof SkullBlock;
                        }
                        if (n2 == 0) break block5;
                        if (n == 0) break block6;
                    }
                    class_23384 = BlockPosUtil2.plainSite_275(class_23384, 8299618657772188419L, l);
                }
                n = bl;
            }
            if (n2 != 0) {
                if (n != 0) {
                    BlockPos[] class_2338Array2 = new BlockPos[5];
                    class_2338Array2[2 & 5] = class_23384;
                    NarrationElementOutput = BlockPosUtil2.plainSite_276(8298347243510000738L, l);
                    class_23383 = ((Direction)NarrationElementOutput).method_62675();
                    NarrationElementOutput = class_23384;
                    class_2338Array2[3 & 5] = ((BlockPos)NarrationElementOutput).method_10081((Vec3i)class_23383);
                    NarrationElementOutput = BlockPosUtil2.plainSite_277(8296421436697878989L, l);
                    class_23383 = ((Direction)NarrationElementOutput).method_62675();
                    NarrationElementOutput = class_23384;
                    class_2338Array2[2] = ((BlockPos)NarrationElementOutput).method_10081((Vec3i)class_23383);
                    NarrationElementOutput = BlockPosUtil2.plainSite_278(8299810825301895165L, l);
                    class_23383 = ((Direction)NarrationElementOutput).method_62675();
                    NarrationElementOutput = class_23384;
                    class_2338Array2[3] = ((BlockPos)NarrationElementOutput).method_10081((Vec3i)class_23383);
                    NarrationElementOutput = BlockPosUtil2.plainSite_279(8298163121049129697L, l);
                    class_23383 = ((Direction)NarrationElementOutput).method_62675();
                    NarrationElementOutput = class_23384;
                    class_2338Array2[4] = ((BlockPos)NarrationElementOutput).method_10081((Vec3i)class_23383);
                    return class_2338Array2;
                }
                n = 4;
            }
            class_2338Array = new BlockPos[n];
            NarrationElementOutput = BlockPosUtil2.plainSite_280(8298347243510000738L, l);
            class_23383 = ((Direction)NarrationElementOutput).method_62675();
            NarrationElementOutput = class_23384;
            class_2338Array[3 & 4] = ((BlockPos)NarrationElementOutput).method_10081((Vec3i)class_23383);
            NarrationElementOutput = BlockPosUtil2.plainSite_281(8296421436697878989L, l);
            class_23383 = ((Direction)NarrationElementOutput).method_62675();
            NarrationElementOutput = class_23384;
            class_2338Array[3 >> 1] = ((BlockPos)NarrationElementOutput).method_10081((Vec3i)class_23383);
            NarrationElementOutput = BlockPosUtil2.plainSite_282(8299810825301895165L, l);
            class_23383 = ((Direction)NarrationElementOutput).method_62675();
            NarrationElementOutput = class_23384;
            class_2338Array[2] = ((BlockPos)NarrationElementOutput).method_10081((Vec3i)class_23383);
            NarrationElementOutput = BlockPosUtil2.plainSite_283(8298163121049129697L, l);
            class_23383 = ((Direction)NarrationElementOutput).method_62675();
            NarrationElementOutput = class_23384;
            class_2338Array[3] = ((BlockPos)NarrationElementOutput).method_10081((Vec3i)class_23383);
            if (BlockPosUtil2.plainSite_284(8291484149497260072L, l)) break block9;
            int n3 = ++n2;
            BlockHitResultUtil.setInt_36(n3);
        }
        return class_2338Array;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static float calcFloat_27(Vec3 var0, float var1_2, DamageSource var2_4, LivingEntity var3_6, boolean var4_7, int var5_8) {
        block41: {
            block42: {
                block40: {
                    block39: {
                        block38: {
                            block36: {
                                block37: {
                                    var6_9 = BlockPosUtil2.longValue ^ 85086383510555L;
                                    var8_10 = BlockPosUtil2.plainSite_285(-3036647294953071339L, var6_9);
                                    var0_1 = var1_2;
                                    var1_3 = var0;
                                    v0 = var3_6 instanceof Player;
                                    if (var8_10 == 0) {
                                        if (v0) {
                                            var9_11 = (Player)var3_6;
                                            v0 = BlockPosUtil2.plainSite_286(var9_11, -3034574398084701244L, var6_9);
                                            if (var8_10 == 0) {
                                                if (v0) {
                                                    return 0.0f;
                                                } else {
                                                    ** GOTO lbl-1000
                                                }
                                            }
                                        } else lbl-1000:
                                        // 3 sources

                                        {
                                            v0 = var3_6 instanceof Warden;
                                        }
                                    }
                                    if (var8_10 != 0) break block36;
                                    if (!v0) break block37;
                                    var9_11 = (Warden)var3_6;
                                    v0 = BlockPosUtil2.plainSite_287(var9_11, null, -3032797625058103326L, var6_9);
                                    if (var8_10 != 0) break block36;
                                    if (v0) break block38;
                                }
                                v0 = var3_6 instanceof ArmorStand;
                            }
                            if (!v0) break block39;
                        }
                        return 0.0f;
                    }
                    var9_12 = var0_1 * 2.0f;
                    var14_13 = var3_6;
                    v1 = var9_12;
                    if (BlockPosUtil2.plainSite_288(var1_3, ((Entity)var14_13).method_73189(), -3033007860415469028L, var6_9) > (double)(v1 * v1)) {
                        return 0.0f;
                    }
                    v2 = var3_6;
                    var15_14 = var5_8;
                    var14_13 = v2;
                    var10_16 = BlockPosUtil2.plainSite_290(BlockPosUtil2.plainSite_289(Vec3Util3.calcclass_243_3(var14_13, var15_14), var1_3, -3033007860415469028L, var6_9), -3033296848185354058L, var6_9) / (double)var9_12;
                    var17_17 = var5_8;
                    var16_18 = var4_7;
                    var15_15 = var3_6;
                    var14_13 = var1_3;
                    var10_16 = (1.0 - var10_16) * (double)BlockPosUtil2.calcFloat_26((Vec3)var14_13, var15_15, var16_18, var17_17);
                    var0_1 = (int)((var10_16 * var10_16 + var10_16) / 2.0 * 7.0 * (double)var9_12 + 1.0);
                    v3 = v2 instanceof Player;
                    if (var8_10 == 0) {
                        if (v3 != 0) {
                            v3 = BlockPosUtil2.plainSite_291(var2_4, -3038441301573896891L, var6_9);
                            if (var8_10 == 0) {
                                if (v3 != 0) {
                                    block0 : switch (StringBufferUtil3.CONST_4233[BlockPosUtil2.plainSite_293(BlockPosUtil2.plainSite_292(Globals.Minecraft.level, -3035817300284072711L, var6_9), -3039327581441109489L, var6_9)]) {
                                        default: {
                                            throw new MatchException(null, null);
                                        }
                                        case 1: {
                                            v4 = var0_1;
lbl54:
                                            // 2 sources

                                            while (true) {
                                                v5 = BlockPosUtil2.plainSite_294(v4 / 2.0f + 1.0f, var0_1, -3037666500679111967L, var6_9);
                                                break block0;
                                                break;
                                            }
                                        }
                                        case 2: {
                                            v5 = var0_1;
                                            if (var8_10 == 0) break;
                                            ** continue;
                                        }
                                        case 3: 
                                        case 4: {
                                            v5 = var0_1 * 3.0f / 2.0f;
                                        }
                                    }
                                    var0_1 = v5;
                                }
                                v3 = (cfr_temp_0 = var0_1 - 0.0f) == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                            }
                            if (var8_10 == 0) {
                                if (v3 == 0) {
                                    return 0.0f;
                                } else {
                                    ** GOTO lbl-1000
                                }
                            }
                        } else lbl-1000:
                        // 3 sources

                        {
                            v3 = BlockPosUtil2.plainSite_296(var2_4, BlockPosUtil2.plainSite_295(-3034059056277209551L, var6_9), -3034501254181263685L, var6_9);
                        }
                    }
                    if (var8_10 == 0) {
                        if (v3 == 0) {
                            v6 = var3_6;
                            var0_1 = BlockPosUtil2.plainSite_300(v6, var0_1, var2_4, BlockPosUtil2.plainSite_297(v6, -3037404936530874578L, var6_9), (float)BlockPosUtil2.plainSite_299(var3_6, BlockPosUtil2.plainSite_298(-3036997247556331029L, var6_9), -3039422366820337610L, var6_9), -3034402588835837593L, var6_9);
                        }
                        v3 = (int)BlockPosUtil2.plainSite_302(var2_4, BlockPosUtil2.plainSite_301(-3037493252848403266L, var6_9), -3034501254181263685L, var6_9);
                    }
                    if (var8_10 != 0) break block40;
                    if (v3 != 0) ** GOTO lbl-1000
                    v3 = (int)BlockPosUtil2.plainSite_304(var3_6, BlockPosUtil2.plainSite_303(-3035649477604129870L, var6_9), -3038767806833347694L, var6_9);
                }
                if (var8_10 != 0) break block41;
                if (v3 == 0) break block42;
                v3 = (int)BlockPosUtil2.plainSite_306(var2_4, BlockPosUtil2.plainSite_305(-3036759030496025388L, var6_9), -3034501254181263685L, var6_9);
                if (var8_10 != 0) break block41;
                if (v3 == 0) {
                    var15_15 = BlockPosUtil2.plainSite_308(-3035649477604129870L, var6_9);
                    var14_13 = var3_6;
                    var0_1 = BlockPosUtil2.plainSite_310(var0_1 * (float)(BlockPosUtil2.plainSite_307(31974, 2448869742067455410L ^ var6_9) - (BlockPosUtil2.plainSite_309(var14_13.method_6112((Holder)var15_15), -3035861953678192558L, var6_9) + (2 ^ 3)) * 5) / 25.0f, 0.0f, -3036120441249249662L, var6_9);
                }
            }
            v3 = (cfr_temp_1 = var0_1 - 0.0f) == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
        }
        if (var8_10 == 0) {
            if (v3 <= 0) {
                return 0.0f;
            }
            v3 = (int)BlockPosUtil2.plainSite_312(var2_4, BlockPosUtil2.plainSite_311(-3034949892646834797L, var6_9), -3034501254181263685L, var6_9);
        }
        if (v3 == 0) {
            v7 = var2_5 = BlockPosUtil2.plainSite_313(var3_6, var2_4, -3032166656141866295L, var6_9);
            v8 = 0.0f;
            if (var8_10 == 0) {
                if (v7 > v8) {
                    return BlockPosUtil2.plainSite_314(var0_1, var2_5, -3035207421528239539L, var6_9);
                } else {
                    ** GOTO lbl-1000
                }
            }
        } else lbl-1000:
        // 4 sources

        {
            v7 = var0_1;
            v8 = 0.0f;
        }
        return BlockPosUtil2.plainSite_315(v7, v8, -3036120441249249662L, var6_9);
    }

    public static double[] calcDoubleArray(AABB object) {
        double d;
        double d2;
        double d3;
        double d4;
        int n;
        double d5;
        AABB HorizontalDirectionalBlock;
        long l;
        block18: {
            Object object2;
            block17: {
                double d6;
                block15: {
                    block16: {
                        double d7;
                        block13: {
                            block14: {
                                l = longValue ^ 0x4457CFC51564L;
                                AABB InfestedBlock = HorizontalDirectionalBlock = object;
                                HorizontalDirectionalBlock = BlockPosUtil2.plainSite_320(InfestedBlock, -((AABB)HorizontalDirectionalBlock).minX, -((AABB)InfestedBlock).minY, -((AABB)HorizontalDirectionalBlock).minZ, -3127073350453087241L, l);
                                d5 = 1.0 / ((((AABB)HorizontalDirectionalBlock).maxX - ((AABB)HorizontalDirectionalBlock).minX) * 2.0 + 1.0);
                                n = BlockPosUtil2.plainSite_316(-3124195861202674582L, l);
                                d4 = 1.0 / ((((AABB)HorizontalDirectionalBlock).maxY - ((AABB)HorizontalDirectionalBlock).minY) * 2.0 + 1.0);
                                d3 = 1.0 / ((((AABB)HorizontalDirectionalBlock).maxZ - ((AABB)HorizontalDirectionalBlock).minZ) * 2.0 + 1.0);
                                double d8 = d5 - 0.0;
                                d7 = d8 == 0.0 ? 0 : (d8 < 0.0 ? -1 : 1);
                                if (n != 0) break block13;
                                if (d7 < 0) break block14;
                                double d9 = d4 - 0.0;
                                d7 = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                                if (n != 0) break block13;
                                if (d7 < 0) break block14;
                                double d10 = d3 - 0.0;
                                d6 = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                                if (n != 0) break block15;
                                if (d6 >= 0) break block16;
                            }
                            d7 = 0.0;
                        }
                        return new double[d7];
                    }
                    d6 = BlockPosUtil2.plainSite_327(HorizontalDirectionalBlock, -3125623507502120946L, l);
                }
                d2 = d6;
                double[] dArray = (double[])BlockPosUtil2.plainSite_329(BlockPosUtil2.CONST_4241, (int)d2, -3128663149298988555L, l);
                object2 = dArray;
                object = dArray;
                if (n != 0) break block17;
                if (object2 == null) break block18;
                object2 = object;
            }
            return object2;
        }
        double d11 = (1.0 - BlockPosUtil2.plainSite_330(1.0 / d5, -3126794104278676106L, l) * d5) / 2.0;
        double d12 = (1.0 - BlockPosUtil2.plainSite_331(1.0 / d3, -3126794104278676106L, l) * d3) / 2.0;
        object = new DoubleArrayList();
        double d13 = d = 0.0;
        while (d13 <= 1.0) {
            double d14;
            block12: {
                double d15;
                double d16 = ((AABB)HorizontalDirectionalBlock).maxX;
                double d17 = ((AABB)HorizontalDirectionalBlock).minX;
                double d18 = d;
                double d19 = Mth.method_16436((double)d18, (double)d17, (double)d16) + d11;
                double d20 = d15 = 0.0;
                block1: while (d20 <= 1.0) {
                    d16 = ((AABB)HorizontalDirectionalBlock).maxY;
                    d17 = ((AABB)HorizontalDirectionalBlock).minY;
                    d18 = d15;
                    double d21 = Mth.method_16436((double)d18, (double)d17, (double)d16);
                    d14 = 0.0;
                    d13 = 0.0;
                    if (n == 0) {
                        double d22 = d14;
                        while (d13 <= 1.0) {
                            d16 = ((AABB)HorizontalDirectionalBlock).maxZ;
                            d17 = ((AABB)HorizontalDirectionalBlock).minZ;
                            d18 = d22;
                            double d23 = Mth.method_16436((double)d18, (double)d17, (double)d16) + d12;
                            BlockPosUtil2.plainSite_338(object, d19, -3124155551837177048L, l);
                            BlockPosUtil2.plainSite_339(object, d21, -3124155551837177048L, l);
                            BlockPosUtil2.plainSite_340(object, d23, -3124155551837177048L, l);
                            d20 = d22 += d3;
                            if (n != 0) continue block1;
                        }
                        d20 = d15 + d4;
                        continue;
                    }
                    break block12;
                }
                double d24 = d + d5;
                d14 = d24;
                d13 = d24;
            }
            d = d14;
        }
        Object object3 = object;
        double[] dArray = ((DoubleCollection)object3).toDoubleArray();
        BlockPosUtil2.plainSite_342(BlockPosUtil2.CONST_4241, (int)d2, dArray, -3124898104141032040L, l);
        return dArray;
    }

    public static float calcFloat_28(BlockPos class_23382, LivingEntity class_13092, boolean bl, int n) {
        long l = longValue ^ 0x305013E5555EL;
        int n2 = n;
        BlockPos class_23383 = class_23382;
        int n3 = n2;
        boolean bl2 = bl;
        LivingEntity class_13093 = class_13092;
        DamageSource class_12822 = CONST_4238;
        float f = 6.0f;
        Vec3 VanillaChestLoot = BlockPosUtil2.plainSite_343(class_23383, 1.0, -7736057829049935893L, l);
        return BlockPosUtil2.calcFloat_27(VanillaChestLoot, f, class_12822, class_13093, bl2, n3);
    }

    public static void doclass_2338_7(BlockPos class_23382, BlockState class_26802) {
        long l = longValue ^ 0xA06FC3927AEL;
        int n = BlockHitResultUtil.getInt_98();
        BlockPos class_23383 = class_23382;
        class_23382 = class_26802;
        class_26802 = class_23383;
        Object object = class_23382;
        if (n != 0) {
            if (object == null) {
                BlockPosUtil2.plainSite_344(CONST_4239, class_26802.method_10063(), -1847231785469479269L, l);
                return;
            }
            object = BlockPosUtil2.plainSite_345(CONST_4239, class_26802.method_10063(), class_23382, -1845759913260981086L, l);
        }
    }

    private static MatchException calcMatchException_20(MatchException matchException) {
        return matchException;
    }

    private static int calcInt_1425(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3C97;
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
            BlockPosUtil2.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1426(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BlockPosUtil2.calcInt_1425(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1636(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1427(long l, long l2) {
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
            case 0 -> 28;
            case 1 -> 33;
            case 2 -> 24;
            case 3 -> 56;
            case 4 -> 53;
            case 5 -> 40;
            case 6 -> 49;
            case 7 -> 3;
            case 8 -> 1;
            case 9 -> 41;
            case 10 -> 16;
            case 11 -> 27;
            case 12 -> 39;
            case 13 -> 14;
            case 14 -> 59;
            case 15 -> 62;
            case 16 -> 44;
            case 17 -> 11;
            case 18 -> 34;
            case 19 -> 23;
            case 20 -> 5;
            case 21 -> 60;
            case 22 -> 48;
            case 23 -> 8;
            case 24 -> 36;
            case 25 -> 32;
            case 26 -> 54;
            case 27 -> 18;
            case 28 -> 2;
            case 29 -> 19;
            case 30 -> 17;
            case 31 -> 57;
            case 32 -> 45;
            case 33 -> 10;
            case 34 -> 43;
            case 35 -> 26;
            case 36 -> 46;
            case 37 -> 35;
            case 38 -> 30;
            case 39 -> 52;
            case 40 -> 61;
            case 41 -> 25;
            case 42 -> 6;
            case 43 -> 20;
            case 44 -> 50;
            case 45 -> 63;
            case 46 -> 15;
            case 47 -> 55;
            case 48 -> 7;
            case 49 -> 9;
            case 50 -> 37;
            case 51 -> 38;
            case 52 -> 4;
            case 53 -> 13;
            case 54 -> 0;
            case 55 -> 58;
            case 56 -> 21;
            case 57 -> 31;
            case 58 -> 12;
            case 59 -> 51;
            case 60 -> 47;
            case 61 -> 29;
            case 62 -> 42;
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
        BlockPosUtil2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1138() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "<\u000fS_oG \u0015Q\u0003uS0\u0016\u001a\u0012q[6\u0013@_\u0523";
        objectArray[1] = "\n*\u0015pFM\u000e7\u0015a[MM8Zv\\Q\u00177W+AJ\u0017-\u0015LFPQ\u0011YoMG\u0017\u0013Zu";
        objectArray[2] = "\bo\u001c/\u0001E\fr\u001c>\u001cEO}S)\u001bY\u0015r^t\u000bC\u0014y^?\u001c\u0002%tG8\u0003I-rA.";
        objectArray[3] = "R`";
        objectArray[4] = "I}_t\u000bWI}H(\u0007XS6H6\u0007MTG\u0019i^";
        objectArray[5] = Double.TYPE;
        BlockPosUtil2.listOfString[5] = "java/lang/Double";
        objectArray[6] = Boolean.TYPE;
        BlockPosUtil2.listOfString[6] = "java/lang/Boolean";
        objectArray[7] = ".eXH&22\u007fZ\u0014<&\"|\u0011\u00058.$yKH\u0412";
        objectArray[8] = Integer.TYPE;
        BlockPosUtil2.listOfString[8] = "java/lang/Integer";
        objectArray[9] = ">Kx[=U5Di\u0014\\[>OmN";
        objectArray[10] = "Q9,5t\u0019Q9;ix\u0016Kr;wx\u0003L\u0003k.*B";
        objectArray[11] = "VC\u001d0aR]L\f\u007f\u0002_HA\u0003\u00147]YR\u001f8 P";
        objectArray[12] = "v*\f5qN}%\u001dz\u0012Ch#";
        objectArray[13] = "\u001a%j\\6\u0011\u001a%}\u0000:\u001e\u0000n}\u001e:\u000b\u0007\u001f/AkA";
        objectArray[14] = " \u0010nJc3 \u0010y\u0016o<:[y\bo)=*,\\6j";
        objectArray[15] = "FxTQqUFxC\r}Z\\3C\u0013}O[B\u0011M%\u000f";
        objectArray[16] = "t9j[OJt9}\u0007CEnr}\u0019CPi\u0003/G\u001a\u0013";
        objectArray[17] = Float.TYPE;
        BlockPosUtil2.listOfString[17] = "java/lang/Float";
        objectArray[18] = "\u0011\u001aWusQ\u0011\u001a@)\u007f^\u000bQ@7\u007fK\f \u0012i(\u000f";
        objectArray[19] = ",XDl$Y,XS0(V6\u0013S.(C1b\u0003sy";
        objectArray[20] = "GG^#9_GGI\u007f5P]\fIa5EZ}\u001c>l";
        objectArray[21] = " oGd\u0005W oP8\tX:$P&\tM=U\u000b{X\r";
        objectArray[22] = "q3E1`sq3Rml|kxRslil\t\u0007';(";
        objectArray[23] = "v\u000eO\u0012\u001fxv\u000eXN\u0013wlEXP\u0013bk4\n\u000eJ#";
        objectArray[24] = "R.Pg.NN4R;4Z^7\u0019*0RX2Cg\u043b";
        objectArray[25] = "Z`";
        objectArray[26] = "^ \n&\u0011\u0005^ \u001dz\u001d\nDk\u001dd\u001d\u001fC\u001aK9OX";
        objectArray[27] = "_dn{x%_dy't*E/y9t?B^+c {";
        objectArray[28] = "e\u001a\u001e#<ry\u0000\u001c\u007f&fi\u0003Wn\"no\u0006\r#\u0138";
        objectArray[29] = "3\u0015w\u000e\u001bM/\u000fuR\u0001Y?\f>C\u0005Q9\td\u000e\u047f";
        objectArray[30] = "% ?N\u0007y% (\u0012\u000bv?k(\f\u000bc8\u001ayTY";
        objectArray[31] = "\u001a|9r|r\u001a|..p}\u00007.0ph\u0007F|n(/";
        objectArray[32] = "!&\u001eTs\t=<\u001c\bi\u001d-?W\u0019m\u0015+:\rT`\f'z>\u0016n\u001e/8\n";
        objectArray[33] = "@gkw\u001bJ@g|+\u0017EZ,|5\u0017P]](k@\u0013";
        objectArray[34] = " ->dR@ -)8^O:f)&^Z=\u0017{s\r\u001e";
        objectArray[35] = "`5\u0016kl\u001ad(\u0016zq\u001a''Ymv\u0006}(T0n\u001cg&K0N\u001cg&\nQ`\u0019l\"LSc\u0003";
        objectArray[36] = Long.TYPE;
        BlockPosUtil2.listOfString[36] = "java/lang/Long";
        objectArray[37] = "\u001c.=\u000evD\u001c.*RzK\u0006e*Lz^\u0001\u0014{\u0013(\u0015";
        objectArray[38] = "|~\"?k2|~5cg=f55}g(aDd'>k";
        objectArray[39] = "HP=s\u0004gHP*/\bhR\u001b*1\b}Ujzd_;";
        objectArray[40] = "\u001cBkO\u0017o\u001cB|\u0013\u001b`\u0006\t|\r\u001bu\u0001x-RC\"\u0011K~\u0012\tY@\u0013/";
        objectArray[41] = "\u00038;9\u0012g\u00038,e\u001eh\u0019s,{\u001e}\u001e\u0002}$L6I>#v\f}2o|$F";
        objectArray[42] = "~A\u007f]|ZuNn\u0012\u0016YaBeY";
        objectArray[43] = "WJmc7ZWJz?;UM\u0001z!;@Jp*zh\u0005";
        objectArray[44] = "D^xz\npD^o&\u0006\u007f^\u0015o8\u0006jYd;`Q";
        objectArray[45] = "HJ\u000bK%oCE\u001a\u0004_kPN\u001cNGlAJ\u0011";
        objectArray[46] = ".\u001e\u0015\u0005k@0\u0016\u000fJ#@*\u001c\u0017\r*[j,\u0016\u00145Y-\u001a\u0011";
        objectArray[47] = "wQRLi\fwQE\u0010e\u0003m\u001aE\u000ee\u0016jk\u001eS5T";
        objectArray[48] = "U?W\u000fA\u001dU?@SM\u0012Ot@MM\u0007H\u0005\u0016\u0012\u001eE";
        objectArray[49] = "\t\u001f3@\u00031\t\u001f$\u001c\u000f>\u0013T$\u0002\u000f+\u0014%\u007f_^a";
        objectArray[50] = "\n\u0012VT;\u0005\u0016\bT\b!\u0011\u0006\u000b\u001f\u0019%\u0019\u0000\u000eET(\u0000\fNP\u0019*\u0015\u0016\u0013^\b:^\u0012\u000fC\u0016-^,-X\u0002 \u001e!\u0001\\\u001b.\u00156\u000fD\b*\u0015\u0016";
        objectArray[51] = "Wd\u0018*\nbWd\u000fv\u0006mM/\u000fh\u0006xJ^]6^<";
        objectArray[52] = "Cl1*3KCl&v?DY'&h?Q^Vw7f\u0010";
        objectArray[53] = "\u0005\\p:2\u000b\u0005\\gf>\u0004\u001f\u0017gx>\u0011\u0018f6&kZ";
        objectArray[54] = "/i\u0007Qc|/i\u0010\ros5\"\u0010\u0013of2SBF<'";
        objectArray[55] = "\u0013#\u0010\u001a\u0006p\u0013#\u0007F\n\u007f\th\u0007X\nj\u000e\u0019V\u0002^";
        objectArray[56] = "@\"\u001es\u0004\u0018\\8\u001c/\u001e\fL;W>\u001a\u0004J>\rs\u00af";
        objectArray[57] = "\u001bs\n#\u0011Z\u001bs\u001d\u007f\u001dU\u00018\u001da\u001d@\u0006IO4O\u0004";
        objectArray[58] = "LSV\u0013}+LSAOq$V\u0018AQq1Qi\u0010\n)s";
        objectArray[59] = "L\u0011g/\u001a\u007fL\u0011ps\u0016pVZpm\u0016eQ+!9E ";
        objectArray[60] = ";Z&-]a;Z1qQn!\u00111oQ{&``1\u0004>";
        objectArray[61] = "o\u000b\u0011h&}o\u000b\u00064*ru@\u0006**gr1W~{\"";
        objectArray[62] = "l\b{gCRZ-{gT\u000eV\"a,T\u0010V7f]\u0005D\u0005r.";
        objectArray[63] = "\u0014}";
        objectArray[64] = "\u0019j\u0018?\u0005b\u0005p\u001ac\u001fv\u0015sQr\u001b~\u0013v\u000b?\u0016g\u001f6\u001er\u0014r\u0005k\u0010c\u00049\u0013v\u000bx\u0003nXQ2x\u000f~\u0018]\u0011e\u001ec\u000f";
        objectArray[65] = "Px\\^W\u000bPxK\u0002[\u0004J3K\u001c[\u0011MB\u001c@\u000eZ";
        objectArray[66] = "_Tx:yzCNzfcnSM1wd}U\blq\u007f{YHx:XjDRvzl";
        objectArray[67] = "M%44R\u0000M%#h^\u000fWn#v^\u001aP\u001fr)\nY";
        objectArray[68] = Void.TYPE;
        BlockPosUtil2.listOfString[68] = "java/lang/Void";
        objectArray[69] = "AT\u00142N/AT\u0003nB [\u001f\u0003pB5\\nQ)\u0012w";
        objectArray[70] = "l\u0012R\u007f\u001a\"\"U\u0017x&$0S\t$J\u0016a\u0012Ry\u001bA4\u001e\u000fy^=d\u0014P~&}f^\u00039K9,\u0016\nC";
        objectArray[71] = "\u0018\u0002\u0000 4x\t\u001d\n%Mo\u000f\u0010\u0007&!][SXqv\n\u0018\u0013\b8<j\u0004R[+M";
        objectArray[72] = "c!(\u0010\u0006\u0001//6{\u0578p144GOLju/J=\u001a/rr\u0019P\u000e3s({R\u0010;qpBW\u001e63OJ\u0000Knt,\u0004G\u000eiHs\u001eA\u000e0s#\u0005FKRu=\u0019_\u0002/!+BDp85uF_\u001d,)t\u001c=";
        objectArray[73] = "$z\nNJMq'\u0006BuR5v\nX\u001cQO'\u0019\\\u0017G2s\u000f\u0007\f5";
        objectArray[74] = "lj\f4\"^.+Vf\u001dW},\u000e>qe)hWa&2-\"\f;oOy4W \u001d\u000fb2\f+`[ti\u0017Y @r2\u001c$tV))n%'P}o\u0002gf\n/P";
        objectArray[75] = "l\u0006\u0011'+BlP\u00106A\u001c6[L'\u0016Kl\f\u0014K}I&\\R&9\u0003nU";
        objectArray[76] = ".\u0011#@'\u0014b\u001f=+\u0174e#C5Af\bg\t}H\u001cY$\t.Qq\u001dnA'+ ^n\u0012>Fd\u0014&\u001bDH`\u001e#\nx\u0013!\u0005.x9\u0014{\u001dx\u0006y@w\u0014\u001fD!Wb\u0007$\u0014:P'e#\u001d8U~^s\u0006?\u0010\u001c";
        objectArray[77] = "\u0002\u001dC\u0014\f3N\u0013]\u007f^B\u0003JI\u0014P>L\tEB7r\r\u0019O\u0018K=N\u0015\u0019\u007f";
        objectArray[78] = "s\u0005\u0017\"yv|S\u0017\"\u0001xsA\u000e mJ.\u0001V}\u0001 l_\f5|tz\u0004\u0017G<o|_\u001c:hy'Dn~?c{T^ydvr]n{da`_U+\u007ff%=W{1ao\f\u0012xd-u=";
        objectArray[79] = "H\u000b\u0000{_|\u0013J\u001bv-.J\u001a\u001f+zy\u0010JBG\u0011{Z\u001d\u0001*U1\u0012\u0014";
        objectArray[80] = ">,{<|!p'r`\u00042-9\u0015:a3$:%ytlqE";
        objectArray[81] = "\u001bUCi\u000e+U\u0012\u0006n2-G\u0014\u00182^\u001f\u0014PEd2!\u001b\u000eB-Nq\u0011QEU\u000e-V\u0016\u001an^6QSx";
        objectArray[82] = "w\u0012YgUT/\u001e\u001dk\u0016,+B\u001fkO@\u0019\u0014S1\u0019\u0016N\u0013\u0006wVNuC\u001dp\u0013,";
        objectArray[83] = "%M\u0014yL\u0000gK\u0016|*\u001f1\bJwF-eL\u0010.\u0011za\u0006HrX\u00075\u0010\u0013i*";
        objectArray[84] = "\u001dB\u0010v\u0017U\u0018L\u001d4(\t\u001f^\u0019(D;O\u001f@s(P\u0017^\u0007-\u0013\u0000\fYBO";
        objectArray[85] = "0\b_2|t?^_2\u0004z0LF0hHf\t\u0018o=\u001f`BD5vb4T\u001f.\u0004#8LX5?s#K\u001dW";
        objectArray[86] = "+\u0015\\\tPq/\u0015\u0010\u0014\u0004\u0010wB\u001d\u000bY|E\u0016XR\u0006\u0010.J\u001d\u0015\\+~Q\u001aP>";
        objectArray[87] = "N_$wB~\u001b\t`w\u0004C\u0019W3z\u0012\u0014N\u000ff%CCN_$wB~\u001b\t`w\u0004";
        objectArray[88] = "`\u0006\u0002>Z/,\b\u001cU\u01e4^/\u0006\u000bm\u0019\"a\r\u00021";
        objectArray[89] = "-\u0002H252-TI#_lw_\u00152\b;-\bJ^c9gX\u000b3's/Q";
        objectArray[90] = "Cs+\u001fi!\u0001wi\\\u0002\u0170~qa\u0003`8\u0003%wX{J";
        objectArray[91] = "\u0010\u0018QrK=\u0012\u0005O7.#N+K7D;D.V0G.)^\u001cv\u0013=I\u001c\u001c1\u0011g)";
        objectArray[92] = ",+\u00128\u001bLv;\u00158kO\u007f%\ra\u0007}+dV;T*.b\u001cl\u0011Gj(Tek\u0017`;\u000ft\u0016Cv`\u0014\u0006";
        objectArray[93] = "TFW3e\u0017\\\u0016\fq\u0001\u0012@QR.m \u0017\u0013\bq=w\u0014\u0014\b.j\u001cR_K,lw";
        objectArray[94] = "\u0018:e\fjN\u0004|zHPZ\u00029\u001e\r4F\u0011tb\noD\u001fE \u0010>F\u0000uc\u0005a\u0013\u007f{{\u001b4]O8nDa\"";
        objectArray[95] = ",|(3]\u0005.\"#?%\f7}a'_\nP$\"?O\u001d=`hwFgl#h$_\n(i -%Z\"z{<X\u000e4!`N";
        objectArray[96] = "Ul~\nL\u0004\u000f|y\n<\u0007\u0006baSP5R =\u000f\u0002bW%p^F\u000f\u0013o8W<^PokNQ\u001a\u001a'b4\u0000Y\u001at{YD\u0013R}\u0001\b\u0007\u0013\u0001dlLM[\b\u001e";
        objectArray[97] = "n|\u0005\u0015\u0018tcy]\t{{?\u007f`\u0013\u0006$c{\r\u0007\u001a%9\u0019\n\u0004A#<t\u001e\u0018@y^s\u001dCF|3g\u0001B\u001c\u001e";
        objectArray[98] = "_&>\u0018\u0002D\u0011a{\u001f>B\u0003geCRpP#4\u001a>\u001a\u001cygVCN\n\"|$";
        objectArray[99] = "\"vH=,C7)O=N\u0014.\u007fFk\u0019Fu(\u001e<N\u00146pLw>\u0011>mO";
        objectArray[100] = "\u000b$\u001cP6~I\"\u001eUPa\u001faB^<SK%\u001a\tl\u0004\u000b$\u001cP6~I\"\u001eUP";
        objectArray[101] = "e\tW~\u000bG#B\u0014|\r,9]\u0011y\u0007@\u000b\u0001P'\\,%[\bc\u0004L-\u000bS!`";
        objectArray[102] = "H<\bUn0\u0001wSY,[\u0014`\u0017Is7&6S\u0016)dqn\u0017R()M5VI%[J=RE~kJkST\u0014";
        objectArray[103] = "m\u0017Z}>\u001e8A\u001e}x#:\u001fMpntmG\u0018/3#m\u0017Z}>\u001e8A\u001e}x";
        objectArray[104] = "OSKY\u0006mD\u0018V\u000egdO\u0004S\u000f00\u0015V\r^gc\u001f\u000f\r\u001b\u001b3\u0015P\n";
        objectArray[105] = "\u0003j{3xhOdeX\u021c\u0019\u000e8m29tJr%;C%\trv\".aC:\u007fX\u007f\"Cif5;h\u000b`\u001c;?b\u000eq `~y\u0003\u0003ea}pTy'g\u007fu2~#?;~L>w32\u0019\u000ef`&!\"^}gcCc\\d}!1rCnxX";
        objectArray[106] = ";\u001b^m5n`ZE`G<9\nA=\u0010kcZ\u001dQ{i)\r_<?#a\u0004";
        objectArray[107] = "S;\f;\u001ak\u001f5\u0012P\u00c9\u001a\r2\u0002i\u001e#\b<\u000f+";
        objectArray[108] = "y;(Q@mld/Q\":u2&\u0007uh.e~W\":m=,\u001bR?e /";
        objectArray[109] = "\rk\fs+:\u0002=\fsS4\r/\u0015q?\u0006PhO.S(Ym\u001cp)j_o\u0019\u0016*:\u0005)\u0011v\"j^ku";
        objectArray[110] = "JAX\u0016_\u0000H\\FS:\u000b\u001fR%\u0012\u0001\u0013\u0019DHVK[\u0010>\u0019KF\u001c\u0011\u0005IPAYs";
        objectArray[111] = "]o\u0006/\u0011U\u001fkDlz\u0578`mL3\u0018L\u001d9Zh\u0003>";
        objectArray[112] = "B|::,V^:%~\u0016UH\u007fA;r^K2=<)\\E\u0003\u007f&x^Z3<3'\u000b%";
        objectArray[113] = "\u0010_g\u0017\u001b9RYe\u0012}&\u0004\u001a9\u0019\u0011\u0014P^aNDCP^!\u0004\u001d=\u0017\u001e%\u0003\u001aC\u0010_g\u0017\u001b9RYe\u0012}";
        objectArray[114] = "#hZBR\u0005e#\u0019@Tn\u007f<\u001cE^\u0002M`]\u001f\u0001np,Z\u0018[\u0003d0[B9";
        objectArray[115] = "PwJn\r?_!Jnu1P3Sl\u0019\u0003\u0006v\r3OT\u0000=Qi\u0007)T+\nruiO-Qy\b=YvJ\u000b";
        objectArray[116] = "\u001c$]B\u0000i\u001cr\\Sj7Fy\u0000B=`\u001c.].VbV~\u001eC\u0012(\u001ew";
        objectArray[117] = ",}E}[o./O#jwh8$y\u0018mw6Y-\u000e6lD\u001a!\u0004kjtY4[>\u0015zA*\u000ep%9Tu[\u000f";
        objectArray[118] = "\u0010p257\u001e\u0018 iwS\u001b\u0004g7(?)S%mvn~U~+11E\u0005e,tS";
        objectArray[119] = "\f^&\rv[\u0001[~\u0011\u0015TUKC\u000bh\u000b\u0001Y.\u001ft\n[;)\u001c/\f^V=\u0000.V<Q>[(SQE\"Zr1";
        objectArray[120] = "x1wt&$oxgmE9\u007fues)\u000b/4:$Ea`kgf85v0|\u0014";
        objectArray[121] = "&T`\r|Z)\u0002`\r\u0004T&\u0010y\u000fhfw\\(V?1:Qb\u0016<\buRk\b\u0004";
        objectArray[122] = "0\u0003]\u0003\u0014\u0002eU\u0019\u0003R?g\u000bJ\u000eDh0S\u001fV\u0013?0\u0003]\u0003\u0014\u0002eU\u0019\u0003R";
        objectArray[123] = "B@%\u0012~VM\u0016%\u0012\u0006XB\u0004<\u0010jj\u001fDdH\u0006VO\u0019,H~\u0003\u0012\u0015 w";
        objectArray[124] = "#\\\u0011/\u0011{#\u0005\u0001`C\u0019\u0434gE\"\u0011{h\u001a\u00114J`";
        objectArray[125] = "sd\u0011.\u007f\u0012e{Qj\u0013\u0007vrM9DT&'\u0016UzXq%Q)*R.\"";
        objectArray[126] = "V#%tY^\u001a-;\u001f\u01fa/\u001es|v\u0004U\\u~sbV\f/8{\u0002^\\tz\u001f";
        objectArray[127] = "\u0010.\u0007\u0018\bzExC\u0018NGG&\u0010\u0015X\u0010\u0010~EJ\bG\u0010.\u0007\u0018\bzExC\u0018N";
        objectArray[128] = "z6\u0015\u000fu?80\u0017\n\u0013 nsK\u0001\u007f\u0012:7\u0011X/E>}I\u0004a8jk\u0012\u001f\u0013";
        objectArray[129] = "\nQ?\u001b_5D\u0016z\u001cc3V\u0010d@\u000f\u0001\u0005U=\u001dc?\n\n>_\u001fo\u0000U9'\tnI\fg_\u001e'Y\u0015\u0004";
        objectArray[130] = "$0\u0001vQP61X4l\u000f#6\u0002+\u0000=svSsl\u00003p_.\u0001\u0014/q\u0005L\u0006\u0017tw\u0000!\u0012\u000bu-b&\u0011Ps(\u000f2\rQ)J";
        objectArray[131] = "#u\u0004\u0003f4##\u0005\u0012\fdq>]$khuE\u0000\u001dnfj8T\u000b5}\u0018";
        objectArray[132] = "4I@\\%so\b[QW*:I[\u0007;\u0018m\u000b\u0007YoOn\rC\u001a71)MG\u001d0Ok\u000eJ\n-\"/D\u0002\u0003W,+N\u0007\u0012kwjU\n`";
        objectArray[133] = "c\u001dNY }!\u001bL\\FbwX\u0010W*P#\u001cH\u000e}\u0007b@\u0014^w{e\u001b\u0016PF";
        objectArray[134] = "p\bxV\\R'Pr\u0015&\u0005}\u0000|\u0006qR\"]'jKSe\b`\u0001D\u0005e\b";
        objectArray[135] = "\u0017\tA|0\f\u0002VF|R[\u001b\u0000O*\u0005\t@W\u0017{R[\u0003\u000fE6\"^\u000b\u0012F";
        objectArray[136] = "J/m\u001e30\u0016*i\u001a-\u000b\u0016)q\u0004(g${6]\u007f:s'q\u001fsyO|0\u0004~\u000b";
        objectArray[137] = "\u001a%w\u001eO\u001f\u001a|gQ\u001d}\u03da\u001e'\\\u0017\u0011^f\u007fPS\u001d\u001d";
        objectArray[138] = "y$\f*O\u000b!(H&\fs%tJ&U\u001f\u0017 \f|\u000fO@$D$P\u0001=pR\u007fKs}kT$@\u000e)}\u000f?2N2{T4O\u001a$ OFK\u0018%cR&CH~!6";
        objectArray[139] = "U\u0015b\u001e%fQ\u0015.\u0003q\u0007\tB#\u001c,k;\u0016gMq\u0007\u000fS$@9;T\u0012?MKd\u0010Tc\u000ew?QOn|2>RF9\u0006p8PC_\u0006%`\rV-\u0017:j\b/";
        objectArray[140] = "\u000f=\"trk\n3/6M7\r!+*!\u0005\\mt}|R\u000e$)#=\"\u000b,4 Mn\u0005!5/v>\u001e&pM";
        objectArray[141] = "=^\u0007l~\u00152\u001c\u0010mB\u000f2\u001b\u001f4.=aWOlrjc\u0002\u0003- Q3\u0019\u0004hB";
        objectArray[142] = "V\u00067@7t\u000e@\"\u0007c\u0015\u0001Z\"\u001e?BV\u0003uFh\u0015V\u0002u\u001d8~\u0010I6\u001f>";
        objectArray[143] = "\\d[~3FNe\u0002<\u000e\u0019[bX#b+\u000b\"\tz\u000eM\u000b%\u0004xm\u0003L`\u0003Dd\u0001\f#Z)p\u001d\ry8+n\u0015\u000f!\u0001.`\u0018M\u001eR94ATsF%5\u001b6tE~3\u001e[`Y\u007fi|\\c\u0002yl\u0011H\u007f\u0003#\u000e";
        objectArray[144] = "'p\\2Y**u\u0004.:.sr^$:|,dS$W8f,Z^\u0006{f\u007fC3B1.v9";
        objectArray[145] = "(q_BVn((O\r\u0004\f\u048bJ\u000bOVnc7_Y\ru";
        objectArray[146] = "ATkn^\u007fT\u000bln<(M]e8kz\u0016\n=m<(URo$L-]Ol";
        objectArray[147] = "t_m)<\u001bt\u0006}fny\u0225d=jdD)\n56b\u0004 ";
        objectArray[148] = "SSx\u0012/\u007fS\u0005y\u0003E*\u0005\u001f!\u0019)\u0018YSp~yt\u0019\t;\u0013=>Q\u0000AB~>\u0002\u0019,\u00064v\u000bc}E4%\u0012\u000e9\u000f|,hXqG)%XX'F8O";
        objectArray[149] = "_<|l\u0014\u0011_j}}~O\u0005a!l)\u0018_6x\u0000B\u001a\u0015f?m\u0006P]o";
        objectArray[150] = "-%\u007fdyja+a\u000f\u03dc\u001b!>zm0fu(!vB&n.z}?rxua\u000f\u007fi~.jr+\u007f%5\u0018v)~f(x~y%$L";
        objectArray[151] = "v#\u001b(\u0004\".e\u000eoPC!\u007f\u000ev\f\u0014v&Z(\\Cv'Yu\u000b(0l\u001aw\r";
        objectArray[152] = "\u0003/2x\u0005bXn)uw0\u0001>-( g[nsDKe\u001193)\u000f/Y0";
        objectArray[153] = "v`\u0011_Vvt.\u0000GQ\u0006\u0394QVXQx-j\u0006CV=O";
        objectArray[154] = "\u000eG8BXEBI&)\u02d34\u0004\u001efE\t\u0004\u0004HgTc\r\u000f\u0012bK\u0003O\u000fU`\u0011c";
        objectArray[155] = "As\u000b-\u001f+\u0001'\u0007$x0Q0\f2\u0014\u0002\u0005rUdEUN,\u001d2\u0014j[>\u0013lx(\u0003+\u00142\u0006hW'\u001dU";
        objectArray[156] = "cd\u0015\u000e}\u000ec2\u0014\u001f\u0017P99H\u000e@\u0007cn\u0014b+\u0005)>V\u000foOa7";
        objectArray[157] = " M\u0010$0*x\u0011\u0001:qHv\u0010\u0010\u0012m-t\u001b\u0017?k.b}Uoo4c\u0016\u001c$48!}";
        objectArray[158] = "n(\u00174Cpis\u0002=J@9w\u00045F\u0017n,Yi\u0011@n(\u00174Cpis\u0002=J";
        objectArray[159] = "<_S\u0013\u000b^1Z\u000b\u000fhOu@J\u007fT\u000f}PL\u0012\u0010E5Y6CSEf@[\u0007\u0019\ro:";
        objectArray[160] = "QfR\u00125\u0019\u001f!\u0017\u0015\t\u001f\r'\tIe-_`P\u001e8z\u0003'\u0012\u0012{FXf\t\u001f\t";
        objectArray[161] = "pNA%CZl\b^ayLzT]\"\u00146oU^2HJh\u000e\\<y\br_^#IKg\u0000\u000b\\";
        objectArray[162] = "Lu\u001a\u00146j\u0016e\u001d\u0014Fi\u001f{\u0005M*[K:^\u001a{\fN<\u0014@<a\nv\\IF0Iv\u000fP+t\u0003>\u0006*";
        objectArray[163] = "*E0<\u0005hq\u0004+1w1$E+g\u001b\u0003p\u0001q=w75BwrKltYz\u0000Ko8S1m\u000f%pZK";
        objectArray[164] = ")eKQv\u0004);Y\u001dK\u001c\" YF'.rb\u0004\u0010K\u001epeEJq\u000b(bF!w\u001c3\"[\u001a'\u00074g9";
        objectArray[165] = "W\u0002p9D)W[`v\u0016K\u04089$4D)\u001cDp\"\u001f2";
        objectArray[166] = "\u0000\"wdDv\u0000{g+\u0016\u0014\u01e9\u0019''\u0016hH(b$C$R";
        objectArray[167] = "p=H\u0017b\u0000*-O\u0017\u0012\u0003#3WN~1wp\u0007\u0013(frtFCh\u000b6>\u000eJ\u0012[<-U[o\u000f*vN)";
        objectArray[168] = "\nr\f{g\u0017Ht\u000e~\u0001\b\u001e7Rum:Js\b,9mN9Pps\u0010\u001a/\u000bk\u0001";
        objectArray[169] = "\u0017`F&[#@8Le!t\u001ahBvv#D?\u001a\u001a\\g\u001a\u007f@ \u0019v\u0006d";
        objectArray[170] = "a/2(3\u0018/!f3PO\u007f'<:\u0007\u001d$qclPQ};*n!\u0011q.c";
        objectArray[171] = "6\u0003$6N@>S\u007ft*E\"\u0014!+FwuVx}\u0016 vQ<w\u0016F0U1}S 6Q\u007f%LZtW} *]p\u000f9+T\u001d$\u00030L\u0013\u001ar\n/-\u0017\u001a>\u0017{L";
        objectArray[172] = "\u0006>s\"|_\u001a\u007f 1\rQ\u001d,x7Z\u0006Gz'[w@\u00138m;k\u0001@+";
        objectArray[173] = "vo\u0004+F\u0012d!\u0014:$\u02e7\u0019\u007f\u0001|\u0018\u001e&c\u0005x\u001c";
        objectArray[174] = "+u%c\t()'/=8'\u007f0DgJ*p>93\\qkLz?V,m|9*\ty\u0012";
        objectArray[175] = "He\\#Ve\u00168Dg6O+n\u0006a\n=H A$\r\u0001D?Rc\t8A1_!6kVe\u00068[\u007fJd\\Z";
        objectArray[176] = "]D?.*z\u0011J!E\u012a\u000bU\u00149| kWF3\"";
        objectArray[177] = " ?#'[C i\"61\u001dzb~'fJ 5 K\rHje`&I\u0002\"l";
        objectArray[178] = "|Z=~isoS%`\u0017\u0270\u001f\u0002{'+,|L<b,\u0010\"A$~emvW\u007fe\u0017scHzn+(\"Sw\u001c";
        objectArray[179] = "\u001b{\f0\u000f(Wu\u0012[\u01c1YIn\u0010gFe\u0012/\u000bj4h\u0017)WgW&PlP[\b<Vl\t`X'Q)kfF;H`\u00162P`S\u0012\u0001&\u000edH\u007f\u0015:\u000f>*";
        objectArray[180] = "\u00159BK\u001ee[2K\u0017ff\n,L2\u0000x\u00171E\u0017ffT+F\u001d\u0005t\bi\u0011s\u0018p\u0005hT\u000fV{\f4,";
        objectArray[181] = "zcAF9G?`\u0014\n#v&2\rZ/\u001a\u0014fK\u0002pHCfOH1\u0018%$\u001cSpGC";
        objectArray[182] = "rIQi,0p\u0014\u001daQhf\nJa<Rg\tWi<\tp\u0017\\pix0\u001bI9Q{`\u0005Jnnnr\u000b\u0014\u0002#iq\u0013A=6{\u007fM-m1`9K\u0014h?m{t";
        objectArray[183] = "}tXi\"M?p\u001a*I\u045b@v\u0012u+T=\"\u0004.0&y!\n*-H|*](2&";
        objectArray[184] = ".%=dZJs?d|b\u0015 Dj{\u0002L1}=#\b\u000f";
        objectArray[185] = "%j\" '\u001c~+9-UE+j9{9w\u007f.c,U\u001c}g3f8X7/:\u001ci\u001b7|#q-Q\u007fuY nQ,l4d$\u0019%\u0016e'$J<{!mlCF";
        objectArray[186] = "FNS;\u001d\u0014\n@MP\u0255e\u0010XO)\u001c\t\f\u001ePm";
        Object[] objectArray2 = objectArray;
        objectArray[187] = "Ys`O|8\f%$O:\u0005\u0005wfF'i7$ \u0018\u007f8`#\"^:e\u001edbZ=b`";
    }

    private static Class calcClass_1019(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockPosUtil2.calcInt_1427(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockPosUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3057(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3058(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3059(long l, long l2) {
        int n = BlockPosUtil2.calcInt_1427(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockPosUtil2.calcClass_1019(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockPosUtil2.calcClass_1019(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockPosUtil2.calcField_3057(clazz3, string2, clazz2)) != null) {
                    BlockPosUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockPosUtil2.calcField_3058(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockPosUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockPosUtil2.calcClass_1019(672647282662365L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3057(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3058(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3059(long l, long l2) {
        int n = BlockPosUtil2.calcInt_1427(l, l2);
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
                clazz3 = BlockPosUtil2.calcClass_1019(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockPosUtil2.calcClass_1019(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockPosUtil2.calcMethod_3057(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockPosUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockPosUtil2.calcClass_1019(672647282662365L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockPosUtil2.calcMethod_3058(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockPosUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockPosUtil2.calcClass_1019(672647282662365L, 0L);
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

    private static MethodHandle calcMethodHandle_1019(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a4' || c == '\u00e2' || c == '\u00ee' || c == '\u00d1') {
                field = BlockPosUtil2.calcField_3059(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ee' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockPosUtil2.calcMethod_3059(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1433(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockPosUtil2.calcMethodHandle_1019(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1637(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ CallSite plainSite_216_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(JJ)I", null));
    }

    private static /* synthetic */ int plainSite_216(long l, long l2) {
        return BlockHitResultUtil.getInt_99();
    }

    private static /* synthetic */ CallSite plainSite_217_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ double plainSite_217(Object object, long l, long l2) {
        return ((Vec3)object).x;
    }

    private static /* synthetic */ CallSite plainSite_218_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DDJJ)I", null));
    }

    private static /* synthetic */ int plainSite_218(double d, double d2, long l, long l2) {
        return Double.compare(d, d2);
    }

    private static /* synthetic */ CallSite plainSite_219_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ double plainSite_219(Object object, long l, long l2) {
        return ((Vec3)object).y;
    }

    private static /* synthetic */ CallSite plainSite_220_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DDJJ)I", null));
    }

    private static /* synthetic */ int plainSite_220(double d, double d2, long l, long l2) {
        return Double.compare(d, d2);
    }

    private static /* synthetic */ CallSite plainSite_221_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ double plainSite_221(Object object, long l, long l2) {
        return ((Vec3)object).z;
    }

    private static /* synthetic */ CallSite plainSite_222_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DDJJ)I", null));
    }

    private static /* synthetic */ int plainSite_222(double d, double d2, long l, long l2) {
        return Double.compare(d, d2);
    }

    private static /* synthetic */ CallSite plainSite_223_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ double plainSite_223(Object object, long l, long l2) {
        return ((Vec3)object).x;
    }

    private static /* synthetic */ CallSite plainSite_224_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ double plainSite_224(Object object, long l, long l2) {
        return ((Vec3)object).y;
    }

    private static /* synthetic */ CallSite plainSite_225_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ double plainSite_225(Object object, long l, long l2) {
        return ((Vec3)object).z;
    }

    private static /* synthetic */ CallSite plainSite_226_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ double plainSite_226(Object object, long l, long l2) {
        return ((Vec3)object).x;
    }

    private static /* synthetic */ CallSite plainSite_227_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ double plainSite_227(Object object, long l, long l2) {
        return ((Vec3)object).y;
    }

    private static /* synthetic */ CallSite plainSite_228_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ double plainSite_228(Object object, long l, long l2) {
        return ((Vec3)object).z;
    }

    private static /* synthetic */ CallSite plainSite_229_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DJJ)I", null));
    }

    private static /* synthetic */ int plainSite_229(double d, long l, long l2) {
        return Mth.method_15357((double)d);
    }

    private static /* synthetic */ CallSite plainSite_230_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DJJ)I", null));
    }

    private static /* synthetic */ int plainSite_230(double d, long l, long l2) {
        return Mth.method_15357((double)d);
    }

    private static /* synthetic */ CallSite plainSite_231_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DJJ)I", null));
    }

    private static /* synthetic */ int plainSite_231(double d, long l, long l2) {
        return Mth.method_15357((double)d);
    }

    private static /* synthetic */ CallSite plainSite_232_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lnet/minecraft/HitResult$Type;", null));
    }

    private static /* synthetic */ HitResult.class_240 plainSite_232(Object object, long l, long l2) {
        return ((BlockHitResult)object).method_17783();
    }

    private static /* synthetic */ CallSite plainSite_233_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/HitResult$Type;", null));
    }

    private static /* synthetic */ HitResult.class_240 plainSite_233(long l, long l2) {
        return HitResult.class_240.MISS;
    }

    private static /* synthetic */ CallSite plainSite_234_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DJJ)I", null));
    }

    private static /* synthetic */ int plainSite_234(double d, long l, long l2) {
        return Mth.method_17822((double)d);
    }

    private static /* synthetic */ CallSite plainSite_235_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DJJ)I", null));
    }

    private static /* synthetic */ int plainSite_235(double d, long l, long l2) {
        return Mth.method_17822((double)d);
    }

    private static /* synthetic */ CallSite plainSite_236_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DJJ)I", null));
    }

    private static /* synthetic */ int plainSite_236(double d, long l, long l2) {
        return Mth.method_17822((double)d);
    }

    private static /* synthetic */ CallSite plainSite_237_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_237(double d, long l, long l2) {
        return Mth.method_15385((double)d);
    }

    private static /* synthetic */ CallSite plainSite_238_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_238(double d, long l, long l2) {
        return Mth.method_15385((double)d);
    }

    private static /* synthetic */ CallSite plainSite_239_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_239(double d, long l, long l2) {
        return Mth.method_15385((double)d);
    }

    private static /* synthetic */ CallSite plainSite_240_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_240(double d, long l, long l2) {
        return Mth.method_15385((double)d);
    }

    private static /* synthetic */ CallSite plainSite_241_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_241(double d, long l, long l2) {
        return Mth.method_15385((double)d);
    }

    private static /* synthetic */ CallSite plainSite_242_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_242(double d, long l, long l2) {
        return Mth.method_15385((double)d);
    }

    private static /* synthetic */ CallSite plainSite_243_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lnet/minecraft/HitResult$Type;", null));
    }

    private static /* synthetic */ HitResult.class_240 plainSite_243(Object object, long l, long l2) {
        return ((BlockHitResult)object).method_17783();
    }

    private static /* synthetic */ CallSite plainSite_244_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/HitResult$Type;", null));
    }

    private static /* synthetic */ HitResult.class_240 plainSite_244(long l, long l2) {
        return HitResult.class_240.MISS;
    }

    private static /* synthetic */ CallSite plainSite_245_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/Block;", null));
    }

    private static /* synthetic */ Block plainSite_245(long l, long l2) {
        return net.minecraft.world.level.block.Blocks.VOID_AIR;
    }

    private static /* synthetic */ int plainSite_246(int n, long l) {
        CallSite callSite = siteCS_246;
        if (callSite == null) {
            callSite = siteCS_246 = BlockPosUtil2.calcCallSite_1636(MethodHandles.lookup(), "n", MethodType.fromMethodDescriptorString("(IJ)I", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ CallSite plainSite_247_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00e2", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lnet/minecraft/Level;JJ)V", null));
    }

    private static /* synthetic */ void plainSite_247(Object object, Level class_19372, long l, long l2) {
        ((CipherUtil)object).Level = class_19372;
    }

    private static /* synthetic */ CallSite plainSite_248_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00e2", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lnet/minecraft/ChunkAccess;JJ)V", null));
    }

    private static /* synthetic */ void plainSite_248(Object object, ChunkAccess class_27912, long l, long l2) {
        ((CipherUtil)object).ChunkAccess = class_27912;
    }

    private static /* synthetic */ CallSite plainSite_249_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00e2", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lnet/minecraft/LevelChunkSection;JJ)V", null));
    }

    private static /* synthetic */ void plainSite_249(Object object, LevelChunkSection class_28262, long l, long l2) {
        ((CipherUtil)object).LevelChunkSection = class_28262;
    }

    private static /* synthetic */ CallSite plainSite_250_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00e2", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;IJJ)V", null));
    }

    private static /* synthetic */ void plainSite_250(Object object, int n, long l, long l2) {
        ((CipherUtil)object).intValue_1 = n;
    }

    private static /* synthetic */ CallSite plainSite_251_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00e2", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;IJJ)V", null));
    }

    private static /* synthetic */ void plainSite_251(Object object, int n, long l, long l2) {
        ((CipherUtil)object).intValue_2 = n;
    }

    private static /* synthetic */ CallSite plainSite_252_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00e2", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;IJJ)V", null));
    }

    private static /* synthetic */ void plainSite_252(Object object, int n, long l, long l2) {
        ((CipherUtil)object).intValue = n;
    }

    private static /* synthetic */ int plainSite_253(int n, long l) {
        CallSite callSite = siteCS_253;
        if (callSite == null) {
            callSite = siteCS_253 = BlockPosUtil2.calcCallSite_1636(MethodHandles.lookup(), "n", MethodType.fromMethodDescriptorString("(IJ)I", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ CallSite plainSite_254_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00e2", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;IJJ)V", null));
    }

    private static /* synthetic */ void plainSite_254(Object object, int n, long l, long l2) {
        ((CipherUtil)object).intValue = n;
    }

    private static /* synthetic */ CallSite plainSite_255_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00e2", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;IJJ)V", null));
    }

    private static /* synthetic */ void plainSite_255(Object object, int n, long l, long l2) {
        ((CipherUtil)object).intValue_2 = n;
    }

    private static /* synthetic */ CallSite plainSite_256_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00e2", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lnet/minecraft/ChunkAccess;JJ)V", null));
    }

    private static /* synthetic */ void plainSite_256(Object object, ChunkAccess class_27912, long l, long l2) {
        ((CipherUtil)object).ChunkAccess = class_27912;
    }

    private static /* synthetic */ CallSite plainSite_257_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00e2", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;IJJ)V", null));
    }

    private static /* synthetic */ void plainSite_257(Object object, int n, long l, long l2) {
        ((CipherUtil)object).intValue_1 = n;
    }

    private static /* synthetic */ CallSite plainSite_258_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/Block;", null));
    }

    private static /* synthetic */ Block plainSite_258(long l, long l2) {
        return net.minecraft.world.level.block.Blocks.AIR;
    }

    private static /* synthetic */ CallSite plainSite_259_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00e2", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lnet/minecraft/LevelChunkSection;JJ)V", null));
    }

    private static /* synthetic */ void plainSite_259(Object object, LevelChunkSection class_28262, long l, long l2) {
        ((CipherUtil)object).LevelChunkSection = class_28262;
    }

    private static /* synthetic */ CallSite plainSite_260_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00e2", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lnet/minecraft/LevelChunkSection;JJ)V", null));
    }

    private static /* synthetic */ void plainSite_260(Object object, LevelChunkSection class_28262, long l, long l2) {
        ((CipherUtil)object).LevelChunkSection = class_28262;
    }

    private static /* synthetic */ CallSite plainSite_261_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00e2", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;IJJ)V", null));
    }

    private static /* synthetic */ void plainSite_261(Object object, int n, long l, long l2) {
        ((CipherUtil)object).intValue_1 = n;
    }

    private static /* synthetic */ CallSite plainSite_262_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/Block;", null));
    }

    private static /* synthetic */ Block plainSite_262(long l, long l2) {
        return net.minecraft.world.level.block.Blocks.AIR;
    }

    private static /* synthetic */ int plainSite_263(int n, long l) {
        CallSite callSite = siteCS_263;
        if (callSite == null) {
            callSite = siteCS_263 = BlockPosUtil2.calcCallSite_1636(MethodHandles.lookup(), "n", MethodType.fromMethodDescriptorString("(IJ)I", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ int plainSite_264(int n, long l) {
        CallSite callSite = siteCS_264;
        if (callSite == null) {
            callSite = siteCS_264 = BlockPosUtil2.calcCallSite_1636(MethodHandles.lookup(), "n", MethodType.fromMethodDescriptorString("(IJ)I", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ int plainSite_265(int n, long l) {
        CallSite callSite = siteCS_265;
        if (callSite == null) {
            callSite = siteCS_265 = BlockPosUtil2.calcCallSite_1636(MethodHandles.lookup(), "n", MethodType.fromMethodDescriptorString("(IJ)I", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ CallSite plainSite_266_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(JJ)I", null));
    }

    private static /* synthetic */ int plainSite_266(long l, long l2) {
        return BlockHitResultUtil.getInt_99();
    }

    private static /* synthetic */ CallSite plainSite_267_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Z", null));
    }

    private static /* synthetic */ boolean plainSite_267(Object object, long l, long l2) {
        return ((BlockBehaviour.class_4971)object).method_26215();
    }

    private static /* synthetic */ CallSite plainSite_268_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Z", null));
    }

    private static /* synthetic */ boolean plainSite_268(Object object, long l, long l2) {
        return ((VoxelShape)object).method_1110();
    }

    private static /* synthetic */ CallSite plainSite_269_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(JJ)I", null));
    }

    private static /* synthetic */ int plainSite_269(long l, long l2) {
        return BlockHitResultUtil.getInt_99();
    }

    private static /* synthetic */ CallSite plainSite_270_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_271_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_272_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_274_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Z", null));
    }

    private static /* synthetic */ boolean plainSite_274(Object object, long l, long l2) {
        return ((BlockBehaviour.class_4971)object).method_26215();
    }

    private static /* synthetic */ CallSite plainSite_275_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lnet/minecraft/BlockPos;", null));
    }

    private static /* synthetic */ BlockPos plainSite_275(Object object, long l, long l2) {
        return ((BlockPos)object).method_10084();
    }

    private static /* synthetic */ CallSite plainSite_276_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/Direction;", null));
    }

    private static /* synthetic */ Direction plainSite_276(long l, long l2) {
        return Direction.NORTH;
    }

    private static /* synthetic */ CallSite plainSite_277_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/Direction;", null));
    }

    private static /* synthetic */ Direction plainSite_277(long l, long l2) {
        return Direction.SOUTH;
    }

    private static /* synthetic */ CallSite plainSite_278_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/Direction;", null));
    }

    private static /* synthetic */ Direction plainSite_278(long l, long l2) {
        return Direction.WEST;
    }

    private static /* synthetic */ CallSite plainSite_279_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/Direction;", null));
    }

    private static /* synthetic */ Direction plainSite_279(long l, long l2) {
        return Direction.EAST;
    }

    private static /* synthetic */ CallSite plainSite_280_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/Direction;", null));
    }

    private static /* synthetic */ Direction plainSite_280(long l, long l2) {
        return Direction.NORTH;
    }

    private static /* synthetic */ CallSite plainSite_281_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/Direction;", null));
    }

    private static /* synthetic */ Direction plainSite_281(long l, long l2) {
        return Direction.SOUTH;
    }

    private static /* synthetic */ CallSite plainSite_282_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/Direction;", null));
    }

    private static /* synthetic */ Direction plainSite_282(long l, long l2) {
        return Direction.WEST;
    }

    private static /* synthetic */ CallSite plainSite_283_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/Direction;", null));
    }

    private static /* synthetic */ Direction plainSite_283(long l, long l2) {
        return Direction.EAST;
    }

    private static /* synthetic */ CallSite plainSite_284_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(JJ)Z", null));
    }

    private static /* synthetic */ boolean plainSite_284(long l, long l2) {
        return Setting.isEnabled_2550();
    }

    private static /* synthetic */ CallSite plainSite_285_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(JJ)I", null));
    }

    private static /* synthetic */ int plainSite_285(long l, long l2) {
        return BlockHitResultUtil.getInt_99();
    }

    private static /* synthetic */ CallSite plainSite_286_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Z", null));
    }

    private static /* synthetic */ boolean plainSite_286(Object object, long l, long l2) {
        return ((Player)object).method_68878();
    }

    private static /* synthetic */ CallSite plainSite_287_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Z", null));
    }

    private static /* synthetic */ boolean plainSite_287(Object object, Object object2, long l, long l2) {
        return ((Warden)object).method_5659((Explosion)object2);
    }

    private static /* synthetic */ CallSite plainSite_288_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ double plainSite_288(Object object, Object object2, long l, long l2) {
        return ((Vec3)object).method_1025((Vec3)object2);
    }

    private static /* synthetic */ CallSite plainSite_289_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ double plainSite_289(Object object, Object object2, long l, long l2) {
        return ((Vec3)object).method_1025((Vec3)object2);
    }

    private static /* synthetic */ CallSite plainSite_290_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_290(double d, long l, long l2) {
        return Math.sqrt(d);
    }

    private static /* synthetic */ CallSite plainSite_291_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Z", null));
    }

    private static /* synthetic */ boolean plainSite_291(Object object, long l, long l2) {
        return ((DamageSource)object).method_5514();
    }

    private static /* synthetic */ CallSite plainSite_292_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lnet/minecraft/Difficulty;", null));
    }

    private static /* synthetic */ Difficulty plainSite_292(Object object, long l, long l2) {
        return ((LevelAccessor)object).method_8407();
    }

    private static /* synthetic */ CallSite plainSite_293_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)I", null));
    }

    private static /* synthetic */ int plainSite_293(Object object, long l, long l2) {
        return ((Enum)object).ordinal();
    }

    private static /* synthetic */ CallSite plainSite_294_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(FFJJ)F", null));
    }

    private static /* synthetic */ float plainSite_294(float f, float f2, long l, long l2) {
        return Math.min(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_295_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/TagKey;", null));
    }

    private static /* synthetic */ TagKey plainSite_295(long l, long l2) {
        return DamageTypeTags.BYPASSES_ARMOR;
    }

    private static /* synthetic */ CallSite plainSite_296_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Z", null));
    }

    private static /* synthetic */ boolean plainSite_296(Object object, Object object2, long l, long l2) {
        return ((DamageSource)object).method_48789((TagKey)object2);
    }

    private static /* synthetic */ CallSite plainSite_297_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)I", null));
    }

    private static /* synthetic */ int plainSite_297(Object object, long l, long l2) {
        return ((LivingEntity)object).method_6096();
    }

    private static /* synthetic */ CallSite plainSite_298_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/Holder;", null));
    }

    private static /* synthetic */ Holder plainSite_298(long l, long l2) {
        return Attributes.ARMOR_TOUGHNESS;
    }

    private static /* synthetic */ CallSite plainSite_299_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ double plainSite_299(Object object, Object object2, long l, long l2) {
        return ((LivingEntity)object).method_45325((Holder)object2);
    }

    private static /* synthetic */ CallSite plainSite_300_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;FLjava/lang/Object;FFJJ)F", null));
    }

    private static /* synthetic */ float plainSite_300(Object object, float f, Object object2, float f2, float f3, long l, long l2) {
        return CombatRules.method_5496((LivingEntity)((LivingEntity)object), (float)f, (DamageSource)((DamageSource)object2), (float)f2, (float)f3);
    }

    private static /* synthetic */ CallSite plainSite_301_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/TagKey;", null));
    }

    private static /* synthetic */ TagKey plainSite_301(long l, long l2) {
        return DamageTypeTags.BYPASSES_EFFECTS;
    }

    private static /* synthetic */ CallSite plainSite_302_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Z", null));
    }

    private static /* synthetic */ boolean plainSite_302(Object object, Object object2, long l, long l2) {
        return ((DamageSource)object).method_48789((TagKey)object2);
    }

    private static /* synthetic */ CallSite plainSite_303_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/Holder;", null));
    }

    private static /* synthetic */ Holder plainSite_303(long l, long l2) {
        return MobEffects.RESISTANCE;
    }

    private static /* synthetic */ CallSite plainSite_304_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Z", null));
    }

    private static /* synthetic */ boolean plainSite_304(Object object, Object object2, long l, long l2) {
        return ((LivingEntity)object).method_6059((Holder)object2);
    }

    private static /* synthetic */ CallSite plainSite_305_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/TagKey;", null));
    }

    private static /* synthetic */ TagKey plainSite_305(long l, long l2) {
        return DamageTypeTags.BYPASSES_RESISTANCE;
    }

    private static /* synthetic */ CallSite plainSite_306_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Z", null));
    }

    private static /* synthetic */ boolean plainSite_306(Object object, Object object2, long l, long l2) {
        return ((DamageSource)object).method_48789((TagKey)object2);
    }

    private static /* synthetic */ int plainSite_307(int n, long l) {
        CallSite callSite = siteCS_307;
        if (callSite == null) {
            callSite = siteCS_307 = BlockPosUtil2.calcCallSite_1636(MethodHandles.lookup(), "n", MethodType.fromMethodDescriptorString("(IJ)I", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ CallSite plainSite_308_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/Holder;", null));
    }

    private static /* synthetic */ Holder plainSite_308(long l, long l2) {
        return MobEffects.RESISTANCE;
    }

    private static /* synthetic */ CallSite plainSite_309_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)I", null));
    }

    private static /* synthetic */ int plainSite_309(Object object, long l, long l2) {
        return ((MobEffectInstance)object).method_5578();
    }

    private static /* synthetic */ CallSite plainSite_310_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(FFJJ)F", null));
    }

    private static /* synthetic */ float plainSite_310(float f, float f2, long l, long l2) {
        return Math.max(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_311_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lnet/minecraft/TagKey;", null));
    }

    private static /* synthetic */ TagKey plainSite_311(long l, long l2) {
        return DamageTypeTags.BYPASSES_ENCHANTMENTS;
    }

    private static /* synthetic */ CallSite plainSite_312_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Z", null));
    }

    private static /* synthetic */ boolean plainSite_312(Object object, Object object2, long l, long l2) {
        return ((DamageSource)object).method_48789((TagKey)object2);
    }

    private static /* synthetic */ CallSite plainSite_313_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)F", null));
    }

    private static /* synthetic */ float plainSite_313(Object object, Object object2, long l, long l2) {
        return LootParamsUtil.calcFloat_19((LivingEntity)object, (DamageSource)object2);
    }

    private static /* synthetic */ CallSite plainSite_314_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(FFJJ)F", null));
    }

    private static /* synthetic */ float plainSite_314(float f, float f2, long l, long l2) {
        return CombatRules.method_5497((float)f, (float)f2);
    }

    private static /* synthetic */ CallSite plainSite_315_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(FFJJ)F", null));
    }

    private static /* synthetic */ float plainSite_315(float f, float f2, long l, long l2) {
        return Math.max(f, f2);
    }

    private static /* synthetic */ CallSite plainSite_316_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(JJ)I", null));
    }

    private static /* synthetic */ int plainSite_316(long l, long l2) {
        return BlockHitResultUtil.getInt_99();
    }

    private static /* synthetic */ CallSite plainSite_317_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_318_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_319_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_320_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;DDDJJ)Lnet/minecraft/AABB;", null));
    }

    private static /* synthetic */ AABB plainSite_320(Object object, double d, double d2, double d3, long l, long l2) {
        return ((AABB)object).method_989(d, d2, d3);
    }

    private static /* synthetic */ CallSite plainSite_321_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_322_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_323_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_324_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_325_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_326_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_327_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)I", null));
    }

    private static /* synthetic */ int plainSite_327(Object object, long l, long l2) {
        return ((AABB)object).hashCode();
    }

    private static /* synthetic */ CallSite plainSite_328_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;", null));
    }

    private static /* synthetic */ CallSite plainSite_329_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;IJJ)Ljava/lang/Object;", null));
    }

    private static /* synthetic */ Object plainSite_329(Object object, int n, long l, long l2) {
        return ((Int2ObjectFunction)object).get(n);
    }

    private static /* synthetic */ CallSite plainSite_330_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_330(double d, long l, long l2) {
        return Math.floor(d);
    }

    private static /* synthetic */ CallSite plainSite_331_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(DJJ)D", null));
    }

    private static /* synthetic */ double plainSite_331(double d, long l, long l2) {
        return Math.floor(d);
    }

    private static /* synthetic */ CallSite plainSite_332_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_333_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_334_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_335_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_336_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_337_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00a4", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)D", null));
    }

    private static /* synthetic */ CallSite plainSite_338_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;DJJ)Z", null));
    }

    private static /* synthetic */ boolean plainSite_338(Object object, double d, long l, long l2) {
        return ((DoubleList)object).add(d);
    }

    private static /* synthetic */ CallSite plainSite_339_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;DJJ)Z", null));
    }

    private static /* synthetic */ boolean plainSite_339(Object object, double d, long l, long l2) {
        return ((DoubleList)object).add(d);
    }

    private static /* synthetic */ CallSite plainSite_340_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;DJJ)Z", null));
    }

    private static /* synthetic */ boolean plainSite_340(Object object, double d, long l, long l2) {
        return ((DoubleList)object).add(d);
    }

    private static /* synthetic */ CallSite plainSite_341_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00ee", MethodType.fromMethodDescriptorString("(JJ)Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;", null));
    }

    private static /* synthetic */ CallSite plainSite_342_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/Object;", null));
    }

    private static /* synthetic */ Object plainSite_342(Object object, int n, Object object2, long l, long l2) {
        return ((Int2ObjectFunction)object).put(n, object2);
    }

    private static /* synthetic */ CallSite plainSite_343_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d3", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;DJJ)Lnet/minecraft/Vec3;", null));
    }

    private static /* synthetic */ Vec3 plainSite_343(Object object, double d, long l, long l2) {
        return Vec3.method_26410((Vec3i)((Vec3i)object), (double)d);
    }

    private static /* synthetic */ CallSite plainSite_344_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJJ)Ljava/lang/Object;", null));
    }

    private static /* synthetic */ Object plainSite_344(Object object, long l, long l2, long l3) {
        return ((Long2ObjectFunction)object).remove(l);
    }

    private static /* synthetic */ CallSite plainSite_345_init() {
        return BlockPosUtil2.calcCallSite_1637(MethodHandles.lookup(), "\u00d0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JLjava/lang/Object;JJ)Ljava/lang/Object;", null));
    }

    private static /* synthetic */ Object plainSite_345(Object object, long l, Object object2, long l2, long l3) {
        return ((Long2ObjectFunction)object).put(l, object2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockPosUtil2.class, "calcInt_1426", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BlockPosUtil2.class, "calcObject_1433", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

