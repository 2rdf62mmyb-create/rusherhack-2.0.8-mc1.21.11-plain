/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.BlockPosUtil2;
import org.rusherhack.client.HolderUtil;
import org.rusherhack.client.Vec3Util;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.AutoMineMode;
import org.rusherhack.client.impl.AutoTool;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.NullSetting;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ClipContextUtil
extends ToggleableModule {
    private Entity Entity;
    private final BooleanSetting booleanSetting;
    private final EnumSetting<AutoMineMode> enumSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private BlockPos BlockPos;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final NullSetting nullSetting;
    private final BooleanSetting booleanSetting_6;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_871;
    private static /* synthetic */ CallSite siteCS_874;

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_1) {
        block50: {
            block51: {
                block47: {
                    block48: {
                        block49: {
                            var2_3 = ClipContextUtil.longValue ^ 67606143969971L;
                            var4_4 = AutoEat.getInt_74();
                            var5_5 = this;
                            v0 = AutoEat.autoEat.isEnabled_1231();
                            if (var4_4 != 0) {
                                if (v0 != 0) {
                                    Globals.Minecraft.gameMode.method_2925();
                                    return;
                                }
                                v0 = ((AutoMineMode)var5_5.enumSetting.getValue()).ordinal();
                            }
                            block0 : switch (v0 ? 1 : 0) {
                                case 0: {
                                    if (((Boolean)var5_5.booleanSetting.getValue()).booleanValue()) {
                                        var18_6 = Globals.Minecraft;
                                        var21_7 = var18_6.player;
                                        this = ((Entity)var21_7).method_33571();
                                        var24_8 = Globals.Minecraft;
                                        var27_9 = Globals.Minecraft;
                                        var30_10 = var27_9.player;
                                        var33_11 = Globals.Minecraft;
                                        var36_12 = var33_11.player;
                                        var9_13 = this.method_1019(((IMixinEntity)var24_8.player).invokeCalculateViewVector(((Entity)var30_10).method_36455(), ((Entity)var36_12).method_36454()).method_1021(PlayerUtils.getBlockReach()));
                                        var39_15 = Globals.Minecraft;
                                        var7_16 = new ClipContext((Vec3)this, var9_13, ClipContext.class_3960.OUTLINE, ClipContext.class_242.NONE, (Entity)var39_15.player);
                                        var1_1 = BlockHitResultUtil.calcclass_3965_14(var7_16);
                                        v1 /* !! */  = var1_1;
                                    } else {
                                        var1_1 = Globals.Minecraft.hitResult;
                                        v1 /* !! */  = var1_1;
                                    }
                                    if (!(v1 /* !! */  instanceof BlockHitResult)) ** GOTO lbl47
                                    this = (BlockHitResult)var1_1;
                                    v2 /* !! */  = this.method_17783();
                                    if (var4_4 == 0) ** GOTO lbl35
                                    if (v2 /* !! */  != HitResult.class_240.BLOCK) ** GOTO lbl47
                                    v2 /* !! */  = var5_5.booleanSetting_2.getValue();
lbl35:
                                    // 2 sources

                                    v3 = (Boolean)v2 /* !! */ ;
                                    if (var4_4 == 0) return;
                                    if (!v3) ** GOTO lbl41
                                    v4 = Globals.Minecraft;
                                    if (var4_4 == 0) ** GOTO lbl48
                                    if (!v4.method_1569()) ** GOTO lbl47
lbl41:
                                    // 2 sources

                                    v3 = Globals.Minecraft.gameMode.method_2902(this.method_17777(), this.method_17780());
                                    var42_18 = Globals.Minecraft;
                                    var46_19 = InteractionHand.MAIN_HAND;
                                    var45_20 = var42_18.player;
                                    var45_20.method_6104(var46_19);
                                    return;
lbl47:
                                    // 3 sources

                                    v4 = Globals.Minecraft;
lbl48:
                                    // 2 sources

                                    v4.gameMode.method_2925();
                                    return;
                                }
                                case 1: {
                                    var1_2 = InventoryUtils.findItemHotbar((Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, isPickaxe(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/ItemStack;)Z)());
                                    v5 = var5_5;
                                    if (var4_4 == 0) ** GOTO lbl72
                                    if (!((Boolean)v5.booleanSetting_4.getValue()).booleanValue()) ** GOTO lbl71
                                    v6 = var1_2;
                                    v7 = -1;
                                    if (var4_4 == 0) ** GOTO lbl64
                                    if (v6 == v7) return;
                                    v6 = var1_2;
                                    if (var4_4 == 0) ** GOTO lbl68
                                    v7 = InventoryUtils.getSelectedHotbarSlot();
lbl64:
                                    // 2 sources

                                    if (v6 == v7) ** GOTO lbl71
                                    v5 = var5_5;
                                    if (var4_4 == 0) ** GOTO lbl72
                                    v6 = (int)((Boolean)v5.booleanSetting_6.getValue()).booleanValue();
lbl68:
                                    // 2 sources

                                    if (v6 == 0) {
                                        return;
                                    }
lbl71:
                                    // 4 sources

                                    v5 = var5_5;
lbl72:
                                    // 3 sources

                                    if (v5.BlockPos != null) {
                                        var93_21 = Globals.Minecraft;
                                        var96_23 = var93_21.level;
                                        var97_22 = var5_5.BlockPos;
                                        if (((LevelReader)var96_23).method_22347(var97_22)) {
                                            var5_5.BlockPos = null;
                                        }
                                    }
                                    this = null;
                                    var9_14 = null;
                                    var7_17 = PlayerUtils.getBlockReach();
                                    var49_24 = Globals.Minecraft;
                                    var53_25 = (Predicate<Entity>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, calcBool_43(net.minecraft.world.entity.Entity ), (Lnet/minecraft/Entity;)Z)((NullSetting)var5_5.nullSetting);
                                    var52_26 = var49_24.player;
                                    var6_27 = WorldUtils.getEntitiesSorted((Entity)var52_26, var53_25).iterator();
lbl88:
                                    // 2 sources

                                    block4: while (true) {
                                        v8 = var6_27;
                                        block5: while (true) {
                                            v9 = v8.hasNext();
lbl92:
                                            // 2 sources

                                            while (v9) {
                                                var10_28 = var6_27.next();
                                                if (var4_4 == 0) break block47;
                                                var56_36 = Globals.Minecraft;
                                                v10 = var56_36.player;
                                                if (var4_4 != 0) {
                                                    var59_37 = v10;
                                                    var60_38 = var10_28;
                                                    if (((Entity)var59_37).method_5739(var60_38) > 7.0f) {
                                                        v11 = this;
                                                        break block48;
                                                    }
                                                    v10 = var10_28;
                                                }
                                                var63_39 = v10;
                                                var11_29 = ((Entity)var63_39).method_24515();
                                                var100_52 = Globals.Minecraft;
                                                var104_54 = var11_29;
                                                var103_53 = var100_52.level;
                                                var12_30 = ((Level)var103_53).method_8320((BlockPos)var104_54);
                                                var107_55 = Globals.Minecraft;
                                                var68_42 = var11_29;
                                                var67_41 = var107_55.level;
                                                var66_40 = var12_30;
                                                cfr_temp_0 = ((BlockBehaviour.class_4971)var66_40).method_26214((BlockGetter)var67_41, (BlockPos)var68_42) - -1.0f;
                                                v12 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                if (var4_4 != 0) {
                                                    if (v12 == false) {
                                                        var110_56 = Globals.Minecraft;
                                                        var73_45 = var11_29;
                                                        var72_44 = var110_56.level;
                                                        var71_43 = var12_30;
                                                        v12 = (float)((BlockBehaviour.class_4971)var71_43).method_26220((BlockGetter)var72_44, (BlockPos)var73_45).method_1110();
                                                        if (var4_4 != 0) {
                                                            if (v12 == false) continue block4;
                                                        }
                                                    } else {
                                                        v12 = (float)var5_5.calcBool_91((BlockPos)var11_29);
                                                    }
                                                }
                                                if (v12 != false) break block0;
                                                v8 = var6_27;
                                                continue block5;
                                            }
                                            break block49;
                                            break;
                                        }
                                        break;
                                    }
                                }
                                default: {
                                    return;
                                }
                            }
                            var11_29 = ClipContextUtil.plainSite_871(var11_29, (boolean)(3 & 5), -3507174848374170760L, var2_3);
                            var12_31 = var11_29.length;
                            v13 = 3 >> 2;
                            while (true) {
                                if (v13 < var12_31) ** break;
                                ** continue;
                                var14_33 = var11_29[var13_32];
                                var113_57 = Globals.Minecraft;
                                var117_59 = var14_33;
                                var116_58 = var113_57.level;
                                var76_46 = var15_34 = ((Level)var116_58).method_8320(var117_59);
                                v9 = ((BlockBehaviour.class_4971)var76_46).method_26215();
                                if (var4_4 == 0 || var4_4 == 0) ** GOTO lbl92
                                if (var4_4 == 0) continue;
                                if (!v9) {
                                    var120_60 = Globals.Minecraft;
                                    var79_47 = var15_34;
                                    var80_48 = var120_60.level;
                                    var81_49 = var14_33;
                                    if (((BlockBehaviour.class_4971)var79_47).method_26214((BlockGetter)var80_48, var81_49) != -1.0f || var4_4 == 0) {
                                        var126_64 = PlayerUtils.getBlockReach();
                                        var125_63 = (Boolean)var5_5.booleanSetting_5.getValue();
                                        var123_61 = var14_33;
                                        var124_62 = (Boolean)var5_5.booleanSetting_1.getValue();
                                        var15_34 = HolderUtil.calcclass_3965_7(var123_61, var124_62, var125_63, var126_64);
                                        if (var15_34 != null || var4_4 == 0) {
                                            var16_35 = Vec3Util.calcFloat_5((Vec3i)var14_33);
                                            v13 = var16_35 == var7_17 ? 0 : (var16_35 < var7_17 ? -1 : 1);
                                            if (var4_4 == 0) continue;
                                            if (v13 <= 0) {
                                                var7_17 = var16_35;
                                                var9_14 = this;
                                                this = var15_34;
                                                var85_51 = var10_28;
                                                var84_50 = var5_5;
                                                var84_50.Entity = var85_51;
                                            }
                                        }
                                    }
                                }
                                v13 = ++var13_32;
                            }
                        }
                        v11 = this;
                    }
                    if (v11 == null) {
                        return;
                    }
                }
                var6_27 = this.method_17777();
                v14 = FastBreak.fastBreak.calcBool_59(var6_27);
                if (var4_4 != 0) {
                    if (v14) {
                        return;
                    }
                    var1_2 = InventoryUtils.findItemHotbar((Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, isPickaxe(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/ItemStack;)Z)(), Comparator.comparingDouble((ToDoubleFunction<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onUpdate$7(net.minecraft.core.BlockPos net.minecraft.world.item.ItemStack ), (Lnet/minecraft/ItemStack;)D)((BlockPos)var6_27)));
                    v14 = (Boolean)var5_5.booleanSetting_4.getValue();
                }
                if (var4_4 == 0) break block50;
                if (!v14) break block51;
                v14 = (Boolean)var5_5.booleanSetting_6.getValue();
                if (var4_4 == 0) break block50;
                if (v14) {
                    InventoryUtils.setHotbarSlot(var1_2);
                }
            }
            v14 = (Boolean)var5_5.booleanSetting_3.getValue();
        }
        if (var4_4 == 0) return;
        if (v14) {
            RusherHackAPI.getRotationManager().updateRotation((BlockHitResult)this, 180.0f);
            v14 = RusherHackAPI.getRotationManager().isLookingAt((BlockHitResult)this, (Boolean)var5_5.booleanSetting_1.getValue());
            if (var4_4 == 0) return;
            if (!v14) {
                return;
            } else {
                ** GOTO lbl-1000
            }
        } else lbl-1000:
        // 3 sources

        {
            v14 = Globals.Minecraft.gameMode.method_2902(var6_27, this.method_17780());
            var88_65 = Globals.Minecraft;
            var92_66 = InteractionHand.MAIN_HAND;
            var91_67 = var88_65.player;
            var91_67.method_6104(var92_66);
            var5_5.BlockPos = var6_27;
        }
    }

    @Override
    public void onDisable() {
        long l = longValue ^ 0x5C04472923A9L;
        Globals.Minecraft.options.keyAttack.method_23481((3 & 4) != 0);
        this.BlockPos = null;
    }

    private boolean calcBool_91(BlockPos object) {
        boolean bl;
        block9: {
            int n;
            BlockPos[] class_2338Array;
            int n2;
            long l;
            block11: {
                int n3;
                block12: {
                    block10: {
                        l = longValue ^ 0x5C0FABAE1780L;
                        n2 = AutoEat.getInt_73();
                        BlockPos[] class_2338Array2 = class_2338Array;
                        class_2338Array = object;
                        object = class_2338Array2;
                        Minecraft class_3102 = Globals.Minecraft;
                        BlockPos class_23382 = class_2338Array.method_10074();
                        ClientLevel NarrationElementOutput = class_3102.level;
                        BlockState class_26802 = ((Level)NarrationElementOutput).method_8320(class_23382);
                        if (n2 == 0) {
                            BlockState class_26803 = class_26802;
                            if (((BlockBehaviour.class_4971)class_26803).method_26215()) {
                                return (3 & 4) != 0;
                            }
                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                            BlockPos[] class_2338Array3 = class_2338Array;
                            ClientLevel NarrationSupplier = MonsterRoomFeature.level;
                            class_26802 = ((Level)NarrationSupplier).method_8320((BlockPos)class_2338Array3);
                        }
                        BlockState class_26804 = class_26802;
                        BlockState class_26805 = class_26802;
                        n3 = ((BlockBehaviour.class_4971)class_26805).method_26215();
                        if (n2 != 0) break block10;
                        if (n3 != 0) break block11;
                        BlockState class_26806 = class_26804;
                        float f = ((BlockBehaviour.class_4971)class_26806).method_26204().method_9520() - 1200.0f;
                        n3 = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                    }
                    if (n2 != 0) break block12;
                    if (n3 < 0) break block11;
                    n3 = 3 & 5;
                }
                return n3 != 0;
            }
            class_2338Array = ClipContextUtil.plainSite_874(class_2338Array, (2 & 5) != 0, -979706101582453173L, l);
            int n4 = class_2338Array.length;
            int n5 = n = 3 & 4;
            while (n5 < n4) {
                block15: {
                    block13: {
                        block14: {
                            BlockPos class_23383 = class_2338Array[n];
                            Minecraft SaveAllCommand = Globals.Minecraft;
                            BlockPos class_23384 = class_23383;
                            ClientLevel NarrationThunk = SaveAllCommand.level;
                            class_23383 = ((Level)NarrationThunk).method_8320(class_23384);
                            BlockState class_26807 = class_23383;
                            bl = ((BlockBehaviour.class_4971)class_26807).method_26215();
                            if (n2 != 0) break block9;
                            if (n2 != 0) break block13;
                            if (bl) break block14;
                            BlockPos class_23385 = class_23383;
                            float f = ((BlockBehaviour.class_4971)class_23385).method_26204().method_9520() - 1200.0f;
                            n5 = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                            if (n2 != 0) continue;
                            if (n5 >= 0) break block15;
                        }
                        bl = false;
                    }
                    return bl;
                }
                n5 = ++n;
            }
            bl = true;
        }
        return bl;
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x73A8B90A2688L;
        this.BlockPos = null;
    }

    private static /* synthetic */ double lambda$onUpdate$7(BlockPos class_23382, ItemStack class_17992) {
        long l = longValue ^ 0x79C1A0F5D7E3L;
        BlockPos class_23383 = class_23382;
        class_23382 = class_17992;
        class_17992 = class_23383;
        Minecraft class_3102 = Globals.Minecraft;
        ItemStack class_17993 = class_17992;
        ClientLevel NarrationElementOutput = class_3102.level;
        BlockState class_26802 = ((Level)NarrationElementOutput).method_8320((BlockPos)class_17993);
        BlockPos class_23384 = class_23382;
        AutoTool autoTool = AutoTool.autoTool;
        return autoTool.calcFloat_10((ItemStack)class_23384, class_26802);
    }

    public ClipContextUtil() {
        long l = longValue ^ 0x52D7971EA780L;
        long cfr_ignored_1 = 0x598968CC8830DD78L ^ l;
        cfr_ignored_1 = 0x493F6AA861E22DD6L ^ l;
        super("AutoMine", "Automatically mines", ModuleCategory.PLAYER);
        ClipContextUtil clipContextUtil = this;
        long cfr_ignored_2 = 0x2A5E2834ACF01359L ^ l;
        this.enumSetting = new EnumSetting<AutoMineMode>("Mode", AutoMineMode.CONTINUOUS);
        ClipContextUtil clipContextUtil2 = this;
        long cfr_ignored_3 = 0x421F4B3D093BB50EL ^ l;
        clipContextUtil.booleanSetting_2 = new BooleanSetting("Focused", 3 >> 2).setVisibility(() -> {
            long l = longValue ^ 0x14FC2435D5EDL;
            if (this.enumSetting.getValue() == AutoMineMode.CONTINUOUS) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        ClipContextUtil clipContextUtil3 = this;
        long cfr_ignored_4 = 0x5D2DB854EB39D31CL ^ l;
        this.booleanSetting = new BooleanSetting("ThroughEntities", 3 >> 1).setVisibility(() -> {
            long l = longValue ^ 0x45FE4C11ED0DL;
            if (this.enumSetting.getValue() == AutoMineMode.CONTINUOUS) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        ClipContextUtil clipContextUtil4 = this;
        boolean bl2 = 3 >> 1;
        bl2 = 4 ^ 5;
        this.nullSetting = new NullSetting().calcNullSetting_12(bl, (3 ^ 3) != 0, bl, bl2, bl2).calcNullSetting_6(() -> {
            long l = longValue ^ 0x215A83B94E96L;
            if (this.enumSetting.getValue() == AutoMineMode.FEET) {
                return (3 & 5) != 0;
            }
            return false;
        });
        ClipContextUtil clipContextUtil5 = this;
        long cfr_ignored_5 = 0x353F8092D189E4D4L ^ l;
        this.booleanSetting_4 = new BooleanSetting("RequirePickaxe", (2 ^ 3) != 0).setVisibility(() -> {
            long l = longValue ^ 0x3B8959B0E12BL;
            if (this.enumSetting.getValue() == AutoMineMode.FEET) {
                return 3 >> 1;
            }
            return false;
        });
        ClipContextUtil clipContextUtil6 = this;
        long cfr_ignored_6 = 0x2EE2EDADDCDD9AE7L ^ l;
        clipContextUtil6.booleanSetting_6 = new BooleanSetting("Switch", 3 >> 1);
        ClipContextUtil clipContextUtil7 = this;
        long cfr_ignored_7 = 0x56F85ACE724E92C7L ^ l;
        clipContextUtil6.booleanSetting_1 = new BooleanSetting("StrictDir", 3 >> 2).setVisibility(() -> {
            long l = longValue ^ 0x42AE8A80E333L;
            if (this.enumSetting.getValue() == AutoMineMode.FEET) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        ClipContextUtil clipContextUtil8 = this;
        long cfr_ignored_8 = 0x7968C975E99A0407L ^ l;
        this.booleanSetting_5 = new BooleanSetting("Raytrace", (3 & 4) != 0).setVisibility(() -> {
            long l = longValue ^ 0x657B688E6D59L;
            if (this.enumSetting.getValue() == AutoMineMode.FEET) {
                return 5 >> 2;
            }
            return false;
        });
        ClipContextUtil clipContextUtil9 = this;
        long cfr_ignored_9 = 0x49A836CA125BCEB9L ^ l;
        this.booleanSetting_3 = new BooleanSetting("Rotate", 5 >> 2).setVisibility(() -> {
            long l = longValue ^ 0x494BD869C27EL;
            if (this.enumSetting.getValue() == AutoMineMode.FEET) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[5 >> 3] = this.booleanSetting_6;
        this.booleanSetting_4.addSubSettings(settingArray);
        long cfr_ignored_10 = 0x6A593D7674AA31FDL ^ l;
        Setting[] settingArray2 = new Setting[8];
        settingArray2[3 ^ 3] = this.enumSetting;
        settingArray2[3 & 5] = this.booleanSetting_2;
        settingArray2[2] = this.booleanSetting;
        settingArray2[3] = this.nullSetting;
        settingArray2[4] = this.booleanSetting_4;
        settingArray2[5] = this.booleanSetting_1;
        long cfr_ignored_11 = 0x5361DD5AD896CA73L ^ l;
        settingArray2[6] = this.booleanSetting_5;
        long cfr_ignored_12 = 0xA635FE5F561EB4FL ^ l;
        settingArray2[7] = this.booleanSetting_3;
        this.registerSettings(settingArray2);
    }

    @Override
    public String getMetadata() {
        EnumSetting<AutoMineMode> enumSetting;
        block2: {
            block3: {
                block5: {
                    Entity class_12972;
                    block4: {
                        long l = longValue ^ 0x7BB852E3C59BL;
                        int n = AutoEat.getInt_73();
                        enumSetting = this.enumSetting;
                        if (n != 0) break block2;
                        if (enumSetting.getValue() != AutoMineMode.FEET) break block3;
                        ClipContextUtil clipContextUtil = this;
                        class_12972 = clipContextUtil.Entity;
                        if (n != 0) break block4;
                        if (class_12972 == null) break block5;
                        ClipContextUtil clipContextUtil2 = this;
                        class_12972 = clipContextUtil2.Entity;
                    }
                    Entity class_12973 = class_12972;
                    return class_12973.method_5477().getString();
                }
                return "";
            }
            enumSetting = this.enumSetting;
        }
        return enumSetting.getDisplayValue();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ClipContextUtil.longValue = VectorUtil.calcUtil3_2(451901920922000770L, 6095290879690949744L, MethodHandles.lookup().lookupClass()).calcLong_10(193343978660561L);
                        ClipContextUtil.listOfObject = new Object[159];
                        ClipContextUtil.listOfString_2 = new String[159];
                        ClipContextUtil.doVoid_683();
                        ClipContextUtil.map = new HashMap<K, V>(13);
                        var11 = ClipContextUtil.longValue ^ 32504225589508L;
                        var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            v2 = v2;
                            v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[10];
                        var18_4 = 0;
                        var17_5 = "\u00c5\u008b\u001ec\u00cb\u00ceA\u00f4\u0017\u00e0$\u00ec\u00d9\u00d2\u00f4\u00db\u0010a\u00a8\u001ez\u00bd$({eB\u009e\u0002\u00eb$XP \u00d0\u00f8W9_\u0098\u0016\u0084\u00d9\u0004\u00e9\u008dR\u00ca\u00a3?Y*\u00ea\u0097\u008f\u00a6\\(tlp\u0085j\u00fd\u00ca\u00e8(dDU%\u00fd|+ \u00fa\u0081\u00f8\r\u00e5\u0097\u008a\u00b6\u0005\u00c1rG\u00cd\u00f9.\u00f8\u0093FK7\u00cak\u00119\u00ab\u008e\u00f2\u0082\u00d0s\u0001\u00b4\u0018\u00eb\u00fb\u00d35\u0010 ](\u00e6\u00c0bU\u00d1\u009b\u008f$\u008b\u00b6\bx>{5S\u0018,\u00cc\u007fG-\u00cd\u00d4\bt\u00be\u00a5\u0010eB\\#\u00a6\u00bb\u0002; \u0000\u001d\u00df\u0010\u00bf\u00f8t\u00c9Pz*\u00f0\u0017\u0081q\u009f\u00dcH>;\u0010\u00e1\u00c02\u001f\u00e6m\u00cb~*m\u0004\u00a2\u00da\u00e2\u000b\u0017";
                        var19_6 = "\u00c5\u008b\u001ec\u00cb\u00ceA\u00f4\u0017\u00e0$\u00ec\u00d9\u00d2\u00f4\u00db\u0010a\u00a8\u001ez\u00bd$({eB\u009e\u0002\u00eb$XP \u00d0\u00f8W9_\u0098\u0016\u0084\u00d9\u0004\u00e9\u008dR\u00ca\u00a3?Y*\u00ea\u0097\u008f\u00a6\\(tlp\u0085j\u00fd\u00ca\u00e8(dDU%\u00fd|+ \u00fa\u0081\u00f8\r\u00e5\u0097\u008a\u00b6\u0005\u00c1rG\u00cd\u00f9.\u00f8\u0093FK7\u00cak\u00119\u00ab\u008e\u00f2\u0082\u00d0s\u0001\u00b4\u0018\u00eb\u00fb\u00d35\u0010 ](\u00e6\u00c0bU\u00d1\u009b\u008f$\u008b\u00b6\bx>{5S\u0018,\u00cc\u007fG-\u00cd\u00d4\bt\u00be\u00a5\u0010eB\\#\u00a6\u00bb\u0002; \u0000\u001d\u00df\u0010\u00bf\u00f8t\u00c9Pz*\u00f0\u0017\u0081q\u009f\u00dcH>;\u0010\u00e1\u00c02\u001f\u00e6m\u00cb~*m\u0004\u00a2\u00da\u00e2\u000b\u0017".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ClipContextUtil.calcString_613(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00a4\u008e\u00a6\u00d7!%V\u00d0D\u009b\u00acL\u00cbW\u0015\u00c3\u00cbW\u00daK*V\u0091\u00f5M\u009c\u00994$#\u00e7\u00c4\u0018\u0018\u0093\u009cyKJ\u00c2\u00aa,@\u00bf\u00a0x[\u00c1lGJ|\u0004\u00f5\noz";
                            var19_6 = "\u00a4\u008e\u00a6\u00d7!%V\u00d0D\u009b\u00acL\u00cbW\u0015\u00c3\u00cbW\u00daK*V\u0091\u00f5M\u009c\u00994$#\u00e7\u00c4\u0018\u0018\u0093\u009cyKJ\u00c2\u00aa,@\u00bf\u00a0x[\u00c1lGJ|\u0004\u00f5\noz".length();
                            var16_7 = 32;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ClipContextUtil.calcString_613(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var21_9 = var13_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                ClipContextUtil.listOfString = var20_3;
                ClipContextUtil.listOfString_1 = new String[10];
                ClipContextUtil.map_1 = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "\u009f\u00a6Q^(\u00f92_\u00d2g\u00ca\u0011\f\u00c5\u00caL@$\u00a7\u00f9\u00f6\u00ee\u00e2\u0004";
                var5_15 = "\u009f\u00a6Q^(\u00f92_\u00d2g\u00ca\u0011\f\u00c5\u00caL@$\u00a7\u00f9\u00f6\u00ee\u00e2\u0004".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        ClipContextUtil.listOfLong = var6_12;
        ClipContextUtil.listOfInteger = new Integer[3];
        ClipContextUtil.listOfString[2] = "<\u008et\u00f7\u00bd\u0093\u0096\u00c7\u00d6>\u00f80S\u00c0\"\u00c8";
        ClipContextUtil.listOfString_2[9] = "java/lang/Integer";
        ClipContextUtil.listOfString_2[13] = "java/lang/Void";
        ClipContextUtil.listOfString_2[16] = "java/lang/Boolean";
        ClipContextUtil.listOfString_2[27] = "java/lang/Float";
        ClipContextUtil.listOfString_2[50] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_317(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_613(byte[] byArray) {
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

    private static String calcString_614(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6739;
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
            ClipContextUtil.listOfString_1[n2] = ClipContextUtil.calcString_613(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_818(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ClipContextUtil.calcString_614(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_922(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_819(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4C4;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_1.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_1.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            ClipContextUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_820(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ClipContextUtil.calcInt_819(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_923(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_821(long l, long l2) {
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
            case 0 -> 12;
            case 1 -> 61;
            case 2 -> 11;
            case 3 -> 33;
            case 4 -> 37;
            case 5 -> 23;
            case 6 -> 10;
            case 7 -> 32;
            case 8 -> 19;
            case 9 -> 31;
            case 10 -> 36;
            case 11 -> 5;
            case 12 -> 4;
            case 13 -> 25;
            case 14 -> 16;
            case 15 -> 26;
            case 16 -> 45;
            case 17 -> 21;
            case 18 -> 53;
            case 19 -> 8;
            case 20 -> 3;
            case 21 -> 9;
            case 22 -> 50;
            case 23 -> 34;
            case 24 -> 42;
            case 25 -> 0;
            case 26 -> 2;
            case 27 -> 48;
            case 28 -> 55;
            case 29 -> 56;
            case 30 -> 49;
            case 31 -> 46;
            case 32 -> 13;
            case 33 -> 47;
            case 34 -> 30;
            case 35 -> 60;
            case 36 -> 57;
            case 37 -> 41;
            case 38 -> 24;
            case 39 -> 29;
            case 40 -> 43;
            case 41 -> 40;
            case 42 -> 28;
            case 43 -> 63;
            case 44 -> 62;
            case 45 -> 54;
            case 46 -> 44;
            case 47 -> 38;
            case 48 -> 52;
            case 49 -> 35;
            case 50 -> 27;
            case 51 -> 17;
            case 52 -> 1;
            case 53 -> 14;
            case 54 -> 15;
            case 55 -> 20;
            case 56 -> 51;
            case 57 -> 22;
            case 58 -> 39;
            case 59 -> 7;
            case 60 -> 59;
            case 61 -> 18;
            case 62 -> 58;
            default -> 6;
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
        ClipContextUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_683() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ",\u0019s_\u0019\u0007,\u0019d\u0003\u0015\b6Rd\u001d\u0015\u001d1#6CMY";
        objectArray[1] = "\u0006?y,\u00078\u0006?np\u000b7\u001ctnn\u000b\"\u001b\u0005?7\\`";
        objectArray[2] = "A\u0004\u001cF\u0005S]\u001e\u001e\u001a\u001fGM\u001dU\u000b\u0018TKX\b\r\u0003RG\u0018\u001cF$CZ\u0002\u0012\u0006\u0010";
        objectArray[3] = "\rk\u0011j9U\u0006d\u0000%X[\ro\u0004\u007f";
        objectArray[4] = "\u00171#}\u0013\u001f\u000b+!!\t\u000b\u001b(j0\u000e\u0018\u001dm76\u0015\u001e\u0011-#}$\u0004\r.\u00176\u0015\u001e\u0011-#";
        objectArray[5] = ">_fBRf5Pw\r/~&W~D";
        objectArray[6] = "U\u001dQylsI\u0007S%vgY\u0004\u00184ro_\u0001BywkJ\u0003\u0018\u0388";
        objectArray[7] = "\u000b\u0016n\u0007\u0006m\u0017\fl[\u001cy\u0007\u000f'J\u0018q\u0001\n}\u0007\u001du\u0014\b'\u025f";
        objectArray[8] = "\u007ffY\u001eF\u001cc|[B\\\bs\u007f\u0010SX\u0000uzJ\u001e]\u0004`x\u0010\u0228";
        objectArray[9] = Integer.TYPE;
        ClipContextUtil.listOfString_2[9] = "java/lang/Integer";
        objectArray[10] = " \u0015o\u00174; \u0015xK84:^xU8!=/*\fh";
        objectArray[11] = "5\u00028$\u0016%)\u0018:x\f19\u001bqi\u000b\"?^,o\u0010$3\u001e8$&?5\u001c:k\n\u0003?\u0004+c\n7";
        objectArray[12] = "h[\u001a#T?Ab\u00069Vc[v\u0016:\u001dr\\e\u0010\u007f@tGc\u001c?T?`r\u0001%Z\u007fT,";
        objectArray[13] = Void.TYPE;
        ClipContextUtil.listOfString_2[13] = "java/lang/Void";
        objectArray[14] = "\u00109P\u0018!\u0010\f#RD;\u0004\u001c \u0019U?\f\u001a%C\u0018:\b\u000f'\u0019\u0231";
        objectArray[15] = "Q+Jj<qZ$[%PrT&Yj|";
        objectArray[16] = Boolean.TYPE;
        ClipContextUtil.listOfString_2[16] = "java/lang/Boolean";
        objectArray[17] = "tq\u0016}+Sjy\f2cSps\u0014ujH0R\u000fsiC\u007f~3iuVry\u0005n";
        objectArray[18] = "X!\u0003W2{D;\u0001\u000b(oT8J\u001a,gR=\u0010W)cG?J\u00b8";
        objectArray[19] = "Pi  :9Ls\"| -\\pim$%Zu3 )<V5!k)8Ji\" %#[n+kf\u0001P\u007f2b-";
        objectArray[20] = "j\u0011#d)SC(?~+\u000fY</}`\u001e^/)8=\u0018E)%x)Sb88b'\u0013Vf";
        objectArray[21] = "g79P\u0000!{-;\f\u001a5k.p\u001d\u001e=m+*P\u0013$ak,\u001b\u001c0m7p:\u00005\u007f\b1\u001a\u0017";
        objectArray[22] = "#M>N\u001c8?W<\u0012\u0006,/Tw\u0003\u0002$)Q-N\u000f=%\u0011?\u0005\u000f99M<N\u0003\"(J5\u0005@\u0000#[,\f\u000b\u000e-K<\u0007\u0001?5";
        objectArray[23] = " f\u0004\u001e\u001f\u000f f\u0013B\u0013\u0000:-\u0013\\\u0013\u0015=\\B\u0003A^";
        objectArray[24] = "P!.4\u001epP!9h\u0012\u007fJj9v\u0012jM\u001bl)K";
        objectArray[25] = "THY&SCTHNz_LN\u0003Nd_YIr\u001f>\u0006\u001a";
        objectArray[26] = "\u000f\u001bB 0\u0002\u000f\u001bU|<\r\u0015PUb<\u0018\u0012!\u0004<iS";
        objectArray[27] = Float.TYPE;
        ClipContextUtil.listOfString_2[27] = "java/lang/Float";
        objectArray[28] = "k*\u0018F7.k*\u000f\u001a;!qa\u000f\u0004;4v\u0010_Yj";
        objectArray[29] = "b\u0005<iY<~\u001f>5C(n\u001cu$G h\u0019/i\u0515";
        objectArray[30] = "\u007f\u0017mi\bPI2mi\u001f\fE=w\"\u001f\u0012E(pSNM\u0017c8";
        objectArray[31] = "P.\u0017:6oL4\u0015f,{\\7^w(sZ2\u0004:%jVr7x+x^0\u0003";
        objectArray[32] = "0B\\[ {,X^\u0007:o<[\u0015\u0016>g:^O[;c/\\\u0015\u01e9";
        objectArray[33] = "r^\u000bo>jr^\u001c32eh\u0015\u001c-2podNvj:";
        objectArray[34] = "!RzK21=Hx\u0017(%-K3\u0006,-+NiK\u0002";
        objectArray[35] = "o\u00189iu{o\u0018.5ytuS.+yar\"\u007ft  ";
        objectArray[36] = "Az?y\r\u001dAz(%\u0001\u0012[1(;\u0001\u0007\\@xnVA";
        objectArray[37] = "\u0010\u0011\u0003\fC.\u0010\u0011\u0014PO!\nZ\u0014NO4\r+E\u0011\u0017c\u001d\u0018\u0016Q]\u0018L@G";
        objectArray[38] = "dvS<?Nz~IsRTcgD/pOae";
        objectArray[39] = "@=3{jy^5)4\"yD?1s+b\u0004\b*^+yH0 \\1bI(,u*";
        objectArray[40] = "\u0016\u0003\u0004\u000fFS\u0016\u0003\u0013SJ\\\fH\u0013MJI\u000b9G\u0015\u001d";
        objectArray[41] = ";,P\"56;,G~99!gG`9,&\u0016\u00168k";
        objectArray[42] = "2\r\u0017(\u000e\u0000.\u0017\u0015t\u0014\u0014>\u0014^e\u0010\u001c8\u0011\u0004(\u001d\u00054Q\u0005r\u0015\u0019.Q9h\n\u00103\u000b\u001ft\u0005 )\u0016\u001cu";
        objectArray[43] = "{hW\u00121/{h@N= a#@P=5fR\u0015\u000fj";
        objectArray[44] = "\u0005Eod\bo\u001bMu+js\u001cP";
        objectArray[45] = "r\u001aw&'Jl\u0012mi@K}\t`3fM";
        objectArray[46] = "\u000fg]\b%w\u000fgJT)x\u0015,JJ)m\u0012]\u0018\u0014~&";
        objectArray[47] = "\u000f\u0014s|Z<\u000f\u0014d V3\u0015_d>V&\u0012.5a\u000e";
        objectArray[48] = "3T9EW`-\\#\n\u001f`7V;M\u0016{we=A\u001d|:T;A";
        objectArray[49] = "fb<A\u0006czx>\u001d\u001cwj{u\f\u0018\u007fl~/A\u001d{y|u\u01ff";
        objectArray[50] = Double.TYPE;
        ClipContextUtil.listOfString_2[50] = "java/lang/Double";
        objectArray[51] = "\"PmrWc>Jo.Mw.I$?I\u007f(L~rDf$\f\u007f(Lz>\f]3Wz)w~5Ie";
        objectArray[52] = "=V\n\u0002`U!L\b^zA1OCO~I7J\u0019\u0002sP;\n\u0018X{L!\n=@sY7V8X{L!";
        objectArray[53] = "ruod\u000f`rux8\u0003oh>x&\u0003zoO)|W";
        objectArray[54] = "\u0012\u0013[$_a\u0012\u0013LxSn\bXLfS{\u000f)\u001e3\u0000:";
        objectArray[55] = "j\u0013#\u0013$8v\t!O>,f\nj^:$`\u000f0\u0013\u0410";
        objectArray[56] = "\u0005;RxL\u001b\u0005;E$@\u0014\u001fpE:@\u0001\u0018\u0001\u0015o\u0014K";
        objectArray[57] = "/N\u001cu\r|/N\u000b)\u0001s5\u0005\u000b7\u0001f2t[bU,eH\u0004:\u0013f\u001e\u0019\\i";
        objectArray[58] = "K.5(,kU&/gM|K* =q";
        objectArray[59] = "\b\b5e\u0018\u0004\u0014\u001279\u0002\u0010\u0004\u0011|(\u0006\u0018\u0002\u0014&e\u000b\u0001\u000eT\u0000>\u0019\u0019\u0002\b\u001a*\t\u001a&*\u001b";
        objectArray[60] = "{a\u001d(\u0012?g{\u001ft\b+wxTe\f#q}\u000e(\u0001:}=\t\u007f\u0013>q~TO2%`r\u000eo\u000f$Yr\u0014g\u0007/f";
        objectArray[61] = "\t F~\u0013\u0012\u0015:D\"\t\u0006\u00059\u000f3\r\u000e\u0003<U~\u00ab";
        objectArray[62] = "\u0012\f\u0002\u0010WE\u0012\f\u0015L[J\bG\u0015R[_\u000f6D\r\u000f\u001c";
        objectArray[63] = "CQ\u0002\u0001jBCQ\u0015]fMY\u001a\u0015CfX^kE\u00162\u0012\tW\u001aNtXr\u0007O\u00197";
        objectArray[64] = "D,Ya\r0X6[=\u0017$H5\u0010,\u0013,N0Ja\u001e5Bp_,\u001c X-Q=\fkN0J&\u000b<\u0005\u0017s&\u0007,E\u001bP;\u00161R";
        objectArray[65] = "f\u00176\u0015@2f\u0017!IL=|\\!WL({-q\n\u0018";
        objectArray[66] = "Q\u0019b$B$Q\u0019uxN+KRufN>L#%:\u001b";
        objectArray[67] = "?W(\u001fLt'Y-\u00174\u0015X\u0000*\u000fE9b\u0019=RWI:Z*\u0000V/&\u00180\u00024";
        objectArray[68] = "#\u00197YsD`\u001adQ\u0019\u001cv\u0011\u0000^s.w\u0001'B\u007f\u001aa}6\u0013'\u0011f\u000fg\u0012}\u001e\u001aL;_t\u0014*\f*\u001d#u";
        objectArray[69] = "\u001c\u0002e:;$XQ=aZ;\t\u001c976\t]_f`a^\u001c\u0012'2*a\u0003\u001d!<Z";
        objectArray[70] = "ce\u0019 1j;t\u0003'P\u0162^cK\"k;4a\u0003!!";
        objectArray[71] = "G\u0006B>\u001e<L]\u0018ng+H\u001e\u001c9\u000b\u0019\u001c_Bog$O\u0001\u001e&\b2\\\u001d\u001a^";
        objectArray[72] = "k^OB\u0013)(]\u001cJyw?F}Q\u001de?:\u0019Y\u0015h\"\u000bAJ\u0015rR";
        objectArray[73] = "V\u001baw1iF\u0000mgV{H\u001fhe,qI\u0015\\k+zK\u0017\u0010v?m^\u0007\u007fh-,Ezim'kH\u0003yv+{/";
        objectArray[74] = "ltP-xfp1AsH8z2\\p$\n,u\u0001(q]kvXsr0gpPlH";
        objectArray[75] = "\u0001DrIUWYUhN4\u0222<\u0011iG[_YM|O^";
        objectArray[76] = "r\u0007\u001e1X)6\u0007@8bbc\u0014a8\u001esg\u0012z;\u0005e\u000eV^5Yg1\u0005O\"\u000e\u0019?\b]2\u0003)\u007f\u0019\u001feb";
        objectArray[77] = "6o ISeqw$\u00106\u0143\u000b3 \u001e\ry4`1\tZ\u0007";
        objectArray[78] = "\tbU\u001b\u0006y\u000b*VQo\u01fc`1YLU\"\u0001 P\u001d\u0006\u0013\tbU\u001b\u0006y\u000b*VQo";
        objectArray[79] = "-\"tkD7&y.;=+.+.gj|pxs\u000bA7u66k\u0006#.(";
        objectArray[80] = "|CED\"\u0003w\u0018\u001f\u0014[\u001f\u007fJ\u001fH\fH \u0017D$4\u000f~FG\u00185N&\u001f";
        objectArray[81] = "OCe\u001fCZKJh\u001f \u0209,L=\u0011N\u0001QL|\u0015J0FIe\u0011X_PZy\u0015 TCGh\u001e\u001aISB}s";
        objectArray[82] = "^\u0012(j\u0013\u000f\t\b%s,\u0006P\u0014&yE\ni\u001a&iAl]\u0019!vT\u0003K\n=r,";
        objectArray[83] = "\u000f,tf~\u0015Ix#\u007f\u0010\u0012\u000e$cdl\u0014\bIgph\u001f\u0013)sfyNr";
        objectArray[84] = "d<nNfbxy\u007f\u0010V<rzb\u0013:\u000e!?:HV&tw3\u0004:%t8?tg9ckcD'(!<\u0002";
        objectArray[85] = "a#\u0007\u0000\u001dJjx]PdVb*]\f3\u0001<y\u0004`\u001bDb,E\u001a\u0005@r-";
        objectArray[86] = "|X/)~'c\u001d%Lx,a\u0000( J{!]vq\u001d.&\u0002!}`.g\u0006%L";
        objectArray[87] = "|q\u001a|0]~x]cU|VTu\\\u000f$|q\u001a|0]~x]c";
        objectArray[88] = "BI'\u0012\nzO\u001f<N:R9h\u0012>|D9s\u0015\u007f\u0006~\u0017C~\u001c\u000b(\f\u001f";
        objectArray[89] = "T$^I+K\f5DNJ\u02e6i{\rY$\u0013T,RK8";
        objectArray[90] = "8U\u000f\nq8`D\u0015\r\u0010\u03b3\u0005U^\n~1xU\u001f\u000ez\u0000oP\u0006\nhoyC\u001a\u000e\u0010";
        objectArray[91] = "\r'Fg\u0016QI'\u0018n,\u000f\u0010.\u0015HP\f\u0014\b\u001euF\b\u000bH\to\u0017^I4\u0006rKQq1\u0018xW\u0006\b!\u0003tGaO7\u00132R^\u001c&\u0004e,";
        objectArray[92] = "\u0013=A](_K,[ZI\u042b.b\u0012M'\u0007\u00135M_;";
        objectArray[93] = "5B'aAN#G(b{\u04cbDAm{\u0015\u001a9A,\u007f\u0011+.D5{\u0003D8W)\u007f{";
        objectArray[94] = "\ru\u0004>\u001a\u0005\u0001s\f! \r\u001c1\u0000=L?HuZc \u001aA2\u000bj_\u000e\u001dpXZ\\P\u0015)Z7PV\u001d6`";
        objectArray[95] = "DpCw+\u000b\u0013jNn\u0014\u0016DuTdS\u0006-{Cjv\u0010BmPvrhDpCw+\u000b\u0013jNn\u0014";
        objectArray[96] = "\n}#Waf\u0015r%Y\u00117\u0013b9YF`I4g5i+\fm-\nv$\nc";
        objectArray[97] = "S\u000bM21\u001bN\u0019\n,REL\u00199&.K]\u0004\u0019;\tM[\u0019\u0019,RK\u0019\u0005\u0011#4T\\\u000ft04\u0011\u001e]\b?)M\u0011e\t%?AO\u0003OqhX!";
        objectArray[98] = "\u0015AKW^2MPQP?\u0143(A\u001aWQ;UA[SU";
        objectArray[99] = "TT\u000b0$\u000e\fE\u00117E\u049di\u000bX +VT\\\u000727";
        objectArray[100] = "\u0010L0\u0000B\u0002\u0013L\u007f\f2\u0000\u000eJ%]eS_\u001fq1M\u0005\u001e\u00161]N\u0005Q\u001a";
        objectArray[101] = "j?^?~.:bWc1U<jG\u0013%28da4(>3\u0007Ii>>cx]5|mS";
        objectArray[102] = "\u0011&SNQ\rQ\u007f\u0013F\\lMr\u0016IQ\u0000\u007f&S\u0010\u000elBu\tKN\u0003Tf\u0015O6";
        objectArray[103] = ".K\b:y'(Z]!\u001b:#WR'w\bt\u0015\bz#_w\u0012O=*ft\u001a_-p_!\u0010P.*\"!QT*\u001bfw\u0012U'z&.R]*\u001b";
        objectArray[104] = "s&TO\\\u0007''\u0010A\tw\u03f4\u001cP\u0005]\u00120fS@\n\t%\u001c\u0011\\Z\u001d+fU\u000f\u0002FJ";
        objectArray[105] = "9wAlMm{&Bx\u0000\u0004n'JuPS9v\u0017/<=ixUxFzj9[u";
        objectArray[106] = "`\\{\bJ\u000f9@9E6\u01db\u0005YqY\f\r`],]N`e_{CT\u0018cN.X6\u00028C/[P\u001ezY-9";
        objectArray[107] = "\rF\u001a\u0002PK\u0000\u0010\u0001^`OKM\u0012\t\tL1\u001f\f\u0005[V\u000eL\u001d\u0012\f(";
        objectArray[108] = "+a?/kd'g70Ql:%;,=^nabzQuo=?q<yi5 K-13=a&!7;\"[";
        objectArray[109] = "V$u_a\u0019P5 D\u0003\u0004[8/Bo6\fzu\u001c?a\u000f}2X2X\fu\"HhaY\u007f-K2\u001cY>)O\u0003\u0003\u000b8!Ge\u001fI\"#%";
        objectArray[110] = "D7p_vH\u00045d\u001aM@\u0010rN]7N\u001ba\u0015\u001a1\u0015\u0006gtBqU\u0002\u000e";
        objectArray[111] = "G^^\u0011\u0005EP\u001d\u0005\u0016:\u0011)\\DSATH\u0004\u0004\u0013E=\u0012\u001b\u0002\u0012S\\J[B\u0016:";
        objectArray[112] = "7.6o\"+(k<\n$ *v1f\u0016pj)i\nxt3hmm8v'-V";
        objectArray[113] = "32YW\u0015>3s]S$&1u[^H\u0014e1\u0003\u0006\u0018C32YW\u0015>3s]S$";
        objectArray[114] = "Hk\u001614\b\u001an\u0010)2r\u001f1\u00007$%HkQcHKJ+\u000f/2\u0019O-\u0017)";
        objectArray[115] = "JMx|g\r\u0015\rs|vl\t\u001coo}\u0016\u001e7qtZ\u0011\u0017\u0015\u0016(}\u0000\u0003\u0001'pn\u0000\u0019q,sp\u001c\u0003@t`p\u0006s";
        objectArray[116] = "w\b&r%o+\u001d.w\u0015e \u0005\u0006|nr)\u0010;C|n0\u0014J&i06\u0010+~)p2y";
        objectArray[117] = "=1\u0001\u00078\u007f; T\u001cZb0-[\u001a6Pgo\u0001Ef\u0007<<\\\u00139~e2]\u001bZ";
        objectArray[118] = "E\tw&35NR-vJ)F\u0000-*\u001d~\u0018WuF1}KWy}-8Z\t";
        objectArray[119] = "'cx8!'3uii@!4n|Tz&5npe\"55t\u0000";
        objectArray[120] = "3_l[d\u0001kNv\\\u0005P\u000e\u000feC=Gt]t_d91S|\u0001{CcB`X\u0005";
        objectArray[121] = "P}H%-O\blR\"L\u025em\"\u001b5\"\u0017PuD'>";
        objectArray[122] = "LLSq<\u0003\u001b\u0013Am\\E\u0011\t\u007f~'_\u0016\u0014E~ O|\u001eMsf\u000f\u001d\u000fD\"5>LLSq<\u0003\u001b\u0013Am\\";
        objectArray[123] = ".\u001cNPT)t\n\u0016O(\u04beEX\f\fS!$\u0000LLWH~\u001fJMA)&_\nI(";
        objectArray[124] = "C_\n618JOZ/C/BJU5?8U~Y2?4IJON.e\u0011AH<\u007fdKN4\u007f#)BD\u0004?2k\u0015%";
        objectArray[125] = "Yj#@0~\u0000va\rL\u00c2<lzK}mS5f\t0";
        objectArray[126] = "O\fv_JL\u001b\f|\u001f\u0019!\u0019\\`5\u001c]\u001fM}\b\u001dd\u001fWu\u0000\u0016[v\b!\u0010E\u001a\u0019\u000b`\u001f\u0016Pv";
        objectArray[127] = "c^vsWN'^(zm\u0010~W%\\\u0011\u0013zq.a\u0007\u0017e19{VA'M6f\nN\u001f\u000f6wV\u0000 \\'`\u0001~";
        objectArray[128] = "Wsu?~8Cedn\u001f8@uK>o$)dg0} Frt,yX";
        objectArray[129] = "C\u0016\u0000\td[\u0004\u000e\u0004P\u0001\u0562~\u001e\u0015WcA\u0011\b\u0006Kg9";
        objectArray[130] = "JQ\u001crZ \rI\u0018+?\u0388w\r\u001c%\u0004<H^\r2SB";
        objectArray[131] = "c\u000e\u0015\u00066$;\u001f\u000f\u0001W\u00ff^QF\u00169|c\u0006\u0019\u0004%";
        objectArray[132] = "Dy\u000e{x3E8V\"DjF{\u000e}(X\u001b<T\"D`\u0010e\u0000+9`Qa\u0004\u001a$o\u0011}\fb\"~Dfn";
        objectArray[133] = "'\u001dPP*D$\\_\u0003`+\u007f[k\tvH\u007fF@'m+fB\u0013\u0004pQ\"\u0011K_\u0011AtCM\u0016~Wg_In{A}BW\u0001mRaF/";
        objectArray[134] = ",uh3\u0012\u0007kmljw\u0160\u0011*uqJ\u0000smmu\u0013";
        objectArray[135] = "XWj\"M\u0016NRe!w\u018e)Jw+\u000fIL\\r$\f";
        objectArray[136] = "\u001b*dA\b/C;~Fi\u03f5&u7Q\u0007w\u001b\"hC\u001b";
        objectArray[137] = "=JJ\u0015<~v\u0016LPh\u0014\u0469tBS5z5\tB\u00121~\u0004\u001eG\u000b5lk\bT\u00171\u0014n\u001eN\n/{x\rR\u000eWf4\u000bFX(rhI\u0015h/v8\u001eL\u0012k%`E-";
        objectArray[138] = "^\u0000=hbV\u0007\u000e<`\u0001JR\u0011:amx\u000eP`>\u0001M\u0002\u00114dgQ@\u000b6\u0006";
        objectArray[139] = "Fdu\\\u0018;K2n\u0000(\u00167N@1\u0014?\u0013n,R\u0019i\b2";
        objectArray[140] = ";7yR\u001fJ'rh\f/\u0014-qu\u000fC&{3)U\u0012q\"0i\u0006M\u0017>rs\u0004/";
        objectArray[141] = "uqVR\u0013Y1q\b[)\u0006db2QM\u0004bb\u0004Pi\u000eut\u0000Fr\rnbi\u0002V\u00032`VQG\u0014e\u001e";
        objectArray[142] = "} z6\u001c[9s\"m}Dh>&;\u0011v<}ylE!<}#6E\u0010y8/'G!";
        objectArray[143] = "c>vNr3e/#U\u0010.n\",S|\u001c9`v\r-Ki4/Vh$\u007f'3R\u0010";
        objectArray[144] = "D\u0015h\u0000[4\u0003\u00013\u001e'1U\u001b2\u0017K\u0003\u0002VjJ';\u0003\u0005<AZ;B\u00018p\u001ek]\rjA[.Q\u001chpM>[\u0005*\u001f[-G\u0001R";
        objectArray[145] = "a\u0011\rIsX:M@Vj&6@PMzqa\u001e\u0000\u0014'&a\u0011\rIsX:M@Vj";
        objectArray[146] = "/d\u001dkzv$?G;\u0003j,mGgT=s1\u001b\u000b:5+}Rbxd(i\u001f";
        objectArray[147] = "\u0001PDa0$\u0000\u0011\u001c8\f}\u0003RDg`OT\u0014\u001f<3\u0018\u0001\u0015Fn=e\u0001TBj\fr\u0004MFxcd\u0017QB\u0000";
        objectArray[148] = "9,[I7D%iJ\u0017\u0007\u001a/jW\u0014k(y(\u000bN;\u007f +K\u001de\u0019<iQ\u001f\u0007";
        objectArray[149] = "\f%GsY\u001f\u0010`V-iA\u001acK.\u0005sJ \u0010xiEO\u007fN*\u000fZ\nu++TX\u0019}M7\u0016B\u001b\u001f";
        objectArray[150] = "JE7\"{W\u0016\u001e!dr:\u0012\u0013%\u007f}W8\u001c?sc^\u001a\t6F\u007fW\f+6sb]\tu9%bT\u0011\u0013%gxVs\u0017fdpX\u0015\u000b$~r:\u000fM?|$W\u0003K7c\u001e";
        objectArray[151] = "|!t\u001b)x;5/\u0005U}m/.\f9O:btVU)`/#\neiqmtk";
        objectArray[152] = "|f}Q\u0007\u000b~.~\u001bn\u03a5\u00154w\t\f\u0019z\"d\u0015\ba\u007f4~\b\u0016\u000ei'b\fn\u000b\u007f=\u007f\u0012\u0001\u001dl!{j\u0004\u000bv<e\u0005\u0012\u0018j8\u001d\u0000\u0004\u0002w&r\u0016\u0017\u001es^tR\u000eZ|4v\u001a\r\u0010\u0015";
        objectArray[153] = "V\b-;J?\u0012[u`+ C\u0016q6G\u0012\u0017U.n\u0014EAQs?\u001a8A\u0010w;+";
        objectArray[154] = "\u0016=\u0011\u0001H]Q>P\u000fE'J9S\u0013FKxn\u0014O\u0011\u001e/>E\u0010C_@(V\fG'\u001e4S\u001e@\u0017^%\u0011I!";
        objectArray[155] = "Ry;+\u0006\u000e\nh!,g\u028dowi)\u0002U\th,#";
        objectArray[156] = " xtlh\u0014:4kv\u0004\u0016.Dty:\u0013<6\u007f\"`C";
        objectArray[157] = "c/\u001d0;u`n\u0012cq\u001a'j\u000eg|w\u0000u\u001eg|{=tbvb&0s\u001821~k\u0012\u00003|t8t\u001cqfvZ#\u0002rm{jc\u00130:\u001a";
        Object[] objectArray2 = objectArray;
        objectArray[158] = "2tk\r%@jeq\nD\u0439\u000f+8\u001d*\u00182|g\u000f6";
    }

    private static Class calcClass_605(long l, long l2) {
        Class<?> clazz = null;
        int n = ClipContextUtil.calcInt_821(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ClipContextUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1815(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1816(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1817(long l, long l2) {
        int n = ClipContextUtil.calcInt_821(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ClipContextUtil.calcClass_605(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ClipContextUtil.calcClass_605(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ClipContextUtil.calcField_1815(clazz3, string2, clazz2)) != null) {
                    ClipContextUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ClipContextUtil.calcField_1816(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ClipContextUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ClipContextUtil.calcClass_605(254992471054031L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1815(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1816(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1817(long l, long l2) {
        int n = ClipContextUtil.calcInt_821(l, l2);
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
                clazz3 = ClipContextUtil.calcClass_605(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ClipContextUtil.calcClass_605(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ClipContextUtil.calcMethod_1815(clazz, string, clazz2, n2, classArray2)) != null) {
                        ClipContextUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ClipContextUtil.calcClass_605(254992471054031L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ClipContextUtil.calcMethod_1816(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ClipContextUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ClipContextUtil.calcClass_605(254992471054031L, 0L);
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

    private static MethodHandle calcMethodHandle_605(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c8' || c == 'c' || c == 'D' || c == '\u00e0') {
                field = ClipContextUtil.calcField_1817(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'c' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'D' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ClipContextUtil.calcMethod_1817(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'S' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Y' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_819(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ClipContextUtil.calcMethodHandle_605(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_924(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ CallSite plainSite_871_init() {
        return ClipContextUtil.calcCallSite_924(MethodHandles.lookup(), "Y", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;ZJJ)[Lnet/minecraft/BlockPos;", null));
    }

    private static /* synthetic */ BlockPos[] plainSite_871(Object object, boolean bl, long l, long l2) {
        return BlockPosUtil2.calcclass_2338Array_1((BlockPos)object, bl);
    }

    private static /* synthetic */ CallSite plainSite_874_init() {
        return ClipContextUtil.calcCallSite_924(MethodHandles.lookup(), "Y", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;ZJJ)[Lnet/minecraft/BlockPos;", null));
    }

    private static /* synthetic */ BlockPos[] plainSite_874(Object object, boolean bl, long l, long l2) {
        return BlockPosUtil2.calcclass_2338Array_1((BlockPos)object, bl);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ClipContextUtil.class, "calcObject_818", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ClipContextUtil.class, "calcInt_820", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(ClipContextUtil.class, "calcObject_819", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

